package io.github.ksenhance.hook;

import android.app.Activity;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;

import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.Locale;
import java.util.Set;

import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;

/**
 * 视频手势快进 / 快退（快手 14.8.40）。
 *
 * 1) 双击屏幕左侧 1/3：快退 5 秒；双击右侧 1/3：快进 5 秒；中间 1/3 保持原来的双击点赞。
 *    实现：hook 快手的双击手势监听（Slide 各版本触摸 presenter 的 onDoubleTap(MotionEvent)）。
 *    命中快进/快退区域时在 before 里直接调播放器 seekTo 并 setResult 跳过原来的“点赞”，
 *    所以不会误点赞、也不会触发单击暂停；中间区域原样放行。
 *
 * 2) 在视频画面上左右拖动：按拖动距离占屏宽比例 seek（整屏 = 整个视频时长），拖动中暂停、松手恢复。
 *    实现：hook android.app.Activity.dispatchTouchEvent，只“观察”ACTION_DOWN / ACTION_MOVE：
 *      - 竖直滑动 / 点击 / 长按：完全放行，不影响快手原来的上下滑切换、单击暂停、长按 2 倍速；
 *      - 判定为横向拖动后：向快手补发一个 ACTION_CANCEL 取消它自己的手势（防止误触翻页/点击），
 *        之后剩余事件全部由本类消费；松手时 seek 到最终位置并恢复播放。
 *    只处理处于播放器所在页面、屏幕纵向 7%~82% 区域的触摸。
 */
public final class SeekGesture {

    private static final String TAG = "SeekGesture";

    // 手势生效的纵向区域（避开顶部状态栏/tab 与底部标题、进度条、导航栏）
    private static final float TOP_RATIO = 0.07f;
    private static final float BOTTOM_RATIO = 0.82f;
    // 双击分区：左 35% 快退、右 35% 快进、中间 30% 保留双击点赞
    private static final float LEFT_RATIO = 0.35f;
    private static final float RIGHT_RATIO = 0.65f;
    private static final long SEEK_STEP_MS = 5000L;

    // 快手的双击点赞手势监听（14.8.40）：
    //   t$e  : com.yxcorp.gifshow.detail.slidev2.presenter.feature.t 的内部手势类（slidev2）
    //   xfh.g$h / lfh.r$b : KMP Slide 的触摸 presenter
    //   bif.a : 旧版详情页双击点赞 presenter
    private static final String[] DOUBLE_TAP_CLASSES = {
            "com.yxcorp.gifshow.detail.slidev2.presenter.feature.t$e",
            "xfh.g$h",
            "lfh.r$b",
            "bif.a"
    };
    // 另一条双击点赞链路（bik.a GestureDetector → bik.b 点击适配器 → 点赞 presenter.x8）：
    // 信息流/详情页用 bik.a(GestureDetector) 识别双击后，遍历 DETAIL_TAP_CLICK_ADAPTER 调
    // bik.b.a(MotionEvent, boolean, int)；bif.a$a 等实现里直接调 x8(x,y) 点赞（不经过 onDoubleTap）。
    private static final String[] DOUBLE_TAP_ADAPTERS = {
            "bif.a$a",
            "com.yxcorp.gifshow.detail.slideplay.nasa.vm.presenter.a1$a",
            "com.yxcorp.gifshow.detail.slideplay.nasa.vm.presenter.m0$a",
            "com.yxcorp.gifshow.detail.slideplay.nasa.vm.presenter.SlideClickTriggerRecommendPresenter$g"
    };

    private static final int STATE_IDLE = 0;
    private static final int STATE_WATCH = 1;
    private static final int STATE_DRAG = 2;
    private static final int STATE_SWALLOW = 3;

    private static final ThreadLocal<Boolean> BYPASS = new ThreadLocal<Boolean>();

    private static volatile WeakReference<Activity> sTopActivity;
    private static volatile long sLastDoubleTapDownTime = -1L;
    private static volatile long sLastMissLogAt = 0L;

    // 触摸状态机（全部在主线程）
    private static int sState = STATE_IDLE;
    private static float sDownX, sDownY;
    private static int sWidth, sHeight;
    private static float sTouchSlop, sDragStartSlop;
    private static long sDragMaxMs;

    // 拖动进度状态
    private static Object sDragPlayer;
    private static long sDragBase, sDragDur;
    private static float sDragWidth;
    private static boolean sDragWasPlaying;
    private static long sDragTarget, sDragSeeked;
    private static long sDragLastSeekAt;
    private static String sDragText;

    // 浮层提示
    private static final Handler MAIN = new Handler(Looper.getMainLooper());
    private static WeakReference<Activity> sOverlayAct;
    private static TextView sOverlayView;
    private static Runnable sHideTask;

    private SeekGesture() {
    }

    static void install(final ClassLoader cl) {
        // 1. 记录前台 Activity
        try {
            XposedBridge.hookAllMethods(Activity.class, "onResume", new XC_MethodHook() {
                @Override
                protected void afterHookedMethod(MethodHookParam param) {
                    try {
                        if (param.thisObject instanceof Activity) noteTop((Activity) param.thisObject);
                    } catch (Throwable ignored) {
                    }
                }
            });
            XposedBridge.hookAllMethods(Activity.class, "onPause", new XC_MethodHook() {
                @Override
                protected void beforeHookedMethod(MethodHookParam param) {
                    try {
                        clearTopIf((Activity) param.thisObject);
                    } catch (Throwable ignored) {
                    }
                }
            });
            XposedBridge.hookAllMethods(Activity.class, "onDestroy", new XC_MethodHook() {
                @Override
                protected void beforeHookedMethod(MethodHookParam param) {
                    try {
                        clearTopIf((Activity) param.thisObject);
                    } catch (Throwable ignored) {
                    }
                }
            });
            HookLog.log("hooked Activity lifecycle (top activity tracker)");
        } catch (Throwable t) {
            HookLog.log("hook Activity lifecycle failed: " + t);
        }

        // 2. 触摸层：拖动进度
        try {
            Set<?> s = XposedBridge.hookAllMethods(Activity.class, "dispatchTouchEvent", new XC_MethodHook() {
                @Override
                protected void beforeHookedMethod(MethodHookParam param) {
                    try {
                        if (BYPASS.get() != null) return;
                        Object th = param.thisObject;
                        if (!(th instanceof Activity)) return;
                        Object[] a = param.args;
                        if (a == null || a.length != 1 || !(a[0] instanceof MotionEvent)) return;
                        Activity act = (Activity) th;
                        noteTop(act);
                        if (onTouch(act, (MotionEvent) a[0])) {
                            param.setResult(Boolean.TRUE);
                        }
                    } catch (Throwable t) {
                        if (HookConfig.debug()) HookLog.log("gesture touch error: " + t);
                    }
                }
            });
            if (s != null && !s.isEmpty()) {
                HookLog.log("hooked Activity.dispatchTouchEvent (drag seek gesture)");
            } else {
                HookLog.log("hook Activity.dispatchTouchEvent failed: no method");
            }
        } catch (Throwable t) {
            HookLog.log("hook Activity.dispatchTouchEvent failed: " + t);
        }

        // 3. 双击手势监听
        installDoubleTapHooks(cl);
    }

    private static void installDoubleTapHooks(ClassLoader cl) {
        int ok = 0;
        int total = DOUBLE_TAP_CLASSES.length + DOUBLE_TAP_ADAPTERS.length;
        StringBuilder sb = new StringBuilder();
        for (final String cn : DOUBLE_TAP_CLASSES) {
            try {
                Class<?> c = cl.loadClass(cn);
                Set<?> s = XposedBridge.hookAllMethods(c, "onDoubleTap", new XC_MethodHook() {
                    @Override
                    protected void beforeHookedMethod(MethodHookParam param) {
                        try {
                            handleDoubleTap(param, "onDoubleTap@" + cn);
                        } catch (Throwable t) {
                            if (HookConfig.debug()) HookLog.log("double-tap hook error: " + t);
                        }
                    }
                });
                if (s != null && !s.isEmpty()) {
                    ok++;
                    sb.append(cn).append(' ');
                }
            } catch (Throwable ignored) {
            }
        }
        for (final String cn : DOUBLE_TAP_ADAPTERS) {
            try {
                Class<?> c = cl.loadClass(cn);
                Set<?> s = XposedBridge.hookAllMethods(c, "a", new XC_MethodHook() {
                    @Override
                    protected void beforeHookedMethod(MethodHookParam param) {
                        try {
                            Object[] a = param.args;
                            if (a == null || a.length != 3 || !(a[0] instanceof MotionEvent)) return;
                            handleDoubleTap(param, "tapAdapter@" + cn);
                        } catch (Throwable t) {
                            if (HookConfig.debug()) HookLog.log("tap-adapter hook error: " + t);
                        }
                    }
                });
                if (s != null && !s.isEmpty()) {
                    ok++;
                    sb.append(cn).append(' ');
                }
            } catch (Throwable ignored) {
            }
        }
        HookLog.log("hooked double-tap listeners: " + ok + "/" + total
                + (sb.length() > 0 ? " [" + sb.toString().trim() + "]" : ""));
    }

    // ---------------------------------------------------------------- Activity 记录

    static void noteTop(Activity act) {
        if (act == null) return;
        sTopActivity = new WeakReference<Activity>(act);
    }

    private static void clearTopIf(Activity act) {
        WeakReference<Activity> w = sTopActivity;
        if (w != null && w.get() == act) sTopActivity = null;
    }

    static WeakReference<Activity> topRef() {
        return sTopActivity;
    }

    static Activity top() {
        WeakReference<Activity> w = sTopActivity;
        return w == null ? null : w.get();
    }

    // ---------------------------------------------------------------- 双击：快进 / 快退

    private static void handleDoubleTap(XC_MethodHook.MethodHookParam param, String src) {
        if (!HookConfig.gestureSeek()) return;
        Object[] a = param.args;
        if (a == null || a.length < 1 || !(a[0] instanceof MotionEvent)) return;
        MotionEvent ev = (MotionEvent) a[0];

        Object p = PlayerTracker.active();
        long dur = p == null ? -1L : PlayerTracker.duration(p);

        Activity act = top();
        int originX = 0;
        int width = 0;
        if (act != null && act.getWindow() != null) {
            View decor = act.getWindow().peekDecorView();
            if (decor != null && decor.getWidth() > 0) {
                width = decor.getWidth();
                int[] loc = new int[2];
                try {
                    decor.getLocationOnScreen(loc);
                } catch (Throwable ignored) {
                }
                originX = loc[0];
            }
        }
        if (width <= 0) {
            try {
                DisplayMetrics dm = android.content.res.Resources.getSystem().getDisplayMetrics();
                width = dm.widthPixels;
            } catch (Throwable ignored) {
            }
        }
        if (width <= 0) return;

        float rawX = ev.getRawX();
        if (rawX <= 0f) return;
        float ratio = (rawX - originX) / (float) width;

        if (HookConfig.debug()) {
            HookLog.log("double-tap hit: src=" + src + " ratio=" + String.format(Locale.US, "%.2f", Float.valueOf(ratio))
                    + " active=" + (p != null) + " dur=" + dur
                    + " downTime=" + ev.getDownTime());
        }

        // 中间区域：原样放行，保留双击点赞
        int dir;
        if (ratio < LEFT_RATIO) dir = -1;
        else if (ratio > RIGHT_RATIO) dir = 1;
        else return;
        if (p == null || dur < 1000L) {
            // 命中侧边双击区域但当前没有可 seek 的播放器（直播 / 未就绪）：保留原行为（点赞），限频记日志方便排查
            long now = SystemClock.uptimeMillis();
            if (now - sLastMissLogAt > 3000L) {
                sLastMissLogAt = now;
                HookLog.log("gesture double-tap side-hit but no seekable player: src=" + src + " active=" + (p != null) + " dur=" + dur);
            }
            return;
        }

        // 同一次双击手势（同 downTime）可能被多个入口重复回调（如 bik.a 的 onDoubleTap + 连击分支）：
        // 只 seek 一次，后续重复回调只负责跳过原点赞逻辑
        long downTime = ev.getDownTime();
        boolean dup = (downTime == sLastDoubleTapDownTime);
        if (!dup) {
            long pos = PlayerTracker.position(p);
            if (pos < 0) pos = 0;
            long target = pos + dir * SEEK_STEP_MS;
            if (target < 0) target = 0;
            if (target > dur) target = dur;
            if (!PlayerTracker.seekTo(p, target)) return;
            sLastDoubleTapDownTime = downTime;
            String text = (dir > 0 ? "快进 5 秒  " : "快退 5 秒  ") + fmtTime(target) + " / " + fmtTime(dur);
            HookLog.log("gesture double-tap seek src=" + src + " dir=" + (dir > 0 ? "forward" : "back")
                    + " from=" + pos + " to=" + target + " dur=" + dur
                    + " ratio=" + String.format(Locale.US, "%.2f", Float.valueOf(ratio)));
            showOverlay(act, text, 700L);
        }

        // 跳过原来的双击点赞
        Class<?> rt = void.class;
        try {
            rt = ((Method) param.method).getReturnType();
        } catch (Throwable ignored) {
        }
        if (rt == void.class) param.setResult(null);
        else if (rt == boolean.class) param.setResult(Boolean.FALSE);
        else if (rt == int.class) param.setResult(Integer.valueOf(0));
        else param.setResult(null);
    }

    // ---------------------------------------------------------------- 触摸状态机：拖动进度

    /** @return true 表示消费该事件（不让快手收到） */
    private static boolean onTouch(Activity act, MotionEvent ev) {
        int action = ev.getActionMasked();

        if (action == MotionEvent.ACTION_DOWN) {
            sState = STATE_IDLE;
            if (!PlayerTracker.installed()) return false;
            if (act.getWindow() == null) return false;
            View decor;
            try {
                decor = act.getWindow().getDecorView();
            } catch (Throwable t) {
                return false;
            }
            if (decor == null) return false;
            int w = decor.getWidth();
            int h = decor.getHeight();
            if (w <= 0 || h <= 0) return false;

            float x = ev.getX();
            float y = ev.getY();
            float ry = y / (float) h;
            if (ry < TOP_RATIO || ry > BOTTOM_RATIO) return false;
            if (PlayerTracker.active() == null) return false;
            if (!HookConfig.gestureSeek()) return false;

            ViewConfiguration vc = ViewConfiguration.get(act);
            sTouchSlop = Math.max(1f, (float) vc.getScaledTouchSlop());
            // 拖动接管阈值必须 <= 快手自己的横向滑动阈值（ViewConfiguration touchSlop）：
            // 同一条 MOVE 事件我们先于 App 处理，超过 touchSlop 立刻接管并补发 CANCEL，App 还没来得及开始横滑
            sDragStartSlop = sTouchSlop;
            sDragMaxMs = (long) vc.getLongPressTimeout() + 50L;
            sDownX = x;
            sDownY = y;
            sWidth = w;
            sHeight = h;
            sState = STATE_WATCH;
            return false;
        }

        if (sState == STATE_IDLE) return false;

        if (action == MotionEvent.ACTION_POINTER_DOWN) {
            if (sState == STATE_DRAG) {
                // 多指：结束拖动并吃掉后续事件
                finishDrag(act, false);
                sState = STATE_SWALLOW;
                return true;
            }
            sState = STATE_IDLE; // 双指缩放等交给快手
            return false;
        }

        if (sState == STATE_WATCH) {
            if (action == MotionEvent.ACTION_MOVE) {
                float dx = ev.getX() - sDownX;
                float dy = ev.getY() - sDownY;
                float adx = Math.abs(dx);
                float ady = Math.abs(dy);
                long held = ev.getEventTime() - ev.getDownTime();
                if (adx >= sDragStartSlop && adx > ady * 1.15f && held <= sDragMaxMs) {
                    if (startDrag(act, ev)) return true;
                    sState = STATE_IDLE;
                    return false;
                }
                if (ady > sTouchSlop * 1.15f || adx >= sDragStartSlop || held > sDragMaxMs) {
                    sState = STATE_IDLE; // 竖直滑动 / 斜向 / 长按：不再拦截，交给快手
                }
                return false;
            }
            if (action == MotionEvent.ACTION_UP || action == MotionEvent.ACTION_CANCEL) {
                sState = STATE_IDLE;
            }
            return false;
        }

        if (sState == STATE_DRAG) {
            if (action == MotionEvent.ACTION_MOVE) {
                updateDrag(act, ev);
                return true;
            }
            if (action == MotionEvent.ACTION_UP) {
                updateDrag(act, ev);
                finishDrag(act, true);
                return true;
            }
            if (action == MotionEvent.ACTION_CANCEL) {
                finishDrag(act, false);
                return true;
            }
            return true;
        }

        if (sState == STATE_SWALLOW) {
            if (action == MotionEvent.ACTION_UP || action == MotionEvent.ACTION_CANCEL) {
                sState = STATE_IDLE;
            }
            return true;
        }
        return false;
    }

    private static boolean startDrag(Activity act, MotionEvent ev) {
        Object p = PlayerTracker.active();
        if (p == null) return false;
        long dur = PlayerTracker.duration(p);
        if (dur < 500L) return false;
        long pos = PlayerTracker.position(p);
        if (pos < 0) pos = 0;
        if (pos > dur) pos = dur;

        sDragPlayer = p;
        sDragDur = dur;
        sDragBase = pos;
        sDragTarget = pos;
        sDragSeeked = -1L;
        sDragLastSeekAt = 0L;
        sDragText = null;
        sDragWasPlaying = PlayerTracker.isPlaying(p);
        sDragWidth = Math.max(1f, (float) sWidth);
        sState = STATE_DRAG; // 关键：进来就切到 DRAG，后续 MOVE/UP 不会再回到 WATCH 分支

        // 取消快手自己的手势（DOWN 已经放给它了，补一个 CANCEL 复位其触摸状态 / 防止误触发原本的横滑）
        sendCancel(act, ev);
        if (sDragWasPlaying) PlayerTracker.pause(p);
        HookLog.log("gesture drag start: pos=" + pos + " dur=" + dur + " wasPlaying=" + sDragWasPlaying);
        updateDrag(act, ev);
        return true;
    }

    private static void updateDrag(Activity act, MotionEvent ev) {
        Object p = sDragPlayer;
        if (p == null) return;
        float dx = ev.getX() - sDownX;
        long delta = (long) ((double) dx / (double) sDragWidth * (double) sDragDur);
        long target = sDragBase + delta;
        if (target < 0) target = 0;
        if (target > sDragDur) target = sDragDur;
        sDragTarget = target;

        long now = SystemClock.uptimeMillis();
        long minStep = Math.max(120L, sDragDur / 180L);
        boolean first = sDragSeeked < 0L;
        boolean changedEnough = Math.abs(target - sDragSeeked) >= minStep;
        if ((first || changedEnough) && (first || now - sDragLastSeekAt >= 45L)) {
            if (PlayerTracker.seekTo(p, target)) {
                sDragSeeked = target;
                sDragLastSeekAt = now;
                sDragText = (dx >= 0f ? "快进  " : "快退  ") + fmtTime(target) + " / " + fmtTime(sDragDur);
                showOverlay(act, sDragText, 0L);
            }
        }
    }

    private static void finishDrag(Activity act, boolean commit) {
        Object p = sDragPlayer;
        sDragPlayer = null;
        if (p != null) {
            try {
                if (commit && sDragTarget != sDragSeeked) {
                    PlayerTracker.seekTo(p, sDragTarget);
                    sDragSeeked = sDragTarget;
                }
                if (commit && sDragWasPlaying) {
                    PlayerTracker.resume(p);
                } else if (!commit && sDragWasPlaying) {
                    PlayerTracker.resume(p);
                }
            } catch (Throwable ignored) {
            }
            HookLog.log("gesture drag end: commit=" + commit + " target=" + sDragTarget + " dur=" + sDragDur
                    + " seeked=" + sDragSeeked + " resumed=" + (sDragWasPlaying ? 1 : 0));
            if (sDragText != null) showOverlay(act, sDragText, 450L);
        }
        sDragText = null;
        sDragBase = 0L;
        sDragDur = 0L;
        sDragWidth = 0f;
        sDragTarget = 0L;
        sDragSeeked = -1L;
        sState = STATE_IDLE;
    }

    /** 给快手补发 ACTION_CANCEL：走正常 dispatch（带 BYPASS 跳过本 hook），让 Activity 的覆写与子 View 都能收到 */
    private static void sendCancel(Activity act, MotionEvent src) {
        try {
            MotionEvent cancel = MotionEvent.obtain(src.getDownTime(), SystemClock.uptimeMillis(),
                    MotionEvent.ACTION_CANCEL, src.getX(), src.getY(), 0);
            BYPASS.set(Boolean.TRUE);
            try {
                act.dispatchTouchEvent(cancel);
            } finally {
                BYPASS.remove();
                cancel.recycle();
            }
        } catch (Throwable t) {
            if (HookConfig.debug()) HookLog.log("gesture sendCancel error: " + t);
        }
    }

    // ---------------------------------------------------------------- 浮层提示

    private static void showOverlay(Activity act, String text, long autoHideMs) {
        try {
            if (act == null || act.isFinishing()) return;
            if (Build.VERSION.SDK_INT >= 17 && act.isDestroyed()) return;
            if (text == null) return;
            if (sOverlayView == null || sOverlayAct == null || sOverlayAct.get() != act) {
                removeOverlay();
                View content = act.findViewById(android.R.id.content);
                if (!(content instanceof ViewGroup)) return;
                TextView tv = new TextView(act);
                tv.setTextColor(0xFFFFFFFF);
                tv.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16f);
                tv.setGravity(Gravity.CENTER);
                int ph = dp(act, 18);
                int pv = dp(act, 10);
                tv.setPadding(ph, pv, ph, pv);
                GradientDrawable bg = new GradientDrawable();
                bg.setColor(0xB3000000);
                bg.setCornerRadius(dp(act, 22));
                tv.setBackground(bg);
                tv.setClickable(false);
                tv.setFocusable(false);
                tv.setLongClickable(false);
                FrameLayout.LayoutParams lp = new FrameLayout.LayoutParams(
                        ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                lp.gravity = Gravity.CENTER;
                try {
                    tv.setElevation(dp(act, 6));
                } catch (Throwable ignored) {
                }
                ((ViewGroup) content).addView(tv, lp);
                sOverlayView = tv;
                sOverlayAct = new WeakReference<Activity>(act);
            }
            sOverlayView.setText(text);
            sOverlayView.setVisibility(View.VISIBLE);
            if (sHideTask != null) MAIN.removeCallbacks(sHideTask);
            if (autoHideMs > 0L) {
                sHideTask = new Runnable() {
                    @Override
                    public void run() {
                        removeOverlay();
                    }
                };
                MAIN.postDelayed(sHideTask, autoHideMs);
            }
        } catch (Throwable t) {
            if (HookConfig.debug()) HookLog.log("gesture overlay error: " + t);
        }
    }

    private static void removeOverlay() {
        try {
            TextView tv = sOverlayView;
            sOverlayView = null;
            sOverlayAct = null;
            if (tv != null) {
                ViewGroup parent = (ViewGroup) tv.getParent();
                if (parent != null) parent.removeView(tv);
            }
        } catch (Throwable ignored) {
        }
    }

    // ---------------------------------------------------------------- 工具

    private static int dp(Activity act, int v) {
        try {
            return (int) (v * act.getResources().getDisplayMetrics().density + 0.5f);
        } catch (Throwable t) {
            return v * 2;
        }
    }

    private static String fmtTime(long ms) {
        if (ms < 0L) ms = 0L;
        long total = ms / 1000L;
        long h = total / 3600L;
        long m = (total % 3600L) / 60L;
        long s = total % 60L;
        if (h > 0L) return String.format(Locale.US, "%d:%02d:%02d", Long.valueOf(h), Long.valueOf(m), Long.valueOf(s));
        return String.format(Locale.US, "%02d:%02d", Long.valueOf(m), Long.valueOf(s));
    }
}
