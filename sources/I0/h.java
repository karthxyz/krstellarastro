package I0;

import java.lang.reflect.Array;

public final class h {

    /* renamed from: a  reason: collision with root package name */
    public double f1285a;

    /* renamed from: b  reason: collision with root package name */
    public final double[] f1286b = new double[2];

    /* renamed from: c  reason: collision with root package name */
    public double f1287c;

    /* renamed from: d  reason: collision with root package name */
    public double f1288d;

    /* renamed from: e  reason: collision with root package name */
    public final double[][] f1289e;

    public h() {
        int[] iArr = new int[2];
        iArr[1] = 3;
        iArr[0] = 3;
        this.f1289e = (double[][]) Array.newInstance(Double.TYPE, iArr);
    }

    public final void a() {
        this.f1285a = 0.0d;
        this.f1287c = 0.0d;
        this.f1288d = 0.0d;
        int i2 = 0;
        while (true) {
            double[] dArr = this.f1286b;
            if (i2 >= dArr.length) {
                break;
            }
            dArr[i2] = 0.0d;
            i2++;
        }
        int i3 = 0;
        while (true) {
            double[][] dArr2 = this.f1289e;
            if (i3 < dArr2.length) {
                int i4 = 0;
                while (true) {
                    double[] dArr3 = dArr2[i3];
                    if (i4 >= dArr3.length) {
                        break;
                    }
                    dArr3[i4] = 0.0d;
                    i4++;
                }
                i3++;
            } else {
                return;
            }
        }
    }
}
