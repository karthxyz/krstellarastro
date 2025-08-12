package androidx.dynamicanimation.animation;

public final class i {

    /* renamed from: a  reason: collision with root package name */
    public double f3078a;

    /* renamed from: b  reason: collision with root package name */
    public double f3079b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f3080c;

    /* renamed from: d  reason: collision with root package name */
    public double f3081d;

    /* renamed from: e  reason: collision with root package name */
    public double f3082e;

    /* renamed from: f  reason: collision with root package name */
    public double f3083f;
    public double g;

    /* renamed from: h  reason: collision with root package name */
    public double f3084h;

    /* renamed from: i  reason: collision with root package name */
    public double f3085i;

    /* renamed from: j  reason: collision with root package name */
    public final d f3086j;

    /* JADX WARNING: type inference failed for: r0v5, types: [androidx.dynamicanimation.animation.d, java.lang.Object] */
    public i() {
        this.f3078a = Math.sqrt(1500.0d);
        this.f3079b = 0.5d;
        this.f3080c = false;
        this.f3085i = Double.MAX_VALUE;
        this.f3086j = new Object();
    }

    public final d a(double d2, double d3, long j2) {
        double d4;
        double d5;
        if (!this.f3080c) {
            if (this.f3085i != Double.MAX_VALUE) {
                double d6 = this.f3079b;
                if (d6 > 1.0d) {
                    double d7 = this.f3078a;
                    this.f3083f = (Math.sqrt((d6 * d6) - 1.0d) * d7) + ((-d6) * d7);
                    double d8 = this.f3079b;
                    double d9 = this.f3078a;
                    this.g = ((-d8) * d9) - (Math.sqrt((d8 * d8) - 1.0d) * d9);
                } else if (d6 >= 0.0d && d6 < 1.0d) {
                    this.f3084h = Math.sqrt(1.0d - (d6 * d6)) * this.f3078a;
                }
                this.f3080c = true;
            } else {
                throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
            }
        }
        double d10 = ((double) j2) / 1000.0d;
        double d11 = d2 - this.f3085i;
        double d12 = this.f3079b;
        if (d12 > 1.0d) {
            double d13 = this.g;
            double d14 = this.f3083f;
            double d15 = d11 - (((d13 * d11) - d3) / (d13 - d14));
            double d16 = ((d11 * d13) - d3) / (d13 - d14);
            d4 = (Math.pow(2.718281828459045d, this.f3083f * d10) * d16) + (Math.pow(2.718281828459045d, d13 * d10) * d15);
            double d17 = this.g;
            double pow = Math.pow(2.718281828459045d, d17 * d10) * d15 * d17;
            double d18 = this.f3083f;
            d5 = (Math.pow(2.718281828459045d, d18 * d10) * d16 * d18) + pow;
        } else if (d12 == 1.0d) {
            double d19 = this.f3078a;
            double d20 = (d19 * d11) + d3;
            double d21 = (d20 * d10) + d11;
            double pow2 = Math.pow(2.718281828459045d, (-d19) * d10) * d21;
            double pow3 = Math.pow(2.718281828459045d, (-this.f3078a) * d10) * d21;
            double d22 = this.f3078a;
            d5 = (Math.pow(2.718281828459045d, (-d22) * d10) * d20) + (pow3 * (-d22));
            d4 = pow2;
        } else {
            double d23 = 1.0d / this.f3084h;
            double d24 = this.f3078a;
            double d25 = ((d12 * d24 * d11) + d3) * d23;
            double sin = ((Math.sin(this.f3084h * d10) * d25) + (Math.cos(this.f3084h * d10) * d11)) * Math.pow(2.718281828459045d, (-d12) * d24 * d10);
            double d26 = this.f3078a;
            double d27 = this.f3079b;
            double d28 = (-d26) * sin * d27;
            double pow4 = Math.pow(2.718281828459045d, (-d27) * d26 * d10);
            double d29 = this.f3084h;
            double d30 = sin;
            double d31 = (-d29) * d11;
            double d32 = this.f3084h;
            d5 = (((Math.cos(d32 * d10) * d25 * d32) + (Math.sin(d29 * d10) * d31)) * pow4) + d28;
            d4 = d30;
        }
        d dVar = this.f3086j;
        dVar.f3058a = (float) (d4 + this.f3085i);
        dVar.f3059b = (float) d5;
        return dVar;
    }

    /* JADX WARNING: type inference failed for: r0v4, types: [androidx.dynamicanimation.animation.d, java.lang.Object] */
    public i(float f2) {
        this.f3078a = Math.sqrt(1500.0d);
        this.f3079b = 0.5d;
        this.f3080c = false;
        this.f3086j = new Object();
        this.f3085i = (double) f2;
    }
}
