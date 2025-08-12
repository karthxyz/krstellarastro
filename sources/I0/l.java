package I0;

import A.a;
import java.util.Calendar;
import java.util.TimeZone;
import s.f;

public final class l {

    /* renamed from: i  reason: collision with root package name */
    public static r f1305i = new r((String) null);

    /* renamed from: j  reason: collision with root package name */
    public static double f1306j = -25.8d;

    /* renamed from: k  reason: collision with root package name */
    public static boolean f1307k = false;

    /* renamed from: l  reason: collision with root package name */
    public static final double[] f1308l = {124.0d, 119.0d, 115.0d, 110.0d, 106.0d, 102.0d, 98.0d, 95.0d, 91.0d, 88.0d, 85.0d, 82.0d, 79.0d, 77.0d, 74.0d, 72.0d, 70.0d, 67.0d, 65.0d, 63.0d, 62.0d, 60.0d, 58.0d, 57.0d, 55.0d, 54.0d, 53.0d, 51.0d, 50.0d, 49.0d, 48.0d, 47.0d, 46.0d, 45.0d, 44.0d, 43.0d, 42.0d, 41.0d, 40.0d, 38.0d, 37.0d, 36.0d, 35.0d, 34.0d, 33.0d, 32.0d, 31.0d, 30.0d, 28.0d, 27.0d, 26.0d, 25.0d, 24.0d, 23.0d, 22.0d, 21.0d, 20.0d, 19.0d, 18.0d, 17.0d, 16.0d, 15.0d, 14.0d, 14.0d, 13.0d, 12.0d, 12.0d, 11.0d, 11.0d, 10.0d, 10.0d, 10.0d, 9.0d, 9.0d, 9.0d, 9.0d, 9.0d, 9.0d, 9.0d, 9.0d, 9.0d, 9.0d, 9.0d, 9.0d, 9.0d, 9.0d, 9.0d, 9.0d, 10.0d, 10.0d, 10.0d, 10.0d, 10.0d, 10.0d, 10.0d, 10.0d, 10.0d, 11.0d, 11.0d, 11.0d, 11.0d, 11.0d, 11.0d, 11.0d, 11.0d, 11.0d, 11.0d, 11.0d, 11.0d, 11.0d, 11.0d, 11.0d, 11.0d, 11.0d, 12.0d, 12.0d, 12.0d, 12.0d, 12.0d, 12.0d, 12.0d, 12.0d, 12.0d, 12.0d, 13.0d, 13.0d, 13.0d, 13.0d, 13.0d, 13.0d, 13.0d, 14.0d, 14.0d, 14.0d, 14.0d, 14.0d, 14.0d, 14.0d, 15.0d, 15.0d, 15.0d, 15.0d, 15.0d, 15.0d, 15.0d, 16.0d, 16.0d, 16.0d, 16.0d, 16.0d, 16.0d, 16.0d, 16.0d, 16.0d, 16.0d, 17.0d, 17.0d, 17.0d, 17.0d, 17.0d, 17.0d, 17.0d, 17.0d, 17.0d, 17.0d, 17.0d, 17.0d, 17.0d, 17.0d, 17.0d, 17.0d, 17.0d, 16.0d, 16.0d, 16.0d, 16.0d, 15.0d, 15.0d, 14.0d, 14.0d, 13.7d, 13.4d, 13.1d, 12.9d, 12.7d, 12.6d, 12.5d, 12.5d, 12.5d, 12.5d, 12.5d, 12.5d, 12.5d, 12.5d, 12.5d, 12.5d, 12.5d, 12.4d, 12.3d, 12.2d, 12.0d, 11.7d, 11.4d, 11.1d, 10.6d, 10.2d, 9.6d, 9.1d, 8.6d, 8.0d, 7.5d, 7.0d, 6.6d, 6.3d, 6.0d, 5.8d, 5.7d, 5.6d, 5.6d, 5.6d, 5.7d, 5.8d, 5.9d, 6.1d, 6.2d, 6.3d, 6.5d, 6.6d, 6.8d, 6.9d, 7.1d, 7.2d, 7.3d, 7.4d, 7.5d, 7.6d, 7.7d, 7.7d, 7.8d, 7.8d, 7.88d, 7.82d, 7.54d, 6.97d, 6.4d, 6.02d, 5.41d, 4.1d, 2.92d, 1.82d, 1.61d, 0.1d, -1.02d, -1.28d, -2.69d, -3.24d, -3.64d, -4.54d, -4.71d, -5.11d, -5.4d, -5.42d, -5.2d, -5.46d, -5.46d, -5.79d, -5.63d, -5.64d, -5.8d, -5.66d, -5.87d, -6.01d, -6.19d, -6.64d, -6.44d, -6.47d, -6.09d, -5.76d, -4.66d, -3.74d, -2.72d, -1.54d, -0.02d, 1.24d, 2.64d, 3.86d, 5.37d, 6.14d, 7.75d, 9.13d, 10.46d, 11.53d, 13.36d, 14.65d, 16.01d, 17.2d, 18.24d, 19.06d, 20.25d, 20.95d, 21.16d, 22.25d, 22.41d, 23.03d, 23.49d, 23.62d, 23.86d, 24.49d, 24.34d, 24.08d, 24.02d, 24.0d, 23.87d, 23.95d, 23.86d, 23.93d, 23.73d, 23.92d, 23.96d, 24.02d, 24.33d, 24.83d, 25.3d, 25.7d, 26.24d, 26.77d, 27.28d, 27.78d, 28.25d, 28.71d, 29.15d, 29.57d, 29.97d, 30.36d, 30.72d, 31.07d, 31.35d, 31.68d, 32.18d, 32.68d, 33.15d, 33.59d, 34.0d, 34.47d, 35.03d, 35.73d, 36.54d, 37.43d, 38.29d, 39.2d, 40.18d, 41.17d, 42.23d, 43.37d, 44.49d, 45.48d, 46.46d, 47.52d, 48.53d, 49.59d, 50.54d, 51.38d, 52.17d, 52.96d, 53.79d, 54.34d, 54.87d, 55.32d, 55.82d, 56.3d, 56.86d, 57.57d, 58.31d, 59.12d, 59.98d, 60.78d, 61.63d, 62.3d, 62.97d, 63.47d, 63.83d, 64.09d, 64.3d, 64.47d, 64.57d, 64.69d, 64.85d, 65.15d, 65.46d, 65.78d, 66.07d, 66.32d, 66.6d, 66.907d, 67.281d, 67.644d, 68.01d, 68.5d, 69.0d, 69.5d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d, 0.0d};

    /* renamed from: m  reason: collision with root package name */
    public static final short[] f1309m = {25400, 23700, 22000, 21000, 19040, 17190, 15530, 14080, 12790, 11640, 10580, 9600, 8640, 7680, 6700, 5710, 4740, 3810, 2960, 2200, 1570, 1090, 740, 490, 320, 200, 120};

    /* renamed from: a  reason: collision with root package name */
    public double f1310a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f1311b;

    /* renamed from: c  reason: collision with root package name */
    public int f1312c;

    /* renamed from: d  reason: collision with root package name */
    public int f1313d;

    /* renamed from: e  reason: collision with root package name */
    public int f1314e;

    /* renamed from: f  reason: collision with root package name */
    public double f1315f;
    public double g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f1316h = false;

    public l() {
        Calendar instance = Calendar.getInstance(TimeZone.getTimeZone("GMT"));
        int i2 = instance.get(1);
        int i3 = instance.get(2) + 1;
        int i4 = instance.get(5);
        double d2 = (((double) instance.get(13)) / 3600.0d) + (((double) instance.get(12)) / 60.0d) + ((double) instance.get(11)) + (((double) instance.get(14)) / 3600000.0d);
        this.f1312c = i2;
        this.f1313d = i3;
        this.f1314e = i4;
        this.f1315f = d2;
        this.f1311b = true;
        this.f1310a = k(i2, i3, i4, d2, true);
    }

    public static double a(double d2, double d3) {
        if (d3 >= 1955.0d) {
            return d2;
        }
        double d4 = d3 - 1955.0d;
        return d2 + ((f1306j + 26.0d) * -9.1E-5d * d4 * d4);
    }

    public static synchronized double b(double d2) {
        double d3;
        double d4;
        double d5;
        double d6;
        synchronized (l.class) {
            int i2 = f1305i.f1450a.f1448q[7];
            if (i2 == 0) {
                i2 = 1;
            }
            double d7 = d2 - 2451545.0d;
            double d8 = (d7 / 365.25d) + 2000.0d;
            double d9 = (d7 / 365.2425d) + 2000.0d;
            double d10 = 0.0d;
            if (i2 != 1 || d2 >= 2317746.130902778d) {
                if (d8 < 1620.0d) {
                    if (d8 < 1600.0d) {
                        int i3 = (d9 > -1000.0d ? 1 : (d9 == -1000.0d ? 0 : -1));
                        short[] sArr = f1309m;
                        if (i3 < 0) {
                            d10 = a(f(d2), d9);
                            if (d9 >= -1100.0d) {
                                d10 -= ((d9 - -1100.0d) * 0.01d) * (a(f(1355817.5d), d9) - a((double) sArr[0], -1000.0d));
                            }
                        }
                        if (d9 >= -1000.0d && d9 < 1600.0d) {
                            double d11 = ((d2 - 2451557.5d) / 365.25d) + 2000.0d;
                            int floor = (int) ((Math.floor(d11) - -1000.0d) / 100.0d);
                            short s2 = sArr[floor];
                            d10 = a((((double) (sArr[floor + 1] - s2)) * ((d11 - ((double) ((floor * 100) - 1000))) / 100.0d)) + ((double) s2), d9);
                        }
                        double d12 = d10 / 86400.0d;
                        return d12;
                    } else if (d8 >= 1600.0d) {
                        double d13 = (d8 - 1600.0d) / 20.0d;
                        short s3 = f1309m[26];
                        double a3 = a(a.e(f1308l[0], (double) s3, d13, (double) s3), d9) / 86400.0d;
                        return a3;
                    }
                }
                if (d8 < 1620.0d) {
                    return 0.0d;
                }
                double d14 = d(d2);
                return d14;
            }
            if (d9 < -500.0d) {
                d10 = f(d2);
            } else {
                if (d9 < 500.0d) {
                    double d15 = d9 / 100.0d;
                    d3 = ((((((((((0.0090316521d * d15) + 0.022174192d) * d15) - 0.1798452d) * d15) - 5.952053d) * d15) + 33.78311d) * d15) - 1014.41d) * d15;
                    d4 = 10583.6d;
                } else if (d9 < 1600.0d) {
                    double d16 = (d9 - 1000.0d) / 100.0d;
                    d3 = ((((((((((0.0083572073d * d16) - 0.005050998d) * d16) - 0.8503463d) * d16) + 0.319781d) * d16) + 71.23472d) * d16) - 556.01d) * d16;
                    d4 = 1574.2d;
                } else if (d9 < 1700.0d) {
                    double d17 = d9 - 1600.0d;
                    d10 = (((d17 * d17) * d17) / 7129.0d) + ((120.0d - (0.9808d * d17)) - ((0.01532d * d17) * d17));
                } else if (d9 < 1800.0d) {
                    double d18 = d9 - 1700.0d;
                    d3 = (((((((-d18) / 1174000.0d) + 1.3336E-4d) * d18) - 0.0059285d) * d18) + 0.1603d) * d18;
                    d4 = 8.83d;
                } else if (d9 < 1860.0d) {
                    double d19 = d9 - 1800.0d;
                    d3 = ((((((((((((8.75E-10d * d19) - 1.699E-7d) * d19) + 1.21272E-5d) * d19) - 3.7436E-4d) * d19) + 0.0041116d) * d19) + 0.0068612d) * d19) - 0.332447d) * d19;
                    d4 = 13.72d;
                } else if (d9 < 1900.0d) {
                    double d20 = d9 - 1860.0d;
                    d3 = ((((((((d20 / 233174.0d) - 4.473624E-4d) * d20) + 0.01680668d) * d20) - 0.251754d) * d20) + 0.5737d) * d20;
                    d4 = 7.62d;
                } else if (d9 < 1920.0d) {
                    double d21 = d9 - 1900.0d;
                    d10 = (((((((-1.97E-4d * d21) + 0.0061966d) * d21) - 0.0598939d) * d21) + 1.494119d) * d21) - 2.79d;
                } else {
                    if (d9 < 1941.0d) {
                        double d22 = d9 - 1920.0d;
                        d5 = ((0.84493d * d22) + 21.2d) - ((0.0761d * d22) * d22);
                        d6 = 0.0020936d * d22 * d22 * d22;
                    } else if (d9 < 1961.0d) {
                        double d23 = d9 - 1950.0d;
                        double d24 = d23 * d23;
                        d5 = ((0.407d * d23) + 29.07d) - (d24 / 233.0d);
                        d6 = (d24 * d23) / 2547.0d;
                    } else if (d9 < 1986.0d) {
                        double d25 = d9 - 1975.0d;
                        double d26 = d25 * d25;
                        d10 = (((1.067d * d25) + 45.45d) - (d26 / 260.0d)) - ((d26 * d25) / 718.0d);
                    } else if (d9 < 2005.0d) {
                        double d27 = d9 - 2000.0d;
                        d3 = ((((((((2.373599E-5d * d27) + 6.51814E-4d) * d27) + 0.0017275d) * d27) - 0.060374d) * d27) + 0.3345d) * d27;
                        d4 = 63.86d;
                    }
                    d10 = d6 + d5;
                }
                d10 = d3 + d4;
            }
            double a4 = a(d10, d9) / 86400.0d;
            return a4;
        }
    }

    public static double d(double d2) {
        int i2;
        int i3;
        double[] dArr = new double[6];
        double d3 = ((d2 - 2451545.0d) / 365.2425d) + 2000.0d;
        int i4 = (d3 > ((double) 2019) ? 1 : (d3 == ((double) 2019) ? 0 : -1));
        double[] dArr2 = f1308l;
        if (i4 <= 0) {
            double floor = Math.floor(d3);
            int i5 = (int) (floor - 1620.0d);
            double d4 = dArr2[i5];
            int i6 = i5 + 1;
            if (i6 >= 400) {
                return e(d4, d3);
            }
            double d5 = d3 - floor;
            double e2 = a.e(dArr2[i6], d4, d5, d4);
            if (i5 - 1 < 0 || (i2 = i5 + 2) >= 400) {
                return e(e2, d3);
            }
            int i7 = i5 - 2;
            int i8 = i7;
            for (int i9 = 0; i9 < 5; i9++) {
                if (i8 < 0 || (i3 = i8 + 1) >= 400) {
                    dArr[i9] = 0.0d;
                } else {
                    dArr[i9] = dArr2[i3] - dArr2[i8];
                }
                i8++;
            }
            int i10 = 0;
            while (i10 < 4) {
                int i11 = i10 + 1;
                dArr[i10] = dArr[i11] - dArr[i10];
                i10 = i11;
            }
            double d6 = (d5 - 1.0d) * 0.25d * d5;
            double d7 = ((dArr[1] + dArr[2]) * d6) + e2;
            if (i2 >= 400) {
                return e(d7, d3);
            }
            int i12 = 0;
            while (i12 < 3) {
                int i13 = i12 + 1;
                dArr[i12] = dArr[i13] - dArr[i12];
                i12 = i13;
            }
            double d8 = (d6 * 2.0d) / 3.0d;
            double d9 = ((d5 - 0.5d) * d8 * dArr[1]) + d7;
            if (i7 < 0 || i5 + 3 > 400) {
                return e(d9, d3);
            }
            int i14 = 0;
            while (i14 < 2) {
                int i15 = i14 + 1;
                dArr[i14] = dArr[i15] - dArr[i14];
                i14 = i15;
            }
            double d10 = d5 + 1.0d;
            return e(((dArr[0] + dArr[1]) * (d5 - 2.0d) * d10 * d8 * 0.125d) + d9, d3);
        }
        double d11 = (d3 - 1820.0d) * 0.01d;
        double d12 = ((d11 * 31.0d) * d11) - 0.21875d;
        double d13 = (double) 2119;
        if (d3 <= d13) {
            double d14 = ((double) 199) * 0.01d;
            d12 += (d3 - d13) * ((((31.0d * d14) * d14) - 0.21875d) - dArr2[399]) * 0.01d;
        }
        return d12 / 86400.0d;
    }

    public static synchronized double e(double d2, double d3) {
        double a3;
        synchronized (l.class) {
            a3 = a(d2, d3) / 86400.0d;
        }
        return a3;
    }

    public static double f(double d2) {
        double d3 = ((((d2 - 2451545.0d) / 365.2425d) + 2000.0d) - 1820.0d) / 100.0d;
        return ((32.0d * d3) * d3) - 0.21875d;
    }

    public static synchronized double k(int i2, int i3, int i4, double d2, boolean z2) {
        double floor;
        int i5 = i3;
        synchronized (l.class) {
            double d3 = (double) i2;
            if (i5 < 3) {
                d3 -= 1.0d;
            }
            double d4 = 4712.0d + d3;
            double d5 = ((double) i5) + 1.0d;
            if (d5 < 4.0d) {
                d5 += 12.0d;
            }
            floor = ((d2 / 24.0d) + ((Math.floor(d4 * 365.25d) + Math.floor((d5 * 30.6d) + 1.0E-6d)) + ((double) i4))) - 63.5d;
            if (z2) {
                double floor2 = Math.floor(Math.abs(d3) / 100.0d) - Math.floor(Math.abs(d3) / 400.0d);
                int i6 = (d3 > 0.0d ? 1 : (d3 == 0.0d ? 0 : -1));
                if (i6 < 0) {
                    floor2 = -floor2;
                }
                floor = (floor - floor2) + 2.0d;
                if (i6 < 0) {
                    double d6 = d3 / 100.0d;
                    if (d6 == Math.floor(d6)) {
                        double d7 = d3 / 400.0d;
                        if (d7 != Math.floor(d7)) {
                            floor -= 1.0d;
                        }
                    }
                }
            }
        }
        return floor;
    }

    public static void m(int i2) {
        if (!f1307k) {
            int i3 = i2 & 4;
            f1306j = -25.58d;
        }
    }

    public final boolean c() {
        int i2 = this.f1312c;
        int i3 = this.f1313d;
        int i4 = this.f1314e;
        f l2 = l(k(i2, i3, i4, this.f1315f, true), true);
        if (l2.f1280a == i2 && l2.f1281b == i3 && l2.f1282c == i4) {
            return true;
        }
        return false;
    }

    public final void g(boolean z2) {
        if (this.f1311b != z2) {
            this.f1311b = z2;
            this.f1316h = false;
            f l2 = l(this.f1310a, z2);
            this.f1312c = l2.f1280a;
            this.f1313d = l2.f1281b;
            this.f1314e = l2.f1282c;
            this.f1315f = l2.f1283d;
        }
    }

    public final void h(int i2, int i3, int i4, double d2) {
        this.f1312c = i2;
        this.f1313d = i3;
        this.f1314e = i4;
        this.f1315f = d2;
        this.f1316h = false;
        this.f1310a = k(i2, i3, i4, d2, this.f1311b);
    }

    public final void i(double d2) {
        this.f1315f = d2;
        this.f1310a = k(this.f1312c, this.f1313d, this.f1314e, d2, this.f1311b);
    }

    public final void j(double d2) {
        this.f1310a = d2;
        this.f1316h = false;
        f l2 = l(d2, this.f1311b);
        this.f1312c = l2.f1280a;
        this.f1313d = l2.f1281b;
        this.f1314e = l2.f1282c;
        this.f1315f = l2.f1283d;
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [java.lang.Object, I0.f] */
    public final synchronized f l(double d2, boolean z2) {
        ? obj;
        try {
            obj = new Object();
            double d3 = d2 + 32082.5d;
            if (z2) {
                double floor = ((Math.floor(d3 / 36525.0d) + d3) - Math.floor(d3 / 146100.0d)) - 38.0d;
                if (d2 >= 1830691.5d) {
                    floor += 1.0d;
                }
                d3 = ((d3 + Math.floor(floor / 36525.0d)) - Math.floor(floor / 146100.0d)) - 38.0d;
            }
            double floor2 = Math.floor(d3 + 123.0d);
            double floor3 = Math.floor((floor2 - 122.2d) / 365.25d);
            double d4 = 365.25d * floor3;
            double floor4 = Math.floor((floor2 - Math.floor(d4)) / 30.6001d);
            int i2 = (int) (floor4 - 1.0d);
            obj.f1281b = i2;
            if (i2 > 12) {
                obj.f1281b = i2 - 12;
            }
            obj.f1282c = (int) ((floor2 - Math.floor(d4)) - Math.floor(30.6001d * floor4));
            obj.f1280a = (int) ((floor3 + Math.floor((floor4 - 2.0d) / 12.0d)) - 4800.0d);
            obj.f1283d = ((d2 - Math.floor(d2 + 0.5d)) + 0.5d) * 24.0d;
        } catch (Throwable th) {
            throw th;
        }
        return obj;
    }

    public final String toString() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        double d2;
        double d3 = this.f1315f;
        StringBuilder sb = new StringBuilder();
        String str6 = "";
        if (d3 < 10.0d) {
            str = " ";
        } else {
            str = str6;
        }
        sb.append(str);
        int i2 = (int) d3;
        double d4 = (d3 - ((double) i2)) * 60.0d;
        StringBuilder b3 = f.b(com.google.common.math.a.i(sb, i2, ":"));
        if (d4 < 10.0d) {
            str2 = "0";
        } else {
            str2 = str6;
        }
        b3.append(str2);
        int i3 = (int) d4;
        double d5 = (d4 - ((double) i3)) * 60.0d;
        StringBuilder b4 = f.b(com.google.common.math.a.i(b3, i3, ":"));
        if (d5 < 10.0d) {
            str3 = "0";
        } else {
            str3 = str6;
        }
        b4.append(str3);
        b4.append(d5);
        String sb2 = b4.toString();
        StringBuilder sb3 = new StringBuilder("(YYYY/MM/DD) ");
        sb3.append(this.f1312c);
        sb3.append("/");
        if (this.f1313d < 10) {
            str4 = "0";
        } else {
            str4 = str6;
        }
        sb3.append(str4);
        sb3.append(this.f1313d);
        sb3.append("/");
        if (this.f1314e < 10) {
            str6 = "0";
        }
        sb3.append(str6);
        sb3.append(this.f1314e);
        sb3.append(", ");
        sb3.append(sb2);
        sb3.append("h ");
        if (this.f1311b) {
            str5 = "(greg)";
        } else {
            str5 = "(jul)";
        }
        sb3.append(str5);
        sb3.append("\nJul. Day: ");
        sb3.append(this.f1310a);
        sb3.append("; DeltaT: ");
        if (this.f1316h) {
            d2 = this.g;
        } else {
            d2 = b(this.f1310a);
            this.g = d2;
            this.f1316h = true;
        }
        sb3.append(d2);
        return sb3.toString();
    }

    public l(double d2) {
        boolean z2 = false;
        z2 = 2299160.5d <= d2 ? true : z2;
        this.f1310a = d2;
        this.f1311b = z2;
        f l2 = l(d2, z2);
        this.f1312c = l2.f1280a;
        this.f1313d = l2.f1281b;
        this.f1314e = l2.f1282c;
        this.f1315f = l2.f1283d;
    }

    public l(int i2, int i3, int i4, double d2) {
        f l2 = l(2299160.5d, true);
        int i5 = l2.f1280a;
        boolean z2 = i5 <= i2 && (i5 != i2 || l2.f1281b <= i3) && !(i5 == i2 && l2.f1281b == i3 && l2.f1282c > i4);
        this.f1312c = i2;
        this.f1313d = i3;
        this.f1314e = i4;
        this.f1315f = d2;
        this.f1311b = z2;
        this.f1310a = k(i2, i3, i4, d2, z2);
    }
}
