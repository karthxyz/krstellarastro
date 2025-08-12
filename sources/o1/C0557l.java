package o1;

import J0.a;
import W0.i;
import e1.l;
import f1.g;
import java.util.concurrent.atomic.AtomicReferenceArray;
import m1.m0;
import r1.C0560a;
import r1.u;

/* renamed from: o1.l  reason: case insensitive filesystem */
public final class C0557l extends u {

    /* renamed from: i  reason: collision with root package name */
    public final C0549d f6502i;

    /* renamed from: j  reason: collision with root package name */
    public final AtomicReferenceArray f6503j = new AtomicReferenceArray(C0551f.f6480b * 2);

    public C0557l(long j2, C0557l lVar, C0549d dVar, int i2) {
        super(j2, lVar, i2);
        this.f6502i = dVar;
    }

    public final int f() {
        return C0551f.f6480b;
    }

    public final void g(int i2, i iVar) {
        boolean z2;
        C0549d dVar;
        a aVar;
        int i3 = C0551f.f6480b;
        if (i2 >= i3) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            i2 -= i3;
        }
        Object obj = this.f6503j.get(i2 * 2);
        while (true) {
            Object k2 = k(i2);
            boolean z3 = k2 instanceof m0;
            dVar = this.f6502i;
            if (z3 || (k2 instanceof u)) {
                if (z2) {
                    aVar = C0551f.f6487j;
                } else {
                    aVar = C0551f.f6488k;
                }
                if (j(i2, k2, aVar)) {
                    m(i2, (Object) null);
                    l(i2, !z2);
                    if (z2) {
                        g.b(dVar);
                        l lVar = dVar.f6477d;
                        if (lVar != null) {
                            C0560a.a(lVar, obj, iVar);
                            return;
                        }
                        return;
                    }
                    return;
                }
            } else if (k2 == C0551f.f6487j || k2 == C0551f.f6488k) {
                m(i2, (Object) null);
            } else if (!(k2 == C0551f.g || k2 == C0551f.f6484f)) {
                if (k2 != C0551f.f6486i && k2 != C0551f.f6482d && k2 != C0551f.f6489l) {
                    throw new IllegalStateException(("unexpected state: " + k2).toString());
                }
                return;
            }
        }
        m(i2, (Object) null);
        if (z2) {
            g.b(dVar);
            l lVar2 = dVar.f6477d;
            if (lVar2 != null) {
                C0560a.a(lVar2, obj, iVar);
            }
        }
    }

    public final boolean j(int i2, Object obj, Object obj2) {
        AtomicReferenceArray atomicReferenceArray = this.f6503j;
        int i3 = (i2 * 2) + 1;
        while (!atomicReferenceArray.compareAndSet(i3, obj, obj2)) {
            if (atomicReferenceArray.get(i3) != obj) {
                return false;
            }
        }
        return true;
    }

    public final Object k(int i2) {
        return this.f6503j.get((i2 * 2) + 1);
    }

    public final void l(int i2, boolean z2) {
        if (z2) {
            C0549d dVar = this.f6502i;
            g.b(dVar);
            dVar.H((this.f6672f * ((long) C0551f.f6480b)) + ((long) i2));
        }
        h();
    }

    public final void m(int i2, Object obj) {
        this.f6503j.lazySet(i2 * 2, obj);
    }

    public final void n(int i2, a aVar) {
        this.f6503j.set((i2 * 2) + 1, aVar);
    }
}
