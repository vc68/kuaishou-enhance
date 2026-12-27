package com.yxcorp.plugin.search;

/* compiled from: kSourceFile */
/* loaded from: C:\Users\l\c21.dex */
public enum SearchPage {
    AGGREGATE(2131832296, "variety", "comprehensive_search", "new", 1),
    HASH_TAG_DETAIL(2131835105, "", "", ""),
    HASH_TAG_NEW(2131821998, "new", "new_search", "hashTagNew"),
    HASH_TAG_HOT(2131821997, "hot", "hot_search", "hashTagHot"),
    TAB_HASH_TAG_IMAGE(2131832559, "image", "atlas_search", "hashTagImage"),
    TAB_HASH_TAG_LIVE_STREAM(2131826121, "live", "live_search", "hashTagLiveStream"),
    USER(2131835672, "user", "user_search", "user"),
    ATLAS(2131832559, "atlas", "atlas_search", "image"),
    GROUP(2131832557, "group", "public_group_search", "imGroup"),
    TAG(2131832563, "tag", "tag_search", "tag"),
    VERTICAL_TAG(2131835105, "tag", "tag_search", "tag"),
    PHOTO(2131832555, "photo", "photo_search", "feed"),
    LIVE(2131826121, "live", "live_search", "liveStream"),
    MUSIC(2131832562, "music", "music_search", "music"),
    COMMODITY(2131832556, "commodity", "commodity", "goods", 10),
    ACTIVITY(2131827029, "activity", "activity", "activity", 19),
    POSITION(2131832558, "poi", "location_search", "location"),
    PROFILE_FEED(2131831011, "profile_photo", "profile_photo", "feed", 24),
    PROFILE_PRIVATE(2131831420, "profile_private", "profile_private", "feed", 25),
    PROFILE_LIKE(2131826104, "profile_like", "profile_like", "feed", 26),
    PROFILE_COLLECT(2131831490, "profile_collect", "profile_collect", "feed", 27),
    LANDING(0, "landingPage", "landingPage", "landingPage"),
    NEWEST(2131832384, "newest", "newest", "newest", 28),
    AI(2131824974, "ai", "ai", "kchat", 40),
    HISTORY_PAGE(2131831011, "history_page", "history_photo", "feed", 29),
    GOODS_ALL(2131831011, "all", "all", "feed", 31),
    SHOP(2131829922, "commodity", "commodity", "verticalGoodsShop", 32),
    GOOD_FIRST(2131836152, "optSelect", "commodity", "verticalGoodsFirst", 35),
    GAME(0, "game", "game_search", "game", 41),
    COMMENT_AI_CONTINUE(0, "commentAiContinue", "comment_ai_continue", "comment_ai_continue", 42),
    HALF_HOT(0, "half_hot_page", "half_hot_page", "");

    public java.lang.String mCreatedPageName;
    public java.lang.String mLogName;
    public java.lang.String mName;
    public final int mNameResId;
    public int mTabId;
    public java.lang.String mTabLogName;
    public java.lang.String mTabType;

    public java.lang.String getTabType() {
        return this.mTabType;
    }

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static com.yxcorp.plugin.search.SearchPage[] valuesCustom() {
        java.lang.Object apply = com.kwai.robust.PatchProxy.apply((java.lang.Object) null, com.yxcorp.plugin.search.SearchPage.class, "1");
        if (apply != com.kwai.robust.PatchProxyResult.class) {
            return (com.yxcorp.plugin.search.SearchPage[]) apply;
        }
        return (com.yxcorp.plugin.search.SearchPage[]) values().clone();
    }

    public java.lang.String getName() {
        java.lang.Object apply = com.kwai.robust.PatchProxy.apply(this, com.yxcorp.plugin.search.SearchPage.class, "4");
        if (apply != com.kwai.robust.PatchProxyResult.class) {
            return (java.lang.String) apply;
        }
        if (!com.yxcorp.utility.TextUtils.x(this.mName)) {
            return this.mName;
        }
        int i = this.mNameResId;
        if (i == 0) {
            return "";
        }
        return dsl.r1.q(i);
    }

    public boolean isHashTagDetailPath() {
        if (this != HASH_TAG_DETAIL && this != HASH_TAG_HOT && this != HASH_TAG_NEW && this != TAB_HASH_TAG_IMAGE && this != TAB_HASH_TAG_LIVE_STREAM) {
            return false;
        }
        return true;
    }

    public java.lang.String getRequestPath() {
        java.lang.Object apply = com.kwai.robust.PatchProxy.apply(this, com.yxcorp.plugin.search.SearchPage.class, "5");
        if (apply != com.kwai.robust.PatchProxyResult.class) {
            return (java.lang.String) apply;
        }
        for (com.yxcorp.plugin.search.SearchTabRequestPath searchTabRequestPath : com.yxcorp.plugin.search.SearchTabRequestPath.valuesCustom()) {
            if (com.yxcorp.utility.TextUtils.m(this.mTabType, searchTabRequestPath.getTabType())) {
                return searchTabRequestPath.getRequestPath();
            }
        }
        return this.mTabType;
    }

    public static boolean isSupportTitle(com.yxcorp.plugin.search.SearchPage searchPage) {
        if (searchPage != MUSIC && searchPage != TAG && searchPage != USER && searchPage != POSITION && searchPage != LIVE) {
            return false;
        }
        return true;
    }

    public static com.yxcorp.plugin.search.SearchPage valueOf(java.lang.String str) {
        java.lang.Object applyOneRefs = com.kwai.robust.PatchProxy.applyOneRefs(str, (java.lang.Object) null, com.yxcorp.plugin.search.SearchPage.class, "2");
        if (applyOneRefs != com.kwai.robust.PatchProxyResult.class) {
            return (com.yxcorp.plugin.search.SearchPage) applyOneRefs;
        }
        return (com.yxcorp.plugin.search.SearchPage) java.lang.Enum.valueOf(com.yxcorp.plugin.search.SearchPage.class, str);
    }

    public void setCreatedPageName(java.lang.String str) {
        this.mCreatedPageName = str;
    }

    public void setName(java.lang.String str) {
        this.mName = str;
    }

    public static com.yxcorp.plugin.search.SearchPage ofTabType(java.lang.String str) {
        java.lang.Object applyOneRefs = com.kwai.robust.PatchProxy.applyOneRefs(str, (java.lang.Object) null, com.yxcorp.plugin.search.SearchPage.class, "6");
        if (applyOneRefs != com.kwai.robust.PatchProxyResult.class) {
            return (com.yxcorp.plugin.search.SearchPage) applyOneRefs;
        }
        if (com.yxcorp.utility.TextUtils.x(str)) {
            return null;
        }
        for (com.yxcorp.plugin.search.SearchPage searchPage : valuesCustom()) {
            if (com.yxcorp.utility.TextUtils.m(str, searchPage.mTabType)) {
                return searchPage;
            }
        }
        if (!com.yxcorp.utility.TextUtils.m(str, "verticalGoodsAll")) {
            return null;
        }
        return COMMODITY;
    }

    SearchPage(int i, java.lang.String str, java.lang.String str2, java.lang.String str3) {
        this(i, str, str2, str3, 0);
    }

    SearchPage(int i, java.lang.String str, java.lang.String str2, java.lang.String str3, int i2) {
        if (com.kwai.robust.PatchProxy.isSupport(com.yxcorp.plugin.search.SearchPage.class) && com.kwai.robust.PatchProxy.applyVoid(new java.lang.Object[]{r4, java.lang.Integer.valueOf(r5), java.lang.Integer.valueOf(i), str, str2, str3, java.lang.Integer.valueOf(i2)}, this, com.yxcorp.plugin.search.SearchPage.class, "3")) {
            return;
        }
        this.mNameResId = i;
        this.mLogName = str;
        this.mTabLogName = str2;
        this.mTabType = str3;
        this.mTabId = i2;
    }
}
