package com.guruvashishta.brahmaved;

import A.i;
import C0.m;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.content.FileProvider;
import com.google.common.primitives.Ints;
import f.C0325n;
import java.io.ByteArrayOutputStream;
import java.io.File;
import z.C0488f;

public class preferences extends C0325n implements View.OnClickListener {

    /* renamed from: i  reason: collision with root package name */
    public static final /* synthetic */ int f4550i = 0;

    /* renamed from: d  reason: collision with root package name */
    public m f4551d;

    /* renamed from: f  reason: collision with root package name */
    public Button f4552f;
    public String g;

    public final void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (i3 == -1 && i2 == 0) {
            this.f4552f.setText(intent.getStringExtra("place"));
            this.g = intent.getStringExtra("placeExtra");
        }
    }

    public final void onBackPressed() {
        super.onBackPressed();
    }

    /* JADX WARNING: Removed duplicated region for block: B:101:0x0307  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x01b5  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x01b7  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x01cc  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x01ce  */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x01e3  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x01e8  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x01fe  */
    /* JADX WARNING: Removed duplicated region for block: B:58:0x0200  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x0215  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x0217  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x022c  */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x022e  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x0243  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x0245  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x025a  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x025c  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x0278  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x02d7  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x02df  */
    /* JADX WARNING: Removed duplicated region for block: B:89:0x02e7  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x02ef  */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x02f7  */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x02ff  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onClick(android.view.View r12) {
        /*
            r11 = this;
            r0 = 2
            r1 = 2131297417(0x7f090489, float:1.8212778E38)
            r2 = 3
            r3 = 0
            r4 = 21
            r5 = 1
            int r12 = r12.getId()
            r6 = 2131296260(0x7f090004, float:1.8210432E38)
            if (r12 == r6) goto L_0x0412
            r6 = 2131297525(0x7f0904f5, float:1.8212997E38)
            if (r12 == r6) goto L_0x0019
            goto L_0x041c
        L_0x0019:
            C0.m r12 = r11.f4551d
            H0.c r12 = r12.R()
            android.widget.Button r6 = r11.f4552f
            java.lang.CharSequence r6 = r6.getText()
            java.lang.String r6 = r6.toString()
            r12.F = r6
            java.lang.String r6 = r11.g
            r12.f762G = r6
            r6 = 2131296414(0x7f09009e, float:1.8210744E38)
            android.view.View r6 = r11.findViewById(r6)
            android.widget.EditText r6 = (android.widget.EditText) r6
            C0.m r7 = r11.f4551d
            android.text.Editable r6 = r6.getText()
            java.lang.String r6 = r6.toString()
            java.lang.String r8 = "astrologer"
            r7.U0(r8, r6)
            r6 = 2131296412(0x7f09009c, float:1.821074E38)
            android.view.View r6 = r11.findViewById(r6)
            android.widget.EditText r6 = (android.widget.EditText) r6
            C0.m r7 = r11.f4551d
            android.text.Editable r6 = r6.getText()
            java.lang.String r6 = r6.toString()
            java.lang.String r8 = "astrologer1"
            r7.U0(r8, r6)
            r6 = 2131296413(0x7f09009d, float:1.8210742E38)
            android.view.View r6 = r11.findViewById(r6)
            android.widget.EditText r6 = (android.widget.EditText) r6
            C0.m r7 = r11.f4551d
            android.text.Editable r6 = r6.getText()
            java.lang.String r6 = r6.toString()
            java.lang.String r8 = "astrologer2"
            r7.U0(r8, r6)
            r6 = 2131297449(0x7f0904a9, float:1.8212843E38)
            android.view.View r6 = r11.findViewById(r6)
            android.widget.RadioGroup r6 = (android.widget.RadioGroup) r6
            r7 = 2131297442(0x7f0904a2, float:1.821283E38)
            r8 = 2131297437(0x7f09049d, float:1.8212819E38)
            r9 = 2131297431(0x7f090497, float:1.8212807E38)
            int[] r7 = new int[]{r8, r9, r7}
            r8 = r3
        L_0x008e:
            if (r8 >= r2) goto L_0x009d
            int r9 = r6.getCheckedRadioButtonId()
            r10 = r7[r8]
            if (r9 != r10) goto L_0x009b
            r12.f766d = r8
            goto L_0x009d
        L_0x009b:
            int r8 = r8 + r5
            goto L_0x008e
        L_0x009d:
            r6 = 2131297454(0x7f0904ae, float:1.8212853E38)
            android.view.View r6 = r11.findViewById(r6)
            android.widget.RadioGroup r6 = (android.widget.RadioGroup) r6
            r7 = 2131296733(0x7f0901dd, float:1.821139E38)
            r8 = 2131297626(0x7f09055a, float:1.8213202E38)
            r9 = 2131297381(0x7f090465, float:1.8212705E38)
            int[] r7 = new int[]{r8, r9, r7}
            r8 = r3
        L_0x00b4:
            if (r8 >= r2) goto L_0x00cf
            int r9 = r6.getCheckedRadioButtonId()
            r10 = r7[r8]
            if (r9 != r10) goto L_0x00cd
            r6 = 69
            r7 = 79
            r9 = 80
            int[] r6 = new int[]{r7, r9, r6}
            r6 = r6[r8]
            r12.f763a = r6
            goto L_0x00cf
        L_0x00cd:
            int r8 = r8 + r5
            goto L_0x00b4
        L_0x00cf:
            r6 = 2131297457(0x7f0904b1, float:1.821286E38)
            android.view.View r6 = r11.findViewById(r6)
            android.widget.RadioGroup r6 = (android.widget.RadioGroup) r6
            int[] r7 = new int[r4]
            r7 = {2131297430, 2131297416, 2131297434, 2131297436, 2131297420, 2131297418, 2131297435, 2131297441, 2131297422, 2131297427, 2131297443, 2131297415, 2131297421, 2131297438, 2131297439, 2131297417, 2131297428, 2131297424, 2131297423, 2131297425, 2131297429} // fill-array
            r8 = r3
        L_0x00de:
            if (r8 >= r4) goto L_0x00f4
            int r9 = r6.getCheckedRadioButtonId()
            r10 = r7[r8]
            if (r9 != r10) goto L_0x00f2
            int[] r4 = new int[r4]
            r4 = {1, 26, 29, 25, 0, 2, 3, 4, 5, 6, 7, 8, 15, 16, 255, 1, 300, 301, 302, 303, 304} // fill-array
            r4 = r4[r8]
            r12.f764b = r4
            goto L_0x00f4
        L_0x00f2:
            int r8 = r8 + r5
            goto L_0x00de
        L_0x00f4:
            int r4 = r6.getCheckedRadioButtonId()
            r6 = 0
            if (r4 != r1) goto L_0x0136
            r1 = 2131296390(0x7f090086, float:1.8210695E38)
            android.view.View r1 = r11.findViewById(r1)
            android.widget.Spinner r1 = (android.widget.Spinner) r1
            r4 = 2131296711(0x7f0901c7, float:1.8211346E38)
            android.view.View r4 = r11.findViewById(r4)
            android.widget.EditText r4 = (android.widget.EditText) r4
            android.text.Editable r4 = r4.getText()
            java.lang.String r4 = r4.toString()
            boolean r7 = r4.isEmpty()
            if (r7 == 0) goto L_0x011e
            r12.f760D = r6
            goto L_0x0128
        L_0x011e:
            java.lang.Float r4 = java.lang.Float.valueOf(r4)
            float r4 = r4.floatValue()
            r12.f760D = r4
        L_0x0128:
            int r1 = r1.getSelectedItemPosition()
            if (r1 != r5) goto L_0x0138
            float r1 = r12.f760D
            r4 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r1 = r1 * r4
            r12.f760D = r1
            goto L_0x0138
        L_0x0136:
            r12.f760D = r6
        L_0x0138:
            r1 = 2131297458(0x7f0904b2, float:1.8212861E38)
            android.view.View r1 = r11.findViewById(r1)
            android.widget.RadioGroup r1 = (android.widget.RadioGroup) r1
            android.content.res.Resources r4 = r11.getResources()
            android.util.DisplayMetrics r4 = r4.getDisplayMetrics()
            int r6 = r1.getCheckedRadioButtonId()
            r7 = 2131297419(0x7f09048b, float:1.8212782E38)
            if (r6 != r7) goto L_0x016d
            r12.f767e = r3
            java.util.Locale r0 = new java.util.Locale
            java.lang.String r1 = "en"
            r0.<init>(r1)
            java.util.Locale.setDefault(r0)
            android.content.res.Configuration r1 = new android.content.res.Configuration
            r1.<init>()
        L_0x0163:
            r1.locale = r0
            android.content.res.Resources r0 = r11.getResources()
            r0.updateConfiguration(r1, r4)
            goto L_0x01a3
        L_0x016d:
            int r6 = r1.getCheckedRadioButtonId()
            r7 = 2131297426(0x7f090492, float:1.8212797E38)
            if (r6 != r7) goto L_0x0188
            r12.f767e = r5
            java.util.Locale r0 = new java.util.Locale
            java.lang.String r1 = "kn"
            r0.<init>(r1)
            java.util.Locale.setDefault(r0)
            android.content.res.Configuration r1 = new android.content.res.Configuration
            r1.<init>()
            goto L_0x0163
        L_0x0188:
            int r1 = r1.getCheckedRadioButtonId()
            r6 = 2131297440(0x7f0904a0, float:1.8212825E38)
            if (r1 != r6) goto L_0x01a3
            r12.f767e = r0
            java.util.Locale r0 = new java.util.Locale
            java.lang.String r1 = "ta"
            r0.<init>(r1)
            java.util.Locale.setDefault(r0)
            android.content.res.Configuration r1 = new android.content.res.Configuration
            r1.<init>()
            goto L_0x0163
        L_0x01a3:
            r0 = 2131297459(0x7f0904b3, float:1.8212864E38)
            android.view.View r0 = r11.findViewById(r0)
            android.widget.RadioGroup r0 = (android.widget.RadioGroup) r0
            int r0 = r0.getCheckedRadioButtonId()
            r1 = 2131297433(0x7f090499, float:1.821281E38)
            if (r0 != r1) goto L_0x01b7
            r0 = r5
            goto L_0x01b8
        L_0x01b7:
            r0 = r3
        L_0x01b8:
            r12.g = r0
            r0 = 2131297460(0x7f0904b4, float:1.8212866E38)
            android.view.View r0 = r11.findViewById(r0)
            android.widget.RadioGroup r0 = (android.widget.RadioGroup) r0
            int r0 = r0.getCheckedRadioButtonId()
            r1 = 2131297002(0x7f0902ea, float:1.8211937E38)
            if (r0 != r1) goto L_0x01ce
            r0 = r5
            goto L_0x01cf
        L_0x01ce:
            r0 = r3
        L_0x01cf:
            r12.f781u = r0
            r0 = 2131297461(0x7f0904b5, float:1.8212868E38)
            android.view.View r0 = r11.findViewById(r0)
            android.widget.RadioGroup r0 = (android.widget.RadioGroup) r0
            int r0 = r0.getCheckedRadioButtonId()
            r1 = 2131297524(0x7f0904f4, float:1.8212995E38)
            if (r0 != r1) goto L_0x01e8
            r0 = 1135869952(0x43b40000, float:360.0)
        L_0x01e5:
            r12.f761E = r0
            goto L_0x01ec
        L_0x01e8:
            r0 = 1136041859(0x43b69f83, float:365.2462)
            goto L_0x01e5
        L_0x01ec:
            r0 = 2131297450(0x7f0904aa, float:1.8212845E38)
            android.view.View r0 = r11.findViewById(r0)
            android.widget.RadioGroup r0 = (android.widget.RadioGroup) r0
            int r0 = r0.getCheckedRadioButtonId()
            r1 = 2131297872(0x7f090650, float:1.8213701E38)
            if (r0 != r1) goto L_0x0200
            r0 = r5
            goto L_0x0201
        L_0x0200:
            r0 = r3
        L_0x0201:
            r12.f770i = r0
            r0 = 2131297451(0x7f0904ab, float:1.8212847E38)
            android.view.View r0 = r11.findViewById(r0)
            android.widget.RadioGroup r0 = (android.widget.RadioGroup) r0
            int r0 = r0.getCheckedRadioButtonId()
            r1 = 2131297942(0x7f090696, float:1.8213843E38)
            if (r0 != r1) goto L_0x0217
            r0 = r5
            goto L_0x0218
        L_0x0217:
            r0 = r3
        L_0x0218:
            r12.f772k = r0
            r0 = 2131297452(0x7f0904ac, float:1.821285E38)
            android.view.View r0 = r11.findViewById(r0)
            android.widget.RadioGroup r0 = (android.widget.RadioGroup) r0
            int r0 = r0.getCheckedRadioButtonId()
            r1 = 2131297566(0x7f09051e, float:1.821308E38)
            if (r0 != r1) goto L_0x022e
            r0 = r5
            goto L_0x022f
        L_0x022e:
            r0 = r3
        L_0x022f:
            r12.f774m = r0
            r0 = 2131297456(0x7f0904b0, float:1.8212857E38)
            android.view.View r0 = r11.findViewById(r0)
            android.widget.RadioGroup r0 = (android.widget.RadioGroup) r0
            int r0 = r0.getCheckedRadioButtonId()
            r1 = 2131297979(0x7f0906bb, float:1.8213918E38)
            if (r0 != r1) goto L_0x0245
            r0 = r5
            goto L_0x0246
        L_0x0245:
            r0 = r3
        L_0x0246:
            r12.f782v = r0
            r0 = 2131297453(0x7f0904ad, float:1.8212851E38)
            android.view.View r0 = r11.findViewById(r0)
            android.widget.RadioGroup r0 = (android.widget.RadioGroup) r0
            int r0 = r0.getCheckedRadioButtonId()
            r1 = 2131296321(0x7f090041, float:1.8210555E38)
            if (r0 != r1) goto L_0x025c
            r0 = r5
            goto L_0x025d
        L_0x025c:
            r0 = r3
        L_0x025d:
            r12.f775o = r0
            r0 = 2131297455(0x7f0904af, float:1.8212855E38)
            android.view.View r0 = r11.findViewById(r0)
            android.widget.RadioGroup r0 = (android.widget.RadioGroup) r0
            r1 = 2131297648(0x7f090570, float:1.8213247E38)
            r4 = 2131297650(0x7f090572, float:1.821325E38)
            r6 = 2131297649(0x7f090571, float:1.8213249E38)
            int[] r1 = new int[]{r4, r6, r1}
            r4 = r3
        L_0x0276:
            if (r4 >= r2) goto L_0x0284
            int r6 = r0.getCheckedRadioButtonId()
            r7 = r1[r4]
            if (r6 != r7) goto L_0x0282
            r12.f765c = r4
        L_0x0282:
            int r4 = r4 + r5
            goto L_0x0276
        L_0x0284:
            r0 = 2131297043(0x7f090313, float:1.821202E38)
            android.view.View r0 = r11.findViewById(r0)
            android.widget.CheckBox r0 = (android.widget.CheckBox) r0
            r1 = 2131297194(0x7f0903aa, float:1.8212326E38)
            android.view.View r1 = r11.findViewById(r1)
            android.widget.CheckBox r1 = (android.widget.CheckBox) r1
            r2 = 2131296705(0x7f0901c1, float:1.8211334E38)
            android.view.View r2 = r11.findViewById(r2)
            android.widget.CheckBox r2 = (android.widget.CheckBox) r2
            r4 = 2131296704(0x7f0901c0, float:1.8211332E38)
            android.view.View r4 = r11.findViewById(r4)
            android.widget.CheckBox r4 = (android.widget.CheckBox) r4
            r6 = 2131297622(0x7f090556, float:1.8213194E38)
            android.view.View r6 = r11.findViewById(r6)
            android.widget.CheckBox r6 = (android.widget.CheckBox) r6
            r7 = 2131297195(0x7f0903ab, float:1.8212328E38)
            android.view.View r7 = r11.findViewById(r7)
            android.widget.CheckBox r7 = (android.widget.CheckBox) r7
            r8 = 2131297383(0x7f090467, float:1.821271E38)
            android.view.View r8 = r11.findViewById(r8)
            android.widget.CheckBox r8 = (android.widget.CheckBox) r8
            r12.f783w = r3
            r12.f784x = r3
            r12.f786z = r3
            r12.f785y = r3
            r12.f757A = r3
            r12.f758B = r3
            r12.f759C = r3
            boolean r0 = r0.isChecked()
            if (r0 == 0) goto L_0x02d9
            r12.f783w = r5
        L_0x02d9:
            boolean r0 = r1.isChecked()
            if (r0 == 0) goto L_0x02e1
            r12.f784x = r5
        L_0x02e1:
            boolean r0 = r2.isChecked()
            if (r0 == 0) goto L_0x02e9
            r12.f786z = r5
        L_0x02e9:
            boolean r0 = r4.isChecked()
            if (r0 == 0) goto L_0x02f1
            r12.f785y = r5
        L_0x02f1:
            boolean r0 = r6.isChecked()
            if (r0 == 0) goto L_0x02f9
            r12.f757A = r5
        L_0x02f9:
            boolean r0 = r7.isChecked()
            if (r0 == 0) goto L_0x0301
            r12.f759C = r5
        L_0x0301:
            boolean r0 = r8.isChecked()
            if (r0 == 0) goto L_0x0309
            r12.f758B = r5
        L_0x0309:
            C0.m r0 = r11.f4551d
            java.lang.Object r1 = r0.f145b
            H0.b r1 = (H0.C0003b) r1
            java.util.Objects.requireNonNull(r1)
            java.lang.String r1 = "astrology.guruvashishta.JaigurusJyothitam"
            java.lang.Object r0 = r0.f146c
            android.content.Context r0 = (android.content.Context) r0
            android.content.SharedPreferences r0 = r0.getSharedPreferences(r1, r3)
            android.content.SharedPreferences$Editor r0 = r0.edit()
            boolean r1 = r12.f769h
            java.lang.String r2 = "PreferencesSIDEREAL"
            r0.putBoolean(r2, r1)
            java.lang.String r1 = "PreferencesNODES"
            boolean r2 = r12.f770i
            r0.putBoolean(r1, r2)
            java.lang.String r1 = "PreferencesYOGI"
            boolean r2 = r12.f782v
            r0.putBoolean(r1, r2)
            java.lang.String r1 = "PreferencesMOON_PROGRESSION"
            boolean r2 = r12.f784x
            r0.putBoolean(r1, r2)
            java.lang.String r1 = "PreferencesLAGNA_PROGRESSION"
            boolean r2 = r12.f783w
            r0.putBoolean(r1, r2)
            java.lang.String r1 = "PreferencesCSSLord"
            boolean r2 = r12.f786z
            r0.putBoolean(r1, r2)
            java.lang.String r1 = "PreferencesMOON_PRG_CUS"
            boolean r2 = r12.f759C
            r0.putBoolean(r1, r2)
            java.lang.String r1 = "PreferencesCStarLord"
            boolean r2 = r12.f785y
            r0.putBoolean(r1, r2)
            java.lang.String r1 = "PreferencesSrcPlanet"
            boolean r2 = r12.f757A
            r0.putBoolean(r1, r2)
            java.lang.String r1 = "PreferencesPlanetPosExtLinks"
            boolean r2 = r12.f758B
            r0.putBoolean(r1, r2)
            java.lang.String r1 = "PreferencesplanetsTruePosition"
            boolean r2 = r12.f771j
            r0.putBoolean(r1, r2)
            java.lang.String r1 = "PreferencesscreenON"
            boolean r2 = r12.g
            r0.putBoolean(r1, r2)
            java.lang.String r1 = "PreferencesIS_VARAHAMIHIRA_ASHTAKAVARGA"
            boolean r2 = r12.f772k
            r0.putBoolean(r1, r2)
            java.lang.String r1 = "PreferencesThithLordBySanjaRath"
            boolean r2 = r12.f773l
            r0.putBoolean(r1, r2)
            java.lang.String r1 = "PreferencesPARASHARA_SHADBALA"
            boolean r2 = r12.f774m
            r0.putBoolean(r1, r2)
            java.lang.String r1 = "PreferencesVIMSHOPAKA_PLANET_REL_SPECIFIC_TO_DIV"
            boolean r2 = r12.n
            r0.putBoolean(r1, r2)
            java.lang.String r1 = "PreferencesYOGI_AVAYOGI_DIV_SPECIFIC"
            boolean r2 = r12.f775o
            r0.putBoolean(r1, r2)
            java.lang.String r1 = "PreferencesJAIMINI_ARUDA_EXCEPTION"
            boolean r2 = r12.f776p
            r0.putBoolean(r1, r2)
            java.lang.String r1 = "PreferencesAMSHA_ADHIKANAAM"
            boolean r2 = r12.f777q
            r0.putBoolean(r1, r2)
            java.lang.String r1 = "PreferencesMESHA_IS_KSHATRIYA"
            boolean r2 = r12.f778r
            r0.putBoolean(r1, r2)
            java.lang.String r1 = "PreferencesSUN_Aruda"
            boolean r2 = r12.f779s
            r0.putBoolean(r1, r2)
            java.lang.String r1 = "PreferencesMOON_Aruda"
            boolean r2 = r12.f780t
            r0.putBoolean(r1, r2)
            java.lang.String r1 = "Preferences24_HRS_HORA"
            boolean r2 = r12.f781u
            r0.putBoolean(r1, r2)
            java.lang.String r1 = "Preferencespaddati"
            int r2 = r12.f763a
            r0.putInt(r1, r2)
            java.lang.String r1 = "Preferencesayanamsa"
            int r2 = r12.f764b
            r0.putInt(r1, r2)
            java.lang.String r1 = "PreferencesayanaChoice"
            int r2 = r12.f768f
            r0.putInt(r1, r2)
            java.lang.String r1 = "PreferencesSUNRISE"
            int r2 = r12.f765c
            r0.putInt(r1, r2)
            java.lang.String r1 = "PreferencesLANGUAGE"
            int r2 = r12.f767e
            r0.putInt(r1, r2)
            java.lang.String r1 = "PreferencesCHART_STYLE"
            int r2 = r12.f766d
            r0.putInt(r1, r2)
            java.lang.String r1 = "PreferencescustomAyanaValue"
            float r2 = r12.f760D
            r0.putFloat(r1, r2)
            java.lang.String r1 = "PreferencesdaysInYear"
            float r2 = r12.f761E
            r0.putFloat(r1, r2)
            java.lang.String r1 = "PreferencesDefaultPlace"
            java.lang.String r2 = r12.F
            r0.putString(r1, r2)
            java.lang.String r1 = "PreferencesplaceExtra"
            java.lang.String r12 = r12.f762G
            r0.putString(r1, r12)
            r0.apply()
            r12 = -1
            r11.setResult(r12)
            r11.finish()
            goto L_0x041c
        L_0x0412:
            android.content.Intent r12 = new android.content.Intent
            java.lang.Class<com.guruvashishta.brahmaved.searchPlace> r0 = com.guruvashishta.brahmaved.searchPlace.class
            r12.<init>(r11, r0)
            r11.startActivityForResult(r12, r3)
        L_0x041c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.guruvashishta.brahmaved.preferences.onClick(android.view.View):void");
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onCreate(android.os.Bundle r14) {
        /*
            r13 = this;
            r0 = 2
            r1 = 2131297417(0x7f090489, float:1.8212778E38)
            r2 = 18
            super.onCreate(r14)
            r14 = 2131493012(0x7f0c0094, float:1.8609492E38)
            r13.setContentView((int) r14)
            r14 = 2131297366(0x7f090456, float:1.8212675E38)
            android.view.View r14 = r13.findViewById(r14)
            androidx.coordinatorlayout.widget.CoordinatorLayout r14 = (androidx.coordinatorlayout.widget.CoordinatorLayout) r14
            H0.a r3 = new H0.a
            r3.<init>(r2)
            java.util.WeakHashMap r4 = androidx.core.view.C0144b0.f2916a
            androidx.core.view.O.u(r14, r3)
            android.view.Window r14 = r13.getWindow()
            android.view.Window r3 = r13.getWindow()
            android.view.View r3 = r3.getDecorView()
            androidx.core.view.P0 r4 = new androidx.core.view.P0
            r4.<init>(r14, r3)
            r14 = 7
            r4.b(r14)
            r3 = 1
            r4.a(r3)
            C0.m r4 = new C0.m
            r4.<init>((android.content.Context) r13)
            r13.f4551d = r4
            java.lang.String r5 = "screenON"
            boolean r4 = r4.Q(r5)
            r5 = 128(0x80, float:1.794E-43)
            if (r4 == 0) goto L_0x0054
            android.view.Window r4 = r13.getWindow()
            r4.addFlags(r5)
            goto L_0x005b
        L_0x0054:
            android.view.Window r4 = r13.getWindow()
            r4.clearFlags(r5)
        L_0x005b:
            r4 = 2131296260(0x7f090004, float:1.8210432E38)
            android.view.View r4 = r13.findViewById(r4)
            android.widget.Button r4 = (android.widget.Button) r4
            r13.f4552f = r4
            r4 = 2131297525(0x7f0904f5, float:1.8212997E38)
            android.view.View r4 = r13.findViewById(r4)
            com.google.android.material.floatingactionbutton.FloatingActionButton r4 = (com.google.android.material.floatingactionbutton.FloatingActionButton) r4
            android.widget.Button r5 = r13.f4552f
            r5.setOnClickListener(r13)
            r4.setOnClickListener(r13)
            android.view.View r4 = r13.findViewById(r1)
            android.widget.RadioButton r4 = (android.widget.RadioButton) r4
            H0.i0 r5 = new H0.i0
            r5.<init>(r13, r0)
            r4.setOnCheckedChangeListener(r5)
            C0.m r4 = r13.f4551d
            H0.c r4 = r4.R()
            android.widget.Button r5 = r13.f4552f
            java.lang.String r6 = r4.F
            r5.setText(r6)
            r5 = 2131296414(0x7f09009e, float:1.8210744E38)
            android.view.View r5 = r13.findViewById(r5)
            android.widget.EditText r5 = (android.widget.EditText) r5
            C0.m r6 = r13.f4551d
            java.lang.String r7 = "astrologer"
            java.lang.String r6 = r6.m0(r7)
            r5.setText(r6)
            r5 = 2131296412(0x7f09009c, float:1.821074E38)
            android.view.View r5 = r13.findViewById(r5)
            android.widget.EditText r5 = (android.widget.EditText) r5
            C0.m r6 = r13.f4551d
            java.lang.String r7 = "astrologer1"
            java.lang.String r6 = r6.m0(r7)
            r5.setText(r6)
            r5 = 2131296413(0x7f09009d, float:1.8210742E38)
            android.view.View r5 = r13.findViewById(r5)
            android.widget.EditText r5 = (android.widget.EditText) r5
            C0.m r6 = r13.f4551d
            java.lang.String r7 = "astrologer2"
            java.lang.String r6 = r6.m0(r7)
            r5.setText(r6)
            r5 = 2131297449(0x7f0904a9, float:1.8212843E38)
            android.view.View r5 = r13.findViewById(r5)
            android.widget.RadioGroup r5 = (android.widget.RadioGroup) r5
            r6 = 2131297442(0x7f0904a2, float:1.821283E38)
            r7 = 2131297437(0x7f09049d, float:1.8212819E38)
            r8 = 2131297431(0x7f090497, float:1.8212807E38)
            int[] r6 = new int[]{r7, r8, r6}
            int r7 = r4.f766d
            r6 = r6[r7]
            r5.check(r6)
            r5 = 2131297454(0x7f0904ae, float:1.8212853E38)
            android.view.View r5 = r13.findViewById(r5)
            android.widget.RadioGroup r5 = (android.widget.RadioGroup) r5
            int r6 = r4.f763a
            r7 = 79
            if (r6 != r7) goto L_0x0101
            r6 = 2131297626(0x7f09055a, float:1.8213202E38)
        L_0x00fd:
            r5.check(r6)
            goto L_0x010d
        L_0x0101:
            r7 = 80
            if (r6 != r7) goto L_0x0109
            r6 = 2131297381(0x7f090465, float:1.8212705E38)
            goto L_0x00fd
        L_0x0109:
            r6 = 2131296733(0x7f0901dd, float:1.821139E38)
            goto L_0x00fd
        L_0x010d:
            r5 = 2131297457(0x7f0904b1, float:1.821286E38)
            android.view.View r5 = r13.findViewById(r5)
            android.widget.RadioGroup r5 = (android.widget.RadioGroup) r5
            r6 = 21
            int[] r6 = new int[r6]
            r6 = {2131297430, 2131297416, 2131297434, 2131297436, 2131297420, 2131297418, 2131297435, 2131297441, 2131297422, 2131297427, 2131297443, 2131297415, 2131297421, 2131297438, 2131297439, 2131297417, 2131297428, 2131297424, 2131297423, 2131297425, 2131297429} // fill-array
            int r7 = r4.f764b
            r8 = 15
            r9 = 0
            r10 = 0
            if (r7 == r8) goto L_0x0177
            r11 = 16
            if (r7 == r11) goto L_0x0174
            r12 = 25
            if (r7 == r12) goto L_0x0172
            r12 = 26
            if (r7 == r12) goto L_0x0170
            r12 = 29
            if (r7 == r12) goto L_0x0179
            r0 = 255(0xff, float:3.57E-43)
            if (r7 == r0) goto L_0x016d
            switch(r7) {
                case 0: goto L_0x016b;
                case 1: goto L_0x015f;
                case 2: goto L_0x015d;
                case 3: goto L_0x015b;
                case 4: goto L_0x0159;
                case 5: goto L_0x0156;
                case 6: goto L_0x0153;
                case 7: goto L_0x0150;
                case 8: goto L_0x014d;
                default: goto L_0x013c;
            }
        L_0x013c:
            switch(r7) {
                case 300: goto L_0x014b;
                case 301: goto L_0x0148;
                case 302: goto L_0x0146;
                case 303: goto L_0x0143;
                case 304: goto L_0x0140;
                default: goto L_0x013f;
            }
        L_0x013f:
            goto L_0x0165
        L_0x0140:
            r0 = 20
            goto L_0x0179
        L_0x0143:
            r0 = 19
            goto L_0x0179
        L_0x0146:
            r0 = r2
            goto L_0x0179
        L_0x0148:
            r0 = 17
            goto L_0x0179
        L_0x014b:
            r0 = r11
            goto L_0x0179
        L_0x014d:
            r0 = 11
            goto L_0x0179
        L_0x0150:
            r0 = 10
            goto L_0x0179
        L_0x0153:
            r0 = 9
            goto L_0x0179
        L_0x0156:
            r0 = 8
            goto L_0x0179
        L_0x0159:
            r0 = r14
            goto L_0x0179
        L_0x015b:
            r0 = 6
            goto L_0x0179
        L_0x015d:
            r0 = 5
            goto L_0x0179
        L_0x015f:
            float r14 = r4.f760D
            int r14 = (r14 > r9 ? 1 : (r14 == r9 ? 0 : -1))
            if (r14 != 0) goto L_0x0167
        L_0x0165:
            r0 = r10
            goto L_0x0179
        L_0x0167:
            if (r14 == 0) goto L_0x0165
            r0 = r8
            goto L_0x0179
        L_0x016b:
            r0 = 4
            goto L_0x0179
        L_0x016d:
            r0 = 14
            goto L_0x0179
        L_0x0170:
            r0 = r3
            goto L_0x0179
        L_0x0172:
            r0 = 3
            goto L_0x0179
        L_0x0174:
            r0 = 13
            goto L_0x0179
        L_0x0177:
            r0 = 12
        L_0x0179:
            r14 = r6[r0]
            r5.check(r14)
            r14 = r6[r0]
            if (r14 != r1) goto L_0x01ad
            r14 = 2131296390(0x7f090086, float:1.8210695E38)
            android.view.View r14 = r13.findViewById(r14)
            android.widget.Spinner r14 = (android.widget.Spinner) r14
            r0 = 2131296711(0x7f0901c7, float:1.8211346E38)
            android.view.View r0 = r13.findViewById(r0)
            android.widget.EditText r0 = (android.widget.EditText) r0
            float r1 = r4.f760D
            float r1 = java.lang.Math.abs(r1)
            java.lang.String r1 = java.lang.String.valueOf(r1)
            r0.setText(r1)
            r14.setSelection(r10)
            float r0 = r4.f760D
            int r0 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
            if (r0 >= 0) goto L_0x01ad
            r14.setSelection(r3)
        L_0x01ad:
            r14 = 2131297458(0x7f0904b2, float:1.8212861E38)
            android.view.View r14 = r13.findViewById(r14)
            android.widget.RadioGroup r14 = (android.widget.RadioGroup) r14
            r0 = 2131297440(0x7f0904a0, float:1.8212825E38)
            r1 = 2131297419(0x7f09048b, float:1.8212782E38)
            r2 = 2131297426(0x7f090492, float:1.8212797E38)
            int[] r0 = new int[]{r1, r2, r0}
            int r1 = r4.f767e
            r0 = r0[r1]
            r14.check(r0)
            r14 = 2131297459(0x7f0904b3, float:1.8212864E38)
            android.view.View r14 = r13.findViewById(r14)
            android.widget.RadioGroup r14 = (android.widget.RadioGroup) r14
            boolean r0 = r4.g
            if (r0 == 0) goto L_0x01de
            r0 = 2131297433(0x7f090499, float:1.821281E38)
        L_0x01da:
            r14.check(r0)
            goto L_0x01e2
        L_0x01de:
            r0 = 2131297432(0x7f090498, float:1.8212809E38)
            goto L_0x01da
        L_0x01e2:
            r14 = 2131297460(0x7f0904b4, float:1.8212866E38)
            android.view.View r14 = r13.findViewById(r14)
            android.widget.RadioGroup r14 = (android.widget.RadioGroup) r14
            boolean r0 = r4.f781u
            if (r0 == 0) goto L_0x01f6
            r0 = 2131297002(0x7f0902ea, float:1.8211937E38)
        L_0x01f2:
            r14.check(r0)
            goto L_0x01fa
        L_0x01f6:
            r0 = 2131297003(0x7f0902eb, float:1.8211939E38)
            goto L_0x01f2
        L_0x01fa:
            r14 = 2131297461(0x7f0904b5, float:1.8212868E38)
            android.view.View r14 = r13.findViewById(r14)
            android.widget.RadioGroup r14 = (android.widget.RadioGroup) r14
            float r0 = r4.f761E
            r1 = 1135869952(0x43b40000, float:360.0)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 != 0) goto L_0x0212
            r0 = 2131297524(0x7f0904f4, float:1.8212995E38)
        L_0x020e:
            r14.check(r0)
            goto L_0x0216
        L_0x0212:
            r0 = 2131297598(0x7f09053e, float:1.8213145E38)
            goto L_0x020e
        L_0x0216:
            r14 = 2131297450(0x7f0904aa, float:1.8212845E38)
            android.view.View r14 = r13.findViewById(r14)
            android.widget.RadioGroup r14 = (android.widget.RadioGroup) r14
            boolean r0 = r4.f770i
            if (r0 == 0) goto L_0x022a
            r0 = 2131297872(0x7f090650, float:1.8213701E38)
        L_0x0226:
            r14.check(r0)
            goto L_0x022e
        L_0x022a:
            r0 = 2131297871(0x7f09064f, float:1.82137E38)
            goto L_0x0226
        L_0x022e:
            r14 = 2131297451(0x7f0904ab, float:1.8212847E38)
            android.view.View r14 = r13.findViewById(r14)
            android.widget.RadioGroup r14 = (android.widget.RadioGroup) r14
            boolean r0 = r4.f772k
            if (r0 == 0) goto L_0x0242
            r0 = 2131297942(0x7f090696, float:1.8213843E38)
        L_0x023e:
            r14.check(r0)
            goto L_0x0246
        L_0x0242:
            r0 = 2131297371(0x7f09045b, float:1.8212685E38)
            goto L_0x023e
        L_0x0246:
            r14 = 2131297452(0x7f0904ac, float:1.821285E38)
            android.view.View r14 = r13.findViewById(r14)
            android.widget.RadioGroup r14 = (android.widget.RadioGroup) r14
            boolean r0 = r4.f774m
            if (r0 == 0) goto L_0x025a
            r0 = 2131297566(0x7f09051e, float:1.821308E38)
        L_0x0256:
            r14.check(r0)
            goto L_0x025e
        L_0x025a:
            r0 = 2131297567(0x7f09051f, float:1.8213083E38)
            goto L_0x0256
        L_0x025e:
            r14 = 2131297456(0x7f0904b0, float:1.8212857E38)
            android.view.View r14 = r13.findViewById(r14)
            android.widget.RadioGroup r14 = (android.widget.RadioGroup) r14
            boolean r0 = r4.f782v
            if (r0 == 0) goto L_0x0272
            r0 = 2131297979(0x7f0906bb, float:1.8213918E38)
        L_0x026e:
            r14.check(r0)
            goto L_0x0276
        L_0x0272:
            r0 = 2131297978(0x7f0906ba, float:1.8213916E38)
            goto L_0x026e
        L_0x0276:
            r14 = 2131297453(0x7f0904ad, float:1.8212851E38)
            android.view.View r14 = r13.findViewById(r14)
            android.widget.RadioGroup r14 = (android.widget.RadioGroup) r14
            boolean r0 = r4.f775o
            if (r0 == 0) goto L_0x028a
            r0 = 2131296321(0x7f090041, float:1.8210555E38)
        L_0x0286:
            r14.check(r0)
            goto L_0x028e
        L_0x028a:
            r0 = 2131296320(0x7f090040, float:1.8210553E38)
            goto L_0x0286
        L_0x028e:
            r14 = 2131297455(0x7f0904af, float:1.8212855E38)
            android.view.View r14 = r13.findViewById(r14)
            android.widget.RadioGroup r14 = (android.widget.RadioGroup) r14
            r0 = 2131297648(0x7f090570, float:1.8213247E38)
            r1 = 2131297650(0x7f090572, float:1.821325E38)
            r2 = 2131297649(0x7f090571, float:1.8213249E38)
            int[] r0 = new int[]{r1, r2, r0}
            int r1 = r4.f765c
            r0 = r0[r1]
            r14.check(r0)
            boolean r14 = r4.f784x
            if (r14 == 0) goto L_0x02bb
            r14 = 2131297194(0x7f0903aa, float:1.8212326E38)
            android.view.View r14 = r13.findViewById(r14)
            android.widget.CheckBox r14 = (android.widget.CheckBox) r14
            r14.setChecked(r3)
        L_0x02bb:
            boolean r14 = r4.f783w
            if (r14 == 0) goto L_0x02cb
            r14 = 2131297043(0x7f090313, float:1.821202E38)
            android.view.View r14 = r13.findViewById(r14)
            android.widget.CheckBox r14 = (android.widget.CheckBox) r14
            r14.setChecked(r3)
        L_0x02cb:
            boolean r14 = r4.f786z
            if (r14 == 0) goto L_0x02db
            r14 = 2131296705(0x7f0901c1, float:1.8211334E38)
            android.view.View r14 = r13.findViewById(r14)
            android.widget.CheckBox r14 = (android.widget.CheckBox) r14
            r14.setChecked(r3)
        L_0x02db:
            boolean r14 = r4.f785y
            if (r14 == 0) goto L_0x02eb
            r14 = 2131296704(0x7f0901c0, float:1.8211332E38)
            android.view.View r14 = r13.findViewById(r14)
            android.widget.CheckBox r14 = (android.widget.CheckBox) r14
            r14.setChecked(r3)
        L_0x02eb:
            boolean r14 = r4.f757A
            if (r14 == 0) goto L_0x02fb
            r14 = 2131297622(0x7f090556, float:1.8213194E38)
            android.view.View r14 = r13.findViewById(r14)
            android.widget.CheckBox r14 = (android.widget.CheckBox) r14
            r14.setChecked(r3)
        L_0x02fb:
            boolean r14 = r4.f758B
            if (r14 == 0) goto L_0x030b
            r14 = 2131297383(0x7f090467, float:1.821271E38)
            android.view.View r14 = r13.findViewById(r14)
            android.widget.CheckBox r14 = (android.widget.CheckBox) r14
            r14.setChecked(r3)
        L_0x030b:
            boolean r14 = r4.f759C
            if (r14 == 0) goto L_0x031b
            r14 = 2131297195(0x7f0903ab, float:1.8212328E38)
            android.view.View r14 = r13.findViewById(r14)
            android.widget.CheckBox r14 = (android.widget.CheckBox) r14
            r14.setChecked(r3)
        L_0x031b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.guruvashishta.brahmaved.preferences.onCreate(android.os.Bundle):void");
    }

    public final boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.back, menu);
        return super.onCreateOptionsMenu(menu);
    }

    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        String str;
        if (menuItem.getItemId() == R.id.action_back) {
            super.onBackPressed();
        } else if (menuItem.getItemId() == R.id.screenShot) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) findViewById(R.id.parent);
            coordinatorLayout.measure(0, 0);
            Drawable background = getWindow().getDecorView().getBackground();
            m mVar = this.f4551d;
            Context context = (Context) mVar.f146c;
            try {
                if (i.checkSelfPermission(this, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                    C0488f.a(this, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 0);
                }
                int height = coordinatorLayout.getHeight();
                int width = coordinatorLayout.getWidth();
                coordinatorLayout.measure(View.MeasureSpec.makeMeasureSpec(width, Ints.MAX_POWER_OF_TWO), 0);
                if (height > coordinatorLayout.getMeasuredHeight()) {
                    coordinatorLayout.measure(View.MeasureSpec.makeMeasureSpec(width, Ints.MAX_POWER_OF_TWO), View.MeasureSpec.makeMeasureSpec(height, Ints.MAX_POWER_OF_TWO));
                }
                Bitmap createBitmap = Bitmap.createBitmap(coordinatorLayout.getMeasuredWidth(), coordinatorLayout.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                coordinatorLayout.layout(0, 0, coordinatorLayout.getMeasuredWidth(), coordinatorLayout.getMeasuredHeight());
                background.setBounds(0, 0, coordinatorLayout.getMeasuredWidth(), coordinatorLayout.getMeasuredHeight());
                Canvas canvas = new Canvas(createBitmap);
                background.draw(canvas);
                coordinatorLayout.draw(canvas);
                createBitmap.compress(Bitmap.CompressFormat.JPEG, 50, new ByteArrayOutputStream());
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("image/jpeg");
                File P02 = mVar.P0(createBitmap);
                if (P02 != null) {
                    intent.setClipData(ClipData.newRawUri("", FileProvider.d(context, P02)));
                    intent.addFlags(3);
                    intent.putExtra("android.intent.extra.STREAM", FileProvider.d(context, P02));
                    context.startActivity(Intent.createChooser(intent, "Sharing Options:"));
                } else {
                    Toast.makeText(context, "Could not create screen shot", 1).show();
                }
            } catch (OutOfMemoryError unused) {
                str = "Not sufficient Memory available, hence cannot continue";
                Toast.makeText(context, str, 1).show();
                return true;
            } catch (Exception e2) {
                str = "Could not create screen shot " + e2.toString();
                Toast.makeText(context, str, 1).show();
                return true;
            }
        }
        return true;
    }
}
