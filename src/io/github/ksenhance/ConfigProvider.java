package io.github.ksenhance;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;

import java.io.File;
import java.io.FileOutputStream;
import java.io.RandomAccessFile;

/**
 * 供快手进程内的 Hook 代码读写配置与日志（跨进程 ContentProvider.call）。
 * 方法：
 *   get_config  -> Bundle{master, ad_block, block_live, search_liked, search_relevance, search_dedupe, search_hit_sort, gesture_seek, debug}
 *   log         -> extras{"msg"} 追加日志
 *   get_logs    -> Bundle{"logs"}
 *   clear_logs  -> 清空日志
 */
public class ConfigProvider extends ContentProvider {
    public static final String AUTHORITY = "io.github.ksenhance.config";
    public static final Uri URI = Uri.parse("content://" + AUTHORITY);

    private static final String LOG_FILE = "hook.log";
    private static final String LOG_OLD = "hook.log.old";
    private static final long MAX_LOG = 512 * 1024;
    private static final Object LOCK = new Object();

    @Override
    public boolean onCreate() {
        return true;
    }

    @Override
    public Bundle call(String method, String arg, Bundle extras) {
        if (method == null) return null;
        Context ctx = getContext();
        if (ctx == null) return null;

        if ("get_config".equals(method)) {
            Bundle b = new Bundle();
            b.putBoolean("master", AppPrefs.getBool(ctx, AppPrefs.KEY_MASTER, true));
            b.putBoolean("ad_block", AppPrefs.getBool(ctx, AppPrefs.KEY_AD_BLOCK, true));
            b.putBoolean("block_live", AppPrefs.getBool(ctx, AppPrefs.KEY_BLOCK_LIVE, true));
            b.putBoolean("search_liked", AppPrefs.getBool(ctx, AppPrefs.KEY_SEARCH_LIKED, true));
            b.putBoolean("search_relevance", AppPrefs.getBool(ctx, AppPrefs.KEY_SEARCH_RELEVANCE, true));
            b.putBoolean("search_dedupe", AppPrefs.getBool(ctx, AppPrefs.KEY_SEARCH_DEDUPE, false));
            b.putBoolean("search_hit_sort", AppPrefs.getBool(ctx, AppPrefs.KEY_SEARCH_HIT_SORT, false));
            b.putBoolean("gesture_seek", AppPrefs.getBool(ctx, AppPrefs.KEY_GESTURE_SEEK, true));
            b.putBoolean("debug", AppPrefs.getBool(ctx, AppPrefs.KEY_DEBUG, false));
            return b;
        }
        if ("log".equals(method)) {
            if (extras != null) {
                String msg = extras.getString("msg");
                if (msg != null && msg.length() > 0) appendLog(ctx, msg);
            }
            return null;
        }
        if ("get_logs".equals(method)) {
            Bundle b = new Bundle();
            b.putString("logs", readLogs(ctx));
            return b;
        }
        if ("clear_logs".equals(method)) {
            synchronized (LOCK) {
                new File(ctx.getFilesDir(), LOG_FILE).delete();
                new File(ctx.getFilesDir(), LOG_OLD).delete();
            }
            return null;
        }
        return null;
    }

    private static void appendLog(Context ctx, String msg) {
        synchronized (LOCK) {
            try {
                File f = new File(ctx.getFilesDir(), LOG_FILE);
                if (f.length() > MAX_LOG) {
                    File old = new File(ctx.getFilesDir(), LOG_OLD);
                    if (old.exists()) old.delete();
                    f.renameTo(old);
                    f = new File(ctx.getFilesDir(), LOG_FILE);
                }
                FileOutputStream fos = new FileOutputStream(f, true);
                try {
                    fos.write(msg.getBytes("UTF-8"));
                    fos.write('\n');
                } finally {
                    fos.close();
                }
            } catch (Throwable ignored) {
            }
        }
    }

    private static String readLogs(Context ctx) {
        synchronized (LOCK) {
            StringBuilder sb = new StringBuilder();
            File old = new File(ctx.getFilesDir(), LOG_OLD);
            if (old.exists()) {
                String s = tail(old, 24 * 1024);
                if (s.length() > 0) sb.append("===== 旧日志 =====\n").append(s).append('\n');
            }
            File f = new File(ctx.getFilesDir(), LOG_FILE);
            if (f.exists()) {
                sb.append(tail(f, 96 * 1024));
            }
            if (sb.length() == 0) return "(暂无日志)";
            return sb.toString();
        }
    }

    private static String tail(File f, int maxBytes) {
        RandomAccessFile raf = null;
        try {
            raf = new RandomAccessFile(f, "r");
            long len = raf.length();
            long start = Math.max(0, len - maxBytes);
            byte[] buf = new byte[(int) (len - start)];
            raf.seek(start);
            raf.readFully(buf);
            String s = new String(buf, "UTF-8");
            if (start > 0) {
                int nl = s.indexOf('\n');
                if (nl >= 0) s = s.substring(nl + 1);
                s = "…(已截断)\n" + s;
            }
            return s;
        } catch (Throwable t) {
            return "";
        } finally {
            try {
                if (raf != null) raf.close();
            } catch (Throwable ignored) {
            }
        }
    }

    @Override
    public Cursor query(Uri uri, String[] projection, String selection, String[] selectionArgs, String sortOrder) {
        return null;
    }

    @Override
    public String getType(Uri uri) {
        return null;
    }

    @Override
    public Uri insert(Uri uri, ContentValues values) {
        return null;
    }

    @Override
    public int delete(Uri uri, String selection, String[] selectionArgs) {
        return 0;
    }

    @Override
    public int update(Uri uri, ContentValues values, String selection, String[] selectionArgs) {
        return 0;
    }
}
