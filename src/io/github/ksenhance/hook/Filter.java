package io.github.ksenhance.hook;

import android.os.SystemClock;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 快手（14.8.40 起）响应模型过滤。
 *
 * 搜索响应模型（静态逆向确认，14.8.40.50567）：
 *   com.yxcorp.plugin.search.response.SearchResultResponse
 *     extends BaseSearchResultResponse { List<SearchItem> mNormalItems; }
 *     + List<SearchItem> mRecoItems / mAtmosFeedSearchItems
 *   流式 chunk 包装：vzm.j { SearchResultResponse mChunkResponse; }（n/search/chunk/{path}）
 *   SearchItem: mItemType(SearchItemType), mPhoto(QPhoto), mFeeds/mPhotos(List<QPhoto>), mAdFeeds(List<QPhoto>),
 *               mHasShowAdElement, mCommercialAdKBoxType, getAdCardType()
 *   QPhoto:     isLiked() / getPhotoMeta().mLiked==1；getAdvertisement() != null（mEntity.get("AD")）/ isAd()
 *               getCaption() / getUserName() / getPhotoId()
 */
public final class Filter {

    private static final Object NONE = new Object();
    private static final ConcurrentHashMap<String, Object> MEMBERS = new ConcurrentHashMap<>();

    private static final Object SEARCH_LOCK = new Object();
    private static volatile String sKeyword = "";
    private static final Set<String> sSeenPhotoIds = Collections.newSetFromMap(new ConcurrentHashMap<String, Boolean>());
    private static final Set<String> sSeenAuthors = Collections.newSetFromMap(new ConcurrentHashMap<String, Boolean>());
    private static Object sLastHandled = null;
    private static long sLastHandledAt = 0L;

    private static final Set<String> SEEN_TYPES = Collections.newSetFromMap(new ConcurrentHashMap<String, Boolean>());

    private static final Set<String> AD_TYPES = new HashSet<String>(Arrays.asList(
            "AD_PHOTO", "TYPE_AD_BRAND", "TYPE_AD_BRAND_LIVE", "TYPE_AD_COMMODITY",
            "TYPE_AD_USER_CARD", "TYPE_AD_KBOX_CARD", "TYPE_AD", "AD"
    ));

    /** 搜索卡片的直播类型（LIVE_STREAM=直播中，HOT_LIVE_ITEM=热榜直播，LIVE_RECORD_CARD=直播回放卡，TYPE_AD_BRAND_LIVE=品牌直播广告） */
    private static final Set<String> LIVE_ITEM_TYPES = new HashSet<String>(Arrays.asList(
            "LIVE_STREAM", "HOT_LIVE_ITEM", "LIVE_RECORD_CARD", "TYPE_AD_BRAND_LIVE"
    ));

    /** 主搜索接口的 path 白名单（用于识别“真正的主搜索请求”，避免日志/反馈类接口误重置状态） */
    private static final Set<String> SEARCH_PATHS = new HashSet<String>(Arrays.asList(
            "new", "newest", "photo", "feed", "general", "user", "live", "atlas", "imGroup", "group",
            "tag", "music", "commodity", "poi", "activity", "video", "variety", "landingPage"
    ));

    private Filter() {
    }

    // ---------------------------------------------------------------- 反射工具

    private static Field fieldOf(Class<?> c, String name) {
        if (c == null) return null;
        String key = "F:" + c.getName() + "#" + name;
        Object v = MEMBERS.get(key);
        if (v != null) return v == NONE ? null : (Field) v;
        Field found = null;
        for (Class<?> k = c; k != null && k != Object.class; k = k.getSuperclass()) {
            try {
                Field f = k.getDeclaredField(name);
                if (!Modifier.isStatic(f.getModifiers())) {
                    try {
                        f.setAccessible(true);
                    } catch (Throwable ignored) {
                    }
                    found = f;
                }
                break;
            } catch (NoSuchFieldException ignored) {
            } catch (Throwable t) {
                break;
            }
        }
        MEMBERS.put(key, found == null ? NONE : found);
        return found;
    }

    private static Method methodOf(Class<?> c, String name) {
        if (c == null) return null;
        String key = "M:" + c.getName() + "#" + name;
        Object v = MEMBERS.get(key);
        if (v != null) return v == NONE ? null : (Method) v;
        Method found = null;
        try {
            Method m = c.getMethod(name);
            try {
                m.setAccessible(true);
            } catch (Throwable ignored) {
            }
            found = m;
        } catch (Throwable ignored) {
        }
        MEMBERS.put(key, found == null ? NONE : found);
        return found;
    }

    private static Field[] fieldsOf(Class<?> c) {
        if (c == null) return new Field[0];
        String key = "FA:" + c.getName();
        Object v = MEMBERS.get(key);
        if (v != null) return (Field[]) v;
        List<Field> out = new ArrayList<Field>();
        for (Class<?> k = c; k != null && k != Object.class; k = k.getSuperclass()) {
            String n = k.getName();
            if (n.startsWith("java.") || n.startsWith("javax.") || n.startsWith("android.")
                    || n.startsWith("androidx.") || n.startsWith("kotlin.") || n.startsWith("kotlinx.")
                    || n.startsWith("dalvik.")) {
                break;
            }
            try {
                for (Field f : k.getDeclaredFields()) {
                    if (Modifier.isStatic(f.getModifiers()) || f.isSynthetic()) continue;
                    try {
                        f.setAccessible(true);
                        out.add(f);
                    } catch (Throwable ignored) {
                    }
                }
            } catch (Throwable ignored) {
            }
        }
        Field[] arr = out.toArray(new Field[0]);
        MEMBERS.put(key, arr);
        return arr;
    }

    private static Object getF(Object o, String name) {
        if (o == null) return null;
        Field f = fieldOf(o.getClass(), name);
        if (f == null) return null;
        try {
            return f.get(o);
        } catch (Throwable t) {
            return null;
        }
    }

    private static Object call(Object o, String name) {
        if (o == null) return null;
        Method m = methodOf(o.getClass(), name);
        if (m == null) return null;
        try {
            return m.invoke(o);
        } catch (Throwable t) {
            return null;
        }
    }

    private static String callS(Object o, String name) {
        Object v = call(o, name);
        return v instanceof String ? (String) v : null;
    }

    @SuppressWarnings("rawtypes")
    private static List asList(Object v) {
        return v instanceof List ? (List) v : null;
    }

    private static boolean isAppClass(Class<?> c) {
        if (c == null || c.isArray() || c.isPrimitive() || c.isInterface()) return false;
        String n = c.getName();
        if (n.startsWith("java.") || n.startsWith("javax.") || n.startsWith("android.")
                || n.startsWith("androidx.") || n.startsWith("kotlin.") || n.startsWith("kotlinx.")
                || n.startsWith("dalvik.") || n.startsWith("org.json.") || n.startsWith("com.google.")
                || n.startsWith("okhttp3.") || n.startsWith("retrofit2.") || n.startsWith("io.reactivex.")
                || n.startsWith("org.jetbrains.") || n.startsWith("org.intellij.") || n.startsWith("org.apache.")
                || n.startsWith("com.android.") || n.startsWith("com.facebook.") || n.startsWith("org.chromium.")) {
            return false;
        }
        return true;
    }

    // ---------------------------------------------------------------- 模型识别

    private static boolean isPhotoClass(Class<?> c) {
        if (c == null) return false;
        String n = c.getName();
        if ("com.yxcorp.gifshow.entity.QPhoto".equals(n)) return true;
        return n.endsWith(".QPhoto") && methodOf(c, "getPhotoId") != null;
    }

    private static boolean isPhotoObj(Object o) {
        return o != null && isPhotoClass(o.getClass());
    }

    private static boolean isSearchResponseClass(Class<?> c) {
        return c != null && fieldOf(c, "mNormalItems") != null && fieldOf(c, "mUssid") != null
                && fieldOf(c, "mCursor") != null;
    }

    /** QPhoto 是否广告：mEntity.get("AD") != null / isAd() */
    public static boolean isPhotoAd(Object photo) {
        if (photo == null) return false;
        try {
            Object adv = call(photo, "getAdvertisement");
            if (adv != null) return true;
            Object ad = call(photo, "isAd");
            if (Boolean.TRUE.equals(ad)) return true;
        } catch (Throwable ignored) {
        }
        return false;
    }

    /** QPhoto 是否已点赞：isLiked() → getPhotoMeta().isLiked()/mLiked → mLiked */
    public static boolean isPhotoLiked(Object photo) {
        if (photo == null) return false;
        try {
            Object v = call(photo, "isLiked");
            if (v instanceof Boolean) return ((Boolean) v).booleanValue();
            Object meta = call(photo, "getPhotoMeta");
            if (meta != null) {
                Object lv = call(meta, "isLiked");
                if (lv instanceof Boolean) return ((Boolean) lv).booleanValue();
                Object ml = getF(meta, "mLiked");
                if (ml instanceof Number) return ((Number) ml).intValue() == 1;
            }
            Object ml = getF(photo, "mLiked");
            if (ml instanceof Number) return ((Number) ml).intValue() == 1;
        } catch (Throwable ignored) {
        }
        return false;
    }

    private static String adReason(Object item) {
        if (item == null) return null;
        try {
            Object t = getF(item, "mItemType");
            if (t != null) {
                String tn = t.toString();
                if (AD_TYPES.contains(tn)) return "type:" + tn;
            }
            List adFeeds = asList(getF(item, "mAdFeeds"));
            if (adFeeds != null && !adFeeds.isEmpty()) return "adFeeds";
            if (Boolean.TRUE.equals(getF(item, "mHasShowAdElement"))) return "hasAdEl";
            // 注意：该字段默认值是 AdKBoxType.UNKNOWN（非 null），只有 AD_CANAL_KBOX / AD_TK_KBOX 才是广告
            Object kbox = getF(item, "mCommercialAdKBoxType");
            if (kbox != null) {
                String kn = kbox.toString();
                if (!"UNKNOWN".equals(kn) && !"NONE".equals(kn)) return "adKBox:" + kn;
            }
            String cardType = callS(item, "getAdCardType");
            if (cardType != null && cardType.trim().length() > 0) return "adCard:" + cardType;
            Object p = getF(item, "mPhoto");
            if (p != null && isPhotoObj(p) && isPhotoAd(p)) return "photoAd";
        } catch (Throwable ignored) {
        }
        return null;
    }

    private static boolean isAdItem(Object item) {
        return adReason(item) != null;
    }

    /** QPhoto 是否直播：mEntity instanceof LiveStreamFeed（isLiveStream），或带直播预览模型（getLivePreviewModel） */
    public static boolean isLivePhoto(Object photo) {
        if (photo == null) return false;
        try {
            Object v = call(photo, "isLiveStream");
            if (Boolean.TRUE.equals(v)) return true;
            Object pv = call(photo, "getLivePreviewModel");
            if (pv != null) return true;
        } catch (Throwable ignored) {
        }
        return false;
    }

    /** SearchItem 是否直播卡片：mItemType 是直播类型，或 mPhoto / mLivePhoto / mFeeds 首项是直播 QPhoto */
    private static boolean isLiveItem(Object item) {
        if (item == null) return false;
        try {
            Object t = getF(item, "mItemType");
            if (t != null && LIVE_ITEM_TYPES.contains(t.toString())) return true;
            if (isLivePhoto(getF(item, "mPhoto"))) return true;
            if (isLivePhoto(getF(item, "mLivePhoto"))) return true;
            List feeds = asList(getF(item, "mFeeds"));
            if (feeds != null && !feeds.isEmpty()) {
                Object e = feeds.get(0);
                if (isLivePhoto(e)) return true;
            }
        } catch (Throwable ignored) {
        }
        return false;
    }

    private static Object firstPhotoOf(Object item) {
        if (item == null) return null;
        Object p = getF(item, "mPhoto");
        if (p != null && isPhotoObj(p)) return p;
        List f = asList(getF(item, "mFeeds"));
        if (f != null && !f.isEmpty()) {
            Object e = f.get(0);
            if (e != null && isPhotoObj(e)) return e;
        }
        List ps = asList(getF(item, "mPhotos"));
        if (ps != null && !ps.isEmpty()) {
            Object e = ps.get(0);
            if (e != null && isPhotoObj(e)) return e;
        }
        return null;
    }

    private static String captionTextOf(Object photo) {
        if (photo == null) return "";
        String cap = callS(photo, "getCaption");
        String un = callS(photo, "getUserName");
        StringBuilder sb = new StringBuilder();
        if (cap != null) sb.append(cap);
        if (un != null && un.length() > 0) {
            if (sb.length() > 0) sb.append(' ');
            sb.append(un);
        }
        return sb.toString();
    }

    private static String authorKeyOf(Object item, Object photo) {
        try {
            String aid = callS(item, "getAuthorId");
            if (aid != null && aid.length() > 0) return "id:" + aid;
        } catch (Throwable ignored) {
        }
        String un = callS(photo, "getUserName");
        if (un != null && un.length() > 0) return "u:" + un;
        return null;
    }

    // ---------------------------------------------------------------- 关键词（来自 OkHttp 请求 URL）

    public static void onRequestUrl(String url) {
        if (url == null) return;
        try {
            if (!url.contains("keyword=")) return;
            int qi = url.indexOf('?');
            if (qi < 0) return;
            String path = url.substring(0, qi);
            if (!path.contains("/search/")) return;
            String tail = path.substring(path.lastIndexOf('/') + 1);
            boolean chunk = path.contains("/search/chunk/");
            if (!chunk && !SEARCH_PATHS.contains(tail)) return;

            String keyword = null;
            String pcursor = null;
            String query = url.substring(qi + 1);
            for (String part : query.split("&")) {
                int eq = part.indexOf('=');
                if (eq <= 0) continue;
                String k = part.substring(0, eq);
                String v = part.substring(eq + 1);
                if ("keyword".equals(k)) keyword = URLDecoder.decode(v, "UTF-8");
                else if ("pcursor".equals(k)) pcursor = URLDecoder.decode(v, "UTF-8");
            }
            if (keyword == null) return;
            applyKeyword(keyword, pcursor, "url:" + path);
        } catch (Throwable t) {
            if (HookConfig.debug()) HookLog.log("onRequestUrl error: " + t);
        }
    }

    /**
     * 快手搜索请求真正的方法：gkm.w.f(String path, Map map)（主搜索/各 tab），
     * map 里带 keyword / pcursor 等参数（gkm.h.d() 生成）。在 before hook 中读取。
     */
    @SuppressWarnings("rawtypes")
    public static void onSearchRequest(String path, Map map) {
        if (map == null) return;
        try {
            Object kw = map.get("keyword");
            if (!(kw instanceof String)) kw = map.get("query");
            if (!(kw instanceof String)) return;
            Object pc = map.get("pcursor");
            applyKeyword((String) kw, pc == null ? "" : String.valueOf(pc), "gkm.w.f:" + path);
        } catch (Throwable t) {
            if (HookConfig.debug()) HookLog.log("onSearchRequest error: " + t);
        }
    }

    private static void applyKeyword(String keywordRaw, String pcursorRaw, String source) {
        if (keywordRaw == null) return;
        String keyword = keywordRaw.trim();
        if (keyword.length() == 0) return;
        String pcursor = pcursorRaw == null ? "" : pcursorRaw.trim();
        boolean reset = false;
        synchronized (SEARCH_LOCK) {
            if (!keyword.equals(sKeyword)) {
                sKeyword = keyword;
                reset = true;
            }
            if (pcursor.length() == 0) reset = true;
            if (reset) {
                sSeenPhotoIds.clear();
                sSeenAuthors.clear();
            }
        }
        if (HookConfig.debug()) {
            HookLog.log("search request keyword=" + keyword + " pcursor=" + pcursor + " reset=" + reset + " from=" + source);
        }
    }

    // ---------------------------------------------------------------- 入口

    public static void onResult(Object result, String src) {
        if (result == null) return;
        try {
            Class<?> c = result.getClass();
            // 搜索响应可能被包在 t4n.d（字段 a）或 vzm.j（字段 mChunkResponse）里
            Object searchResp = findSearchResponse(result, 0);
            if (searchResp != null) {
                handleSearchResponse(searchResp, src);
                return;
            }
            boolean adBlock = HookConfig.adBlock();
            boolean blockLive = HookConfig.blockLive();
            if (!adBlock && !blockLive) return;
            int[] removed = filterDeep(result, adBlock, blockLive);
            if (removed[0] + removed[1] > 0) {
                HookLog.log("feed filtered ads=" + removed[0] + " live=" + removed[1] + " src=" + src + " type=" + c.getName());
            } else if (HookConfig.debug() && isAppClass(c)) {
                logTypeSeen(c, src);
            }
        } catch (Throwable t) {
            HookLog.log("filter error: " + android.util.Log.getStackTraceString(t));
        }
    }

    /** 在 result / t4n.d.a / vzm.j.mChunkResponse 里找 SearchResultResponse */
    private static Object findSearchResponse(Object o, int depth) {
        if (o == null || depth > 3) return null;
        if (isSearchResponseClass(o.getClass())) return o;
        Object chunk = getF(o, "mChunkResponse");
        if (chunk != null && isSearchResponseClass(chunk.getClass())) return chunk;
        Object a = getF(o, "a");
        if (a != null && a != o) {
            Object r = findSearchResponse(a, depth + 1);
            if (r != null) return r;
        }
        return null;
    }

    private static void logTypeSeen(Class<?> c, String src) {
        String n = c.getName();
        if (SEEN_TYPES.size() > 200 && !SEEN_TYPES.contains(n)) return;
        if (SEEN_TYPES.add(n)) {
            HookLog.log("json type=" + n + " src=" + src);
        }
    }

    // ---------------------------------------------------------------- 搜索响应处理

    @SuppressWarnings({"rawtypes", "unchecked"})
    private static void handleSearchResponse(Object resp, String src) {
        synchronized (SEARCH_LOCK) {
            long now = SystemClock.uptimeMillis();
            if (resp == sLastHandled && now - sLastHandledAt < 2000L) return;
            sLastHandled = resp;
            sLastHandledAt = now;

            boolean adBlock = HookConfig.adBlock();
            boolean blockLive = HookConfig.blockLive();
            boolean liked = HookConfig.searchLiked();
            boolean rel = HookConfig.searchRelevance();
            boolean dedupe = HookConfig.searchDedupe();
            boolean hitSort = HookConfig.searchHitSort();
            boolean debug = HookConfig.debug();
            String kw = sKeyword;

            int ads = 0, liveN = 0, likedN = 0, relN = 0, dupN = 0;
            java.util.LinkedHashMap<String, Integer> adReasons = debug ? new java.util.LinkedHashMap<String, Integer>() : null;

            List normal = asList(getF(resp, "mNormalItems"));
            int beforeNormal = normal == null ? 0 : normal.size();
            if (normal != null && !normal.isEmpty()) {
                List<Object> kept = new ArrayList<Object>(normal.size());
                for (int i = 0; i < normal.size(); i++) {
                    Object it;
                    try {
                        it = normal.get(i);
                    } catch (Throwable t) {
                        break;
                    }
                    if (it == null) continue;
                    if (adBlock) {
                        String ar = adReason(it);
                        if (ar != null) {
                            ads++;
                            bump(adReasons, ar);
                            continue;
                        }
                    }
                    if (adBlock) ads += stripAdFromItem(it);
                    if (blockLive && isLiveItem(it)) {
                        liveN++;
                        continue;
                    }
                    if (liked) {
                        int[] st = stripLikedFromItem(it);
                        likedN += st[0];
                        if (st[1] == 1) continue;
                    }
                    Object photo = firstPhotoOf(it);
                    if (photo != null) {
                        if (adBlock && isPhotoAd(photo)) {
                            ads++;
                            bump(adReasons, "photoAd2");
                            continue;
                        }
                        String text = captionTextOf(photo);
                        if (rel && kw.length() > 0 && text.length() > 0 && !isRelevant(text, kw)) {
                            relN++;
                            continue;
                        }
                        if (dedupe && kw.length() > 0) {
                            String pid = callS(photo, "getPhotoId");
                            if (pid != null && pid.length() > 0 && !sSeenPhotoIds.add(pid)) {
                                dupN++;
                                continue;
                            }
                            String ak = authorKeyOf(it, photo);
                            if (ak != null && ak.length() > 0 && !sSeenAuthors.add(ak)) {
                                dupN++;
                                continue;
                            }
                        }
                    }
                    kept.add(it);
                }
                if (kept.size() != normal.size()) replaceList(resp, "mNormalItems", normal, kept);
                if (hitSort && kw.length() > 0 && kept.size() > 1) {
                    List<Object> sorted = sortHitsFirst(kept, kw);
                    replaceList(resp, "mNormalItems", normal, sorted);
                }
            }

            String[] others = {"mAtmosFeedSearchItems", "mRecoItems", "mItems"};
            for (String fn : others) {
                List l = asList(getF(resp, fn));
                if (l == null || l.isEmpty()) continue;
                List<Object> kept = new ArrayList<Object>(l.size());
                for (int i = 0; i < l.size(); i++) {
                    Object it;
                    try {
                        it = l.get(i);
                    } catch (Throwable t) {
                        break;
                    }
                    if (it == null) continue;
                    if (adBlock) {
                        String ar = adReason(it);
                        if (ar != null) {
                            ads++;
                            bump(adReasons, ar);
                            continue;
                        }
                    }
                    if (blockLive && isLiveItem(it)) {
                        liveN++;
                        continue;
                    }
                    if (liked) {
                        int[] st = stripLikedFromItem(it);
                        likedN += st[0];
                        if (st[1] == 1) continue;
                    }
                    kept.add(it);
                }
                if (kept.size() != l.size()) replaceList(resp, fn, l, kept);
            }

            int changed = ads + liveN + likedN + relN + dupN;
            int afterNormal = normal == null ? 0 : normal.size();
            String extra = (adReasons != null && !adReasons.isEmpty()) ? (" adReasons=" + adReasons) : "";
            if (changed > 0) {
                HookLog.log("search filtered src=" + src + " ads=" + ads + " live=" + liveN + " liked=" + likedN
                        + " irrelevant=" + relN + " dup=" + dupN + " normal=" + beforeNormal + "->" + afterNormal
                        + " kw=" + kw + extra + " class=" + resp.getClass().getSimpleName());
            } else if (debug) {
                HookLog.log("search scan src=" + src + " ads=0 live=0 liked=0 items=" + beforeNormal
                        + " kw=" + kw + " class=" + resp.getClass().getName());
            }
        }
    }

    private static void bump(java.util.LinkedHashMap<String, Integer> map, String key) {
        if (map == null) return;
        Integer v = map.get(key);
        map.put(key, v == null ? 1 : v + 1);
    }

    @SuppressWarnings({"rawtypes", "unchecked"})
    private static void replaceList(Object owner, String fieldName, List oldList, List newList) {
        if (oldList == newList) return;
        try {
            oldList.clear();
            oldList.addAll(newList);
            return;
        } catch (Throwable ignored) {
        }
        Field f = fieldOf(owner.getClass(), fieldName);
        if (f != null) {
            try {
                f.set(owner, new ArrayList(newList));
            } catch (Throwable ignored) {
            }
        }
    }

    private static int removeAdPhotos(List list) {
        if (list == null) return 0;
        int removed = 0;
        for (int i = list.size() - 1; i >= 0; i--) {
            Object e;
            try {
                e = list.get(i);
            } catch (Throwable t) {
                break;
            }
            if (e != null && isPhotoObj(e) && isPhotoAd(e)) {
                if (removeAt(list, i)) removed++;
            }
        }
        return removed;
    }

    private static int removeLikedPhotos(List list) {
        if (list == null) return 0;
        int removed = 0;
        for (int i = list.size() - 1; i >= 0; i--) {
            Object e;
            try {
                e = list.get(i);
            } catch (Throwable t) {
                break;
            }
            if (e != null && isPhotoObj(e) && isPhotoLiked(e)) {
                if (removeAt(list, i)) removed++;
            }
        }
        return removed;
    }

    private static int stripAdFromItem(Object item) {
        int removed = 0;
        List feeds = asList(getF(item, "mFeeds"));
        if (feeds != null && !feeds.isEmpty()) removed += removeAdPhotos(feeds);
        List photos = asList(getF(item, "mPhotos"));
        if (photos != null && !photos.isEmpty()) removed += removeAdPhotos(photos);
        return removed;
    }

    /**
     * 删除该项下已点赞的 QPhoto。
     * @return int[2]：[0]=被删的点赞视频数；[1]=1 表示该项的视频已全部被删/主视频已点赞，整项应移除
     */
    @SuppressWarnings("rawtypes")
    private static int[] stripLikedFromItem(Object item) {
        int[] res = new int[2];
        Object p = getF(item, "mPhoto");
        if (p != null && isPhotoObj(p)) {
            if (isPhotoLiked(p)) {
                res[0] = 1;
                res[1] = 1;
                return res;
            }
        }
        List feeds = asList(getF(item, "mFeeds"));
        if (feeds != null && !feeds.isEmpty()) {
            int before = feeds.size();
            int r = removeLikedPhotos(feeds);
            if (r > 0) {
                res[0] += r;
                if (feeds.isEmpty() && before > 0) res[1] = 1;
            }
        }
        List photos = asList(getF(item, "mPhotos"));
        if (photos != null && !photos.isEmpty()) {
            int before = photos.size();
            int r = removeLikedPhotos(photos);
            if (r > 0) {
                res[0] += r;
                if (photos.isEmpty() && before > 0) res[1] = 1;
            }
        }
        return res;
    }

    // ---------------------------------------------------------------- 搜索相关性

    private static String norm(String s) {
        if (s == null) return "";
        StringBuilder sb = new StringBuilder(s.length());
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (Character.isLetterOrDigit(ch)) sb.append(Character.toLowerCase(ch));
        }
        return sb.toString();
    }

    private static final String STOP_CHARS = "的了吗呢吧啊呀哦嗯是在有和就都也很还不这那我你他她它们个之与及或把被着过要会能可";

    /**
     * 本地相关性判定（宽松，宁可放过；只过滤“明显不相干”的结果）：
     * 1) 归一化文案包含完整关键词 → 命中；
     * 2) 多 token 关键词：任意一个 token 出现 → 命中；
     * 3) 纯英文/数字：长度 ≥4 时允许前/后缀 4 字符匹配（词形变化），否则要求完整出现；
     * 4) 含中文的关键词：去掉停用字后，至少 1/3 的关键词汉字出现在文案里 → 命中，否则判为不相干。
     */
    public static boolean isRelevant(String text, String keyword) {
        String t = norm(text);
        String k = norm(keyword);
        if (k.length() == 0 || t.length() == 0) return true;
        if (t.contains(k)) return true;

        String[] rawTokens = keyword.trim().split("[\\s,，。、;；/|]+");
        if (rawTokens.length > 1) {
            for (String tok : rawTokens) {
                String nt = norm(tok);
                if (nt.length() > 0 && t.contains(nt)) return true;
            }
        }

        boolean hasCjk = false;
        for (int i = 0; i < k.length(); i++) {
            if (k.charAt(i) > 0x2E7F) {
                hasCjk = true;
                break;
            }
        }
        if (!hasCjk) {
            if (k.length() >= 4) {
                return t.contains(k.substring(0, 4)) || t.contains(k.substring(k.length() - 4));
            }
            return false;
        }

        int meaningful = 0, hit = 0;
        for (int i = 0; i < k.length(); i++) {
            char ch = k.charAt(i);
            if (ch <= 0x2E7F) continue;
            if (STOP_CHARS.indexOf(ch) >= 0) continue;
            meaningful++;
            if (t.indexOf(ch) >= 0) hit++;
        }
        if (meaningful == 0) return true;
        // 至少 1/3 的关键词汉字命中；至少命中 1 个
        return hit >= 1 && hit * 3 >= meaningful;
    }

    @SuppressWarnings("rawtypes")
    private static List<Object> sortHitsFirst(List<Object> items, String keyword) {
        String k = norm(keyword);
        if (k.length() == 0) return items;
        List<Object> hit = new ArrayList<Object>();
        List<Object> miss = new ArrayList<Object>();
        for (Object it : items) {
            Object photo = firstPhotoOf(it);
            String text = photo == null ? "" : captionTextOf(photo);
            if (text.length() > 0 && norm(text).contains(k)) hit.add(it);
            else miss.add(it);
        }
        if (hit.isEmpty() || miss.isEmpty()) return items;
        List<Object> out = new ArrayList<Object>(items.size());
        out.addAll(hit);
        out.addAll(miss);
        return out;
    }

    // ---------------------------------------------------------------- 通用广告过滤（信息流等）

    private static final int MAX_DEPTH = 5;
    private static final int MAX_VISITED = 4000;

    /** @return int[2]：{0}=删掉的广告数 {1}=删掉的直播数 */
    public static int[] filterDeep(Object root, boolean doAds, boolean doLive) {
        int[] out = new int[2];
        if (root == null) return out;
        IdentityHashMap<Object, Boolean> seen = new IdentityHashMap<Object, Boolean>();
        scanDeep(root, 0, seen, out, doAds, doLive);
        return out;
    }

    @SuppressWarnings({"rawtypes", "unchecked"})
    private static void scanDeep(Object obj, int depth, IdentityHashMap<Object, Boolean> seen, int[] out, boolean doAds, boolean doLive) {
        if (obj == null || depth > MAX_DEPTH || out[0] + out[1] > 300 || seen.size() > MAX_VISITED) return;
        if (obj instanceof List) {
            List list = (List) obj;
            if (list.isEmpty()) return;
            for (int i = list.size() - 1; i >= 0; i--) {
                Object e;
                try {
                    e = list.get(i);
                } catch (Throwable t) {
                    break;
                }
                if (e == null) continue;
                Class<?> ec = e.getClass();
                if (isPhotoObj(e)) {
                    removeIfBlocked(list, i, e, out, doAds, doLive);
                } else if (isPhotoAdvertisement(e)) {
                    if (doAds && removeAt(list, i)) out[0]++;
                } else if (isAppClass(ec)) {
                    Object inner = directPhotoOf(e);
                    if (inner != null && isPhotoObj(inner)) {
                        removeIfBlocked(list, i, inner, out, doAds, doLive);
                    } else {
                        scanDeep(e, depth + 1, seen, out, doAds, doLive);
                    }
                }
            }
            return;
        }
        Class<?> c = obj.getClass();
        if (!isAppClass(c) || isPhotoObj(obj) || isPhotoAdvertisement(obj)) return;
        if (seen.put(obj, Boolean.TRUE) != null) return;
        for (Field f : fieldsOf(c)) {
            Object v;
            try {
                v = f.get(obj);
            } catch (Throwable t) {
                continue;
            }
            if (v == null) continue;
            if (v instanceof List) {
                scanDeep(v, depth + 1, seen, out, doAds, doLive);
            } else {
                Class<?> vc = v.getClass();
                if (isAppClass(vc) && !isPhotoObj(v)) scanDeep(v, depth + 1, seen, out, doAds, doLive);
            }
        }
    }

    /** 列表第 idx 项（或其内部 QPhoto）是广告/直播则整项删除；返回是否已删除 */
    @SuppressWarnings({"rawtypes", "unchecked"})
    private static boolean removeIfBlocked(List list, int idx, Object photo, int[] out, boolean doAds, boolean doLive) {
        if (doAds && isPhotoAd(photo)) {
            if (removeAt(list, idx)) out[0]++;
            return true;
        }
        if (doLive && isLivePhoto(photo)) {
            if (removeAt(list, idx)) out[1]++;
            return true;
        }
        return false;
    }

    private static boolean isPhotoAdvertisement(Object o) {
        if (o == null) return false;
        String n = o.getClass().getName();
        return n.equals("com.kuaishou.android.model.ads.PhotoAdvertisement")
                || n.startsWith("com.kuaishou.android.model.ads.PhotoAdvertisement$")
                || n.equals("com.kuaishou.android.model.mix.InStreamAdInfo");
    }

    private static Field directPhotoField(Class<?> c) {
        String key = "PF:" + c.getName();
        Object v = MEMBERS.get(key);
        if (v != null) return v == NONE ? null : (Field) v;
        Field found = null;
        for (Field f : fieldsOf(c)) {
            if (isPhotoClass(f.getType())) {
                found = f;
                break;
            }
        }
        MEMBERS.put(key, found == null ? NONE : found);
        return found;
    }

    private static Object directPhotoOf(Object o) {
        Field f = directPhotoField(o.getClass());
        if (f == null) return null;
        try {
            return f.get(o);
        } catch (Throwable t) {
            return null;
        }
    }

    @SuppressWarnings({"rawtypes", "unchecked"})
    private static boolean removeAt(List list, int idx) {
        try {
            list.remove(idx);
            return true;
        } catch (Throwable t) {
            return false;
        }
    }
}
