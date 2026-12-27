package com.yxcorp.plugin.search.http;

/* compiled from: kSourceFile */
/* loaded from: C:\Users\l\c21.dex */
public abstract class f<T extends com.yxcorp.plugin.search.response.SearchResultResponse> extends ppm.f<T, com.yxcorp.plugin.search.entity.SearchItem> {
    public T A;
    public java.lang.String B;
    public boolean C;
    public boolean D;
    public java.lang.String E;
    public java.lang.String F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public boolean N;
    public boolean O;
    public int P;
    public boolean Q;
    public java.util.Map<java.lang.String, java.lang.Boolean> R;
    public boolean S;
    public boolean T;
    public T U;
    public com.yxcorp.plugin.search.entity.SearchItem V;
    public java.util.Map<java.lang.String, java.lang.Object> W;
    public java.lang.String X;
    public wen.b Y;
    public java.util.List<com.yxcorp.plugin.search.entity.SearchItem> t;
    public int u;

    @z0.a
    public final com.yxcorp.plugin.search.SearchPage v;
    public com.yxcorp.plugin.search.result.SearchKeywordContext w;
    public nlm.h x;
    public boolean y;
    public boolean z;

    public static boolean j3(int i) {
        return i == 25 || i == 26 || i == 27 || i == 5 || i == 19;
    }

    public boolean F2(com.yxcorp.plugin.search.response.SearchResultResponse searchResultResponse, java.util.List<com.yxcorp.plugin.search.entity.SearchItem> list) {
        return true;
    }

    public void G3(@z0.a com.yxcorp.plugin.search.entity.SearchItem searchItem, @z0.a java.util.List<com.yxcorp.plugin.search.entity.SearchItem> list) {
    }

    public int N2(T t) {
        return 0;
    }

    public void u2(java.util.Map<java.lang.String, java.lang.Object> map) {
    }

    public void w2(java.util.Map<java.lang.String, java.lang.Object> map) {
    }

    public java.lang.String S2() {
        return this.v.mLogName;
    }

    public java.lang.String L2() {
        return this.B;
    }

    public T O2() {
        return this.U;
    }

    public java.lang.String T2() {
        return this.F;
    }

    public com.yxcorp.plugin.search.SearchPage Z2() {
        return this.v;
    }

    public boolean d3() {
        return this.D;
    }

    public boolean f3() {
        return this.C;
    }

    public int A2() {
        java.lang.Object apply = com.kwai.robust.PatchProxy.apply(this, com.yxcorp.plugin.search.http.f.class, "5");
        if (apply != com.kwai.robust.PatchProxyResult.class) {
            return ((java.lang.Number) apply).intValue();
        }
        nlm.h hVar = this.x;
        if (hVar == null) {
            return com.kwai.feature.component.entry.SearchSceneSource.UNKNOWN.mPageSource;
        }
        return hVar.o().mPageSource;
    }

    public boolean H2() {
        if (this.v == com.yxcorp.plugin.search.SearchPage.COMMODITY) {
            return true;
        }
        return false;
    }

    public java.lang.String M2() {
        java.lang.Object apply = com.kwai.robust.PatchProxy.apply(this, com.yxcorp.plugin.search.http.f.class, "7");
        if (apply != com.kwai.robust.PatchProxyResult.class) {
            return (java.lang.String) apply;
        }
        if (i()) {
            return "";
        }
        return ((com.yxcorp.plugin.search.response.SearchResultResponse) j0()).getCursor();
    }

    public final com.yxcorp.plugin.search.result.SearchKeywordContext Q2() {
        java.lang.Object apply = com.kwai.robust.PatchProxy.apply(this, com.yxcorp.plugin.search.http.f.class, "43");
        if (apply != com.kwai.robust.PatchProxyResult.class) {
            return (com.yxcorp.plugin.search.result.SearchKeywordContext) apply;
        }
        nlm.h hVar = this.x;
        if (hVar != null) {
            this.w = hVar.f();
        }
        return this.w;
    }

    public io.reactivex.Observable T1() {
        java.lang.Object apply = com.kwai.robust.PatchProxy.apply(this, com.yxcorp.plugin.search.http.f.class, "31");
        if (apply != com.kwai.robust.PatchProxyResult.class) {
            return (io.reactivex.Observable) apply;
        }
        if (!i()) {
            return p3();
        }
        com.kuaishou.commercial.log.j.g("SearchResultPageList", "onCreateRequest: ", new java.lang.Object[0]);
        return p3();
    }

    public java.lang.String U2() {
        java.lang.Object apply = com.kwai.robust.PatchProxy.apply(this, com.yxcorp.plugin.search.http.f.class, "49");
        if (apply != com.kwai.robust.PatchProxyResult.class) {
            return (java.lang.String) apply;
        }
        nlm.h hVar = this.x;
        if (hVar != null) {
            return hVar.i();
        }
        return "";
    }

    public com.yxcorp.plugin.search.result.fragment.SearchResultFragment a3() {
        com.yxcorp.gifshow.recycler.fragment.BaseFragment c;
        java.lang.Object apply = com.kwai.robust.PatchProxy.apply(this, com.yxcorp.plugin.search.http.f.class, "33");
        if (apply != com.kwai.robust.PatchProxyResult.class) {
            return (com.yxcorp.plugin.search.result.fragment.SearchResultFragment) apply;
        }
        nlm.h hVar = this.x;
        if (hVar == null) {
            c = null;
        } else {
            c = hVar.c();
        }
        if (!(c instanceof com.yxcorp.plugin.search.result.fragment.SearchResultFragment)) {
            return null;
        }
        return (com.yxcorp.plugin.search.result.fragment.SearchResultFragment) c;
    }

    public boolean e3() {
        if (this.I != 0) {
            return true;
        }
        return false;
    }

    public boolean h3() {
        if (this.v == com.yxcorp.plugin.search.SearchPage.COMMENT_AI_CONTINUE) {
            return true;
        }
        return false;
    }

    public boolean i3() {
        java.lang.Object apply = com.kwai.robust.PatchProxy.apply(this, com.yxcorp.plugin.search.http.f.class, "72");
        if (apply != com.kwai.robust.PatchProxyResult.class) {
            return ((java.lang.Boolean) apply).booleanValue();
        }
        nlm.h hVar = this.x;
        if (hVar == null || rvm.g.a(hVar.c()) == com.yxcorp.plugin.search.result.LayoutStyle.DOUBLE) {
            return true;
        }
        return false;
    }

    public void load() {
        if (com.kwai.robust.PatchProxy.applyVoid(this, com.yxcorp.plugin.search.http.f.class, "21")) {
            return;
        }
        super/*dpk.o0*/.load();
        this.z = false;
    }

    public final boolean m3() {
        java.lang.Object apply = com.kwai.robust.PatchProxy.apply(this, com.yxcorp.plugin.search.http.f.class, "42");
        if (apply != com.kwai.robust.PatchProxyResult.class) {
            return ((java.lang.Boolean) apply).booleanValue();
        }
        if (Q2() != null && Q2().mSearchKeywordParams != null) {
            return true;
        }
        return false;
    }

    public void n() {
        if (com.kwai.robust.PatchProxy.applyVoid(this, com.yxcorp.plugin.search.http.f.class, "68")) {
            return;
        }
        super/*dpk.o0*/.n();
        dsl.nf.a(this.Y);
    }

    public void q3() {
        if (com.kwai.robust.PatchProxy.applyVoid(this, com.yxcorp.plugin.search.http.f.class, "69")) {
            return;
        }
        n();
        this.x = null;
    }

    public void u3() {
        if (com.kwai.robust.PatchProxy.applyVoid(this, com.yxcorp.plugin.search.http.f.class, "73")) {
            return;
        }
        f2((java.lang.Object) null);
        ((dpk.a) this).c.i(true, false);
    }

    public void z2() {
        if (com.kwai.robust.PatchProxy.applyVoid(this, com.yxcorp.plugin.search.http.f.class, "13")) {
            return;
        }
        this.W.clear();
    }

    public final java.lang.String W2() {
        java.lang.Object apply = com.kwai.robust.PatchProxy.apply(this, com.yxcorp.plugin.search.http.f.class, "45");
        if (apply != com.kwai.robust.PatchProxyResult.class) {
            return (java.lang.String) apply;
        }
        if (i()) {
            return null;
        }
        if (!com.yxcorp.utility.TextUtils.x(this.E)) {
            return this.E;
        }
        return ((com.yxcorp.plugin.search.response.SearchResultResponse) j0()).mUssid;
    }

    public final boolean E2() {
        nlm.h hVar;
        java.lang.Object apply = com.kwai.robust.PatchProxy.apply(this, com.yxcorp.plugin.search.http.f.class, "62");
        if (apply != com.kwai.robust.PatchProxyResult.class) {
            return ((java.lang.Boolean) apply).booleanValue();
        }
        com.yxcorp.plugin.search.SearchPage searchPage = this.v;
        if ((searchPage != null && searchPage != com.yxcorp.plugin.search.SearchPage.AGGREGATE) || (hVar = this.x) == null || hVar.f0()) {
            return false;
        }
        com.yxcorp.plugin.search.d s = k1n.o4.s(this.x);
        if (s != null && s.h()) {
            return false;
        }
        com.yxcorp.gifshow.recycler.fragment.BaseFragment c = this.x.c();
        if (c != null && p0n.d.g(c.hashCode())) {
            return false;
        }
        return true;
    }

    public final java.lang.String P2() {
        java.lang.String str;
        nlm.h hVar;
        java.lang.Object apply = com.kwai.robust.PatchProxy.apply(this, com.yxcorp.plugin.search.http.f.class, "44");
        if (apply != com.kwai.robust.PatchProxyResult.class) {
            return (java.lang.String) apply;
        }
        if (k1n.m2.j1()) {
            str = this.B;
        } else {
            str = "";
        }
        if (com.yxcorp.utility.TextUtils.x(str) && (hVar = this.x) != null) {
            str = hVar.e();
        }
        nlm.h hVar2 = this.x;
        if (hVar2 != null && !com.yxcorp.utility.TextUtils.x(hVar2.e())) {
            return this.x.e();
        }
        return str;
    }

    public final int b3() {
        boolean z;
        com.yxcorp.plugin.search.SearchPage searchPage;
        dpk.i n;
        java.lang.Object apply = com.kwai.robust.PatchProxy.apply(this, com.yxcorp.plugin.search.http.f.class, "10");
        if (apply != com.kwai.robust.PatchProxyResult.class) {
            return ((java.lang.Number) apply).intValue();
        }
        if (!i() && this.W.isEmpty()) {
            java.lang.Object apply2 = com.kwai.robust.PatchProxy.apply(this, com.yxcorp.plugin.search.http.f.class, "11");
            if (apply2 != com.kwai.robust.PatchProxyResult.class) {
                z = ((java.lang.Boolean) apply2).booleanValue();
            } else {
                nlm.h hVar = this.x;
                if (hVar != null && (searchPage = this.v) != null && searchPage == com.yxcorp.plugin.search.SearchPage.AGGREGATE) {
                    com.yxcorp.plugin.search.result.fragment.SearchResultAggregateAladdinFragment c = hVar.c();
                    if ((c instanceof com.yxcorp.plugin.search.result.fragment.SearchResultAggregateAladdinFragment) && (n = c.n()) != null) {
                        java.lang.Object j0 = n.j0();
                        if (j0 instanceof com.yxcorp.plugin.search.response.SearchResultResponse) {
                            z = ((com.yxcorp.plugin.search.response.SearchResultResponse) j0).isSecondShard();
                        }
                    }
                }
                z = false;
            }
            if (z && k1n.m2.o0()) {
                return 2;
            }
        }
        return 0;
    }

    public io.reactivex.Observable<com.yxcorp.plugin.search.response.SearchResultResponse> p3() {
        java.lang.Object apply = com.kwai.robust.PatchProxy.apply(this, com.yxcorp.plugin.search.http.f.class, "30");
        if (apply != com.kwai.robust.PatchProxyResult.class) {
            return (io.reactivex.Observable) apply;
        }
        if (i()) {
            this.W.clear();
        }
        if (this.A != null && (i() || com.yxcorp.plugin.search.result.motise.aitab.SearchAIMortiseTenonFragment.Ls(this.v))) {
            T t = this.A;
            this.A = null;
            fq9.a.f().e("SearchResultPageList", "create request from preResponse for path " + this.v.mTabType, new java.lang.Object[0]);
            return io.reactivex.Observable.just(t);
        }
        fq9.a.f().e("SearchResultPageList", "create request from network for path " + this.v.mTabType, new java.lang.Object[0]);
        return s3();
    }

    public java.util.Map<java.lang.String, java.lang.Object> B2() {
        java.util.HashMap<java.lang.String, java.lang.Object> hashMap;
        java.lang.String trim;
        int r;
        int U;
        java.lang.String a0;
        gkm.h f;
        com.yxcorp.plugin.search.SearchPage searchPage;
        java.lang.Object apply = com.kwai.robust.PatchProxy.apply(this, com.yxcorp.plugin.search.http.f.class, "2");
        if (apply != com.kwai.robust.PatchProxyResult.class) {
            return (java.util.Map) apply;
        }
        java.lang.Object apply2 = com.kwai.robust.PatchProxy.apply(this, com.yxcorp.plugin.search.http.f.class, "6");
        if (apply2 != com.kwai.robust.PatchProxyResult.class) {
            f = (gkm.h) apply2;
        } else {
            new java.util.HashMap();
            int b3 = b3();
            if (this.W.isEmpty()) {
                java.util.Map<java.lang.String, java.lang.Object> K2 = K2(this.v);
                this.W = K2;
                com.yxcorp.plugin.search.SearchPage searchPage2 = this.v;
                com.yxcorp.plugin.search.SearchPage searchPage3 = com.yxcorp.plugin.search.SearchPage.COMMODITY;
                if (searchPage2 == searchPage3) {
                    s2(K2);
                }
                nlm.h hVar = this.x;
                if (hVar != null && hVar.c() != null && (((searchPage = this.v) == searchPage3 || searchPage == com.yxcorp.plugin.search.SearchPage.AGGREGATE) && k1n.m2.r0())) {
                    this.W.put("cashierParam", ppm.b.a(this.x.c().getContext()));
                }
                hashMap = new java.util.HashMap<>(this.W);
            } else {
                hashMap = new java.util.HashMap<>(this.W);
                if (this.v == com.yxcorp.plugin.search.SearchPage.COMMODITY) {
                    s2(hashMap);
                }
            }
            v2(hashMap);
            y2(hashMap);
            gkm.h o = gkm.h.k().o(Q2().mPerfSessionId);
            java.lang.String str = "";
            if (com.yxcorp.utility.TextUtils.x(Q2().mMajorKeyword)) {
                trim = "";
            } else {
                trim = Q2().mMajorKeyword.trim();
            }
            gkm.h j = o.j(trim);
            j.e(M2());
            j.q(k1n.n3.k(this.x));
            j.t(W2());
            gkm.h p = j.g(c3(this.Q)).h(P2()).p(U2());
            nlm.h hVar2 = this.x;
            int i = 0;
            if (hVar2 == null) {
                r = 0;
            } else {
                r = hVar2.r();
            }
            gkm.h w = p.w(r);
            w.r(L2());
            w.i(k3(hashMap));
            w.s(V2());
            gkm.h m = w.m(A2());
            nlm.h hVar3 = this.x;
            if (hVar3 != null) {
                str = hVar3.V();
            }
            m.n(str);
            nlm.h hVar4 = this.x;
            if (hVar4 == null) {
                U = -1;
            } else {
                U = hVar4.U();
            }
            m.l(U);
            nlm.h hVar5 = this.x;
            if (hVar5 == null) {
                a0 = null;
            } else {
                a0 = hVar5.a0();
            }
            m.v(a0);
            if (!com.yxcorp.utility.TextUtils.m(this.v.mTabType, "tag")) {
                i = -1;
            }
            m.x(i);
            f = m.u(b3).f(k1n.o4.m(hashMap));
        }
        java.util.Map<java.lang.String, java.lang.Object> d = f.d();
        y2(d);
        return d;
    }

    @z0.a
    public java.util.Map<java.lang.String, java.lang.Object> D2() {
        java.util.HashMap<java.lang.String, java.lang.Object> hashMap;
        java.lang.String trim;
        java.lang.String cursor;
        java.lang.String J;
        int r;
        int U;
        java.lang.String a0;
        gkm.h f;
        com.yxcorp.plugin.search.SearchPage searchPage;
        java.lang.Object apply = com.kwai.robust.PatchProxy.apply(this, com.yxcorp.plugin.search.http.f.class, "3");
        if (apply != com.kwai.robust.PatchProxyResult.class) {
            return (java.util.Map) apply;
        }
        java.lang.Object apply2 = com.kwai.robust.PatchProxy.apply(this, com.yxcorp.plugin.search.http.f.class, "4");
        if (apply2 != com.kwai.robust.PatchProxyResult.class) {
            f = (gkm.h) apply2;
        } else {
            new java.util.HashMap();
            int b3 = b3();
            if (this.W.isEmpty()) {
                java.util.Map<java.lang.String, java.lang.Object> K2 = K2(this.v);
                this.W = K2;
                com.yxcorp.plugin.search.SearchPage searchPage2 = this.v;
                com.yxcorp.plugin.search.SearchPage searchPage3 = com.yxcorp.plugin.search.SearchPage.COMMODITY;
                if (searchPage2 == searchPage3) {
                    s2(K2);
                }
                nlm.h hVar = this.x;
                if (hVar != null && hVar.c() != null && (((searchPage = this.v) == searchPage3 || searchPage == com.yxcorp.plugin.search.SearchPage.AGGREGATE) && k1n.m2.r0())) {
                    this.W.put("cashierParam", ppm.b.a(this.x.c().getContext()));
                }
                hashMap = new java.util.HashMap<>(this.W);
            } else {
                hashMap = new java.util.HashMap<>(this.W);
                if (this.v == com.yxcorp.plugin.search.SearchPage.COMMODITY) {
                    s2(hashMap);
                }
            }
            v2(hashMap);
            y2(hashMap);
            gkm.h o = gkm.h.k().o(Q2().mPerfSessionId);
            java.lang.String str = "";
            if (com.yxcorp.utility.TextUtils.x(Q2().mMajorKeyword)) {
                trim = "";
            } else {
                trim = Q2().mMajorKeyword.trim();
            }
            gkm.h j = o.j(trim);
            if (i()) {
                cursor = "";
            } else {
                cursor = ((com.yxcorp.plugin.search.response.SearchResultResponse) j0()).getCursor();
            }
            j.e(cursor);
            nlm.h hVar2 = this.x;
            if (hVar2 == null) {
                J = "";
            } else {
                J = com.yxcorp.utility.TextUtils.J(hVar2.L);
            }
            j.q(J);
            j.t(W2());
            gkm.h p = j.g(c3(this.Q)).h(P2()).p(U2());
            nlm.h hVar3 = this.x;
            int i = 0;
            if (hVar3 == null) {
                r = 0;
            } else {
                r = hVar3.r();
            }
            gkm.h w = p.w(r);
            w.r(L2());
            w.i(k3(hashMap));
            w.s(V2());
            gkm.h m = w.m(A2());
            nlm.h hVar4 = this.x;
            if (hVar4 != null) {
                str = hVar4.V();
            }
            m.n(str);
            nlm.h hVar5 = this.x;
            if (hVar5 == null) {
                U = -1;
            } else {
                U = hVar5.U();
            }
            m.l(U);
            nlm.h hVar6 = this.x;
            if (hVar6 == null) {
                a0 = null;
            } else {
                a0 = hVar6.a0();
            }
            m.v(a0);
            if (!com.yxcorp.utility.TextUtils.m(this.v.mTabType, "tag")) {
                i = -1;
            }
            m.x(i);
            f = m.u(b3).f(k1n.o4.m(hashMap));
        }
        java.util.Map<java.lang.String, java.lang.Object> d = f.d();
        y2(d);
        return d;
    }

    public java.lang.String V2() {
        boolean z;
        java.lang.Object apply = com.kwai.robust.PatchProxy.apply(this, com.yxcorp.plugin.search.http.f.class, "48");
        if (apply != com.kwai.robust.PatchProxyResult.class) {
            return (java.lang.String) apply;
        }
        nlm.h hVar = this.x;
        if (hVar == null) {
            return "";
        }
        com.yxcorp.plugin.search.SearchPage searchPage = this.v;
        boolean z2 = false;
        if (searchPage != com.yxcorp.plugin.search.SearchPage.COMMODITY && searchPage != com.yxcorp.plugin.search.SearchPage.COMMENT_AI_CONTINUE) {
            z = false;
        } else {
            z = true;
        }
        if (z && !com.yxcorp.utility.TextUtils.x(hVar.l())) {
            return this.x.l();
        }
        if (this.x.J().i()) {
            if ((this.x.J().k() && this.x.Z().c()) || this.x.q() == com.yxcorp.plugin.search.SearchSource.SEARCH_FILTER) {
                return "";
            }
            if (this.x.q() == com.yxcorp.plugin.search.SearchSource.SEARCH_RELATED_TAB) {
                return this.x.l();
            }
        }
        if (this.x.Q().n()) {
            if (k1n.n3.q(this.v) && this.x.Q().p() && this.x.Z().c()) {
                z2 = true;
            }
        } else {
            z2 = this.x.Z().c();
        }
        if (i() && z2) {
            return "";
        }
        return Q2().getRequestId();
    }

    @z0.a
    public io.reactivex.Observable<com.yxcorp.plugin.search.response.SearchResultResponse> s3() {
        java.util.Map<java.lang.String, java.lang.Object> C2;
        java.util.Map<java.lang.String, java.lang.Object> map;
        java.lang.Object apply = com.kwai.robust.PatchProxy.apply(this, com.yxcorp.plugin.search.http.f.class, "32");
        if (apply != com.kwai.robust.PatchProxyResult.class) {
            return (io.reactivex.Observable) apply;
        }
        if (k1n.m2.e0() && this.v == com.yxcorp.plugin.search.SearchPage.AGGREGATE) {
            java.lang.Object apply2 = com.kwai.robust.PatchProxy.apply(this, com.yxcorp.plugin.search.http.f.class, "39");
            if (apply2 != com.kwai.robust.PatchProxyResult.class) {
                map = (java.util.Map) apply2;
            } else {
                if (!m3()) {
                    C2 = D2();
                } else {
                    C2 = C2(Q2().mSearchKeywordParams.f);
                    if (i() && C2 != null) {
                        C2.remove("ussid");
                        C2.remove("pcursor");
                    }
                }
                map = C2;
            }
        } else {
            java.lang.Object apply3 = com.kwai.robust.PatchProxy.apply(this, com.yxcorp.plugin.search.http.f.class, "40");
            if (apply3 != com.kwai.robust.PatchProxyResult.class) {
                map = (java.util.Map) apply3;
            } else {
                if (!m3()) {
                    C2 = B2();
                } else {
                    C2 = C2(Q2().mSearchKeywordParams.f);
                    if (i() && C2 != null) {
                        C2.remove("ussid");
                        C2.remove("pcursor");
                    }
                }
                map = C2;
            }
        }
        if (!map.containsKey("ussid") && !com.kwai.robust.PatchProxy.applyVoid(this, com.yxcorp.plugin.search.http.f.class, "41") && this.x != null) {
            com.yxcorp.plugin.search.result.SearchKeywordContext Q2 = Q2();
            com.yxcorp.plugin.search.SearchSource q = this.x.q();
            if (q != null && Q2 != null) {
                com.yxcorp.plugin.search.utils.a.b bVar = new com.yxcorp.plugin.search.utils.a.b();
                bVar.a = Q2.mClientSearchSessionId;
                bVar.e = Q2.mMajorKeyword;
                bVar.g = com.yxcorp.plugin.search.utils.a.b(this.v);
                bVar.b = q.mSourceName;
                bVar.c = P2();
                bVar.d = this.x.O();
                com.yxcorp.plugin.search.utils.a.c(bVar);
            }
        }
        final java.lang.String str = this.X;
        io.reactivex.Observable<com.yxcorp.plugin.search.response.SearchResultResponse> t3 = t3(map);
        if (com.yxcorp.utility.TextUtils.x(str)) {
            return t3;
        }
        return t3.filter(new yen.r() { // from class: ppm.j
            public final boolean test(java.lang.Object obj) {
                com.yxcorp.plugin.search.result.fragment.SearchResultFragment a3;
                boolean z;
                boolean z2;
                boolean z3;
                com.yxcorp.plugin.search.http.f fVar = com.yxcorp.plugin.search.http.f.this;
                java.lang.String str2 = str;
                java.util.Objects.requireNonNull(fVar);
                java.lang.Object applyOneRefs = com.kwai.robust.PatchProxy.applyOneRefs(str2, fVar, com.yxcorp.plugin.search.http.f.class, "34");
                if (applyOneRefs != com.kwai.robust.PatchProxyResult.class) {
                    return ((java.lang.Boolean) applyOneRefs).booleanValue();
                }
                if (com.yxcorp.utility.TextUtils.x(str2) || (a3 = fVar.a3()) == null) {
                    return true;
                }
                java.lang.Object applyOneRefs2 = com.kwai.robust.PatchProxy.applyOneRefs(str2, a3, com.yxcorp.plugin.search.result.fragment.SearchResultFragment.class, "48");
                if (applyOneRefs2 != com.kwai.robust.PatchProxyResult.class) {
                    z = ((java.lang.Boolean) applyOneRefs2).booleanValue();
                } else {
                    tzm.c cVar = a3.r0;
                    if (cVar != null) {
                        java.lang.Object applyOneRefs3 = com.kwai.robust.PatchProxy.applyOneRefs(str2, cVar, tzm.c.class, "13");
                        if (applyOneRefs3 != com.kwai.robust.PatchProxyResult.class) {
                            z3 = ((java.lang.Boolean) applyOneRefs3).booleanValue();
                        } else {
                            if (str2 != null && str2.length() != 0) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                            if (!z2 && kotlin.jvm.internal.a.g(cVar.z.c(), str2)) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                        }
                        if (z3) {
                            z = true;
                        }
                    }
                    z = false;
                }
                if (z) {
                    return true;
                }
                return false;
            }
        }).doOnNext(new yen.g() { // from class: ppm.i
            public final void accept(java.lang.Object obj) {
                com.yxcorp.plugin.search.http.f.this.o3(str, true);
            }
        }).doOnError(new yen.g() { // from class: com.yxcorp.plugin.search.http.e
            public final void accept(java.lang.Object obj) {
                final com.yxcorp.plugin.search.http.f fVar = com.yxcorp.plugin.search.http.f.this;
                final java.lang.String str2 = str;
                java.util.Objects.requireNonNull(fVar);
                final boolean z = false;
                if (!com.kwai.robust.PatchProxy.applyVoidObjectBoolean(com.yxcorp.plugin.search.http.f.class, "36", fVar, str2, false)) {
                    if (k1n.v.e()) {
                        fVar.o3(str2, false);
                    } else {
                        k1n.v.g(new java.lang.Runnable() { // from class: ppm.l
                            @Override // java.lang.Runnable
                            public final void run() {
                                com.yxcorp.plugin.search.http.f.this.o3(str2, z);
                            }
                        });
                    }
                }
            }
        });
    }

    public void B3(java.lang.String str) {
        this.B = str;
    }

    public void C3(boolean z) {
        this.D = z;
    }

    public void D3(T t) {
        this.A = t;
    }

    public void E3(dpk.o0.a<T> aVar) {
        if (com.kwai.robust.PatchProxy.applyVoidOneRefs(aVar, this, com.yxcorp.plugin.search.http.f.class, "52")) {
            return;
        }
        super/*dpk.o0*/.W1(aVar);
        if (this.U == null && aVar != null) {
            this.U = (T) aVar.a();
        }
    }

    public int R2(java.lang.Object obj) {
        java.lang.Object applyOneRefs = com.kwai.robust.PatchProxy.applyOneRefs(obj, this, com.yxcorp.plugin.search.http.f.class, "54");
        if (applyOneRefs != com.kwai.robust.PatchProxyResult.class) {
            return ((java.lang.Number) applyOneRefs).intValue();
        }
        try {
            if (obj instanceof java.lang.String) {
                java.lang.String str = (java.lang.String) obj;
                if (!com.yxcorp.utility.TextUtils.x(str)) {
                    return java.lang.Integer.parseInt(str);
                }
            }
        } catch (java.lang.Exception unused) {
        }
        return 0;
    }

    public com.yxcorp.plugin.search.entity.SearchItem X2(int i) {
        java.lang.Object applyInt = com.kwai.robust.PatchProxy.applyInt(com.yxcorp.plugin.search.http.f.class, "53", this, i);
        if (applyInt != com.kwai.robust.PatchProxyResult.class) {
            return (com.yxcorp.plugin.search.entity.SearchItem) applyInt;
        }
        if (i < ((dpk.a) this).b.size() && i >= 0) {
            return (com.yxcorp.plugin.search.entity.SearchItem) ((dpk.a) this).b.get(i);
        }
        return null;
    }

    public int Y2(com.yxcorp.plugin.search.entity.SearchItem searchItem) {
        java.lang.Object applyOneRefs = com.kwai.robust.PatchProxy.applyOneRefs(searchItem, this, com.yxcorp.plugin.search.http.f.class, "55");
        if (applyOneRefs != com.kwai.robust.PatchProxyResult.class) {
            return ((java.lang.Number) applyOneRefs).intValue();
        }
        return getItems().indexOf(searchItem);
    }

    public int c3(boolean z) {
        java.lang.Object applyBoolean = com.kwai.robust.PatchProxy.applyBoolean(com.yxcorp.plugin.search.http.f.class, "47", this, z);
        if (applyBoolean != com.kwai.robust.PatchProxyResult.class) {
            return ((java.lang.Number) applyBoolean).intValue();
        }
        nlm.h hVar = this.x;
        if (hVar != null && hVar.q() != com.yxcorp.plugin.search.SearchSource.UNKNOWN) {
            return this.x.d();
        }
        return 0;
    }

    public boolean l3(com.yxcorp.plugin.search.entity.SearchItem searchItem) {
        com.yxcorp.plugin.search.entity.SearchItem.SearchItemType searchItemType = searchItem.mItemType;
        if (searchItemType != com.yxcorp.plugin.search.entity.SearchItem.SearchItemType.PHOTO && searchItemType != com.yxcorp.plugin.search.entity.SearchItem.SearchItemType.LIVE_STREAM && searchItemType != com.yxcorp.plugin.search.entity.SearchItem.SearchItemType.RELATION_SEARCH && searchItemType != com.yxcorp.plugin.search.entity.SearchItem.SearchItemType.TYPE_COLLECTION && searchItemType != com.yxcorp.plugin.search.entity.SearchItem.SearchItemType.TYPE_SEARCH_COLLECTION_NEW) {
            return false;
        }
        return true;
    }

    public void y2(java.util.Map<java.lang.String, java.lang.Object> map) {
        this.X = null;
    }

    public void A3(T t) {
        int i;
        final bgg.j.b.a aVar;
        if (com.kwai.robust.PatchProxy.applyVoidOneRefs(t, this, com.yxcorp.plugin.search.http.f.class, "74")) {
            return;
        }
        long a = com.kwai.sdk.switchconfig.a.E().a("adSearchSplitLoadMode", 0L);
        if (a == 0) {
            return;
        }
        java.util.List<com.yxcorp.plugin.search.entity.SearchItem> list = t.mNormalItems;
        if (!o5n.t.f(list)) {
            java.util.Iterator<com.yxcorp.plugin.search.entity.SearchItem> it = list.iterator();
            i = 0;
            while (it.hasNext()) {
                if (it.next().isAd()) {
                    i++;
                }
            }
        } else {
            i = 0;
        }
        boolean isInstalled = f6n.d.b(-1281240646).isInstalled("commercial_search");
        com.yxcorp.gifshow.commercial.model.KCMonitorMsgParam.EventType.a aVar2 = com.yxcorp.gifshow.commercial.model.KCMonitorMsgParam.EventType.a.b;
        final com.yxcorp.gifshow.commercial.model.KCMonitorMsgParam kCMonitorMsgParam = new com.yxcorp.gifshow.commercial.model.KCMonitorMsgParam();
        kCMonitorMsgParam.a(java.lang.Integer.valueOf(i));
        kCMonitorMsgParam.f("commercial_search");
        kCMonitorMsgParam.e(java.lang.Integer.valueOf(isInstalled ? 1 : 0));
        kCMonitorMsgParam.c(aVar2);
        kCMonitorMsgParam.d(java.lang.Long.valueOf(a));
        if (isInstalled) {
            aVar = bgg.j.b.a.b;
        } else {
            aVar = bgg.j.b.b.b;
        }
        boolean booleanValue = com.kwai.sdk.switchconfig.a.E().getBooleanValue("needAdSearchReportInWorkerThread", true);
        com.kuaishou.commercial.log.j.g("SearchResultPageList", "adSwitch: " + booleanValue, new java.lang.Object[0]);
        if (booleanValue) {
            com.kwai.async.a.b(new java.lang.Runnable() { // from class: ppm.k
                @Override // java.lang.Runnable
                public final void run() {
                    com.yxcorp.plugin.search.http.f.z3(aVar, kCMonitorMsgParam);
                }
            }, "dqn0zzdqsr/rmwhko0tgbtdj/juvq0TgbtdjSgtwmvQchgMktv", "sgqqsvDqnoftdkbnNqokuqs");
        } else {
            z3(aVar, kCMonitorMsgParam);
        }
    }

    public java.util.Map<java.lang.String, java.lang.Object> C2(java.util.Map<java.lang.String, java.lang.Object> map) {
        java.lang.String cursor;
        boolean z;
        java.lang.Object applyOneRefs = com.kwai.robust.PatchProxy.applyOneRefs(map, this, com.yxcorp.plugin.search.http.f.class, "15");
        if (applyOneRefs != com.kwai.robust.PatchProxyResult.class) {
            return (java.util.Map) applyOneRefs;
        }
        java.lang.Object obj = map.get("fromPage");
        java.util.Map<java.lang.String, java.lang.Object> n = k1n.o4.n(this.x, this.w.mFirstPageHasSelectedInterest, this.v);
        if (n != null) {
            n.put("client_search_session_id", J2(this.x, i()));
        }
        y2(n);
        gkm.h k = gkm.h.k();
        if (i()) {
            cursor = "";
        } else {
            cursor = ((com.yxcorp.plugin.search.response.SearchResultResponse) j0()).getCursor();
        }
        k.e(cursor);
        k.t(W2());
        gkm.h p = k.g(c3(this.Q)).p(U2());
        p.r(L2());
        int i = 0;
        if (i() || o5n.t.f(((com.yxcorp.plugin.search.response.SearchResultResponse) j0()).mRecoItems)) {
            z = false;
        } else {
            z = true;
        }
        p.i(z);
        if (!com.yxcorp.utility.TextUtils.m(this.v.mTabType, "tag")) {
            i = -1;
        }
        p.x(i);
        java.util.Map<java.lang.String, java.lang.Object> d = p.f(k1n.o4.m(n)).d();
        if (obj != null) {
            d.put("fromPage", obj);
        }
        map.putAll(d);
        y2(map);
        return map;
    }

    public boolean F3(com.yxcorp.plugin.search.entity.kbox.KBoxItem kBoxItem) {
        java.lang.Object applyOneRefs = com.kwai.robust.PatchProxy.applyOneRefs(kBoxItem, this, com.yxcorp.plugin.search.http.f.class, "61");
        if (applyOneRefs != com.kwai.robust.PatchProxyResult.class) {
            return ((java.lang.Boolean) applyOneRefs).booleanValue();
        }
        if (kBoxItem.mParseStatus != 1) {
            return true;
        }
        if (!k1n.m2.q0(true)) {
            while (kBoxItem.mParseStatus == 1) {
            }
            return true;
        }
        if (!kBoxItem.awaitParseFinished(8L) && kBoxItem.mParseStatus == 1) {
            kBoxItem.awaitParseFinished(0L);
        }
        return true;
    }

    public void G2(@z0.a com.yxcorp.plugin.search.response.SearchResultResponse searchResultResponse) {
        boolean z;
        com.yxcorp.plugin.search.kbox.atmosphere.SearchAtmosphereData searchAtmosphereData;
        if (com.kwai.robust.PatchProxy.applyVoidOneRefs(searchResultResponse, this, com.yxcorp.plugin.search.http.f.class, "26")) {
            return;
        }
        boolean z2 = !o5n.t.f(searchResultResponse.mSubTabItems);
        com.yxcorp.plugin.search.response.SearchResultExtParams searchResultExtParams = searchResultResponse.mExtParams;
        if (searchResultExtParams != null && (searchAtmosphereData = searchResultExtParams.mAtmosphereData) != null && searchAtmosphereData.b()) {
            z = true;
        } else {
            z = false;
        }
        if (z2) {
            int i = 0;
            while (i < searchResultResponse.mSubTabItems.size()) {
                com.yxcorp.plugin.search.result.SubTabItem subTabItem = searchResultResponse.mSubTabItems.get(i);
                i++;
                subTabItem.mPosition = i;
                subTabItem.mSessionId = searchResultResponse.mUssid;
                subTabItem.mRequestId = searchResultResponse.mRequestId;
                if (z) {
                    subTabItem.mIsGoodsStyle = true;
                }
            }
            if (this.x != null) {
                if (searchResultResponse.mSubTabItems.get(1).mHasAnchor) {
                    this.x.u0(searchResultResponse.mSubTabItems.get(1));
                } else {
                    this.x.u0(searchResultResponse.mSubTabItems.get(0));
                }
            }
        }
    }

    public java.lang.String I2(T t) {
        java.lang.String serverResultType;
        java.lang.Object applyOneRefs = com.kwai.robust.PatchProxy.applyOneRefs(t, this, com.yxcorp.plugin.search.http.f.class, "27");
        if (applyOneRefs != com.kwai.robust.PatchProxyResult.class) {
            return (java.lang.String) applyOneRefs;
        }
        java.lang.Object applyOneRefs2 = com.kwai.robust.PatchProxy.applyOneRefs(t, this, com.yxcorp.plugin.search.http.f.class, "28");
        if (applyOneRefs2 != com.kwai.robust.PatchProxyResult.class) {
            serverResultType = (java.lang.String) applyOneRefs2;
        } else {
            serverResultType = t.getServerResultType();
        }
        if (!com.yxcorp.utility.TextUtils.x(serverResultType)) {
            return serverResultType;
        }
        int N2 = N2(t);
        if (N2 == 0) {
            return "NONE";
        }
        if (N2 <= 5) {
            return "LESS";
        }
        return "NORMAL";
    }

    public java.util.Map<java.lang.String, java.lang.Object> K2(com.yxcorp.plugin.search.SearchPage searchPage) {
        java.lang.Object applyOneRefs = com.kwai.robust.PatchProxy.applyOneRefs(searchPage, this, com.yxcorp.plugin.search.http.f.class, "12");
        if (applyOneRefs != com.kwai.robust.PatchProxyResult.class) {
            return (java.util.Map) applyOneRefs;
        }
        java.util.Map<java.lang.String, java.lang.Object> n = k1n.o4.n(this.x, this.w.mFirstPageHasSelectedInterest, searchPage);
        if (n != null) {
            n.put("client_search_session_id", J2(this.x, i()));
        }
        if (n == null) {
            return new java.util.HashMap();
        }
        return n;
    }

    public void U1(@z0.a java.lang.Throwable th) {
        int i;
        if (com.kwai.robust.PatchProxy.applyVoidOneRefs(th, this, com.yxcorp.plugin.search.http.f.class, "1")) {
            return;
        }
        boolean h3 = h3();
        boolean i2 = i();
        super/*dpk.o0*/.U1(th);
        boolean z = false;
        if (i2) {
            n3(false);
        }
        tmm.a.d(1, com.yxcorp.plugin.search.error.SearchErrorTag.SEARCH_NEW_ERROE.getTag(), th);
        fq9.b.b("SearchResultPageList", "onError: " + th);
        if (th instanceof com.yxcorp.retrofit.model.KwaiException) {
            i = ((com.yxcorp.retrofit.model.KwaiException) th).mErrorCode;
        } else {
            i = 0;
        }
        if (com.yxcorp.utility.SystemUtil.J() || qy9.a.a().isTestChannel()) {
            z = true;
        }
        if (!qy9.a.d() && z && i != 180017) {
            if (!h3) {
                throw new java.lang.IllegalArgumentException(th.getMessage() + "测试信息验证", th);
            }
            return;
        }
        ptm.d.c("SearchPageList", getClass().getName() + " throwable :" + th, "", null, !h3);
    }

    @android.annotation.SuppressLint({"RxJavaEmptyErrorConsumer"})
    public void W1(dpk.o0.a<T> aVar) {
        if (com.kwai.robust.PatchProxy.applyVoidOneRefs(aVar, this, com.yxcorp.plugin.search.http.f.class, "50")) {
            return;
        }
        boolean i = i();
        fq9.b.b("SearchResultPageList", "onLoadCompleted: " + aVar);
        if (this.v == com.yxcorp.plugin.search.SearchPage.AGGREGATE && i() && !com.yxcorp.utility.TextUtils.m(this.v.mCreatedPageName, "SEARCH_PICTURE")) {
            if (aVar != null && aVar.a() != null && !((com.yxcorp.plugin.search.response.SearchResultResponse) aVar.a()).isChunkCode()) {
                fq9.b.b("SearchResultPageList", "onLoadCompleted: dispose mWaitDisposable");
                dsl.nf.a(this.Y);
            }
            fq9.b.b("SearchResultPageList", "onLoadCompleted: isSearchResultLogicOpt");
            E3(aVar);
        } else {
            E3(aVar);
        }
        if (i) {
            n3(true);
        }
        this.y = false;
    }

    public void g3(com.yxcorp.plugin.search.response.SearchResultResponse searchResultResponse) {
        com.yxcorp.plugin.search.response.SearchResultExtParams searchResultExtParams;
        boolean z;
        com.yxcorp.plugin.search.result.LayoutStyle layoutStyle;
        if (!com.kwai.robust.PatchProxy.applyVoidOneRefs(searchResultResponse, this, com.yxcorp.plugin.search.http.f.class, "70") && i() && searchResultResponse != null && (searchResultExtParams = searchResultResponse.mExtParams) != null && this.x != null) {
            com.yxcorp.plugin.search.response.Layout layout = new com.yxcorp.plugin.search.response.Layout();
            if (!hea.d.z() && !searchResultExtParams.mLayoutLandscape && !searchResultExtParams.mHashTagSingle) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                layoutStyle = com.yxcorp.plugin.search.result.LayoutStyle.FLOW;
            } else {
                layoutStyle = com.yxcorp.plugin.search.result.LayoutStyle.DOUBLE;
            }
            layout.mLayoutStyle = layoutStyle;
            rvm.g.d(this.x.c(), layout);
        }
    }

    public boolean k3(java.util.HashMap<java.lang.String, java.lang.Object> hashMap) {
        boolean z;
        nlm.h hVar;
        java.lang.Object applyOneRefs = com.kwai.robust.PatchProxy.applyOneRefs(hashMap, this, com.yxcorp.plugin.search.http.f.class, "16");
        if (applyOneRefs != com.kwai.robust.PatchProxyResult.class) {
            return ((java.lang.Boolean) applyOneRefs).booleanValue();
        }
        if (!i() && !this.z && !o5n.t.f(((com.yxcorp.plugin.search.response.SearchResultResponse) j0()).mRecoItems)) {
            return true;
        }
        java.lang.Object applyOneRefs2 = com.kwai.robust.PatchProxy.applyOneRefs(hashMap, this, com.yxcorp.plugin.search.http.f.class, "14");
        if (applyOneRefs2 != com.kwai.robust.PatchProxyResult.class) {
            z = ((java.lang.Boolean) applyOneRefs2).booleanValue();
        } else if (hashMap != null && hashMap.containsKey("filterType") && (hVar = this.x) != null && hVar.c() != null && com.yxcorp.plugin.search.entity.SearchFilter.isLocationLive(java.lang.String.valueOf(hashMap.get("filterType"))) && !dsl.ea.a(this.x.c().getContext())) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return true;
        }
        return false;
    }

    public final void n3(boolean z) {
        nlm.h hVar;
        if (!com.kwai.robust.PatchProxy.applyVoidBoolean(com.yxcorp.plugin.search.http.f.class, "51", this, z) && (hVar = this.x) != null && hVar.q() != null) {
            com.yxcorp.plugin.search.result.fragment.SearchResultFragment c = this.x.c();
            if (!(c instanceof com.yxcorp.plugin.search.result.fragment.SearchResultFragment)) {
                return;
            }
            com.yxcorp.plugin.search.halfscreen.j.f(c.sr(), Q2(), this.x.q().mSourceName, z);
        }
    }

    public void s2(java.util.Map<java.lang.String, java.lang.Object> map) {
        nlm.h hVar;
        java.lang.String b;
        if (!com.kwai.robust.PatchProxy.applyVoidOneRefs(map, this, com.yxcorp.plugin.search.http.f.class, "46") && (hVar = this.x) != null && map != null) {
            if (k1n.n3.p(hVar.c())) {
                map.put("blockCouponFlag", java.lang.Boolean.TRUE);
            }
            if (!i() && j0() != null && ((com.yxcorp.plugin.search.response.SearchResultResponse) j0()).mExtParams == null && k1n.m2.K()) {
                mfm.b S = this.x.S();
                java.util.Objects.requireNonNull(S);
                java.lang.Object apply = com.kwai.robust.PatchProxy.apply(S, mfm.b.class, "5");
                java.lang.String str = "";
                if (apply != com.kwai.robust.PatchProxyResult.class) {
                    b = (java.lang.String) apply;
                } else if (!k1n.m2.K()) {
                    b = "";
                } else {
                    b = S.b(S.a);
                }
                map.put("exposureGoodsIds", b);
                mfm.b S2 = this.x.S();
                java.util.Objects.requireNonNull(S2);
                java.lang.Object apply2 = com.kwai.robust.PatchProxy.apply(S2, mfm.b.class, "6");
                if (apply2 != com.kwai.robust.PatchProxyResult.class) {
                    str = (java.lang.String) apply2;
                } else if (k1n.m2.K()) {
                    str = S2.b(S2.b);
                }
                map.put("clickedGoodsIds", str);
            }
        }
    }

    public void v2(java.util.Map<java.lang.String, java.lang.Object> map) {
        nlm.h hVar;
        if (!com.kwai.robust.PatchProxy.applyVoidOneRefs(map, this, com.yxcorp.plugin.search.http.f.class, "8") && (hVar = this.x) != null && map != null) {
            if (!o5n.t.f(hVar.Y())) {
                w2(map);
            }
            u2(map);
            com.yxcorp.plugin.search.d s = k1n.o4.s(this.x);
            com.yxcorp.plugin.search.SearchPage searchPage = this.v;
            if (!com.kwai.robust.PatchProxy.applyVoidThreeRefs(s, searchPage, map, (java.lang.Object) null, k1n.o4.class, "2")) {
                java.lang.String H = k1n.o4.H(s, searchPage);
                if (!com.yxcorp.utility.TextUtils.x(H)) {
                    map.put("screen_type", H);
                }
            }
            if (this.v == com.yxcorp.plugin.search.SearchPage.AGGREGATE) {
                if (!com.yxcorp.utility.TextUtils.x(this.x.T)) {
                    map.put("fromPageCategory", this.x.T);
                    this.x.T = "";
                } else {
                    map.remove("fromPageCategory");
                }
            }
        }
    }

    public void v3(com.yxcorp.plugin.search.response.SearchResultResponse searchResultResponse) {
        boolean z;
        if (!com.kwai.robust.PatchProxy.applyVoidOneRefs(searchResultResponse, this, com.yxcorp.plugin.search.http.f.class, "18") && i()) {
            com.yxcorp.plugin.search.result.RelatedGoodsQueryTab relatedGoodsQueryTab = searchResultResponse.mRelatedGoodsQueryTab;
            if (relatedGoodsQueryTab != null && !o5n.t.f(relatedGoodsQueryTab.mGroupItems)) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                java.util.List<com.yxcorp.plugin.search.result.RelatedGoodsGroupItem> list = searchResultResponse.mRelatedGoodsQueryTab.mGroupItems;
                for (int i = 0; i < list.size(); i++) {
                    com.yxcorp.plugin.search.result.RelatedGoodsGroupItem relatedGoodsGroupItem = list.get(i);
                    if (!o5n.t.f(relatedGoodsGroupItem.mGoodsQueryItems)) {
                        relatedGoodsGroupItem.mRank = i;
                        relatedGoodsGroupItem.mSessionId = searchResultResponse.mUssid;
                        relatedGoodsGroupItem.mRequestId = searchResultResponse.mRequestId;
                        for (int i2 = 0; i2 < relatedGoodsGroupItem.mGoodsQueryItems.size(); i2++) {
                            com.yxcorp.plugin.search.result.widget.RelatedGoodsQueryItem relatedGoodsQueryItem = relatedGoodsGroupItem.mGoodsQueryItems.get(i2);
                            relatedGoodsQueryItem.mPriceType = relatedGoodsGroupItem.mPriceType;
                            relatedGoodsQueryItem.mRank = i2;
                            relatedGoodsQueryItem.mSessionId = searchResultResponse.mUssid;
                            relatedGoodsQueryItem.mRequestId = searchResultResponse.mRequestId;
                            relatedGoodsQueryItem.mGroupName = relatedGoodsGroupItem.mGroupName;
                            relatedGoodsQueryItem.mGroupRank = i;
                        }
                        if (i < list.size() - 1) {
                            com.yxcorp.plugin.search.result.widget.RelatedGoodsQueryItem relatedGoodsQueryItem2 = new com.yxcorp.plugin.search.result.widget.RelatedGoodsQueryItem();
                            relatedGoodsQueryItem2.mIsLoadMore = true;
                            relatedGoodsGroupItem.mGoodsQueryItems.add(relatedGoodsQueryItem2);
                        }
                    }
                }
            }
        }
    }

    public void x3(com.yxcorp.plugin.search.response.SearchResultResponse searchResultResponse) {
        com.yxcorp.plugin.search.response.SearchResultExtParams searchResultExtParams;
        com.yxcorp.plugin.search.response.SearchFeedBackItem searchFeedBackItem;
        com.yxcorp.plugin.search.entity.SearchItem searchItem;
        nlm.h hVar;
        if (!com.kwai.robust.PatchProxy.applyVoidOneRefs(searchResultResponse, this, com.yxcorp.plugin.search.http.f.class, "77") && searchResultResponse != null && (searchResultExtParams = searchResultResponse.mExtParams) != null && !o5n.t.f(searchResultExtParams.mFeedbackItems) && (searchItem = (searchFeedBackItem = searchResultResponse.mExtParams.mFeedbackItems.get(0)).mFeedBackItem) != null && !o5n.t.f(searchResultResponse.mNormalItems)) {
            searchItem.mFeedbackBizId = searchFeedBackItem.mFeedbackBizId;
            searchItem.mIsWeakFeedBackItem = true;
            searchItem.mIsSingleColumnMode = searchFeedBackItem.isSingleType();
            com.yxcorp.plugin.search.response.SearchFeedBackItem.StrategyParams strategyParams = searchFeedBackItem.mStrategyParams;
            if (strategyParams != null && (hVar = this.x) != null) {
                searchItem.mInsertWeakFeedBackPos = strategyParams.mPos;
                hVar.Q = searchItem;
            }
            java.util.List<com.yxcorp.plugin.search.entity.SearchItem> list = searchResultResponse.mNormalItems;
            list.add(list.size(), searchItem);
        }
    }

    @z0.a
    public io.reactivex.Observable<com.yxcorp.plugin.search.response.SearchResultResponse> t3(@z0.a java.util.Map<java.lang.String, java.lang.Object> map) {
        com.yxcorp.plugin.search.SearchPage searchPage;
        com.yxcorp.plugin.search.SearchPage searchPage2;
        com.yxcorp.gifshow.plugin.impl.search.SearchMode searchMode;
        boolean booleanValue;
        java.lang.Object applyOneRefs = com.kwai.robust.PatchProxy.applyOneRefs(map, this, com.yxcorp.plugin.search.http.f.class, "37");
        if (applyOneRefs != com.kwai.robust.PatchProxyResult.class) {
            return (io.reactivex.Observable) applyOneRefs;
        }
        if (this.v.isHashTagDetailPath()) {
            return gkm.w.g(map);
        }
        if (m3()) {
            java.lang.Object applyOneRefs2 = com.kwai.robust.PatchProxy.applyOneRefs(map, this, com.yxcorp.plugin.search.http.f.class, "38");
            if (applyOneRefs2 != com.kwai.robust.PatchProxyResult.class) {
                return (io.reactivex.Observable) applyOneRefs2;
            }
            com.yxcorp.gifshow.plugin.impl.search.SearchKeywordParams searchKeywordParams = Q2().mSearchKeywordParams;
            java.lang.String str = searchKeywordParams.c;
            k1n.h3.d(str, map);
            if (searchKeywordParams.g == com.yxcorp.gifshow.plugin.impl.search.SearchMode.GOODS_IMAGE) {
                vp.x<java.lang.Boolean> xVar = k1n.m2.a;
                java.lang.Object apply = com.kwai.robust.PatchProxy.apply((java.lang.Object) null, k1n.m2.class, "80");
                if (apply != com.kwai.robust.PatchProxyResult.class) {
                    booleanValue = ((java.lang.Boolean) apply).booleanValue();
                } else {
                    booleanValue = com.kwai.sdk.switchconfig.a.E().getBooleanValue("enableUseNewGoodsCameraPath", false);
                }
                if (booleanValue) {
                    return gkm.w.c(str, map);
                }
            }
            if (com.kwai.sdk.switchconfig.a.E().getBooleanValue("enableUseNewGoodsFrameScanPathUpdate", false) && "goods".equals(str) && ((searchMode = searchKeywordParams.g) == com.yxcorp.gifshow.plugin.impl.search.SearchMode.VERTICAL_TAB || searchMode == com.yxcorp.gifshow.plugin.impl.search.SearchMode.PHOTO_PICTURE)) {
                return gkm.w.c(str, map);
            }
            java.lang.Object applyTwoRefs = com.kwai.robust.PatchProxy.applyTwoRefs(str, map, (java.lang.Object) null, gkm.w.class, "15");
            if (applyTwoRefs != com.kwai.robust.PatchProxyResult.class) {
                return (io.reactivex.Observable) applyTwoRefs;
            }
            return gkm.w.b().s(str, map).map(new h4n.e());
        }
        if ((ofm.a.d() && ((searchPage2 = this.v) == com.yxcorp.plugin.search.SearchPage.SHOP || searchPage2 == com.yxcorp.plugin.search.SearchPage.COMMODITY)) || (searchPage = this.v) == com.yxcorp.plugin.search.SearchPage.GOOD_FIRST) {
            k1n.h3.d("app/square/search/goods", map);
            return ((com.yxcorp.plugin.search.api.MerchantSearchResultApiService) i6n.b.b(741025535)).merchantSearchResult(map).map(new h4n.e());
        }
        java.lang.String requestPath = searchPage.getRequestPath();
        com.yxcorp.plugin.search.SearchPage searchPage3 = this.v;
        com.yxcorp.plugin.search.SearchPage searchPage4 = com.yxcorp.plugin.search.SearchPage.ACTIVITY;
        if (searchPage3 == searchPage4) {
            requestPath = com.yxcorp.plugin.search.SearchPage.AGGREGATE.getRequestPath();
        } else if (searchPage3 == com.yxcorp.plugin.search.SearchPage.NEWEST) {
            requestPath = com.yxcorp.plugin.search.SearchPage.PHOTO.getRequestPath();
        } else if (searchPage3 == com.yxcorp.plugin.search.SearchPage.SHOP) {
            requestPath = com.yxcorp.plugin.search.SearchPage.COMMODITY.getRequestPath();
        }
        com.yxcorp.plugin.search.SearchPage searchPage5 = this.v;
        if (searchPage5 == searchPage4 || searchPage5 == com.yxcorp.plugin.search.SearchPage.SHOP) {
            k1n.h3.d(requestPath, map);
        }
        return gkm.w.f(requestPath, map);
    }

    public final void o3(java.lang.String str, boolean z) {
        com.yxcorp.plugin.search.result.fragment.SearchResultFragment a3;
        if (!com.kwai.robust.PatchProxy.applyVoidObjectBoolean(com.yxcorp.plugin.search.http.f.class, "35", this, str, z) && (a3 = a3()) != null) {
            a3.es(str, z);
        }
    }

    public static void z3(bgg.j.b bVar, com.yxcorp.gifshow.commercial.model.KCMonitorMsgParam kCMonitorMsgParam) {
        if (com.kwai.robust.PatchProxy.applyVoidTwoRefs(bVar, kCMonitorMsgParam, (java.lang.Object) null, com.yxcorp.plugin.search.http.f.class, "75")) {
            return;
        }
        f6n.d.b(1406878439).Ue("ks_split_load_status", bVar, kCMonitorMsgParam);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public f(nlm.h r5, @z0.a com.yxcorp.plugin.search.SearchPage r6) {
        /*
            r4 = this;
            r0 = 0
            if (r5 != 0) goto L5
        L3:
            r1 = 0
            goto L2a
        L5:
            java.lang.Class<nlm.a> r1 = nlm.a.class
            java.lang.String r2 = "7"
            java.lang.Object r1 = com.kwai.robust.PatchProxy.apply(r5, r1, r2)
            java.lang.Class<com.kwai.robust.PatchProxyResult> r2 = com.kwai.robust.PatchProxyResult.class
            if (r1 == r2) goto L18
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            goto L2a
        L18:
            com.yxcorp.gifshow.recycler.fragment.TabHostFragment r1 = r5.c
            if (r1 != 0) goto L26
            com.yxcorp.gifshow.recycler.fragment.RecyclerFragment<T> r1 = r5.b
            if (r1 != 0) goto L21
            goto L3
        L21:
            int r1 = r1.getPage()
            goto L2a
        L26:
            int r1 = r1.getPage()
        L2a:
            r2 = 1
            r4.<init>(r2, r1)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r4.t = r1
            r1 = -1
            r4.u = r1
            com.yxcorp.plugin.search.result.SearchKeywordContext r3 = com.yxcorp.plugin.search.result.SearchKeywordContext.EMPTY_SEARCH_CONTEXT
            r4.w = r3
            java.lang.String r3 = "NORMAL"
            r4.F = r3
            r4.J = r1
            r4.K = r1
            r4.L = r1
            r4.M = r1
            androidx.collection.ArrayMap r1 = new androidx.collection.ArrayMap
            r1.<init>()
            r4.R = r1
            r4.S = r0
            r4.T = r0
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r4.W = r1
            r4.x = r5
            r4.v = r6
            com.yxcorp.plugin.search.SearchPage r5 = com.yxcorp.plugin.search.SearchPage.AGGREGATE
            if (r6 != r5) goto L63
            r0 = 1
        L63:
            r4.y = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yxcorp.plugin.search.http.f.<init>(nlm.h, com.yxcorp.plugin.search.SearchPage):void");
    }

    public static java.lang.String J2(nlm.h hVar, boolean z) {
        com.yxcorp.plugin.search.result.SearchKeywordContext f;
        java.lang.Object applyObjectBoolean = com.kwai.robust.PatchProxy.applyObjectBoolean(com.yxcorp.plugin.search.http.f.class, "9", (java.lang.Object) null, hVar, z);
        if (applyObjectBoolean != com.kwai.robust.PatchProxyResult.class) {
            return (java.lang.String) applyObjectBoolean;
        }
        if (hVar == null || (f = hVar.f()) == null) {
            return null;
        }
        if (!com.yxcorp.utility.TextUtils.x(f.mClientSearchSessionId) && !z) {
            return f.mClientSearchSessionId;
        }
        com.yxcorp.plugin.search.SearchSource q = hVar.q();
        if (q == null) {
            return null;
        }
        java.lang.String a = com.yxcorp.plugin.search.utils.a.a(q.mSearchFrom, f.mMajorKeyword);
        com.yxcorp.plugin.search.result.SearchKeywordContext f2 = hVar.f();
        if (f2 != null) {
            f2.mClientSearchSessionId = a;
        }
        return a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ppm.f
    /* renamed from: r3 */
    public void Y1(T t, java.util.List<com.yxcorp.plugin.search.entity.SearchItem> list) {
        if (com.kwai.robust.PatchProxy.applyVoidTwoRefs(t, list, this, com.yxcorp.plugin.search.http.f.class, "17")) {
            return;
        }
        if (!com.kwai.robust.PatchProxy.applyVoidOneRefs(t, this, com.yxcorp.plugin.search.http.f.class, "25") && i()) {
            G2(t);
        }
        if (H2()) {
            v3(t);
        }
        super.Y1(t, list);
        if (i()) {
            this.E = t.mUssid;
            this.F = I2(t);
        }
        if (t.getLastItem() != null) {
            this.V = t.getLastItem();
        }
        com.yxcorp.plugin.search.utils.u.h(t);
    }

    public void y3(com.yxcorp.plugin.search.response.SearchResultResponse searchResultResponse, java.util.List<com.yxcorp.plugin.search.entity.SearchItem> list) {
        com.yxcorp.plugin.search.response.SearchResultExtParams searchResultExtParams;
        nlm.h hVar;
        if (com.kwai.robust.PatchProxy.applyVoidTwoRefs(searchResultResponse, list, this, com.yxcorp.plugin.search.http.f.class, "22")) {
            return;
        }
        if (i() && (searchResultExtParams = searchResultResponse.mExtParams) != null && !com.yxcorp.utility.TextUtils.x(searchResultExtParams.mCorrectKeyword) && (hVar = this.x) != null && !hVar.f0() && F2(searchResultResponse, list)) {
            C3(true);
            com.yxcorp.plugin.search.entity.SearchItem searchItem = new com.yxcorp.plugin.search.entity.SearchItem();
            searchItem.mItemType = com.yxcorp.plugin.search.entity.SearchItem.SearchItemType.SEARCH_CORRECT;
            searchItem.mResultExtParams = searchResultResponse.mExtParams;
            list.add(searchItem);
            return;
        }
        C3(false);
    }

    public boolean x2(com.yxcorp.plugin.search.response.SearchResultResponse searchResultResponse, java.util.List<com.yxcorp.plugin.search.entity.SearchItem> list, com.yxcorp.plugin.search.entity.SearchItem searchItem) {
        java.util.Map<java.lang.String, java.lang.Object> map;
        com.google.gson.JsonObject jsonObject;
        boolean isCollectionType;
        java.lang.Object applyThreeRefs = com.kwai.robust.PatchProxy.applyThreeRefs(searchResultResponse, list, searchItem, this, com.yxcorp.plugin.search.http.f.class, "56");
        if (applyThreeRefs != com.kwai.robust.PatchProxyResult.class) {
            return ((java.lang.Boolean) applyThreeRefs).booleanValue();
        }
        com.yxcorp.plugin.search.entity.SearchItem.SearchItemType searchItemType = searchItem.mItemType;
        if (searchItemType != com.yxcorp.plugin.search.entity.SearchItem.SearchItemType.RELATION_SEARCH && searchItemType != com.yxcorp.plugin.search.entity.SearchItem.SearchItemType.MUSIC_TAG && !searchItem.weakStyleKbox()) {
            java.lang.String i = com.yxcorp.plugin.search.utils.t0.i(searchItem);
            boolean z = false;
            if (this.R.containsKey(i) && searchItem.mIsEmptyRecommended == this.R.get(i).booleanValue() && searchItem.mItemType != com.yxcorp.plugin.search.entity.SearchItem.SearchItemType.TYPE_MERCHANT_SEARCH_TACHIKOMA) {
                com.yxcorp.gifshow.entity.QPhoto qPhoto = searchItem.mPhoto;
                if (qPhoto != null && qPhoto.isAd()) {
                    searchItem.mPhoto.setListLoadSequenceID(searchResultResponse.mLlsid);
                    if (f6n.d.b(1341797214).sn0()) {
                        f6n.d.b(1341797214).Fy(new ush.e(searchItem.mPhoto.mEntity, 3));
                    } else {
                        wz9.c.a().b(new ush.e(searchItem.mPhoto.mEntity, 3));
                    }
                }
                return false;
            }
            java.util.Map<java.lang.String, java.lang.Object> map2 = null;
            if (!com.kwai.robust.PatchProxy.applyVoidOneRefs(searchItem, this, com.yxcorp.plugin.search.http.f.class, "58")) {
                java.lang.Object applyOneRefs = com.kwai.robust.PatchProxy.applyOneRefs(searchItem, (java.lang.Object) null, com.yxcorp.plugin.search.entity.d.class, "23");
                if (applyOneRefs != com.kwai.robust.PatchProxyResult.class) {
                    isCollectionType = ((java.lang.Boolean) applyOneRefs).booleanValue();
                } else {
                    kotlin.jvm.internal.a.p(searchItem, "<this>");
                    isCollectionType = searchItem.isCollectionType();
                }
                if (isCollectionType) {
                    this.R.put(com.yxcorp.plugin.search.utils.t0.e(searchItem.getFirstPhoto().getBizId(), com.yxcorp.plugin.search.entity.SearchItem.SearchItemType.PHOTO.getTypeValue()), java.lang.Boolean.valueOf(searchItem.mIsEmptyRecommended));
                }
            }
            this.R.put(com.yxcorp.plugin.search.utils.t0.i(searchItem), java.lang.Boolean.valueOf(searchItem.mIsEmptyRecommended));
            nlm.h hVar = this.x;
            if (hVar != null) {
                map = hVar.L(searchItem.mItemType.getTypeValue());
            } else {
                map = null;
            }
            if (map != null) {
                java.lang.Object applyTwoRefs = com.kwai.robust.PatchProxy.applyTwoRefs(map, searchItem, this, com.yxcorp.plugin.search.http.f.class, "57");
                if (applyTwoRefs != com.kwai.robust.PatchProxyResult.class) {
                    z = ((java.lang.Boolean) applyTwoRefs).booleanValue();
                } else {
                    try {
                        if (this.v != com.yxcorp.plugin.search.SearchPage.AGGREGATE ? !(map.isEmpty() || (jsonObject = searchItem.mMerchantTkData) == null || jsonObject.h0("newUserZoneEntrance") != null || searchItem.mMerchantTkData.h0("extParams") == null || searchItem.mMerchantTkData.h0("extParams").h0("goodsDisplayStyleType") == null || (searchItem.mMerchantTkData.h0("extParams").h0("goodsDisplayStyleType").s() != 1 && searchItem.mMerchantTkData.h0("extParams").h0("goodsDisplayStyleType").s() != 2)) : !(map.isEmpty() || searchItem.mMerchantTkData == null)) {
                            z = true;
                        }
                    } catch (java.lang.Exception e) {
                        fq9.b.b("SearchResultPageList", e.getMessage());
                    }
                }
                if (z) {
                    if (!com.yxcorp.utility.TextUtils.x(searchItem.mDynamicUrl) && this.v == com.yxcorp.plugin.search.SearchPage.GOOD_FIRST) {
                        map = this.x.M(searchItem.mDynamicUrl, searchItem.mExtraUrl);
                    }
                    searchItem.mItemType = com.yxcorp.plugin.search.entity.SearchItem.SearchItemType.TYPE_MERCHANT_SEARCH_TACHIKOMA;
                    searchItem.mMerchantSearchTKBundleId = (java.lang.String) map.get("doubleBundle");
                    searchItem.mMerchantSearchTKViewKey = (java.lang.String) map.get("doubleViewKey");
                    if (map.size() >= 2) {
                        searchItem.mMerchantSearchSingleTKViewKey = (java.lang.String) map.get("singleViewKey");
                    }
                    searchItem.mMerchantSearchTKMinVersion = R2(map.get("minVersion"));
                    list.add(searchItem);
                    return true;
                }
            }
            com.yxcorp.plugin.search.entity.SearchItem.SearchItemType searchItemType2 = searchItem.mItemType;
            com.yxcorp.plugin.search.entity.SearchItem.SearchItemType searchItemType3 = com.yxcorp.plugin.search.entity.SearchItem.SearchItemType.TYPE_MERCHANT_SEARCH_TACHIKOMA;
            if (searchItemType2 == searchItemType3) {
                nlm.h hVar2 = this.x;
                if (hVar2 != null) {
                    map2 = hVar2.M(searchItem.mDynamicUrl, searchItem.mExtraUrl);
                }
                if (map2 != null && !map2.isEmpty()) {
                    searchItem.mMerchantSearchTKBundleId = (java.lang.String) map2.get("doubleBundle");
                    searchItem.mMerchantSearchTKViewKey = (java.lang.String) map2.get("doubleViewKey");
                    if (map2.size() >= 2) {
                        searchItem.mMerchantSearchSingleTKViewKey = (java.lang.String) map2.get("singleViewKey");
                    }
                    searchItem.mItemType = searchItemType3;
                    searchItem.mIsFullSpan = ((java.lang.Boolean) map2.get("fullspan")).booleanValue();
                    searchItem.mMerchantSearchTKMinVersion = R2(map2.get("minVersion"));
                }
            }
            list.add(searchItem);
            return true;
        }
        list.add(searchItem);
        return true;
    }

    public final void t2(java.util.List<com.yxcorp.plugin.search.entity.SearchItem> list, com.yxcorp.plugin.search.response.SearchResultResponse searchResultResponse, java.util.List<com.yxcorp.plugin.search.entity.SearchItem> list2, com.yxcorp.plugin.search.entity.SearchItem searchItem) {
        if (com.kwai.robust.PatchProxy.applyVoidFourRefs(list, searchResultResponse, list2, searchItem, this, com.yxcorp.plugin.search.http.f.class, "67")) {
            return;
        }
        if (list.isEmpty() && list2.isEmpty() && o5n.t.f(searchResultResponse.mSubTabItems)) {
            searchItem.mIsFirstKBoxAddTopSpace = true;
        }
        list2.add(searchItem);
    }

    /* JADX WARN: Code restructure failed: missing block: B:158:0x0315, code lost:
    
        if (gxm.b.a(r2, r1) != null) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:317:0x062d, code lost:
    
        if (r37.isChunkCode4() != false) goto L298;
     */
    /* JADX WARN: Code restructure failed: missing block: B:319:0x0633, code lost:
    
        if (r37.isFirstPageResponse() == false) goto L299;
     */
    /* JADX WARN: Code restructure failed: missing block: B:321:0x064f, code lost:
    
        if (o5n.t.f(r4) != false) goto L312;
     */
    /* JADX WARN: Code restructure failed: missing block: B:323:0x065f, code lost:
    
        if (((com.yxcorp.plugin.search.entity.SearchItem) r4.get(r4.size() - 1)).mKBoxItem == null) goto L312;
     */
    /* JADX WARN: Code restructure failed: missing block: B:325:0x0665, code lost:
    
        if (i() == false) goto L312;
     */
    /* JADX WARN: Code restructure failed: missing block: B:327:0x066b, code lost:
    
        if (r37.isAtmosphereTheme() == false) goto L312;
     */
    /* JADX WARN: Code restructure failed: missing block: B:329:0x067a, code lost:
    
        if (((com.yxcorp.plugin.search.entity.SearchItem) r4.get(0)).mKBoxItem.mType == 14) goto L311;
     */
    /* JADX WARN: Code restructure failed: missing block: B:331:0x067f, code lost:
    
        if (r33.mAtmosphereType != 4) goto L312;
     */
    /* JADX WARN: Code restructure failed: missing block: B:332:0x0681, code lost:
    
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:333:0x0684, code lost:
    
        G3(r33, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:334:0x068b, code lost:
    
        if (i() == false) goto L318;
     */
    /* JADX WARN: Code restructure failed: missing block: B:336:0x0691, code lost:
    
        if (r32.v != com.yxcorp.plugin.search.SearchPage.AGGREGATE) goto L318;
     */
    /* JADX WARN: Code restructure failed: missing block: B:337:0x0693, code lost:
    
        r1 = k1n.n4.f(r37);
     */
    /* JADX WARN: Code restructure failed: missing block: B:338:0x0699, code lost:
    
        r33.mIsInGptGradientRegion = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:339:0x069c, code lost:
    
        if (r1 == null) goto L328;
     */
    /* JADX WARN: Code restructure failed: missing block: B:340:0x069e, code lost:
    
        r3 = r37.mNormalItems.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:342:0x06a8, code lost:
    
        if (r3.hasNext() == false) goto L502;
     */
    /* JADX WARN: Code restructure failed: missing block: B:343:0x06aa, code lost:
    
        r6 = r3.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:344:0x06b0, code lost:
    
        if (r6 != r33) goto L327;
     */
    /* JADX WARN: Code restructure failed: missing block: B:345:0x06b6, code lost:
    
        if (r6 != r1) goto L503;
     */
    /* JADX WARN: Code restructure failed: missing block: B:349:0x06b2, code lost:
    
        r33.mIsInGptGradientRegion = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:352:0x06bc, code lost:
    
        if (i() == false) goto L336;
     */
    /* JADX WARN: Code restructure failed: missing block: B:354:0x06c4, code lost:
    
        if (o5n.t.f(r37.mNormalItems) != false) goto L336;
     */
    /* JADX WARN: Code restructure failed: missing block: B:356:0x06cd, code lost:
    
        if (r37.mNormalItems.get(0) == r33) goto L335;
     */
    /* JADX WARN: Code restructure failed: missing block: B:357:0x06cf, code lost:
    
        if (r1 != r33) goto L336;
     */
    /* JADX WARN: Code restructure failed: missing block: B:358:0x06d1, code lost:
    
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:359:0x06d4, code lost:
    
        r33.mIsFirstResultCardFrameSource = r1;
        r1 = r4.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:361:0x06de, code lost:
    
        if (r1.hasNext() == false) goto L504;
     */
    /* JADX WARN: Code restructure failed: missing block: B:362:0x06e0, code lost:
    
        r3 = (com.yxcorp.plugin.search.entity.SearchItem) r1.next();
        r3.mIsFirstResultCardFrameSource = r33.mIsFirstResultCardFrameSource;
        r3.mIsInGptGradientRegion = r33.mIsInGptGradientRegion;
     */
    /* JADX WARN: Code restructure failed: missing block: B:364:0x06ef, code lost:
    
        r1 = wmm.b.p(r33, r4, r32.v);
     */
    /* JADX WARN: Code restructure failed: missing block: B:365:0x06f5, code lost:
    
        if (r1 == false) goto L387;
     */
    /* JADX WARN: Code restructure failed: missing block: B:367:0x06fb, code lost:
    
        if (i() == false) goto L350;
     */
    /* JADX WARN: Code restructure failed: missing block: B:369:0x0703, code lost:
    
        if (o5n.t.f(r37.mNormalItems) != false) goto L350;
     */
    /* JADX WARN: Code restructure failed: missing block: B:371:0x070c, code lost:
    
        if (r37.mNormalItems.get(0) != r33) goto L350;
     */
    /* JADX WARN: Code restructure failed: missing block: B:372:0x070e, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:373:0x0711, code lost:
    
        r33.mIsFirstResultCardFrameSource = r3;
        wmm.b.m(r33, r37);
        wmm.b.n(r33);
        wmm.b.o(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:374:0x0720, code lost:
    
        if (k1n.m2.s1() != false) goto L373;
     */
    /* JADX WARN: Code restructure failed: missing block: B:376:0x0726, code lost:
    
        if (r37.hasAladdin() == false) goto L360;
     */
    /* JADX WARN: Code restructure failed: missing block: B:378:0x072e, code lost:
    
        if (o5n.t.f(r37.mNormalItems) != false) goto L360;
     */
    /* JADX WARN: Code restructure failed: missing block: B:380:0x0737, code lost:
    
        if (r37.mNormalItems.get(0) != r33) goto L361;
     */
    /* JADX WARN: Code restructure failed: missing block: B:381:0x0739, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:382:0x073d, code lost:
    
        if (r3 == false) goto L374;
     */
    /* JADX WARN: Code restructure failed: missing block: B:384:0x0745, code lost:
    
        if (o5n.t.f(r33.mKBoxBaseItems) != false) goto L374;
     */
    /* JADX WARN: Code restructure failed: missing block: B:385:0x0747, code lost:
    
        r3 = r33.mKBoxBaseItems.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:387:0x0751, code lost:
    
        if (r3.hasNext() == false) goto L505;
     */
    /* JADX WARN: Code restructure failed: missing block: B:388:0x0753, code lost:
    
        r7 = r3.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:389:0x0759, code lost:
    
        if (r7 == null) goto L509;
     */
    /* JADX WARN: Code restructure failed: missing block: B:392:0x075f, code lost:
    
        if (r7.isAtmosFeed() == false) goto L510;
     */
    /* JADX WARN: Code restructure failed: missing block: B:394:0x0761, code lost:
    
        r33.mUseTransparentCardFrameDecoration = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:400:0x076a, code lost:
    
        if (k1n.m2.s1() != false) goto L383;
     */
    /* JADX WARN: Code restructure failed: missing block: B:402:0x0770, code lost:
    
        if (o5n.t.f(r35) != false) goto L383;
     */
    /* JADX WARN: Code restructure failed: missing block: B:404:0x077c, code lost:
    
        if (r35.get(r35.size() - 1) == null) goto L383;
     */
    /* JADX WARN: Code restructure failed: missing block: B:406:0x078d, code lost:
    
        if (r35.get(r35.size() - 1).mItemType != com.yxcorp.plugin.search.entity.SearchItem.SearchItemType.KBOX_SPACE) goto L383;
     */
    /* JADX WARN: Code restructure failed: missing block: B:407:0x078f, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:408:0x0792, code lost:
    
        if (r3 != false) goto L386;
     */
    /* JADX WARN: Code restructure failed: missing block: B:409:0x0794, code lost:
    
        r3 = 1;
        r35.add(wmm.b.a(r33, 1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:410:0x07a1, code lost:
    
        r35.addAll(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:411:0x07a8, code lost:
    
        if (r35.size() <= 0) goto L391;
     */
    /* JADX WARN: Code restructure failed: missing block: B:412:0x07aa, code lost:
    
        r3 = r35.get(r35.size() - r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:413:0x07b7, code lost:
    
        if (r3 == null) goto L402;
     */
    /* JADX WARN: Code restructure failed: missing block: B:414:0x07b9, code lost:
    
        r4 = r3.mKBoxItem;
     */
    /* JADX WARN: Code restructure failed: missing block: B:415:0x07bb, code lost:
    
        if (r4 == null) goto L402;
     */
    /* JADX WARN: Code restructure failed: missing block: B:417:0x07bf, code lost:
    
        if (r4.mType != r2) goto L402;
     */
    /* JADX WARN: Code restructure failed: missing block: B:419:0x07cb, code lost:
    
        if (((com.yxcorp.plugin.search.tachikoma.SearchTachikomaManager) i6n.b.b(1441596584)).h() == null) goto L402;
     */
    /* JADX WARN: Code restructure failed: missing block: B:421:0x07e1, code lost:
    
        if (((com.yxcorp.plugin.search.tachikoma.SearchTachikomaManager) i6n.b.b(1441596584)).h().contains(r3.mKBoxItem.mKboxModel.mTachikomaKey) == false) goto L402;
     */
    /* JADX WARN: Code restructure failed: missing block: B:422:0x07e3, code lost:
    
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:423:0x07e4, code lost:
    
        r2 = r32.v;
     */
    /* JADX WARN: Code restructure failed: missing block: B:424:0x07e8, code lost:
    
        if (r2 == com.yxcorp.plugin.search.SearchPage.GOOD_FIRST) goto L406;
     */
    /* JADX WARN: Code restructure failed: missing block: B:426:0x07ec, code lost:
    
        if (r2 != com.yxcorp.plugin.search.SearchPage.AI) goto L407;
     */
    /* JADX WARN: Code restructure failed: missing block: B:428:0x07f3, code lost:
    
        if (r35.size() <= 0) goto L412;
     */
    /* JADX WARN: Code restructure failed: missing block: B:430:0x0803, code lost:
    
        if (r35.get(r35.size() - 1).mIsWeakFeedBackItem == false) goto L412;
     */
    /* JADX WARN: Code restructure failed: missing block: B:431:0x0805, code lost:
    
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:432:0x0806, code lost:
    
        r2 = r33.mExtInfo;
     */
    /* JADX WARN: Code restructure failed: missing block: B:433:0x0808, code lost:
    
        if (r2 == null) goto L417;
     */
    /* JADX WARN: Code restructure failed: missing block: B:435:0x0810, code lost:
    
        if (com.yxcorp.utility.TextUtils.x(r2.mPoiFold) != false) goto L417;
     */
    /* JADX WARN: Code restructure failed: missing block: B:436:0x0812, code lost:
    
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:437:0x0813, code lost:
    
        if (r1 == false) goto L431;
     */
    /* JADX WARN: Code restructure failed: missing block: B:438:0x0815, code lost:
    
        r35.add(wmm.b.a(r33, 2));
     */
    /* JADX WARN: Code restructure failed: missing block: B:439:0x081d, code lost:
    
        if (r3 == null) goto L425;
     */
    /* JADX WARN: Code restructure failed: missing block: B:440:0x081f, code lost:
    
        r1 = r3.mKBoxItem;
     */
    /* JADX WARN: Code restructure failed: missing block: B:441:0x0821, code lost:
    
        if (r1 == null) goto L425;
     */
    /* JADX WARN: Code restructure failed: missing block: B:443:0x0827, code lost:
    
        if (r1.isAtmosFeed() == false) goto L425;
     */
    /* JADX WARN: Code restructure failed: missing block: B:444:0x0829, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:446:0x0830, code lost:
    
        if (k1n.m2.s1() == false) goto L429;
     */
    /* JADX WARN: Code restructure failed: missing block: B:447:0x0832, code lost:
    
        if (r5 != false) goto L430;
     */
    /* JADX WARN: Code restructure failed: missing block: B:448:0x083c, code lost:
    
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:449:0x0834, code lost:
    
        r35.add(wmm.b.a(r33, 3));
     */
    /* JADX WARN: Code restructure failed: missing block: B:450:0x082b, code lost:
    
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:451:0x083d, code lost:
    
        if (r5 == false) goto L511;
     */
    /* JADX WARN: Code restructure failed: missing block: B:453:0x0842, code lost:
    
        if (r32.J == (-1)) goto L435;
     */
    /* JADX WARN: Code restructure failed: missing block: B:454:0x0844, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:455:0x0847, code lost:
    
        r1 = com.yxcorp.plugin.search.entity.SearchItem.buildSpaceItem(r5);
        r1.mHasMixDataAfter = r33.mHasMixDataAfter;
     */
    /* JADX WARN: Code restructure failed: missing block: B:456:0x0850, code lost:
    
        if (r21 == false) goto L439;
     */
    /* JADX WARN: Code restructure failed: missing block: B:457:0x0852, code lost:
    
        r1.mPreItemIsVerticalKbox = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:459:0x0856, code lost:
    
        if (r33.mIsMiniSpacePosition == false) goto L442;
     */
    /* JADX WARN: Code restructure failed: missing block: B:460:0x0858, code lost:
    
        r1.mIsMiniSpacePosition = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:462:0x085e, code lost:
    
        if (o5n.t.f(r35) != false) goto L449;
     */
    /* JADX WARN: Code restructure failed: missing block: B:464:0x086d, code lost:
    
        if (r35.get(r35.size() - 1).mKBoxItem == null) goto L449;
     */
    /* JADX WARN: Code restructure failed: missing block: B:466:0x087e, code lost:
    
        if (r35.get(r35.size() - 1).mKBoxItem.mKboxModel == null) goto L449;
     */
    /* JADX WARN: Code restructure failed: missing block: B:467:0x0880, code lost:
    
        r1.mPreKboxViewKey = r35.get(r35.size() - 1).mKBoxItem.mKboxModel.mTachikomaKey;
     */
    /* JADX WARN: Code restructure failed: missing block: B:469:0x0896, code lost:
    
        if (r33.mAtmosphereType != 1) goto L456;
     */
    /* JADX WARN: Code restructure failed: missing block: B:471:0x089c, code lost:
    
        if (r37.isAtmosphereTheme() == false) goto L468;
     */
    /* JADX WARN: Code restructure failed: missing block: B:473:0x08a8, code lost:
    
        if (r37.mExtParams.getAtmosphere().isTopAtmosphere() != false) goto L468;
     */
    /* JADX WARN: Code restructure failed: missing block: B:474:0x08aa, code lost:
    
        r1.mAtmosphereType = 1;
        r1.mBgColor = r33.mBgColor;
     */
    /* JADX WARN: Code restructure failed: missing block: B:475:0x08e5, code lost:
    
        r35.add(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:476:0x08e8, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:477:0x08b1, code lost:
    
        r0 = r34 + 1;
        r2 = com.kwai.robust.PatchProxy.applyIntObject(r16, "66", r32, r0, r37);
     */
    /* JADX WARN: Code restructure failed: missing block: B:478:0x08bd, code lost:
    
        if (r2 == r27) goto L459;
     */
    /* JADX WARN: Code restructure failed: missing block: B:479:0x08bf, code lost:
    
        r5 = ((java.lang.Boolean) r2).booleanValue();
        r2 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:480:0x08e1, code lost:
    
        if (r5 == false) goto L468;
     */
    /* JADX WARN: Code restructure failed: missing block: B:481:0x08e3, code lost:
    
        r1.mAtmosphereType = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:483:0x08cd, code lost:
    
        if (r37.mNormalItems.size() > r0) goto L462;
     */
    /* JADX WARN: Code restructure failed: missing block: B:484:0x08cf, code lost:
    
        r2 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:485:0x08e0, code lost:
    
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:486:0x08d1, code lost:
    
        r2 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:487:0x08dc, code lost:
    
        if (r37.mNormalItems.get(r0).mAtmosphereType != 3) goto L465;
     */
    /* JADX WARN: Code restructure failed: missing block: B:488:0x08de, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:489:0x0846, code lost:
    
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:490:?, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:491:0x07ee, code lost:
    
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:492:0x07b6, code lost:
    
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:493:0x079d, code lost:
    
        r3 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:494:0x0791, code lost:
    
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:495:0x073c, code lost:
    
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:498:0x0710, code lost:
    
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:499:0x079f, code lost:
    
        r3 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:500:0x06d3, code lost:
    
        r1 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:501:0x0698, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:502:0x0683, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:503:0x0635, code lost:
    
        fq9.b.b("KBoxItemAsyncParser", "SearchResultPageList parseKBox cost : " + r5);
     */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0499  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0570 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean w3(com.yxcorp.plugin.search.entity.SearchItem r33, int r34, java.util.List<com.yxcorp.plugin.search.entity.SearchItem> r35, int r36, com.yxcorp.plugin.search.response.SearchResultResponse r37) {
        /*
            Method dump skipped, instructions count: 2282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yxcorp.plugin.search.http.f.w3(com.yxcorp.plugin.search.entity.SearchItem, int, java.util.List, int, com.yxcorp.plugin.search.response.SearchResultResponse):boolean");
    }
}
