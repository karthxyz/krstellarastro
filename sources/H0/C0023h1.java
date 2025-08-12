package H0;

import A.a;
import A0.o;
import B.d;
import C0.m;
import C0.s;
import I0.l;
import android.content.ContentValues;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.guruvashishta.brahmaved.R;
import java.lang.reflect.Array;
import java.util.Locale;
import java.util.Objects;
import s.f;

/* renamed from: H0.h1  reason: case insensitive filesystem */
public class C0023h1 extends Fragment implements View.OnClickListener {

    /* renamed from: c  reason: collision with root package name */
    public m f869c;

    /* renamed from: d  reason: collision with root package name */
    public C0003b f870d;

    /* renamed from: f  reason: collision with root package name */
    public C0063v0 f871f;
    public C0063v0 g;

    /* renamed from: i  reason: collision with root package name */
    public o f872i;

    /* renamed from: j  reason: collision with root package name */
    public Button f873j;

    /* renamed from: o  reason: collision with root package name */
    public Button f874o;

    /* renamed from: p  reason: collision with root package name */
    public Button f875p;

    /* renamed from: q  reason: collision with root package name */
    public Button f876q;

    /* renamed from: r  reason: collision with root package name */
    public View f877r;

    /* renamed from: s  reason: collision with root package name */
    public C0020g1 f878s;

    /* renamed from: t  reason: collision with root package name */
    public int f879t;

    /* renamed from: u  reason: collision with root package name */
    public double f880u;

    /* renamed from: v  reason: collision with root package name */
    public double f881v;

    public static double j(ContentValues contentValues, ContentValues contentValues2, String str, String str2) {
        if (contentValues.containsKey(str)) {
            return contentValues.getAsDouble(str).doubleValue();
        }
        if (str2.equals("gmt")) {
            return a.f(contentValues2, str2, -1.0d);
        }
        return contentValues2.getAsDouble(str2).doubleValue();
    }

    public final View f() {
        double d2;
        s sVar;
        C0019g0 g0Var;
        N1 n12;
        int[] iArr;
        String[] e2;
        int i2;
        Button button = this.f873j;
        StringBuilder sb = new StringBuilder();
        Locale locale = Locale.US;
        a.z(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(this.f871f.f1129a)}, sb, "-");
        a.z(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(this.f871f.f1130b)}, sb, "-");
        sb.append(this.f871f.f1131c);
        button.setText(sb.toString());
        Button button2 = this.f874o;
        StringBuilder sb2 = new StringBuilder();
        a.z(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(this.f871f.f1133e)}, sb2, ":");
        a.z(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(this.f871f.f1134f)}, sb2, ":");
        sb2.append(String.format(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(this.f871f.g)}));
        button2.setText(sb2.toString());
        Button button3 = this.f875p;
        StringBuilder sb3 = new StringBuilder();
        a.z(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(this.f878s.f860a)}, sb3, "-");
        a.z(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(this.f878s.f861b)}, sb3, "-");
        sb3.append(this.f878s.f862c);
        button3.setText(sb3.toString());
        Button button4 = this.f876q;
        StringBuilder sb4 = new StringBuilder();
        a.z(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(this.f878s.f863d)}, sb4, ":");
        a.z(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(this.f878s.f864e)}, sb4, ":");
        sb4.append(String.format(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(this.f878s.f865f)}));
        button4.setText(sb4.toString());
        Context context = getContext();
        C0063v0 v0Var = this.f871f;
        int i3 = v0Var.f1129a;
        int i4 = v0Var.f1130b;
        TextView textView = (TextView) this.f877r.findViewById(R.id.btrmsssl);
        int i5 = v0Var.f1131c;
        TextView textView2 = (TextView) this.f877r.findViewById(R.id.btrmssl);
        int i6 = v0Var.f1133e;
        TextView textView3 = (TextView) this.f877r.findViewById(R.id.btrmsbl);
        int i7 = v0Var.f1134f;
        TextView textView4 = (TextView) this.f877r.findViewById(R.id.btrmstl);
        int i8 = v0Var.g;
        TextView textView5 = (TextView) this.f877r.findViewById(R.id.btrlsssl);
        double d3 = v0Var.f1135h;
        TextView textView6 = (TextView) this.f877r.findViewById(R.id.btrlsbl);
        TextView textView7 = (TextView) this.f877r.findViewById(R.id.btrlssl);
        double d4 = v0Var.f1136i;
        TextView textView8 = (TextView) this.f877r.findViewById(R.id.btrlrl);
        TextView textView9 = (TextView) this.f877r.findViewById(R.id.btrlstl);
        o oVar = r13;
        o oVar2 = new o(context, i3, i4, i5, i6, i7, i8, d3, d4, v0Var.f1137j, v0Var.f1138k);
        ((M1) oVar.f26d).f516d = 80;
        oVar.b();
        oVar.k();
        textView8.setText(getResources().getStringArray(R.array.planets_shortform)[this.f870d.f719c[(int) (((N1) oVar.f27e).f537b / 30.0d)]]);
        textView9.setText(getResources().getStringArray(R.array.planets_shortform)[this.f869c.n0(((N1) oVar.f27e).f537b, 0)]);
        textView6.setText(getResources().getStringArray(R.array.planets_shortform)[k(((N1) oVar.f27e).f537b, 0)]);
        textView7.setText(getResources().getStringArray(R.array.planets_shortform)[k(((N1) oVar.f27e).f537b, 1)]);
        textView5.setText(getResources().getStringArray(R.array.planets_shortform)[this.f869c.n0(((N1) oVar.f27e).f537b, 3)]);
        ((TextView) this.f877r.findViewById(R.id.btrmrl)).setText(getResources().getStringArray(R.array.planets_shortform)[this.f870d.f719c[(int) (((N1) oVar.f27e).f538c[1] / 30.0d)]]);
        textView4.setText(getResources().getStringArray(R.array.planets_shortform)[this.f869c.n0(((N1) oVar.f27e).f538c[1], 0)]);
        textView3.setText(getResources().getStringArray(R.array.planets_shortform)[k(((N1) oVar.f27e).f538c[1], 0)]);
        textView2.setText(getResources().getStringArray(R.array.planets_shortform)[k(((N1) oVar.f27e).f538c[1], 1)]);
        textView.setText(getResources().getStringArray(R.array.planets_shortform)[this.f869c.n0(((N1) oVar.f27e).f538c[1], 3)]);
        Context context2 = getContext();
        C0020g1 g1Var = this.f878s;
        int i9 = g1Var.f860a;
        int i10 = g1Var.f861b;
        int i11 = g1Var.f862c;
        TextView textView10 = (TextView) this.f877r.findViewById(R.id.rpmsssl);
        int i12 = g1Var.f863d;
        TextView textView11 = (TextView) this.f877r.findViewById(R.id.rpmssl);
        int i13 = g1Var.f864e;
        int i14 = g1Var.f865f;
        TextView textView12 = (TextView) this.f877r.findViewById(R.id.rpmsbl);
        C0063v0 v0Var2 = this.f871f;
        TextView textView13 = (TextView) this.f877r.findViewById(R.id.rpmrl);
        double d5 = v0Var2.n;
        TextView textView14 = (TextView) this.f877r.findViewById(R.id.rplssl);
        double d6 = v0Var2.f1141o;
        TextView textView15 = (TextView) this.f877r.findViewById(R.id.rplrl);
        TextView textView16 = (TextView) this.f877r.findViewById(R.id.rplstl);
        o oVar3 = new o(context2, i9, i10, i11, i12, i13, i14, d5, d6, v0Var2.f1142p, v0Var2.f1143q);
        ((M1) oVar3.f26d).f516d = 80;
        oVar3.b();
        this.f871f.f1139l = ((N1) oVar3.f27e).f542h.f1310a;
        textView15.setText(getResources().getStringArray(R.array.planets_shortform)[this.f870d.f719c[(int) (((N1) oVar3.f27e).f537b / 30.0d)]]);
        textView16.setText(getResources().getStringArray(R.array.planets_shortform)[this.f869c.n0(((N1) oVar3.f27e).f537b, 0)]);
        ((TextView) this.f877r.findViewById(R.id.rplsbl)).setText(getResources().getStringArray(R.array.planets_shortform)[k(((N1) oVar3.f27e).f537b, 0)]);
        textView14.setText(getResources().getStringArray(R.array.planets_shortform)[k(((N1) oVar3.f27e).f537b, 1)]);
        ((TextView) this.f877r.findViewById(R.id.rplsssl)).setText(getResources().getStringArray(R.array.planets_shortform)[this.f869c.n0(((N1) oVar3.f27e).f537b, 3)]);
        textView13.setText(getResources().getStringArray(R.array.planets_shortform)[this.f870d.f719c[(int) (((N1) oVar3.f27e).f538c[1] / 30.0d)]]);
        ((TextView) this.f877r.findViewById(R.id.rpmstl)).setText(getResources().getStringArray(R.array.planets_shortform)[this.f869c.n0(((N1) oVar3.f27e).f538c[1], 0)]);
        textView12.setText(getResources().getStringArray(R.array.planets_shortform)[k(((N1) oVar3.f27e).f538c[1], 0)]);
        textView11.setText(getResources().getStringArray(R.array.planets_shortform)[k(((N1) oVar3.f27e).f538c[1], 1)]);
        textView10.setText(getResources().getStringArray(R.array.planets_shortform)[this.f869c.n0(((N1) oVar3.f27e).f538c[1], 3)]);
        Context context3 = getContext();
        C0063v0 v0Var3 = this.f871f;
        o oVar4 = new o(context3, v0Var3.f1129a, v0Var3.f1130b, v0Var3.f1131c, v0Var3.f1133e, v0Var3.f1134f, v0Var3.g, v0Var3.f1135h, v0Var3.f1136i, v0Var3.f1137j, v0Var3.f1138k);
        oVar4.b();
        oVar4.k();
        C0063v0 v0Var4 = this.f871f;
        int i15 = v0Var4.f1131c;
        int i16 = v0Var4.f1130b;
        l lVar = new l(i15, i16, v0Var4.f1129a, (((double) v0Var4.g) / 3600.0d) + (((double) v0Var4.f1134f) / 60.0d) + ((double) v0Var4.f1133e));
        d dVar = new d(getContext());
        d dVar2 = new d(getContext());
        float b02 = this.f869c.b0("daysInYear");
        double[] dArr = ((N1) oVar4.f27e).f538c;
        Objects.requireNonNull(this.f870d);
        C0018g[] a3 = dVar.a(1, b02, dArr[1], lVar.f1310a - (this.f871f.f1137j / 24.0d), getResources().getStringArray(R.array.planets));
        double d7 = oVar4.d()[this.f879t];
        K k2 = new K(0);
        int i17 = this.f871f.f1132d;
        double[] dArr2 = k2.f491a;
        double[] dArr3 = dArr2;
        C0018g[] a4 = dVar2.a(1, this.f869c.b0("daysInYear"), i17 != -1 ? dArr2[i17 - 1] : d7, lVar.f1310a - (this.f871f.f1137j / 24.0d), getResources().getStringArray(R.array.planets));
        C0063v0 v0Var5 = this.g;
        double d8 = (((double) v0Var5.g) / 3600.0d) + (((double) v0Var5.f1134f) / 60.0d) + ((double) v0Var5.f1133e);
        C0063v0 v0Var6 = this.g;
        l lVar2 = new l(v0Var6.f1131c, v0Var6.f1130b, v0Var6.f1129a, d8);
        this.f880u = dVar.d(lVar2.f1310a, a3);
        this.f881v = dVar2.d(lVar2.f1310a, a4);
        int i18 = this.f871f.f1132d;
        if (i18 != -1) {
            double d9 = dArr3[i18 - 1];
            C0063v0 v0Var7 = this.f871f;
            double d10 = new l(v0Var7.f1131c, v0Var7.f1130b, v0Var7.f1129a, 5.5d).f1310a;
            m mVar = this.f869c;
            C0063v0 v0Var8 = this.f871f;
            double Z02 = mVar.Z0(d9 + 0.001388888888888889d, 80, false, d10, v0Var8.f1135h, v0Var8.f1136i);
            C0063v0 v0Var9 = this.f871f;
            o c02 = this.f869c.c0(d9, v0Var9.f1132d, k2, oVar4, Z02 - (v0Var9.f1137j / 24.0d));
            this.f872i = c02;
            d7 = c02.d()[this.f879t];
        }
        double[] dArr4 = new double[9];
        ((M1) oVar4.f26d).f516d = 80;
        N1 n13 = (N1) oVar4.f27e;
        System.arraycopy(n13.f538c, 0, dArr4, 0, 9);
        oVar4.k();
        LinearLayout linearLayout = (LinearLayout) this.f877r.findViewById(R.id.chart);
        linearLayout.removeAllViews();
        Canvas canvas = new Canvas(Bitmap.createBitmap(10, 10, Bitmap.Config.ARGB_8888));
        s sVar2 = new s(getContext());
        C0019g0 g0Var2 = new C0019g0(getContext());
        g0Var2.f857d = true;
        m mVar2 = this.f869c;
        double[] dArr5 = n13.f538c;
        Objects.requireNonNull(this.f870d);
        double[] dArr6 = n13.f538c;
        Objects.requireNonNull(this.f870d);
        mVar2.getClass();
        double I02 = m.I0((d7 + dArr5[1]) - dArr6[0], 360);
        StringBuilder sb5 = new StringBuilder("Fortuna Point:  ");
        LinearLayout linearLayout2 = linearLayout;
        double[] dArr7 = dArr4;
        sb5.append(getResources().getStringArray(R.array.sign_san)[(int) (I02 / 30.0d)]);
        StringBuilder c3 = f.c(sb5.toString(), ", ");
        String[] stringArray = getResources().getStringArray(R.array.stars);
        this.f869c.getClass();
        c3.append(stringArray[m.e0(I02)]);
        c3.append(" (");
        String[] stringArray2 = getResources().getStringArray(R.array.padas);
        this.f869c.getClass();
        StringBuilder c4 = f.c(com.google.common.math.a.j(c3, stringArray2[m.g0(I02)], ")"), ", ");
        int[] iArr2 = {-1, -1};
        String str = ")";
        c4.append(getResources().getStringArray(R.array.planets_shortform)[this.f869c.n0(I02, 0)]);
        StringBuilder c5 = f.c(c4.toString(), "/");
        Canvas canvas2 = canvas;
        c5.append(getResources().getStringArray(R.array.planets_shortform)[k(I02, 0)]);
        StringBuilder c6 = f.c(c5.toString(), "/");
        c6.append(getResources().getStringArray(R.array.planets_shortform)[k(I02, 1)]);
        StringBuilder c7 = f.c(c6.toString(), "/");
        c7.append(getResources().getStringArray(R.array.planets_shortform)[this.f869c.n0(I02, 3)]);
        String sb6 = c7.toString();
        if (this.f871f.f1132d == -1) {
            String str2 = str;
            StringBuilder c8 = f.c(com.google.common.math.a.g(sb6, "\nMoon Progress: "), " ");
            sVar = sVar2;
            g0Var = g0Var2;
            c8.append(getResources().getStringArray(R.array.sign_san)[(int) (this.f880u / 30.0d)]);
            StringBuilder c9 = f.c(c8.toString(), ", ");
            String[] stringArray3 = getResources().getStringArray(R.array.stars);
            m mVar3 = this.f869c;
            d2 = I02;
            double d11 = this.f880u;
            mVar3.getClass();
            c9.append(stringArray3[m.e0(d11)]);
            c9.append(" (");
            String[] stringArray4 = getResources().getStringArray(R.array.padas);
            m mVar4 = this.f869c;
            double d12 = this.f880u;
            mVar4.getClass();
            StringBuilder c10 = f.c(com.google.common.math.a.j(c9, stringArray4[m.g0(d12)], str2), ", ");
            c10.append(getResources().getStringArray(R.array.planets_shortform)[this.f869c.n0(this.f880u, 0)]);
            StringBuilder c11 = f.c(c10.toString(), "/");
            c11.append(getResources().getStringArray(R.array.planets_shortform)[k(this.f880u, 0)]);
            StringBuilder c12 = f.c(c11.toString(), "/");
            c12.append(getResources().getStringArray(R.array.planets_shortform)[k(this.f880u, 1)]);
            StringBuilder c13 = f.c(c12.toString(), "/");
            c13.append(getResources().getStringArray(R.array.planets_shortform)[this.f869c.n0(this.f880u, 3)]);
            StringBuilder c14 = f.c(com.google.common.math.a.g(c13.toString(), "\nLagna Progress: "), " ");
            c14.append(getResources().getStringArray(R.array.sign_san)[(int) (this.f881v / 30.0d)]);
            StringBuilder c15 = f.c(c14.toString(), ", ");
            String[] stringArray5 = getResources().getStringArray(R.array.stars);
            m mVar5 = this.f869c;
            double d13 = this.f881v;
            mVar5.getClass();
            c15.append(stringArray5[m.e0(d13)]);
            c15.append(" (");
            String[] stringArray6 = getResources().getStringArray(R.array.padas);
            m mVar6 = this.f869c;
            double d14 = this.f881v;
            mVar6.getClass();
            StringBuilder c16 = f.c(com.google.common.math.a.j(c15, stringArray6[m.g0(d14)], str2), ", ");
            c16.append(getResources().getStringArray(R.array.planets_shortform)[this.f869c.n0(this.f881v, 0)]);
            StringBuilder c17 = f.c(c16.toString(), "/");
            c17.append(getResources().getStringArray(R.array.planets_shortform)[k(this.f881v, 0)]);
            StringBuilder c18 = f.c(c17.toString(), "/");
            c18.append(getResources().getStringArray(R.array.planets_shortform)[k(this.f881v, 1)]);
            StringBuilder c19 = f.c(c18.toString(), "/");
            c19.append(getResources().getStringArray(R.array.planets_shortform)[this.f869c.n0(this.f881v, 3)]);
            sb6 = c19.toString();
        } else {
            sVar = sVar2;
            g0Var = g0Var2;
            d2 = I02;
        }
        TextView textView17 = (TextView) this.f877r.findViewById(R.id.firstTV);
        if (this.f869c.Q("YOGI")) {
            textView17.setText(getContext().getResources().getString(R.string.chartNote2));
            C0019g0 g0Var3 = g0Var;
            g0Var3.f858e = true;
            C0063v0 v0Var10 = this.f871f;
            double d15 = (((double) v0Var10.g) / 3600.0d) + (((double) v0Var10.f1134f) / 60.0d) + ((double) v0Var10.f1133e);
            C0063v0 v0Var11 = this.f871f;
            l lVar3 = new l(v0Var11.f1131c, v0Var11.f1130b, v0Var11.f1129a, d15);
            Context context4 = getContext();
            C0063v0 v0Var12 = this.f871f;
            g0Var = g0Var3;
            n12 = n13;
            iArr = this.f870d.f739y[new H(context4, lVar3, v0Var12.f1135h, v0Var12.f1136i, v0Var12.f1137j, v0Var12.f1138k).T()];
        } else {
            n12 = n13;
            iArr = iArr2;
        }
        TextView textView18 = (TextView) this.f877r.findViewById(R.id.fortuna);
        textView18.setVisibility(0);
        textView18.setText(sb6);
        textView18.setTypeface(Typeface.SANS_SERIF, 1);
        C0065w wVar = new C0065w(getContext());
        double d16 = d2;
        this.f869c.getClass();
        C0019g0 g0Var4 = g0Var;
        g0Var4.f859f = m.J0(oVar4.i(d16) + ((int) (d7 / 30.0d)), 12);
        g0Var4.g = d16;
        if (this.f871f.f1132d != -1) {
            Objects.requireNonNull(this.f870d);
            N1 n14 = n12;
            double d17 = n14.f536a;
            m mVar7 = this.f869c;
            int i19 = this.f879t;
            double[] d18 = this.f872i.d();
            mVar7.getClass();
            e2 = g0Var4.e(n14.g, n14.f541f, d17, m.O0(d18, i19), n14.f538c);
        } else {
            N1 n15 = n12;
            Objects.requireNonNull(this.f870d);
            double d19 = n15.f536a;
            m mVar8 = this.f869c;
            int i20 = this.f879t;
            double[] d20 = oVar4.d();
            mVar8.getClass();
            e2 = g0Var4.e(n15.g, n15.f541f, d19, m.O0(d20, i20), n15.f538c);
            if (this.f869c.Q("MOON_PROGRESSION")) {
                StringBuilder sb7 = new StringBuilder();
                int i21 = (int) (this.f880u / 30.0d);
                sb7.append(e2[i21]);
                sb7.append(" MP");
                sb7.append(i(this.f880u));
                e2[i21] = sb7.toString();
            }
            if (this.f869c.Q("LAGNA_PROGRESSION")) {
                StringBuilder sb8 = new StringBuilder();
                int i22 = (int) (this.f881v / 30.0d);
                sb8.append(e2[i22]);
                sb8.append(" LP");
                sb8.append(i(this.f881v));
                e2[i22] = sb8.toString();
            }
        }
        String[] strArr = e2;
        if (this.f871f.f1132d != -1) {
            Objects.requireNonNull(this.f870d);
            int z2 = (int) (sVar.z(d7, 0) / 30.0d);
            wVar.q(strArr, z2, iArr, 0, "Placidus Chart\n\n" + getResources().getString(R.string.prashnaNo) + String.valueOf(this.f871f.f1132d));
        } else {
            Objects.requireNonNull(this.f870d);
            wVar.q(strArr, (int) (sVar.z(d7, 0) / 30.0d), iArr, 0, "Placidus Chart");
        }
        wVar.draw(canvas2);
        int d02 = this.f869c.d0("CHART_STYLE");
        if (d02 == 1 || d02 == 2) {
            m mVar9 = this.f869c;
            int i23 = this.f870d.f732r;
            mVar9.getClass();
            i2 = (int) (((float) i23) * 2.0f);
        } else {
            i2 = 0;
        }
        linearLayout2.addView(wVar, this.f869c.k0(), this.f869c.k0() + i2);
        LinearLayout linearLayout3 = (LinearLayout) this.f877r.findViewById(R.id.holder);
        linearLayout3.removeAllViews();
        linearLayout3.addView(g(getResources().getStringArray(R.array.planetTable2), dArr7));
        String[] strArr2 = new String[13];
        System.arraycopy(getResources().getStringArray(R.array.bhavaDetails), 0, strArr2, 1, 12);
        strArr2[0] = getResources().getString(R.string.bhava);
        oVar4.i(d7);
        if (this.f871f.f1132d != -1) {
            LinearLayout linearLayout4 = (LinearLayout) this.f877r.findViewById(R.id.chartAfterTable);
            linearLayout4.removeAllViews();
            m mVar10 = this.f869c;
            int i24 = this.f879t;
            double[] d21 = this.f872i.d();
            mVar10.getClass();
            linearLayout4.addView(g(strArr2, m.O0(d21, i24)));
        } else {
            LinearLayout linearLayout5 = (LinearLayout) this.f877r.findViewById(R.id.chartAfterTable);
            linearLayout5.removeAllViews();
            m mVar11 = this.f869c;
            int i25 = this.f879t;
            double[] d22 = oVar4.d();
            mVar11.getClass();
            linearLayout5.addView(g(strArr2, m.O0(d22, i25)));
        }
        return this.f877r;
    }

    public final View g(String[] strArr, double[] dArr) {
        double[] dArr2 = dArr;
        C0041n1 n1Var = new C0041n1(getContext());
        View inflate = getLayoutInflater().inflate(R.layout.chart_table_holder, (ViewGroup) null);
        char c3 = 2;
        int[] iArr = new int[2];
        iArr[1] = 1;
        iArr[0] = dArr2.length + 1;
        Class<String> cls = String.class;
        n1Var.f1000o = (String[][]) Array.newInstance(cls, iArr);
        int i2 = 0;
        while (true) {
            String[][] strArr2 = n1Var.f1000o;
            if (i2 >= strArr2.length) {
                break;
            }
            strArr2[i2][0] = strArr[i2];
            i2++;
        }
        n1Var.f988a = new int[]{(int) getResources().getDimension(R.dimen.dp80)};
        int[] iArr2 = new int[2];
        iArr2[1] = 7;
        iArr2[0] = dArr2.length + 1;
        String[][] strArr3 = (String[][]) Array.newInstance(cls, iArr2);
        n1Var.f1001p = strArr3;
        strArr3[0][0] = getResources().getString(R.string.Longitude);
        n1Var.f1001p[0][1] = getResources().getString(R.string.rashisign);
        n1Var.f1001p[0][2] = getResources().getString(R.string.star);
        n1Var.f1001p[0][3] = getResources().getString(R.string.sl);
        n1Var.f1001p[0][4] = getResources().getString(R.string.subl);
        n1Var.f1001p[0][5] = getResources().getString(R.string.ssl);
        n1Var.f1001p[0][6] = "SSS Lord";
        int i3 = 1;
        while (true) {
            String[][] strArr4 = n1Var.f1001p;
            if (i3 < strArr4.length) {
                String[] strArr5 = strArr4[i3];
                m mVar = this.f869c;
                int i4 = i3 - 1;
                double d2 = dArr2[i4];
                mVar.getClass();
                strArr5[0] = m.u0(m.I0(d2, 30));
                n1Var.f1001p[i3][1] = getResources().getStringArray(R.array.sign_san)[(int) (dArr2[i4] / 30.0d)];
                String[] strArr6 = n1Var.f1001p[i3];
                StringBuilder sb = new StringBuilder();
                String[] stringArray = getResources().getStringArray(R.array.stars);
                m mVar2 = this.f869c;
                double d3 = dArr2[i4];
                mVar2.getClass();
                sb.append(stringArray[m.e0(d3)]);
                sb.append(" (");
                String[] stringArray2 = getResources().getStringArray(R.array.padas);
                m mVar3 = this.f869c;
                double d4 = dArr2[i4];
                mVar3.getClass();
                strArr6[c3] = com.google.common.math.a.j(sb, stringArray2[m.g0(d4)], ")");
                n1Var.f1001p[i3][3] = getResources().getStringArray(R.array.planets)[this.f869c.n0(dArr2[i4], 0)];
                n1Var.f1001p[i3][4] = getResources().getStringArray(R.array.planets)[k(dArr2[i4], 0)];
                n1Var.f1001p[i3][5] = getResources().getStringArray(R.array.planets)[k(dArr2[i4], 1)];
                n1Var.f1001p[i3][6] = getResources().getStringArray(R.array.planets)[this.f869c.n0(dArr2[i4], 3)];
                i3++;
                c3 = 2;
            } else {
                n1Var.g = new int[]{(int) getResources().getDimension(R.dimen.dp90), (int) getResources().getDimension(R.dimen.dp90), (int) getResources().getDimension(R.dimen.dp120), (int) getResources().getDimension(R.dimen.dp90), (int) getResources().getDimension(R.dimen.dp90), (int) getResources().getDimension(R.dimen.dp90), (int) getResources().getDimension(R.dimen.dp90)};
                n1Var.f1011z = R.id.table;
                n1Var.f1010y = R.id.freeze;
                return this.f869c.r(inflate, n1Var);
            }
        }
    }

    /* JADX WARNING: type inference failed for: r1v9, types: [java.lang.Object, H0.g1] */
    /* JADX WARNING: type inference failed for: r1v13, types: [java.lang.Object, H0.g1] */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x00db  */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x00ea  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0122  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0155  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0188  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void h() {
        /*
            r13 = this;
            C0.m r0 = r13.f869c
            android.content.ContentValues r0 = r0.S()
            H0.v0 r1 = r13.f871f
            java.lang.String r1 = r1.f1148v
            r2 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            r4 = 0
            java.lang.String r6 = "dst"
            java.lang.String r7 = "gmt"
            java.lang.String r8 = "latitude"
            java.lang.String r9 = "longitude"
            if (r1 == 0) goto L_0x0070
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L_0x0070
            C0.m r1 = r13.f869c
            H0.v0 r10 = r13.f871f
            java.lang.String r10 = r10.f1148v
            android.content.ContentValues r1 = r1.j0(r10)
            H0.v0 r10 = r13.f871f
            C0.m r11 = r13.f869c
            java.lang.String r12 = r10.f1148v
            double r11 = r11.P(r12)
            r10.f1140m = r11
            if (r1 == 0) goto L_0x006d
            H0.v0 r2 = r13.f871f
            java.lang.String r3 = "RP"
            java.lang.Double r3 = r1.getAsDouble(r3)
            double r3 = r3.doubleValue()
            r2.f1139l = r3
            H0.v0 r2 = r13.f871f
            java.lang.String r3 = "rplongitude"
            double r3 = j(r1, r0, r3, r9)
            r2.n = r3
            H0.v0 r2 = r13.f871f
            java.lang.String r3 = "rplatitude"
            double r3 = j(r1, r0, r3, r8)
            r2.f1141o = r3
            H0.v0 r2 = r13.f871f
            java.lang.String r3 = "rptimezone"
            double r3 = j(r1, r0, r3, r7)
            r2.f1142p = r3
            H0.v0 r2 = r13.f871f
            java.lang.String r3 = "rpdst"
            double r0 = j(r1, r0, r3, r6)
            r2.f1143q = r0
            goto L_0x00a0
        L_0x006d:
            H0.v0 r1 = r13.f871f
            goto L_0x0074
        L_0x0070:
            H0.v0 r1 = r13.f871f
            r1.f1140m = r4
        L_0x0074:
            r1.f1139l = r4
            java.lang.Double r4 = r0.getAsDouble(r9)
            double r4 = r4.doubleValue()
            r1.n = r4
            H0.v0 r1 = r13.f871f
            java.lang.Double r4 = r0.getAsDouble(r8)
            double r4 = r4.doubleValue()
            r1.f1141o = r4
            H0.v0 r1 = r13.f871f
            double r2 = A.a.f(r0, r7, r2)
            r1.f1142p = r2
            H0.v0 r1 = r13.f871f
            java.lang.Double r0 = r0.getAsDouble(r6)
            double r2 = r0.doubleValue()
            r1.f1143q = r2
        L_0x00a0:
            android.view.View r0 = r13.f877r
            r1 = 2131296548(0x7f090124, float:1.8211016E38)
            android.view.View r0 = r0.findViewById(r1)
            android.widget.Button r0 = (android.widget.Button) r0
            r13.f873j = r0
            android.view.View r0 = r13.f877r
            r1 = 2131296561(0x7f090131, float:1.8211042E38)
            android.view.View r0 = r0.findViewById(r1)
            android.widget.Button r0 = (android.widget.Button) r0
            r13.f874o = r0
            android.view.View r0 = r13.f877r
            r1 = 2131297504(0x7f0904e0, float:1.8212955E38)
            android.view.View r0 = r0.findViewById(r1)
            android.widget.Button r0 = (android.widget.Button) r0
            r13.f875p = r0
            android.view.View r0 = r13.f877r
            r1 = 2131297518(0x7f0904ee, float:1.8212983E38)
            android.view.View r0 = r0.findViewById(r1)
            android.widget.Button r0 = (android.widget.Button) r0
            r13.f876q = r0
            H0.v0 r0 = r13.f871f
            int r0 = r0.f1132d
            r1 = -1
            if (r0 == r1) goto L_0x00ea
            android.view.View r0 = r13.f877r
            r1 = 2131297503(0x7f0904df, float:1.8212953E38)
            android.view.View r0 = r0.findViewById(r1)
            r1 = 8
            r0.setVisibility(r1)
            goto L_0x0116
        L_0x00ea:
            android.widget.Button r0 = r13.f873j
            r0.setOnClickListener(r13)
            android.widget.Button r0 = r13.f874o
            r0.setOnClickListener(r13)
            android.widget.Button r0 = r13.f875p
            r0.setOnClickListener(r13)
            android.widget.Button r0 = r13.f876q
            r0.setOnClickListener(r13)
            android.view.View r0 = r13.f877r
            r1 = 2131297525(0x7f0904f5, float:1.8212997E38)
            android.view.View r0 = r0.findViewById(r1)
            r0.setOnClickListener(r13)
            android.view.View r0 = r13.f877r
            r1 = 2131297285(0x7f090405, float:1.821251E38)
            android.view.View r0 = r0.findViewById(r1)
            r0.setOnClickListener(r13)
        L_0x0116:
            H0.v0 r0 = r13.f871f
            double r0 = r0.f1140m
            r2 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r4 = 4633641066610819072(0x404e000000000000, double:60.0)
            if (r0 <= 0) goto L_0x014d
            I0.l r0 = new I0.l
            r0.<init>()
            H0.v0 r1 = r13.f871f
            double r6 = r1.f1140m
            r0.j(r6)
            H0.v0 r1 = r13.f871f
            int r6 = r0.f1314e
            r1.f1129a = r6
            int r6 = r0.f1313d
            r1.f1130b = r6
            int r6 = r0.f1312c
            r1.f1131c = r6
            double r6 = r0.f1315f
            int r0 = (int) r6
            double r8 = (double) r0
            double r6 = r6 - r8
            double r6 = r6 * r4
            int r8 = (int) r6
            double r9 = (double) r8
            double r6 = r6 - r9
            double r6 = r6 * r4
            int r6 = (int) r6
            r1.f1133e = r0
            r1.f1134f = r8
            r1.g = r6
        L_0x014d:
            H0.v0 r0 = r13.f871f
            double r0 = r0.f1139l
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L_0x0188
            I0.l r0 = new I0.l
            r0.<init>()
            H0.v0 r1 = r13.f871f
            double r1 = r1.f1139l
            r0.j(r1)
            H0.g1 r1 = new H0.g1
            r1.<init>()
            r13.f878s = r1
            int r2 = r0.f1314e
            r1.f860a = r2
            int r2 = r0.f1313d
            r1.f861b = r2
            int r2 = r0.f1312c
            r1.f862c = r2
            double r2 = r0.f1315f
            int r0 = (int) r2
            double r6 = (double) r0
            double r2 = r2 - r6
            double r2 = r2 * r4
            int r6 = (int) r2
            double r7 = (double) r6
            double r2 = r2 - r7
            double r2 = r2 * r4
            int r2 = (int) r2
            int r2 = r2 + 1
            r1.f863d = r0
            r1.f864e = r6
            r1.f865f = r2
            goto L_0x01d3
        L_0x0188:
            I0.l r0 = new I0.l
            r0.<init>()
            double r1 = r0.f1310a
            H0.v0 r3 = r13.f871f
            double r6 = r3.f1142p
            r8 = 4627448617123184640(0x4038000000000000, double:24.0)
            double r6 = r6 / r8
            double r1 = r1 - r6
            r0.j(r1)
            H0.g1 r1 = new H0.g1
            r1.<init>()
            r13.f878s = r1
            int r2 = r0.f1314e
            r1.f860a = r2
            int r2 = r0.f1313d
            r1.f861b = r2
            int r2 = r0.f1312c
            r1.f862c = r2
            double r2 = r0.f1315f
            int r6 = (int) r2
            double r7 = (double) r6
            double r2 = r2 - r7
            double r2 = r2 * r4
            int r7 = (int) r2
            double r8 = (double) r7
            double r2 = r2 - r8
            double r2 = r2 * r4
            int r2 = (int) r2
            int r2 = r2 + 1
            r1.f863d = r6
            r1.f864e = r7
            r1.f865f = r2
            H0.v0 r1 = r13.f871f
            double r2 = r0.f1310a
            r1.f1139l = r2
            java.lang.String r0 = r1.f1148v
            if (r0 == 0) goto L_0x01d3
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L_0x01d3
            r13.l()
        L_0x01d3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.C0023h1.h():void");
    }

    public final String i(double d2) {
        StringBuilder sb = new StringBuilder();
        this.f869c.getClass();
        sb.append(String.valueOf((int) m.I0(d2, 30)));
        sb.append("°");
        sb.append(String.valueOf((int) ((d2 - ((double) ((int) d2))) * 60.0d)));
        sb.append("'");
        return sb.toString();
    }

    public final int k(double d2, int i2) {
        double d3 = d2;
        J j2 = new J(8, 8, 0.04537037d);
        J j3 = new J(8, 5, 0.175d);
        J j4 = new J(8, 0, 0.213888889d);
        J j5 = new J(8, 1, 0.278703704d);
        J j6 = new J(8, 2, 0.324074074d);
        J j7 = j4;
        J j8 = new J(8, 7, 0.440740741d);
        J j9 = new J(8, 4, 0.544444444d);
        J j10 = new J(8, 6, 0.667592593d);
        J j11 = new J(8, 3, 0.777777778d);
        J j12 = j10;
        J j13 = new J(5, 5, 1.148148148d);
        J j14 = j9;
        J j15 = new J(5, 0, 1.259259259d);
        J j16 = j13;
        J j17 = new J(5, 1, 1.444444444d);
        J j18 = new J(5, 2, 1.574074074d);
        J j19 = new J(5, 7, 1.907407407d);
        J j20 = new J(5, 4, 2.203703704d);
        J j21 = new J(5, 3, 2.87037037d);
        J j22 = new J(5, 6, 2.555555556d);
        J j23 = new J(5, 8, 3.0d);
        J j24 = new J(0, 0, 3.033333333d);
        J j25 = new J(0, 1, 3.088888889d);
        J j26 = new J(0, 2, 3.127777778d);
        J j27 = new J(0, 7, 3.227777778d);
        J j28 = new J(0, 4, 3.316666667d);
        J j29 = new J(0, 6, 3.422222222d);
        J j30 = new J(0, 3, 3.516666667d);
        J j31 = new J(0, 8, 3.555555556d);
        J j32 = new J(0, 5, 3.666666667d);
        J j33 = new J(1, 1, 3.759259259d);
        J j34 = new J(1, 2, 3.824074074d);
        J j35 = new J(1, 7, 3.990740741d);
        J j36 = new J(1, 4, 4.138888889d);
        J j37 = new J(1, 6, 4.314814815d);
        J j38 = new J(1, 3, 4.472222222d);
        J j39 = new J(1, 8, 4.537037037d);
        J j40 = new J(1, 5, 4.722222222d);
        J j41 = j5;
        J j42 = new J(1, 0, 4.777777778d);
        J j43 = new J(2, 2, 4.823148148d);
        J j44 = j40;
        J j45 = new J(2, 7, 4.939814815d);
        J j46 = new J(2, 4, 5.043518519d);
        J j47 = new J(2, 6, 5.166666667d);
        J j48 = new J(2, 3, 5.276851852d);
        J j49 = new J(2, 8, 5.322222222d);
        J j50 = new J(2, 5, 5.451851852d);
        J j51 = new J(2, 0, 5.490740741d);
        J j52 = new J(2, 1, 5.555555556d);
        J j53 = new J(7, 7, 5.855555556d);
        J j54 = j52;
        J j55 = new J(7, 4, 6.122222222d);
        J j56 = new J(7, 6, 6.438888889d);
        J j57 = new J(7, 3, 6.722222222d);
        J j58 = new J(7, 8, 6.838888889d);
        J j59 = new J(7, 5, 7.172222222d);
        J j60 = new J(7, 0, 7.272222222d);
        J j61 = new J(7, 1, 7.438888889d);
        J j62 = new J(7, 2, 7.555555556d);
        J j63 = new J(4, 4, 7.792592593d);
        J j64 = j60;
        J j65 = new J(4, 6, 8.074074074d);
        J j66 = new J(4, 3, 8.325925926d);
        J j67 = new J(4, 8, 8.42962963d);
        J j68 = new J(4, 5, 8.725925926d);
        J j69 = new J(4, 0, 8.814814815d);
        J j70 = new J(4, 1, 8.962962963d);
        J j71 = new J(4, 2, 9.066666667d);
        J j72 = new J(4, 7, 9.333333333d);
        J j73 = new J(6, 6, 9.667592593d);
        J j74 = j70;
        J j75 = new J(6, 3, 9.966666667d);
        J j76 = new J(6, 8, 10.08981481d);
        J j77 = new J(6, 5, 10.44166667d);
        J j78 = new J(6, 0, 10.54722222d);
        J j79 = new J(6, 1, 10.72314815d);
        J j80 = new J(6, 2, 10.8462963d);
        J j81 = new J(6, 7, 11.16296296d);
        J j82 = new J(6, 4, 11.44444444d);
        J j83 = new J(3, 3, 11.71203704d);
        J j84 = new J(3, 8, 11.82222222d);
        J j85 = new J(3, 5, 12.13703704d);
        J j86 = new J(3, 0, 12.23148148d);
        J j87 = new J(3, 1, 12.38888889d);
        J j88 = new J(3, 2, 12.49907407d);
        J j89 = new J(3, 7, 12.78240741d);
        J j90 = new J(3, 4, 13.03425926d);
        J j91 = new J(3, 6, 13.33333333d);
        J j92 = new J(5, 5, 13.7037037d);
        J j93 = new J(5, 0, 13.81481481d);
        J j94 = new J(5, 1, 14.0d);
        J j95 = new J(5, 2, 14.12962963d);
        J j96 = new J(5, 7, 14.46296296d);
        J j97 = new J(5, 4, 14.75925926d);
        J j98 = new J(5, 6, 15.11111111d);
        J j99 = new J(5, 3, 15.42592593d);
        J j100 = new J(5, 8, 15.55555556d);
        J j101 = j93;
        J j102 = new J(0, 0, 15.58888889d);
        J j103 = new J(0, 1, 15.64444444d);
        J j104 = new J(0, 2, 15.68333333d);
        J j105 = new J(0, 7, 15.78333333d);
        J j106 = new J(0, 4, 15.87222222d);
        J j107 = new J(0, 6, 15.97777778d);
        J j108 = new J(0, 3, 16.07222222d);
        J j109 = new J(0, 8, 16.11111111d);
        J j110 = new J(0, 5, 16.22222222d);
        J j111 = new J(1, 1, 16.31481481d);
        J j112 = new J(1, 2, 16.37962963d);
        J j113 = new J(1, 7, 16.5462963d);
        J j114 = new J(1, 4, 16.69444444d);
        J j115 = new J(1, 6, 16.87037037d);
        J j116 = new J(1, 3, 17.02777778d);
        J j117 = new J(1, 8, 17.09259259d);
        J j118 = new J(1, 5, 17.27777778d);
        J j119 = j43;
        J j120 = new J(1, 0, 17.33333333d);
        J j121 = new J(2, 2, 17.3787037d);
        J j122 = j118;
        J j123 = new J(2, 7, 17.49537037d);
        J j124 = new J(2, 4, 17.59907407d);
        J j125 = new J(2, 6, 17.72222222d);
        J j126 = new J(2, 3, 17.83240741d);
        J j127 = new J(2, 8, 17.87777778d);
        J j128 = new J(2, 5, 18.00740741d);
        J j129 = new J(2, 0, 18.0462963d);
        J j130 = new J(2, 1, 18.11111111d);
        J j131 = new J(7, 7, 18.41111111d);
        J j132 = j130;
        J j133 = new J(7, 4, 18.67777778d);
        J j134 = new J(7, 6, 18.99444444d);
        J j135 = new J(7, 3, 19.27777778d);
        J j136 = new J(7, 8, 19.39444444d);
        J j137 = new J(7, 5, 19.72777778d);
        J j138 = new J(7, 0, 19.82777778d);
        J j139 = new J(7, 1, 19.99444444d);
        J j140 = new J(7, 2, 20.11111111d);
        J j141 = new J(4, 4, 20.34814815d);
        J j142 = j138;
        J j143 = new J(4, 6, 20.62962963d);
        J j144 = new J(4, 3, 20.88148148d);
        J j145 = new J(4, 8, 20.98518519d);
        J j146 = new J(4, 5, 21.28148148d);
        J j147 = new J(4, 0, 21.37037037d);
        J j148 = new J(4, 1, 21.51851852d);
        J j149 = new J(4, 2, 21.62222222d);
        J j150 = new J(4, 7, 21.88888889d);
        J j151 = new J(6, 6, 22.22314815d);
        J j152 = j148;
        J j153 = new J(6, 3, 22.52222222d);
        J j154 = new J(6, 8, 22.64537037d);
        J j155 = new J(6, 5, 22.99722222d);
        J j156 = new J(6, 0, 23.10277778d);
        J j157 = new J(6, 1, 23.2787037d);
        J j158 = new J(6, 2, 23.40185185d);
        J j159 = new J(6, 7, 23.71851852d);
        J j160 = new J(6, 4, 24.0d);
        J j161 = new J(3, 3, 24.26759259d);
        J j162 = new J(3, 8, 24.37777778d);
        J j163 = new J(3, 5, 24.69259259d);
        J j164 = j156;
        J j165 = new J(3, 0, 24.78703704d);
        J j166 = new J(3, 1, 24.94444444d);
        J j167 = new J(3, 2, 25.05462963d);
        J j168 = new J(3, 7, 25.33796296d);
        J j169 = new J(3, 4, 25.58981481d);
        J j170 = new J(3, 6, 25.88888889d);
        J j171 = new J(8, 8, 25.93425926d);
        J j172 = j166;
        J j173 = new J(8, 5, 26.06388889d);
        J j174 = new J(8, 0, 26.10277778d);
        J j175 = new J(8, 1, 26.16759259d);
        J j176 = new J(8, 2, 26.21296296d);
        J j177 = new J(8, 7, 26.32962963d);
        J j178 = new J(8, 4, 26.43333333d);
        J j179 = new J(8, 6, 26.55648148d);
        J j180 = new J(8, 3, 26.66666667d);
        J j181 = new J(0, 0, 26.7d);
        J j182 = new J(0, 1, 26.75555556d);
        J j183 = new J(0, 2, 26.79444444d);
        J j184 = new J(0, 7, 26.89444444d);
        J j185 = new J(0, 4, 26.98333333d);
        J j186 = new J(0, 6, 27.08888889d);
        J j187 = new J(0, 3, 27.18333333d);
        J j188 = new J(0, 8, 27.22222222d);
        J j189 = new J(0, 5, 27.33333333d);
        J j190 = new J(1, 1, 27.42592593d);
        J j191 = new J(1, 2, 27.49074074d);
        J j192 = new J(1, 7, 27.65740741d);
        J j193 = new J(1, 4, 27.80555556d);
        J j194 = new J(1, 6, 27.98148148d);
        J j195 = new J(1, 3, 28.13888889d);
        J j196 = new J(1, 8, 28.2037037d);
        J j197 = new J(1, 5, 28.38888889d);
        J j198 = new J(1, 0, 28.44444444d);
        J j199 = new J(2, 2, 28.48981481d);
        J j200 = j190;
        J j201 = new J(2, 7, 28.60648148d);
        J j202 = new J(2, 4, 28.71018519d);
        J j203 = new J(2, 6, 28.83333333d);
        J j204 = new J(2, 3, 28.94351852d);
        J j205 = new J(2, 8, 28.98888889d);
        J j206 = new J(2, 5, 29.11851852d);
        J j207 = new J(2, 0, 29.15740741d);
        J j208 = new J(2, 1, 29.22222222d);
        J j209 = j208;
        J[] jArr = {j2, j3, j7, j41, j6, j8, j14, j12, j11, j16, j15, j17, j18, j19, j20, j22, j21, j23, j24, j25, j26, j27, j28, j29, j30, j31, j32, j33, j34, j35, j36, j37, j38, j39, j44, j42, j119, j45, j46, j47, j48, j49, j50, j51, j54, j53, j55, j56, j57, j58, j59, j64, j61, j62, j63, j65, j66, j67, j68, j69, j74, j71, j72, j73, j75, j76, j77, j78, j79, j80, j81, j82, j83, j84, j85, j86, j87, j88, j89, j90, j91, j92, j101, j94, j95, j96, j97, j98, j99, j100, j102, j103, j104, j105, j106, j107, j108, j109, j110, j111, j112, j113, j114, j115, j116, j117, j122, j120, j121, j123, j124, j125, j126, j127, j128, j129, j132, j131, j133, j134, j135, j136, j137, j142, j139, j140, j141, j143, j144, j145, j146, j147, j152, j149, j150, j151, j153, j154, j155, j164, j157, j158, j159, j160, j161, j162, j163, j165, j172, j167, j168, j169, j170, j171, j173, j174, j175, j176, j177, j178, j179, j180, j181, j182, j183, j184, j185, j186, j187, j188, j189, j200, j191, j192, j193, j194, j195, j196, j197, j198, j199, j201, j202, j203, j204, j205, j206, j207, j209, new J(7, 7, 29.52222222d), new J(7, 4, 29.78888889d), new J(7, 6, 30.0d)};
        J j210 = new J(7, 6, 0.105555556d);
        J j211 = new J(7, 3, 0.388888889d);
        J j212 = new J(7, 8, 0.505555556d);
        J j213 = new J(7, 5, 0.838888889d);
        J j214 = new J(7, 0, 0.938888889d);
        J j215 = new J(7, 1, 1.105555556d);
        J j216 = new J(7, 2, 1.222222222d);
        J j217 = new J(4, 4, 1.459259259d);
        J[] jArr2 = jArr;
        J j218 = new J(4, 6, 1.740740741d);
        J j219 = j217;
        J j220 = new J(4, 3, 1.992592593d);
        J j221 = new J(4, 8, 2.096296296d);
        J j222 = new J(4, 5, 2.392592593d);
        J j223 = new J(4, 0, 2.481481481d);
        J j224 = new J(4, 1, 2.62962963d);
        J j225 = new J(4, 2, 2.733333333d);
        J j226 = j213;
        J j227 = new J(4, 7, 3.0d);
        J j228 = j225;
        J j229 = new J(6, 6, 3.334259259d);
        J j230 = new J(6, 3, 3.633333333d);
        J j231 = new J(6, 8, 3.756481481d);
        J j232 = new J(6, 5, 4.108333333d);
        J j233 = new J(6, 0, 4.213888889d);
        J j234 = new J(6, 1, 4.389814815d);
        J j235 = j227;
        J j236 = new J(6, 2, 4.512962963d);
        J[] jArr3 = jArr2;
        J j237 = new J(6, 7, 4.82962963d);
        J j238 = new J(6, 4, 5.111111111d);
        J j239 = new J(3, 3, 5.378703704d);
        J j240 = new J(3, 8, 5.488888889d);
        J j241 = new J(3, 5, 5.803703704d);
        J j242 = j236;
        J j243 = new J(3, 0, 5.898148148d);
        J j244 = j234;
        J j245 = new J(3, 1, 6.055555556d);
        J j246 = j241;
        J j247 = new J(3, 2, 6.165740741d);
        J j248 = new J(3, 7, 6.449074074d);
        J j249 = new J(3, 4, 6.700925926d);
        J j250 = new J(3, 6, 7.0d);
        J j251 = new J(8, 8, 7.04537037d);
        J j252 = j245;
        J j253 = new J(8, 5, 7.175d);
        J j254 = new J(8, 0, 7.213888889d);
        J j255 = j251;
        J j256 = new J(8, 1, 7.278703704d);
        J j257 = new J(8, 2, 7.324074074d);
        J j258 = new J(8, 7, 7.440740741d);
        J j259 = new J(8, 4, 7.544444444d);
        J j260 = new J(8, 6, 7.667592593d);
        J j261 = new J(8, 3, 7.777777778d);
        J j262 = new J(5, 5, 8.148148148d);
        J j263 = new J(5, 0, 8.259259259d);
        J j264 = new J(5, 1, 8.444444444d);
        J j265 = new J(5, 2, 8.574074074d);
        J j266 = new J(5, 7, 8.907407407d);
        J j267 = new J(5, 4, 9.203703704d);
        J j268 = new J(5, 6, 9.555555556d);
        J j269 = new J(5, 3, 9.87037037d);
        J j270 = new J(5, 8, 10.0d);
        J j271 = j254;
        J j272 = new J(1, 1, 10.09259259d);
        J j273 = new J(1, 2, 10.15740741d);
        J j274 = new J(1, 7, 10.32407407d);
        J j275 = new J(1, 4, 10.47222222d);
        J j276 = new J(1, 6, 10.64814815d);
        J j277 = new J(1, 3, 10.80555556d);
        J j278 = new J(1, 8, 10.87037037d);
        J j279 = new J(1, 5, 11.05555556d);
        J j280 = new J(1, 0, 11.11111111d);
        J j281 = new J(2, 2, 11.15648148d);
        J j282 = j270;
        J j283 = new J(2, 7, 11.27314815d);
        J j284 = new J(2, 4, 11.37685185d);
        J j285 = new J(2, 6, 11.5d);
        J j286 = new J(2, 3, 11.61018519d);
        J j287 = new J(2, 8, 11.65555556d);
        J j288 = j281;
        J j289 = new J(2, 5, 11.78518519d);
        J j290 = new J(2, 1, 11.88888889d);
        J j291 = new J(7, 7, 12.18888889d);
        J j292 = new J(7, 4, 12.45555556d);
        J j293 = new J(7, 6, 12.77222222d);
        J j294 = new J(7, 3, 13.05555556d);
        J j295 = new J(7, 8, 13.17222222d);
        J j296 = new J(7, 5, 13.50555556d);
        J j297 = new J(7, 0, 13.60555556d);
        J j298 = new J(2, 0, 11.82407407d);
        J j299 = new J(7, 1, 13.77222222d);
        J j300 = j297;
        J j301 = new J(7, 2, 13.88888889d);
        J j302 = new J(4, 4, 14.12592593d);
        J j303 = j299;
        J j304 = new J(4, 6, 14.40740741d);
        J j305 = new J(4, 3, 14.65925926d);
        J j306 = new J(4, 8, 14.76296296d);
        J j307 = new J(4, 5, 15.05925926d);
        J j308 = new J(4, 0, 15.14814815d);
        J j309 = new J(4, 1, 15.2962963d);
        J j310 = j302;
        J j311 = new J(4, 2, 15.4d);
        J j312 = new J(4, 7, 15.66666667d);
        J j313 = new J(6, 6, 16.00092593d);
        J j314 = j309;
        J j315 = new J(6, 3, 16.3d);
        J j316 = new J(6, 8, 16.42314815d);
        J j317 = new J(6, 5, 16.775d);
        J j318 = new J(6, 0, 16.88055556d);
        J j319 = j313;
        J j320 = new J(6, 1, 17.05648148d);
        J j321 = new J(6, 2, 17.17962963d);
        J j322 = new J(6, 7, 17.4962963d);
        J j323 = new J(6, 4, 17.77777778d);
        J j324 = new J(3, 3, 18.04537037d);
        J j325 = new J(3, 8, 18.15555556d);
        J j326 = new J(3, 5, 18.47037037d);
        J j327 = j318;
        J j328 = new J(3, 0, 18.56481481d);
        J j329 = new J(3, 1, 18.72222222d);
        J j330 = j326;
        J j331 = new J(3, 2, 18.83240741d);
        J j332 = new J(3, 7, 19.11574074d);
        J j333 = new J(3, 4, 19.36759259d);
        J j334 = new J(3, 6, 19.66666667d);
        J j335 = new J(8, 8, 19.71203704d);
        J j336 = j329;
        J j337 = new J(8, 5, 19.84166667d);
        J j338 = new J(8, 0, 19.88055556d);
        J j339 = j335;
        J j340 = new J(8, 1, 19.94537037d);
        J j341 = new J(8, 2, 19.99074074d);
        J j342 = new J(8, 7, 20.10740741d);
        J j343 = new J(8, 4, 20.21111111d);
        J j344 = new J(8, 6, 20.33425926d);
        J j345 = new J(8, 3, 20.44444444d);
        J j346 = new J(5, 5, 20.81481481d);
        J j347 = new J(5, 0, 20.92592593d);
        J j348 = new J(5, 1, 21.11111111d);
        J j349 = new J(5, 2, 21.24074074d);
        J j350 = new J(5, 7, 21.57407407d);
        J j351 = new J(5, 4, 21.87037037d);
        J j352 = new J(5, 6, 22.22222222d);
        J j353 = new J(5, 3, 22.53703704d);
        J j354 = new J(5, 8, 22.66666667d);
        J j355 = j338;
        J j356 = new J(0, 0, 22.7d);
        J j357 = new J(0, 1, 22.75555556d);
        J j358 = j354;
        J j359 = new J(0, 2, 22.79444444d);
        J j360 = new J(0, 7, 22.89444444d);
        J j361 = new J(0, 4, 22.98333333d);
        J j362 = new J(0, 6, 23.08888889d);
        J j363 = new J(0, 3, 23.18333333d);
        J j364 = new J(0, 8, 23.22222222d);
        J j365 = new J(0, 5, 23.33333333d);
        J j366 = new J(2, 2, 23.3787037d);
        J j367 = new J(2, 7, 23.49537037d);
        J j368 = new J(2, 4, 23.59907407d);
        J j369 = new J(2, 6, 23.72222222d);
        J j370 = new J(2, 3, 23.83240741d);
        J j371 = new J(2, 8, 23.87777778d);
        J j372 = j214;
        J j373 = new J(2, 5, 24.00740741d);
        J j374 = new J(2, 1, 24.11111111d);
        J j375 = new J(2, 0, 24.0462963d);
        J j376 = j374;
        J j377 = new J(7, 4, 24.67777778d);
        J j378 = new J(7, 6, 24.99444444d);
        J j379 = new J(7, 3, 25.27777778d);
        J j380 = new J(7, 8, 25.39444444d);
        J j381 = new J(7, 5, 25.72777778d);
        J j382 = new J(7, 0, 25.82777778d);
        J j383 = j381;
        J j384 = new J(7, 7, 24.41111111d);
        J j385 = new J(7, 2, 26.11111111d);
        J j386 = new J(4, 4, 26.34814815d);
        J j387 = new J(7, 1, 25.99444444d);
        J j388 = new J(4, 6, 26.62962963d);
        J j389 = new J(4, 3, 26.88148148d);
        J j390 = j382;
        J j391 = new J(4, 5, 27.28148148d);
        J j392 = new J(4, 0, 27.37037037d);
        J j393 = j387;
        J j394 = new J(4, 1, 27.51851852d);
        J j395 = j385;
        J j396 = new J(4, 2, 27.62222222d);
        J j397 = new J(4, 8, 26.98518519d);
        J j398 = new J(4, 7, 27.88888889d);
        J j399 = new J(6, 6, 28.22314815d);
        J j400 = new J(6, 3, 28.52222222d);
        J j401 = new J(6, 8, 28.64537037d);
        J j402 = new J(6, 5, 28.99722222d);
        J j403 = j396;
        J j404 = j402;
        J[] jArr4 = {j210, j211, j212, j226, j372, j215, j216, j219, j218, j220, j221, j222, j223, j224, j228, j235, j229, j230, j231, j232, j233, j244, j242, j237, j238, j239, j240, j246, j243, j252, j247, j248, j249, j250, j255, j253, j271, j256, j257, j258, j259, j260, j261, j262, j263, j264, j265, j266, j267, j268, j269, j282, j272, j273, j274, j275, j276, j277, j278, j279, j280, j288, j283, j284, j285, j286, j287, j289, j298, j290, j291, j292, j293, j294, j295, j296, j300, j303, j301, j310, j304, j305, j306, j307, j308, j314, j311, j312, j319, j315, j316, j317, j327, j320, j321, j322, j323, j324, j325, j330, j328, j336, j331, j332, j333, j334, j339, j337, j355, j340, j341, j342, j343, j344, j345, j346, j347, j348, j349, j350, j351, j352, j353, j358, j356, j357, j359, j360, j361, j362, j363, j364, j365, j366, j367, j368, j369, j370, j371, j373, j375, j376, j384, j377, j378, j379, j380, j383, j390, j393, j395, j386, j388, j389, j397, j391, j392, j394, j403, j398, j399, j400, j401, j404, new J(6, 0, 29.10277778d), new J(6, 1, 29.2787037d), new J(6, 2, 29.40185185d), new J(6, 7, 29.71851852d), new J(6, 4, 30.0d)};
        J j405 = new J(3, 3, 0.267592593d);
        J j406 = new J(3, 8, 0.377777778d);
        J j407 = new J(3, 5, 0.692592593d);
        J j408 = new J(3, 0, 0.787037037d);
        J j409 = new J(3, 1, 0.944444444d);
        J j410 = new J(3, 2, 1.05462963d);
        J j411 = new J(3, 7, 1.337962963d);
        J j412 = new J(3, 4, 1.589814815d);
        J j413 = new J(3, 6, 1.888888889d);
        J[] jArr5 = jArr4;
        J j414 = new J(8, 8, 1.934259259d);
        J j415 = new J(8, 5, 2.063888889d);
        J j416 = j414;
        J j417 = new J(8, 0, 2.102777778d);
        J[] jArr6 = jArr5;
        J j418 = j415;
        J j419 = new J(8, 1, 2.167592593d);
        J j420 = new J(8, 7, 2.32962963d);
        J j421 = new J(8, 4, 2.433333333d);
        J j422 = new J(8, 6, 2.556481481d);
        J j423 = new J(8, 3, 2.666666667d);
        J j424 = new J(5, 5, 3.037037037d);
        J j425 = new J(5, 0, 3.148148148d);
        J j426 = new J(5, 1, 3.333333333d);
        J j427 = new J(5, 2, 3.462962963d);
        J j428 = new J(5, 7, 3.796296296d);
        J j429 = new J(5, 4, 4.092592593d);
        J j430 = new J(5, 6, 4.444444444d);
        J j431 = new J(5, 3, 4.759259259d);
        J j432 = new J(5, 8, 4.888888889d);
        J j433 = new J(8, 2, 2.212962963d);
        J j434 = j423;
        J j435 = j432;
        J j436 = new J(0, 1, 4.977777778d);
        J j437 = new J(0, 2, 5.016666667d);
        J j438 = new J(0, 7, 5.116666667d);
        J j439 = new J(0, 4, 5.205555556d);
        J j440 = new J(0, 6, 5.311111111d);
        J j441 = new J(0, 3, 5.405555556d);
        J j442 = new J(0, 8, 5.444444444d);
        J j443 = new J(0, 5, 5.555555556d);
        J j444 = new J(1, 1, 5.648148148d);
        J j445 = j437;
        J j446 = new J(1, 2, 5.712962963d);
        J j447 = new J(1, 7, 5.87962963d);
        J j448 = new J(1, 4, 6.027777778d);
        J j449 = new J(1, 6, 6.203703704d);
        J j450 = new J(1, 3, 6.361111111d);
        J j451 = new J(1, 8, 6.425925926d);
        J j452 = new J(0, 0, 4.922222222d);
        J j453 = new J(1, 5, 6.611111111d);
        J j454 = new J(1, 0, 6.666666667d);
        J j455 = new J(7, 7, 6.966666667d);
        J j456 = new J(7, 4, 7.233333333d);
        J j457 = new J(7, 6, 7.55d);
        J j458 = new J(7, 3, 7.833333333d);
        J j459 = j444;
        J j460 = new J(7, 8, 7.95d);
        J j461 = new J(7, 5, 8.283333333d);
        J j462 = j455;
        J j463 = new J(7, 1, 8.55d);
        J j464 = new J(7, 0, 8.383333333d);
        J j465 = j460;
        J j466 = new J(7, 2, 8.666666667d);
        J j467 = new J(4, 4, 8.903703704d);
        J j468 = new J(4, 6, 9.185185185d);
        J j469 = new J(4, 3, 9.437037037d);
        J j470 = new J(4, 8, 9.540740741d);
        J j471 = new J(4, 5, 9.837037037d);
        J j472 = j463;
        J j473 = new J(4, 0, 9.925925926d);
        J j474 = j471;
        J j475 = j466;
        J j476 = new J(4, 2, 10.17777778d);
        J j477 = new J(4, 7, 10.44444444d);
        J j478 = new J(6, 6, 10.7787037d);
        J j479 = new J(4, 1, 10.07407407d);
        J j480 = j473;
        J j481 = new J(6, 3, 11.07777778d);
        J j482 = new J(6, 5, 11.55277778d);
        J j483 = new J(6, 0, 11.65833333d);
        J j484 = new J(6, 1, 11.83425926d);
        J j485 = j479;
        J j486 = new J(6, 2, 11.95740741d);
        J j487 = new J(6, 7, 12.27407407d);
        J j488 = new J(6, 4, 12.55555556d);
        J j489 = new J(3, 3, 12.82314815d);
        J j490 = new J(6, 8, 11.20092593d);
        J j491 = new J(3, 8, 12.93333333d);
        J j492 = new J(3, 5, 13.24814815d);
        J j493 = new J(3, 0, 13.34259259d);
        J j494 = new J(3, 1, 13.5d);
        J j495 = j489;
        J j496 = new J(3, 2, 13.61018519d);
        J j497 = new J(3, 7, 13.89351852d);
        J j498 = new J(3, 4, 14.14537037d);
        J j499 = new J(3, 6, 14.44444444d);
        J j500 = new J(8, 8, 14.48981481d);
        J j501 = new J(8, 5, 14.61944444d);
        J j502 = j486;
        J j503 = new J(8, 1, 14.72314815d);
        J j504 = new J(8, 2, 14.76851852d);
        J j505 = j500;
        J j506 = new J(8, 7, 14.88518519d);
        J j507 = new J(8, 4, 14.98888889d);
        J j508 = new J(8, 6, 15.11203704d);
        J j509 = new J(8, 3, 15.22222222d);
        J j510 = new J(5, 5, 15.59259259d);
        J j511 = new J(5, 0, 15.7037037d);
        J j512 = j509;
        J j513 = new J(5, 1, 15.88888889d);
        J j514 = j511;
        J j515 = new J(5, 2, 16.01851852d);
        J j516 = new J(5, 7, 16.35185185d);
        J j517 = new J(5, 4, 16.64814815d);
        J j518 = new J(5, 6, 17.0d);
        J j519 = new J(5, 3, 17.31481481d);
        J j520 = new J(5, 8, 17.44444444d);
        J j521 = j513;
        J j522 = new J(0, 1, 17.53333333d);
        J j523 = new J(0, 2, 17.57222222d);
        J j524 = new J(0, 7, 17.67222222d);
        J j525 = new J(0, 4, 17.76111111d);
        J j526 = new J(0, 6, 17.86666667d);
        J j527 = new J(0, 3, 17.96111111d);
        J j528 = new J(0, 8, 18.0d);
        J j529 = new J(0, 5, 18.11111111d);
        J j530 = new J(1, 1, 18.2037037d);
        J j531 = j523;
        J j532 = new J(1, 2, 18.26851852d);
        J j533 = new J(1, 7, 18.43518519d);
        J j534 = new J(1, 4, 18.58333333d);
        J j535 = new J(1, 6, 18.75925926d);
        J j536 = new J(1, 3, 18.91666667d);
        J j537 = new J(1, 8, 18.98148148d);
        J j538 = new J(0, 0, 17.47777778d);
        J j539 = new J(1, 5, 19.16666667d);
        J j540 = new J(1, 0, 19.22222222d);
        J j541 = new J(2, 2, 19.26759259d);
        J j542 = j537;
        J j543 = new J(2, 7, 19.38425926d);
        J j544 = new J(2, 4, 19.48796296d);
        J j545 = new J(2, 6, 19.61111111d);
        J j546 = new J(2, 3, 19.7212963d);
        J j547 = new J(2, 8, 19.76666667d);
        J j548 = new J(2, 5, 19.8962963d);
        J j549 = new J(2, 0, 19.93518519d);
        J j550 = j548;
        J j551 = new J(2, 1, 20.0d);
        J j552 = j547;
        J j553 = new J(4, 4, 20.23703704d);
        J j554 = j551;
        J j555 = new J(4, 6, 20.51851852d);
        J j556 = new J(4, 3, 20.77037037d);
        J j557 = j549;
        J j558 = new J(4, 5, 21.17037037d);
        J j559 = new J(4, 0, 21.25925926d);
        J j560 = j553;
        J j561 = new J(4, 1, 21.40740741d);
        J j562 = new J(4, 8, 20.87407407d);
        J j563 = new J(4, 2, 21.77777778d);
        J j564 = new J(6, 6, 22.11203704d);
        J j565 = new J(6, 3, 22.41111111d);
        J j566 = new J(6, 8, 22.53425926d);
        J j567 = new J(6, 5, 22.88611111d);
        J j568 = new J(6, 0, 22.99166667d);
        J j569 = j562;
        J j570 = new J(6, 1, 23.16759259d);
        J j571 = new J(4, 7, 21.51111111d);
        J j572 = new J(6, 7, 23.29074074d);
        J j573 = new J(6, 2, 23.60740741d);
        J j574 = new J(6, 4, 23.88888889d);
        J j575 = new J(3, 3, 24.15648148d);
        J j576 = new J(3, 8, 24.26666667d);
        J j577 = new J(3, 5, 24.58148148d);
        J j578 = new J(3, 0, 24.67592593d);
        J j579 = j570;
        J j580 = new J(3, 1, 24.83333333d);
        J j581 = new J(3, 2, 25.22685185d);
        J j582 = new J(3, 4, 25.4787037d);
        J j583 = new J(3, 7, 24.94351852d);
        J j584 = new J(3, 6, 25.77777778d);
        J j585 = new J(8, 5, 25.95277778d);
        J j586 = j568;
        J j587 = new J(8, 0, 25.99166667d);
        J j588 = j583;
        J j589 = j588;
        J j590 = new J(8, 7, 26.10185185d);
        J j591 = new J(8, 2, 26.21851852d);
        J j592 = new J(8, 4, 26.32222222d);
        J j593 = new J(8, 6, 26.44537037d);
        J j594 = new J(8, 3, 26.55555556d);
        J j595 = new J(5, 5, 26.92592593d);
        J j596 = new J(5, 0, 27.03703704d);
        J j597 = j595;
        J j598 = new J(5, 1, 27.22222222d);
        J j599 = j596;
        J j600 = new J(5, 7, 27.35185185d);
        J j601 = new J(5, 2, 27.68518519d);
        J j602 = new J(5, 4, 27.98148148d);
        J j603 = new J(5, 6, 28.33333333d);
        J j604 = new J(5, 3, 28.64814815d);
        J j605 = new J(5, 8, 28.77777778d);
        J j606 = j598;
        J j607 = new J(0, 1, 28.86666667d);
        J j608 = new J(0, 7, 28.90555556d);
        J j609 = j608;
        J[] jArr7 = {j405, j406, j407, j408, j409, j410, j411, j412, j413, j416, j418, j417, j419, j433, j420, j421, j422, j434, j424, j425, j426, j427, j428, j429, j430, j431, j435, j452, j436, j445, j438, j439, j440, j441, j442, j443, j459, j446, j447, j448, j449, j450, j451, j453, j454, j462, j456, j457, j458, j465, j461, j464, j472, j475, j467, j468, j469, j470, j474, j480, j485, j476, j477, j478, j481, j490, j482, j483, j484, j502, j487, j488, j495, j491, j492, j493, j494, j496, j497, j498, j499, j505, j501, new J(8, 0, 14.65833333d), j503, j504, j506, j507, j508, j512, j510, j514, j521, j515, j516, j517, j518, j519, j520, j538, j522, j531, j524, j525, j526, j527, j528, j529, j530, j532, j533, j534, j535, j536, j542, j539, j540, j541, j543, j544, j545, j546, j552, j550, j557, j554, j560, j555, j556, j569, j558, j559, j561, j571, j563, j564, j565, j566, j567, j586, j579, j572, j573, j574, j575, j576, j577, j578, j580, j589, j581, j582, j584, new J(8, 8, 25.82314815d), j585, j587, new J(8, 1, 26.05648148d), j590, j591, j592, j593, j594, j597, j599, j606, j600, j601, j602, j603, j604, j605, new J(0, 0, 28.81111111d), j607, j609, new J(0, 2, 29.00555556d), new J(0, 4, 29.09444444d), new J(0, 6, 29.2d), new J(0, 3, 29.29444444d), new J(0, 8, 29.33333333d), new J(0, 5, 29.44444444d), new J(1, 1, 29.53703704d), new J(1, 7, 29.60185185d), new J(1, 2, 29.76851852d), new J(1, 4, 29.91666667d), new J(1, 6, 30.0d)};
        J j610 = new J(1, 6, 0.092592593d);
        J j611 = new J(1, 3, 0.25d);
        J j612 = new J(1, 8, 0.314814815d);
        J j613 = new J(1, 5, 0.5d);
        J j614 = new J(1, 0, 0.555555556d);
        J j615 = new J(2, 2, 0.600925926d);
        J j616 = new J(2, 7, 0.717592593d);
        J j617 = new J(2, 4, 0.821296296d);
        J j618 = j613;
        J j619 = new J(2, 6, 0.944444444d);
        J j620 = new J(2, 3, 1.05462963d);
        J[] jArr8 = jArr7;
        J j621 = new J(2, 8, 1.1d);
        J j622 = new J(2, 5, 1.22962963d);
        J j623 = new J(2, 0, 1.268518519d);
        J j624 = j620;
        J j625 = new J(2, 1, 1.333333333d);
        J j626 = j623;
        J j627 = new J(7, 7, 1.633333333d);
        J j628 = j625;
        J j629 = new J(7, 4, 1.9d);
        J j630 = new J(7, 6, 2.216666667d);
        J j631 = new J(7, 3, 2.5d);
        J j632 = new J(7, 8, 2.616666667d);
        J j633 = new J(7, 5, 2.95d);
        J j634 = new J(7, 0, 3.05d);
        J j635 = j627;
        J j636 = new J(7, 1, 3.216666667d);
        J j637 = new J(7, 2, 3.333333333d);
        J j638 = new J(6, 6, 3.667592593d);
        J j639 = j634;
        J j640 = new J(6, 3, 3.966666667d);
        J j641 = new J(6, 8, 4.089814815d);
        J j642 = new J(6, 5, 4.441666667d);
        J j643 = new J(6, 0, 4.547222222d);
        J j644 = new J(6, 1, 4.723148148d);
        J j645 = j638;
        J j646 = new J(6, 2, 4.846296296d);
        J j647 = new J(6, 7, 5.162962963d);
        J j648 = new J(6, 4, 5.444444444d);
        J j649 = new J(3, 3, 5.712037037d);
        J j650 = new J(3, 8, 5.822222222d);
        J j651 = new J(3, 5, 6.137037037d);
        J j652 = new J(3, 0, 6.231481481d);
        J j653 = new J(3, 1, 6.388888889d);
        J j654 = new J(3, 2, 6.499074074d);
        J j655 = j644;
        J j656 = new J(3, 7, 6.782407407d);
        J j657 = new J(3, 4, 7.034259259d);
        J j658 = new J(3, 6, 7.333333333d);
        J j659 = new J(8, 8, 7.378703704d);
        J j660 = j654;
        J j661 = new J(8, 5, 7.508333333d);
        J j662 = new J(8, 1, 7.612037037d);
        J j663 = new J(8, 0, 7.547222222d);
        J j664 = j662;
        J j665 = new J(8, 7, 7.774074074d);
        J j666 = new J(8, 4, 7.877777778d);
        J j667 = new J(8, 6, 8.000925926d);
        J j668 = new J(8, 3, 8.111111111d);
        J j669 = new J(5, 5, 8.481481481d);
        J j670 = new J(5, 0, 8.592592593d);
        J j671 = new J(5, 1, 8.777777778d);
        J j672 = new J(5, 2, 8.907407407d);
        J j673 = new J(5, 7, 9.240740741d);
        J j674 = new J(5, 4, 9.537037037d);
        J j675 = new J(5, 6, 9.888888889d);
        J j676 = new J(5, 3, 10.2037037d);
        J j677 = new J(5, 8, 10.33333333d);
        J j678 = new J(8, 2, 7.657407407d);
        J j679 = j668;
        J j680 = j677;
        J j681 = new J(0, 1, 10.42222222d);
        J j682 = new J(0, 2, 10.46111111d);
        J j683 = new J(0, 7, 10.56111111d);
        J j684 = new J(0, 4, 10.65d);
        J j685 = new J(0, 6, 10.75555556d);
        J j686 = new J(0, 3, 10.85d);
        J j687 = new J(0, 8, 10.88888889d);
        J j688 = new J(0, 5, 11.0d);
        J j689 = new J(1, 1, 11.09259259d);
        J j690 = j682;
        J j691 = new J(1, 2, 11.15740741d);
        J j692 = new J(1, 7, 11.32407407d);
        J j693 = new J(1, 4, 11.47222222d);
        J j694 = new J(1, 6, 11.64814815d);
        J j695 = new J(1, 3, 11.80555556d);
        J j696 = new J(1, 8, 11.87037037d);
        J j697 = new J(0, 0, 10.36666667d);
        J j698 = new J(1, 5, 12.05555556d);
        J j699 = new J(1, 0, 12.11111111d);
        J j700 = new J(2, 2, 12.15648148d);
        J j701 = j696;
        J j702 = new J(2, 7, 12.27314815d);
        J j703 = new J(2, 4, 12.37685185d);
        J j704 = new J(2, 6, 12.5d);
        J j705 = new J(2, 3, 12.61018519d);
        J j706 = new J(2, 8, 12.65555556d);
        J j707 = new J(2, 5, 12.78518519d);
        J j708 = new J(2, 0, 12.82407407d);
        J j709 = j707;
        J j710 = new J(2, 1, 12.88888889d);
        J j711 = new J(7, 7, 13.18888889d);
        J j712 = new J(7, 4, 13.45555556d);
        J j713 = new J(7, 6, 13.77222222d);
        J j714 = j708;
        J j715 = new J(7, 3, 14.05555556d);
        J j716 = new J(7, 5, 14.50555556d);
        J j717 = new J(7, 0, 14.60555556d);
        J j718 = new J(7, 1, 14.77222222d);
        J j719 = j717;
        J j720 = new J(7, 2, 14.88888889d);
        J j721 = j718;
        J j722 = new J(4, 4, 15.12592593d);
        J j723 = new J(7, 8, 14.17222222d);
        J j724 = new J(4, 6, 15.40740741d);
        J j725 = new J(4, 3, 15.65925926d);
        J j726 = new J(4, 8, 15.76296296d);
        J j727 = new J(4, 5, 16.05925926d);
        J j728 = new J(4, 0, 16.14814815d);
        J j729 = new J(4, 1, 16.2962963d);
        J j730 = new J(4, 2, 16.4d);
        J j731 = j728;
        J j732 = new J(4, 7, 16.66666667d);
        J j733 = new J(3, 3, 16.93425926d);
        J j734 = new J(3, 8, 17.04444444d);
        J j735 = new J(3, 5, 17.35925926d);
        J j736 = new J(3, 0, 17.4537037d);
        J j737 = j730;
        J j738 = new J(3, 1, 17.61111111d);
        J j739 = new J(3, 2, 17.7212963d);
        J j740 = new J(3, 7, 18.00462963d);
        J j741 = new J(3, 4, 18.25648148d);
        J j742 = new J(3, 6, 18.55555556d);
        J j743 = new J(8, 8, 18.60092593d);
        J j744 = new J(8, 5, 18.73055556d);
        J j745 = new J(8, 0, 18.76944444d);
        J j746 = j736;
        J j747 = new J(8, 1, 18.83425926d);
        J j748 = new J(8, 2, 18.87962963d);
        J j749 = new J(8, 7, 18.9962963d);
        J j750 = new J(8, 4, 19.1d);
        J j751 = new J(8, 6, 19.22314815d);
        J j752 = new J(8, 3, 19.33333333d);
        J j753 = new J(5, 5, 19.7037037d);
        J j754 = new J(5, 0, 19.81481481d);
        J j755 = new J(5, 1, 20.0d);
        J j756 = j753;
        J j757 = new J(5, 2, 20.12962963d);
        J j758 = new J(5, 7, 20.46296296d);
        J j759 = new J(5, 4, 20.75925926d);
        J j760 = new J(5, 6, 21.11111111d);
        J j761 = new J(5, 3, 21.42592593d);
        J j762 = new J(5, 8, 21.55555556d);
        J j763 = j755;
        J j764 = new J(0, 1, 21.64444444d);
        J j765 = new J(0, 2, 21.68333333d);
        J j766 = new J(0, 7, 21.78333333d);
        J j767 = new J(0, 4, 21.87222222d);
        J j768 = new J(0, 6, 21.97777778d);
        J j769 = new J(0, 3, 22.07222222d);
        J j770 = new J(0, 8, 22.11111111d);
        J j771 = new J(0, 5, 22.22222222d);
        J j772 = new J(1, 1, 22.31481481d);
        J j773 = j765;
        J j774 = new J(1, 2, 22.37962963d);
        J j775 = new J(1, 7, 22.5462963d);
        J j776 = new J(1, 4, 22.69444444d);
        J j777 = new J(1, 6, 22.87037037d);
        J j778 = new J(1, 3, 23.02777778d);
        J j779 = new J(1, 8, 23.09259259d);
        J j780 = new J(0, 0, 21.58888889d);
        J j781 = new J(1, 5, 23.27777778d);
        J j782 = new J(1, 0, 23.33333333d);
        J j783 = new J(2, 2, 23.3787037d);
        J j784 = j779;
        J j785 = new J(2, 7, 23.49537037d);
        J j786 = new J(2, 4, 23.59907407d);
        J j787 = new J(2, 6, 23.72222222d);
        J j788 = new J(2, 3, 23.83240741d);
        J j789 = new J(2, 8, 23.87777778d);
        J j790 = new J(2, 5, 24.00740741d);
        J j791 = new J(2, 0, 24.0462963d);
        J j792 = j790;
        J j793 = new J(2, 1, 24.11111111d);
        J j794 = new J(7, 7, 24.41111111d);
        J j795 = new J(7, 4, 24.67777778d);
        J j796 = new J(7, 6, 24.99444444d);
        J j797 = j791;
        J j798 = new J(7, 3, 25.27777778d);
        J j799 = new J(7, 5, 25.72777778d);
        J j800 = new J(7, 0, 25.82777778d);
        J j801 = new J(7, 1, 25.99444444d);
        J j802 = j800;
        J j803 = new J(7, 2, 26.11111111d);
        J j804 = j801;
        J j805 = new J(4, 4, 26.34814815d);
        J j806 = new J(7, 8, 25.39444444d);
        J j807 = new J(4, 6, 26.62962963d);
        J j808 = new J(4, 3, 26.88148148d);
        J j809 = new J(4, 8, 26.98518519d);
        J j810 = new J(4, 5, 27.28148148d);
        J j811 = new J(4, 0, 27.37037037d);
        J j812 = new J(4, 1, 27.51851852d);
        J j813 = new J(4, 2, 27.62222222d);
        J j814 = j811;
        J j815 = new J(4, 7, 27.88888889d);
        J j816 = new J(6, 6, 28.22314815d);
        J j817 = new J(6, 3, 28.52222222d);
        J j818 = new J(6, 8, 28.64537037d);
        J j819 = j812;
        J j820 = j819;
        J j821 = new J(6, 5, 28.99722222d);
        J j822 = new J(6, 0, 29.10277778d);
        J j823 = j822;
        J[] jArr9 = {j610, j611, j612, j618, j614, j615, j616, j617, j619, j624, j621, j622, j626, j628, j635, j629, j630, j631, j632, j633, j639, j636, j637, j645, j640, j641, j642, j643, j655, j646, j647, j648, j649, j650, j651, j652, j653, j660, j656, j657, j658, j659, j661, j663, j664, j678, j665, j666, j667, j679, j669, j670, j671, j672, j673, j674, j675, j676, j680, j697, j681, j690, j683, j684, j685, j686, j687, j688, j689, j691, j692, j693, j694, j695, j701, j698, j699, j700, j702, j703, j704, j705, j706, j709, j714, j710, j711, j712, j713, j715, j723, j716, j719, j721, j720, j722, j724, j725, j726, j727, j731, j729, j737, j732, j733, j734, j735, j746, j738, j739, j740, j741, j742, j743, j744, j745, j747, j748, j749, j750, j751, j752, j756, j754, j763, j757, j758, j759, j760, j761, j762, j780, j764, j773, j766, j767, j768, j769, j770, j771, j772, j774, j775, j776, j777, j778, j784, j781, j782, j783, j785, j786, j787, j788, j789, j792, j797, j793, j794, j795, j796, j798, j806, j799, j802, j804, j803, j805, j807, j808, j809, j810, j814, j819, j813, j815, j816, j817, j818, j821, j823, new J(6, 1, 29.2787037d), new J(6, 2, 29.40185185d), new J(6, 7, 29.71851852d), new J(6, 4, 30.0d)};
        this.f869c.getClass();
        double d4 = d2;
        double I02 = m.I0(d4, 30);
        int i3 = (int) (d4 / 30.0d);
        if (i3 == 0 || i3 == 4 || i3 == 8) {
            if (i2 == 0) {
                J[] jArr10 = jArr3;
                return jArr10[K.a(I02, jArr10)].f484b;
            }
            J[] jArr11 = jArr3;
            return jArr11[K.a(I02, jArr11)].f485c;
        } else if (i3 == 1 || i3 == 5 || i3 == 9) {
            if (i2 == 0) {
                J[] jArr12 = jArr6;
                return jArr12[K.a(I02, jArr12)].f484b;
            }
            J[] jArr13 = jArr6;
            return jArr13[K.a(I02, jArr13)].f485c;
        } else if (i3 == 2 || i3 == 6 || i3 == 10) {
            if (i2 == 0) {
                J[] jArr14 = jArr8;
                return jArr14[K.a(I02, jArr14)].f484b;
            }
            J[] jArr15 = jArr8;
            return jArr15[K.a(I02, jArr15)].f485c;
        } else if (i2 == 0) {
            return jArr9[K.a(I02, jArr9)].f484b;
        } else {
            return jArr9[K.a(I02, jArr9)].f485c;
        }
    }

    public final void l() {
        C0063v0 v0Var = this.f871f;
        double d2 = ((double) v0Var.f1134f) / 60.0d;
        double d3 = ((double) v0Var.g) / 3600.0d;
        C0063v0 v0Var2 = this.f871f;
        l lVar = new l(v0Var2.f1131c, v0Var2.f1130b, v0Var2.f1129a, d3 + d2 + ((double) v0Var.f1133e) + 2.777777777777778E-6d);
        Bundle bundle = new Bundle();
        bundle.putString("name", this.f871f.f1144r);
        bundle.putInt("day", this.f871f.f1129a);
        bundle.putInt("month", this.f871f.f1130b);
        bundle.putInt("year", this.f871f.f1131c);
        bundle.putInt("hour", this.f871f.f1133e);
        bundle.putInt("minute", this.f871f.f1134f);
        bundle.putInt("second", this.f871f.g);
        bundle.putString("placeofbirth", this.f871f.f1145s);
        bundle.putDouble("longitude", this.f871f.f1135h);
        bundle.putDouble("latitude", this.f871f.f1136i);
        bundle.putDouble("timezone", this.f871f.f1137j);
        bundle.putDouble("dst", this.f871f.f1138k);
        bundle.putDouble("rplongitude", this.f871f.n);
        bundle.putDouble("rplatitude", this.f871f.f1141o);
        bundle.putDouble("rptimezone", this.f871f.f1142p);
        bundle.putDouble("rpdst", this.f871f.f1143q);
        bundle.putDouble("BTR", lVar.f1310a);
        bundle.putDouble("RP", this.f871f.f1139l);
        bundle.putString("gender", this.f871f.f1149w);
        bundle.putString("events", this.f871f.f1146t);
        bundle.putString("notes", this.f871f.f1147u);
        bundle.putInt("prashna", this.f871f.f1132d);
        this.f869c.y(bundle, this.f871f.f1148v);
    }

    /* JADX WARNING: type inference failed for: r2v21, types: [java.lang.Object, H0.g1] */
    /* JADX WARNING: type inference failed for: r1v13, types: [android.app.Dialog] */
    /* JADX WARNING: type inference failed for: r10v2, types: [H0.a0] */
    /* JADX WARNING: type inference failed for: r16v1, types: [android.app.DatePickerDialog] */
    /* JADX WARNING: type inference failed for: r22v1, types: [H0.a0] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onClick(android.view.View r29) {
        /*
            r28 = this;
            r0 = r28
            android.widget.Button r1 = r0.f873j
            java.lang.String r2 = "-"
            java.lang.String[] r1 = A.a.C(r1, r2)
            r3 = 2
            r1 = r1[r3]
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            int r7 = r1.intValue()
            android.widget.Button r1 = r0.f873j
            java.lang.String[] r1 = A.a.C(r1, r2)
            r4 = 1
            r1 = r1[r4]
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            int r1 = r1.intValue()
            android.widget.Button r5 = r0.f873j
            java.lang.String[] r5 = A.a.C(r5, r2)
            r6 = 0
            r5 = r5[r6]
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            int r9 = r5.intValue()
            android.widget.Button r5 = r0.f874o
            java.lang.String r8 = ":"
            java.lang.String[] r5 = A.a.C(r5, r8)
            r5 = r5[r6]
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            int r13 = r5.intValue()
            android.widget.Button r5 = r0.f874o
            java.lang.String[] r5 = A.a.C(r5, r8)
            r5 = r5[r4]
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            int r14 = r5.intValue()
            android.widget.Button r5 = r0.f874o
            java.lang.String[] r5 = A.a.C(r5, r8)
            r5 = r5[r3]
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            int r15 = r5.intValue()
            android.widget.Button r5 = r0.f875p
            java.lang.String[] r5 = A.a.C(r5, r2)
            r5 = r5[r3]
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            int r19 = r5.intValue()
            android.widget.Button r5 = r0.f875p
            java.lang.String[] r5 = A.a.C(r5, r2)
            r5 = r5[r4]
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            int r5 = r5.intValue()
            android.widget.Button r10 = r0.f875p
            java.lang.String[] r2 = A.a.C(r10, r2)
            r2 = r2[r6]
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            int r21 = r2.intValue()
            android.widget.Button r2 = r0.f876q
            java.lang.String[] r2 = A.a.C(r2, r8)
            r2 = r2[r6]
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            int r25 = r2.intValue()
            android.widget.Button r2 = r0.f876q
            java.lang.String[] r2 = A.a.C(r2, r8)
            r2 = r2[r4]
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            int r26 = r2.intValue()
            android.widget.Button r2 = r0.f876q
            java.lang.String[] r2 = A.a.C(r2, r8)
            r2 = r2[r3]
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            int r27 = r2.intValue()
            int r2 = r29.getId()
            switch(r2) {
                case 2131296548: goto L_0x0160;
                case 2131296561: goto L_0x014f;
                case 2131297285: goto L_0x0112;
                case 2131297504: goto L_0x00fc;
                case 2131297518: goto L_0x00e4;
                case 2131297525: goto L_0x00d2;
                default: goto L_0x00d0;
            }
        L_0x00d0:
            goto L_0x0175
        L_0x00d2:
            r28.l()
            android.content.Context r1 = r28.getContext()
            java.lang.String r2 = "Saving complete !!!"
            android.widget.Toast r1 = android.widget.Toast.makeText(r1, r2, r6)
            r1.show()
            goto L_0x0175
        L_0x00e4:
            H0.a0 r1 = new H0.a0
            android.content.Context r23 = r28.getContext()
            H0.f1 r2 = new H0.f1
            r3 = 1
            r2.<init>(r0, r3)
            r22 = r1
            r24 = r2
            r22.<init>(r23, r24, r25, r26, r27)
        L_0x00f7:
            r1.show()
            goto L_0x0175
        L_0x00fc:
            android.app.DatePickerDialog r1 = new android.app.DatePickerDialog
            android.content.Context r17 = r28.getContext()
            H0.e1 r2 = new H0.e1
            r3 = 1
            r2.<init>(r0, r3)
            int r20 = r5 + -1
            r16 = r1
            r18 = r2
            r16.<init>(r17, r18, r19, r20, r21)
            goto L_0x00f7
        L_0x0112:
            I0.l r1 = new I0.l
            r1.<init>()
            double r2 = r1.f1310a
            H0.v0 r5 = r0.f871f
            double r5 = r5.f1142p
            r7 = 4627448617123184640(0x4038000000000000, double:24.0)
            double r5 = r5 / r7
            double r2 = r2 - r5
            r1.j(r2)
            H0.g1 r2 = new H0.g1
            r2.<init>()
            r0.f878s = r2
            int r3 = r1.f1314e
            r2.f860a = r3
            int r3 = r1.f1313d
            r2.f861b = r3
            int r3 = r1.f1312c
            r2.f862c = r3
            double r5 = r1.f1315f
            int r1 = (int) r5
            double r7 = (double) r1
            double r5 = r5 - r7
            r7 = 4633641066610819072(0x404e000000000000, double:60.0)
            double r5 = r5 * r7
            int r3 = (int) r5
            double r9 = (double) r3
            double r5 = r5 - r9
            double r5 = r5 * r7
            int r5 = (int) r5
            int r5 = r5 + r4
            r2.f863d = r1
            r2.f864e = r3
            r2.f865f = r5
            r28.f()
            goto L_0x0175
        L_0x014f:
            H0.a0 r1 = new H0.a0
            android.content.Context r11 = r28.getContext()
            H0.f1 r12 = new H0.f1
            r2 = 0
            r12.<init>(r0, r2)
            r10 = r1
            r10.<init>(r11, r12, r13, r14, r15)
            goto L_0x00f7
        L_0x0160:
            android.app.DatePickerDialog r2 = new android.app.DatePickerDialog
            android.content.Context r5 = r28.getContext()
            H0.e1 r6 = new H0.e1
            r3 = 0
            r6.<init>(r0, r3)
            int r8 = r1 + -1
            r4 = r2
            r4.<init>(r5, r6, r7, r8, r9)
            r2.show()
        L_0x0175:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: H0.C0023h1.onClick(android.view.View):void");
    }

    /* JADX WARNING: type inference failed for: r10v3, types: [java.lang.Object, H0.v0] */
    /* JADX WARNING: type inference failed for: r10v22, types: [java.lang.Object, H0.v0] */
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f869c = new m(getContext());
        this.f870d = new C0003b(getContext());
        ? obj = new Object();
        this.f871f = obj;
        obj.f1129a = getArguments().getInt("day");
        this.f871f.f1130b = getArguments().getInt("month");
        this.f871f.f1131c = getArguments().getInt("year");
        this.f871f.f1133e = getArguments().getInt("hour");
        this.f871f.f1134f = getArguments().getInt("minute");
        this.f871f.g = getArguments().getInt("second");
        this.f871f.f1135h = getArguments().getDouble("placeLongitude");
        this.f871f.f1136i = getArguments().getDouble("placeLatitude");
        this.f871f.f1137j = getArguments().getDouble("timezone");
        this.f871f.f1138k = getArguments().getDouble("dst");
        this.f871f.f1132d = getArguments().getInt("prashna");
        this.f871f.f1144r = getArguments().getString("name");
        this.f871f.f1149w = getArguments().getString("gender");
        this.f871f.f1145s = getArguments().getString("placeofbirth");
        this.f871f.f1148v = getArguments().getString("filename");
        this.f871f.f1146t = getArguments().getString("events");
        this.f879t = getArguments().getInt("rotation");
        this.f871f.f1147u = getArguments().getString("notes");
        ? obj2 = new Object();
        this.g = obj2;
        obj2.f1129a = getArguments().getInt("transit_day");
        this.g.f1130b = getArguments().getInt("transit_month");
        this.g.f1131c = getArguments().getInt("transit_year");
        this.g.f1133e = getArguments().getInt("transit_hour");
        this.g.f1134f = getArguments().getInt("transit_minute");
        this.g.g = getArguments().getInt("transit_second");
        this.g.f1135h = getArguments().getDouble("transit_placeLongitude");
        this.g.f1136i = getArguments().getDouble("transit_placeLatitude");
        this.g.f1137j = getArguments().getDouble("transit_timezone");
        this.g.f1138k = getArguments().getDouble("transit_dst");
        this.f877r = layoutInflater.inflate(R.layout.bhava_holder, (ViewGroup) null);
        h();
        C0063v0 v0Var = this.f871f;
        double d2 = (((double) v0Var.g) / 3600.0d) + (((double) v0Var.f1134f) / 60.0d) + ((double) v0Var.f1133e);
        C0063v0 v0Var2 = this.f871f;
        new l(v0Var2.f1131c, v0Var2.f1130b, v0Var2.f1129a, d2);
        v0Var.getClass();
        return f();
    }

    public final void onResume() {
        super.onResume();
        h();
        f();
    }
}
