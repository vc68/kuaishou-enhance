package com.yxcorp.plugin.search.response;

import android.text.TextUtils;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.kuaishou.growth.pendant.model.AnswerWidgetParam;
import com.kwai.robust.PatchProxy;
import com.kwai.robust.PatchProxyResult;
import com.search.common.entity.TrendingItem;
import com.yxcorp.gifshow.model.CDNUrl;
import com.yxcorp.gifshow.model.SimpleMagicFace;
import com.yxcorp.plugin.search.entity.HotSpotPushGuideConfig;
import com.yxcorp.plugin.search.entity.SearchFilter;
import com.yxcorp.plugin.search.entity.SearchHashTagTopRightConfig;
import com.yxcorp.plugin.search.entity.SearchMultiFilter;
import com.yxcorp.plugin.search.entity.SearchTabCardRelation;
import com.yxcorp.plugin.search.entity.SearchTaskParam;
import com.yxcorp.plugin.search.entity.TabColorConfig;
import com.yxcorp.plugin.search.entity.TopHint;
import com.yxcorp.plugin.search.entity.widget.WidgetInstallDialogConfig;
import com.yxcorp.plugin.search.ext.commodity.SearchReceiveCouponInfo;
import com.yxcorp.plugin.search.filter.SearchGeneralFilterItemModel;
import com.yxcorp.plugin.search.kbox.atmosphere.SearchAtmosphereData;
import com.yxcorp.plugin.search.kbox.atmosphere.SearchAtmosphereResource;
import com.yxcorp.plugin.search.kbox.atmosphere.SearchEffectResource;
import com.yxcorp.plugin.search.mixfeed.relationsearch.RelationSearchEntity;
import com.yxcorp.plugin.search.result.SearchSecondFilter;
import com.yxcorp.plugin.search.result.SearchTabEntity;
import com.yxcorp.plugin.search.result.hashtag.entity.ShootButtonConfig;
import com.yxcorp.plugin.search.result.hashtag.entity.ShootParam;
import com.yxcorp.plugin.search.result.hashtag.entity.StrongRelatedUser;
import com.yxcorp.plugin.search.result.skyredpocket.model.SearchSkyFallInfo;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import o5n.j;
import o5n.t;

/* compiled from: kSourceFile */
/* loaded from: C:\Users\l\c21.dex */
public class SearchResultExtParams implements Serializable, x5n.a {
    public static final long serialVersionUID = -8899645117340400822L;

    @hq.c("aiAskMode")
    public int aiAskMode;

    @hq.c("innerStreamAutoPlay")
    public boolean innerStreamAutoPlay;

    @hq.c("inquiryId")
    public String inquiryId;

    @hq.c("dynamicShard")
    public boolean isDynamicShard;

    @hq.c("isOpenTab")
    public int isOpenTab;

    @hq.c("activityEndTime")
    public long mActivityEndTime;

    @hq.c("activityId")
    public String mActivityId;

    @hq.c("acticityTabRsModel")
    public RelationSearchEntity mActivityRSModuleResource;

    @hq.c("presets")
    public List<TrendingItem> mActivityTabTrendingItem;

    @hq.c("addActivityTab")
    public SearchTabEntity mAddActivityTab;

    @hq.c("aiInfo")
    public AiInfo mAiInfo;

    @hq.c("anchorFilterTypes")
    public List<String> mAnchorFilterTypes;

    @hq.c("atmosphereData")
    public SearchAtmosphereData mAtmosphereData;

    @hq.c("livePendantResource")
    public String mAvatarMaskUrl;

    @hq.c("bambooPromotionSchema")
    public String mBambooPromotionSchema;

    @hq.c("bottomBoxRs")
    public List<d> mBottomBoxRsList;

    @hq.c("bottomSearchBar")
    public int mBottomSearchBar;

    @hq.c("chatFlag")
    public Boolean mChatFlag;

    @hq.c("cityFilterModels")
    public List<SearchFilter> mCityFilterConfigList;

    @hq.c("cnyEnterResUrl")
    public String mCnyEnterResUrl;

    @hq.c("cnyStayResUrl")
    public String mCnyStayResUrl;

    @hq.c("cnyToast")
    public String mCnyToastTitle;

    @hq.c("commodityCouponLineInfo")
    public JsonObject mCommodityCouponLineInfo;

    @hq.c("couponV2")
    public JsonObject mCommodityCouponLineInfoV2;

    @hq.c("correctKeyword")
    public String mCorrectKeyword;

    @hq.c("couponExtParams")
    public String mCouponExtParams;

    @hq.c("couponLineInfo")
    public SearchReceiveCouponInfo mCouponLineInfo;

    @hq.c("couponToast")
    public String mCouponToast;

    @hq.c("couponType")
    public int mCouponType;

    @hq.c("defaultGoodsLayout")
    public int mDefaultGoodsLayout;

    @hq.c("disablePhotoInsert")
    public boolean mDisableInsertPhoto;

    @hq.c("needGpsToast")
    public boolean mDisplayGpsToast;

    @hq.c("doubleColumnBeginIndex")
    public int mDoubleColumnBeginIndex;

    @hq.c("enableTagComment")
    public boolean mEnableMusicTagComment;

    @hq.c("enableSearchNewInnerSameFeed")
    public boolean mEnableSearchNewInnerSameFeed;

    @hq.c("enableTagCollect")
    public boolean mEnableTagCollect;

    @hq.c("enableTagShare")
    public boolean mEnableTagShare;

    @hq.c("enableUserInfoNewLine")
    public boolean mEnableUserInfoNewLine;

    @hq.c("enterTabId")
    public int mEnterTabId;

    @hq.c("outsideFilterModel")
    public SearchFilter mExposedFilter;

    @hq.c("feedbackButtonInfo")
    public FeedbackButtonInfo mFeedbackButtonInfo;

    @hq.c("userFeedbackEntry")
    public List<SearchFeedBackItem> mFeedbackItems;
    public List<List<SearchFilter>> mFilterConfigList;

    @hq.c("filterModels")
    public JsonArray mFilterConfigListJson;
    public List<SearchGeneralFilterItemModel> mGeneralFilter;

    @hq.c(alternate = {"locationMeticulousFilters"}, value = "goodsMeticulousFilters")
    public JsonArray mGeneralFilterJson;

    @hq.c("goodsEmptyResultText")
    public String mGoodsEmptyResultText;

    @hq.c("goodsFewResultText")
    public String mGoodsFewResultText;

    @hq.c("goodsScene")
    public int mGoodsScene;

    @hq.c("gptExtPassInfo")
    public SearchGptExtInfo mGptExtInfo;

    @hq.c("gradientBg")
    public GradientBgConfig mGradientBgConfig;

    @hq.c("growthRecoWords")
    public GrowthRecoWord mGrowthRecoWord;

    @hq.c("guideCollectBntText")
    public String mGuideCollectBntText;

    @hq.c("outerPageLink")
    public String mH5LinkUrl;

    @hq.c("hasAiNewGuide")
    public boolean mHasAiNewGuide;

    @hq.c("hasGradientBg")
    public boolean mHasGradientBg;

    @hq.c("hashTagSingle")
    public boolean mHashTagSingle;

    @hq.c("homePopup")
    public WidgetInstallDialogConfig mHomeWidgetInstallDialogConfig;

    @hq.c("hotSpotPushGuideConfig")
    public HotSpotPushGuideConfig mHotSpotPushGuideConfig;

    @hq.c("innerPrefetchNum")
    public int mInnerPrefetchNum;

    @hq.c("innerStreamFetch")
    public int mInnerStreamFetch;

    @hq.c("invalid")
    public boolean mInvalid;

    @hq.c("isCorrectedResult")
    public boolean mIsCorrectedResult;

    @hq.c("isCreativeMode")
    public boolean mIsCreativeMode;

    @hq.c("isShowPymkUserPhotos")
    public boolean mIsShowPymkUserPhotos;

    @hq.c("isShowScrollTopButton")
    public boolean mIsShowScrollTopButton;

    @hq.c("kgGroupData")
    public SearchAtmosphereResource mKGAtmosphereResource;

    @hq.c("keyword")
    public String mKeyword;

    @hq.c("outerPageKrnLink")
    public String mKrnLinkUrl;

    @hq.c("layout")
    public Layout mLayout;

    @hq.c("layoutLandscape")
    public boolean mLayoutLandscape;

    @hq.c("locationLogin")
    public SearchLocationExtParams mLocationLoginParams;

    @hq.c("locationTip")
    public LocationTipEntity mLocationTip;

    @hq.c("goodsAtmosphereInfo")
    public MerchantAtmosphereConfig mMerchantAtmosphereConfig;

    @hq.c("mixSingleColumnMode")
    public int mMixSingleColumnMode;

    @hq.c("multiFilterModels")
    public List<SearchMultiFilter> mMultiFilterList;

    @hq.c("commentButtonConfig")
    public MusicCommentButtonConfig mMusicCommentButtonConfig;

    @hq.c("musicMappingMagicFace")
    public SimpleMagicFace mMusicMappingMagicFace;

    @hq.c("noMoreResultButtonInfo")
    public NoMoreResultButtonInfo mNoMoreResultButtonInfo;

    @hq.c("outerStreamFetch")
    public int mOutStreamFetch;

    @hq.c("pageSingleDoubleStyle")
    public int mPageSingleDoubleStyle;

    @hq.c("photoShowType")
    public int mPhotoTimeShowType;

    @hq.c("poiFold")
    public String mPoiFold;

    @hq.c("couponInfo")
    public SearchSkyFallInfo mReceiveSkyFallInfo;

    @hq.c("recoResultTitle")
    public String mRecoResultTitle;

    @hq.c("recoList")
    public List<e> mRecommendRsList;

    @hq.c("refreshParams")
    public Map<String, Object> mRefreshParams;

    @hq.c("repeatSearchText")
    public String mRepeatSearchText;

    @hq.c("rsRecoAfterPlayInterval")
    public int mRsRecoAfterPlayInterval;

    @hq.c("seLogInfo")
    public SearchSEDebugInfo mSEDebugInfo;

    @hq.c("searchApiSignalParams")
    public String mSearchApiSignalParams;

    @hq.c("searchCouponRequestJson")
    public JsonObject mSearchCouponRequestJson;

    @hq.c("searchPicOnly")
    public boolean mSearchPicOnly;

    @hq.c("searchResultType")
    public String mSearchResultType;

    @hq.c("searchTaskParam")
    public SearchTaskParam mSearchTaskParam;

    @hq.c("searchType")
    public int mSearchType;
    public List<SearchSecondFilter> mSecondFilters;

    @hq.c("secondFilterModels")
    public JsonArray mSecondFiltersJson;

    @hq.c("secondShard")
    public boolean mSecondShard;
    public SearchSessionParams mSessionParams;

    @hq.c("sessionParams")
    public String mSessionParamsStr;

    @hq.c("shootButtonConfig")
    public ShootButtonConfig mShootButtonConfig;

    @hq.c("shootButtonText")
    public String mShootButtonText;

    @hq.c("shootingParam")
    public ShootParam mShootParam;

    @hq.c("shouldCouponLineHidden")
    public boolean mShouldCouponLineHidden;

    @hq.c("shouldTurnToNextPage")
    public boolean mShouldTurnToNextPage;

    @hq.c("signalReceipt")
    public List<SearchSignalReceiptEntity> mSignalReceipts;

    @hq.c("retentionWindow")
    public String mStayDialogInfoStr;

    @hq.c("stickerLinkInfo")
    public String mStickerLinkInfo;

    @hq.c("streamExtParams")
    public String mStreamExtParams;

    @hq.c("strongRelatedUserList")
    public List<StrongRelatedUser> mStrongRelatedUserList;

    @hq.c("subtagWithPic")
    public boolean mSubtagWithPic;

    @hq.c("searchTabCardRelation")
    public List<SearchTabCardRelation> mTabCardRelations;

    @hq.c("tabColorConfig")
    public TabColorConfig mTabColorConfig;

    @hq.c("tabNormalTips")
    public TabNormalTips mTabNormalTips;
    public boolean mTagIsCollected;

    @hq.c("questionAnswerTaskGuide")
    public AnswerWidgetParam mTaskGuideParams;

    @hq.c("dayConfig")
    public int mThresholdTimeDisplayDayConfig;

    @hq.c("topHint")
    public TopHint mTopHint;

    @hq.c("tagRightCornerConfig")
    public SearchHashTagTopRightConfig mTopicMusicTopRightConfig;

    @hq.c("transferInfo")
    public String mTransferInfo;

    @hq.c("presetAppearTime")
    public int mTrendingItemAppearTime;

    @hq.c("presetIntervalTime")
    public int mTrendingItemIntervalTime;

    @hq.c("verticalBgImg")
    public List<CDNUrl> mVerticalBgImages;

    @hq.c("wordId")
    public String mWordId;

    @hq.c("rewrittenKeyword")
    public String rewrittenKeyword;

    @hq.c("round")
    public Integer round;

    /* compiled from: kSourceFile */
    public static class d {

        @hq.c("extParams")
        public String mExtParams;

        @hq.c("word")
        public String mWord;
    }

    /* compiled from: kSourceFile */
    public static class e {

        @hq.c("extParams")
        public String mExtParams;

        @hq.c("query")
        public String query;
    }

    public SearchAtmosphereResource getKGAtmosphere() {
        return this.mKGAtmosphereResource;
    }

    public SearchResultExtParams() {
        if (PatchProxy.applyVoid(this, SearchResultExtParams.class, "1")) {
            return;
        }
        this.mEnterTabId = -1;
        this.mRsRecoAfterPlayInterval = 2;
        this.mShootParam = new ShootParam();
    }

    public SearchAtmosphereResource getAtmosphere() {
        Object apply = PatchProxy.apply(this, SearchResultExtParams.class, "3");
        if (apply != PatchProxyResult.class) {
            return (SearchAtmosphereResource) apply;
        }
        SearchAtmosphereData searchAtmosphereData = this.mAtmosphereData;
        if (searchAtmosphereData != null && searchAtmosphereData.a() != null) {
            return this.mAtmosphereData.a();
        }
        SearchAtmosphereResource searchAtmosphereResource = this.mKGAtmosphereResource;
        if (searchAtmosphereResource != null) {
            if (!j.h(searchAtmosphereResource.mTopImgUrls) || this.mKGAtmosphereResource.mHasTopColor) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(1);
                SearchAtmosphereResource searchAtmosphereResource2 = this.mKGAtmosphereResource;
                searchAtmosphereResource2.mTabIds = arrayList;
                searchAtmosphereResource2.mColorLight = searchAtmosphereResource2.mBgColor;
                searchAtmosphereResource2.mColorDark = searchAtmosphereResource2.mDarkBgColor;
                return searchAtmosphereResource2;
            }
            return null;
        }
        return null;
    }

    public SearchEffectResource getEffectResource() {
        Object apply = PatchProxy.apply(this, SearchResultExtParams.class, "2");
        if (apply != PatchProxyResult.class) {
            return (SearchEffectResource) apply;
        }
        SearchAtmosphereData searchAtmosphereData = this.mAtmosphereData;
        if (searchAtmosphereData != null) {
            Objects.requireNonNull(searchAtmosphereData);
            Object apply2 = PatchProxy.apply(searchAtmosphereData, SearchAtmosphereData.class, "2");
            if (apply2 != PatchProxyResult.class) {
                return (SearchEffectResource) apply2;
            }
            SearchEffectResource searchEffectResource = searchAtmosphereData.mEffectDialog;
            if (searchEffectResource != null) {
                if (TextUtils.isEmpty(searchEffectResource.mId)) {
                    searchAtmosphereData.mEffectDialog.mId = searchAtmosphereData.mId;
                }
                return searchAtmosphereData.mEffectDialog;
            }
            SearchEffectResource searchEffectResource2 = searchAtmosphereData.mEggShell;
            if (searchEffectResource2 != null && TextUtils.isEmpty(searchEffectResource2.mId)) {
                searchAtmosphereData.mEggShell.mId = searchAtmosphereData.mId;
            }
            return searchAtmosphereData.mEggShell;
        }
        return null;
    }

    public void afterDeserialize() {
        if (PatchProxy.applyVoid(this, SearchResultExtParams.class, "4")) {
            return;
        }
        if (!t.f(this.mSecondFilters)) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < this.mSecondFilters.size(); i++) {
                SearchSecondFilter searchSecondFilter = this.mSecondFilters.get(i);
                if (searchSecondFilter != null && searchSecondFilter.isValid()) {
                    arrayList.add(searchSecondFilter);
                }
            }
            this.mSecondFilters = arrayList;
        }
        JsonArray jsonArray = this.mGeneralFilterJson;
        if (jsonArray != null) {
            this.mGeneralFilter = (List) wea.b.a.d(jsonArray, new a().getType());
        }
        JsonArray jsonArray2 = this.mFilterConfigListJson;
        if (jsonArray2 != null) {
            this.mFilterConfigList = (List) wea.b.a.d(jsonArray2, new b().getType());
        }
        JsonArray jsonArray3 = this.mSecondFiltersJson;
        if (jsonArray3 != null) {
            this.mSecondFilters = (List) wea.b.a.d(jsonArray3, new c().getType());
        }
        if (!com.yxcorp.utility.TextUtils.x(this.mSessionParamsStr)) {
            this.mSessionParams = (SearchSessionParams) wea.b.a.h(this.mSessionParamsStr, SearchSessionParams.class);
        }
    }

    /* compiled from: kSourceFile */
    public class MerchantAtmosphereConfig implements Serializable {

        @hq.c("activityUrl")
        public String mActicityUrl;

        @hq.c("activityUrlDark")
        public String mActicityUrlDark;

        @hq.c("activityValid")
        public boolean mActivityValid;

        @hq.c("enableFirstAtmosPhere")
        public boolean mEnableFirstAtmosPhere;

        @hq.c("gradientColorHeight")
        public int mGradientColorHeight;

        @hq.c("normalDarkUrl")
        public String mNormalDarkUrl;

        @hq.c("normalUrl")
        public String mNormalUrl;

        @hq.c("pureColorAbove")
        public String mPureColorAbove;

        @hq.c("pureColorAboveDark")
        public String mPureColorAboveDark;

        @hq.c("pureColorUnder")
        public String mPureColorUnder;

        @hq.c("pureColorUnderDark")
        public String mPureColorUnderDark;

        @hq.c("searchContainerBgColor")
        public String mSearchContainerBgColor;

        @hq.c("selectTabTextColor")
        public String mSelectTabTextColor;

        @hq.c("unSelectTabTextColor")
        public String mUnSelectTabTextColor;

        public MerchantAtmosphereConfig() {
        }
    }

    /* compiled from: kSourceFile */
    public class NoMoreResultButtonInfo implements Serializable {
        public static final long serialVersionUID = 6226637748724094744L;

        @hq.c("buttonStyle")
        public int mButtonStyle;

        @hq.c("jumpLinkUrl")
        public String mJumpLinkUrl;

        @hq.c("logInfo")
        public String mLogInfo;

        @hq.c("prefixTextContent")
        public String mPrefixTextContent;

        @hq.c("tabId")
        public int mTabId;

        @hq.c("tabType")
        public String mTabType;

        @hq.c("textContent")
        public String mTextContent;

        public NoMoreResultButtonInfo() {
        }
    }

    /* compiled from: kSourceFile */
    public class a extends lq.a<List<SearchGeneralFilterItemModel>> {
        public a() {
        }
    }

    /* compiled from: kSourceFile */
    public class b extends lq.a<List<List<SearchFilter>>> {
        public b() {
        }
    }

    /* compiled from: kSourceFile */
    public class c extends lq.a<List<SearchSecondFilter>> {
        public c() {
        }
    }
}
