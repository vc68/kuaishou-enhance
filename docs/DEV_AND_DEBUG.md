# 开发、部署与调试手册

## 1. 制作/构建环境

**Linux 构建（v1.2.0 起推荐）**：`build.sh`（bash）等价于 `build.ps1`，工具链解压在 `<workspace>/.cache/tools/`：
JDK 17（`jdk/jdk-17.0.21.1+2`）、build-tools 35（`bt/android-15`，解压后需 `chmod +x aapt2 zipalign d8 apksigner`）、platform android-35（`plat/android-35/android.jar`）。
没有这套工具链时直接跑 `tools/setup_linux_toolchain.sh <dest>` 一键下载（JDK17 / build-tools 35 / android-35 / jadx，地址与踩坑见 `docs/REVERSE_PLAYBOOK.md`）。
```bash
T=/home/l/WorkBuddy/2026-12-30-22-16-36/.cache/tools
JAVA_HOME=$T/jdk/jdk-17.0.21.1+2 ANDROID_BUILD_TOOLS=$T/bt/android-15 ANDROID_JAR=$T/plat/android-35/android.jar \
  ./build.sh   # 产物 dist/KsEnhance-1.2.0.apk（默认用仓库内 keystore/debug.keystore 签名）
```
> 签名说明：**统一用仓库内 `keystore/debug.keystore`**（证书 SHA-256 `04:5D:3D:79:…:2C`，密码 `android`），`build.sh` 与 `build.ps1` 默认都指向它；任何机器/任何 AI 构建出的包签名一致，可 `adb install -r` 直接覆盖升级。**不要重新生成 keystore**。只有 1.0/1.1（旧 Windows 密钥）→ 1.2.0 需要卸载重装；从 1.2.0 往后都兼容。原因与指纹见 `keystore/README.md`。

另外也可在 **Windows 工作站**上构建（PowerShell 版 `build.ps1`）：

| 工具 | 路径 |
|---|---|
| JDK 17 | `C:\devtools\jdk-17.0.20.1+1` |
| Android SDK build-tools 35.0.0 | `C:\devtools\android-sdk\build-tools\35.0.0`（aapt2 / d8.jar / zipalign / apksigner.jar） |
| Android platform | `C:\devtools\android-sdk\platforms\android-35\android.jar` |
| debug keystore | 仓库内 `keystore/debug.keystore`（alias `androiddebugkey`，store/key 密码 `android`；证书 SHA-256 `04:5D:3D:79:…:2C`）——别再用本机 `~/.android` 里的随机 key |
| adb | `D:\bx\platform-tools\adb.exe` |
| jadx（可选，反编译） | `D:\AndroidDev\dl\tools\jadx\bin\jadx.bat`（运行前设 `JAVA_HOME=C:\devtools\jdk-17.0.20.1+1`） |

本仓库工作目录在 Linux：`/home/l/WorkBuddy/2026-12-27-22-42-16/ks-enhance`。
把改动同步到 Windows 再构建：

```bash
# 在 Linux 上（~/.local/bin 里有 ssh/scp 包装脚本，强制 -F ~/.ssh/config）
scp -r ks-enhance win10:C:/Users/l/
ssh win10 'pwsh -NoProfile -ExecutionPolicy Bypass -File C:\Users\l\ks-enhance\build.ps1'
scp -q win10:C:/Users/l/ks-enhance/dist/KsEnhance-1.2.0.apk ks-enhance/dist/
```

`build.ps1` 流程：javac 编译 `stubs/` → javac 编译 `src/`（bootclasspath=android.jar，classpath=android.jar+stub）→ d8（min-api 28）→ aapt2 link（manifest + assets/xposed_init）→ ZipFile 塞入 classes.dex → zipalign → apksigner（v1+v2）→ verify。

## 2. 设备环境

- 设备：`192.168.2.107:5555`，联想 TB371FC 平板，Android 13（SDK 33），arm64，横屏 2944x1840。
- 已 root（Magisk），LSPosed 已装并启用本模块（作用域：快手 `com.smile.gifmaker`；极速版可选）。
- 快手：`com.smile.gifmaker` 14.8.40.50567（`versionCode=50567`，targetSdk 30）。

## 3. 安装与生效

```bash
ADB=/path/to/adb; D=192.168.2.107:5555
"$ADB" -s $D install -r dist/KsEnhance-1.2.0.apk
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
| `hooked player tracker: 3/3 [WaynePlayer KwaiMediaPlayer KsMediaPlayerImpl]` | 播放器跟踪 hook（手势用），`0/3` 说明类名变了 |
| `hooked Activity lifecycle (top activity tracker)` / `hooked Activity.dispatchTouchEvent (drag seek gesture)` | 拖动进度手势 hook 安装成功 |
| `hooked double-tap listeners: 8/8 [...]` | 双击快进/快退 hook（4 个 onDoubleTap + 4 个 bik.b 适配器）；变少说明快手改版换了双击入口类 |
| `gesture double-tap seek src=... dir=forward from=1234 to=6234 dur=30000 ratio=0.78` | 双击快进/快退真正触发（始终记录；`src` 显示命中的入口，如 `tapAdapter@...a1$a`；ratio=双击位置/屏宽） |
| `gesture double-tap side-hit but no seekable player: src=... active=.. dur=..` | 命中了侧边双击区域但当前没有可 seek 的播放器（直播/未就绪），限频 3 秒记一次 |
| `gesture drag start: pos=2160 dur=7300 wasPlaying=true` / `gesture drag end: commit=true target=2554 dur=7300 seeked=2554 resumed=1` | 横向拖动进度（始终记录）；正常应成对出现、`resumed=1`（拖动前在播放） |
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
9. **视频手势（v1.2.0 新增，v1.2.2 已真机验证通过）**：在信息流/详情页播放视频时：
   - 双击屏幕左侧 1/3：视频快退 5 秒（浮层「快退 5 秒 00:xx / 00:xx」），**不会**变红心/点赞；
   - 双击右侧 1/3：快进 5 秒；双击中间 1/3：仍然正常点赞；
   - 在画面中间横向拖动（左拖快退 / 右拖快进，拖满一屏 ≈ 整个视频时长）：拖动时画面跟手跳转、停止拖动后继续播放；
   - 回归原有手势：单击暂停/继续、长按 2 倍速、上下滑切换视频、双指缩放（图文）、底部进度条拖动都正常；
   - 日志出现 `hooked player tracker: 3/3`、`hooked Activity.dispatchTouchEvent`、`hooked double-tap listeners: 8/8`；拖动应成对出现 `gesture drag start` / `gesture drag end: commit=true ... resumed=1`，双击出现 `gesture double-tap seek src=...`；关掉模块里「快进 / 快退手势」后立即失效。
   - 已实测记录（2026-12-30）：9 次拖动全部 `commit=true / resumed=1`、4 次双击 `tapAdapter@...a1$a` 正常；浮层自动消失、无原横滑误触。
   - 若双击没反应：先看日志 `hooked double-tap listeners` 数量；若拖动没反应：看 `hooked player tracker` 与 `hooked Activity.dispatchTouchEvent`，把日志发开发者。
