package r1;

import T0.f;
import W0.i;
import Y0.c;
import Y0.d;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import m1.C0520A;
import m1.C0533m;
import m1.C0534n;
import m1.C0541v;
import m1.J;
import m1.i0;
import m1.r;

public final class h extends C0520A implements d, W0.d {

    /* renamed from: p  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f6647p = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "_reusableCancellableContinuation");
    private volatile Object _reusableCancellableContinuation;
    public final r g;

    /* renamed from: i  reason: collision with root package name */
    public final W0.d f6648i;

    /* renamed from: j  reason: collision with root package name */
    public Object f6649j = C0560a.f6636c;

    /* renamed from: o  reason: collision with root package name */
    public final Object f6650o;

    public h(r rVar, c cVar) {
        super(-1);
        this.g = rVar;
        this.f6648i = cVar;
        this.f6650o = C0560a.l(cVar.g());
    }

    public final void b(Object obj, CancellationException cancellationException) {
        if (obj instanceof C0534n) {
            ((C0534n) obj).f6432b.f(cancellationException);
        }
    }

    public final d d() {
        W0.d dVar = this.f6648i;
        if (dVar instanceof d) {
            return (d) dVar;
        }
        return null;
    }

    public final i g() {
        return this.f6648i.g();
    }

    public final void i(Object obj) {
        Object obj2;
        i g2;
        Object m2;
        W0.d dVar = this.f6648i;
        i g3 = dVar.g();
        Throwable a3 = f.a(obj);
        if (a3 == null) {
            obj2 = obj;
        } else {
            obj2 = new C0533m(a3, false);
        }
        r rVar = this.g;
        if (rVar.p(g3)) {
            this.f6649j = obj2;
            this.f6372f = 0;
            rVar.n(g3, this);
            return;
        }
        J a4 = i0.a();
        if (a4.u()) {
            this.f6649j = obj2;
            this.f6372f = 0;
            a4.r(this);
            return;
        }
        a4.t(true);
        try {
            g2 = dVar.g();
            m2 = C0560a.m(g2, this.f6650o);
            dVar.i(obj);
            C0560a.h(g2, m2);
            do {
            } while (a4.v());
        } catch (Throwable th) {
            a4.q();
            throw th;
        }
        a4.q();
    }

    public final Object j() {
        Object obj = this.f6649j;
        this.f6649j = C0560a.f6636c;
        return obj;
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.g + ", " + C0541v.p(this.f6648i) + ']';
    }

    public final W0.d c() {
        return this;
    }
}
