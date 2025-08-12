package I0;

public final class m {

    /* renamed from: a  reason: collision with root package name */
    public r f1317a;

    /* renamed from: b  reason: collision with root package name */
    public s f1318b;

    static {
        o.a();
    }

    public static void a(double d2, double d3, double d4, double d5, b bVar, b bVar2) {
        double d6 = (d4 - d2) / 2.0d;
        double d7 = ((d4 + d2) / 2.0d) - d3;
        bVar.f1251a = ((((-d6) / 2.0d) / d7) - 1.0d) * d5;
        bVar2.f1251a = ((((d7 * 4.0d) * d3) - (d6 * d6)) / 4.0d) / d7;
    }

    public final void b(double d2, double[] dArr, double[] dArr2, double[] dArr3) {
        double d3;
        double d4;
        double[] dArr4 = new double[6];
        double[] dArr5 = new double[3];
        int i2 = 0;
        double g = s.g((this.f1318b.k(d2) * 15.0d) + dArr[0]);
        for (int i3 = 0; i3 < 2; i3++) {
            dArr5[i3] = dArr2[i3];
        }
        dArr5[2] = 1.0d;
        dArr4[0] = s.g(s.g(dArr5[0] - g) - 90.0d);
        dArr4[1] = dArr5[1];
        dArr4[2] = 1.0d;
        this.f1318b.getClass();
        s.f(dArr4, 90.0d - dArr[1], dArr4);
        double g2 = s.g(dArr4[0] + 90.0d);
        dArr4[0] = g2;
        dArr3[0] = 360.0d - g2;
        dArr3[1] = dArr4[1];
        double pow = Math.pow(1.0d - ((dArr[2] * 0.0065d) / 288.0d), 5.255d) * 1013.25d;
        double d5 = dArr4[1];
        double sqrt = Math.sqrt(1.0d - (((20.521008403361343d * pow) / 273.16d) / 273.16d)) * Math.acos(1.0d / ((dArr[2] / 6378136.6d) + 1.0d)) * -57.29577951308232d;
        if (d5 > 90.0d) {
            d5 = 180.0d - d5;
        }
        if (d5 >= -10.0d) {
            double d6 = d5;
            double d7 = 0.0d;
            double d8 = 0.0d;
            while (i2 < 5) {
                if (d6 > 17.904104638432d) {
                    d3 = 0.97d / Math.tan(0.0174532925199433d * d6);
                } else {
                    d3 = (((0.004d * d6) * d6) + ((4.23d * d6) + 34.46d)) / (((0.0845d * d6) * d6) + ((0.505d * d6) + 1.0d));
                }
                double d9 = ((((pow - 80.0d) / 930.0d) / ((((d3 + 39.0d) * 8.0E-5d) * -10.0d) + 1.0d)) * d3) / 60.0d;
                double d10 = d6 - d8;
                double d11 = (d9 - d7) - d10;
                if (d10 == 0.0d || d11 == 0.0d) {
                    d4 = d5 + d9;
                } else {
                    d4 = d6 - ((((d5 + d9) - d6) * d10) / d11);
                }
                i2++;
                d8 = d6;
                d6 = d4;
                d7 = d9;
            }
            double d12 = d5 + d7;
            if (d12 >= sqrt) {
                d5 = d12;
            }
        }
        dArr3[2] = d5;
    }

    public final void c(double d2, double[] dArr, double[] dArr2, double[] dArr3) {
        double[] dArr4 = new double[3];
        double d3 = dArr[0];
        double d4 = dArr[1];
        double g = s.g((this.f1318b.k(d2) * 15.0d) + d3);
        for (int i2 = 0; i2 < 2; i2++) {
            dArr4[i2] = dArr2[i2];
        }
        dArr4[2] = 1.0d;
        double d5 = 360.0d - dArr4[0];
        dArr4[0] = d5;
        dArr4[0] = s.g(d5 - 90.0d);
        this.f1318b.getClass();
        s.f(dArr4, d4 - 90.0d, dArr4);
        double g2 = s.g(dArr4[0] + g + 90.0d);
        dArr4[0] = g2;
        dArr3[0] = g2;
        dArr3[1] = dArr4[1];
    }
}
