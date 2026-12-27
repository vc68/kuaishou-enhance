package gkm;

import com.google.gson.JsonObject;
import com.kuaishou.gifshow.network.degrade.RequestTiming;
import com.kwai.feature.api.feed.misc.retrofit.response.TagCollectResponse;
import com.yxcorp.gifshow.model.response.SharePlatformDataResponse;
import com.yxcorp.gifshow.mortise.model.MortiseOriginalPageConfig;
import com.yxcorp.gifshow.mortise.model.MortisePageResponse;
import com.yxcorp.hotList.SearchHotResponse;
import com.yxcorp.plugin.search.entity.GrowthTaskStatus;
import com.yxcorp.plugin.search.entity.ResultHeadQueryResponse;
import com.yxcorp.plugin.search.entity.SearchItem;
import com.yxcorp.plugin.search.halfsize.tube.TubeFollowResponse;
import com.yxcorp.plugin.search.halfsize.tube.TubeResponse;
import com.yxcorp.plugin.search.response.BtnEventResponse;
import com.yxcorp.plugin.search.response.CouponResponse;
import com.yxcorp.plugin.search.response.PymkUserListResponse;
import com.yxcorp.plugin.search.response.RecoAfterPlayResponse;
import com.yxcorp.plugin.search.response.SearchResultResponse;
import com.yxcorp.plugin.search.response.SearchTVStationResponse;
import com.yxcorp.plugin.search.response.SearchTabPlayResponse;
import com.yxcorp.plugin.search.response.ZTPhotoListResponse;
import com.yxcorp.plugin.search.result.game.community.response.GameCommunityResponse;
import com.yxcorp.retrofit.model.ActionResponse;
import io.reactivex.Observable;
import java.util.Map;
import okhttp3.RequestBody;

/* compiled from: kSourceFile */
/* loaded from: C:\Users\l\c21.dex */
public interface x {
    @sjn.e
    @sjn.o("n/search/chunk/{path}")
    Observable<t4n.d<vzm.j>> A(@sjn.s("path") String str, @sjn.d Map<String, Object> map);

    @sjn.e
    @sjn.o("/rest/n/tube/serialPageData")
    Observable<t4n.d<TubeResponse>> B(@sjn.c("profileUserId") String str, @sjn.c("pcursor") String str2, @sjn.c("count") int i);

    @sjn.e
    @sjn.o("/rest/n/search/seen/delete")
    Observable<t4n.d<ActionResponse>> C(@sjn.c("keyword") String str, @sjn.c("photoId") String str2, @sjn.c("ussid") String str3);

    @sjn.e
    @sjn.o("n/search/community")
    Observable<t4n.d<GameCommunityResponse>> D(@sjn.d Map<String, Object> map);

    @sjn.e
    @sjn.o("n/search/mortise/music")
    Observable<t4n.d<MortisePageResponse>> E(@sjn.d Map<String, Object> map);

    @sjn.e
    @sjn.o("/rest/n/search/new/topList")
    Observable<t4n.d<ResultHeadQueryResponse>> F(@sjn.c("moduleType") int i, @sjn.c("ussid") String str);

    @sjn.e
    @sjn.o("/rest/n/search/trending/half/list")
    Observable<t4n.d<SearchHotResponse>> G(@sjn.c("ussid") String str, @sjn.c("trendingType") String str2, @sjn.c("location") String str3, @sjn.c("extParams") String str4);

    @sjn.e
    @sjn.o("n/search/innerStreamFeed")
    Observable<t4n.d<SearchResultResponse>> H(@sjn.d Map<String, Object> map);

    @sjn.e
    @sjn.o("n/search/mortise/kchat")
    Observable<t4n.d<JsonObject>> I(@sjn.d Map<String, Object> map);

    @sjn.e
    @sjn.o("n/search/tag/infoAndFeed")
    Observable<t4n.d<SearchResultResponse>> J(@sjn.d Map<String, Object> map);

    @sjn.e
    @sjn.o("n/search/screen/report")
    Observable<t4n.d<yzm.a>> K(@sjn.d Map<String, Object> map);

    @sjn.e
    @sjn.o("n/search/mortise/moreQuery/warmup")
    Observable<t4n.d<MortiseOriginalPageConfig>> L(@sjn.c("pageId") String str, @sjn.c("frameworkVersion") String str2, @sjn.c("pageParams") String str3, @sjn.c("extParams") String str4);

    @sjn.e
    @sjn.o("/rest/n/search/atmosphereEvent")
    Observable<t4n.d<BtnEventResponse>> M(@sjn.c("buttonId") String str, @sjn.c("deltaLikeCount") long j);

    @sjn.e
    @sjn.o("n/search/tag")
    Observable<t4n.d<SearchResultResponse>> N(@sjn.c("keyword") String str, @sjn.c("tagType") int i, @sjn.c("pcursor") String str2, @sjn.c("fromPage") int i2, @sjn.c("fromPageSessionId") String str3, @sjn.c("queryId") String str4, @sjn.c("requestTabId") String str5, @sjn.c("ussid") String str6, @sjn.c("extParams") String str7);

    @sjn.k({"Content-Type:application/octet-stream"})
    @sjn.o("n/search/log")
    Observable<t4n.d<ActionResponse>> O(@sjn.a RequestBody requestBody);

    @sjn.e
    @sjn.o("n/search/{path}")
    Observable<t4n.d<SearchResultResponse>> P(@sjn.s("path") String str, @sjn.d Map<String, Object> map);

    @sjn.e
    @sjn.o("/rest/n/search/getCoupon")
    Observable<t4n.d<CouponResponse>> Q(@sjn.c("couponExtParams") String str);

    @sjn.e
    @sjn.o("n/search/imGroup")
    Observable<t4n.d<SearchResultResponse>> R(@sjn.c("keyword") String str, @sjn.c("pcursor") String str2, @sjn.c("ussid") String str3, @sjn.c("fromPage") int i, @sjn.c("fromPageSessionId") String str4, @sjn.c("queryId") String str5, @sjn.c("requestTabId") String str6, @sjn.c("isRecoRequest") boolean z, @sjn.c("extParams") String str7);

    @sjn.e
    @sjn.o("n/search/community/topFeedViews")
    Observable<t4n.d<SearchResultResponse>> S(@sjn.d Map<String, Object> map);

    @sjn.e
    @sjn.o("n/user/recommend/stat")
    Observable<t4n.d<ActionResponse>> a(@sjn.c("data") String str);

    @sjn.e
    @sjn.o("n/search/user")
    Observable<t4n.d<SearchResultResponse>> c(@sjn.c("keyword") String str, @sjn.c("ussid") String str2, @sjn.c("pcursor") String str3, @sjn.c("pageSource") int i);

    @sjn.e
    @sjn.o("/rest/n/search/task/finish")
    Observable<t4n.d<GrowthTaskStatus>> d(@sjn.c("subBizId") int i, @sjn.c("query") String str);

    @sjn.e
    @sjn.o("/rest/n/search/tkTabData")
    Observable<t4n.d<SearchItem>> e(@sjn.c("id") String str, @sjn.c("ussid") String str2, @sjn.c("serverExtParams") String str3);

    @sjn.e
    @sjn.o("n/search/recoAfterPlay")
    Observable<t4n.d<SearchResultResponse>> f(@sjn.c("keyword") String str, @sjn.c("ussid") String str2, @sjn.c("fromPage") String str3, @sjn.c("fromPageSessionId") String str4, @sjn.c("extParams") String str5);

    @sjn.e
    @sjn.o("/rest/n/search/movieIp")
    Observable<t4n.d<SearchTVStationResponse>> g(@sjn.c("tabId") int i, @sjn.c("key") String str, @sjn.c("rank") int i2, @sjn.c("sessionId") String str2);

    @sjn.e
    @d4n.a
    @sjn.o("/rest/n/trending/list")
    Observable<t4n.d<com.yxcorp.plugin.search.kbox.tachikoma.title.d>> h(@sjn.c("trendingId") String str, @sjn.c("photoId") String str2, @sjn.c("source") String str3, @sjn.c("trendingListInfo") String str4, @sjn.c("trendingType") String str5, @sjn.c("isRisingTrending") String str6, @sjn.c("trendingSource") String str7, @sjn.c("photoIdList") String str8, @sjn.c("location") String str9);

    @sjn.e
    @sjn.o("/rest/n/search/buttonEvent")
    Observable<t4n.d<BtnEventResponse>> i(@sjn.c("eventType") int i, @sjn.c("event") int i2, @sjn.c("templateName") String str, @sjn.c("contentId") String str2, @sjn.c("optionId") String str3);

    @sjn.e
    @sjn.o("n/search/goods")
    Observable<t4n.d<SearchResultResponse>> j(@sjn.d Map<String, Object> map);

    @sjn.e
    @sjn.o("/rest/n/user/recommend/v3")
    Observable<t4n.d<PymkUserListResponse>> k(@sjn.c("recoPortal") int i, @sjn.c("profileUserId") String str, @sjn.x RequestTiming requestTiming, @sjn.c("pageRef") String str2);

    @sjn.e
    @sjn.o("/rest/n/search/seen/switch")
    Observable<t4n.d<ActionResponse>> l(@sjn.c("isOpen") boolean z, @sjn.c("ussid") String str);

    @sjn.e
    @sjn.o("/rest/n/search/buttonEvent")
    Observable<t4n.d<BtnEventResponse>> m(@sjn.c("eventType") int i, @sjn.c("event") int i2, @sjn.c("templateName") String str, @sjn.c("bizId") String str2, @sjn.c("visitorId") long j, @sjn.c("contentId") String str3);

    @sjn.e
    @sjn.o("/rest/n/ztPhoto/info")
    Observable<t4n.d<ZTPhotoListResponse>> n(@sjn.c("ztPhotoIds") String str);

    @sjn.e
    @sjn.o("n/search/recoAfterPlay")
    Observable<t4n.d<RecoAfterPlayResponse>> o(@sjn.c("keyword") String str, @sjn.c("itemId") String str2, @sjn.c("itemType") int i, @sjn.c("feedbackCount") int i2, @sjn.c("needPlayFeedback") boolean z, @sjn.c("ussid") String str3, @sjn.c("layout") int i3);

    @sjn.e
    @sjn.o("/rest/n/tag/unity/collect/delete")
    Observable<t4n.d<ActionResponse>> p(@sjn.c("tagId") String str, @sjn.c("tagType") int i);

    @sjn.e
    @sjn.o("n/search/mortise/kchat")
    Observable<t4n.d<MortisePageResponse>> q(@sjn.d Map<String, Object> map);

    @sjn.e
    @sjn.o("n/search/mortise/new")
    Observable<t4n.d<MortisePageResponse>> r(@sjn.d Map<String, Object> map);

    @sjn.e
    @sjn.o("n/search/pic/{path}")
    Observable<t4n.d<SearchResultResponse>> s(@sjn.s("path") String str, @sjn.d Map<String, Object> map);

    @sjn.e
    @sjn.o("n/share/shareTag/music")
    Observable<t4n.d<SharePlatformDataResponse>> shareMusicTag(@sjn.c("musicId") String str, @sjn.c("type") int i, @sjn.c("platform") String str2);

    @sjn.e
    @sjn.o("n/share/shareTag/text")
    Observable<t4n.d<SharePlatformDataResponse>> shareTextTag(@sjn.c("tagName") String str, @sjn.c("platform") String str2);

    @sjn.e
    @sjn.o("/rest/n/search/trending/half/search")
    Observable<t4n.d<SearchHotResponse>> t(@sjn.c("ussid") String str, @sjn.c("trendingType") String str2, @sjn.c("trendingId") String str3, @sjn.c("preTitle") String str4, @sjn.c("wordId") String str5, @sjn.c("location") String str6, @sjn.c("extParams") String str7);

    @sjn.e
    @sjn.o("/rest/n/search/feedback/event")
    Observable<t4n.d<Object>> u(@sjn.c("eventType") int i, @sjn.c("ussid") String str, @sjn.c("extParams") String str2);

    @sjn.e
    @sjn.o("n/search/mortise/{path}")
    Observable<t4n.d<JsonObject>> v(@sjn.s("path") String str, @sjn.d Map<String, Object> map);

    @sjn.e
    @sjn.o("/rest/n/search/subPoi")
    Observable<t4n.d<SearchTabPlayResponse>> w(@sjn.c("requestTabId") String str, @sjn.c("bizId") String str2, @sjn.c("templateName") String str3, @sjn.c("ussid") String str4, @sjn.c("extParams") String str5);

    @sjn.e
    @sjn.o("/rest/n/search/new/aiAsk")
    Observable<t4n.d<SearchResultResponse>> x(@sjn.d Map<String, Object> map);

    @sjn.e
    @sjn.o("/rest/n/tube/standard/serial/collect")
    Observable<t4n.d<TubeFollowResponse>> y(@sjn.c("serialId") String str, @sjn.c("serialType") int i, @sjn.c("collectType") int i2);

    @sjn.e
    @sjn.o("/rest/n/tag/unity/collect/add")
    Observable<t4n.d<TagCollectResponse>> z(@sjn.c("tagId") String str, @sjn.c("tagType") int i);
}
