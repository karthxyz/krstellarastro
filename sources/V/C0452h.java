package v;

import androidx.constraintlayout.widget.f;
import java.util.HashSet;
import java.util.Iterator;
import u.C0417c;
import u.d;
import u.e;
import u.h;

/* renamed from: v.h  reason: case insensitive filesystem */
public abstract class C0452h {

    /* renamed from: a  reason: collision with root package name */
    public static final C0446b f5810a = new Object();

    public static boolean a(d dVar) {
        e eVar;
        boolean z2;
        boolean z3;
        int[] iArr = dVar.f5587p0;
        int i2 = iArr[0];
        int i3 = iArr[1];
        d dVar2 = dVar.f5551T;
        if (dVar2 != null) {
            eVar = (e) dVar2;
        } else {
            eVar = null;
        }
        if (eVar != null) {
            int i4 = eVar.f5587p0[0];
        }
        if (eVar != null) {
            int i5 = eVar.f5587p0[1];
        }
        if (i2 == 1 || dVar.A() || i2 == 2 || ((i2 == 3 && dVar.f5589r == 0 && dVar.f5554W == 0.0f && dVar.t(0)) || (i2 == 3 && dVar.f5589r == 1 && dVar.u(0, dVar.q())))) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (i3 == 1 || dVar.B() || i3 == 2 || ((i3 == 3 && dVar.f5590s == 0 && dVar.f5554W == 0.0f && dVar.t(1)) || (i3 == 3 && dVar.f5590s == 1 && dVar.u(1, dVar.k())))) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (dVar.f5554W > 0.0f && (z2 || z3)) {
            return true;
        }
        if (!z2 || !z3) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: type inference failed for: r10v5, types: [v.n, java.lang.Object] */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static v.n b(u.d r7, int r8, java.util.ArrayList r9, v.n r10) {
        /*
            if (r8 != 0) goto L_0x0005
            int r0 = r7.f5583n0
            goto L_0x0007
        L_0x0005:
            int r0 = r7.f5585o0
        L_0x0007:
            r1 = 0
            r2 = -1
            if (r0 == r2) goto L_0x002f
            if (r10 == 0) goto L_0x0011
            int r3 = r10.f5818b
            if (r0 == r3) goto L_0x002f
        L_0x0011:
            r3 = r1
        L_0x0012:
            int r4 = r9.size()
            if (r3 >= r4) goto L_0x0032
            java.lang.Object r4 = r9.get(r3)
            v.n r4 = (v.n) r4
            int r5 = r4.f5818b
            if (r5 != r0) goto L_0x002c
            if (r10 == 0) goto L_0x002a
            r10.c(r8, r4)
            r9.remove(r10)
        L_0x002a:
            r10 = r4
            goto L_0x0032
        L_0x002c:
            int r3 = r3 + 1
            goto L_0x0012
        L_0x002f:
            if (r0 == r2) goto L_0x0032
            return r10
        L_0x0032:
            r0 = 1
            if (r10 != 0) goto L_0x008f
            boolean r3 = r7 instanceof u.i
            if (r3 == 0) goto L_0x006f
            r3 = r7
            u.i r3 = (u.i) r3
            r4 = r1
        L_0x003d:
            int r5 = r3.f5677r0
            if (r4 >= r5) goto L_0x0056
            u.d[] r5 = r3.f5676q0
            r5 = r5[r4]
            if (r8 != 0) goto L_0x004c
            int r6 = r5.f5583n0
            if (r6 == r2) goto L_0x004c
            goto L_0x0057
        L_0x004c:
            if (r8 != r0) goto L_0x0053
            int r6 = r5.f5585o0
            if (r6 == r2) goto L_0x0053
            goto L_0x0057
        L_0x0053:
            int r4 = r4 + 1
            goto L_0x003d
        L_0x0056:
            r6 = r2
        L_0x0057:
            if (r6 == r2) goto L_0x006f
            r3 = r1
        L_0x005a:
            int r4 = r9.size()
            if (r3 >= r4) goto L_0x006f
            java.lang.Object r4 = r9.get(r3)
            v.n r4 = (v.n) r4
            int r5 = r4.f5818b
            if (r5 != r6) goto L_0x006c
            r10 = r4
            goto L_0x006f
        L_0x006c:
            int r3 = r3 + 1
            goto L_0x005a
        L_0x006f:
            if (r10 != 0) goto L_0x008c
            v.n r10 = new v.n
            r10.<init>()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r10.f5817a = r3
            r3 = 0
            r10.f5820d = r3
            r10.f5821e = r2
            int r2 = v.n.f5816f
            int r3 = r2 + 1
            v.n.f5816f = r3
            r10.f5818b = r2
            r10.f5819c = r8
        L_0x008c:
            r9.add(r10)
        L_0x008f:
            java.util.ArrayList r2 = r10.f5817a
            boolean r3 = r2.contains(r7)
            if (r3 == 0) goto L_0x0098
            goto L_0x00d1
        L_0x0098:
            r2.add(r7)
            boolean r2 = r7 instanceof u.h
            if (r2 == 0) goto L_0x00ac
            r2 = r7
            u.h r2 = (u.h) r2
            u.c r3 = r2.f5673t0
            int r2 = r2.f5674u0
            if (r2 != 0) goto L_0x00a9
            r1 = r0
        L_0x00a9:
            r3.c(r1, r9, r10)
        L_0x00ac:
            int r0 = r10.f5818b
            if (r8 != 0) goto L_0x00bd
            r7.f5583n0 = r0
            u.c r0 = r7.f5541I
            r0.c(r8, r9, r10)
            u.c r0 = r7.f5543K
        L_0x00b9:
            r0.c(r8, r9, r10)
            goto L_0x00cc
        L_0x00bd:
            r7.f5585o0 = r0
            u.c r0 = r7.f5542J
            r0.c(r8, r9, r10)
            u.c r0 = r7.f5545M
            r0.c(r8, r9, r10)
            u.c r0 = r7.f5544L
            goto L_0x00b9
        L_0x00cc:
            u.c r7 = r7.f5548P
            r7.c(r8, r9, r10)
        L_0x00d1:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: v.C0452h.b(u.d, int, java.util.ArrayList, v.n):v.n");
    }

    /* JADX WARNING: type inference failed for: r9v7, types: [java.lang.Object, v.b] */
    /* JADX WARNING: type inference failed for: r8v8, types: [java.lang.Object, v.b] */
    /* JADX WARNING: type inference failed for: r3v11, types: [java.lang.Object, v.b] */
    public static void c(int i2, f fVar, d dVar, boolean z2) {
        boolean z3;
        C0417c cVar;
        C0417c cVar2;
        char c3;
        C0417c cVar3;
        C0417c cVar4;
        f fVar2 = fVar;
        d dVar2 = dVar;
        boolean z4 = z2;
        if (!dVar2.f5581m) {
            if (!(dVar2 instanceof e) && dVar.z() && a(dVar)) {
                e.V(dVar2, fVar2, new Object());
            }
            C0417c i3 = dVar2.i(2);
            C0417c i4 = dVar2.i(4);
            int d2 = i3.d();
            int d3 = i4.d();
            HashSet hashSet = i3.f5526a;
            char c4 = 0;
            if (hashSet != null && i3.f5528c) {
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    C0417c cVar5 = (C0417c) it.next();
                    d dVar3 = cVar5.f5529d;
                    int i5 = i2 + 1;
                    boolean a3 = a(dVar3);
                    if (dVar3.z() && a3) {
                        e.V(dVar3, fVar2, new Object());
                    }
                    C0417c cVar6 = dVar3.f5541I;
                    C0417c cVar7 = dVar3.f5543K;
                    if ((cVar5 != cVar6 || (cVar4 = cVar7.f5531f) == null || !cVar4.f5528c) && (cVar5 != cVar7 || (cVar3 = cVar6.f5531f) == null || !cVar3.f5528c)) {
                        c3 = c4;
                    } else {
                        c3 = 1;
                    }
                    int i6 = dVar3.f5587p0[c4];
                    if (i6 != 3 || a3) {
                        if (!dVar3.z()) {
                            if (cVar5 == cVar6 && cVar7.f5531f == null) {
                                int e2 = cVar6.e() + d2;
                                dVar3.J(e2, dVar3.q() + e2);
                            } else if (cVar5 == cVar7 && cVar6.f5531f == null) {
                                int e3 = d2 - cVar7.e();
                                dVar3.J(e3 - dVar3.q(), e3);
                            } else if (c3 != 0 && !dVar3.x()) {
                                d(i5, fVar2, dVar3, z4);
                            }
                            c(i5, fVar2, dVar3, z4);
                        }
                    } else if (i6 == 3 && dVar3.f5593v >= 0 && dVar3.f5592u >= 0 && ((dVar3.f5570g0 == 8 || (dVar3.f5589r == 0 && dVar3.f5554W == 0.0f)) && !dVar3.x() && !dVar3.F && c3 != 0 && !dVar3.x())) {
                        e(i5, dVar2, fVar2, dVar3, z4);
                    }
                    c4 = 0;
                }
            }
            if (!(dVar2 instanceof h)) {
                HashSet hashSet2 = i4.f5526a;
                if (hashSet2 != null && i4.f5528c) {
                    Iterator it2 = hashSet2.iterator();
                    while (it2.hasNext()) {
                        C0417c cVar8 = (C0417c) it2.next();
                        d dVar4 = cVar8.f5529d;
                        int i7 = i2 + 1;
                        boolean a4 = a(dVar4);
                        if (dVar4.z() && a4) {
                            e.V(dVar4, fVar2, new Object());
                        }
                        C0417c cVar9 = dVar4.f5541I;
                        C0417c cVar10 = dVar4.f5543K;
                        if ((cVar8 != cVar9 || (cVar2 = cVar10.f5531f) == null || !cVar2.f5528c) && (cVar8 != cVar10 || (cVar = cVar9.f5531f) == null || !cVar.f5528c)) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        int i8 = dVar4.f5587p0[0];
                        if (i8 != 3 || a4) {
                            if (!dVar4.z()) {
                                if (cVar8 == cVar9 && cVar10.f5531f == null) {
                                    int e4 = cVar9.e() + d3;
                                    dVar4.J(e4, dVar4.q() + e4);
                                } else if (cVar8 == cVar10 && cVar9.f5531f == null) {
                                    int e5 = d3 - cVar10.e();
                                    dVar4.J(e5 - dVar4.q(), e5);
                                } else if (z3 && !dVar4.x()) {
                                    d(i7, fVar2, dVar4, z4);
                                }
                                c(i7, fVar2, dVar4, z4);
                            }
                        } else if (i8 == 3 && dVar4.f5593v >= 0 && dVar4.f5592u >= 0) {
                            if (dVar4.f5570g0 != 8) {
                                if (dVar4.f5589r == 0) {
                                    if (dVar4.f5554W != 0.0f) {
                                    }
                                }
                            }
                            if (!dVar4.x() && !dVar4.F && z3 && !dVar4.x()) {
                                e(i7, dVar2, fVar2, dVar4, z4);
                            }
                        }
                    }
                }
                dVar2.f5581m = true;
            }
        }
    }

    public static void d(int i2, f fVar, d dVar, boolean z2) {
        float f2;
        float f3 = dVar.f5565d0;
        C0417c cVar = dVar.f5541I;
        int d2 = cVar.f5531f.d();
        C0417c cVar2 = dVar.f5543K;
        int d3 = cVar2.f5531f.d();
        int e2 = cVar.e() + d2;
        int e3 = d3 - cVar2.e();
        if (d2 == d3) {
            f3 = 0.5f;
        } else {
            d2 = e2;
            d3 = e3;
        }
        int q2 = dVar.q();
        int i3 = (d3 - d2) - q2;
        if (d2 > d3) {
            i3 = (d2 - d3) - q2;
        }
        if (i3 > 0) {
            f2 = (f3 * ((float) i3)) + 0.5f;
        } else {
            f2 = f3 * ((float) i3);
        }
        int i4 = ((int) f2) + d2;
        int i5 = i4 + q2;
        if (d2 > d3) {
            i5 = i4 - q2;
        }
        dVar.J(i4, i5);
        c(i2 + 1, fVar, dVar, z2);
    }

    public static void e(int i2, d dVar, f fVar, d dVar2, boolean z2) {
        float f2 = dVar2.f5565d0;
        C0417c cVar = dVar2.f5541I;
        int e2 = cVar.e() + cVar.f5531f.d();
        C0417c cVar2 = dVar2.f5543K;
        int d2 = cVar2.f5531f.d() - cVar2.e();
        if (d2 >= e2) {
            int q2 = dVar2.q();
            if (dVar2.f5570g0 != 8) {
                int i3 = dVar2.f5589r;
                if (i3 == 2) {
                    if (!(dVar instanceof e)) {
                        dVar = dVar.f5551T;
                    }
                    q2 = (int) (dVar2.f5565d0 * 0.5f * ((float) dVar.q()));
                } else if (i3 == 0) {
                    q2 = d2 - e2;
                }
                q2 = Math.max(dVar2.f5592u, q2);
                int i4 = dVar2.f5593v;
                if (i4 > 0) {
                    q2 = Math.min(i4, q2);
                }
            }
            int i5 = e2 + ((int) ((f2 * ((float) ((d2 - e2) - q2))) + 0.5f));
            dVar2.J(i5, q2 + i5);
            c(i2 + 1, fVar, dVar2, z2);
        }
    }

    public static void f(int i2, f fVar, d dVar) {
        float f2;
        float f3 = dVar.f5567e0;
        C0417c cVar = dVar.f5542J;
        int d2 = cVar.f5531f.d();
        C0417c cVar2 = dVar.f5544L;
        int d3 = cVar2.f5531f.d();
        int e2 = cVar.e() + d2;
        int e3 = d3 - cVar2.e();
        if (d2 == d3) {
            f3 = 0.5f;
        } else {
            d2 = e2;
            d3 = e3;
        }
        int k2 = dVar.k();
        int i3 = (d3 - d2) - k2;
        if (d2 > d3) {
            i3 = (d2 - d3) - k2;
        }
        if (i3 > 0) {
            f2 = (f3 * ((float) i3)) + 0.5f;
        } else {
            f2 = f3 * ((float) i3);
        }
        int i4 = (int) f2;
        int i5 = d2 + i4;
        int i6 = i5 + k2;
        if (d2 > d3) {
            i5 = d2 - i4;
            i6 = i5 - k2;
        }
        dVar.K(i5, i6);
        i(i2 + 1, fVar, dVar);
    }

    public static void g(int i2, d dVar, f fVar, d dVar2) {
        float f2 = dVar2.f5567e0;
        C0417c cVar = dVar2.f5542J;
        int e2 = cVar.e() + cVar.f5531f.d();
        C0417c cVar2 = dVar2.f5544L;
        int d2 = cVar2.f5531f.d() - cVar2.e();
        if (d2 >= e2) {
            int k2 = dVar2.k();
            if (dVar2.f5570g0 != 8) {
                int i3 = dVar2.f5590s;
                if (i3 == 2) {
                    if (!(dVar instanceof e)) {
                        dVar = dVar.f5551T;
                    }
                    k2 = (int) (f2 * 0.5f * ((float) dVar.k()));
                } else if (i3 == 0) {
                    k2 = d2 - e2;
                }
                k2 = Math.max(dVar2.f5595x, k2);
                int i4 = dVar2.f5596y;
                if (i4 > 0) {
                    k2 = Math.min(i4, k2);
                }
            }
            int i5 = e2 + ((int) ((f2 * ((float) ((d2 - e2) - k2))) + 0.5f));
            dVar2.K(i5, k2 + i5);
            i(i2 + 1, fVar, dVar2);
        }
    }

    public static boolean h(int i2, int i3, int i4, int i5) {
        boolean z2;
        boolean z3;
        if (i4 == 1 || i4 == 2 || (i4 == 4 && i2 != 2)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (i5 == 1 || i5 == 2 || (i5 == 4 && i3 != 2)) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z2 || z3) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: type inference failed for: r10v7, types: [java.lang.Object, v.b] */
    /* JADX WARNING: type inference failed for: r10v14, types: [java.lang.Object, v.b] */
    /* JADX WARNING: type inference failed for: r15v2, types: [java.lang.Object, v.b] */
    /* JADX WARNING: type inference failed for: r2v5, types: [java.lang.Object, v.b] */
    public static void i(int i2, f fVar, d dVar) {
        C0417c cVar;
        boolean z2;
        C0417c cVar2;
        C0417c cVar3;
        boolean z3;
        C0417c cVar4;
        C0417c cVar5;
        f fVar2 = fVar;
        d dVar2 = dVar;
        if (!dVar2.n) {
            if (!(dVar2 instanceof e) && dVar.z() && a(dVar)) {
                e.V(dVar2, fVar2, new Object());
            }
            C0417c i3 = dVar2.i(3);
            C0417c i4 = dVar2.i(5);
            int d2 = i3.d();
            int d3 = i4.d();
            HashSet hashSet = i3.f5526a;
            if (hashSet != null && i3.f5528c) {
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    C0417c cVar6 = (C0417c) it.next();
                    d dVar3 = cVar6.f5529d;
                    int i5 = i2 + 1;
                    boolean a3 = a(dVar3);
                    if (dVar3.z() && a3) {
                        e.V(dVar3, fVar2, new Object());
                    }
                    C0417c cVar7 = dVar3.f5542J;
                    C0417c cVar8 = dVar3.f5544L;
                    if ((cVar6 != cVar7 || (cVar5 = cVar8.f5531f) == null || !cVar5.f5528c) && (cVar6 != cVar8 || (cVar4 = cVar7.f5531f) == null || !cVar4.f5528c)) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    int i6 = dVar3.f5587p0[1];
                    if (i6 != 3 || a3) {
                        if (!dVar3.z()) {
                            if (cVar6 == cVar7 && cVar8.f5531f == null) {
                                int e2 = cVar7.e() + d2;
                                dVar3.K(e2, dVar3.k() + e2);
                            } else if (cVar6 == cVar8 && cVar7.f5531f == null) {
                                int e3 = d2 - cVar8.e();
                                dVar3.K(e3 - dVar3.k(), e3);
                            } else if (z3 && !dVar3.y()) {
                                f(i5, fVar2, dVar3);
                            }
                            i(i5, fVar2, dVar3);
                        }
                    } else if (i6 == 3 && dVar3.f5596y >= 0 && dVar3.f5595x >= 0) {
                        if ((dVar3.f5570g0 == 8 || (dVar3.f5590s == 0 && dVar3.f5554W == 0.0f)) && !dVar3.y() && !dVar3.F && z3 && !dVar3.y()) {
                            g(i5, dVar2, fVar2, dVar3);
                        }
                    }
                }
            }
            if (!(dVar2 instanceof h)) {
                HashSet hashSet2 = i4.f5526a;
                if (hashSet2 != null && i4.f5528c) {
                    Iterator it2 = hashSet2.iterator();
                    while (it2.hasNext()) {
                        C0417c cVar9 = (C0417c) it2.next();
                        d dVar4 = cVar9.f5529d;
                        int i7 = i2 + 1;
                        boolean a4 = a(dVar4);
                        if (dVar4.z() && a4) {
                            e.V(dVar4, fVar2, new Object());
                        }
                        C0417c cVar10 = dVar4.f5542J;
                        C0417c cVar11 = dVar4.f5544L;
                        if ((cVar9 != cVar10 || (cVar3 = cVar11.f5531f) == null || !cVar3.f5528c) && (cVar9 != cVar11 || (cVar2 = cVar10.f5531f) == null || !cVar2.f5528c)) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        int i8 = dVar4.f5587p0[1];
                        if (i8 != 3 || a4) {
                            if (!dVar4.z()) {
                                if (cVar9 == cVar10 && cVar11.f5531f == null) {
                                    int e4 = cVar10.e() + d3;
                                    dVar4.K(e4, dVar4.k() + e4);
                                } else if (cVar9 == cVar11 && cVar10.f5531f == null) {
                                    int e5 = d3 - cVar11.e();
                                    dVar4.K(e5 - dVar4.k(), e5);
                                } else if (z2 && !dVar4.y()) {
                                    f(i7, fVar2, dVar4);
                                }
                                i(i7, fVar2, dVar4);
                            }
                        } else if (i8 == 3 && dVar4.f5596y >= 0 && dVar4.f5595x >= 0) {
                            if (dVar4.f5570g0 != 8) {
                                if (dVar4.f5590s == 0) {
                                    if (dVar4.f5554W != 0.0f) {
                                    }
                                }
                            }
                            if (!dVar4.y() && !dVar4.F && z2 && !dVar4.y()) {
                                g(i7, dVar2, fVar2, dVar4);
                            }
                        }
                    }
                }
                C0417c i9 = dVar2.i(6);
                if (i9.f5526a != null && i9.f5528c) {
                    int d4 = i9.d();
                    Iterator it3 = i9.f5526a.iterator();
                    while (it3.hasNext()) {
                        C0417c cVar12 = (C0417c) it3.next();
                        d dVar5 = cVar12.f5529d;
                        int i10 = i2 + 1;
                        boolean a5 = a(dVar5);
                        if (dVar5.z() && a5) {
                            e.V(dVar5, fVar2, new Object());
                        }
                        if ((dVar5.f5587p0[1] != 3 || a5) && !dVar5.z() && cVar12 == (cVar = dVar5.f5545M)) {
                            int e6 = cVar12.e() + d4;
                            if (dVar5.f5538E) {
                                int i11 = e6 - dVar5.f5559a0;
                                int i12 = dVar5.f5553V + i11;
                                dVar5.f5557Z = i11;
                                dVar5.f5542J.l(i11);
                                dVar5.f5544L.l(i12);
                                cVar.l(e6);
                                dVar5.f5579l = true;
                            }
                            try {
                                i(i10, fVar2, dVar5);
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                }
                dVar2.n = true;
            }
        }
    }
}
