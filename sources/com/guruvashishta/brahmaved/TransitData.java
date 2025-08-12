package com.guruvashishta.brahmaved;

import C.j;
import C0.m;
import H0.C0000a;
import H0.C0003b;
import H0.C0015f;
import I0.l;
import I0.r;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.os.Build;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.C0144b0;
import androidx.core.view.M0;
import androidx.core.view.O;
import androidx.core.view.O0;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import f.C0325n;
import java.util.Objects;
import java.util.WeakHashMap;

public class TransitData extends C0325n implements View.OnClickListener {

    /* renamed from: p  reason: collision with root package name */
    public static final /* synthetic */ int f4531p = 0;

    /* renamed from: d  reason: collision with root package name */
    public m f4532d;

    /* renamed from: f  reason: collision with root package name */
    public C0003b f4533f;
    public Button g;

    /* renamed from: i  reason: collision with root package name */
    public double f4534i;

    /* renamed from: j  reason: collision with root package name */
    public double[] f4535j;

    /* renamed from: o  reason: collision with root package name */
    public j f4536o;

    public final int[] f(String str) {
        int[] iArr = new int[6];
        String[] split = str.replaceAll("\\s+", ":").split("[-:]");
        int i2 = 0;
        iArr[0] = Integer.parseInt(split[0]);
        iArr[2] = Integer.parseInt(split[2]);
        iArr[3] = Integer.parseInt(split[3]);
        iArr[4] = Integer.parseInt(split[4]);
        iArr[5] = Integer.parseInt(split[5]);
        while (true) {
            if (i2 >= 12) {
                break;
            } else if (split[1].equals(getResources().getStringArray(R.array.month)[i2])) {
                iArr[1] = i2 + 1;
                break;
            } else {
                i2++;
            }
        }
        return iArr;
    }

    public final void g(boolean z2) {
        TextView textView;
        TextView textView2;
        TextView textView3;
        TextView textView4;
        TextView textView5 = (TextView) findViewById(R.id.tr_ju);
        TextView textView6 = (TextView) findViewById(R.id.tr_ju_period_start);
        TextView textView7 = (TextView) findViewById(R.id.tr_ju_period_retro);
        TextView textView8 = (TextView) findViewById(R.id.tr_ju_period_reentry);
        TextView textView9 = (TextView) findViewById(R.id.tr_ju_period_end);
        TextView textView10 = (TextView) findViewById(R.id.tr_ju_retro_start);
        TextView textView11 = (TextView) findViewById(R.id.tr_ju_retro_end);
        TextView textView12 = (TextView) findViewById(R.id.tr_ju_sthambana_start);
        TextView textView13 = (TextView) findViewById(R.id.tr_ju_sthambana_end);
        TextView textView14 = (TextView) findViewById(R.id.tr_ju_sthambana_start2);
        TextView textView15 = (TextView) findViewById(R.id.tr_ju_sthambana_end2);
        int[] iArr = new int[6];
        if (textView6.getText().toString().isEmpty()) {
            l lVar = new l();
            iArr[0] = lVar.f1314e;
            iArr[1] = lVar.f1313d;
            iArr[2] = lVar.f1312c;
            double d2 = lVar.f1315f;
            textView2 = textView15;
            int i2 = (int) d2;
            iArr[3] = i2;
            textView = textView14;
            double d3 = (d2 - ((double) i2)) * 60.0d;
            int i3 = (int) d3;
            iArr[4] = i3;
            iArr[5] = (int) ((d3 - ((double) i3)) * 60.0d);
        } else {
            textView = textView14;
            textView2 = textView15;
            iArr = f(textView6.getText().toString());
        }
        double d4 = (((double) iArr[4]) / 60.0d) + ((double) iArr[3]);
        double d5 = (this.f4534i / 24.0d) + new l(iArr[2], iArr[1], iArr[0], (((double) iArr[5]) / 3600.0d) + d4).f1310a;
        if (z2) {
            double[] dArr = this.f4535j;
            Objects.requireNonNull(this.f4533f);
            m mVar = this.f4532d;
            double[] dArr2 = this.f4535j;
            Objects.requireNonNull(this.f4533f);
            double d6 = dArr2[4];
            textView3 = textView13;
            mVar.getClass();
            dArr[4] = m.I0(d6 + 30.0d, 360);
        } else {
            textView3 = textView13;
            double[] dArr3 = this.f4535j;
            Objects.requireNonNull(this.f4533f);
            m mVar2 = this.f4532d;
            double[] dArr4 = this.f4535j;
            Objects.requireNonNull(this.f4533f);
            mVar2.getClass();
            dArr3[4] = m.I0(dArr4[4] - 60.0d, 360);
            j jVar = this.f4536o;
            double[] dArr5 = this.f4535j;
            Objects.requireNonNull(this.f4533f);
            d5 = jVar.u(dArr5[4], d5, 5, true);
            double[] dArr6 = this.f4535j;
            Objects.requireNonNull(this.f4533f);
            m mVar3 = this.f4532d;
            double[] dArr7 = this.f4535j;
            Objects.requireNonNull(this.f4533f);
            mVar3.getClass();
            dArr6[4] = m.I0(dArr7[4] + 30.0d, 360);
        }
        double d7 = d5;
        String[] stringArray = getResources().getStringArray(R.array.sign);
        double[] dArr8 = this.f4535j;
        Objects.requireNonNull(this.f4533f);
        textView5.setText(stringArray[(int) (dArr8[4] / 30.0d)]);
        j jVar2 = this.f4536o;
        double[] dArr9 = this.f4535j;
        Objects.requireNonNull(this.f4533f);
        double u2 = jVar2.u(dArr9[4], d7, 5, false);
        textView6.setText(this.f4532d.k(u2 - (this.f4534i / 24.0d)));
        m mVar4 = this.f4532d;
        double[] dArr10 = this.f4535j;
        Objects.requireNonNull(this.f4533f);
        mVar4.getClass();
        double d8 = u2;
        double u3 = this.f4536o.u(m.I0(dArr10[4] + 30.0d, 360), d8, 5, false);
        textView9.setText(this.f4532d.k(u3 - (this.f4534i / 24.0d)));
        m mVar5 = this.f4532d;
        double[] dArr11 = this.f4535j;
        Objects.requireNonNull(this.f4533f);
        mVar5.getClass();
        double u4 = this.f4536o.u(m.I0((dArr11[4] - 30.0d) + 29.999999d, 360), d8, 5, false);
        if (u4 < u3) {
            textView7.setText(this.f4532d.k(u4 - (this.f4534i / 24.0d)));
            j jVar3 = this.f4536o;
            double[] dArr12 = this.f4535j;
            Objects.requireNonNull(this.f4533f);
            textView4 = textView3;
            textView8.setText(this.f4532d.k(jVar3.u(dArr12[4], u4, 5, false) - (this.f4534i / 24.0d)));
        } else {
            textView4 = textView3;
            textView7.setText("----");
            textView8.setText("----");
        }
        double t2 = this.f4536o.t(5, -0.0d, u2);
        if (t2 < u3) {
            textView10.setText(this.f4532d.k(t2 - (this.f4534i / 24.0d)));
            textView11.setText(this.f4532d.k(this.f4536o.t(5, 0.0d, t2 + 5.0d) - (this.f4534i / 24.0d)));
            double v2 = this.f4536o.v(5, 0.008333d, u2);
            textView12.setText(this.f4532d.k(v2 - (this.f4534i / 24.0d)));
            double v3 = this.f4536o.v(5, -0.008333d, v2);
            textView4.setText(this.f4532d.k(v3 - (this.f4534i / 24.0d)));
            double v4 = this.f4536o.v(5, -0.008333d, v3);
            textView.setText(this.f4532d.k(v4 - (this.f4534i / 24.0d)));
            TextView textView16 = textView2;
            textView16.setText(this.f4532d.k(this.f4536o.v(5, 0.008333d, v4) - (this.f4534i / 24.0d)));
            return;
        }
        textView10.setText("----");
        textView11.setText("----");
        textView12.setText("----");
        textView4.setText("----");
        textView.setText("----");
        textView2.setText("----");
    }

    public final void h(boolean z2) {
        TextView textView;
        TextView textView2;
        TextView textView3;
        TextView textView4;
        TextView textView5 = (TextView) findViewById(R.id.tr_ma);
        TextView textView6 = (TextView) findViewById(R.id.tr_ma_period_start);
        TextView textView7 = (TextView) findViewById(R.id.tr_ma_period_retro);
        TextView textView8 = (TextView) findViewById(R.id.tr_ma_period_reentry);
        TextView textView9 = (TextView) findViewById(R.id.tr_ma_period_end);
        TextView textView10 = (TextView) findViewById(R.id.tr_ma_retro_start);
        TextView textView11 = (TextView) findViewById(R.id.tr_ma_retro_end);
        TextView textView12 = (TextView) findViewById(R.id.tr_ma_sthambana_start);
        TextView textView13 = (TextView) findViewById(R.id.tr_ma_sthambana_end);
        TextView textView14 = (TextView) findViewById(R.id.tr_ma_sthambana_start2);
        TextView textView15 = (TextView) findViewById(R.id.tr_ma_sthambana_end2);
        int[] iArr = new int[6];
        if (textView6.getText().toString().isEmpty()) {
            l lVar = new l();
            iArr[0] = lVar.f1314e;
            iArr[1] = lVar.f1313d;
            iArr[2] = lVar.f1312c;
            double d2 = lVar.f1315f;
            int i2 = (int) d2;
            iArr[3] = i2;
            textView2 = textView14;
            textView = textView15;
            double d3 = (d2 - ((double) i2)) * 60.0d;
            int i3 = (int) d3;
            iArr[4] = i3;
            iArr[5] = (int) ((d3 - ((double) i3)) * 60.0d);
        } else {
            textView2 = textView14;
            textView = textView15;
            iArr = f(textView6.getText().toString());
        }
        double d4 = (((double) iArr[4]) / 60.0d) + ((double) iArr[3]);
        double d5 = (this.f4534i / 24.0d) + new l(iArr[2], iArr[1], iArr[0], (((double) iArr[5]) / 3600.0d) + d4).f1310a;
        if (z2) {
            double[] dArr = this.f4535j;
            Objects.requireNonNull(this.f4533f);
            m mVar = this.f4532d;
            double[] dArr2 = this.f4535j;
            Objects.requireNonNull(this.f4533f);
            double d6 = dArr2[2];
            textView3 = textView13;
            mVar.getClass();
            dArr[2] = m.I0(d6 + 30.0d, 360);
        } else {
            textView3 = textView13;
            double[] dArr3 = this.f4535j;
            Objects.requireNonNull(this.f4533f);
            m mVar2 = this.f4532d;
            double[] dArr4 = this.f4535j;
            Objects.requireNonNull(this.f4533f);
            mVar2.getClass();
            dArr3[2] = m.I0(dArr4[2] - 60.0d, 360);
            j jVar = this.f4536o;
            double[] dArr5 = this.f4535j;
            Objects.requireNonNull(this.f4533f);
            d5 = jVar.u(dArr5[2], d5, 4, true);
            double[] dArr6 = this.f4535j;
            Objects.requireNonNull(this.f4533f);
            m mVar3 = this.f4532d;
            double[] dArr7 = this.f4535j;
            Objects.requireNonNull(this.f4533f);
            mVar3.getClass();
            dArr6[2] = m.I0(dArr7[2] + 30.0d, 360);
        }
        double d7 = d5;
        String[] stringArray = getResources().getStringArray(R.array.sign);
        double[] dArr8 = this.f4535j;
        Objects.requireNonNull(this.f4533f);
        textView5.setText(stringArray[(int) (dArr8[2] / 30.0d)]);
        j jVar2 = this.f4536o;
        double[] dArr9 = this.f4535j;
        Objects.requireNonNull(this.f4533f);
        double u2 = jVar2.u(dArr9[2], d7, 4, false);
        textView6.setText(this.f4532d.k(u2 - (this.f4534i / 24.0d)));
        m mVar4 = this.f4532d;
        double[] dArr10 = this.f4535j;
        Objects.requireNonNull(this.f4533f);
        mVar4.getClass();
        double d8 = u2;
        double u3 = this.f4536o.u(m.I0(dArr10[2] + 30.0d, 360), d8, 4, false);
        textView9.setText(this.f4532d.k(u3 - (this.f4534i / 24.0d)));
        m mVar5 = this.f4532d;
        double[] dArr11 = this.f4535j;
        Objects.requireNonNull(this.f4533f);
        mVar5.getClass();
        double u4 = this.f4536o.u(m.I0((dArr11[2] - 30.0d) + 29.999999d, 360), d8, 4, false);
        if (u4 < u3) {
            textView7.setText(this.f4532d.k(u4 - (this.f4534i / 24.0d)));
            j jVar3 = this.f4536o;
            double[] dArr12 = this.f4535j;
            Objects.requireNonNull(this.f4533f);
            textView4 = textView3;
            textView8.setText(this.f4532d.k(jVar3.u(dArr12[2], u4, 4, false) - (this.f4534i / 24.0d)));
        } else {
            textView4 = textView3;
            textView7.setText("----");
            textView8.setText("----");
        }
        double t2 = this.f4536o.t(4, -0.0d, u2);
        if (t2 < u3) {
            textView10.setText(this.f4532d.k(t2 - (this.f4534i / 24.0d)));
            textView11.setText(this.f4532d.k(this.f4536o.t(4, 0.0d, t2 + 5.0d) - (this.f4534i / 24.0d)));
            double v2 = this.f4536o.v(4, 0.05d, u2);
            textView12.setText(this.f4532d.k(v2 - (this.f4534i / 24.0d)));
            double v3 = this.f4536o.v(4, -0.05d, v2);
            textView4.setText(this.f4532d.k(v3 - (this.f4534i / 24.0d)));
            double v4 = this.f4536o.v(4, -0.05d, v3);
            textView2.setText(this.f4532d.k(v4 - (this.f4534i / 24.0d)));
            TextView textView16 = textView;
            textView16.setText(this.f4532d.k(this.f4536o.v(4, 0.05d, v4) - (this.f4534i / 24.0d)));
            return;
        }
        textView10.setText("----");
        textView11.setText("----");
        textView12.setText("----");
        textView4.setText("----");
        textView2.setText("----");
        textView.setText("----");
    }

    public final void i(boolean z2) {
        TextView textView;
        TextView textView2;
        TextView textView3;
        TextView textView4;
        TextView textView5 = (TextView) findViewById(R.id.tr_me);
        TextView textView6 = (TextView) findViewById(R.id.tr_me_period_start);
        TextView textView7 = (TextView) findViewById(R.id.tr_me_period_retro);
        TextView textView8 = (TextView) findViewById(R.id.tr_me_period_reentry);
        TextView textView9 = (TextView) findViewById(R.id.tr_me_period_end);
        TextView textView10 = (TextView) findViewById(R.id.tr_me_retro_start);
        TextView textView11 = (TextView) findViewById(R.id.tr_me_retro_end);
        TextView textView12 = (TextView) findViewById(R.id.tr_me_sthambana_start);
        TextView textView13 = (TextView) findViewById(R.id.tr_me_sthambana_end);
        TextView textView14 = (TextView) findViewById(R.id.tr_me_sthambana_start2);
        TextView textView15 = (TextView) findViewById(R.id.tr_me_sthambana_end2);
        int[] iArr = new int[6];
        if (textView6.getText().toString().isEmpty()) {
            l lVar = new l();
            iArr[0] = lVar.f1314e;
            iArr[1] = lVar.f1313d;
            iArr[2] = lVar.f1312c;
            double d2 = lVar.f1315f;
            int i2 = (int) d2;
            iArr[3] = i2;
            textView2 = textView14;
            textView = textView15;
            double d3 = (d2 - ((double) i2)) * 60.0d;
            int i3 = (int) d3;
            iArr[4] = i3;
            iArr[5] = (int) ((d3 - ((double) i3)) * 60.0d);
        } else {
            textView2 = textView14;
            textView = textView15;
            iArr = f(textView6.getText().toString());
        }
        double d4 = (((double) iArr[4]) / 60.0d) + ((double) iArr[3]);
        double d5 = (this.f4534i / 24.0d) + new l(iArr[2], iArr[1], iArr[0], (((double) iArr[5]) / 3600.0d) + d4).f1310a;
        if (z2) {
            double[] dArr = this.f4535j;
            Objects.requireNonNull(this.f4533f);
            m mVar = this.f4532d;
            double[] dArr2 = this.f4535j;
            Objects.requireNonNull(this.f4533f);
            double d6 = dArr2[3];
            textView3 = textView13;
            mVar.getClass();
            dArr[3] = m.I0(d6 + 30.0d, 360);
        } else {
            textView3 = textView13;
            double[] dArr3 = this.f4535j;
            Objects.requireNonNull(this.f4533f);
            m mVar2 = this.f4532d;
            double[] dArr4 = this.f4535j;
            Objects.requireNonNull(this.f4533f);
            mVar2.getClass();
            dArr3[3] = m.I0(dArr4[3] - 60.0d, 360);
            j jVar = this.f4536o;
            double[] dArr5 = this.f4535j;
            Objects.requireNonNull(this.f4533f);
            d5 = jVar.u(dArr5[3], d5, 2, true);
            double[] dArr6 = this.f4535j;
            Objects.requireNonNull(this.f4533f);
            m mVar3 = this.f4532d;
            double[] dArr7 = this.f4535j;
            Objects.requireNonNull(this.f4533f);
            mVar3.getClass();
            dArr6[3] = m.I0(dArr7[3] + 30.0d, 360);
        }
        double d7 = d5;
        String[] stringArray = getResources().getStringArray(R.array.sign);
        double[] dArr8 = this.f4535j;
        Objects.requireNonNull(this.f4533f);
        textView5.setText(stringArray[(int) (dArr8[3] / 30.0d)]);
        j jVar2 = this.f4536o;
        double[] dArr9 = this.f4535j;
        Objects.requireNonNull(this.f4533f);
        double u2 = jVar2.u(dArr9[3], d7, 2, false);
        textView6.setText(this.f4532d.k(u2 - (this.f4534i / 24.0d)));
        m mVar4 = this.f4532d;
        double[] dArr10 = this.f4535j;
        Objects.requireNonNull(this.f4533f);
        mVar4.getClass();
        double d8 = u2;
        double u3 = this.f4536o.u(m.I0(dArr10[3] + 30.0d, 360), d8, 2, false);
        textView9.setText(this.f4532d.k(u3 - (this.f4534i / 24.0d)));
        m mVar5 = this.f4532d;
        double[] dArr11 = this.f4535j;
        Objects.requireNonNull(this.f4533f);
        mVar5.getClass();
        double u4 = this.f4536o.u(m.I0((dArr11[3] - 30.0d) + 29.999999d, 360), d8, 2, false);
        if (u4 < u3) {
            textView7.setText(this.f4532d.k(u4 - (this.f4534i / 24.0d)));
            j jVar3 = this.f4536o;
            double[] dArr12 = this.f4535j;
            Objects.requireNonNull(this.f4533f);
            textView4 = textView3;
            textView8.setText(this.f4532d.k(jVar3.u(dArr12[3], u4, 2, false) - (this.f4534i / 24.0d)));
        } else {
            textView4 = textView3;
            textView7.setText("----");
            textView8.setText("----");
        }
        double t2 = this.f4536o.t(2, -0.0d, u2);
        if (t2 < u3) {
            textView10.setText(this.f4532d.k(t2 - (this.f4534i / 24.0d)));
            textView11.setText(this.f4532d.k(this.f4536o.t(2, 0.0d, t2 + 5.0d) - (this.f4534i / 24.0d)));
            double v2 = this.f4536o.v(2, 0.408333d, u2);
            textView12.setText(this.f4532d.k(v2 - (this.f4534i / 24.0d)));
            double v3 = this.f4536o.v(2, -0.408333d, v2);
            textView4.setText(this.f4532d.k(v3 - (this.f4534i / 24.0d)));
            double v4 = this.f4536o.v(2, -0.408333d, v3);
            textView2.setText(this.f4532d.k(v4 - (this.f4534i / 24.0d)));
            TextView textView16 = textView;
            textView16.setText(this.f4532d.k(this.f4536o.v(2, 0.408333d, v4) - (this.f4534i / 24.0d)));
            return;
        }
        textView10.setText("----");
        textView11.setText("----");
        textView12.setText("----");
        textView4.setText("----");
        textView2.setText("----");
        textView.setText("----");
    }

    public final void j(boolean z2) {
        TextView textView = (TextView) findViewById(R.id.tr_mo);
        TextView textView2 = (TextView) findViewById(R.id.tr_mo_period_start);
        TextView textView3 = (TextView) findViewById(R.id.tr_mo_period_end);
        int[] iArr = new int[6];
        if (textView2.getText().toString().isEmpty()) {
            l lVar = new l();
            iArr[0] = lVar.f1314e;
            iArr[1] = lVar.f1313d;
            iArr[2] = lVar.f1312c;
            double d2 = lVar.f1315f;
            int i2 = (int) d2;
            iArr[3] = i2;
            double d3 = (d2 - ((double) i2)) * 60.0d;
            int i3 = (int) d3;
            iArr[4] = i3;
            iArr[5] = (int) ((d3 - ((double) i3)) * 60.0d);
        } else {
            iArr = f(textView2.getText().toString());
        }
        double d4 = (double) iArr[3];
        double d5 = ((double) iArr[5]) / 3600.0d;
        double d6 = (this.f4534i / 24.0d) + new l(iArr[2], iArr[1], iArr[0], d5 + (((double) iArr[4]) / 60.0d) + d4).f1310a;
        double[] dArr = this.f4535j;
        Objects.requireNonNull(this.f4533f);
        m mVar = this.f4532d;
        double[] dArr2 = this.f4535j;
        Objects.requireNonNull(this.f4533f);
        if (z2) {
            mVar.getClass();
            dArr[1] = m.I0(dArr2[1] + 30.0d, 360);
        } else {
            mVar.getClass();
            dArr[1] = m.I0(dArr2[1] - 30.0d, 360);
        }
        String[] stringArray = getResources().getStringArray(R.array.sign);
        double[] dArr3 = this.f4535j;
        Objects.requireNonNull(this.f4533f);
        textView.setText(stringArray[(int) (dArr3[1] / 30.0d)]);
        double[] dArr4 = this.f4535j;
        Objects.requireNonNull(this.f4533f);
        double u2 = this.f4536o.u(dArr4[1], d6, 1, !z2);
        textView2.setText(this.f4532d.k(u2 - (this.f4534i / 24.0d)));
        m mVar2 = this.f4532d;
        double[] dArr5 = this.f4535j;
        Objects.requireNonNull(this.f4533f);
        mVar2.getClass();
        textView3.setText(this.f4532d.k(this.f4536o.u(m.I0(dArr5[1] + 30.0d, 360), u2, 1, false) - (this.f4534i / 24.0d)));
    }

    public final void k(boolean z2) {
        int i2;
        TextView textView = (TextView) findViewById(R.id.tr_ra);
        TextView textView2 = (TextView) findViewById(R.id.tr_ra_period_start);
        TextView textView3 = (TextView) findViewById(R.id.tr_ra_period_end);
        int[] iArr = new int[6];
        if (textView2.getText().toString().isEmpty()) {
            l lVar = new l();
            iArr[0] = lVar.f1314e;
            iArr[1] = lVar.f1313d;
            iArr[2] = lVar.f1312c;
            double d2 = lVar.f1315f;
            int i3 = (int) d2;
            iArr[3] = i3;
            double d3 = (d2 - ((double) i3)) * 60.0d;
            int i4 = (int) d3;
            iArr[4] = i4;
            iArr[5] = (int) ((d3 - ((double) i4)) * 60.0d);
        } else {
            iArr = f(textView2.getText().toString());
        }
        if (z2) {
            double[] dArr = this.f4535j;
            Objects.requireNonNull(this.f4533f);
            m mVar = this.f4532d;
            double[] dArr2 = this.f4535j;
            Objects.requireNonNull(this.f4533f);
            mVar.getClass();
            dArr[7] = m.I0(dArr2[7] - 30.0d, 360);
        } else {
            double[] dArr3 = this.f4535j;
            Objects.requireNonNull(this.f4533f);
            m mVar2 = this.f4532d;
            double[] dArr4 = this.f4535j;
            Objects.requireNonNull(this.f4533f);
            mVar2.getClass();
            dArr3[7] = m.I0(dArr4[7] + 30.0d, 360);
        }
        if (this.f4532d.Q("NODES")) {
            i2 = 11;
        } else {
            i2 = 10;
        }
        String[] stringArray = getResources().getStringArray(R.array.sign);
        m mVar3 = this.f4532d;
        double[] dArr5 = this.f4535j;
        Objects.requireNonNull(this.f4533f);
        mVar3.getClass();
        textView.setText(stringArray[m.J0((int) (dArr5[7] / 30.0d), 12)]);
        double d4 = (((double) iArr[4]) / 60.0d) + ((double) iArr[3]);
        double d5 = new l(iArr[2], iArr[1], iArr[0], (((double) iArr[5]) / 3600.0d) + d4).f1310a;
        j jVar = this.f4536o;
        double[] dArr6 = this.f4535j;
        Objects.requireNonNull(this.f4533f);
        j jVar2 = jVar;
        int i5 = i2;
        double u2 = jVar2.u(dArr6[7], (this.f4534i / 24.0d) + d5, i5, !z2);
        textView2.setText(this.f4532d.k(u2 - (this.f4534i / 24.0d)));
        m mVar4 = this.f4532d;
        double[] dArr7 = this.f4535j;
        Objects.requireNonNull(this.f4533f);
        mVar4.getClass();
        textView3.setText(this.f4532d.k(this.f4536o.u(m.I0(dArr7[7] - 30.0d, 360), u2, i5, false) - (this.f4534i / 24.0d)));
    }

    public final void l(boolean z2) {
        TextView textView;
        TextView textView2;
        TextView textView3;
        TextView textView4;
        TextView textView5;
        TextView textView6;
        char c3;
        TextView textView7 = (TextView) findViewById(R.id.tr_sa);
        TextView textView8 = (TextView) findViewById(R.id.tr_sa_period_retro);
        TextView textView9 = (TextView) findViewById(R.id.tr_sa_period_reentry);
        TextView textView10 = (TextView) findViewById(R.id.tr_sa_period_start);
        TextView textView11 = (TextView) findViewById(R.id.tr_sa_period_end);
        TextView textView12 = (TextView) findViewById(R.id.tr_sa_retro_start);
        TextView textView13 = (TextView) findViewById(R.id.tr_sa_retro_end);
        TextView textView14 = (TextView) findViewById(R.id.tr_sa_retro_start2);
        TextView textView15 = (TextView) findViewById(R.id.tr_sa_retro_end2);
        TextView textView16 = (TextView) findViewById(R.id.tr_sa_sthambana_start);
        TextView textView17 = (TextView) findViewById(R.id.tr_sa_sthambana_end);
        TextView textView18 = (TextView) findViewById(R.id.tr_sa_sthambana_start2);
        TextView textView19 = (TextView) findViewById(R.id.tr_sa_sthambana_end2);
        TextView textView20 = (TextView) findViewById(R.id.tr_sa_retro_end3);
        TextView textView21 = (TextView) findViewById(R.id.tr_sa_retro_start3);
        TextView textView22 = (TextView) findViewById(R.id.tr_sa_sthambana_end3);
        TextView textView23 = (TextView) findViewById(R.id.tr_sa_sthambana_start4);
        TextView textView24 = (TextView) findViewById(R.id.tr_sa_sthambana_end4);
        TextView textView25 = (TextView) findViewById(R.id.tr_sa_sthambana_start5);
        TextView textView26 = (TextView) findViewById(R.id.tr_sa_sthambana_end5);
        TextView textView27 = (TextView) findViewById(R.id.tr_sa_sthambana_start6);
        TextView textView28 = (TextView) findViewById(R.id.tr_sa_sthambana_end6);
        TextView textView29 = (TextView) findViewById(R.id.tr_sa_sthambana_start3);
        int[] iArr = new int[6];
        if (textView10.getText().toString().isEmpty()) {
            l lVar = new l();
            textView4 = textView15;
            iArr[0] = lVar.f1314e;
            iArr[1] = lVar.f1313d;
            iArr[2] = lVar.f1312c;
            double d2 = lVar.f1315f;
            textView3 = textView14;
            int i2 = (int) d2;
            iArr[3] = i2;
            textView2 = textView18;
            textView = textView19;
            double d3 = (d2 - ((double) i2)) * 60.0d;
            int i3 = (int) d3;
            iArr[4] = i3;
            iArr[5] = (int) ((d3 - ((double) i3)) * 60.0d);
        } else {
            textView3 = textView14;
            textView4 = textView15;
            textView2 = textView18;
            textView = textView19;
            iArr = f(textView10.getText().toString());
        }
        double d4 = (this.f4534i / 24.0d) + new l(iArr[2], iArr[1], iArr[0], (((double) iArr[5]) / 3600.0d) + (((double) iArr[4]) / 60.0d) + ((double) iArr[3])).f1310a;
        if (z2) {
            double[] dArr = this.f4535j;
            Objects.requireNonNull(this.f4533f);
            m mVar = this.f4532d;
            double[] dArr2 = this.f4535j;
            Objects.requireNonNull(this.f4533f);
            double d5 = dArr2[6];
            textView5 = textView16;
            textView6 = textView17;
            mVar.getClass();
            dArr[6] = m.I0(d5 + 30.0d, 360);
            c3 = 6;
        } else {
            textView5 = textView16;
            textView6 = textView17;
            double[] dArr3 = this.f4535j;
            Objects.requireNonNull(this.f4533f);
            m mVar2 = this.f4532d;
            double[] dArr4 = this.f4535j;
            Objects.requireNonNull(this.f4533f);
            mVar2.getClass();
            dArr3[6] = m.I0(dArr4[6] - 60.0d, 360);
            j jVar = this.f4536o;
            double[] dArr5 = this.f4535j;
            Objects.requireNonNull(this.f4533f);
            d4 = jVar.u(dArr5[6], d4, 6, true);
            double[] dArr6 = this.f4535j;
            Objects.requireNonNull(this.f4533f);
            m mVar3 = this.f4532d;
            double[] dArr7 = this.f4535j;
            Objects.requireNonNull(this.f4533f);
            mVar3.getClass();
            c3 = 6;
            dArr6[6] = m.I0(dArr7[6] + 30.0d, 360);
        }
        double d6 = d4;
        String[] stringArray = getResources().getStringArray(R.array.sign);
        double[] dArr8 = this.f4535j;
        Objects.requireNonNull(this.f4533f);
        textView7.setText(stringArray[(int) (dArr8[c3] / 30.0d)]);
        j jVar2 = this.f4536o;
        double[] dArr9 = this.f4535j;
        Objects.requireNonNull(this.f4533f);
        double u2 = jVar2.u(dArr9[c3], d6, 6, false);
        textView10.setText(this.f4532d.k(u2 - (this.f4534i / 24.0d)));
        m mVar4 = this.f4532d;
        double[] dArr10 = this.f4535j;
        Objects.requireNonNull(this.f4533f);
        mVar4.getClass();
        double d7 = u2;
        double u3 = this.f4536o.u(m.I0(dArr10[6] + 30.0d, 360), d7, 6, false);
        textView11.setText(this.f4532d.k(u3 - (this.f4534i / 24.0d)));
        m mVar5 = this.f4532d;
        double[] dArr11 = this.f4535j;
        Objects.requireNonNull(this.f4533f);
        mVar5.getClass();
        double u4 = this.f4536o.u(m.I0((dArr11[6] - 30.0d) + 29.999999d, 360), d7, 6, false);
        if (u4 < u3) {
            textView8.setText(this.f4532d.k(u4 - (this.f4534i / 24.0d)));
            j jVar3 = this.f4536o;
            double[] dArr12 = this.f4535j;
            Objects.requireNonNull(this.f4533f);
            textView9.setText(this.f4532d.k(jVar3.u(dArr12[6], u4, 6, false) - (this.f4534i / 24.0d)));
        } else {
            textView8.setText("----");
            textView9.setText("----");
        }
        double t2 = this.f4536o.t(6, 0.0d, u2);
        if (t2 < u3) {
            textView12.setText(this.f4532d.k(t2 - (this.f4534i / 24.0d)));
            textView13.setText(this.f4532d.k(this.f4536o.t(6, 0.0d, t2 + 5.0d) - (this.f4534i / 24.0d)));
            double v2 = this.f4536o.v(6, 0.003333d, u2);
            textView5.setText(this.f4532d.k(v2 - (this.f4534i / 24.0d)));
            double v3 = this.f4536o.v(6, -0.003333d, v2);
            textView6.setText(this.f4532d.k(v3 - (this.f4534i / 24.0d)));
            double v4 = this.f4536o.v(6, -0.003333d, v3);
            textView2.setText(this.f4532d.k(v4 - (this.f4534i / 24.0d)));
            double v5 = this.f4536o.v(6, 0.003333d, v4);
            textView.setText(this.f4532d.k(v5 - (this.f4534i / 24.0d)));
            double d8 = v5 + 5.0d;
            double t3 = this.f4536o.t(6, -0.0d, v5);
            if (t3 < u3) {
                textView3.setText(this.f4532d.k(t3 - (this.f4534i / 24.0d)));
                textView4.setText(this.f4532d.k(this.f4536o.t(6, 0.0d, t3 + 5.0d) - (this.f4534i / 24.0d)));
                double v6 = this.f4536o.v(6, 0.003333d, d8);
                textView29.setText(this.f4532d.k(v6 - (this.f4534i / 24.0d)));
                double v7 = this.f4536o.v(6, -0.003333d, v6);
                textView22.setText(this.f4532d.k(v7 - (this.f4534i / 24.0d)));
                double v8 = this.f4536o.v(6, -0.003333d, v7);
                textView23.setText(this.f4532d.k(v8 - (this.f4534i / 24.0d)));
                t3 = this.f4536o.v(6, 0.003333d, v8);
                textView24.setText(this.f4532d.k(t3 - (this.f4534i / 24.0d)));
            } else {
                textView3.setText("----");
                textView4.setText("----");
                textView29.setText("----");
                textView22.setText("----");
                textView23.setText("----");
                textView24.setText("----");
            }
            double d9 = t3;
            double d10 = d9 + 5.0d;
            double t4 = this.f4536o.t(6, -0.0d, d9);
            if (t4 < u3) {
                textView21.setText(this.f4532d.k(t4 - (this.f4534i / 24.0d)));
                textView20.setText(this.f4532d.k(this.f4536o.t(6, 0.0d, t4 + 5.0d) - (this.f4534i / 24.0d)));
                double v9 = this.f4536o.v(6, 0.003333d, d10);
                textView25.setText(this.f4532d.k(v9 - (this.f4534i / 24.0d)));
                double v10 = this.f4536o.v(6, -0.003333d, v9);
                textView26.setText(this.f4532d.k(v10 - (this.f4534i / 24.0d)));
                double v11 = this.f4536o.v(6, -0.003333d, v10);
                textView27.setText(this.f4532d.k(v11 - (this.f4534i / 24.0d)));
                textView28.setText(this.f4532d.k(this.f4536o.v(6, 0.003333d, v11) - (this.f4534i / 24.0d)));
                return;
            }
            textView21.setText("----");
            textView20.setText("----");
            textView25.setText("----");
            textView26.setText("----");
            textView27.setText("----");
            textView28.setText("----");
            return;
        }
        textView12.setText("----");
        textView13.setText("----");
        textView5.setText("----");
        textView6.setText("----");
        textView2.setText("----");
        textView.setText("----");
    }

    public final void m(boolean z2) {
        char c3;
        TextView textView = (TextView) findViewById(R.id.tr_su);
        TextView textView2 = (TextView) findViewById(R.id.tr_su_period_start);
        TextView textView3 = (TextView) findViewById(R.id.tr_su_period_end);
        int[] iArr = new int[6];
        if (textView2.getText().toString().isEmpty()) {
            l lVar = new l();
            iArr[0] = lVar.f1314e;
            iArr[1] = lVar.f1313d;
            iArr[2] = lVar.f1312c;
            double d2 = lVar.f1315f;
            int i2 = (int) d2;
            iArr[3] = i2;
            double d3 = (d2 - ((double) i2)) * 60.0d;
            int i3 = (int) d3;
            iArr[4] = i3;
            iArr[5] = (int) ((d3 - ((double) i3)) * 60.0d);
        } else {
            iArr = f(textView2.getText().toString());
        }
        double d4 = (double) iArr[3];
        double d5 = ((double) iArr[5]) / 3600.0d;
        double d6 = (this.f4534i / 24.0d) + new l(iArr[2], iArr[1], iArr[0], d5 + (((double) iArr[4]) / 60.0d) + d4).f1310a;
        if (z2) {
            double[] dArr = this.f4535j;
            Objects.requireNonNull(this.f4533f);
            m mVar = this.f4532d;
            double[] dArr2 = this.f4535j;
            Objects.requireNonNull(this.f4533f);
            c3 = 0;
            mVar.getClass();
            dArr[0] = m.I0(dArr2[0] + 30.0d, 360);
        } else {
            c3 = 0;
            double[] dArr3 = this.f4535j;
            Objects.requireNonNull(this.f4533f);
            m mVar2 = this.f4532d;
            double[] dArr4 = this.f4535j;
            Objects.requireNonNull(this.f4533f);
            mVar2.getClass();
            dArr3[0] = m.I0(dArr4[0] - 30.0d, 360);
        }
        String[] stringArray = getResources().getStringArray(R.array.sign);
        double[] dArr5 = this.f4535j;
        Objects.requireNonNull(this.f4533f);
        textView.setText(stringArray[(int) (dArr5[c3] / 30.0d)]);
        j jVar = this.f4536o;
        double[] dArr6 = this.f4535j;
        Objects.requireNonNull(this.f4533f);
        j jVar2 = jVar;
        double u2 = jVar2.u(dArr6[c3], d6, 0, !z2);
        textView2.setText(this.f4532d.k(u2 - (this.f4534i / 24.0d)));
        m mVar3 = this.f4532d;
        double[] dArr7 = this.f4535j;
        Objects.requireNonNull(this.f4533f);
        mVar3.getClass();
        textView3.setText(this.f4532d.k(this.f4536o.u(m.I0(dArr7[0] + 30.0d, 360), u2, 0, false) - (this.f4534i / 24.0d)));
    }

    public final void n(boolean z2) {
        TextView textView;
        TextView textView2;
        TextView textView3;
        TextView textView4;
        TextView textView5 = (TextView) findViewById(R.id.tr_ve);
        TextView textView6 = (TextView) findViewById(R.id.tr_ve_period_start);
        TextView textView7 = (TextView) findViewById(R.id.tr_ve_period_retro);
        TextView textView8 = (TextView) findViewById(R.id.tr_ve_period_reentry);
        TextView textView9 = (TextView) findViewById(R.id.tr_ve_period_end);
        TextView textView10 = (TextView) findViewById(R.id.tr_ve_retro_start);
        TextView textView11 = (TextView) findViewById(R.id.tr_ve_retro_end);
        TextView textView12 = (TextView) findViewById(R.id.tr_ve_sthambana_start);
        TextView textView13 = (TextView) findViewById(R.id.tr_ve_sthambana_end);
        TextView textView14 = (TextView) findViewById(R.id.tr_ve_sthambana_start2);
        TextView textView15 = (TextView) findViewById(R.id.tr_ve_sthambana_end2);
        int[] iArr = new int[6];
        if (textView6.getText().toString().isEmpty()) {
            l lVar = new l();
            iArr[0] = lVar.f1314e;
            iArr[1] = lVar.f1313d;
            iArr[2] = lVar.f1312c;
            double d2 = lVar.f1315f;
            textView2 = textView15;
            int i2 = (int) d2;
            iArr[3] = i2;
            textView = textView14;
            double d3 = (d2 - ((double) i2)) * 60.0d;
            int i3 = (int) d3;
            iArr[4] = i3;
            iArr[5] = (int) ((d3 - ((double) i3)) * 60.0d);
        } else {
            textView = textView14;
            textView2 = textView15;
            iArr = f(textView6.getText().toString());
        }
        double d4 = (((double) iArr[4]) / 60.0d) + ((double) iArr[3]);
        double d5 = (this.f4534i / 24.0d) + new l(iArr[2], iArr[1], iArr[0], (((double) iArr[5]) / 3600.0d) + d4).f1310a;
        if (z2) {
            double[] dArr = this.f4535j;
            Objects.requireNonNull(this.f4533f);
            m mVar = this.f4532d;
            double[] dArr2 = this.f4535j;
            Objects.requireNonNull(this.f4533f);
            double d6 = dArr2[5];
            textView3 = textView13;
            mVar.getClass();
            dArr[5] = m.I0(d6 + 30.0d, 360);
        } else {
            textView3 = textView13;
            double[] dArr3 = this.f4535j;
            Objects.requireNonNull(this.f4533f);
            m mVar2 = this.f4532d;
            double[] dArr4 = this.f4535j;
            Objects.requireNonNull(this.f4533f);
            mVar2.getClass();
            dArr3[5] = m.I0(dArr4[5] - 60.0d, 360);
            j jVar = this.f4536o;
            double[] dArr5 = this.f4535j;
            Objects.requireNonNull(this.f4533f);
            d5 = jVar.u(dArr5[5], d5, 3, true);
            double[] dArr6 = this.f4535j;
            Objects.requireNonNull(this.f4533f);
            m mVar3 = this.f4532d;
            double[] dArr7 = this.f4535j;
            Objects.requireNonNull(this.f4533f);
            mVar3.getClass();
            dArr6[5] = m.I0(dArr7[5] + 30.0d, 360);
        }
        double d7 = d5;
        String[] stringArray = getResources().getStringArray(R.array.sign);
        double[] dArr8 = this.f4535j;
        Objects.requireNonNull(this.f4533f);
        textView5.setText(stringArray[(int) (dArr8[5] / 30.0d)]);
        j jVar2 = this.f4536o;
        double[] dArr9 = this.f4535j;
        Objects.requireNonNull(this.f4533f);
        double u2 = jVar2.u(dArr9[5], d7, 3, false);
        textView6.setText(this.f4532d.k(u2 - (this.f4534i / 24.0d)));
        m mVar4 = this.f4532d;
        double[] dArr10 = this.f4535j;
        Objects.requireNonNull(this.f4533f);
        mVar4.getClass();
        double d8 = u2;
        double u3 = this.f4536o.u(m.I0(dArr10[5] + 30.0d, 360), d8, 3, false);
        textView9.setText(this.f4532d.k(u3 - (this.f4534i / 24.0d)));
        m mVar5 = this.f4532d;
        double[] dArr11 = this.f4535j;
        Objects.requireNonNull(this.f4533f);
        mVar5.getClass();
        double u4 = this.f4536o.u(m.I0((dArr11[5] - 30.0d) + 29.999999d, 360), d8, 3, false);
        if (u4 < u3) {
            textView7.setText(this.f4532d.k(u4 - (this.f4534i / 24.0d)));
            j jVar3 = this.f4536o;
            double[] dArr12 = this.f4535j;
            Objects.requireNonNull(this.f4533f);
            textView4 = textView3;
            textView8.setText(this.f4532d.k(jVar3.u(dArr12[5], u4, 3, false) - (this.f4534i / 24.0d)));
        } else {
            textView4 = textView3;
            textView7.setText("----");
            textView8.setText("----");
        }
        double t2 = this.f4536o.t(3, -0.0d, u2);
        if (t2 < u3) {
            textView10.setText(this.f4532d.k(t2 - (this.f4534i / 24.0d)));
            textView11.setText(this.f4532d.k(this.f4536o.t(3, 0.0d, t2 + 5.0d) - (this.f4534i / 24.0d)));
            double v2 = this.f4536o.v(3, 0.16d, u2);
            textView12.setText(this.f4532d.k(v2 - (this.f4534i / 24.0d)));
            double v3 = this.f4536o.v(3, -0.16d, v2);
            textView4.setText(this.f4532d.k(v3 - (this.f4534i / 24.0d)));
            double v4 = this.f4536o.v(3, -0.16d, v3);
            textView.setText(this.f4532d.k(v4 - (this.f4534i / 24.0d)));
            TextView textView16 = textView2;
            textView16.setText(this.f4532d.k(this.f4536o.v(3, 0.16d, v4) - (this.f4534i / 24.0d)));
            return;
        }
        textView10.setText("----");
        textView11.setText("----");
        textView12.setText("----");
        textView4.setText("----");
        textView.setText("----");
        textView2.setText("----");
    }

    public final void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (i3 == -1 && i2 == 0) {
            this.f4534i = intent.getDoubleExtra("gmt", 0.0d) * -1.0d;
            this.g.setText(intent.getStringExtra("place"));
        }
    }

    public final void onBackPressed() {
        super.onBackPressed();
        finish();
    }

    public void onClick(View view) {
        int id = view.getId();
        if (id != R.id.tr_loc) {
            switch (id) {
                case R.id.nt_ju /*2131297286*/:
                    g(true);
                    return;
                case R.id.nt_ma /*2131297287*/:
                    h(true);
                    return;
                case R.id.nt_me /*2131297288*/:
                    i(true);
                    return;
                case R.id.nt_mo /*2131297289*/:
                    j(true);
                    return;
                case R.id.nt_ra /*2131297290*/:
                    k(true);
                    return;
                case R.id.nt_sa /*2131297291*/:
                    l(true);
                    return;
                case R.id.nt_su /*2131297292*/:
                    m(true);
                    return;
                case R.id.nt_ve /*2131297293*/:
                    n(true);
                    return;
                default:
                    switch (id) {
                        case R.id.pt_ju /*2131297406*/:
                            g(false);
                            return;
                        case R.id.pt_ma /*2131297407*/:
                            h(false);
                            return;
                        case R.id.pt_me /*2131297408*/:
                            i(false);
                            return;
                        case R.id.pt_mo /*2131297409*/:
                            j(false);
                            return;
                        case R.id.pt_ra /*2131297410*/:
                            k(false);
                            return;
                        case R.id.pt_sa /*2131297411*/:
                            l(false);
                            return;
                        case R.id.pt_su /*2131297412*/:
                            m(false);
                            return;
                        case R.id.pt_ve /*2131297413*/:
                            n(false);
                            return;
                        default:
                            return;
                    }
            }
        } else {
            startActivityForResult(new Intent(this, searchPlace.class), 0);
        }
    }

    public final void onCreate(Bundle bundle) {
        O0 o02;
        int i2;
        super.onCreate(bundle);
        setContentView((int) R.layout.transitdata);
        C0000a aVar = new C0000a(15);
        WeakHashMap weakHashMap = C0144b0.f2916a;
        O.u((LinearLayout) findViewById(R.id.parent), aVar);
        Window window = getWindow();
        j jVar = new j(getWindow().getDecorView());
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 30) {
            O0 o03 = new O0(window.getInsetsController(), jVar);
            o03.f2908r = window;
            o02 = o03;
        } else if (i3 >= 26) {
            o02 = new M0(window, jVar);
        } else {
            o02 = new M0(window, jVar);
        }
        o02.D(7);
        o02.A(true);
        this.f4532d = new m((Context) this);
        this.f4533f = new C0003b(this);
        if (this.f4532d.Q("screenON")) {
            getWindow().addFlags(UserVerificationMethods.USER_VERIFY_PATTERN);
        } else {
            getWindow().clearFlags(UserVerificationMethods.USER_VERIFY_PATTERN);
        }
        j jVar2 = new j(8, false);
        jVar2.f101d = new m((Context) this);
        new C0003b(this);
        this.f4536o = jVar2;
        findViewById(R.id.pt_su).setOnClickListener(this);
        findViewById(R.id.pt_mo).setOnClickListener(this);
        findViewById(R.id.pt_ma).setOnClickListener(this);
        findViewById(R.id.pt_me).setOnClickListener(this);
        findViewById(R.id.pt_ju).setOnClickListener(this);
        findViewById(R.id.pt_ve).setOnClickListener(this);
        findViewById(R.id.pt_sa).setOnClickListener(this);
        findViewById(R.id.pt_ra).setOnClickListener(this);
        findViewById(R.id.nt_su).setOnClickListener(this);
        findViewById(R.id.nt_mo).setOnClickListener(this);
        findViewById(R.id.nt_ma).setOnClickListener(this);
        findViewById(R.id.nt_me).setOnClickListener(this);
        findViewById(R.id.nt_ju).setOnClickListener(this);
        findViewById(R.id.nt_ve).setOnClickListener(this);
        findViewById(R.id.nt_sa).setOnClickListener(this);
        findViewById(R.id.nt_ra).setOnClickListener(this);
        Button button = (Button) findViewById(R.id.tr_loc);
        this.g = button;
        button.setOnClickListener(this);
        this.f4535j = new double[8];
        Cursor e2 = C0015f.e("globalplaces", new String[]{"place", "longitude", "latitude", "gmt"}, "place", new m((Context) this).m0("DefaultPlace"));
        this.g.setText(e2.getString(0));
        e2.getDouble(1);
        e2.getDouble(1);
        this.f4534i = e2.getDouble(3) * -1.0d;
        e2.close();
        l lVar = new l();
        double[] dArr = new double[6];
        StringBuffer stringBuffer = new StringBuffer();
        int d02 = this.f4532d.d0("EPHEMERIS");
        int i4 = d02 | 16;
        if (this.f4532d.Q("SIDEREAL")) {
            i4 = 65552 | d02;
        }
        int[] iArr = {0, 1, 4, 2, 5, 3, 6, 11};
        r q02 = this.f4532d.q0(lVar);
        int i5 = 0;
        while (i5 < 8) {
            if (iArr[i5] != 11 || this.f4532d.Q("NODES")) {
                i2 = i5;
                double d2 = lVar.f1310a;
                int i6 = iArr[i2];
                l.m(i4);
                q02.p(l.b(d2) + d2, i6, i4, dArr, stringBuffer);
            } else {
                double d3 = lVar.f1310a;
                l.m(i4);
                i2 = i5;
                q02.p(l.b(d3) + d3, 10, i4, dArr, stringBuffer);
            }
            int i7 = iArr[i2];
            if (i7 == 11 || i7 == 10) {
                double[] dArr2 = this.f4535j;
                this.f4532d.getClass();
                dArr2[i2] = m.I0(((double) (((int) (dArr[0] / 30.0d)) * 30)) + 29.999999d, 360);
            } else {
                double[] dArr3 = this.f4535j;
                this.f4532d.getClass();
                dArr3[i2] = (double) m.J0(((int) (dArr[0] / 30.0d)) * 30, 360);
            }
            i5 = i2 + 1;
        }
        m(true);
        j(true);
        h(true);
        i(true);
        g(true);
        n(true);
        l(true);
        k(true);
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
            onBackPressed();
            return true;
        } else if (menuItem.getItemId() != R.id.screenShot) {
            return true;
        } else {
            LinearLayout linearLayout = (LinearLayout) findViewById(R.id.parent);
            linearLayout.measure(0, 0);
            this.f4532d.Q0(linearLayout, getWindow().getDecorView().getBackground(), this);
            return true;
        }
    }
}
