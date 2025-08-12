package u;

import java.util.ArrayList;
import s.b;
import s.c;
import s.f;
import s.g;

public final class h extends d {

    /* renamed from: q0  reason: collision with root package name */
    public float f5670q0 = -1.0f;

    /* renamed from: r0  reason: collision with root package name */
    public int f5671r0 = -1;

    /* renamed from: s0  reason: collision with root package name */
    public int f5672s0 = -1;

    /* renamed from: t0  reason: collision with root package name */
    public C0417c f5673t0 = this.f5542J;

    /* renamed from: u0  reason: collision with root package name */
    public int f5674u0;

    /* renamed from: v0  reason: collision with root package name */
    public boolean f5675v0;

    public h() {
        this.f5674u0 = 0;
        this.f5550R.clear();
        this.f5550R.add(this.f5673t0);
        int length = this.f5549Q.length;
        for (int i2 = 0; i2 < length; i2++) {
            this.f5549Q[i2] = this.f5673t0;
        }
    }

    public final boolean A() {
        return this.f5675v0;
    }

    public final boolean B() {
        return this.f5675v0;
    }

    public final void Q(c cVar, boolean z2) {
        if (this.f5551T != null) {
            C0417c cVar2 = this.f5673t0;
            cVar.getClass();
            int n = c.n(cVar2);
            if (this.f5674u0 == 1) {
                this.f5556Y = n;
                this.f5557Z = 0;
                L(this.f5551T.k());
                O(0);
                return;
            }
            this.f5556Y = 0;
            this.f5557Z = n;
            O(this.f5551T.q());
            L(0);
        }
    }

    public final void R(int i2) {
        this.f5673t0.l(i2);
        this.f5675v0 = true;
    }

    public final void S(int i2) {
        C0417c cVar;
        if (this.f5674u0 != i2) {
            this.f5674u0 = i2;
            ArrayList arrayList = this.f5550R;
            arrayList.clear();
            if (this.f5674u0 == 1) {
                cVar = this.f5541I;
            } else {
                cVar = this.f5542J;
            }
            this.f5673t0 = cVar;
            arrayList.add(this.f5673t0);
            C0417c[] cVarArr = this.f5549Q;
            int length = cVarArr.length;
            for (int i3 = 0; i3 < length; i3++) {
                cVarArr[i3] = this.f5673t0;
            }
        }
    }

    public final void b(c cVar, boolean z2) {
        boolean z3;
        g k2;
        g k3;
        g k4;
        e eVar = (e) this.f5551T;
        if (eVar != null) {
            C0417c i2 = eVar.i(2);
            C0417c i3 = eVar.i(4);
            d dVar = this.f5551T;
            boolean z4 = true;
            if (dVar == null || dVar.f5587p0[0] != 2) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (this.f5674u0 == 0) {
                i2 = eVar.i(3);
                i3 = eVar.i(5);
                d dVar2 = this.f5551T;
                if (dVar2 == null || dVar2.f5587p0[1] != 2) {
                    z4 = false;
                }
                z3 = z4;
            }
            if (this.f5675v0) {
                C0417c cVar2 = this.f5673t0;
                if (cVar2.f5528c) {
                    g k5 = cVar.k(cVar2);
                    cVar.d(k5, this.f5673t0.d());
                    if (this.f5671r0 != -1) {
                        if (z3) {
                            k4 = cVar.k(i3);
                        }
                        this.f5675v0 = false;
                        return;
                    }
                    if (this.f5672s0 != -1 && z3) {
                        k4 = cVar.k(i3);
                        cVar.f(k5, cVar.k(i2), 0, 5);
                    }
                    this.f5675v0 = false;
                    return;
                    cVar.f(k4, k5, 0, 5);
                    this.f5675v0 = false;
                    return;
                }
            }
            if (this.f5671r0 != -1) {
                k2 = cVar.k(this.f5673t0);
                cVar.e(k2, cVar.k(i2), this.f5671r0, 8);
                if (z3) {
                    k3 = cVar.k(i3);
                } else {
                    return;
                }
            } else if (this.f5672s0 != -1) {
                k2 = cVar.k(this.f5673t0);
                k3 = cVar.k(i3);
                cVar.e(k2, k3, -this.f5672s0, 8);
                if (z3) {
                    cVar.f(k2, cVar.k(i2), 0, 5);
                } else {
                    return;
                }
            } else if (this.f5670q0 != -1.0f) {
                g k6 = cVar.k(this.f5673t0);
                g k7 = cVar.k(i3);
                float f2 = this.f5670q0;
                b l2 = cVar.l();
                l2.f5360d.j(k6, -1.0f);
                l2.f5360d.j(k7, f2);
                cVar.c(l2);
                return;
            } else {
                return;
            }
            cVar.f(k3, k2, 0, 5);
        }
    }

    public final boolean c() {
        return true;
    }

    public final C0417c i(int i2) {
        int d2 = f.d(i2);
        if (d2 != 1) {
            if (d2 != 2) {
                if (d2 != 3) {
                    if (d2 != 4) {
                        return null;
                    }
                }
            }
            if (this.f5674u0 == 0) {
                return this.f5673t0;
            }
            return null;
        }
        if (this.f5674u0 == 1) {
            return this.f5673t0;
        }
        return null;
    }
}
