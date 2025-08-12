package u;

import com.google.common.math.a;
import s.b;
import s.c;
import s.f;
import s.g;

/* renamed from: u.a  reason: case insensitive filesystem */
public final class C0415a extends i {

    /* renamed from: s0  reason: collision with root package name */
    public int f5507s0;

    /* renamed from: t0  reason: collision with root package name */
    public boolean f5508t0;

    /* renamed from: u0  reason: collision with root package name */
    public int f5509u0;

    /* renamed from: v0  reason: collision with root package name */
    public boolean f5510v0;

    public final boolean A() {
        return this.f5510v0;
    }

    public final boolean B() {
        return this.f5510v0;
    }

    public final boolean T() {
        int i2;
        C0417c i3;
        C0417c i4;
        C0417c i5;
        int i6;
        int i7;
        boolean z2 = true;
        int i8 = 0;
        while (true) {
            i2 = this.f5677r0;
            if (i8 >= i2) {
                break;
            }
            d dVar = this.f5676q0[i8];
            if ((this.f5508t0 || dVar.c()) && ((((i6 = this.f5507s0) == 0 || i6 == 1) && !dVar.A()) || (((i7 = this.f5507s0) == 2 || i7 == 3) && !dVar.B()))) {
                z2 = false;
            }
            i8++;
        }
        if (!z2 || i2 <= 0) {
            return false;
        }
        int i9 = 0;
        boolean z3 = false;
        for (int i10 = 0; i10 < this.f5677r0; i10++) {
            d dVar2 = this.f5676q0[i10];
            if (this.f5508t0 || dVar2.c()) {
                if (!z3) {
                    int i11 = this.f5507s0;
                    if (i11 == 0) {
                        i5 = dVar2.i(2);
                    } else if (i11 == 1) {
                        i5 = dVar2.i(4);
                    } else if (i11 == 2) {
                        i5 = dVar2.i(3);
                    } else {
                        if (i11 == 3) {
                            i5 = dVar2.i(5);
                        }
                        z3 = true;
                    }
                    i9 = i5.d();
                    z3 = true;
                }
                int i12 = this.f5507s0;
                if (i12 == 0) {
                    i4 = dVar2.i(2);
                } else {
                    if (i12 == 1) {
                        i3 = dVar2.i(4);
                    } else if (i12 == 2) {
                        i4 = dVar2.i(3);
                    } else if (i12 == 3) {
                        i3 = dVar2.i(5);
                    }
                    i9 = Math.max(i9, i3.d());
                }
                i9 = Math.min(i9, i4.d());
            }
        }
        int i13 = i9 + this.f5509u0;
        int i14 = this.f5507s0;
        if (i14 == 0 || i14 == 1) {
            J(i13, i13);
        } else {
            K(i13, i13);
        }
        this.f5510v0 = true;
        return true;
    }

    public final int U() {
        int i2 = this.f5507s0;
        if (i2 == 0 || i2 == 1) {
            return 0;
        }
        if (i2 == 2 || i2 == 3) {
            return 1;
        }
        return -1;
    }

    public final void b(c cVar, boolean z2) {
        boolean z3;
        boolean z4;
        boolean z5;
        int i2;
        g gVar;
        C0417c cVar2;
        int i3;
        int i4;
        int i5;
        g gVar2;
        int i6;
        c cVar3 = cVar;
        C0417c[] cVarArr = this.f5549Q;
        C0417c cVar4 = this.f5541I;
        cVarArr[0] = cVar4;
        C0417c cVar5 = this.f5542J;
        int i7 = 2;
        cVarArr[2] = cVar5;
        C0417c cVar6 = this.f5543K;
        cVarArr[1] = cVar6;
        C0417c cVar7 = this.f5544L;
        cVarArr[3] = cVar7;
        for (C0417c cVar8 : cVarArr) {
            cVar8.f5533i = cVar3.k(cVar8);
        }
        int i8 = this.f5507s0;
        if (i8 >= 0 && i8 < 4) {
            C0417c cVar9 = cVarArr[i8];
            if (!this.f5510v0) {
                T();
            }
            if (this.f5510v0) {
                this.f5510v0 = false;
                int i9 = this.f5507s0;
                if (i9 == 0 || i9 == 1) {
                    cVar3.d(cVar4.f5533i, this.f5556Y);
                    gVar2 = cVar6.f5533i;
                    i6 = this.f5556Y;
                } else if (i9 == 2 || i9 == 3) {
                    cVar3.d(cVar5.f5533i, this.f5557Z);
                    gVar2 = cVar7.f5533i;
                    i6 = this.f5557Z;
                } else {
                    return;
                }
                cVar3.d(gVar2, i6);
                return;
            }
            int i10 = 0;
            while (true) {
                if (i10 >= this.f5677r0) {
                    z3 = false;
                    break;
                }
                d dVar = this.f5676q0[i10];
                if ((this.f5508t0 || dVar.c()) && ((((i5 = this.f5507s0) == 0 || i5 == 1) && dVar.f5587p0[0] == 3 && dVar.f5541I.f5531f != null && dVar.f5543K.f5531f != null) || ((i5 == 2 || i5 == 3) && dVar.f5587p0[1] == 3 && dVar.f5542J.f5531f != null && dVar.f5544L.f5531f != null))) {
                    z3 = true;
                } else {
                    i10++;
                }
            }
            if (cVar4.g() || cVar6.g()) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (cVar5.g() || cVar7.g()) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (z3 || (((i4 = this.f5507s0) != 0 || !z4) && ((i4 != 2 || !z5) && ((i4 != 1 || !z4) && (i4 != 3 || !z5))))) {
                i2 = 4;
            } else {
                i2 = 5;
            }
            int i11 = 0;
            while (i11 < this.f5677r0) {
                d dVar2 = this.f5676q0[i11];
                if (this.f5508t0 || dVar2.c()) {
                    g k2 = cVar3.k(dVar2.f5549Q[this.f5507s0]);
                    int i12 = this.f5507s0;
                    C0417c cVar10 = dVar2.f5549Q[i12];
                    cVar10.f5533i = k2;
                    C0417c cVar11 = cVar10.f5531f;
                    if (cVar11 == null || cVar11.f5529d != this) {
                        i3 = 0;
                    } else {
                        i3 = cVar10.g;
                    }
                    if (i12 == 0 || i12 == i7) {
                        b l2 = cVar.l();
                        g m2 = cVar.m();
                        m2.g = 0;
                        l2.c(cVar9.f5533i, k2, m2, this.f5509u0 - i3);
                        cVar3.c(l2);
                    } else {
                        b l3 = cVar.l();
                        g m3 = cVar.m();
                        m3.g = 0;
                        l3.b(cVar9.f5533i, k2, m3, this.f5509u0 + i3);
                        cVar3.c(l3);
                    }
                    cVar3.e(cVar9.f5533i, k2, this.f5509u0 + i3, i2);
                }
                i11++;
                i7 = 2;
            }
            int i13 = this.f5507s0;
            if (i13 == 0) {
                cVar3.e(cVar6.f5533i, cVar4.f5533i, 0, 8);
                cVar3.e(cVar4.f5533i, this.f5551T.f5543K.f5533i, 0, 4);
                gVar = cVar4.f5533i;
                cVar2 = this.f5551T.f5541I;
            } else if (i13 == 1) {
                cVar3.e(cVar4.f5533i, cVar6.f5533i, 0, 8);
                cVar3.e(cVar4.f5533i, this.f5551T.f5541I.f5533i, 0, 4);
                gVar = cVar4.f5533i;
                cVar2 = this.f5551T.f5543K;
            } else if (i13 == 2) {
                cVar3.e(cVar7.f5533i, cVar5.f5533i, 0, 8);
                cVar3.e(cVar5.f5533i, this.f5551T.f5544L.f5533i, 0, 4);
                gVar = cVar5.f5533i;
                cVar2 = this.f5551T.f5542J;
            } else if (i13 == 3) {
                cVar3.e(cVar5.f5533i, cVar7.f5533i, 0, 8);
                cVar3.e(cVar5.f5533i, this.f5551T.f5542J.f5533i, 0, 4);
                gVar = cVar5.f5533i;
                cVar2 = this.f5551T.f5544L;
            } else {
                return;
            }
            cVar3.e(gVar, cVar2.f5533i, 0, 0);
        }
    }

    public final boolean c() {
        return true;
    }

    public final String toString() {
        String j2 = a.j(new StringBuilder("[Barrier] "), this.f5572h0, " {");
        for (int i2 = 0; i2 < this.f5677r0; i2++) {
            d dVar = this.f5676q0[i2];
            if (i2 > 0) {
                j2 = a.g(j2, ", ");
            }
            StringBuilder b3 = f.b(j2);
            b3.append(dVar.f5572h0);
            j2 = b3.toString();
        }
        return a.g(j2, "}");
    }
}
