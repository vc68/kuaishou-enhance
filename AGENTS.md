# AGENTS.md —— 给接手的 AI / 开发者

你在维护一个 **LSPosed（Xposed）模块「快手净化 / KsEnhance」**：面向快手 `com.smile.gifmaker` 14.8.40（`14.8.40.50567`），同时兼容极速版 `com.kuaishou.nebula`。功能：去广告、屏蔽直播、搜索结果过滤已赞视频、搜索增强（关键词相关性过滤 / 同作者去重 / 命中词优先排序）、视频手势快进快退（双击屏幕左侧快退 5 秒 / 右侧快进 5 秒 / 视频上左右拖动进度）、运行日志。模块内可逐项开关。

当前状态：**v1.2.2；「搜索过滤已赞」+「关键词相关性过滤」已真机日志验证**（`#Abracadabra`：4 页分别删掉已赞 10 / 6+1 无关 / 6 / 4+3 无关，用户肉眼确认已赞视频消失）。**去广告、屏蔽直播、去重、命中排序、极速版、话题 tab 尚未在真机验证**，按需补测（v1.1.0 新增屏蔽直播，待测）。**v1.2.0 新增「视频手势快进快退」已在真机验证通过**（v1.2.2，2026-12-30：双击左右侧 ±5 秒、中间点赞、横向拖动/松手恢复/浮层自动消失/不误触发原横滑均正常；日志 9 次拖动全部 `commit=true resumed=1`，4 次双击 `gesture double-tap seek src=tapAdapter@...a1$a`）。

## 先读哪些文件

| 需求 | 看这里 |
|---|---|
| 逆向结论（类 / 字段 / 接口 / 搜索参数 / 踩过的坑） | `docs/KUAISHOU_14.8.40_NOTES.md` |
| 构建、安装、看日志、常见坑、回归清单 | `docs/DEV_AND_DEBUG.md` |
| 代码地图 / 怎么加功能 / 适配新版本 | `docs/ITERATION_GUIDE.md` |
| **逆向方法论 / 本次手势功能怎么定位的 / 方案取舍 / 工具链与踩坑** | `docs/REVERSE_PLAYBOOK.md` |
| 真实运行日志样例（已验证过滤生效） | `docs/testlogs/2026-12-27-search-filter.log` |
| 关键类反编译节选（SearchResultResponse / SearchItem / QPhoto / 搜索接口 / SearchPage 等） | `research/decompiled/` |
| 纯 Python APK 静态分析脚本（扫类名/字符串/注解/签名/找字符串引用/**类→方法索引**/**找方法调用者**） | `tools/`（说明见 `tools/README.md`） |
| Linux 工具链一键准备（JDK17/build-tools35/android-35/jadx） | `tools/setup_linux_toolchain.sh` |
| 模块源码 | `src/io/github/ksenhance/`（入口 `hook/HookEntry.java`，核心 `hook/Filter.java`） |

## 核心设计（一句话版）

- Hook `retrofit2.converter.gson.GsonResponseBodyConverter.convert` 拿到解析后的响应；**快手 Retrofit 返回 `t4n.d` 包装，`SearchResultResponse` 在 `t4n.d.a`**，`vzm.j` chunk 看 `mChunkResponse`。
- 搜索响应：原地过滤 `BaseSearchResultResponse.mNormalItems`（主结果，全功能）以及 `mRecoItems` / `mAtmosFeedSearchItems` / `mItems`（仅广告+已赞）。
  - 广告判定 `adReason(SearchItem)`：`mItemType ∈ AD_*`、`mAdFeeds` 非空、`mHasShowAdElement`、`mCommercialAdKBoxType` 非 UNKNOWN 且非 null、`getAdCardType()` 非空、`mPhoto` 的 `QPhoto.getAdvertisement()!=null`。
  - 已赞判定 `QPhoto.isLiked()`（底层 `PhotoMeta.mLiked==1`）。
  - 相关性：`Filter.isRelevant(caption+userName, keyword)`，宽松策略（中文去停用字后 ≥1/3 汉字命中才保留）。
- 关键词来源：hook `gkm.w.f(String path, Map map)` / `g.map` 的 before，读 `map.get("keyword")` / `pcursor`（`pcursor` 空=第一页，重置去重集合）。OkHttp `Request$Builder.build` hook 保留为兜底（实测没抓到搜索请求）。
- 非搜索响应：`filterDeep(root, doAds, doLive)` 递归（限深 5、限 4000 节点，深层每项用 `removeIfBlocked`）删列表里 `QPhoto` 广告（`getAdvertisement()!=null || isAd()`）、`PhotoAdvertisement` / `InStreamAdInfo`，以及直播 `QPhoto`（`isLiveStream()` 即 `mEntity instanceof LiveStreamFeed`，或 `getLivePreviewModel()!=null`）；搜索响应里直播卡片按 `isLiveItem`：`mItemType ∈ {LIVE_STREAM, HOT_LIVE_ITEM, LIVE_RECORD_CARD, TYPE_AD_BRAND_LIVE}` 或 `mPhoto/mLivePhoto/mFeeds[0]` 是直播 `QPhoto`。
- 屏蔽直播开关 key：`block_live`（默认开）；日志 `search filtered ... live=N` / `feed filtered ads=.. live=..`。
- 开关/日志：模块 App `ContentProvider` `content://io.github.ksenhance.config`：`get_config` / `log` / `get_logs` / `clear_logs`，800ms 缓存。
- 视频手势（v1.2.0 新增，v1.2.1/v1.2.2 修复，已真机验证；`SeekGesture` + `PlayerTracker`）：
  - 播放器跟踪：hook `com.kwai.video.wayne.player.main.WaynePlayer` 的 `start/pause/stop/releaseAsync`（兜底 `KwaiMediaPlayer` / `KsMediaPlayerImpl`），`seekTo(long)` / `getCurrentPosition()` / `getDuration()` / `isPlaying()` / `pause()` / `start()` 全部反射调用；只跟踪最近一次 `start()` 且未 `stop/release` 的实例，绑定前台 Activity。
  - 双击 ±5 秒（**两条链路都挂，共 8 个 hook 点，启动日志 `hooked double-tap listeners: 8/8 [...]`**）：
    1) 直接 `onDoubleTap(MotionEvent)`：`com.yxcorp.gifshow.detail.slidev2.presenter.feature.t$e`、`xfh.g$h`、`lfh.r$b`、`bif.a`；
    2) **信息流实际走的链路**：`bik.a`(GestureDetector 包装) 双击 → `bik.b.a(MotionEvent, boolean, int)` 点击适配器 → `x8()` 点赞。 hook 5 个适配器实现类：`bif.a$a`、`com.yxcorp.gifshow.detail.slideplay.nasa.vm.presenter.a1$a`、`...m0$a`、`...SlideClickTriggerRecommendPresenter$g`（`hif.r$e` 只重写 `c` 不重写 `a`，不用挂）。
    区域按 `(rawX-窗口x)/窗宽`：<0.35 快退、>0.65 快进（`seekTo(clamp(pos±5000))` 后 `setResult` 跳过原点赞）；中间 0.35~0.65 放行保留双击点赞。同一次双击可能被回调多次（onDoubleTap + 连击分支），按 `ev.getDownTime()` 去重：只 seek 一次、后续重复回调只跳过点赞。
  - 拖动进度：hook `android.app.Activity.dispatchTouchEvent`（`Activity.class`）；DOWN 观察，MOVE 超过 **touchSlop**（不能设得比 App 的横滑阈值大，否则偶尔会先触发快手原生横滑）且 `|dx|>1.15|dy|` 且按住 ≤ longPressTimeout+50ms 时**先把状态切到 DRAG**，再给快手补发 `ACTION_CANCEL`（ThreadLocal BYPASS 走正常 dispatch）、暂停播放器、按 `dx/屏宽 × 时长` 节流 `seekTo`；UP 时 seek 终值、`start()` 恢复、浮层 450ms 后自动隐藏。纵向滑动/单击/长按/双指全部放行；仅纵向 7%~82% 区域、当前 Activity 有活跃播放器时生效。
  - 浮层：往 `android.R.id.content` 里加临时 TextView 显示「快进 5 秒 00:15 / 00:35」。
  - 日志（始终记录）：`gesture drag start: pos=.. dur=.. wasPlaying=..`、`gesture drag end: commit=.. target=.. seeked=.. resumed=..`、`gesture double-tap seek src=.. dir=.. from=.. to=.. dur=.. ratio=..`；侧边双击但无可 seek 播放器时限频记 `gesture double-tap side-hit but no seekable player`。
  - HookLog 会把 `Application.onCreate` 之前的 `module loaded` / `hooked ...` 日志缓存起来，init 后补写进日志文件（以前只进 logcat 会被冲掉）。

## 常用命令

```bash
# 构建（Linux 本机，build.sh；工具链解压在 <workspace>/.cache/tools）
JAVA_HOME=<...>/jdk-17 ANDROID_BUILD_TOOLS=<...>/build-tools/35.0.0 ANDROID_JAR=<...>/android-35/android.jar ./build.sh
# 产物 dist/KsEnhance-1.2.0.apk
# Windows 也可：pwsh -NoProfile -ExecutionPolicy Bypass -File build.ps1

# 安装 + 强停快手（adb 在 Windows：D:\bx\platform-tools\adb.exe；设备 192.168.2.107:5555）
adb connect 192.168.2.107:5555
adb -s 192.168.2.107:5555 install -r dist/KsEnhance-1.2.0.apk
adb -s 192.168.2.107:5555 shell "am force-stop com.smile.gifmaker"

# 读日志（历史以文件为准，logcat 会被快手日志冲掉）
adb -s 192.168.2.107:5555 shell "content call --uri content://io.github.ksenhance.config --method get_logs"
adb -s 192.168.2.107:5555 shell "content call --uri content://io.github.ksenhance.config --method clear_logs"
adb -s 192.168.2.107:5555 shell "logcat -d -s KsEnhance:I | tail -50"
adb -s 192.168.2.107:5555 shell "content call --uri content://io.github.ksenhance.config --method get_config"
```

（Linux Mint 上通过 `ssh win10 '<PowerShell 命令>'` 在 Windows 上执行 adb/pwsh；本机无 git/java/adb。）

## 硬性约束 / 踩过的坑

1. **不要把快手 APK / dex 提交进仓库**（188MB）。需要重新分析时按 `research/README.md` 从设备拉 `base.apk`，用 `tools/` 扫，不要提交。
2. **`t4n.d` 包装**：`GsonResponseBodyConverter.convert` 的返回类型是 `t4n.d`（字段 `a` 才是真正响应）；标准 Retrofit converter 用 `TypeAdapter.read(JsonReader)`，**不会调用 `Gson.fromJson`**，所以 `Gson.fromJson` hook 实测从未命中；搜索过滤必须靠 converter hook + 剥 `t4n.d.a`。
3. **`SearchItem.mCommercialAdKBoxType` 默认值是 `AdKBoxType.UNKNOWN`（非 null）**：不能用“非 null 即广告”，否则整页 20 条全被当广告删光，用户看到“无相关内容”。只有 `AD_CANAL_KBOX` / `AD_TK_KBOX` 才算广告。
4. **改完必须重装 + 强停快手**：LSPosed 只在进程启动注入；重装后 LSPosed 的启用/作用域配置保留，不用重新勾。
5. **Xposed 桩签名**：`XposedBridge.hookAllMethods` 返回 `Set<XC_MethodHook.Unhook>`，写错运行期 `NoSuchMethodError` 全部 hook 静默失效。
5.1 **APK 签名密钥（硬性约束）**：一律用仓库内 `keystore/debug.keystore`（alias `androiddebugkey`，密码 `android`，证书 SHA-256 `04:5D:3D:79:…:2C`）；`build.sh` / `build.ps1` 已默认指向它。**严禁重新生成/更换 keystore**——Android 要求同包名同签名才能覆盖安装，换钥匙用户就必须卸载重装（还会丢 LSPosed 启用/作用域/模块设置）。`v1.2.0`（含 GitHub Release 资产）就是这把钥匙签的。细节见 `keystore/README.md`。
6. 调试时先打开模块里的「详细日志」（debug=true），日志会有 `json type=... src=...`、`search request keyword=...`、`search scan ...`、`search filtered ... adReasons={...}`。
7. 过滤是幂等的：同一响应可能被 converter hook 调两次，`Filter` 用 `sLastHandled` 2 秒内同对象去重；去重集合（同作者/同 photoId）在关键词变化或 `pcursor` 为空时清空。
8. `filterDeep` 不要在 `SearchResultResponse` 上直接跑（走搜索分支）；搜索项内的广告/直播用 `adReason` / `isLiveItem` / `stripAdFromItem`，不要混用。

## 待办 / 迭代建议

- **验证去广告**：现有日志 `ads=0` 只是那几页没广告。刷信息流/搜带广告词，确认日志出现 `search filtered ads=N adReasons={...}` 或 `ads removed=N src=converter type=...`；如广告没被去干净，看 `adReasons` 和 `json type=` 找广告所在模型。
- **屏蔽直播（v1.1.0 新增）**：需真机验证信息流/搜索里的直播卡是否被清掉；日志看 `feed filtered ... live=N` / `search filtered ... live=N`。若还有漏网直播，先看它是不是非 `QPhoto` 的独立卡片（`json type=` / `adReasons` 思路排查）。`SearchResultResponse.mEntryLive`（直播入口字段）暂未置空。
- **开屏广告**（`com.kuaishou.commercial.splash` 一整套混淆类）尚未处理，需要真机日志/反编译确认入口后再加。
- **话题 tab / 综合 tab**：`SearchResultResponse` 同模型，理论上已覆盖；如某 tab 无过滤日志，查它的接口是否不是 `SearchResultResponse`（看 `json type=`）。
- **严格相关性模式**：当前 `isRelevant` 宽松防误杀；若要更准可加开关（如 bigram 覆盖率阈值），改 `Filter.isRelevant`。
- **搜索请求 hook 版本适配**：`gkm.w.f/g` 是 14.8.40 混淆名，升级后可能变化；日志 `search request keyword=` 消失即需重新定位（`research/decompiled/search_http_f.java` 里 `t3()` 调 `gkm.w.f(requestPath, map)`；`gkm.x` 是 Retrofit 接口）。
- 去重 / 命中排序 / 极速版 / 同名 tab 过滤等开关默认关或未实测。
- **视频手势（v1.2.2 已真机验证；快手升级后若失效再按此排查）**：看日志 `hooked double-tap listeners: 8/8`、`hooked player tracker: 3/3`、`hooked Activity.dispatchTouchEvent`；双击没反应/仍点赞 → 重新找双击入口（`python tools/findref.py ks.apk all '^Lbik/b;$' '^a$'`、`findref.py ... '^Lst8/a;$' '^x8$'`）；拖动没反应 → 看 `gesture drag start/end` 是否有、`dur` 是否合理。

## 版本

- v1.0.0（2026-12-27）：首个可用版；修复 `t4n.d` 拆包、关键词来源、`AdKBoxType.UNKNOWN` 误判；真机验证搜索已赞过滤 + 相关性过滤。
- v1.1.0（2026-12-28）：新增「屏蔽直播」（信息流/搜索直播卡片过滤 + 开关 `block_live` + 日志 `live=`）。
- v1.2.0（2026-12-30）：新增「视频手势快进快退」（`SeekGesture` / `PlayerTracker`，开关 `gesture_seek` 默认开；双击左侧/右侧 1/3 快退/快进 5 秒、中间保留双击点赞；视频上横向拖动 seek；浮层提示）；新增 Linux `build.sh`。
- v1.2.1（2026-12-30）：修复双击仍点赞 —— 补挂信息流真实的 `bik.b` 点击适配器链路（`bif.a$a` / `nasa.a1$a` / `nasa.m0$a` / `SlideClickTrigger...$g`），按 downTime 去重；HookLog 补写启动期日志。真机验证双击生效。
- v1.2.2（2026-12-30）：修复拖动两个 bug —— ①`startDrag` 忘了 `sState = STATE_DRAG`，导致松手不走 `finishDrag`（浮层不自动消失、不恢复播放、MOVE 反复重进 startDrag）；②接管阈值从 18dp 降为 `touchSlop` 并放宽方向比（`|dx|>1.15|dy|`），避免快手原生横滑抢先触发。真机验证拖动/双击全部正常。
