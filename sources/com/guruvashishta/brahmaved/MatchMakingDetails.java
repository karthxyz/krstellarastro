package com.guruvashishta.brahmaved;

import A0.o;
import B.d;
import C.j;
import C0.i;
import C0.m;
import C0.s;
import H0.C0000a;
import H0.C0003b;
import H0.C0018g;
import H0.C0019g0;
import H0.C0041n1;
import H0.C0065w;
import H0.H;
import H0.I;
import H0.N;
import H0.N1;
import H0.U;
import I0.l;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.C0144b0;
import androidx.core.view.M0;
import androidx.core.view.O;
import androidx.core.view.O0;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.common.math.a;
import f.C0325n;
import java.lang.reflect.Array;
import java.util.Locale;
import java.util.Objects;
import java.util.WeakHashMap;
import s.f;

public class MatchMakingDetails extends C0325n {

    /* renamed from: p  reason: collision with root package name */
    public static final /* synthetic */ int f4474p = 0;

    /* renamed from: d  reason: collision with root package name */
    public m f4475d;

    /* renamed from: f  reason: collision with root package name */
    public C0003b f4476f;
    public N g;

    /* renamed from: i  reason: collision with root package name */
    public N f4477i;

    /* renamed from: j  reason: collision with root package name */
    public o f4478j;

    /* renamed from: o  reason: collision with root package name */
    public o f4479o;

    public static void k(String str, N n, Intent intent) {
        n.n = intent.getStringExtra("name".concat(str));
        intent.getStringExtra("gender".concat(str));
        intent.getStringExtra("placeofbirth".concat(str));
        n.f521a = intent.getIntExtra("day".concat(str), 0);
        n.f522b = intent.getIntExtra("month".concat(str), 0);
        n.f523c = intent.getIntExtra("year".concat(str), 0);
        n.f524d = intent.getIntExtra("hour".concat(str), 0);
        n.f525e = intent.getIntExtra("minute".concat(str), 0);
        n.f526f = intent.getIntExtra("second".concat(str), 0);
        n.f527h = intent.getDoubleExtra("longitude".concat(str), 0.0d);
        n.f528i = intent.getDoubleExtra("latitude".concat(str), 0.0d);
        n.f529j = intent.getDoubleExtra("timezone".concat(str), 0.0d);
        n.f530k = intent.getDoubleExtra("dst".concat(str), 0.0d);
    }

    public final View f(double d2, double[] dArr) {
        View inflate = ((LayoutInflater) getSystemService("layout_inflater")).inflate(R.layout.textview_only2, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(R.id.username);
        StringBuilder b3 = f.b(getResources().getString(R.string.lagna) + ": ");
        String[] stringArray = getResources().getStringArray(R.array.stars);
        this.f4475d.getClass();
        b3.append(stringArray[m.e0(d2)]);
        b3.append("-");
        String[] stringArray2 = getResources().getStringArray(R.array.padas);
        this.f4475d.getClass();
        b3.append(stringArray2[m.g0(d2)]);
        String sb = b3.toString();
        for (int i2 = 0; i2 < 9; i2++) {
            StringBuilder b4 = f.b(a.j(f.c(sb, "; "), getResources().getStringArray(R.array.planets)[i2], ": "));
            String[] stringArray3 = getResources().getStringArray(R.array.stars);
            m mVar = this.f4475d;
            double d3 = dArr[i2];
            mVar.getClass();
            b4.append(stringArray3[m.e0(d3)]);
            b4.append("-");
            String[] stringArray4 = getResources().getStringArray(R.array.padas);
            m mVar2 = this.f4475d;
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

    public final void g(int i2, int i3, int i4, N n, o oVar) {
        int i5;
        N n2 = n;
        o oVar2 = oVar;
        double[] dArr = new double[11];
        N1 n12 = (N1) oVar2.f27e;
        dArr[0] = n12.f537b;
        double[] dArr2 = n12.f538c;
        System.arraycopy(dArr2, 0, dArr, 1, dArr2.length);
        oVar.k();
        N1 n13 = (N1) oVar2.f27e;
        dArr[10] = n13.f536a;
        int d02 = this.f4475d.d0("CHART_STYLE");
        if (d02 == 1 || d02 == 2) {
            m mVar = this.f4475d;
            int i6 = this.f4476f.f732r;
            mVar.getClass();
            i5 = (int) (((float) i6) * 2.5f);
        } else {
            i5 = 0;
        }
        s sVar = new s((Context) this);
        Canvas canvas = new Canvas(Bitmap.createBitmap(10, 10, Bitmap.Config.ARGB_8888));
        C0019g0 g0Var = new C0019g0(this);
        g0Var.f857d = true;
        C0065w wVar = new C0065w(this);
        Objects.requireNonNull(this.f4476f);
        C0065w wVar2 = wVar;
        String[] g2 = g0Var.g(0, n13.g, n13.f541f, dArr[10], n13.f538c);
        Objects.requireNonNull(this.f4476f);
        double[] dArr3 = dArr;
        int z2 = (int) (sVar.z(n13.f537b, 0) / 30.0d);
        int[] iArr = this.f4476f.f739y[n2.g];
        String[] stringArray = getResources().getStringArray(R.array.divisions);
        Objects.requireNonNull(this.f4476f);
        wVar2.q(g2, z2, iArr, 0, stringArray[0]);
        C0065w wVar3 = wVar2;
        wVar3.draw(canvas);
        LinearLayout linearLayout = (LinearLayout) findViewById(i2);
        linearLayout.removeAllViews();
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.f4475d.k0(), this.f4475d.k0() + i5);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(this.f4475d.k0(), (int) getResources().getDimension(R.dimen.dp80));
        linearLayout.addView(wVar3, 0, layoutParams);
        linearLayout.addView(f(n13.f537b, n13.f538c), 1, layoutParams2);
        int[] iArr2 = {-1, -1, -1, -1, -1, -1, -1, -1, -1};
        int i7 = 0;
        for (int i8 = 9; i7 < i8; i8 = 9) {
            m mVar2 = this.f4475d;
            int[] iArr3 = iArr2;
            int i9 = oVar.i(n13.f538c[i7]);
            mVar2.getClass();
            iArr3[i7] = m.J0(i9 + ((int) (n13.f537b / 30.0d)), 12);
            i7++;
            iArr2 = iArr3;
        }
        int[] iArr4 = iArr2;
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Canvas canvas2 = new Canvas(Bitmap.createBitmap(10, 10, config));
        C0065w wVar4 = new C0065w(this);
        Objects.requireNonNull(this.f4476f);
        wVar4.q(g0Var.f(n13.g, n13.f541f, iArr4, n13.f538c), (int) (n13.f537b / 30.0d), this.f4476f.f739y[n2.g], 0, getResources().getString(R.string.bhavaChart));
        wVar4.draw(canvas2);
        LinearLayout linearLayout2 = (LinearLayout) findViewById(i4);
        linearLayout2.removeAllViews();
        linearLayout2.addView(wVar4, this.f4475d.k0(), this.f4475d.k0() + i5);
        Canvas canvas3 = new Canvas(Bitmap.createBitmap(10, 10, config));
        C0065w wVar5 = new C0065w(this);
        Objects.requireNonNull(this.f4476f);
        String[] g3 = g0Var.g(5, n13.g, n13.f541f, dArr3[10], n13.f538c);
        Objects.requireNonNull(this.f4476f);
        int[] iArr5 = this.f4476f.f739y[n2.g];
        String[] stringArray2 = getResources().getStringArray(R.array.divisions);
        Objects.requireNonNull(this.f4476f);
        wVar5.q(g3, (int) (sVar.z(n13.f537b, 5) / 30.0d), iArr5, 0, stringArray2[5]);
        wVar5.draw(canvas3);
        LinearLayout linearLayout3 = (LinearLayout) findViewById(i3);
        linearLayout3.removeAllViews();
        linearLayout3.addView(wVar5, 0, layoutParams);
        Objects.requireNonNull(this.f4476f);
        double z3 = sVar.z(n13.f537b, 5);
        Objects.requireNonNull(this.f4476f);
        linearLayout3.addView(f(z3, sVar.A(n13.f538c, 5)), 1, layoutParams2);
    }

    public final int h(int i2, N n, o oVar) {
        m mVar = this.f4475d;
        double[] dArr = ((N1) oVar.f27e).f538c;
        mVar.getClass();
        int[] i02 = m.i0(dArr);
        N1 n12 = (N1) oVar.f27e;
        i iVar = new i(this, n12.g, i02, getResources().getStringArray(R.array.planets), n12.f538c);
        n.f533o = new int[12];
        Objects.requireNonNull(this.f4476f);
        String str = iVar.j(1)[i2];
        String[] stringArray = getResources().getStringArray(R.array.planets);
        Objects.requireNonNull(this.f4476f);
        n.f534p = str.contains(stringArray[1]);
        System.arraycopy(iVar.k(), 0, n.f533o, 0, 12);
        Objects.requireNonNull(this.f4476f);
        return iVar.h(1)[i2];
    }

    public final String[] i(double d2, N n) {
        d dVar = new d(this);
        double d3 = (((double) n.f525e) / 60.0d) + ((double) n.f524d);
        l lVar = new l(n.f523c, n.f522b, n.f521a, (((double) n.f526f) / 3600.0d) + d3);
        C0018g[] a3 = dVar.a(1, this.f4475d.b0("daysInYear"), d2, lVar.f1310a, getResources().getStringArray(R.array.planets));
        String[] strArr = new String[9];
        for (int i2 = 0; i2 < 9; i2++) {
            strArr[i2] = a3[i2].f850c + "\n" + this.f4475d.k(a3[i2].f852e);
        }
        return strArr;
    }

    public final void j(N n) {
        N n2 = n;
        double d2 = ((double) n2.f525e) / 60.0d;
        H h2 = new H(this, new l(n2.f523c, n2.f522b, n2.f521a, d2 + ((double) n2.f524d) + ((double) (n2.f526f / 3600))), n2.f527h, n2.f528i, n2.f529j, n2.f530k);
        n2.g = h2.T();
        n2.f532m = h2.o();
        double R2 = h2.R();
        int i2 = (int) R2;
        double d3 = (R2 - ((double) i2)) * 60.0d;
        int i3 = (int) d3;
        int i4 = n2.f521a;
        int i5 = n2.f522b;
        int i6 = n2.f523c;
        double d4 = n2.f527h;
        double d5 = d4;
        o oVar = new o(this, i4, i5, i6, i2, i3, ((int) (d3 - ((double) i3))) * 60, d5, n2.f528i, n2.f529j, n2.f530k);
        oVar.b();
        double[] dArr = ((N1) oVar.f27e).f538c;
        Objects.requireNonNull(this.f4476f);
        n2.f531l = dArr[0];
    }

    public final void onBackPressed() {
        super.onBackPressed();
    }

    public final void onCreate(Bundle bundle) {
        O0 o02;
        Resources resources;
        int i2;
        int i3;
        int i4;
        super.onCreate(bundle);
        setContentView((int) R.layout.matchmaking);
        C0000a aVar = new C0000a(8);
        WeakHashMap weakHashMap = C0144b0.f2916a;
        O.u((LinearLayout) findViewById(R.id.parent), aVar);
        Window window = getWindow();
        j jVar = new j(getWindow().getDecorView());
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 30) {
            O0 o03 = new O0(window.getInsetsController(), jVar);
            o03.f2908r = window;
            o02 = o03;
        } else if (i5 >= 26) {
            o02 = new M0(window, jVar);
        } else {
            o02 = new M0(window, jVar);
        }
        o02.D(7);
        o02.A(true);
        this.f4475d = new m((Context) this);
        this.f4476f = new C0003b(this);
        if (this.f4475d.Q("screenON")) {
            getWindow().addFlags(UserVerificationMethods.USER_VERIFY_PATTERN);
        } else {
            getWindow().clearFlags(UserVerificationMethods.USER_VERIFY_PATTERN);
        }
        this.f4477i = new N();
        this.g = new N();
        Intent intent = getIntent();
        if (intent.getStringExtra("gender1").equals("male")) {
            k("1", this.f4477i, intent);
            k("2", this.g, intent);
        } else {
            k("2", this.f4477i, intent);
            k("1", this.g, intent);
        }
        N n = this.g;
        o oVar = r0;
        o oVar2 = new o(this, n.f521a, n.f522b, n.f523c, n.f524d, n.f525e, n.f526f, n.f527h, n.f528i, n.f529j, n.f530k);
        o oVar3 = oVar;
        this.f4478j = oVar3;
        oVar3.b();
        N n2 = this.f4477i;
        o oVar4 = r0;
        o oVar5 = new o(this, n2.f521a, n2.f522b, n2.f523c, n2.f524d, n2.f525e, n2.f526f, n2.f527h, n2.f528i, n2.f529j, n2.f530k);
        o oVar6 = oVar4;
        this.f4479o = oVar6;
        oVar6.b();
        j(this.g);
        j(this.f4477i);
        ((TextView) findViewById(R.id.bridename)).setText(this.g.n.toUpperCase());
        m mVar = this.f4475d;
        double[] dArr = ((N1) this.f4478j.f27e).f538c;
        Objects.requireNonNull(this.f4476f);
        double d2 = dArr[1];
        mVar.getClass();
        int g02 = m.g0(d2);
        StringBuilder sb = new StringBuilder();
        String[] stringArray = getResources().getStringArray(R.array.stars);
        m mVar2 = this.f4475d;
        double[] dArr2 = ((N1) this.f4478j.f27e).f538c;
        Objects.requireNonNull(this.f4476f);
        double d3 = dArr2[1];
        mVar2.getClass();
        sb.append(stringArray[m.e0(d3)]);
        sb.append(", ");
        sb.append(g02 + 1);
        ((TextView) findViewById(R.id.bridestarname)).setText(sb.toString());
        ((TextView) findViewById(R.id.bridegroomname)).setText(this.f4477i.n.toUpperCase());
        m mVar3 = this.f4475d;
        double[] dArr3 = ((N1) this.f4479o.f27e).f538c;
        Objects.requireNonNull(this.f4476f);
        double d4 = dArr3[1];
        mVar3.getClass();
        int g03 = m.g0(d4);
        StringBuilder sb2 = new StringBuilder();
        String[] stringArray2 = getResources().getStringArray(R.array.stars);
        m mVar4 = this.f4475d;
        double[] dArr4 = ((N1) this.f4479o.f27e).f538c;
        Objects.requireNonNull(this.f4476f);
        double d5 = dArr4[1];
        mVar4.getClass();
        sb2.append(stringArray2[m.e0(d5)]);
        sb2.append(", ");
        sb2.append(g03 + 1);
        ((TextView) findViewById(R.id.bridegroomstarname)).setText(sb2.toString());
        new m((Context) this);
        new C0003b(this);
        double[] dArr5 = ((N1) this.f4479o.f27e).f538c;
        Objects.requireNonNull(this.f4476f);
        double d6 = dArr5[4];
        double[] dArr6 = ((N1) this.f4479o.f27e).f538c;
        Objects.requireNonNull(this.f4476f);
        double d7 = dArr6[5];
        double[] dArr7 = ((N1) this.f4479o.f27e).f538c;
        Objects.requireNonNull(this.f4476f);
        double I02 = m.I0(d6 + d7 + dArr7[0], 360);
        this.f4475d.getClass();
        ((TextView) findViewById(R.id.bheeja)).setText(m.w0(I02));
        double[] dArr8 = ((N1) this.f4478j.f27e).f538c;
        Objects.requireNonNull(this.f4476f);
        double d8 = dArr8[4];
        double[] dArr9 = ((N1) this.f4478j.f27e).f538c;
        Objects.requireNonNull(this.f4476f);
        double d9 = dArr9[2];
        double[] dArr10 = ((N1) this.f4478j.f27e).f538c;
        Objects.requireNonNull(this.f4476f);
        double I03 = m.I0(d8 + d9 + dArr10[1], 360);
        this.f4475d.getClass();
        ((TextView) findViewById(R.id.kshetra)).setText(m.w0(I03));
        N n3 = this.g;
        double d10 = n3.f531l;
        double d11 = n3.f532m;
        double[] dArr11 = new double[12];
        System.arraycopy(((N1) this.f4478j.f27e).f538c, 0, dArr11, 0, 10);
        dArr11[10] = d10;
        dArr11[11] = d11;
        int[] e2 = new U(this).e(dArr11);
        ((TextView) findViewById(R.id.bll)).setText(getResources().getStringArray(R.array.ayushya)[e2[0]]);
        ((TextView) findViewById(R.id.bmoon)).setText(getResources().getStringArray(R.array.ayushya)[e2[1]]);
        ((TextView) findViewById(R.id.bhl)).setText(getResources().getStringArray(R.array.ayushya)[e2[2]]);
        N n4 = this.f4477i;
        double d12 = n4.f531l;
        double d13 = n4.f532m;
        double[] dArr12 = new double[12];
        System.arraycopy(((N1) this.f4479o.f27e).f538c, 0, dArr12, 0, 10);
        dArr12[10] = d12;
        dArr12[11] = d13;
        int[] e3 = new U(this).e(dArr12);
        ((TextView) findViewById(R.id.gll)).setText(getResources().getStringArray(R.array.ayushya)[e3[0]]);
        ((TextView) findViewById(R.id.gmoon)).setText(getResources().getStringArray(R.array.ayushya)[e3[1]]);
        ((TextView) findViewById(R.id.ghl)).setText(getResources().getStringArray(R.array.ayushya)[e3[2]]);
        U u2 = new U(this);
        double[] dArr13 = ((N1) this.f4478j.f27e).f538c;
        Objects.requireNonNull(this.f4476f);
        double d14 = dArr13[1];
        double[] dArr14 = ((N1) this.f4479o.f27e).f538c;
        Objects.requireNonNull(this.f4476f);
        I j2 = u2.j(d14, dArr14[1]);
        TextView textView = (TextView) findViewById(R.id.ggm);
        TextView textView2 = (TextView) findViewById(R.id.gm);
        TextView textView3 = (TextView) findViewById(R.id.bgana);
        TextView textView4 = (TextView) findViewById(R.id.ggana);
        TextView textView5 = (TextView) findViewById(R.id.gana);
        TextView textView6 = (TextView) findViewById(R.id.brashi);
        TextView textView7 = (TextView) findViewById(R.id.grashi);
        TextView textView8 = (TextView) findViewById(R.id.rashi);
        TextView textView9 = (TextView) findViewById(R.id.bnadi);
        TextView textView10 = (TextView) findViewById(R.id.gnadi);
        TextView textView11 = (TextView) findViewById(R.id.nadi);
        TextView textView12 = (TextView) findViewById(R.id.mahendraValue);
        TextView textView13 = (TextView) findViewById(R.id.sthriValue);
        TextView textView14 = (TextView) findViewById(R.id.brajju);
        TextView textView15 = (TextView) findViewById(R.id.grajju);
        TextView textView16 = (TextView) findViewById(R.id.rajju);
        TextView textView17 = (TextView) findViewById(R.id.totalsalavali);
        TextView textView18 = (TextView) findViewById(R.id.bgm);
        TextView textView19 = (TextView) findViewById(R.id.verdict);
        ((TextView) findViewById(R.id.vedhe)).setText(j2.f473l);
        ((TextView) findViewById(R.id.bjathi)).setText(j2.f463a[1]);
        ((TextView) findViewById(R.id.gjathi)).setText(j2.f463a[0]);
        ((TextView) findViewById(R.id.jathi)).setText(j2.f463a[2]);
        ((TextView) findViewById(R.id.bvashya)).setText(j2.f464b[1]);
        ((TextView) findViewById(R.id.gvashya)).setText(j2.f464b[0]);
        ((TextView) findViewById(R.id.vashya)).setText(j2.f464b[2]);
        ((TextView) findViewById(R.id.bdina)).setText(j2.f465c[1]);
        ((TextView) findViewById(R.id.gdina)).setText(j2.f465c[0]);
        ((TextView) findViewById(R.id.dina)).setText(j2.f465c[2]);
        ((TextView) findViewById(R.id.byoni)).setText(j2.f466d[1]);
        ((TextView) findViewById(R.id.gyoni)).setText(j2.f466d[0]);
        ((TextView) findViewById(R.id.yoni)).setText(j2.f466d[2]);
        textView18.setText(j2.f467e[1]);
        textView.setText(j2.f467e[0]);
        textView2.setText(j2.f467e[2]);
        textView3.setText(j2.f468f[1]);
        textView4.setText(j2.f468f[0]);
        textView5.setText(j2.f468f[2]);
        textView6.setText(j2.g[1]);
        textView7.setText(j2.g[0]);
        textView8.setText(j2.g[2]);
        textView9.setText(j2.f469h[1]);
        textView10.setText(j2.f469h[0]);
        textView11.setText(j2.f469h[2]);
        textView12.setText(j2.f472k);
        textView13.setText(j2.f471j);
        textView14.setText(j2.f470i[1]);
        textView15.setText(j2.f470i[0]);
        textView16.setText(j2.f470i[2]);
        TextView textView20 = textView17;
        textView20.setText(String.valueOf(Float.valueOf(j2.f469h[2]).floatValue() + A.a.g(j2.g[2], A.a.g(j2.f468f[2], A.a.g(j2.f467e[2], A.a.g(j2.f466d[2], A.a.g(j2.f465c[2], A.a.g(j2.f464b[2], Float.valueOf(j2.f463a[2]).floatValue()))))))));
        if (j2.f474m == 0) {
            resources = getResources();
            i2 = R.string.v_match;
        } else {
            resources = getResources();
            i2 = R.string.v_no_match;
        }
        textView19.setText(resources.getString(i2));
        U u3 = new U(this);
        int d15 = u3.d(((N1) this.f4478j.f27e).f538c, ((N1) this.f4479o.f27e).f538c);
        int d16 = u3.d(((N1) this.f4479o.f27e).f538c, ((N1) this.f4478j.f27e).f538c);
        ((TextView) findViewById(R.id.bruna)).setText(d15 + "/10");
        ((TextView) findViewById(R.id.gruna)).setText(d16 + "/10");
        float[] c3 = new U(this).c(((N1) this.f4478j.f27e).f538c);
        ((TextView) findViewById(R.id.bdoshal)).setText(String.valueOf(c3[0]));
        ((TextView) findViewById(R.id.bdosham)).setText(String.valueOf(c3[1]));
        ((TextView) findViewById(R.id.bdoshav)).setText(String.valueOf(c3[2]));
        float[] c4 = new U(this).c(((N1) this.f4479o.f27e).f538c);
        ((TextView) findViewById(R.id.gdoshal)).setText(String.valueOf(c4[0]));
        ((TextView) findViewById(R.id.gdosham)).setText(String.valueOf(c4[1]));
        ((TextView) findViewById(R.id.gdoshav)).setText(String.valueOf(c4[2]));
        int s2 = new U(this).s(((N1) this.f4479o.f27e).f538c, ((N1) this.f4478j.f27e).f538c);
        ((TextView) findViewById(R.id.sustana)).setText(String.format(Locale.US, "%2.2f", new Object[]{Float.valueOf(((float) ((18 - s2) * 100)) / 18.0f)}).concat("%"));
        double[] dArr15 = ((N1) this.f4478j.f27e).f538c;
        Objects.requireNonNull(this.f4476f);
        int i6 = (int) (dArr15[1] / 30.0d);
        double[] dArr16 = ((N1) this.f4479o.f27e).f538c;
        Objects.requireNonNull(this.f4476f);
        int h2 = h((int) (dArr16[1] / 30.0d), this.g, this.f4478j);
        int h3 = h(i6, this.f4477i, this.f4479o);
        ((TextView) findViewById(R.id.bridebindu)).setText(String.valueOf(h2));
        ((TextView) findViewById(R.id.groombindu)).setText(String.valueOf(h3));
        TextView textView21 = (TextView) findViewById(R.id.bridetick);
        TextView textView22 = (TextView) findViewById(R.id.groomtick);
        if (this.g.f534p) {
            i3 = 0;
            textView21.setVisibility(0);
        } else {
            i3 = 0;
        }
        if (this.f4477i.f534p) {
            textView22.setVisibility(i3);
        }
        g(R.id.bridechartd1, R.id.bridechartd9, R.id.bridechartbhava, this.g, this.f4478j);
        g(R.id.bridegroomchartd1, R.id.bridegroomchartd9, R.id.bridegroomchartbhava, this.f4477i, this.f4479o);
        o oVar7 = this.f4478j;
        o oVar8 = this.f4479o;
        double[] dArr17 = new double[11];
        double[] dArr18 = new double[10];
        N1 n12 = (N1) oVar7.f27e;
        dArr17[0] = n12.f537b;
        dArr18[0] = ((N1) oVar8.f27e).f537b;
        double[] dArr19 = n12.f538c;
        System.arraycopy(dArr19, 0, dArr17, 1, dArr19.length);
        oVar7.k();
        N1 n13 = (N1) oVar7.f27e;
        dArr17[10] = n13.f536a;
        N1 n14 = (N1) oVar8.f27e;
        System.arraycopy(n14.f538c, 0, dArr18, 1, 9);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.overlapChart);
        linearLayout.removeAllViews();
        s sVar = new s((Context) this);
        int d02 = this.f4475d.d0("CHART_STYLE");
        if (d02 == 1 || d02 == 2) {
            m mVar5 = this.f4475d;
            int i7 = this.f4476f.f732r;
            mVar5.getClass();
            i4 = (int) (((float) i7) * 2.5f);
        } else {
            i4 = 0;
        }
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Canvas canvas = new Canvas(Bitmap.createBitmap(10, 10, config));
        C0019g0 g0Var = new C0019g0(this);
        C0065w wVar = new C0065w(this);
        Objects.requireNonNull(this.f4476f);
        double d17 = dArr17[10];
        double[] dArr20 = n13.f538c;
        String[] g2 = g0Var.g(0, n13.g, n13.f541f, d17, dArr20);
        Objects.requireNonNull(this.f4476f);
        String[] stringArray3 = getResources().getStringArray(R.array.divisions);
        Objects.requireNonNull(this.f4476f);
        wVar.q(g2, (int) (sVar.z(n13.f537b, 0) / 30.0d), new int[]{-1, -1}, 0, stringArray3[0]);
        Objects.requireNonNull(this.f4476f);
        double[] dArr21 = n14.f538c;
        boolean[] zArr = n14.g;
        boolean[] zArr2 = n14.f541f;
        String[] h4 = g0Var.h(0, zArr, zArr2, dArr21);
        Objects.requireNonNull(this.f4476f);
        this.f4475d.getClass();
        Typeface typeface = Typeface.DEFAULT;
        wVar.r(h4, (int) (sVar.z(n14.f537b, 0) / 30.0d), 0, (int) (((float) this.f4476f.f724i) * 1.3f), typeface);
        wVar.draw(canvas);
        linearLayout.addView(wVar, this.f4475d.k0(), this.f4475d.k0() + i4);
        Canvas canvas2 = new Canvas(Bitmap.createBitmap(10, 10, config));
        C0019g0 g0Var2 = new C0019g0(this);
        C0065w wVar2 = new C0065w(this);
        Objects.requireNonNull(this.f4476f);
        double d18 = dArr17[10];
        double[] dArr22 = n13.f538c;
        String[] g3 = g0Var2.g(5, n13.g, n13.f541f, d18, dArr22);
        Objects.requireNonNull(this.f4476f);
        C0065w wVar3 = wVar2;
        String[] stringArray4 = getResources().getStringArray(R.array.divisions);
        Objects.requireNonNull(this.f4476f);
        wVar3.q(g3, (int) (sVar.z(n13.f537b, 5) / 30.0d), new int[]{-1, -1}, 0, stringArray4[5]);
        Objects.requireNonNull(this.f4476f);
        String[] h5 = g0Var2.h(5, zArr, zArr2, n14.f538c);
        Objects.requireNonNull(this.f4476f);
        this.f4475d.getClass();
        wVar3.r(h5, (int) (sVar.z(n14.f537b, 5) / 30.0d), 0, (int) (((float) this.f4476f.f724i) * 1.3f), typeface);
        wVar3.draw(canvas2);
        linearLayout.addView(wVar3, this.f4475d.k0(), this.f4475d.k0() + i4);
        C0041n1 n1Var = new C0041n1(this);
        View inflate = getLayoutInflater().inflate(R.layout.chart_table_holder, (ViewGroup) null);
        int[] iArr = new int[2];
        iArr[1] = 1;
        iArr[0] = 4;
        Class<String> cls = String.class;
        String[][] strArr = (String[][]) Array.newInstance(cls, iArr);
        n1Var.f1000o = strArr;
        strArr[0][0] = getResources().getString(R.string.bhava);
        n1Var.f1000o[1][0] = getResources().getString(R.string.bride);
        n1Var.f1000o[2][0] = getResources().getString(R.string.groom);
        n1Var.f1000o[3][0] = getResources().getString(R.string.OnlyTotal);
        n1Var.f988a = new int[]{(int) getResources().getDimension(R.dimen.dp70)};
        int[] iArr2 = new int[2];
        iArr2[1] = 12;
        iArr2[0] = 4;
        n1Var.f1001p = (String[][]) Array.newInstance(cls, iArr2);
        int i8 = (int) (((N1) this.f4478j.f27e).f537b / 30.0d);
        int i9 = (int) (((N1) this.f4479o.f27e).f537b / 30.0d);
        int i10 = 0;
        while (true) {
            String[] strArr2 = n1Var.f1001p[0];
            if (i10 < strArr2.length) {
                int i11 = i10 + 1;
                strArr2[i10] = String.valueOf(i11);
                String[] strArr3 = n1Var.f1001p[1];
                int[] iArr3 = this.g.f533o;
                int i12 = i8 + i10;
                this.f4475d.getClass();
                strArr3[i10] = String.valueOf(iArr3[m.J0(i12, 12)]);
                String[] strArr4 = n1Var.f1001p[2];
                int[] iArr4 = this.f4477i.f533o;
                int i13 = i9 + i10;
                this.f4475d.getClass();
                strArr4[i10] = String.valueOf(iArr4[m.J0(i13, 12)]);
                String[] strArr5 = n1Var.f1001p[3];
                int[] iArr5 = this.g.f533o;
                this.f4475d.getClass();
                int i14 = iArr5[m.J0(i12, 12)];
                int[] iArr6 = this.f4477i.f533o;
                this.f4475d.getClass();
                strArr5[i10] = String.valueOf(i14 + iArr6[m.J0(i13, 12)]);
                i10 = i11;
            } else {
                n1Var.g = new int[]{(int) getResources().getDimension(R.dimen.dp40)};
                Objects.requireNonNull(this.f4476f);
                n1Var.f993f = new int[]{1};
                n1Var.f1011z = R.id.table2;
                n1Var.f1010y = R.id.freeze2;
                this.f4475d.r(inflate, n1Var);
                LinearLayout linearLayout2 = (LinearLayout) findViewById(R.id.sav);
                linearLayout2.removeAllViews();
                linearLayout2.addView(inflate);
                TextView textView23 = (TextView) findViewById(R.id.gdasha6);
                TextView textView24 = (TextView) findViewById(R.id.gdasha7);
                TextView textView25 = (TextView) findViewById(R.id.gdasha8);
                TextView textView26 = (TextView) findViewById(R.id.gdasha9);
                double[] dArr23 = ((N1) this.f4478j.f27e).f538c;
                TextView textView27 = (TextView) findViewById(R.id.gdasha5);
                Objects.requireNonNull(this.f4476f);
                TextView textView28 = (TextView) findViewById(R.id.gdasha3);
                TextView textView29 = (TextView) findViewById(R.id.gdasha4);
                String[] i15 = i(dArr23[1], this.g);
                double[] dArr24 = ((N1) this.f4479o.f27e).f538c;
                Objects.requireNonNull(this.f4476f);
                TextView textView30 = (TextView) findViewById(R.id.gdasha1);
                String[] i16 = i(dArr24[1], this.f4477i);
                ((TextView) findViewById(R.id.bdasha1)).setText(i16[0]);
                ((TextView) findViewById(R.id.bdasha2)).setText(i16[1]);
                ((TextView) findViewById(R.id.bdasha3)).setText(i16[2]);
                ((TextView) findViewById(R.id.bdasha4)).setText(i16[3]);
                ((TextView) findViewById(R.id.bdasha5)).setText(i16[4]);
                ((TextView) findViewById(R.id.bdasha6)).setText(i16[5]);
                ((TextView) findViewById(R.id.bdasha7)).setText(i16[6]);
                ((TextView) findViewById(R.id.bdasha8)).setText(i16[7]);
                ((TextView) findViewById(R.id.bdasha9)).setText(i16[8]);
                textView30.setText(i15[0]);
                ((TextView) findViewById(R.id.gdasha2)).setText(i15[1]);
                textView28.setText(i15[2]);
                textView29.setText(i15[3]);
                textView27.setText(i15[4]);
                textView23.setText(i15[5]);
                textView24.setText(i15[6]);
                textView25.setText(i15[7]);
                textView26.setText(i15[8]);
                return;
            }
        }
    }

    public final boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.back, menu);
        return super.onCreateOptionsMenu(menu);
    }

    public final void onDestroy() {
        super.onDestroy();
        finish();
    }

    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.action_back) {
            super.onBackPressed();
            return true;
        } else if (menuItem.getItemId() != R.id.screenShot) {
            return true;
        } else {
            Drawable background = getWindow().getDecorView().getBackground();
            this.f4475d.R0((LinearLayout) findViewById(R.id.parent), background, this);
            return true;
        }
    }
}
