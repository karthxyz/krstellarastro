package u;

import s.c;
import s.g;

public abstract class j {

    /* renamed from: a  reason: collision with root package name */
    public static final boolean[] f5678a = new boolean[3];

    /* JADX WARNING: Code restructure failed: missing block: B:176:0x0282, code lost:
        if (r2.f5529d == r7) goto L_0x0286;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x0108, code lost:
        if (r4.f5529d == r13) goto L_0x010c;
     */
    /* JADX WARNING: Removed duplicated region for block: B:202:0x0305  */
    /* JADX WARNING: Removed duplicated region for block: B:211:0x032f  */
    /* JADX WARNING: Removed duplicated region for block: B:212:0x0333  */
    /* JADX WARNING: Removed duplicated region for block: B:215:0x033b  */
    /* JADX WARNING: Removed duplicated region for block: B:250:0x043d A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:276:0x04a4 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:307:0x050c  */
    /* JADX WARNING: Removed duplicated region for block: B:309:0x0513  */
    /* JADX WARNING: Removed duplicated region for block: B:314:0x0524  */
    /* JADX WARNING: Removed duplicated region for block: B:321:0x053d  */
    /* JADX WARNING: Removed duplicated region for block: B:323:0x0548  */
    /* JADX WARNING: Removed duplicated region for block: B:325:0x0554  */
    /* JADX WARNING: Removed duplicated region for block: B:326:0x0557  */
    /* JADX WARNING: Removed duplicated region for block: B:330:0x057a  */
    /* JADX WARNING: Removed duplicated region for block: B:331:0x057c  */
    /* JADX WARNING: Removed duplicated region for block: B:340:0x0591  */
    /* JADX WARNING: Removed duplicated region for block: B:341:0x0594  */
    /* JADX WARNING: Removed duplicated region for block: B:344:0x059a  */
    /* JADX WARNING: Removed duplicated region for block: B:388:0x066a  */
    /* JADX WARNING: Removed duplicated region for block: B:402:0x06b1  */
    /* JADX WARNING: Removed duplicated region for block: B:403:0x06b3  */
    /* JADX WARNING: Removed duplicated region for block: B:406:0x06be  */
    /* JADX WARNING: Removed duplicated region for block: B:407:0x06c1  */
    /* JADX WARNING: Removed duplicated region for block: B:410:0x06c7  */
    /* JADX WARNING: Removed duplicated region for block: B:411:0x06ca  */
    /* JADX WARNING: Removed duplicated region for block: B:413:0x06ce  */
    /* JADX WARNING: Removed duplicated region for block: B:418:0x06de  */
    /* JADX WARNING: Removed duplicated region for block: B:434:0x0112 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x00f0  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x00fc  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x010f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void a(u.e r36, s.c r37, java.util.ArrayList r38, int r39) {
        /*
            r0 = r36
            r10 = r37
            r11 = r38
            r12 = 2
            if (r39 != 0) goto L_0x0012
            int r1 = r0.f5618z0
            u.b[] r2 = r0.f5600C0
            r14 = r1
            r15 = r2
            r16 = 0
            goto L_0x001a
        L_0x0012:
            int r1 = r0.f5598A0
            u.b[] r2 = r0.f5599B0
            r14 = r1
            r15 = r2
            r16 = r12
        L_0x001a:
            r9 = 0
        L_0x001b:
            if (r9 >= r14) goto L_0x070a
            r1 = r15[r9]
            boolean r2 = r1.f5525q
            u.d r8 = r1.f5511a
            r3 = 3
            r4 = 1
            r7 = 8
            r17 = 0
            if (r2 != 0) goto L_0x0154
            int r2 = r1.f5521l
            int r6 = r2 * 2
            r13 = r8
            r20 = r13
            r18 = 0
        L_0x0034:
            if (r18 != 0) goto L_0x011e
            int r5 = r1.f5518i
            int r5 = r5 + r4
            r1.f5518i = r5
            u.d[] r5 = r13.f5582m0
            r5[r2] = r17
            u.d[] r5 = r13.f5580l0
            r5[r2] = r17
            int r5 = r13.f5570g0
            u.c[] r4 = r13.f5549Q
            if (r5 == r7) goto L_0x00eb
            r13.j(r2)
            r5 = r4[r6]
            r5.e()
            int r5 = r6 + 1
            r23 = r4[r5]
            r23.e()
            r23 = r4[r6]
            r23.e()
            r5 = r4[r5]
            r5.e()
            u.d r5 = r1.f5512b
            if (r5 != 0) goto L_0x0068
            r1.f5512b = r13
        L_0x0068:
            r1.f5514d = r13
            int[] r5 = r13.f5587p0
            r5 = r5[r2]
            if (r5 != r3) goto L_0x00eb
            int[] r7 = r13.f5591t
            r7 = r7[r2]
            if (r7 == 0) goto L_0x007e
            if (r7 == r3) goto L_0x007e
            if (r7 != r12) goto L_0x007b
            goto L_0x007e
        L_0x007b:
            r25 = r9
            goto L_0x00cf
        L_0x007e:
            int r12 = r1.f5519j
            r22 = 1
            int r12 = r12 + 1
            r1.f5519j = r12
            float[] r12 = r13.f5578k0
            r12 = r12[r2]
            r21 = 0
            int r24 = (r12 > r21 ? 1 : (r12 == r21 ? 0 : -1))
            if (r24 <= 0) goto L_0x0095
            float r3 = r1.f5520k
            float r3 = r3 + r12
            r1.f5520k = r3
        L_0x0095:
            int r3 = r13.f5570g0
            r25 = r9
            r9 = 8
            if (r3 == r9) goto L_0x00bf
            r3 = 3
            if (r5 != r3) goto L_0x00bf
            if (r7 == 0) goto L_0x00a4
            if (r7 != r3) goto L_0x00bf
        L_0x00a4:
            r3 = 0
            int r5 = (r12 > r3 ? 1 : (r12 == r3 ? 0 : -1))
            r3 = 1
            if (r5 >= 0) goto L_0x00ad
            r1.n = r3
            goto L_0x00af
        L_0x00ad:
            r1.f5523o = r3
        L_0x00af:
            java.util.ArrayList r3 = r1.f5517h
            if (r3 != 0) goto L_0x00ba
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r1.f5517h = r3
        L_0x00ba:
            java.util.ArrayList r3 = r1.f5517h
            r3.add(r13)
        L_0x00bf:
            u.d r3 = r1.f5516f
            if (r3 != 0) goto L_0x00c5
            r1.f5516f = r13
        L_0x00c5:
            u.d r3 = r1.g
            if (r3 == 0) goto L_0x00cd
            u.d[] r3 = r3.f5580l0
            r3[r2] = r13
        L_0x00cd:
            r1.g = r13
        L_0x00cf:
            if (r2 != 0) goto L_0x00dd
            int r3 = r13.f5589r
            if (r3 == 0) goto L_0x00d6
            goto L_0x00e8
        L_0x00d6:
            int r3 = r13.f5592u
            if (r3 != 0) goto L_0x00e8
            int r3 = r13.f5593v
            goto L_0x00e8
        L_0x00dd:
            int r3 = r13.f5590s
            if (r3 == 0) goto L_0x00e2
            goto L_0x00e8
        L_0x00e2:
            int r3 = r13.f5595x
            if (r3 != 0) goto L_0x00e8
            int r3 = r13.f5596y
        L_0x00e8:
            r3 = r20
            goto L_0x00ee
        L_0x00eb:
            r25 = r9
            goto L_0x00e8
        L_0x00ee:
            if (r3 == r13) goto L_0x00f4
            u.d[] r3 = r3.f5582m0
            r3[r2] = r13
        L_0x00f4:
            int r3 = r6 + 1
            r3 = r4[r3]
            u.c r3 = r3.f5531f
            if (r3 == 0) goto L_0x010a
            u.d r3 = r3.f5529d
            u.c[] r4 = r3.f5549Q
            r4 = r4[r6]
            u.c r4 = r4.f5531f
            if (r4 == 0) goto L_0x010a
            u.d r4 = r4.f5529d
            if (r4 == r13) goto L_0x010c
        L_0x010a:
            r3 = r17
        L_0x010c:
            if (r3 == 0) goto L_0x010f
            goto L_0x0112
        L_0x010f:
            r3 = r13
            r18 = 1
        L_0x0112:
            r20 = r13
            r9 = r25
            r4 = 1
            r7 = 8
            r12 = 2
            r13 = r3
            r3 = 3
            goto L_0x0034
        L_0x011e:
            r25 = r9
            u.d r3 = r1.f5512b
            if (r3 == 0) goto L_0x012b
            u.c[] r3 = r3.f5549Q
            r3 = r3[r6]
            r3.e()
        L_0x012b:
            u.d r3 = r1.f5514d
            if (r3 == 0) goto L_0x0138
            int r6 = r6 + 1
            u.c[] r3 = r3.f5549Q
            r3 = r3[r6]
            r3.e()
        L_0x0138:
            r1.f5513c = r13
            if (r2 != 0) goto L_0x0143
            boolean r2 = r1.f5522m
            if (r2 == 0) goto L_0x0143
            r1.f5515e = r13
            goto L_0x0145
        L_0x0143:
            r1.f5515e = r8
        L_0x0145:
            boolean r2 = r1.f5523o
            if (r2 == 0) goto L_0x014f
            boolean r2 = r1.n
            if (r2 == 0) goto L_0x014f
            r2 = 1
            goto L_0x0150
        L_0x014f:
            r2 = 0
        L_0x0150:
            r1.f5524p = r2
            r2 = 1
            goto L_0x0157
        L_0x0154:
            r25 = r9
            r2 = r4
        L_0x0157:
            r1.f5525q = r2
            if (r11 == 0) goto L_0x016c
            boolean r2 = r11.contains(r8)
            if (r2 == 0) goto L_0x0162
            goto L_0x016c
        L_0x0162:
            r30 = r14
            r31 = r15
            r23 = r25
            r19 = 0
            goto L_0x06fd
        L_0x016c:
            u.d r12 = r1.f5513c
            u.d r13 = r1.f5512b
            u.d r9 = r1.f5514d
            u.d r2 = r1.f5515e
            float r3 = r1.f5520k
            int[] r4 = r0.f5587p0
            r4 = r4[r39]
            r7 = 2
            if (r4 != r7) goto L_0x017f
            r4 = 1
            goto L_0x0180
        L_0x017f:
            r4 = 0
        L_0x0180:
            if (r39 != 0) goto L_0x019f
            int r5 = r2.f5574i0
            r6 = 1
            if (r5 != 0) goto L_0x018a
            r22 = 1
            goto L_0x018c
        L_0x018a:
            r22 = 0
        L_0x018c:
            if (r5 != r6) goto L_0x0191
            r18 = r6
            goto L_0x0193
        L_0x0191:
            r18 = 0
        L_0x0193:
            if (r5 != r7) goto L_0x0197
            r5 = r6
            goto L_0x0198
        L_0x0197:
            r5 = 0
        L_0x0198:
            r26 = r3
            r7 = r8
            r20 = r22
        L_0x019d:
            r6 = 0
            goto L_0x01bb
        L_0x019f:
            r6 = 1
            int r5 = r2.f5576j0
            if (r5 != 0) goto L_0x01a7
            r18 = r6
            goto L_0x01a9
        L_0x01a7:
            r18 = 0
        L_0x01a9:
            if (r5 != r6) goto L_0x01ad
            r6 = 1
            goto L_0x01ae
        L_0x01ad:
            r6 = 0
        L_0x01ae:
            if (r5 != r7) goto L_0x01b2
            r5 = 1
            goto L_0x01b3
        L_0x01b2:
            r5 = 0
        L_0x01b3:
            r26 = r3
            r7 = r8
            r20 = r18
            r18 = r6
            goto L_0x019d
        L_0x01bb:
            u.c[] r3 = r0.f5549Q
            if (r6 != 0) goto L_0x029b
            u.c[] r11 = r7.f5549Q
            r11 = r11[r16]
            if (r5 == 0) goto L_0x01c8
            r27 = 1
            goto L_0x01ca
        L_0x01c8:
            r27 = 4
        L_0x01ca:
            int r28 = r11.e()
            r29 = r6
            int[] r6 = r7.f5587p0
            r30 = r14
            r14 = r6[r39]
            r31 = r15
            r15 = 3
            if (r14 != r15) goto L_0x01e3
            int[] r14 = r7.f5591t
            r14 = r14[r39]
            if (r14 != 0) goto L_0x01e3
            r14 = 1
            goto L_0x01e4
        L_0x01e3:
            r14 = 0
        L_0x01e4:
            u.c r15 = r11.f5531f
            if (r15 == 0) goto L_0x01f0
            if (r7 == r8) goto L_0x01f0
            int r15 = r15.e()
            int r28 = r15 + r28
        L_0x01f0:
            r15 = r28
            if (r5 == 0) goto L_0x01fd
            if (r7 == r8) goto L_0x01fd
            if (r7 == r13) goto L_0x01fd
            r28 = r2
            r27 = 8
            goto L_0x01ff
        L_0x01fd:
            r28 = r2
        L_0x01ff:
            u.c r2 = r11.f5531f
            if (r2 == 0) goto L_0x023d
            if (r7 != r13) goto L_0x0212
            r32 = r8
            s.g r8 = r11.f5533i
            s.g r2 = r2.f5533i
            r33 = r1
            r1 = 6
            r10.f(r8, r2, r15, r1)
            goto L_0x021f
        L_0x0212:
            r33 = r1
            r32 = r8
            s.g r1 = r11.f5533i
            s.g r2 = r2.f5533i
            r8 = 8
            r10.f(r1, r2, r15, r8)
        L_0x021f:
            if (r14 == 0) goto L_0x0225
            if (r5 != 0) goto L_0x0225
            r27 = 5
        L_0x0225:
            if (r7 != r13) goto L_0x0231
            if (r5 == 0) goto L_0x0231
            boolean[] r1 = r7.S
            boolean r1 = r1[r39]
            if (r1 == 0) goto L_0x0231
            r1 = 5
            goto L_0x0233
        L_0x0231:
            r1 = r27
        L_0x0233:
            s.g r2 = r11.f5533i
            u.c r8 = r11.f5531f
            s.g r8 = r8.f5533i
            r10.e(r2, r8, r15, r1)
            goto L_0x0241
        L_0x023d:
            r33 = r1
            r32 = r8
        L_0x0241:
            u.c[] r1 = r7.f5549Q
            if (r4 == 0) goto L_0x026e
            int r2 = r7.f5570g0
            r8 = 8
            if (r2 == r8) goto L_0x0260
            r2 = r6[r39]
            r6 = 3
            if (r2 != r6) goto L_0x0260
            int r2 = r16 + 1
            r2 = r1[r2]
            s.g r2 = r2.f5533i
            r6 = r1[r16]
            s.g r6 = r6.f5533i
            r8 = 0
            r11 = 5
            r10.f(r2, r6, r8, r11)
            goto L_0x0261
        L_0x0260:
            r8 = 0
        L_0x0261:
            r2 = r1[r16]
            s.g r2 = r2.f5533i
            r3 = r3[r16]
            s.g r3 = r3.f5533i
            r6 = 8
            r10.f(r2, r3, r8, r6)
        L_0x026e:
            int r2 = r16 + 1
            r1 = r1[r2]
            u.c r1 = r1.f5531f
            if (r1 == 0) goto L_0x0284
            u.d r1 = r1.f5529d
            u.c[] r2 = r1.f5549Q
            r2 = r2[r16]
            u.c r2 = r2.f5531f
            if (r2 == 0) goto L_0x0284
            u.d r2 = r2.f5529d
            if (r2 == r7) goto L_0x0286
        L_0x0284:
            r1 = r17
        L_0x0286:
            if (r1 == 0) goto L_0x028c
            r7 = r1
            r6 = r29
            goto L_0x028d
        L_0x028c:
            r6 = 1
        L_0x028d:
            r11 = r38
            r2 = r28
            r14 = r30
            r15 = r31
            r8 = r32
            r1 = r33
            goto L_0x01bb
        L_0x029b:
            r33 = r1
            r28 = r2
            r32 = r8
            r30 = r14
            r31 = r15
            if (r9 == 0) goto L_0x0302
            u.c[] r1 = r12.f5549Q
            int r2 = r16 + 1
            r1 = r1[r2]
            u.c r1 = r1.f5531f
            if (r1 == 0) goto L_0x0302
            u.c[] r1 = r9.f5549Q
            r1 = r1[r2]
            int[] r6 = r9.f5587p0
            r6 = r6[r39]
            r7 = 3
            if (r6 != r7) goto L_0x02d8
            int[] r6 = r9.f5591t
            r6 = r6[r39]
            if (r6 != 0) goto L_0x02d8
            if (r5 != 0) goto L_0x02d8
            u.c r6 = r1.f5531f
            u.d r7 = r6.f5529d
            if (r7 != r0) goto L_0x02d8
            s.g r7 = r1.f5533i
            s.g r6 = r6.f5533i
            int r8 = r1.e()
            int r8 = -r8
            r11 = 5
            r10.e(r7, r6, r8, r11)
            goto L_0x02ee
        L_0x02d8:
            r11 = 5
            if (r5 == 0) goto L_0x02ee
            u.c r6 = r1.f5531f
            u.d r7 = r6.f5529d
            if (r7 != r0) goto L_0x02ee
            s.g r7 = r1.f5533i
            s.g r6 = r6.f5533i
            int r8 = r1.e()
            int r8 = -r8
            r14 = 4
            r10.e(r7, r6, r8, r14)
        L_0x02ee:
            s.g r6 = r1.f5533i
            u.c[] r7 = r12.f5549Q
            r2 = r7[r2]
            u.c r2 = r2.f5531f
            s.g r2 = r2.f5533i
            int r1 = r1.e()
            int r1 = -r1
            r7 = 6
            r10.g(r6, r2, r1, r7)
            goto L_0x0303
        L_0x0302:
            r11 = 5
        L_0x0303:
            if (r4 == 0) goto L_0x031a
            int r1 = r16 + 1
            r2 = r3[r1]
            s.g r2 = r2.f5533i
            u.c[] r3 = r12.f5549Q
            r1 = r3[r1]
            s.g r3 = r1.f5533i
            int r1 = r1.e()
            r4 = 8
            r10.f(r2, r3, r1, r4)
        L_0x031a:
            r1 = r33
            java.util.ArrayList r2 = r1.f5517h
            if (r2 == 0) goto L_0x0437
            int r3 = r2.size()
            r4 = 1
            if (r3 <= r4) goto L_0x0437
            boolean r6 = r1.n
            if (r6 == 0) goto L_0x0333
            boolean r6 = r1.f5524p
            if (r6 != 0) goto L_0x0333
            int r6 = r1.f5519j
            float r6 = (float) r6
            goto L_0x0335
        L_0x0333:
            r6 = r26
        L_0x0335:
            r14 = r17
            r7 = 0
            r8 = 0
        L_0x0339:
            if (r8 >= r3) goto L_0x0437
            java.lang.Object r15 = r2.get(r8)
            u.d r15 = (u.d) r15
            float[] r4 = r15.f5578k0
            r4 = r4[r39]
            r21 = 0
            int r24 = (r4 > r21 ? 1 : (r4 == r21 ? 0 : -1))
            u.c[] r11 = r15.f5549Q
            if (r24 >= 0) goto L_0x036a
            boolean r4 = r1.f5524p
            if (r4 == 0) goto L_0x0363
            int r0 = r16 + 1
            r0 = r11[r0]
            s.g r0 = r0.f5533i
            r4 = r11[r16]
            s.g r4 = r4.f5533i
            r11 = 0
            r15 = 4
            r10.e(r0, r4, r11, r15)
            r24 = r15
            goto L_0x0381
        L_0x0363:
            r24 = 4
            r4 = 1065353216(0x3f800000, float:1.0)
        L_0x0367:
            r21 = 0
            goto L_0x036d
        L_0x036a:
            r24 = 4
            goto L_0x0367
        L_0x036d:
            int r26 = (r4 > r21 ? 1 : (r4 == r21 ? 0 : -1))
            if (r26 != 0) goto L_0x038b
            int r0 = r16 + 1
            r0 = r11[r0]
            s.g r0 = r0.f5533i
            r4 = r11[r16]
            s.g r4 = r4.f5533i
            r11 = 0
            r15 = 8
            r10.e(r0, r4, r11, r15)
        L_0x0381:
            r29 = r2
            r27 = r3
            r19 = r11
            r21 = 0
            goto L_0x042b
        L_0x038b:
            r19 = 0
            if (r14 == 0) goto L_0x041d
            u.c[] r14 = r14.f5549Q
            r0 = r14[r16]
            s.g r0 = r0.f5533i
            int r27 = r16 + 1
            r14 = r14[r27]
            s.g r14 = r14.f5533i
            r29 = r2
            r2 = r11[r16]
            s.g r2 = r2.f5533i
            r11 = r11[r27]
            s.g r11 = r11.f5533i
            r27 = r3
            s.b r3 = r37.l()
            r33 = r15
            r15 = 0
            r3.f5358b = r15
            int r21 = (r6 > r15 ? 1 : (r6 == r15 ? 0 : -1))
            r15 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r21 == 0) goto L_0x03ba
            int r21 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r21 != 0) goto L_0x03c2
        L_0x03ba:
            r26 = r4
            r4 = r15
            r15 = 1065353216(0x3f800000, float:1.0)
            r21 = 0
            goto L_0x0407
        L_0x03c2:
            r21 = 0
            int r34 = (r7 > r21 ? 1 : (r7 == r21 ? 0 : -1))
            if (r34 != 0) goto L_0x03d7
            s.a r2 = r3.f5360d
            r7 = 1065353216(0x3f800000, float:1.0)
            r2.j(r0, r7)
            s.a r0 = r3.f5360d
            r0.j(r14, r15)
        L_0x03d4:
            r26 = r4
            goto L_0x0419
        L_0x03d7:
            r15 = 1065353216(0x3f800000, float:1.0)
            if (r26 != 0) goto L_0x03e8
            s.a r0 = r3.f5360d
            r0.j(r2, r15)
            s.a r0 = r3.f5360d
            r2 = -1082130432(0xffffffffbf800000, float:-1.0)
            r0.j(r11, r2)
            goto L_0x03d4
        L_0x03e8:
            float r7 = r7 / r6
            float r26 = r4 / r6
            float r7 = r7 / r26
            r26 = r4
            s.a r4 = r3.f5360d
            r4.j(r0, r15)
            s.a r0 = r3.f5360d
            r4 = -1082130432(0xffffffffbf800000, float:-1.0)
            r0.j(r14, r4)
            s.a r0 = r3.f5360d
            r0.j(r11, r7)
            s.a r0 = r3.f5360d
            float r4 = -r7
        L_0x0403:
            r0.j(r2, r4)
            goto L_0x0419
        L_0x0407:
            s.a r7 = r3.f5360d
            r7.j(r0, r15)
            s.a r0 = r3.f5360d
            r0.j(r14, r4)
            s.a r0 = r3.f5360d
            r0.j(r11, r15)
            s.a r0 = r3.f5360d
            goto L_0x0403
        L_0x0419:
            r10.c(r3)
            goto L_0x0427
        L_0x041d:
            r29 = r2
            r27 = r3
            r26 = r4
            r33 = r15
            r21 = 0
        L_0x0427:
            r7 = r26
            r14 = r33
        L_0x042b:
            int r8 = r8 + 1
            r3 = r27
            r2 = r29
            r4 = 1
            r11 = 5
            r0 = r36
            goto L_0x0339
        L_0x0437:
            r19 = 0
            r24 = 4
            if (r13 == 0) goto L_0x0444
            if (r13 == r9) goto L_0x0441
            if (r5 == 0) goto L_0x0444
        L_0x0441:
            r0 = r32
            goto L_0x044b
        L_0x0444:
            r14 = r9
            r15 = r25
            r0 = r32
            r11 = 2
            goto L_0x04a2
        L_0x044b:
            u.c[] r0 = r0.f5549Q
            r0 = r0[r16]
            u.c[] r1 = r12.f5549Q
            int r2 = r16 + 1
            r1 = r1[r2]
            u.c r0 = r0.f5531f
            if (r0 == 0) goto L_0x045d
            s.g r0 = r0.f5533i
            r3 = r0
            goto L_0x045f
        L_0x045d:
            r3 = r17
        L_0x045f:
            u.c r0 = r1.f5531f
            if (r0 == 0) goto L_0x0467
            s.g r0 = r0.f5533i
            r6 = r0
            goto L_0x0469
        L_0x0467:
            r6 = r17
        L_0x0469:
            u.c[] r0 = r13.f5549Q
            r0 = r0[r16]
            if (r9 == 0) goto L_0x0473
            u.c[] r1 = r9.f5549Q
            r1 = r1[r2]
        L_0x0473:
            if (r3 == 0) goto L_0x049a
            if (r6 == 0) goto L_0x049a
            r2 = r28
            if (r39 != 0) goto L_0x047f
            float r2 = r2.f5565d0
        L_0x047d:
            r5 = r2
            goto L_0x0482
        L_0x047f:
            float r2 = r2.f5567e0
            goto L_0x047d
        L_0x0482:
            int r4 = r0.e()
            int r8 = r1.e()
            s.g r2 = r0.f5533i
            s.g r7 = r1.f5533i
            r0 = 7
            r1 = r37
            r11 = 2
            r14 = r9
            r15 = r25
            r9 = r0
            r1.b(r2, r3, r4, r5, r6, r7, r8, r9)
            goto L_0x049e
        L_0x049a:
            r14 = r9
            r15 = r25
            r11 = 2
        L_0x049e:
            r23 = r15
            goto L_0x06a3
        L_0x04a2:
            if (r20 == 0) goto L_0x0583
            if (r13 == 0) goto L_0x0583
            int r2 = r1.f5519j
            if (r2 <= 0) goto L_0x04b1
            int r1 = r1.f5518i
            if (r1 != r2) goto L_0x04b1
            r22 = 1
            goto L_0x04b3
        L_0x04b1:
            r22 = r19
        L_0x04b3:
            r8 = r13
            r9 = r8
        L_0x04b5:
            if (r9 == 0) goto L_0x049e
            u.d[] r1 = r9.f5582m0
            r1 = r1[r39]
            r7 = r1
        L_0x04bc:
            if (r7 == 0) goto L_0x04c9
            int r1 = r7.f5570g0
            r6 = 8
            if (r1 != r6) goto L_0x04cb
            u.d[] r1 = r7.f5582m0
            r7 = r1[r39]
            goto L_0x04bc
        L_0x04c9:
            r6 = 8
        L_0x04cb:
            if (r7 != 0) goto L_0x04d7
            if (r9 != r14) goto L_0x04d0
            goto L_0x04d7
        L_0x04d0:
            r21 = r7
            r23 = r8
            r11 = r9
            goto L_0x0574
        L_0x04d7:
            u.c[] r1 = r9.f5549Q
            r2 = r1[r16]
            s.g r3 = r2.f5533i
            u.c r4 = r2.f5531f
            if (r4 == 0) goto L_0x04e4
            s.g r4 = r4.f5533i
            goto L_0x04e6
        L_0x04e4:
            r4 = r17
        L_0x04e6:
            if (r8 == r9) goto L_0x04f1
            u.c[] r4 = r8.f5549Q
            int r5 = r16 + 1
            r4 = r4[r5]
        L_0x04ee:
            s.g r4 = r4.f5533i
            goto L_0x04fe
        L_0x04f1:
            if (r9 != r13) goto L_0x04fe
            u.c[] r4 = r0.f5549Q
            r4 = r4[r16]
            u.c r4 = r4.f5531f
            if (r4 == 0) goto L_0x04fc
            goto L_0x04ee
        L_0x04fc:
            r4 = r17
        L_0x04fe:
            int r2 = r2.e()
            int r5 = r16 + 1
            r21 = r1[r5]
            int r21 = r21.e()
            if (r7 == 0) goto L_0x0513
            u.c[] r6 = r7.f5549Q
            r6 = r6[r16]
        L_0x0510:
            s.g r11 = r6.f5533i
            goto L_0x051e
        L_0x0513:
            u.c[] r6 = r12.f5549Q
            r6 = r6[r5]
            u.c r6 = r6.f5531f
            if (r6 == 0) goto L_0x051c
            goto L_0x0510
        L_0x051c:
            r11 = r17
        L_0x051e:
            r1 = r1[r5]
            s.g r1 = r1.f5533i
            if (r6 == 0) goto L_0x052a
            int r6 = r6.e()
            int r21 = r6 + r21
        L_0x052a:
            u.c[] r6 = r8.f5549Q
            r6 = r6[r5]
            int r6 = r6.e()
            int r6 = r6 + r2
            if (r3 == 0) goto L_0x04d0
            if (r4 == 0) goto L_0x04d0
            if (r11 == 0) goto L_0x04d0
            if (r1 == 0) goto L_0x04d0
            if (r9 != r13) goto L_0x0546
            u.c[] r2 = r13.f5549Q
            r2 = r2[r16]
            int r2 = r2.e()
            r6 = r2
        L_0x0546:
            if (r9 != r14) goto L_0x0552
            u.c[] r2 = r14.f5549Q
            r2 = r2[r5]
            int r2 = r2.e()
            r21 = r2
        L_0x0552:
            if (r22 == 0) goto L_0x0557
            r24 = 8
            goto L_0x0559
        L_0x0557:
            r24 = 5
        L_0x0559:
            r5 = 1056964608(0x3f000000, float:0.5)
            r25 = r1
            r1 = r37
            r2 = r3
            r3 = r4
            r4 = r6
            r23 = 8
            r6 = r11
            r11 = r7
            r7 = r25
            r23 = r8
            r8 = r21
            r21 = r11
            r11 = r9
            r9 = r24
            r1.b(r2, r3, r4, r5, r6, r7, r8, r9)
        L_0x0574:
            int r1 = r11.f5570g0
            r9 = 8
            if (r1 == r9) goto L_0x057c
            r8 = r11
            goto L_0x057e
        L_0x057c:
            r8 = r23
        L_0x057e:
            r9 = r21
            r11 = 2
            goto L_0x04b5
        L_0x0583:
            r9 = 8
            if (r18 == 0) goto L_0x049e
            if (r13 == 0) goto L_0x049e
            int r2 = r1.f5519j
            if (r2 <= 0) goto L_0x0594
            int r1 = r1.f5518i
            if (r1 != r2) goto L_0x0594
            r22 = 1
            goto L_0x0596
        L_0x0594:
            r22 = r19
        L_0x0596:
            r8 = r13
            r11 = r8
        L_0x0598:
            if (r11 == 0) goto L_0x064f
            u.d[] r1 = r11.f5582m0
            r1 = r1[r39]
        L_0x059e:
            if (r1 == 0) goto L_0x05a9
            int r2 = r1.f5570g0
            if (r2 != r9) goto L_0x05a9
            u.d[] r1 = r1.f5582m0
            r1 = r1[r39]
            goto L_0x059e
        L_0x05a9:
            if (r11 == r13) goto L_0x063c
            if (r11 == r14) goto L_0x063c
            if (r1 == 0) goto L_0x063c
            if (r1 != r14) goto L_0x05b4
            r7 = r17
            goto L_0x05b5
        L_0x05b4:
            r7 = r1
        L_0x05b5:
            u.c[] r1 = r11.f5549Q
            r2 = r1[r16]
            s.g r3 = r2.f5533i
            u.c[] r4 = r8.f5549Q
            int r5 = r16 + 1
            r4 = r4[r5]
            s.g r4 = r4.f5533i
            int r2 = r2.e()
            r6 = r1[r5]
            int r6 = r6.e()
            if (r7 == 0) goto L_0x05e1
            u.c[] r1 = r7.f5549Q
            r1 = r1[r16]
            s.g r9 = r1.f5533i
            r21 = r7
            u.c r7 = r1.f5531f
            if (r7 == 0) goto L_0x05de
            s.g r7 = r7.f5533i
            goto L_0x05f7
        L_0x05de:
            r7 = r17
            goto L_0x05f7
        L_0x05e1:
            r21 = r7
            u.c[] r7 = r14.f5549Q
            r7 = r7[r16]
            if (r7 == 0) goto L_0x05ec
            s.g r9 = r7.f5533i
            goto L_0x05ee
        L_0x05ec:
            r9 = r17
        L_0x05ee:
            r1 = r1[r5]
            s.g r1 = r1.f5533i
            r35 = r7
            r7 = r1
            r1 = r35
        L_0x05f7:
            if (r1 == 0) goto L_0x0601
            int r1 = r1.e()
            int r1 = r1 + r6
            r23 = r1
            goto L_0x0603
        L_0x0601:
            r23 = r6
        L_0x0603:
            u.c[] r1 = r8.f5549Q
            r1 = r1[r5]
            int r1 = r1.e()
            int r5 = r1 + r2
            if (r22 == 0) goto L_0x0612
            r25 = 8
            goto L_0x0614
        L_0x0612:
            r25 = r24
        L_0x0614:
            if (r3 == 0) goto L_0x0633
            if (r4 == 0) goto L_0x0633
            if (r9 == 0) goto L_0x0633
            if (r7 == 0) goto L_0x0633
            r6 = 1056964608(0x3f000000, float:0.5)
            r1 = r37
            r2 = r3
            r3 = r4
            r4 = r5
            r5 = r6
            r6 = r9
            r26 = r8
            r8 = r23
            r23 = r15
            r15 = 8
            r9 = r25
            r1.b(r2, r3, r4, r5, r6, r7, r8, r9)
            goto L_0x0639
        L_0x0633:
            r26 = r8
            r23 = r15
            r15 = 8
        L_0x0639:
            r1 = r21
            goto L_0x0641
        L_0x063c:
            r26 = r8
            r23 = r15
            r15 = r9
        L_0x0641:
            int r2 = r11.f5570g0
            if (r2 == r15) goto L_0x0647
            r8 = r11
            goto L_0x0649
        L_0x0647:
            r8 = r26
        L_0x0649:
            r11 = r1
            r9 = r15
            r15 = r23
            goto L_0x0598
        L_0x064f:
            r23 = r15
            u.c[] r1 = r13.f5549Q
            r1 = r1[r16]
            u.c[] r0 = r0.f5549Q
            r0 = r0[r16]
            u.c r0 = r0.f5531f
            u.c[] r2 = r14.f5549Q
            int r3 = r16 + 1
            r11 = r2[r3]
            u.c[] r2 = r12.f5549Q
            r2 = r2[r3]
            u.c r15 = r2.f5531f
            r9 = 5
            if (r0 == 0) goto L_0x0677
            if (r13 == r14) goto L_0x0679
            s.g r2 = r1.f5533i
            s.g r0 = r0.f5533i
            int r1 = r1.e()
            r10.e(r2, r0, r1, r9)
        L_0x0677:
            r0 = r9
            goto L_0x0693
        L_0x0679:
            if (r15 == 0) goto L_0x0677
            s.g r2 = r1.f5533i
            s.g r3 = r0.f5533i
            int r4 = r1.e()
            s.g r6 = r11.f5533i
            s.g r7 = r15.f5533i
            int r8 = r11.e()
            r5 = 1056964608(0x3f000000, float:0.5)
            r1 = r37
            r0 = r9
            r1.b(r2, r3, r4, r5, r6, r7, r8, r9)
        L_0x0693:
            if (r15 == 0) goto L_0x06a3
            if (r13 == r14) goto L_0x06a3
            s.g r1 = r11.f5533i
            s.g r2 = r15.f5533i
            int r3 = r11.e()
            int r3 = -r3
            r10.e(r1, r2, r3, r0)
        L_0x06a3:
            if (r20 != 0) goto L_0x06a7
            if (r18 == 0) goto L_0x06fd
        L_0x06a7:
            if (r13 == 0) goto L_0x06fd
            if (r13 == r14) goto L_0x06fd
            u.c[] r0 = r13.f5549Q
            r1 = r0[r16]
            if (r14 != 0) goto L_0x06b3
            r9 = r13
            goto L_0x06b4
        L_0x06b3:
            r9 = r14
        L_0x06b4:
            int r2 = r16 + 1
            u.c[] r3 = r9.f5549Q
            r4 = r3[r2]
            u.c r5 = r1.f5531f
            if (r5 == 0) goto L_0x06c1
            s.g r5 = r5.f5533i
            goto L_0x06c3
        L_0x06c1:
            r5 = r17
        L_0x06c3:
            u.c r6 = r4.f5531f
            if (r6 == 0) goto L_0x06ca
            s.g r6 = r6.f5533i
            goto L_0x06cc
        L_0x06ca:
            r6 = r17
        L_0x06cc:
            if (r12 == r9) goto L_0x06dc
            u.c[] r6 = r12.f5549Q
            r6 = r6[r2]
            u.c r6 = r6.f5531f
            if (r6 == 0) goto L_0x06da
            s.g r6 = r6.f5533i
            r17 = r6
        L_0x06da:
            r6 = r17
        L_0x06dc:
            if (r13 != r9) goto L_0x06e0
            r4 = r0[r2]
        L_0x06e0:
            if (r5 == 0) goto L_0x06fd
            if (r6 == 0) goto L_0x06fd
            int r0 = r1.e()
            r2 = r3[r2]
            int r8 = r2.e()
            s.g r2 = r1.f5533i
            s.g r7 = r4.f5533i
            r9 = 5
            r11 = 1056964608(0x3f000000, float:0.5)
            r1 = r37
            r3 = r5
            r4 = r0
            r5 = r11
            r1.b(r2, r3, r4, r5, r6, r7, r8, r9)
        L_0x06fd:
            int r9 = r23 + 1
            r12 = 2
            r0 = r36
            r11 = r38
            r14 = r30
            r15 = r31
            goto L_0x001b
        L_0x070a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: u.j.a(u.e, s.c, java.util.ArrayList, int):void");
    }

    public static void b(e eVar, c cVar, d dVar) {
        dVar.f5584o = -1;
        dVar.f5586p = -1;
        int i2 = eVar.f5587p0[0];
        int[] iArr = dVar.f5587p0;
        if (i2 != 2 && iArr[0] == 4) {
            C0417c cVar2 = dVar.f5541I;
            int i3 = cVar2.g;
            int q2 = eVar.q();
            C0417c cVar3 = dVar.f5543K;
            int i4 = q2 - cVar3.g;
            cVar2.f5533i = cVar.k(cVar2);
            cVar3.f5533i = cVar.k(cVar3);
            cVar.d(cVar2.f5533i, i3);
            cVar.d(cVar3.f5533i, i4);
            dVar.f5584o = 2;
            dVar.f5556Y = i3;
            int i5 = i4 - i3;
            dVar.f5552U = i5;
            int i6 = dVar.f5561b0;
            if (i5 < i6) {
                dVar.f5552U = i6;
            }
        }
        if (eVar.f5587p0[1] != 2 && iArr[1] == 4) {
            C0417c cVar4 = dVar.f5542J;
            int i7 = cVar4.g;
            int k2 = eVar.k();
            C0417c cVar5 = dVar.f5544L;
            int i8 = k2 - cVar5.g;
            cVar4.f5533i = cVar.k(cVar4);
            cVar5.f5533i = cVar.k(cVar5);
            cVar.d(cVar4.f5533i, i7);
            cVar.d(cVar5.f5533i, i8);
            if (dVar.f5559a0 > 0 || dVar.f5570g0 == 8) {
                C0417c cVar6 = dVar.f5545M;
                g k3 = cVar.k(cVar6);
                cVar6.f5533i = k3;
                cVar.d(k3, dVar.f5559a0 + i7);
            }
            dVar.f5586p = 2;
            dVar.f5557Z = i7;
            int i9 = i8 - i7;
            dVar.f5553V = i9;
            int i10 = dVar.f5563c0;
            if (i9 < i10) {
                dVar.f5553V = i10;
            }
        }
    }

    public static final boolean c(int i2, int i3) {
        if ((i2 & i3) == i3) {
            return true;
        }
        return false;
    }
}
