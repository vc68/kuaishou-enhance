# 迭代指南（代码地图 / 加功能 / 适配新版本）

## 源码地图

```
src/io/github/ksenhance/
├─ MainActivity.java        模块首页（8 个开关，纯原生控件无 androidx）
├─ LogActivity.java         查看/清空/复制日志
├─ AppPrefs.java            SharedPreferences 封装（模块 App 进程）
├─ ConfigProvider.java      content://io.github.ksenhance.config：get_config/log/get_logs/clear_logs
└─ hook/
   ├─ HookEntry.java        入口（assets/xposed_init 指向它）：装 Application.onCreate / Gson.fromJson /
   │                        GsonResponseBodyConverter.convert / okhttp3.Request$Builder.build / gkm.w.f|g 五个 hook
   ├─ HookConfig.java       跨进程读开关（800ms 缓存，默认值兜底）
   ├─ HookLog.java          logcat + 异步批量写 ContentProvider 日志
   ├─ Filter.java           全部过滤逻辑（反射工具、模型识别、搜索响应处理、相关性、通用广告递归）
   ├─ SeekGesture.java      视频手势快进/快退：双击 ±5s（hook 4 个 onDoubleTap 入口）+ 横向拖动进度
   │                        （hook Activity.dispatchTouchEvent + 向快手补发 ACTION_CANCEL）+ 浮层提示 + 前台 Activity 记录
   └─ PlayerTracker.java    播放器跟踪（WaynePlayer / KwaiMediaPlayer / KsMediaPlayerImpl 生命周期 hook，
                            反射 seekTo/getCurrentPosition/getDuration/isPlaying/pause/start）
```

## 数据流

```
快手上网请求（gkm.w.f(path,map) -> Retrofit -> GsonResponseBodyConverter）
   │  before: HookEntry#handleSearchRequestArgs -> Filter.onSearchRequest(path,map)
   │          -> sKeyword / pcursor（第一页清空去重集合）
   ▼
GsonResponseBodyConverter.convert 返回 t4n.d 或 vzm.j 或其它模型
   │  after: Filter.onResult(result,"converter")
   ├─ findSearchResponse(result) 剥 t4n.d.a / vzm.j.mChunkResponse
   │      └─ 找到 SearchResultResponse -> handleSearchResponse
   │           ├─ 广告: adReason / stripAdFromItem
   │           ├─ 直播: isLiveItem (LIVE_* 类型 / mPhoto / mLivePhoto / mFeeds[0] 是直播 QPhoto)
   │           ├─ 已赞: stripLikedFromItem (QPhoto.isLiked)
   │           ├─ 相关性: isRelevant(caption+userName, sKeyword)
   │           ├─ 去重: sSeenPhotoIds / sSeenAuthors
   │           └─ 命中排序: sortHitsFirst
   └─ 其它响应 -> filterDeep(doAds, doLive) 递归删 QPhoto 广告 / PhotoAdvertisement / InStreamAdInfo / 直播 QPhoto(isLiveStream)
```

## 加一个新开关（示例：只保留视频结果）

1. `AppPrefs.java`：加 `KEY_ONLY_VIDEO` 常量。
2. `ConfigProvider.java`：`get_config` 里加 `b.putBoolean("only_video", AppPrefs.getBool(ctx, KEY_ONLY_VIDEO, false));`。
3. `HookConfig.java`：加 `sOnlyVideo` 字段、`refresh()` 里读 `b.getBoolean("only_video", false)`、加 `public static boolean onlyVideo(){ ensure(); return sMaster && sOnlyVideo; }`。
4. `Filter.handleSearchResponse`：在 `mNormalItems` 循环里用 `HookConfig.onlyVideo()` 判断 `mItemType`（`PHOTO`/`ATLAS` 保留，flag=2 的布局项保留）。
5. `MainActivity.java`：`makeSwitch(...)` + 初始值 + 监听写 AppPrefs + `refreshState()` 加上显示。
6. 重新构建、安装、强停快手，看日志 `search filtered` 的某个计数是否变化。

## 视频手势速查（v1.2.0）

- 开关：`AppPrefs.KEY_GESTURE_SEEK` → `ConfigProvider` 的 `gesture_seek` → `HookConfig.gestureSeek()`（默认开，受总开关控制）。
- 双击分区比例：`SeekGesture.LEFT_RATIO / RIGHT_RATIO`（默认 0.35 / 0.65）；快进步长 `SEEK_STEP_MS = 5000`。
- 拖动灵敏度：`updateDrag` 里 `delta = dx / 屏宽 * 时长`（整屏 = 整个视频）；想更灵敏乘系数即可。
- 拖动生效纵向区域：`TOP_RATIO = 0.07`、`BOTTOM_RATIO = 0.82`（避开顶部 tab / 底部进度条和导航栏）。
- 双击入口（两条链路，共 8 个 hook，启动日志 `hooked double-tap listeners: 8/8`）：
  1. `SeekGesture.DOUBLE_TAP_CLASSES`：`onDoubleTap(MotionEvent)` —— `...slidev2.presenter.feature.t$e`、`xfh.g$h`、`lfh.r$b`、`bif.a`（共同点：内部遍历 `st8.a` 监听器调 `x8(x, y)` 点赞）；
  2. `SeekGesture.DOUBLE_TAP_ADAPTERS`：**信息流实际链路** `bik.b.a(MotionEvent, boolean, int)` —— `bif.a$a`、`nasa.a1$a`、`nasa.m0$a`、`SlideClickTriggerRecommendPresenter$g`（由 `bik.a`(GestureDetector) 双击回调，适配器里直接调点赞 presenter 的 `x8`）。
  同一次双击可能被回调多次（onDoubleTap + 连击分支），`handleDoubleTap` 用 `ev.getDownTime()` 去重：只 seek 一次。
- 拖动阈值/状态：接管阈值 `sDragStartSlop = touchSlop`（必须 ≤ 快手自己的横滑阈值，否则会先触发原生横滑）；`startDrag` 里必须立刻 `sState = STATE_DRAG`（否则松手不走 `finishDrag`，浮层不消失、不恢复播放），方向判断 `|dx| > 1.15|dy|`。
- 播放器类名：`PlayerTracker` 的 `CLS_WAYNE = com.kwai.video.wayne.player.main.WaynePlayer`。

## 常见改动点

- **新增广告判定**：改 `Filter.adReason(Object item)`（SearchItem）或 `Filter.isPhotoAd(Object photo)`（QPhoto），新条件返回一个原因字符串，日志 `adReasons={}` 会直接统计。
- **新增/收紧直播判定**：改 `Filter.isLivePhoto`（QPhoto）或 `Filter.isLiveItem`（SearchItem，`LIVE_ITEM_TYPES` 集合），通用路径在 `removeIfBlocked` 里统一删广告/直播。
- **改相关性阈值**：改 `Filter.isRelevant()`；测试词如 `红烧肉做法`（长词）、`猫咪`（两字）、英文词 `autumn`。可仿照已有开关加“严格模式”。
- **多抓一个关键词来源**：`Filter.onSearchRequest`（当前 `gkm.w.f/g`）之外，可在 `HookEntry` 加 hook `gkm.w` 的 `c`（`merchantSearchPicResult`）等，只需把 `map.get("keyword")` 交给 `onSearchRequest`。
- **过滤新响应模型**：先开详细日志，复现后看 `json type=<类名> src=converter` 找到新模型；用 `tools/sig.py` 看字段（`python tools/sig.py <apk> <dex> 'L...;'`），再在 `Filter.onResult` 里加分支。

## 适配快手新版本（升级后没效果时）

1. 从设备拉新 APK（不要提交进仓库）：
   ```bash
   adb -s 192.168.2.107:5555 shell pm path com.smile.gifmaker
   adb -s 192.168.2.107:5555 pull <base.apk 路径> ks-new.apk
   ```
2. 用 `tools/` 扫描（纯 Python，不依赖 jadx）：
   ```bash
   python tools/scan.py ks-new.apk str 'SearchResultResponse'
   python tools/scan.py ks-new.apk cls 'SearchResultResponse'
   python tools/annos.py ks-new.apk 'search'
   python tools/sig.py ks-new.apk classesN.dex 'Lcom/yxcorp/plugin/search/response/SearchResultResponse;'
   ```
   jadx 单类反编译：`JAVA_HOME=... jadx.bat -d out --single-class <类名> <classesN.dex>`（类在哪个 dex 先 grep 或 `dex.py classes`）。
3. 重点确认（按重要性）：
   - 搜索响应类是否还是 `com.yxcorp.plugin.search.response.SearchResultResponse`，字段是否还有 `mNormalItems` / `mUssid` / `mCursor`；`mItemType`、`mPhoto`、`mFeeds`、`mAdFeeds`、`mHasShowAdElement`、`mCommercialAdKBoxType` 是否还在（`Filter` 用字段名反射，改名需同步改）。
   - QPhoto（`com.yxcorp.gifshow.entity.QPhoto`）的 `isLiked()`、`getAdvertisement()`、`isAd()`、`getCaption()`、`getUserName()`、`getPhotoId()` 是否还在。
   - 搜索请求方法是否还是 `gkm.w.f(String, Map)` / `g.`（`gkm.w` 类名可能重新混淆；找 `SearchResultResponse` 的 Retrofit 调用链 `http.f.t3()` → `gkm.w.f`）。
   - `GsonResponseBodyConverter` 是否还是实际使用的 converter（看详细日志 `json type=` 的 src 与类型）。
4. 改 `Filter.java` 中对应魔法字符串（类名/字段名/方法名只有 `isSearchResponseClass`、`isPhotoObj`、`adReason`、`SearchResultResponse` 字段名等少数几处），重建、安装、强停、看日志验证。

## 日志驱动调试法

- 清空日志 → 复现一次 → `get_logs` → 看：
  - 没有 `module loaded`：作用域/强停问题；
  - 有 `hooked ... failed`：类名变了；
  - 没有 `search scan/filtered`：搜索响应没进 `onResult` 的搜索分支（看 `json type=` 新类型）；
  - `search filtered ... ads=N` 过大：看 `adReasons={}` 定位哪个条件误判；
  - `kw=` 为空：`gkm.w.f` 没命中或 keyword 不是 String。
- 改 `Filter` 时始终保留旧行为兜底（反射失败不抛异常、返回 false/保留原列表），避免整页被误删。
