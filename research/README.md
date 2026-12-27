# research/ —— 快手 14.8.40 反编译资料

> 快手 APK 本体（188MB）**不在仓库里**。需要重新分析时从设备拉取：
> `adb -s 192.168.2.107:5555 shell pm path com.smile.gifmaker` 找到 base.apk 路径，
> `adb -s 192.168.2.107:5555 pull <路径> ks.apk`，然后用 `tools/` 分析，**不要提交 APK/dex**。

## decompiled/（jadx 反编译节选，classes21.dex 为主）

| 文件 | 原始类 | 说明 |
|---|---|---|
| `SearchResultResponse.java` | `com.yxcorp.plugin.search.response.SearchResultResponse` | 搜索响应模型（`mNormalItems`、`mRecoItems`、`mAtmosFeedSearchItems`、`mTabEntities`…） |
| `BaseSearchResultResponse.java` | `...response.BaseSearchResultResponse` | `mNormalItems`（@SerializedName mixFeeds/feeds/…）、`mCursor`、`mUssid`、`mLlsid`、`mItems` |
| `SearchItem.java` | `com.yxcorp.plugin.search.entity.SearchItem` | 搜索卡片（`mItemType`、`mPhoto`、`mFeeds`、`mPhotos`、`mAdFeeds`、`mHasShowAdElement`、`mCommercialAdKBoxType`、`SearchItemType` 枚举含 AD_*） |
| `QPhoto.java` | `com.yxcorp.gifshow.entity.QPhoto` | 视频包装模型（`mEntity`、`isLiked()`、`isKLiked()`、`getAdvertisement()`、`isAd()`、`getCaption()`、`getPhotoId()`、`getPhotoMeta()`…） |
| `gkm_x.java` | `gkm.x` | 搜索 Retrofit 接口：`n/search/{path}` → `SearchResultResponse`；`n/search/chunk/{path}` → `vzm.j`；`n/search/innerStreamFeed`、`n/search/tag`、`n/search/user` 等 |
| `gkm_h.java` | `gkm.h` | 搜索请求参数 builder（`keyword/pcursor/ussid/fromPage/queryId/requestTabId/requestType/isRecoRequest/requestId/tagType/pageSource/pageType/pageSize/commentSource/subTabId/tabId/secondShard/extParams/perf_session_id`） |
| `SearchPage.java` | `com.yxcorp.plugin.search.SearchPage` | 搜索 tab 枚举：`AGGREGATE(new)`、`PHOTO(feed)`、`NEWEST`、`USER`、`LIVE`、`ATLAS`、`MUSIC`、`TAG`、`COMMODITY`、`GROUP(imGroup)`、`LANDING(landingPage)`… |
| `search_http_f.java` | `com.yxcorp.plugin.search.http.f` | 搜索页控制器：`B2()/D2()` 组参数（走 `gkm.h`）、`t3(map)` → `gkm.w.f(requestPath, map)`；`new/aiAsk` 在 `ContinueQaPageListSupport` |
| `vzm_j.java` | `vzm.j` | chunk 包装：`@c("data") SearchResultResponse mChunkResponse` |
| `t4n_d.java` | `t4n.d` | Retrofit 外层包装：`a`=T（真正响应）、`b/c/d/e/f/g/h/i/j/k/l/m/n/o/p` 元数据；**实测 converter 返回的就是它** |
| `SearchKeywordContext.java` | `...result.SearchKeywordContext` | `mMajorKeyword/mDisplayKeyword/mMinorKeyword/mDisableCorrection/mIsCorrectionWord` 等 |
| `SearchResultExtParams.java` | `...response.SearchResultExtParams` | 搜索扩展参数（`mCorrectKeyword`、`mAnchorFilterTypes`、`mCityFilterConfigList`、`mSecondShard`、`mSearchType` 等） |

注：快手类里大量 `com.kwai.robust.PatchProxy.apply*` 是热修复框架样板代码，可忽略；`@hq.c` 是快手对 Gson `@SerializedName` 的混淆/重命名形式。

## 其它关键发现（详见 docs/KUAISHOU_14.8.40_NOTES.md）

- 广告：`QPhoto.getAdvertisement() = mEntity.get("AD")`；`QPhoto.isAd()`；`com.kuaishou.android.model.ads.PhotoAdvertisement`、`com.kuaishou.android.model.mix.InStreamAdInfo`。
- 点赞：`PhotoMeta.mLiked`（int，1=已赞）；`QPhoto.isLiked()` → `e.a(mEntity, PhotoMeta.class, t5.b)`。
- 搜索请求无排序参数，排序/混排在服务端；综合 tab 为异构卡片流（视频/用户/直播/标签/KBox/广告/商品…）+ 推荐区。
- 搜索实际经过 `t4n.d` 包装；关键词在 `gkm.w.f(path,map)` 的 map 里（`keyword`、`pcursor`）。
