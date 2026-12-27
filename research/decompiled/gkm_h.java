package gkm;

/* compiled from: kSourceFile */
/* loaded from: C:\Users\l\c21.dex */
public class h {
    public java.lang.String a;
    public java.lang.String b;
    public java.lang.String c;
    public int d;
    public java.lang.String e;
    public int f;
    public java.lang.String g;
    public java.lang.String h;
    public java.lang.String i;
    public java.lang.String j;
    public boolean k;
    public java.lang.String l;
    public java.lang.String m;
    public int n;
    public int o;
    public java.lang.String p;
    public int q;
    public java.lang.String r;
    public int s;
    public java.lang.String t;
    public int u;
    public java.util.Map<java.lang.String, java.lang.Object> v;

    public h() {
        if (com.kwai.robust.PatchProxy.applyVoid(this, gkm.h.class, "1")) {
            return;
        }
        this.d = -1;
        this.n = -1;
        this.u = 0;
        this.v = new java.util.HashMap();
    }

    public static gkm.h k() {
        java.lang.Object apply = com.kwai.robust.PatchProxy.apply((java.lang.Object) null, gkm.h.class, "6");
        if (apply != com.kwai.robust.PatchProxyResult.class) {
            return (gkm.h) apply;
        }
        return new gkm.h();
    }

    public java.util.Map<java.lang.String, java.lang.Object> d() {
        java.lang.Object apply = com.kwai.robust.PatchProxy.apply(this, gkm.h.class, "2");
        if (apply != com.kwai.robust.PatchProxyResult.class) {
            return (java.util.Map) apply;
        }
        this.v.clear();
        b("keyword", this.a);
        b("relatedTab", this.b);
        b("pcursor", this.c);
        b("ussid", this.e);
        a("fromPage", this.f);
        b("fromPageSessionId", this.g);
        b("queryId", this.h);
        b("requestTabId", this.i);
        b("requestType", this.j);
        c("isRecoRequest", this.k);
        b("requestId", this.l);
        a("tagType", this.n);
        int i = this.o;
        if (i != 0) {
            a("pageSource", i);
        }
        b("pageType", this.p);
        int i2 = this.q;
        if (i2 > 0) {
            a("pageSize", i2);
        }
        int i3 = this.d;
        if (i3 != -1) {
            a("commentSource", i3);
        }
        if (!com.yxcorp.utility.TextUtils.x(this.r)) {
            b("subTabId", this.r);
        }
        int i4 = this.s;
        if (i4 > 0) {
            a("tabId", i4);
        }
        int i5 = this.u;
        if (i5 == 1) {
            c("secondShard", false);
        } else if (i5 == 2) {
            c("secondShard", true);
        }
        b("extParams", this.m);
        b("perf_session_id", this.t);
        return this.v;
    }

    public gkm.h e(java.lang.String str) {
        this.c = str;
        return this;
    }

    public gkm.h f(java.lang.String str) {
        this.m = str;
        return this;
    }

    public gkm.h g(int i) {
        this.f = i;
        return this;
    }

    public gkm.h h(java.lang.String str) {
        this.g = str;
        return this;
    }

    public gkm.h i(boolean z) {
        this.k = z;
        return this;
    }

    public gkm.h j(java.lang.String str) {
        this.a = str;
        return this;
    }

    public gkm.h l(int i) {
        this.q = i;
        return this;
    }

    public gkm.h m(int i) {
        this.o = i;
        return this;
    }

    public gkm.h n(java.lang.String str) {
        this.p = str;
        return this;
    }

    public gkm.h o(java.lang.String str) {
        this.t = str;
        return this;
    }

    public gkm.h p(java.lang.String str) {
        this.h = str;
        return this;
    }

    public gkm.h q(java.lang.String str) {
        this.b = str;
        return this;
    }

    public gkm.h r(java.lang.String str) {
        this.i = str;
        return this;
    }

    public gkm.h s(java.lang.String str) {
        this.l = str;
        return this;
    }

    public gkm.h t(java.lang.String str) {
        this.e = str;
        return this;
    }

    public gkm.h u(int i) {
        this.u = i;
        return this;
    }

    public gkm.h v(java.lang.String str) {
        this.r = str;
        return this;
    }

    public gkm.h w(int i) {
        this.s = i;
        return this;
    }

    public gkm.h x(int i) {
        this.n = i;
        return this;
    }

    public void c(java.lang.String str, boolean z) {
        if (com.kwai.robust.PatchProxy.applyVoidObjectBoolean(gkm.h.class, "5", this, str, z)) {
            return;
        }
        this.v.put(str, java.lang.Boolean.valueOf(z));
    }

    public void a(java.lang.String str, int i) {
        if (!com.kwai.robust.PatchProxy.applyVoidObjectInt(gkm.h.class, "4", this, str, i) && i != -1) {
            this.v.put(str, java.lang.Integer.valueOf(i));
        }
    }

    public void b(java.lang.String str, java.lang.String str2) {
        if (!com.kwai.robust.PatchProxy.applyVoidTwoRefs(str, str2, this, gkm.h.class, "3") && !com.yxcorp.utility.TextUtils.x(str2)) {
            this.v.put(str, str2);
        }
    }
}
