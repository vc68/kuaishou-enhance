package com.yxcorp.plugin.search.response;

import com.google.gson.JsonObject;
import com.kwai.robust.PatchProxy;
import com.kwai.robust.PatchProxyResult;
import com.yxcorp.gifshow.entity.QPhoto;
import com.yxcorp.plugin.search.entity.SearchItem;
import com.yxcorp.plugin.search.entity.d;
import com.yxcorp.plugin.search.result.RelatedGoodsQueryTab;
import com.yxcorp.plugin.search.result.SearchTabEntity;
import com.yxcorp.plugin.search.result.SubTabItem;
import com.yxcorp.plugin.search.result.hashtag.entity.TagInfo;
import com.yxcorp.utility.TextUtils;
import fze.g;
import hq.c;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import k1n.o1;
import o5n.t;
import olm.i;
import qkm.e;
import qvm.f;

/* compiled from: kSourceFile */
/* loaded from: C:\Users\l\c21.dex */
public class SearchResultResponse extends BaseSearchResultResponse implements i<SearchItem>, f, e, x5n.a, g {

    @c("inquiryId")
    public String inquiryId;
    public transient boolean isRepeatSearch;
    public List<SearchItem> mAtmosFeedSearchItems;

    @c("searchChunkStatus")
    public int mChuckCode;
    public transient String mContinueQaClientRequestToken;

    @c("requestTabId")
    public String mCurTabSetId;

    @c("emptyContentShowMessage")
    public String mEmptyContentShowMessage;

    @c("emptyResultJumpUrl")
    public String mEmptyResultJumpUrl;

    @c("entryLive")
    public QPhoto mEntryLive;

    @c("extParams")
    public SearchResultExtParams mExtParams;
    public transient boolean mFirstNetDataNeedClear;
    public transient boolean mHasAd;
    public transient boolean mHasLive;
    public transient boolean mIsCache;

    @c("isRecommendResult")
    public boolean mIsRecommendResult;

    @c("isTopic")
    public boolean mIsTopic;

    @c("jumpToSlideMode")
    public boolean mJumpToSlideMode;
    public transient List<SearchItem> mKBoxItems;

    @c("mixAreaTitle")
    public String mMixAreaTitle;
    public transient JsonObject mOriginMortiseResponse;

    @c("pageStyle")
    public int mPageStyle;

    @c("authorName")
    public String mProfileAuthorName;

    @c("queryId")
    public String mQueryId;

    @c("recoAreaTitle")
    public String mRecoAreaTitle;

    @c("recoInterestFlag")
    public boolean mRecoInterestFlag;

    @c(alternate = {"recoFeeds", "recoMusics", "recoTags", "recoNewUsers", "recoGroups", "recoSeens"}, value = "recoMixFeeds")
    public List<SearchItem> mRecoItems;
    public RelatedGoodsQueryTab mRelatedGoodsQueryTab;

    @c("relatedGoodsQueryTab")
    public JsonObject mRelatedGoodsQueryTabJson;

    @c("requestId")
    public String mRequestId;

    @c("mapExtParams")
    public Map<String, String> mResponseMapExtParams;

    @c("result")
    public int mResult;

    @c("searchSource")
    public int mSearchSource;

    @c("relatedTabs")
    public List<SubTabItem> mSubTabItems;

    @c("tabs")
    public List<SearchTabEntity> mTabEntities;

    @c("tagInfo")
    public TagInfo mTagInfo;

    @c("totalFeedCount")
    public int mTotalFeedCount;

    @c("useCache")
    public boolean mUseCache;
    public transient int responseType;

    /* compiled from: kSourceFile */
    public interface a {
    }

    /* compiled from: kSourceFile */
    public interface b {
    }

    public Object getObjectByTag(String str) {
        Object applyOneRefs = PatchProxy.applyOneRefs(str, this, SearchResultResponse.class, "20");
        if (applyOneRefs != PatchProxyResult.class) {
            return applyOneRefs;
        }
        if (str.equals("provider")) {
            return new qvm.i();
        }
        return null;
    }

    public Map<Class, Object> getObjectsByTag(String str) {
        Class<SearchResultResponse> cls;
        qvm.i iVar;
        Object applyOneRefs = PatchProxy.applyOneRefs(str, this, SearchResultResponse.class, "21");
        if (applyOneRefs != PatchProxyResult.class) {
            return (Map) applyOneRefs;
        }
        HashMap hashMap = new HashMap();
        if (str.equals("provider")) {
            cls = SearchResultResponse.class;
            iVar = new qvm.i();
        } else {
            cls = SearchResultResponse.class;
            iVar = null;
        }
        hashMap.put(cls, iVar);
        return hashMap;
    }

    @Override // olm.i
    public String getInnerSessionId() {
        return this.mUssid;
    }

    @Override // qvm.f
    public boolean hasAd() {
        return this.mHasAd;
    }

    @Override // qvm.f
    public boolean hasLive() {
        return this.mHasLive;
    }

    @Override // qkm.e
    public boolean isCache() {
        return this.mIsCache;
    }

    @Override // qkm.e
    public boolean useCache() {
        return this.mUseCache;
    }

    public SearchResultResponse() {
        if (PatchProxy.applyVoid(this, SearchResultResponse.class, "1")) {
            return;
        }
        this.responseType = 0;
    }

    public void afterDeserialize() {
        JsonObject jsonObject;
        if (!PatchProxy.applyVoid(this, SearchResultResponse.class, "19") && (jsonObject = this.mRelatedGoodsQueryTabJson) != null) {
            this.mRelatedGoodsQueryTab = (RelatedGoodsQueryTab) wea.b.a.c(jsonObject, RelatedGoodsQueryTab.class);
        }
    }

    public SearchTabEntity getAddActivityTab() {
        SearchResultExtParams searchResultExtParams = this.mExtParams;
        if (searchResultExtParams != null) {
            return searchResultExtParams.mAddActivityTab;
        }
        return null;
    }

    public List<SearchItem> getAtmosFeedSearchItems() {
        Object apply = PatchProxy.apply(this, SearchResultResponse.class, "11");
        if (apply != PatchProxyResult.class) {
            return (List) apply;
        }
        SearchResultExtParams searchResultExtParams = this.mExtParams;
        if (searchResultExtParams != null && (searchResultExtParams.getAtmosphere() != null || this.mExtParams.mHasGradientBg)) {
            return null;
        }
        return this.mAtmosFeedSearchItems;
    }

    public int getEnterTabId() {
        SearchResultExtParams searchResultExtParams = this.mExtParams;
        if (searchResultExtParams != null) {
            return searchResultExtParams.mEnterTabId;
        }
        return -1;
    }

    public SearchResultExtParams getExtParams() {
        Object apply = PatchProxy.apply(this, SearchResultResponse.class, "16");
        if (apply != PatchProxyResult.class) {
            return (SearchResultExtParams) apply;
        }
        SearchResultExtParams searchResultExtParams = this.mExtParams;
        if (searchResultExtParams != null) {
            return searchResultExtParams;
        }
        return new SearchResultExtParams();
    }

    @Override // olm.i
    public int getInnerPrefetchNum() {
        int i;
        Object apply = PatchProxy.apply(this, SearchResultResponse.class, "15");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        SearchResultExtParams searchResultExtParams = this.mExtParams;
        if (searchResultExtParams == null || (i = searchResultExtParams.mInnerPrefetchNum) <= 0) {
            return o1.u();
        }
        return i;
    }

    public SearchItem getLastItem() {
        Object apply = PatchProxy.apply(this, SearchResultResponse.class, "10");
        if (apply != PatchProxyResult.class) {
            return (SearchItem) apply;
        }
        if (t.f(this.mNormalItems)) {
            return null;
        }
        return this.mNormalItems.get(r0.size() - 1);
    }

    public String getServerResultType() {
        SearchResultExtParams searchResultExtParams = this.mExtParams;
        if (searchResultExtParams == null) {
            return null;
        }
        return searchResultExtParams.mSearchResultType;
    }

    public boolean hasAtmosphereThemeOrKG() {
        Object apply = PatchProxy.apply(this, SearchResultResponse.class, "3");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        SearchResultExtParams searchResultExtParams = this.mExtParams;
        if (searchResultExtParams != null && (searchResultExtParams.getAtmosphere() != null || this.mExtParams.getKGAtmosphere() != null)) {
            return true;
        }
        return false;
    }

    public boolean hasFeedBackData() {
        Object apply = PatchProxy.apply(this, SearchResultResponse.class, "8");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        SearchResultExtParams searchResultExtParams = this.mExtParams;
        if (searchResultExtParams != null && !t.f(searchResultExtParams.mFeedbackItems)) {
            return true;
        }
        return false;
    }

    public boolean hasGradient() {
        Object apply = PatchProxy.apply(this, SearchResultResponse.class, "12");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        SearchResultExtParams searchResultExtParams = this.mExtParams;
        if (searchResultExtParams != null && (searchResultExtParams.getAtmosphere() != null || this.mExtParams.mHasGradientBg)) {
            return true;
        }
        return false;
    }

    public boolean isAtmosphereTheme() {
        Object apply = PatchProxy.apply(this, SearchResultResponse.class, "2");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        SearchResultExtParams searchResultExtParams = this.mExtParams;
        if (searchResultExtParams != null && searchResultExtParams.getAtmosphere() != null) {
            return true;
        }
        return false;
    }

    public boolean isChunkCode() {
        Object apply = PatchProxy.apply(this, SearchResultResponse.class, "6");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        if (!isChunkCode4() && !isChunkCode6()) {
            return false;
        }
        return true;
    }

    public boolean isChunkCode4() {
        if (this.mChuckCode == 4) {
            return true;
        }
        return false;
    }

    public boolean isChunkCode6() {
        if (this.mChuckCode == 6) {
            return true;
        }
        return false;
    }

    @Override // olm.i
    public boolean isDetailItemsEmpty() {
        Object apply = PatchProxy.apply(this, SearchResultResponse.class, "14");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return t.f(this.mNormalItems);
    }

    public boolean isFirstPageResponse() {
        Object apply = PatchProxy.apply(this, SearchResultResponse.class, "5");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        if (this.mChuckCode != 0 && !isChunkCode4()) {
            return false;
        }
        return true;
    }

    public boolean isPredict() {
        if (this.mChuckCode == 1) {
            return true;
        }
        return false;
    }

    public boolean isPredictFail() {
        if (this.mChuckCode == 3) {
            return true;
        }
        return false;
    }

    public boolean isPredictSuccess() {
        if (this.mChuckCode == 2) {
            return true;
        }
        return false;
    }

    public boolean isProfileHead() {
        Object apply = PatchProxy.apply(this, SearchResultResponse.class, "18");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        if (this.mTotalFeedCount > 0 && !TextUtils.x(this.mProfileAuthorName)) {
            return true;
        }
        return false;
    }

    public boolean isSecondShard() {
        SearchResultExtParams searchResultExtParams = this.mExtParams;
        if (searchResultExtParams != null && searchResultExtParams.mSecondShard) {
            return true;
        }
        return false;
    }

    public boolean hasPredict() {
        Object apply = PatchProxy.apply(this, SearchResultResponse.class, "7");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        if (!isPredict() && !isPredictSuccess() && !isPredictFail()) {
            return false;
        }
        return true;
    }

    public void clearTabsRedDot() {
        if (!PatchProxy.applyVoid(this, SearchResultResponse.class, "17") && !t.f(this.mTabEntities)) {
            for (SearchTabEntity searchTabEntity : this.mTabEntities) {
                if (searchTabEntity != null && searchTabEntity.mRedDotModel != null) {
                    searchTabEntity.mRedDotModel = null;
                }
            }
        }
    }

    @Override // olm.i
    public List<ktm.f> covertToDetailItems() {
        Object apply = PatchProxy.apply(this, SearchResultResponse.class, "13");
        if (apply != PatchProxyResult.class) {
            return (List) apply;
        }
        List<SearchItem> list = this.mNormalItems;
        Object applyOneRefs = PatchProxy.applyOneRefs(list, (Object) null, d.class, "45");
        if (applyOneRefs != PatchProxyResult.class) {
            return (List) applyOneRefs;
        }
        kotlin.jvm.internal.a.p(list, "items");
        List<ktm.f> list2 = d.g(list, null, null).p;
        kotlin.jvm.internal.a.o(list2, "mItems");
        return list2;
    }

    public long getFeedBackThreshold() {
        SearchResultExtParams searchResultExtParams;
        Object apply = PatchProxy.apply(this, SearchResultResponse.class, "9");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).longValue();
        }
        if (hasFeedBackData() && (searchResultExtParams = this.mExtParams) != null && searchResultExtParams.mFeedbackItems.get(0).mStrategyParams != null) {
            return this.mExtParams.mFeedbackItems.get(0).mStrategyParams.mThreshold;
        }
        return 1000L;
    }

    public boolean hasAladdin() {
        Object apply = PatchProxy.apply(this, SearchResultResponse.class, "4");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        if (t.f(this.mNormalItems)) {
            return false;
        }
        if (this.mNormalItems.get(0).mItemType != SearchItem.SearchItemType.KBOX && this.mNormalItems.get(0).mItemType != SearchItem.SearchItemType.TYPE_AD_BRAND && this.mNormalItems.get(0).mItemType != SearchItem.SearchItemType.TYPE_AD_BRAND_LIVE && this.mNormalItems.get(0).mItemType != SearchItem.SearchItemType.TYPE_AD_KBOX_CARD) {
            return false;
        }
        return true;
    }
}
