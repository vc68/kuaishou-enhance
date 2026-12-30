package io.github.ksenhance.hook;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;

import java.lang.reflect.Method;

/**
 * 从模块 App 的 ContentProvider 读取开关配置（带 ~800ms 缓存）。
 * 读取失败时保留上一次已知值（默认：去广告/已赞过滤/相关性过滤开，去重与命中排序关，详细日志关）。
 */
public final class HookConfig {
    public static final String AUTHORITY = "io.github.ksenhance.config";
    private static final Uri URI = Uri.parse("content://" + AUTHORITY);
    private static final long TTL_MS = 800L;

    private static volatile Context sCtx;
    private static volatile long sLastRead = -TTL_MS - 1000L;
    private static volatile boolean sMaster = true;
    private static volatile boolean sAdBlock = true;
    private static volatile boolean sBlockLive = true;
    private static volatile boolean sSearchLiked = true;
    private static volatile boolean sSearchRelevance = true;
    private static volatile boolean sSearchDedupe = false;
    private static volatile boolean sSearchHitSort = false;
    private static volatile boolean sGestureSeek = true;
    private static volatile boolean sDebug = false;
    private static volatile boolean sReadFailLogged = false;

    private HookConfig() {
    }

    static void setContext(Context ctx) {
        sCtx = ctx;
    }

    public static boolean debug() {
        return sDebug;
    }

    private static Context currentApp() {
        Context c = sCtx;
        if (c != null) return c;
        try {
            Class<?> at = Class.forName("android.app.ActivityThread");
            Method m = at.getDeclaredMethod("currentApplication");
            m.setAccessible(true);
            Object app = m.invoke(null);
            if (app instanceof Context) {
                c = (Context) app;
                sCtx = c;
                HookLog.init(c);
                return c;
            }
        } catch (Throwable ignored) {
        }
        return null;
    }

    private static void ensure() {
        Context ctx = currentApp();
        if (ctx == null) return;
        long now = SystemClock.elapsedRealtime();
        if (now - sLastRead > TTL_MS) refresh(ctx, now);
    }

    public static boolean master() {
        ensure();
        return sMaster;
    }

    public static boolean adBlock() {
        ensure();
        return sMaster && sAdBlock;
    }

    public static boolean blockLive() {
        ensure();
        return sMaster && sBlockLive;
    }

    public static boolean searchLiked() {
        ensure();
        return sMaster && sSearchLiked;
    }

    public static boolean searchRelevance() {
        ensure();
        return sMaster && sSearchRelevance;
    }

    public static boolean searchDedupe() {
        ensure();
        return sMaster && sSearchDedupe;
    }

    public static boolean searchHitSort() {
        ensure();
        return sMaster && sSearchHitSort;
    }

    /** 视频手势快进/快退（双击左右两侧 ±5 秒 + 横向拖动进度） */
    public static boolean gestureSeek() {
        ensure();
        return sMaster && sGestureSeek;
    }

    private static synchronized void refresh(Context ctx, long now) {
        if (now - sLastRead <= TTL_MS) return;
        sLastRead = now;
        try {
            ContentResolver cr = ctx.getContentResolver();
            Bundle b = cr.call(URI, "get_config", null, null);
            if (b != null) {
                sMaster = b.getBoolean("master", true);
                sAdBlock = b.getBoolean("ad_block", true);
                sBlockLive = b.getBoolean("block_live", true);
                sSearchLiked = b.getBoolean("search_liked", true);
                sSearchRelevance = b.getBoolean("search_relevance", true);
                sSearchDedupe = b.getBoolean("search_dedupe", false);
                sSearchHitSort = b.getBoolean("search_hit_sort", false);
                sGestureSeek = b.getBoolean("gesture_seek", true);
                sDebug = b.getBoolean("debug", false);
            }
        } catch (Throwable t) {
            if (!sReadFailLogged) {
                sReadFailLogged = true;
                HookLog.log("config provider unavailable, using defaults: " + t);
            }
        }
    }
}
