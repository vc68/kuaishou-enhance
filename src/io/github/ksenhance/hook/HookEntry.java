package io.github.ksenhance.hook;

import android.app.Application;
import android.content.Context;
import android.util.Log;

import java.lang.reflect.Method;

import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.callbacks.XC_LoadPackage;

public class HookEntry implements IXposedHookLoadPackage {

    public static final String PKG_KS = "com.smile.gifmaker";
    public static final String PKG_KS_LITE = "com.kuaishou.nebula";
    private static volatile boolean sAppLogged = false;

    @Override
    public void handleLoadPackage(final XC_LoadPackage.LoadPackageParam lpparam) throws Throwable {
        if (lpparam == null) return;
        final String pkg = lpparam.packageName;
        if (!PKG_KS.equals(pkg) && !PKG_KS_LITE.equals(pkg)) return;
        final ClassLoader cl = lpparam.classLoader;
        HookLog.log("module loaded: pkg=" + pkg + " proc=" + lpparam.processName);

        // 1. Application 上下文（读开关、写日志）
        try {
            XposedBridge.hookAllMethods(Application.class, "onCreate", new XC_MethodHook() {
                @Override
                protected void afterHookedMethod(MethodHookParam param) {
                    try {
                        if (param.thisObject instanceof Application) {
                            Context ctx = ((Application) param.thisObject).getApplicationContext();
                            if (ctx != null) {
                                HookConfig.setContext(ctx);
                                HookLog.init(ctx);
                                if (!sAppLogged) {
                                    sAppLogged = true;
                                    HookLog.log("application ready: " + ctx.getPackageName());
                                }
                            }
                        }
                    } catch (Throwable t) {
                        HookLog.log("app onCreate hook error: " + Log.getStackTraceString(t));
                    }
                }
            });
        } catch (Throwable t) {
            HookLog.log("hook Application.onCreate failed: " + t);
        }

        // 2. Gson 反序列化完成点：Gson.fromJson(JsonReader, Type)
        //    搜索接口返回 SearchResultResponse / vzm.j（chunk 包装），其余接口返回各自模型。
        //    在这里拿到已解析完成的对象，直接原地过滤。
        try {
            final Class<?> gson = cl.loadClass("com.google.gson.Gson");
            XposedBridge.hookAllMethods(gson, "fromJson", new XC_MethodHook() {
                @Override
                protected void afterHookedMethod(MethodHookParam param) {
                    try {
                        Object[] a = param.args;
                        if (a == null || a.length != 2 || a[0] == null) return;
                        String arg0 = a[0].getClass().getName();
                        if (!"com.google.gson.stream.JsonReader".equals(arg0)) return;
                        Object res = param.getResult();
                        if (res == null) return;
                        if (!HookConfig.master()) return;
                        Filter.onResult(res, "gson");
                    } catch (Throwable t) {
                        HookLog.log("Gson.fromJson hook error: " + Log.getStackTraceString(t));
                    }
                }
            });
            HookLog.log("hooked Gson.fromJson(JsonReader, Type)");
        } catch (Throwable t) {
            HookLog.log("hook Gson.fromJson failed: " + Log.getStackTraceString(t));
        }

        // 3. Retrofit Gson 转换器（与 Gson Hook 重叠，幂等；用于确认/兜底）
        try {
            final Class<?> conv = cl.loadClass("retrofit2.converter.gson.GsonResponseBodyConverter");
            XposedBridge.hookAllMethods(conv, "convert", new XC_MethodHook() {
                @Override
                protected void afterHookedMethod(MethodHookParam param) {
                    try {
                        Object res = param.getResult();
                        if (res == null) return;
                        if (!HookConfig.master()) return;
                        Filter.onResult(res, "converter");
                    } catch (Throwable t) {
                    }
                }
            });
            HookLog.log("hooked GsonResponseBodyConverter.convert");
        } catch (Throwable t) {
            HookLog.log("hook GsonResponseBodyConverter failed (optional): " + t);
        }

        // 4. OkHttp 请求 URL 捕获：记录主搜索请求的 keyword / pcursor，供搜索增强做相关性/去重/排序
        try {
            final Class<?> rb = cl.loadClass("okhttp3.Request$Builder");
            XposedBridge.hookAllMethods(rb, "build", new XC_MethodHook() {
                @Override
                protected void afterHookedMethod(MethodHookParam param) {
                    try {
                        Object req = param.getResult();
                        if (req == null) return;
                        Method m = req.getClass().getMethod("url");
                        Object url = m.invoke(req);
                        if (url != null) Filter.onRequestUrl(url.toString());
                    } catch (Throwable ignored) {
                    }
                }
            });
            HookLog.log("hooked okhttp3.Request$Builder.build");
        } catch (Throwable t) {
            HookLog.log("hook Request.Builder failed (optional): " + t);
        }

        // 5. 快手搜索请求方法：gkm.w.f(path, map) / g(map)（主搜索/话题等），map 里带 keyword / pcursor
        try {
            final Class<?> searchW = cl.loadClass("gkm.w");
            XposedBridge.hookAllMethods(searchW, "f", new XC_MethodHook() {
                @Override
                protected void beforeHookedMethod(MethodHookParam param) {
                    handleSearchRequestArgs(param);
                }
            });
            XposedBridge.hookAllMethods(searchW, "g", new XC_MethodHook() {
                @Override
                protected void beforeHookedMethod(MethodHookParam param) {
                    handleSearchRequestArgs(param);
                }
            });
            HookLog.log("hooked gkm.w.f/g (search request params)");
        } catch (Throwable t) {
            HookLog.log("hook gkm.w search request failed (optional): " + t);
        }

        // 6. 视频手势快进/快退：播放器跟踪（WaynePlayer）+ 双击/拖动触摸手势
        try {
            PlayerTracker.install(cl);
        } catch (Throwable t) {
            HookLog.log("install PlayerTracker failed: " + t);
        }
        try {
            SeekGesture.install(cl);
        } catch (Throwable t) {
            HookLog.log("install SeekGesture failed: " + t);
        }
    }

    @SuppressWarnings("rawtypes")
    private static void handleSearchRequestArgs(XC_MethodHook.MethodHookParam param) {
        try {
            Object[] a = param.args;
            if (a == null || a.length == 0) return;
            String path = "";
            java.util.Map map = null;
            for (Object o : a) {
                if (o instanceof String && path.length() == 0) path = (String) o;
                else if (o instanceof java.util.Map) map = (java.util.Map) o;
            }
            if (map != null) Filter.onSearchRequest(path, map);
        } catch (Throwable ignored) {
        }
    }
}
