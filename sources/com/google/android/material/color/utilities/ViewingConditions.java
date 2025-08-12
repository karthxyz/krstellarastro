package com.google.android.material.color.utilities;

public final class ViewingConditions {
    public static final ViewingConditions DEFAULT = defaultWithBackgroundLstar(50.0d);
    private final double aw;

    /* renamed from: c  reason: collision with root package name */
    private final double f4211c;
    private final double fl;
    private final double flRoot;
    private final double n;
    private final double nbb;
    private final double nc;
    private final double ncb;
    private final double[] rgbD;

    /* renamed from: z  reason: collision with root package name */
    private final double f4212z;

    private ViewingConditions(double d2, double d3, double d4, double d5, double d6, double d7, double[] dArr, double d8, double d9, double d10) {
        this.n = d2;
        this.aw = d3;
        this.nbb = d4;
        this.ncb = d5;
        this.f4211c = d6;
        this.nc = d7;
        this.rgbD = dArr;
        this.fl = d8;
        this.flRoot = d9;
        this.f4212z = d10;
    }

    public static ViewingConditions defaultWithBackgroundLstar(double d2) {
        return make(ColorUtils.whitePointD65(), (ColorUtils.yFromLstar(50.0d) * 63.66197723675813d) / 100.0d, d2, 2.0d, false);
    }

    public static ViewingConditions make(double[] dArr, double d2, double d3, double d4, boolean z2) {
        double d5;
        double d6;
        double d7;
        double d8 = d2;
        double max = Math.max(0.1d, d3);
        double[][] dArr2 = Cam16.XYZ_TO_CAM16RGB;
        double d9 = dArr[0];
        double[] dArr3 = dArr2[0];
        double d10 = dArr[1];
        double d11 = dArr3[1] * d10;
        double d12 = dArr[2];
        double d13 = (dArr3[2] * d12) + d11 + (dArr3[0] * d9);
        double[] dArr4 = dArr2[1];
        double d14 = (dArr4[2] * d12) + (dArr4[1] * d10) + (dArr4[0] * d9);
        double[] dArr5 = dArr2[2];
        double d15 = (d12 * dArr5[2]) + (d10 * dArr5[1]) + (d9 * dArr5[0]);
        double d16 = (d4 / 10.0d) + 0.8d;
        if (d16 >= 0.9d) {
            d5 = (d16 - 0.9d) * 10.0d;
            d6 = 0.59d;
            d7 = 0.69d;
        } else {
            d5 = (d16 - 0.8d) * 10.0d;
            d6 = 0.525d;
            d7 = 0.59d;
        }
        double lerp = MathUtils.lerp(d6, d7, d5);
        double clampDouble = MathUtils.clampDouble(0.0d, 1.0d, z2 ? 1.0d : (1.0d - (Math.exp(((-d8) - 42.0d) / 92.0d) * 0.2777777777777778d)) * d16);
        double[] dArr6 = {(((100.0d / d13) * clampDouble) + 1.0d) - clampDouble, (((100.0d / d14) * clampDouble) + 1.0d) - clampDouble, (((100.0d / d15) * clampDouble) + 1.0d) - clampDouble};
        double d17 = 5.0d * d8;
        double d18 = 1.0d / (d17 + 1.0d);
        double d19 = d18 * d18 * d18 * d18;
        double d20 = 1.0d - d19;
        double cbrt = (Math.cbrt(d17) * 0.1d * d20 * d20) + (d19 * d8);
        double yFromLstar = ColorUtils.yFromLstar(max) / dArr[1];
        double d21 = yFromLstar;
        double sqrt = Math.sqrt(yFromLstar) + 1.48d;
        double pow = 0.725d / Math.pow(yFromLstar, 0.2d);
        double d22 = pow;
        double d23 = pow;
        double[] dArr7 = {Math.pow(((dArr6[0] * cbrt) * d13) / 100.0d, 0.42d), Math.pow(((dArr6[1] * cbrt) * d14) / 100.0d, 0.42d), Math.pow(((dArr6[2] * cbrt) * d15) / 100.0d, 0.42d)};
        double d24 = dArr7[0];
        double d25 = (d24 * 400.0d) / (d24 + 27.13d);
        double d26 = dArr7[1];
        double d27 = (d26 * 400.0d) / (d26 + 27.13d);
        double d28 = dArr7[2];
        double[] dArr8 = {d25, d27, (400.0d * d28) / (d28 + 27.13d)};
        return new ViewingConditions(d21, ((dArr8[2] * 0.05d) + (dArr8[0] * 2.0d) + dArr8[1]) * pow, d22, d23, lerp, d16, dArr6, cbrt, Math.pow(cbrt, 0.25d), sqrt);
    }

    public double getAw() {
        return this.aw;
    }

    public double getC() {
        return this.f4211c;
    }

    public double getFl() {
        return this.fl;
    }

    public double getFlRoot() {
        return this.flRoot;
    }

    public double getN() {
        return this.n;
    }

    public double getNbb() {
        return this.nbb;
    }

    public double getNc() {
        return this.nc;
    }

    public double getNcb() {
        return this.ncb;
    }

    public double[] getRgbD() {
        return this.rgbD;
    }

    public double getZ() {
        return this.f4212z;
    }
}
