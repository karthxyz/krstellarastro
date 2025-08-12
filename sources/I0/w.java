package I0;

import A.a;
import com.google.api.client.googleapis.media.MediaHttpUploader;
import java.io.PrintStream;

public final class w extends x {

    /* renamed from: c  reason: collision with root package name */
    public final int f1627c;

    /* renamed from: d  reason: collision with root package name */
    public final int f1628d;

    /* renamed from: e  reason: collision with root package name */
    public final int f1629e = 0;

    /* renamed from: f  reason: collision with root package name */
    public final int f1630f = 0;
    public final int g = 0;

    /* renamed from: h  reason: collision with root package name */
    public final boolean f1631h = false;

    /* renamed from: i  reason: collision with root package name */
    public final boolean f1632i = false;

    /* renamed from: j  reason: collision with root package name */
    public final boolean f1633j = false;

    /* renamed from: k  reason: collision with root package name */
    public boolean f1634k = false;

    /* renamed from: l  reason: collision with root package name */
    public final boolean f1635l = false;

    /* renamed from: m  reason: collision with root package name */
    public final double f1636m;
    public final double n;

    /* renamed from: o  reason: collision with root package name */
    public final double f1637o;

    /* renamed from: p  reason: collision with root package name */
    public final double f1638p;

    /* renamed from: q  reason: collision with root package name */
    public final double f1639q;

    /* renamed from: r  reason: collision with root package name */
    public final double f1640r;

    /* renamed from: s  reason: collision with root package name */
    public final double f1641s = 0.0d;

    /* renamed from: t  reason: collision with root package name */
    public double f1642t = 0.0d;

    /* renamed from: u  reason: collision with root package name */
    public double f1643u = -1000.0d;

    public w(r rVar, int i2, int i3, int i4, double d2) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        double d3;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        double max;
        double d4;
        int i5;
        int i6;
        r rVar2 = rVar;
        int i7 = i2;
        int i8 = i3;
        int i9 = i4;
        double d5 = d2;
        this.f1644a = rVar2;
        if (rVar2 == null) {
            this.f1644a = new r((String) null);
        }
        this.f1630f = i9;
        int i10 = i9 & 8;
        int i11 = -16748064 & i9;
        if (i11 == 0) {
            int i12 = 917504 & i9;
            if (i12 != 131072 && i12 != 262144 && i12 != 524288) {
                throw new IllegalArgumentException(a.p("Invalid flag combination '", i9, "': specify exactly one of SEFLG_TRANSIT_LONGITUDE (131072), SEFLG_TRANSIT_LATITUDE (262144), SEFLG_TRANSIT_DISTANCE (524288)."));
            } else if (i10 != 0 && (i7 == 12 || i7 == 13 || i7 == 10 || i7 == 11)) {
                throw new IllegalArgumentException("Unsupported planet number " + i7 + " (" + rVar.s(i2) + ") for heliocentric calculations");
            } else if (i10 != 0 && (i8 == 12 || i8 == 13 || i8 == 10 || i8 == 11)) {
                throw new IllegalArgumentException("Unsupported planet number " + i8 + " (" + rVar2.s(i8) + ") for heliocentric calculations");
            } else if (i7 != i8) {
                this.f1627c = i7;
                this.f1628d = i8;
                if ((4194304 & i9) != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.f1631h = z2;
                if ((8388608 & i9) != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                this.f1632i = z3;
                if (!z2 || !z3) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                this.f1633j = z4;
                if ((2097152 & i9) != 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                this.f1635l = z5;
                if ((i9 & MediaHttpUploader.MINIMUM_CHUNK_SIZE) != 0) {
                    this.f1629e = 1;
                } else if ((524288 & i9) != 0) {
                    this.f1629e = 2;
                }
                if ((1048576 & i9) != 0) {
                    this.f1629e += 3;
                    i9 |= 256;
                }
                this.g = -16646145 & i9;
                int i13 = this.f1629e;
                if (i13 == 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                this.f1645b = z6;
                if (z2 || z3) {
                    d3 = 0.0d;
                    if (d5 % 30.0d == 0.0d) {
                        this.f1645b = false;
                    } else {
                        throw new IllegalArgumentException("Wrong offset (" + d5 + "). Calculation of partile aspect may have offsets of multiples of 30 degrees only.");
                    }
                } else {
                    d3 = 0.0d;
                }
                if (this.f1645b) {
                    while (d5 < d3) {
                        d5 += 360.0d;
                    }
                    d5 %= 360.0d;
                } else if (i13 == 1) {
                    while (d5 < -90.0d) {
                        d5 += 180.0d;
                    }
                    while (d5 > 90.0d) {
                        d5 -= 180.0d;
                    }
                }
                this.f1641s = d5;
                double l2 = l(i7, false);
                this.n = l2;
                double l3 = l(i7, true);
                this.f1636m = l3;
                double l4 = l(i8, false);
                this.f1638p = l4;
                double l5 = l(i8, true);
                this.f1637o = l5;
                if ((Double.isInfinite(l2) || Double.isInfinite(l3)) && (i6 = this.f1629e) < 3) {
                    double[] m2 = m(i7, i6);
                    this.f1636m = m2[0];
                    this.n = m2[1];
                }
                String str9 = "";
                if (!Double.isInfinite(this.n)) {
                    String str10 = "not available.";
                    if (Double.isInfinite(this.f1636m)) {
                        str = str10;
                    } else {
                        if ((Double.isInfinite(l4) || Double.isInfinite(l5)) && (i5 = this.f1629e) < 3) {
                            double[] m3 = m(i8, i5);
                            this.f1637o = m3[0];
                            this.f1638p = m3[1];
                        }
                        if (Double.isInfinite(this.f1638p) || Double.isInfinite(this.f1637o)) {
                            StringBuilder sb = new StringBuilder();
                            if ((i9 & 32768) != 0) {
                                str5 = "Topo";
                            } else if ((i9 & 8) != 0) {
                                str5 = "Helio";
                            } else {
                                str5 = "Geo";
                            }
                            sb.append(str5);
                            sb.append("centric transit calculations with planet number ");
                            sb.append(i8);
                            sb.append(" (");
                            sb.append(rVar2.s(i8));
                            sb.append(") not possible: extreme ");
                            if ((i9 & 256) != 0) {
                                str6 = "accelerations";
                            } else {
                                str6 = "speeds";
                            }
                            sb.append(str6);
                            sb.append(" of the planet ");
                            if ((i9 & 2048) != 0) {
                                str8 = str10;
                                str7 = "in equatorial system ";
                            } else {
                                str7 = str9;
                                str8 = str10;
                            }
                            throw new IllegalArgumentException(com.google.common.math.a.j(sb, str7, str8));
                        }
                        if (this.f1635l) {
                            this.f1639q = this.f1636m + this.f1637o;
                            max = this.n + this.f1638p;
                        } else if (this.f1645b) {
                            double d6 = this.n;
                            double d7 = this.f1638p;
                            int i14 = (d6 > d7 ? 1 : (d6 == d7 ? 0 : -1));
                            if (i14 > 0) {
                                d4 = this.f1636m - d7;
                            } else {
                                d4 = this.f1637o - d6;
                            }
                            this.f1639q = d4;
                            if (i14 > 0) {
                                max = d6 - this.f1637o;
                            } else {
                                max = d7 - this.f1636m;
                            }
                        } else {
                            this.f1639q = Math.min(this.f1636m - this.f1638p, this.f1637o - this.n);
                            max = Math.max(this.n - this.f1637o, this.f1638p - this.f1636m);
                        }
                        this.f1640r = max;
                        return;
                    }
                } else {
                    str = "not available.";
                }
                StringBuilder sb2 = new StringBuilder();
                if ((i9 & 32768) != 0) {
                    str2 = "Topo";
                } else if ((i9 & 8) != 0) {
                    str2 = "Helio";
                } else {
                    str2 = "Geo";
                }
                sb2.append(str2);
                sb2.append("centric transit calculations with planet number ");
                sb2.append(i7);
                sb2.append(" (");
                sb2.append(rVar.s(i2));
                sb2.append(") not possible: extreme ");
                if ((i9 & 256) != 0) {
                    str3 = "accelerations";
                } else {
                    str3 = "speeds";
                }
                sb2.append(str3);
                sb2.append(" of the planet ");
                if ((i9 & 2048) != 0) {
                    str4 = "in equatorial system ";
                } else {
                    str4 = str9;
                }
                throw new IllegalArgumentException(com.google.common.math.a.j(sb2, str4, str));
            } else {
                throw new IllegalArgumentException("Transiting and referred planet have to be different!");
            }
        } else {
            throw new IllegalArgumentException(a.n(i11, "Invalid flag(s): "));
        }
    }

    public final double a(double d2) {
        double d3;
        double d4;
        double d5;
        double d6;
        StringBuffer stringBuffer = new StringBuffer();
        double[] dArr = new double[6];
        double[] dArr2 = new double[6];
        int p2 = this.f1644a.p(d2, this.f1627c, this.g, dArr, stringBuffer);
        if (p2 >= 0) {
            int p3 = this.f1644a.p(d2, this.f1628d, this.g, dArr2, stringBuffer);
            if (p3 >= 0) {
                boolean z2 = this.f1632i;
                boolean z3 = this.f1631h;
                int i2 = this.f1629e;
                if (z3 || z2) {
                    double d7 = dArr[0];
                    this.f1642t = d7;
                    double d8 = dArr2[0];
                    this.f1643u = d8;
                    double d9 = this.f1641s;
                    double d10 = ((((double) ((int) d7)) + d9) + 360.0d) % 360.0d;
                    double d11 = ((((double) ((int) d7)) - d9) + 360.0d) % 360.0d;
                    double[] dArr3 = dArr;
                    double[] dArr4 = dArr2;
                    double d12 = ((((double) ((int) d8)) + d9) + 360.0d) % 360.0d;
                    boolean z4 = z2;
                    boolean z5 = z3;
                    double d13 = ((((double) ((int) d8)) - d9) + 360.0d) % 360.0d;
                    if (d8 > d10) {
                        d3 = Math.abs(((d8 - d10) - 1.0d) + 1.0E-9d);
                    } else {
                        d3 = d10 - d8;
                    }
                    double d14 = this.f1643u;
                    if (d14 > d11) {
                        d4 = Math.abs(((d14 - d11) - 1.0d) + 1.0E-9d);
                    } else {
                        d4 = d11 - d14;
                    }
                    double d15 = this.f1642t;
                    if (d15 > d12) {
                        d5 = Math.abs(((d15 - d12) - 1.0d) + 1.0E-9d);
                    } else {
                        d5 = d12 - d15;
                    }
                    double d16 = this.f1642t;
                    if (d16 > d13) {
                        d6 = Math.abs(((d16 - d13) - 1.0d) + 1.0E-9d);
                    } else {
                        d6 = d13 - d16;
                    }
                    double min = Math.min(Math.min(Math.min(d3, d4), d5), d6) % 1.0d;
                    boolean z6 = this.f1634k;
                    if ((!z6 && z5 && min == 0.0d) || (z6 && z4 && min != 0.0d)) {
                        return d9;
                    }
                    double d17 = dArr3[i2];
                    double d18 = dArr4[i2];
                    if (((((double) (((int) d17) - ((int) d18))) + 360.0d) % 360.0d) - d9 == 0.0d || ((((double) (((int) d18) - ((int) d17))) + 360.0d) % 360.0d) - d9 == 0.0d) {
                        return Double.POSITIVE_INFINITY;
                    }
                    return (((d17 % 360.0d) - (d18 % 360.0d)) + 360.0d) % 360.0d;
                } else if (this.f1635l) {
                    return dArr[i2] + dArr2[i2];
                } else {
                    return dArr[i2] - dArr2[i2];
                }
            } else {
                stringBuffer.toString().matches("jd 2488117.1708818264 > Swiss Eph. upper limit 2487932.5;");
                throw new RuntimeException("Calculation failed with return code " + p3 + ":\n" + stringBuffer.toString());
            }
        } else {
            stringBuffer.toString().matches("jd 2488117.1708818264 > Swiss Eph. upper limit 2487932.5;");
            PrintStream printStream = System.err;
            printStream.println("SERR: " + stringBuffer);
            throw new RuntimeException("Calculation failed with return code " + p2 + ":\n" + stringBuffer.toString());
        }
    }

    public final boolean b(double d2, double d3) {
        if (this.f1631h) {
            double d4 = this.f1642t;
            if (d4 % 1.0d >= 1.0E-9d && this.f1643u % 1.0d >= 1.0E-9d) {
                return false;
            }
            int i2 = (int) (d4 % 30.0d);
            double d5 = this.f1643u;
            if (i2 != ((int) (d5 % 30.0d))) {
                return false;
            }
            if (((((double) ((int) d4)) + d2) + 360.0d) % 360.0d == ((double) ((int) d5)) || ((((double) ((int) d4)) - d2) + 360.0d) % 360.0d == ((double) ((int) d5))) {
                return true;
            }
            return false;
        } else if (this.f1632i) {
            double d6 = this.f1642t;
            if (d6 % 1.0d >= 1.0E-9d || this.f1643u % 1.0d >= 1.0E-9d) {
                int i3 = (int) (d6 % 30.0d);
                double d7 = this.f1643u;
                if (i3 == ((int) (d7 % 30.0d)) && (((((double) ((int) d6)) + d2) + 360.0d) % 360.0d == ((double) ((int) d7)) || ((((double) ((int) d6)) - d2) + 360.0d) % 360.0d == ((double) ((int) d7)))) {
                    return false;
                }
            }
            return true;
        } else if (d3 == d2) {
            return true;
        } else {
            return false;
        }
    }

    public final boolean c(double d2, double d3, double d4, boolean z2, boolean z3) {
        if (this.f1631h) {
            double d5 = this.f1642t;
            int i2 = (int) (d5 % 30.0d);
            double d6 = this.f1643u;
            if (i2 != ((int) (d6 % 30.0d))) {
                return false;
            }
            double d7 = (double) ((int) d5);
            double d8 = (double) ((int) d6);
            if (((d7 + d2) + 360.0d) % 360.0d == d8 || ((d7 - d2) + 360.0d) % 360.0d == d8) {
                return true;
            }
            return false;
        } else if (!this.f1632i) {
            return super.c(d2, d3, d4, z2, z3);
        } else {
            double d9 = this.f1642t;
            int i3 = (int) (d9 % 30.0d);
            double d10 = this.f1643u;
            if (i3 == ((int) (d10 % 30.0d))) {
                double d11 = (double) ((int) d9);
                double d12 = (double) ((int) d10);
                if (((d11 + d2) + 360.0d) % 360.0d == d12 || ((d11 - d2) + 360.0d) % 360.0d == d12) {
                    return false;
                }
            }
            return true;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:26:0x005b, code lost:
        if (r19 <= 2099.0d) goto L_0x0076;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0031, code lost:
        if (r19 <= 2099.0d) goto L_0x0047;
     */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0053 A[ADDED_TO_REGION] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final double d(double r19) {
        /*
            r18 = this;
            r0 = r18
            int r1 = r0.f1628d
            int r2 = r0.f1627c
            r3 = 5
            int r4 = r0.f1629e
            r5 = 2
            if (r4 <= r5) goto L_0x0013
            r6 = 4566758108544739836(0x3f60624dd2f1a9fc, double:0.002)
            goto L_0x007c
        L_0x0013:
            r8 = 4656071103817449472(0x409db00000000000, double:1900.0)
            r10 = 4590429028186199163(0x3fb47ae147ae147b, double:0.08)
            r12 = 4656834164887126016(0x40a0660000000000, double:2099.0)
            r14 = 4656422947538337792(0x409ef00000000000, double:1980.0)
            if (r2 < 0) goto L_0x0035
            if (r2 > r3) goto L_0x0035
            int r16 = (r19 > r14 ? 1 : (r19 == r14 ? 0 : -1))
            if (r16 < 0) goto L_0x0033
            int r16 = (r19 > r12 ? 1 : (r19 == r12 ? 0 : -1))
            if (r16 <= 0) goto L_0x0047
        L_0x0033:
            r5 = r10
            goto L_0x0051
        L_0x0035:
            int r16 = (r19 > r8 ? 1 : (r19 == r8 ? 0 : -1))
            if (r16 < 0) goto L_0x003e
            int r16 = (r19 > r14 ? 1 : (r19 == r14 ? 0 : -1))
            if (r16 >= 0) goto L_0x003e
            goto L_0x0033
        L_0x003e:
            int r16 = (r19 > r8 ? 1 : (r19 == r8 ? 0 : -1))
            if (r16 < 0) goto L_0x004f
            int r16 = (r19 > r12 ? 1 : (r19 == r12 ? 0 : -1))
            if (r16 <= 0) goto L_0x0047
            goto L_0x004f
        L_0x0047:
            r16 = 4572414629676717179(0x3f747ae147ae147b, double:0.005)
            r5 = r16
            goto L_0x0051
        L_0x004f:
            r5 = 4607182418800017408(0x3ff0000000000000, double:1.0)
        L_0x0051:
            if (r1 < 0) goto L_0x0062
            if (r1 > r3) goto L_0x0062
            int r7 = (r19 > r14 ? 1 : (r19 == r14 ? 0 : -1))
            if (r7 < 0) goto L_0x005d
            int r7 = (r19 > r12 ? 1 : (r19 == r12 ? 0 : -1))
            if (r7 <= 0) goto L_0x0076
        L_0x005d:
            double r6 = java.lang.Math.max(r10, r5)
            goto L_0x007c
        L_0x0062:
            int r7 = (r19 > r8 ? 1 : (r19 == r8 ? 0 : -1))
            if (r7 < 0) goto L_0x006b
            int r7 = (r19 > r14 ? 1 : (r19 == r14 ? 0 : -1))
            if (r7 >= 0) goto L_0x006b
            goto L_0x005d
        L_0x006b:
            int r7 = (r19 > r8 ? 1 : (r19 == r8 ? 0 : -1))
            if (r7 < 0) goto L_0x0073
            int r7 = (r19 > r12 ? 1 : (r19 == r12 ? 0 : -1))
            if (r7 <= 0) goto L_0x0076
        L_0x0073:
            r7 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            goto L_0x0078
        L_0x0076:
            r6 = r5
            goto L_0x007c
        L_0x0078:
            double r6 = java.lang.Math.max(r7, r5)
        L_0x007c:
            r8 = 4660134898793709568(0x40ac200000000000, double:3600.0)
            double r6 = r6 / r8
            r8 = 4602678819172646912(0x3fe0000000000000, double:0.5)
            double r6 = r6 * r8
            r5 = 2
            if (r4 == r5) goto L_0x008b
            if (r4 == r3) goto L_0x008b
            goto L_0x00a8
        L_0x008b:
            I0.r r3 = r0.f1644a
            H0.K r3 = r3.g
            double[] r3 = r3.f491a
            int r4 = r3.length
            r8 = 4587366580439587226(0x3fa999999999999a, double:0.05)
            if (r2 < r4) goto L_0x009b
            r4 = r8
            goto L_0x009d
        L_0x009b:
            r4 = r3[r2]
        L_0x009d:
            int r2 = r3.length
            if (r1 < r2) goto L_0x00a1
            goto L_0x00a3
        L_0x00a1:
            r8 = r3[r1]
        L_0x00a3:
            double r1 = java.lang.Math.max(r4, r8)
            double r6 = r6 * r1
        L_0x00a8:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: I0.w.d(double):double");
    }

    public final double e() {
        return this.f1640r;
    }

    public final double f() {
        return this.f1639q;
    }

    public final double g(double d2, double d3, double d4, double d5, double d6, boolean z2) {
        double d7;
        double d8;
        double d9;
        double d10;
        boolean z3 = this.f1631h;
        if (!z3 && !this.f1632i) {
            return super.g(d2, d3, d4, d5, d6, z2);
        }
        if (z3) {
            double d11 = this.f1642t;
            double d12 = ((((double) ((int) d11)) + d4) + 360.0d) % 360.0d;
            double d13 = ((((double) ((int) d11)) - d4) + 360.0d) % 360.0d;
            double d14 = this.f1643u;
            double d15 = ((((double) ((int) d14)) + d4) + 360.0d) % 360.0d;
            double d16 = ((((double) ((int) d14)) - d4) + 360.0d) % 360.0d;
            if (d14 > d12) {
                d8 = Math.abs(((d14 - d12) - 1.0d) + 1.0E-9d);
            } else {
                d8 = d12 - d14;
            }
            double d17 = this.f1643u;
            if (d17 > d13) {
                d9 = Math.abs(((d17 - d13) - 1.0d) + 1.0E-9d);
            } else {
                d9 = d13 - d17;
            }
            double d18 = this.f1642t;
            if (d18 > d15) {
                d7 = Math.abs(((d18 - d15) - 1.0d) + 1.0E-9d);
            } else {
                d7 = d15 - d18;
            }
            double d19 = this.f1642t;
            if (d19 > d16) {
                d10 = Math.abs(((d19 - d16) - 1.0d) + 1.0E-9d);
            } else {
                d10 = d16 - d19;
            }
        } else {
            double d20 = this.f1642t;
            double d21 = d20 - ((double) ((int) d20));
            double d22 = this.f1643u;
            double d23 = d22 - ((double) ((int) d22));
            d9 = (1.0d - d21) + 1.0E-9d;
            double d24 = d21 + 1.0E-9d;
            d10 = (1.0d - d23) + 1.0E-9d;
            d7 = d23 + 1.0E-9d;
            d8 = d24;
        }
        double abs = Math.abs((Math.min(Math.min(Math.min(d8, d9), d7), d10) % 1.0d) / Math.max(Math.abs(this.f1638p - this.f1636m), Math.abs(this.n - this.f1637o)));
        if (z2) {
            abs = -abs;
        }
        return d2 + abs;
    }

    public final double h() {
        return this.f1641s;
    }

    public final double i() {
        return 1.0d;
    }

    public final double j(double d2) {
        double max = Math.max(Math.abs(Math.min(Math.abs(this.f1636m), Math.abs(this.f1637o))), Math.abs(Math.min(Math.abs(this.n), Math.abs(this.f1638p))));
        if (max != 0.0d) {
            return d2 / max;
        }
        return 1.0E-9d;
    }

    public final double k(double d2, boolean z2) {
        w wVar;
        double d3 = d2;
        boolean z3 = z2;
        boolean z4 = this.f1632i;
        boolean z5 = this.f1631h;
        if (z5 || z4) {
            StringBuffer stringBuffer = new StringBuffer();
            double[] dArr = new double[6];
            double[] dArr2 = new double[6];
            double d4 = (double) ((int) this.f1641s);
            int i2 = this.g;
            int i3 = i2 & -16646145;
            int i4 = i2;
            double d5 = d4;
            int p2 = this.f1644a.p(d2, this.f1627c, i3, dArr, stringBuffer);
            if (p2 >= 0) {
                String str = "Calculation failed with return code ";
                String str2 = ":\n";
                int p3 = this.f1644a.p(d2, this.f1628d, i3, dArr2, stringBuffer);
                if (p3 >= 0) {
                    boolean z6 = false;
                    double d6 = dArr[0];
                    int i5 = (int) (d6 % 30.0d);
                    double d7 = dArr2[0];
                    if (i5 == ((int) (d7 % 30.0d))) {
                        double d8 = (double) ((int) d6);
                        double d9 = (double) ((int) d7);
                        if (((d8 + d5) + 360.0d) % 360.0d == d9 || ((d8 - d5) + 360.0d) % 360.0d == d9) {
                            z6 = true;
                        }
                    }
                    this.f1634k = z6;
                    if (!this.f1633j) {
                        if (z6 && z5) {
                            wVar = new w(this.f1644a, this.f1627c, this.f1628d, (i4 & -4194305) | 8519680, this.f1641s);
                        } else if (!z6 && z4) {
                            wVar = new w(this.f1644a, this.f1627c, this.f1628d, (i4 & -8388609) | 4325376, this.f1641s);
                        }
                        double i6 = this.f1644a.i(wVar, d3, z3);
                        this.f1634k = !this.f1634k;
                        return i6;
                    }
                } else {
                    throw new RuntimeException(str + p3 + str2 + stringBuffer.toString());
                }
            } else {
                throw new RuntimeException("Calculation failed with return code " + p2 + ":\n" + stringBuffer.toString());
            }
        }
        return d3;
    }

    public final double l(int i2, boolean z2) {
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        int i3 = this.f1630f;
        boolean z10 = false;
        if ((131072 & i3) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if ((262144 & i3) != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        if ((524288 & i3) != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        if ((1048576 & i3) != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        if ((32768 & i3) != 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        if ((i3 & 8) != 0) {
            z8 = true;
        } else {
            z8 = false;
        }
        int i4 = i3 & 2048;
        if (i4 == 0 || z4 || z5) {
            z9 = false;
        } else {
            z9 = true;
        }
        if (i4 != 0 && z4) {
            z10 = true;
        }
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
                                        return o.f1390i0[i2];
                                    }
                                    return o.f1388h0[i2];
                                } else if (z10) {
                                    if (z2) {
                                        return o.f1413u0[i2];
                                    }
                                    return o.f1411t0[i2];
                                } else if (z4) {
                                    if (z2) {
                                        return o.f1359K[i2];
                                    }
                                    return o.f1358J[i2];
                                } else if (z5) {
                                    if (z2) {
                                        return o.f1370W[i2];
                                    }
                                    return o.f1369V[i2];
                                } else if (z3) {
                                    if (z2) {
                                        return o.f1419y[i2];
                                    }
                                    return o.f1418x[i2];
                                }
                            } else if (z9) {
                                if (z2) {
                                    return o.f1379c0[i2];
                                }
                                return o.f1377b0[i2];
                            } else if (z10) {
                                if (z2) {
                                    return o.f1401o0[i2];
                                }
                                return o.f1399n0[i2];
                            } else if (z4) {
                                if (z2) {
                                    return o.f1354E[i2];
                                }
                                return o.f1353D[i2];
                            } else if (z5) {
                                if (z2) {
                                    return o.f1365Q[i2];
                                }
                                return o.f1364P[i2];
                            } else if (z3) {
                                if (z2) {
                                    return o.f1408s[i2];
                                }
                                return o.f1406r[i2];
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
                        return o.f1394k0[i2];
                    }
                    return o.f1392j0[i2];
                } else if (z10) {
                    if (z2) {
                        return o.f1417w0[i2];
                    }
                    return o.f1415v0[i2];
                } else if (z4) {
                    if (z2) {
                        return o.f1361M[i2];
                    }
                    return o.f1360L[i2];
                } else if (z5) {
                    if (z2) {
                        return o.f1372Y[i2];
                    }
                    return o.f1371X[i2];
                } else if (z3) {
                    if (z2) {
                        return o.f1350A[i2];
                    }
                    return o.f1420z[i2];
                }
            } else if (z9) {
                if (z2) {
                    return o.f1383e0[i2];
                }
                return o.f1381d0[i2];
            } else if (z10) {
                if (z2) {
                    return o.f1405q0[i2];
                }
                return o.f1403p0[i2];
            } else if (z4) {
                if (z2) {
                    return o.f1355G[i2];
                }
                return o.F[i2];
            } else if (z5) {
                if (z2) {
                    return o.S[i2];
                }
                return o.f1366R[i2];
            } else if (z3) {
                if (z2) {
                    return o.f1412u[i2];
                }
                return o.f1410t[i2];
            }
        }
        if (z6) {
            if (z9) {
                if (z2) {
                    return o.f1386g0[i2];
                }
                return o.f1385f0[i2];
            } else if (z10) {
                if (z2) {
                    return o.f1409s0[i2];
                }
                return o.f1407r0[i2];
            } else if (z4) {
                if (z2) {
                    return o.f1357I[i2];
                }
                return o.f1356H[i2];
            } else if (z5) {
                if (z2) {
                    return o.f1368U[i2];
                }
                return o.f1367T[i2];
            } else if (z3) {
                if (z2) {
                    return o.f1416w[i2];
                }
                return o.f1414v[i2];
            }
        } else if (z9) {
            if (z2) {
                return o.f1375a0[i2];
            }
            return o.f1373Z[i2];
        } else if (z10) {
            if (z2) {
                return o.f1398m0[i2];
            }
            return o.f1396l0[i2];
        } else if (z4) {
            if (z2) {
                return o.f1352C[i2];
            }
            return o.f1351B[i2];
        } else if (z5) {
            if (z2) {
                return o.f1363O[i2];
            }
            return o.f1362N[i2];
        } else if (z3) {
            if (z2) {
                return o.f1404q[i2];
            }
            return o.f1402p[i2];
        }
        return Double.POSITIVE_INFINITY;
    }

    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x006d */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final double[] m(int r34, int r35) {
        /*
            r33 = this;
            r1 = r33
            java.lang.StringBuffer r9 = new java.lang.StringBuffer
            r9.<init>()
            r10 = 2
            double[] r2 = new double[r10]
            r11 = 0
            r3 = 4693615925507653632(0x412312d100000000, double:625000.5)
            r2[r11] = r3
            r12 = 1
            r3 = 4703306021341233152(0x41457fe840000000, double:2818000.5)
            r2[r12] = r3
            r0 = 10000(0x2710, float:1.4013E-41)
            r13 = 3
            r14 = r34
            if (r14 <= r0) goto L_0x0073
            java.lang.String r3 = I0.s.v(r34)
            r4 = 0
            I0.r r0 = r1.f1644a     // Catch:{ t -> 0x0036 }
            I0.q r5 = r0.f1450a     // Catch:{ t -> 0x0036 }
            java.lang.String r5 = r5.f1434a     // Catch:{ t -> 0x0036 }
            I0.d r0 = r0.A(r13, r3, r5, r9)     // Catch:{ t -> 0x0036 }
            r32 = r4
            r4 = r0
            r0 = r32
            goto L_0x0037
        L_0x0036:
            r0 = move-exception
        L_0x0037:
            if (r4 != 0) goto L_0x0068
            java.lang.String r5 = "s."
            int r5 = r3.indexOf(r5)
            if (r5 > 0) goto L_0x005c
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "."
            int r6 = r3.indexOf(r6)
            java.lang.String r3 = r3.substring(r11, r6)
            r5.append(r3)
            java.lang.String r3 = "s.se1"
            r5.append(r3)
            java.lang.String r3 = r5.toString()
        L_0x005c:
            I0.r r5 = r1.f1644a     // Catch:{ t -> 0x0067 }
            I0.q r6 = r5.f1450a     // Catch:{ t -> 0x0067 }
            java.lang.String r6 = r6.f1434a     // Catch:{ t -> 0x0067 }
            I0.d r4 = r5.A(r13, r3, r6, r9)     // Catch:{ t -> 0x0067 }
            goto L_0x0068
        L_0x0067:
            r0 = move-exception
        L_0x0068:
            if (r4 == 0) goto L_0x0075
            r4.c()     // Catch:{ Exception -> 0x006d }
        L_0x006d:
            I0.r r0 = r1.f1644a     // Catch:{ t -> 0x0073 }
            double[] r2 = r0.h(r3)     // Catch:{ t -> 0x0073 }
        L_0x0073:
            r0 = r2
            goto L_0x0076
        L_0x0075:
            throw r0
        L_0x0076:
            java.util.Random r15 = new java.util.Random
            r15.<init>()
            r2 = 6
            double[] r8 = new double[r2]
            r16 = 9218868437227405311(0x7fefffffffffffff, double:1.7976931348623157E308)
            r18 = -4503599627370497(0xffefffffffffffff, double:-1.7976931348623157E308)
            r7 = r11
            r20 = r16
            r22 = r18
        L_0x008d:
            r2 = 200(0xc8, float:2.8E-43)
            if (r7 >= r2) goto L_0x00c9
            double r28 = r15.nextDouble()
            r24 = r0[r12]
            r30 = r0[r11]
            r26 = r30
            double r3 = A.a.e(r24, r26, r28, r30)
            I0.r r2 = r1.f1644a
            int r5 = r1.g
            r6 = r5 | 256(0x100, float:3.59E-43)
            r5 = r34
            r24 = r7
            r7 = r8
            r25 = r8
            r8 = r9
            int r2 = r2.p(r3, r5, r6, r7, r8)
            if (r2 >= 0) goto L_0x00b4
            goto L_0x00c4
        L_0x00b4:
            int r2 = r35 + 3
            r2 = r25[r2]
            int r4 = (r20 > r2 ? 1 : (r20 == r2 ? 0 : -1))
            if (r4 <= 0) goto L_0x00be
            r20 = r2
        L_0x00be:
            int r4 = (r22 > r2 ? 1 : (r22 == r2 ? 0 : -1))
            if (r4 >= 0) goto L_0x00c4
            r22 = r2
        L_0x00c4:
            int r7 = r24 + 1
            r8 = r25
            goto L_0x008d
        L_0x00c9:
            int r0 = (r20 > r22 ? 1 : (r20 == r22 ? 0 : -1))
            if (r0 == 0) goto L_0x010b
            int r0 = (r20 > r16 ? 1 : (r20 == r16 ? 0 : -1))
            if (r0 == 0) goto L_0x010b
            int r0 = (r22 > r18 ? 1 : (r22 == r18 ? 0 : -1))
            if (r0 != 0) goto L_0x00d6
            goto L_0x010b
        L_0x00d6:
            double r2 = java.lang.Math.signum(r20)
            int r0 = (int) r2
            r2 = 4608983858650965606(0x3ff6666666666666, double:1.4)
            r4 = -1
            if (r0 == r4) goto L_0x00f1
            if (r0 == 0) goto L_0x00eb
            if (r0 == r12) goto L_0x00e8
            goto L_0x00f3
        L_0x00e8:
            double r20 = r20 / r2
            goto L_0x00f3
        L_0x00eb:
            r20 = -4631501856787818086(0xbfb999999999999a, double:-0.1)
            goto L_0x00f3
        L_0x00f1:
            double r20 = r20 * r2
        L_0x00f3:
            double r5 = java.lang.Math.signum(r22)
            int r0 = (int) r5
            if (r0 == r4) goto L_0x0108
            if (r0 == 0) goto L_0x0102
            if (r0 == r12) goto L_0x00ff
            goto L_0x010d
        L_0x00ff:
            double r22 = r22 * r2
            goto L_0x010d
        L_0x0102:
            r22 = 4591870180066957722(0x3fb999999999999a, double:0.1)
            goto L_0x010d
        L_0x0108:
            double r22 = r22 / r2
            goto L_0x010d
        L_0x010b:
            r20 = 9218868437227405312(0x7ff0000000000000, double:Infinity)
        L_0x010d:
            double[] r0 = new double[r10]
            r0[r11] = r20
            r0[r12] = r22
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: I0.w.m(int, int):double[]");
    }

    public final String toString() {
        return "[Planets:" + this.f1627c + "/" + this.f1628d + "];Offset:" + this.f1641s;
    }
}
