package com.yxcorp.plugin.search.entity;

import alm.e;
import bwm.p;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.kuaishou.android.model.ads.PhotoAdvertisement;
import com.kuaishou.android.model.feed.LiveExtParams;
import com.kuaishou.android.model.feed.LiveStreamFeed;
import com.kuaishou.android.model.feed.SearchCommodityBaseItem;
import com.kuaishou.android.model.feed.SearchParams;
import com.kuaishou.android.model.feed.l;
import com.kuaishou.android.model.mix.CommonMeta;
import com.kuaishou.android.model.mix.SerialMeta;
import com.kuaishou.android.model.mix.TagItem;
import com.kuaishou.android.model.mix.x;
import com.kuaishou.android.model.music.Music;
import com.kwai.components.feedmodel.SearchInnerGuideInfo;
import com.kwai.components.feedmodel.SummaryInfo;
import com.kwai.feature.api.corona.util.CoronaSerialUtil;
import com.kwai.framework.model.ExtendableModelMap;
import com.kwai.framework.model.user.User;
import com.kwai.robust.PatchProxy;
import com.kwai.robust.PatchProxyResult;
import com.search.common.entity.SearchBaseItem;
import com.search.common.entity.SearchCommodityExtParams;
import com.search.common.entity.SearchCommodityItem;
import com.search.common.entity.SearchGoodsInfo;
import com.search.common.entity.SearchInnerMerchantFeed;
import com.smile.gifmaker.mvps.utils.DefaultSyncable;
import com.yxcorp.gifshow.entity.QPhoto;
import com.yxcorp.gifshow.log.model.FeedLogCtx;
import com.yxcorp.gifshow.model.CDNUrl;
import com.yxcorp.plugin.search.SearchSource;
import com.yxcorp.plugin.search.entity.kbox.KBoxExtParam;
import com.yxcorp.plugin.search.entity.kbox.KBoxItem;
import com.yxcorp.plugin.search.entity.kbox.KBoxRealLog;
import com.yxcorp.plugin.search.entity.result.SearchCollectionItem;
import com.yxcorp.plugin.search.entity.result.SearchLiveGoodPendant;
import com.yxcorp.plugin.search.entity.template.aggregate.CollectionPendant;
import com.yxcorp.plugin.search.entity.template.aggregate.TemplateBaseFeed;
import com.yxcorp.plugin.search.entity.template.aggregate.TemplateIcon;
import com.yxcorp.plugin.search.entity.template.aggregate.TemplateMeta;
import com.yxcorp.plugin.search.filter.SearchGeneralFilterItemModel;
import com.yxcorp.plugin.search.kbox.atmosphere.SearchAtmosphereResource;
import com.yxcorp.plugin.search.response.RecoAfterPlayResponse;
import com.yxcorp.plugin.search.response.SearchLocationEntity;
import com.yxcorp.plugin.search.response.SearchResultExtParams;
import com.yxcorp.plugin.search.result.SearchKeywordContext;
import com.yxcorp.plugin.search.result.SearchSecondFilter;
import com.yxcorp.plugin.search.result.hashtag.entity.ShootParam;
import com.yxcorp.plugin.search.result.hashtag.entity.TagInfo;
import com.yxcorp.plugin.search.result.widget.RelatedGoodsQueryItem;
import com.yxcorp.plugin.search.utils.commercial.CommercialKBoxUtils;
import com.yxcorp.plugin.search.utils.t0;
import com.yxcorp.utility.TextUtils;
import dsl.r1;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import k1n.j2;
import k1n.m2;
import k1n.o1;
import k1n.u;
import lw.u6;
import o5n.j;
import o5n.t;
import olm.m;
import omm.b0;
import omm.g;
import ztk.i;

/* compiled from: kSourceFile */
/* loaded from: C:\Users\l\c21.dex */
public class SearchItem extends SearchBaseItem implements x5n.a, g, rp9.c, i, Cloneable, q50.a, z5a.c, fze.g {
    public static final long serialVersionUID = -4073376594082026814L;
    public final String AD_ENABLE_SEARCH_SHOW_TK_BAR;
    public int aiContinueRound;
    public volatile transient boolean b;
    public boolean isChunkFirstPage;
    public boolean isEntryItem;
    public boolean isImageLooping;
    public boolean isMerchantCardEntry;
    public boolean isPoiFoldSpaceItem;
    public boolean isPredict;

    @hq.c("adFeeds")
    public List<QPhoto> mAdFeeds;

    @hq.c("apiTrace")
    public String mApiTrace;

    @hq.c("itemTransferInfo")
    public String mApiTransferInfo;
    public SearchAtmosphereResource mAtmosphereResource;

    @hq.c("atmosphereType")
    public int mAtmosphereType;
    public int mBgColor;
    public boolean mBigSpace;

    @hq.c("bizName")
    public String mBizName;
    public transient boolean mCanShowRecommendWord;
    public transient int mCardFrameBackgroundColorRes;
    public int mCardFrameDecorationType;
    public String mCommentId;
    public CommercialKBoxUtils.AdKBoxType mCommercialAdKBoxType;
    public transient String mContinueQaAppendInquiryId;
    public transient int mContinueQaAppendRound;

    @hq.c("countText")
    public String mCountText;

    @hq.c("coverImageUrl")
    public String mCoverImageUrl;
    public omm.i mCoverTitleInfo;
    public int mCurIndex;
    public String mCurPageNum;
    public String mCurtPageName;
    public int mDetailViewType;
    public transient boolean mDisableAnchorAnim;
    public boolean mDisableRemoveKBox;
    public boolean mDisableShowNoMoreText;

    @hq.c("dynamicUrl")
    public String mDynamicUrl;

    @hq.c("enableSearchNewInnerSameFeed")
    public boolean mEnableSearchNewInnerSameFeed;
    public boolean mEnableUpTouchOnBottomToProfile;
    public String mEnterPhotoId;

    @hq.c("exp_tag")
    public String mExpTag;

    @hq.c("extInfo")
    public ExtInfo mExtInfo;
    public ExtendableModelMap mExtraMap;

    @hq.c("extraUrl")
    public String mExtraUrl;

    @hq.c("feedLogCtx")
    public FeedLogCtx mFeedLogCtx;
    public String mFeedRpcSource;
    public String mFeedbackBizId;

    @hq.c("feeds")
    public List<QPhoto> mFeeds;
    public transient u mFeedsListScrollState;
    public int mFilterLevel;
    public List<List<SearchFilter>> mFilterLists;
    public List<SearchGeneralFilterItemModel> mGeneralFilter;

    @hq.c("goodSliceId")
    public long mGoodSliceId;

    @hq.c("goodSliceIdEncode")
    public String mGoodSliceIdEncode;
    public SearchCommodityItem mGoods;
    public String mGoodsRelatedText;
    public List<RelatedGoodsQueryItem> mGoodsTextGuideList;

    @hq.c("imGroup")
    public SearchGroupInfo mGroup;
    public boolean mHasEmptyHint;
    public boolean mHasHashTagTopImage;
    public boolean mHasInsertRecord;
    public boolean mHasMixDataAfter;
    public boolean mHasMixDataBefore;
    public boolean mHasNoTopSpace;
    public boolean mHasRequestInsert;
    public boolean mHasShowAdElement;
    public boolean mHasShowTitle;
    public int mHeaderShowCount;
    public String mHeaderShowName;

    @hq.c("topic")
    public HotTopicItem mHotTopicItem;
    public int mImmersiveInnerSlideMode;
    public int mInsertWeakFeedBackPos;
    public boolean mIsBrandSuper;
    public boolean mIsBrandSuperAppendedContent;

    @hq.c("brandSuperAppendedTKContent")
    public boolean mIsBrandSuperAppendedTKContent;
    public boolean mIsEmptyRecommended;
    public boolean mIsExpand;
    public boolean mIsFeedItem;
    public boolean mIsFirstAutoPlayLiveItem;
    public boolean mIsFirstKBoxAddTopSpace;
    public transient boolean mIsFirstResultCardFrameSource;
    public boolean mIsFirstSecondAllPhoto;
    public boolean mIsFirstSingleItem;
    public boolean mIsFoldItem;
    public boolean mIsFollowingBrandMerchant;
    public boolean mIsFollowingBrandSuper;
    public boolean mIsFollowingImmersiveSearchAd;
    public boolean mIsFollowingSearchBrand;
    public boolean mIsFullSpan;
    public boolean mIsGamePageSpace;
    public boolean mIsGamePageSpecialSpace;
    public boolean mIsHagTagItem;
    public transient boolean mIsInGptGradientRegion;
    public transient boolean mIsInnerStream;
    public boolean mIsKBoxInSingleColumn;
    public transient boolean mIsLandScape;
    public boolean mIsLastNormalFeed;
    public boolean mIsLastSingleItem;
    public boolean mIsMidKBox;
    public boolean mIsMiniSpacePosition;
    public boolean mIsMortise;

    @hq.c("isOpData")
    public boolean mIsOpData;
    public boolean mIsPersonalInsertItem;
    public boolean mIsRecoItem;
    public boolean mIsRecommendResult;
    public boolean mIsReranked;

    @hq.c("isSingleColumnMode")
    public boolean mIsSingleColumnMode;
    public boolean mIsSingleResult;
    public boolean mIsTopKBox;
    public boolean mIsTopKboxGpt;
    public boolean mIsUserClickPause;
    public boolean mIsUserPymk;
    public boolean mIsWeakFeedBackItem;
    public int mItemPosition;

    @hq.c("itemStyleType")
    public int mItemStyleType;

    @hq.c("itemType")
    public SearchItemType mItemType;

    @hq.c("mixKbox")
    public List<KBoxItem> mKBoxBaseItems;
    public KBoxItem mKBoxItem;
    public SearchKeywordContext mKeywordContext;
    public int mKgHashTagStyle;

    @hq.c("kgId")
    public String mKgId;
    public transient String mLLsid;
    public SearchLabel mLabel;
    public transient int mLifeServiceRealRank;
    public boolean mLiveCommodityShowed;

    @hq.c("liveExtParams")
    public LiveExtParams mLiveExtParams;

    @hq.c("live")
    public QPhoto mLivePhoto;
    public int mLoadedCount;
    public String mLocationParams;
    public int mLogPos;
    public JsonObject mMerchantFilterJsonData;
    public String mMerchantSearchSingleTKViewKey;
    public String mMerchantSearchTKBundleId;
    public int mMerchantSearchTKMinVersion;
    public String mMerchantSearchTKViewKey;

    @hq.c(alternate = {"goods"}, value = "tkData")
    public JsonObject mMerchantTkData;
    public String mModule;
    public boolean mNeedAvoidRs;
    public boolean mNeedShowPymk;
    public int mOldPos;
    public boolean mOnMidKBox;
    public SearchItemType mOriginalItemType;
    public int mPageIndex;
    public String mPageName;
    public String mPersonalInsertReason;

    @hq.c("feed")
    public QPhoto mPhoto;

    @hq.c("photoCount")
    public int mPhotoCount;
    public boolean mPhotoNeedShowCaption;

    @hq.c("photos")
    public List<QPhoto> mPhotos;
    public int mPlayTimes;

    @hq.c("position")
    public int mPosition;
    public SearchGeneralFilterItemModel mPositionSecondFilterItem;
    public boolean mPreItemIsVerticalKbox;
    public String mPreKboxViewKey;
    public transient List<String> mPymkRecoShowedUserIds;
    public List<User> mPymkUsers;

    @hq.c("rank")
    public int mRank;

    @hq.c("log")
    public KBoxRealLog mRealLog;
    public RecoAfterPlayResponse mRecoAfterPlayResponse;

    @Deprecated
    public int mRecommendType;
    public transient boolean mRecommendWordResident;

    @hq.c("relatedSearches")
    public List<RelatedSearchItem> mRelatedSearchItems;
    public String mRequestSource;
    public int mResultCountType;
    public SearchResultExtParams mResultExtParams;

    @hq.c("collection")
    public SearchCollectionItem mSearchCollectionItem;

    @hq.c("searchTitleInfo")
    public SearchFeedTitleInfo mSearchFeedTitleInfo;

    @hq.c("mapExtParams")
    public Map<String, String> mSearchItemExtParams;

    @hq.c("poi")
    public SearchLocationEntity mSearchLocation;

    @hq.c("recoRs")
    public SearchSingleRelatedWordsInfo mSearchSingleRelatedWordsInfo;
    public List<SearchSecondFilter> mSecondFilters;
    public String mServerPath;
    public ShootParam mShootParam;
    public volatile transient boolean mShowed;
    public SearchSource mSource;
    public int mSpaceTopMargin;
    public b0 mStatRecord;

    @hq.c("strongTitleIcon")
    public TemplateIcon mStrongTitleIcon;
    public String mTabTitle;

    @hq.c("tag")
    public TagItem mTag;

    @hq.c("tagCardType")
    public int mTagCardType;
    public TagInfo mTagInfo;

    @hq.c("commonAladdinFeeds")
    @Deprecated
    public List<TemplateBaseFeed> mTemplateFeeds;

    @hq.c("commonAladdinTitle")
    @Deprecated
    public TemplateMeta mTemplateMeta;
    public TkItemInfo mTkItemInfo;
    public String mTkJsonData;

    @hq.c(rvm.b.a)
    public String mType;
    public transient boolean mUseStableCardFrameSurfaceBackground;
    public transient boolean mUseTransparentCardFrameDecoration;

    @hq.c("user")
    public User mUser;
    public boolean mUsesExternalCardFrameDecoration;

    @hq.c("viewCount")
    public long mViewCount;
    public boolean mhasReceivedCoupon;
    public e searchAiTipData;
    public transient boolean supportNeoLiveCoin;

    /* compiled from: kSourceFile */
    public enum SearchItemType {
        UNKNOWN(0),
        MMU_TAG(1, 1),
        MUSIC_TAG(1, 2),
        TEXT_TAG(1, 3),
        USER(1, 4),
        PHOTO(1, 5),
        LIVE_STREAM(1, 6),
        GROUP(1, 7),
        MAGICFACE(1, 8),
        RELATION_SEARCH(1, 9),
        ATLAS(1, 11),
        MUSIC_STATION(1, 13),
        OP_ALADDIN_TEMPLATE_BANNER(1, 16),
        LIVE_RECORD_CARD(1, 19),
        KBOX_BIG_CARD(1, 20),
        COMMODITY(1, 22),
        USER_RECOMMEND_PYMK(1, 23),
        APPLET_CARD(1, 24),
        KBOX(1, 25),
        TOPIC_HOT_LIST(1, 26),
        LOCATION(1, 27),
        AD_PHOTO(1, 28),
        TYPE_COLLECTION(1, 30),
        TYPE_AD_BRAND(1, 34),
        TYPE_AD_BRAND_LIVE(1, 36),
        TYPE_AD_COMMODITY(1, 37),
        TYPE_AD_USER_CARD(1, 38),
        TYPE_GOODS_LIVE_SLICE(1, 39),
        TYPE_AD_KBOX_CARD(1, 40),
        TYPE_COLLECTION_PUZZLE(1, 41),
        TYPE_SEARCH_MERCHANT_CARD(1, 42),
        TYPE_SEARCH_MERCHANT_ZS_CARD(1, 44),
        TYPE_SEARCH_COLLECTION_NEW(1, 45),
        TYPE_MERCHANT_SEARCH_TACHIKOMA(1, 999),
        HOT_TEXT_TAG(1, 102),
        RECOMMEND_BANNER(1, 103),
        RESULT_BANNER(1, 201),
        CHANNEL(1, 202),
        HOT_TOPIC_TAG(1, 203),
        HOT_LIVE_ITEM(1, 204),
        HOT_COMMODITY_ITEM(1, 205),
        TAG_MORE(2, 1),
        TYPO(2, 2),
        TAG(2, 3),
        LABEL(2, 4),
        MORE_USER(2, 6),
        MORE_TAG(2, 7),
        EMPTY(2, 8),
        LABEL_CATEGORY(2, 9),
        DIVIDER_LINE(2, 10),
        EMPTY_FEED(2, 11),
        LESS_FEEDS(2, 12),
        PYMK_USER(2, 14),
        RECOMMEND_AFTER_CLICK(2, 16),
        KBOX_COMMON_EXPAND_VIEW(2, 17),
        ATMOSPHERE_VIEW(2, 18),
        SEARCH_CORRECT(2, 19),
        KBOX_SPACE(2, 20),
        TOP_SPACE(2, 21),
        TOPPING_FILTER(2, 22),
        TOTAL_FEED_HEADER(2, 24),
        HEAD_SELECT_CLEAR_FILTER(2, 25),
        GUESS(2, 26),
        MUSIC_PLAY_ALL_LOCAL(2, 27),
        COMMODITY_RECEIVE_COUPON(2, 28),
        FILTER_EXPOSED_TIPS(2, 29),
        PROFILE_EMPTY_LESS(2, 30),
        GPS_TIPS(2, 31),
        LOCATION_TIPS(2, 32),
        GOODS_FILTER_TIPS(2, 33),
        SINGLE_CARD_MERGE_SPACE(2, 34),
        MERCHANT_LESS_FEEDS_RECOMMEND(2, 35),
        RELATION_SEARCH_VIDEO_FLOW(2, 36),
        TOP_RECOMMEND_QUERY(2, 37),
        SEARCH_CORRECT_EXPOSURE(2, 38),
        CARD_FRAME_DECORATION(2, 39),
        COMMENT_AI_CONTINUE_TIP(2, 40),
        COMMENT_AI_CONTINUE_LOADING_GPT(2, 41),
        COMMENT_AI_CONTINUE_LOADING_ITEM(2, 42);

        public int mTypeValue;
        public int mValue;

        public final int getFlag() {
            return this.mValue >> 10;
        }

        public int getTypeValue() {
            return this.mTypeValue;
        }

        public int value() {
            return this.mValue;
        }

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static SearchItemType[] valuesCustom() {
            Object apply = PatchProxy.apply((Object) null, SearchItemType.class, "1");
            if (apply != PatchProxyResult.class) {
                return (SearchItemType[]) apply;
            }
            return (SearchItemType[]) values().clone();
        }

        public boolean isFeed() {
            if (this != PHOTO && this != MUSIC_STATION && this != LIVE_RECORD_CARD && this != AD_PHOTO) {
                return false;
            }
            return true;
        }

        public boolean isLocalOrUnknown() {
            Object apply = PatchProxy.apply(this, SearchItemType.class, "8");
            if (apply != PatchProxyResult.class) {
                return ((Boolean) apply).booleanValue();
            }
            if (getFlag() != 2 && this != UNKNOWN) {
                return false;
            }
            return true;
        }

        public boolean isSearch() {
            Object apply = PatchProxy.apply(this, SearchItemType.class, "7");
            if (apply != PatchProxyResult.class) {
                return ((Boolean) apply).booleanValue();
            }
            if (getFlag() == 1) {
                return true;
            }
            return false;
        }

        public boolean isTag() {
            if (this != TEXT_TAG && this != MUSIC_TAG && this != TAG) {
                return false;
            }
            return true;
        }

        public boolean isUser() {
            if (this == USER) {
                return true;
            }
            return false;
        }

        public static SearchItemType valueOf(String str) {
            Object applyOneRefs = PatchProxy.applyOneRefs(str, (Object) null, SearchItemType.class, "2");
            if (applyOneRefs != PatchProxyResult.class) {
                return (SearchItemType) applyOneRefs;
            }
            return (SearchItemType) Enum.valueOf(SearchItemType.class, str);
        }

        public static SearchItemType valueOf(int i) {
            Object applyInt = PatchProxy.applyInt(SearchItemType.class, "5", (Object) null, i);
            if (applyInt != PatchProxyResult.class) {
                return (SearchItemType) applyInt;
            }
            for (SearchItemType searchItemType : valuesCustom()) {
                if (searchItemType.mValue == i) {
                    return searchItemType;
                }
            }
            return UNKNOWN;
        }

        public static SearchItemType nameOf(String str) {
            Object applyOneRefs = PatchProxy.applyOneRefs(str, (Object) null, SearchItemType.class, "6");
            if (applyOneRefs != PatchProxyResult.class) {
                return (SearchItemType) applyOneRefs;
            }
            if (TextUtils.x(str)) {
                return UNKNOWN;
            }
            for (SearchItemType searchItemType : valuesCustom()) {
                if (searchItemType.name().equals(str)) {
                    return searchItemType;
                }
            }
            return UNKNOWN;
        }

        SearchItemType(int i) {
            if (PatchProxy.applyVoidObjectIntInt(SearchItemType.class, "3", this, r7, r8, i)) {
                return;
            }
            this.mTypeValue = i;
            this.mValue = i;
        }

        SearchItemType(int i, int i2) {
            if (PatchProxy.isSupport(SearchItemType.class) && PatchProxy.applyVoidFourRefs(r9, Integer.valueOf(r10), Integer.valueOf(i), Integer.valueOf(i2), this, SearchItemType.class, "4")) {
                return;
            }
            this.mTypeValue = i2;
            this.mValue = ((i << 8) + i2) << 2;
        }
    }

    public /* synthetic */ Object getExtra(String str) {
        return z5a.b.a(this, str);
    }

    public Object getObjectByTag(String str) {
        Object applyOneRefs = PatchProxy.applyOneRefs(str, this, SearchItem.class, "48");
        if (applyOneRefs != PatchProxyResult.class) {
            return applyOneRefs;
        }
        if (str.equals("provider")) {
            return new c();
        }
        return null;
    }

    public Map<Class, Object> getObjectsByTag(String str) {
        Class<SearchItem> cls;
        c cVar;
        Object applyOneRefs = PatchProxy.applyOneRefs(str, this, SearchItem.class, "49");
        if (applyOneRefs != PatchProxyResult.class) {
            return (Map) applyOneRefs;
        }
        HashMap hashMap = new HashMap();
        if (str.equals("provider")) {
            cls = SearchItem.class;
            cVar = new c();
        } else {
            cls = SearchItem.class;
            cVar = null;
        }
        hashMap.put(cls, cVar);
        return hashMap;
    }

    public /* synthetic */ void h(String str, Object obj) {
        z5a.b.c(this, str, obj);
    }

    public void markPhotoShowCaption() {
        this.mPhotoNeedShowCaption = true;
    }

    public /* synthetic */ void putExtra(String str, Object obj) {
        z5a.b.b(this, str, obj);
    }

    public int getItemType() {
        return this.mItemType.mTypeValue;
    }

    public List<QPhoto> getAdFeeds() {
        return this.mAdFeeds;
    }

    public QPhoto getAdQPhoto() {
        return this.mPhoto;
    }

    public int getBgColor() {
        return this.mBgColor;
    }

    public QPhoto getCurrentPhoto() {
        return this.mPhoto;
    }

    public User getCurrentUser() {
        return this.mUser;
    }

    public List<QPhoto> getFeeds() {
        return this.mFeeds;
    }

    @Override // omm.g
    public int getListIndex() {
        return this.mPosition;
    }

    @Override // omm.g
    public int getPageIndex() {
        return this.mPageIndex;
    }

    public int getPosition() {
        return this.mPosition;
    }

    @Override // omm.g
    public String getUssid() {
        return ((SearchBaseItem) this).mSessionId;
    }

    public boolean isBrandSuper() {
        return this.mIsBrandSuper;
    }

    public boolean isFeedItem() {
        return this.mIsFeedItem;
    }

    public boolean isFeedShowed() {
        return this.b;
    }

    public boolean isNeedAvoidRs() {
        return this.mNeedAvoidRs;
    }

    public boolean isPymk() {
        return this.mIsUserPymk;
    }

    public boolean isShowed() {
        return this.mShowed;
    }

    public boolean isShown() {
        return ((SearchBaseItem) this).mIsShow;
    }

    @z0.a
    public Object clone() {
        Object apply = PatchProxy.apply(this, SearchItem.class, "47");
        if (apply != PatchProxyResult.class) {
            return apply;
        }
        try {
            return super.clone();
        } catch (Exception unused) {
            return new SearchItem();
        }
    }

    public String getAdCardType() {
        Object apply = PatchProxy.apply(this, SearchItem.class, "24");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        ExtInfo extInfo = this.mExtInfo;
        if (extInfo != null && !TextUtils.x(extInfo.mSearchADCardType)) {
            return this.mExtInfo.mSearchADCardType;
        }
        return "";
    }

    public String getAuthorId() {
        Object apply = PatchProxy.apply(this, SearchItem.class, "32");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return getAuthorId(this.mItemType);
    }

    @z0.a
    public ExtendableModelMap getExtraMap() {
        Object apply = PatchProxy.apply(this, SearchItem.class, "45");
        if (apply != PatchProxyResult.class) {
            return (ExtendableModelMap) apply;
        }
        if (this.mExtraMap == null) {
            this.mExtraMap = new ExtendableModelMap();
        }
        return this.mExtraMap;
    }

    public QPhoto getFirstPhoto() {
        Object apply = PatchProxy.apply(this, SearchItem.class, "35");
        if (apply != PatchProxyResult.class) {
            return (QPhoto) apply;
        }
        if (isCollectionType()) {
            return this.mSearchCollectionItem.getFirstPhoto();
        }
        return getCurrentPhoto();
    }

    public String getId() {
        Object apply = PatchProxy.apply(this, SearchItem.class, "28");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return getId(this.mItemType);
    }

    public String getKBoxTitle() {
        TemplateMeta templateMeta;
        TemplateText templateText;
        KBoxItem kBoxItem = this.mKBoxItem;
        if (kBoxItem != null && (templateMeta = kBoxItem.mKBoxTitleMeta) != null && (templateText = templateMeta.mTitleContentName) != null) {
            return templateText.mText;
        }
        return "";
    }

    public String getKeyword() {
        SearchKeywordContext searchKeywordContext = this.mKeywordContext;
        if (searchKeywordContext != null) {
            return searchKeywordContext.mMajorKeyword;
        }
        return "";
    }

    @Override // omm.g
    public String getLLsid() {
        Object apply = PatchProxy.apply(this, SearchItem.class, "20");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return TextUtils.j(this.mLLsid);
    }

    @Override // omm.g
    public String getParentId() {
        Object apply = PatchProxy.apply(this, SearchItem.class, "19");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        QPhoto qPhoto = this.mPhoto;
        if (qPhoto == null) {
            return "";
        }
        return qPhoto.getPhotoId();
    }

    @z0.a
    public String getPoiSearchClue() {
        Object apply = PatchProxy.apply(this, SearchItem.class, "25");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        ExtInfo extInfo = this.mExtInfo;
        if (extInfo != null && !TextUtils.x(extInfo.mPoiSearchClue)) {
            return this.mExtInfo.mPoiSearchClue;
        }
        return "";
    }

    @Override // omm.g
    public String getRealSearchKeyword() {
        Object apply = PatchProxy.apply(this, SearchItem.class, "17");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return this.mKeywordContext.getLoggerKeyWord();
    }

    @Override // omm.g
    public String getResponseSubTab() {
        Object apply = PatchProxy.apply(this, SearchItem.class, "18");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return this.mKeywordContext.getMinorKeywordWithPosString();
    }

    public String getSearchKeyword() {
        Object apply = PatchProxy.apply(this, SearchItem.class, "16");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return getKeyword();
    }

    public String getSourcePage() {
        if (this.mIsHagTagItem) {
            return "SEARCH_HASH_TAG";
        }
        if (this.isMerchantCardEntry) {
            return "SEARCH_MERCHANT_FEED";
        }
        return "SEARCH";
    }

    public boolean hasAtmosphereType() {
        if (this.mAtmosphereType != 0) {
            return true;
        }
        return false;
    }

    public boolean hasCollectionPendant() {
        Object apply = PatchProxy.apply(this, SearchItem.class, "37");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        if (j2.d(this) != null) {
            return true;
        }
        return false;
    }

    public boolean isAd() {
        Object apply = PatchProxy.apply(this, SearchItem.class, "21");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        QPhoto qPhoto = this.mPhoto;
        if (qPhoto != null && qPhoto.isAd()) {
            return true;
        }
        return false;
    }

    public boolean isAdBrandLive() {
        Object apply = PatchProxy.apply(this, SearchItem.class, "36");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        if (this.mItemType != SearchItemType.TYPE_AD_BRAND_LIVE && !p.G(this)) {
            return false;
        }
        return true;
    }

    public boolean isCollectionPuzzleType() {
        if (this.mItemType == SearchItemType.TYPE_COLLECTION_PUZZLE) {
            return true;
        }
        return false;
    }

    public boolean isCollectionType() {
        SearchItemType searchItemType = this.mItemType;
        if (searchItemType != SearchItemType.TYPE_COLLECTION && searchItemType != SearchItemType.TYPE_SEARCH_COLLECTION_NEW && searchItemType != SearchItemType.TYPE_COLLECTION_PUZZLE) {
            return false;
        }
        return true;
    }

    public boolean isCreatePhoto() {
        SearchCommodityItem searchCommodityItem;
        if (this.mItemType == SearchItemType.TYPE_SEARCH_MERCHANT_CARD && (searchCommodityItem = this.mGoods) != null && ((SearchCommodityBaseItem) searchCommodityItem).mInnerStatus == 1) {
            return true;
        }
        return false;
    }

    public boolean isKboxType() {
        if (this.mItemType == SearchItemType.KBOX) {
            return true;
        }
        return false;
    }

    public boolean isLive() {
        Object apply = PatchProxy.apply(this, SearchItem.class, "22");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        QPhoto qPhoto = this.mPhoto;
        if ((qPhoto != null && qPhoto.isLiveStream()) || this.mLivePhoto != null) {
            return true;
        }
        return false;
    }

    public boolean isLiveOrPhotoOrADOrCollection() {
        SearchItemType searchItemType = this.mItemType;
        if (searchItemType != SearchItemType.LIVE_STREAM && searchItemType != SearchItemType.PHOTO && searchItemType != SearchItemType.AD_PHOTO && searchItemType != SearchItemType.TYPE_COLLECTION && searchItemType != SearchItemType.TYPE_SEARCH_COLLECTION_NEW) {
            return false;
        }
        return true;
    }

    public boolean isLocalLifeCard() {
        SearchLiveGoodPendant searchLiveGoodPendant = this.mExtInfo.mSearchLiveGoodPendant;
        if (searchLiveGoodPendant != null && searchLiveGoodPendant.type == 1) {
            return true;
        }
        return false;
    }

    public boolean isLocalOrUnknown() {
        Object apply = PatchProxy.apply(this, SearchItem.class, "11");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return this.mItemType.isLocalOrUnknown();
    }

    public boolean isNaturalResult() {
        Object apply = PatchProxy.apply(this, SearchItem.class, "42");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return TextUtils.m("SEARCH_RESULT", this.mFeedRpcSource);
    }

    public boolean isPhoto() {
        if (this.mItemType == SearchItemType.PHOTO) {
            return true;
        }
        return false;
    }

    public boolean isPhotoType() {
        if (this.mItemType == SearchItemType.PHOTO) {
            return true;
        }
        return false;
    }

    public boolean isSingleItemKBoxType() {
        SearchItemType searchItemType = this.mItemType;
        if ((searchItemType == SearchItemType.KBOX || searchItemType == SearchItemType.TYPE_COLLECTION_PUZZLE || searchItemType == SearchItemType.TYPE_AD_BRAND || searchItemType == SearchItemType.TYPE_AD_BRAND_LIVE || searchItemType == SearchItemType.TYPE_AD_KBOX_CARD || searchItemType == SearchItemType.TYPE_AD_USER_CARD) && this.mItemStyleType == 0) {
            return true;
        }
        return false;
    }

    public boolean isUserFollowing() {
        User user;
        if (this.mItemType == SearchItemType.USER && (user = this.mUser) != null && user.mFollowStatus == User.FollowStatus.FOLLOWING) {
            return true;
        }
        return false;
    }

    public String getKBoxTemplateId() {
        Object apply = PatchProxy.apply(this, SearchItem.class, "7");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        KBoxRealLog kBoxRealLog = this.mRealLog;
        if (kBoxRealLog != null && !TextUtils.x(kBoxRealLog.mTemplateId)) {
            return this.mRealLog.mTemplateId;
        }
        TemplateMeta templateMeta = this.mTemplateMeta;
        if (templateMeta != null) {
            return templateMeta.mTemplateId;
        }
        return "";
    }

    public String getKBoxTemplateName() {
        Object apply = PatchProxy.apply(this, SearchItem.class, "6");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        KBoxRealLog kBoxRealLog = this.mRealLog;
        if (kBoxRealLog != null && !TextUtils.x(kBoxRealLog.mTemplateName)) {
            return this.mRealLog.mTemplateName;
        }
        TemplateMeta templateMeta = this.mTemplateMeta;
        if (templateMeta != null) {
            return templateMeta.mTemplateName;
        }
        return "";
    }

    public SearchItem() {
        if (PatchProxy.applyVoid(this, SearchItem.class, "1")) {
            return;
        }
        this.AD_ENABLE_SEARCH_SHOW_TK_BAR = "adEnableSearchShowTubeTkBar";
        this.mNeedAvoidRs = false;
        this.isImageLooping = false;
        this.mTemplateFeeds = new ArrayList();
        SearchItemType searchItemType = SearchItemType.UNKNOWN;
        this.mItemType = searchItemType;
        this.mOriginalItemType = searchItemType;
        this.aiContinueRound = -1;
        this.mContinueQaAppendRound = -1;
        this.searchAiTipData = null;
        this.mCountText = "";
        this.mKeywordContext = SearchKeywordContext.EMPTY_SEARCH_CONTEXT;
        this.mPageName = "";
        this.mNeedShowPymk = false;
        this.mLocationParams = "";
        this.mLifeServiceRealRank = -1;
        this.mFeedRpcSource = "SEARCH_RESULT";
        this.mShootParam = new ShootParam();
        this.mCardFrameDecorationType = 0;
        this.mStatRecord = new b0();
        this.mHasMixDataBefore = false;
        this.mHasMixDataAfter = false;
        this.mIsKBoxInSingleColumn = false;
        this.mPhotoNeedShowCaption = false;
        this.mCommercialAdKBoxType = CommercialKBoxUtils.AdKBoxType.UNKNOWN;
        this.mCanShowRecommendWord = false;
        this.mRecommendWordResident = false;
        this.mExtraMap = new ExtendableModelMap();
    }

    public SearchParams buildSearchParams() {
        Object apply = PatchProxy.apply(this, SearchItem.class, "34");
        if (apply != PatchProxyResult.class) {
            return (SearchParams) apply;
        }
        SearchParams.a newBuilder = SearchParams.newBuilder();
        newBuilder.f(((SearchBaseItem) this).mSessionId);
        newBuilder.e(this.mRank);
        newBuilder.g(getType());
        newBuilder.b(this.mFeedLogCtx);
        return newBuilder.a();
    }

    public String getAdSubType() {
        Object apply = PatchProxy.apply(this, SearchItem.class, "23");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        if (this.mItemType == SearchItemType.TYPE_AD_COMMODITY) {
            return "COMMODITY";
        }
        QPhoto qPhoto = this.mPhoto;
        if (qPhoto != null && qPhoto.isAd()) {
            if (this.mPhoto.isLiveStream()) {
                return "LIVE";
            }
            if (this.mPhoto.isImageType()) {
                return "IMAGE_ATLAS";
            }
            if (this.mPhoto.isVideoType()) {
                return "PHOTO";
            }
        }
        return "";
    }

    public List<CDNUrl> getCoverUrls() {
        Music music;
        Object apply = PatchProxy.apply(this, SearchItem.class, "8");
        if (apply != PatchProxyResult.class) {
            return (List) apply;
        }
        if (this.mItemType == SearchItemType.USER && !j.h(this.mUser.getAvatars())) {
            return j.a(this.mUser.getAvatars());
        }
        if (this.mItemType == SearchItemType.GROUP && !j.h(this.mGroup.mGroupHeadUrls)) {
            return j.a(this.mGroup.mGroupHeadUrls);
        }
        if (this.mItemType == SearchItemType.MUSIC_TAG && (music = this.mTag.mMusic) != null && !j.h(music.mImageUrls)) {
            return j.a(this.mTag.mMusic.mImageUrls);
        }
        return null;
    }

    public Music getMusicWeakCard() {
        Object apply = PatchProxy.apply(this, SearchItem.class, "41");
        if (apply != PatchProxyResult.class) {
            return (Music) apply;
        }
        if (isMusicWeakCard() && this.mKBoxBaseItems.get(0).mKboxModel != null) {
            return this.mKBoxBaseItems.get(0).mKboxModel.mMusic;
        }
        return null;
    }

    public FeedLogCtx getReportFeedLogCtx() {
        TemplateBaseFeed templateBaseFeed;
        Object apply = PatchProxy.apply(this, SearchItem.class, "46");
        if (apply != PatchProxyResult.class) {
            return (FeedLogCtx) apply;
        }
        FeedLogCtx feedLogCtx = null;
        KBoxItem kBoxItem = this.mKBoxItem;
        if (kBoxItem != null && (templateBaseFeed = kBoxItem.mBaseFeed) != null) {
            feedLogCtx = templateBaseFeed.getFeedLogCtx();
        }
        if (feedLogCtx == null) {
            feedLogCtx = this.mFeedLogCtx;
        }
        if (feedLogCtx == null && getCurrentPhoto() != null) {
            return getCurrentPhoto().getFeedLogCtx();
        }
        return feedLogCtx;
    }

    public String getSubType() {
        QPhoto qPhoto;
        Object apply = PatchProxy.apply(this, SearchItem.class, "31");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        int i = a.a[this.mItemType.ordinal()];
        if (i != 5) {
            if (i != 6) {
                if (i != 7) {
                    if (i != 8) {
                        if (i != 12) {
                            if (i != 16) {
                                if (i != 22 || this.mExtInfo == null) {
                                    return "";
                                }
                                return "RSTYPE" + this.mExtInfo.mRsType;
                            }
                            SearchCommodityItem searchCommodityItem = this.mGoods;
                            if (searchCommodityItem == null || (qPhoto = searchCommodityItem.mAdPhoto) == null || !qPhoto.isAd()) {
                                return "";
                            }
                            return "COMMODITY";
                        }
                        return "ORIGINAL";
                    }
                    return "LIVE_PLAYBACK";
                }
                return "LIVE";
            }
            return "MUSIC_STATION_LIVE_PLAYBACK";
        }
        if (!j2.a(this)) {
            return "";
        }
        return "PHOTO_COLLECTION";
    }

    public String getWrapperId() {
        KBoxItem kBoxItem;
        KBoxExtParam kBoxExtParam;
        Object apply = PatchProxy.apply(this, SearchItem.class, "27");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        int i = a.a[this.mItemType.ordinal()];
        if (i != 1 && i != 2 && i != 3) {
            if (i == 4 && (kBoxExtParam = (kBoxItem = this.mKBoxItem).mExtParam) != null && kBoxExtParam.isEnableKboxSlide) {
                return String.valueOf(kBoxItem.hashCode());
            }
            return getId();
        }
        SearchCollectionItem searchCollectionItem = this.mSearchCollectionItem;
        if (searchCollectionItem != null) {
            return searchCollectionItem.getCollectionWrapperId();
        }
        return "";
    }

    public boolean hasNoReportItem() {
        Object apply = PatchProxy.apply(this, SearchItem.class, "10");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        if (t.f(this.mRelatedSearchItems)) {
            return false;
        }
        for (RelatedSearchItem relatedSearchItem : this.mRelatedSearchItems) {
            if (relatedSearchItem.mIsShowed && !relatedSearchItem.mHasReport) {
                return true;
            }
        }
        return false;
    }

    public boolean isMusicWeakCard() {
        KBoxItem kBoxItem;
        Object apply = PatchProxy.apply(this, SearchItem.class, "40");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        if (t.f(this.mKBoxBaseItems) || (kBoxItem = this.mKBoxBaseItems.get(0)) == null || 37 != kBoxItem.mType) {
            return false;
        }
        return weakStyleKbox();
    }

    public boolean isNaturalSingleResult() {
        SearchItemType searchItemType;
        Object apply = PatchProxy.apply(this, SearchItem.class, "43");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        if (this.mIsSingleColumnMode) {
            return false;
        }
        SearchItemType searchItemType2 = this.mItemType;
        if (searchItemType2 != SearchItemType.PHOTO && searchItemType2 != SearchItemType.LIVE_STREAM && searchItemType2 != SearchItemType.AD_PHOTO && !weakStyleKbox() && (searchItemType = this.mItemType) != SearchItemType.TYPE_COLLECTION && searchItemType != SearchItemType.TYPE_SEARCH_COLLECTION_NEW) {
            return false;
        }
        return true;
    }

    public boolean isNormalResult() {
        Object apply = PatchProxy.apply(this, SearchItem.class, "44");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        SearchItemType searchItemType = this.mItemType;
        if (searchItemType != SearchItemType.PHOTO && searchItemType != SearchItemType.LIVE_STREAM && searchItemType != SearchItemType.AD_PHOTO && !weakStyleKbox() && this.mItemType != SearchItemType.TYPE_COLLECTION) {
            return false;
        }
        return true;
    }

    public boolean isTemplateCard() {
        Object apply = PatchProxy.apply(this, SearchItem.class, "39");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        if (this.mItemType != SearchItemType.KBOX || t.f(this.mKBoxBaseItems) || this.mKBoxBaseItems.get(0) == null || 38 != this.mKBoxBaseItems.get(0).mType) {
            return false;
        }
        return true;
    }

    public boolean weakStyleKbox() {
        ExtInfo extInfo;
        JsonObject jsonObject;
        JsonElement h0;
        boolean e;
        Object apply = PatchProxy.apply(this, SearchItem.class, "38");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        if (this.mItemStyleType != 1) {
            Object applyOneRefs = PatchProxy.applyOneRefs(this, (Object) null, ufm.c.class, "6");
            if (applyOneRefs != PatchProxyResult.class) {
                e = ((Boolean) applyOneRefs).booleanValue();
            } else if (!ufm.c.m(this) || (extInfo = this.mExtInfo) == null || (jsonObject = extInfo.mMerchantSearchDynamicJsonObject) == null || (h0 = jsonObject.h0("showInNormalResultSection")) == null) {
                e = false;
            } else {
                e = h0.e();
            }
            if (!e) {
                return false;
            }
        }
        return true;
    }

    public String getSessionId() {
        Object apply = PatchProxy.apply(this, SearchItem.class, "9");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        QPhoto qPhoto = this.mPhoto;
        if (qPhoto != null) {
            return qPhoto.getSearchUssid();
        }
        TagItem tagItem = this.mTag;
        if (tagItem != null) {
            return tagItem.getSearchUssid();
        }
        User user = this.mUser;
        if (user != null) {
            if (!TextUtils.x(user.getSearchUssid())) {
                return this.mUser.getSearchUssid();
            }
            return this.mUser.getLlsid();
        }
        SearchGroupInfo searchGroupInfo = this.mGroup;
        if (searchGroupInfo != null) {
            if (!TextUtils.x(searchGroupInfo.mLlsid)) {
                return this.mGroup.mLlsid;
            }
            return this.mGroup.mPrsid;
        }
        if (!t.f(this.mPhotos) && !TextUtils.x(this.mPhotos.get(0).getSearchSessionId())) {
            return this.mPhotos.get(0).getSearchSessionId();
        }
        return null;
    }

    /* compiled from: kSourceFile */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[SearchItemType.valuesCustom().length];
            a = iArr;
            try {
                iArr[SearchItemType.TYPE_COLLECTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[SearchItemType.TYPE_SEARCH_COLLECTION_NEW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[SearchItemType.TYPE_COLLECTION_PUZZLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[SearchItemType.KBOX.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[SearchItemType.PHOTO.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[SearchItemType.MUSIC_STATION.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[SearchItemType.LIVE_STREAM.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[SearchItemType.LIVE_RECORD_CARD.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[SearchItemType.TYPE_AD_USER_CARD.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[SearchItemType.TYPE_AD_BRAND_LIVE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[SearchItemType.AD_PHOTO.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[SearchItemType.MUSIC_TAG.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[SearchItemType.TEXT_TAG.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[SearchItemType.USER.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                a[SearchItemType.GROUP.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                a[SearchItemType.COMMODITY.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                a[SearchItemType.TYPE_SEARCH_MERCHANT_CARD.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                a[SearchItemType.TYPE_SEARCH_MERCHANT_ZS_CARD.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                a[SearchItemType.TYPE_MERCHANT_SEARCH_TACHIKOMA.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                a[SearchItemType.TYPE_AD_COMMODITY.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                a[SearchItemType.TYPE_GOODS_LIVE_SLICE.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                a[SearchItemType.RELATION_SEARCH.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
        }
    }

    public void afterDeserialize() {
        SearchCommodityItem searchCommodityItem;
        QPhoto qPhoto;
        SearchGoodsInfo.Icon icon;
        SearchGoodsInfo.Icon icon2;
        QPhoto qPhoto2;
        CollectionPendant collectionPendant;
        SearchCollectionItem searchCollectionItem;
        ExtInfo extInfo;
        SearchCollectionItem searchCollectionItem2;
        SerialMeta B6;
        ExtInfo extInfo2;
        PhotoAdvertisement K;
        SearchCommodityItem searchCommodityItem2;
        QPhoto qPhoto3;
        SearchItemType searchItemType;
        if (PatchProxy.applyVoid(this, SearchItem.class, "12")) {
            return;
        }
        JsonObject jsonObject = this.mMerchantTkData;
        if (jsonObject != null && ((searchItemType = this.mItemType) == SearchItemType.COMMODITY || searchItemType == SearchItemType.TYPE_SEARCH_MERCHANT_ZS_CARD || searchItemType == SearchItemType.TYPE_AD_COMMODITY)) {
            this.mGoods = (SearchCommodityItem) wea.b.a.c(jsonObject, SearchCommodityItem.class);
        }
        SearchItemType searchItemType2 = this.mItemType;
        SearchItemType searchItemType3 = SearchItemType.LIVE_STREAM;
        if (searchItemType2 == searchItemType3 || searchItemType2 == SearchItemType.TYPE_AD_BRAND_LIVE || searchItemType2 == SearchItemType.TYPE_AD_USER_CARD) {
            this.mPhoto = this.mLivePhoto;
        }
        if (searchItemType2 == SearchItemType.TYPE_SEARCH_MERCHANT_CARD) {
            JsonObject jsonObject2 = this.mMerchantTkData;
            if (jsonObject2 != null) {
                try {
                    this.mGoods = (SearchCommodityItem) wea.b.a.c(jsonObject2, SearchCommodityItem.class);
                } catch (Exception unused) {
                }
            }
            SearchCommodityItem searchCommodityItem3 = this.mGoods;
            if (searchCommodityItem3 == null) {
                return;
            }
            ((SearchCommodityBaseItem) searchCommodityItem3).mFeedLogCtx = this.mFeedLogCtx;
            int i = ((SearchCommodityBaseItem) searchCommodityItem3).mInnerStatus;
            if (i == 1) {
                if (!PatchProxy.applyVoid(this, SearchItem.class, "14")) {
                    SearchInnerMerchantFeed searchInnerMerchantFeed = new SearchInnerMerchantFeed();
                    SearchCommodityItem searchCommodityItem4 = this.mGoods;
                    ((SearchCommodityBaseItem) searchCommodityItem4).mLiveExtParams = this.mLiveExtParams;
                    if (this.mPhoto != null) {
                        ((SearchCommodityBaseItem) searchCommodityItem4).mPhoto = new QPhoto(this.mPhoto.mEntity);
                    }
                    CommonMeta commonMeta = new CommonMeta();
                    searchInnerMerchantFeed.mSearchCommodityItem = searchCommodityItem4;
                    ((SearchCommodityBaseItem) searchCommodityItem4).mRank = this.mRank;
                    searchInnerMerchantFeed.mCommonMeta = commonMeta;
                    String str = ((SearchCommodityBaseItem) searchCommodityItem4).mInnerGoodsId;
                    commonMeta.mId = str;
                    commonMeta.mType = 101;
                    commonMeta.mServerExpTag = ((SearchCommodityBaseItem) searchCommodityItem4).mExpTag;
                    commonMeta.mFeedLogCtx = this.mFeedLogCtx;
                    ((DefaultSyncable) searchInnerMerchantFeed).mBizId = str;
                    QPhoto qPhoto4 = new QPhoto(searchInnerMerchantFeed);
                    this.mPhoto = qPhoto4;
                    qPhoto4.setUser(((SearchCommodityBaseItem) searchCommodityItem4).mUser);
                    return;
                }
                return;
            }
            if (i == 2 && (qPhoto3 = this.mLivePhoto) != null) {
                this.mItemType = SearchItemType.LIVE_STREAM;
                this.mPhoto = qPhoto3;
                if (!PatchProxy.applyVoid(this, SearchItem.class, "15") && this.mPhoto.getEntity() != null && (this.mPhoto.getEntity() instanceof LiveStreamFeed)) {
                    SearchCommodityItem searchCommodityItem5 = this.mGoods;
                    ((SearchCommodityBaseItem) searchCommodityItem5).mRank = this.mRank;
                    ((SearchCommodityBaseItem) searchCommodityItem5).mLiveExtParams = this.mLiveExtParams;
                    this.mPhoto.getEntity().mSearchCommodityItem = searchCommodityItem5;
                    this.mPhoto.getEntity().mIsSearchMerchantLiveCard = true;
                    this.mPhoto.getEntity().mBlockNetworkRequest = this.mLiveExtParams.mDisableSimpleLiveCard;
                    return;
                }
                return;
            }
            return;
        }
        List<QPhoto> list = this.mFeeds;
        if (list != null) {
            this.mPhotos = list;
        }
        SearchCollectionItem searchCollectionItem3 = this.mSearchCollectionItem;
        if (searchCollectionItem3 != null) {
            searchCollectionItem3.mLogType = getType();
            if (isCollectionType()) {
                this.mPhoto = this.mSearchCollectionItem.getFirstPhoto();
            }
        }
        SearchItemType searchItemType4 = this.mItemType;
        if ((searchItemType4 == SearchItemType.COMMODITY || searchItemType4 == SearchItemType.TYPE_SEARCH_MERCHANT_ZS_CARD) && (searchCommodityItem = this.mGoods) != null) {
            int i2 = searchCommodityItem.mStatus;
            if (i2 == CommodityLiveStatus.ON_LIVE.mStatus && (qPhoto2 = searchCommodityItem.mLivePhoto) != null) {
                this.mPhoto = qPhoto2;
            } else if (i2 == CommodityLiveStatus.VIDEO.mStatus && (qPhoto = ((SearchCommodityBaseItem) searchCommodityItem).mPhoto) != null) {
                this.mPhoto = qPhoto;
            } else {
                QPhoto qPhoto5 = searchCommodityItem.mAdPhoto;
                if (qPhoto5 != null) {
                    this.mPhoto = qPhoto5;
                    PhotoAdvertisement K2 = l.K(qPhoto5);
                    if (K2 != null) {
                        K2.putExtra("search_is_type_ad_commodity", Boolean.TRUE);
                    }
                }
            }
            this.mDisableShowNoMoreText = !o1.c(true);
            SearchCommodityExtParams searchCommodityExtParams = this.mGoods.mExtParams;
            if (searchCommodityExtParams != null && (icon2 = searchCommodityExtParams.mSellerTag) != null) {
                icon2.mIconColor = ur9.b.t(icon2.mIconColorString, r1.a(2131041842));
                SearchGoodsInfo.Icon icon3 = this.mGoods.mExtParams.mSellerTag;
                icon3.mIconTextColor = ur9.b.t(icon3.mIconTextColorString, r1.a(2131041818));
            }
            SearchGoodsInfo searchGoodsInfo = this.mGoods.mGoodsInfo;
            if (searchGoodsInfo != null && (icon = searchGoodsInfo.mGoodsTag) != null) {
                icon.mIconColor = ur9.b.t(icon.mIconColorString, r1.a(2131041842));
                SearchGoodsInfo.Icon icon4 = this.mGoods.mGoodsInfo.mGoodsTag;
                icon4.mIconTextColor = ur9.b.t(icon4.mIconTextColorString, r1.a(2131041818));
            }
        }
        if (this.mItemType == SearchItemType.TYPE_AD_COMMODITY && (searchCommodityItem2 = this.mGoods) != null) {
            this.mPhoto = searchCommodityItem2.getAdQPhoto();
            this.mDisableShowNoMoreText = !o1.c(true);
            PhotoAdvertisement K3 = l.K(this.mPhoto);
            if (K3 != null) {
                K3.putExtra("search_is_type_ad_commodity", Boolean.TRUE);
            }
        }
        if (!PatchProxy.applyVoidOneRefs(this, (Object) null, p.class, "81") && (K = l.K(this.mPhoto)) != null) {
            K.mIsFromSearchAd = true;
            SearchItemType searchItemType5 = this.mItemType;
            SearchItemType searchItemType6 = SearchItemType.AD_PHOTO;
            if (searchItemType5 == searchItemType6 || searchItemType5 == searchItemType3 || p.n(this)) {
                K.mDeprecatedIsFromSearchAd = true;
                if ((this.mItemType == searchItemType6 || p.n(this)) && this.mPhoto.isVideoType() && this.mIsSingleColumnMode) {
                    K.putExtra("search_single_column_video_ad", Boolean.TRUE);
                }
            }
        }
        if (this.mItemType == SearchItemType.PHOTO && this.mPhoto != null && (extInfo2 = this.mExtInfo) != null && !TextUtils.x(extInfo2.mInnerSlideShowContext)) {
            SearchInnerGuideInfo searchInnerGuideInfo = new SearchInnerGuideInfo();
            ExtInfo extInfo3 = this.mExtInfo;
            searchInnerGuideInfo.mSlideTipsTitle = extInfo3.mInnerSlideShowContext;
            searchInnerGuideInfo.mSlideTipsType = extInfo3.mInnerSlideShowContextType;
            QPhoto qPhoto6 = this.mPhoto;
            if (!PatchProxy.applyVoidTwoRefs(searchInnerGuideInfo, qPhoto6, (Object) null, j2.class, "11") && qPhoto6.getPhotoMeta() != null) {
                x.C1(qPhoto6.getPhotoMeta(), searchInnerGuideInfo);
            }
        }
        if (!m2.q0(true)) {
            f6n.d.b(1406878439).HD(this);
        }
        int i3 = 0;
        if (!PatchProxy.applyVoid(this, SearchItem.class, "13") && (extInfo = this.mExtInfo) != null) {
            CollectionPendant collectionPendant2 = extInfo.mCollectionPendant;
            if (collectionPendant2 == null) {
                QPhoto qPhoto7 = this.mPhoto;
                if (qPhoto7 != null && (B6 = u6.B6(qPhoto7.mEntity)) != null && (!com.kwai.sdk.switchconfig.a.E().getBooleanValue("adEnableSearchShowTubeTkBar", false) || TextUtils.x(CoronaSerialUtil.m(this.mPhoto)))) {
                    B6.mStandardSerialInfo = null;
                }
            } else if (collectionPendant2.mIsCollectionNewProtocol && (searchCollectionItem2 = collectionPendant2.mSearchCollectionItem) != null) {
                searchCollectionItem2.mFeeds = Collections.singletonList(this.mPhoto);
                m.b(this.mPhoto, null, searchCollectionItem2.getCollectionWrapperId(), searchCollectionItem2.mCollectionId, searchCollectionItem2.mCollectionName, searchCollectionItem2.mCollectionNeedToPay);
            }
        }
        ExtInfo extInfo4 = this.mExtInfo;
        if (extInfo4 != null && (collectionPendant = extInfo4.mCollectionPendant) != null && (searchCollectionItem = collectionPendant.mSearchCollectionItem) != null) {
            this.mPhoto.setIsTubePayCollection(searchCollectionItem.mCollectionNeedToPay);
        }
        QPhoto qPhoto8 = this.mPhoto;
        if (qPhoto8 == null || !ur9.b.e(qPhoto8.mEntity)) {
            return;
        }
        List list2 = x.e0(this.mPhoto.mEntity).mSegmentSummary.mSegmentSummaryLists;
        while (i3 < list2.size()) {
            SummaryInfo.SegmentSummaryItem segmentSummaryItem = (SummaryInfo.SegmentSummaryItem) list2.get(i3);
            i3++;
            segmentSummaryItem.mPos = i3;
        }
    }

    public String getType() {
        SearchCommodityItem searchCommodityItem;
        QPhoto qPhoto;
        Object apply = PatchProxy.apply(this, SearchItem.class, "30");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        SearchItemType searchItemType = this.mItemType;
        if (searchItemType == null) {
            return SearchItemType.UNKNOWN.name();
        }
        if (searchItemType == SearchItemType.AD_PHOTO && getAdQPhoto() != null && getAdQPhoto().isAd()) {
            return "ADVERT";
        }
        if (this.mItemType == SearchItemType.TYPE_AD_BRAND_LIVE && getAdQPhoto() != null && getAdQPhoto().isAd()) {
            return "ADVERT";
        }
        if (this.mItemType == SearchItemType.COMMODITY && (searchCommodityItem = this.mGoods) != null && (qPhoto = searchCommodityItem.mAdPhoto) != null && qPhoto.isAd()) {
            return "ADVERT";
        }
        if (!isMusicWeakCard() && !isTemplateCard()) {
            switch (a.a[this.mItemType.ordinal()]) {
                case xkm.e.l0 /* 1 */:
                case com.yxcorp.utility.p.h /* 2 */:
                    return "COLLECTION";
                case xkm.e.k0 /* 3 */:
                    return "NUM_COLLECTION";
                case xkm.e.L /* 4 */:
                case xkm.e.c0 /* 10 */:
                case xkm.e.n0 /* 18 */:
                case 19:
                default:
                    return this.mItemType.name();
                case 5:
                    if (!this.mPhoto.isImageType()) {
                        return "PHOTO";
                    }
                    return "IMAGE_ATLAS";
                case xkm.e.d0 /* 6 */:
                case xkm.e.Z /* 8 */:
                    return "PHOTO";
                case 7:
                    if (d.p(this)) {
                        return "ADVERT";
                    }
                    return "LIVE";
                case com.yxcorp.plugin.search.comment.input.b.s /* 9 */:
                case 11:
                case 20:
                    return "ADVERT";
                case 12:
                    TagItem tagItem = this.mTag;
                    if (tagItem != null && tagItem.mIsKaraoke) {
                        return "KARAOKE";
                    }
                    return "MUSIC";
                case 13:
                    return "TAG";
                case 14:
                    return "USER";
                case 15:
                    return "GROUP_CHAT";
                case 16:
                case 17:
                    return "COMMODITY";
                case 21:
                    return "LIVE_SLICE";
                case xkm.e.J /* 22 */:
                    return "RELATED_FEED";
            }
        }
        KBoxRealLog kBoxRealLog = this.mRealLog;
        if (kBoxRealLog != null) {
            return kBoxRealLog.mTemplateName;
        }
        return "";
    }

    /* compiled from: kSourceFile */
    public static class SearchLabel implements Serializable {
        public static final long serialVersionUID = 87713584471471343L;
        public final boolean mHasMore;
        public boolean mHasTopPadding;
        public boolean mIsAd;
        public int mLabelType;
        public final SearchItemType mSection;
        public final String mText;

        public void setLabelType(int i) {
            this.mLabelType = i;
        }

        public SearchLabel(String str, SearchItemType searchItemType, boolean z) {
            if (PatchProxy.applyVoidObjectObjectBoolean(SearchLabel.class, "1", this, str, searchItemType, z)) {
                return;
            }
            this.mHasTopPadding = true;
            this.mText = str;
            this.mSection = searchItemType;
            this.mHasMore = z;
        }
    }

    @z0.a
    public static SearchItem buildCardFrameDecorationItem(int i) {
        Object applyInt = PatchProxy.applyInt(SearchItem.class, "5", (Object) null, i);
        if (applyInt != PatchProxyResult.class) {
            return (SearchItem) applyInt;
        }
        SearchItem searchItem = new SearchItem();
        searchItem.mItemType = SearchItemType.CARD_FRAME_DECORATION;
        searchItem.mCardFrameDecorationType = i;
        return searchItem;
    }

    @z0.a
    public static SearchItem buildSpaceItem(boolean z) {
        Object applyBoolean = PatchProxy.applyBoolean(SearchItem.class, "4", (Object) null, z);
        if (applyBoolean != PatchProxyResult.class) {
            return (SearchItem) applyBoolean;
        }
        SearchItem searchItem = new SearchItem();
        searchItem.mItemType = SearchItemType.KBOX_SPACE;
        searchItem.mBigSpace = z;
        return searchItem;
    }

    public static SearchItem fromLabel(SearchLabel searchLabel) {
        Object applyOneRefs = PatchProxy.applyOneRefs(searchLabel, (Object) null, SearchItem.class, "2");
        if (applyOneRefs != PatchProxyResult.class) {
            return (SearchItem) applyOneRefs;
        }
        SearchItem searchItem = new SearchItem();
        searchItem.mLabel = searchLabel;
        searchItem.mItemType = SearchItemType.LABEL;
        return searchItem;
    }

    public String getSlideTypeId(int i) {
        Object applyInt = PatchProxy.applyInt(SearchItem.class, "26", this, i);
        if (applyInt != PatchProxyResult.class) {
            return (String) applyInt;
        }
        if (i != 2 && i != 4) {
            return getId();
        }
        SearchCollectionItem searchCollectionItem = this.mSearchCollectionItem;
        if (searchCollectionItem != null) {
            return searchCollectionItem.getCollectionWrapperId();
        }
        return "";
    }

    public void setFeedShowed(boolean z) {
        this.b = z;
    }

    public void setIsFeedItem(boolean z) {
        this.mIsFeedItem = z;
    }

    public void setPosition(int i) {
        this.mPosition = i;
    }

    public void setShowed(boolean z) {
        this.mShowed = z;
    }

    public void setShown(boolean z) {
        ((SearchBaseItem) this).mIsShow = z;
    }

    public String getId(SearchItemType searchItemType) {
        SearchGoodsInfo searchGoodsInfo;
        Object applyOneRefs = PatchProxy.applyOneRefs(searchItemType, this, SearchItem.class, "29");
        if (applyOneRefs != PatchProxyResult.class) {
            return (String) applyOneRefs;
        }
        if (searchItemType == null) {
            searchItemType = SearchItemType.UNKNOWN;
        }
        if (!isMusicWeakCard() && !isTemplateCard()) {
            switch (a.a[searchItemType.ordinal()]) {
                case xkm.e.l0 /* 1 */:
                case com.yxcorp.utility.p.h /* 2 */:
                case xkm.e.k0 /* 3 */:
                    SearchCollectionItem searchCollectionItem = this.mSearchCollectionItem;
                    if (searchCollectionItem == null) {
                        return "";
                    }
                    return searchCollectionItem.mCollectionId;
                case xkm.e.L /* 4 */:
                default:
                    return "";
                case 5:
                case xkm.e.d0 /* 6 */:
                case 7:
                case xkm.e.Z /* 8 */:
                case com.yxcorp.plugin.search.comment.input.b.s /* 9 */:
                case xkm.e.c0 /* 10 */:
                case 11:
                    QPhoto qPhoto = this.mPhoto;
                    if (qPhoto == null) {
                        return "";
                    }
                    return qPhoto.getPhotoId();
                case 12:
                case 13:
                    TagItem tagItem = this.mTag;
                    if (tagItem == null) {
                        return "";
                    }
                    return tagItem.mId;
                case 14:
                    User user = this.mUser;
                    if (user == null) {
                        return "";
                    }
                    return user.mId;
                case 15:
                    SearchGroupInfo searchGroupInfo = this.mGroup;
                    if (searchGroupInfo == null) {
                        return "";
                    }
                    return searchGroupInfo.mGroupId;
                case 16:
                case 17:
                case xkm.e.n0 /* 18 */:
                case 19:
                case 20:
                    SearchCommodityItem searchCommodityItem = this.mGoods;
                    if (searchCommodityItem == null || (searchGoodsInfo = searchCommodityItem.mGoodsInfo) == null) {
                        return "";
                    }
                    return searchGoodsInfo.mId;
                case 21:
                    return this.mGoodSliceIdEncode;
            }
        }
        KBoxRealLog kBoxRealLog = this.mRealLog;
        if (kBoxRealLog == null) {
            return "";
        }
        return kBoxRealLog.mTemplateId;
    }

    public String getAuthorId(SearchItemType searchItemType) {
        boolean z;
        User user;
        User user2;
        User user3;
        Object applyOneRefs = PatchProxy.applyOneRefs(searchItemType, this, SearchItem.class, "33");
        if (applyOneRefs != PatchProxyResult.class) {
            return (String) applyOneRefs;
        }
        if (searchItemType == null) {
            searchItemType = SearchItemType.UNKNOWN;
        }
        String str = null;
        String str2 = "";
        switch (a.a[searchItemType.ordinal()]) {
            case xkm.e.l0 /* 1 */:
            case com.yxcorp.utility.p.h /* 2 */:
            case xkm.e.k0 /* 3 */:
                Object applyOneRefs2 = PatchProxy.applyOneRefs(this, (Object) null, com.yxcorp.plugin.search.entity.a.class, "2");
                if (applyOneRefs2 != PatchProxyResult.class) {
                    return (String) applyOneRefs2;
                }
                kotlin.jvm.internal.a.p(this, "searchItem");
                List<User> b = com.yxcorp.plugin.search.entity.a.b(this);
                if (b != null && !b.isEmpty()) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    return "";
                }
                if (b != null && (user = b.get(0)) != null) {
                    str = user.getId();
                }
                return str;
            case xkm.e.L /* 4 */:
            case xkm.e.c0 /* 10 */:
            case 12:
            case 13:
            case 15:
            case xkm.e.n0 /* 18 */:
            case 19:
            default:
                return "";
            case 5:
            case xkm.e.d0 /* 6 */:
            case 7:
            case xkm.e.Z /* 8 */:
            case com.yxcorp.plugin.search.comment.input.b.s /* 9 */:
            case 11:
                Object applyOneRefs3 = PatchProxy.applyOneRefs(this, (Object) null, t0.class, "12");
                if (applyOneRefs3 != PatchProxyResult.class) {
                    return (String) applyOneRefs3;
                }
                QPhoto qPhoto = this.mPhoto;
                if (qPhoto != null && qPhoto.getUser() != null) {
                    str2 = this.mPhoto.getUser().mId;
                }
                if (TextUtils.x(str2) && (user2 = this.mUser) != null) {
                    return user2.mId;
                }
                return str2;
            case 14:
                User user4 = this.mUser;
                if (user4 == null) {
                    return "";
                }
                return user4.mId;
            case 16:
            case 17:
            case 20:
                SearchCommodityItem searchCommodityItem = this.mGoods;
                if (searchCommodityItem == null || (user3 = ((SearchCommodityBaseItem) searchCommodityItem).mUser) == null) {
                    return "";
                }
                return user3.mId;
        }
    }

    @z0.a
    public static SearchItem fromAiContinueLoading(@z0.a SearchItemType searchItemType, boolean z) {
        Object applyObjectBoolean = PatchProxy.applyObjectBoolean(SearchItem.class, "3", (Object) null, searchItemType, z);
        if (applyObjectBoolean != PatchProxyResult.class) {
            return (SearchItem) applyObjectBoolean;
        }
        SearchItem searchItem = new SearchItem();
        searchItem.mItemType = searchItemType;
        searchItem.mIsSingleColumnMode = z;
        return searchItem;
    }
}
