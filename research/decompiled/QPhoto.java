package com.yxcorp.gifshow.entity;

import a6c.b;
import androidx.annotation.Keep;
import com.google.common.base.Optional;
import com.kuaishou.android.commercial.PhotoAdvertisementInterface;
import com.kuaishou.android.live.model.LivePreviewModel;
import com.kuaishou.android.live.model.LiveStreamModel;
import com.kuaishou.android.live.model.QLivePlayConfig;
import com.kuaishou.android.live.model.preview.rightactionbar.LivePreviewInteractiveModel;
import com.kuaishou.android.model.ads.PhotoAdvertisement;
import com.kuaishou.android.model.fanstop.BottomMaskInfo;
import com.kuaishou.android.model.fanstop.FansTopCommentTopBarInfo;
import com.kuaishou.android.model.fanstop.FansTopMockFeedInfo;
import com.kuaishou.android.model.feed.ActivityTemplateFeed;
import com.kuaishou.android.model.feed.AggregateTemplateFeed;
import com.kuaishou.android.model.feed.ContentAggregateWeakFeed;
import com.kuaishou.android.model.feed.ImageFeed;
import com.kuaishou.android.model.feed.LiveStreamFeed;
import com.kuaishou.android.model.feed.LocationPermissionFeed;
import com.kuaishou.android.model.feed.OfflineWelcomeFeed;
import com.kuaishou.android.model.feed.PhotoType;
import com.kuaishou.android.model.feed.PosterInstant;
import com.kuaishou.android.model.feed.TemplateFeed;
import com.kuaishou.android.model.feed.VideoFeed;
import com.kuaishou.android.model.feed.VisibilityExpiration;
import com.kuaishou.android.model.feed.s0;
import com.kuaishou.android.model.feed.x0;
import com.kuaishou.android.model.mix.AiSubtitleInfo;
import com.kuaishou.android.model.mix.AnalysisEntranceModel;
import com.kuaishou.android.model.mix.AtlasLivePhotoMeta;
import com.kuaishou.android.model.mix.BigVFollowGuideInfo;
import com.kuaishou.android.model.mix.BottomComponentMaterial;
import com.kuaishou.android.model.mix.BottomEntryInfoModel;
import com.kuaishou.android.model.mix.CaptionSearchInfo;
import com.kuaishou.android.model.mix.CoCreateInfo;
import com.kuaishou.android.model.mix.CoCreateInvitationInfo;
import com.kuaishou.android.model.mix.ColumnMeta;
import com.kuaishou.android.model.mix.CommentMeta;
import com.kuaishou.android.model.mix.CommentPublishSourceInfo;
import com.kuaishou.android.model.mix.CommonMeta;
import com.kuaishou.android.model.mix.ConversationalAiInfo;
import com.kuaishou.android.model.mix.CoronaExpParams;
import com.kuaishou.android.model.mix.CoronaFeedVipInfo;
import com.kuaishou.android.model.mix.CoronaModelMeta;
import com.kuaishou.android.model.mix.CoverCommonTagLabelModel;
import com.kuaishou.android.model.mix.CoverCommonTagsModel;
import com.kuaishou.android.model.mix.CoverMeta;
import com.kuaishou.android.model.mix.CoverMetaExt;
import com.kuaishou.android.model.mix.CoverPicRecommendedCropWindow;
import com.kuaishou.android.model.mix.CoverPlaceholderColor;
import com.kuaishou.android.model.mix.DisclaimergeMessage;
import com.kuaishou.android.model.mix.DumpTagInfo;
import com.kuaishou.android.model.mix.DynamicTabInfo;
import com.kuaishou.android.model.mix.ExtEntryModel;
import com.kuaishou.android.model.mix.ExtMeta;
import com.kuaishou.android.model.mix.FansTopDisplayStyle;
import com.kuaishou.android.model.mix.FastCommentInfo;
import com.kuaishou.android.model.mix.FeedLifeTracker;
import com.kuaishou.android.model.mix.FeedLikeEffect;
import com.kuaishou.android.model.mix.FeedRecoLoginGuideInfo;
import com.kuaishou.android.model.mix.FeedShareView;
import com.kuaishou.android.model.mix.FeedSwitchesInfo;
import com.kuaishou.android.model.mix.FindAtlasCommentInfoItem;
import com.kuaishou.android.model.mix.FindTkFeedMeta;
import com.kuaishou.android.model.mix.FindTkInfoData;
import com.kuaishou.android.model.mix.FlashPhotoTemplate;
import com.kuaishou.android.model.mix.FollowGuideInfo;
import com.kuaishou.android.model.mix.FollowShootModel;
import com.kuaishou.android.model.mix.FriendTabUnreadRecoCollection;
import com.kuaishou.android.model.mix.FusionInfo;
import com.kuaishou.android.model.mix.HighlightTimeEncourageInfo;
import com.kuaishou.android.model.mix.HotCommentInfoItem;
import com.kuaishou.android.model.mix.HotSpotReportInfo;
import com.kuaishou.android.model.mix.HyperTag;
import com.kuaishou.android.model.mix.IMSideBarToastInfo;
import com.kuaishou.android.model.mix.ImageMeta;
import com.kuaishou.android.model.mix.ImageMetaExt;
import com.kuaishou.android.model.mix.InteractionLiveCardButton;
import com.kuaishou.android.model.mix.KInsightConfig;
import com.kuaishou.android.model.mix.KMovieTemplate;
import com.kuaishou.android.model.mix.LightDarkColorModel;
import com.kuaishou.android.model.mix.LipsSyncModel;
import com.kuaishou.android.model.mix.LivePlayBackBackWidget;
import com.kuaishou.android.model.mix.LivePlayBackCompetitionInfo;
import com.kuaishou.android.model.mix.LivePlaybackMeta;
import com.kuaishou.android.model.mix.Location;
import com.kuaishou.android.model.mix.MerchantAiSubtitleInfo;
import com.kuaishou.android.model.mix.MerchantFeedExtraInfo;
import com.kuaishou.android.model.mix.MerchantFollowTipsInfo;
import com.kuaishou.android.model.mix.MerchantLiveInfo;
import com.kuaishou.android.model.mix.MerchantMmuGoodsInfo;
import com.kuaishou.android.model.mix.MerchantPhotoMatchInfo;
import com.kuaishou.android.model.mix.MmuHetuEmbeddingInfo;
import com.kuaishou.android.model.mix.MoodGuideConfig;
import com.kuaishou.android.model.mix.NewTextInfo;
import com.kuaishou.android.model.mix.OfficialProgrammeInfo;
import com.kuaishou.android.model.mix.PhotoAiColorAdjustInfo;
import com.kuaishou.android.model.mix.PhotoDisplayLocationInfo;
import com.kuaishou.android.model.mix.PhotoKgTag;
import com.kuaishou.android.model.mix.PhotoMeta;
import com.kuaishou.android.model.mix.PhotoQualityInfo;
import com.kuaishou.android.model.mix.PlcEntryStyleInfo;
import com.kuaishou.android.model.mix.PlcFeedbackInfo;
import com.kuaishou.android.model.mix.PlcStainInfo;
import com.kuaishou.android.model.mix.PostOperationEntranceInfo;
import com.kuaishou.android.model.mix.PosterLikeEffect;
import com.kuaishou.android.model.mix.PosterMusicDiskStyleInfo;
import com.kuaishou.android.model.mix.PosterSpecialEffect;
import com.kuaishou.android.model.mix.QComment;
import com.kuaishou.android.model.mix.QRecoTag;
import com.kuaishou.android.model.mix.QuestionnaireInfo;
import com.kuaishou.android.model.mix.RealTimeShareUser;
import com.kuaishou.android.model.mix.RecoTrafficInfo;
import com.kuaishou.android.model.mix.RecognitionTask;
import com.kuaishou.android.model.mix.RecreationSettingInfo;
import com.kuaishou.android.model.mix.RelateRecoInfo;
import com.kuaishou.android.model.mix.RightWeChatShareButtonModel;
import com.kuaishou.android.model.mix.SameFrameInfo;
import com.kuaishou.android.model.mix.ShareToFollowModel;
import com.kuaishou.android.model.mix.SlidePlayerTextAreaShowInfo;
import com.kuaishou.android.model.mix.SmartColorInfo;
import com.kuaishou.android.model.mix.SmartVideoFormat;
import com.kuaishou.android.model.mix.SocialQuickCommentStrategy;
import com.kuaishou.android.model.mix.TagItem;
import com.kuaishou.android.model.mix.TagReason;
import com.kuaishou.android.model.mix.TemplateFeedMeta;
import com.kuaishou.android.model.mix.TubeMeta;
import com.kuaishou.android.model.mix.UserSetting;
import com.kuaishou.android.model.mix.VideoAiSmartSpeedConfig;
import com.kuaishou.android.model.mix.VideoMeta;
import com.kuaishou.android.model.mix.WatchingInfo;
import com.kuaishou.android.model.mix.x;
import com.kuaishou.android.model.music.Music;
import com.kuaishou.android.model.music.MusicWheelInfo;
import com.kuaishou.android.model.paycourse.PayVideoMeta;
import com.kuaishou.android.model.recruit.RecruitCardInfoModel;
import com.kuaishou.gifshow.files.FileManager;
import com.kwai.component.homepage_interface.channel.model.ChannelTemplateFeed;
import com.kwai.components.feedmodel.RewardPhotoInfo;
import com.kwai.components.feedmodel.feed.KaraokeChorusModel;
import com.kwai.components.feedmodel.feed.KaraokeModel;
import com.kwai.components.feedmodel.feed.KaraokeScoreInfo;
import com.kwai.components.nearbymodel.model.q;
import com.kwai.framework.model.feed.BaseFeed;
import com.kwai.framework.model.feed.UnknownFeed;
import com.kwai.framework.model.user.FansGroupV2Info;
import com.kwai.framework.model.user.MyRecommendInfo;
import com.kwai.framework.model.user.RichTextMeta;
import com.kwai.framework.model.user.ShopFansGroupInteractInfo;
import com.kwai.framework.model.user.User;
import com.kwai.framework.model.user.UserStatus;
import com.kwai.framework.model.user.UserStatusExt;
import com.kwai.robust.PatchProxy;
import com.kwai.robust.PatchProxyResult;
import com.kwai.video.player.mid.manifest.v2.Adaptation;
import com.kwai.video.player.mid.manifest.v2.KwaiManifest;
import com.kwai.video.player.mid.manifest.v2.Representation;
import com.smile.gifmaker.mvps.utils.DefaultSyncable;
import com.smile.gifmaker.mvps.utils.SyncableProvider;
import com.yxcorp.gifshow.commoninsertcard.entity.CommonInsertCardFeed;
import com.yxcorp.gifshow.log.model.FeedLogCtx;
import com.yxcorp.gifshow.model.CDNUrl;
import com.yxcorp.gifshow.model.EditInfo;
import com.yxcorp.gifshow.model.SimpleMagicFace;
import com.yxcorp.gifshow.postwork.PostStatus;
import com.yxcorp.gifshow.tube.SerialInfo;
import com.yxcorp.gifshow.tube.StandardSerialInfo;
import com.yxcorp.gifshow.tube.TubeEntryInfo;
import com.yxcorp.gifshow.tube.TubeEpisodeInfo;
import com.yxcorp.plugin.search.utils.i0;
import com.yxcorp.utility.TextUtils;
import dsl.r1;
import dsl.w7;
import dsl.wh;
import dsl.x5;
import dx.d0;
import dx.h0;
import dx.o;
import ez8.w;
import gfn.a;
import hea.n;
import io.reactivex.Observable;
import ish.a0;
import ish.a2;
import ish.a4;
import ish.a5;
import ish.a6;
import ish.a7;
import ish.b2;
import ish.b3;
import ish.b4;
import ish.b5;
import ish.b6;
import ish.b7;
import ish.c0;
import ish.c2;
import ish.c4;
import ish.c5;
import ish.c6;
import ish.c7;
import ish.d2;
import ish.d3;
import ish.d4;
import ish.d5;
import ish.d6;
import ish.d7;
import ish.e0;
import ish.e2;
import ish.e3;
import ish.e4;
import ish.e5;
import ish.e6;
import ish.e7;
import ish.f0;
import ish.f1;
import ish.f2;
import ish.f3;
import ish.f4;
import ish.f5;
import ish.f7;
import ish.g0;
import ish.g1;
import ish.g2;
import ish.g3;
import ish.g4;
import ish.g5;
import ish.g6;
import ish.g7;
import ish.h1;
import ish.h2;
import ish.h3;
import ish.h4;
import ish.h5;
import ish.h6;
import ish.h7;
import ish.i1;
import ish.i2;
import ish.i3;
import ish.i4;
import ish.i5;
import ish.i6;
import ish.i7;
import ish.j0;
import ish.j1;
import ish.j2;
import ish.j3;
import ish.j4;
import ish.j5;
import ish.j6;
import ish.j7;
import ish.k0;
import ish.k1;
import ish.k2;
import ish.k3;
import ish.k4;
import ish.k5;
import ish.k6;
import ish.k7;
import ish.l0;
import ish.l1;
import ish.l2;
import ish.l3;
import ish.l4;
import ish.l5;
import ish.l6;
import ish.l7;
import ish.m0;
import ish.m1;
import ish.m2;
import ish.m3;
import ish.m4;
import ish.m5;
import ish.m6;
import ish.m7;
import ish.n0;
import ish.n1;
import ish.n2;
import ish.n3;
import ish.n4;
import ish.n5;
import ish.n6;
import ish.n7;
import ish.o0;
import ish.o2;
import ish.o3;
import ish.o4;
import ish.o5;
import ish.o6;
import ish.o7;
import ish.p;
import ish.p0;
import ish.p1;
import ish.p2;
import ish.p3;
import ish.p4;
import ish.p5;
import ish.p6;
import ish.p7;
import ish.q0;
import ish.q1;
import ish.q2;
import ish.q3;
import ish.q4;
import ish.q5;
import ish.q6;
import ish.q7;
import ish.r;
import ish.r0;
import ish.r2;
import ish.r4;
import ish.r5;
import ish.r6;
import ish.r7;
import ish.s;
import ish.s1;
import ish.s2;
import ish.s3;
import ish.s4;
import ish.s5;
import ish.s6;
import ish.s7;
import ish.t0;
import ish.t1;
import ish.t2;
import ish.t3;
import ish.t4;
import ish.t5;
import ish.t6;
import ish.t7;
import ish.u;
import ish.u0;
import ish.u1;
import ish.u2;
import ish.u3;
import ish.u4;
import ish.u5;
import ish.u7;
import ish.v;
import ish.v0;
import ish.v1;
import ish.v2;
import ish.v3;
import ish.v4;
import ish.v5;
import ish.v6;
import ish.w0;
import ish.w1;
import ish.w2;
import ish.w3;
import ish.w4;
import ish.w5;
import ish.w6;
import ish.x1;
import ish.x2;
import ish.x3;
import ish.x4;
import ish.x6;
import ish.x7;
import ish.y;
import ish.y0;
import ish.y1;
import ish.y2;
import ish.y3;
import ish.y4;
import ish.y5;
import ish.y6;
import ish.z;
import ish.z0;
import ish.z1;
import ish.z2;
import ish.z3;
import ish.z4;
import ish.z5;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import k1n.r3;
import ksh.m;
import lw.a1;
import lw.a3;
import lw.b1;
import lw.c1;
import lw.c3;
import lw.d1;
import lw.e1;
import lw.f6;
import lw.o1;
import lw.u6;
import lw.z6;
import lye.e;
import o5n.t;
import org.parceler.Parcel;
import pea.j;
import vnb.b0;
import vw.c;
import vw.d;
import wnb.f;
import wnb.g;
import wnb.i;
import xnb.h;
import xnb.k;
import xnb.l;

/* compiled from: kSourceFile */
@Keep
@Parcel
/* loaded from: C:\Users\l\c24.dex */
public class QPhoto extends DefaultSyncable<QPhoto> implements Serializable, o<QPhoto>, wh, b, f {
    public static final int ILLEGAL_POSITION = -1;
    public static final String INVOKER_ID = "QPhotoRegister";
    public static final float MAX_ASPECT_RATIO = 1.7777778f;
    public static final float MIN_ASPECT_RATIO = 1.0f;
    public static final String UPDATE_MEDIA_INFO_FOR_QPHOTO_ID = "UPDATE_MEDIA_INFO_FOR_QPHOTO_ID";
    public static List<d> sInvalidFeedCheckerList = new ArrayList();
    public static List<e> sPhotoWrapperIdProviderList = new ArrayList();
    public static final long serialVersionUID = -9188926462089199605L;
    public boolean isChecked;
    public BaseFeed mEntity;
    public final transient HashSet<Integer> mExposureSet;
    public Map<String, Boolean> mPhotoElementMangeList;
    public final transient a<QPhoto> mSubject;
    public transient Map<String, Object> mTransientTags;

    public static /* synthetic */ TubeMeta lambda$getTubeMeta$298(TubeMeta tubeMeta) {
        return tubeMeta;
    }

    @Override // wnb.f
    public xnb.b getKActivityUserIconModel() {
        return null;
    }

    @Override // wnb.f
    public boolean getKisPrefetch() {
        return false;
    }

    public Object getObjectByTag(String str) {
        Object applyOneRefs = PatchProxy.applyOneRefs(str, this, QPhoto.class, "942");
        if (applyOneRefs != PatchProxyResult.class) {
            return applyOneRefs;
        }
        if (str.equals("provider")) {
            return new x7();
        }
        return null;
    }

    public Map<Class, Object> getObjectsByTag(String str) {
        Class<QPhoto> cls;
        x7 x7Var;
        Object applyOneRefs = PatchProxy.applyOneRefs(str, this, QPhoto.class, "943");
        if (applyOneRefs != PatchProxyResult.class) {
            return (Map) applyOneRefs;
        }
        HashMap hashMap = new HashMap();
        if (str.equals("provider")) {
            cls = QPhoto.class;
            x7Var = new x7();
        } else {
            cls = QPhoto.class;
            x7Var = null;
        }
        hashMap.put(cls, x7Var);
        return hashMap;
    }

    @Override // zwb.b
    public /* synthetic */ String toJsonString() {
        return zwb.a.a(this);
    }

    @Override // zwb.b
    public /* synthetic */ byte[] toProtobufByteArray() {
        return zwb.a.b(this);
    }

    public BaseFeed getEntity() {
        return this.mEntity;
    }

    @Override // wnb.f
    @z0.a
    public Set<Integer> getKExposureSet() {
        return this.mExposureSet;
    }

    @Override // dsl.wh
    @z0.a
    public Map<String, Object> getTransientTags() {
        return this.mTransientTags;
    }

    public boolean isActivityTemplate() {
        return this.mEntity instanceof ActivityTemplateFeed;
    }

    public boolean isFeedAggregateTemplate() {
        return this.mEntity instanceof AggregateTemplateFeed;
    }

    public boolean isImageType() {
        return this.mEntity instanceof ImageFeed;
    }

    public boolean isLiveStream() {
        return this.mEntity instanceof LiveStreamFeed;
    }

    public boolean isLocalContentAggregateWeak() {
        return this.mEntity instanceof ContentAggregateWeakFeed;
    }

    public boolean isLocationPermissionFeed() {
        return this.mEntity instanceof LocationPermissionFeed;
    }

    public boolean isOfflineWelcomeType() {
        return this.mEntity instanceof OfflineWelcomeFeed;
    }

    public boolean isUnknownType() {
        return this.mEntity instanceof UnknownFeed;
    }

    static {
        doRegister();
    }

    public QPhoto() {
        if (PatchProxy.applyVoid(this, QPhoto.class, PhotoAdvertisement.COMMENT_ACTIONBAR_STYLE_2)) {
            return;
        }
        this.mPhotoElementMangeList = new HashMap();
        this.mSubject = a.f();
        this.mTransientTags = new HashMap();
        this.mExposureSet = new HashSet<>();
    }

    public static void doRegister() {
        if (PatchProxy.applyVoid(null, QPhoto.class, "1")) {
            return;
        }
        ChannelTemplateFeed.addInvalidFeedChecker();
        if (!PatchProxy.applyVoid(null, w.class, "4")) {
            addInvalidFeedChecker(q.a);
        }
        CommonInsertCardFeed.addInvalidFeedChecker();
        if (!PatchProxy.applyVoid(null, r3.class, "1")) {
            addPhotoWrapperIdProvider(i0.a);
        }
    }

    public static void initKmp() {
        if (PatchProxy.applyVoid(null, QPhoto.class, "93")) {
            return;
        }
        g gVar = g.d;
        gVar.c(new a());
        gVar.d(new b());
    }

    public boolean allowFavourAuthorGuide() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "307");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, o6.b);
    }

    public boolean canDownload() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "596");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        if (isSupportDownloadType() && ((isMine() || isAllowPhotoDownload()) && !m.g(this))) {
            return true;
        }
        return false;
    }

    public boolean canFreeFavorAuthor() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "306");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, new l6(this));
    }

    public boolean canRewarded() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "305");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, p6.b);
    }

    public int clearScreenSameAuthorCount() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "342");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return e.c(this.mEntity, PhotoMeta.class, q6.b);
    }

    public long created() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "273");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).longValue();
        }
        return e.e(this.mEntity, CommonMeta.class, a0.b);
    }

    public boolean disableFollowShoot() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "310");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, r6.b);
    }

    public boolean disableProfileFeed() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "874");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        if (!u6.w8(this.mEntity) && !u6.R8(this.mEntity) && !u6.J8(this.mEntity) && !u6.g9(this.mEntity) && !u6.q8(this.mEntity) && !u6.s8(this.mEntity)) {
            return false;
        }
        return true;
    }

    public boolean disableTranscodeHiddenUserInfo() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "300");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, s6.b);
    }

    public boolean disableViewCountByFilm() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "324");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, t6.b);
    }

    public boolean enableActivityLike() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "387");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, u6.b);
    }

    public boolean enableActivityPressLike() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "388");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, v6.b);
    }

    @Override // wnb.f
    public boolean enableDislikeFunction() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "922");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        CommentMeta commentMeta = getCommentMeta();
        if (commentMeta == null || !commentMeta.mDisableCommentDislike) {
            return true;
        }
        return false;
    }

    public boolean enableFeedCommentPermission() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "384");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        if (getFeedCommentPermissionType() != 0) {
            return true;
        }
        return false;
    }

    public boolean enableFusionSDKFetch() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "293");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        if (getFusionInfo() != null && getFusionInfo().isEnableSDKFetch) {
            return true;
        }
        return false;
    }

    public boolean enableLandscapeMirrorBlur() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "940");
        if (apply == PatchProxyResult.class) {
            apply = e.h(this.mEntity, PhotoMeta.class, w6.b);
        }
        return ((Boolean) apply).booleanValue();
    }

    public boolean enableMissYou() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "303");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, User.class, oh.b);
    }

    public boolean enablePhotoShowIntensifyFollow() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "390");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, x6.b);
    }

    public boolean enableShowLikeList() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "386");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, y6.b);
    }

    public boolean enableShowQuickCommentGuide() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "302");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, z6.b);
    }

    public boolean enableSpecialFocus() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "301");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, a7.b);
    }

    public boolean enableTimeStamp() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "593");
        if (apply == PatchProxyResult.class) {
            apply = e.h(this.mEntity, CommonMeta.class, b0.b);
        }
        return ((Boolean) apply).booleanValue();
    }

    public boolean enableUseEffectLike() {
        FeedLikeEffect feedLikeEffect;
        Object apply = PatchProxy.apply(this, QPhoto.class, "920");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        PhotoMeta photoMeta = getPhotoMeta();
        if (photoMeta == null || (feedLikeEffect = photoMeta.likeEffect) == null) {
            return false;
        }
        return feedLikeEffect.getLikeEffectsAllowed();
    }

    public boolean enableV4Head() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "284");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, b7.b);
    }

    public boolean enableWaSuAuthFetch() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "296");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        if (u6.x9(this) && u6.W6(this).isNeedAuth) {
            return true;
        }
        return false;
    }

    public boolean expectFreeTraffic() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "207");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        BaseFeed baseFeed = this.mEntity;
        if (baseFeed instanceof LiveStreamFeed) {
            return e.a(baseFeed, QLivePlayConfig.class, u.b);
        }
        return e.a(baseFeed, CommonMeta.class, c0.b);
    }

    public int favorAuthorGuideResident() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "308");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return e.c(this.mEntity, PhotoMeta.class, c7.b);
    }

    public long getAcceptTime() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "14");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).longValue();
        }
        return e.e(this.mEntity, CommonMeta.class, d0.b);
    }

    public vw.b getActionReportFetcher() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "624");
        if (apply != PatchProxyResult.class) {
            return (vw.b) apply;
        }
        return (vw.b) e.h(this.mEntity, PhotoMeta.class, d7.b);
    }

    public CDNUrl[] getAdCoverThumbnailUrls() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "322");
        if (apply != PatchProxyResult.class) {
            return (CDNUrl[]) apply;
        }
        return (CDNUrl[]) e.h(this.mEntity, CoverMeta.class, u3.b);
    }

    public int getAdPlayletCurrentTabType() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "796");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return ((Integer) e.h(this.mEntity, PhotoMeta.class, e7.b)).intValue();
    }

    public String getAdRecoExtraInfo() {
        d0 rankFeatures;
        Object apply = PatchProxy.apply(this, QPhoto.class, "829");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        if (getCommonMeta() == null || (rankFeatures = getCommonMeta().getRankFeatures()) == null) {
            return null;
        }
        return rankFeatures.C;
    }

    public PhotoAdvertisementInterface getAdvertisement() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "485");
        if (apply != PatchProxyResult.class) {
            return (PhotoAdvertisementInterface) apply;
        }
        return (PhotoAdvertisementInterface) this.mEntity.get("AD");
    }

    public long getAiCutPhotoStyleId() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "653");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).longValue();
        }
        return e.e(this.mEntity, PhotoMeta.class, f7.b);
    }

    public List<String> getAiRecommendMsgList() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "35");
        if (apply != PatchProxyResult.class) {
            return (List) apply;
        }
        return (List) e.h(this.mEntity, PhotoMeta.class, g7.b);
    }

    public VideoAiSmartSpeedConfig getAiSmartSpeedConfig() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "917");
        if (apply != PatchProxyResult.class) {
            return (VideoAiSmartSpeedConfig) apply;
        }
        return (VideoAiSmartSpeedConfig) e.h(this.mEntity, PhotoMeta.class, h7.b);
    }

    public AiSubtitleInfo getAiSubtitleInfo() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "260");
        if (apply != PatchProxyResult.class) {
            return (AiSubtitleInfo) apply;
        }
        return (AiSubtitleInfo) e.h(this.mEntity, PhotoMeta.class, i7.b);
    }

    public int getAlreadyShowCommentIconType() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "728");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return e.c(this.mEntity, PhotoMeta.class, j7.b);
    }

    public boolean getAlreadyShowSpecialText() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "730");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, k7.b);
    }

    public AnalysisEntranceModel getAnalysisEntrance() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "660");
        if (apply != PatchProxyResult.class) {
            return (AnalysisEntranceModel) apply;
        }
        return (AnalysisEntranceModel) e.h(this.mEntity, PhotoMeta.class, l7.b);
    }

    public int getAtMePhotoPrivacyStatus() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "408");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return e.c(this.mEntity, PhotoMeta.class, m7.b);
    }

    public String getAtlasDetailTitle() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "765");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return e.f(this.mEntity, PhotoMeta.class, n7.b);
    }

    public int[] getAtlasIndices() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "533");
        if (apply != PatchProxyResult.class) {
            return (int[]) apply;
        }
        return (int[]) e.h(this.mEntity, ImageMeta.class, o4.b);
    }

    public ImageMeta.Atlas getAtlasInfo() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "535");
        if (apply != PatchProxyResult.class) {
            return (ImageMeta.Atlas) apply;
        }
        return (ImageMeta.Atlas) e.h(this.mEntity, ImageMeta.class, a5.b);
    }

    @z0.a
    public List<String> getAtlasList() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "531");
        if (apply != PatchProxyResult.class) {
            return (List) apply;
        }
        return (List) e.i(this.mEntity, ImageMeta.class, p4.b, new ArrayList());
    }

    public int getAtlasListSize() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "532");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        List<String> atlasList = getAtlasList();
        if (atlasList != null) {
            return atlasList.size();
        }
        return 0;
    }

    public AtlasLivePhotoMeta.AtlasLivePhotoInfo[] getAtlasLivePhotoInfos() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "550");
        if (apply != PatchProxyResult.class) {
            return (AtlasLivePhotoMeta.AtlasLivePhotoInfo[]) apply;
        }
        return (AtlasLivePhotoMeta.AtlasLivePhotoInfo[]) e.h(this.mEntity, AtlasLivePhotoMeta.class, y.b);
    }

    public CDNUrl[] getAtlasMusicCdn() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "524");
        if (apply != PatchProxyResult.class) {
            return (CDNUrl[]) apply;
        }
        return (CDNUrl[]) e.h(this.mEntity, ImageMeta.class, a1.b);
    }

    public float getAtlasMusicVolume() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "522");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).floatValue();
        }
        return ((Float) e.i(this.mEntity, ImageMeta.class, q4.b, Float.valueOf(0.5f))).floatValue();
    }

    public ImageMeta.AtlasCoverSize[] getAtlasSizes() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "525");
        if (apply != PatchProxyResult.class) {
            return (ImageMeta.AtlasCoverSize[]) apply;
        }
        return (ImageMeta.AtlasCoverSize[]) e.h(this.mEntity, ImageMeta.class, b1.b);
    }

    public String getBasedInsertPhotoId() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "844");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return e.f(this.mEntity, PhotoMeta.class, o7.b);
    }

    public BigVFollowGuideInfo getBigVFollowGuideInfo() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "42");
        if (apply != PatchProxyResult.class) {
            return (BigVFollowGuideInfo) apply;
        }
        return (BigVFollowGuideInfo) e.h(this.mEntity, PhotoMeta.class, p7.b);
    }

    @Override // com.smile.gifmaker.mvps.utils.DefaultSyncable, qye.b
    public String getBizId() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "676");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return this.mEntity.getBizId();
    }

    public float getBns() {
        PhotoQualityInfo photoQualityInfo;
        Object apply = PatchProxy.apply(this, QPhoto.class, "826");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).floatValue();
        }
        if (getCommonMeta() == null || (photoQualityInfo = getCommonMeta().mPhotoQualityInfo) == null) {
            return 0.0f;
        }
        return photoQualityInfo.getBns();
    }

    public BottomComponentMaterial getBottomComponentMaterial() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "407");
        if (apply != PatchProxyResult.class) {
            return (BottomComponentMaterial) apply;
        }
        return (BottomComponentMaterial) e.h(this.mEntity, PhotoMeta.class, q7.b);
    }

    public BottomEntryInfoModel getBottomEntryInfo() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "431");
        if (apply != PatchProxyResult.class) {
            return (BottomEntryInfoModel) apply;
        }
        return (BottomEntryInfoModel) e.h(this.mEntity, LiveStreamModel.class, c.b);
    }

    public BottomMaskInfo getBottomMaskInfo() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "647");
        if (apply != PatchProxyResult.class) {
            return (BottomMaskInfo) apply;
        }
        return (BottomMaskInfo) e.h(this.mEntity, PhotoMeta.class, r7.b);
    }

    public int getCacheType() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "98");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return e.c(this.mEntity, PhotoMeta.class, f5.b);
    }

    public String getCaption() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "247");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return (String) e.h(this.mEntity, CommonMeta.class, e0.b);
    }

    public String getCaptionIpLocation() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "254");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return (String) e.h(this.mEntity, CommonMeta.class, f0.b);
    }

    public CaptionSearchInfo getCaptionSearchInfo() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "264");
        if (apply != PatchProxyResult.class) {
            return (CaptionSearchInfo) apply;
        }
        return (CaptionSearchInfo) e.h(this.mEntity, CommonMeta.class, g0.b);
    }

    public int getCaptionShowLine() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "880");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return ((Integer) e.h(this.mEntity, PhotoMeta.class, s7.b)).intValue();
    }

    public String getCaptionSpliceAnnotation() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "255");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return (String) e.h(this.mEntity, CommonMeta.class, h0.b);
    }

    public String getCaptionTitle() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "267");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return (String) e.h(this.mEntity, CommonMeta.class, i0.b);
    }

    public String getCaptionToComment() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "253");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return (String) e.h(this.mEntity, CommonMeta.class, j0.b);
    }

    public CoCreateInfo getCoCreateInfo() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "781");
        if (apply != PatchProxyResult.class) {
            return (CoCreateInfo) apply;
        }
        return (CoCreateInfo) e.h(this.mEntity, PhotoMeta.class, t7.b);
    }

    public CoCreateInvitationInfo getCoCreateInvitationInfo() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "785");
        if (apply != PatchProxyResult.class) {
            return (CoCreateInvitationInfo) apply;
        }
        return (CoCreateInvitationInfo) e.h(this.mEntity, PhotoMeta.class, u7.b);
    }

    public int getColor() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "362");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return e.c(this.mEntity, CommonMeta.class, k0.b);
    }

    public ColumnMeta getColumnMeta() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "602");
        if (apply != PatchProxyResult.class) {
            return (ColumnMeta) apply;
        }
        return (ColumnMeta) this.mEntity.b(ColumnMeta.class);
    }

    public CommentMeta getCommentMeta() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "603");
        if (apply != PatchProxyResult.class) {
            return (CommentMeta) apply;
        }
        return (CommentMeta) this.mEntity.b(CommentMeta.class);
    }

    public List<DynamicTabInfo> getCommentPanelDynamicTabsInfo() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "710");
        if (apply != PatchProxyResult.class) {
            return (List) apply;
        }
        return (List) e.h(this.mEntity, PhotoMeta.class, v7.b);
    }

    public int getCommentPanelTabsCount() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "741");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return e.c(this.mEntity, PhotoMeta.class, w7.b);
    }

    public boolean getCommentPhotoInfoSucceed() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "707");
        if (apply == PatchProxyResult.class) {
            apply = e.h(this.mEntity, PhotoMeta.class, x7.b);
        }
        return ((Boolean) apply).booleanValue();
    }

    public CommentPublishSourceInfo getCommentPublishSourceInfo() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "268");
        if (apply != PatchProxyResult.class) {
            return (CommentPublishSourceInfo) apply;
        }
        return (CommentPublishSourceInfo) e.h(this.mEntity, CommonMeta.class, l0.b);
    }

    @z0.a
    public String getCommentSortTypeStr() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "744");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return e.f(this.mEntity, PhotoMeta.class, y7.b);
    }

    public CommonMeta getCommonMeta() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "598");
        if (apply != PatchProxyResult.class) {
            return (CommonMeta) apply;
        }
        return (CommonMeta) this.mEntity.b(CommonMeta.class);
    }

    public int getContinuePlayStrategy() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "290");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return e.c(this.mEntity, VideoMeta.class, wg.b);
    }

    public ConversationalAiInfo getConversationalInfo() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "108");
        if (apply != PatchProxyResult.class) {
            return (ConversationalAiInfo) apply;
        }
        return (ConversationalAiInfo) e.h(this.mEntity, CommonMeta.class, m0.b);
    }

    public CoronaExpParams getCoronaExpParams() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "774");
        if (apply != PatchProxyResult.class) {
            return (CoronaExpParams) apply;
        }
        return (CoronaExpParams) e.h(this.mEntity, CoronaModelMeta.class, r3.b);
    }

    public CoronaFeedVipInfo getCoronaFeedVipInfo() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "773");
        if (apply != PatchProxyResult.class) {
            return (CoronaFeedVipInfo) apply;
        }
        return (CoronaFeedVipInfo) e.h(this.mEntity, CoronaModelMeta.class, s3.b);
    }

    public float getCoverAspectRatioPrioritizeAdCover() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "361");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).floatValue();
        }
        float a = dx.f.a(this.mEntity);
        if (a < 0.0f) {
            return CoverMetaExt.getCoverAspectRatioPrioritizeAdCover((CoverMeta) this.mEntity.b(CoverMeta.class), (CommonMeta) this.mEntity.b(CommonMeta.class));
        }
        return a;
    }

    public CoverMeta getCoverMeta() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "600");
        if (apply != PatchProxyResult.class) {
            return (CoverMeta) apply;
        }
        return u6.x3(this.mEntity);
    }

    public String getCoverPlaceholderColor() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "110");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        CoverPlaceholderColor coverPlaceholderColor = (CoverPlaceholderColor) e.h(this.mEntity, CoverMeta.class, v3.b);
        if (coverPlaceholderColor != null) {
            if (j.e()) {
                return coverPlaceholderColor.getDarkRgb();
            }
            return coverPlaceholderColor.getLightRgb();
        }
        return null;
    }

    @Deprecated
    public String getCoverThumbnailUrl() {
        return (String) e.h(this.mEntity, CoverMeta.class, w3.b);
    }

    public CDNUrl[] getCoverThumbnailUrls() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "320");
        if (apply != PatchProxyResult.class) {
            return (CDNUrl[]) apply;
        }
        return (CDNUrl[]) e.h(this.mEntity, CoverMeta.class, x3.b);
    }

    @Deprecated
    public String getCoverUrl() {
        return (String) e.h(this.mEntity, CoverMeta.class, y3.b);
    }

    public CDNUrl[] getCoverUrls() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "319");
        if (apply != PatchProxyResult.class) {
            return (CDNUrl[]) apply;
        }
        return (CDNUrl[]) e.h(this.mEntity, CoverMeta.class, z3.b);
    }

    public float getCpm() {
        PhotoQualityInfo photoQualityInfo;
        Object apply = PatchProxy.apply(this, QPhoto.class, "825");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).floatValue();
        }
        if (getCommonMeta() == null || (photoQualityInfo = getCommonMeta().mPhotoQualityInfo) == null) {
            return 0.0f;
        }
        return photoQualityInfo.getCpm();
    }

    public int getCurrentPosition() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "5");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return e.c(this.mEntity, CommonMeta.class, n0.b);
    }

    public CDNUrl getDefaultVideoCdnUrl() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "693");
        if (apply != PatchProxyResult.class) {
            return (CDNUrl) apply;
        }
        return (CDNUrl) Optional.fromNullable((CDNUrl) e.h(this.mEntity, VideoMeta.class, a3.b)).or(new CDNUrl("", ""));
    }

    public int getDelay() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "351");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return e.c(this.mEntity, ExtMeta.class, g4.b);
    }

    public float getDetailDisplayAspectRatio() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "588");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).floatValue();
        }
        float detailRealAspectRatio = getDetailRealAspectRatio();
        if (isKtvSong() && detailRealAspectRatio > 1.0f) {
            return 1.0f;
        }
        return detailRealAspectRatio;
    }

    public float getDetailRealAspectRatio() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "589");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).floatValue();
        }
        if (getHeight() == 0) {
            return 1.0f;
        }
        return getWidth() / getHeight();
    }

    public int getDirection() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "469");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return e.c(this.mEntity, CommonMeta.class, o0.b);
    }

    public String getDisclaimerMessage() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "563");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        if (x.s0(this)) {
            return r1.q(2131832000);
        }
        DisclaimergeMessage M = x.M(this.mEntity);
        if (M != null && !TextUtils.x(M.getContent())) {
            return M.getContent();
        }
        return (String) e.h(this.mEntity, PhotoMeta.class, z7.b);
    }

    public String getDisplayTime() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "561");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return (String) e.h(this.mEntity, PhotoMeta.class, a8.b);
    }

    public int getDominoRelatedGuideExitStrategy() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "673");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return e.c(this.mEntity, PhotoMeta.class, b8.b);
    }

    public String getDominoRelatedPhotoGuideText() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "672");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return (String) e.h(this.mEntity, PhotoMeta.class, c8.b);
    }

    public DumpTagInfo getDumpTagInfo() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "373");
        if (apply != PatchProxyResult.class) {
            return (DumpTagInfo) apply;
        }
        return (DumpTagInfo) e.h(this.mEntity, LiveStreamModel.class, d.b);
    }

    public EditInfo getEditInfo() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "651");
        if (apply != PatchProxyResult.class) {
            return (EditInfo) apply;
        }
        return (EditInfo) e.h(this.mEntity, PhotoMeta.class, d8.b);
    }

    public boolean getEditorAddItemShowed() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "739");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, e8.b);
    }

    public boolean getEnableAuthorAigcSubtitle() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "258");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        AiSubtitleInfo aiSubtitleInfo = getAiSubtitleInfo();
        if (aiSubtitleInfo != null && aiSubtitleInfo.getEnableAiSubtitle()) {
            return true;
        }
        return false;
    }

    public boolean getEnableCommentPhotoInfoRequest() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "711");
        if (apply == PatchProxyResult.class) {
            apply = e.h(this.mEntity, PhotoMeta.class, f8.b);
        }
        return ((Boolean) apply).booleanValue();
    }

    public boolean getEnableMoveAd() {
        d0 rankFeatures;
        Object apply = PatchProxy.apply(this, QPhoto.class, "827");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        if (getCommonMeta() == null || (rankFeatures = getCommonMeta().getRankFeatures()) == null || !rankFeatures.B) {
            return false;
        }
        return true;
    }

    public String getExpTag() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "365");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return (String) e.h(this.mEntity, CommonMeta.class, p0.b);
    }

    public ExtEntryModel getExtEntryModel() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "360");
        if (apply != PatchProxyResult.class) {
            return (ExtEntryModel) apply;
        }
        return (ExtEntryModel) e.h(this.mEntity, PhotoMeta.class, g8.b);
    }

    public long getExtraSaveProgressTime() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "277");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).longValue();
        }
        return e.e(this.mEntity, PhotoMeta.class, h8.b);
    }

    public CDNUrl[] getFFCoverThumbnailUrls() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "321");
        if (apply != PatchProxyResult.class) {
            return (CDNUrl[]) apply;
        }
        return (CDNUrl[]) e.h(this.mEntity, CoverMeta.class, a4.b);
    }

    public FansGroupV2Info getFansGroupInfo() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "26");
        if (apply != PatchProxyResult.class) {
            return (FansGroupV2Info) apply;
        }
        return (FansGroupV2Info) e.h(this.mEntity, User.class, ph.b);
    }

    public FansTopMockFeedInfo getFansMockFeedInfo() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "645");
        if (apply != PatchProxyResult.class) {
            return (FansTopMockFeedInfo) apply;
        }
        return (FansTopMockFeedInfo) e.h(this.mEntity, PhotoMeta.class, i8.b);
    }

    public FansTopCommentTopBarInfo getFansTopCommentTopBarInfo() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "92");
        if (apply != PatchProxyResult.class) {
            return (FansTopCommentTopBarInfo) apply;
        }
        if (getPhotoMeta() == null) {
            return null;
        }
        return getPhotoMeta().mFansTopCommentTopBarInfo;
    }

    public String getFansTopIconUrl() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "85");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        if (getPhotoMeta() == null) {
            return null;
        }
        return getPhotoMeta().mFansTopIconUrl;
    }

    public String getFansTopPurchaseText() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "84");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        if (getPhotoMeta() == null) {
            return null;
        }
        return getPhotoMeta().mFansTopPurchaseText;
    }

    public String getFansTopPurchaseUrl() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "83");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return getPhotoMeta().mFansTopPurchaseUrl;
    }

    public FansTopDisplayStyle getFansTopStyle() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "240");
        if (apply != PatchProxyResult.class) {
            return (FansTopDisplayStyle) apply;
        }
        return (FansTopDisplayStyle) e.h(this.mEntity, CommonMeta.class, q0.b);
    }

    public FastCommentInfo getFastCommentInfo() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "399");
        if (apply != PatchProxyResult.class) {
            return (FastCommentInfo) apply;
        }
        return (FastCommentInfo) e.h(this.mEntity, PhotoMeta.class, j8.b);
    }

    public int getFastCommentType() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "663");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return ((Integer) e.h(this.mEntity, PhotoMeta.class, k8.b)).intValue();
    }

    public int getFeatureToTabGuideMaskPhotoType() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "721");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return e.c(this.mEntity, PhotoMeta.class, l8.b);
    }

    public String getFeedBottomColor() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "109");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        LightDarkColorModel lightDarkColorModel = (LightDarkColorModel) e.h(this.mEntity, CommonMeta.class, r0.b);
        if (lightDarkColorModel != null) {
            if (j.e()) {
                return lightDarkColorModel.getColorDarkMode();
            }
            return lightDarkColorModel.getColorLightMode();
        }
        return null;
    }

    public int getFeedCommentPermissionType() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "383");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return e.c(this.mEntity, PhotoMeta.class, m8.b);
    }

    public FeedLifeTracker getFeedLifeTracker() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "152");
        if (apply != PatchProxyResult.class) {
            return (FeedLifeTracker) apply;
        }
        return (FeedLifeTracker) e.h(this.mEntity, CommonMeta.class, s0.b);
    }

    public FeedLogCtx getFeedLogCtx() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "375");
        if (apply != PatchProxyResult.class) {
            return (FeedLogCtx) apply;
        }
        CommonMeta commonMeta = (CommonMeta) this.mEntity.b(CommonMeta.class);
        if (commonMeta != null) {
            return commonMeta.mFeedLogCtx;
        }
        return null;
    }

    public RelateRecoInfo getFeedRelateRecoInfo() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "105");
        if (apply != PatchProxyResult.class) {
            return (RelateRecoInfo) apply;
        }
        return (RelateRecoInfo) e.h(this.mEntity, CommonMeta.class, t0.b);
    }

    public User getFeedShareUser() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "99");
        if (apply != PatchProxyResult.class) {
            return (User) apply;
        }
        return (User) e.h(this.mEntity, CommonMeta.class, u0.b);
    }

    public User getFeedShareUserInFriend() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "113");
        if (apply != PatchProxyResult.class) {
            return (User) apply;
        }
        return (User) e.h(this.mEntity, CommonMeta.class, v0.b);
    }

    public FeedShareView getFeedShareView() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "100");
        if (apply != PatchProxyResult.class) {
            return (FeedShareView) apply;
        }
        return (FeedShareView) e.h(this.mEntity, CommonMeta.class, w0.b);
    }

    public PostStatus getFeedStatus() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "622");
        if (apply != PatchProxyResult.class) {
            return (PostStatus) apply;
        }
        return (PostStatus) e.h(this.mEntity, PhotoMeta.class, n8.b);
    }

    public String getFeedbackDetailParams() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "662");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return (String) e.h(this.mEntity, PhotoMeta.class, o8.b);
    }

    public List<String> getFeedbackEntryIdList() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "661");
        if (apply != PatchProxyResult.class) {
            return (List) apply;
        }
        return (List) e.h(this.mEntity, PhotoMeta.class, p8.b);
    }

    public int getFilterAbnormalPhotoReason() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "611");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return ((Integer) e.i(this.mEntity, PhotoMeta.class, q8.b, 0)).intValue();
    }

    public int getFilterStatus() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "606");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return ((Integer) e.i(this.mEntity, PhotoMeta.class, r8.b, 0)).intValue();
    }

    public FindAtlasCommentInfoItem[] getFindAtlasDetailCardComment() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "832");
        if (apply != PatchProxyResult.class) {
            return (FindAtlasCommentInfoItem[]) apply;
        }
        return (FindAtlasCommentInfoItem[]) e.h(this.mEntity, PhotoMeta.class, s8.b);
    }

    public String getFindInsertPhotoId() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "803");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return e.f(this.mEntity, CommonMeta.class, x0.b);
    }

    public String getFindInsertSource() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "801");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return e.f(this.mEntity, CommonMeta.class, y0.b);
    }

    public FindTkInfoData getFindTkInfoData() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "778");
        if (apply != PatchProxyResult.class) {
            return (FindTkInfoData) apply;
        }
        return (FindTkInfoData) e.h(this.mEntity, FindTkFeedMeta.class, i4.b);
    }

    public FindTkFeedMeta getFindTkModel() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "777");
        if (apply != PatchProxyResult.class) {
            return (FindTkFeedMeta) apply;
        }
        return (FindTkFeedMeta) this.mEntity.b(FindTkFeedMeta.class);
    }

    public float getFirstScreenShowRatio() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "819");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).floatValue();
        }
        return ((Float) e.i(this.mEntity, CommonMeta.class, z0.b, Float.valueOf(0.0f))).floatValue();
    }

    public String getFixedColor() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "94");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        if (getPhotoMeta() == null) {
            return null;
        }
        return getPhotoMeta().mFixedColor;
    }

    public com.kuaishou.android.model.mix.a getFixedMarqueeCache() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "102");
        if (apply != PatchProxyResult.class) {
            return (com.kuaishou.android.model.mix.a) apply;
        }
        return (com.kuaishou.android.model.mix.a) e.h(this.mEntity, CommonMeta.class, a1.b);
    }

    public FlashPhotoTemplate getFlashPhotoTemplate() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "291");
        if (apply != PatchProxyResult.class) {
            return (FlashPhotoTemplate) apply;
        }
        return (FlashPhotoTemplate) e.h(this.mEntity, VideoMeta.class, xg.b);
    }

    public FollowGuideInfo getFollowGuideInfo() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "393");
        if (apply != PatchProxyResult.class) {
            return (FollowGuideInfo) apply;
        }
        return (FollowGuideInfo) e.h(this.mEntity, PhotoMeta.class, t8.b);
    }

    public FollowShootModel getFollowShootModel() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "411");
        if (apply != PatchProxyResult.class) {
            return (FollowShootModel) apply;
        }
        return (FollowShootModel) e.h(this.mEntity, PhotoMeta.class, u8.b);
    }

    public boolean getFollowUndertake() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "591");
        if (apply == PatchProxyResult.class) {
            apply = e.h(this.mEntity, CommonMeta.class, b1.b);
        }
        return ((Boolean) apply).booleanValue();
    }

    public Map<String, String> getForwardStatsParams() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "25");
        if (apply != PatchProxyResult.class) {
            return (Map) apply;
        }
        return (Map) e.h(this.mEntity, CommonMeta.class, c1.b);
    }

    public FriendTabUnreadRecoCollection getFriendTabUnreadRecoCollection() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "599");
        if (apply != PatchProxyResult.class) {
            return (FriendTabUnreadRecoCollection) apply;
        }
        CommonMeta commonMeta = getCommonMeta();
        if (commonMeta == null) {
            return null;
        }
        return commonMeta.mFriendTabUnreadRecoCollection;
    }

    public String getFullSource() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "396");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return u6.g4(this.mEntity);
    }

    public FusionInfo getFusionInfo() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "297");
        if (apply != PatchProxyResult.class) {
            return (FusionInfo) apply;
        }
        return u6.h4(this.mEntity);
    }

    public String getGeminiAuthorLivingSchema() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "714");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return e.f(this.mEntity, PhotoMeta.class, v8.b);
    }

    public String getGeminiCacheItemType() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "808");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return e.f(this.mEntity, CommonMeta.class, d1.b);
    }

    public List<String> getGeminiInternalDisplayText() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "822");
        if (apply != PatchProxyResult.class) {
            return (List) apply;
        }
        return (List) e.h(this.mEntity, CommonMeta.class, e1.b);
    }

    public String getGeminiOverrideExpTag() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "366");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return (String) e.h(this.mEntity, CommonMeta.class, f1.b);
    }

    public String getGeminiOverrideServerExpTag() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "367");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return (String) e.h(this.mEntity, CommonMeta.class, g1.b);
    }

    public long getGeminiPhotoReduceTime() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "838");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).longValue();
        }
        return e.e(this.mEntity, PhotoMeta.class, w8.b);
    }

    public float getGpm() {
        PhotoQualityInfo photoQualityInfo;
        Object apply = PatchProxy.apply(this, QPhoto.class, "824");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).floatValue();
        }
        if (getCommonMeta() == null || (photoQualityInfo = getCommonMeta().mPhotoQualityInfo) == null) {
            return 0.0f;
        }
        return photoQualityInfo.getGpm();
    }

    @Override // a6c.b
    @z0.a
    public String getGrootId() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "791");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return this.mEntity.getGrootId();
    }

    @z0.a
    public CDNUrl[] getH265VideoUrls() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "313");
        if (apply != PatchProxyResult.class) {
            return (CDNUrl[]) apply;
        }
        CDNUrl[] cDNUrlArr = (CDNUrl[]) e.h(this.mEntity, VideoMeta.class, yg.b);
        if (cDNUrlArr == null) {
            return new CDNUrl[0];
        }
        return cDNUrlArr;
    }

    public CDNUrl[] getH265VideoUrlsNullable() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "317");
        if (apply != PatchProxyResult.class) {
            return (CDNUrl[]) apply;
        }
        return (CDNUrl[]) e.h(this.mEntity, VideoMeta.class, zg.b);
    }

    public boolean getHasClickedToDetail() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "180");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, x8.b);
    }

    public boolean getHasCommentAiPresetShowed() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "738");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, y8.b);
    }

    public boolean getHasCommentSurveyShowed() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "736");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, z8.b);
    }

    public boolean getHasRequestFollowPushInfo() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "184");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, a9.b);
    }

    public boolean getHasShow() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "166");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, b9.b);
    }

    public boolean getHasShownNegativeSnackBar() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "837");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, c9.b);
    }

    public int getHeTuLevel1CategoryId() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "356");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return e.c(this.mEntity, PhotoMeta.class, d9.b);
    }

    public int getHeTuLevel1CategoryIdForNew() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "357");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return e.c(this.mEntity, PhotoMeta.class, e9.b);
    }

    public int getHeTuLevel2CategoryId() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "358");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return e.c(this.mEntity, PhotoMeta.class, f9.b);
    }

    public int getHeight() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "353");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return e.c(this.mEntity, CommonMeta.class, h1.b);
    }

    public List<Float> getHetuEmbedding64() {
        MmuHetuEmbeddingInfo mmuHetuEmbeddingInfo;
        Object apply = PatchProxy.apply(this, QPhoto.class, "830");
        if (apply != PatchProxyResult.class) {
            return (List) apply;
        }
        if (getCommonMeta() == null || (mmuHetuEmbeddingInfo = getCommonMeta().mHetuEmbeddingInfo) == null) {
            return null;
        }
        return mmuHetuEmbeddingInfo.getEmbeddingFloat64();
    }

    public List<Integer> getHetuEmbedding8() {
        MmuHetuEmbeddingInfo mmuHetuEmbeddingInfo;
        Object apply = PatchProxy.apply(this, QPhoto.class, "831");
        if (apply != PatchProxyResult.class) {
            return (List) apply;
        }
        if (getCommonMeta() == null || (mmuHetuEmbeddingInfo = getCommonMeta().mHetuEmbeddingInfo) == null) {
            return null;
        }
        return mmuHetuEmbeddingInfo.getEmbeddingInt8();
    }

    public HighlightTimeEncourageInfo getHighlightTimeEncourageInfo() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "369");
        if (apply != PatchProxyResult.class) {
            return (HighlightTimeEncourageInfo) apply;
        }
        return (HighlightTimeEncourageInfo) e.h(this.mEntity, PhotoMeta.class, g9.b);
    }

    public d getHorizontalVideoInfoProvider() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "628");
        if (apply != PatchProxyResult.class) {
            return (d) apply;
        }
        return (d) e.h(this.mEntity, PhotoMeta.class, h9.b);
    }

    public HotSpotReportInfo getHotSpotReportInfo() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "877");
        if (apply != PatchProxyResult.class) {
            return (HotSpotReportInfo) apply;
        }
        return (HotSpotReportInfo) e.h(this.mEntity, PhotoMeta.class, i9.b);
    }

    public List<HotCommentInfoItem> getHotspotFeedHotComments() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "161");
        if (apply != PatchProxyResult.class) {
            return (List) apply;
        }
        return (List) e.h(this.mEntity, PhotoMeta.class, j9.b);
    }

    public List<HotCommentInfoItem> getHotspotSlideFeedHotComments() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "163");
        if (apply != PatchProxyResult.class) {
            return (List) apply;
        }
        return (List) e.h(this.mEntity, PhotoMeta.class, k9.b);
    }

    public IMSideBarToastInfo getIMSideBarToastInfo() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "639");
        if (apply != PatchProxyResult.class) {
            return (IMSideBarToastInfo) apply;
        }
        return (IMSideBarToastInfo) e.h(this.mEntity, PhotoMeta.class, l9.b);
    }

    public int getImageDetailGroupId() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "810");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return e.c(this.mEntity, CommonMeta.class, i1.b);
    }

    public ImageMeta getImageMeta() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "601");
        if (apply != PatchProxyResult.class) {
            return (ImageMeta) apply;
        }
        return u6.x4(this.mEntity);
    }

    public String getIndexChangeReason() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "151");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        FeedLifeTracker feedLifeTracker = getFeedLifeTracker();
        if (feedLifeTracker != null) {
            return feedLifeTracker.mIndexChangeReason;
        }
        return null;
    }

    public int getInjectType() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "49");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return e.c(this.mEntity, PhotoMeta.class, m9.b);
    }

    public String getInputPromptGuide() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "348");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return e.f(this.mEntity, PhotoMeta.class, n9.b);
    }

    public String getInsertMoment() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "855");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return e.f(this.mEntity, PhotoMeta.class, o9.b);
    }

    public int getInsertPhotoIndex() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "848");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return e.c(this.mEntity, PhotoMeta.class, p9.b);
    }

    public int getInsertRequestCount() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "846");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return e.c(this.mEntity, PhotoMeta.class, q9.b);
    }

    public String getInsertSource() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "842");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return e.f(this.mEntity, PhotoMeta.class, r9.b);
    }

    public int getInteractStickerType() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "416");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return e.c(this.mEntity, PhotoMeta.class, s9.b);
    }

    public List<String> getInternalDisplayText() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "821");
        if (apply != PatchProxyResult.class) {
            return (List) apply;
        }
        return (List) e.h(this.mEntity, CommonMeta.class, j1.b);
    }

    public boolean getIsAutoSlide() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "817");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, CommonMeta.class, k1.b);
    }

    public boolean getIsCoverPlaying() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "186");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, t9.b);
    }

    public boolean getIsDisableInsertRecommendPhoto() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "833");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, u9.b);
    }

    public boolean getIsFirstScreen() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "815");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, CommonMeta.class, l1.b);
    }

    public boolean getIsFromDetailSlideContinuePlay() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "178");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, v9.b);
    }

    public boolean getIsGeminiCacheItem() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "806");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, CommonMeta.class, m1.b);
    }

    public boolean getIsGeminiNoNetCacheItem() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "813");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, CommonMeta.class, n1.b);
    }

    public boolean getIsHardAd() {
        d0 rankFeatures;
        Object apply = PatchProxy.apply(this, QPhoto.class, "828");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        if (getCommonMeta() == null || (rankFeatures = getCommonMeta().getRankFeatures()) == null || !rankFeatures.A) {
            return false;
        }
        return true;
    }

    public String getIsHotPrefetchWhenUnSelected() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "797");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return e.f(this.mEntity, CommonMeta.class, o1.b);
    }

    public boolean getIsTubePayCollection() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "835");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, w9.b);
    }

    public boolean getItemHasAttach() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "168");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, x9.b);
    }

    @Override // wnb.f
    public int getKAtlasType() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "887");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        ImageMeta imageMeta = (ImageMeta) this.mEntity.b(ImageMeta.class);
        if (!isImageType() || imageMeta == null) {
            return 0;
        }
        if (!imageMeta.isAtlasPhotos() && !imageMeta.isLongPhotos()) {
            if (imageMeta.getSinglePictureIfValid() == null) {
                return 0;
            }
            return imageMeta.getSinglePictureIfValid().mType;
        }
        return imageMeta.mAtlas.mType;
    }

    @Override // wnb.f
    public long getKAuthorId() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "889");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).longValue();
        }
        String R6 = u6.R6(this.mEntity);
        if (!TextUtils.x(R6)) {
            try {
                return Long.valueOf(R6).longValue();
            } catch (Exception unused) {
                return 0L;
            }
        }
        return 0L;
    }

    @Override // wnb.f
    public int getKCacheType() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "939");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return e.c(this.mEntity, PhotoMeta.class, f5.b);
    }

    @Override // wnb.f
    public String getKCaption() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "248");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return getCaption();
    }

    @Override // wnb.f
    public String getKCaptionSpliceAnnotation() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "250");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return getCaptionSpliceAnnotation();
    }

    @Override // wnb.f
    public String getKCaptionTitle() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "249");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return getCaptionTitle();
    }

    @Override // wnb.f
    public xnb.d getKCoCreateInfo() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "930");
        if (apply != PatchProxyResult.class) {
            return (xnb.d) apply;
        }
        return getCoCreateInfo();
    }

    @Override // wnb.f
    public String getKCommentSortTypeStr() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "913");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        String commentSortTypeStr = getCommentSortTypeStr();
        if (TextUtils.x(getCommentSortTypeStr())) {
            return "";
        }
        return commentSortTypeStr;
    }

    @Override // wnb.f
    public float getKCoverSizeHeight() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "905");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).floatValue();
        }
        if (getCoverMeta() == null || getCoverMeta().mOverrideCoverSize == null) {
            return 0.0f;
        }
        return getCoverMeta().mOverrideCoverSize.mHeight;
    }

    @Override // wnb.f
    public float getKCoverSizeWidth() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "904");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).floatValue();
        }
        if (getCoverMeta() == null || getCoverMeta().mOverrideCoverSize == null) {
            return 0.0f;
        }
        return getCoverMeta().mOverrideCoverSize.mWidth;
    }

    @Override // wnb.f
    public List<axb.a> getKCoverThumbnailUrls() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "909");
        if (apply != PatchProxyResult.class) {
            return (List) apply;
        }
        CDNUrl[] coverThumbnailUrls = getCoverThumbnailUrls();
        if (coverThumbnailUrls == null) {
            return null;
        }
        return o5n.j.a(coverThumbnailUrls);
    }

    @Override // wnb.f
    public String getKCreateTimeRawText() {
        CoverCommonTagsModel coverCommonTagsModel;
        CoverCommonTagLabelModel coverCommonTagLabelModel;
        RichTextMeta richTextMeta;
        Object apply = PatchProxy.apply(this, QPhoto.class, "934");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        CommonMeta commonMeta = getCommonMeta();
        if (commonMeta == null || (coverCommonTagsModel = commonMeta.mCoverCommonTags) == null || (coverCommonTagLabelModel = coverCommonTagsModel.mLeftTopTag) == null || coverCommonTagLabelModel.tagType != 232 || (richTextMeta = coverCommonTagLabelModel.mTextV2) == null) {
            return null;
        }
        return richTextMeta.mRawText;
    }

    @Override // wnb.f
    public long getKCreatedTime() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "927");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).longValue();
        }
        CommonMeta commonMeta = getCommonMeta();
        if (commonMeta == null) {
            return -1L;
        }
        return commonMeta.mCreated;
    }

    @Override // wnb.f
    public boolean getKDisableCommentDislike() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "916");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        if (getCommentMeta() == null) {
            return false;
        }
        return getCommentMeta().mDisableCommentDislike;
    }

    @Override // wnb.f
    public boolean getKDisableCommentLikeAnimation() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "915");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        if ((getPhotoMeta() != null && getPhotoMeta().mFeedSwitches != null && getPhotoMeta().mFeedSwitches.mDisableCommentLikeAnimation) || u6.J7(this.mEntity)) {
            return true;
        }
        return false;
    }

    @Override // wnb.f
    public String getKDisclaimerMessage() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "228");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return getDisclaimerMessage();
    }

    @Override // wnb.f
    public i getKDisclaimerMessageV2() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "229");
        if (apply != PatchProxyResult.class) {
            return (i) apply;
        }
        return x.M(this.mEntity);
    }

    @Override // wnb.f
    public String getKDisplayTime() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "935");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        PhotoMeta photoMeta = getPhotoMeta();
        if (photoMeta == null) {
            return null;
        }
        return photoMeta.mDisplayTime;
    }

    @Override // wnb.f
    public boolean getKEnableTimestamp() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "926");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return enableTimeStamp();
    }

    @Override // wnb.f
    public wnb.a getKEntity() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "233");
        if (apply != PatchProxyResult.class) {
            return (wnb.a) apply;
        }
        return getEntity();
    }

    @Override // wnb.f
    public String getKExpTag() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "890");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        CommonMeta commonMeta = (CommonMeta) this.mEntity.b(CommonMeta.class);
        if (commonMeta != null) {
            return TextUtils.J(commonMeta.mExpTag);
        }
        return "";
    }

    @Override // wnb.f
    public int getKExpiryDays() {
        VisibilityExpiration visibilityExpiration;
        Object apply = PatchProxy.apply(this, QPhoto.class, "230");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        PhotoMeta photoMeta = getPhotoMeta();
        if (photoMeta == null || (visibilityExpiration = photoMeta.mVisibilityExpiration) == null) {
            return 0;
        }
        return visibilityExpiration.mExpiryDays;
    }

    @Override // wnb.f
    public String getKExtraInfo() {
        String str;
        Object apply = PatchProxy.apply(this, QPhoto.class, "900");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        CoronaFeedVipInfo coronaFeedVipInfo = (CoronaFeedVipInfo) e.h(this.mEntity, CoronaModelMeta.class, t3.b);
        if (coronaFeedVipInfo != null) {
            x5 f = x5.f();
            if (coronaFeedVipInfo.vipPhoto) {
                str = "1";
            } else {
                str = PhotoAdvertisement.COMMENT_ACTIONBAR_STYLE_2;
            }
            f.d("copyright_content_type", str);
            return f.e();
        }
        return "";
    }

    @Override // wnb.f
    public scb.f getKFeedLogCtx() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "212");
        if (apply != PatchProxyResult.class) {
            return (scb.f) apply;
        }
        FeedLogCtx feedLogCtx = getFeedLogCtx();
        if (feedLogCtx != null) {
            scb.f fVar = new scb.f();
            if (!TextUtils.x(feedLogCtx.bizLogParams)) {
                fVar.d(feedLogCtx.bizLogParams);
            }
            if (!TextUtils.x(feedLogCtx.stExParams)) {
                fVar.e(feedLogCtx.stExParams);
            }
            if (!TextUtils.x(feedLogCtx.stidContainer)) {
                fVar.f(feedLogCtx.stidContainer);
            }
            return fVar;
        }
        return null;
    }

    @Override // wnb.f
    public int getKFeedType() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "902");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        if (isLiveStream()) {
            return 2;
        }
        if (!isVideoType() && !isImageType() && !isTemplate()) {
            if (u6.L6(this.mEntity) == PhotoType.MOMENT) {
                return 3;
            }
            if (!u6.m7(this.mEntity)) {
                return 1;
            }
            return 7;
        }
        if (this.mEntity.b(ImageMeta.class) != null && (isAtlasPhotos() || isLongPhotos() || ((ImageMeta) this.mEntity.b(ImageMeta.class)).getSinglePictureIfValid() != null)) {
            return 6;
        }
        if (!u6.N8(this.mEntity)) {
            return 1;
        }
        return 9;
    }

    @Override // wnb.f
    public b0 getKFeedbackInfo() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "924");
        if (apply != PatchProxyResult.class) {
            return (b0) apply;
        }
        return (b0) e.h(this.mEntity, PhotoMeta.class, y9.b);
    }

    @Override // wnb.f
    public String getKGetUsCDesc() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "921");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        String usCDesc = getUsCDesc();
        if (TextUtils.x(usCDesc)) {
            return "";
        }
        return usCDesc;
    }

    @Override // wnb.f
    public boolean getKHasCommentSurveyShowed() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "925");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return getHasCommentSurveyShowed();
    }

    @Override // wnb.f
    public int getKHeTuLevel1CategoryIdForNew() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "226");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return e.c(this.mEntity, PhotoMeta.class, z9.b);
    }

    @Override // wnb.f
    public float getKHeight() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "907");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).floatValue();
        }
        if (((CommonMeta) this.mEntity.b(CommonMeta.class)) == null) {
            return 0.0f;
        }
        return r0.mHeight;
    }

    @Override // wnb.f
    public String getKId() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "211");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return getPhotoId();
    }

    public KInsightConfig getKInsightConfig() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "107");
        if (apply != PatchProxyResult.class) {
            return (KInsightConfig) apply;
        }
        return (KInsightConfig) e.h(this.mEntity, CommonMeta.class, p1.b);
    }

    @Override // wnb.f
    public int getKInstantCollectionCount() {
        PosterInstant posterInstant;
        PosterInstant.InstantCollection instantCollection;
        Object apply = PatchProxy.apply(this, QPhoto.class, "938");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        PhotoMeta photoMeta = getPhotoMeta();
        if (photoMeta == null || (posterInstant = photoMeta.mPosterInstant) == null || (instantCollection = posterInstant.mInstantCollection) == null) {
            return 0;
        }
        return instantCollection.mCount;
    }

    @Override // wnb.f
    public List<String> getKInternalDisplayText() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "227");
        if (apply != PatchProxyResult.class) {
            return (List) apply;
        }
        return getInternalDisplayText();
    }

    @Override // wnb.f
    public boolean getKIsAd() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "217");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return isAd();
    }

    @Override // wnb.f
    public boolean getKIsAllowComment() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "218");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return isAllowComment();
    }

    @Override // wnb.f
    public boolean getKIsMine() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "219");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return isMine();
    }

    @Override // wnb.f
    public boolean getKIsPrivate() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "936");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return isPrivate();
    }

    @Override // wnb.f
    public int getKLikeCount() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "224");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return numberOfLike();
    }

    @Override // wnb.f
    public String getKLlsid() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "892");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        CommonMeta commonMeta = (CommonMeta) this.mEntity.b(CommonMeta.class);
        if (commonMeta != null) {
            return TextUtils.J(commonMeta.mListLoadSequenceID);
        }
        return "";
    }

    public KMovieTemplate getKMovieTemplate() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "299");
        if (apply != PatchProxyResult.class) {
            return (KMovieTemplate) apply;
        }
        return (KMovieTemplate) e.h(this.mEntity, VideoMeta.class, ah.b);
    }

    @Override // wnb.f
    public boolean getKNeedInitUnFold() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "251");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return isNeedInitUnFold();
    }

    @Override // wnb.f
    public h getKNovelDramaMeta() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "928");
        if (apply != PatchProxyResult.class) {
            return (h) apply;
        }
        return u6.J5(this.mEntity);
    }

    @Override // wnb.f
    public int getKNumberOfComments() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "215");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return numberOfComments();
    }

    @Override // wnb.f
    public List<axb.a> getKOverrideCoverThumbnailUrls() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "908");
        if (apply != PatchProxyResult.class) {
            return (List) apply;
        }
        CDNUrl[] overrideCoverThumbnailUrls = getOverrideCoverThumbnailUrls();
        if (overrideCoverThumbnailUrls == null) {
            return null;
        }
        return o5n.j.a(overrideCoverThumbnailUrls);
    }

    @Override // wnb.f
    public unb.i getKPhotoAdvertisements() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "41");
        if (apply != PatchProxyResult.class) {
            return (unb.i) apply;
        }
        return (unb.i) this.mEntity.get("AD");
    }

    @Override // wnb.f
    public long getKPhotoDuration() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "896");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).longValue();
        }
        BaseFeed baseFeed = this.mEntity;
        if (baseFeed instanceof VideoFeed) {
            VideoMeta videoMeta = (VideoMeta) baseFeed.b(VideoMeta.class);
            c userActionVideoInfo = getUserActionVideoInfo();
            if (userActionVideoInfo != null) {
                return userActionVideoInfo.b();
            }
            if (videoMeta != null) {
                return videoMeta.mDuration;
            }
            return 0L;
        }
        return 0L;
    }

    @Override // wnb.f
    public int getKPhotoType() {
        KwaiManifest kwaiManifest;
        Object apply = PatchProxy.apply(this, QPhoto.class, "894");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        BaseFeed baseFeed = this.mEntity;
        if (baseFeed instanceof VideoFeed) {
            VideoMeta videoMeta = (VideoMeta) baseFeed.b(VideoMeta.class);
            if (videoMeta != null && (kwaiManifest = videoMeta.mMediaManifest) != null && kwaiManifest.mStereoType != 0) {
                return 2;
            }
            return 1;
        }
        return 0;
    }

    @Override // wnb.f
    public long getKPlayCnt() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "897");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).longValue();
        }
        BaseFeed baseFeed = this.mEntity;
        if (baseFeed instanceof VideoFeed) {
            PhotoMeta photoMeta = (PhotoMeta) baseFeed.b(PhotoMeta.class);
            if (getUserActionVideoInfo() != null) {
                return photoMeta.mPlayCnt;
            }
            return 0L;
        }
        return 0L;
    }

    @Override // wnb.f
    public long getKPlayTime() {
        c userActionVideoInfo;
        Object apply = PatchProxy.apply(this, QPhoto.class, "898");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).longValue();
        }
        if ((this.mEntity instanceof VideoFeed) && (userActionVideoInfo = getUserActionVideoInfo()) != null) {
            return userActionVideoInfo.a();
        }
        return 0L;
    }

    @Override // wnb.f
    public int getKPosition() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "214");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return getPosition();
    }

    @Override // wnb.f
    public xnb.i getKProgressChapterInfo() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "932");
        if (apply != PatchProxyResult.class) {
            return (xnb.i) apply;
        }
        if (getPhotoMeta() != null) {
            return getPhotoMeta().mProgressChapterItem;
        }
        return null;
    }

    @Override // wnb.f
    public String getKPtp() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "220");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return getTransferParam();
    }

    @Override // wnb.f
    public xnb.j getKQuestionnaireInfo() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "929");
        if (apply != PatchProxyResult.class) {
            return (xnb.j) apply;
        }
        if (getPhotoMeta() != null) {
            return getPhotoMeta().mQuestionnaireInfo;
        }
        return null;
    }

    @Override // wnb.f
    public String getKQuestionnaireLink() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "567");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return getQuestionnaireLink();
    }

    @Override // wnb.f
    public String getKSAuthorId() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "888");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        String R6 = u6.R6(this.mEntity);
        if (u6.m7(this.mEntity)) {
            return String.valueOf(u6.R2(this.mEntity));
        }
        return TextUtils.J(R6);
    }

    @Override // wnb.f
    public String getKSerialId() {
        SerialInfo serialInfo;
        Object apply = PatchProxy.apply(this, QPhoto.class, "914");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        StandardSerialInfo A6 = u6.A6(this.mEntity);
        if (A6 != null && (serialInfo = A6.mSerialInfo) != null) {
            return serialInfo.mSerialId;
        }
        return null;
    }

    @Override // wnb.f
    public k getKSerialInfo() {
        SerialInfo serialInfo;
        Object apply = PatchProxy.apply(this, QPhoto.class, "933");
        if (apply != PatchProxyResult.class) {
            return (k) apply;
        }
        StandardSerialInfo A6 = u6.A6(this.mEntity);
        if (A6 != null && (serialInfo = A6.mSerialInfo) != null) {
            return serialInfo;
        }
        return null;
    }

    @Override // wnb.f
    public String getKServerExpTag() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "891");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        CommonMeta commonMeta = (CommonMeta) this.mEntity.b(CommonMeta.class);
        if (commonMeta != null) {
            return TextUtils.J(commonMeta.mServerExpTag);
        }
        return "";
    }

    @Override // wnb.f
    public boolean getKShareIdentify() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "893");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        ShareToFollowModel t6 = u6.t6(this.mEntity);
        if (t6 == null || t6.mCount <= 0) {
            return false;
        }
        return true;
    }

    @Override // wnb.f
    public boolean getKShouldShowFansTopOwnerStyle() {
        FansTopDisplayStyle fansTopDisplayStyle;
        Object apply = PatchProxy.apply(this, QPhoto.class, "937");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        CommonMeta commonMeta = getCommonMeta();
        if (commonMeta == null || (fansTopDisplayStyle = commonMeta.mFansTopDisplayStyle) == null) {
            return false;
        }
        return fansTopDisplayStyle.shouldShowFansTopOwnnerStyle();
    }

    @Override // wnb.f
    public cxb.b getKUser() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "901");
        if (apply != PatchProxyResult.class) {
            return (cxb.b) apply;
        }
        return getUser();
    }

    @Override // wnb.f
    public String getKUserId() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "886");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return getUserId();
    }

    @Override // wnb.f
    @z0.a
    public String getKVideoCommentSource() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "213");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        if (getCommentMeta() != null) {
            return getCommentMeta().mVideoCommentSource;
        }
        return "";
    }

    @Override // wnb.f
    public long getKVideoDuration() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "231");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).longValue();
        }
        long videoMetaDuration = getVideoMetaDuration();
        if (videoMetaDuration > 0) {
            return videoMetaDuration;
        }
        return getVideoDuration();
    }

    @Override // wnb.f
    public int getKVideoPlayStat() {
        PhotoMeta photoMeta;
        Object apply = PatchProxy.apply(this, QPhoto.class, "899");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        BaseFeed baseFeed = this.mEntity;
        if (((baseFeed instanceof VideoFeed) || (baseFeed instanceof ImageFeed)) && (photoMeta = (PhotoMeta) baseFeed.b(PhotoMeta.class)) != null && photoMeta.mIsPauseStatus) {
            return 2;
        }
        return 0;
    }

    @Override // wnb.f
    public int getKViewCount() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "232");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        PhotoMeta photoMeta = getPhotoMeta();
        if (photoMeta == null) {
            return 0;
        }
        return photoMeta.mViewCount;
    }

    @Override // wnb.f
    public l getKWatchingInfo() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "931");
        if (apply != PatchProxyResult.class) {
            return (l) apply;
        }
        return getWatchingInfo();
    }

    @Override // wnb.f
    public float getKWidth() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "906");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).floatValue();
        }
        if (((CommonMeta) this.mEntity.b(CommonMeta.class)) == null) {
            return 0.0f;
        }
        return r0.mWidth;
    }

    public KaraokeChorusModel getKaraokeChorusModel() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "413");
        if (apply != PatchProxyResult.class) {
            return (KaraokeChorusModel) apply;
        }
        return (KaraokeChorusModel) e.h(this.mEntity, PhotoMeta.class, aa.b);
    }

    public KaraokeModel.KaraokeInfo getKaraokeInfo() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "538");
        if (apply != PatchProxyResult.class) {
            return (KaraokeModel.KaraokeInfo) apply;
        }
        return (KaraokeModel.KaraokeInfo) e.h(this.mEntity, PhotoMeta.class, o1.b);
    }

    public KaraokeScoreInfo getKaraokeScore() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "539");
        if (apply != PatchProxyResult.class) {
            return (KaraokeScoreInfo) apply;
        }
        return (KaraokeScoreInfo) e.h(this.mEntity, PhotoMeta.class, ba.b);
    }

    @z0.a
    public List<PhotoKgTag> getKgTags() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "671");
        if (apply != PatchProxyResult.class) {
            return (List) apply;
        }
        List<PhotoKgTag> list = (List) e.h(this.mEntity, PhotoMeta.class, ca.b);
        if (list == null) {
            return Collections.emptyList();
        }
        return list;
    }

    public String getKsOrderId() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "377");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return u6.m3(this.mEntity).mKsOrderId;
    }

    public CDNUrl[] getKtvMusicCdn() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "528");
        if (apply != PatchProxyResult.class) {
            return (CDNUrl[]) apply;
        }
        KaraokeModel.KaraokeInfo karaokeInfo = getKaraokeInfo();
        if (karaokeInfo != null) {
            return ImageMetaExt.createCdn(karaokeInfo.mCdnList, karaokeInfo.mMusic);
        }
        return null;
    }

    public String getKwaiId() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "395");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return (String) e.h(this.mEntity, PhotoMeta.class, da.b);
    }

    public String getLikeActivityResourceId() {
        FeedSwitchesInfo feedSwitchesInfo;
        Object apply = PatchProxy.apply(this, QPhoto.class, "80");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        if (getPhotoMeta() == null || (feedSwitchesInfo = getPhotoMeta().mFeedSwitches) == null) {
            return "";
        }
        return feedSwitchesInfo.mLikeActivityResourceId;
    }

    public LipsSyncModel getLipsSyncModel() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "405");
        if (apply != PatchProxyResult.class) {
            return (LipsSyncModel) apply;
        }
        return (LipsSyncModel) e.h(this.mEntity, PhotoMeta.class, ea.b);
    }

    public String getListLoadSequenceID() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "435");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return (String) e.h(this.mEntity, CommonMeta.class, q1.b);
    }

    public Long getListLoadSequenceIDLong() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "436");
        if (apply != PatchProxyResult.class) {
            return (Long) apply;
        }
        try {
            return Long.valueOf(getListLoadSequenceID());
        } catch (Exception unused) {
            return 0L;
        }
    }

    public String getLiveAudienceCount() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "421");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return (String) e.h(this.mEntity, LiveStreamModel.class, e.b);
    }

    public int getLiveBizType() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "614");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return ((Integer) e.i(this.mEntity, LiveStreamModel.class, f.b, Integer.valueOf(LiveStreamModel.Live.FREE_LIVE.ordinal()))).intValue();
    }

    public InteractionLiveCardButton getLiveButtonInfo() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "394");
        if (apply != PatchProxyResult.class) {
            return (InteractionLiveCardButton) apply;
        }
        return (InteractionLiveCardButton) e.h(this.mEntity, PhotoMeta.class, fa.b);
    }

    public List<String> getLiveDisplayDistrictRank() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "616");
        if (apply != PatchProxyResult.class) {
            return (List) apply;
        }
        return (List) e.h(this.mEntity, LiveStreamModel.class, g.b);
    }

    public Map<String, Object> getLiveFeatureMap() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "426");
        if (apply != PatchProxyResult.class) {
            return (Map) apply;
        }
        return (Map) e.h(this.mEntity, LiveStreamModel.class, h.b);
    }

    public String getLiveLikeCount() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "420");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return (String) e.h(this.mEntity, LiveStreamModel.class, i.b);
    }

    public int getLiveMainType() {
        BaseFeed baseFeed = this.mEntity;
        if ((baseFeed instanceof LiveStreamFeed) && ((LiveStreamFeed) baseFeed).mLiveStreamRedefinedType != null) {
            return ((LiveStreamFeed) baseFeed).mLiveStreamRedefinedType.mMainType;
        }
        return 0;
    }

    public LivePlayBackBackWidget getLivePlayBackBackWidget() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "428");
        if (apply != PatchProxyResult.class) {
            return (LivePlayBackBackWidget) apply;
        }
        return (LivePlayBackBackWidget) e.h(this.mEntity, LivePlaybackMeta.class, b5.b);
    }

    public LivePlayBackCompetitionInfo getLivePlayBackCompetitionInfo() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "429");
        if (apply != PatchProxyResult.class) {
            return (LivePlayBackCompetitionInfo) apply;
        }
        return (LivePlayBackCompetitionInfo) e.h(this.mEntity, LivePlaybackMeta.class, c5.b);
    }

    public QLivePlayConfig getLivePlayConfig() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "318");
        if (apply != PatchProxyResult.class) {
            return (QLivePlayConfig) apply;
        }
        return (QLivePlayConfig) this.mEntity.b(QLivePlayConfig.class);
    }

    public double getLivePreviewAcu() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "419");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).doubleValue();
        }
        return ((Double) e.h(this.mEntity, LiveStreamModel.class, j.b)).doubleValue();
    }

    public LivePreviewInteractiveModel getLivePreviewInteractiveModel() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "418");
        if (apply != PatchProxyResult.class) {
            return (LivePreviewInteractiveModel) apply;
        }
        return (LivePreviewInteractiveModel) e.h(this.mEntity, LiveStreamModel.class, k.b);
    }

    public LivePreviewModel getLivePreviewModel() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "417");
        if (apply != PatchProxyResult.class) {
            return (LivePreviewModel) apply;
        }
        return (LivePreviewModel) e.h(this.mEntity, LiveStreamModel.class, l.b);
    }

    @z0.a
    public String getLiveStreamClipSideTag() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "198");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return (String) e.h(this.mEntity, PhotoMeta.class, i5.b);
    }

    @z0.a
    public String getLiveStreamId() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "422");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return (String) e.h(this.mEntity, LiveStreamModel.class, m.b);
    }

    public String getLiveStreamIdStr() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "424");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return (String) e.h(this.mEntity, LivePlaybackMeta.class, d5.b);
    }

    public String getLlsidType() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "793");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return e.f(this.mEntity, CommonMeta.class, r1.b);
    }

    public Location getLocation() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "497");
        if (apply != PatchProxyResult.class) {
            return (Location) apply;
        }
        return (Location) e.h(this.mEntity, CommonMeta.class, s1.b);
    }

    public String getLogReportContent() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "439");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return (String) e.h(this.mEntity, CommonMeta.class, t1.b);
    }

    public SimpleMagicFace getMagicFace() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "402");
        if (apply != PatchProxyResult.class) {
            return (SimpleMagicFace) apply;
        }
        return (SimpleMagicFace) e.h(this.mEntity, PhotoMeta.class, ga.b);
    }

    public List<SimpleMagicFace> getMagicFaces() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "403");
        if (apply != PatchProxyResult.class) {
            return (List) apply;
        }
        return (List) e.h(this.mEntity, PhotoMeta.class, ha.b);
    }

    public List<com.kuaishou.android.model.mix.a> getMarqueeListCache() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "104");
        if (apply != PatchProxyResult.class) {
            return (List) apply;
        }
        return (List) e.h(this.mEntity, CommonMeta.class, u1.b);
    }

    public MerchantAiSubtitleInfo getMerchantAiSubtitleInfo() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "262");
        if (apply != PatchProxyResult.class) {
            return (MerchantAiSubtitleInfo) apply;
        }
        return (MerchantAiSubtitleInfo) e.h(this.mEntity, PhotoMeta.class, ia.b);
    }

    public String getMerchantCardResourceInfo() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "786");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return (String) e.h(this.mEntity, PhotoMeta.class, ja.b);
    }

    public MerchantFeedExtraInfo getMerchantFeedExt() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "787");
        if (apply != PatchProxyResult.class) {
            return (MerchantFeedExtraInfo) apply;
        }
        return (MerchantFeedExtraInfo) e.h(this.mEntity, PhotoMeta.class, ka.b);
    }

    public MerchantFollowTipsInfo getMerchantFollowTipsInfo() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "493");
        if (apply != PatchProxyResult.class) {
            return (MerchantFollowTipsInfo) apply;
        }
        return (MerchantFollowTipsInfo) e.h(this.mEntity, PhotoMeta.class, la.b);
    }

    public MerchantLiveInfo getMerchantLiveInfo() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "788");
        if (apply != PatchProxyResult.class) {
            return (MerchantLiveInfo) apply;
        }
        return (MerchantLiveInfo) e.h(this.mEntity, PhotoMeta.class, ma.b);
    }

    public MerchantMmuGoodsInfo getMerchantMmuGoodsInfo() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "491");
        if (apply != PatchProxyResult.class) {
            return (MerchantMmuGoodsInfo) apply;
        }
        return (MerchantMmuGoodsInfo) e.h(this.mEntity, PhotoMeta.class, na.b);
    }

    public MerchantPhotoMatchInfo getMerchantPhotoMatchInfo() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "492");
        if (apply != PatchProxyResult.class) {
            return (MerchantPhotoMatchInfo) apply;
        }
        return (MerchantPhotoMatchInfo) e.h(this.mEntity, PhotoMeta.class, oa.b);
    }

    public String getMessageGroupId() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "613");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return (String) e.h(this.mEntity, PhotoMeta.class, pa.b);
    }

    public String getMockFeedPostAgainText() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "635");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return (String) e.h(this.mEntity, PhotoMeta.class, qa.b);
    }

    public Map<String, String> getMockFeedPostHandleDetail() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "638");
        if (apply != PatchProxyResult.class) {
            return (Map) apply;
        }
        return (Map) e.h(this.mEntity, PhotoMeta.class, ra.b);
    }

    public int getMockFeedTarget() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "632");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return ((Integer) e.h(this.mEntity, PhotoMeta.class, sa.b)).intValue();
    }

    public String getMockFeedUploadSuccessText() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "633");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return (String) e.h(this.mEntity, PhotoMeta.class, ta.b);
    }

    public MoodGuideConfig getMoodGuideConfig() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "918");
        if (apply != PatchProxyResult.class) {
            return (MoodGuideConfig) apply;
        }
        return (MoodGuideConfig) e.h(this.mEntity, PhotoMeta.class, ua.b);
    }

    public long getMoodTemplateId() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "654");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).longValue();
        }
        return e.e(this.mEntity, PhotoMeta.class, va.b);
    }

    public int getMortisePlaceHolderFeedHeight() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "176");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return e.c(this.mEntity, PhotoMeta.class, wa.b);
    }

    public Music getMusic() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "400");
        if (apply != PatchProxyResult.class) {
            return (Music) apply;
        }
        return (Music) e.h(this.mEntity, PhotoMeta.class, xa.b);
    }

    @Deprecated
    public String getMusicUrl() {
        return (String) e.h(this.mEntity, ImageMeta.class, r4.b);
    }

    public MusicWheelInfo getMusicWheelInfo() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "724");
        if (apply != PatchProxyResult.class) {
            return (MusicWheelInfo) apply;
        }
        return (MusicWheelInfo) e.h(this.mEntity, PhotoMeta.class, ya.b);
    }

    public MyRecommendInfo getMyRecommendInfo() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "32");
        if (apply != PatchProxyResult.class) {
            return (MyRecommendInfo) apply;
        }
        return (MyRecommendInfo) e.h(this.mEntity, PhotoMeta.class, za.b);
    }

    public int getNewColor() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "95");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return e.c(this.mEntity, PhotoMeta.class, ab.b);
    }

    public NewTextInfo getNewTextInfo() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "769");
        if (apply != PatchProxyResult.class) {
            return (NewTextInfo) apply;
        }
        return (NewTextInfo) e.h(this.mEntity, PhotoMeta.class, bb.b);
    }

    public String getNotifyShareBackShareId() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "594");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return e.f(this.mEntity, CommonMeta.class, v1.b);
    }

    public OfficialProgrammeInfo getOfficialProgrammeInfo() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "372");
        if (apply != PatchProxyResult.class) {
            return (OfficialProgrammeInfo) apply;
        }
        return (OfficialProgrammeInfo) e.h(this.mEntity, LiveStreamModel.class, n.b);
    }

    public String getOfficialProgrammeTag() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "371");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        OfficialProgrammeInfo officialProgrammeInfo = (OfficialProgrammeInfo) e.h(this.mEntity, LiveStreamModel.class, o.b);
        if (officialProgrammeInfo == null) {
            return "";
        }
        return officialProgrammeInfo.mOfficialProgrammeTag;
    }

    public String getOriginalPhotoId() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "210");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return (String) e.h(this.mEntity, PhotoMeta.class, cb.b);
    }

    public int getOverallDetailSlideDifferent() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "713");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return e.c(this.mEntity, PhotoMeta.class, db.b);
    }

    public CDNUrl[] getOverrideCoverThumbnailUrls() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "576");
        if (apply != PatchProxyResult.class) {
            return (CDNUrl[]) apply;
        }
        return (CDNUrl[]) e.h(this.mEntity, CoverMeta.class, b4.b);
    }

    public int getPageIndex() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "433");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return ((Integer) e.h(this.mEntity, CommonMeta.class, w1.b)).intValue();
    }

    public int getPartiallyVisibleUserIdCount() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "203");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return e.c(this.mEntity, PhotoMeta.class, f6.b);
    }

    public PhotoAiColorAdjustInfo getPhotoAiColorAdjustInfo() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "106");
        if (apply != PatchProxyResult.class) {
            return (PhotoAiColorAdjustInfo) apply;
        }
        return (PhotoAiColorAdjustInfo) e.h(this.mEntity, CommonMeta.class, x1.b);
    }

    public int getPhotoAuthorGroup() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "359");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return e.c(this.mEntity, PhotoMeta.class, eb.b);
    }

    public PhotoDisplayLocationInfo getPhotoDisplayLocationInfo() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "694");
        if (apply != PatchProxyResult.class) {
            return (PhotoDisplayLocationInfo) apply;
        }
        return (PhotoDisplayLocationInfo) e.h(getEntity(), PhotoMeta.class, fb.b);
    }

    public String getPhotoId() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "209");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return this.mEntity.getId();
    }

    @z0.a
    public Boolean getPhotoIsSerialFollowPush() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "269");
        if (apply != PatchProxyResult.class) {
            return (Boolean) apply;
        }
        return (Boolean) e.h(this.mEntity, CommonMeta.class, y1.b);
    }

    public PhotoMeta getPhotoMeta() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "597");
        if (apply != PatchProxyResult.class) {
            return (PhotoMeta) apply;
        }
        return (PhotoMeta) this.mEntity.b(PhotoMeta.class);
    }

    public List<QRecoTag> getPhotoMmuTagInfo() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "484");
        if (apply != PatchProxyResult.class) {
            return (List) apply;
        }
        return (List) e.h(this.mEntity, CommonMeta.class, z1.b);
    }

    public long getPhotoOcrOverSafeTotalTime() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "879");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).longValue();
        }
        return ((Long) e.h(this.mEntity, PhotoMeta.class, gb.b)).longValue();
    }

    public int getPhotoStreamPositionType() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "869");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return e.c(this.mEntity, PhotoMeta.class, hb.b);
    }

    public String getPhotoStreamSourcePageName() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "871");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return e.f(this.mEntity, PhotoMeta.class, ib.b);
    }

    public UserSetting getPhotoUserSetting() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "695");
        if (apply != PatchProxyResult.class) {
            return (UserSetting) apply;
        }
        return (UserSetting) e.h(this.mEntity, PhotoMeta.class, jb.b);
    }

    public int getPlayAuthPassType() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "688");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return e.c(this.mEntity, VideoFeed.class, v.b);
    }

    public int getPlayCnt() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "630");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return ((Integer) e.h(this.mEntity, PhotoMeta.class, kb.b)).intValue();
    }

    public long getPlayerPCDNDownloadBytes() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "143");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).longValue();
        }
        return e.e(this.mEntity, PhotoMeta.class, uh.b);
    }

    public long getPlayerPCDNDownloadCostMs() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "145");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).longValue();
        }
        return e.e(this.mEntity, PhotoMeta.class, vh.b);
    }

    public String getPlcBreakerId() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "489");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return (String) e.h(this.mEntity, PhotoMeta.class, lb.b);
    }

    public PlcEntryStyleInfo getPlcEntryStyleInfo() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "486");
        if (apply != PatchProxyResult.class) {
            return (PlcEntryStyleInfo) apply;
        }
        return (PlcEntryStyleInfo) e.h(this.mEntity, PhotoMeta.class, mb.b);
    }

    public PlcEntryStyleInfo getPlcFeatureEntry() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "430");
        if (apply != PatchProxyResult.class) {
            return (PlcEntryStyleInfo) apply;
        }
        return (PlcEntryStyleInfo) e.h(this.mEntity, LiveStreamModel.class, p.b);
    }

    public PlcFeedbackInfo getPlcFeedbackInfo() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "487");
        if (apply != PatchProxyResult.class) {
            return (PlcFeedbackInfo) apply;
        }
        return (PlcFeedbackInfo) e.h(this.mEntity, PhotoMeta.class, nb.b);
    }

    public long getPlcResponseTime() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "494");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).longValue();
        }
        return ((Long) e.h(this.mEntity, PhotoMeta.class, ob.b)).longValue();
    }

    public PlcStainInfo getPlcStainInfo() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "488");
        if (apply != PatchProxyResult.class) {
            return (PlcStainInfo) apply;
        }
        return (PlcStainInfo) e.h(this.mEntity, PhotoMeta.class, pb.b);
    }

    public int getPlcType() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "490");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        PlcEntryStyleInfo plcEntryStyleInfo = getPlcEntryStyleInfo();
        if (plcEntryStyleInfo != null) {
            return plcEntryStyleInfo.mBizType;
        }
        return 0;
    }

    public int getPosition() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "470");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return e.c(this.mEntity, CommonMeta.class, a2.b);
    }

    public int getPositionInPage() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "190");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return e.c(this.mEntity, CommonMeta.class, b2.b);
    }

    public PostOperationEntranceInfo getPostOperationEntranceInfo() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "409");
        if (apply != PatchProxyResult.class) {
            return (PostOperationEntranceInfo) apply;
        }
        return (PostOperationEntranceInfo) e.h(this.mEntity, PhotoMeta.class, qb.b);
    }

    public int getPostWorkInfoId() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "641");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return ((Integer) e.h(this.mEntity, PhotoMeta.class, rb.b)).intValue();
    }

    public PosterLikeEffect getPosterLikeEffect() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "81");
        if (apply != PatchProxyResult.class) {
            return (PosterLikeEffect) apply;
        }
        return (PosterLikeEffect) e.h(this.mEntity, PhotoMeta.class, sb.b);
    }

    public PosterMusicDiskStyleInfo getPosterMusicDiskStyleInfo() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "919");
        if (apply != PatchProxyResult.class) {
            return (PosterMusicDiskStyleInfo) apply;
        }
        return (PosterMusicDiskStyleInfo) e.h(this.mEntity, PhotoMeta.class, tb.b);
    }

    public PosterSpecialEffect getPosterSpecialEffect() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "265");
        if (apply != PatchProxyResult.class) {
            return (PosterSpecialEffect) apply;
        }
        return (PosterSpecialEffect) e.h(this.mEntity, CommonMeta.class, c2.b);
    }

    public int getPrefetchCount() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "131");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return e.c(this.mEntity, PhotoMeta.class, j5.b);
    }

    public int getPrefetchDownloadSizeDecideType() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "8");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return e.c(this.mEntity, VideoMeta.class, bh.b);
    }

    public long getPrefetchDownloadTime() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "6");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).longValue();
        }
        return e.e(this.mEntity, VideoMeta.class, ch.b);
    }

    public String getPrefetchFailReason() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "137");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return e.f(this.mEntity, PhotoMeta.class, k5.b);
    }

    public int getPrefetchNetScore() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "127");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return e.c(this.mEntity, PhotoMeta.class, l5.b);
    }

    public int getPrefetchNetSpeed() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "129");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return e.c(this.mEntity, PhotoMeta.class, m5.b);
    }

    public int getPrefetchPoolType() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "10");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return e.c(this.mEntity, PhotoMeta.class, ub.b);
    }

    public String getPrefetchReason() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "156");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return e.f(this.mEntity, PhotoMeta.class, vb.b);
    }

    public int getPrefetchStrategy() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "133");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return e.c(this.mEntity, PhotoMeta.class, n5.b);
    }

    public int getPrefetchSuccess() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "135");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return e.c(this.mEntity, PhotoMeta.class, o5.b);
    }

    public long getPreloadInsertId() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "149");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).longValue();
        }
        return e.e(this.mEntity, PhotoMeta.class, wh.b);
    }

    public long getPreloadPCDNDownloadBytes() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "139");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).longValue();
        }
        return e.e(this.mEntity, PhotoMeta.class, xh.b);
    }

    public long getPreloadPCDNDownloadCostMs() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "141");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).longValue();
        }
        return e.e(this.mEntity, PhotoMeta.class, yh.b);
    }

    public boolean getPreloadPlayer() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "12");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, wb.b);
    }

    public int getProfilePhotoFixPosition() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "865");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return e.c(this.mEntity, PhotoMeta.class, xb.b);
    }

    public String getProfileSideTag() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "272");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return (String) e.h(this.mEntity, CommonMeta.class, d2.b);
    }

    public ImageMeta.SinglePicture getPureSinglePicture() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "537");
        if (apply != PatchProxyResult.class) {
            return (ImageMeta.SinglePicture) apply;
        }
        return (ImageMeta.SinglePicture) e.h(this.mEntity, ImageMeta.class, k4.b);
    }

    public int getQualityAuthorWatched() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "881");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return ((Integer) e.h(this.mEntity, PhotoMeta.class, yb.b)).intValue();
    }

    public QuestionnaireInfo getQuestionnaireInfo() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "565");
        if (apply != PatchProxyResult.class) {
            return (QuestionnaireInfo) apply;
        }
        return (QuestionnaireInfo) e.h(this.mEntity, PhotoMeta.class, zb.b);
    }

    public String getQuestionnaireLink() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "566");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        if (isQuestionnaire()) {
            return getQuestionnaireInfo().mTargetUrl;
        }
        return "";
    }

    public String getQuestionnaireText() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "569");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        if (isQuestionnaire()) {
            return getQuestionnaireInfo().mText;
        }
        return "";
    }

    public float getRealCoverSize() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "477");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).floatValue();
        }
        return ((Float) e.h(this.mEntity, CoverMeta.class, c4.b)).floatValue();
    }

    public float getRealLoudness() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "582");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).floatValue();
        }
        KwaiManifest t5 = u6.t5(this.mEntity);
        if (t5 != null && !t.f(t5.mAdaptationSet) && t5.mAdaptationSet.get(0) != null && !t.f(((Adaptation) t5.mAdaptationSet.get(0)).mRepresentation) && ((Adaptation) t5.mAdaptationSet.get(0)).mRepresentation.get(0) != null) {
            return ((Representation) ((Adaptation) t5.mAdaptationSet.get(0)).mRepresentation.get(0)).mRealLoudness;
        }
        return 0.0f;
    }

    public int getRealRelationType() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "590");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return ((Integer) e.h(this.mEntity, CommonMeta.class, e2.b)).intValue();
    }

    public List<RealTimeShareUser> getRealTimeShareUsers() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "875");
        if (apply != PatchProxyResult.class) {
            return (List) apply;
        }
        return (List) e.h(this.mEntity, PhotoMeta.class, ac.b);
    }

    public List<User> getRecentViewers() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "766");
        if (apply != PatchProxyResult.class) {
            return (List) apply;
        }
        return (List) e.h(this.mEntity, PhotoMeta.class, bc.b);
    }

    public FeedRecoLoginGuideInfo getRecoLoginGuideInfo() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "44");
        if (apply != PatchProxyResult.class) {
            return (FeedRecoLoginGuideInfo) apply;
        }
        return (FeedRecoLoginGuideInfo) e.h(this.mEntity, PhotoMeta.class, cc.b);
    }

    public String getRecoReason() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "482");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return (String) e.h(this.mEntity, CommonMeta.class, f2.b);
    }

    public boolean getRecoReasonSweepAnimShown() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "867");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, dc.b);
    }

    public String getRecoTag() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "153");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return e.f(this.mEntity, CommonMeta.class, g2.b);
    }

    public List<QRecoTag> getRecoTags() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "483");
        if (apply != PatchProxyResult.class) {
            return (List) apply;
        }
        return (List) e.h(this.mEntity, CommonMeta.class, h2.b);
    }

    public RecoTrafficInfo getRecoTrafficInfo() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "619");
        if (apply != PatchProxyResult.class) {
            return (RecoTrafficInfo) apply;
        }
        return (RecoTrafficInfo) e.h(this.mEntity, CommonMeta.class, i2.b);
    }

    public RecognitionTask getRecognitionTask() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "43");
        if (apply != PatchProxyResult.class) {
            return (RecognitionTask) apply;
        }
        return (RecognitionTask) e.h(this.mEntity, PhotoMeta.class, ec.b);
    }

    public int getRecommendFromSource() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "76");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return e.c(this.mEntity, PhotoMeta.class, fc.b);
    }

    public String getRecommendMsg() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "33");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return e.f(this.mEntity, PhotoMeta.class, gc.b);
    }

    public RecreationSettingInfo getRecreationSettingInfo() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "666");
        if (apply != PatchProxyResult.class) {
            return (RecreationSettingInfo) apply;
        }
        return (RecreationSettingInfo) e.h(this.mEntity, PhotoMeta.class, hc.b);
    }

    public RecruitCardInfoModel getRecruitCardInfo() {
        BaseFeed baseFeed = this.mEntity;
        if (baseFeed instanceof VideoFeed) {
            return ((VideoFeed) baseFeed).mRecruitCardInfoModel;
        }
        if (baseFeed instanceof LiveStreamFeed) {
            return ((LiveStreamFeed) baseFeed).mLiveStreamModel.mRecruitCardInfoModel;
        }
        return null;
    }

    public Map<String, String> getRedPointParams() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "706");
        if (apply != PatchProxyResult.class) {
            return (Map) apply;
        }
        return (Map) e.h(this.mEntity, CommonMeta.class, j2.b);
    }

    public String getReportContext() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "378");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return (String) e.h(this.mEntity, CommonMeta.class, k2.b);
    }

    public SameFrameInfo getSameFrameInfo() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "404");
        if (apply != PatchProxyResult.class) {
            return (SameFrameInfo) apply;
        }
        return (SameFrameInfo) e.h(this.mEntity, PhotoMeta.class, ic.b);
    }

    public CDNUrl[] getSdVideoUrl() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "314");
        if (apply != PatchProxyResult.class) {
            return (CDNUrl[]) apply;
        }
        return (CDNUrl[]) e.h(this.mEntity, VideoMeta.class, dh.b);
    }

    public String getSearchGoodsId() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "792");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        if (this.mEntity.isSearchMerchant()) {
            return this.mEntity.getId();
        }
        BaseFeed baseFeed = this.mEntity;
        if ((baseFeed instanceof LiveStreamFeed) && ((LiveStreamFeed) baseFeed).mSearchCommodityItem != null) {
            return ((LiveStreamFeed) baseFeed).mSearchCommodityItem.mInnerGoodsId;
        }
        return "";
    }

    public List<QComment> getSearchHotComments() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "160");
        if (apply != PatchProxyResult.class) {
            return (List) apply;
        }
        return (List) e.h(this.mEntity, PhotoMeta.class, jc.b);
    }

    public String getSearchSessionId() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "442");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return (String) e.h(this.mEntity, CommonMeta.class, l2.b);
    }

    public String getSearchUssid() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "440");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return (String) e.h(this.mEntity, CommonMeta.class, m2.b);
    }

    public Long getSelectedHotCommentId() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "164");
        if (apply != PatchProxyResult.class) {
            return (Long) apply;
        }
        return Long.valueOf(e.e(this.mEntity, PhotoMeta.class, kc.b));
    }

    public String getServerExpTag() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "368");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return (String) e.h(this.mEntity, CommonMeta.class, n2.b);
    }

    public String getSharePassingParam() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "364");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return (String) e.h(this.mEntity, CommonMeta.class, o2.b);
    }

    public int getShareRateInflateHundredMillion() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "776");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        int numberOfReview = numberOfReview();
        if (numberOfReview == 0) {
            return 0;
        }
        int numberOfShare = numberOfShare();
        if (numberOfShare > numberOfReview) {
            return 100000000;
        }
        return (int) ((numberOfShare * 100000000) / numberOfReview);
    }

    public String getShareScene() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "370");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return (String) e.h(this.mEntity, CommonMeta.class, p2.b);
    }

    public ShareToFollowModel getShareToFollowModel() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "680");
        if (apply != PatchProxyResult.class) {
            return (ShareToFollowModel) apply;
        }
        return u6.t6(this.mEntity);
    }

    public x0 getShieldInfo() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "608");
        if (apply != PatchProxyResult.class) {
            return (x0) apply;
        }
        return (x0) e.i(this.mEntity, PhotoMeta.class, lc.b, (Object) null);
    }

    public ShopFansGroupInteractInfo getShopFansGroupInfo() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "27");
        if (apply != PatchProxyResult.class) {
            return (ShopFansGroupInteractInfo) apply;
        }
        return (ShopFansGroupInteractInfo) e.h(this.mEntity, User.class, qh.b);
    }

    public String getShopFansIconUrl() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "88");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        if (getShopFansGroupInfo() != null && getShopFansGroupInfo().mStyleInfo != null) {
            return getShopFansGroupInfo().mStyleInfo.mIconUrl;
        }
        return null;
    }

    public int getShopFansLevel() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "90");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        if (getShopFansGroupInfo() != null && getShopFansGroupInfo().mInfo != null) {
            return getShopFansGroupInfo().mInfo.mLevel;
        }
        return 0;
    }

    public String getShopFansPageUrl() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "89");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        if (getShopFansGroupInfo() != null && getShopFansGroupInfo().mInfo != null) {
            return getShopFansGroupInfo().mInfo.mJumpUrl;
        }
        return null;
    }

    public boolean getShouldNotHighLightCommentTip() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "734");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, mc.b);
    }

    public boolean getShouldShowOfflineTitle() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "182");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, nc.b);
    }

    public long getShowCount() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "432");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).longValue();
        }
        return e.e(this.mEntity, PhotoMeta.class, oc.b);
    }

    public boolean getShowFlowFeedback() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "643");
        if (apply == PatchProxyResult.class) {
            apply = e.h(this.mEntity, PhotoMeta.class, pc.b);
        }
        return ((Boolean) apply).booleanValue();
    }

    public boolean getShowLightSweep() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "91");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        if (getPhotoMeta() == null) {
            return false;
        }
        return getPhotoMeta().mShowLightSweep;
    }

    public int getShowSpecialFollowIcon() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "40");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return e.c(this.mEntity, PhotoMeta.class, qc.b);
    }

    public int getShownRecommendTagType() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "51");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return e.c(this.mEntity, PhotoMeta.class, rc.b);
    }

    public ImageMeta.AtlasCoverSize[] getSingleAtlasSize() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "526");
        if (apply != PatchProxyResult.class) {
            return (ImageMeta.AtlasCoverSize[]) apply;
        }
        return (ImageMeta.AtlasCoverSize[]) e.h(this.mEntity, ImageMeta.class, s4.b);
    }

    public List<String> getSinglePhotoList() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "534");
        if (apply != PatchProxyResult.class) {
            return (List) apply;
        }
        return (List) e.h(this.mEntity, ImageMeta.class, t4.b);
    }

    public ImageMeta.SinglePicture getSinglePicture() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "536");
        if (apply != PatchProxyResult.class) {
            return (ImageMeta.SinglePicture) apply;
        }
        return (ImageMeta.SinglePicture) e.h(this.mEntity, ImageMeta.class, l4.b);
    }

    public CDNUrl[] getSinglePictureMusicCdn() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "527");
        if (apply != PatchProxyResult.class) {
            return (CDNUrl[]) apply;
        }
        return (CDNUrl[]) e.h(this.mEntity, ImageMeta.class, u4.b);
    }

    public float getSinglePictureMusicVolume() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "529");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).floatValue();
        }
        return ((Float) e.i(this.mEntity, ImageMeta.class, v4.b, Float.valueOf(1.0f))).floatValue();
    }

    public SlidePlayerTextAreaShowInfo getSlidePlayerTextAreaShowInfo() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "28");
        if (apply != PatchProxyResult.class) {
            return (SlidePlayerTextAreaShowInfo) apply;
        }
        return (SlidePlayerTextAreaShowInfo) e.h(this.mEntity, PhotoMeta.class, sc.b);
    }

    public SmartVideoFormat getSmartVideoFormat() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "410");
        if (apply != PatchProxyResult.class) {
            return (SmartVideoFormat) apply;
        }
        return (SmartVideoFormat) e.h(this.mEntity, PhotoMeta.class, tc.b);
    }

    public long getSnapShowDeadline() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "333");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).longValue();
        }
        return e.e(this.mEntity, PhotoMeta.class, uc.b);
    }

    public SocialQuickCommentStrategy getSocialQuickCommentStrategy() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "665");
        if (apply != PatchProxyResult.class) {
            return (SocialQuickCommentStrategy) apply;
        }
        return (SocialQuickCommentStrategy) e.h(this.mEntity, PhotoMeta.class, vc.b);
    }

    public Music getSoundTrack() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "401");
        if (apply != PatchProxyResult.class) {
            return (Music) apply;
        }
        return (Music) e.h(this.mEntity, PhotoMeta.class, wc.b);
    }

    public String getSource() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "363");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return (String) e.h(this.mEntity, CommonMeta.class, q2.b);
    }

    public boolean getStarci() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "275");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, xc.b);
    }

    public long getStartStuckId() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "147");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).longValue();
        }
        return e.e(this.mEntity, PhotoMeta.class, zh.b);
    }

    public int getStereoType() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "580");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        KwaiManifest t5 = u6.t5(this.mEntity);
        if (t5 != null) {
            return t5.mStereoType;
        }
        return 0;
    }

    public int getSupportType() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "698");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return e.c(this.mEntity, PhotoMeta.class, yc.b);
    }

    public int getTagHashType() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "19");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return e.c(this.mEntity, PhotoMeta.class, zc.b);
    }

    public List<TagReason> getTagReasons() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "398");
        if (apply != PatchProxyResult.class) {
            return (List) apply;
        }
        return (List) e.h(this.mEntity, PhotoMeta.class, ad.b);
    }

    public List<TagItem> getTags() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "397");
        if (apply != PatchProxyResult.class) {
            return (List) apply;
        }
        return (List) e.h(this.mEntity, PhotoMeta.class, bd.b);
    }

    public TemplateFeedMeta getTemplateFeedModel() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "510");
        if (apply != PatchProxyResult.class) {
            return (TemplateFeedMeta) apply;
        }
        return (TemplateFeedMeta) this.mEntity.b(TemplateFeedMeta.class);
    }

    public long getTimeStamp() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "725");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).longValue();
        }
        return e.e(this.mEntity, PhotoMeta.class, cd.b);
    }

    public int getTopFeedIndex() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "652");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return ((Integer) e.h(this.mEntity, CommonMeta.class, r2.b)).intValue();
    }

    public String getTransferParam() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "764");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return e.f(this.mEntity, PhotoMeta.class, dd.b);
    }

    public String getTubeKoi() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "682");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        TubeMeta tubeMeta = getTubeMeta();
        if (tubeMeta == null) {
            return null;
        }
        TubeEpisodeInfo tubeEpisodeInfo = tubeMeta.mTubeEpisodeInfo;
        if (tubeEpisodeInfo != null && !TextUtils.x(tubeEpisodeInfo.mKoi)) {
            return tubeEpisodeInfo.mKoi;
        }
        TubeEntryInfo tubeEntryInfo = tubeMeta.mTubeEntryInfo;
        if (tubeEntryInfo == null) {
            return null;
        }
        return tubeEntryInfo.mKoi;
    }

    public TubeMeta getTubeMeta() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "412");
        if (apply != PatchProxyResult.class) {
            return (TubeMeta) apply;
        }
        return (TubeMeta) e.h(this.mEntity, TubeMeta.class, sg.b);
    }

    @Deprecated
    public int getType() {
        return PhotoType.fromFeed(this.mEntity).toInt();
    }

    public float getUeScore() {
        PhotoQualityInfo photoQualityInfo;
        Object apply = PatchProxy.apply(this, QPhoto.class, "823");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).floatValue();
        }
        if (getCommonMeta() == null || (photoQualityInfo = getCommonMeta().mPhotoQualityInfo) == null) {
            return 0.0f;
        }
        return photoQualityInfo.getUescore();
    }

    public String getUsCDesc() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "382");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return e.f(this.mEntity, PhotoMeta.class, ed.b);
    }

    public String getUsePrefetchPid() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "125");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return e.f(this.mEntity, PhotoMeta.class, p5.b);
    }

    public int getUsedModel() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "771");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        NewTextInfo newTextInfo = getNewTextInfo();
        if (newTextInfo != null) {
            return newTextInfo.getMUsedModel();
        }
        return 0;
    }

    public User getUser() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "245");
        if (apply != PatchProxyResult.class) {
            return (User) apply;
        }
        return (User) this.mEntity.b(User.class);
    }

    public final c getUserActionVideoInfo() {
        PhotoMeta photoMeta;
        Object apply = PatchProxy.apply(this, QPhoto.class, "895");
        if (apply != PatchProxyResult.class) {
            return (c) apply;
        }
        BaseFeed baseFeed = this.mEntity;
        c cVar = null;
        if (!(baseFeed instanceof VideoFeed) || (photoMeta = (PhotoMeta) baseFeed.b(PhotoMeta.class)) == null) {
            return null;
        }
        d dVar = photoMeta.mVerticalVideoInfoProvider;
        d dVar2 = photoMeta.mHorizontalVideoInfoProvider;
        if (dVar != null) {
            cVar = dVar.getInfo();
        }
        if ((cVar == null || cVar.b() == 0) && dVar2 != null) {
            return dVar2.getInfo();
        }
        return cVar;
    }

    public String getUserId() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "241");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return (String) e.h(this.mEntity, User.class, c3.b);
    }

    public String getUserName() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "244");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return (String) e.h(this.mEntity, User.class, s0.b);
    }

    public String getUserSex() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "242");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return (String) e.h(this.mEntity, User.class, mh.b);
    }

    public UserStatus getUserStatus() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "604");
        if (apply != PatchProxyResult.class) {
            return (UserStatus) apply;
        }
        return (UserStatus) e.h(this.mEntity, UserStatusExt.class, th.b);
    }

    public UserStatusExt getUserStatusExt() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "605");
        if (apply != PatchProxyResult.class) {
            return (UserStatusExt) apply;
        }
        return (UserStatusExt) this.mEntity.b(UserStatusExt.class);
    }

    public d getVerticalVideoInfoProvider() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "627");
        if (apply != PatchProxyResult.class) {
            return (d) apply;
        }
        return (d) e.h(this.mEntity, PhotoMeta.class, fd.b);
    }

    public int getVideoColdStartType() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "699");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return e.c(this.mEntity, PhotoMeta.class, gd.b);
    }

    public long getVideoDuration() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "354");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).longValue();
        }
        if (u6.W7(this.mEntity)) {
            return u6.h4(this.mEntity).mDuration;
        }
        if (u6.w9(this.mEntity)) {
            return u6.V6(this.mEntity).getVideoDuration();
        }
        if (getCoronaFeedVipInfo() != null && getCoronaFeedVipInfo().vipPhoto) {
            return getVideoMetaDuration();
        }
        return e.e(this.mEntity, ExtMeta.class, h4.b);
    }

    public CDNUrl getVideoLocalUrl() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "288");
        if (apply != PatchProxyResult.class) {
            return (CDNUrl) apply;
        }
        return (CDNUrl) e.h(this.mEntity, VideoMeta.class, eh.b);
    }

    public long getVideoMetaDuration() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "355");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).longValue();
        }
        if (u6.W7(this.mEntity)) {
            return u6.h4(this.mEntity).mDuration;
        }
        if (u6.w9(this.mEntity)) {
            return u6.V6(this.mEntity).getVideoDuration();
        }
        return e.e(this.mEntity, VideoMeta.class, fh.b);
    }

    public String getVideoUrl() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "287");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return (String) e.h(this.mEntity, VideoMeta.class, gh.b);
    }

    public CDNUrl[] getVideoUrls() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "312");
        if (apply != PatchProxyResult.class) {
            return (CDNUrl[]) apply;
        }
        return (CDNUrl[]) e.h(this.mEntity, VideoMeta.class, hh.b);
    }

    public long getViewTime() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "274");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).longValue();
        }
        return e.e(this.mEntity, CommonMeta.class, s2.b);
    }

    public long getWatchTime() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "315");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).longValue();
        }
        return e.e(this.mEntity, VideoMeta.class, ih.b);
    }

    public WatchingInfo getWatchingInfo() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "876");
        if (apply != PatchProxyResult.class) {
            return (WatchingInfo) apply;
        }
        return (WatchingInfo) e.h(this.mEntity, PhotoMeta.class, hd.b);
    }

    public int getWidth() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "352");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return e.c(this.mEntity, CommonMeta.class, t2.b);
    }

    public String getWrapperPhotoId() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "239");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        Iterator<e> it = sPhotoWrapperIdProviderList.iterator();
        while (it.hasNext()) {
            String a = it.next().a(this.mEntity);
            if (!TextUtils.x(a)) {
                return a;
            }
        }
        return getPhotoId();
    }

    public boolean hasAigcSubtitle() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "257");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        AiSubtitleInfo aiSubtitleInfo = getAiSubtitleInfo();
        if (aiSubtitleInfo != null && aiSubtitleInfo.getHasSubtitle()) {
            return true;
        }
        return false;
    }

    public boolean hasAtlasText() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "768");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        if (getNewTextInfo() != null) {
            return hasNewText();
        }
        return e.a(this.mEntity, PhotoMeta.class, id.b);
    }

    public boolean hasCaptionUrls() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "481");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        if (isAd() && ((iw.b) i6n.b.b(-570058679)).f(this.mEntity)) {
            return true;
        }
        return false;
    }

    public boolean hasGodCommentShow() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "38");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, q5.b);
    }

    public boolean hasInteractSticker() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "415");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        if (getInteractStickerType() != 0) {
            return true;
        }
        return false;
    }

    public boolean hasMerchantAiSubtitle() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "263");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        MerchantAiSubtitleInfo merchantAiSubtitleInfo = getMerchantAiSubtitleInfo();
        if (merchantAiSubtitleInfo != null && !TextUtils.x(merchantAiSubtitleInfo.getSubtitleUrl())) {
            return true;
        }
        return false;
    }

    public boolean hasNewText() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "770");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        NewTextInfo newTextInfo = getNewTextInfo();
        if (newTextInfo != null && newTextInfo.getMHasNewText()) {
            return true;
        }
        return false;
    }

    public boolean hasReportedAutoPlay() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "188");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, jd.b);
    }

    public boolean hasReportedFIndCacheShowForSlide() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "391");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, kd.b);
    }

    public boolean hasRewarded() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "304");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, ld.b);
    }

    public boolean hasShowVertically() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "572");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, CommonMeta.class, u2.b);
    }

    public boolean hasVote() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "414");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        if (getInteractStickerType() == 1) {
            return true;
        }
        return false;
    }

    public boolean isAd() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "478");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        if (this.mEntity.get("AD") != null && !((iw.c) i6n.b.b(411842697)).k(getAdvertisement())) {
            return true;
        }
        return false;
    }

    public boolean isAiChatGuideShowed() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "456");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, CommonMeta.class, v2.b);
    }

    public boolean isAllLivePhotoValid() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "552");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        AtlasLivePhotoMeta.AtlasLivePhotoInfo[] atlasLivePhotoInfos = getAtlasLivePhotoInfos();
        if (atlasLivePhotoInfos == null) {
            return false;
        }
        for (AtlasLivePhotoMeta.AtlasLivePhotoInfo atlasLivePhotoInfo : atlasLivePhotoInfos) {
            if (atlasLivePhotoInfo.mIsLivePhoto && atlasLivePhotoInfo.mMediaManifest == null && !atlasLivePhotoInfo.mHasMockFeedLocalVideoUrl) {
                return false;
            }
        }
        return true;
    }

    public boolean isAllowAdComment() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "385");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return ((iw.b) i6n.b.b(-570058679)).i(this.mEntity);
    }

    public boolean isAllowComment() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "381");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        boolean a = e.a(this.mEntity, PhotoMeta.class, g6.b);
        if (isAd()) {
            if (a && isAllowAdComment()) {
                return true;
            }
            return false;
        }
        return a;
    }

    public boolean isAllowPhotoDownload() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "380");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, h6.b);
    }

    public boolean isAllowRecommend() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "34");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, md.b);
    }

    public boolean isAlreadyClickComment() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "745");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, nd.b);
    }

    public boolean isAlreadyConsumed() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "748");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, od.b);
    }

    public boolean isAlreadyConsumedForProfileFollow() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "752");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, pd.b);
    }

    public boolean isAlreadyShowCommentIcon() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "726");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, qd.b);
    }

    public boolean isAtlasButOnlyOnePicWithOpt() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "546");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, ImageMeta.class, c1.b);
    }

    public boolean isAtlasButOnlyOnePicWithOptAndIsLivePhoto() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "544");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, ImageMeta.class, w4.b);
    }

    public boolean isAtlasButOnlyOnePicWithOptAndNoLivePhoto() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "543");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, ImageMeta.class, x4.b);
    }

    public boolean isAtlasContainLivePhoto() {
        AtlasLivePhotoMeta.AtlasLivePhotoInfo[] atlasLivePhotoInfos;
        Object apply = PatchProxy.apply(this, QPhoto.class, "551");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        boolean a = e.a(this.mEntity, AtlasLivePhotoMeta.class, z.b);
        boolean isAtlasPhotos = isAtlasPhotos();
        if (!a || !isAtlasPhotos || (atlasLivePhotoInfos = getAtlasLivePhotoInfos()) == null || atlasLivePhotoInfos.length == 0 || atlasLivePhotoInfos.length != getAtlasListSize()) {
            return false;
        }
        return true;
    }

    public boolean isAtlasPhotos() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "541");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, ImageMeta.class, d1.b);
    }

    public boolean isAuditPrivatePhoto() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "21");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, rd.b);
    }

    public boolean isAuthorSubscribed() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "783");
        if (apply == PatchProxyResult.class) {
            apply = e.h(this.mEntity, PhotoMeta.class, sd.b);
        }
        return ((Boolean) apply).booleanValue();
    }

    public boolean isCanceledRecommend() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "74");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, td.b);
    }

    public boolean isChangedUserFollowStatus() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "758");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, ud.b);
    }

    public boolean isChorus() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "558");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        if (!isChorusSource() && !isChorusFollow()) {
            return false;
        }
        return true;
    }

    public boolean isChorusFollow() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "556");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        KaraokeChorusModel karaokeChorusModel = getKaraokeChorusModel();
        if (karaokeChorusModel != null && karaokeChorusModel.mType == 2) {
            return true;
        }
        return false;
    }

    public boolean isChorusSource() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "557");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        KaraokeChorusModel karaokeChorusModel = getKaraokeChorusModel();
        if (karaokeChorusModel != null && karaokeChorusModel.mType == 1) {
            return true;
        }
        return false;
    }

    public boolean isCityHotSpot() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "507");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        if (z6.s(this.mEntity) == PhotoType.CITY_HOT_SPOT) {
            return true;
        }
        return false;
    }

    public boolean isCloseLive() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "461");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, CommonMeta.class, w2.b);
    }

    public boolean isCollected() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "159");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, vd.b);
    }

    public boolean isCommonCard() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "479");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return u6.E7(this.mEntity);
    }

    public boolean isConsumed() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "750");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, wd.b);
    }

    public boolean isCoverPrefetchIndependentDisk() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "473");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, CoverMeta.class, d4.b);
    }

    public boolean isCoverPrefetchToMemory() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "475");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, CoverMeta.class, e4.b);
    }

    public boolean isCoverPrefetched() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "471");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, CoverMeta.class, f4.b);
    }

    public boolean isCreatedSearchCard() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "448");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, CommonMeta.class, x2.b);
    }

    public boolean isCustomerProfileRecommendTab() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "883");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, xd.b);
    }

    public boolean isDisableSharePanel() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "261");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, yd.b);
    }

    public boolean isDisallowShot() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "685");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, zd.b);
    }

    public boolean isDisliked() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "30");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, ae.b);
    }

    public boolean isDisplayPhotoCollectList() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "697");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, be.b);
    }

    public boolean isDisplayPhotoLikeList() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "696");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, ce.b);
    }

    public boolean isDolby() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "702");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        if (isMine()) {
            updateLocalFileIfAny();
        }
        return e.a(this.mEntity, VideoMeta.class, tg.b);
    }

    public boolean isEnablePaidQuestion() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "583");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, CommonMeta.class, y2.b);
    }

    public boolean isEyeMax() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "691");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return ((iw.b) i6n.b.b(-570058679)).d(this.mEntity);
    }

    public boolean isFeatureToFollowGuideShow() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "718");
        if (apply == PatchProxyResult.class) {
            apply = e.i(this.mEntity, PhotoMeta.class, de.b, Boolean.FALSE);
        }
        return ((Boolean) apply).booleanValue();
    }

    public boolean isFeatureToTabGuideMaskShow() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "720");
        if (apply == PatchProxyResult.class) {
            apply = e.i(this.mEntity, PhotoMeta.class, ee.b, Boolean.FALSE);
        }
        return ((Boolean) apply).booleanValue();
    }

    public boolean isFemale() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "243");
        if (apply == PatchProxyResult.class) {
            apply = e.h(this.mEntity, User.class, nh.b);
        }
        return ((Boolean) apply).booleanValue();
    }

    public String isFindForceInsert() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "799");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return e.f(this.mEntity, CommonMeta.class, z2.b);
    }

    public boolean isFindTkTemplate() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "509");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return u6.O7(this.mEntity);
    }

    public boolean isFollowFakeCard() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "170");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, fe.b);
    }

    public boolean isFootballLottiePlayed() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "458");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, CommonMeta.class, a3.b);
    }

    public boolean isFriendsVisibility() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "200");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, i6.b);
    }

    public boolean isFromJustWatchClickRequest() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "863");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, ge.b);
    }

    public boolean isFromPrePage() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "20");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, CommonMeta.class, b3.b);
    }

    public boolean isFullScreenTrans() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "885");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        if (!u6.z9(this.mEntity) || u6.Y7(this)) {
            return false;
        }
        return e.a(this.mEntity, PhotoMeta.class, he.b);
    }

    public boolean isFusionVideo() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "292");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return u6.W7(this.mEntity);
    }

    public boolean isHasHighCreativePull() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "347");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, ie.b);
    }

    public boolean isHdr() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "701");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        if (isMine()) {
            updateLocalFileIfAny();
        }
        return e.a(this.mEntity, VideoMeta.class, ug.b);
    }

    public boolean isHideQuickCmt() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "664");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, je.b);
    }

    public boolean isHls() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "581");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        KwaiManifest t5 = u6.t5(this.mEntity);
        if (t5 == null || t5.mMediaType != 1) {
            return false;
        }
        return true;
    }

    public boolean isHlsVideo() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "690");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, VideoMeta.class, com.yxcorp.gifshow.detail.qphotoplayer.a.b);
    }

    public boolean isIgnoreFriendUnreadRecommendCollection() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "16");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, CommonMeta.class, c3.b);
    }

    public boolean isInappropriate() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "559");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, ke.b);
    }

    public boolean isInjectPhoto() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "46");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, le.b);
    }

    public boolean isInsertRecommendPhoto() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "840");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, me.b);
    }

    public boolean isInsertedBackgroundPlayItem() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "23");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, CommonMeta.class, d3.b);
    }

    public boolean isInsertedByFeaturedOfflineOpt() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "53");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, ne.b);
    }

    public boolean isIntelligenceAlbum() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "649");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, oe.b);
    }

    public boolean isJoinedShopFansGroup() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "87");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        if (getShopFansGroupInfo() != null && getShopFansGroupInfo().mInfo != null) {
            return getShopFansGroupInfo().mInfo.mHasJoined;
        }
        return false;
    }

    @Override // wnb.f
    public boolean isKAtlasButOnlyOnePicWithOptAndNoLivePhoto() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "545");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return isAtlasButOnlyOnePicWithOptAndIsLivePhoto();
    }

    @Override // wnb.f
    public boolean isKAtlasPhotos() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "910");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return isAtlasPhotos();
    }

    @Override // wnb.f
    public boolean isKClip() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "223");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        CoverPicRecommendedCropWindow coverPicRecommendedCropWindow = (CoverPicRecommendedCropWindow) this.mEntity.b(CoverPicRecommendedCropWindow.class);
        if (coverPicRecommendedCropWindow != null && coverPicRecommendedCropWindow.isValid()) {
            return true;
        }
        return false;
    }

    @Override // wnb.f
    public boolean isKImageType() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "504");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return isImageType();
    }

    @Override // wnb.f
    public boolean isKLiked() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "327");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, t5.b);
    }

    @Override // wnb.f
    public boolean isKLinkGuest() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "222");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        BaseFeed baseFeed = this.mEntity;
        if (baseFeed instanceof LiveStreamFeed) {
            return e.a(baseFeed, LiveStreamModel.class, q.b);
        }
        return false;
    }

    @Override // wnb.f
    public boolean isKLivePicture() {
        ImageMeta imageMeta;
        Object apply = PatchProxy.apply(this, QPhoto.class, "903");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        BaseFeed baseFeed = this.mEntity;
        if (!(baseFeed instanceof ImageFeed) || (imageMeta = (ImageMeta) baseFeed.b(ImageMeta.class)) == null) {
            return false;
        }
        return imageMeta.mAtlasHasLivePhoto;
    }

    @Override // wnb.f
    public boolean isKLongPhotos() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "912");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return isLongPhotos();
    }

    @Override // wnb.f
    public boolean isKPhotoTop() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "326");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, g5.b);
    }

    @Override // wnb.f
    public boolean isKQuestionnaire() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "568");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return isQuestionnaire();
    }

    @Override // wnb.f
    public boolean isKSerialPayFeed() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "225");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, VideoMeta.class, jh.b);
    }

    @Override // wnb.f
    public boolean isKSinglePhoto() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "911");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return isSinglePhoto();
    }

    public boolean isKtv() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "553");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        if (getKaraokeInfo() != null) {
            return true;
        }
        return false;
    }

    public boolean isKtvMv() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "555");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        if (isKtv() && isVideoType()) {
            return true;
        }
        return false;
    }

    public boolean isKtvSong() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "554");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        if (isKtv() && isImageType()) {
            return true;
        }
        return false;
    }

    public boolean isLiked() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "29");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, t5.b);
    }

    public boolean isLimitVisibility() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "204");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, j6.b);
    }

    public boolean isLimitedTimeVisibility() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "205");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, k6.b);
    }

    public boolean isLiveStreamClip() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "197");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, u5.b);
    }

    public boolean isLocalCoverAggregateType() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "517");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        if (z6.s(this.mEntity) == PhotoType.LOCAL_COVER_AGGREGATE_FEED) {
            return true;
        }
        return false;
    }

    public boolean isLocalFunTemplateType() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "516");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return u6.B8(this.mEntity);
    }

    public boolean isLogEndCoveredRegion() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "670");
        if (apply == PatchProxyResult.class) {
            apply = e.h(this.mEntity, CommonMeta.class, e3.b);
        }
        return ((Boolean) apply).booleanValue();
    }

    public boolean isLogStartCoveredRegion() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "668");
        if (apply == PatchProxyResult.class) {
            apply = e.h(this.mEntity, CommonMeta.class, f3.b);
        }
        return ((Boolean) apply).booleanValue();
    }

    public boolean isLongPhotos() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "540");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, ImageMeta.class, e1.b);
    }

    public boolean isLongVideo() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "289");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        if (e.a(this.mEntity, VideoMeta.class, kh.b) || u6.w9(this.mEntity)) {
            return true;
        }
        return e.a(this.mEntity, VideoMeta.class, lh.b);
    }

    public boolean isManualHideProfileFollow() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "762");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, pe.b);
    }

    public boolean isManualHideRecommendFollowGuide() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "756");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, qe.b);
    }

    public boolean isManualHideSubscribeAuthor() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "754");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, re.b);
    }

    public boolean isMessageGroupVisibility() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "199");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        if (isPublic() && !TextUtils.x(getMessageGroupId())) {
            return true;
        }
        return false;
    }

    public boolean isMine() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "562");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return u6.L8(this.mEntity);
    }

    public boolean isMoodType() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "505");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        BaseFeed baseFeed = this.mEntity;
        if (baseFeed == null || PhotoType.fromInt(((CommonMeta) baseFeed.b(CommonMeta.class)).mType) != PhotoType.MOOD) {
            return false;
        }
        return true;
    }

    public boolean isMortisePlaceHolderFeed() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "174");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, se.b);
    }

    public boolean isNasaRecommendUser() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "514");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        if (z6.s(this.mEntity) == PhotoType.NASA_FEATURED_RECOMMEND_USER) {
            return true;
        }
        return false;
    }

    public boolean isNeedInitUnFold() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "857");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, te.b);
    }

    public boolean isNeedRetryFreeTraffic() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "617");
        if (apply == PatchProxyResult.class) {
            apply = e.h(this.mEntity, CommonMeta.class, g3.b);
        }
        return ((Boolean) apply).booleanValue();
    }

    public boolean isNeedShowCommentIcon() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "732");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, ue.b);
    }

    public boolean isNewColorHighSaturationSupport() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "96");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, ve.b);
    }

    public boolean isNewLiveMode() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "615");
        if (apply == PatchProxyResult.class) {
            apply = e.i(this.mEntity, LiveStreamModel.class, r.b, Boolean.FALSE);
        }
        return ((Boolean) apply).booleanValue();
    }

    public Boolean isNewPlayback() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "427");
        if (apply != PatchProxyResult.class) {
            return (Boolean) apply;
        }
        return (Boolean) e.h(this.mEntity, LivePlaybackMeta.class, e5.b);
    }

    public boolean isNightTipsPhoto() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "39");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, we.b);
    }

    public boolean isNoNeedToRequestPlcEntryStyleInfo() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "495");
        if (apply == PatchProxyResult.class) {
            apply = e.h(this.mEntity, PhotoMeta.class, xe.b);
        }
        return ((Boolean) apply).booleanValue();
    }

    public boolean isNonSlideAd() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "775");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        PhotoAdvertisementInterface advertisement = getAdvertisement();
        if (advertisement != null && ((iw.c) i6n.b.b(411842697)).f(advertisement)) {
            return true;
        }
        return false;
    }

    public boolean isOfflineFeedCard() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "172");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, ye.b);
    }

    public boolean isPYMKBigCardFeed() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "513");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return u6.W8(this.mEntity);
    }

    public boolean isPauseStatus() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "279");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, ze.b);
    }

    public boolean isPayCourse() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "686");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, VideoFeed.class, f6.b);
    }

    public boolean isPayCourseWaterMark() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "687");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, VideoFeed.class, w.b);
    }

    public boolean isPending() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "192");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, v5.b);
    }

    public boolean isPhotoInWatchLater() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "850");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, w5.b);
    }

    public boolean isPlayFailed() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "158");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, af.b);
    }

    public boolean isPlayLiving() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "465");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, LiveStreamModel.class, s.b);
    }

    public boolean isPoorNetRecordShowed() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "452");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, CommonMeta.class, h3.b);
    }

    public boolean isPosterInstant() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "206");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, l6.b);
    }

    public int isPredictDisFluency() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "123");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return e.c(this.mEntity, PhotoMeta.class, x5.b);
    }

    public boolean isPredictDynamicPrefetch() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "121");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, y5.b);
    }

    public boolean isPrefetch() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "117");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, z5.b);
    }

    public boolean isPrivate() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "196");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, a6.b);
    }

    public boolean isProfileFollowShow() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "281");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, bf.b);
    }

    public boolean isPublic() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "195");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, b6.b);
    }

    public boolean isPureAtlasPhotos() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "542");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, ImageMeta.class, y4.b);
    }

    public boolean isPureSinglePhoto() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "549");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, ImageMeta.class, m4.b);
    }

    public boolean isQuestionnaire() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "564");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        if (getQuestionnaireInfo() != null) {
            return true;
        }
        return false;
    }

    public boolean isQuickCommentShownByDelay() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "716");
        if (apply == PatchProxyResult.class) {
            apply = e.i(this.mEntity, PhotoMeta.class, cf.b, Boolean.FALSE);
        }
        return ((Boolean) apply).booleanValue();
    }

    public boolean isReachBottomRequest() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "119");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, c6.b);
    }

    public boolean isRecShowed() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "450");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, CommonMeta.class, i3.b);
    }

    public boolean isReceptRedpoint() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "584");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, CommonMeta.class, j3.b);
    }

    public boolean isRecommend() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "31");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, df.b);
    }

    public boolean isRecommendUserListFeed() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "512");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return u6.g9(this.mEntity);
    }

    public boolean isRecreationPhoto() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "656");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, ef.b);
    }

    public boolean isRedPacket() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "520");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, LiveStreamModel.class, t.b);
    }

    public boolean isSdVideoValid() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "316");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        CDNUrl[] sdVideoUrl = getSdVideoUrl();
        if (sdVideoUrl != null && sdVideoUrl.length > 0) {
            return true;
        }
        return false;
    }

    public boolean isSearchMerchant() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "506");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        if (z6.s(this.mEntity) == PhotoType.SEARCH_MERCHANT_FEED) {
            return true;
        }
        return false;
    }

    public boolean isSerialPayPhoto() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "689");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, VideoFeed.class, x.b);
    }

    public boolean isShareClicked() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "78");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, ff.b);
    }

    public boolean isShareCountExp() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "700");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, gf.b);
    }

    public boolean isShareToFollow() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "681");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        ShareToFollowModel shareToFollowModel = getShareToFollowModel();
        if (shareToFollowModel != null && shareToFollowModel.mCount > 0) {
            return true;
        }
        return false;
    }

    public boolean isShopFansShouldShow() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "86");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        if (getShopFansGroupInfo() == null) {
            return false;
        }
        return getShopFansGroupInfo().mShouldShow;
    }

    public boolean isShowFansTop() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "480");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return ((iw.b) i6n.b.b(-570058679)).n(this.mEntity);
    }

    public boolean isShowFollowingIntensify() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "389");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, hf.b);
    }

    public boolean isShowInviteFollowBack() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "36");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, r5.b);
    }

    public boolean isShowRemindFollowBack() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "37");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, s5.b);
    }

    public boolean isShowed() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "446");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, CommonMeta.class, k3.b);
    }

    public boolean isShowedCloseLive() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "463");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, CommonMeta.class, l3.b);
    }

    public boolean isShowedCoinReward() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "703");
        if (apply == PatchProxyResult.class) {
            apply = e.h(this.mEntity, CommonMeta.class, m3.b);
        }
        return ((Boolean) apply).booleanValue();
    }

    public boolean isShowedForAiChatGuide() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "454");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, CommonMeta.class, n3.b);
    }

    public boolean isShowedSurvey() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "63");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, if.b);
    }

    public boolean isShowingFriendCommentOrLikeLabel() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "861");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, jf.b);
    }

    public boolean isShowingRecentPublishTag() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "859");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, kf.b);
    }

    public boolean isShownCircleRecommendTag() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "68");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, lf.b);
    }

    public boolean isShownCityCelebrityGuide() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "56");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, mf.b);
    }

    public boolean isShownFollowRecommendTag() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "70");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, nf.b);
    }

    public boolean isShownInformationShare() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "760");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, of.b);
    }

    public boolean isShownLongpressLikeGuide() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "72");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, pf.b);
    }

    public boolean isShownNpsSurvey() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "61");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, qf.b);
    }

    public boolean isShownRecommendGuideTag() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "66");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, rf.b);
    }

    public boolean isShownRecommendMsgGuide() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "54");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, sf.b);
    }

    public boolean isShownRecommendPanelGuide() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "59");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, tf.b);
    }

    public boolean isShownThxRecommendGuide() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "57");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, uf.b);
    }

    public boolean isSinglePhoto() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "548");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, ImageMeta.class, n4.b);
    }

    public boolean isSinglePhotoWithOpt() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "547");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, ImageMeta.class, z4.b);
    }

    public boolean isSocailFamilarRelation() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "592");
        if (apply == PatchProxyResult.class) {
            apply = e.h(this.mEntity, CommonMeta.class, o3.b);
        }
        return ((Boolean) apply).booleanValue();
    }

    public boolean isSpecialUsersInvisibility() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "202");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, m6.b);
    }

    public boolean isSpecialUsersVisibility() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "201");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, n6.b);
    }

    public boolean isStatusLiked() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "45");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, UserStatus.class, sh.b);
    }

    public boolean isSupportDownloadType() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "519");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        if (!isVideoType() && !isSinglePhoto() && !isLongPhotos() && !isKtvSong() && !isAtlasPhotos()) {
            return false;
        }
        return true;
    }

    public boolean isTKShowed() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "779");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, FindTkFeedMeta.class, j4.b);
    }

    public boolean isTagTop() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "276");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, vf.b);
    }

    public boolean isTemplate() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "508");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return u6.q9(this.mEntity);
    }

    public boolean isTemplateGame() {
        TemplateFeedMeta templateFeedMeta;
        Object apply = PatchProxy.apply(this, QPhoto.class, "511");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        if (!isTemplate() || (templateFeedMeta = ((TemplateFeed) this.mEntity).mTemplateFeedModel) == null || templateFeedMeta.mTemplateType != 8) {
            return false;
        }
        return true;
    }

    public boolean isTopPhoto() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "560");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, wf.b);
    }

    public boolean isTripled() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "856");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, xf.b);
    }

    public boolean isUnFollowPhoto() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "657");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, User.class, rh.b);
    }

    public boolean isUserStatusPhoto() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "655");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, yf.b);
    }

    public boolean isVideoAndNotKtv() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "518");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        if (isVideoType() && !isKtv()) {
            return true;
        }
        return false;
    }

    public boolean isVideoType() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "515");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        BaseFeed baseFeed = this.mEntity;
        if (!(baseFeed instanceof VideoFeed) && !u6.n7(baseFeed)) {
            return false;
        }
        return true;
    }

    public boolean isWatchLaterFinished() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "852");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, d6.b);
    }

    @z0.a
    public boolean needMoveUp4Pad() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "878");
        if (apply == PatchProxyResult.class) {
            apply = e.h(this.mEntity, PhotoMeta.class, zf.b);
        }
        return ((Boolean) apply).booleanValue();
    }

    public long numberOfCollects() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "330");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).longValue();
        }
        return e.e(this.mEntity, PhotoMeta.class, ag.b);
    }

    public int numberOfComments() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "329");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return e.c(this.mEntity, PhotoMeta.class, bg.b);
    }

    public int numberOfDownload() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "341");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return e.c(this.mEntity, PhotoMeta.class, cg.b);
    }

    public int numberOfLike() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "325");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return e.c(this.mEntity, PhotoMeta.class, h5.b);
    }

    public int numberOfLikeOnLine() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "328");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return e.c(this.mEntity, PhotoMeta.class, dg.b);
    }

    public int numberOfPanelHoldCount() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "346");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return e.c(this.mEntity, PhotoMeta.class, eg.b);
    }

    public int numberOfPanelPressCount() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "345");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return e.c(this.mEntity, PhotoMeta.class, fg.b);
    }

    public int numberOfPhotoForwardCount() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "344");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return e.c(this.mEntity, PhotoMeta.class, gg.b);
    }

    public int numberOfRecToFriendCount() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "349");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return e.c(this.mEntity, PhotoMeta.class, hg.b);
    }

    public int numberOfReview() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "323");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        if (hea.d.Y0()) {
            return n.f("KEY_PHOTO_REVIEW_COUNT", 0);
        }
        return e.c(this.mEntity, PhotoMeta.class, ig.b);
    }

    public int numberOfReward() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "309");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return e.c(this.mEntity, PhotoMeta.class, jg.b);
    }

    public int numberOfScreenshotCount() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "343");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return e.c(this.mEntity, PhotoMeta.class, kg.b);
    }

    public int numberOfShare() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "340");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        if (hea.d.Y0()) {
            return n.f("KEY_PHOTO_SHARE_COUNT", 0);
        }
        return e.c(this.mEntity, PhotoMeta.class, lg.b);
    }

    public int numberOfViewers() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "331");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return e.c(this.mEntity, PhotoMeta.class, mg.b);
    }

    public Observable<QPhoto> observePostChange() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "684");
        if (apply != PatchProxyResult.class) {
            return (Observable) apply;
        }
        return this.mSubject.hide();
    }

    public final void processCommentCountIfNeeded() {
        CommonMeta commonMeta;
        int mockedCommentCount;
        if (!PatchProxy.applyVoid(this, QPhoto.class, "4") && getEntity() != null && (commonMeta = getCommonMeta()) != null && (mockedCommentCount = commonMeta.getMockedCommentCount()) > 0) {
            setNumberOfComments(mockedCommentCount);
            commonMeta.resetMockedCommentCount();
        }
    }

    public int recreationSetting() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "311");
        if (apply != PatchProxyResult.class) {
            return ((Number) apply).intValue();
        }
        return e.c(this.mEntity, PhotoMeta.class, ng.b);
    }

    public RightWeChatShareButtonModel rightWeChatShareButton() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "811");
        if (apply != PatchProxyResult.class) {
            return (RightWeChatShareButtonModel) apply;
        }
        return (RightWeChatShareButtonModel) e.h(this.mEntity, CommonMeta.class, q3.b);
    }

    public void setPredictDynamicPrefetch() {
        if (PatchProxy.applyVoid(this, QPhoto.class, "120")) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, og.b);
    }

    public boolean shieldStillAvailable() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "609");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        if (getShieldInfo() != null && getShieldInfo().f()) {
            return true;
        }
        return false;
    }

    public boolean shouldShowBottomComponentView() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "406");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, e6.b);
    }

    public boolean shouldShowViewersPage() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "332");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, pg.b);
    }

    public boolean showCoCreateIcon() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "782");
        if (apply == PatchProxyResult.class) {
            apply = e.h(this.mEntity, PhotoMeta.class, qg.b);
        }
        return ((Boolean) apply).booleanValue();
    }

    @z0.a
    public String toString() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "722");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return "photoId: " + getPhotoId() + ", userID: " + getUserId();
    }

    public void updateLocalFileIfAny() {
        if (PatchProxy.applyVoid(this, QPhoto.class, "723")) {
            return;
        }
        String photoId = getPhotoId();
        if (TextUtils.x(photoId)) {
            dz8.c.f().e("mockData", "usingLocalFileFirst: photoId is empty " + photoId, new Object[0]);
            return;
        }
        VideoMeta videoMeta = (VideoMeta) this.mEntity.b(VideoMeta.class);
        if (videoMeta == null) {
            dz8.c.f().w("mockData", "usingLocalFileFirst: no VideoMeta", new Object[0]);
            return;
        }
        File e = h0.e(videoMeta);
        if (b6n.b.X(e)) {
            dz8.c.f().i("mockData", "usingLocalFileFirst: already is local case " + e.getAbsolutePath(), new Object[0]);
            return;
        }
        File file = new File(((FileManager) i6n.b.b(-1504323719)).f(".video_cache"), w7.a(photoId));
        if (!file.exists()) {
            dz8.c.f().i("mockData", "usingLocalFileFirst: do not exist " + file, new Object[0]);
            return;
        }
        setLocalVideoUrl(new CDNUrl("", file.getAbsolutePath()));
        dz8.c.f().i("mockData", "usingLocalFileFirst: set local photo id=" + photoId + "localFile=" + file, new Object[0]);
    }

    public boolean useLive() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "350");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, rg.b);
    }

    public boolean useMultiRateV2() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "692");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        if (!isHlsVideo() && e.a(this.mEntity, VideoMeta.class, vg.b) && !isPayCourse()) {
            return true;
        }
        return false;
    }

    public boolean recognizeAsInvalidData() {
        Object apply = PatchProxy.apply(this, QPhoto.class, "587");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        for (d dVar : sInvalidFeedCheckerList) {
            if (dVar.a(this.mEntity) != null) {
                return dVar.a(this.mEntity).booleanValue();
            }
        }
        if (isLiveStream() || isAd() || u6.a8(this.mEntity) || u6.u7(this.mEntity) || u6.R8(this.mEntity) || u6.C8(this.mEntity) || u6.K8(this.mEntity) || z6.s(this.mEntity) == PhotoType.NEW_TILE_PIC || u6.k7(this.mEntity) || u6.r9(this.mEntity) || u6.k8(this.mEntity) || u6.W8(this.mEntity) || u6.Y8(this.mEntity) || isFindTkTemplate()) {
            return false;
        }
        if (isPending()) {
            dz8.c.f().i("QPhotoFilter", "photo isPending, invalid", new Object[0]);
            return true;
        }
        if (o5n.j.h(getCoverThumbnailUrls()) && TextUtils.x(getCoverThumbnailUrl())) {
            dz8.c.f().i("QPhotoFilter", "photo coverThumbnailUrl is null, invalid", new Object[0]);
            return true;
        }
        if (isVideoType() && o5n.j.h(getVideoUrls()) && !TextUtils.x(getVideoUrl())) {
            dz8.c.f().i("QPhotoFilter", "photo videoUrl is null, invalid", new Object[0]);
            return true;
        }
        if (isVideoType() && ((VideoFeed) this.mEntity).mExtMeta == null) {
            com.kwai.async.a.b(new c(this), "dqn0zzdqsr/ijhtjpy/govjvz0RRiquq", "sgdqhpj|fCtKoxbnjfEcuc");
        }
        if ((!isAtlasPhotos() && !isLongPhotos()) || !t.f(getAtlasList())) {
            return false;
        }
        return true;
    }

    public static void addInvalidFeedChecker(d dVar) {
        if (PatchProxy.applyVoidOneRefs(dVar, null, QPhoto.class, "585")) {
            return;
        }
        sInvalidFeedCheckerList.add(dVar);
    }

    public static void addPhotoWrapperIdProvider(e eVar) {
        if (PatchProxy.applyVoidOneRefs(eVar, null, QPhoto.class, "234")) {
            return;
        }
        sPhotoWrapperIdProviderList.add(eVar);
    }

    public static /* synthetic */ Boolean lambda$allowFavourAuthorGuide$205(PhotoMeta photoMeta) {
        boolean z;
        RewardPhotoInfo rewardPhotoInfo = photoMeta.mRewardPhotoInfo;
        if (rewardPhotoInfo != null && rewardPhotoInfo.mAllowFavourAuthorGuide) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$canRewarded$203(PhotoMeta photoMeta) {
        boolean z;
        RewardPhotoInfo rewardPhotoInfo = photoMeta.mRewardPhotoInfo;
        if (rewardPhotoInfo != null && rewardPhotoInfo.mCanReward) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$disableFollowShoot$208(PhotoMeta photoMeta) {
        boolean z;
        FollowShootModel followShootModel = photoMeta.mFollowShootModel;
        if (followShootModel != null && followShootModel.mDisableFollowShoot) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Integer lambda$favorAuthorGuideResident$206(PhotoMeta photoMeta) {
        int i;
        RewardPhotoInfo rewardPhotoInfo = photoMeta.mRewardPhotoInfo;
        if (rewardPhotoInfo == null) {
            i = 0;
        } else {
            i = rewardPhotoInfo.mFavourAuthorGuideResident;
        }
        return Integer.valueOf(i);
    }

    public static /* synthetic */ Integer lambda$getNewColor$72(PhotoMeta photoMeta) {
        int avgColorInt;
        SmartColorInfo smartColorInfo = photoMeta.mSmartColorInfo;
        if (smartColorInfo == null) {
            avgColorInt = 0;
        } else {
            avgColorInt = smartColorInfo.getAvgColorInt();
        }
        return Integer.valueOf(avgColorInt);
    }

    public static /* synthetic */ Integer lambda$getSupportType$481(PhotoMeta photoMeta) {
        int i;
        if (photoMeta == null) {
            i = 0;
        } else {
            i = photoMeta.mSupportType;
        }
        return Integer.valueOf(i);
    }

    public static /* synthetic */ Integer lambda$getVideoColdStartType$482(PhotoMeta photoMeta) {
        int i;
        if (photoMeta == null) {
            i = 0;
        } else {
            i = photoMeta.mVideoColdStartType;
        }
        return Integer.valueOf(i);
    }

    public static /* synthetic */ Boolean lambda$hasRewarded$202(PhotoMeta photoMeta) {
        boolean z;
        RewardPhotoInfo rewardPhotoInfo = photoMeta.mRewardPhotoInfo;
        if (rewardPhotoInfo != null && rewardPhotoInfo.mHasReward) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$isDisplayPhotoCollectList$480(PhotoMeta photoMeta) {
        boolean z;
        UserSetting userSetting = photoMeta.mUserSetting;
        if (userSetting != null && userSetting.mDisplayPhotoCollectList) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$isDisplayPhotoLikeList$479(PhotoMeta photoMeta) {
        boolean z;
        UserSetting userSetting = photoMeta.mUserSetting;
        if (userSetting != null && userSetting.mDisplayPhotoLikeList) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$isKLinkGuest$157(LiveStreamModel liveStreamModel) {
        boolean z = true;
        if (liveStreamModel.mLiveMicSourceType != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$isKSerialPayFeed$158(VideoMeta videoMeta) {
        boolean z;
        if (videoMeta.mTubePhotoPayInfo != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$isLongVideo$194(VideoMeta videoMeta) {
        boolean z;
        if (videoMeta.mFusionInfo != null) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$isNewColorHighSaturationSupport$73(PhotoMeta photoMeta) {
        boolean z;
        SmartColorInfo smartColorInfo = photoMeta.mSmartColorInfo;
        if (smartColorInfo != null && smartColorInfo.mHighSaturation) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$isRecreationPhoto$458(PhotoMeta photoMeta) {
        boolean z;
        RecreationSettingInfo recreationSettingInfo = photoMeta.mRecreationSettingInfo;
        if (recreationSettingInfo != null && recreationSettingInfo.mIsRecreationPhoto) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$isShowFollowingIntensify$277(PhotoMeta photoMeta) {
        boolean z;
        if (photoMeta.mPhotoFollowingIntensify > 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$isUnFollowPhoto$459(User user) {
        boolean z;
        if (user.mFollowStatus == User.FollowStatus.UNFOLLOW) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Integer lambda$numberOfReward$207(PhotoMeta photoMeta) {
        int i;
        RewardPhotoInfo rewardPhotoInfo = photoMeta.mRewardPhotoInfo;
        if (rewardPhotoInfo == null) {
            i = 0;
        } else {
            i = rewardPhotoInfo.mRewardCount;
        }
        return Integer.valueOf(i);
    }

    public static /* synthetic */ Boolean lambda$setPredictDynamicPrefetch$94(PhotoMeta photoMeta) {
        photoMeta.mIsPredictDynamicPrefetch = true;
        return Boolean.TRUE;
    }

    public static void removeInvalidFeedChecker(d dVar) {
        if (PatchProxy.applyVoidOneRefs(dVar, null, QPhoto.class, "586")) {
            return;
        }
        sInvalidFeedCheckerList.add(dVar);
    }

    public static void removePhotoWrapperIdProvider(e eVar) {
        if (PatchProxy.applyVoidOneRefs(eVar, null, QPhoto.class, "235")) {
            return;
        }
        sPhotoWrapperIdProviderList.add(eVar);
    }

    public void setAdvertisement(PhotoAdvertisementInterface photoAdvertisementInterface) {
        if (PatchProxy.applyVoidOneRefs(photoAdvertisementInterface, this, QPhoto.class, "496")) {
            return;
        }
        this.mEntity.c("AD", photoAdvertisementInterface);
    }

    public void setEnableAuthorAigcSubtitle(boolean z) {
        AiSubtitleInfo aiSubtitleInfo;
        if (!PatchProxy.applyVoidBoolean(QPhoto.class, "259", this, z) && (aiSubtitleInfo = getAiSubtitleInfo()) != null) {
            aiSubtitleInfo.setEnableAiSubtitle(z);
        }
    }

    @Deprecated
    public void setExpTag(String str) {
        e.h(this.mEntity, CommonMeta.class, new t6(str));
    }

    public void setFusionInfo(FusionInfo fusionInfo) {
        if (PatchProxy.applyVoidOneRefs(fusionInfo, this, QPhoto.class, "298")) {
            return;
        }
        u6.Qd(this.mEntity, fusionInfo);
    }

    public void setIndexChangeReason(String str) {
        FeedLifeTracker feedLifeTracker;
        if (!PatchProxy.applyVoidOneRefs(str, this, QPhoto.class, "150") && (feedLifeTracker = getFeedLifeTracker()) != null) {
            feedLifeTracker.mIndexChangeReason = str;
        }
    }

    @Override // wnb.f
    public void setKAlreadyClickComment(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "747", this, z)) {
            return;
        }
        setAlreadyClickComment(z);
    }

    @Override // wnb.f
    public void setKCommentSortTypeStr(@z0.a String str) {
        if (PatchProxy.applyVoidOneRefs(str, this, QPhoto.class, "216")) {
            return;
        }
        setCommentSortTypeStr(str);
    }

    @Override // wnb.f
    public void setKCustomerProfileRecommendTabFlag(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "941", this, z)) {
            return;
        }
        setCustomerProfileRecommendTabFlag(z);
    }

    @Override // wnb.f
    public void setKHasCommentSurveyShowed(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "923", this, z)) {
            return;
        }
        setHasCommentSurveyShowed(z);
    }

    @Override // wnb.f
    public void setKNeedInitUnFold(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "252", this, z)) {
            return;
        }
        setNeedInitUnFold(z);
    }

    @Override // wnb.f
    public void setKisPrefetch(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "221", this, z)) {
            return;
        }
        setPrefetch(z);
    }

    public QPhoto setPosition(int i) {
        Object applyInt = PatchProxy.applyInt(QPhoto.class, "466", this, i);
        if (applyInt != PatchProxyResult.class) {
            return (QPhoto) applyInt;
        }
        u6.Ue(this.mEntity, i);
        return this;
    }

    public QPhoto setPullDownRefreshTime(int i) {
        Object applyInt = PatchProxy.applyInt(QPhoto.class, "467", this, i);
        if (applyInt != PatchProxyResult.class) {
            return (QPhoto) applyInt;
        }
        u6.We(this.mEntity, i);
        return this;
    }

    @Deprecated
    public void setSource(String str) {
        e.h(this.mEntity, CommonMeta.class, new l7(str));
    }

    public void setUser(User user) {
        if (PatchProxy.applyVoidOneRefs(user, this, QPhoto.class, "246")) {
            return;
        }
        this.mEntity.f(User.class, user);
    }

    @Override // com.smile.gifmaker.mvps.utils.DefaultSyncable, qye.b
    public void startSyncWithActivity(Observable observable) {
        if (PatchProxy.applyVoidOneRefs(observable, this, QPhoto.class, "679")) {
            return;
        }
        this.mEntity.startSyncWithActivity(observable);
    }

    @Override // com.smile.gifmaker.mvps.utils.DefaultSyncable, qye.b
    public void startSyncWithFragment(Observable observable) {
        if (PatchProxy.applyVoidOneRefs(observable, this, QPhoto.class, "678")) {
            return;
        }
        this.mEntity.startSyncWithFragment(observable);
    }

    @Override // qye.b
    public void sync(@z0.a QPhoto qPhoto) {
        if (PatchProxy.applyVoidOneRefs(qPhoto, this, QPhoto.class, "674")) {
            return;
        }
        this.mEntity.sync((SyncableProvider) qPhoto.mEntity);
    }

    public void updatePostChange(QPhoto qPhoto) {
        a<QPhoto> aVar;
        if (PatchProxy.applyVoidOneRefs(qPhoto, this, QPhoto.class, "683") || (aVar = this.mSubject) == null) {
            return;
        }
        aVar.onNext(qPhoto);
    }

    public static /* synthetic */ Boolean lambda$isAllowRecommend$28(PhotoMeta photoMeta) {
        MyRecommendInfo myRecommendInfo = photoMeta.mMyRecommendInfo;
        boolean z = true;
        if (myRecommendInfo != null) {
            if (myRecommendInfo.mRecommend <= 0) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
        if (photoMeta.mRecommend <= 0) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$isRecommend$25(PhotoMeta photoMeta) {
        MyRecommendInfo myRecommendInfo = photoMeta.mMyRecommendInfo;
        boolean z = false;
        if (myRecommendInfo != null) {
            if (myRecommendInfo.mRecommend == 1) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
        if (photoMeta.mRecommend == 1) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static void onUpdateMediaInfo(BaseFeed baseFeed) {
        if (!PatchProxy.applyVoidOneRefs(baseFeed, null, QPhoto.class, "882") && !PatchProxy.applyVoidOneRefs(baseFeed, null, o8l.c.class, PhotoAdvertisement.COMMENT_ACTIONBAR_STYLE_2)) {
            o8l.c.a(baseFeed);
        }
    }

    @Override // a6c.b
    public void addIndexChangeReason(String str) {
        CommonMeta commonMeta;
        if (!PatchProxy.applyVoidOneRefs(str, this, QPhoto.class, "789") && (commonMeta = getCommonMeta()) != null) {
            if (commonMeta.mFeedLifeTracker == null) {
                commonMeta.mFeedLifeTracker = new FeedLifeTracker();
            }
            commonMeta.mFeedLifeTracker.addUpdateReason(str);
        }
    }

    public List<CDNUrl> getAtlasPhotosCdn(int i) {
        Object applyInt = PatchProxy.applyInt(QPhoto.class, "523", this, i);
        if (applyInt != PatchProxyResult.class) {
            return (List) applyInt;
        }
        return (List) e.h(this.mEntity, ImageMeta.class, new q0(i));
    }

    public ImageMeta.AtlasCoverSize getAtlasSize(int i) {
        Object applyInt = PatchProxy.applyInt(QPhoto.class, "530", this, i);
        if (applyInt != PatchProxyResult.class) {
            return (ImageMeta.AtlasCoverSize) applyInt;
        }
        return (ImageMeta.AtlasCoverSize) e.h(this.mEntity, ImageMeta.class, new ish.b1(i));
    }

    public <T> T getCoverMetaExtra(String str) {
        T t = (T) PatchProxy.applyOneRefs(str, this, QPhoto.class, "571");
        if (t != PatchProxyResult.class) {
            return t;
        }
        return (T) e.h(this.mEntity, CoverMeta.class, new m7(str));
    }

    public String getFeedLogCtxString(String str) {
        Object applyOneRefs = PatchProxy.applyOneRefs(str, this, QPhoto.class, "376");
        if (applyOneRefs != PatchProxyResult.class) {
            return (String) applyOneRefs;
        }
        FeedLogCtx feedLogCtx = getFeedLogCtx();
        if (feedLogCtx != null) {
            return feedLogCtx.toJsonString(str);
        }
        return null;
    }

    @Override // wnb.f
    public boolean getPhotoElementManageCahceValue(@z0.a String str) {
        Object applyOneRefs = PatchProxy.applyOneRefs(str, this, QPhoto.class, "237");
        if (applyOneRefs != PatchProxyResult.class) {
            return ((Boolean) applyOneRefs).booleanValue();
        }
        return this.mPhotoElementMangeList.get(str).booleanValue();
    }

    @Override // a6c.b
    public boolean isSame(@z0.a b bVar) {
        Object applyOneRefs = PatchProxy.applyOneRefs(bVar, this, QPhoto.class, "790");
        if (applyOneRefs != PatchProxyResult.class) {
            return ((Boolean) applyOneRefs).booleanValue();
        }
        if (bVar instanceof QPhoto) {
            return this.mEntity.isSame(((QPhoto) bVar).mEntity);
        }
        if (bVar instanceof BaseFeed) {
            return this.mEntity.isSame(bVar);
        }
        return false;
    }

    public boolean isShowed(int i) {
        Object applyInt = PatchProxy.applyInt(QPhoto.class, "444", this, i);
        if (applyInt != PatchProxyResult.class) {
            return ((Boolean) applyInt).booleanValue();
        }
        return e.a(this.mEntity, CommonMeta.class, new q3(i));
    }

    @Override // wnb.f
    public boolean photoElementManageListContains(@z0.a String str) {
        Object applyOneRefs = PatchProxy.applyOneRefs(str, this, QPhoto.class, "238");
        if (applyOneRefs != PatchProxyResult.class) {
            return ((Boolean) applyOneRefs).booleanValue();
        }
        return this.mPhotoElementMangeList.containsKey(str);
    }

    public QPhoto setAiChatGuideShowed(boolean z) {
        Object applyBoolean = PatchProxy.applyBoolean(QPhoto.class, "457", this, z);
        if (applyBoolean != PatchProxyResult.class) {
            return (QPhoto) applyBoolean;
        }
        e.h(this.mEntity, CommonMeta.class, new a0(z));
        return this;
    }

    public boolean setAuthorSubscribed(boolean z) {
        Object applyBoolean = PatchProxy.applyBoolean(QPhoto.class, "784", this, z);
        if (applyBoolean != PatchProxyResult.class) {
            return ((Boolean) applyBoolean).booleanValue();
        }
        return ((Boolean) e.h(this.mEntity, PhotoMeta.class, new l1(z))).booleanValue();
    }

    public String setCaption(String str) {
        Object applyOneRefs = PatchProxy.applyOneRefs(str, this, QPhoto.class, "266");
        if (applyOneRefs != PatchProxyResult.class) {
            return (String) applyOneRefs;
        }
        return e.f(this.mEntity, CommonMeta.class, new q6(str));
    }

    public String setCaptionTitle(String str) {
        Object applyOneRefs = PatchProxy.applyOneRefs(str, this, QPhoto.class, "271");
        if (applyOneRefs != PatchProxyResult.class) {
            return (String) applyOneRefs;
        }
        return e.f(this.mEntity, CommonMeta.class, new s6(str));
    }

    public QPhoto setCloseLive(boolean z) {
        Object applyBoolean = PatchProxy.applyBoolean(QPhoto.class, "460", this, z);
        if (applyBoolean != PatchProxyResult.class) {
            return (QPhoto) applyBoolean;
        }
        e.h(this.mEntity, CommonMeta.class, new ish.b0(z));
        return this;
    }

    public QPhoto setCreatedSearchCard(boolean z) {
        Object applyBoolean = PatchProxy.applyBoolean(QPhoto.class, "449", this, z);
        if (applyBoolean != PatchProxyResult.class) {
            return (QPhoto) applyBoolean;
        }
        e.h(this.mEntity, CommonMeta.class, new c0(z));
        return this;
    }

    public void setFirstScreenShowRatio(float f) {
        if (PatchProxy.applyVoidFloat(QPhoto.class, "818", this, f)) {
            return;
        }
        e.i(this.mEntity, CommonMeta.class, new ish.j(f), Float.valueOf(0.0f));
    }

    public QPhoto setFootballLottiePlayed(boolean z) {
        Object applyBoolean = PatchProxy.applyBoolean(QPhoto.class, "459", this, z);
        if (applyBoolean != PatchProxyResult.class) {
            return (QPhoto) applyBoolean;
        }
        e.h(this.mEntity, CommonMeta.class, new ish.d0(z));
        return this;
    }

    public void setFreeTraffic(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "208", this, z)) {
            return;
        }
        BaseFeed baseFeed = this.mEntity;
        if (baseFeed instanceof LiveStreamFeed) {
            e.h(baseFeed, QLivePlayConfig.class, new z(z));
        } else {
            e.h(baseFeed, CommonMeta.class, new e0(z));
        }
    }

    public QPhoto setFusionSDKFetch(boolean z) {
        Object applyBoolean = PatchProxy.applyBoolean(QPhoto.class, "294", this, z);
        if (applyBoolean != PatchProxyResult.class) {
            return (QPhoto) applyBoolean;
        }
        if (getFusionInfo() != null) {
            getFusionInfo().isEnableSDKFetch = z;
        }
        return this;
    }

    public boolean setHasShownNegativeSnackBar(boolean z) {
        Object applyBoolean = PatchProxy.applyBoolean(QPhoto.class, "836", this, z);
        if (applyBoolean != PatchProxyResult.class) {
            return ((Boolean) applyBoolean).booleanValue();
        }
        return e.a(this.mEntity, PhotoMeta.class, new e2(z));
    }

    public void setIsNonSlideAd(boolean z) {
        PhotoAdvertisementInterface advertisement;
        if (!PatchProxy.applyVoidBoolean(QPhoto.class, "772", this, z) && (advertisement = getAdvertisement()) != null) {
            ((iw.c) i6n.b.b(411842697)).c(advertisement, z);
        }
    }

    public QPhoto setListLoadSequenceID(String str) {
        Object applyOneRefs = PatchProxy.applyOneRefs(str, this, QPhoto.class, "437");
        if (applyOneRefs != PatchProxyResult.class) {
            return (QPhoto) applyOneRefs;
        }
        e.h(this.mEntity, CommonMeta.class, new a7(str));
        return this;
    }

    public QPhoto setLogEndCoveredRegion(boolean z) {
        Object applyBoolean = PatchProxy.applyBoolean(QPhoto.class, "669", this, z);
        if (applyBoolean != PatchProxyResult.class) {
            return (QPhoto) applyBoolean;
        }
        e.h(this.mEntity, CommonMeta.class, new o0(z));
        return this;
    }

    public QPhoto setLogStartCoveredRegion(boolean z) {
        Object applyBoolean = PatchProxy.applyBoolean(QPhoto.class, "667", this, z);
        if (applyBoolean != PatchProxyResult.class) {
            return (QPhoto) applyBoolean;
        }
        e.h(this.mEntity, CommonMeta.class, new p0(z));
        return this;
    }

    public QPhoto setPageIndex(int i) {
        Object applyInt = PatchProxy.applyInt(QPhoto.class, "434", this, i);
        if (applyInt != PatchProxyResult.class) {
            return (QPhoto) applyInt;
        }
        e.h(this.mEntity, CommonMeta.class, new j7(i));
        return this;
    }

    public Boolean setPhotoIsSerialFollowPush(boolean z) {
        Object applyBoolean = PatchProxy.applyBoolean(QPhoto.class, "270", this, z);
        if (applyBoolean != PatchProxyResult.class) {
            return (Boolean) applyBoolean;
        }
        return Boolean.valueOf(e.a(this.mEntity, CommonMeta.class, new ish.s0(z)));
    }

    public QPhoto setPlayLiving(boolean z) {
        Object applyBoolean = PatchProxy.applyBoolean(QPhoto.class, "464", this, z);
        if (applyBoolean != PatchProxyResult.class) {
            return (QPhoto) applyBoolean;
        }
        e.h(this.mEntity, LiveStreamModel.class, new y(z));
        return this;
    }

    public QPhoto setPoorNetRecordShowed(boolean z) {
        Object applyBoolean = PatchProxy.applyBoolean(QPhoto.class, "453", this, z);
        if (applyBoolean != PatchProxyResult.class) {
            return (QPhoto) applyBoolean;
        }
        e.h(this.mEntity, CommonMeta.class, new t0(z));
        return this;
    }

    public void setPrefetch(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "116", this, z)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new ish.c3(z));
        if (z) {
            setCacheType(4);
        }
    }

    public QPhoto setRecShowed(boolean z) {
        Object applyBoolean = PatchProxy.applyBoolean(QPhoto.class, "451", this, z);
        if (applyBoolean != PatchProxyResult.class) {
            return (QPhoto) applyBoolean;
        }
        e.h(this.mEntity, CommonMeta.class, new v0(z));
        return this;
    }

    public QPhoto setSearchSessionId(String str) {
        Object applyOneRefs = PatchProxy.applyOneRefs(str, this, QPhoto.class, "443");
        if (applyOneRefs != PatchProxyResult.class) {
            return (QPhoto) applyOneRefs;
        }
        e.h(this.mEntity, CommonMeta.class, new g7(str));
        return this;
    }

    public QPhoto setSearchUssid(String str) {
        Object applyOneRefs = PatchProxy.applyOneRefs(str, this, QPhoto.class, "441");
        if (applyOneRefs != PatchProxyResult.class) {
            return (QPhoto) applyOneRefs;
        }
        e.h(this.mEntity, CommonMeta.class, new h7(str));
        return this;
    }

    public QPhoto setShowed(boolean z) {
        Object applyBoolean = PatchProxy.applyBoolean(QPhoto.class, "447", this, z);
        if (applyBoolean != PatchProxyResult.class) {
            return (QPhoto) applyBoolean;
        }
        e.h(this.mEntity, CommonMeta.class, new w0(z));
        return this;
    }

    public QPhoto setShowedCloseLive(boolean z) {
        Object applyBoolean = PatchProxy.applyBoolean(QPhoto.class, "462", this, z);
        if (applyBoolean != PatchProxyResult.class) {
            return (QPhoto) applyBoolean;
        }
        e.h(this.mEntity, CommonMeta.class, new ish.x0(z));
        return this;
    }

    public QPhoto setShowedForAiChatGuide(boolean z) {
        Object applyBoolean = PatchProxy.applyBoolean(QPhoto.class, "455", this, z);
        if (applyBoolean != PatchProxyResult.class) {
            return (QPhoto) applyBoolean;
        }
        e.h(this.mEntity, CommonMeta.class, new z0(z));
        return this;
    }

    public QPhoto setTKShowed(boolean z) {
        Object applyBoolean = PatchProxy.applyBoolean(QPhoto.class, "780", this, z);
        if (applyBoolean != PatchProxyResult.class) {
            return (QPhoto) applyBoolean;
        }
        e.a(this.mEntity, FindTkFeedMeta.class, new f1(z));
        return this;
    }

    public QPhoto setWaSuAuthFetch(boolean z) {
        Object applyBoolean = PatchProxy.applyBoolean(QPhoto.class, "295", this, z);
        if (applyBoolean != PatchProxyResult.class) {
            return (QPhoto) applyBoolean;
        }
        if (u6.x9(this)) {
            u6.W6(this).isNeedAuth = z;
        }
        return this;
    }

    public boolean equals(Object obj) {
        Object applyOneRefs = PatchProxy.applyOneRefs(obj, this, QPhoto.class, "570");
        if (applyOneRefs != PatchProxyResult.class) {
            return ((Boolean) applyOneRefs).booleanValue();
        }
        if (obj instanceof QPhoto) {
            return this.mEntity.equals(((QPhoto) obj).mEntity);
        }
        if (obj instanceof BaseFeed) {
            return this.mEntity.equals(obj);
        }
        return super.equals(obj);
    }

    public QPhoto(BaseFeed baseFeed) {
        this();
        if (PatchProxy.applyVoidOneRefs(baseFeed, this, QPhoto.class, "3")) {
            return;
        }
        this.mEntity = baseFeed;
        if (baseFeed == null) {
            return;
        }
        processCommentCountIfNeeded();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$canFreeFavorAuthor$204(PhotoMeta photoMeta) {
        boolean z;
        RewardPhotoInfo rewardPhotoInfo;
        if (!canRewarded() && (rewardPhotoInfo = photoMeta.mRewardPhotoInfo) != null && rewardPhotoInfo.mCanFreeFavorAuthor) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ String lambda$getRecommendMsg$27(PhotoMeta photoMeta) {
        String str;
        MyRecommendInfo myRecommendInfo = photoMeta.mMyRecommendInfo;
        if (myRecommendInfo != null && (str = myRecommendInfo.mRecommendComment) != null && !str.isEmpty()) {
            return photoMeta.mMyRecommendInfo.mRecommendComment;
        }
        return null;
    }

    public void addPlayerPCDNDownloadBytes(long j) {
        if (PatchProxy.applyVoidLong(QPhoto.class, "142", this, j)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new m5(j));
    }

    public void addPlayerPCDNDownloadCostMs(long j) {
        if (PatchProxy.applyVoidLong(QPhoto.class, "144", this, j)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new n5(j));
    }

    public void addPreloadPCDNDownloadBytes(long j) {
        if (PatchProxy.applyVoidLong(QPhoto.class, "138", this, j)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new o5(j));
    }

    public void addPreloadPCDNDownloadCostMs(long j) {
        if (PatchProxy.applyVoidLong(QPhoto.class, "140", this, j)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new p5(j));
    }

    @Override // wnb.f
    public void setAcceptTime(long j) {
        if (PatchProxy.applyVoidLong(QPhoto.class, "15", this, j)) {
            return;
        }
        e.h(this.mEntity, CommonMeta.class, new l5(j));
    }

    public void setActionReportFetcher(vw.b bVar) {
        if (PatchProxy.applyVoidOneRefs(bVar, this, QPhoto.class, "623")) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new ish.x5(bVar));
    }

    public void setAdPlayletCurrentTabType(int i) {
        if (PatchProxy.applyVoidInt(QPhoto.class, "795", this, i)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new m1(i));
    }

    public void setAlreadyClickComment(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "746", this, z)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new g1(z));
    }

    public void setAlreadyConsumed(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "749", this, z)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new h1(z));
    }

    public void setAlreadyConsumedForProfileFollow(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "753", this, z)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new i1(z));
    }

    public void setAlreadyShowCommentIcon(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "727", this, z)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new j1(z));
    }

    public void setAlreadyShowCommentIconType(int i) {
        if (PatchProxy.applyVoidInt(QPhoto.class, "729", this, i)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new x1(i));
    }

    public void setAlreadyShowSpecialText(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "731", this, z)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new k1(z));
    }

    public void setAtMePhotoPrivacyStatus(int i) {
        if (PatchProxy.applyVoidInt(QPhoto.class, "337", this, i)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new i2(i));
    }

    public void setBasedInsertPhotoId(String str) {
        if (PatchProxy.applyVoidOneRefs(str, this, QPhoto.class, "845")) {
            return;
        }
        e.f(this.mEntity, PhotoMeta.class, new p7(str));
    }

    public void setBottomMaskInfo(BottomMaskInfo bottomMaskInfo) {
        if (PatchProxy.applyVoidOneRefs(bottomMaskInfo, this, QPhoto.class, "646")) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new a6(bottomMaskInfo));
    }

    public void setCacheType(int i) {
        if (PatchProxy.applyVoidInt(QPhoto.class, "97", this, i)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new t2(i));
    }

    public void setCanceledRecommend(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "75", this, z)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new n1(z));
    }

    public void setCaptionSpliceAnnotation(String str) {
        if (PatchProxy.applyVoidOneRefs(str, this, QPhoto.class, "256")) {
            return;
        }
        e.h(this.mEntity, CommonMeta.class, new r6(str));
    }

    public void setChangedUserFollowStatus(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "759", this, z)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new ish.o1(z));
    }

    public void setColor(int i) {
        if (PatchProxy.applyVoidInt(QPhoto.class, "501", this, i)) {
            return;
        }
        e.h(this.mEntity, CommonMeta.class, new v4(i));
    }

    public void setCommentPanelDynamicTabsInfo(List<DynamicTabInfo> list) {
        if (PatchProxy.applyVoidOneRefs(list, this, QPhoto.class, "709")) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new r(list));
    }

    public void setCommentPanelTabsCount(int i) {
        if (PatchProxy.applyVoidInt(QPhoto.class, "742", this, i)) {
            return;
        }
        e.c(this.mEntity, PhotoMeta.class, new e3(i));
    }

    public void setCommentPhotoInfoSucceed(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "708", this, z)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new p1(z));
    }

    public void setCommentSortTypeStr(@z0.a String str) {
        if (PatchProxy.applyVoidOneRefs(str, this, QPhoto.class, "743")) {
            return;
        }
        e.f(this.mEntity, PhotoMeta.class, new q7(str));
    }

    public void setConsumed(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "751", this, z)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new q1(z));
    }

    public void setCoverPrefetchIndependentDisk(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "474", this, z)) {
            return;
        }
        e.h(this.mEntity, CoverMeta.class, new ish.c1(z));
    }

    public void setCoverPrefetchToMemory(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "476", this, z)) {
            return;
        }
        e.h(this.mEntity, CoverMeta.class, new ish.d1(z));
    }

    public void setCoverPrefetched(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "472", this, z)) {
            return;
        }
        e.h(this.mEntity, CoverMeta.class, new ish.e1(z));
    }

    public void setCoverThumbnailUrl(String str) {
        if (PatchProxy.applyVoidOneRefs(str, this, QPhoto.class, "498")) {
            return;
        }
        e.h(this.mEntity, CoverMeta.class, new n7(str));
    }

    public void setCoverThumbnailUrls(CDNUrl[] cDNUrlArr) {
        if (PatchProxy.applyVoidOneRefs(cDNUrlArr, this, QPhoto.class, "574")) {
            return;
        }
        e.h(this.mEntity, CoverMeta.class, new g4(cDNUrlArr));
    }

    public void setCoverUrl(String str) {
        if (PatchProxy.applyVoidOneRefs(str, this, QPhoto.class, "499")) {
            return;
        }
        e.h(this.mEntity, CoverMeta.class, new o7(str));
    }

    public void setCoverUrls(CDNUrl[] cDNUrlArr) {
        if (PatchProxy.applyVoidOneRefs(cDNUrlArr, this, QPhoto.class, "575")) {
            return;
        }
        e.h(this.mEntity, CoverMeta.class, new h4(cDNUrlArr));
    }

    public void setCurrentPosition(int i) {
        if (PatchProxy.applyVoidInt(QPhoto.class, "18", this, i)) {
            return;
        }
        e.h(this.mEntity, CommonMeta.class, new g5(i));
    }

    public void setCustomerProfileRecommendTabFlag(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "884", this, z)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new ish.r1(z));
    }

    public void setDirection(int i) {
        if (PatchProxy.applyVoidInt(QPhoto.class, "468", this, i)) {
            return;
        }
        e.h(this.mEntity, CommonMeta.class, new r5(i));
    }

    public void setEnableCommentPhotoInfoRequest(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "712", this, z)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new s1(z));
    }

    public void setEnableV4Head(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "283", this, z)) {
            return;
        }
        e.a(this.mEntity, PhotoMeta.class, new t1(z));
    }

    public void setExtraSaveProgressTime(long j) {
        if (PatchProxy.applyVoidLong(QPhoto.class, "278", this, j)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new q5(j));
    }

    public void setFansMockFeedInfo(FansTopMockFeedInfo fansTopMockFeedInfo) {
        if (PatchProxy.applyVoidOneRefs(fansTopMockFeedInfo, this, QPhoto.class, "644")) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new b6(fansTopMockFeedInfo));
    }

    public void setFeatureToFollowGuideShow(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "717", this, z)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new u1(z));
    }

    public void setFeatureToTabGuideShow(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "719", this, z)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new v1(z));
    }

    public void setFeedLikedUser(User user) {
        if (PatchProxy.applyVoidOneRefs(user, this, QPhoto.class, "111")) {
            return;
        }
        e.h(this.mEntity, CommonMeta.class, new j6(user));
    }

    public void setFeedShareUserInFriend(User user) {
        if (PatchProxy.applyVoidOneRefs(user, this, QPhoto.class, "112")) {
            return;
        }
        e.h(this.mEntity, CommonMeta.class, new k6(user));
    }

    public void setFeedStatus(PostStatus postStatus) {
        if (PatchProxy.applyVoidOneRefs(postStatus, this, QPhoto.class, "621")) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new o6(postStatus));
    }

    public void setFeedStreamType(int i) {
        if (PatchProxy.applyVoidInt(QPhoto.class, "658", this, i)) {
            return;
        }
        e.h(this.mEntity, CommonMeta.class, new c6(i));
    }

    public void setFilterAbnormalPhotoReason(int i) {
        if (PatchProxy.applyVoidInt(QPhoto.class, "612", this, i)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new p3(i));
    }

    public void setFilterStatus(int i) {
        if (PatchProxy.applyVoidInt(QPhoto.class, "610", this, i)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new b4(i));
    }

    public void setFindInsertPhotoId(String str) {
        if (PatchProxy.applyVoidOneRefs(str, this, QPhoto.class, "804")) {
            return;
        }
        e.f(this.mEntity, CommonMeta.class, new ish.u6(str));
    }

    public void setFindInsertSource(String str) {
        if (PatchProxy.applyVoidOneRefs(str, this, QPhoto.class, "802")) {
            return;
        }
        e.f(this.mEntity, CommonMeta.class, new v6(str));
    }

    public void setFixedMarqueeCache(com.kuaishou.android.model.mix.a aVar) {
        if (PatchProxy.applyVoidOneRefs(aVar, this, QPhoto.class, "101")) {
            return;
        }
        e.h(this.mEntity, CommonMeta.class, new ish.f6(aVar));
    }

    public void setFromJustWatchClickRequest(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "864", this, z)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new w1(z));
    }

    public void setGeminiCacheItemType(String str) {
        if (PatchProxy.applyVoidOneRefs(str, this, QPhoto.class, "807")) {
            return;
        }
        e.f(this.mEntity, CommonMeta.class, new w6(str));
    }

    public void setGeminiPhotoReduceTime(long j) {
        if (PatchProxy.applyVoidLong(QPhoto.class, "839", this, j)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new s5(j));
    }

    public void setH265VideoUrls(CDNUrl[] cDNUrlArr) {
        if (PatchProxy.applyVoidOneRefs(cDNUrlArr, this, QPhoto.class, "579")) {
            return;
        }
        e.h(this.mEntity, VideoMeta.class, new j4(cDNUrlArr));
    }

    public void setHasClickedToDetail(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "181", this, z)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new y1(z));
    }

    public void setHasCommentSurveyShowed(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "737", this, z)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new z1(z));
    }

    public void setHasEditorAddItemShowed(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "740", this, z)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new a2(z));
    }

    public void setHasReportedFIndCacheShowForSlide(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "392", this, z)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new b2(z));
    }

    public void setHasRequestFollowPushInfo(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "185", this, z)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new c2(z));
    }

    public void setHasShow(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "167", this, z)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new d2(z));
    }

    public void setHorizontalVideoInfoProvider(d dVar) {
        if (PatchProxy.applyVoidOneRefs(dVar, this, QPhoto.class, "626")) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new y5(dVar));
    }

    public void setHotspotSlideFeedHotComments(List<HotCommentInfoItem> list) {
        if (PatchProxy.applyVoidOneRefs(list, this, QPhoto.class, "162")) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new s(list));
    }

    public void setIgnoreFriendUnreadRecommendCollection(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "17", this, z)) {
            return;
        }
        e.h(this.mEntity, CommonMeta.class, new g0(z));
    }

    public void setImageDetailGroupId(int i) {
        if (PatchProxy.applyVoidInt(QPhoto.class, "809", this, i)) {
            return;
        }
        e.c(this.mEntity, CommonMeta.class, new n6(i));
    }

    public void setInjectPhoto(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "47", this, z)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new f2(z));
    }

    public void setInjectType(int i) {
        if (PatchProxy.applyVoidInt(QPhoto.class, "48", this, i)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new m4(i));
    }

    public void setInsertMoment(String str) {
        if (PatchProxy.applyVoidOneRefs(str, this, QPhoto.class, "854")) {
            return;
        }
        e.f(this.mEntity, PhotoMeta.class, new r7(str));
    }

    public void setInsertPhotoIndex(int i) {
        if (PatchProxy.applyVoidInt(QPhoto.class, "847", this, i)) {
            return;
        }
        e.c(this.mEntity, PhotoMeta.class, new n4(i));
    }

    public void setInsertRequestCount(int i) {
        if (PatchProxy.applyVoidInt(QPhoto.class, "849", this, i)) {
            return;
        }
        e.c(this.mEntity, PhotoMeta.class, new o4(i));
    }

    public void setInsertSource(String str) {
        if (PatchProxy.applyVoidOneRefs(str, this, QPhoto.class, "843")) {
            return;
        }
        e.f(this.mEntity, PhotoMeta.class, new s7(str));
    }

    public void setInsertedByFeaturedOfflineOpt(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "52", this, z)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new g2(z));
    }

    public void setIsAutoSlide(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "816", this, z)) {
            return;
        }
        e.a(this.mEntity, CommonMeta.class, new ish.h0(z));
    }

    public void setIsBackgroundPlayPhoto(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "115", this, z)) {
            return;
        }
        e.h(this.mEntity, CommonMeta.class, new ish.i0(z));
    }

    public void setIsCoverPlaying(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "187", this, z)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new h2(z));
    }

    public void setIsFindForceInsert(String str) {
        if (PatchProxy.applyVoidOneRefs(str, this, QPhoto.class, "800")) {
            return;
        }
        e.f(this.mEntity, CommonMeta.class, new x6(str));
    }

    public void setIsFirstScreen(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "814", this, z)) {
            return;
        }
        e.a(this.mEntity, CommonMeta.class, new j0(z));
    }

    public void setIsFollowFakeCard(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "171", this, z)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new j2(z));
    }

    public void setIsFromDetailSlideContinuePlay(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "179", this, z)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new k2(z));
    }

    public void setIsFromPrePage(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "22", this, z)) {
            return;
        }
        e.h(this.mEntity, CommonMeta.class, new k0(z));
    }

    public void setIsGeminiCacheItem(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "805", this, z)) {
            return;
        }
        e.a(this.mEntity, CommonMeta.class, new l0(z));
    }

    public void setIsGeminiNoNetCacheItem(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "812", this, z)) {
            return;
        }
        e.a(this.mEntity, CommonMeta.class, new m0(z));
    }

    public void setIsHotPrefetchWhenUnSelected(String str) {
        if (PatchProxy.applyVoidOneRefs(str, this, QPhoto.class, "798")) {
            return;
        }
        e.f(this.mEntity, CommonMeta.class, new ish.z6(str));
    }

    public void setIsInsertRecommendPhoto(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "841", this, z)) {
            return;
        }
        e.a(this.mEntity, PhotoMeta.class, new l2(z));
    }

    public void setIsInsertedBackgroundPlayItem(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "24", this, z)) {
            return;
        }
        e.h(this.mEntity, CommonMeta.class, new n0(z));
    }

    public void setIsOfflineFeedCard(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "173", this, z)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new m2(z));
    }

    public void setIsPending(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "193", this, z)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new n2(z));
    }

    public void setIsReachBottomRequest(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "118", this, z)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new o2(z));
    }

    public void setIsShareClicked(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "79", this, z)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new p2(z));
    }

    public void setIsTubePayCollection(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "834", this, z)) {
            return;
        }
        e.a(this.mEntity, PhotoMeta.class, new q2(z));
    }

    public void setItemHasAttch(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "169", this, z)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new r2(z));
    }

    public void setLiveFeatureMap(@z0.a Map<String, Object> map) {
        if (PatchProxy.applyVoidOneRefs(map, this, QPhoto.class, "425")) {
            return;
        }
        e.h(this.mEntity, LiveStreamModel.class, new v(map));
    }

    public void setLiveStreamId(@z0.a String str) {
        if (PatchProxy.applyVoidOneRefs(str, this, QPhoto.class, "423")) {
            return;
        }
        e.h(this.mEntity, LiveStreamModel.class, new p6(str));
    }

    public void setLlsidType(String str) {
        if (PatchProxy.applyVoidOneRefs(str, this, QPhoto.class, "794")) {
            return;
        }
        e.h(this.mEntity, CommonMeta.class, new b7(str));
    }

    public void setLlsidTypeInner(int i) {
        if (PatchProxy.applyVoidInt(QPhoto.class, "820", this, i)) {
            return;
        }
        e.h(this.mEntity, CommonMeta.class, new y6(i));
    }

    public void setLocalVideoUrl(CDNUrl cDNUrl) {
        if (PatchProxy.applyVoidOneRefs(cDNUrl, this, QPhoto.class, "503")) {
            return;
        }
        e.h(this.mEntity, VideoMeta.class, new m6(cDNUrl));
    }

    public void setLogReportContent(String str) {
        if (PatchProxy.applyVoidOneRefs(str, this, QPhoto.class, "438")) {
            return;
        }
        e.h(this.mEntity, CommonMeta.class, new c7(str));
    }

    public void setManualHideProfileFollow(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "763", this, z)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new s2(z));
    }

    public void setManualHideRecommendFollowGuide(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "757", this, z)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new u2(z));
    }

    public void setManualHideSubscribeAuthor(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "755", this, z)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new v2(z));
    }

    public void setMarqueeListCache(List<com.kuaishou.android.model.mix.a> list) {
        if (PatchProxy.applyVoidOneRefs(list, this, QPhoto.class, "103")) {
            return;
        }
        e.h(this.mEntity, CommonMeta.class, new ish.q(list));
    }

    public void setMockFeedPostAgainText(String str) {
        if (PatchProxy.applyVoidOneRefs(str, this, QPhoto.class, "636")) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new t7(str));
    }

    public void setMockFeedPostHandleDetail(Map<String, String> map) {
        if (PatchProxy.applyVoidOneRefs(map, this, QPhoto.class, "637")) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new ish.x(map));
    }

    public void setMockFeedTarget(int i) {
        if (PatchProxy.applyVoidInt(QPhoto.class, "631", this, i)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new p4(i));
    }

    public void setMockFeedUploadSuccessText(String str) {
        if (PatchProxy.applyVoidOneRefs(str, this, QPhoto.class, "634")) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new ish.k(str));
    }

    public void setMortiseHolderFeedHeight(int i) {
        if (PatchProxy.applyVoidInt(QPhoto.class, "177", this, i)) {
            return;
        }
        e.c(this.mEntity, PhotoMeta.class, new q4(i));
    }

    public void setMortisePlaceHolderFeed(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "175", this, z)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new w2(z));
    }

    public void setMusic(Music music) {
        if (PatchProxy.applyVoidOneRefs(music, this, QPhoto.class, "286")) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new i6(music));
    }

    public void setNeedInitUnFold(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "858", this, z)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new x2(z));
    }

    public void setNeedRetryFreeTraffic(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "618", this, z)) {
            return;
        }
        e.h(this.mEntity, CommonMeta.class, new r0(z));
    }

    public void setNeedShowCommentIcon(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "733", this, z)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new y2(z));
    }

    public void setNewHyperTag(HyperTag hyperTag) {
        if (PatchProxy.applyVoidOneRefs(hyperTag, this, QPhoto.class, "114")) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new e6(hyperTag));
    }

    public void setNotifyShareBackShareId(String str) {
        if (PatchProxy.applyVoidOneRefs(str, this, QPhoto.class, "595")) {
            return;
        }
        e.f(this.mEntity, CommonMeta.class, new d7(str));
    }

    public void setNumberOfComments(int i) {
        if (PatchProxy.applyVoidInt(QPhoto.class, "335", this, i)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new r4(i));
    }

    public void setNumberOfLike(int i) {
        if (PatchProxy.applyVoidInt(QPhoto.class, "334", this, i)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new s4(i));
    }

    public void setNumberOfShares(int i) {
        if (PatchProxy.applyVoidInt(QPhoto.class, "336", this, i)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new t4(i));
    }

    public void setOverrideCoverThumbnailUrls(CDNUrl[] cDNUrlArr) {
        if (PatchProxy.applyVoidOneRefs(cDNUrlArr, this, QPhoto.class, "577")) {
            return;
        }
        e.h(this.mEntity, CoverMeta.class, new i4(cDNUrlArr));
    }

    public void setPauseStatus(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "280", this, z)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new z2(z));
    }

    public void setPhotoInWatchLater(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "851", this, z)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new ish.a3(z));
    }

    public void setPhotoStreamPositionType(int i) {
        if (PatchProxy.applyVoidInt(QPhoto.class, "870", this, i)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new u4(i));
    }

    public void setPhotoStreamSourcePageName(@z0.a String str) {
        if (PatchProxy.applyVoidOneRefs(str, this, QPhoto.class, "872")) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new ish.l(str));
    }

    public void setPlayFailed(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "157", this, z)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new b3(z));
    }

    public void setPlcEntryStyleInfo(PlcEntryStyleInfo plcEntryStyleInfo) {
        if (PatchProxy.applyVoidOneRefs(plcEntryStyleInfo, this, QPhoto.class, "648")) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new g6(plcEntryStyleInfo));
    }

    public void setPositionInPage(int i) {
        if (PatchProxy.applyVoidInt(QPhoto.class, "191", this, i)) {
            return;
        }
        e.h(this.mEntity, CommonMeta.class, new u7(i));
    }

    public void setPostWorkInfoId(int i) {
        if (PatchProxy.applyVoidInt(QPhoto.class, "640", this, i)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new w4(i));
    }

    public void setPosterLikeEffect(@z0.a PosterLikeEffect posterLikeEffect) {
        if (PatchProxy.applyVoidOneRefs(posterLikeEffect, this, QPhoto.class, "82")) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new h6(posterLikeEffect));
    }

    public void setPredictDisfluency(int i) {
        if (PatchProxy.applyVoidInt(QPhoto.class, "122", this, i)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new x4(i));
    }

    public void setPrefetchCount(int i) {
        if (PatchProxy.applyVoidInt(QPhoto.class, "130", this, i)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new y4(i));
    }

    public void setPrefetchDownloadSizeDecideType(int i) {
        if (PatchProxy.applyVoidInt(QPhoto.class, "9", this, i)) {
            return;
        }
        e.h(this.mEntity, VideoMeta.class, new k5(i));
    }

    public void setPrefetchDownloadTime(long j) {
        if (PatchProxy.applyVoidLong(QPhoto.class, "7", this, j)) {
            return;
        }
        e.h(this.mEntity, VideoMeta.class, new w5(j));
    }

    public void setPrefetchFailReason(String str) {
        if (PatchProxy.applyVoidOneRefs(str, this, QPhoto.class, "136")) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new ish.m(str));
    }

    public void setPrefetchNetScore(int i) {
        if (PatchProxy.applyVoidInt(QPhoto.class, "126", this, i)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new z4(i));
    }

    public void setPrefetchNetSpeed(int i) {
        if (PatchProxy.applyVoidInt(QPhoto.class, "128", this, i)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new a5(i));
    }

    public void setPrefetchPoolType(int i) {
        if (PatchProxy.applyVoidInt(QPhoto.class, PhotoAdvertisement.ACTION_BAR_DISPLAY_TYPE_THANOS_SIMPLE_BAR, this, i)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new b5(i));
    }

    public void setPrefetchReason(String str) {
        if (PatchProxy.applyVoidOneRefs(str, this, QPhoto.class, "155")) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new ish.n(str));
    }

    public void setPrefetchStrategy(int i) {
        if (PatchProxy.applyVoidInt(QPhoto.class, "132", this, i)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new c5(i));
    }

    public void setPrefetchSuccess(int i) {
        if (PatchProxy.applyVoidInt(QPhoto.class, "134", this, i)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new d5(i));
    }

    public void setPreloadInsertId(long j) {
        if (PatchProxy.applyVoidLong(QPhoto.class, "148", this, j)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new t5(j));
    }

    public void setPreloadPlayer(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, PhotoAdvertisement.COMMENT_ACTIONBAR_STYLE_13, this, z)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new d3(z));
    }

    public void setProductsNeedBoostFansTop(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "620", this, z)) {
            return;
        }
        e.h(this.mEntity, CommonMeta.class, new u0(z));
    }

    public void setProfilePhotoFixPosition(int i) {
        if (PatchProxy.applyVoidInt(QPhoto.class, "866", this, i)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new e5(i));
    }

    public void setProfileViewCount(int i) {
        if (PatchProxy.applyVoidInt(QPhoto.class, "338", this, i)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new f5(i));
    }

    public void setProfileViewEntrance(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "339", this, z)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new f3(z));
    }

    public void setQuickCommentShownByDelay(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "715", this, z)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new g3(z));
    }

    public void setRealActionSubBizTag(String str) {
        if (PatchProxy.applyVoidOneRefs(str, this, QPhoto.class, "659")) {
            return;
        }
        e.h(this.mEntity, CommonMeta.class, new e7(str));
    }

    public void setRecentViewers(List<User> list) {
        if (PatchProxy.applyVoidOneRefs(list, this, QPhoto.class, "767")) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new ish.t(list));
    }

    public void setRecoReasonSweepAnimShown(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "868", this, z)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new h3(z));
    }

    public void setRecoTag(String str) {
        if (PatchProxy.applyVoidOneRefs(str, this, QPhoto.class, "154")) {
            return;
        }
        e.h(this.mEntity, CommonMeta.class, new f7(str));
    }

    public void setRecommendFromSource(int i) {
        if (PatchProxy.applyVoidInt(QPhoto.class, "77", this, i)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new h5(i));
    }

    public void setRedPointParams(Map<String, String> map) {
        if (PatchProxy.applyVoidOneRefs(map, this, QPhoto.class, "705")) {
            return;
        }
        e.h(this.mEntity, CommonMeta.class, new ish.w(map));
    }

    public void setReportedAutoPlay(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "189", this, z)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new i3(z));
    }

    public void setSdVideoUrl(CDNUrl[] cDNUrlArr) {
        if (PatchProxy.applyVoidOneRefs(cDNUrlArr, this, QPhoto.class, "502")) {
            return;
        }
        e.h(this.mEntity, VideoMeta.class, new k4(cDNUrlArr));
    }

    public void setSelectedHotCommentId(long j) {
        if (PatchProxy.applyVoidLong(QPhoto.class, "165", this, j)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new u5(j));
    }

    public void setServerExpTag(String str) {
        if (PatchProxy.applyVoidOneRefs(str, this, QPhoto.class, "379")) {
            return;
        }
        e.h(this.mEntity, CommonMeta.class, new i7(str));
    }

    public void setShareScene(String str) {
        if (PatchProxy.applyVoidOneRefs(str, this, QPhoto.class, "374")) {
            return;
        }
        e.h(this.mEntity, CommonMeta.class, new k7(str));
    }

    public void setShieldInfo(x0 x0Var) {
        if (PatchProxy.applyVoidOneRefs(x0Var, this, QPhoto.class, "607")) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new d6(x0Var));
    }

    public void setShouldNotHighLightCommentTip(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "735", this, z)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new j3(z));
    }

    public void setShouldShowOfflineTitle(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "183", this, z)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new k3(z));
    }

    public void setShowFlowFeedback(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "642", this, z)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new l3(z));
    }

    public void setShowedCoinReward(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "704", this, z)) {
            return;
        }
        e.h(this.mEntity, CommonMeta.class, new y0(z));
    }

    public void setShowedSurvey(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "64", this, z)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new m3(z));
    }

    public void setShowingCityCelebrityGuide(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "55", this, z)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new n3(z));
    }

    public void setShowingFriendCommentOrLikeLabel(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "862", this, z)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new o3(z));
    }

    public void setShowingRecentPublishTag(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "860", this, z)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new ish.r3(z));
    }

    public void setShownCircleRecommendTag(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "69", this, z)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new s3(z));
    }

    public void setShownFollowRecommendTag(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "71", this, z)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new t3(z));
    }

    public void setShownInformationShare(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "761", this, z)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new u3(z));
    }

    public void setShownLongpressLikeGuide(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "73", this, z)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new v3(z));
    }

    public void setShownNpsSurvey(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "62", this, z)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new w3(z));
    }

    public void setShownRecommendGuideTag(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "67", this, z)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new x3(z));
    }

    public void setShownRecommendMsgGuide(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "65", this, z)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new y3(z));
    }

    public void setShownRecommendPanelGuide(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "60", this, z)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new z3(z));
    }

    public void setShownRecommendTagType(int i) {
        if (PatchProxy.applyVoidInt(QPhoto.class, "50", this, i)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new i5(i));
    }

    public void setShownThxRecommendGuide(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "58", this, z)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new a4(z));
    }

    public void setSource(int i) {
        if (PatchProxy.applyVoidInt(QPhoto.class, "194", this, i)) {
            return;
        }
        e.h(this.mEntity, CommonMeta.class, new u(i));
    }

    public void setStartStuckId(long j) {
        if (PatchProxy.applyVoidLong(QPhoto.class, "146", this, j)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new v5(j));
    }

    public void setTagTop(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "285", this, z)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new c4(z));
    }

    public void setTopFeedIndex(int i) {
        if (PatchProxy.applyVoidInt(QPhoto.class, "650", this, i)) {
            return;
        }
        e.h(this.mEntity, CommonMeta.class, new f0(i));
    }

    public void setUsePrefetchPid(String str) {
        if (PatchProxy.applyVoidOneRefs(str, this, QPhoto.class, "124")) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new ish.o(str));
    }

    public void setVerticalShown(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "573", this, z)) {
            return;
        }
        e.h(this.mEntity, CommonMeta.class, new ish.a1(z));
    }

    public void setVerticalVideoInfoProvider(d dVar) {
        if (PatchProxy.applyVoidOneRefs(dVar, this, QPhoto.class, "625")) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new z5(dVar));
    }

    public void setVideoUrl(String str) {
        if (PatchProxy.applyVoidOneRefs(str, this, QPhoto.class, "500")) {
            return;
        }
        e.h(this.mEntity, VideoMeta.class, new p(str));
    }

    public void setVideoUrls(CDNUrl[] cDNUrlArr) {
        if (PatchProxy.applyVoidOneRefs(cDNUrlArr, this, QPhoto.class, "578")) {
            return;
        }
        e.h(this.mEntity, VideoMeta.class, new l4(cDNUrlArr));
    }

    public void setWatchLaterFinished(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "853", this, z)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new d4(z));
    }

    public void setsProfileFollowShowStatus(boolean z) {
        if (PatchProxy.applyVoidBoolean(QPhoto.class, "282", this, z)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new e4(z));
    }

    public void updatePlayCnt(int i) {
        if (PatchProxy.applyVoidInt(QPhoto.class, "629", this, i)) {
            return;
        }
        e.h(this.mEntity, PhotoMeta.class, new j5(i));
    }

    public void updateMediaInfoWithNewQPhoto(QPhoto qPhoto) {
        if (PatchProxy.applyVoidOneRefs(qPhoto, this, QPhoto.class, "873") || qPhoto == null) {
            return;
        }
        VideoMeta videoMeta = (VideoMeta) getEntity().b(VideoMeta.class);
        VideoMeta videoMeta2 = (VideoMeta) qPhoto.getEntity().b(VideoMeta.class);
        if (videoMeta != null && videoMeta2 != null) {
            videoMeta.updateVideoMetaWhenRrefreshFeed(videoMeta2);
        }
        CoverMeta coverMeta = (CoverMeta) getEntity().b(CoverMeta.class);
        CoverMeta coverMeta2 = (CoverMeta) qPhoto.getEntity().b(CoverMeta.class);
        if (coverMeta != null && coverMeta2 != null) {
            coverMeta.updateCoverMetaWhenRrefreshFeed(coverMeta2);
        }
        CommonMeta commonMeta = (CommonMeta) getEntity().b(CommonMeta.class);
        CommonMeta commonMeta2 = (CommonMeta) qPhoto.getEntity().b(CommonMeta.class);
        if (commonMeta != null && commonMeta2 != null) {
            commonMeta.updateCommonMetaWhenRefreshFeed(commonMeta2);
        }
        if (getMusic() != null && qPhoto.getMusic() != null) {
            getMusic().sync(qPhoto.getMusic());
        }
        if (isPayCourse() && qPhoto.isPayCourse()) {
            ((VideoFeed) this.mEntity).mPayVideoModel = (PayVideoMeta) qPhoto.getEntity().b(PayVideoMeta.class);
        }
        if (x8a.a.c()) {
            onUpdateMediaInfo(this.mEntity);
        }
    }

    @Override // dx.o
    public void updateWithServer(QPhoto qPhoto) {
        if (PatchProxy.applyVoidOneRefs(qPhoto, this, QPhoto.class, "675")) {
            return;
        }
        sync(qPhoto);
        BaseFeed entity = qPhoto.getEntity();
        if (this.mEntity.getClass() != entity.getClass()) {
            return;
        }
        HashMap hashMap = new HashMap();
        for (Object obj : fze.e.a(entity)) {
            if (obj instanceof o) {
                hashMap.put(obj.getClass(), (o) obj);
            }
        }
        for (Object obj2 : fze.e.a(this.mEntity)) {
            if (obj2 instanceof o) {
                Object obj3 = hashMap.get(obj2.getClass());
                if (obj3 instanceof o) {
                    ((o) obj2).updateWithServer(obj3);
                }
            }
        }
    }

    public QPhoto setShowed(int i, boolean z) {
        Object applyIntBoolean = PatchProxy.applyIntBoolean(QPhoto.class, "445", this, i, z);
        if (applyIntBoolean != PatchProxyResult.class) {
            return (QPhoto) applyIntBoolean;
        }
        e.h(this.mEntity, CommonMeta.class, new f4(z, i));
        return this;
    }

    public static /* synthetic */ Long lambda$addPlayerPCDNDownloadBytes$105(long j, PhotoMeta photoMeta) {
        long j3 = photoMeta.mPlayerPCDNDownloadBytes + j;
        photoMeta.mPlayerPCDNDownloadBytes = j3;
        return Long.valueOf(j3);
    }

    public static /* synthetic */ Long lambda$addPlayerPCDNDownloadCostMs$106(long j, PhotoMeta photoMeta) {
        long j3 = photoMeta.mPlayerPCDNDownloadCostMs + j;
        photoMeta.mPlayerPCDNDownloadCostMs = j3;
        return Long.valueOf(j3);
    }

    public static /* synthetic */ Long lambda$addPreloadPCDNDownloadBytes$103(long j, PhotoMeta photoMeta) {
        long j3 = photoMeta.mPreloadPCDNDownloadBytes + j;
        photoMeta.mPreloadPCDNDownloadBytes = j3;
        return Long.valueOf(j3);
    }

    public static /* synthetic */ Long lambda$addPreloadPCDNDownloadCostMs$104(long j, PhotoMeta photoMeta) {
        long j3 = photoMeta.mPreloadPCDNDownloadCostMs + j;
        photoMeta.mPreloadPCDNDownloadCostMs = j3;
        return Long.valueOf(j3);
    }

    public static /* synthetic */ Boolean lambda$isShowed$327(int i, CommonMeta commonMeta) {
        boolean z;
        if ((i & commonMeta.mShowFlag) != 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ String lambda$setSource$151(int i, CommonMeta commonMeta) {
        String str = "p" + i;
        commonMeta.mSource = str;
        return str;
    }

    @Override // wnb.f
    public void addPhotoElementManageCache(@z0.a String str, boolean z) {
        if (PatchProxy.applyVoidObjectBoolean(QPhoto.class, "236", this, str, z)) {
            return;
        }
        this.mPhotoElementMangeList.put(str, Boolean.valueOf(z));
    }

    @Override // com.smile.gifmaker.mvps.utils.DefaultSyncable, qye.b
    public void startSyncWithFragment(Observable observable, yen.g gVar) {
        if (PatchProxy.applyVoidTwoRefs(observable, gVar, this, QPhoto.class, "677")) {
            return;
        }
        this.mEntity.startSyncWithFragment(observable, gVar);
    }

    public static /* synthetic */ Long lambda$setAcceptTime$10(long j, CommonMeta commonMeta) {
        commonMeta.mAcceptTime = j;
        return Long.valueOf(j);
    }

    public static /* synthetic */ vw.b lambda$setActionReportFetcher$425(vw.b bVar, PhotoMeta photoMeta) {
        photoMeta.mPhotoActionReportFetcher = bVar;
        return bVar;
    }

    public static /* synthetic */ Integer lambda$setAdPlayletCurrentTabType$563(int i, PhotoMeta photoMeta) {
        photoMeta.mAdPlayletCurrentTab = i;
        return Integer.valueOf(i);
    }

    public static /* synthetic */ Boolean lambda$setAiChatGuideShowed$340(boolean z, CommonMeta commonMeta) {
        commonMeta.mAiChatGuideShowed = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$setAlreadyClickComment$525(boolean z, PhotoMeta photoMeta) {
        photoMeta.mIsAlreadyClickComment = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$setAlreadyConsumed$527(boolean z, PhotoMeta photoMeta) {
        photoMeta.mAlreadyConsumed = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$setAlreadyConsumedForProfileFollow$531(boolean z, PhotoMeta photoMeta) {
        photoMeta.mAlreadyConsumedForProfileFollow = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$setAlreadyShowCommentIcon$506(boolean z, PhotoMeta photoMeta) {
        photoMeta.mAlreadyShowCommentIcon = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Integer lambda$setAlreadyShowCommentIconType$508(int i, PhotoMeta photoMeta) {
        photoMeta.mAlreadyShowCommentIconType = i;
        return Integer.valueOf(i);
    }

    public static /* synthetic */ Boolean lambda$setAlreadyShowSpecialText$510(boolean z, PhotoMeta photoMeta) {
        photoMeta.mAlreadyShowSpecialText = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$setAuthorSubscribed$556(boolean z, PhotoMeta photoMeta) {
        photoMeta.mSubscribeNotification = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ String lambda$setBasedInsertPhotoId$604(String str, PhotoMeta photoMeta) {
        photoMeta.mBasedInsertPhotoId = str;
        return str;
    }

    public static /* synthetic */ BottomMaskInfo lambda$setBottomMaskInfo$448(BottomMaskInfo bottomMaskInfo, PhotoMeta photoMeta) {
        photoMeta.mBottomMaskInfo = bottomMaskInfo;
        return bottomMaskInfo;
    }

    public static /* synthetic */ Integer lambda$setCacheType$74(int i, PhotoMeta photoMeta) {
        photoMeta.mCacheType = i;
        return Integer.valueOf(i);
    }

    public static /* synthetic */ Boolean lambda$setCanceledRecommend$65(boolean z, PhotoMeta photoMeta) {
        photoMeta.mIsCanceledRecommend = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ String lambda$setCaption$171(String str, CommonMeta commonMeta) {
        commonMeta.mCaption = str;
        return str;
    }

    public static /* synthetic */ String lambda$setCaptionSpliceAnnotation$165(String str, CommonMeta commonMeta) {
        commonMeta.mCaptionSpliceAnnotation = str;
        return str;
    }

    public static /* synthetic */ String lambda$setCaptionTitle$176(String str, CommonMeta commonMeta) {
        commonMeta.mCaptionTitle = str;
        return str;
    }

    public static /* synthetic */ Boolean lambda$setChangedUserFollowStatus$537(boolean z, PhotoMeta photoMeta) {
        photoMeta.mChangedUserFollowStatus = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$setCloseLive$343(boolean z, CommonMeta commonMeta) {
        commonMeta.mIsCloseLive = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Integer lambda$setColor$375(int i, CommonMeta commonMeta) {
        commonMeta.mColor = i;
        return Integer.valueOf(i);
    }

    public static /* synthetic */ List lambda$setCommentPanelDynamicTabsInfo$490(List list, PhotoMeta photoMeta) {
        photoMeta.mCommentDynamicTabsInfo = list;
        return list;
    }

    public static /* synthetic */ Integer lambda$setCommentPanelTabsCount$521(int i, PhotoMeta photoMeta) {
        photoMeta.mCommentPanelTabsCount = i;
        return Integer.valueOf(i);
    }

    public static /* synthetic */ Boolean lambda$setCommentPhotoInfoSucceed$489(boolean z, PhotoMeta photoMeta) {
        photoMeta.mCommentPhotoInfoSucceed = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ String lambda$setCommentSortTypeStr$522(String str, PhotoMeta photoMeta) {
        photoMeta.mCommentSortTypeStr = str;
        return str;
    }

    public static /* synthetic */ Boolean lambda$setConsumed$529(boolean z, PhotoMeta photoMeta) {
        photoMeta.mConsumed = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$setCoverPrefetchIndependentDisk$355(boolean z, CoverMeta coverMeta) {
        coverMeta.mIsCoverPrefetchIndependentDisk = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$setCoverPrefetchToMemory$357(boolean z, CoverMeta coverMeta) {
        coverMeta.mIsCoverPrefetchToMemory = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$setCoverPrefetched$353(boolean z, CoverMeta coverMeta) {
        coverMeta.mCoverPrefetched = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ String lambda$setCoverThumbnailUrl$372(String str, CoverMeta coverMeta) {
        coverMeta.mCoverThumbnailUrl = str;
        return str;
    }

    public static /* synthetic */ CDNUrl[] lambda$setCoverThumbnailUrls$394(CDNUrl[] cDNUrlArr, CoverMeta coverMeta) {
        coverMeta.mCoverThumbnailUrls = cDNUrlArr;
        return cDNUrlArr;
    }

    public static /* synthetic */ String lambda$setCoverUrl$373(String str, CoverMeta coverMeta) {
        coverMeta.mCoverUrl = str;
        return str;
    }

    public static /* synthetic */ CDNUrl[] lambda$setCoverUrls$395(CDNUrl[] cDNUrlArr, CoverMeta coverMeta) {
        coverMeta.mCoverUrls = cDNUrlArr;
        return cDNUrlArr;
    }

    public static /* synthetic */ Boolean lambda$setCreatedSearchCard$332(boolean z, CommonMeta commonMeta) {
        commonMeta.mCreatedSearchCard = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Integer lambda$setCurrentPosition$13(int i, CommonMeta commonMeta) {
        commonMeta.mCurrentPosition = i;
        return Integer.valueOf(i);
    }

    public static /* synthetic */ Boolean lambda$setCustomerProfileRecommendTabFlag$638(boolean z, PhotoMeta photoMeta) {
        photoMeta.mIsCustomerProfileRecommendTab = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Integer lambda$setDirection$349(int i, CommonMeta commonMeta) {
        commonMeta.mDirection = i;
        return Integer.valueOf(i);
    }

    public static /* synthetic */ Boolean lambda$setEnableCommentPhotoInfoRequest$493(boolean z, PhotoMeta photoMeta) {
        photoMeta.mEnableCommentPhotoInfoRequest = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$setEnableV4Head$188(boolean z, PhotoMeta photoMeta) {
        photoMeta.mEnableV4Head = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ String lambda$setExpTag$270(String str, CommonMeta commonMeta) {
        commonMeta.mExpTag = str;
        return str;
    }

    public static /* synthetic */ Long lambda$setExtraSaveProgressTime$183(long j, PhotoMeta photoMeta) {
        photoMeta.mExtraSaveProgressTime = j;
        return Long.valueOf(j);
    }

    public static /* synthetic */ FansTopMockFeedInfo lambda$setFansMockFeedInfo$446(FansTopMockFeedInfo fansTopMockFeedInfo, PhotoMeta photoMeta) {
        photoMeta.mFansBtnInfo = fansTopMockFeedInfo;
        return fansTopMockFeedInfo;
    }

    public static /* synthetic */ Boolean lambda$setFeatureToFollowGuideShow$498(boolean z, PhotoMeta photoMeta) {
        photoMeta.mFeatureToFollowGuideShow = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$setFeatureToTabGuideShow$500(boolean z, PhotoMeta photoMeta) {
        photoMeta.mHasShownFeatureToTabGuide = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ User lambda$setFeedLikedUser$87(User user, CommonMeta commonMeta) {
        commonMeta.mFeedShareUser = user;
        return user;
    }

    public static /* synthetic */ User lambda$setFeedShareUserInFriend$88(User user, CommonMeta commonMeta) {
        commonMeta.mFeedShareUserInFriend = user;
        return user;
    }

    public static /* synthetic */ PostStatus lambda$setFeedStatus$423(PostStatus postStatus, PhotoMeta photoMeta) {
        photoMeta.mPostWorkStatus = postStatus;
        return postStatus;
    }

    public static /* synthetic */ Integer lambda$setFeedStreamType$460(int i, CommonMeta commonMeta) {
        commonMeta.mFeedStreamType = i;
        return Integer.valueOf(i);
    }

    public static /* synthetic */ Integer lambda$setFilterAbnormalPhotoReason$414(int i, PhotoMeta photoMeta) {
        photoMeta.mFilterAbnormalPhotoReason = i;
        return Integer.valueOf(i);
    }

    public static /* synthetic */ Integer lambda$setFilterStatus$412(int i, PhotoMeta photoMeta) {
        photoMeta.mFilterStatus = i;
        return Integer.valueOf(i);
    }

    public static /* synthetic */ String lambda$setFindInsertPhotoId$572(String str, CommonMeta commonMeta) {
        commonMeta.mFindInsertPhotoId = str;
        return str;
    }

    public static /* synthetic */ String lambda$setFindInsertSource$570(String str, CommonMeta commonMeta) {
        commonMeta.mFindInsertSource = str;
        return str;
    }

    public static /* synthetic */ Float lambda$setFirstScreenShowRatio$586(float f, CommonMeta commonMeta) {
        commonMeta.mFirstScreenShowRatio = f;
        return Float.valueOf(f);
    }

    public static /* synthetic */ com.kuaishou.android.model.mix.a lambda$setFixedMarqueeCache$77(com.kuaishou.android.model.mix.a aVar, CommonMeta commonMeta) {
        commonMeta.mFixedarqueeItem = aVar;
        return aVar;
    }

    public static /* synthetic */ Boolean lambda$setFootballLottiePlayed$342(boolean z, CommonMeta commonMeta) {
        commonMeta.mFootballLottiePlayed = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$setFreeTraffic$154(boolean z, QLivePlayConfig qLivePlayConfig) {
        qLivePlayConfig.mExpectFreeTraffic = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$setFreeTraffic$155(boolean z, CommonMeta commonMeta) {
        commonMeta.mExpectFreeTraffic = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$setFromJustWatchClickRequest$621(boolean z, PhotoMeta photoMeta) {
        photoMeta.mFromJustWatchClickRequest = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ String lambda$setGeminiCacheItemType$575(String str, CommonMeta commonMeta) {
        commonMeta.mGeminiCacheItemType = str;
        return str;
    }

    public static /* synthetic */ Long lambda$setGeminiPhotoReduceTime$598(long j, PhotoMeta photoMeta) {
        photoMeta.mGeminiPhotoReduceTime = j;
        return Long.valueOf(j);
    }

    public static /* synthetic */ CDNUrl[] lambda$setH265VideoUrls$399(CDNUrl[] cDNUrlArr, VideoMeta videoMeta) {
        videoMeta.mH265Urls = cDNUrlArr;
        return cDNUrlArr;
    }

    public static /* synthetic */ Boolean lambda$setHasClickedToDetail$138(boolean z, PhotoMeta photoMeta) {
        photoMeta.mHasClickedToDetail = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$setHasCommentSurveyShowed$516(boolean z, PhotoMeta photoMeta) {
        photoMeta.mHasCommentSurveyShowed = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$setHasEditorAddItemShowed$519(boolean z, PhotoMeta photoMeta) {
        photoMeta.mHasEditorAddItemShowed = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$setHasReportedFIndCacheShowForSlide$280(boolean z, PhotoMeta photoMeta) {
        photoMeta.mHasReportedFIndCacheShowForSlide = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$setHasRequestFollowPushInfo$142(boolean z, PhotoMeta photoMeta) {
        photoMeta.mHasRequestFollowPushInfo = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$setHasShow$124(boolean z, PhotoMeta photoMeta) {
        photoMeta.mHasShown = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$setHasShownNegativeSnackBar$595(boolean z, PhotoMeta photoMeta) {
        photoMeta.mHasShownNegativeSnackBar = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ d lambda$setHorizontalVideoInfoProvider$428(d dVar, PhotoMeta photoMeta) {
        photoMeta.mHorizontalVideoInfoProvider = dVar;
        return dVar;
    }

    public static /* synthetic */ List lambda$setHotspotSlideFeedHotComments$119(List list, PhotoMeta photoMeta) {
        photoMeta.mHotspotSlideFeedHotComments = list;
        return list;
    }

    public static /* synthetic */ Boolean lambda$setIgnoreFriendUnreadRecommendCollection$12(boolean z, CommonMeta commonMeta) {
        commonMeta.mIgnoreFriendUnreadRecommendCollection = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Integer lambda$setImageDetailGroupId$577(int i, CommonMeta commonMeta) {
        commonMeta.mImageDetailGroupId = i;
        return Integer.valueOf(i);
    }

    public static /* synthetic */ Boolean lambda$setInjectPhoto$37(boolean z, PhotoMeta photoMeta) {
        photoMeta.mIsInjectPhoto = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Integer lambda$setInjectType$38(int i, PhotoMeta photoMeta) {
        photoMeta.mInjectType = i;
        return Integer.valueOf(i);
    }

    public static /* synthetic */ String lambda$setInsertMoment$611(String str, PhotoMeta photoMeta) {
        photoMeta.mInsertMoment = str;
        return str;
    }

    public static /* synthetic */ Integer lambda$setInsertPhotoIndex$606(int i, PhotoMeta photoMeta) {
        Integer valueOf = Integer.valueOf(i);
        photoMeta.mInsertPhotoIndex = valueOf;
        return valueOf;
    }

    public static /* synthetic */ Integer lambda$setInsertRequestCount$608(int i, PhotoMeta photoMeta) {
        Integer valueOf = Integer.valueOf(i);
        photoMeta.mInsertRequestCount = valueOf;
        return valueOf;
    }

    public static /* synthetic */ String lambda$setInsertSource$602(String str, PhotoMeta photoMeta) {
        photoMeta.mInsertSource = str;
        return str;
    }

    public static /* synthetic */ Boolean lambda$setInsertedByFeaturedOfflineOpt$42(boolean z, PhotoMeta photoMeta) {
        photoMeta.mIsInsertedByFeaturedOfflineOpt = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$setIsAutoSlide$584(boolean z, CommonMeta commonMeta) {
        commonMeta.mIsAutoSlide = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$setIsBackgroundPlayPhoto$91(boolean z, CommonMeta commonMeta) {
        commonMeta.mIsBackgroundPlayPhoto = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$setIsCoverPlaying$144(boolean z, PhotoMeta photoMeta) {
        photoMeta.mIsCoverPlaying = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ String lambda$setIsFindForceInsert$568(String str, CommonMeta commonMeta) {
        commonMeta.mIsFindForceInsert = str;
        return str;
    }

    public static /* synthetic */ Boolean lambda$setIsFirstScreen$582(boolean z, CommonMeta commonMeta) {
        commonMeta.mIsFirstScreen = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$setIsFollowFakeCard$128(boolean z, PhotoMeta photoMeta) {
        photoMeta.mIsFollowFakeCard = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$setIsFromDetailSlideContinuePlay$136(boolean z, PhotoMeta photoMeta) {
        photoMeta.mIsFromDetailSlideContinuePlay = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$setIsFromPrePage$17(boolean z, CommonMeta commonMeta) {
        commonMeta.mIsFromPrePage = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$setIsGeminiCacheItem$573(boolean z, CommonMeta commonMeta) {
        commonMeta.mIsGeminiCacheItem = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$setIsGeminiNoNetCacheItem$580(boolean z, CommonMeta commonMeta) {
        commonMeta.mIsGeminiNoNetCacheItem = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ String lambda$setIsHotPrefetchWhenUnSelected$566(String str, CommonMeta commonMeta) {
        commonMeta.mIsHotPrefetchWhenUnSelected = str;
        return str;
    }

    public static /* synthetic */ Boolean lambda$setIsInsertRecommendPhoto$600(boolean z, PhotoMeta photoMeta) {
        photoMeta.mIsInsertRecommendPhoto = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$setIsInsertedBackgroundPlayItem$19(boolean z, CommonMeta commonMeta) {
        commonMeta.mInsertBackgroundPlayItem = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$setIsOfflineFeedCard$130(boolean z, PhotoMeta photoMeta) {
        photoMeta.mIsOfflineFeedCard = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$setIsReachBottomRequest$93(boolean z, PhotoMeta photoMeta) {
        photoMeta.mIsReachBottomRequest = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$setIsShareClicked$69(boolean z, PhotoMeta photoMeta) {
        photoMeta.mIsShareClicked = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$setIsTubePayCollection$593(boolean z, PhotoMeta photoMeta) {
        photoMeta.mIsTubePayCollection = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$setItemHasAttch$126(boolean z, PhotoMeta photoMeta) {
        photoMeta.mHasAttatch = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ String lambda$setListLoadSequenceID$320(String str, CommonMeta commonMeta) {
        commonMeta.mListLoadSequenceID = str;
        return str;
    }

    public static /* synthetic */ Map lambda$setLiveFeatureMap$309(Map map, LiveStreamModel liveStreamModel) {
        liveStreamModel.mFeatureMap = map;
        return map;
    }

    public static /* synthetic */ String lambda$setLiveStreamId$307(String str, LiveStreamModel liveStreamModel) {
        liveStreamModel.mLiveStreamId = str;
        return str;
    }

    public static /* synthetic */ String lambda$setLlsidType$562(String str, CommonMeta commonMeta) {
        commonMeta.mLlsidType = str;
        return str;
    }

    public static /* synthetic */ Integer lambda$setLlsidTypeInner$588(int i, CommonMeta commonMeta) {
        commonMeta.mLlsidTypeInner = i;
        return Integer.valueOf(i);
    }

    public static /* synthetic */ Boolean lambda$setLogEndCoveredRegion$471(boolean z, CommonMeta commonMeta) {
        commonMeta.mLogEndCoveredRegion = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ String lambda$setLogReportContent$321(String str, CommonMeta commonMeta) {
        commonMeta.mLogReportContext = str;
        return str;
    }

    public static /* synthetic */ Boolean lambda$setLogStartCoveredRegion$469(boolean z, CommonMeta commonMeta) {
        commonMeta.mLogStartCoveredRegion = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$setManualHideProfileFollow$541(boolean z, PhotoMeta photoMeta) {
        photoMeta.mManualHideProfileFollow = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$setManualHideRecommendFollowGuide$535(boolean z, PhotoMeta photoMeta) {
        photoMeta.mManualHideRecommendFollowGuide = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$setManualHideSubscribeAuthor$533(boolean z, PhotoMeta photoMeta) {
        photoMeta.mManualHideSubscribeAuthor = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ List lambda$setMarqueeListCache$79(List list, CommonMeta commonMeta) {
        commonMeta.mMarqueeItems = list;
        return list;
    }

    public static /* synthetic */ String lambda$setMockFeedPostAgainText$438(String str, PhotoMeta photoMeta) {
        photoMeta.mMockFeedPostAgainText = str;
        return str;
    }

    public static /* synthetic */ Map lambda$setMockFeedPostHandleDetail$439(Map map, PhotoMeta photoMeta) {
        photoMeta.mMockPostHandleDetail = map;
        return map;
    }

    public static /* synthetic */ Integer lambda$setMockFeedTarget$433(int i, PhotoMeta photoMeta) {
        photoMeta.mMockFeedTarget = i;
        return Integer.valueOf(i);
    }

    public static /* synthetic */ String lambda$setMockFeedUploadSuccessText$436(String str, PhotoMeta photoMeta) {
        photoMeta.mMockFeedUploadSuccessText = str;
        return str;
    }

    public static /* synthetic */ Integer lambda$setMortiseHolderFeedHeight$134(int i, PhotoMeta photoMeta) {
        photoMeta.mPlaceHolderFeedHeight = i;
        return Integer.valueOf(i);
    }

    public static /* synthetic */ Boolean lambda$setMortisePlaceHolderFeed$132(boolean z, PhotoMeta photoMeta) {
        photoMeta.mIsMortisePlaceHolderFeed = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Music lambda$setMusic$191(Music music, PhotoMeta photoMeta) {
        photoMeta.mMusic = music;
        return music;
    }

    public static /* synthetic */ Boolean lambda$setNeedInitUnFold$615(boolean z, PhotoMeta photoMeta) {
        photoMeta.mNeedInitUnFold = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$setNeedRetryFreeTraffic$420(boolean z, CommonMeta commonMeta) {
        commonMeta.mNeedRetryFreeTraffic = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$setNeedShowCommentIcon$512(boolean z, PhotoMeta photoMeta) {
        photoMeta.mNeedShowCommentIcon = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ HyperTag lambda$setNewHyperTag$90(HyperTag hyperTag, PhotoMeta photoMeta) {
        photoMeta.mHyperTag = hyperTag;
        return hyperTag;
    }

    public static /* synthetic */ String lambda$setNotifyShareBackShareId$407(String str, CommonMeta commonMeta) {
        commonMeta.mNotifyShareBackShareId = str;
        return str;
    }

    public static /* synthetic */ CDNUrl[] lambda$setOverrideCoverThumbnailUrls$397(CDNUrl[] cDNUrlArr, CoverMeta coverMeta) {
        coverMeta.mOverrideCoverThumbnailUrls = cDNUrlArr;
        return cDNUrlArr;
    }

    public static /* synthetic */ Integer lambda$setPageIndex$318(int i, CommonMeta commonMeta) {
        commonMeta.mPageIndex = i;
        return Integer.valueOf(i);
    }

    public static /* synthetic */ Boolean lambda$setPauseStatus$185(boolean z, PhotoMeta photoMeta) {
        photoMeta.mIsPauseStatus = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$setPhotoIsSerialFollowPush$175(boolean z, CommonMeta commonMeta) {
        commonMeta.mPhotoIsSerialFollowPush = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Integer lambda$setPhotoStreamPositionType$627(int i, PhotoMeta photoMeta) {
        photoMeta.mPhotoStreamPositionType = i;
        return Integer.valueOf(i);
    }

    public static /* synthetic */ String lambda$setPhotoStreamSourcePageName$629(String str, PhotoMeta photoMeta) {
        photoMeta.mPhotoStreamSourcePageName = str;
        return str;
    }

    public static /* synthetic */ Boolean lambda$setPlayFailed$114(boolean z, PhotoMeta photoMeta) {
        photoMeta.mIsPlayFailed = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$setPlayLiving$347(boolean z, LiveStreamModel liveStreamModel) {
        liveStreamModel.mIsPlayLiving = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ PlcEntryStyleInfo lambda$setPlcEntryStyleInfo$450(PlcEntryStyleInfo plcEntryStyleInfo, PhotoMeta photoMeta) {
        photoMeta.mPlcEntryStyleInfo = plcEntryStyleInfo;
        return plcEntryStyleInfo;
    }

    public static /* synthetic */ Boolean lambda$setPoorNetRecordShowed$336(boolean z, CommonMeta commonMeta) {
        commonMeta.mPoorNetRecordShowed = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Integer lambda$setPositionInPage$148(int i, CommonMeta commonMeta) {
        commonMeta.mPositionInPage = i;
        return Integer.valueOf(i);
    }

    public static /* synthetic */ Integer lambda$setPostWorkInfoId$442(int i, PhotoMeta photoMeta) {
        photoMeta.mPostWorkInfoId = i;
        return Integer.valueOf(i);
    }

    public static /* synthetic */ PosterLikeEffect lambda$setPosterLikeEffect$71(PosterLikeEffect posterLikeEffect, PhotoMeta photoMeta) {
        photoMeta.mPosterLikeEffect = posterLikeEffect;
        return posterLikeEffect;
    }

    public static /* synthetic */ Integer lambda$setPredictDisfluency$95(int i, PhotoMeta photoMeta) {
        photoMeta.mPredictDisfluency = i;
        return Integer.valueOf(i);
    }

    public static /* synthetic */ Boolean lambda$setPrefetch$92(boolean z, PhotoMeta photoMeta) {
        photoMeta.mPrefetch = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Integer lambda$setPrefetchCount$99(int i, PhotoMeta photoMeta) {
        photoMeta.mPrefetchCount = i;
        return Integer.valueOf(i);
    }

    public static /* synthetic */ Integer lambda$setPrefetchDownloadSizeDecideType$4(int i, VideoMeta videoMeta) {
        videoMeta.mPrefetchDownloadSizeDecideType = i;
        return Integer.valueOf(i);
    }

    public static /* synthetic */ Long lambda$setPrefetchDownloadTime$2(long j, VideoMeta videoMeta) {
        videoMeta.mPrefetchDownloadTime = j;
        return Long.valueOf(j);
    }

    public static /* synthetic */ String lambda$setPrefetchFailReason$102(String str, PhotoMeta photoMeta) {
        photoMeta.mPrefetchFailReason = str;
        return str;
    }

    public static /* synthetic */ Integer lambda$setPrefetchNetScore$97(int i, PhotoMeta photoMeta) {
        photoMeta.mPrefetchNetScore = i;
        return Integer.valueOf(i);
    }

    public static /* synthetic */ Integer lambda$setPrefetchNetSpeed$98(int i, PhotoMeta photoMeta) {
        photoMeta.mPrefetchNetSpeed = i;
        return Integer.valueOf(i);
    }

    public static /* synthetic */ Integer lambda$setPrefetchPoolType$6(int i, PhotoMeta photoMeta) {
        photoMeta.mPrefetchPoolType = i;
        return Integer.valueOf(i);
    }

    public static /* synthetic */ String lambda$setPrefetchReason$112(String str, PhotoMeta photoMeta) {
        photoMeta.mPrefetchReason = str;
        return str;
    }

    public static /* synthetic */ Integer lambda$setPrefetchStrategy$100(int i, PhotoMeta photoMeta) {
        photoMeta.mPrefetchStrategy = i;
        return Integer.valueOf(i);
    }

    public static /* synthetic */ Integer lambda$setPrefetchSuccess$101(int i, PhotoMeta photoMeta) {
        photoMeta.mPrefetchSuccess = i;
        return Integer.valueOf(i);
    }

    public static /* synthetic */ Long lambda$setPreloadInsertId$108(long j, PhotoMeta photoMeta) {
        photoMeta.mPreloadInsertId = j;
        return Long.valueOf(j);
    }

    public static /* synthetic */ Boolean lambda$setPreloadPlayer$8(boolean z, PhotoMeta photoMeta) {
        photoMeta.mPreloadPlayer = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$setProductsNeedBoostFansTop$422(boolean z, CommonMeta commonMeta) {
        commonMeta.mProductsNeedBoostFansTop = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Integer lambda$setProfilePhotoFixPosition$623(int i, PhotoMeta photoMeta) {
        photoMeta.mProfilePhotoFixPosition = i;
        return Integer.valueOf(i);
    }

    public static /* synthetic */ Boolean lambda$setQuickCommentShownByDelay$496(boolean z, PhotoMeta photoMeta) {
        photoMeta.mQuickCommentShownByDelay = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ String lambda$setRealActionSubBizTag$461(String str, CommonMeta commonMeta) {
        commonMeta.mRealActionSubBizTag = str;
        return str;
    }

    public static /* synthetic */ Boolean lambda$setRecShowed$334(boolean z, CommonMeta commonMeta) {
        commonMeta.mRecoShowed = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ List lambda$setRecentViewers$545(List list, PhotoMeta photoMeta) {
        photoMeta.mRecentViewers = list;
        return list;
    }

    public static /* synthetic */ Boolean lambda$setRecoReasonSweepAnimShown$625(boolean z, PhotoMeta photoMeta) {
        photoMeta.mRecoReasonSweepAnimShown = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ String lambda$setRecoTag$111(String str, CommonMeta commonMeta) {
        commonMeta.getRankFeatures().r = str;
        return str;
    }

    public static /* synthetic */ Integer lambda$setRecommendFromSource$67(int i, PhotoMeta photoMeta) {
        photoMeta.mRecommendFromSource = i;
        return Integer.valueOf(i);
    }

    public static /* synthetic */ Map lambda$setRedPointParams$486(Map map, CommonMeta commonMeta) {
        commonMeta.mFollowRedPointParams = map;
        return map;
    }

    public static /* synthetic */ Boolean lambda$setReportedAutoPlay$146(boolean z, PhotoMeta photoMeta) {
        photoMeta.mHasReportedAutoPlay = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ CDNUrl[] lambda$setSdVideoUrl$376(CDNUrl[] cDNUrlArr, VideoMeta videoMeta) {
        videoMeta.mSdUrls = cDNUrlArr;
        return cDNUrlArr;
    }

    public static /* synthetic */ String lambda$setSearchSessionId$326(String str, CommonMeta commonMeta) {
        commonMeta.mSearchSessionId = str;
        return str;
    }

    public static /* synthetic */ String lambda$setSearchUssid$324(String str, CommonMeta commonMeta) {
        commonMeta.mUssId = str;
        return str;
    }

    public static /* synthetic */ Long lambda$setSelectedHotCommentId$122(long j, PhotoMeta photoMeta) {
        Long valueOf = Long.valueOf(j);
        photoMeta.mSelectedHotCommentId = valueOf;
        return valueOf;
    }

    public static /* synthetic */ String lambda$setServerExpTag$271(String str, CommonMeta commonMeta) {
        commonMeta.mServerExpTag = str;
        return str;
    }

    public static /* synthetic */ String lambda$setShareScene$268(String str, CommonMeta commonMeta) {
        commonMeta.mShareScene = str;
        return str;
    }

    public static /* synthetic */ x0 lambda$setShieldInfo$410(x0 x0Var, PhotoMeta photoMeta) {
        photoMeta.mPhotoShieldInfo = x0Var;
        return x0Var;
    }

    public static /* synthetic */ Boolean lambda$setShouldNotHighLightCommentTip$514(boolean z, PhotoMeta photoMeta) {
        photoMeta.mShouldNotHighLightCommentTip = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$setShouldShowOfflineTitle$140(boolean z, PhotoMeta photoMeta) {
        photoMeta.mShouldShowOfflineTitle = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$setShowFlowFeedback$444(boolean z, PhotoMeta photoMeta) {
        photoMeta.mShowFlowFeedback = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$setShowed$330(boolean z, CommonMeta commonMeta) {
        commonMeta.mShowed = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$setShowedCloseLive$345(boolean z, CommonMeta commonMeta) {
        commonMeta.mIsShowedCloseLive = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$setShowedCoinReward$485(boolean z, CommonMeta commonMeta) {
        commonMeta.mShowedCoinReward = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$setShowedForAiChatGuide$338(boolean z, CommonMeta commonMeta) {
        commonMeta.mShowedForAiChatGuide = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$setShowedSurvey$54(boolean z, PhotoMeta photoMeta) {
        photoMeta.mIsShowedSurvey = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$setShowingCityCelebrityGuide$45(boolean z, PhotoMeta photoMeta) {
        photoMeta.mIsShowingCityCelebrityGuide = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$setShowingFriendCommentOrLikeLabel$619(boolean z, PhotoMeta photoMeta) {
        photoMeta.mFriendCommentOrLikeLabelShow = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$setShowingRecentPublishTag$617(boolean z, PhotoMeta photoMeta) {
        photoMeta.mShowingRecentPublishTag = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$setShownCircleRecommendTag$59(boolean z, PhotoMeta photoMeta) {
        photoMeta.mIsShownCircleRecommendTag = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$setShownFollowRecommendTag$61(boolean z, PhotoMeta photoMeta) {
        photoMeta.mIsShownFollowRecommendTag = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$setShownInformationShare$539(boolean z, PhotoMeta photoMeta) {
        photoMeta.mHasShownInformationShare = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$setShownLongpressLikeGuide$63(boolean z, PhotoMeta photoMeta) {
        photoMeta.mHasShownLongpressLikeGuide = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$setShownNpsSurvey$52(boolean z, PhotoMeta photoMeta) {
        photoMeta.mIsShownNpsSurvey = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$setShownRecommendGuideTag$57(boolean z, PhotoMeta photoMeta) {
        photoMeta.mIsShownRecommendGuideTag = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$setShownRecommendMsgGuide$55(boolean z, PhotoMeta photoMeta) {
        photoMeta.mIsShownRecommendMsgGuide = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$setShownRecommendPanelGuide$50(boolean z, PhotoMeta photoMeta) {
        photoMeta.mIsShownRecommendPanelGuide = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Integer lambda$setShownRecommendTagType$40(int i, PhotoMeta photoMeta) {
        photoMeta.mShownRecommendTagType = i;
        return Integer.valueOf(i);
    }

    public static /* synthetic */ Boolean lambda$setShownThxRecommendGuide$48(boolean z, PhotoMeta photoMeta) {
        photoMeta.mIsShownThxRecommendGuide = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ String lambda$setSource$150(String str, CommonMeta commonMeta) {
        commonMeta.mSource = str;
        return str;
    }

    public static /* synthetic */ Long lambda$setStartStuckId$107(long j, PhotoMeta photoMeta) {
        photoMeta.mStartStuckId = j;
        return Long.valueOf(j);
    }

    public static /* synthetic */ Boolean lambda$setTKShowed$552(boolean z, FindTkFeedMeta findTkFeedMeta) {
        findTkFeedMeta.mIsTKShowed = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Boolean lambda$setTagTop$190(boolean z, PhotoMeta photoMeta) {
        photoMeta.mTagTop = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Integer lambda$setTopFeedIndex$452(int i, CommonMeta commonMeta) {
        commonMeta.mTopFeedIndex = i;
        return Integer.valueOf(i);
    }

    public static /* synthetic */ String lambda$setUsePrefetchPid$96(String str, PhotoMeta photoMeta) {
        photoMeta.mUsePrefetchPid = str;
        return str;
    }

    public static /* synthetic */ Boolean lambda$setVerticalShown$393(boolean z, CommonMeta commonMeta) {
        commonMeta.mVerticalShowed = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ d lambda$setVerticalVideoInfoProvider$427(d dVar, PhotoMeta photoMeta) {
        photoMeta.mVerticalVideoInfoProvider = dVar;
        return dVar;
    }

    public static /* synthetic */ String lambda$setVideoUrl$374(String str, VideoMeta videoMeta) {
        videoMeta.mVideoUrl = str;
        return str;
    }

    public static /* synthetic */ CDNUrl[] lambda$setVideoUrls$398(CDNUrl[] cDNUrlArr, VideoMeta videoMeta) {
        videoMeta.mVideoUrls = cDNUrlArr;
        return cDNUrlArr;
    }

    public static /* synthetic */ Boolean lambda$setsProfileFollowShowStatus$187(boolean z, PhotoMeta photoMeta) {
        photoMeta.mProfileFollowElementShowStatus = z;
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ Integer lambda$updatePlayCnt$431(int i, PhotoMeta photoMeta) {
        photoMeta.mPlayCnt = i;
        return Integer.valueOf(i);
    }

    public static /* synthetic */ Object lambda$setShowed$328(boolean z, int i, CommonMeta commonMeta) {
        if (z) {
            commonMeta.mShowFlag = i | commonMeta.mShowFlag;
            return null;
        }
        commonMeta.mShowFlag = (~i) & commonMeta.mShowFlag;
        return null;
    }

    public QComment newComment(String str, String str2, String str3, User user) {
        Object applyFourRefs = PatchProxy.applyFourRefs(str, str2, str3, user, this, QPhoto.class, "521");
        if (applyFourRefs != PatchProxyResult.class) {
            return (QComment) applyFourRefs;
        }
        User user2 = (User) this.mEntity.b(User.class);
        QComment qComment = new QComment();
        qComment.mUser = user;
        qComment.mPhotoId = (String) e.h(this.mEntity, CommonMeta.class, p3.b);
        qComment.mReplyToUserId = str2;
        qComment.mReplyToCommentId = str3;
        qComment.mComment = str;
        qComment.mCreated = System.currentTimeMillis();
        qComment.setLocalCreated(true);
        if (user2 != null) {
            qComment.mPhotoUserId = user2.getId();
        }
        return qComment;
    }
}
