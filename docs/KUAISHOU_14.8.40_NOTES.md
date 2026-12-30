# 快手 14.8.40.50567 逆向笔记（搜索 / 广告 / 点赞字段）

设备：TB371FC（Android 13），快手 `com.smile.gifmaker` 14.8.40.50567（188MB base.apk，31 个 dex）。
工具：jadx 单类/全量反编译（`classes21.dex` = 搜索插件主要代码）、`tools/sig.py` 类签名转储。

## 1. 搜索网络链路

| 层 | 类/方法 | 说明 |
|---|---|---|
| Retrofit 接口 | `gkm.x`（classes21） | `@GET("n/search/{path}") Observable<t4n.d<SearchResultResponse>> P(String path, Map map)`；`@GET("n/search/chunk/{path}") ... A(...) -> vzm.j` |
| 请求实现 | `gkm.w.f(path, map)` → `b().P(path, map).map(new h4n.e())`；`h4n.e` 只是 `t4n.d.a()` 取包裹里的响应 |
| path 来源 | `com.yxcorp.plugin.search.SearchPage.getRequestPath()` | `AGGREGATE`→ 综合（"new"）；`PHOTO`→"feed"；`NEWEST`→"newest"→映射回 photo path；`USER`/`LIVE`/`ATLAS`/`MUSIC`/`TAG`/`COMMODITY`/`imGroup` 等 |
| 响应包裹 | `t4n.d<T>` | Retrofit 自定义外层 `{a:T, b:int, c/d/e:String, m:Response, o:JsonElement ...}` |
| 请求参数构造 | `gkm.h` builder → `d()` | 见下表 |
| 搜索页控制器 | `com.yxcorp.plugin.search.http.f` | 组 map → `t3(map)` → `gkm.w.f(requestPath, map)`；参数由 `k1n.h3.d(requestPath, map)` 等补充 |
| Gson 转换 | `retrofit2.converter.gson.GsonResponseBodyConverter`（classes22） | 标准 Retrofit Gson 转换器，所以 Hook `Gson.fromJson(JsonReader, Type)` 可拦截 |

### 1.1 主搜索请求参数（`gkm.h.d()` 全部 key）

`keyword`、`relatedTab`、`pcursor`、`ussid`、`fromPage`、`fromPageSessionId`、`queryId`、`requestTabId`、`requestType`、`isRecoRequest`、`requestId`、`tagType`、`pageSource`、`pageType`、`pageSize`、`commentSource`、`subTabId`、`tabId`、`secondShard`、`extParams`、`perf_session_id`。

- 没有 sort/order 参数：排序/筛选完全由服务端按 `path`（综合/视频/最新/用户…）+ `extParams` 决定。
- `extParams` 是一段 JSON（`k1n.o4.m(hashMap)`），不同页面/tab 透传筛选条件。
- `requestType`/`pageType`/`tabId` 决定服务端返回的卡片类型组合。
- 结果里还可能带：`mTabEntities`（tab 配置）、`mSubTabItems`、`mExtParams`（含 `mCorrectKeyword` 纠错词、`mAnchorFilterTypes`、`mCityFilterConfigList` 等筛选配置）、`mTotalFeedCount`、`mIsRecommendResult`、`mRecoItems`（推荐区）。

## 2. 搜索响应模型

```
com.yxcorp.plugin.search.response.SearchResultResponse
  extends BaseSearchResultResponse implements ... (implements f) {
    // BaseSearchResultResponse:
    @SerializedName("mixFeeds"|"feeds"|"musics"|"tags"|"users"|"imGroups") List<SearchItem> mNormalItems;
    @SerializedName("pcursor") String mCursor;
    String mUssid; String mLlsid; transient List<SearchItem> mItems;
    // SearchResultResponse:
    List<SearchItem> mRecoItems;            // recoMixFeeds/recoFeeds...
    List<SearchItem> mAtmosFeedSearchItems;
    List<SearchTabEntity> mTabEntities;     // tab 配置
    boolean mIsRecommendResult; int mTotalFeedCount; ...
    boolean hasAd(); // transient mHasAd
  }

vzm.j  // n/search/chunk/{path} 的流式 chunk 包装
  @c("data") SearchResultResponse mChunkResponse;
  @c("result") int mResultCode;
```

`SearchItem`（`com.yxcorp.plugin.search.entity.SearchItem extends SearchBaseItem`）：

- `@c("itemType") SearchItemType mItemType`
- `@c("feed") QPhoto mPhoto` —— 视频/单条结果主体
- `@c("feeds") List<QPhoto> mFeeds`、`@c("photos") List<QPhoto> mPhotos`、`@c("live") QPhoto mLivePhoto`
- `@c("adFeeds") List<QPhoto> mAdFeeds`
- `boolean mHasShowAdElement`、`CommercialKBoxUtils.AdKBoxType mCommercialAdKBoxType`、`ExtInfo.mSearchADCardType`（`getAdCardType()`）
- `mIsBrandSuper`、`mIsRecommendResult`、`mIsRecoItem`、`mIsPymk` …
- `getFirstPhoto()` / `getCurrentPhoto()` / `getFeeds()` / `getAdFeeds()` / `getKeyword()` / `getAuthorId()`

`SearchItemType` 关键值：`PHOTO(1,5)`、`ATLAS(1,11)`、`LIVE_STREAM(1,6)`、`USER(1,4)`、`KBOX(1,25)`、**广告类** `AD_PHOTO(1,28)`、`TYPE_AD_BRAND(1,34)`、`TYPE_AD_BRAND_LIVE(1,36)`、`TYPE_AD_COMMODITY(1,37)`、`TYPE_AD_USER_CARD(1,38)`、`TYPE_AD_KBOX_CARD(1,40)`；flag=2 的非结果卡片（`TAG`/`EMPTY`/`DIVIDER_LINE`/`TOPPING_FILTER`/`TOTAL_FEED_HEADER` 等）。

## 3. 点赞 / 广告判定（`QPhoto`，`com.yxcorp.gifshow.entity.QPhoto`）

- `QPhoto` 是包装器：`public BaseFeed mEntity`（`com.kwai.framework.model.feed.BaseFeed`，多实体容器）。
- 点赞：`isLiked()` / `isKLiked()` → `e.a(mEntity, PhotoMeta.class, t5.b)`；底层 `PhotoMeta.mLiked`（int，1=已赞）。
- 广告：`getAdvertisement()` → `(PhotoAdvertisementInterface) mEntity.get("AD")`；`isAd()` = `mEntity.get("AD") != null && !((iw.c) i6b...).k(getAdvertisement())`；另有 `getKPhotoAdvertisements()`、`getIsHardAd()`、`PhotoMeta.inStreamAdInfo`。
- 文案：`getCaption()`（CommonMeta.mCaption）；作者名 `getUserName()`；`getPhotoId()`。
- `com.kuaishou.android.model.ads.PhotoAdvertisement` / `PhotoAdvertisementInterface` 是广告实体，`com.kuaishou.android.model.mix.InStreamAdInfo` 是流内广告信息。

## 4. 为什么快手搜索“不准”

1. **综合 tab 不是纯视频列表**：`SearchResultResponse.mNormalItems` 是异构卡片流（视频 PHOTO、用户 USER、直播、标签 TAG、KBOX 知识卡/广告、品牌卡、商品…），`itemType` 决定渲染，结果页里还夹 `mRecoItems` 推荐区、`RECOMMEND_BANNER(103)` 等推荐 banner；用户搜视频时看到大量非视频/推广卡，主观上就“不是我想要的”。
2. **强个性化与推荐信号**：请求带 `isRecoRequest`、`ussid`、`queryId`、`perf_session_id`、`extParams`；响应带 `mIsRecommendResult`、`mRecoItems`、`recoPcursor`、`mRecommendType`、`mIsPymk`、`mIsRecoItem`。搜索排序并非纯文本相关性，混入了个性化/互动/时效/商业因子。
3. **商业广告混排**：`AD_*` 卡片、`mAdFeeds`、带 `AD` 实体的 QPhoto 直接排在结果流里；`mHasAd` 标记。
4. **纠错/改写**：`SearchResultExtParams.mCorrectKeyword`、`SearchKeywordContext.mIsCorrectionWord`、`mDisableCorrection` —— 搜错字时服务端返回纠错词以及纠错后的结果。
5. **客户端没有可调排序参数**：`gkm.h` 里只有 `pageSize`、`secondShard` 等，没有 sort/order；排序由服务端按 `path`+`extParams` 决定，“搜索增强”只能在客户端做后处理。

### 客户端能做的增强（本模块实现）

- 去广告（AD 卡 / 广告视频）；
- 过滤已赞视频；
- 关键词相关性过滤：用请求里的 `keyword` 对视频 `caption + 用户名` 做本地判定，剔除明显不相干项（宽松阈值，1/3 汉字命中即保留）；
- 同作者去重（可选）、命中词优先排序（可选）。

## 5. 反混淆备注

- 搜索插件在 `classes21.dex`（约 3700 类）；`gkm.h` 是请求参数 builder；`gkm.x` 是 Retrofit 接口；`SearchPage` 枚举含各 tab 的 `mTabType`/`mLogName`/`mTabId`。
- `gkm.w` 的 `f()/g()/e()/c()` 分别对应主搜索/aiAsk 等；`gkm.w.f(path,map)` 的响应经 `h4n.e` 解包。
- 快手类带 `PatchProxy.apply*`（Robust 热修复框架）样板代码，阅读时可忽略。


## 6. 实测修正（真机日志 2026-12-27）

- **Retrofit 实际返回类型是 `t4n.d` 包装**：`GsonResponseBodyConverter.convert` 的返回对象是 `t4n.d`（日志 `json type=t4n.d src=converter`），真正的 `SearchResultResponse` 在字段 `a` 里；Gson 的 `fromJson(JsonReader, Type)` 并不经过（标准 converter 用 `TypeAdapter.read`），所以必须 hook `GsonResponseBodyConverter.convert` 并剥 `t4n.d.a`（`vzm.j` 则看 `mChunkResponse`）。
- **关键词来源**：OkHttp `Request$Builder.build` 对搜索请求没抓到；改 hook `gkm.w.f(String path, Map map)`（以及 `g(String path, Map)`），before 里读 `map.get("keyword")` / `map.get("pcursor")`，日志已验证 `kw=#Abracadabra`。
- **避坑：`SearchItem.mCommercialAdKBoxType` 默认值是 `AdKBoxType.UNKNOWN`（非 null）**，不能以“非 null 即广告”判断；只有 `AD_CANAL_KBOX` / `AD_TK_KBOX` 才是广告 KBox。曾因此把整页 20 条结果全部当广告删掉（用户侧表现为“无相关内容”）。
- 实测过滤日志（搜索 `#Abracadabra`，视频 tag/综合）：
  `search filtered src=converter ads=0 liked=10 irrelevant=0 dup=0 normal=20->10 kw=#Abracadabra class=SearchResultResponse`
  连续 4 页分别删掉已赞 10 / 6+1 无关 / 6 / 4+3 无关，用户肉眼确认已赞视频不再出现。


## 7. 直播相关字段（v1.1.0 屏蔽直播）

- `QPhoto.isLiveStream()` = `mEntity instanceof com.kuaishou.android.model.feed.LiveStreamFeed`（信息流里的直播卡/直播入口预览都用它）；`QPhoto.getLivePreviewModel()`（`com.kuaishou.android.live.model.LivePreviewModel`）非空也视为直播预览；`getLiveStreamId()` / `getLiveStreamIdStr()` / `getLiveBizType()` / `getLiveMainType()` / `isCloseLive()` / `isLiveStreamClip()`（直播切片/回放）可作更细判据。
- 搜索里 `SearchItemType`：`LIVE_STREAM(1,6)`、`LIVE_RECORD_CARD(1,19)`（直播回放卡）、`TYPE_AD_BRAND_LIVE(1,36)`、`HOT_LIVE_ITEM(1,204)`、`TYPE_GOODS_LIVE_SLICE(1,39)`；`SearchItem.mLivePhoto`（`@c("live") QPhoto`）、`mIsFirstAutoPlayLiveItem`；`SearchResultResponse.mEntryLive`（`@c("entryLive") QPhoto`，直播入口，暂未处理）、`mHasLive`。
- 菜谱：主 feed / 搜索响应里的直播卡都是 `QPhoto`（`isLiveStream()` 真）或在 `SearchItem` 里带 `mPhoto`/`mLivePhoto` 的直播 QPhoto；通用路径 `filterDeep` 按 `QPhoto.isLiveStream()` 删列表元素（含"包装对象里直接持有 QPhoto 字段"的 wrapper 整项删除）。`isLiveStreamClip()`（普通视频形态的直播切片）不删，避免误伤。

## 8. 视频手势快进/快退（v1.2.0 新增；v1.2.2 真机验证通过，2026-12-30）

### 8.1 播放器

- 视频（信息流 / 详情页 / 搜索视频流）走 `com.kwai.video.wayne.player.main.IWaynePlayer`，实现是 `WaynePlayer`（classes9）。
- 详情/图片播放器的数据源 `com.kwai.components.playerkit.QPhotoPlayerKitDataSource`（classes3）持有 `x2.a<IWaynePlayer>`，
  `com.kwai.library.kwaiplayerkit...PlayModule` 也调 `IWaynePlayer.start/pause/seekTo`；内核是 `KwaiMediaPlayer` / `KsMediaPlayerImpl`。
- `WaynePlayer` 直接声明：`start()`、`pause()`、`stop()`、`seekTo(long)`、`getCurrentPosition()`、`isPlaying()`、`prepareAsync()`、`releaseAsync()`；
  `getDuration()`、`release()` 在其父类 `_1_AbstractMediaPlayerApiDelegate` 上（公开方法，反射 `getMethod` 可取）。
- `start()` 内部 `moveToState(..., PlayerState.Playing)`；`pause()` 只有当前状态 ∈ {Playing, Prepared, Preparing} 才生效；
  `seekTo(j)` 在 innerState 不是 Idle/Error/Released/Stopped 时会走 `super.seekTo`（Paused 状态也可 seek）。

### 8.2 双击点赞入口（hook 点）

14.8.40 里“双击点赞”由各版 Slide 触摸 presenter 的 `PhotosScaleHelpView$d.onDoubleTap(MotionEvent)` 触发：
循环调用 `st8.a` 监听器的 `x8(float x, float y)`（`x,y` 是相对视频 ScaleHelpView 的坐标）。

| 类 | 说明 |
|---|---|
| `com.yxcorp.gifshow.detail.slidev2.presenter.feature.t$e` | slidev2 presenter `t` 的手势内部类（`GestureBiz.VERTICAL_PHOTO`） |
| `xfh.g$h` | KMP Slide（`KmpSlideComp` 子类 `xfh.g`）的触摸 presenter；单击会发 `NASA_DETAIL_PLAY_PAUSE` |
| `lfh.r$b` | KMP Slide 另一套触摸 presenter（`lfh.r extends KmpSlideComp`） |
| `bif.a` | 旧版详情页双击点赞 Presenter（`PresenterV2`，`onDoubleTap(MotionEvent)` → `x8`） |

`st8.a` 的实现（`x8` 真正执行点赞）：`bif.a`、`com.yxcorp.gifshow.detail.slideplay.nasa.vm.presenter.a1`、`...m0`、
`...SlideClickTriggerRecommendPresenter$f`。`st8.b` 也是 `bif.a` 实现的接口（`onDoubleTap/onSingleTapUp/...`），未找到 invoke-interface 调用点。

### 8.3 触摸分发 & 长按 2 倍速

- 各 Activity 最终都走 `Activity.dispatchTouchEvent`：`HomeActivity`（classes10）→ `GifshowActivity`（classes24）→ `superDispatchTouchEvent` → `Activity.dispatchTouchEvent`；
  `PhotoDetailActivity`（classes13，extends `SlidePlayActivity`）同样 `super.dispatchTouchEvent`。
- 长按倍速：`com.yxcorp.gifshow.detail.slidev2.widget.PressControlSpeedFrameLayout`（extends `SlidePlayFrameLayout`）+
  `olh.f`（`PressControlSpeedHelper`，`GestureDetector.SimpleOnGestureListener.onLongPress`），日志 tag `PressControlSpeedHelper` / `LongPressChecker`。
- 拖动进度方案选择 `Activity.dispatchTouchEvent` 观察 + 命中横向拖动后补发 `ACTION_CANCEL`（否则已收到的 DOWN 会让快手自己的手势/ViewPager 残留状态）。

### 8.4 真机验证补充：信息流真正的双击点赞链路（v1.2.1/v1.2.2）

- 真机日志（v1.2.0）显示 4 个 `onDoubleTap` hook 全挂上了但信息流双击仍走点赞 → 说明信息流不是走 `PhotosScaleHelpView.d.onDoubleTap`。
- 用 `tools/findref.py ks.apk all '^Lbik/b;$' '^a$'` 反查 `bik.b.a` 的调用点（`gif/a`、`jjh/a7`、`jjh/b7`、`jjh/c7`、`jjh/e5`），再反编译 `gif.c` + `bik.a`（classes17）得到实际链路：

  ```
  ScaleHelpView（视频层）
    └─ bik.a  (classes17，自定义 GestureDetector 包装；gif.d / hhh.h 继承它)
         ├─ onDoubleTap(MotionEvent)  → c(ev, false, count)  → Set<bik.a.c>
         ├─ onSingleTapUp（连击分支） → c(ev, true, count)   → Set<bik.a.c>
         └─ onSingleTapConfirmed      → d(ev, true)         → Set<bik.a.e>（单击）
   gif.c (PresenterV2, ScaleHelpView id 2131308052)
     └─ 把 List<bik.b>（DI 名 "DETAIL_TAP_CLICK_ADAPTER"）包装成 bik.a.c：
          each bik.b.a(MotionEvent, boolean z, int count)
   bik.b 的实现（真正点赞）：
     bif/a$a                 → bif.a.x8(ev.getX(), ev.getY())（旧详情/信息流）
     nasa.vm.presenter.a1$a  → a1.x8(...)  ← 真机日志里命中的就是它（tapAdapter@...a1$a）
     nasa.vm.presenter.m0$a  → m0.x8(...)
     SlideClickTriggerRecommendPresenter$g
     hif/r$e 只重写 c()（长按），不用挂
  ```
- 结论：**双击要同时挂两套入口**：`onDoubleTap(MotionEvent)`（slidev2 / KMP 触摸 presenter / 旧 bif.a）和 `bik.b.a(MotionEvent, boolean, int)` 适配器（信息流实际链路）。区域判断用 `MotionEvent.getRawX()` 都对。
- 同一次双击会被回调多次（`onDoubleTap` 的 z=false,count=2，以及 UP 时连击分支的 z=true,count=3），用 `MotionEvent.getDownTime()` 去重，只 seek 一次，后续重复回调只 `setResult` 跳过点赞。
- 真机日志样例（v1.2.2，2026-12-30）：
  `gesture double-tap seek src=tapAdapter@com.yxcorp.gifshow.detail.slideplay.nasa.vm.presenter.a1$a dir=forward from=1139 to=6139 dur=7800 ratio=0.82`
  `gesture drag start: pos=3925 dur=7300 wasPlaying=true`
  `gesture drag end: commit=true target=4302 dur=7300 seeked=4302 resumed=1`
- 拖动踩坑（已在 v1.2.2 修复）：
  1) `startDrag` 忘了 `sState = STATE_DRAG` → MOVE 每次重进 `startDrag`、UP 落到 WATCH 分支直接被放行 → `finishDrag` 不执行（浮层不自动消失、不恢复播放、原横滑被触发）；
  2) 接管阈值设成 18dp > 系统 touchSlop → 快手原生横滑先开始（偶尔误触发）。改成 `touchSlop`、方向比 `|dx| > 1.15|dy|`，同一条 MOVE 事件我们先于 App 处理并补发 `ACTION_CANCEL` 即可稳定接管。
