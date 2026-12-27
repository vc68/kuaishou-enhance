package com.yxcorp.plugin.search.response;

import com.kwai.framework.model.response.CursorResponse;
import com.kwai.robust.PatchProxy;
import com.kwai.robust.PatchProxyResult;
import com.yxcorp.plugin.search.entity.SearchItem;
import com.yxcorp.utility.TextUtils;
import dsm.c;
import j6a.a;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* compiled from: kSourceFile */
/* loaded from: C:\Users\l\c21.dex */
public class BaseSearchResultResponse implements c, Serializable, CursorResponse<SearchItem> {
    public static final long serialVersionUID = -86970447604090732L;
    public int aiContinueRound;

    @hq.c("costInfo")
    public Map<String, Long> mCostInfo;

    @hq.c("pcursor")
    public String mCursor;
    public transient List<SearchItem> mItems;

    @hq.c("llsid")
    public String mLlsid;

    @hq.c(alternate = {"feeds", "musics", "tags", "users", "imGroups"}, value = "mixFeeds")
    public List<SearchItem> mNormalItems;

    @hq.c("recoPcursor")
    public String mRecoPcursor;

    @hq.c("ussid")
    public String mUssid;

    @Override // dsm.c
    public String getResponsePrsid() {
        return "";
    }

    public List<SearchItem> getItems() {
        return this.mItems;
    }

    public BaseSearchResultResponse() {
        if (PatchProxy.applyVoid(this, BaseSearchResultResponse.class, "1")) {
            return;
        }
        this.aiContinueRound = -1;
    }

    public String getCursor() {
        Object apply = PatchProxy.apply(this, BaseSearchResultResponse.class, "2");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        if (a.a(this.mCursor)) {
            return this.mCursor;
        }
        return this.mRecoPcursor;
    }

    @Override // dsm.c
    public String getResponseLlsid() {
        Object apply = PatchProxy.apply(this, BaseSearchResultResponse.class, "7");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return TextUtils.j(this.mLlsid);
    }

    @Override // dsm.c
    public String getResponseUssid() {
        Object apply = PatchProxy.apply(this, BaseSearchResultResponse.class, "6");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        return TextUtils.j(this.mUssid);
    }

    public boolean hasFeedMore() {
        Object apply = PatchProxy.apply(this, BaseSearchResultResponse.class, "4");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return a.a(this.mCursor);
    }

    public boolean hasMore() {
        Object apply = PatchProxy.apply(this, BaseSearchResultResponse.class, "3");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        if (!hasFeedMore() && !hasRecoMore()) {
            return false;
        }
        return true;
    }

    public boolean hasRecoMore() {
        Object apply = PatchProxy.apply(this, BaseSearchResultResponse.class, "5");
        if (apply != PatchProxyResult.class) {
            return ((Boolean) apply).booleanValue();
        }
        return a.a(this.mRecoPcursor);
    }
}
