# 快手净化（KsEnhance）— LSPosed 模块

面向 **快手 `com.smile.gifmaker` 14.8.40**（`14.8.40.50567`）的 LSPosed 模块，同时兼容快手极速版 `com.kuaishou.nebula`。

功能：

1. **去广告**：过滤信息流 / 搜索结果里的广告视频与广告卡片。
2. **屏蔽直播**：隐藏信息流 / 搜索结果里的直播卡片（正在直播、直播回放卡、热榜直播等）。
3. **搜索过滤已赞**：搜索结果里你已经点赞过的视频自动隐藏（不显示）。
4. **搜索增强**：按搜索词做本地相关性过滤（只剔除明显不相干的结果）、同作者去重（可选）、命中词优先排序（可选）。
5. **视频手势快进 / 快退**：
   - 双击屏幕**左侧 1/3**：快退 5 秒；双击屏幕**右侧 1/3**：快进 5 秒（中间 1/3 保留快手原来的双击点赞）；
   - 在视频画面上**左右拖动**：按拖动距离快速快进 / 快退（整屏宽度 ≈ 整个视频时长，拖动中暂停、松手恢复）；
   - 画面中央会短暂显示「快进 5 秒 00:15 / 00:35」这类提示浮层；竖直滑动、单击、长按 2 倍速等原有手势不受影响。
6. **日志**：模块内「查看运行日志」或 adb 读取，供 AI/开发者排查。

> 📦 **下载安装包**：[Releases 页面](https://github.com/vc68/kuaishou-enhance/releases/latest) → 下载 `KsEnhance-1.2.2.apk`（[直链](https://github.com/vc68/kuaishou-enhance/releases/download/v1.2.2/KsEnhance-1.2.2.apk)）。

> 「我 → 喜欢 / 赞过」等列表不会被过滤（只处理搜索结果响应）。

## 产物与目录

```
ks-enhance/
├─ dist/KsEnhance-1.2.2.apk      已签名安装包（debug 签名，仓库 keystore 签发）
├─ AGENTS.md                     ★ 给 AI / 接手开发者的入口（状态、命令、坑、待办）
├─ src/io/github/ksenhance/      模块源码（UI + Hook）
├─ stubs/                        仅编译用的旧版 Xposed API 桩（不打进 APK）
├─ build.sh                      Linux 构建脚本（bash：javac + d8 + aapt2 + zipalign + apksigner）
├─ build.ps1                     Windows 构建脚本（同上，PowerShell 版）
├─ keystore/debug.keystore       ★ 全仓库统一签名密钥（所有版本/所有机器/所有 AI 都用它，见 keystore/README.md）
├─ docs/
│  ├─ KUAISHOU_14.8.40_NOTES.md  快手 14.8.40 逆向结论（类/字段/接口/搜索参数/实测修正/手势播放器）
│  ├─ REVERSE_PLAYBOOK.md        ★ 逆向 & 开发 Playbook（v1.2.0 手势实战总结：定位方法、方案取舍、工具链、踩坑）
│  ├─ DEV_AND_DEBUG.md           构建、安装、日志、常见坑、回归清单
│  ├─ ITERATION_GUIDE.md         代码地图、加开关示例、适配新版本步骤
│  └─ testlogs/                  真机运行日志样例（过滤生效记录）
├─ research/
│  ├─ README.md                  反编译资料索引 + 如何从设备拉 APK 重新分析
│  └─ decompiled/                关键类反编译节选（SearchResultResponse/SearchItem/QPhoto/搜索接口等）
└─ tools/                        纯 Python APK 分析脚本（scan/annos/sig/findstr/dex/findref/list_methods…）+ setup_linux_toolchain.sh
```

> 快手 APK 本体不在仓库里（188MB，没必要）。要重新拆包时按 `research/README.md` 从设备拉取。

## 安装 & 启用

1. 安装 `dist/KsEnhance-1.2.2.apk`（adb：`adb -s 192.168.2.107:5555 install -r KsEnhance-1.2.2.apk`）。
   > **签名说明（重要）**：1.2.0 起统一使用仓库内 `keystore/debug.keystore` 签名（1.2.1/1.2.2 已按此直接覆盖安装验证通过），后续版本（包括任何 AI / 任何机器打的包）默认都用它，
   > **可以直接覆盖安装**，无需卸载、不会丢模块设置和 LSPosed 配置。
   > 只有 1.0.0/1.1.0 老包（Windows `%USERPROFILE%\.android\debug.keystore` 签名）与 1.2.0 不兼容：从 1.1.0 升到 1.2.0 时需先卸载旧版再装 1.2.0，并在 LSPosed 里重新启用模块、勾选作用域「快手」、强停快手重开。详见 `keystore/README.md`。
2. 打开 **LSPosed 管理器 → 模块 → 快手净化**，打开开关；点进去 **作用域勾选「快手」**（需要极速版再勾快手极速版）。
3. **强行停止快手**后重新打开（LSPosed 只在进程启动时注入模块）。
4. 打开「快手净化」App 可按需调整开关（约 1 秒内生效，不用重启快手）。

## 开关说明

| 开关 | 默认 | 说明 |
|---|---|---|
| 启用模块（总开关） | 开 | 关闭后全部功能不生效 |
| 去广告 | 开 | 移除信息流 / 搜索中的广告视频（`QPhoto.getAdvertisement()!=null`）与广告卡片（`AD_PHOTO`、`TYPE_AD_*`、`mAdFeeds`、`getAdCardType()` 非空等） |
| 屏蔽直播 | 开 | 移除列表里的直播 `QPhoto`（`isLiveStream()` 为真，即 `mEntity instanceof LiveStreamFeed`；或 `getLivePreviewModel()!=null`）以及搜索卡片类型 `LIVE_STREAM` / `HOT_LIVE_ITEM` / `LIVE_RECORD_CARD` / `TYPE_AD_BRAND_LIVE` |
| 搜索过滤已赞 | 开 | 搜索响应 `SearchResultResponse.mNormalItems` 等列表里，`QPhoto.isLiked()` 为真的视频整项移除；聚合卡片只删已赞的那条 |
| 关键词相关性过滤 | 开 | 用搜索词判断视频文案（caption + 作者名）是否明显不相干，明显不相干的隐藏；宽松策略（见下） |
| 同作者去重 | 关 | 同一页/翻页里同一作者只保留第一条视频（换关键词或回到第一页会重置） |
| 命中词优先排序 | 关 | 文案完整包含搜索词的视频排到本页最前（稳定排序） |
| 快进 / 快退手势 | 开 | 双击左侧 1/3 快退 5 秒、右侧 1/3 快进 5 秒（中间保留双击点赞）；视频画面上左右拖动按距离 seek（拖动中暂停、松手恢复） |
| 详细日志 | 关 | 记录搜索请求关键词、每次 `search scan/filtered`、识别到的响应类型（每种类型只记一次） |

相关性判定（`Filter.isRelevant`，宁可放过不误杀）：

- 归一化（小写、去标点空格）后文案包含完整关键词 → 保留；
- 多词关键词任一 token 出现 → 保留；
- 纯英文/数字：长度 ≥4 允许前/后缀 4 字符匹配，否则需完整出现；
- 含中文：关键词去掉停用字后，至少 **1/3 的汉字**出现在文案/作者名里 → 保留，否则判为不相干。

## 日志与排障

模块内：打开「快手净化」→「查看运行日志」（可刷新 / 清空 / 长按复制）。

adb（历史日志以文件为准，logcat 会被快手日志冲掉）：

```bash
ADB=/path/to/adb; D=192.168.2.107:5555
"$ADB" -s $D shell "logcat -d -s KsEnhance:I | tail -80"
"$ADB" -s $D shell "content call --uri content://io.github.ksenhance.config --method get_config"
"$ADB" -s $D shell "content call --uri content://io.github.ksenhance.config --method get_logs"
"$ADB" -s $D shell "content call --uri content://io.github.ksenhance.config --method clear_logs"
```

日志里会包含：

- `module loaded: pkg=... proc=...`、`application ready: ...`
- `hooked Gson.fromJson(JsonReader, Type)`、`hooked GsonResponseBodyConverter.convert`、`hooked okhttp3.Request$Builder.build`（哪一个安装失败会明确写 `failed`）
- `hooked player tracker: 3/3 [WaynePlayer KwaiMediaPlayer KsMediaPlayerImpl]`：播放器跟踪 hook
- `hooked Activity.dispatchTouchEvent (drag seek gesture)`、`hooked Activity lifecycle (top activity tracker)`：拖动进度所需的触摸/Activity hook
- `hooked double-tap listeners: 4/4 [com.yxcorp.gifshow.detail.slidev2.presenter.feature.t$e xfh.g$h lfh.r$b bif.a]`：双击快进/快退 hook（`4/4` 表示四个双击手势入口都挂上了；数量变少说明快手改版换了类名）
- `gesture double-tap seek dir=forward from=... to=... dur=... ratio=...` / `gesture drag start: ...` / `gesture drag end: ...`（详细日志：手势快进/快退实际触发）
- `search request keyword=... pcursor=... path=...`（详细日志）
- `search filtered src=converter ads=.. live=.. liked=.. irrelevant=.. dup=.. normal=A->B kw=... adReasons={...} class=...`（发生过滤时必记）
- `search scan src=converter ads=0 live=0 liked=0 items=N kw=... class=...`（详细日志：每个搜索响应都记）
- `feed filtered ads=N live=M src=converter type=...`（信息流 / 非搜索响应里删掉广告或直播时）
- `json type=xxx src=gson`（详细日志：每种响应类型只记一次，用来确认快手走的解析路径）

如果某个功能不生效，先看日志里有没有 `module loaded` / `hooked ...`：没有就是模块没注入（作用域/强停）；有 `hooked` 但没有 `search scan` 就是搜索没走 Gson 的标准路径或接口变了，把日志发给开发者即可定位。

## 实现原理（一句话版）

- Hook `retrofit2.converter.gson.GsonResponseBodyConverter.convert` 拿到已解析完成的响应对象（快手 Retrofit 实际返回 `t4n.d` 包装，`SearchResultResponse` 在其字段 `a`；`vzm.j` 看 `mChunkResponse`）；另加 `Gson.fromJson(JsonReader, Type)` 兜底。
- 搜索响应 `SearchResultResponse` / chunk 包装 `vzm.j{mChunkResponse}`：过滤 `mNormalItems`、`mAtmosFeedSearchItems`、`mRecoItems`、`mItems` 里的 `SearchItem`。
- 其他响应：`filterDeep` 递归（限深 5、限 4000 节点、跳过系统/三方类）删除列表里 `QPhoto` 广告（`getAdvertisement()!=null` / `isAd()`）、`PhotoAdvertisement` / `InStreamAdInfo`，以及直播 `QPhoto`（`isLiveStream()` / `getLivePreviewModel()!=null`）。搜索响应里直播卡片按 `mItemType ∈ LIVE_*` 或 `mPhoto/mLivePhoto/mFeeds[0]` 是直播 `QPhoto` 判定。
- 搜索关键词通过 hook 快手搜索请求方法 `gkm.w.f(path, map)` / `g.map` 的 `keyword` / `pcursor` 参数获取（OkHttp URL  Hook 保留为兜底），用于相关性判定、去重状态重置、命中排序。
- 开关/日志通道：模块 App `ContentProvider`（`content://io.github.ksenhance.config`）：`get_config` / `log` / `get_logs` / `clear_logs`，800ms 缓存。
- 视频手势快进/快退：
  - 播放器跟踪：hook `com.kwai.video.wayne.player.main.WaynePlayer` 的 `start/pause/stop/releaseAsync`（并挂内核 `KwaiMediaPlayer` / `KsMediaPlayerImpl` 兜底），记录当前活跃实例，通过反射调用 `seekTo(long)` / `getCurrentPosition()` / `getDuration()` / `isPlaying()` / `pause()` / `start()`；
  - 双击：hook 快手双击手势监听的 `onDoubleTap(MotionEvent)`（`slidev2.presenter.feature.t$e`、`xfh.g$h`、`lfh.r$b`、`bif.a`），按 `getRawX()/屏宽` 判定左 35% / 右 35%；命中则 `seekTo(±5000ms)` 并 `setResult` 跳过原方法（不会触发点赞），中间 30% 原样放行；
  - 拖动：hook `android.app.Activity.dispatchTouchEvent`，只观察 DOWN/MOVE；判定横向拖动后给快手补发 `ACTION_CANCEL` 取消其自身手势，再消费剩余事件，按 `dx/屏宽 × 时长` seek（拖动中 `pause()`、松手 `start()` 恢复），竖向滑动/点击/长按全部放行；仅在播放器所在页面、屏幕纵向 7%~82% 且当前有活跃视频时生效。

## 重新构建

```bash
# Linux（默认输出 dist/KsEnhance-1.2.2.apk）
JAVA_HOME=/path/to/jdk-17 \
ANDROID_BUILD_TOOLS=/path/to/build-tools/35.0.0 \
ANDROID_JAR=/path/to/platforms/android-35/android.jar \
./build.sh
```

```powershell
# Windows（路径可在 build.ps1 顶部改）
pwsh -NoProfile -ExecutionPolicy Bypass -File build.ps1
# 输出 dist\KsEnhance-1.2.2.apk
```

依赖：JDK 17、Android SDK build-tools 35.0.0、platforms/android-35；签名密钥**默认直接用仓库里的 `keystore/debug.keystore`**（alias `androiddebugkey`，store/key 密码 `android`，证书 SHA-256 `04:5D:3D:79:…:2C`），`build.sh` / `build.ps1` 都已指向它，**不要重新生成**（换钥匙 = 无法覆盖安装，详见 `keystore/README.md`）。

## 已知限制

- **开屏广告** 未处理（快手开屏广告是一套独立的 `com.kuaishou.commercial.splash` 流程，需要真机日志确认入口后再加）；本版去广告覆盖信息流与搜索结果内的广告视频/广告卡片。
- 搜索过滤发生在响应模型层：若整页结果全被过滤会变成空页，需要上滑加载下一页（不会死循环）。
- 相关性过滤是本地启发式，只剔除明显不相干的结果；若误杀可在模块里关掉，或把日志里的 `kw=` 和被误杀视频文案发给开发者调阈值。
- 只适配快手 14.8.40.x（类名/字段来自该版本静态逆向）；快手升级后若字段改名，日志会出现 `search scan ... items=0` 或不再出现 `search filtered`，需要按新版本重新核对字段。
- **视频手势（v1.2.0 新增，v1.2.1/v1.2.2 修复）已在真机验证（2026-12-30，TB371FC / 快手 14.8.40.50567）**：双击左右侧快退/快进 5 秒、中间双击点赞、横向拖动进度（含松手恢复播放、浮层自动消失、不误触发原横滑）均正常，日志核对 9 次拖动 + 4 次双击全部 `commit=true / resumed=1`。若以后快手升级后失效：先打开「详细日志」复现一次，看日志里是否有 `hooked double-tap listeners: 8/8`、`hooked player tracker: 3/3`、`hooked Activity.dispatchTouchEvent`，以及 `gesture double-tap seek src=...` / `gesture drag start/end` 行；把日志发给开发者即可定位（双击入口类名、播放器类名都是 14.8.40 混淆名，升级后可能需要更新 `SeekGesture` / `PlayerTracker` 里的类名）。
- 快手自身的长按 2 倍速、单击暂停/继续、上下滑切视频逻辑均保留；双击点赞只在屏幕中间 1/3 生效。
