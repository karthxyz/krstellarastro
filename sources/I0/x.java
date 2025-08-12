package I0;

public abstract class x {

    /* renamed from: a  reason: collision with root package name */
    public r f1644a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f1645b = false;

    public abstract double a(double d2);

    public boolean b(double d2, double d3) {
        if (d3 == d2) {
            return true;
        }
        return false;
    }

    public boolean c(double d2, double d3, double d4, boolean z2, boolean z3) {
        if ((!z2 || d4 > d2 || z3) && ((z2 || d4 < d2 || !z3) && (!this.f1645b || ((d2 >= d3 || d4 <= 324.0d || d3 >= 20.0d || z3) && ((d2 <= d3 || d4 >= 20.0d || d3 <= 324.0d || !z3) && ((d2 <= d4 || d4 <= 324.0d || d3 >= 20.0d || z3) && (d2 >= d4 || d4 >= 20.0d || d3 <= 324.0d || !z3))))))) {
            return false;
        }
        return true;
    }

    public abstract double d(double d2);

    public abstract double e();

    public abstract double f();

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0046, code lost:
        if (r14 >= 0) goto L_0x0048;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x005b, code lost:
        if (r14 <= 0) goto L_0x0048;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:?, code lost:
        return r5 + r7;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public double g(double r5, double r7, double r9, double r11, double r13, boolean r15) {
        /*
            r4 = this;
            boolean r0 = r4.f1645b
            if (r0 == 0) goto L_0x002d
            double r0 = r7 - r9
            r2 = 4645040803167600640(0x4076800000000000, double:360.0)
            double r2 = r2 - r7
            double r2 = r2 + r9
            double r7 = java.lang.Math.min(r0, r2)
            double r9 = java.lang.Math.abs(r13)
            double r7 = r7 / r9
            double r9 = java.lang.Math.min(r0, r2)
            double r11 = java.lang.Math.abs(r11)
            double r9 = r9 / r11
            if (r15 == 0) goto L_0x0027
            double r7 = java.lang.Math.min(r7, r9)
            double r5 = r5 - r7
            goto L_0x005e
        L_0x0027:
            double r7 = java.lang.Math.min(r7, r9)
            double r5 = r5 + r7
            goto L_0x005e
        L_0x002d:
            double r9 = r9 - r7
            double r7 = r9 / r13
            double r9 = r9 / r11
            java.lang.String r11 = "No transit in ephemeris time range."
            r12 = 0
            if (r15 == 0) goto L_0x004c
            int r14 = (r7 > r12 ? 1 : (r7 == r12 ? 0 : -1))
            if (r14 < 0) goto L_0x0046
            int r12 = (r9 > r12 ? 1 : (r9 == r12 ? 0 : -1))
            if (r12 >= 0) goto L_0x0040
            goto L_0x0046
        L_0x0040:
            I0.t r5 = new I0.t
            r5.<init>(r11)
            throw r5
        L_0x0046:
            if (r14 < 0) goto L_0x004a
        L_0x0048:
            double r5 = r5 + r9
            goto L_0x005e
        L_0x004a:
            double r5 = r5 + r7
            goto L_0x005e
        L_0x004c:
            int r14 = (r7 > r12 ? 1 : (r7 == r12 ? 0 : -1))
            if (r14 > 0) goto L_0x005b
            int r12 = (r9 > r12 ? 1 : (r9 == r12 ? 0 : -1))
            if (r12 <= 0) goto L_0x0055
            goto L_0x005b
        L_0x0055:
            I0.t r5 = new I0.t
            r5.<init>(r11)
            throw r5
        L_0x005b:
            if (r14 > 0) goto L_0x004a
            goto L_0x0048
        L_0x005e:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: I0.x.g(double, double, double, double, double, boolean):double");
    }

    public abstract double h();

    public abstract double i();

    public abstract double j(double d2);

    public double k(double d2, boolean z2) {
        return d2;
    }
}
