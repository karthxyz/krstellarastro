package H0;

import A0.o;
import C0.m;
import I0.l;
import android.content.Context;
import java.util.Objects;

public final class O1 {

    /* renamed from: a  reason: collision with root package name */
    public final m f552a;

    /* renamed from: b  reason: collision with root package name */
    public final C0003b f553b;

    /* renamed from: c  reason: collision with root package name */
    public final Context f554c;

    /* renamed from: d  reason: collision with root package name */
    public double f555d;

    /* renamed from: e  reason: collision with root package name */
    public double f556e;

    public O1(Context context) {
        this.f552a = new m(context);
        this.f553b = new C0003b(context);
        this.f554c = context;
    }

    public final double a(l lVar, double d2, double d3, double d4, double d5) {
        double d6;
        l lVar2 = lVar;
        if (this.f555d == 0.0d) {
            H h2 = new H(this.f554c, lVar, d2, d3, d4, d5);
            this.f556e = h2.o();
            double R2 = h2.R();
            int i2 = (int) R2;
            double d7 = (R2 - ((double) i2)) * 60.0d;
            int i3 = (int) d7;
            int i4 = lVar2.f1314e;
            int i5 = lVar2.f1313d;
            int i6 = lVar2.f1312c;
            o oVar = new o(this.f554c, i4, i5, i6, i2, i3, ((int) (d7 - ((double) i3))) * 60, d2, d3, d4, d5);
            oVar.b();
            double[] dArr = ((N1) oVar.f27e).f538c;
            Objects.requireNonNull(this.f553b);
            this.f555d = dArr[0];
        }
        this.f552a.getClass();
        double d8 = this.f555d;
        double I02 = (m.I0((this.f556e * 60.0d) / 15.0d, 12) * 30.0d) + d8;
        int i7 = ((int) (d8 / 30.0d)) % 3;
        if (i7 == 1) {
            d6 = 240.0d;
        } else {
            if (i7 == 2) {
                d6 = 120.0d;
            }
            return m.I0(I02, 360);
        }
        I02 += d6;
        return m.I0(I02, 360);
    }

    public final int b(int i2, double d2, double d3) {
        double[] c3 = c(d3, d2);
        double d4 = c3[0];
        this.f552a.getClass();
        int J02 = m.J0(m.e0(d4), 9);
        C0003b bVar = this.f553b;
        int[] iArr = bVar.f713E;
        if (i2 == iArr[J02]) {
            return 0;
        }
        if (i2 == iArr[m.J0(J02 + 5, 9)]) {
            return 1;
        }
        if (i2 == bVar.f719c[(int) (c3[0] / 30.0d)]) {
            return 2;
        }
        return 3;
    }

    public final double[] c(double d2, double d3) {
        this.f552a.getClass();
        double I02 = m.I0((((d2 + d3) * 60.0d) + 5600.0d) / 60.0d, 360);
        return new double[]{I02, m.I0(((I02 * 60.0d) + 11200.0d) / 60.0d, 360)};
    }
}
