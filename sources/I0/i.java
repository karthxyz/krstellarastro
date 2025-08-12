package I0;

public final class i {

    /* renamed from: a  reason: collision with root package name */
    public final double[] f1290a = new double[6];

    /* renamed from: b  reason: collision with root package name */
    public final double[] f1291b = new double[24];

    /* renamed from: c  reason: collision with root package name */
    public double f1292c = 0.0d;

    /* renamed from: d  reason: collision with root package name */
    public int f1293d;

    /* renamed from: e  reason: collision with root package name */
    public int f1294e;

    public i() {
        this.f1293d = 0;
        this.f1294e = 0;
        int i2 = 0;
        while (true) {
            double[] dArr = this.f1290a;
            if (i2 >= dArr.length) {
                break;
            }
            dArr[i2] = 0.0d;
            i2++;
        }
        for (int i3 = 0; i3 < this.f1290a.length; i3++) {
            this.f1291b[i3] = 0.0d;
        }
    }

    public final void a() {
        this.f1292c = 0.0d;
        int i2 = 0;
        this.f1293d = 0;
        this.f1294e = 0;
        int i3 = 0;
        while (true) {
            double[] dArr = this.f1290a;
            if (i3 >= dArr.length) {
                break;
            }
            dArr[i3] = 0.0d;
            i3++;
        }
        while (true) {
            double[] dArr2 = this.f1291b;
            if (i2 < dArr2.length) {
                dArr2[i2] = 0.0d;
                i2++;
            } else {
                return;
            }
        }
    }
}
