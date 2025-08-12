package I0;

public final class v extends x {

    /* renamed from: c  reason: collision with root package name */
    public final int f1621c;

    /* renamed from: d  reason: collision with root package name */
    public final int f1622d = 0;

    /* renamed from: e  reason: collision with root package name */
    public final int f1623e;

    /* renamed from: f  reason: collision with root package name */
    public final int f1624f = 0;
    public final double g = 0.0d;

    /* renamed from: h  reason: collision with root package name */
    public final double f1625h = 0.0d;

    /* renamed from: i  reason: collision with root package name */
    public final double f1626i = 0.0d;

    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:73:0x015f */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public v(I0.r r36, int r37, int r38, double r39) {
        /*
            r35 = this;
            r1 = r35
            r9 = r37
            r0 = r38
            r10 = 10000(0x2710, float:1.4013E-41)
            r11 = 2
            r12 = 0
            r13 = 1
            r35.<init>()
            r1.f1622d = r12
            r1.f1624f = r12
            r2 = 0
            r1.g = r2
            r1.f1625h = r2
            r1.f1626i = r2
            r1.f1623e = r0
            r4 = r0 & 8
            r5 = -2068000(0xffffffffffe071e0, float:NaN)
            r5 = r5 & r0
            if (r5 != 0) goto L_0x0297
            r5 = 917504(0xe0000, float:1.285697E-39)
            r5 = r5 & r0
            r6 = 131072(0x20000, float:1.83671E-40)
            r7 = 524288(0x80000, float:7.34684E-40)
            r8 = 262144(0x40000, float:3.67342E-40)
            if (r5 == r6) goto L_0x0042
            if (r5 == r8) goto L_0x0042
            if (r5 != r7) goto L_0x0034
            goto L_0x0042
        L_0x0034:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Invalid flag combination '"
            java.lang.String r4 = "': specify exactly one of SEFLG_TRANSIT_LONGITUDE (131072), SEFLG_TRANSIT_LATITUDE (262144), SEFLG_TRANSIT_DISTANCE (524288)."
            java.lang.String r0 = A.a.p(r3, r0, r4)
            r2.<init>(r0)
            throw r2
        L_0x0042:
            java.lang.String r14 = " ("
            if (r4 == 0) goto L_0x007a
            r4 = 12
            if (r9 == r4) goto L_0x0057
            r4 = 13
            if (r9 == r4) goto L_0x0057
            r4 = 10
            if (r9 == r4) goto L_0x0057
            r4 = 11
            if (r9 == r4) goto L_0x0057
            goto L_0x007a
        L_0x0057:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Unsupported planet number "
            r2.<init>(r3)
            r2.append(r9)
            r2.append(r14)
            java.lang.String r3 = r36.s(r37)
            r2.append(r3)
            java.lang.String r3 = ") for heliocentric calculations"
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r0.<init>(r2)
            throw r0
        L_0x007a:
            r1.f1621c = r9
            r15 = r36
            r1.f1644a = r15
            r4 = r0 & r8
            if (r4 == 0) goto L_0x0087
            r1.f1622d = r13
            goto L_0x008d
        L_0x0087:
            r4 = r0 & r7
            if (r4 == 0) goto L_0x008d
            r1.f1622d = r11
        L_0x008d:
            r4 = 1048576(0x100000, float:1.469368E-39)
            r4 = r4 & r0
            r8 = 3
            if (r4 == 0) goto L_0x009a
            int r4 = r1.f1622d
            int r4 = r4 + r8
            r1.f1622d = r4
            r0 = r0 | 256(0x100, float:3.59E-43)
        L_0x009a:
            r7 = r0
            r0 = -1966081(0xffffffffffe1ffff, float:NaN)
            r0 = r0 & r7
            r1.f1624f = r0
            int r0 = r1.f1622d
            if (r0 != 0) goto L_0x00a7
            r4 = r13
            goto L_0x00a8
        L_0x00a7:
            r4 = r12
        L_0x00a8:
            r1.f1645b = r4
            if (r4 == 0) goto L_0x00bd
            r4 = r39
        L_0x00ae:
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            r16 = 4645040803167600640(0x4076800000000000, double:360.0)
            if (r0 >= 0) goto L_0x00ba
            double r4 = r4 + r16
            goto L_0x00ae
        L_0x00ba:
            double r2 = r4 % r16
            goto L_0x00dc
        L_0x00bd:
            r2 = r39
            if (r0 != r13) goto L_0x00dc
        L_0x00c1:
            r4 = -4587338432941916160(0xc056800000000000, double:-90.0)
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r4 = 4640537203540230144(0x4066800000000000, double:180.0)
            if (r0 >= 0) goto L_0x00d1
            double r2 = r2 + r4
            goto L_0x00c1
        L_0x00d1:
            r16 = 4636033603912859648(0x4056800000000000, double:90.0)
            int r0 = (r2 > r16 ? 1 : (r2 == r16 ? 0 : -1))
            if (r0 <= 0) goto L_0x00dc
            double r2 = r2 - r4
            goto L_0x00d1
        L_0x00dc:
            r1.f1626i = r2
            double r2 = r1.l(r12)
            r1.f1625h = r2
            double r4 = r1.l(r13)
            r1.g = r4
            boolean r0 = java.lang.Double.isInfinite(r2)
            if (r0 != 0) goto L_0x00fb
            boolean r0 = java.lang.Double.isInfinite(r4)
            if (r0 == 0) goto L_0x00f7
            goto L_0x00fb
        L_0x00f7:
            r34 = r7
            goto L_0x0224
        L_0x00fb:
            int r6 = r1.f1622d
            if (r6 >= r8) goto L_0x00f7
            java.lang.StringBuffer r5 = new java.lang.StringBuffer
            r5.<init>()
            double[] r2 = new double[r11]
            r3 = 4693615925507653632(0x412312d100000000, double:625000.5)
            r2[r12] = r3
            r3 = 4703306021341233152(0x41457fe840000000, double:2818000.5)
            r2[r13] = r3
            if (r9 <= r10) goto L_0x0165
            java.lang.String r3 = I0.s.v(r37)
            I0.r r0 = r1.f1644a     // Catch:{ t -> 0x0127 }
            I0.q r4 = r0.f1450a     // Catch:{ t -> 0x0127 }
            java.lang.String r4 = r4.f1434a     // Catch:{ t -> 0x0127 }
            I0.d r0 = r0.A(r8, r3, r4, r5)     // Catch:{ t -> 0x0127 }
            r4 = r0
            r0 = 0
            goto L_0x0129
        L_0x0127:
            r0 = move-exception
            r4 = 0
        L_0x0129:
            if (r4 != 0) goto L_0x015a
            java.lang.String r10 = "s."
            int r10 = r3.indexOf(r10)
            if (r10 > 0) goto L_0x014e
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r11 = "."
            int r11 = r3.indexOf(r11)
            java.lang.String r3 = r3.substring(r12, r11)
            r10.append(r3)
            java.lang.String r3 = "s.se1"
            r10.append(r3)
            java.lang.String r3 = r10.toString()
        L_0x014e:
            I0.r r10 = r1.f1644a     // Catch:{ t -> 0x0159 }
            I0.q r11 = r10.f1450a     // Catch:{ t -> 0x0159 }
            java.lang.String r11 = r11.f1434a     // Catch:{ t -> 0x0159 }
            I0.d r4 = r10.A(r8, r3, r11, r5)     // Catch:{ t -> 0x0159 }
            goto L_0x015a
        L_0x0159:
            r0 = move-exception
        L_0x015a:
            if (r4 == 0) goto L_0x0167
            r4.c()     // Catch:{ Exception -> 0x015f }
        L_0x015f:
            I0.r r0 = r1.f1644a     // Catch:{ t -> 0x0165 }
            double[] r2 = r0.h(r3)     // Catch:{ t -> 0x0165 }
        L_0x0165:
            r0 = r2
            goto L_0x0168
        L_0x0167:
            throw r0
        L_0x0168:
            java.util.Random r10 = new java.util.Random
            r10.<init>()
            r2 = 6
            double[] r11 = new double[r2]
            r18 = 9218868437227405311(0x7fefffffffffffff, double:1.7976931348623157E308)
            r20 = -4503599627370497(0xffefffffffffffff, double:-1.7976931348623157E308)
            r3 = r12
            r22 = r18
            r24 = r20
        L_0x017f:
            r2 = 200(0xc8, float:2.8E-43)
            if (r3 >= r2) goto L_0x01ce
            double r30 = r10.nextDouble()
            r26 = r0[r13]
            r32 = r0[r12]
            r28 = r32
            double r26 = A.a.e(r26, r28, r30, r32)
            I0.r r2 = r1.f1644a
            int r4 = r1.f1624f
            r4 = r4 | 256(0x100, float:3.59E-43)
            r28 = r3
            r29 = r4
            r3 = r26
            r26 = r5
            r5 = r37
            r27 = r6
            r6 = r29
            r34 = r7
            r7 = r11
            r29 = r8
            r8 = r26
            int r2 = r2.p(r3, r5, r6, r7, r8)
            if (r2 >= 0) goto L_0x01b3
            goto L_0x01c3
        L_0x01b3:
            int r6 = r27 + 3
            r2 = r11[r6]
            int r4 = (r22 > r2 ? 1 : (r22 == r2 ? 0 : -1))
            if (r4 <= 0) goto L_0x01bd
            r22 = r2
        L_0x01bd:
            int r4 = (r24 > r2 ? 1 : (r24 == r2 ? 0 : -1))
            if (r4 >= 0) goto L_0x01c3
            r24 = r2
        L_0x01c3:
            int r3 = r28 + 1
            r5 = r26
            r6 = r27
            r8 = r29
            r7 = r34
            goto L_0x017f
        L_0x01ce:
            r34 = r7
            int r0 = (r22 > r24 ? 1 : (r22 == r24 ? 0 : -1))
            if (r0 == 0) goto L_0x0213
            int r0 = (r22 > r18 ? 1 : (r22 == r18 ? 0 : -1))
            if (r0 == 0) goto L_0x0213
            int r0 = (r24 > r20 ? 1 : (r24 == r20 ? 0 : -1))
            if (r0 != 0) goto L_0x01dd
            goto L_0x0213
        L_0x01dd:
            double r2 = java.lang.Math.signum(r22)
            int r0 = (int) r2
            r2 = 4608983858650965606(0x3ff6666666666666, double:1.4)
            r4 = -1
            if (r0 == r4) goto L_0x01f8
            if (r0 == 0) goto L_0x01f2
            if (r0 == r13) goto L_0x01ef
            goto L_0x01fa
        L_0x01ef:
            double r22 = r22 / r2
            goto L_0x01fa
        L_0x01f2:
            r22 = -4631501856787818086(0xbfb999999999999a, double:-0.1)
            goto L_0x01fa
        L_0x01f8:
            double r22 = r22 * r2
        L_0x01fa:
            double r5 = java.lang.Math.signum(r24)
            int r0 = (int) r5
            if (r0 == r4) goto L_0x0210
            if (r0 == 0) goto L_0x020a
            if (r0 == r13) goto L_0x0207
        L_0x0205:
            r2 = 2
            goto L_0x0216
        L_0x0207:
            double r24 = r24 * r2
            goto L_0x0205
        L_0x020a:
            r24 = 4591870180066957722(0x3fb999999999999a, double:0.1)
            goto L_0x0205
        L_0x0210:
            double r24 = r24 / r2
            goto L_0x0205
        L_0x0213:
            r22 = 9218868437227405312(0x7ff0000000000000, double:Infinity)
            goto L_0x0205
        L_0x0216:
            double[] r0 = new double[r2]
            r0[r12] = r22
            r0[r13] = r24
            r2 = r0[r12]
            r1.g = r2
            r2 = r0[r13]
            r1.f1625h = r2
        L_0x0224:
            double r2 = r1.f1625h
            boolean r0 = java.lang.Double.isInfinite(r2)
            if (r0 != 0) goto L_0x0234
            double r2 = r1.g
            boolean r0 = java.lang.Double.isInfinite(r2)
            if (r0 == 0) goto L_0x0237
        L_0x0234:
            r2 = 10000(0x2710, float:1.4013E-41)
            goto L_0x0238
        L_0x0237:
            return
        L_0x0238:
            if (r9 <= r2) goto L_0x023d
            int r0 = r9 + -10000
            goto L_0x023e
        L_0x023d:
            r0 = r9
        L_0x023e:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            r4 = 32768(0x8000, float:4.5918E-41)
            r5 = r34
            r4 = r4 & r5
            if (r4 == 0) goto L_0x0250
            java.lang.String r4 = "Topo"
            goto L_0x0259
        L_0x0250:
            r4 = r5 & 8
            if (r4 == 0) goto L_0x0257
            java.lang.String r4 = "Helio"
            goto L_0x0259
        L_0x0257:
            java.lang.String r4 = "Geo"
        L_0x0259:
            r3.append(r4)
            java.lang.String r4 = "centric transit calculations of planet number "
            r3.append(r4)
            r3.append(r0)
            r3.append(r14)
            java.lang.String r0 = r36.s(r37)
            r3.append(r0)
            java.lang.String r0 = ") not possible: (extreme) "
            r3.append(r0)
            r0 = r5 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L_0x027a
            java.lang.String r0 = "accelerations"
            goto L_0x027c
        L_0x027a:
            java.lang.String r0 = "speeds"
        L_0x027c:
            r3.append(r0)
            java.lang.String r0 = " of the planet "
            r3.append(r0)
            r0 = r5 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L_0x028b
            java.lang.String r0 = "in equatorial system "
            goto L_0x028d
        L_0x028b:
            java.lang.String r0 = ""
        L_0x028d:
            java.lang.String r4 = "not available."
            java.lang.String r0 = com.google.common.math.a.j(r3, r0, r4)
            r2.<init>(r0)
            throw r2
        L_0x0297:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Invalid flag(s): "
            java.lang.String r2 = A.a.n(r5, r2)
            r0.<init>(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: I0.v.<init>(I0.r, int, int, double):void");
    }

    public final double a(double d2) {
        StringBuffer stringBuffer = new StringBuffer();
        double[] dArr = new double[6];
        int p2 = this.f1644a.p(d2, this.f1621c, this.f1624f, dArr, stringBuffer);
        if (p2 >= 0) {
            return dArr[this.f1622d];
        }
        stringBuffer.toString().matches("jd 2488117.1708818264 > Swiss Eph. upper limit 2487932.5;");
        throw new RuntimeException("Calculation failed with return code " + p2 + ":\n" + stringBuffer.toString());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0027, code lost:
        if (r14 <= 2099.0d) goto L_0x0042;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final double d(double r14) {
        /*
            r13 = this;
            r0 = 5
            int r1 = r13.f1621c
            int r2 = r13.f1622d
            r3 = 2
            if (r2 <= r3) goto L_0x000e
            r14 = 4566758108544739836(0x3f60624dd2f1a9fc, double:0.002)
            goto L_0x004a
        L_0x000e:
            r4 = 4590429028186199163(0x3fb47ae147ae147b, double:0.08)
            r6 = 4656834164887126016(0x40a0660000000000, double:2099.0)
            r8 = 4656422947538337792(0x409ef00000000000, double:1980.0)
            if (r1 < 0) goto L_0x002b
            if (r1 > r0) goto L_0x002b
            int r8 = (r14 > r8 ? 1 : (r14 == r8 ? 0 : -1))
            if (r8 < 0) goto L_0x0029
            int r14 = (r14 > r6 ? 1 : (r14 == r6 ? 0 : -1))
            if (r14 <= 0) goto L_0x0042
        L_0x0029:
            r14 = r4
            goto L_0x004a
        L_0x002b:
            r10 = 4656071103817449472(0x409db00000000000, double:1900.0)
            int r12 = (r14 > r10 ? 1 : (r14 == r10 ? 0 : -1))
            if (r12 < 0) goto L_0x0039
            int r8 = (r14 > r8 ? 1 : (r14 == r8 ? 0 : -1))
            if (r8 >= 0) goto L_0x0039
            goto L_0x0029
        L_0x0039:
            int r4 = (r14 > r10 ? 1 : (r14 == r10 ? 0 : -1))
            if (r4 < 0) goto L_0x0048
            int r14 = (r14 > r6 ? 1 : (r14 == r6 ? 0 : -1))
            if (r14 <= 0) goto L_0x0042
            goto L_0x0048
        L_0x0042:
            r14 = 4572414629676717179(0x3f747ae147ae147b, double:0.005)
            goto L_0x004a
        L_0x0048:
            r14 = 4607182418800017408(0x3ff0000000000000, double:1.0)
        L_0x004a:
            r4 = 4660134898793709568(0x40ac200000000000, double:3600.0)
            double r14 = r14 / r4
            r4 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            double r14 = r14 * r4
            if (r2 == r3) goto L_0x0058
            if (r2 == r0) goto L_0x0058
            goto L_0x006b
        L_0x0058:
            I0.r r0 = r13.f1644a
            H0.K r0 = r0.g
            double[] r0 = r0.f491a
            int r2 = r0.length
            if (r1 < r2) goto L_0x0068
            r0 = 4587366580439587226(0x3fa999999999999a, double:0.05)
            double r14 = r14 * r0
            goto L_0x006b
        L_0x0068:
            r1 = r0[r1]
            double r14 = r14 * r1
        L_0x006b:
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: I0.v.d(double):double");
    }

    public final double e() {
        return this.f1625h;
    }

    public final double f() {
        return this.g;
    }

    public final double h() {
        return this.f1626i;
    }

    public final double i() {
        return 1.0d;
    }

    public final double j(double d2) {
        double max = Math.max(Math.abs(this.g), Math.abs(this.f1625h));
        if (max != 0.0d) {
            return d2 / max;
        }
        return 1.0E-9d;
    }

    public final double l(boolean z2) {
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        int i2 = this.f1623e;
        boolean z10 = false;
        if ((131072 & i2) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if ((262144 & i2) != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        if ((524288 & i2) != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        if ((1048576 & i2) != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        if ((32768 & i2) != 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        if ((i2 & 8) != 0) {
            z8 = true;
        } else {
            z8 = false;
        }
        int i3 = i2 & 2048;
        if (i3 == 0 || z4 || z5) {
            z9 = false;
        } else {
            z9 = true;
        }
        if (i3 != 0 && z4) {
            z10 = true;
        }
        int i4 = this.f1621c;
        if (z7) {
            try {
                q qVar = this.f1644a.f1450a;
                if (qVar.f1435b) {
                    double d2 = qVar.f1445m.f505c;
                    if (d2 <= 50000.0d) {
                        if (d2 >= -1.2E7d) {
                            if (z6) {
                                if (z9) {
                                    if (z2) {
                                        return o.f1390i0[i4];
                                    }
                                    return o.f1388h0[i4];
                                } else if (z10) {
                                    if (z2) {
                                        return o.f1413u0[i4];
                                    }
                                    return o.f1411t0[i4];
                                } else if (z4) {
                                    if (z2) {
                                        return o.f1359K[i4];
                                    }
                                    return o.f1358J[i4];
                                } else if (z5) {
                                    if (z2) {
                                        return o.f1370W[i4];
                                    }
                                    return o.f1369V[i4];
                                } else if (z3) {
                                    if (z2) {
                                        return o.f1419y[i4];
                                    }
                                    return o.f1418x[i4];
                                }
                            } else if (z9) {
                                if (z2) {
                                    return o.f1379c0[i4];
                                }
                                return o.f1377b0[i4];
                            } else if (z10) {
                                if (z2) {
                                    return o.f1401o0[i4];
                                }
                                return o.f1399n0[i4];
                            } else if (z4) {
                                if (z2) {
                                    return o.f1354E[i4];
                                }
                                return o.f1353D[i4];
                            } else if (z5) {
                                if (z2) {
                                    return o.f1365Q[i4];
                                }
                                return o.f1364P[i4];
                            } else if (z3) {
                                if (z2) {
                                    return o.f1408s[i4];
                                }
                                return o.f1406r[i4];
                            }
                        }
                    }
                    return Double.POSITIVE_INFINITY;
                }
                throw new IllegalArgumentException("Geographic position is not set for requested topocentric calculations.");
            } catch (Exception unused) {
            }
        }
        if (z8) {
            if (z6) {
                if (z9) {
                    if (z2) {
                        return o.f1394k0[i4];
                    }
                    return o.f1392j0[i4];
                } else if (z10) {
                    if (z2) {
                        return o.f1417w0[i4];
                    }
                    return o.f1415v0[i4];
                } else if (z4) {
                    if (z2) {
                        return o.f1361M[i4];
                    }
                    return o.f1360L[i4];
                } else if (z5) {
                    if (z2) {
                        return o.f1372Y[i4];
                    }
                    return o.f1371X[i4];
                } else if (z3) {
                    if (z2) {
                        return o.f1350A[i4];
                    }
                    return o.f1420z[i4];
                }
            } else if (z9) {
                if (z2) {
                    return o.f1383e0[i4];
                }
                return o.f1381d0[i4];
            } else if (z10) {
                if (z2) {
                    return o.f1405q0[i4];
                }
                return o.f1403p0[i4];
            } else if (z4) {
                if (z2) {
                    return o.f1355G[i4];
                }
                return o.F[i4];
            } else if (z5) {
                if (z2) {
                    return o.S[i4];
                }
                return o.f1366R[i4];
            } else if (z3) {
                if (z2) {
                    return o.f1412u[i4];
                }
                return o.f1410t[i4];
            }
        }
        if (z6) {
            if (z9) {
                if (z2) {
                    return o.f1386g0[i4];
                }
                return o.f1385f0[i4];
            } else if (z10) {
                if (z2) {
                    return o.f1409s0[i4];
                }
                return o.f1407r0[i4];
            } else if (z4) {
                if (z2) {
                    return o.f1357I[i4];
                }
                return o.f1356H[i4];
            } else if (z5) {
                if (z2) {
                    return o.f1368U[i4];
                }
                return o.f1367T[i4];
            } else if (z3) {
                if (z2) {
                    return o.f1416w[i4];
                }
                return o.f1414v[i4];
            }
        } else if (z9) {
            if (z2) {
                return o.f1375a0[i4];
            }
            return o.f1373Z[i4];
        } else if (z10) {
            if (z2) {
                return o.f1398m0[i4];
            }
            return o.f1396l0[i4];
        } else if (z4) {
            if (z2) {
                return o.f1352C[i4];
            }
            return o.f1351B[i4];
        } else if (z5) {
            if (z2) {
                return o.f1363O[i4];
            }
            return o.f1362N[i4];
        } else if (z3) {
            if (z2) {
                return o.f1404q[i4];
            }
            return o.f1402p[i4];
        }
        return Double.POSITIVE_INFINITY;
    }

    public final String toString() {
        return "[Planet:" + this.f1621c + "];Offset:" + this.f1626i;
    }
}
