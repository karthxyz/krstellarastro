package B;

public final class r {

    /* renamed from: k  reason: collision with root package name */
    public static final r f67k;

    /* renamed from: a  reason: collision with root package name */
    public final float f68a;

    /* renamed from: b  reason: collision with root package name */
    public final float f69b;

    /* renamed from: c  reason: collision with root package name */
    public final float f70c;

    /* renamed from: d  reason: collision with root package name */
    public final float f71d;

    /* renamed from: e  reason: collision with root package name */
    public final float f72e;

    /* renamed from: f  reason: collision with root package name */
    public final float f73f;
    public final float[] g;

    /* renamed from: h  reason: collision with root package name */
    public final float f74h;

    /* renamed from: i  reason: collision with root package name */
    public final float f75i;

    /* renamed from: j  reason: collision with root package name */
    public final float f76j;

    static {
        float f2;
        float[] fArr = b.f37c;
        float j2 = (float) ((((double) b.j()) * 63.66197723675813d) / 100.0d);
        float[][] fArr2 = b.f35a;
        float f3 = fArr[0];
        float[] fArr3 = fArr2[0];
        float f4 = fArr[1];
        float f5 = (fArr3[1] * f4) + (fArr3[0] * f3);
        float f6 = fArr[2];
        float f7 = (fArr3[2] * f6) + f5;
        float[] fArr4 = fArr2[1];
        float f8 = (fArr4[2] * f6) + (fArr4[1] * f4) + (fArr4[0] * f3);
        float[] fArr5 = fArr2[2];
        float f9 = (f6 * fArr5[2]) + (f4 * fArr5[1]) + (f3 * fArr5[0]);
        if (((double) 1.0f) >= 0.9d) {
            f2 = 0.69f;
        } else {
            f2 = 0.655f;
        }
        float f10 = f2;
        float exp = (1.0f - (((float) Math.exp((double) (((-j2) - 42.0f) / 92.0f))) * 0.2777778f)) * 1.0f;
        double d2 = (double) exp;
        if (d2 > 1.0d) {
            exp = 1.0f;
        } else if (d2 < 0.0d) {
            exp = 0.0f;
        }
        float[] fArr6 = {(((100.0f / f7) * exp) + 1.0f) - exp, (((100.0f / f8) * exp) + 1.0f) - exp, (((100.0f / f9) * exp) + 1.0f) - exp};
        float f11 = 1.0f / ((5.0f * j2) + 1.0f);
        float f12 = f11 * f11 * f11 * f11;
        float f13 = 1.0f - f12;
        float cbrt = (0.1f * f13 * f13 * ((float) Math.cbrt(((double) j2) * 5.0d))) + (f12 * j2);
        float j3 = b.j() / fArr[1];
        double d3 = (double) j3;
        float sqrt = ((float) Math.sqrt(d3)) + 1.48f;
        float pow = 0.725f / ((float) Math.pow(d3, 0.2d));
        float[] fArr7 = {(float) Math.pow(((double) ((fArr6[0] * cbrt) * f7)) / 100.0d, 0.42d), (float) Math.pow(((double) ((fArr6[1] * cbrt) * f8)) / 100.0d, 0.42d), (float) Math.pow(((double) ((fArr6[2] * cbrt) * f9)) / 100.0d, 0.42d)};
        float f14 = fArr7[0];
        float f15 = (f14 * 400.0f) / (f14 + 27.13f);
        float f16 = fArr7[1];
        float f17 = (f16 * 400.0f) / (f16 + 27.13f);
        float f18 = fArr7[2];
        float[] fArr8 = {f15, f17, (400.0f * f18) / (f18 + 27.13f)};
        f67k = new r(j3, ((fArr8[2] * 0.05f) + (fArr8[0] * 2.0f) + fArr8[1]) * pow, pow, pow, f10, 1.0f, fArr6, cbrt, (float) Math.pow((double) cbrt, 0.25d), sqrt);
    }

    public r(float f2, float f3, float f4, float f5, float f6, float f7, float[] fArr, float f8, float f9, float f10) {
        this.f73f = f2;
        this.f68a = f3;
        this.f69b = f4;
        this.f70c = f5;
        this.f71d = f6;
        this.f72e = f7;
        this.g = fArr;
        this.f74h = f8;
        this.f75i = f9;
        this.f76j = f10;
    }
}
