package t4n;

import com.google.gson.JsonElement;
import com.yxcorp.retrofit.model.Region;
import okhttp3.Response;

/* compiled from: kSourceFile */
/* loaded from: C:\Users\l\c24.dex */
public class d<T> {
    public final T a;
    public final int b;
    public final String c;
    public final String d;
    public final String e;
    public final long f;
    public final long g;
    public final Region h;
    public final long i;
    public final long j;
    public final int k;
    public final int l;
    public Response m;
    public boolean n;
    public JsonElement o;
    public a p;

    public T a() {
        return this.a;
    }

    public int b() {
        return this.b;
    }

    public String c() {
        return this.c;
    }

    public String d() {
        return this.d;
    }

    public a e() {
        return this.p;
    }

    public String f() {
        return this.e;
    }

    public int g() {
        return this.l;
    }

    public int h() {
        return this.k;
    }

    public long i() {
        return this.i;
    }

    public JsonElement j() {
        return this.o;
    }

    public Region k() {
        return this.h;
    }

    public long l() {
        return this.j;
    }

    public boolean m() {
        return this.n;
    }

    public long n() {
        return this.g;
    }

    public long o() {
        return this.f;
    }

    public Response p() {
        return this.m;
    }

    public void q(Response response) {
        this.m = response;
    }

    public d(T t, int i, String str, String str2, long j, long j3) {
        this(t, i, str, str2, j, j3, null);
    }

    public d(T t, int i, String str, String str2, long j, long j3, Region region) {
        this(t, i, str, str2, j, j3, region, 0L, 0L, 0, 2, null);
    }

    public d(T t, int i, String str, String str2, long j, long j3, Region region, long j5, long j6, int i2, int i3, JsonElement jsonElement) {
        this(t, i, str, null, str2, j, j3, region, j5, j6, i2, i3, jsonElement);
    }

    public d(T t, int i, String str, String str2, String str3, long j, long j3, Region region, long j5, long j6, int i2, int i3, JsonElement jsonElement) {
        this.a = t;
        this.b = i;
        this.c = str;
        this.e = str2;
        this.d = str3;
        this.f = j;
        this.g = j3;
        this.h = region;
        this.i = j5;
        this.j = j6;
        this.k = i2;
        this.l = i3;
        this.o = jsonElement;
    }
}
