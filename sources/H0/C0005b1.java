package H0;

import A0.o;
import B.d;
import C0.m;
import C0.s;
import I0.l;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.google.common.math.a;
import com.guruvashishta.brahmaved.R;
import java.util.Objects;
import s.f;

/* renamed from: H0.b1  reason: case insensitive filesystem */
public class C0005b1 extends Fragment {

    /* renamed from: c  reason: collision with root package name */
    public m f747c;

    /* renamed from: d  reason: collision with root package name */
    public C0003b f748d;

    /* renamed from: f  reason: collision with root package name */
    public View f749f;
    public D0 g;

    /* renamed from: i  reason: collision with root package name */
    public D0 f750i;

    /* renamed from: j  reason: collision with root package name */
    public CheckBox[] f751j;

    /* renamed from: o  reason: collision with root package name */
    public o f752o;

    /* renamed from: p  reason: collision with root package name */
    public double f753p;

    /* renamed from: q  reason: collision with root package name */
    public double f754q;

    /* renamed from: r  reason: collision with root package name */
    public int f755r;

    /* renamed from: s  reason: collision with root package name */
    public String f756s = "";

    public final View f(double d2, double[] dArr) {
        View inflate = getLayoutInflater().inflate(R.layout.textview_only2, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(R.id.username);
        StringBuilder b3 = f.b(getResources().getString(R.string.lagna) + ": ");
        String[] stringArray = getResources().getStringArray(R.array.stars);
        this.f747c.getClass();
        b3.append(stringArray[m.e0(d2)]);
        b3.append("-");
        String[] stringArray2 = getResources().getStringArray(R.array.padas);
        this.f747c.getClass();
        b3.append(stringArray2[m.g0(d2)]);
        String sb = b3.toString();
        for (int i2 = 0; i2 < 9; i2++) {
            StringBuilder b4 = f.b(a.j(f.c(sb, "; "), getResources().getStringArray(R.array.planets)[i2], ": "));
            String[] stringArray3 = getResources().getStringArray(R.array.stars);
            m mVar = this.f747c;
            double d3 = dArr[i2];
            mVar.getClass();
            b4.append(stringArray3[m.e0(d3)]);
            b4.append("-");
            String[] stringArray4 = getResources().getStringArray(R.array.padas);
            m mVar2 = this.f747c;
            double d4 = dArr[i2];
            mVar2.getClass();
            b4.append(stringArray4[m.g0(d4)]);
            sb = b4.toString();
        }
        textView.setPadding((int) getResources().getDimension(R.dimen.dp5), 0, 0, 0);
        textView.setAllCaps(false);
        textView.setText(sb);
        return inflate;
    }

    public final View g(o oVar) {
        String str;
        String str2;
        int i2;
        C0019g0 g0Var;
        Canvas canvas;
        s sVar;
        LinearLayout linearLayout;
        String str3;
        String str4;
        int i3;
        String[] strArr;
        O1 o12;
        String str5;
        int[] iArr;
        String str6;
        String str7;
        int i4;
        int[] iArr2;
        Canvas canvas2;
        C0019g0 g0Var2;
        String str8;
        LinearLayout linearLayout2;
        String str9;
        String str10;
        int i5;
        double[] dArr = new double[10];
        dArr[0] = oVar.d()[this.f755r];
        N1 n12 = (N1) oVar.f27e;
        System.arraycopy(n12.f538c, 0, dArr, 1, 9);
        LinearLayout linearLayout3 = (LinearLayout) this.f749f.findViewById(R.id.chart);
        linearLayout3.removeAllViews();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Canvas canvas3 = new Canvas(Bitmap.createBitmap(10, 10, config));
        s sVar2 = new s(getContext());
        C0019g0 g0Var3 = new C0019g0(getContext());
        g0Var3.f857d = true;
        int[] iArr3 = {-1, -1};
        TextView textView = (TextView) this.f749f.findViewById(R.id.firstTV);
        textView.setVisibility(0);
        if (this.f747c.Q("YOGI")) {
            textView.setText(getContext().getResources().getString(R.string.chartNote2));
            g0Var3.f858e = true;
            iArr3 = h();
        }
        C0065w wVar = new C0065w(getContext());
        double d2 = oVar.d()[this.f755r];
        m mVar = this.f747c;
        double[] dArr2 = n12.f538c;
        Objects.requireNonNull(this.f748d);
        double[] dArr3 = n12.f538c;
        String str11 = "YOGI";
        Objects.requireNonNull(this.f748d);
        mVar.getClass();
        double I02 = m.I0((dArr2[1] + d2) - dArr3[0], 360);
        LinearLayout linearLayout4 = linearLayout3;
        g0Var3.f859f = (int) (I02 / 30.0d);
        g0Var3.g = I02;
        Objects.requireNonNull(this.f748d);
        String[] g2 = g0Var3.g(0, n12.g, n12.f541f, n12.f536a, n12.f538c);
        String str12 = "MOON_PROGRESSION";
        if (this.f747c.Q(str12)) {
            StringBuilder sb = new StringBuilder();
            int i6 = (int) (this.f753p / 30.0d);
            sb.append(g2[i6]);
            sb.append(" MP");
            sb.append(i(this.f753p));
            g2[i6] = sb.toString();
        }
        if (this.f747c.Q("LAGNA_PROGRESSION")) {
            StringBuilder sb2 = new StringBuilder();
            int i7 = (int) (this.f754q / 30.0d);
            sb2.append(g2[i7]);
            sb2.append(" LP");
            str2 = " MP";
            str = "LAGNA_PROGRESSION";
            sb2.append(i(this.f754q));
            g2[i7] = sb2.toString();
        } else {
            str2 = " MP";
            str = "LAGNA_PROGRESSION";
        }
        StringBuilder sb3 = new StringBuilder();
        String str13 = str2;
        int i8 = (int) (d2 / 30.0d);
        sb3.append(g2[i8]);
        String str14 = " Lg";
        sb3.append(str14);
        sb3.append(i(d2));
        g2[i8] = sb3.toString();
        int d02 = this.f747c.d0("CHART_STYLE");
        StringBuilder sb4 = new StringBuilder();
        String str15 = "CHART_STYLE";
        String[] stringArray = getResources().getStringArray(R.array.divisions);
        Objects.requireNonNull(this.f748d);
        sb4.append(stringArray[0]);
        sb4.append("\n");
        String str16 = "\n";
        sb4.append(getResources().getStringArray(R.array.divPurpose)[0]);
        String sb5 = sb4.toString();
        if (d02 == 0) {
            StringBuilder c3 = f.c(sb5, "\n\n");
            c3.append(this.f756s);
            sb5 = c3.toString();
        }
        String str17 = sb5;
        Objects.requireNonNull(this.f748d);
        String str18 = "\n\n";
        wVar.q(g2, (int) (sVar2.z(d2, 0) / 30.0d), iArr3, 0, str17);
        wVar.draw(canvas3);
        if (d02 == 1 || d02 == 2) {
            m mVar2 = this.f747c;
            int i9 = this.f748d.f732r;
            mVar2.getClass();
            i2 = (int) (((float) i9) * 2.5f);
        } else {
            i2 = 0;
        }
        LinearLayout linearLayout5 = linearLayout4;
        linearLayout5.addView(wVar, 0, new LinearLayout.LayoutParams(this.f747c.k0(), this.f747c.k0() + i2));
        linearLayout5.addView(f(d2, n12.f538c), 1);
        LinearLayout linearLayout6 = (LinearLayout) this.f749f.findViewById(R.id.more);
        linearLayout6.removeAllViews();
        double d3 = oVar.d()[this.f755r];
        Canvas canvas4 = new Canvas(Bitmap.createBitmap(10, 10, config));
        s sVar3 = new s(getContext());
        C0019g0 g0Var4 = new C0019g0(getContext());
        g0Var4.f857d = true;
        int[] iArr4 = {-1, -1};
        if (this.f747c.Q(str11)) {
            g0Var4.f858e = true;
            iArr4 = h();
        }
        int[] iArr5 = {1, 2, 3, 16, 17, 4, 18, 5, 6, 19, 7, 8, 9, 10, 11, 12, 13, 14, 15, 20, 21, 22};
        String str19 = str18;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            CheckBox[] checkBoxArr = this.f751j;
            LinearLayout linearLayout7 = linearLayout6;
            if (i10 >= checkBoxArr.length) {
                break;
            }
            if (!checkBoxArr[i10].isChecked()) {
                str6 = str14;
                iArr2 = iArr5;
                i4 = i10;
                iArr = iArr4;
                linearLayout2 = linearLayout7;
                str5 = str;
                str7 = str12;
                canvas2 = canvas4;
                g0Var2 = g0Var4;
                str9 = str15;
                str8 = str16;
            } else {
                C0065w wVar2 = new C0065w(getContext());
                int i12 = iArr5[i10];
                iArr2 = iArr5;
                i4 = i10;
                int i13 = i11;
                Canvas canvas5 = canvas4;
                iArr = iArr4;
                String[] g3 = g0Var4.g(i12, n12.g, n12.f541f, n12.f536a, n12.f538c);
                if (this.f747c.Q(str12)) {
                    StringBuilder sb6 = new StringBuilder();
                    int z2 = (int) (sVar3.z(this.f753p, i12) / 30.0d);
                    sb6.append(g3[z2]);
                    str10 = str13;
                    sb6.append(str10);
                    sb6.append(i(sVar3.z(this.f753p, i12)));
                    g3[z2] = sb6.toString();
                } else {
                    str10 = str13;
                }
                String str20 = str;
                if (this.f747c.Q(str20)) {
                    StringBuilder sb7 = new StringBuilder();
                    int z3 = (int) (sVar3.z(this.f754q, i12) / 30.0d);
                    sb7.append(g3[z3]);
                    sb7.append(" LP");
                    g0Var2 = g0Var4;
                    str13 = str10;
                    sb7.append(i(sVar3.z(this.f754q, i12)));
                    g3[z3] = sb7.toString();
                } else {
                    g0Var2 = g0Var4;
                    str13 = str10;
                }
                StringBuilder sb8 = new StringBuilder();
                int z4 = (int) (sVar3.z(d3, i12) / 30.0d);
                sb8.append(g3[z4]);
                sb8.append(str14);
                sb8.append(i(sVar3.z(d3, i12)));
                g3[z4] = sb8.toString();
                StringBuilder sb9 = new StringBuilder();
                sb9.append(getResources().getStringArray(R.array.divisions)[i12]);
                str8 = str16;
                sb9.append(str8);
                sb9.append(getResources().getStringArray(R.array.divPurpose)[i12]);
                wVar2.q(g3, (int) (sVar3.z(d3, i12) / 30.0d), iArr, 0, sb9.toString());
                Canvas canvas6 = canvas5;
                wVar2.draw(canvas6);
                str9 = str15;
                int d03 = this.f747c.d0(str9);
                str7 = str12;
                if (d03 == 1 || d03 == 2) {
                    m mVar3 = this.f747c;
                    int i14 = this.f748d.f732r;
                    mVar3.getClass();
                    i5 = (int) (((float) i14) * 2.5f);
                } else {
                    i5 = 0;
                }
                str6 = str14;
                str5 = str20;
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.f747c.k0(), this.f747c.k0() + i5);
                linearLayout2 = linearLayout7;
                int i15 = i13;
                linearLayout2.addView(wVar2, i15, layoutParams);
                canvas2 = canvas6;
                i11 = i15 + 2;
                linearLayout2.addView(f(sVar3.z(d3, i12), sVar3.A(n12.f538c, i12)), i13 + 1);
            }
            i10 = i4 + 1;
            str15 = str9;
            linearLayout6 = linearLayout2;
            str16 = str8;
            g0Var4 = g0Var2;
            canvas4 = canvas2;
            iArr5 = iArr2;
            str12 = str7;
            str14 = str6;
            iArr4 = iArr;
            str = str5;
        }
        String str21 = str16;
        System.arraycopy(n12.f538c, 0, new double[9], 0, 9);
        oVar.k();
        LinearLayout linearLayout8 = (LinearLayout) this.f749f.findViewById(R.id.chartAfterTable);
        linearLayout8.removeAllViews();
        Canvas canvas7 = new Canvas(Bitmap.createBitmap(10, 10, Bitmap.Config.ARGB_8888));
        s sVar4 = new s(getContext());
        C0019g0 g0Var5 = new C0019g0(getContext());
        C0065w wVar3 = new C0065w(getContext());
        int[] iArr6 = {-1, -1, -1, -1, -1, -1, -1, -1, -1};
        d dVar = new d(getContext());
        float b02 = this.f747c.b0("daysInYear");
        double[] dArr4 = n12.f538c;
        Objects.requireNonNull(this.f748d);
        double d4 = dArr4[1];
        D0 d04 = this.g;
        int[] iArr7 = {-1, -1};
        C0065w wVar4 = wVar3;
        C0018g[] a3 = dVar.a(4, b02, d4, d04.f384m.f1310a - (d04.f380i / 24.0d), getResources().getStringArray(R.array.planets));
        int j2 = j(d.f(0, this.f750i.f384m.f1310a, a3));
        int j3 = j(d.f(1, this.f750i.f384m.f1310a, a3));
        int j4 = j(d.f(2, this.f750i.f384m.f1310a, a3));
        int d05 = this.f747c.d0(str15);
        String string = getResources().getString(R.string.sripathiBhava);
        if (d05 == 0) {
            StringBuilder c4 = f.c(string, str19);
            linearLayout = linearLayout8;
            sVar = sVar4;
            canvas = canvas7;
            g0Var = g0Var5;
            this.f747c.getClass();
            c4.append(m.N(this.f750i.f384m.f1310a - this.g.f384m.f1310a));
            c4.append(str21);
            c4.append(getResources().getStringArray(R.array.planets_shortform)[j2]);
            c4.append("/");
            c4.append(getResources().getStringArray(R.array.planets_shortform)[j3]);
            c4.append("/");
            c4.append(getResources().getStringArray(R.array.planets_shortform)[j4]);
            str3 = c4.toString();
        } else {
            linearLayout = linearLayout8;
            sVar = sVar4;
            canvas = canvas7;
            g0Var = g0Var5;
            str3 = string;
        }
        for (int i16 = 0; i16 < 9; i16++) {
            m mVar4 = this.f747c;
            int i17 = (int) (n12.f537b / 30.0d);
            double d5 = n12.f538c[i16];
            mVar4.getClass();
            iArr6[i16] = m.J0(oVar.i(d5) + i17, 12);
        }
        Objects.requireNonNull(this.f748d);
        double d6 = n12.f536a;
        double[] dArr5 = n12.f538c;
        String[] strArr2 = {"", "", "", "", "", "", "", "", "", "", "", ""};
        String[] strArr3 = {"+", "#", "=", ""};
        C0019g0 g0Var6 = g0Var;
        Context context = g0Var6.f854a;
        s sVar5 = new s(context);
        double[] A2 = sVar5.A(dArr5, 0);
        O1 o13 = new O1(context);
        String str22 = "";
        int i18 = d05;
        double d7 = -1.0d;
        int i19 = 0;
        while (true) {
            str4 = str3;
            if (i19 >= 9) {
                break;
            }
            int[] iArr8 = iArr7;
            String str23 = context.getResources().getStringArray(R.array.planets_shortform)[i19];
            Objects.requireNonNull(g0Var6.f856c);
            double[] dArr6 = dArr5;
            String str24 = !g0Var6.f858e ? str22 : strArr3[o13.b(i19, dArr5[1], dArr5[0])];
            if (g0Var6.f857d) {
                d7 = A2[i19];
            }
            boolean[] zArr = n12.g;
            if (i19 < 7) {
                StringBuilder sb10 = new StringBuilder();
                int i20 = iArr6[i19];
                strArr = strArr3;
                sb10.append(strArr2[i20]);
                sb10.append(" ");
                sb10.append(g0Var6.i(str23, zArr[i19], n12.f541f[i19], d7, str24));
                strArr2[i20] = sb10.toString();
                o12 = o13;
            } else {
                strArr = strArr3;
                StringBuilder sb11 = new StringBuilder();
                int i21 = iArr6[i19];
                o12 = o13;
                sb11.append(strArr2[i21]);
                sb11.append(" ");
                sb11.append(g0Var6.i(str23, zArr[i19], false, d7, str24));
                strArr2[i21] = sb11.toString();
            }
            int i22 = iArr6[i19];
            strArr2[i22] = strArr2[i22].trim();
            i19++;
            str3 = str4;
            iArr7 = iArr8;
            dArr5 = dArr6;
            o13 = o12;
            strArr3 = strArr;
        }
        int[] iArr9 = iArr7;
        int i23 = (d6 > -1.0d ? 1 : (d6 == -1.0d ? 0 : -1));
        m mVar5 = g0Var6.f855b;
        if (i23 != 0) {
            int z5 = (int) (sVar5.z(d6, 0) / 30.0d);
            strArr2[z5] = strArr2[z5] + " " + context.getResources().getString(R.string.mandi);
            if (g0Var6.f857d) {
                StringBuilder sb12 = new StringBuilder();
                mVar5.getClass();
                sb12.append(String.valueOf((int) m.I0(d6, 30)));
                sb12.append("°");
                sb12.append(String.valueOf((int) ((d6 - ((double) ((int) d6))) * 60.0d)));
                sb12.append("'");
                strArr2[z5] = a.j(new StringBuilder(), strArr2[z5], sb12.toString());
            }
            strArr2[z5] = strArr2[z5].trim();
        }
        if (g0Var6.f859f != -1) {
            StringBuilder sb13 = new StringBuilder();
            int i24 = g0Var6.f859f;
            strArr2[i24] = a.j(sb13, strArr2[i24], " FP");
            if (g0Var6.f857d) {
                double d8 = g0Var6.g;
                StringBuilder sb14 = new StringBuilder();
                double d9 = g0Var6.g;
                mVar5.getClass();
                sb14.append(String.valueOf((int) m.I0(d9, 30)));
                sb14.append("°");
                sb14.append(String.valueOf((int) ((d8 - ((double) ((int) d8))) * 60.0d)));
                sb14.append("'");
                String sb15 = sb14.toString();
                StringBuilder sb16 = new StringBuilder();
                int i25 = g0Var6.f859f;
                strArr2[i25] = a.j(sb16, strArr2[i25], sb15);
            }
            int i26 = g0Var6.f859f;
            strArr2[i26] = strArr2[i26].trim();
        }
        Objects.requireNonNull(this.f748d);
        wVar4.q(strArr2, (int) (sVar.z(n12.f537b, 0) / 30.0d), iArr9, 0, str4);
        C0065w wVar5 = wVar4;
        wVar5.draw(canvas);
        int i27 = i18;
        if (i27 == 1 || i27 == 2) {
            m mVar6 = this.f747c;
            int i28 = this.f748d.f732r;
            mVar6.getClass();
            i3 = (int) (((float) i28) * 2.0f);
        } else {
            i3 = 0;
        }
        linearLayout.addView(wVar5, this.f747c.k0(), this.f747c.k0() + i3);
        String[] strArr4 = new String[13];
        System.arraycopy(getResources().getStringArray(R.array.bhavaDetails), 0, strArr4, 1, 12);
        strArr4[0] = getResources().getString(R.string.bhava);
        return this.f749f;
    }

    public final int[] h() {
        D0 d02 = this.g;
        double d2 = ((double) d02.f377e) / 60.0d;
        double d3 = (((double) d02.f378f) / 3600.0d) + d2 + ((double) d02.f376d);
        D0 d03 = this.g;
        l lVar = new l(d03.f375c, d03.f374b, d03.f373a, d3);
        Context context = getContext();
        D0 d04 = this.g;
        return this.f748d.f739y[new H(context, lVar, d04.g, d04.f379h, d04.f380i, d04.f382k).T()];
    }

    public final String i(double d2) {
        StringBuilder sb = new StringBuilder();
        this.f747c.getClass();
        sb.append(String.valueOf((int) m.I0(d2, 30)));
        sb.append("°");
        sb.append(String.valueOf((int) ((d2 - ((double) ((int) d2))) * 60.0d)));
        sb.append("'");
        return sb.toString();
    }

    public final int j(String str) {
        for (int i2 = 0; i2 < 9; i2++) {
            if (str.equals(getResources().getStringArray(R.array.planets)[i2])) {
                return i2;
            }
        }
        return -1;
    }

    public final View k() {
        D0 d02 = this.g;
        l lVar = new l(d02.f375c, d02.f374b, d02.f373a, (((double) d02.f378f) / 3600.0d) + (((double) d02.f377e) / 60.0d) + ((double) d02.f376d));
        d dVar = new d(getContext());
        d dVar2 = new d(getContext());
        float b02 = this.f747c.b0("daysInYear");
        double[] dArr = ((N1) this.f752o.f27e).f538c;
        Objects.requireNonNull(this.f748d);
        C0018g[] a3 = dVar.a(1, b02, dArr[1], lVar.f1310a - (this.g.f380i / 24.0d), getResources().getStringArray(R.array.planets));
        float b03 = this.f747c.b0("daysInYear");
        double[] dArr2 = ((N1) this.f752o.f27e).f538c;
        Objects.requireNonNull(this.f748d);
        C0018g[] a4 = dVar2.a(1, b03, dArr2[9], lVar.f1310a - (this.g.f380i / 24.0d), getResources().getStringArray(R.array.planets));
        D0 d03 = this.f750i;
        d03.f381j = (((double) d03.f378f) / 3600.0d) + (((double) d03.f377e) / 60.0d) + ((double) d03.f376d);
        D0 d04 = this.f750i;
        l lVar2 = new l(d04.f375c, d04.f374b, d04.f373a, d04.f381j);
        this.f753p = dVar.d(lVar2.f1310a, a3);
        this.f754q = dVar2.d(lVar2.f1310a, a4);
        this.g.f384m = new l();
        this.g.f384m.j(lVar.f1310a);
        this.f750i.f384m = new l();
        this.f750i.f384m.j(lVar2.f1310a);
        CheckBox[] checkBoxArr = new CheckBox[22];
        this.f751j = checkBoxArr;
        checkBoxArr[0] = (CheckBox) this.f749f.findViewById(R.id.cb_d2);
        this.f751j[1] = (CheckBox) this.f749f.findViewById(R.id.cb_d3);
        this.f751j[2] = (CheckBox) this.f749f.findViewById(R.id.cb_d4);
        this.f751j[3] = (CheckBox) this.f749f.findViewById(R.id.cb_d5);
        this.f751j[4] = (CheckBox) this.f749f.findViewById(R.id.cb_d6);
        this.f751j[5] = (CheckBox) this.f749f.findViewById(R.id.cb_d7);
        this.f751j[6] = (CheckBox) this.f749f.findViewById(R.id.cb_d8);
        this.f751j[7] = (CheckBox) this.f749f.findViewById(R.id.cb_d9);
        this.f751j[8] = (CheckBox) this.f749f.findViewById(R.id.cb_d10);
        this.f751j[9] = (CheckBox) this.f749f.findViewById(R.id.cb_d11);
        this.f751j[10] = (CheckBox) this.f749f.findViewById(R.id.cb_d12);
        this.f751j[11] = (CheckBox) this.f749f.findViewById(R.id.cb_d16);
        this.f751j[12] = (CheckBox) this.f749f.findViewById(R.id.cb_d20);
        this.f751j[13] = (CheckBox) this.f749f.findViewById(R.id.cb_d24);
        this.f751j[14] = (CheckBox) this.f749f.findViewById(R.id.cb_d27);
        this.f751j[15] = (CheckBox) this.f749f.findViewById(R.id.cb_d30);
        this.f751j[16] = (CheckBox) this.f749f.findViewById(R.id.cb_d40);
        this.f751j[17] = (CheckBox) this.f749f.findViewById(R.id.cb_d45);
        this.f751j[18] = (CheckBox) this.f749f.findViewById(R.id.cb_d60);
        this.f751j[19] = (CheckBox) this.f749f.findViewById(R.id.cb_d81);
        this.f751j[20] = (CheckBox) this.f749f.findViewById(R.id.cb_d108);
        this.f751j[21] = (CheckBox) this.f749f.findViewById(R.id.cb_d144);
        for (int i2 = 0; i2 < 22; i2++) {
            this.f751j[i2].setOnCheckedChangeListener(new C0025i0(this, 1));
        }
        return g(this.f752o);
    }

    /* JADX WARNING: type inference failed for: r1v4, types: [java.lang.Object, H0.D0] */
    /* JADX WARNING: type inference failed for: r1v17, types: [java.lang.Object, H0.D0] */
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        D0 d02;
        double d2;
        Context context = getContext();
        this.f747c = new m(context);
        this.f748d = new C0003b(context);
        View inflate = layoutInflater.inflate(R.layout.alp_chart_table_holder, (ViewGroup) null);
        this.f749f = inflate;
        inflate.findViewById(R.id.divs).setVisibility(0);
        ? obj = new Object();
        this.g = obj;
        obj.f373a = getArguments().getInt("day");
        this.g.f374b = getArguments().getInt("month");
        this.g.f375c = getArguments().getInt("year");
        this.g.f376d = getArguments().getInt("hour");
        this.g.f377e = getArguments().getInt("minute");
        this.g.f378f = getArguments().getInt("second");
        this.g.g = getArguments().getDouble("placeLongitude");
        this.g.f379h = getArguments().getDouble("placeLatitude");
        this.g.f380i = getArguments().getDouble("timezone");
        this.g.f382k = getArguments().getDouble("dst");
        this.g.n = getArguments().getString("filename");
        this.f755r = getArguments().getInt("rotation");
        ? obj2 = new Object();
        this.f750i = obj2;
        obj2.f373a = getArguments().getInt("transit_day");
        this.f750i.f374b = getArguments().getInt("transit_month");
        this.f750i.f375c = getArguments().getInt("transit_year");
        this.f750i.f376d = getArguments().getInt("transit_hour");
        this.f750i.f377e = getArguments().getInt("transit_minute");
        this.f750i.f378f = getArguments().getInt("transit_second");
        this.f750i.g = getArguments().getDouble("transit_placeLongitude");
        this.f750i.f379h = getArguments().getDouble("transit_placeLatitude");
        this.f750i.f380i = getArguments().getDouble("transit_timezone");
        this.f750i.f382k = getArguments().getDouble("transit_dst");
        this.f756s = this.g.f373a + "/" + this.g.f374b + "/" + this.g.f375c + " " + this.g.f376d + ":" + this.g.f377e + ":" + this.g.f378f + "\n" + getArguments().getString("placeofbirth", "");
        String str = this.g.n;
        if (str == null || str.isEmpty()) {
            d02 = this.g;
            d2 = 0.0d;
        } else {
            d02 = this.g;
            d2 = this.f747c.P(d02.n);
        }
        d02.f383l = d2;
        if (this.g.f383l > 1.0d) {
            l lVar = new l();
            lVar.j(this.g.f383l);
            D0 d03 = this.g;
            d03.f373a = lVar.f1314e;
            d03.f374b = lVar.f1313d;
            d03.f375c = lVar.f1312c;
            double d3 = lVar.f1315f;
            int i2 = (int) d3;
            double d4 = (d3 - ((double) i2)) * 60.0d;
            int i3 = (int) d4;
            d03.f376d = i2;
            d03.f377e = i3;
            d03.f378f = (int) ((d4 - ((double) i3)) * 60.0d);
        }
        Context context2 = getContext();
        D0 d04 = this.g;
        int i4 = d04.f373a;
        int i5 = d04.f374b;
        int i6 = d04.f375c;
        int i7 = d04.f376d;
        int i8 = d04.f377e;
        int i9 = d04.f378f;
        double d5 = d04.g;
        double d6 = d5;
        o oVar = new o(context2, i4, i5, i6, i7, i8, i9, d6, d04.f379h, d04.f380i, d04.f382k);
        this.f752o = oVar;
        oVar.b();
        this.f752o.k();
        return k();
    }

    public final void onResume() {
        super.onResume();
        k();
    }
}
