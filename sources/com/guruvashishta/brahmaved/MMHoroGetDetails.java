package com.guruvashishta.brahmaved;

import A.a;
import C0.m;
import H0.C;
import H0.C0000a;
import H0.P;
import android.content.ContentValues;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Spinner;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.C0144b0;
import androidx.core.view.O;
import androidx.core.view.P0;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import f.C0321j;
import f.C0325n;
import java.util.Locale;
import java.util.WeakHashMap;

public class MMHoroGetDetails extends C0325n implements View.OnClickListener {

    /* renamed from: p0  reason: collision with root package name */
    public static final /* synthetic */ int f4403p0 = 0;

    /* renamed from: A  reason: collision with root package name */
    public EditText f4404A;

    /* renamed from: B  reason: collision with root package name */
    public EditText f4405B;

    /* renamed from: C  reason: collision with root package name */
    public EditText f4406C;

    /* renamed from: D  reason: collision with root package name */
    public EditText f4407D;

    /* renamed from: E  reason: collision with root package name */
    public EditText f4408E;
    public EditText F;

    /* renamed from: G  reason: collision with root package name */
    public EditText f4409G;

    /* renamed from: H  reason: collision with root package name */
    public EditText f4410H;

    /* renamed from: I  reason: collision with root package name */
    public EditText f4411I;

    /* renamed from: J  reason: collision with root package name */
    public EditText f4412J;

    /* renamed from: K  reason: collision with root package name */
    public EditText f4413K;

    /* renamed from: L  reason: collision with root package name */
    public EditText f4414L;

    /* renamed from: M  reason: collision with root package name */
    public EditText f4415M;

    /* renamed from: N  reason: collision with root package name */
    public RadioButton f4416N;

    /* renamed from: O  reason: collision with root package name */
    public RadioButton f4417O;

    /* renamed from: P  reason: collision with root package name */
    public RadioButton f4418P;

    /* renamed from: Q  reason: collision with root package name */
    public RadioButton f4419Q;

    /* renamed from: R  reason: collision with root package name */
    public CheckBox f4420R;
    public CheckBox S;

    /* renamed from: T  reason: collision with root package name */
    public Spinner f4421T;

    /* renamed from: U  reason: collision with root package name */
    public Spinner f4422U;

    /* renamed from: V  reason: collision with root package name */
    public Spinner f4423V;

    /* renamed from: W  reason: collision with root package name */
    public Spinner f4424W;

    /* renamed from: X  reason: collision with root package name */
    public Spinner f4425X;

    /* renamed from: Y  reason: collision with root package name */
    public Spinner f4426Y;

    /* renamed from: Z  reason: collision with root package name */
    public double f4427Z;

    /* renamed from: a0  reason: collision with root package name */
    public double f4428a0;

    /* renamed from: b0  reason: collision with root package name */
    public double f4429b0;

    /* renamed from: c0  reason: collision with root package name */
    public double f4430c0;

    /* renamed from: d  reason: collision with root package name */
    public EditText f4431d;

    /* renamed from: d0  reason: collision with root package name */
    public double f4432d0;

    /* renamed from: e0  reason: collision with root package name */
    public double f4433e0;

    /* renamed from: f  reason: collision with root package name */
    public EditText f4434f;

    /* renamed from: f0  reason: collision with root package name */
    public double f4435f0;
    public EditText g;

    /* renamed from: g0  reason: collision with root package name */
    public double f4436g0;

    /* renamed from: h0  reason: collision with root package name */
    public String f4437h0;

    /* renamed from: i  reason: collision with root package name */
    public EditText f4438i;

    /* renamed from: i0  reason: collision with root package name */
    public String f4439i0;

    /* renamed from: j  reason: collision with root package name */
    public EditText f4440j;

    /* renamed from: j0  reason: collision with root package name */
    public String f4441j0;

    /* renamed from: k0  reason: collision with root package name */
    public String f4442k0;

    /* renamed from: l0  reason: collision with root package name */
    public Button f4443l0;

    /* renamed from: m0  reason: collision with root package name */
    public Button f4444m0;

    /* renamed from: n0  reason: collision with root package name */
    public m f4445n0;

    /* renamed from: o  reason: collision with root package name */
    public EditText f4446o;

    /* renamed from: o0  reason: collision with root package name */
    public String f4447o0;

    /* renamed from: p  reason: collision with root package name */
    public EditText f4448p;

    /* renamed from: q  reason: collision with root package name */
    public EditText f4449q;

    /* renamed from: r  reason: collision with root package name */
    public EditText f4450r;

    /* renamed from: s  reason: collision with root package name */
    public EditText f4451s;

    /* renamed from: t  reason: collision with root package name */
    public EditText f4452t;

    /* renamed from: u  reason: collision with root package name */
    public EditText f4453u;

    /* renamed from: v  reason: collision with root package name */
    public EditText f4454v;

    /* renamed from: w  reason: collision with root package name */
    public EditText f4455w;

    /* renamed from: x  reason: collision with root package name */
    public EditText f4456x;

    /* renamed from: y  reason: collision with root package name */
    public EditText f4457y;

    /* renamed from: z  reason: collision with root package name */
    public EditText f4458z;

    public static double g(String str) {
        if (str == null || str.trim().isEmpty()) {
            return 0.0d;
        }
        return Double.valueOf(str).doubleValue();
    }

    public final void f(String str) {
        C0321j jVar = new C0321j(this);
        jVar.setMessage((CharSequence) str);
        jVar.setPositiveButton((CharSequence) "OK", (DialogInterface.OnClickListener) new C(1));
        jVar.show();
    }

    public final void h(int i2, String str, double d2, double d3, double d4, double d5) {
        EditText editText;
        String format;
        EditText editText2;
        String format2;
        EditText editText3;
        double d6;
        String str2;
        EditText editText4;
        String format3;
        int i3 = i2;
        String str3 = str;
        double d7 = d2;
        double d8 = d3;
        double d9 = d4;
        double d10 = d5;
        String str4 = "%.4f";
        if (i3 == 0) {
            this.f4443l0.setText(str3);
            this.f4428a0 = d8;
            if (d8 >= 0.0d) {
                this.f4458z.setText(String.valueOf((int) d8));
                this.f4422U.setSelection(0);
                EditText editText5 = this.f4404A;
                Locale locale = Locale.US;
                double d11 = this.f4428a0;
                String str5 = str4;
                editText5.setText(String.format(locale, str5, new Object[]{a.m(d11 - ((double) ((int) d11)), 60.0d)}));
                str2 = str5;
            } else {
                this.f4458z.setText(String.valueOf((int) Math.abs(d3)));
                this.f4422U.setSelection(1);
                EditText editText6 = this.f4404A;
                Locale locale2 = Locale.US;
                double d12 = this.f4428a0;
                str2 = str4;
                editText6.setText(String.format(locale2, str2, new Object[]{a.m(d12 - ((double) ((int) d12)), 60.0d)}));
            }
            this.f4427Z = d7;
            if (d7 >= 0.0d) {
                this.f4456x.setText(String.valueOf((int) d7));
                this.f4421T.setSelection(0);
                editText4 = this.f4457y;
                Locale locale3 = Locale.US;
                double d13 = this.f4427Z;
                format3 = String.format(locale3, str2, new Object[]{a.m(d13 - ((double) ((int) d13)), 60.0d)});
            } else {
                this.f4456x.setText(String.valueOf((int) Math.abs(d2)));
                this.f4421T.setSelection(1);
                editText4 = this.f4457y;
                Locale locale4 = Locale.US;
                double d14 = this.f4427Z;
                format3 = String.format(locale4, str2, new Object[]{a.m(d14 - ((double) ((int) d14)), 60.0d)});
            }
            editText4.setText(format3);
            this.f4429b0 = d9;
            this.f4405B.setText(String.valueOf((int) d9));
            this.f4406C.setText(String.valueOf((int) ((Math.abs(this.f4429b0) - ((double) ((int) Math.abs(this.f4429b0)))) * 60.0d)));
            this.f4430c0 = d10;
            this.f4407D.setText(String.valueOf((int) d10));
            editText3 = this.f4408E;
            d6 = this.f4430c0;
        } else {
            String str6 = str4;
            if (i3 == 1) {
                this.f4444m0.setText(str3);
                this.f4433e0 = d8;
                if (d8 >= 0.0d) {
                    this.f4410H.setText(String.valueOf((int) d8));
                    this.f4425X.setSelection(0);
                    editText = this.f4411I;
                    Locale locale5 = Locale.US;
                    double d15 = this.f4433e0;
                    format = String.format(locale5, str6, new Object[]{a.m(d15 - ((double) ((int) d15)), 60.0d)});
                } else {
                    this.f4410H.setText(String.valueOf((int) Math.abs(d3)));
                    this.f4425X.setSelection(1);
                    editText = this.f4411I;
                    Locale locale6 = Locale.US;
                    double d16 = this.f4433e0;
                    format = String.format(locale6, str6, new Object[]{a.m(d16 - ((double) ((int) d16)), 60.0d)});
                }
                editText.setText(format);
                double d17 = d2;
                this.f4432d0 = d17;
                if (d17 >= 0.0d) {
                    this.F.setText(String.valueOf((int) d17));
                    this.f4424W.setSelection(0);
                    editText2 = this.f4409G;
                    Locale locale7 = Locale.US;
                    double d18 = this.f4432d0;
                    format2 = String.format(locale7, str6, new Object[]{a.m(d18 - ((double) ((int) d18)), 60.0d)});
                } else {
                    this.F.setText(String.valueOf((int) Math.abs(d2)));
                    this.f4424W.setSelection(1);
                    editText2 = this.f4409G;
                    Locale locale8 = Locale.US;
                    double d19 = this.f4432d0;
                    format2 = String.format(locale8, str6, new Object[]{a.m(d19 - ((double) ((int) d19)), 60.0d)});
                }
                editText2.setText(format2);
                this.f4435f0 = d9;
                this.f4412J.setText(String.valueOf((int) d9));
                this.f4413K.setText(String.valueOf((int) ((Math.abs(this.f4435f0) - ((double) ((int) Math.abs(this.f4435f0)))) * 60.0d)));
                double d20 = d5;
                this.f4436g0 = d20;
                this.f4414L.setText(String.valueOf((int) d20));
                editText3 = this.f4415M;
                d6 = this.f4436g0;
            } else {
                return;
            }
        }
        editText3.setText(String.valueOf((int) ((d6 - ((double) ((int) d6))) * 60.0d)));
    }

    public final void onActivityResult(int i2, int i3, Intent intent) {
        int i4;
        Spinner spinner;
        Object obj;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        int i5;
        String stringExtra;
        double doubleExtra;
        double doubleExtra2;
        double doubleExtra3;
        double doubleExtra4;
        int i6;
        int i7 = i2;
        int i8 = i3;
        Intent intent2 = intent;
        super.onActivityResult(i2, i3, intent);
        if (i8 == -1 && i7 == 0) {
            stringExtra = intent2.getStringExtra("place");
            doubleExtra = intent2.getDoubleExtra("longitude", 0.0d);
            doubleExtra2 = intent2.getDoubleExtra("latitude", 0.0d);
            doubleExtra3 = intent2.getDoubleExtra("gmt", 0.0d);
            doubleExtra4 = intent2.getDoubleExtra("dst", 0.0d);
            i6 = 0;
        } else if (i8 == -1 && i7 == 1) {
            stringExtra = intent2.getStringExtra("place");
            doubleExtra = intent2.getDoubleExtra("longitude", 0.0d);
            doubleExtra2 = intent2.getDoubleExtra("latitude", 0.0d);
            doubleExtra3 = intent2.getDoubleExtra("gmt", 0.0d);
            doubleExtra4 = intent2.getDoubleExtra("dst", 0.0d);
            i6 = 1;
        } else {
            Object obj2 = "female";
            String str6 = "filename";
            String str7 = "events";
            String str8 = "placeofbirth";
            String str9 = "name";
            String str10 = "dst";
            String str11 = "latitude";
            int i9 = -1;
            if (i8 != -1) {
                str3 = "%.4f";
                obj = obj2;
                str = str6;
                str2 = str7;
                str4 = str11;
                str5 = str10;
            } else if (i7 == 2) {
                int intExtra = intent2.getIntExtra("day", 0);
                int intExtra2 = intent2.getIntExtra("month", 0);
                int intExtra3 = intent2.getIntExtra("year", 0);
                int intExtra4 = intent2.getIntExtra("hour", 0);
                int intExtra5 = intent2.getIntExtra("minute", 0);
                int intExtra6 = intent2.getIntExtra("second", 0);
                String stringExtra2 = intent2.getStringExtra("gender");
                this.f4427Z = intent2.getDoubleExtra("longitude", 0.0d);
                this.f4428a0 = intent2.getDoubleExtra(str11, 0.0d);
                this.f4429b0 = intent2.getDoubleExtra("timezone", 0.0d);
                this.f4430c0 = intent2.getDoubleExtra(str10, 0.0d);
                String stringExtra3 = intent2.getStringExtra(str9);
                String stringExtra4 = intent2.getStringExtra(str8);
                this.f4437h0 = intent2.getStringExtra(str7);
                this.f4441j0 = intent2.getStringExtra(str6);
                this.f4431d.setText(stringExtra3);
                this.f4434f.setText(String.valueOf(intExtra));
                this.g.setText(String.valueOf(intExtra2));
                this.f4438i.setText(String.valueOf(intExtra3));
                this.f4440j.setText(String.valueOf(intExtra4));
                this.f4446o.setText(String.valueOf(intExtra5));
                this.f4448p.setText(String.valueOf(intExtra6));
                this.f4443l0.setText(stringExtra4);
                this.f4416N.setChecked(true);
                if (stringExtra2.equals(obj2)) {
                    this.f4417O.setChecked(true);
                }
                this.f4405B.setText(String.valueOf((int) (this.f4429b0 * -1.0d)));
                this.f4406C.setText(String.valueOf((int) ((Math.abs(this.f4429b0) - ((double) ((int) Math.abs(this.f4429b0)))) * 60.0d)));
                this.f4407D.setText(String.valueOf((int) this.f4430c0));
                EditText editText = this.f4408E;
                double d2 = this.f4430c0;
                editText.setText(String.valueOf((int) ((d2 - ((double) ((int) d2))) * 60.0d)));
                this.f4456x.setText(String.valueOf(Math.abs((int) this.f4427Z)));
                EditText editText2 = this.f4457y;
                Locale locale = Locale.US;
                double d3 = this.f4427Z;
                editText2.setText(String.format(locale, "%.4f", new Object[]{a.m(d3 - ((double) ((int) d3)), 60.0d)}));
                this.f4458z.setText(String.valueOf(Math.abs((int) this.f4428a0)));
                EditText editText3 = this.f4404A;
                double d4 = this.f4428a0;
                editText3.setText(String.format(locale, "%.4f", new Object[]{a.m(d4 - ((double) ((int) d4)), 60.0d)}));
                this.f4421T.setSelection(0);
                this.f4422U.setSelection(0);
                this.f4420R.setChecked(false);
                if (this.f4427Z < 0.0d) {
                    i4 = 1;
                    this.f4421T.setSelection(1);
                } else {
                    i4 = 1;
                }
                if (this.f4428a0 < 0.0d) {
                    spinner = this.f4422U;
                    spinner.setSelection(i4);
                    return;
                }
                return;
            } else {
                str3 = "%.4f";
                obj = obj2;
                str = str6;
                str2 = str7;
                str4 = str11;
                str5 = str10;
                i9 = -1;
            }
            if (i8 == i9 && i7 == 3) {
                int intExtra7 = intent2.getIntExtra("day", 0);
                int intExtra8 = intent2.getIntExtra("month", 0);
                int intExtra9 = intent2.getIntExtra("year", 0);
                int intExtra10 = intent2.getIntExtra("hour", 0);
                int intExtra11 = intent2.getIntExtra("minute", 0);
                int intExtra12 = intent2.getIntExtra("second", 0);
                String stringExtra5 = intent2.getStringExtra("gender");
                this.f4432d0 = intent2.getDoubleExtra("longitude", 0.0d);
                this.f4433e0 = intent2.getDoubleExtra(str4, 0.0d);
                this.f4435f0 = intent2.getDoubleExtra("timezone", 0.0d);
                this.f4436g0 = intent2.getDoubleExtra(str5, 0.0d);
                String stringExtra6 = intent2.getStringExtra(str9);
                String stringExtra7 = intent2.getStringExtra(str8);
                this.f4439i0 = intent2.getStringExtra(str2);
                this.f4442k0 = intent2.getStringExtra(str);
                this.f4449q.setText(stringExtra6);
                this.f4450r.setText(String.valueOf(intExtra7));
                this.f4451s.setText(String.valueOf(intExtra8));
                this.f4452t.setText(String.valueOf(intExtra9));
                this.f4453u.setText(String.valueOf(intExtra10));
                this.f4454v.setText(String.valueOf(intExtra11));
                this.f4455w.setText(String.valueOf(intExtra12));
                this.f4444m0.setText(stringExtra7);
                this.f4418P.setChecked(true);
                if (stringExtra5.equals(obj)) {
                    this.f4419Q.setChecked(true);
                }
                this.f4412J.setText(String.valueOf((int) (this.f4435f0 * -1.0d)));
                this.f4413K.setText(String.valueOf((int) ((Math.abs(this.f4435f0) - ((double) ((int) Math.abs(this.f4435f0)))) * 60.0d)));
                this.f4414L.setText(String.valueOf((int) this.f4436g0));
                EditText editText4 = this.f4415M;
                double d5 = this.f4436g0;
                editText4.setText(String.valueOf((int) ((d5 - ((double) ((int) d5))) * 60.0d)));
                this.F.setText(String.valueOf(Math.abs((int) this.f4432d0)));
                EditText editText5 = this.f4409G;
                Locale locale2 = Locale.US;
                double d6 = this.f4432d0;
                Object[] objArr = {a.m(d6 - ((double) ((int) d6)), 60.0d)};
                String str12 = str3;
                editText5.setText(String.format(locale2, str12, objArr));
                this.f4410H.setText(String.valueOf(Math.abs((int) this.f4433e0)));
                EditText editText6 = this.f4411I;
                double d7 = this.f4433e0;
                editText6.setText(String.format(locale2, str12, new Object[]{a.m(d7 - ((double) ((int) d7)), 60.0d)}));
                this.f4424W.setSelection(0);
                this.f4425X.setSelection(0);
                this.S.setChecked(false);
                if (this.f4432d0 < 0.0d) {
                    i5 = 1;
                    this.f4424W.setSelection(1);
                } else {
                    i5 = 1;
                }
                if (this.f4433e0 < 0.0d) {
                    spinner = this.f4425X;
                    spinner.setSelection(i4);
                    return;
                }
                return;
            }
            return;
        }
        h(i6, stringExtra, doubleExtra, doubleExtra2, doubleExtra3, doubleExtra4);
    }

    public final void onBackPressed() {
        super.onBackPressed();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:163:0x072e, code lost:
        startActivityForResult(r1, r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:168:0x076d, code lost:
        r1.setEnabled(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:173:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:174:?, code lost:
        return;
     */
    /* JADX WARNING: Removed duplicated region for block: B:150:0x05db  */
    /* JADX WARNING: Removed duplicated region for block: B:159:0x0711  */
    /* JADX WARNING: Removed duplicated region for block: B:161:0x0720  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onClick(android.view.View r33) {
        /*
            r32 = this;
            r0 = r32
            int r1 = r33.getId()
            java.lang.Class<com.guruvashishta.brahmaved.UserList> r2 = com.guruvashishta.brahmaved.UserList.class
            java.lang.Class<com.guruvashishta.brahmaved.searchPlace> r3 = com.guruvashishta.brahmaved.searchPlace.class
            r6 = 0
            r7 = 1
            switch(r1) {
                case 2131297183: goto L_0x0771;
                case 2131297184: goto L_0x0747;
                case 2131297300: goto L_0x0740;
                case 2131297301: goto L_0x0739;
                case 2131297385: goto L_0x0732;
                case 2131297386: goto L_0x0728;
                case 2131297643: goto L_0x0011;
                default: goto L_0x000f;
            }
        L_0x000f:
            goto L_0x0798
        L_0x0011:
            android.widget.RadioButton r1 = r0.f4417O
            boolean r1 = r1.isChecked()
            java.lang.String r2 = "female"
            java.lang.String r3 = "male"
            if (r1 == 0) goto L_0x001f
            r1 = r2
            goto L_0x0020
        L_0x001f:
            r1 = r3
        L_0x0020:
            android.widget.RadioButton r8 = r0.f4419Q
            boolean r8 = r8.isChecked()
            if (r8 == 0) goto L_0x002a
            r8 = r2
            goto L_0x002b
        L_0x002a:
            r8 = r3
        L_0x002b:
            boolean r9 = r1.equals(r8)
            if (r9 == 0) goto L_0x0041
            android.content.res.Resources r1 = r32.getResources()
            r2 = 2131886370(0x7f120122, float:1.9407317E38)
            java.lang.String r1 = r1.getString(r2)
            r0.f(r1)
            goto L_0x0798
        L_0x0041:
            android.widget.EditText r9 = r0.f4458z
            android.text.Editable r9 = r9.getText()
            java.lang.String r9 = r9.toString()
            double r9 = g(r9)
            android.widget.EditText r11 = r0.f4404A
            android.text.Editable r11 = r11.getText()
            java.lang.String r11 = r11.toString()
            double r11 = g(r11)
            r13 = 4633641066610819072(0x404e000000000000, double:60.0)
            double r11 = r11 / r13
            double r11 = r11 + r9
            r0.f4428a0 = r11
            android.widget.Spinner r9 = r0.f4422U
            int r9 = r9.getSelectedItemPosition()
            r10 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            if (r9 == 0) goto L_0x0072
            double r4 = r0.f4428a0
            double r4 = r4 * r10
            r0.f4428a0 = r4
        L_0x0072:
            android.widget.EditText r4 = r0.f4456x
            android.text.Editable r4 = r4.getText()
            java.lang.String r4 = r4.toString()
            double r4 = g(r4)
            android.widget.EditText r12 = r0.f4457y
            android.text.Editable r12 = r12.getText()
            java.lang.String r12 = r12.toString()
            double r15 = g(r12)
            double r15 = r15 / r13
            double r4 = r4 + r15
            r0.f4427Z = r4
            android.widget.Spinner r4 = r0.f4421T
            int r4 = r4.getSelectedItemPosition()
            if (r4 == 0) goto L_0x009f
            double r4 = r0.f4427Z
            double r4 = r4 * r10
            r0.f4427Z = r4
        L_0x009f:
            android.widget.EditText r4 = r0.f4405B
            android.text.Editable r4 = r4.getText()
            java.lang.String r4 = r4.toString()
            double r4 = g(r4)
            android.widget.EditText r12 = r0.f4406C
            android.text.Editable r12 = r12.getText()
            java.lang.String r12 = r12.toString()
            double r15 = g(r12)
            double r15 = r15 / r13
            double r4 = r4 + r15
            r0.f4429b0 = r4
            android.widget.EditText r4 = r0.f4407D
            android.text.Editable r4 = r4.getText()
            java.lang.String r4 = r4.toString()
            double r4 = g(r4)
            android.widget.EditText r12 = r0.f4408E
            android.text.Editable r12 = r12.getText()
            java.lang.String r12 = r12.toString()
            double r15 = g(r12)
            double r15 = r15 / r13
            double r4 = r4 + r15
            r0.f4430c0 = r4
            android.widget.EditText r4 = r0.f4410H
            android.text.Editable r4 = r4.getText()
            java.lang.String r4 = r4.toString()
            double r4 = g(r4)
            android.widget.EditText r12 = r0.f4411I
            android.text.Editable r12 = r12.getText()
            java.lang.String r12 = r12.toString()
            double r15 = g(r12)
            double r15 = r15 / r13
            double r4 = r4 + r15
            r0.f4433e0 = r4
            android.widget.Spinner r4 = r0.f4425X
            int r4 = r4.getSelectedItemPosition()
            if (r4 == 0) goto L_0x010c
            double r4 = r0.f4433e0
            double r4 = r4 * r10
            r0.f4433e0 = r4
        L_0x010c:
            android.widget.EditText r4 = r0.F
            android.text.Editable r4 = r4.getText()
            java.lang.String r4 = r4.toString()
            double r4 = g(r4)
            android.widget.EditText r12 = r0.f4409G
            android.text.Editable r12 = r12.getText()
            java.lang.String r12 = r12.toString()
            double r15 = g(r12)
            double r15 = r15 / r13
            double r4 = r4 + r15
            r0.f4432d0 = r4
            android.widget.Spinner r4 = r0.f4424W
            int r4 = r4.getSelectedItemPosition()
            if (r4 == 0) goto L_0x0139
            double r4 = r0.f4432d0
            double r4 = r4 * r10
            r0.f4432d0 = r4
        L_0x0139:
            android.widget.EditText r4 = r0.f4412J
            android.text.Editable r4 = r4.getText()
            java.lang.String r4 = r4.toString()
            double r4 = g(r4)
            android.widget.EditText r12 = r0.f4413K
            android.text.Editable r12 = r12.getText()
            java.lang.String r12 = r12.toString()
            double r15 = g(r12)
            double r15 = r15 / r13
            double r4 = r4 + r15
            r0.f4435f0 = r4
            android.widget.EditText r4 = r0.f4414L
            android.text.Editable r4 = r4.getText()
            java.lang.String r4 = r4.toString()
            double r4 = g(r4)
            android.widget.EditText r12 = r0.f4415M
            android.text.Editable r12 = r12.getText()
            java.lang.String r12 = r12.toString()
            double r15 = g(r12)
            double r15 = r15 / r13
            double r4 = r4 + r15
            r0.f4436g0 = r4
            r4 = 9
            java.lang.String[] r5 = new java.lang.String[r4]
            java.lang.String[] r4 = new java.lang.String[r4]
            android.widget.EditText r12 = r0.f4431d
            java.lang.String r13 = ""
            boolean r12 = A.a.B(r12, r13)
            java.lang.String r14 = "Bride"
            java.lang.String r15 = "Groom"
            if (r12 == 0) goto L_0x0197
            boolean r3 = r1.equals(r3)
            if (r3 == 0) goto L_0x0195
            r3 = r15
            goto L_0x01a1
        L_0x0195:
            r3 = r14
            goto L_0x01a1
        L_0x0197:
            android.widget.EditText r3 = r0.f4431d
            android.text.Editable r3 = r3.getText()
            java.lang.String r3 = r3.toString()
        L_0x01a1:
            android.widget.EditText r12 = r0.f4434f
            boolean r12 = A.a.B(r12, r13)
            if (r12 != 0) goto L_0x01b5
            android.widget.EditText r12 = r0.f4434f
            android.text.Editable r12 = r12.getText()
            java.lang.String r12 = r12.toString()
            r5[r6] = r12
        L_0x01b5:
            android.widget.EditText r12 = r0.g
            boolean r12 = A.a.B(r12, r13)
            if (r12 != 0) goto L_0x01c9
            android.widget.EditText r12 = r0.g
            android.text.Editable r12 = r12.getText()
            java.lang.String r12 = r12.toString()
            r5[r7] = r12
        L_0x01c9:
            android.widget.EditText r12 = r0.f4438i
            boolean r12 = A.a.B(r12, r13)
            if (r12 != 0) goto L_0x01de
            android.widget.EditText r12 = r0.f4438i
            android.text.Editable r12 = r12.getText()
            java.lang.String r12 = r12.toString()
            r9 = 2
            r5[r9] = r12
        L_0x01de:
            android.widget.EditText r12 = r0.f4440j
            boolean r12 = A.a.B(r12, r13)
            r9 = 12
            r10 = 2130903187(0x7f030093, float:1.7413185E38)
            if (r12 != 0) goto L_0x0218
            android.widget.EditText r11 = r0.f4440j
            int r11 = A.a.E(r11)
            if (r11 >= r9) goto L_0x0211
            android.widget.Spinner r12 = r0.f4423V
            java.lang.Object r12 = r12.getSelectedItem()
            java.lang.String r12 = r12.toString()
            android.content.res.Resources r9 = r32.getResources()
            java.lang.String[] r9 = r9.getStringArray(r10)
            r16 = 2
            r9 = r9[r16]
            boolean r9 = r12.equals(r9)
            if (r9 == 0) goto L_0x0211
            int r11 = r11 + 12
        L_0x0211:
            java.lang.String r9 = java.lang.String.valueOf(r11)
            r11 = 3
            r5[r11] = r9
        L_0x0218:
            android.widget.EditText r9 = r0.f4446o
            boolean r9 = A.a.B(r9, r13)
            r11 = 4
            if (r9 != 0) goto L_0x0239
            android.widget.EditText r9 = r0.f4446o
            android.text.Editable r9 = r9.getText()
            java.lang.String r9 = r9.toString()
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            int r9 = r9.intValue()
            java.lang.String r9 = java.lang.String.valueOf(r9)
            r5[r11] = r9
        L_0x0239:
            android.widget.EditText r9 = r0.f4448p
            boolean r9 = A.a.B(r9, r13)
            r12 = 5
            if (r9 != 0) goto L_0x025b
            android.widget.EditText r9 = r0.f4448p
            android.text.Editable r9 = r9.getText()
            java.lang.String r9 = r9.toString()
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            int r9 = r9.intValue()
            java.lang.String r9 = java.lang.String.valueOf(r9)
            r5[r12] = r9
            goto L_0x0261
        L_0x025b:
            java.lang.String r9 = java.lang.String.valueOf(r6)
            r5[r12] = r9
        L_0x0261:
            double r11 = r0.f4427Z
            java.lang.String r9 = java.lang.String.valueOf(r11)
            r11 = 6
            r5[r11] = r9
            double r11 = r0.f4428a0
            java.lang.String r9 = java.lang.String.valueOf(r11)
            r11 = 7
            r5[r11] = r9
            double r11 = r0.f4429b0
            java.lang.String r9 = java.lang.String.valueOf(r11)
            r11 = 8
            r5[r11] = r9
            android.widget.EditText r9 = r0.f4449q
            boolean r9 = A.a.B(r9, r13)
            if (r9 == 0) goto L_0x028e
            boolean r2 = r8.equals(r2)
            if (r2 == 0) goto L_0x028c
            goto L_0x0298
        L_0x028c:
            r14 = r15
            goto L_0x0298
        L_0x028e:
            android.widget.EditText r2 = r0.f4449q
            android.text.Editable r2 = r2.getText()
            java.lang.String r14 = r2.toString()
        L_0x0298:
            android.widget.EditText r2 = r0.f4450r
            boolean r2 = A.a.B(r2, r13)
            if (r2 != 0) goto L_0x02ac
            android.widget.EditText r2 = r0.f4450r
            android.text.Editable r2 = r2.getText()
            java.lang.String r2 = r2.toString()
            r4[r6] = r2
        L_0x02ac:
            android.widget.EditText r2 = r0.f4451s
            boolean r2 = A.a.B(r2, r13)
            if (r2 != 0) goto L_0x02c0
            android.widget.EditText r2 = r0.f4451s
            android.text.Editable r2 = r2.getText()
            java.lang.String r2 = r2.toString()
            r4[r7] = r2
        L_0x02c0:
            android.widget.EditText r2 = r0.f4452t
            boolean r2 = A.a.B(r2, r13)
            if (r2 != 0) goto L_0x02d5
            android.widget.EditText r2 = r0.f4452t
            android.text.Editable r2 = r2.getText()
            java.lang.String r2 = r2.toString()
            r9 = 2
            r4[r9] = r2
        L_0x02d5:
            android.widget.EditText r9 = r0.f4453u
            boolean r9 = A.a.B(r9, r13)
            if (r9 != 0) goto L_0x030b
            android.widget.EditText r9 = r0.f4453u
            int r12 = A.a.E(r9)
            r9 = 12
            if (r12 >= r9) goto L_0x0304
            android.widget.Spinner r9 = r0.f4426Y
            java.lang.Object r9 = r9.getSelectedItem()
            java.lang.String r15 = r9.toString()
            android.content.res.Resources r9 = r32.getResources()
            java.lang.String[] r9 = r9.getStringArray(r10)
            r2 = 2
            r10 = r9[r2]
            boolean r2 = r15.equals(r10)
            if (r2 == 0) goto L_0x0304
            int r12 = r12 + 12
        L_0x0304:
            java.lang.String r2 = java.lang.String.valueOf(r12)
            r10 = 3
            r4[r10] = r2
        L_0x030b:
            android.widget.EditText r2 = r0.f4454v
            boolean r2 = A.a.B(r2, r13)
            if (r2 != 0) goto L_0x032c
            android.widget.EditText r2 = r0.f4454v
            android.text.Editable r2 = r2.getText()
            java.lang.String r2 = r2.toString()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            int r2 = r2.intValue()
            java.lang.String r2 = java.lang.String.valueOf(r2)
            r10 = 4
            r4[r10] = r2
        L_0x032c:
            android.widget.EditText r2 = r0.f4455w
            boolean r2 = A.a.B(r2, r13)
            if (r2 != 0) goto L_0x034e
            android.widget.EditText r2 = r0.f4455w
            android.text.Editable r2 = r2.getText()
            java.lang.String r2 = r2.toString()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            int r2 = r2.intValue()
            java.lang.String r2 = java.lang.String.valueOf(r2)
            r10 = 5
            r4[r10] = r2
            goto L_0x0355
        L_0x034e:
            r10 = 5
            java.lang.String r2 = java.lang.String.valueOf(r6)
            r4[r10] = r2
        L_0x0355:
            double r9 = r0.f4432d0
            java.lang.String r2 = java.lang.String.valueOf(r9)
            r9 = 6
            r4[r9] = r2
            double r9 = r0.f4433e0
            java.lang.String r2 = java.lang.String.valueOf(r9)
            r9 = 7
            r4[r9] = r2
            double r9 = r0.f4435f0
            java.lang.String r2 = java.lang.String.valueOf(r9)
            r4[r11] = r2
            r2 = r5[r6]
            r10 = 2131886528(0x7f1201c0, float:1.9407637E38)
            if (r2 == 0) goto L_0x03d4
            r2 = r5[r7]
            if (r2 == 0) goto L_0x03d4
            r2 = 2
            r9 = r5[r2]
            if (r9 == 0) goto L_0x03d4
            r9 = 3
            r12 = r5[r9]
            if (r12 == 0) goto L_0x03d4
            r12 = 4
            r15 = r5[r12]
            if (r15 == 0) goto L_0x03d4
            r15 = r4[r6]
            if (r15 == 0) goto L_0x03d4
            r15 = r4[r7]
            if (r15 == 0) goto L_0x03d4
            r15 = r4[r2]
            if (r15 == 0) goto L_0x03d4
            r15 = r4[r9]
            if (r15 == 0) goto L_0x03d4
            r9 = r4[r12]
            if (r9 != 0) goto L_0x039e
            goto L_0x03d4
        L_0x039e:
            I0.l r12 = new I0.l
            r15 = r5[r2]
            java.lang.Integer r2 = java.lang.Integer.valueOf(r15)
            int r20 = r2.intValue()
            r2 = r5[r7]
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            int r21 = r2.intValue()
            r2 = r5[r6]
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            int r22 = r2.intValue()
            r2 = 3
            r15 = r5[r2]
            java.lang.Double r2 = java.lang.Double.valueOf(r15)
            double r23 = r2.doubleValue()
            r19 = r12
            r19.<init>(r20, r21, r22, r23)
            boolean r2 = r12.c()
            if (r2 != 0) goto L_0x03e1
        L_0x03d4:
            android.content.res.Resources r1 = r32.getResources()
            java.lang.String r1 = r1.getString(r10)
            r0.f(r1)
            goto L_0x0798
        L_0x03e1:
            r2 = 2
            r15 = r4[r2]
            java.lang.Integer r2 = java.lang.Integer.valueOf(r15)
            int r20 = r2.intValue()
            r2 = r4[r7]
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            int r21 = r2.intValue()
            r2 = r4[r6]
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            int r22 = r2.intValue()
            r2 = 3
            r15 = r4[r2]
            java.lang.Double r2 = java.lang.Double.valueOf(r15)
            double r23 = r2.doubleValue()
            r19 = r12
            r19.h(r20, r21, r22, r23)
            boolean r2 = r12.c()
            if (r2 != 0) goto L_0x0417
            goto L_0x03d4
        L_0x0417:
            android.widget.EditText r2 = r0.f4448p
            boolean r2 = A.a.A(r2)
            java.lang.String r10 = "0"
            if (r2 == 0) goto L_0x0426
            android.widget.EditText r2 = r0.f4448p
            r2.setText(r10)
        L_0x0426:
            android.widget.EditText r2 = r0.f4455w
            boolean r2 = A.a.A(r2)
            if (r2 == 0) goto L_0x0433
            android.widget.EditText r2 = r0.f4455w
            r2.setText(r10)
        L_0x0433:
            android.widget.EditText r2 = r0.f4446o
            boolean r2 = A.a.A(r2)
            if (r2 == 0) goto L_0x0440
            android.widget.EditText r2 = r0.f4446o
            r2.setText(r10)
        L_0x0440:
            android.widget.EditText r2 = r0.f4454v
            boolean r2 = A.a.A(r2)
            if (r2 == 0) goto L_0x044d
            android.widget.EditText r2 = r0.f4454v
            r2.setText(r10)
        L_0x044d:
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            java.lang.String r10 = "name"
            r2.putString(r10, r3)
            r12 = r5[r6]
            java.lang.String r15 = "day"
            A.a.y(r12, r15, r2)
            r12 = r5[r7]
            java.lang.String r9 = "month"
            A.a.y(r12, r9, r2)
            r12 = 2
            r7 = r5[r12]
            java.lang.String r12 = "year"
            A.a.y(r7, r12, r2)
            r7 = 3
            r6 = r5[r7]
            java.lang.String r7 = "hour"
            A.a.y(r6, r7, r2)
            r6 = 4
            r11 = r5[r6]
            java.lang.String r6 = "minute"
            A.a.y(r11, r6, r2)
            r21 = r3
            r11 = 5
            r3 = r5[r11]
            java.lang.String r11 = "second"
            A.a.y(r3, r11, r2)
            android.widget.Button r3 = r0.f4443l0
            java.lang.CharSequence r3 = r3.getText()
            java.lang.String r3 = r3.toString()
            r22 = r8
            java.lang.String r8 = "placeofbirth"
            r2.putString(r8, r3)
            r3 = 6
            r23 = r5[r3]
            java.lang.Double r3 = java.lang.Double.valueOf(r23)
            r24 = r6
            r23 = r7
            double r6 = r3.doubleValue()
            java.lang.String r3 = "longitude"
            r2.putDouble(r3, r6)
            r6 = 7
            r7 = r5[r6]
            java.lang.Double r6 = java.lang.Double.valueOf(r7)
            double r6 = r6.doubleValue()
            r25 = r3
            java.lang.String r3 = "latitude"
            r2.putDouble(r3, r6)
            r6 = 8
            r7 = r5[r6]
            java.lang.Double r6 = java.lang.Double.valueOf(r7)
            double r6 = r6.doubleValue()
            r17 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            double r6 = r6 * r17
            r26 = r5
            java.lang.String r5 = "timezone"
            r2.putDouble(r5, r6)
            double r6 = r0.f4430c0
            r27 = r5
            java.lang.String r5 = "dst"
            r2.putDouble(r5, r6)
            java.lang.String r6 = "gender"
            r2.putString(r6, r1)
            java.lang.String r7 = r0.f4437h0
            r28 = r1
            java.lang.String r1 = "events"
            if (r7 == 0) goto L_0x04f8
            boolean r7 = r7.isEmpty()
            if (r7 == 0) goto L_0x04f2
            goto L_0x04f8
        L_0x04f2:
            java.lang.String r7 = r0.f4437h0
            r2.putString(r1, r7)
            goto L_0x04fb
        L_0x04f8:
            r2.putString(r1, r13)
        L_0x04fb:
            java.lang.String r7 = "notes"
            r2.putString(r7, r13)
            r29 = r7
            android.widget.CheckBox r7 = r0.f4420R
            boolean r7 = r7.isChecked()
            r30 = r13
            java.lang.String r13 = "filename"
            if (r7 == 0) goto L_0x0531
            java.lang.String r7 = r0.f4441j0
            if (r7 == 0) goto L_0x0518
            boolean r7 = r7.isEmpty()
            if (r7 == 0) goto L_0x051b
        L_0x0518:
            r31 = r1
            goto L_0x0529
        L_0x051b:
            C0.m r7 = r0.f4445n0
            r31 = r1
            java.lang.String r1 = r0.f4441j0
            java.lang.String r1 = r7.y(r2, r1)
        L_0x0525:
            r2.putString(r13, r1)
            goto L_0x0533
        L_0x0529:
            C0.m r1 = r0.f4445n0
            r7 = 0
            java.lang.String r1 = r1.y(r2, r7)
            goto L_0x0525
        L_0x0531:
            r31 = r1
        L_0x0533:
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            r1.putString(r10, r14)
            r2 = 0
            r7 = r4[r2]
            A.a.y(r7, r15, r1)
            r2 = 1
            r7 = r4[r2]
            A.a.y(r7, r9, r1)
            r2 = 2
            r7 = r4[r2]
            A.a.y(r7, r12, r1)
            r2 = 3
            r7 = r4[r2]
            r2 = r23
            A.a.y(r7, r2, r1)
            r2 = 4
            r7 = r4[r2]
            r2 = r24
            A.a.y(r7, r2, r1)
            r2 = 5
            r7 = r4[r2]
            A.a.y(r7, r11, r1)
            android.widget.Button r2 = r0.f4444m0
            java.lang.CharSequence r2 = r2.getText()
            java.lang.String r2 = r2.toString()
            r1.putString(r8, r2)
            r2 = 6
            r7 = r4[r2]
            java.lang.Double r2 = java.lang.Double.valueOf(r7)
            double r7 = r2.doubleValue()
            r2 = r25
            r1.putDouble(r2, r7)
            r2 = 7
            r7 = r4[r2]
            java.lang.Double r2 = java.lang.Double.valueOf(r7)
            double r7 = r2.doubleValue()
            r1.putDouble(r3, r7)
            r2 = 8
            r3 = r4[r2]
            java.lang.Double r2 = java.lang.Double.valueOf(r3)
            double r2 = r2.doubleValue()
            r7 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            double r2 = r2 * r7
            r7 = r27
            r1.putDouble(r7, r2)
            double r2 = r0.f4436g0
            r1.putDouble(r5, r2)
            r2 = r22
            r1.putString(r6, r2)
            java.lang.String r3 = r0.f4439i0
            if (r3 == 0) goto L_0x05c7
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L_0x05bb
            r3 = r30
            r5 = r31
            goto L_0x05cb
        L_0x05bb:
            java.lang.String r3 = r0.f4439i0
            r5 = r31
            r1.putString(r5, r3)
            r5 = r29
            r3 = r30
            goto L_0x05d0
        L_0x05c7:
            r5 = r31
            r3 = r30
        L_0x05cb:
            r1.putString(r5, r3)
            r5 = r29
        L_0x05d0:
            r1.putString(r5, r3)
            android.widget.CheckBox r3 = r0.S
            boolean r3 = r3.isChecked()
            if (r3 == 0) goto L_0x05f6
            java.lang.String r3 = r0.f4442k0
            if (r3 == 0) goto L_0x05f2
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L_0x05e6
            goto L_0x05f2
        L_0x05e6:
            C0.m r3 = r0.f4445n0
            java.lang.String r5 = r0.f4442k0
        L_0x05ea:
            java.lang.String r3 = r3.y(r1, r5)
            r1.putString(r13, r3)
            goto L_0x05f6
        L_0x05f2:
            C0.m r3 = r0.f4445n0
            r5 = 0
            goto L_0x05ea
        L_0x05f6:
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            java.lang.String r3 = "name1"
            r15 = r21
            r1.putString(r3, r15)
            r3 = 0
            r5 = r26[r3]
            java.lang.String r3 = "day1"
            A.a.y(r5, r3, r1)
            r3 = 1
            r5 = r26[r3]
            java.lang.String r3 = "month1"
            A.a.y(r5, r3, r1)
            r3 = 2
            r5 = r26[r3]
            java.lang.String r3 = "year1"
            A.a.y(r5, r3, r1)
            r3 = 3
            r5 = r26[r3]
            java.lang.String r3 = "hour1"
            A.a.y(r5, r3, r1)
            r3 = 4
            r5 = r26[r3]
            java.lang.String r3 = "minute1"
            A.a.y(r5, r3, r1)
            r3 = 5
            r5 = r26[r3]
            java.lang.String r3 = "second1"
            A.a.y(r5, r3, r1)
            android.widget.Button r3 = r0.f4443l0
            java.lang.CharSequence r3 = r3.getText()
            java.lang.String r3 = r3.toString()
            java.lang.String r5 = "placeofbirth1"
            r1.putString(r5, r3)
            r3 = 6
            r5 = r26[r3]
            java.lang.Double r3 = java.lang.Double.valueOf(r5)
            double r5 = r3.doubleValue()
            java.lang.String r3 = "longitude1"
            r1.putDouble(r3, r5)
            r3 = 7
            r5 = r26[r3]
            java.lang.Double r3 = java.lang.Double.valueOf(r5)
            double r5 = r3.doubleValue()
            java.lang.String r3 = "latitude1"
            r1.putDouble(r3, r5)
            r3 = 8
            r5 = r26[r3]
            java.lang.Double r3 = java.lang.Double.valueOf(r5)
            double r5 = r3.doubleValue()
            r7 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            double r5 = r5 * r7
            java.lang.String r3 = "timezone1"
            r1.putDouble(r3, r5)
            java.lang.String r3 = "dst1"
            double r5 = r0.f4430c0
            r1.putDouble(r3, r5)
            java.lang.String r3 = "gender1"
            r5 = r28
            r1.putString(r3, r5)
            java.lang.String r3 = "name2"
            r1.putString(r3, r14)
            r3 = 0
            r3 = r4[r3]
            java.lang.String r5 = "day2"
            A.a.y(r3, r5, r1)
            r3 = 1
            r3 = r4[r3]
            java.lang.String r5 = "month2"
            A.a.y(r3, r5, r1)
            r3 = 2
            r3 = r4[r3]
            java.lang.String r5 = "year2"
            A.a.y(r3, r5, r1)
            r3 = 3
            r3 = r4[r3]
            java.lang.String r5 = "hour2"
            A.a.y(r3, r5, r1)
            r3 = 4
            r3 = r4[r3]
            java.lang.String r5 = "minute2"
            A.a.y(r3, r5, r1)
            r3 = 5
            r3 = r4[r3]
            java.lang.String r5 = "second2"
            A.a.y(r3, r5, r1)
            android.widget.Button r3 = r0.f4444m0
            java.lang.CharSequence r3 = r3.getText()
            java.lang.String r3 = r3.toString()
            java.lang.String r5 = "placeofbirth2"
            r1.putString(r5, r3)
            r3 = 6
            r3 = r4[r3]
            java.lang.Double r3 = java.lang.Double.valueOf(r3)
            double r5 = r3.doubleValue()
            java.lang.String r3 = "longitude2"
            r1.putDouble(r3, r5)
            r3 = 7
            r3 = r4[r3]
            java.lang.Double r3 = java.lang.Double.valueOf(r3)
            double r5 = r3.doubleValue()
            java.lang.String r3 = "latitude2"
            r1.putDouble(r3, r5)
            r3 = 8
            r3 = r4[r3]
            java.lang.Double r3 = java.lang.Double.valueOf(r3)
            double r3 = r3.doubleValue()
            r5 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            double r3 = r3 * r5
            java.lang.String r5 = "timezone2"
            r1.putDouble(r5, r3)
            java.lang.String r3 = "dst2"
            double r4 = r0.f4436g0
            r1.putDouble(r3, r4)
            java.lang.String r3 = "gender2"
            r1.putString(r3, r2)
            java.lang.String r2 = r0.f4447o0
            java.lang.String r3 = "StandardMM"
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x0720
            android.content.Intent r2 = new android.content.Intent
            java.lang.Class<com.guruvashishta.brahmaved.MatchMakingDetails> r3 = com.guruvashishta.brahmaved.MatchMakingDetails.class
            r2.<init>(r0, r3)
        L_0x0718:
            r2.putExtras(r1)
            r0.startActivity(r2)
            goto L_0x0798
        L_0x0720:
            android.content.Intent r2 = new android.content.Intent
            java.lang.Class<com.guruvashishta.brahmaved.StellarMatchingDetails> r3 = com.guruvashishta.brahmaved.StellarMatchingDetails.class
            r2.<init>(r0, r3)
            goto L_0x0718
        L_0x0728:
            android.content.Intent r1 = new android.content.Intent
            r1.<init>(r0, r3)
            r2 = 1
        L_0x072e:
            r0.startActivityForResult(r1, r2)
            goto L_0x0798
        L_0x0732:
            android.content.Intent r1 = new android.content.Intent
            r1.<init>(r0, r3)
            r2 = 0
            goto L_0x072e
        L_0x0739:
            android.content.Intent r1 = new android.content.Intent
            r1.<init>(r0, r2)
            r2 = 3
            goto L_0x072e
        L_0x0740:
            android.content.Intent r1 = new android.content.Intent
            r1.<init>(r0, r2)
            r2 = 2
            goto L_0x072e
        L_0x0747:
            android.widget.EditText r1 = r0.F
            r2 = 1
            r1.setEnabled(r2)
            android.widget.EditText r1 = r0.f4409G
            r1.setEnabled(r2)
            android.widget.EditText r1 = r0.f4410H
            r1.setEnabled(r2)
            android.widget.EditText r1 = r0.f4411I
            r1.setEnabled(r2)
            android.widget.EditText r1 = r0.f4412J
            r1.setEnabled(r2)
            android.widget.EditText r1 = r0.f4413K
            r1.setEnabled(r2)
            android.widget.EditText r1 = r0.f4414L
            r1.setEnabled(r2)
            android.widget.EditText r1 = r0.f4415M
        L_0x076d:
            r1.setEnabled(r2)
            goto L_0x0798
        L_0x0771:
            r2 = r7
            android.widget.EditText r1 = r0.f4456x
            r1.setEnabled(r2)
            android.widget.EditText r1 = r0.f4457y
            r1.setEnabled(r2)
            android.widget.EditText r1 = r0.f4458z
            r1.setEnabled(r2)
            android.widget.EditText r1 = r0.f4404A
            r1.setEnabled(r2)
            android.widget.EditText r1 = r0.f4405B
            r1.setEnabled(r2)
            android.widget.EditText r1 = r0.f4406C
            r1.setEnabled(r2)
            android.widget.EditText r1 = r0.f4407D
            r1.setEnabled(r2)
            android.widget.EditText r1 = r0.f4408E
            goto L_0x076d
        L_0x0798:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.guruvashishta.brahmaved.MMHoroGetDetails.onClick(android.view.View):void");
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView((int) R.layout.mmhoragetdetails);
        C0000a aVar = new C0000a(5);
        WeakHashMap weakHashMap = C0144b0.f2916a;
        O.u((CoordinatorLayout) findViewById(R.id.parent), aVar);
        P0 p02 = new P0(getWindow(), getWindow().getDecorView());
        p02.b(7);
        p02.a(true);
        this.f4445n0 = new m((Context) this);
        this.f4447o0 = getIntent().getStringExtra("name");
        if (this.f4445n0.Q("screenON")) {
            getWindow().addFlags(UserVerificationMethods.USER_VERIFY_PATTERN);
        } else {
            getWindow().clearFlags(UserVerificationMethods.USER_VERIFY_PATTERN);
        }
        this.f4431d = (EditText) findViewById(R.id.name1);
        this.f4434f = (EditText) findViewById(R.id.day1);
        this.g = (EditText) findViewById(R.id.month1);
        this.f4438i = (EditText) findViewById(R.id.year1);
        this.f4440j = (EditText) findViewById(R.id.hour1);
        this.f4446o = (EditText) findViewById(R.id.min1);
        this.f4448p = (EditText) findViewById(R.id.sec1);
        this.f4443l0 = (Button) findViewById(R.id.pob1);
        this.f4456x = (EditText) findViewById(R.id.lnghr1);
        this.f4457y = (EditText) findViewById(R.id.lngmin1);
        this.f4458z = (EditText) findViewById(R.id.lathr1);
        this.f4404A = (EditText) findViewById(R.id.latmin1);
        this.f4405B = (EditText) findViewById(R.id.tzhr1);
        this.f4406C = (EditText) findViewById(R.id.tzmin1);
        this.f4407D = (EditText) findViewById(R.id.dsthr1);
        this.f4408E = (EditText) findViewById(R.id.dstmin1);
        this.f4420R = (CheckBox) findViewById(R.id.checkBox1);
        this.f4421T = (Spinner) findViewById(R.id.ln_spinner1);
        this.f4422U = (Spinner) findViewById(R.id.lt_spinner1);
        this.f4423V = (Spinner) findViewById(R.id.timeDiv);
        this.f4416N = (RadioButton) findViewById(R.id.radioMale1);
        this.f4417O = (RadioButton) findViewById(R.id.radioFemale1);
        this.f4434f.addTextChangedListener(new P(this, 1));
        this.g.addTextChangedListener(new P(this, 2));
        this.f4438i.addTextChangedListener(new P(this, 3));
        this.f4440j.addTextChangedListener(new P(this, 4));
        this.f4446o.addTextChangedListener(new P(this, 5));
        this.f4443l0.setOnClickListener(this);
        ((Button) findViewById(R.id.modify1)).setOnClickListener(this);
        ((Button) findViewById(R.id.open1)).setOnClickListener(this);
        this.f4449q = (EditText) findViewById(R.id.name2);
        this.f4450r = (EditText) findViewById(R.id.day2);
        this.f4451s = (EditText) findViewById(R.id.month2);
        this.f4452t = (EditText) findViewById(R.id.year2);
        this.f4453u = (EditText) findViewById(R.id.hour2);
        this.f4454v = (EditText) findViewById(R.id.min2);
        this.f4455w = (EditText) findViewById(R.id.sec2);
        this.f4444m0 = (Button) findViewById(R.id.pob2);
        this.F = (EditText) findViewById(R.id.lnghr2);
        this.f4409G = (EditText) findViewById(R.id.lngmin2);
        this.f4410H = (EditText) findViewById(R.id.lathr2);
        this.f4411I = (EditText) findViewById(R.id.latmin2);
        this.f4412J = (EditText) findViewById(R.id.tzhr2);
        this.f4413K = (EditText) findViewById(R.id.tzmin2);
        this.f4414L = (EditText) findViewById(R.id.dsthr2);
        this.f4415M = (EditText) findViewById(R.id.dstmin2);
        this.S = (CheckBox) findViewById(R.id.checkBox2);
        this.f4424W = (Spinner) findViewById(R.id.ln_spinner2);
        this.f4425X = (Spinner) findViewById(R.id.lt_spinner2);
        this.f4426Y = (Spinner) findViewById(R.id.timeDiv2);
        this.f4418P = (RadioButton) findViewById(R.id.radioMale2);
        this.f4419Q = (RadioButton) findViewById(R.id.radioFemale2);
        this.f4450r.addTextChangedListener(new P(this, 6));
        this.f4451s.addTextChangedListener(new P(this, 7));
        this.f4452t.addTextChangedListener(new P(this, 8));
        this.f4453u.addTextChangedListener(new P(this, 9));
        this.f4454v.addTextChangedListener(new P(this, 0));
        ((FloatingActionButton) findViewById(R.id.submit)).setOnClickListener(this);
        this.f4444m0.setOnClickListener(this);
        ((Button) findViewById(R.id.modify2)).setOnClickListener(this);
        ((Button) findViewById(R.id.open2)).setOnClickListener(this);
        ContentValues S2 = new m((Context) this).S();
        h(0, S2.getAsString("place"), S2.getAsDouble("longitude").doubleValue(), S2.getAsDouble("latitude").doubleValue(), S2.getAsDouble("gmt").doubleValue(), S2.getAsDouble("dst").doubleValue());
        h(1, S2.getAsString("place"), S2.getAsDouble("longitude").doubleValue(), S2.getAsDouble("latitude").doubleValue(), S2.getAsDouble("gmt").doubleValue(), S2.getAsDouble("dst").doubleValue());
    }

    public final boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.back, menu);
        return super.onCreateOptionsMenu(menu);
    }

    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != R.id.action_back) {
            return true;
        }
        super.onBackPressed();
        return true;
    }
}
