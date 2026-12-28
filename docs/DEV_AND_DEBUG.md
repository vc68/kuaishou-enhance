# 开发、部署与调试手册

## 1. 制作/构建环境

模块在 **Windows 工作站**上构建（Linux 本机 Mint 没有 JDK / aapt2 / adb）：

| 工具 | 路径 |
|---|---|
| JDK 17 | `C:\devtools\jdk-17.0.20.1+1` |
| Android SDK build-tools 35.0.0 | `C:\devtools\android-sdk\build-tools\35.0.0`（aapt2 / d8.jar / zipalign / apksigner.jar） |
| Android platform | `C:\devtools\android-sdk\platforms\android-35\android.jar` |
| debug keystore | `%USERPROFILE%\.android\debug.keystore`（alias `androiddebugkey`，store/key 密码 `android`） |
| adb | `D:\bx\platform-tools\adb.exe` |
| jadx（可选，反编译） | `D:\AndroidDev\dl\tools\jadx\bin\jadx.bat`（运行前设 `JAVA_HOME=C:\devtools\jdk-17.0.20.1+1`） |

本仓库工作目录在 Linux：`/home/l/WorkBuddy/2026-12-27-22-42-16/ks-enhance`。
把改动同步到 Windows 再构建：

```bash
# 在 Linux 上（~/.local/bin 里有 ssh/scp 包装脚本，强制 -F ~/.ssh/config）
scp -r ks-enhance win10:C:/Users/l/
ssh win10 'pwsh -NoProfile -ExecutionPolicy Bypass -File C:\Users\l\ks-enhance\build.ps1'
scp -q win10:C:/Users/l/ks-enhance/dist/KsEnhance-1.0.0.apk ks-enhance/dist/
```

`build.ps1` 流程：javac 编译 `stubs/` → javac 编译 `src/`（bootclasspath=android.jar，classpath=android.jar+stub）→ d8（min-api 28）→ aapt2 link（manifest + assets/xposed_init）→ ZipFile 塞入 classes.dex → zipalign → apksigner（v1+v2）→ verify。

## 2. 设备环境

- 设备：`192.168.2.107:5555`，联想 TB371FC 平板，Android 13（SDK 33），arm64，横屏 2944x1840。
- 已 root（Magisk），LSPosed 已装并启用本模块（作用域：快手 `com.smile.gifmaker`；极速版可选）。
- 快手：`com.smile.gifmaker` 14.8.40.50567（`versionCode=50567`，targetSdk 30）。

## 3. 安装与生效

```bash
ADB=/path/to/adb; D=192.168.2.107:5555
"$ADB" -s $D install -r dist/KsEnhance-1.0.0.apk
"$ADB" -s $D shell "am force-stop com.smile.gifmaker; sleep 1; monkey -p com.smile.gifmaker -c android.intent.category.LAUNCHER 1"
```

- 首次需在 LSPosed 管理器启用模块并勾选作用域；之后 `install -r` 覆盖安装不会丢启用/作用域配置。
- **必须强停快手**，LSPosed 只在进程启动时注入；否则跑的仍是旧模块。

## 4. 日志

两条通道：

1. `logcat` tag = `KsEnhance`（`adb shell logcat -d -s KsEnhance:I`）。快手日志量大，环形缓冲会冲掉，只适合看刚发生的事。
2. 模块日志文件（`filesDir/hook.log`，512KB 轮转），通过 `ContentProvider` 跨进程写入，**历史以它为准**：

```bash
adb -s $D shell "content call --uri content://io.github.ksenhance.config --method get_logs"
adb -s $D shell "content call --uri content://io.github.ksenhance.config --method clear_logs"
adb -s $D shell "content call --uri content://io.github.ksenhance.config --method get_config"
```

返回的 `Result: Bundle[{logs=...}]` 里换行是字面量 `\n`，读取时展开。

关键日志行：

| 行 | 含义 |
|---|---|
| `module loaded: pkg=... proc=com.smile.gifmaker` | 模块注入成功（多进程都会各来一条） |
| `hooked Gson.fromJson(JsonReader, Type)` / `hooked GsonResponseBodyConverter.convert` / `hooked okhttp3.Request$Builder.build` / `hooked gkm.w.f/g (search request params)` | 各 hook 安装成功；出现 `failed` 即失败 |
| `json type=com.xxx src=converter` | 详细日志：每种响应类型首次出现（src 目前实测只有 `converter`，`Gson.fromJson` 没命中过） |
| `search request keyword=#xxx pcursor= reset=true from=gkm.w.f:new` | 详细日志：主搜索请求的 path/keyword/pcursor |
| `search scan src=converter ads=0 liked=0 items=20 kw=#xxx class=...SearchResultResponse` | 详细日志：搜索响应被识别但没过滤 |
| `search filtered src=converter ads=0 live=0 liked=10 irrelevant=0 dup=0 normal=20->10 kw=#Abracadabra adReasons={...} class=SearchResultResponse` | 实际发生过滤（必记）；`live=` 是被屏蔽的直播卡数 |
| `feed filtered ads=N live=M src=converter type=...` | 非搜索响应（信息流等）里删掉广告 / 直播 |
| `config provider unavailable, using defaults: ...` | 读不到开关，回落默认值（全开） |

**排查 Hook 没生效**：先看 `module loaded` 和 `hooked ...`。有 `module loaded` 没 `hooked GsonResponseBodyConverter` → converter 类名/包变了（看 `json type` 日志里的类型，可顺手 grep 快手 dex 确认转换器类）；有 `hooked` 但没 `search scan` → 搜索响应没走到这个转换器（看 `json type=` 里有没有新类型）；有 `search scan` 但 `items=0` → 响应字段改名（核对 `mNormalItems`）。

## 5. 常见坑（都踩过）

1. **`Gson.fromJson` hook 对 Retrofit 没用**：标准 `GsonResponseBodyConverter.convert` 内部用 `TypeAdapter.read(JsonReader)`，不经过 `Gson.fromJson`；实际起作用的是 converter hook。
2. **快手 Retrofit 返回 `t4n.d` 包装**：日志实测 `json type=t4n.d src=converter`，真正的 `SearchResultResponse` 在 `t4n.d.a`；chunk 是 `vzm.j{mChunkResponse}`。`Filter.findSearchResponse()` 负责剥 3 层。
3. **`SearchItem.mCommercialAdKBoxType` 默认 `AdKBoxType.UNKNOWN`（非 null）**：曾导致 20/20 全被判广告、搜索显示“无相关内容”。只有 `AD_CANAL_KBOX` / `AD_TK_KBOX` 才是广告。
4. **OkHttp `Request$Builder.build` 抓不到搜索请求**：关键词走 `gkm.w.f(String path, Map map)` 的 `map.get("keyword")` / `map.get("pcursor")` 最可靠（`gkm.w.g(map)` 是 hashtag 搜索）。
5. **`pcursor` 为空**才视为第一页（重置去重集合）；其它搜索辅助接口（seen/delete、log 等）不经过 `gkm.w.f`，不会误重置。
6. **改桩时注意**：`XposedBridge.hookAllMethods` 必须返回 `Set<XC_MethodHook.Unhook>`；`XC_MethodHook.MethodHookParam` 的字段/方法要齐全。
7. **反射**：模型类都在 app 自己的 classloader，`setAccessible(true)` 不受 hidden API 限制；遍历对象图只进 `isAppClass` 的类，跳过 java/android/kotlin/okhttp/retrofit/gson/reactivex 等，限深 5、限 4000 节点防炸。
8. 同名 tab/接口可能复用 `SearchResultResponse`；`mNormalItems` 是主结果，`mRecoItems` 是推荐区（同样过滤广告+已赞，但不过滤相关性）。
9. 搜索结果可能整页全是已赞/广告，过滤后空页需要上滑加载下一页（正常现象，日志 `normal=20->0`）。

## 6. 手动回归清单

1. 模块启用、作用域含快手、强停重开、清空日志、打开「详细日志」。
2. 搜索 `#Abracadabra`（ASCII，`input text` 可用）→ 切「视频」tag 上下滑 2-3 页：已赞视频消失；日志出现 `search filtered ... liked=N ... kw=#Abracadabra`。
3. 点进一条已赞视频取消点赞，再回来刷新搜索：刚才被隐藏的视频应出现（`liked` 数减少）。
4. 模块里关掉「搜索过滤已赞」（等 1 秒）刷新搜索：已赞视频重新出现。
5. 去广告：刷信息流 / 搜带广告词，确认 `ads removed=` 或 `search filtered ads=N adReasons={type:AD_PHOTO}`；没有广告卡时 `ads=0` 属正常。
6. 相关性：换一个长词（如 `红烧肉做法`）搜，看 `irrelevant=N` 是否删掉明显不相干结果、是否误杀（误杀可在模块关「关键词相关性过滤」）。
7. 屏蔽直播：刷首页信息流（发现/同城）与搜索结果，确认不再出现直播卡；日志出现 `feed filtered ... live=N` 或 `search filtered ... live=N`；在模块里关掉「屏蔽直播」后恢复。
8. 检查 `logcat -d -b crash | tail` 无 ksenhance 崩溃；列表无错位/空白页异常。
