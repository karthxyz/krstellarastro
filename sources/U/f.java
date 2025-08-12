package u;

public final class f {

    /* renamed from: a  reason: collision with root package name */
    public int f5619a;

    /* renamed from: b  reason: collision with root package name */
    public d f5620b = null;

    /* renamed from: c  reason: collision with root package name */
    public int f5621c = 0;

    /* renamed from: d  reason: collision with root package name */
    public C0417c f5622d;

    /* renamed from: e  reason: collision with root package name */
    public C0417c f5623e;

    /* renamed from: f  reason: collision with root package name */
    public C0417c f5624f;
    public C0417c g;

    /* renamed from: h  reason: collision with root package name */
    public int f5625h = 0;

    /* renamed from: i  reason: collision with root package name */
    public int f5626i = 0;

    /* renamed from: j  reason: collision with root package name */
    public int f5627j = 0;

    /* renamed from: k  reason: collision with root package name */
    public int f5628k = 0;

    /* renamed from: l  reason: collision with root package name */
    public int f5629l = 0;

    /* renamed from: m  reason: collision with root package name */
    public int f5630m = 0;
    public int n = 0;

    /* renamed from: o  reason: collision with root package name */
    public int f5631o = 0;

    /* renamed from: p  reason: collision with root package name */
    public int f5632p = 0;

    /* renamed from: q  reason: collision with root package name */
    public int f5633q = 0;

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ g f5634r;

    public f(g gVar, int i2, C0417c cVar, C0417c cVar2, C0417c cVar3, C0417c cVar4, int i3) {
        this.f5634r = gVar;
        this.f5619a = i2;
        this.f5622d = cVar;
        this.f5623e = cVar2;
        this.f5624f = cVar3;
        this.g = cVar4;
        this.f5625h = gVar.f5666w0;
        this.f5626i = gVar.f5662s0;
        this.f5627j = gVar.f5667x0;
        this.f5628k = gVar.f5663t0;
        this.f5633q = i3;
    }

    public final void a(d dVar) {
        int i2 = this.f5619a;
        int i3 = 0;
        g gVar = this.f5634r;
        if (i2 == 0) {
            int U2 = gVar.U(dVar, this.f5633q);
            if (dVar.f5587p0[0] == 3) {
                this.f5632p++;
                U2 = 0;
            }
            int i4 = gVar.f5649P0;
            if (dVar.f5570g0 != 8) {
                i3 = i4;
            }
            this.f5629l = U2 + i3 + this.f5629l;
            int T2 = gVar.T(dVar, this.f5633q);
            if (this.f5620b == null || this.f5621c < T2) {
                this.f5620b = dVar;
                this.f5621c = T2;
                this.f5630m = T2;
            }
        } else {
            int U3 = gVar.U(dVar, this.f5633q);
            int T3 = gVar.T(dVar, this.f5633q);
            if (dVar.f5587p0[1] == 3) {
                this.f5632p++;
                T3 = 0;
            }
            int i5 = gVar.f5650Q0;
            if (dVar.f5570g0 != 8) {
                i3 = i5;
            }
            this.f5630m = T3 + i3 + this.f5630m;
            if (this.f5620b == null || this.f5621c < U3) {
                this.f5620b = dVar;
                this.f5621c = U3;
                this.f5629l = U3;
            }
        }
        this.f5631o++;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0026  */
    /* JADX WARNING: Removed duplicated region for block: B:227:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(int r21, boolean r22, boolean r23) {
        /*
            r20 = this;
            r0 = r20
            int r1 = r0.f5631o
            r2 = 0
            r3 = r2
        L_0x0006:
            u.g r4 = r0.f5634r
            if (r3 >= r1) goto L_0x001e
            int r5 = r0.n
            int r5 = r5 + r3
            int r6 = r4.f5661b1
            if (r5 < r6) goto L_0x0012
            goto L_0x001e
        L_0x0012:
            u.d[] r4 = r4.f5660a1
            r4 = r4[r5]
            if (r4 == 0) goto L_0x001b
            r4.D()
        L_0x001b:
            int r3 = r3 + 1
            goto L_0x0006
        L_0x001e:
            if (r1 == 0) goto L_0x02c8
            u.d r3 = r0.f5620b
            if (r3 != 0) goto L_0x0026
            goto L_0x02c8
        L_0x0026:
            if (r23 == 0) goto L_0x002c
            if (r21 != 0) goto L_0x002c
            r5 = 1
            goto L_0x002d
        L_0x002c:
            r5 = r2
        L_0x002d:
            r6 = -1
            r7 = r2
            r8 = r6
            r9 = r8
        L_0x0031:
            if (r7 >= r1) goto L_0x0053
            if (r22 == 0) goto L_0x0039
            int r10 = r1 + -1
            int r10 = r10 - r7
            goto L_0x003a
        L_0x0039:
            r10 = r7
        L_0x003a:
            int r11 = r0.n
            int r11 = r11 + r10
            int r10 = r4.f5661b1
            if (r11 < r10) goto L_0x0042
            goto L_0x0053
        L_0x0042:
            u.d[] r10 = r4.f5660a1
            r10 = r10[r11]
            if (r10 == 0) goto L_0x0050
            int r10 = r10.f5570g0
            if (r10 != 0) goto L_0x0050
            if (r8 != r6) goto L_0x004f
            r8 = r7
        L_0x004f:
            r9 = r7
        L_0x0050:
            int r7 = r7 + 1
            goto L_0x0031
        L_0x0053:
            int r7 = r0.f5619a
            if (r7 != 0) goto L_0x01aa
            u.d r7 = r0.f5620b
            int r11 = r4.f5639E0
            r7.f5576j0 = r11
            int r11 = r0.f5626i
            if (r21 <= 0) goto L_0x0064
            int r12 = r4.f5650Q0
            int r11 = r11 + r12
        L_0x0064:
            u.c r12 = r0.f5623e
            u.c r13 = r7.f5542J
            r13.a(r12, r11)
            u.c r11 = r7.f5544L
            if (r23 == 0) goto L_0x0076
            u.c r12 = r0.g
            int r14 = r0.f5628k
            r11.a(r12, r14)
        L_0x0076:
            if (r21 <= 0) goto L_0x0081
            u.c r12 = r0.f5623e
            u.d r12 = r12.f5529d
            u.c r12 = r12.f5544L
            r12.a(r13, r2)
        L_0x0081:
            int r12 = r4.f5652S0
            r14 = 3
            if (r12 != r14) goto L_0x00a8
            boolean r12 = r7.f5538E
            if (r12 != 0) goto L_0x00a8
            r12 = r2
        L_0x008b:
            if (r12 >= r1) goto L_0x00a8
            if (r22 == 0) goto L_0x0093
            int r15 = r1 + -1
            int r15 = r15 - r12
            goto L_0x0094
        L_0x0093:
            r15 = r12
        L_0x0094:
            int r10 = r0.n
            int r10 = r10 + r15
            int r15 = r4.f5661b1
            if (r10 < r15) goto L_0x009c
            goto L_0x00a8
        L_0x009c:
            u.d[] r15 = r4.f5660a1
            r10 = r15[r10]
            boolean r15 = r10.f5538E
            if (r15 == 0) goto L_0x00a5
            goto L_0x00a9
        L_0x00a5:
            int r12 = r12 + 1
            goto L_0x008b
        L_0x00a8:
            r10 = r7
        L_0x00a9:
            r15 = r2
            r12 = 0
        L_0x00ab:
            if (r15 >= r1) goto L_0x02c8
            if (r22 == 0) goto L_0x00b4
            int r16 = r1 + -1
            int r16 = r16 - r15
            goto L_0x00b6
        L_0x00b4:
            r16 = r15
        L_0x00b6:
            int r14 = r0.n
            int r14 = r14 + r16
            int r3 = r4.f5661b1
            if (r14 < r3) goto L_0x00c0
            goto L_0x02c8
        L_0x00c0:
            u.d[] r3 = r4.f5660a1
            r3 = r3[r14]
            if (r3 != 0) goto L_0x00cb
            r17 = r1
            r2 = 3
            goto L_0x01a1
        L_0x00cb:
            u.c r14 = r3.f5541I
            if (r15 != 0) goto L_0x00d6
            u.c r2 = r0.f5622d
            int r6 = r0.f5625h
            r3.f(r14, r2, r6)
        L_0x00d6:
            if (r16 != 0) goto L_0x0122
            int r2 = r4.f5638D0
            r6 = 1065353216(0x3f800000, float:1.0)
            if (r22 == 0) goto L_0x00e5
            r16 = r2
            float r2 = r4.f5644J0
            float r2 = r6 - r2
            goto L_0x00e9
        L_0x00e5:
            r16 = r2
            float r2 = r4.f5644J0
        L_0x00e9:
            int r6 = r0.n
            if (r6 != 0) goto L_0x0105
            int r6 = r4.f5640F0
            r18 = r2
            r2 = -1
            if (r6 == r2) goto L_0x0107
            if (r22 == 0) goto L_0x00fd
            float r2 = r4.L0
            r16 = 1065353216(0x3f800000, float:1.0)
            float r2 = r16 - r2
            goto L_0x00ff
        L_0x00fd:
            float r2 = r4.L0
        L_0x00ff:
            r19 = r6
            r6 = r2
            r2 = r19
            goto L_0x011e
        L_0x0105:
            r18 = r2
        L_0x0107:
            if (r23 == 0) goto L_0x011a
            int r2 = r4.f5642H0
            r6 = -1
            if (r2 == r6) goto L_0x011a
            if (r22 == 0) goto L_0x0117
            float r6 = r4.f5647N0
            r16 = 1065353216(0x3f800000, float:1.0)
            float r6 = r16 - r6
            goto L_0x011e
        L_0x0117:
            float r6 = r4.f5647N0
            goto L_0x011e
        L_0x011a:
            r2 = r16
            r6 = r18
        L_0x011e:
            r3.f5574i0 = r2
            r3.f5565d0 = r6
        L_0x0122:
            int r2 = r1 + -1
            if (r15 != r2) goto L_0x0132
            u.c r2 = r0.f5624f
            int r6 = r0.f5627j
            r17 = r1
            u.c r1 = r3.f5543K
            r3.f(r1, r2, r6)
            goto L_0x0134
        L_0x0132:
            r17 = r1
        L_0x0134:
            if (r12 == 0) goto L_0x015c
            int r1 = r4.f5649P0
            u.c r2 = r12.f5543K
            r14.a(r2, r1)
            if (r15 != r8) goto L_0x0149
            int r1 = r0.f5625h
            boolean r6 = r14.h()
            if (r6 == 0) goto L_0x0149
            r14.f5532h = r1
        L_0x0149:
            r1 = 0
            r2.a(r14, r1)
            r1 = 1
            int r6 = r9 + 1
            if (r15 != r6) goto L_0x015c
            int r1 = r0.f5627j
            boolean r6 = r2.h()
            if (r6 == 0) goto L_0x015c
            r2.f5532h = r1
        L_0x015c:
            if (r3 == r7) goto L_0x019f
            int r1 = r4.f5652S0
            r2 = 3
            if (r1 != r2) goto L_0x0176
            boolean r6 = r10.f5538E
            if (r6 == 0) goto L_0x0176
            if (r3 == r10) goto L_0x0176
            boolean r6 = r3.f5538E
            if (r6 == 0) goto L_0x0176
            u.c r1 = r3.f5545M
            u.c r6 = r10.f5545M
            r12 = 0
            r1.a(r6, r12)
            goto L_0x01a0
        L_0x0176:
            u.c r6 = r3.f5542J
            if (r1 == 0) goto L_0x019a
            u.c r12 = r3.f5544L
            r14 = 1
            if (r1 == r14) goto L_0x0198
            if (r5 == 0) goto L_0x0190
            u.c r1 = r0.f5623e
            int r14 = r0.f5626i
            r6.a(r1, r14)
            u.c r1 = r0.g
            int r6 = r0.f5628k
            r12.a(r1, r6)
            goto L_0x01a0
        L_0x0190:
            r1 = 0
            r6.a(r13, r1)
        L_0x0194:
            r12.a(r11, r1)
            goto L_0x01a0
        L_0x0198:
            r1 = 0
            goto L_0x0194
        L_0x019a:
            r1 = 0
            r6.a(r13, r1)
            goto L_0x01a0
        L_0x019f:
            r2 = 3
        L_0x01a0:
            r12 = r3
        L_0x01a1:
            int r15 = r15 + 1
            r14 = r2
            r1 = r17
            r2 = 0
            r6 = -1
            goto L_0x00ab
        L_0x01aa:
            r17 = r1
            u.d r1 = r0.f5620b
            int r2 = r4.f5638D0
            r1.f5574i0 = r2
            int r2 = r0.f5625h
            if (r21 <= 0) goto L_0x01b9
            int r3 = r4.f5649P0
            int r2 = r2 + r3
        L_0x01b9:
            u.c r3 = r1.f5541I
            u.c r6 = r1.f5543K
            if (r22 == 0) goto L_0x01da
            u.c r7 = r0.f5624f
            r6.a(r7, r2)
            if (r23 == 0) goto L_0x01cd
            u.c r2 = r0.f5622d
            int r7 = r0.f5627j
            r3.a(r2, r7)
        L_0x01cd:
            if (r21 <= 0) goto L_0x01f4
            u.c r2 = r0.f5624f
            u.d r2 = r2.f5529d
            u.c r2 = r2.f5541I
            r7 = 0
            r2.a(r6, r7)
            goto L_0x01f4
        L_0x01da:
            u.c r7 = r0.f5622d
            r3.a(r7, r2)
            if (r23 == 0) goto L_0x01e8
            u.c r2 = r0.f5624f
            int r7 = r0.f5627j
            r6.a(r2, r7)
        L_0x01e8:
            if (r21 <= 0) goto L_0x01f4
            u.c r2 = r0.f5622d
            u.d r2 = r2.f5529d
            u.c r2 = r2.f5543K
            r7 = 0
            r2.a(r3, r7)
        L_0x01f4:
            r7 = r17
            r2 = 0
            r10 = 0
        L_0x01f8:
            if (r2 >= r7) goto L_0x02c8
            int r11 = r0.n
            int r11 = r11 + r2
            int r12 = r4.f5661b1
            if (r11 < r12) goto L_0x0203
            goto L_0x02c8
        L_0x0203:
            u.d[] r12 = r4.f5660a1
            r11 = r12[r11]
            if (r11 != 0) goto L_0x020d
            r13 = 0
            r15 = 1
            goto L_0x02c4
        L_0x020d:
            u.c r12 = r11.f5542J
            if (r2 != 0) goto L_0x023d
            u.c r13 = r0.f5623e
            int r14 = r0.f5626i
            r11.f(r12, r13, r14)
            int r13 = r4.f5639E0
            float r14 = r4.f5645K0
            int r15 = r0.n
            if (r15 != 0) goto L_0x022a
            int r15 = r4.f5641G0
            r16 = r13
            r13 = -1
            if (r15 == r13) goto L_0x022d
            float r14 = r4.f5646M0
            goto L_0x0238
        L_0x022a:
            r16 = r13
            r13 = -1
        L_0x022d:
            if (r23 == 0) goto L_0x0236
            int r15 = r4.f5643I0
            if (r15 == r13) goto L_0x0236
            float r14 = r4.f5648O0
            goto L_0x0238
        L_0x0236:
            r15 = r16
        L_0x0238:
            r11.f5576j0 = r15
            r11.f5567e0 = r14
            goto L_0x023e
        L_0x023d:
            r13 = -1
        L_0x023e:
            int r14 = r7 + -1
            if (r2 != r14) goto L_0x024b
            u.c r14 = r0.g
            int r15 = r0.f5628k
            u.c r13 = r11.f5544L
            r11.f(r13, r14, r15)
        L_0x024b:
            if (r10 == 0) goto L_0x0273
            int r13 = r4.f5650Q0
            u.c r10 = r10.f5544L
            r12.a(r10, r13)
            if (r2 != r8) goto L_0x0260
            int r13 = r0.f5626i
            boolean r14 = r12.h()
            if (r14 == 0) goto L_0x0260
            r12.f5532h = r13
        L_0x0260:
            r13 = 0
            r10.a(r12, r13)
            r12 = 1
            int r13 = r9 + 1
            if (r2 != r13) goto L_0x0273
            int r12 = r0.f5628k
            boolean r13 = r10.h()
            if (r13 == 0) goto L_0x0273
            r10.f5532h = r12
        L_0x0273:
            if (r11 == r1) goto L_0x0295
            u.c r10 = r11.f5543K
            u.c r12 = r11.f5541I
            r13 = 2
            if (r22 == 0) goto L_0x0298
            int r14 = r4.f5651R0
            if (r14 == 0) goto L_0x0293
            r15 = 1
            if (r14 == r15) goto L_0x028e
            if (r14 == r13) goto L_0x0286
            goto L_0x0295
        L_0x0286:
            r13 = 0
            r12.a(r3, r13)
        L_0x028a:
            r10.a(r6, r13)
            goto L_0x0295
        L_0x028e:
            r13 = 0
            r12.a(r3, r13)
            goto L_0x0295
        L_0x0293:
            r13 = 0
            goto L_0x028a
        L_0x0295:
            r13 = 0
            r15 = 1
            goto L_0x02c3
        L_0x0298:
            int r14 = r4.f5651R0
            if (r14 == 0) goto L_0x02be
            r15 = 1
            if (r14 == r15) goto L_0x02bc
            if (r14 == r13) goto L_0x02a3
        L_0x02a1:
            r13 = 0
            goto L_0x02c3
        L_0x02a3:
            if (r5 == 0) goto L_0x02b4
            u.c r13 = r0.f5622d
            int r14 = r0.f5625h
            r12.a(r13, r14)
            u.c r12 = r0.f5624f
            int r13 = r0.f5627j
            r10.a(r12, r13)
            goto L_0x02a1
        L_0x02b4:
            r13 = 0
            r12.a(r3, r13)
        L_0x02b8:
            r10.a(r6, r13)
            goto L_0x02c3
        L_0x02bc:
            r13 = 0
            goto L_0x02b8
        L_0x02be:
            r13 = 0
            r15 = 1
            r12.a(r3, r13)
        L_0x02c3:
            r10 = r11
        L_0x02c4:
            int r2 = r2 + 1
            goto L_0x01f8
        L_0x02c8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: u.f.b(int, boolean, boolean):void");
    }

    public final int c() {
        if (this.f5619a == 1) {
            return this.f5630m - this.f5634r.f5650Q0;
        }
        return this.f5630m;
    }

    public final int d() {
        if (this.f5619a == 0) {
            return this.f5629l - this.f5634r.f5649P0;
        }
        return this.f5629l;
    }

    public final void e(int i2) {
        g gVar;
        int i3;
        int i4;
        int q2;
        int i5;
        int i6 = this.f5632p;
        if (i6 != 0) {
            int i7 = this.f5631o;
            int i8 = i2 / i6;
            int i9 = 0;
            while (true) {
                gVar = this.f5634r;
                if (i9 >= i7 || (i3 = this.n + i9) >= gVar.f5661b1) {
                    this.f5629l = 0;
                    this.f5630m = 0;
                    this.f5620b = null;
                    this.f5621c = 0;
                    int i10 = this.f5631o;
                    int i11 = 0;
                } else {
                    d dVar = gVar.f5660a1[i3];
                    int i12 = 1;
                    if (this.f5619a == 0) {
                        if (dVar != null) {
                            int[] iArr = dVar.f5587p0;
                            if (iArr[0] == 3 && dVar.f5589r == 0) {
                                int i13 = iArr[1];
                                i4 = 1;
                                q2 = i8;
                                i12 = i13;
                                i5 = dVar.k();
                            }
                        }
                        i9++;
                    } else {
                        if (dVar != null) {
                            int[] iArr2 = dVar.f5587p0;
                            if (iArr2[1] == 3 && dVar.f5590s == 0) {
                                i4 = iArr2[0];
                                q2 = dVar.q();
                                i5 = i8;
                            }
                        }
                        i9++;
                    }
                    gVar.W(i4, q2, i12, i5, dVar);
                    i9++;
                }
            }
            this.f5629l = 0;
            this.f5630m = 0;
            this.f5620b = null;
            this.f5621c = 0;
            int i102 = this.f5631o;
            int i112 = 0;
            while (i112 < i102) {
                int i14 = this.n + i112;
                if (i14 < gVar.f5661b1) {
                    d dVar2 = gVar.f5660a1[i14];
                    if (this.f5619a == 0) {
                        int q3 = dVar2.q();
                        int i15 = gVar.f5649P0;
                        if (dVar2.f5570g0 == 8) {
                            i15 = 0;
                        }
                        this.f5629l = q3 + i15 + this.f5629l;
                        int T2 = gVar.T(dVar2, this.f5633q);
                        if (this.f5620b == null || this.f5621c < T2) {
                            this.f5620b = dVar2;
                            this.f5621c = T2;
                            this.f5630m = T2;
                        }
                    } else {
                        int U2 = gVar.U(dVar2, this.f5633q);
                        int T3 = gVar.T(dVar2, this.f5633q);
                        int i16 = gVar.f5650Q0;
                        if (dVar2.f5570g0 == 8) {
                            i16 = 0;
                        }
                        this.f5630m = T3 + i16 + this.f5630m;
                        if (this.f5620b == null || this.f5621c < U2) {
                            this.f5620b = dVar2;
                            this.f5621c = U2;
                            this.f5629l = U2;
                        }
                    }
                    i112++;
                } else {
                    return;
                }
            }
        }
    }

    public final void f(int i2, C0417c cVar, C0417c cVar2, C0417c cVar3, C0417c cVar4, int i3, int i4, int i5, int i6, int i7) {
        this.f5619a = i2;
        this.f5622d = cVar;
        this.f5623e = cVar2;
        this.f5624f = cVar3;
        this.g = cVar4;
        this.f5625h = i3;
        this.f5626i = i4;
        this.f5627j = i5;
        this.f5628k = i6;
        this.f5633q = i7;
    }
}
