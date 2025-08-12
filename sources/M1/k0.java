package m1;

import T0.d;
import W0.i;
import r1.C0560a;
import r1.t;

public final class k0 extends t {

    /* renamed from: i  reason: collision with root package name */
    public final ThreadLocal f6422i;
    private volatile boolean threadLocalIsSet;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public k0(W0.d r3, W0.i r4) {
        /*
            r2 = this;
            m1.l0 r0 = m1.l0.f6428c
            W0.g r1 = r4.e(r0)
            if (r1 != 0) goto L_0x000d
            W0.i r0 = r4.l(r0)
            goto L_0x000e
        L_0x000d:
            r0 = r4
        L_0x000e:
            r2.<init>(r3, r0)
            java.lang.ThreadLocal r0 = new java.lang.ThreadLocal
            r0.<init>()
            r2.f6422i = r0
            W0.i r3 = r3.g()
            W0.e r0 = W0.e.f1847c
            W0.g r3 = r3.e(r0)
            boolean r3 = r3 instanceof m1.r
            if (r3 != 0) goto L_0x0031
            r3 = 0
            java.lang.Object r3 = r1.C0560a.m(r4, r3)
            r1.C0560a.h(r4, r3)
            r2.Y(r4, r3)
        L_0x0031:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: m1.k0.<init>(W0.d, W0.i):void");
    }

    public final boolean X() {
        boolean z2;
        if (!this.threadLocalIsSet || this.f6422i.get() != null) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.f6422i.remove();
        return !z2;
    }

    public final void Y(i iVar, Object obj) {
        this.threadLocalIsSet = true;
        this.f6422i.set(new d(iVar, obj));
    }

    public final void s(Object obj) {
        if (this.threadLocalIsSet) {
            d dVar = (d) this.f6422i.get();
            if (dVar != null) {
                C0560a.h((i) dVar.f1769c, dVar.f1770d);
            }
            this.f6422i.remove();
        }
        Object n = C0541v.n(obj);
        W0.d dVar2 = this.g;
        i g = dVar2.g();
        k0 k0Var = null;
        Object m2 = C0560a.m(g, k0Var);
        if (m2 != C0560a.f6639f) {
            k0Var = C0541v.q(dVar2, g, m2);
        }
        try {
            this.g.i(n);
        } finally {
            if (k0Var == null || k0Var.X()) {
                C0560a.h(g, m2);
            }
        }
    }
}
