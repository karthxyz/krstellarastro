package v;

public final class k extends o {

    /* renamed from: k  reason: collision with root package name */
    public static final int[] f5811k = new int[2];

    public static void m(int[] iArr, int i2, int i3, int i4, int i5, float f2, int i6) {
        int i7 = i3 - i2;
        int i8 = i5 - i4;
        if (i6 == -1) {
            int i9 = (int) ((((float) i8) * f2) + 0.5f);
            int i10 = (int) ((((float) i7) / f2) + 0.5f);
            if (i9 <= i7) {
                iArr[0] = i9;
                iArr[1] = i8;
            } else if (i10 <= i8) {
                iArr[0] = i7;
                iArr[1] = i10;
            }
        } else if (i6 == 0) {
            iArr[0] = (int) ((((float) i8) * f2) + 0.5f);
            iArr[1] = i8;
        } else if (i6 == 1) {
            iArr[0] = i7;
            iArr[1] = (int) ((((float) i7) * f2) + 0.5f);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:98:0x0233, code lost:
        if (r3 != 1) goto L_0x0280;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(v.C0448d r24) {
        /*
            r23 = this;
            r0 = r23
            int r1 = r0.f5830j
            int r1 = s.f.d(r1)
            r2 = 0
            r3 = 3
            if (r1 == r3) goto L_0x0362
            v.g r1 = r0.f5826e
            boolean r4 = r1.f5806j
            v.f r5 = r0.f5828h
            v.f r6 = r0.f5829i
            r7 = 1056964608(0x3f000000, float:0.5)
            r8 = 1
            if (r4 != 0) goto L_0x0280
            int r4 = r0.f5825d
            if (r4 != r3) goto L_0x0280
            u.d r4 = r0.f5823b
            int r9 = r4.f5589r
            r10 = 2
            if (r9 == r10) goto L_0x0269
            if (r9 == r3) goto L_0x0028
            goto L_0x0280
        L_0x0028:
            int r9 = r4.f5590s
            r10 = -1
            if (r9 == 0) goto L_0x005f
            if (r9 != r3) goto L_0x0030
            goto L_0x005f
        L_0x0030:
            int r9 = r4.f5555X
            if (r9 == r10) goto L_0x0052
            if (r9 == 0) goto L_0x0047
            if (r9 == r8) goto L_0x003a
            r4 = r2
            goto L_0x005a
        L_0x003a:
            v.m r9 = r4.f5566e
            v.g r9 = r9.f5826e
            int r9 = r9.g
            float r9 = (float) r9
        L_0x0041:
            float r4 = r4.f5554W
            float r9 = r9 * r4
        L_0x0044:
            float r9 = r9 + r7
            int r4 = (int) r9
            goto L_0x005a
        L_0x0047:
            v.m r9 = r4.f5566e
            v.g r9 = r9.f5826e
            int r9 = r9.g
            float r9 = (float) r9
            float r4 = r4.f5554W
            float r9 = r9 / r4
            goto L_0x0044
        L_0x0052:
            v.m r9 = r4.f5566e
            v.g r9 = r9.f5826e
            int r9 = r9.g
            float r9 = (float) r9
            goto L_0x0041
        L_0x005a:
            r1.d(r4)
            goto L_0x0280
        L_0x005f:
            v.m r9 = r4.f5566e
            v.f r11 = r9.f5828h
            v.f r9 = r9.f5829i
            u.c r12 = r4.f5541I
            u.c r12 = r12.f5531f
            if (r12 == 0) goto L_0x006d
            r12 = r8
            goto L_0x006e
        L_0x006d:
            r12 = r2
        L_0x006e:
            u.c r13 = r4.f5542J
            u.c r13 = r13.f5531f
            if (r13 == 0) goto L_0x0076
            r13 = r8
            goto L_0x0077
        L_0x0076:
            r13 = r2
        L_0x0077:
            u.c r14 = r4.f5543K
            u.c r14 = r14.f5531f
            if (r14 == 0) goto L_0x007f
            r14 = r8
            goto L_0x0080
        L_0x007f:
            r14 = r2
        L_0x0080:
            u.c r15 = r4.f5544L
            u.c r15 = r15.f5531f
            if (r15 == 0) goto L_0x0088
            r15 = r8
            goto L_0x0089
        L_0x0088:
            r15 = r2
        L_0x0089:
            int r3 = r4.f5555X
            if (r12 == 0) goto L_0x01a1
            if (r13 == 0) goto L_0x01a1
            if (r14 == 0) goto L_0x01a1
            if (r15 == 0) goto L_0x01a1
            float r4 = r4.f5554W
            boolean r10 = r11.f5806j
            int[] r12 = f5811k
            if (r10 == 0) goto L_0x00ea
            boolean r10 = r9.f5806j
            if (r10 == 0) goto L_0x00ea
            boolean r7 = r5.f5800c
            if (r7 == 0) goto L_0x00e9
            boolean r7 = r6.f5800c
            if (r7 != 0) goto L_0x00a8
            goto L_0x00e9
        L_0x00a8:
            java.util.ArrayList r7 = r5.f5808l
            java.lang.Object r7 = r7.get(r2)
            v.f r7 = (v.C0450f) r7
            int r7 = r7.g
            int r5 = r5.f5803f
            int r17 = r7 + r5
            java.util.ArrayList r5 = r6.f5808l
            java.lang.Object r5 = r5.get(r2)
            v.f r5 = (v.C0450f) r5
            int r5 = r5.g
            int r6 = r6.f5803f
            int r18 = r5 - r6
            int r5 = r11.g
            int r6 = r11.f5803f
            int r19 = r5 + r6
            int r5 = r9.g
            int r6 = r9.f5803f
            int r20 = r5 - r6
            r16 = r12
            r21 = r4
            r22 = r3
            m(r16, r17, r18, r19, r20, r21, r22)
            r2 = r12[r2]
            r1.d(r2)
            u.d r1 = r0.f5823b
            v.m r1 = r1.f5566e
            v.g r1 = r1.f5826e
            r2 = r12[r8]
            r1.d(r2)
        L_0x00e9:
            return
        L_0x00ea:
            boolean r10 = r5.f5806j
            java.util.ArrayList r13 = r11.f5808l
            if (r10 == 0) goto L_0x013e
            boolean r10 = r6.f5806j
            if (r10 == 0) goto L_0x013e
            boolean r10 = r11.f5800c
            if (r10 == 0) goto L_0x013d
            boolean r10 = r9.f5800c
            if (r10 != 0) goto L_0x00fd
            goto L_0x013d
        L_0x00fd:
            int r10 = r5.g
            int r14 = r5.f5803f
            int r17 = r10 + r14
            int r10 = r6.g
            int r14 = r6.f5803f
            int r18 = r10 - r14
            java.lang.Object r10 = r13.get(r2)
            v.f r10 = (v.C0450f) r10
            int r10 = r10.g
            int r14 = r11.f5803f
            int r19 = r10 + r14
            java.util.ArrayList r10 = r9.f5808l
            java.lang.Object r10 = r10.get(r2)
            v.f r10 = (v.C0450f) r10
            int r10 = r10.g
            int r14 = r9.f5803f
            int r20 = r10 - r14
            r16 = r12
            r21 = r4
            r22 = r3
            m(r16, r17, r18, r19, r20, r21, r22)
            r10 = r12[r2]
            r1.d(r10)
            u.d r10 = r0.f5823b
            v.m r10 = r10.f5566e
            v.g r10 = r10.f5826e
            r14 = r12[r8]
            r10.d(r14)
            goto L_0x013e
        L_0x013d:
            return
        L_0x013e:
            boolean r10 = r5.f5800c
            if (r10 == 0) goto L_0x01a0
            boolean r10 = r6.f5800c
            if (r10 == 0) goto L_0x01a0
            boolean r10 = r11.f5800c
            if (r10 == 0) goto L_0x01a0
            boolean r10 = r9.f5800c
            if (r10 != 0) goto L_0x014f
            goto L_0x01a0
        L_0x014f:
            java.util.ArrayList r10 = r5.f5808l
            java.lang.Object r10 = r10.get(r2)
            v.f r10 = (v.C0450f) r10
            int r10 = r10.g
            int r14 = r5.f5803f
            int r17 = r10 + r14
            java.util.ArrayList r10 = r6.f5808l
            java.lang.Object r10 = r10.get(r2)
            v.f r10 = (v.C0450f) r10
            int r10 = r10.g
            int r14 = r6.f5803f
            int r18 = r10 - r14
            java.lang.Object r10 = r13.get(r2)
            v.f r10 = (v.C0450f) r10
            int r10 = r10.g
            int r11 = r11.f5803f
            int r19 = r10 + r11
            java.util.ArrayList r10 = r9.f5808l
            java.lang.Object r10 = r10.get(r2)
            v.f r10 = (v.C0450f) r10
            int r10 = r10.g
            int r9 = r9.f5803f
            int r20 = r10 - r9
            r16 = r12
            r21 = r4
            r22 = r3
            m(r16, r17, r18, r19, r20, r21, r22)
            r3 = r12[r2]
            r1.d(r3)
            u.d r3 = r0.f5823b
            v.m r3 = r3.f5566e
            v.g r3 = r3.f5826e
            r4 = r12[r8]
            r3.d(r4)
            goto L_0x0280
        L_0x01a0:
            return
        L_0x01a1:
            if (r12 == 0) goto L_0x0206
            if (r14 == 0) goto L_0x0206
            boolean r9 = r5.f5800c
            if (r9 == 0) goto L_0x0205
            boolean r9 = r6.f5800c
            if (r9 != 0) goto L_0x01ae
            goto L_0x0205
        L_0x01ae:
            float r4 = r4.f5554W
            java.util.ArrayList r9 = r5.f5808l
            java.lang.Object r9 = r9.get(r2)
            v.f r9 = (v.C0450f) r9
            int r9 = r9.g
            int r11 = r5.f5803f
            int r9 = r9 + r11
            java.util.ArrayList r11 = r6.f5808l
            java.lang.Object r11 = r11.get(r2)
            v.f r11 = (v.C0450f) r11
            int r11 = r11.g
            int r12 = r6.f5803f
            int r11 = r11 - r12
            if (r3 == r10) goto L_0x01f3
            if (r3 == 0) goto L_0x01f3
            if (r3 == r8) goto L_0x01d2
            goto L_0x0280
        L_0x01d2:
            int r11 = r11 - r9
            int r3 = r0.g(r11, r2)
            float r9 = (float) r3
            float r9 = r9 / r4
            float r9 = r9 + r7
            int r9 = (int) r9
            int r10 = r0.g(r9, r8)
            if (r9 == r10) goto L_0x01e5
            float r3 = (float) r10
            float r3 = r3 * r4
        L_0x01e3:
            float r3 = r3 + r7
            int r3 = (int) r3
        L_0x01e5:
            r1.d(r3)
            u.d r3 = r0.f5823b
            v.m r3 = r3.f5566e
            v.g r3 = r3.f5826e
            r3.d(r10)
            goto L_0x0280
        L_0x01f3:
            int r11 = r11 - r9
            int r3 = r0.g(r11, r2)
            float r9 = (float) r3
            float r9 = r9 * r4
            float r9 = r9 + r7
            int r9 = (int) r9
            int r10 = r0.g(r9, r8)
            if (r9 == r10) goto L_0x01e5
            float r3 = (float) r10
            float r3 = r3 / r4
            goto L_0x01e3
        L_0x0205:
            return
        L_0x0206:
            if (r13 == 0) goto L_0x0280
            if (r15 == 0) goto L_0x0280
            boolean r12 = r11.f5800c
            if (r12 == 0) goto L_0x0268
            boolean r12 = r9.f5800c
            if (r12 != 0) goto L_0x0213
            goto L_0x0268
        L_0x0213:
            float r4 = r4.f5554W
            java.util.ArrayList r12 = r11.f5808l
            java.lang.Object r12 = r12.get(r2)
            v.f r12 = (v.C0450f) r12
            int r12 = r12.g
            int r11 = r11.f5803f
            int r12 = r12 + r11
            java.util.ArrayList r11 = r9.f5808l
            java.lang.Object r11 = r11.get(r2)
            v.f r11 = (v.C0450f) r11
            int r11 = r11.g
            int r9 = r9.f5803f
            int r11 = r11 - r9
            if (r3 == r10) goto L_0x0256
            if (r3 == 0) goto L_0x0236
            if (r3 == r8) goto L_0x0256
            goto L_0x0280
        L_0x0236:
            int r11 = r11 - r12
            int r3 = r0.g(r11, r8)
            float r9 = (float) r3
            float r9 = r9 * r4
            float r9 = r9 + r7
            int r9 = (int) r9
            int r10 = r0.g(r9, r2)
            if (r9 == r10) goto L_0x0249
            float r3 = (float) r10
            float r3 = r3 / r4
        L_0x0247:
            float r3 = r3 + r7
            int r3 = (int) r3
        L_0x0249:
            r1.d(r10)
            u.d r4 = r0.f5823b
            v.m r4 = r4.f5566e
            v.g r4 = r4.f5826e
            r4.d(r3)
            goto L_0x0280
        L_0x0256:
            int r11 = r11 - r12
            int r3 = r0.g(r11, r8)
            float r9 = (float) r3
            float r9 = r9 / r4
            float r9 = r9 + r7
            int r9 = (int) r9
            int r10 = r0.g(r9, r2)
            if (r9 == r10) goto L_0x0249
            float r3 = (float) r10
            float r3 = r3 * r4
            goto L_0x0247
        L_0x0268:
            return
        L_0x0269:
            u.d r3 = r4.f5551T
            if (r3 == 0) goto L_0x0280
            v.k r3 = r3.f5564d
            v.g r3 = r3.f5826e
            boolean r9 = r3.f5806j
            if (r9 == 0) goto L_0x0280
            float r4 = r4.f5594w
            int r3 = r3.g
            float r3 = (float) r3
            float r3 = r3 * r4
            float r3 = r3 + r7
            int r3 = (int) r3
            r1.d(r3)
        L_0x0280:
            boolean r3 = r5.f5800c
            if (r3 == 0) goto L_0x0361
            boolean r3 = r6.f5800c
            if (r3 != 0) goto L_0x028a
            goto L_0x0361
        L_0x028a:
            boolean r3 = r5.f5806j
            if (r3 == 0) goto L_0x0297
            boolean r3 = r6.f5806j
            if (r3 == 0) goto L_0x0297
            boolean r3 = r1.f5806j
            if (r3 == 0) goto L_0x0297
            return
        L_0x0297:
            boolean r3 = r1.f5806j
            if (r3 != 0) goto L_0x02d2
            int r3 = r0.f5825d
            r4 = 3
            if (r3 != r4) goto L_0x02d2
            u.d r3 = r0.f5823b
            int r4 = r3.f5589r
            if (r4 != 0) goto L_0x02d2
            boolean r3 = r3.x()
            if (r3 != 0) goto L_0x02d2
            java.util.ArrayList r3 = r5.f5808l
            java.lang.Object r3 = r3.get(r2)
            v.f r3 = (v.C0450f) r3
            java.util.ArrayList r4 = r6.f5808l
            java.lang.Object r2 = r4.get(r2)
            v.f r2 = (v.C0450f) r2
            int r3 = r3.g
            int r4 = r5.f5803f
            int r3 = r3 + r4
            int r2 = r2.g
            int r4 = r6.f5803f
            int r2 = r2 + r4
            int r4 = r2 - r3
            r5.d(r3)
            r6.d(r2)
            r1.d(r4)
            return
        L_0x02d2:
            boolean r3 = r1.f5806j
            if (r3 != 0) goto L_0x0323
            int r3 = r0.f5825d
            r4 = 3
            if (r3 != r4) goto L_0x0323
            int r3 = r0.f5822a
            if (r3 != r8) goto L_0x0323
            java.util.ArrayList r3 = r5.f5808l
            int r3 = r3.size()
            if (r3 <= 0) goto L_0x0323
            java.util.ArrayList r3 = r6.f5808l
            int r3 = r3.size()
            if (r3 <= 0) goto L_0x0323
            java.util.ArrayList r3 = r5.f5808l
            java.lang.Object r3 = r3.get(r2)
            v.f r3 = (v.C0450f) r3
            java.util.ArrayList r4 = r6.f5808l
            java.lang.Object r4 = r4.get(r2)
            v.f r4 = (v.C0450f) r4
            int r3 = r3.g
            int r8 = r5.f5803f
            int r3 = r3 + r8
            int r4 = r4.g
            int r8 = r6.f5803f
            int r4 = r4 + r8
            int r4 = r4 - r3
            int r3 = r1.f5809m
            int r3 = java.lang.Math.min(r4, r3)
            u.d r4 = r0.f5823b
            int r8 = r4.f5593v
            int r4 = r4.f5592u
            int r3 = java.lang.Math.max(r4, r3)
            if (r8 <= 0) goto L_0x0320
            int r3 = java.lang.Math.min(r8, r3)
        L_0x0320:
            r1.d(r3)
        L_0x0323:
            boolean r3 = r1.f5806j
            if (r3 != 0) goto L_0x0328
            return
        L_0x0328:
            java.util.ArrayList r3 = r5.f5808l
            java.lang.Object r3 = r3.get(r2)
            v.f r3 = (v.C0450f) r3
            java.util.ArrayList r4 = r6.f5808l
            java.lang.Object r2 = r4.get(r2)
            v.f r2 = (v.C0450f) r2
            int r4 = r3.g
            int r8 = r5.f5803f
            int r8 = r8 + r4
            int r9 = r2.g
            int r10 = r6.f5803f
            int r10 = r10 + r9
            u.d r11 = r0.f5823b
            float r11 = r11.f5565d0
            if (r3 != r2) goto L_0x034a
            r11 = r7
            goto L_0x034c
        L_0x034a:
            r4 = r8
            r9 = r10
        L_0x034c:
            int r9 = r9 - r4
            int r2 = r1.g
            int r9 = r9 - r2
            float r2 = (float) r4
            float r2 = r2 + r7
            float r3 = (float) r9
            float r3 = r3 * r11
            float r3 = r3 + r2
            int r2 = (int) r3
            r5.d(r2)
            int r2 = r5.g
            int r1 = r1.g
            int r2 = r2 + r1
            r6.d(r2)
        L_0x0361:
            return
        L_0x0362:
            u.d r1 = r0.f5823b
            u.c r3 = r1.f5541I
            u.c r1 = r1.f5543K
            r0.l(r3, r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: v.k.a(v.d):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x007a, code lost:
        r0 = r11.f5823b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void d() {
        /*
            r11 = this;
            u.d r0 = r11.f5823b
            boolean r1 = r0.f5558a
            v.g r2 = r11.f5826e
            if (r1 == 0) goto L_0x000f
            int r0 = r0.q()
            r2.d(r0)
        L_0x000f:
            boolean r0 = r2.f5806j
            v.f r1 = r11.f5829i
            v.f r3 = r11.f5828h
            r4 = 1
            r5 = 3
            r6 = 4
            r7 = 0
            if (r0 != 0) goto L_0x0076
            u.d r0 = r11.f5823b
            int[] r8 = r0.f5587p0
            r8 = r8[r7]
            r11.f5825d = r8
            if (r8 == r5) goto L_0x00a6
            if (r8 != r6) goto L_0x006c
            u.d r9 = r0.f5551T
            if (r9 == 0) goto L_0x006c
            int[] r10 = r9.f5587p0
            r10 = r10[r7]
            if (r10 == r4) goto L_0x0033
            if (r10 != r6) goto L_0x006c
        L_0x0033:
            int r0 = r9.q()
            u.d r4 = r11.f5823b
            u.c r4 = r4.f5541I
            int r4 = r4.e()
            int r0 = r0 - r4
            u.d r4 = r11.f5823b
            u.c r4 = r4.f5543K
            int r4 = r4.e()
            int r0 = r0 - r4
            v.k r4 = r9.f5564d
            v.f r4 = r4.f5828h
            u.d r5 = r11.f5823b
            u.c r5 = r5.f5541I
            int r5 = r5.e()
            v.o.b(r3, r4, r5)
            v.k r3 = r9.f5564d
            v.f r3 = r3.f5829i
            u.d r4 = r11.f5823b
            u.c r4 = r4.f5543K
            int r4 = r4.e()
            int r4 = -r4
            v.o.b(r1, r3, r4)
            r2.d(r0)
            return
        L_0x006c:
            if (r8 != r4) goto L_0x00a6
            int r0 = r0.q()
            r2.d(r0)
            goto L_0x00a6
        L_0x0076:
            int r0 = r11.f5825d
            if (r0 != r6) goto L_0x00a6
            u.d r0 = r11.f5823b
            u.d r8 = r0.f5551T
            if (r8 == 0) goto L_0x00a6
            int[] r9 = r8.f5587p0
            r9 = r9[r7]
            if (r9 == r4) goto L_0x0088
            if (r9 != r6) goto L_0x00a6
        L_0x0088:
            v.k r2 = r8.f5564d
            v.f r2 = r2.f5828h
            u.c r0 = r0.f5541I
            int r0 = r0.e()
            v.o.b(r3, r2, r0)
            v.k r0 = r8.f5564d
            v.f r0 = r0.f5829i
            u.d r2 = r11.f5823b
            u.c r2 = r2.f5543K
            int r2 = r2.e()
            int r2 = -r2
            v.o.b(r1, r0, r2)
            return
        L_0x00a6:
            boolean r0 = r2.f5806j
            if (r0 == 0) goto L_0x0177
            u.d r0 = r11.f5823b
            boolean r8 = r0.f5558a
            if (r8 == 0) goto L_0x0177
            u.c[] r5 = r0.f5549Q
            r6 = r5[r7]
            u.c r8 = r6.f5531f
            if (r8 == 0) goto L_0x0118
            r9 = r5[r4]
            u.c r9 = r9.f5531f
            if (r9 == 0) goto L_0x0118
            boolean r0 = r0.x()
            if (r0 == 0) goto L_0x00df
            u.d r0 = r11.f5823b
            u.c[] r0 = r0.f5549Q
            r0 = r0[r7]
            int r0 = r0.e()
            r3.f5803f = r0
            u.d r0 = r11.f5823b
            u.c[] r0 = r0.f5549Q
            r0 = r0[r4]
        L_0x00d6:
            int r0 = r0.e()
            int r0 = -r0
            r1.f5803f = r0
            goto L_0x02fd
        L_0x00df:
            u.d r0 = r11.f5823b
            u.c[] r0 = r0.f5549Q
            r0 = r0[r7]
            v.f r0 = v.o.h(r0)
            if (r0 == 0) goto L_0x00f8
            u.d r2 = r11.f5823b
            u.c[] r2 = r2.f5549Q
            r2 = r2[r7]
            int r2 = r2.e()
            v.o.b(r3, r0, r2)
        L_0x00f8:
            u.d r0 = r11.f5823b
            u.c[] r0 = r0.f5549Q
            r0 = r0[r4]
            v.f r0 = v.o.h(r0)
            if (r0 == 0) goto L_0x0112
            u.d r2 = r11.f5823b
            u.c[] r2 = r2.f5549Q
            r2 = r2[r4]
            int r2 = r2.e()
            int r2 = -r2
            v.o.b(r1, r0, r2)
        L_0x0112:
            r3.f5799b = r4
            r1.f5799b = r4
            goto L_0x02fd
        L_0x0118:
            if (r8 == 0) goto L_0x012e
            v.f r0 = v.o.h(r6)
            if (r0 == 0) goto L_0x02fd
            u.d r4 = r11.f5823b
            u.c[] r4 = r4.f5549Q
            r4 = r4[r7]
            int r4 = r4.e()
            v.o.b(r3, r0, r4)
            goto L_0x0170
        L_0x012e:
            r5 = r5[r4]
            u.c r6 = r5.f5531f
            if (r6 == 0) goto L_0x0150
            v.f r0 = v.o.h(r5)
            if (r0 == 0) goto L_0x02fd
            u.d r5 = r11.f5823b
            u.c[] r5 = r5.f5549Q
            r4 = r5[r4]
            int r4 = r4.e()
            int r4 = -r4
            v.o.b(r1, r0, r4)
            int r0 = r2.g
            int r0 = -r0
            v.o.b(r3, r1, r0)
            goto L_0x02fd
        L_0x0150:
            boolean r4 = r0 instanceof u.i
            if (r4 != 0) goto L_0x02fd
            u.d r4 = r0.f5551T
            if (r4 == 0) goto L_0x02fd
            r4 = 7
            u.c r0 = r0.i(r4)
            u.c r0 = r0.f5531f
            if (r0 != 0) goto L_0x02fd
            u.d r0 = r11.f5823b
            u.d r4 = r0.f5551T
            v.k r4 = r4.f5564d
            v.f r4 = r4.f5828h
            int r0 = r0.r()
            v.o.b(r3, r4, r0)
        L_0x0170:
            int r0 = r2.g
            v.o.b(r1, r3, r0)
            goto L_0x02fd
        L_0x0177:
            int r0 = r11.f5825d
            if (r0 != r5) goto L_0x0267
            u.d r0 = r11.f5823b
            int r8 = r0.f5589r
            r9 = 2
            if (r8 == r9) goto L_0x0248
            if (r8 == r5) goto L_0x0186
            goto L_0x0267
        L_0x0186:
            int r8 = r0.f5590s
            if (r8 != r5) goto L_0x0210
            r3.f5798a = r11
            r1.f5798a = r11
            v.m r5 = r0.f5566e
            v.f r8 = r5.f5828h
            r8.f5798a = r11
            v.f r5 = r5.f5829i
            r5.f5798a = r11
            r2.f5798a = r11
            boolean r0 = r0.y()
            if (r0 == 0) goto L_0x01e8
            java.util.ArrayList r0 = r2.f5808l
            u.d r5 = r11.f5823b
            v.m r5 = r5.f5566e
            v.g r5 = r5.f5826e
            r0.add(r5)
            u.d r0 = r11.f5823b
            v.m r0 = r0.f5566e
            v.g r0 = r0.f5826e
            java.util.ArrayList r0 = r0.f5807k
            r0.add(r2)
            u.d r0 = r11.f5823b
            v.m r0 = r0.f5566e
            v.g r5 = r0.f5826e
            r5.f5798a = r11
            java.util.ArrayList r5 = r2.f5808l
            v.f r0 = r0.f5828h
            r5.add(r0)
            java.util.ArrayList r0 = r2.f5808l
            u.d r5 = r11.f5823b
            v.m r5 = r5.f5566e
            v.f r5 = r5.f5829i
            r0.add(r5)
            u.d r0 = r11.f5823b
            v.m r0 = r0.f5566e
            v.f r0 = r0.f5828h
            java.util.ArrayList r0 = r0.f5807k
            r0.add(r2)
            u.d r0 = r11.f5823b
            v.m r0 = r0.f5566e
            v.f r0 = r0.f5829i
            java.util.ArrayList r0 = r0.f5807k
        L_0x01e3:
            r0.add(r2)
            goto L_0x0267
        L_0x01e8:
            u.d r0 = r11.f5823b
            boolean r0 = r0.x()
            if (r0 == 0) goto L_0x0207
            u.d r0 = r11.f5823b
            v.m r0 = r0.f5566e
            v.g r0 = r0.f5826e
            java.util.ArrayList r0 = r0.f5808l
            r0.add(r2)
            java.util.ArrayList r0 = r2.f5807k
            u.d r5 = r11.f5823b
            v.m r5 = r5.f5566e
            v.g r5 = r5.f5826e
            r0.add(r5)
            goto L_0x0267
        L_0x0207:
            u.d r0 = r11.f5823b
            v.m r0 = r0.f5566e
            v.g r0 = r0.f5826e
            java.util.ArrayList r0 = r0.f5808l
            goto L_0x01e3
        L_0x0210:
            v.m r0 = r0.f5566e
            v.g r0 = r0.f5826e
            java.util.ArrayList r5 = r2.f5808l
            r5.add(r0)
            java.util.ArrayList r0 = r0.f5807k
            r0.add(r2)
            u.d r0 = r11.f5823b
            v.m r0 = r0.f5566e
            v.f r0 = r0.f5828h
            java.util.ArrayList r0 = r0.f5807k
            r0.add(r2)
            u.d r0 = r11.f5823b
            v.m r0 = r0.f5566e
            v.f r0 = r0.f5829i
            java.util.ArrayList r0 = r0.f5807k
            r0.add(r2)
            r2.f5799b = r4
            java.util.ArrayList r0 = r2.f5807k
            r0.add(r3)
            java.util.ArrayList r0 = r2.f5807k
            r0.add(r1)
            java.util.ArrayList r0 = r3.f5808l
            r0.add(r2)
            java.util.ArrayList r0 = r1.f5808l
            goto L_0x01e3
        L_0x0248:
            u.d r0 = r0.f5551T
            if (r0 != 0) goto L_0x024d
            goto L_0x0267
        L_0x024d:
            v.m r0 = r0.f5566e
            v.g r0 = r0.f5826e
            java.util.ArrayList r5 = r2.f5808l
            r5.add(r0)
            java.util.ArrayList r0 = r0.f5807k
            r0.add(r2)
            r2.f5799b = r4
            java.util.ArrayList r0 = r2.f5807k
            r0.add(r3)
            java.util.ArrayList r0 = r2.f5807k
            r0.add(r1)
        L_0x0267:
            u.d r0 = r11.f5823b
            u.c[] r5 = r0.f5549Q
            r8 = r5[r7]
            u.c r9 = r8.f5531f
            if (r9 == 0) goto L_0x02b2
            r10 = r5[r4]
            u.c r10 = r10.f5531f
            if (r10 == 0) goto L_0x02b2
            boolean r0 = r0.x()
            if (r0 == 0) goto L_0x0291
            u.d r0 = r11.f5823b
            u.c[] r0 = r0.f5549Q
            r0 = r0[r7]
            int r0 = r0.e()
            r3.f5803f = r0
            u.d r0 = r11.f5823b
            u.c[] r0 = r0.f5549Q
            r0 = r0[r4]
            goto L_0x00d6
        L_0x0291:
            u.d r0 = r11.f5823b
            u.c[] r0 = r0.f5549Q
            r0 = r0[r7]
            v.f r0 = v.o.h(r0)
            u.d r1 = r11.f5823b
            u.c[] r1 = r1.f5549Q
            r1 = r1[r4]
            v.f r1 = v.o.h(r1)
            if (r0 == 0) goto L_0x02aa
            r0.b(r11)
        L_0x02aa:
            if (r1 == 0) goto L_0x02af
            r1.b(r11)
        L_0x02af:
            r11.f5830j = r6
            goto L_0x02fd
        L_0x02b2:
            if (r9 == 0) goto L_0x02c8
            v.f r0 = v.o.h(r8)
            if (r0 == 0) goto L_0x02fd
            u.d r5 = r11.f5823b
            u.c[] r5 = r5.f5549Q
            r5 = r5[r7]
            int r5 = r5.e()
            v.o.b(r3, r0, r5)
            goto L_0x02fa
        L_0x02c8:
            r5 = r5[r4]
            u.c r6 = r5.f5531f
            if (r6 == 0) goto L_0x02e7
            v.f r0 = v.o.h(r5)
            if (r0 == 0) goto L_0x02fd
            u.d r5 = r11.f5823b
            u.c[] r5 = r5.f5549Q
            r4 = r5[r4]
            int r4 = r4.e()
            int r4 = -r4
            v.o.b(r1, r0, r4)
            r0 = -1
            r11.c(r3, r1, r0, r2)
            goto L_0x02fd
        L_0x02e7:
            boolean r5 = r0 instanceof u.i
            if (r5 != 0) goto L_0x02fd
            u.d r5 = r0.f5551T
            if (r5 == 0) goto L_0x02fd
            v.k r5 = r5.f5564d
            v.f r5 = r5.f5828h
            int r0 = r0.r()
            v.o.b(r3, r5, r0)
        L_0x02fa:
            r11.c(r1, r3, r4, r2)
        L_0x02fd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: v.k.d():void");
    }

    public final void e() {
        C0450f fVar = this.f5828h;
        if (fVar.f5806j) {
            this.f5823b.f5556Y = fVar.g;
        }
    }

    public final void f() {
        this.f5824c = null;
        this.f5828h.c();
        this.f5829i.c();
        this.f5826e.c();
        this.g = false;
    }

    public final boolean k() {
        if (this.f5825d != 3 || this.f5823b.f5589r == 0) {
            return true;
        }
        return false;
    }

    public final void n() {
        this.g = false;
        C0450f fVar = this.f5828h;
        fVar.c();
        fVar.f5806j = false;
        C0450f fVar2 = this.f5829i;
        fVar2.c();
        fVar2.f5806j = false;
        this.f5826e.f5806j = false;
    }

    public final String toString() {
        return "HorizontalRun " + this.f5823b.f5572h0;
    }
}
