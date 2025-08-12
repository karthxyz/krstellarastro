package u0;

import K1.C0512d;
import T0.i;
import W0.d;
import X0.a;
import Y0.h;
import e1.r;
import m1.C0541v;
import t0.x;

/* renamed from: u0.n  reason: case insensitive filesystem */
public final class C0440n extends h implements r {

    /* renamed from: i  reason: collision with root package name */
    public int f5744i;

    /* renamed from: j  reason: collision with root package name */
    public /* synthetic */ Throwable f5745j;

    /* renamed from: o  reason: collision with root package name */
    public /* synthetic */ long f5746o;

    /* JADX WARNING: type inference failed for: r3v2, types: [Y0.h, u0.n] */
    public final Object h(Object obj, Object obj2, Object obj3, Object obj4) {
        p1.h hVar = (p1.h) obj;
        long longValue = ((Number) obj3).longValue();
        ? hVar2 = new h(4, (d) obj4);
        hVar2.f5745j = (Throwable) obj2;
        hVar2.f5746o = longValue;
        return hVar2.m(i.f1776a);
    }

    public final Object m(Object obj) {
        a aVar = a.f1858c;
        int i2 = this.f5744i;
        if (i2 == 0) {
            C0512d.G(obj);
            Throwable th = this.f5745j;
            long j2 = this.f5746o;
            x.e().d(C0442p.f5749a, "Cannot check for unfinished work", th);
            long min = Math.min(j2 * ((long) 30000), C0442p.f5750b);
            this.f5744i = 1;
            if (C0541v.d(min, this) == aVar) {
                return aVar;
            }
        } else if (i2 == 1) {
            C0512d.G(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Boolean.TRUE;
    }
}
