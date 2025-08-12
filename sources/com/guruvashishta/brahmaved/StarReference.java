package com.guruvashishta.brahmaved;

import C0.m;
import H0.C0000a;
import H0.C0003b;
import H0.C0041n1;
import android.content.Context;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.view.C0144b0;
import androidx.core.view.O;
import androidx.core.view.P0;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import f.C0325n;
import java.lang.reflect.Array;
import java.util.WeakHashMap;

public class StarReference extends C0325n {

    /* renamed from: f  reason: collision with root package name */
    public static final /* synthetic */ int f4494f = 0;

    /* renamed from: d  reason: collision with root package name */
    public m f4495d;

    public final void onBackPressed() {
        super.onBackPressed();
        finish();
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView((int) R.layout.starreference);
        C0000a aVar = new C0000a(12);
        WeakHashMap weakHashMap = C0144b0.f2916a;
        O.u((LinearLayout) findViewById(R.id.parent), aVar);
        P0 p02 = new P0(getWindow(), getWindow().getDecorView());
        p02.b(7);
        p02.a(true);
        m mVar = new m((Context) this);
        this.f4495d = mVar;
        if (mVar.Q("screenON")) {
            getWindow().addFlags(UserVerificationMethods.USER_VERIFY_PATTERN);
        } else {
            getWindow().clearFlags(UserVerificationMethods.USER_VERIFY_PATTERN);
        }
        C0041n1 n1Var = new C0041n1(this);
        int[] iArr = new int[2];
        iArr[1] = 1;
        iArr[0] = 28;
        Class<String> cls = String.class;
        String[][] strArr = (String[][]) Array.newInstance(cls, iArr);
        n1Var.f1000o = strArr;
        strArr[0][0] = getResources().getString(R.string.star);
        int i2 = 1;
        while (true) {
            String[][] strArr2 = n1Var.f1000o;
            if (i2 >= strArr2.length) {
                break;
            }
            strArr2[i2][0] = getResources().getStringArray(R.array.stars)[i2 - 1];
            i2++;
        }
        n1Var.f988a = new int[]{(int) (getResources().getDimension(R.dimen.dp10) + getResources().getDimension(R.dimen.dp120))};
        int[] iArr2 = new int[2];
        iArr2[1] = 4;
        iArr2[0] = 28;
        String[][] strArr3 = (String[][]) Array.newInstance(cls, iArr2);
        n1Var.f1001p = strArr3;
        strArr3[0][0] = getResources().getString(R.string.onlypada) + " 1";
        n1Var.f1001p[0][1] = getResources().getString(R.string.onlypada) + " 2";
        n1Var.f1001p[0][2] = getResources().getString(R.string.onlypada) + " 3";
        n1Var.f1001p[0][3] = getResources().getString(R.string.onlypada) + " 4";
        for (int i3 = 1; i3 < n1Var.f1001p.length; i3++) {
            String[] split = getResources().getStringArray(R.array.swara)[i3 - 1].split(",");
            String[][] strArr4 = n1Var.f1001p;
            strArr4[i3][0] = split[0];
            strArr4[i3][1] = split[1];
            strArr4[i3][2] = split[2];
            strArr4[i3][3] = split[3];
        }
        new C0003b(this);
        n1Var.g = new int[]{(int) getResources().getDimension(R.dimen.dp60)};
        n1Var.f993f = new int[]{1};
        n1Var.f1011z = R.id.table;
        n1Var.f1010y = R.id.freeze;
        View r2 = this.f4495d.r(getLayoutInflater().inflate(R.layout.chart_table_holder, (ViewGroup) null), n1Var);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.swara);
        linearLayout.removeAllViews();
        linearLayout.addView(r2);
    }

    public final boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.back, menu);
        return super.onCreateOptionsMenu(menu);
    }

    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.action_back) {
            return true;
        }
        onBackPressed();
        return true;
    }
}
