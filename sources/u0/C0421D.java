package u0;

import K1.C0512d;
import T0.i;
import W0.d;
import X0.a;
import Y0.h;
import e1.p;
import f1.g;
import java.util.concurrent.CancellationException;
import m1.C0539t;
import m1.C0541v;
import m1.V;
import t0.x;

/* renamed from: u0.D  reason: case insensitive filesystem */
public final class C0421D extends h implements p {

    /* renamed from: i  reason: collision with root package name */
    public int f5683i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ C0425H f5684j;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0421D(C0425H h2, d dVar) {
        super(2, dVar);
        this.f5684j = h2;
    }

    public final Object e(Object obj, Object obj2) {
        return ((C0421D) k((d) obj2, (C0539t) obj)).m(i.f1776a);
    }

    public final d k(d dVar, Object obj) {
        return new C0421D(this.f5684j, dVar);
    }

    public final Object m(Object obj) {
        C0418A a3;
        a aVar = a.f1858c;
        int i2 = this.f5683i;
        C0425H h2 = this.f5684j;
        if (i2 == 0) {
            C0512d.G(obj);
            V v2 = h2.f5706m;
            C0420C c3 = new C0420C(h2, (d) null);
            this.f5683i = 1;
            obj = C0541v.r(v2, c3, this);
            if (obj == aVar) {
                return aVar;
            }
        } else if (i2 == 1) {
            try {
                C0512d.G(obj);
            } catch (v e2) {
                a3 = new z(e2.f5774c);
            } catch (CancellationException unused) {
                a3 = new x();
            } catch (Throwable th) {
                x.e().d(C0426I.f5707a, "Unexpected error in WorkerWrapper", th);
                a3 = new x();
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        a3 = (C0418A) obj;
        Object n = h2.f5701h.n(new C0419B(a3, h2));
        g.d(n, "workDatabase.runInTransa…          }\n            )");
        return n;
    }
}
