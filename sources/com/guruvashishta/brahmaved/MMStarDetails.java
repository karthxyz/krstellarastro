package com.guruvashishta.brahmaved;

import A.a;
import C0.m;
import H0.C0000a;
import H0.C0041n1;
import H0.I;
import H0.L;
import H0.U;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.core.view.C0144b0;
import androidx.core.view.O;
import androidx.core.view.P0;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.api.client.http.HttpStatusCodes;
import f.C0325n;
import java.lang.reflect.Array;
import java.util.WeakHashMap;

public class MMStarDetails extends C0325n implements AdapterView.OnItemSelectedListener {

    /* renamed from: o  reason: collision with root package name */
    public static final /* synthetic */ int f4459o = 0;

    /* renamed from: d  reason: collision with root package name */
    public m f4460d;

    /* renamed from: f  reason: collision with root package name */
    public Spinner f4461f;
    public Spinner g;

    /* renamed from: i  reason: collision with root package name */
    public Spinner f4462i;

    /* renamed from: j  reason: collision with root package name */
    public Spinner f4463j;

    public final void f() {
        Resources resources;
        int i2;
        I j2 = new U(this).j(((double) (((this.f4462i.getSelectedItemPosition() * HttpStatusCodes.STATUS_CODE_OK) + (this.f4461f.getSelectedItemPosition() * 800)) + 10)) / 60.0d, ((double) (((this.f4463j.getSelectedItemPosition() * HttpStatusCodes.STATUS_CODE_OK) + (this.g.getSelectedItemPosition() * 800)) + 10)) / 60.0d);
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
        textView14.setText(j2.f470i[0]);
        textView15.setText(j2.f470i[1]);
        textView16.setText(j2.f470i[2]);
        TextView textView20 = textView17;
        textView20.setText(String.valueOf(Float.valueOf(j2.f469h[2]).floatValue() + a.g(j2.g[2], a.g(j2.f468f[2], a.g(j2.f467e[2], a.g(j2.f466d[2], a.g(j2.f465c[2], a.g(j2.f464b[2], Float.valueOf(j2.f463a[2]).floatValue()))))))));
        if (j2.f474m == 0) {
            resources = getResources();
            i2 = R.string.v_match;
        } else {
            resources = getResources();
            i2 = R.string.v_no_match;
        }
        textView19.setText(resources.getString(i2));
    }

    public final void onBackPressed() {
        super.onBackPressed();
    }

    public final void onCreate(Bundle bundle) {
        int i2 = 0;
        super.onCreate(bundle);
        setContentView((int) R.layout.mmstardetails);
        C0000a aVar = new C0000a(6);
        WeakHashMap weakHashMap = C0144b0.f2916a;
        O.u((LinearLayout) findViewById(R.id.parent), aVar);
        P0 p02 = new P0(getWindow(), getWindow().getDecorView());
        p02.b(7);
        p02.a(true);
        m mVar = new m((Context) this);
        this.f4460d = mVar;
        if (mVar.Q("screenON")) {
            getWindow().addFlags(UserVerificationMethods.USER_VERIFY_PATTERN);
        } else {
            getWindow().clearFlags(UserVerificationMethods.USER_VERIFY_PATTERN);
        }
        this.f4461f = (Spinner) findViewById(R.id.bstar);
        this.g = (Spinner) findViewById(R.id.gstar);
        this.f4462i = (Spinner) findViewById(R.id.bpada);
        this.f4463j = (Spinner) findViewById(R.id.gpada);
        this.f4461f.setOnItemSelectedListener(this);
        this.f4462i.setOnItemSelectedListener(this);
        this.g.setOnItemSelectedListener(this);
        this.f4463j.setOnItemSelectedListener(this);
        ((Button) findViewById(R.id.reference)).setOnClickListener(new L(this, 1));
        f();
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.table);
        linearLayout.removeAllViews();
        U u2 = new U(this);
        int[][] iArr = {new int[]{0, 0}, new int[]{1, 0}, new int[]{2, 0}, new int[]{2, 1}, new int[]{3, 0}, new int[]{4, 0}, new int[]{4, 2}, new int[]{5, 0}, new int[]{6, 0}, new int[]{6, 3}, new int[]{7, 0}, new int[]{8, 0}, new int[]{9, 0}, new int[]{10, 0}, new int[]{11, 0}, new int[]{11, 1}, new int[]{12, 0}, new int[]{13, 0}, new int[]{13, 2}, new int[]{14, 0}, new int[]{15, 0}, new int[]{15, 3}, new int[]{16, 0}, new int[]{17, 0}, new int[]{18, 0}, new int[]{19, 0}, new int[]{20, 0}, new int[]{20, 1}, new int[]{21, 0}, new int[]{22, 0}, new int[]{22, 2}, new int[]{23, 0}, new int[]{24, 0}, new int[]{24, 3}, new int[]{25, 0}, new int[]{26, 0}};
        C0041n1 n1Var = new C0041n1(this);
        View inflate = getLayoutInflater().inflate(R.layout.chart_table_holder, (ViewGroup) null);
        int[] iArr2 = new int[2];
        iArr2[1] = 1;
        iArr2[0] = 37;
        Class<String> cls = String.class;
        String[][] strArr = (String[][]) Array.newInstance(cls, iArr2);
        n1Var.f1000o = strArr;
        strArr[0][0] = " ";
        int i3 = 1;
        for (int i4 = 36; i3 <= i4; i4 = 36) {
            String[] strArr2 = n1Var.f1000o[i3];
            StringBuilder sb = new StringBuilder();
            int i5 = i3 - 1;
            sb.append(getResources().getStringArray(R.array.stars)[iArr[i5][0]]);
            sb.append("-");
            sb.append(getResources().getStringArray(R.array.padas)[iArr[i5][1]]);
            strArr2[0] = sb.toString();
            i3++;
        }
        n1Var.f988a = new int[]{(int) getResources().getDimension(R.dimen.dp140)};
        int[] iArr3 = new int[2];
        int i6 = 36;
        iArr3[1] = 36;
        iArr3[0] = 37;
        n1Var.f1001p = (String[][]) Array.newInstance(cls, iArr3);
        int i7 = 0;
        while (i7 < i6) {
            n1Var.f1001p[0][i7] = getResources().getStringArray(R.array.stars)[iArr[i7][0]] + "-" + getResources().getStringArray(R.array.padas)[iArr[i7][1]];
            i7++;
            i6 = 36;
        }
        int i8 = i6;
        int i9 = 1;
        while (i9 <= i8) {
            int i10 = i2;
            while (i10 < i8) {
                int[] iArr4 = iArr[i9 - 1];
                int i11 = iArr4[1] * HttpStatusCodes.STATUS_CODE_OK;
                int[] iArr5 = iArr[i10];
                I j2 = u2.j(((double) ((i11 + (iArr4[i2] * 800)) + 10)) / 60.0d, ((double) (((iArr5[1] * HttpStatusCodes.STATUS_CODE_OK) + (iArr5[i2] * 800)) + 10)) / 60.0d);
                n1Var.f1001p[i9][i10] = String.valueOf(Float.valueOf(j2.f469h[2]).floatValue() + a.g(j2.g[2], a.g(j2.f468f[2], a.g(j2.f467e[2], a.g(j2.f466d[2], a.g(j2.f465c[2], a.g(j2.f464b[2], Float.valueOf(j2.f463a[2]).floatValue())))))));
                i10++;
                iArr = iArr;
                i2 = 0;
                i8 = 36;
            }
            int[][] iArr6 = iArr;
            i9++;
            i2 = 0;
            i8 = 36;
        }
        n1Var.g = new int[]{(int) getResources().getDimension(R.dimen.dp140)};
        n1Var.f1011z = R.id.table;
        n1Var.f1010y = R.id.freeze;
        linearLayout.addView(this.f4460d.r(inflate, n1Var));
    }

    public final boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.back, menu);
        return super.onCreateOptionsMenu(menu);
    }

    public final void onItemSelected(AdapterView adapterView, View view, int i2, long j2) {
        f();
    }

    public final void onNothingSelected(AdapterView adapterView) {
    }

    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.action_back) {
            return true;
        }
        super.onBackPressed();
        return true;
    }
}
