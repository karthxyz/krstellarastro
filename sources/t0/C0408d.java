package t0;

import D0.k;
import U0.p;
import android.net.NetworkRequest;
import android.os.Build;
import com.google.common.math.a;
import f1.g;
import java.util.LinkedHashSet;
import java.util.Set;
import s.f;

/* renamed from: t0.d  reason: case insensitive filesystem */
public final class C0408d {

    /* renamed from: j  reason: collision with root package name */
    public static final C0408d f5462j = new C0408d();

    /* renamed from: a  reason: collision with root package name */
    public final int f5463a;

    /* renamed from: b  reason: collision with root package name */
    public final k f5464b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f5465c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f5466d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f5467e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f5468f;
    public final long g;

    /* renamed from: h  reason: collision with root package name */
    public final long f5469h;

    /* renamed from: i  reason: collision with root package name */
    public final Set f5470i;

    public C0408d() {
        a.l(1, "requiredNetworkType");
        p pVar = p.f1789c;
        this.f5464b = new k((Object) null);
        this.f5463a = 1;
        this.f5465c = false;
        this.f5466d = false;
        this.f5467e = false;
        this.f5468f = false;
        this.g = -1;
        this.f5469h = -1;
        this.f5470i = pVar;
    }

    public final long a() {
        return this.f5469h;
    }

    public final long b() {
        return this.g;
    }

    public final Set c() {
        return this.f5470i;
    }

    public final NetworkRequest d() {
        return (NetworkRequest) this.f5464b.f206a;
    }

    public final int e() {
        return this.f5463a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (!g.a(C0408d.class, obj.getClass())) {
            return false;
        }
        C0408d dVar = (C0408d) obj;
        if (this.f5465c == dVar.f5465c && this.f5466d == dVar.f5466d && this.f5467e == dVar.f5467e && this.f5468f == dVar.f5468f && this.g == dVar.g && this.f5469h == dVar.f5469h && g.a(d(), dVar.d()) && this.f5463a == dVar.f5463a) {
            return g.a(this.f5470i, dVar.f5470i);
        }
        return false;
    }

    public final boolean f() {
        if (Build.VERSION.SDK_INT < 24 || (!this.f5470i.isEmpty())) {
            return true;
        }
        return false;
    }

    public final boolean g() {
        return this.f5467e;
    }

    public final boolean h() {
        return this.f5465c;
    }

    public final int hashCode() {
        int i2;
        long j2 = this.g;
        long j3 = this.f5469h;
        int hashCode = (this.f5470i.hashCode() + (((((((((((((f.d(this.f5463a) * 31) + (this.f5465c ? 1 : 0)) * 31) + (this.f5466d ? 1 : 0)) * 31) + (this.f5467e ? 1 : 0)) * 31) + (this.f5468f ? 1 : 0)) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31)) * 31;
        NetworkRequest d2 = d();
        if (d2 != null) {
            i2 = d2.hashCode();
        } else {
            i2 = 0;
        }
        return hashCode + i2;
    }

    public final boolean i() {
        return this.f5466d;
    }

    public final boolean j() {
        return this.f5468f;
    }

    public final String toString() {
        return "Constraints{requiredNetworkType=" + a.t(this.f5463a) + ", requiresCharging=" + this.f5465c + ", requiresDeviceIdle=" + this.f5466d + ", requiresBatteryNotLow=" + this.f5467e + ", requiresStorageNotLow=" + this.f5468f + ", contentTriggerUpdateDelayMillis=" + this.g + ", contentTriggerMaxDelayMillis=" + this.f5469h + ", contentUriTriggers=" + this.f5470i + ", }";
    }

    public C0408d(k kVar, int i2, boolean z2, boolean z3, boolean z4, boolean z5, long j2, long j3, LinkedHashSet linkedHashSet) {
        a.l(i2, "requiredNetworkType");
        this.f5464b = kVar;
        this.f5463a = i2;
        this.f5465c = z2;
        this.f5466d = z3;
        this.f5467e = z4;
        this.f5468f = z5;
        this.g = j2;
        this.f5469h = j3;
        this.f5470i = linkedHashSet;
    }

    public C0408d(C0408d dVar) {
        g.e(dVar, "other");
        this.f5465c = dVar.f5465c;
        this.f5466d = dVar.f5466d;
        this.f5464b = dVar.f5464b;
        this.f5463a = dVar.f5463a;
        this.f5467e = dVar.f5467e;
        this.f5468f = dVar.f5468f;
        this.f5470i = dVar.f5470i;
        this.g = dVar.g;
        this.f5469h = dVar.f5469h;
    }
}
