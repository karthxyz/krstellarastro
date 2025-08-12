package H0;

import A.a;
import A0.o;
import C0.i;
import C0.m;
import C0.s;
import I0.l;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextPaint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import androidx.fragment.app.Fragment;
import com.guruvashishta.brahmaved.R;
import java.util.Objects;

public class L0 extends Fragment {

    /* renamed from: c  reason: collision with root package name */
    public m f497c;

    /* renamed from: d  reason: collision with root package name */
    public C0003b f498d;

    /* renamed from: f  reason: collision with root package name */
    public U0 f499f;
    public View g;

    /* renamed from: i  reason: collision with root package name */
    public Context f500i;

    /* renamed from: j  reason: collision with root package name */
    public int f501j;

    /* renamed from: o  reason: collision with root package name */
    public double f502o;

    /* JADX WARNING: type inference failed for: r13v4, types: [android.view.View, H0.t] */
    /* JADX WARNING: type inference failed for: r13v21, types: [H.i, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r4v7, types: [H.i, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r5v6, types: [H.i, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r5v8, types: [H.i, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r5v10, types: [H.i, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r5v12, types: [H.i, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r5v13, types: [H.i, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r5v15, types: [H.i, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r4v43, types: [H.i, java.lang.Object] */
    public final void f(boolean z2) {
        double d2;
        i iVar;
        int i2;
        double d3;
        int i3;
        int i4;
        LinearLayout linearLayout = (LinearLayout) this.g.findViewById(R.id.chart);
        linearLayout.removeAllViews();
        s sVar = new s(this.f500i);
        double d4 = ((o) this.f499f.f623m).d()[this.f501j];
        U0 u02 = this.f499f;
        if (u02.f615d != -1) {
            d4 = this.f502o;
            N1 n12 = (N1) ((o) u02.f623m).f27e;
            n12.f537b = d4;
            double[] dArr = n12.f538c;
            Objects.requireNonNull(this.f498d);
            dArr[9] = this.f502o;
        }
        int i5 = 0;
        if (z2) {
            int[] iArr = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
            iArr[9] = (int) (sVar.z(d4, 0) / 30.0d);
            int i6 = 0;
            for (int i7 = 9; i6 < i7; i7 = 9) {
                m mVar = this.f497c;
                int i8 = iArr[i7];
                o oVar = (o) this.f499f.f623m;
                double d5 = ((N1) oVar.f27e).f538c[i6];
                int i9 = 12;
                double[] dArr2 = new double[12];
                System.arraycopy(new s((Context) oVar.f24b).A(oVar.e(), i5), i5, dArr2, i5, 12);
                char c3 = 11;
                ((m) oVar.f28f).getClass();
                double I02 = m.I0(d5 - dArr2[11], 360);
                int i10 = 0;
                while (true) {
                    if (i10 >= i9) {
                        d3 = d4;
                        i3 = i9;
                        i4 = 11;
                        break;
                    }
                    d3 = d4;
                    if (m.I0(dArr2[i10] - dArr2[c3], 360) > I02) {
                        i4 = i10;
                        i3 = 12;
                        break;
                    }
                    i10++;
                    d4 = d3;
                    c3 = 11;
                    i9 = 12;
                }
                iArr[i6] = a.j(i8, i4, mVar, i3);
                i6++;
                d4 = d3;
                i5 = 0;
            }
            d2 = d4;
            iVar = new i(this.f500i, ((N1) ((o) this.f499f.f623m).f27e).g, iArr, getResources().getStringArray(R.array.planets), ((N1) ((o) this.f499f.f623m).f27e).f538c);
        } else {
            d2 = d4;
            m mVar2 = this.f497c;
            double[] A2 = sVar.A(((N1) ((o) this.f499f.f623m).f27e).f538c, 0);
            mVar2.getClass();
            int[] i02 = m.i0(A2);
            iVar = new i(this.f500i, ((N1) ((o) this.f499f.f623m).f27e).g, i02, getResources().getStringArray(R.array.planets), sVar.A(((N1) ((o) this.f499f.f623m).f27e).f538c, 0));
        }
        Context context = this.f500i;
        new m(context);
        new C0003b(context);
        String[] d6 = C0019g0.d(iVar.k());
        Objects.requireNonNull(this.f498d);
        String[] d7 = C0019g0.d(iVar.h(9));
        Objects.requireNonNull(this.f498d);
        String[] d8 = C0019g0.d(iVar.h(0));
        Objects.requireNonNull(this.f498d);
        String[] d9 = C0019g0.d(iVar.h(1));
        Objects.requireNonNull(this.f498d);
        String[] d10 = C0019g0.d(iVar.h(2));
        Objects.requireNonNull(this.f498d);
        String[] d11 = C0019g0.d(iVar.h(3));
        Objects.requireNonNull(this.f498d);
        String[] d12 = C0019g0.d(iVar.h(4));
        Objects.requireNonNull(this.f498d);
        String[] d13 = C0019g0.d(iVar.h(5));
        Objects.requireNonNull(this.f498d);
        String[] d14 = C0019g0.d(iVar.h(6));
        Context context2 = this.f500i;
        ? view = new View(context2);
        C0003b bVar = new C0003b(context2);
        view.f1083f = bVar;
        view.g = new m(context2);
        C0053s sVar2 = new C0053s(view);
        view.f1081c = sVar2;
        LinearLayout linearLayout2 = linearLayout;
        view.f1084i = "SUMMARY";
        Paint paint = new Paint();
        sVar2.f1062i = paint;
        View view2 = view;
        paint.setColor(sVar2.f1055a);
        sVar2.f1062i.setStyle(Paint.Style.STROKE);
        sVar2.f1062i.setStrokeWidth(sVar2.f1059e);
        sVar2.f1062i.setAntiAlias(true);
        Paint paint2 = new Paint();
        sVar2.f1063j = paint2;
        paint2.setColor(sVar2.f1056b);
        sVar2.f1063j.setStyle(Paint.Style.FILL);
        sVar2.f1063j.setAlpha(50);
        TextPaint textPaint = new TextPaint();
        sVar2.f1064k = textPaint;
        textPaint.setColor(context2.getResources().getColor(R.color.BloodRed));
        TextPaint textPaint2 = sVar2.f1064k;
        Paint.Style style = Paint.Style.FILL_AND_STROKE;
        textPaint2.setStyle(style);
        sVar2.f1064k.setTextSize(sVar2.f1060f);
        sVar2.f1064k.setAntiAlias(true);
        TextPaint textPaint3 = sVar2.f1064k;
        Typeface typeface = Typeface.SANS_SERIF;
        textPaint3.setTypeface(typeface);
        TextPaint textPaint4 = new TextPaint();
        sVar2.f1065l = textPaint4;
        String[] strArr = d14;
        textPaint4.setColor(sVar2.g);
        sVar2.f1065l.setStyle(style);
        sVar2.f1065l.setTextSize(sVar2.f1061h);
        sVar2.f1065l.setFakeBoldText(true);
        sVar2.f1065l.setAntiAlias(true);
        sVar2.f1065l.setTypeface(typeface);
        TextPaint textPaint5 = new TextPaint();
        sVar2.f1066m = textPaint5;
        textPaint5.setColor(-16777216);
        sVar2.f1066m.setFakeBoldText(true);
        sVar2.f1066m.setTextSize((float) bVar.f732r);
        sVar2.f1066m.setAntiAlias(true);
        sVar2.f1066m.setTypeface(typeface);
        int z3 = (int) (sVar.z(d2, 0) / 30.0d);
        ? obj = new Object();
        sVar2.n = obj;
        String[] strArr2 = new String[12];
        obj.f318b = strArr2;
        System.arraycopy(d6, 0, strArr2, 0, 12);
        sVar2.n.f317a = z3;
        ? obj2 = new Object();
        sVar2.f1074v = obj2;
        String[] strArr3 = new String[12];
        obj2.f318b = strArr3;
        System.arraycopy(d7, 0, strArr3, 0, 12);
        C0053s sVar3 = sVar2;
        sVar3.f1074v.f317a = z3;
        double[] dArr3 = ((N1) ((o) this.f499f.f623m).f27e).f538c;
        Objects.requireNonNull(this.f498d);
        int z4 = (int) (sVar.z(dArr3[0], 0) / 30.0d);
        ? obj3 = new Object();
        sVar3.f1067o = obj3;
        String[] strArr4 = new String[12];
        obj3.f318b = strArr4;
        System.arraycopy(d8, 0, strArr4, 0, 12);
        sVar3.f1067o.f317a = z4;
        double[] dArr4 = ((N1) ((o) this.f499f.f623m).f27e).f538c;
        Objects.requireNonNull(this.f498d);
        ? obj4 = new Object();
        sVar3.f1068p = obj4;
        String[] strArr5 = new String[12];
        obj4.f318b = strArr5;
        System.arraycopy(d9, 0, strArr5, 0, 12);
        sVar3.f1068p.f317a = (int) (sVar.z(dArr4[1], 0) / 30.0d);
        double[] dArr5 = ((N1) ((o) this.f499f.f623m).f27e).f538c;
        Objects.requireNonNull(this.f498d);
        ? obj5 = new Object();
        sVar3.f1069q = obj5;
        String[] strArr6 = new String[12];
        obj5.f318b = strArr6;
        System.arraycopy(d10, 0, strArr6, 0, 12);
        sVar3.f1069q.f317a = (int) (sVar.z(dArr5[2], 0) / 30.0d);
        double[] dArr6 = ((N1) ((o) this.f499f.f623m).f27e).f538c;
        Objects.requireNonNull(this.f498d);
        ? obj6 = new Object();
        sVar3.f1070r = obj6;
        String[] strArr7 = new String[12];
        obj6.f318b = strArr7;
        System.arraycopy(d11, 0, strArr7, 0, 12);
        sVar3.f1070r.f317a = (int) (sVar.z(dArr6[3], 0) / 30.0d);
        double[] dArr7 = ((N1) ((o) this.f499f.f623m).f27e).f538c;
        Objects.requireNonNull(this.f498d);
        ? obj7 = new Object();
        sVar3.f1071s = obj7;
        String[] strArr8 = new String[12];
        obj7.f318b = strArr8;
        System.arraycopy(d12, 0, strArr8, 0, 12);
        sVar3.f1071s.f317a = (int) (sVar.z(dArr7[4], 0) / 30.0d);
        double[] dArr8 = ((N1) ((o) this.f499f.f623m).f27e).f538c;
        Objects.requireNonNull(this.f498d);
        ? obj8 = new Object();
        sVar3.f1072t = obj8;
        String[] strArr9 = new String[12];
        obj8.f318b = strArr9;
        System.arraycopy(d13, 0, strArr9, 0, 12);
        sVar3.f1072t.f317a = (int) (sVar.z(dArr8[5], 0) / 30.0d);
        double[] dArr9 = ((N1) ((o) this.f499f.f623m).f27e).f538c;
        Objects.requireNonNull(this.f498d);
        int z5 = (int) (sVar.z(dArr9[6], 0) / 30.0d);
        ? obj9 = new Object();
        sVar3.f1073u = obj9;
        String[] strArr10 = new String[12];
        obj9.f318b = strArr10;
        System.arraycopy(strArr, 0, strArr10, 0, 12);
        sVar3.f1073u.f317a = z5;
        View view3 = view2;
        view3.draw(new Canvas(Bitmap.createBitmap(10, 10, Bitmap.Config.ARGB_8888)));
        double k02 = (double) ((this.f497c.k0() * 5) / 3);
        int d02 = this.f497c.d0("CHART_STYLE");
        if (d02 == 1 || d02 == 2) {
            m mVar3 = this.f497c;
            i2 = this.f498d.f732r;
            mVar3.getClass();
        } else {
            i2 = 0;
        }
        linearLayout2.addView(view3, this.f497c.k0(), ((int) k02) + i2);
    }

    /* JADX WARNING: type inference failed for: r5v2, types: [java.lang.Object, H0.U0] */
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f497c = new m(getContext());
        this.f498d = new C0003b(getContext());
        ? obj = new Object();
        this.f499f = obj;
        obj.f612a = getArguments().getInt("day");
        this.f499f.f613b = getArguments().getInt("month");
        this.f499f.f614c = getArguments().getInt("year");
        this.f499f.f616e = getArguments().getInt("hour");
        this.f499f.f617f = getArguments().getInt("minute");
        this.f499f.g = getArguments().getInt("second");
        this.f499f.f618h = getArguments().getDouble("placeLongitude");
        this.f499f.f619i = getArguments().getDouble("placeLatitude");
        this.f499f.f620j = getArguments().getDouble("timezone");
        this.f499f.f621k = getArguments().getDouble("dst");
        this.f499f.n = getArguments().getString("filename");
        this.f499f.f615d = getArguments().getInt("prashna");
        this.f501j = getArguments().getInt("rotation");
        String str = this.f499f.n;
        if (str == null || str.isEmpty()) {
            this.f499f.f622l = 0.0d;
        } else {
            U0 u02 = this.f499f;
            u02.f622l = this.f497c.P(u02.n);
        }
        if (this.f499f.f622l > 1.0d) {
            l lVar = new l();
            lVar.j(this.f499f.f622l);
            U0 u03 = this.f499f;
            u03.f612a = lVar.f1314e;
            u03.f613b = lVar.f1313d;
            u03.f614c = lVar.f1312c;
            double d2 = lVar.f1315f;
            int i2 = (int) d2;
            double d3 = (d2 - ((double) i2)) * 60.0d;
            int i3 = (int) d3;
            u03.f616e = i2;
            u03.f617f = i3;
            u03.g = (int) ((d3 - ((double) i3)) * 60.0d);
        }
        if (this.f499f.f615d != -1) {
            this.f502o = new double[]{0.0d, 0.777777778d, 3.0d, 3.666666667d, 4.777777778d, 5.555555556d, 7.555555556d, 9.333333333d, 11.44444445d, 13.33333335d, 15.55555556d, 16.22222225d, 17.33333335d, 18.11111115d, 20.11111115d, 21.88888889d, 24.0d, 25.88888889d, 26.66666667d, 27.33333335d, 28.44444445d, 29.22222225d, 30.0d, 31.22222225d, 33.0d, 35.11111115d, 37.00000001d, 37.77777778d, 40.0d, 41.11111115d, 41.88888889d, 43.88888889d, 45.66666667d, 47.77777778d, 49.66666667d, 50.44444445d, 52.66666667d, 53.33333335d, 54.11111115d, 56.11111115d, 57.88888889d, 60.0d, 61.88888889d, 62.66666667d, 64.88888889d, 65.55555556d, 66.66666667d, 68.66666667d, 70.44444445d, 72.55555556d, 74.44444445d, 75.22222225d, 77.44444445d, 78.11111115d, 79.22222225d, 80.0d, 81.77777778d, 83.88888889d, 85.77777778d, 86.55555556d, 88.7778d, 89.44444445d, 90.0d, 90.55555556d, 91.33333335d, 93.33333335d, 95.44444445d, 97.33333335d, 98.11111115d, 100.3333335d, 101.0d, 102.1111115d, 102.8888889d, 104.8888889d, 106.6666667d, 108.5558335d, 109.3333335d, 111.5555556d, 112.2222225d, 113.3333335d, 114.1111115d, 116.1111115d, 117.8888889d, 120.0d, 120.7777778d, 123.0d, 123.6666667d, 124.7777778d, 125.5555556d, 127.5555556d, 129.3333335d, 131.4444445d, 133.3333335d, 135.5555556d, 136.2222225d, 137.3333335d, 138.1111115d, 140.1111115d, 141.8888889d, 144.0d, 145.8888889d, 146.6666667d, 147.3333335d, 148.4444445d, 149.2222225d, 150.0d, 151.2222225d, 153.0d, 155.1111115d, 157.0d, 157.7777778d, 160.0d, 161.1111115d, 161.8888889d, 163.8888889d, 165.6666667d, 167.7777778d, 169.6666667d, 170.4444445d, 172.6666667d, 173.3333335d, 174.1111115d, 176.1111115d, 177.8888889d, 180.0d, 181.8888889d, 182.6666667d, 184.8888889d, 185.5555556d, 186.6666667d, 188.6666667d, 190.4444445d, 192.5555556d, 194.4444445d, 195.2222225d, 197.4444445d, 198.1111115d, 199.2222225d, 200.0d, 201.7777778d, 203.8888889d, 205.7777778d, 206.5555556d, 208.7777778d, 209.4444445d, 210.0d, 210.5555556d, 211.3333335d, 213.3333335d, 215.4444445d, 217.3333335d, 218.1111115d, 220.3333335d, 221.0d, 222.1111115d, 222.8888889d, 224.8888889d, 226.6666667d, 228.5555556d, 229.3333335d, 231.5555556d, 232.2222225d, 233.3333335d, 234.1111115d, 236.1111115d, 237.8888889d, 240.0d, 240.7777778d, 243.0d, 243.6666667d, 244.7777778d, 245.8888889d, 247.5555556d, 249.3333335d, 251.4444445d, 253.3333335d, 255.5555556d, 256.2222225d, 257.3333335d, 258.1111115d, 260.1111115d, 261.8888889d, 264.0d, 265.8888889d, 266.6666667d, 267.3333335d, 268.4444445d, 269.2222225d, 270.0d, 271.2222225d, 273.0d, 275.1111115d, 277.0d, 277.7777778d, 280.0d, 281.1111115d, 281.8888889d, 283.8888889d, 285.6666667d, 287.7777778d, 289.6666667d, 290.7777778d, 292.6666667d, 293.3333335d, 294.1111115d, 296.1111115d, 297.8888889d, 300.0d, 301.8888889d, 302.6666667d, 304.8888889d, 305.5555556d, 306.6722225d, 308.6666667d, 310.4444445d, 312.5555556d, 314.4444445d, 315.2222225d, 317.4444445d, 318.1111115d, 319.2222225d, 320.0d, 321.7777778d, 323.8888889d, 325.7777778d, 326.5555556d, 328.7777778d, 329.4444445d, 330.0d, 330.5555556d, 331.3333335d, 333.3333335d, 335.4444445d, 337.3333335d, 338.1111115d, 340.3333335d, 341.0d, 342.1111115d, 342.8888889d, 344.8888889d, 346.6666667d, 348.5555556d, 349.3333335d, 351.5555556d, 352.2222225d, 353.3333335d, 354.1111115d, 356.1111115d, 357.8888889d}[this.f499f.f615d - 1];
        }
        Context context = getContext();
        this.f500i = context;
        U0 u04 = this.f499f;
        u04.f623m = new o(context, u04.f612a, u04.f613b, u04.f614c, u04.f616e, u04.f617f, u04.g, u04.f618h, u04.f619i, u04.f620j, u04.f621k);
        ((o) this.f499f.f623m).b();
        View inflate = layoutInflater.inflate(R.layout.ashtakavarga, (ViewGroup) null);
        this.g = inflate;
        ((RadioGroup) inflate.findViewById(R.id.rashiBhava)).setOnCheckedChangeListener(new K0(this));
        f(false);
        return this.g;
    }

    public final void onResume() {
        boolean z2;
        super.onResume();
        if (((RadioGroup) this.g.findViewById(R.id.rashiBhava)).getCheckedRadioButtonId() == R.id.bhavaBased) {
            z2 = true;
        } else {
            z2 = false;
        }
        f(z2);
    }
}
