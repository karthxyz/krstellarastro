package v;

import s.f;
import u.d;

public final class m extends o {

    /* renamed from: k  reason: collision with root package name */
    public C0450f f5814k;

    /* renamed from: l  reason: collision with root package name */
    public C0445a f5815l;

    public final void a(C0448d dVar) {
        float f2;
        int i2;
        float f3;
        if (f.d(this.f5830j) != 3) {
            C0451g gVar = this.f5826e;
            if (gVar.f5800c && !gVar.f5806j && this.f5825d == 3) {
                d dVar2 = this.f5823b;
                int i3 = dVar2.f5590s;
                if (i3 == 2) {
                    d dVar3 = dVar2.f5551T;
                    if (dVar3 != null) {
                        C0451g gVar2 = dVar3.f5566e.f5826e;
                        if (gVar2.f5806j) {
                            f2 = ((float) gVar2.g) * dVar2.f5597z;
                            i2 = (int) (f2 + 0.5f);
                        }
                    }
                } else if (i3 == 3) {
                    C0451g gVar3 = dVar2.f5564d.f5826e;
                    if (gVar3.f5806j) {
                        int i4 = dVar2.f5555X;
                        if (i4 == -1) {
                            f3 = (float) gVar3.g;
                        } else if (i4 == 0) {
                            f2 = ((float) gVar3.g) * dVar2.f5554W;
                            i2 = (int) (f2 + 0.5f);
                        } else if (i4 != 1) {
                            i2 = 0;
                        } else {
                            f3 = (float) gVar3.g;
                        }
                        f2 = f3 / dVar2.f5554W;
                        i2 = (int) (f2 + 0.5f);
                    }
                }
                gVar.d(i2);
            }
            C0450f fVar = this.f5828h;
            if (fVar.f5800c) {
                C0450f fVar2 = this.f5829i;
                if (fVar2.f5800c) {
                    if (!fVar.f5806j || !fVar2.f5806j || !gVar.f5806j) {
                        if (!gVar.f5806j && this.f5825d == 3) {
                            d dVar4 = this.f5823b;
                            if (dVar4.f5589r == 0 && !dVar4.y()) {
                                int i5 = ((C0450f) fVar.f5808l.get(0)).g + fVar.f5803f;
                                int i6 = ((C0450f) fVar2.f5808l.get(0)).g + fVar2.f5803f;
                                fVar.d(i5);
                                fVar2.d(i6);
                                gVar.d(i6 - i5);
                                return;
                            }
                        }
                        if (!gVar.f5806j && this.f5825d == 3 && this.f5822a == 1 && fVar.f5808l.size() > 0 && fVar2.f5808l.size() > 0) {
                            int i7 = (((C0450f) fVar2.f5808l.get(0)).g + fVar2.f5803f) - (((C0450f) fVar.f5808l.get(0)).g + fVar.f5803f);
                            int i8 = gVar.f5809m;
                            if (i7 < i8) {
                                gVar.d(i7);
                            } else {
                                gVar.d(i8);
                            }
                        }
                        if (gVar.f5806j && fVar.f5808l.size() > 0 && fVar2.f5808l.size() > 0) {
                            C0450f fVar3 = (C0450f) fVar.f5808l.get(0);
                            C0450f fVar4 = (C0450f) fVar2.f5808l.get(0);
                            int i9 = fVar3.g;
                            int i10 = fVar.f5803f + i9;
                            int i11 = fVar4.g;
                            int i12 = fVar2.f5803f + i11;
                            float f4 = this.f5823b.f5567e0;
                            if (fVar3 == fVar4) {
                                f4 = 0.5f;
                            } else {
                                i9 = i10;
                                i11 = i12;
                            }
                            fVar.d((int) ((((float) ((i11 - i9) - gVar.g)) * f4) + ((float) i9) + 0.5f));
                            fVar2.d(fVar.g + gVar.g);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        d dVar5 = this.f5823b;
        l(dVar5.f5542J, dVar5.f5544L, 1);
    }

    /* JADX WARNING: type inference failed for: r0v116, types: [v.a, v.g] */
    /* JADX WARNING: Code restructure failed: missing block: B:103:0x025b, code lost:
        if (r14.f5823b.f5538E != false) goto L_0x025d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:117:0x0298, code lost:
        if (r0.f5825d == 3) goto L_0x030c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:123:0x02be, code lost:
        if (r14.f5823b.f5538E != false) goto L_0x025d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:141:0x030a, code lost:
        if (r0.f5825d == 3) goto L_0x030c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0088, code lost:
        r0 = r14.f5823b;
     */
    /* JADX WARNING: Removed duplicated region for block: B:145:0x0328  */
    /* JADX WARNING: Removed duplicated region for block: B:158:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void d() {
        /*
            r14 = this;
            u.d r0 = r14.f5823b
            boolean r1 = r0.f5558a
            v.g r2 = r14.f5826e
            if (r1 == 0) goto L_0x000f
            int r0 = r0.k()
            r2.d(r0)
        L_0x000f:
            boolean r0 = r2.f5806j
            v.f r1 = r14.f5829i
            v.f r3 = r14.f5828h
            r4 = 3
            r5 = 1
            r6 = 4
            if (r0 != 0) goto L_0x0084
            u.d r0 = r14.f5823b
            int[] r7 = r0.f5587p0
            r7 = r7[r5]
            r14.f5825d = r7
            boolean r0 = r0.f5538E
            if (r0 == 0) goto L_0x002d
            v.a r0 = new v.a
            r0.<init>(r14)
            r14.f5815l = r0
        L_0x002d:
            int r0 = r14.f5825d
            if (r0 == r4) goto L_0x00b2
            if (r0 != r6) goto L_0x0078
            u.d r7 = r14.f5823b
            u.d r7 = r7.f5551T
            if (r7 == 0) goto L_0x0078
            int[] r8 = r7.f5587p0
            r8 = r8[r5]
            if (r8 != r5) goto L_0x0078
            int r0 = r7.k()
            u.d r4 = r14.f5823b
            u.c r4 = r4.f5542J
            int r4 = r4.e()
            int r0 = r0 - r4
            u.d r4 = r14.f5823b
            u.c r4 = r4.f5544L
            int r4 = r4.e()
            int r0 = r0 - r4
            v.m r4 = r7.f5566e
            v.f r4 = r4.f5828h
            u.d r5 = r14.f5823b
            u.c r5 = r5.f5542J
            int r5 = r5.e()
            v.o.b(r3, r4, r5)
            v.m r3 = r7.f5566e
            v.f r3 = r3.f5829i
            u.d r4 = r14.f5823b
            u.c r4 = r4.f5544L
            int r4 = r4.e()
            int r4 = -r4
            v.o.b(r1, r3, r4)
            r2.d(r0)
            return
        L_0x0078:
            if (r0 != r5) goto L_0x00b2
            u.d r0 = r14.f5823b
            int r0 = r0.k()
            r2.d(r0)
            goto L_0x00b2
        L_0x0084:
            int r0 = r14.f5825d
            if (r0 != r6) goto L_0x00b2
            u.d r0 = r14.f5823b
            u.d r7 = r0.f5551T
            if (r7 == 0) goto L_0x00b2
            int[] r8 = r7.f5587p0
            r8 = r8[r5]
            if (r8 != r5) goto L_0x00b2
            v.m r2 = r7.f5566e
            v.f r2 = r2.f5828h
            u.c r0 = r0.f5542J
            int r0 = r0.e()
            v.o.b(r3, r2, r0)
            v.m r0 = r7.f5566e
            v.f r0 = r0.f5829i
            u.d r2 = r14.f5823b
            u.c r2 = r2.f5544L
            int r2 = r2.e()
            int r2 = -r2
            v.o.b(r1, r0, r2)
            return
        L_0x00b2:
            boolean r0 = r2.f5806j
            v.f r7 = r14.f5814k
            r8 = 0
            r9 = 2
            if (r0 == 0) goto L_0x01c5
            u.d r10 = r14.f5823b
            boolean r11 = r10.f5558a
            if (r11 == 0) goto L_0x01c5
            u.c[] r0 = r10.f5549Q
            r11 = r0[r9]
            u.c r12 = r11.f5531f
            if (r12 == 0) goto L_0x0132
            r13 = r0[r4]
            u.c r13 = r13.f5531f
            if (r13 == 0) goto L_0x0132
            boolean r0 = r10.y()
            if (r0 == 0) goto L_0x00ee
            u.d r0 = r14.f5823b
            u.c[] r0 = r0.f5549Q
            r0 = r0[r9]
            int r0 = r0.e()
            r3.f5803f = r0
            u.d r0 = r14.f5823b
            u.c[] r0 = r0.f5549Q
            r0 = r0[r4]
            int r0 = r0.e()
            int r0 = -r0
            r1.f5803f = r0
            goto L_0x0125
        L_0x00ee:
            u.d r0 = r14.f5823b
            u.c[] r0 = r0.f5549Q
            r0 = r0[r9]
            v.f r0 = v.o.h(r0)
            if (r0 == 0) goto L_0x0107
            u.d r2 = r14.f5823b
            u.c[] r2 = r2.f5549Q
            r2 = r2[r9]
            int r2 = r2.e()
            v.o.b(r3, r0, r2)
        L_0x0107:
            u.d r0 = r14.f5823b
            u.c[] r0 = r0.f5549Q
            r0 = r0[r4]
            v.f r0 = v.o.h(r0)
            if (r0 == 0) goto L_0x0121
            u.d r2 = r14.f5823b
            u.c[] r2 = r2.f5549Q
            r2 = r2[r4]
            int r2 = r2.e()
            int r2 = -r2
            v.o.b(r1, r0, r2)
        L_0x0121:
            r3.f5799b = r5
            r1.f5799b = r5
        L_0x0125:
            u.d r0 = r14.f5823b
            boolean r1 = r0.f5538E
            if (r1 == 0) goto L_0x032a
        L_0x012b:
            int r0 = r0.f5559a0
            v.o.b(r7, r3, r0)
            goto L_0x032a
        L_0x0132:
            if (r12 == 0) goto L_0x0153
            v.f r0 = v.o.h(r11)
            if (r0 == 0) goto L_0x032a
            u.d r4 = r14.f5823b
            u.c[] r4 = r4.f5549Q
            r4 = r4[r9]
            int r4 = r4.e()
            v.o.b(r3, r0, r4)
            int r0 = r2.g
            v.o.b(r1, r3, r0)
            u.d r0 = r14.f5823b
            boolean r1 = r0.f5538E
            if (r1 == 0) goto L_0x032a
            goto L_0x012b
        L_0x0153:
            r5 = r0[r4]
            u.c r9 = r5.f5531f
            if (r9 == 0) goto L_0x017a
            v.f r0 = v.o.h(r5)
            if (r0 == 0) goto L_0x0173
            u.d r5 = r14.f5823b
            u.c[] r5 = r5.f5549Q
            r4 = r5[r4]
            int r4 = r4.e()
            int r4 = -r4
            v.o.b(r1, r0, r4)
            int r0 = r2.g
            int r0 = -r0
            v.o.b(r3, r1, r0)
        L_0x0173:
            u.d r0 = r14.f5823b
            boolean r1 = r0.f5538E
            if (r1 == 0) goto L_0x032a
            goto L_0x012b
        L_0x017a:
            r0 = r0[r6]
            u.c r4 = r0.f5531f
            if (r4 == 0) goto L_0x0198
            v.f r0 = v.o.h(r0)
            if (r0 == 0) goto L_0x032a
            v.o.b(r7, r0, r8)
            u.d r0 = r14.f5823b
            int r0 = r0.f5559a0
            int r0 = -r0
            v.o.b(r3, r7, r0)
            int r0 = r2.g
            v.o.b(r1, r3, r0)
            goto L_0x032a
        L_0x0198:
            boolean r0 = r10 instanceof u.i
            if (r0 != 0) goto L_0x032a
            u.d r0 = r10.f5551T
            if (r0 == 0) goto L_0x032a
            r0 = 7
            u.c r0 = r10.i(r0)
            u.c r0 = r0.f5531f
            if (r0 != 0) goto L_0x032a
            u.d r0 = r14.f5823b
            u.d r4 = r0.f5551T
            v.m r4 = r4.f5566e
            v.f r4 = r4.f5828h
            int r0 = r0.s()
            v.o.b(r3, r4, r0)
            int r0 = r2.g
            v.o.b(r1, r3, r0)
            u.d r0 = r14.f5823b
            boolean r1 = r0.f5538E
            if (r1 == 0) goto L_0x032a
            goto L_0x012b
        L_0x01c5:
            if (r0 != 0) goto L_0x0204
            int r0 = r14.f5825d
            if (r0 != r4) goto L_0x0204
            u.d r0 = r14.f5823b
            int r10 = r0.f5590s
            if (r10 == r9) goto L_0x01fc
            if (r10 == r4) goto L_0x01d4
            goto L_0x0207
        L_0x01d4:
            boolean r0 = r0.y()
            if (r0 != 0) goto L_0x0207
            u.d r0 = r14.f5823b
            int r10 = r0.f5589r
            if (r10 != r4) goto L_0x01e1
            goto L_0x0207
        L_0x01e1:
            v.k r0 = r0.f5564d
        L_0x01e3:
            v.g r0 = r0.f5826e
            java.util.ArrayList r10 = r2.f5808l
            r10.add(r0)
            java.util.ArrayList r0 = r0.f5807k
            r0.add(r2)
            r2.f5799b = r5
            java.util.ArrayList r0 = r2.f5807k
            r0.add(r3)
            java.util.ArrayList r0 = r2.f5807k
            r0.add(r1)
            goto L_0x0207
        L_0x01fc:
            u.d r0 = r0.f5551T
            if (r0 != 0) goto L_0x0201
            goto L_0x0207
        L_0x0201:
            v.m r0 = r0.f5566e
            goto L_0x01e3
        L_0x0204:
            r2.b(r14)
        L_0x0207:
            u.d r0 = r14.f5823b
            u.c[] r10 = r0.f5549Q
            r11 = r10[r9]
            u.c r12 = r11.f5531f
            if (r12 == 0) goto L_0x0264
            r13 = r10[r4]
            u.c r13 = r13.f5531f
            if (r13 == 0) goto L_0x0264
            boolean r0 = r0.y()
            if (r0 == 0) goto L_0x0237
            u.d r0 = r14.f5823b
            u.c[] r0 = r0.f5549Q
            r0 = r0[r9]
            int r0 = r0.e()
            r3.f5803f = r0
            u.d r0 = r14.f5823b
            u.c[] r0 = r0.f5549Q
            r0 = r0[r4]
            int r0 = r0.e()
            int r0 = -r0
            r1.f5803f = r0
            goto L_0x0257
        L_0x0237:
            u.d r0 = r14.f5823b
            u.c[] r0 = r0.f5549Q
            r0 = r0[r9]
            v.f r0 = v.o.h(r0)
            u.d r1 = r14.f5823b
            u.c[] r1 = r1.f5549Q
            r1 = r1[r4]
            v.f r1 = v.o.h(r1)
            if (r0 == 0) goto L_0x0250
            r0.b(r14)
        L_0x0250:
            if (r1 == 0) goto L_0x0255
            r1.b(r14)
        L_0x0255:
            r14.f5830j = r6
        L_0x0257:
            u.d r0 = r14.f5823b
            boolean r0 = r0.f5538E
            if (r0 == 0) goto L_0x0320
        L_0x025d:
            v.a r0 = r14.f5815l
            r14.c(r7, r3, r5, r0)
            goto L_0x0320
        L_0x0264:
            r13 = 0
            if (r12 == 0) goto L_0x029c
            v.f r0 = v.o.h(r11)
            if (r0 == 0) goto L_0x0320
            u.d r6 = r14.f5823b
            u.c[] r6 = r6.f5549Q
            r6 = r6[r9]
            int r6 = r6.e()
            v.o.b(r3, r0, r6)
            r14.c(r1, r3, r5, r2)
            u.d r0 = r14.f5823b
            boolean r0 = r0.f5538E
            if (r0 == 0) goto L_0x0288
            v.a r0 = r14.f5815l
            r14.c(r7, r3, r5, r0)
        L_0x0288:
            int r0 = r14.f5825d
            if (r0 != r4) goto L_0x0320
            u.d r0 = r14.f5823b
            float r1 = r0.f5554W
            int r1 = (r1 > r13 ? 1 : (r1 == r13 ? 0 : -1))
            if (r1 <= 0) goto L_0x0320
            v.k r0 = r0.f5564d
            int r1 = r0.f5825d
            if (r1 != r4) goto L_0x0320
            goto L_0x030c
        L_0x029c:
            r9 = r10[r4]
            u.c r11 = r9.f5531f
            r12 = -1
            if (r11 == 0) goto L_0x02c1
            v.f r0 = v.o.h(r9)
            if (r0 == 0) goto L_0x0320
            u.d r6 = r14.f5823b
            u.c[] r6 = r6.f5549Q
            r4 = r6[r4]
            int r4 = r4.e()
            int r4 = -r4
            v.o.b(r1, r0, r4)
            r14.c(r3, r1, r12, r2)
            u.d r0 = r14.f5823b
            boolean r0 = r0.f5538E
            if (r0 == 0) goto L_0x0320
            goto L_0x025d
        L_0x02c1:
            r6 = r10[r6]
            u.c r9 = r6.f5531f
            if (r9 == 0) goto L_0x02d9
            v.f r0 = v.o.h(r6)
            if (r0 == 0) goto L_0x0320
            v.o.b(r7, r0, r8)
            v.a r0 = r14.f5815l
            r14.c(r3, r7, r12, r0)
            r14.c(r1, r3, r5, r2)
            goto L_0x0320
        L_0x02d9:
            boolean r6 = r0 instanceof u.i
            if (r6 != 0) goto L_0x0320
            u.d r6 = r0.f5551T
            if (r6 == 0) goto L_0x0320
            v.m r6 = r6.f5566e
            v.f r6 = r6.f5828h
            int r0 = r0.s()
            v.o.b(r3, r6, r0)
            r14.c(r1, r3, r5, r2)
            u.d r0 = r14.f5823b
            boolean r0 = r0.f5538E
            if (r0 == 0) goto L_0x02fa
            v.a r0 = r14.f5815l
            r14.c(r7, r3, r5, r0)
        L_0x02fa:
            int r0 = r14.f5825d
            if (r0 != r4) goto L_0x0320
            u.d r0 = r14.f5823b
            float r1 = r0.f5554W
            int r1 = (r1 > r13 ? 1 : (r1 == r13 ? 0 : -1))
            if (r1 <= 0) goto L_0x0320
            v.k r0 = r0.f5564d
            int r1 = r0.f5825d
            if (r1 != r4) goto L_0x0320
        L_0x030c:
            v.g r0 = r0.f5826e
            java.util.ArrayList r0 = r0.f5807k
            r0.add(r2)
            java.util.ArrayList r0 = r2.f5808l
            u.d r1 = r14.f5823b
            v.k r1 = r1.f5564d
            v.g r1 = r1.f5826e
            r0.add(r1)
            r2.f5798a = r14
        L_0x0320:
            java.util.ArrayList r0 = r2.f5808l
            int r0 = r0.size()
            if (r0 != 0) goto L_0x032a
            r2.f5800c = r5
        L_0x032a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: v.m.d():void");
    }

    public final void e() {
        C0450f fVar = this.f5828h;
        if (fVar.f5806j) {
            this.f5823b.f5557Z = fVar.g;
        }
    }

    public final void f() {
        this.f5824c = null;
        this.f5828h.c();
        this.f5829i.c();
        this.f5814k.c();
        this.f5826e.c();
        this.g = false;
    }

    public final boolean k() {
        if (this.f5825d != 3 || this.f5823b.f5590s == 0) {
            return true;
        }
        return false;
    }

    public final void m() {
        this.g = false;
        C0450f fVar = this.f5828h;
        fVar.c();
        fVar.f5806j = false;
        C0450f fVar2 = this.f5829i;
        fVar2.c();
        fVar2.f5806j = false;
        C0450f fVar3 = this.f5814k;
        fVar3.c();
        fVar3.f5806j = false;
        this.f5826e.f5806j = false;
    }

    public final String toString() {
        return "VerticalRun " + this.f5823b.f5572h0;
    }
}
