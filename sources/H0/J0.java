package H0;

import A0.o;
import C0.m;
import I0.l;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import com.guruvashishta.brahmaved.R;
import java.lang.reflect.Array;
import java.util.Locale;

public class J0 extends Fragment {

    /* renamed from: c  reason: collision with root package name */
    public m f486c;

    /* renamed from: d  reason: collision with root package name */
    public H0 f487d;

    /* renamed from: f  reason: collision with root package name */
    public o f488f;

    /* JADX WARNING: type inference failed for: r3v1, types: [H0.H0, java.lang.Object] */
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        H0 h02;
        double d2;
        int i2;
        int i3;
        LinearLayout linearLayout;
        View view;
        int i4;
        View view2;
        LinearLayout linearLayout2;
        int i5;
        this.f486c = new m(getContext());
        ? obj = new Object();
        this.f487d = obj;
        obj.f443a = getArguments().getInt("day");
        this.f487d.f444b = getArguments().getInt("month");
        this.f487d.f445c = getArguments().getInt("year");
        this.f487d.f446d = getArguments().getInt("hour");
        this.f487d.f447e = getArguments().getInt("minute");
        this.f487d.f448f = getArguments().getInt("second");
        this.f487d.g = getArguments().getDouble("placeLongitude");
        this.f487d.f449h = getArguments().getDouble("placeLatitude");
        this.f487d.f450i = getArguments().getDouble("timezone");
        this.f487d.f451j = getArguments().getDouble("dst");
        this.f487d.f453l = getArguments().getString("filename");
        String str = this.f487d.f453l;
        if (str == null || str.isEmpty()) {
            h02 = this.f487d;
            d2 = 0.0d;
        } else {
            h02 = this.f487d;
            d2 = this.f486c.P(h02.f453l);
        }
        h02.f452k = d2;
        if (this.f487d.f452k > 1.0d) {
            l lVar = new l();
            lVar.j(this.f487d.f452k);
            H0 h03 = this.f487d;
            h03.f443a = lVar.f1314e;
            h03.f444b = lVar.f1313d;
            h03.f445c = lVar.f1312c;
            double d3 = lVar.f1315f;
            int i6 = (int) d3;
            double d4 = (d3 - ((double) i6)) * 60.0d;
            int i7 = (int) d4;
            h03.f446d = i6;
            h03.f447e = i7;
            h03.f448f = (int) ((d4 - ((double) i7)) * 60.0d);
        }
        Context context = getContext();
        H0 h04 = this.f487d;
        int i8 = h04.f443a;
        int i9 = h04.f444b;
        int i10 = h04.f445c;
        int i11 = h04.f446d;
        int i12 = h04.f447e;
        int i13 = h04.f448f;
        o oVar = new o(context, i8, i9, i10, i11, i12, i13, h04.g, h04.f449h, h04.f450i, h04.f451j);
        this.f488f = oVar;
        oVar.b();
        this.f488f.k();
        View inflate = getLayoutInflater().inflate(R.layout.chart_table_holder, (ViewGroup) null);
        LinearLayout linearLayout3 = (LinearLayout) inflate.findViewById(R.id.chart);
        linearLayout3.removeAllViews();
        View inflate2 = getLayoutInflater().inflate(R.layout.chart_table_holder, (ViewGroup) null);
        C0041n1 n1Var = new C0041n1(getContext());
        int[] iArr = new int[2];
        iArr[1] = 1;
        int i14 = 10;
        iArr[0] = 10;
        Class<String> cls = String.class;
        String[][] strArr = (String[][]) Array.newInstance(cls, iArr);
        n1Var.f1000o = strArr;
        strArr[0][0] = getResources().getString(R.string.planets);
        int i15 = 0;
        while (true) {
            i2 = 9;
            i3 = R.array.planets;
            if (i15 >= 9) {
                break;
            }
            int i16 = i15 + 1;
            n1Var.f1000o[i16][0] = getResources().getStringArray(R.array.planets)[i15];
            i15 = i16;
        }
        n1Var.f988a = new int[]{(int) getResources().getDimension(R.dimen.dp90)};
        int[] iArr2 = new int[2];
        iArr2[1] = 9;
        iArr2[0] = 10;
        n1Var.f1001p = (String[][]) Array.newInstance(cls, iArr2);
        int i17 = 0;
        while (i17 < i14) {
            int i18 = 0;
            while (i18 < i2) {
                if (i17 == 0) {
                    n1Var.f1001p[0][i18] = getResources().getStringArray(i3)[i18];
                } else {
                    int i19 = i17 - 1;
                    if (i19 == i18) {
                        n1Var.f1001p[i17][i18] = "";
                    } else {
                        m mVar = this.f486c;
                        double[] dArr = ((N1) this.f488f.f27e).f538c;
                        double d5 = dArr[i19];
                        linearLayout2 = linearLayout3;
                        view2 = inflate2;
                        double d6 = dArr[i18];
                        mVar.getClass();
                        int t02 = m.t0(false, d5, d6);
                        if (t02 == -1) {
                            n1Var.f1001p[i17][i18] = "";
                            i5 = 1;
                            i18 += i5;
                            linearLayout3 = linearLayout2;
                            inflate2 = view2;
                            i2 = 9;
                            i3 = R.array.planets;
                        } else {
                            String[] strArr2 = n1Var.f1001p[i17];
                            StringBuilder sb = new StringBuilder();
                            sb.append(getResources().getStringArray(R.array.western_aspect)[t02]);
                            sb.append("\n(");
                            Locale locale = Locale.US;
                            double[] dArr2 = ((N1) this.f488f.f27e).f538c;
                            i5 = 1;
                            sb.append(String.format(locale, "%.2f", new Object[]{Double.valueOf(Math.abs(dArr2[i19] - dArr2[i18]))}));
                            sb.append(")");
                            strArr2[i18] = sb.toString();
                            i18 += i5;
                            linearLayout3 = linearLayout2;
                            inflate2 = view2;
                            i2 = 9;
                            i3 = R.array.planets;
                        }
                    }
                }
                linearLayout2 = linearLayout3;
                view2 = inflate2;
                i5 = 1;
                i18 += i5;
                linearLayout3 = linearLayout2;
                inflate2 = view2;
                i2 = 9;
                i3 = R.array.planets;
            }
            LinearLayout linearLayout4 = linearLayout3;
            View view3 = inflate2;
            i17++;
            i14 = 10;
            i2 = 9;
            i3 = R.array.planets;
        }
        LinearLayout linearLayout5 = linearLayout3;
        n1Var.g = new int[]{(int) getResources().getDimension(R.dimen.dp90)};
        n1Var.f1011z = R.id.table;
        n1Var.f1010y = R.id.freeze;
        linearLayout3.addView(this.f486c.r(inflate2, n1Var));
        LinearLayout linearLayout6 = (LinearLayout) inflate.findViewById(R.id.chartAfterTable);
        linearLayout6.removeAllViews();
        View inflate3 = getLayoutInflater().inflate(R.layout.chart_table_holder, (ViewGroup) null);
        C0041n1 n1Var2 = new C0041n1(getContext());
        int[] iArr3 = new int[2];
        iArr3[1] = 1;
        iArr3[0] = 10;
        String[][] strArr3 = (String[][]) Array.newInstance(cls, iArr3);
        n1Var2.f1000o = strArr3;
        strArr3[0][0] = getResources().getString(R.string.planets);
        int i20 = 0;
        while (i20 < 9) {
            int i21 = i20 + 1;
            n1Var2.f1000o[i21][0] = getResources().getStringArray(R.array.planets)[i20];
            i20 = i21;
        }
        n1Var2.f988a = new int[]{(int) getResources().getDimension(R.dimen.dp90)};
        int[] iArr4 = new int[2];
        int i22 = 12;
        iArr4[1] = 12;
        iArr4[0] = 10;
        n1Var2.f1001p = (String[][]) Array.newInstance(cls, iArr4);
        double[] d7 = this.f488f.d();
        int i23 = 0;
        for (int i24 = 10; i23 < i24; i24 = 10) {
            int i25 = 0;
            while (i25 < i22) {
                if (i23 == 0) {
                    n1Var2.f1001p[0][i25] = getResources().getStringArray(R.array.bhavaCusp)[i25];
                    view = inflate;
                    linearLayout = linearLayout6;
                } else {
                    m mVar2 = this.f486c;
                    int i26 = i23 - 1;
                    double d8 = ((N1) this.f488f.f27e).f538c[i26];
                    view = inflate;
                    linearLayout = linearLayout6;
                    double d9 = d7[i25];
                    mVar2.getClass();
                    int t03 = m.t0(true, d8, d9);
                    if (t03 == -1) {
                        n1Var2.f1001p[i23][i25] = "";
                    } else {
                        String[] strArr4 = n1Var2.f1001p[i23];
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(getResources().getStringArray(R.array.western_aspect)[t03]);
                        sb2.append("\n(");
                        i4 = 1;
                        sb2.append(String.format(Locale.US, "%.2f", new Object[]{Double.valueOf(Math.abs(((N1) this.f488f.f27e).f538c[i26] - d7[i25]))}));
                        sb2.append(")");
                        strArr4[i25] = sb2.toString();
                        i25 += i4;
                        inflate = view;
                        linearLayout6 = linearLayout;
                        i22 = 12;
                    }
                }
                i4 = 1;
                i25 += i4;
                inflate = view;
                linearLayout6 = linearLayout;
                i22 = 12;
            }
            View view4 = inflate;
            i23++;
            linearLayout6 = linearLayout6;
            i22 = 12;
        }
        View view5 = inflate;
        n1Var2.g = new int[]{(int) getResources().getDimension(R.dimen.dp90)};
        n1Var2.f1011z = R.id.table2;
        n1Var2.f1010y = R.id.freeze2;
        linearLayout6.addView(this.f486c.r(inflate3, n1Var2));
        return view5;
    }
}
