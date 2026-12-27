package io.github.ksenhance.hook;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.LinkedBlockingQueue;

/**
 * 日志：同时输出到 logcat（tag=KsEnhance）并异步批量写入模块 App 的日志文件，
 * 模块首页「查看运行日志」可直接读取。
 */
public final class HookLog {
    public static final String TAG = "KsEnhance";
    private static final Uri URI = Uri.parse("content://io.github.ksenhance.config");
    private static final LinkedBlockingQueue<String> QUEUE = new LinkedBlockingQueue<>();

    private static volatile Context sCtx;
    private static volatile boolean sStarted = false;

    private HookLog() {
    }

    public static void init(Context ctx) {
        sCtx = ctx;
        if (sStarted) return;
        synchronized (HookLog.class) {
            if (sStarted) return;
            sStarted = true;
            Thread t = new Thread(new Runnable() {
                @Override
                public void run() {
                    loop();
                }
            }, "KsEnhance-Log");
            t.setDaemon(true);
            t.start();
        }
    }

    public static void log(String msg) {
        if (msg == null) return;
        try {
            Log.i(TAG, msg);
        } catch (Throwable ignored) {
        }
        if (!sStarted) return;
        try {
            if (QUEUE.size() > 4000) QUEUE.poll();
            QUEUE.offer(now() + " " + msg);
        } catch (Throwable ignored) {
        }
    }

    private static void loop() {
        StringBuilder sb = new StringBuilder();
        while (true) {
            try {
                String first = QUEUE.take();
                sb.setLength(0);
                sb.append(first);
                Thread.sleep(250L);
                String s;
                while ((s = QUEUE.poll()) != null) {
                    sb.append('\n').append(s);
                    if (sb.length() > 12000) break;
                }
                Context ctx = sCtx;
                if (ctx == null) continue;
                try {
                    ContentResolver cr = ctx.getContentResolver();
                    Bundle ex = new Bundle();
                    ex.putString("msg", sb.toString());
                    cr.call(URI, "log", null, ex);
                } catch (Throwable ignored) {
                }
            } catch (Throwable ignored) {
            }
        }
    }

    private static String now() {
        try {
            return new SimpleDateFormat("MM-dd HH:mm:ss.SSS", Locale.US).format(new Date());
        } catch (Throwable t) {
            return "??";
        }
    }
}
