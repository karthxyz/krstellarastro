package m1;

import T0.f;
import W0.i;
import X0.a;
import Y0.d;
import com.google.android.gms.drive.DriveFile;
import com.google.common.primitives.Ints;
import e1.l;
import f1.g;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import r1.C0560a;
import r1.h;
import r1.u;

/* renamed from: m1.f  reason: case insensitive filesystem */
public final class C0526f extends C0520A implements C0525e, d, m0 {

    /* renamed from: j  reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f6413j;

    /* renamed from: o  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f6414o;

    /* renamed from: p  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f6415p;
    private volatile int _decisionAndIndex = 536870911;
    private volatile Object _parentHandle;
    private volatile Object _state = C0522b.f6408c;
    public final W0.d g;

    /* renamed from: i  reason: collision with root package name */
    public final i f6416i;

    static {
        Class<C0526f> cls = C0526f.class;
        f6413j = AtomicIntegerFieldUpdater.newUpdater(cls, "_decisionAndIndex");
        Class<Object> cls2 = Object.class;
        f6414o = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "_state");
        f6415p = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "_parentHandle");
    }

    public C0526f(int i2, W0.d dVar) {
        super(i2);
        this.g = dVar;
        this.f6416i = dVar.g();
    }

    public static Object A(e0 e0Var, Object obj, int i2, l lVar) {
        C0524d dVar;
        if ((obj instanceof C0533m) || !C0541v.l(i2)) {
            return obj;
        }
        if (lVar == null && !(e0Var instanceof C0524d)) {
            return obj;
        }
        if (e0Var instanceof C0524d) {
            dVar = (C0524d) e0Var;
        } else {
            dVar = null;
        }
        return new C0532l(obj, dVar, lVar, (CancellationException) null, 16);
    }

    public static void w(Object obj, Object obj2) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + obj + ", already has " + obj2).toString());
    }

    public final void a(u uVar, int i2) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i3;
        do {
            atomicIntegerFieldUpdater = f6413j;
            i3 = atomicIntegerFieldUpdater.get(this);
            if ((i3 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once".toString());
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i3, ((i3 >> 29) << 29) + i2));
        u(uVar);
    }

    public final void b(Object obj, CancellationException cancellationException) {
        boolean z2;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6414o;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof e0) {
                throw new IllegalStateException("Not completed".toString());
            } else if (!(obj2 instanceof C0533m)) {
                if (obj2 instanceof C0532l) {
                    C0532l lVar = (C0532l) obj2;
                    if (lVar.f6427e != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (!z2) {
                        C0532l a3 = C0532l.a(lVar, (C0524d) null, cancellationException, 15);
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, a3)) {
                            if (atomicReferenceFieldUpdater.get(this) != obj2) {
                            }
                        }
                        C0524d dVar = lVar.f6424b;
                        if (dVar != null) {
                            k(dVar, cancellationException);
                        }
                        l lVar2 = lVar.f6425c;
                        if (lVar2 != null) {
                            l(lVar2, cancellationException);
                            return;
                        }
                        return;
                    }
                    throw new IllegalStateException("Must be called at most once".toString());
                }
                C0532l lVar3 = new C0532l(obj2, (C0524d) null, (l) null, cancellationException, 14);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, lVar3)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                    }
                }
                return;
            } else {
                return;
            }
        }
    }

    public final W0.d c() {
        return this.g;
    }

    public final d d() {
        W0.d dVar = this.g;
        if (dVar instanceof d) {
            return (d) dVar;
        }
        return null;
    }

    public final Throwable e(Object obj) {
        Throwable e2 = super.e(obj);
        if (e2 != null) {
            return e2;
        }
        return null;
    }

    public final Object f(Object obj) {
        if (obj instanceof C0532l) {
            return ((C0532l) obj).f6423a;
        }
        return obj;
    }

    public final i g() {
        return this.f6416i;
    }

    public final void i(Object obj) {
        Throwable a3 = f.a(obj);
        if (a3 != null) {
            obj = new C0533m(a3, false);
        }
        y(obj, this.f6372f, (l) null);
    }

    public final Object j() {
        return f6414o.get(this);
    }

    public final void k(C0524d dVar, Throwable th) {
        try {
            dVar.b(th);
        } catch (Throwable th2) {
            C0541v.j(this.f6416i, new RuntimeException("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void l(l lVar, Throwable th) {
        try {
            lVar.f(th);
        } catch (Throwable th2) {
            C0541v.j(this.f6416i, new RuntimeException("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void m(u uVar, Throwable th) {
        i iVar = this.f6416i;
        int i2 = f6413j.get(this) & 536870911;
        if (i2 != 536870911) {
            try {
                uVar.g(i2, iVar);
            } catch (Throwable th2) {
                C0541v.j(iVar, new RuntimeException("Exception in invokeOnCancellation handler for " + this, th2));
            }
        } else {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken".toString());
        }
    }

    public final boolean n(Throwable th) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6414o;
            Object obj = atomicReferenceFieldUpdater.get(this);
            boolean z2 = false;
            if (!(obj instanceof e0)) {
                return false;
            }
            if ((obj instanceof C0524d) || (obj instanceof u)) {
                z2 = true;
            }
            C0527g gVar = new C0527g(this, th, z2);
            while (true) {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, gVar)) {
                    e0 e0Var = (e0) obj;
                    if (e0Var instanceof C0524d) {
                        k((C0524d) obj, th);
                    } else if (e0Var instanceof u) {
                        m((u) obj, th);
                    }
                    if (!v()) {
                        o();
                    }
                    p(this.f6372f);
                    return true;
                } else if (atomicReferenceFieldUpdater.get(this) != obj) {
                }
            }
        }
    }

    public final void o() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6415p;
        D d2 = (D) atomicReferenceFieldUpdater.get(this);
        if (d2 != null) {
            d2.b();
            atomicReferenceFieldUpdater.set(this, d0.f6412c);
        }
    }

    public final void p(int i2) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i3;
        boolean z2;
        do {
            atomicIntegerFieldUpdater = f6413j;
            i3 = atomicIntegerFieldUpdater.get(this);
            int i4 = i3 >> 29;
            if (i4 != 0) {
                if (i4 == 1) {
                    if (i2 == 4) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    W0.d dVar = this.g;
                    if (z2 || !(dVar instanceof h) || C0541v.l(i2) != C0541v.l(this.f6372f)) {
                        C0541v.o(this, dVar, z2);
                        return;
                    }
                    r rVar = ((h) dVar).g;
                    i g2 = ((h) dVar).f6648i.g();
                    if (rVar.p(g2)) {
                        rVar.n(g2, this);
                        return;
                    }
                    J a3 = i0.a();
                    if (a3.u()) {
                        a3.r(this);
                        return;
                    }
                    a3.t(true);
                    try {
                        C0541v.o(this, dVar, true);
                        do {
                        } while (a3.v());
                    } catch (Throwable th) {
                        a3.q();
                        throw th;
                    }
                    a3.q();
                    return;
                }
                throw new IllegalStateException("Already resumed".toString());
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i3, Ints.MAX_POWER_OF_TWO + (536870911 & i3)));
    }

    public final Object q() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i2;
        boolean v2 = v();
        do {
            atomicIntegerFieldUpdater = f6413j;
            i2 = atomicIntegerFieldUpdater.get(this);
            int i3 = i2 >> 29;
            if (i3 != 0) {
                if (i3 == 2) {
                    if (v2) {
                        x();
                    }
                    Object obj = f6414o.get(this);
                    if (!(obj instanceof C0533m)) {
                        if (C0541v.l(this.f6372f)) {
                            S s2 = (S) this.f6416i.e(C0538s.f6442d);
                            if (s2 != null && !s2.isActive()) {
                                CancellationException B2 = ((a0) s2).B();
                                b(obj, B2);
                                throw B2;
                            }
                        }
                        return f(obj);
                    }
                    throw ((C0533m) obj).f6430a;
                }
                throw new IllegalStateException("Already suspended".toString());
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, DriveFile.MODE_WRITE_ONLY + (536870911 & i2)));
        if (((D) f6415p.get(this)) == null) {
            s();
        }
        if (v2) {
            x();
        }
        return a.f1858c;
    }

    public final void r() {
        D s2 = s();
        if (s2 != null && (!(f6414o.get(this) instanceof e0))) {
            s2.b();
            f6415p.set(this, d0.f6412c);
        }
    }

    public final D s() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        S s2 = (S) this.f6416i.e(C0538s.f6442d);
        if (s2 == null) {
            return null;
        }
        D k2 = C0541v.k(s2, true, new C0528h(this), 2);
        do {
            atomicReferenceFieldUpdater = f6415p;
            if (atomicReferenceFieldUpdater.compareAndSet(this, (Object) null, k2) || atomicReferenceFieldUpdater.get(this) != null) {
                return k2;
            }
            atomicReferenceFieldUpdater = f6415p;
            break;
        } while (atomicReferenceFieldUpdater.get(this) != null);
        return k2;
    }

    public final void t(l lVar) {
        C0524d dVar;
        if (lVar instanceof C0524d) {
            dVar = (C0524d) lVar;
        } else {
            dVar = new C0524d(lVar, 2);
        }
        u(dVar);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("CancellableContinuation(");
        sb.append(C0541v.p(this.g));
        sb.append("){");
        Object obj = f6414o.get(this);
        if (obj instanceof e0) {
            str = "Active";
        } else if (obj instanceof C0527g) {
            str = "Cancelled";
        } else {
            str = "Completed";
        }
        sb.append(str);
        sb.append("}@");
        sb.append(C0541v.h(this));
        return sb.toString();
    }

    public final void u(Object obj) {
        Object obj2;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6414o;
            obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof C0522b) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, obj)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                    }
                }
                return;
            }
            Throwable th = null;
            if ((obj2 instanceof C0524d) || (obj2 instanceof u)) {
                w(obj, obj2);
            } else if (obj2 instanceof C0533m) {
                C0533m mVar = (C0533m) obj2;
                mVar.getClass();
                if (!C0533m.f6429b.compareAndSet(mVar, 0, 1)) {
                    w(obj, obj2);
                    throw null;
                } else if (obj2 instanceof C0527g) {
                    if (!(obj2 instanceof C0533m)) {
                        mVar = null;
                    }
                    if (mVar != null) {
                        th = mVar.f6430a;
                    }
                    if (obj instanceof C0524d) {
                        k((C0524d) obj, th);
                        return;
                    }
                    g.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>");
                    m((u) obj, th);
                    return;
                } else {
                    return;
                }
            } else if (obj2 instanceof C0532l) {
                C0532l lVar = (C0532l) obj2;
                if (lVar.f6424b != null) {
                    w(obj, obj2);
                    throw null;
                } else if (!(obj instanceof u)) {
                    g.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                    C0524d dVar = (C0524d) obj;
                    Throwable th2 = lVar.f6427e;
                    if (th2 != null) {
                        k(dVar, th2);
                        return;
                    }
                    C0532l a3 = C0532l.a(lVar, dVar, (CancellationException) null, 29);
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, a3)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj2) {
                        }
                    }
                    return;
                } else {
                    return;
                }
            } else if (!(obj instanceof u)) {
                g.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                C0532l lVar2 = new C0532l(obj2, (C0524d) obj, (l) null, (CancellationException) null, 28);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, lVar2)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                    }
                }
                return;
            } else {
                return;
            }
        }
        w(obj, obj2);
        throw null;
    }

    public final boolean v() {
        if (this.f6372f == 2) {
            W0.d dVar = this.g;
            g.c(dVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
            if (h.f6647p.get((h) dVar) != null) {
                return true;
            }
        }
        return false;
    }

    public final void x() {
        h hVar;
        W0.d dVar = this.g;
        Throwable th = null;
        if (dVar instanceof h) {
            hVar = (h) dVar;
        } else {
            hVar = null;
        }
        if (hVar != null) {
            loop0:
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h.f6647p;
                Object obj = atomicReferenceFieldUpdater.get(hVar);
                J0.a aVar = C0560a.f6637d;
                if (obj == aVar) {
                    while (true) {
                        if (atomicReferenceFieldUpdater.compareAndSet(hVar, aVar, this)) {
                            break loop0;
                        } else if (atomicReferenceFieldUpdater.get(hVar) != aVar) {
                        }
                    }
                } else if (obj instanceof Throwable) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(hVar, obj, (Object) null)) {
                        if (atomicReferenceFieldUpdater.get(hVar) != obj) {
                            throw new IllegalArgumentException("Failed requirement.".toString());
                        }
                    }
                    th = obj;
                } else {
                    throw new IllegalStateException(("Inconsistent state " + obj).toString());
                }
            }
            if (th != null) {
                o();
                n(th);
            }
        }
    }

    public final void y(Object obj, int i2, l lVar) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6414o;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof e0) {
                Object A2 = A((e0) obj2, obj, i2, lVar);
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, A2)) {
                        if (!v()) {
                            o();
                        }
                        p(i2);
                        return;
                    } else if (atomicReferenceFieldUpdater.get(this) != obj2) {
                    }
                }
            } else {
                if (obj2 instanceof C0527g) {
                    C0527g gVar = (C0527g) obj2;
                    gVar.getClass();
                    if (C0527g.f6417c.compareAndSet(gVar, 0, 1)) {
                        if (lVar != null) {
                            l(lVar, gVar.f6430a);
                            return;
                        }
                        return;
                    }
                }
                throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
            }
        }
    }

    public final void z(r rVar) {
        h hVar;
        r rVar2;
        int i2;
        T0.i iVar = T0.i.f1776a;
        W0.d dVar = this.g;
        if (dVar instanceof h) {
            hVar = (h) dVar;
        } else {
            hVar = null;
        }
        if (hVar != null) {
            rVar2 = hVar.g;
        } else {
            rVar2 = null;
        }
        if (rVar2 == rVar) {
            i2 = 4;
        } else {
            i2 = this.f6372f;
        }
        y(iVar, i2, (l) null);
    }
}
