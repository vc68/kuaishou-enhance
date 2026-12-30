package io.github.ksenhance;

import android.content.Context;
import android.content.SharedPreferences;

public final class AppPrefs {
    public static final String NAME = "settings";
    public static final String KEY_MASTER = "master";
    public static final String KEY_AD_BLOCK = "ad_block";
    public static final String KEY_BLOCK_LIVE = "block_live";
    public static final String KEY_SEARCH_LIKED = "search_liked";
    public static final String KEY_SEARCH_RELEVANCE = "search_relevance";
    public static final String KEY_SEARCH_DEDUPE = "search_dedupe";
    public static final String KEY_SEARCH_HIT_SORT = "search_hit_sort";
    public static final String KEY_GESTURE_SEEK = "gesture_seek";
    public static final String KEY_DEBUG = "debug_log";

    private AppPrefs() {
    }

    public static SharedPreferences get(Context c) {
        return c.getSharedPreferences(NAME, Context.MODE_PRIVATE);
    }

    public static boolean getBool(Context c, String key, boolean def) {
        try {
            return get(c).getBoolean(key, def);
        } catch (Throwable t) {
            return def;
        }
    }

    public static void setBool(Context c, String key, boolean value) {
        try {
            get(c).edit().putBoolean(key, value).apply();
        } catch (Throwable ignored) {
        }
    }
}
