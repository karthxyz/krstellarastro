package com.guruvashishta.brahmaved;

import A.a;
import C.j;
import C0.m;
import H0.B;
import H0.C;
import H0.C0000a;
import H0.D;
import H0.E;
import H0.F;
import I0.l;
import android.content.ContentValues;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.view.C0144b0;
import androidx.core.view.M0;
import androidx.core.view.O;
import androidx.core.view.O0;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import f.C0321j;
import f.C0325n;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.Random;
import java.util.WeakHashMap;

public class GetDetails extends C0325n implements View.OnClickListener {

    /* renamed from: b0  reason: collision with root package name */
    public static final /* synthetic */ int f4358b0 = 0;

    /* renamed from: A  reason: collision with root package name */
    public RadioButton f4359A;

    /* renamed from: B  reason: collision with root package name */
    public TextView f4360B;

    /* renamed from: C  reason: collision with root package name */
    public TextView f4361C;

    /* renamed from: D  reason: collision with root package name */
    public TextView f4362D;

    /* renamed from: E  reason: collision with root package name */
    public CheckBox f4363E;
    public Spinner F;

    /* renamed from: G  reason: collision with root package name */
    public Spinner f4364G;

    /* renamed from: H  reason: collision with root package name */
    public Spinner f4365H;

    /* renamed from: I  reason: collision with root package name */
    public double f4366I;

    /* renamed from: J  reason: collision with root package name */
    public double f4367J;

    /* renamed from: K  reason: collision with root package name */
    public double f4368K;

    /* renamed from: L  reason: collision with root package name */
    public double f4369L;

    /* renamed from: M  reason: collision with root package name */
    public int f4370M;

    /* renamed from: N  reason: collision with root package name */
    public int f4371N;

    /* renamed from: O  reason: collision with root package name */
    public int f4372O;

    /* renamed from: P  reason: collision with root package name */
    public int f4373P;

    /* renamed from: Q  reason: collision with root package name */
    public int f4374Q;

    /* renamed from: R  reason: collision with root package name */
    public int f4375R;
    public Button S;

    /* renamed from: T  reason: collision with root package name */
    public String f4376T;

    /* renamed from: U  reason: collision with root package name */
    public String f4377U;

    /* renamed from: V  reason: collision with root package name */
    public String f4378V = null;

    /* renamed from: W  reason: collision with root package name */
    public boolean f4379W = false;

    /* renamed from: X  reason: collision with root package name */
    public ArrayList f4380X;

    /* renamed from: Y  reason: collision with root package name */
    public View f4381Y;

    /* renamed from: Z  reason: collision with root package name */
    public m f4382Z;

    /* renamed from: a0  reason: collision with root package name */
    public ArrayList f4383a0;

    /* renamed from: d  reason: collision with root package name */
    public EditText f4384d;

    /* renamed from: f  reason: collision with root package name */
    public EditText f4385f;
    public EditText g;

    /* renamed from: i  reason: collision with root package name */
    public EditText f4386i;

    /* renamed from: j  reason: collision with root package name */
    public EditText f4387j;

    /* renamed from: o  reason: collision with root package name */
    public EditText f4388o;

    /* renamed from: p  reason: collision with root package name */
    public EditText f4389p;

    /* renamed from: q  reason: collision with root package name */
    public EditText f4390q;

    /* renamed from: r  reason: collision with root package name */
    public EditText f4391r;

    /* renamed from: s  reason: collision with root package name */
    public EditText f4392s;

    /* renamed from: t  reason: collision with root package name */
    public EditText f4393t;

    /* renamed from: u  reason: collision with root package name */
    public EditText f4394u;

    /* renamed from: v  reason: collision with root package name */
    public EditText f4395v;

    /* renamed from: w  reason: collision with root package name */
    public EditText f4396w;

    /* renamed from: x  reason: collision with root package name */
    public EditText f4397x;

    /* renamed from: y  reason: collision with root package name */
    public EditText f4398y;

    /* renamed from: z  reason: collision with root package name */
    public RadioButton f4399z;

    public static double h(String str) {
        if (str == null || str.trim().isEmpty()) {
            return 0.0d;
        }
        return Double.parseDouble(str);
    }

    /* JADX WARNING: type inference failed for: r6v1, types: [H0.F, java.lang.Object] */
    public final ArrayList f() {
        String str;
        this.f4383a0 = new ArrayList();
        ArrayList W2 = this.f4382Z.W();
        if (W2 == null) {
            return null;
        }
        Iterator it = W2.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            String str2 = (String) it.next();
            try {
                ContentValues M02 = this.f4382Z.M0(str2);
                ? obj = new Object();
                obj.f408m = -1;
                obj.f398b = M02.getAsString("name");
                obj.g = M02.getAsInteger("day").intValue();
                obj.f403h = M02.getAsInteger("month").intValue();
                obj.f404i = M02.getAsInteger("year").intValue();
                obj.f405j = M02.getAsInteger("hour").intValue();
                obj.f406k = M02.getAsInteger("minute").intValue();
                obj.f407l = M02.getAsInteger("second").intValue();
                obj.f402f = M02.getAsString("placeofbirth");
                obj.f401e = M02.getAsString("gender");
                obj.n = M02.getAsDouble("longitude").doubleValue();
                obj.f409o = M02.getAsDouble("latitude").doubleValue();
                obj.f410p = M02.getAsDouble("gmt").doubleValue();
                obj.f411q = M02.getAsDouble("dst").doubleValue();
                if (M02.containsKey("prashna")) {
                    obj.f408m = M02.getAsInteger("prashna").intValue();
                }
                if (M02.containsKey("notes")) {
                    str = M02.getAsString("notes");
                } else {
                    str = "";
                }
                obj.f400d = str;
                obj.f399c = str2;
                int i3 = i2 + 1;
                try {
                    obj.f397a = i2;
                    this.f4383a0.add(obj);
                    i2 = i3;
                } catch (Exception e2) {
                    int i4 = i3;
                    e = e2;
                    i2 = i4;
                    Toast.makeText(this, "stacktrace: \n" + e.getStackTrace().toString(), 1).show();
                }
            } catch (Exception e3) {
                e = e3;
                Toast.makeText(this, "stacktrace: \n" + e.getStackTrace().toString(), 1).show();
            }
        }
        ArrayList arrayList = this.f4383a0;
        if (arrayList != null) {
            Collections.sort(arrayList, new D(0));
        }
        return this.f4383a0;
    }

    public final void g() {
        ContentValues S2 = new m((Context) this).S();
        i(S2.getAsString("place"), S2.getAsDouble("longitude").doubleValue(), S2.getAsDouble("latitude").doubleValue(), S2.getAsDouble("gmt").doubleValue(), S2.getAsDouble("dst").doubleValue());
    }

    public final void i(String str, double d2, double d3, double d4, double d5) {
        String str2;
        EditText editText;
        String format;
        double d6 = d2;
        double d7 = d3;
        double d8 = d4;
        double d9 = d5;
        this.S.setText(str);
        this.f4367J = d7;
        if (d7 >= 0.0d) {
            this.f4393t.setText(String.valueOf((int) d7));
            this.f4364G.setSelection(0);
            EditText editText2 = this.f4394u;
            Locale locale = Locale.US;
            double d10 = this.f4367J;
            str2 = "%.4f";
            editText2.setText(String.format(locale, str2, new Object[]{Double.valueOf((d10 - ((double) ((int) d10))) * 60.0d)}));
        } else {
            str2 = "%.4f";
            this.f4393t.setText(String.valueOf((int) Math.abs(d3)));
            this.f4364G.setSelection(1);
            EditText editText3 = this.f4394u;
            Locale locale2 = Locale.US;
            double d11 = this.f4367J;
            editText3.setText(String.format(locale2, str2, new Object[]{a.m(d11 - ((double) ((int) d11)), 60.0d)}));
        }
        this.f4366I = d6;
        if (d6 >= 0.0d) {
            this.f4391r.setText(String.valueOf((int) d6));
            this.F.setSelection(0);
            editText = this.f4392s;
            Locale locale3 = Locale.US;
            double d12 = this.f4366I;
            format = String.format(locale3, str2, new Object[]{Double.valueOf((d12 - ((double) ((int) d12))) * 60.0d)});
        } else {
            this.f4391r.setText(String.valueOf((int) Math.abs(d2)));
            this.F.setSelection(1);
            editText = this.f4392s;
            Locale locale4 = Locale.US;
            double d13 = this.f4366I;
            format = String.format(locale4, str2, new Object[]{a.m(d13 - ((double) ((int) d13)), 60.0d)});
        }
        editText.setText(format);
        double d14 = d4;
        this.f4368K = d14;
        this.f4395v.setText(String.valueOf((int) d14));
        this.f4396w.setText(String.valueOf((int) ((Math.abs(this.f4368K) - ((double) ((int) Math.abs(this.f4368K)))) * 60.0d)));
        double d15 = d5;
        this.f4369L = d15;
        this.f4397x.setText(String.valueOf((int) d15));
        EditText editText4 = this.f4398y;
        double d16 = this.f4369L;
        editText4.setText(String.valueOf((int) ((d16 - ((double) ((int) d16))) * 60.0d)));
    }

    public final void j(String str) {
        this.f4380X = new ArrayList();
        if (this.f4383a0 != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = this.f4383a0.iterator();
            while (it.hasNext()) {
                F f2 = (F) it.next();
                if (str == null || f2.f398b.toLowerCase().contains(str.toLowerCase())) {
                    arrayList.add(f2.f398b);
                    this.f4380X.add(Integer.valueOf(f2.f397a));
                }
            }
            ArrayAdapter arrayAdapter = new ArrayAdapter(this, R.layout.textview_only, arrayList);
            ListView listView = (ListView) findViewById(R.id.users);
            listView.setAdapter(arrayAdapter);
            listView.setOnItemClickListener(new E(this, 0));
        }
    }

    public final void onActivityResult(int i2, int i3, Intent intent) {
        int i4 = i2;
        int i5 = i3;
        Intent intent2 = intent;
        super.onActivityResult(i2, i3, intent);
        if (i5 == -1 && i4 == 0) {
            i(intent2.getStringExtra("place"), intent2.getDoubleExtra("longitude", 0.0d), intent2.getDoubleExtra("latitude", 0.0d), intent2.getDoubleExtra("gmt", 0.0d), intent2.getDoubleExtra("dst", 0.0d));
        } else if (i5 == -1 && i4 == 1) {
            this.f4370M = intent2.getIntExtra("day", 0);
            this.f4371N = intent2.getIntExtra("month", 0);
            this.f4372O = intent2.getIntExtra("year", 0);
            this.f4373P = intent2.getIntExtra("hour", 0);
            this.f4374Q = intent2.getIntExtra("minute", 0);
            this.f4375R = intent2.getIntExtra("second", 0);
            String stringExtra = intent2.getStringExtra("gender");
            this.f4366I = intent2.getDoubleExtra("longitude", 0.0d);
            this.f4367J = intent2.getDoubleExtra("latitude", 0.0d);
            this.f4368K = intent2.getDoubleExtra("timezone", 0.0d) * -1.0d;
            this.f4369L = intent2.getDoubleExtra("dst", 0.0d);
            this.f4376T = intent2.getStringExtra("name");
            this.f4377U = intent2.getStringExtra("placeofbirth");
            this.f4384d.setText(this.f4376T);
            this.f4385f.setText(String.valueOf(this.f4370M));
            this.g.setText(String.valueOf(this.f4371N));
            this.f4386i.setText(String.valueOf(this.f4372O));
            this.f4387j.setText(String.valueOf(this.f4373P));
            this.f4388o.setText(String.valueOf(this.f4374Q));
            this.f4389p.setText(String.valueOf(this.f4375R));
            this.S.setText(this.f4377U);
            this.f4399z.setChecked(true);
            if (stringExtra.equals("female")) {
                this.f4359A.setChecked(true);
            }
            this.f4395v.setText(String.valueOf((int) this.f4368K));
            this.f4396w.setText(String.valueOf((int) ((Math.abs(this.f4368K) - ((double) ((int) Math.abs(this.f4368K)))) * 60.0d)));
            this.f4397x.setText(String.valueOf((int) this.f4369L));
            EditText editText = this.f4398y;
            double d2 = this.f4369L;
            editText.setText(String.valueOf((int) ((d2 - ((double) ((int) d2))) * 60.0d)));
            this.f4391r.setText(String.valueOf(Math.abs((int) this.f4366I)));
            EditText editText2 = this.f4392s;
            Locale locale = Locale.US;
            double d3 = this.f4366I;
            editText2.setText(String.format(locale, "%.4f", new Object[]{a.m(d3 - ((double) ((int) d3)), 60.0d)}));
            this.f4393t.setText(String.valueOf(Math.abs((int) this.f4367J)));
            EditText editText3 = this.f4394u;
            double d4 = this.f4367J;
            editText3.setText(String.format(locale, "%.4f", new Object[]{a.m(d4 - ((double) ((int) d4)), 60.0d)}));
            this.F.setSelection(0);
            this.f4364G.setSelection(0);
            this.f4363E.setChecked(false);
            if (this.f4366I < 0.0d) {
                this.F.setSelection(1);
            }
            if (this.f4367J < 0.0d) {
                this.f4364G.setSelection(1);
            }
            StaticDeclaration.f4497d = new int[]{-1, -1, -1, -1};
            Intent intent3 = new Intent(this, Tabs.class);
            intent3.putExtras(intent2);
            startActivity(intent3);
        }
    }

    public final void onBackPressed() {
        super.onBackPressed();
    }

    public void onClick(View view) {
        int i2;
        String str;
        String str2;
        boolean z2 = false;
        switch (view.getId()) {
            case R.id.getdetails_clear /*2131296907*/:
                this.f4384d.setText("");
                this.f4385f.setText("");
                this.g.setText("");
                this.f4386i.setText("");
                this.f4387j.setText("");
                this.f4388o.setText("");
                this.f4389p.setText("");
                g();
                this.f4391r.setEnabled(false);
                this.f4392s.setEnabled(false);
                this.f4393t.setEnabled(false);
                this.f4394u.setEnabled(false);
                this.f4395v.setEnabled(false);
                this.f4396w.setEnabled(false);
                this.f4397x.setEnabled(false);
                this.f4398y.setEnabled(false);
                return;
            case R.id.getdetails_et_pob /*2131296925*/:
                startActivityForResult(new Intent(this, searchPlace.class), 0);
                return;
            case R.id.getdetails_modify /*2131296935*/:
                this.f4391r.setEnabled(true);
                this.f4392s.setEnabled(true);
                this.f4393t.setEnabled(true);
                this.f4394u.setEnabled(true);
                this.f4395v.setEnabled(true);
                this.f4396w.setEnabled(true);
                this.f4397x.setEnabled(true);
                this.f4398y.setEnabled(true);
                return;
            case R.id.getdetails_open /*2131296936*/:
                if (this.f4379W) {
                    l lVar = new l();
                    lVar.j((this.f4368K / 24.0d) + lVar.f1310a);
                    double d2 = lVar.f1315f;
                    int i3 = (int) d2;
                    double d3 = (d2 - ((double) i3)) * 60.0d;
                    int i4 = (int) d3;
                    this.f4387j.setText(String.valueOf(i3));
                    this.f4388o.setText(String.valueOf(i4));
                    this.f4389p.setText(String.valueOf(((int) ((d3 - ((double) i4)) * 60.0d)) + 1));
                    return;
                }
                startActivityForResult(new Intent(this, UserList.class), 1);
                return;
            case R.id.getdetails_submit /*2131296937*/:
                if (!this.f4379W || a.A(this.f4390q)) {
                    i2 = -1;
                } else {
                    i2 = a.E(this.f4390q);
                    if (i2 < 1 || i2 > 249) {
                        Toast.makeText(this, "KP Horary number should be between 1 to 249", 1).show();
                        return;
                    }
                }
                if (a.B(this.f4384d, "")) {
                    str = "Native";
                } else {
                    str = this.f4384d.getText().toString();
                }
                if (!a.B(this.f4385f, "")) {
                    this.f4370M = a.E(this.f4385f);
                }
                if (!a.B(this.g, "")) {
                    this.f4371N = a.E(this.g);
                }
                if (!a.B(this.f4386i, "")) {
                    this.f4372O = a.E(this.f4386i);
                }
                if (!a.B(this.f4387j, "")) {
                    int E2 = a.E(this.f4387j);
                    this.f4373P = E2;
                    if (E2 < 12 && this.f4365H.getSelectedItem().toString().equals(getResources().getStringArray(R.array.timeDiv)[2])) {
                        this.f4373P += 12;
                    } else if (this.f4373P == 12 && this.f4365H.getSelectedItem().toString().equals(getResources().getStringArray(R.array.timeDiv)[1])) {
                        this.f4373P = 0;
                    }
                }
                if (!a.B(this.f4388o, "")) {
                    this.f4374Q = a.E(this.f4388o);
                }
                if (!a.B(this.f4389p, "")) {
                    this.f4375R = a.E(this.f4389p);
                }
                Calendar instance = Calendar.getInstance();
                instance.set(this.f4372O, this.f4371N - 1, this.f4370M, this.f4373P, this.f4374Q, this.f4375R);
                try {
                    instance.setLenient(false);
                    instance.getTime();
                } catch (Exception unused) {
                    String string = getResources().getString(R.string.detailerror);
                    C0321j jVar = new C0321j(this);
                    jVar.setMessage((CharSequence) string);
                    jVar.setPositiveButton((CharSequence) "OK", (DialogInterface.OnClickListener) new C(0));
                    jVar.show();
                    z2 = true;
                }
                this.f4367J = (h(this.f4394u.getText().toString()) / 60.0d) + h(this.f4393t.getText().toString());
                if (this.f4364G.getSelectedItemPosition() != 0) {
                    this.f4367J *= -1.0d;
                }
                this.f4366I = (h(this.f4392s.getText().toString()) / 60.0d) + h(this.f4391r.getText().toString());
                if (this.F.getSelectedItemPosition() != 0) {
                    this.f4366I *= -1.0d;
                }
                this.f4368K = (h(this.f4396w.getText().toString()) / 60.0d) + h(this.f4395v.getText().toString());
                this.f4369L = (h(this.f4398y.getText().toString()) / 60.0d) + h(this.f4397x.getText().toString());
                if (!z2) {
                    this.f4376T = str;
                    this.f4377U = this.S.getText().toString();
                    if (this.f4359A.isChecked()) {
                        str2 = "female";
                    } else {
                        str2 = "male";
                    }
                    Bundle bundle = new Bundle();
                    bundle.putString("name", this.f4384d.getText().toString());
                    bundle.putInt("day", this.f4370M);
                    bundle.putInt("month", this.f4371N);
                    bundle.putInt("year", this.f4372O);
                    bundle.putInt("hour", this.f4373P);
                    bundle.putInt("minute", this.f4374Q);
                    bundle.putInt("second", this.f4375R);
                    bundle.putString("placeofbirth", this.S.getText().toString());
                    bundle.putDouble("longitude", this.f4366I);
                    bundle.putDouble("latitude", this.f4367J);
                    bundle.putDouble("timezone", this.f4368K * -1.0d);
                    bundle.putDouble("dst", this.f4369L);
                    bundle.putString("gender", str2);
                    bundle.putInt("prashna", i2);
                    if (this.f4363E.isChecked()) {
                        bundle.putString("filename", new m((Context) this).y(bundle, (String) null));
                    } else {
                        bundle.putString("filename", "");
                    }
                    StaticDeclaration.f4497d = new int[]{-1, -1, -1, -1};
                    Intent intent = new Intent(this, Tabs.class);
                    intent.putExtras(bundle);
                    startActivity(intent);
                    return;
                }
                return;
            case R.id.random /*2131297468*/:
                ((EditText) findViewById(R.id.prashna)).setText(String.valueOf(new Random().nextInt(249) + 1));
                return;
            default:
                return;
        }
    }

    public final void onCreate(Bundle bundle) {
        O0 o02;
        super.onCreate(bundle);
        Bundle extras = getIntent().getExtras();
        boolean z2 = extras.getBoolean("prashna", false);
        this.f4379W = z2;
        if (z2) {
            setContentView((int) R.layout.getdetails_prashna);
            this.f4390q = (EditText) findViewById(R.id.prashna);
        } else {
            setContentView((int) R.layout.getdetails);
        }
        C0000a aVar = new C0000a(3);
        WeakHashMap weakHashMap = C0144b0.f2916a;
        O.u((ScrollView) findViewById(R.id.parentscview), aVar);
        Window window = getWindow();
        j jVar = new j(getWindow().getDecorView());
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            O0 o03 = new O0(window.getInsetsController(), jVar);
            o03.f2908r = window;
            o02 = o03;
        } else if (i2 >= 26) {
            o02 = new M0(window, jVar);
        } else {
            o02 = new M0(window, jVar);
        }
        o02.D(7);
        o02.A(true);
        m mVar = new m((Context) this);
        this.f4382Z = mVar;
        if (mVar.Q("screenON")) {
            getWindow().addFlags(UserVerificationMethods.USER_VERIFY_PATTERN);
        } else {
            getWindow().clearFlags(UserVerificationMethods.USER_VERIFY_PATTERN);
        }
        String string = extras.getString("name");
        this.f4378V = string;
        if (string == null) {
            this.f4378V = "";
        }
        if (this.f4378V.equals("UnderDevelopment") || this.f4378V.equals("NADI_Prashna") || this.f4378V.equals("DEG_Prashna")) {
            this.f4379W = true;
        }
        this.f4384d = (EditText) findViewById(R.id.getdetails_et_name);
        this.f4385f = (EditText) findViewById(R.id.getdetails_et_day);
        this.g = (EditText) findViewById(R.id.getdetails_et_month);
        this.f4386i = (EditText) findViewById(R.id.getdetails_et_year);
        this.f4387j = (EditText) findViewById(R.id.getdetails_et_hour);
        this.f4388o = (EditText) findViewById(R.id.getdetails_et_min);
        this.f4389p = (EditText) findViewById(R.id.getdetails_et_sec);
        this.S = (Button) findViewById(R.id.getdetails_et_pob);
        this.f4391r = (EditText) findViewById(R.id.getdetails_et_long_hour);
        this.f4392s = (EditText) findViewById(R.id.getdetails_et_long_min);
        this.f4393t = (EditText) findViewById(R.id.getdetails_et_lat_hour);
        this.f4394u = (EditText) findViewById(R.id.getdetails_et_lat_min);
        this.f4395v = (EditText) findViewById(R.id.getdetails_et_tz_hour);
        this.f4396w = (EditText) findViewById(R.id.getdetails_et_tz_min);
        this.f4397x = (EditText) findViewById(R.id.getdetails_et_dst_hour);
        this.f4398y = (EditText) findViewById(R.id.getdetails_et_dst_min);
        this.f4363E = (CheckBox) findViewById(R.id.checkBox);
        this.F = (Spinner) findViewById(R.id.ln_spinner);
        this.f4364G = (Spinner) findViewById(R.id.lt_spinner);
        this.f4365H = (Spinner) findViewById(R.id.timeDiv);
        this.f4360B = (TextView) findViewById(R.id.tvdob);
        this.f4361C = (TextView) findViewById(R.id.tvtob);
        this.f4362D = (TextView) findViewById(R.id.tvpob);
        this.f4399z = (RadioButton) findViewById(R.id.radioMale);
        this.f4359A = (RadioButton) findViewById(R.id.radioFemale);
        this.f4385f.addTextChangedListener(new B(this, 1));
        this.g.addTextChangedListener(new B(this, 2));
        this.f4386i.addTextChangedListener(new B(this, 3));
        this.f4387j.addTextChangedListener(new B(this, 4));
        this.f4388o.addTextChangedListener(new B(this, 5));
        Button button = (Button) findViewById(R.id.getdetails_submit);
        Button button2 = (Button) findViewById(R.id.getdetails_clear);
        Button button3 = (Button) findViewById(R.id.getdetails_modify);
        Button button4 = (Button) findViewById(R.id.getdetails_open);
        if (this.f4379W) {
            button4.setText("Now");
        }
        this.S.setOnClickListener(this);
        button.setOnClickListener(this);
        button2.setOnClickListener(this);
        button3.setOnClickListener(this);
        button4.setOnClickListener(this);
        g();
        if (this.f4379W) {
            String[] split = new SimpleDateFormat("d-M-y-H-m-s", Locale.US).format(new Date()).split("-");
            this.f4384d.setText(R.string.prashna_details);
            this.f4360B.setText(R.string.getdetails_prashna_dob);
            this.f4361C.setText(R.string.getdetails_prashna_tob);
            this.f4362D.setText(R.string.getdetails_prashna_pob);
            this.f4363E.setChecked(false);
            this.f4385f.setText(split[0]);
            this.g.setText(split[1]);
            this.f4386i.setText(split[2]);
            this.f4387j.setText(split[3]);
            this.f4388o.setText(split[4]);
            this.f4389p.setText(split[5]);
            findViewById(R.id.random).setOnClickListener(this);
        }
        this.f4383a0 = f();
        if (!this.f4379W) {
            j((String) null);
        }
        if (!this.f4379W) {
            ((EditText) findViewById(R.id.filt)).addTextChangedListener(new B(this, 0));
        }
        if (this.f4379W) {
            findViewById(R.id.prashna).requestFocus();
        }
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

    public final void onPause() {
        super.onPause();
        this.f4381Y = getCurrentFocus();
    }

    public final void onPostResume() {
        super.onPostResume();
        this.f4383a0 = f();
    }

    public final void onResume() {
        super.onResume();
        View view = this.f4381Y;
        if (view != null) {
            view.setFocusable(true);
        }
    }
}
