package io.github.ksenhance.hook;

import android.app.Activity;

import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.concurrent.ConcurrentHashMap;

import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;

/**
 * 跟踪快手当前正在播放的视频播放器（信息流 / 详情页 / 搜索视频流走 WaynePlayer，
 * 另挂内核播放器 KwaiMediaPlayer / KsMediaPlayerImpl 兜底）。
 *
 * 快手 14.8.40：
 *   com.kwai.video.wayne.player.main.WaynePlayer
 *     start() -> moveToState(Playing)            播放（含从暂停恢复）
 *     pause() -> moveToState(Paused)             暂停
 *     stop()  -> moveToState(Stopped)            停止
 *     seekTo(long ms) / getCurrentPosition() / getDuration() / isPlaying()
 *     （getDuration/release 声明在父类 _1_AbstractMediaPlayerApiDelegate 上，反射 getMethod 可取到）
 *
 * 只跟踪“最近一次 start() 且没被 stop/release”的实例；pause() 后仍保留（允许暂停状态下双击快进），
 * 但换到别的 Activity 时会视为不可用（由 SeekGesture 判断）。
 */
public final class PlayerTracker {

    private static final String CLS_WAYNE = "com.kwai.video.wayne.player.main.WaynePlayer";
    private static final String CLS_WAYNE_DELEGATE = "com.kwai.video.wayne.player.main._1_AbstractMediaPlayerApiDelegate";

    private static final ConcurrentHashMap<String, Object> METHODS = new ConcurrentHashMap<String, Object>();
    private static final Object NONE = new Object();
    private static final Object FAIL = new Object();

    private static volatile Object sActive;
    private static volatile boolean sPaused;
    private static volatile WeakReference<Activity> sActiveActivity;
    private static volatile boolean sInstalled;

    private PlayerTracker() {
    }

    static void install(ClassLoader cl) {
        // 主播放器 WaynePlayer（信息流/详情页/搜索视频流）；另挂内核播放器做兜底
        String[] classes = {
                CLS_WAYNE,
                "com.kwai.video.player.kwai_player.KwaiMediaPlayer",
                "com.kwai.video.player.KsMediaPlayerImpl"
        };
        int ok = 0;
        StringBuilder names = new StringBuilder();
        for (String cn : classes) {
            if (hookLifecycle(cl, cn)) {
                ok++;
                names.append(cn.substring(cn.lastIndexOf('.') + 1)).append(' ');
            }
        }
        try {
            Class<?> dg = cl.loadClass(CLS_WAYNE_DELEGATE);
            XposedBridge.hookAllMethods(dg, "release", new XC_MethodHook() {
                @Override
                protected void afterHookedMethod(MethodHookParam param) {
                    try {
                        onStop(param.thisObject);
                    } catch (Throwable ignored) {
                    }
                }
            });
        } catch (Throwable ignored) {
        }
        sInstalled = ok > 0;
        HookLog.log("hooked player tracker: " + ok + "/" + classes.length
                + (names.length() > 0 ? " [" + names.toString().trim() + "]" : ""));
    }

    private static boolean hookLifecycle(ClassLoader cl, String className) {
        try {
            final Class<?> c = cl.loadClass(className);
            XposedBridge.hookAllMethods(c, "start", new XC_MethodHook() {
                @Override
                protected void afterHookedMethod(MethodHookParam param) {
                    try {
                        onStart(param.thisObject);
                    } catch (Throwable ignored) {
                    }
                }
            });
            XposedBridge.hookAllMethods(c, "pause", new XC_MethodHook() {
                @Override
                protected void afterHookedMethod(MethodHookParam param) {
                    try {
                        onPause(param.thisObject);
                    } catch (Throwable ignored) {
                    }
                }
            });
            XposedBridge.hookAllMethods(c, "stop", new XC_MethodHook() {
                @Override
                protected void afterHookedMethod(MethodHookParam param) {
                    try {
                        onStop(param.thisObject);
                    } catch (Throwable ignored) {
                    }
                }
            });
            XC_MethodHook onRelease = new XC_MethodHook() {
                @Override
                protected void afterHookedMethod(MethodHookParam param) {
                    try {
                        onStop(param.thisObject);
                    } catch (Throwable ignored) {
                    }
                }
            };
            XposedBridge.hookAllMethods(c, "release", onRelease);
            XposedBridge.hookAllMethods(c, "releaseAsync", onRelease);
            return true;
        } catch (Throwable t) {
            return false;
        }
    }

    static boolean installed() {
        return sInstalled;
    }

    private static void onStart(Object p) {
        if (p == null) return;
        sActive = p;
        sPaused = false;
        WeakReference<Activity> top = SeekGesture.topRef();
        if (top != null) sActiveActivity = top;
    }

    private static void onPause(Object p) {
        if (p != null && p == sActive) sPaused = true;
    }

    private static void onStop(Object p) {
        if (p != null && p == sActive) {
            sActive = null;
            sPaused = false;
            sActiveActivity = null;
        }
    }

    /** 当前可操作的播放器；不在当前前台 Activity 时返回 null */
    static Object active() {
        Object p = sActive;
        if (p == null) return null;
        WeakReference<Activity> w = sActiveActivity;
        Activity bound = w == null ? null : w.get();
        Activity top = SeekGesture.top();
        if (bound != null && top != null && bound != top) return null;
        return p;
    }

    static boolean pausedFlag() {
        return sPaused;
    }

    private static Method method(Object p, String name, Class<?>... params) {
        if (p == null) return null;
        String key = p.getClass().getName() + "#" + name;
        Object cached = METHODS.get(key);
        if (cached != null) return cached == NONE ? null : (Method) cached;
        Method m = null;
        try {
            m = p.getClass().getMethod(name, params);
            try {
                m.setAccessible(true);
            } catch (Throwable ignored) {
            }
        } catch (Throwable ignored) {
        }
        METHODS.put(key, m == null ? NONE : m);
        return m;
    }

    private static Object invoke(Object p, String name, Class<?>[] sig, Object... args) {
        Method m = method(p, name, sig);
        if (m == null) return FAIL;
        try {
            return m.invoke(p, args);
        } catch (Throwable t) {
            return FAIL;
        }
    }

    /** 毫秒；拿不到返回 -1 */
    static long duration(Object p) {
        Object v = invoke(p, "getDuration", new Class<?>[0]);
        if (v instanceof Number) return ((Number) v).longValue();
        return -1L;
    }

    /** 毫秒；拿不到返回 -1 */
    static long position(Object p) {
        Object v = invoke(p, "getCurrentPosition", new Class<?>[0]);
        if (v instanceof Number) return ((Number) v).longValue();
        return -1L;
    }

    static boolean isPlaying(Object p) {
        Object v = invoke(p, "isPlaying", new Class<?>[0]);
        return (v instanceof Boolean) && ((Boolean) v).booleanValue();
    }

    static boolean seekTo(Object p, long ms) {
        Object r = invoke(p, "seekTo", new Class<?>[]{long.class}, Long.valueOf(ms));
        return r != FAIL;
    }

    static void pause(Object p) {
        invoke(p, "pause", new Class<?>[0]);
    }

    /** 恢复播放：优先 start()，失败退化 play() */
    static void resume(Object p) {
        Object r = invoke(p, "start", new Class<?>[0]);
        if (r != FAIL) return;
        invoke(p, "play", new Class<?>[0]);
    }
}
