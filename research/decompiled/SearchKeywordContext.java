package com.yxcorp.plugin.search.result;

import com.kwai.feature.component.entry.SearchEntryParams;
import com.kwai.robust.PatchProxy;
import com.kwai.robust.PatchProxyResult;
import com.yxcorp.gifshow.plugin.impl.search.SearchKeywordParams;
import com.yxcorp.gifshow.util.j2;
import com.yxcorp.utility.TextUtils;
import java.io.Serializable;
import java.util.regex.Pattern;
import ur9.e;

/* compiled from: kSourceFile */
/* loaded from: C:\Users\l\c21.dex */
public final class SearchKeywordContext implements Serializable {
    public static SearchKeywordContext EMPTY_SEARCH_CONTEXT = null;
    public static final Pattern b = Pattern.compile("^1[3-9]\\d{9}$");
    public static final byte[] c = "gifshow$1801".getBytes();
    public static final long serialVersionUID = -5294003439345903519L;
    public boolean isAddRequestSingleDoubleStyleParam;
    public boolean isPreRequest;
    public boolean isRequestErrorRetry;
    public boolean isTouchPrefetch;
    public String mClientSearchSessionId;
    public boolean mDisableCorrection;

    @Deprecated
    public String mDisplayKeyword;
    public SearchEntryParams mEntryParams;
    public boolean mFirstPageHasSelectedInterest;
    public boolean mIsCorrectionWord;
    public String mMajorKeyword;
    public SubTabItem mMinorKeyword;
    public String mPerfSessionId;
    public String mQueryId;
    public String mRealAISearchKeyword;
    public SearchKeywordParams mSearchKeywordParams;
    public int mSugType;
    public int singleDoubleStyle;

    public SearchEntryParams getEntryParams() {
        return this.mEntryParams;
    }

    public SubTabItem getMinorKeyword() {
        return this.mMinorKeyword;
    }

    public boolean isCorrectionWord() {
        return this.mIsCorrectionWord;
    }

    /* compiled from: kSourceFile */
    public static class b {
        public String a;
        public String b;
        public SubTabItem c;
        public boolean d;
        public boolean e;

        public SearchKeywordContext a() {
            Object apply = PatchProxy.apply(this, b.class, "1");
            if (apply != PatchProxyResult.class) {
                return (SearchKeywordContext) apply;
            }
            return new SearchKeywordContext(this);
        }

        public b b(String str) {
            this.a = str;
            return this;
        }
    }

    static {
        b bVar = new b();
        bVar.b("");
        EMPTY_SEARCH_CONTEXT = bVar.a();
    }

    public SearchKeywordContext() {
        if (PatchProxy.applyVoid(this, SearchKeywordContext.class, "3")) {
            return;
        }
        this.isAddRequestSingleDoubleStyleParam = false;
        this.singleDoubleStyle = 0;
    }

    public String getMinorKeywordString() {
        Object apply = PatchProxy.apply(this, SearchKeywordContext.class, "5");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        SubTabItem subTabItem = this.mMinorKeyword;
        if (subTabItem == null) {
            return "";
        }
        return TextUtils.J(subTabItem.mKeyword);
    }

    public String getRequestId() {
        Object apply = PatchProxy.apply(this, SearchKeywordContext.class, "7");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        SubTabItem subTabItem = this.mMinorKeyword;
        if (subTabItem != null && !TextUtils.x(subTabItem.mRequestId)) {
            return this.mMinorKeyword.mRequestId;
        }
        return "";
    }

    public boolean getSelectedInterest() {
        SearchEntryParams searchEntryParams = this.mEntryParams;
        if (searchEntryParams == null) {
            return false;
        }
        return searchEntryParams.mHasSelectedInterest;
    }

    public String getLoggerKeyWord() {
        Object apply = PatchProxy.apply(this, SearchKeywordContext.class, "10");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        if (!TextUtils.x(this.mMajorKeyword) && b.matcher(this.mMajorKeyword).matches()) {
            return getEncryptedMobile(this.mMajorKeyword);
        }
        return TextUtils.J(this.mMajorKeyword);
    }

    public String getMinorKeywordWithPosString() {
        Object apply = PatchProxy.apply(this, SearchKeywordContext.class, "6");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        SubTabItem subTabItem = this.mMinorKeyword;
        if (subTabItem != null && !TextUtils.x(subTabItem.mKeyword)) {
            return dq9.a.k().e("name", TextUtils.J(this.mMinorKeyword.mKeyword)).a("pos", this.mMinorKeyword.mPosition).i();
        }
        return "";
    }

    public String toString() {
        Object apply = PatchProxy.apply(this, SearchKeywordContext.class, "9");
        if (apply != PatchProxyResult.class) {
            return (String) apply;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("majorKeyword:");
        sb.append(this.mMajorKeyword);
        if (this.mMinorKeyword != null) {
            sb.append("|");
            sb.append("minorKeyword:");
            sb.append(this.mMinorKeyword.mKeyword);
        }
        return sb.toString();
    }

    @z0.a
    public static SearchKeywordContext simpleContext(String str) {
        Object applyOneRefs = PatchProxy.applyOneRefs(str, (Object) null, SearchKeywordContext.class, "1");
        if (applyOneRefs != PatchProxyResult.class) {
            return (SearchKeywordContext) applyOneRefs;
        }
        if (TextUtils.x(str)) {
            return EMPTY_SEARCH_CONTEXT;
        }
        SearchKeywordContext searchKeywordContext = new SearchKeywordContext();
        searchKeywordContext.mQueryId = e.b(str);
        searchKeywordContext.mMajorKeyword = str;
        searchKeywordContext.mDisplayKeyword = str;
        return searchKeywordContext;
    }

    public SearchKeywordContext(b bVar) {
        if (PatchProxy.applyVoidOneRefs(bVar, this, SearchKeywordContext.class, "8")) {
            return;
        }
        this.isAddRequestSingleDoubleStyleParam = false;
        this.singleDoubleStyle = 0;
        this.mMajorKeyword = bVar.a;
        this.mDisplayKeyword = bVar.b;
        this.mMinorKeyword = bVar.c;
        this.mDisableCorrection = bVar.d;
        this.mFirstPageHasSelectedInterest = bVar.e;
    }

    public static SearchKeywordContext simpleContext(@z0.a SearchKeywordParams searchKeywordParams) {
        Object applyOneRefs = PatchProxy.applyOneRefs(searchKeywordParams, (Object) null, SearchKeywordContext.class, "2");
        if (applyOneRefs != PatchProxyResult.class) {
            return (SearchKeywordContext) applyOneRefs;
        }
        SearchKeywordContext searchKeywordContext = new SearchKeywordContext();
        searchKeywordContext.mSearchKeywordParams = searchKeywordParams;
        return searchKeywordContext;
    }

    public boolean isEqualKeyWord(SearchKeywordContext searchKeywordContext) {
        Object applyOneRefs = PatchProxy.applyOneRefs(searchKeywordContext, this, SearchKeywordContext.class, "4");
        if (applyOneRefs != PatchProxyResult.class) {
            return ((Boolean) applyOneRefs).booleanValue();
        }
        if (searchKeywordContext == null) {
            return false;
        }
        return searchKeywordContext.mMajorKeyword.equals(this.mMajorKeyword);
    }

    public void setEntryParams(SearchEntryParams searchEntryParams) {
        this.mEntryParams = searchEntryParams;
    }

    public void setIsCorrectionWord(boolean z) {
        this.mIsCorrectionWord = z;
    }

    public void setMinorKeyword(SubTabItem subTabItem) {
        this.mMinorKeyword = subTabItem;
    }

    public static String getEncryptedMobile(String str) {
        Object applyOneRefs = PatchProxy.applyOneRefs(str, (Object) null, SearchKeywordContext.class, "11");
        if (applyOneRefs != PatchProxyResult.class) {
            return (String) applyOneRefs;
        }
        if (TextUtils.x(str)) {
            return "";
        }
        if (!b.matcher(str).matches()) {
            return str;
        }
        try {
            int length = str.length() - 6;
            return str.substring(0, length) + "_" + j2.a(str.substring(length).getBytes(), c);
        } catch (Exception unused) {
            return str;
        }
    }
}
