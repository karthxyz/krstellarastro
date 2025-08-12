package com.guruvashishta.brahmaved;

import A.a;
import C0.m;
import H0.C0000a;
import H0.V1;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.view.C0144b0;
import androidx.core.view.O;
import androidx.core.view.P0;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import f.C0325n;
import java.util.Calendar;
import java.util.Locale;
import java.util.WeakHashMap;

public class updateUserDetails extends C0325n implements View.OnClickListener {

    /* renamed from: Q  reason: collision with root package name */
    public static final /* synthetic */ int f4563Q = 0;

    /* renamed from: A  reason: collision with root package name */
    public Spinner f4564A;

    /* renamed from: B  reason: collision with root package name */
    public Spinner f4565B;

    /* renamed from: C  reason: collision with root package name */
    public Spinner f4566C;

    /* renamed from: D  reason: collision with root package name */
    public double f4567D;

    /* renamed from: E  reason: collision with root package name */
    public double f4568E;
    public double F;

    /* renamed from: G  reason: collision with root package name */
    public double f4569G;

    /* renamed from: H  reason: collision with root package name */
    public int f4570H;

    /* renamed from: I  reason: collision with root package name */
    public int f4571I;

    /* renamed from: J  reason: collision with root package name */
    public int f4572J;

    /* renamed from: K  reason: collision with root package name */
    public int f4573K;

    /* renamed from: L  reason: collision with root package name */
    public int f4574L;

    /* renamed from: M  reason: collision with root package name */
    public int f4575M;

    /* renamed from: N  reason: collision with root package name */
    public Button f4576N;

    /* renamed from: O  reason: collision with root package name */
    public String f4577O;

    /* renamed from: P  reason: collision with root package name */
    public String f4578P;

    /* renamed from: d  reason: collision with root package name */
    public EditText f4579d;

    /* renamed from: f  reason: collision with root package name */
    public EditText f4580f;
    public EditText g;

    /* renamed from: i  reason: collision with root package name */
    public EditText f4581i;

    /* renamed from: j  reason: collision with root package name */
    public EditText f4582j;

    /* renamed from: o  reason: collision with root package name */
    public EditText f4583o;

    /* renamed from: p  reason: collision with root package name */
    public EditText f4584p;

    /* renamed from: q  reason: collision with root package name */
    public EditText f4585q;

    /* renamed from: r  reason: collision with root package name */
    public EditText f4586r;

    /* renamed from: s  reason: collision with root package name */
    public EditText f4587s;

    /* renamed from: t  reason: collision with root package name */
    public EditText f4588t;

    /* renamed from: u  reason: collision with root package name */
    public EditText f4589u;

    /* renamed from: v  reason: collision with root package name */
    public EditText f4590v;

    /* renamed from: w  reason: collision with root package name */
    public EditText f4591w;

    /* renamed from: x  reason: collision with root package name */
    public EditText f4592x;

    /* renamed from: y  reason: collision with root package name */
    public RadioButton f4593y;

    /* renamed from: z  reason: collision with root package name */
    public RadioButton f4594z;

    public final void f(Bundle bundle) {
        double d2;
        double d3;
        EditText editText;
        String format;
        Bundle bundle2 = bundle;
        String string = bundle2.getString("place");
        this.f4577O = bundle2.getString("filename");
        this.f4578P = bundle2.getString("gender");
        double d4 = bundle2.getDouble("longitude");
        double d5 = bundle2.getDouble("latitude");
        double d6 = bundle2.getDouble("timezone");
        double d7 = bundle2.getDouble("dst");
        this.f4576N.setText(string);
        this.f4580f.setText(String.valueOf(bundle2.getInt("day")));
        this.g.setText(String.valueOf(bundle2.getInt("month")));
        this.f4581i.setText(String.valueOf(bundle2.getInt("year")));
        this.f4582j.setText(String.valueOf(bundle2.getInt("hour")));
        this.f4583o.setText(String.valueOf(bundle2.getInt("minute")));
        this.f4584p.setText(String.valueOf(bundle2.getInt("second")));
        this.f4579d.setText(bundle2.getString("name"));
        this.f4568E = d5;
        if (d5 >= 0.0d) {
            this.f4587s.setText(String.valueOf((int) d5));
            this.f4565B.setSelection(0);
            EditText editText2 = this.f4588t;
            Locale locale = Locale.US;
            double d8 = this.f4568E;
            d3 = d7;
            editText2.setText(String.format(locale, "%.4f", new Object[]{a.m(d8 - ((double) ((int) d8)), 60.0d)}));
            d2 = d6;
        } else {
            d3 = d7;
            this.f4587s.setText(String.valueOf((int) Math.abs(d5)));
            this.f4565B.setSelection(1);
            EditText editText3 = this.f4588t;
            Locale locale2 = Locale.US;
            double d9 = this.f4568E;
            d2 = d6;
            editText3.setText(String.format(locale2, "%.4f", new Object[]{a.m(d9 - ((double) ((int) d9)), 60.0d)}));
        }
        this.f4567D = d4;
        if (d4 >= 0.0d) {
            this.f4585q.setText(String.valueOf((int) d4));
            this.f4564A.setSelection(0);
            editText = this.f4586r;
            Locale locale3 = Locale.US;
            double d10 = this.f4567D;
            format = String.format(locale3, "%.4f", new Object[]{a.m(d10 - ((double) ((int) d10)), 60.0d)});
        } else {
            this.f4585q.setText(String.valueOf((int) Math.abs(d4)));
            this.f4564A.setSelection(1);
            editText = this.f4586r;
            Locale locale4 = Locale.US;
            double d11 = this.f4567D;
            format = String.format(locale4, "%.4f", new Object[]{a.m(d11 - ((double) ((int) d11)), 60.0d)});
        }
        editText.setText(format);
        double d12 = d2 * -1.0d;
        this.F = d12;
        this.f4589u.setText(String.valueOf((int) d12));
        this.f4590v.setText(String.valueOf((int) ((Math.abs(this.F) - ((double) ((int) Math.abs(this.F)))) * 60.0d)));
        double d13 = d3;
        this.f4569G = d13;
        this.f4591w.setText(String.valueOf((int) d13));
        EditText editText4 = this.f4592x;
        double d14 = this.f4569G;
        editText4.setText(String.valueOf((int) ((d14 - ((double) ((int) d14))) * 60.0d)));
        this.f4594z.setChecked(true);
        if (this.f4578P.toLowerCase().equals("male")) {
            this.f4593y.setChecked(true);
        }
    }

    public final void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (i3 == -1) {
            Bundle extras = intent.getExtras();
            extras.putString("gender", this.f4578P);
            extras.putString("name", this.f4579d.getText().toString());
            extras.putString("filename", this.f4577O);
            extras.putString("place", intent.getStringExtra("place"));
            extras.putDouble("timezone", intent.getDoubleExtra("timezone", 0.0d) * -1.0d);
            extras.putDouble("longitude", intent.getDoubleExtra("longitude", 0.0d));
            extras.putDouble("latitude", intent.getDoubleExtra("latitude", 0.0d));
            extras.putDouble("dst", intent.getDoubleExtra("dst", 0.0d));
            extras.putInt("day", Integer.parseInt(this.f4580f.getText().toString()));
            extras.putInt("month", Integer.parseInt(this.g.getText().toString()));
            extras.putInt("year", Integer.parseInt(this.f4581i.getText().toString()));
            extras.putInt("hour", Integer.parseInt(this.f4582j.getText().toString()));
            extras.putInt("minute", Integer.parseInt(this.f4583o.getText().toString()));
            extras.putInt("second", Integer.parseInt(this.f4584p.getText().toString()));
            f(extras);
        }
    }

    public final void onBackPressed() {
        super.onBackPressed();
    }

    public void onClick(View view) {
        String str;
        switch (view.getId()) {
            case R.id.getdetails_clear /*2131296907*/:
                this.f4579d.setText("");
                this.f4580f.setText("");
                this.g.setText("");
                this.f4581i.setText("");
                this.f4582j.setText("");
                this.f4583o.setText("");
                this.f4584p.setText("");
                this.f4585q.setEnabled(false);
                this.f4586r.setEnabled(false);
                this.f4587s.setEnabled(false);
                this.f4588t.setEnabled(false);
                this.f4589u.setEnabled(false);
                this.f4590v.setEnabled(false);
                this.f4591w.setEnabled(false);
                this.f4592x.setEnabled(false);
                return;
            case R.id.getdetails_et_pob /*2131296925*/:
                startActivityForResult(new Intent(this, searchPlace.class), 0);
                return;
            case R.id.getdetails_modify /*2131296935*/:
                this.f4585q.setEnabled(true);
                this.f4586r.setEnabled(true);
                this.f4587s.setEnabled(true);
                this.f4588t.setEnabled(true);
                this.f4589u.setEnabled(true);
                this.f4590v.setEnabled(true);
                this.f4591w.setEnabled(true);
                this.f4592x.setEnabled(true);
                return;
            case R.id.getdetails_submit /*2131296937*/:
                if (!a.B(this.f4579d, "")) {
                    this.f4579d.getText().toString();
                }
                if (!a.B(this.f4580f, "")) {
                    this.f4570H = Integer.parseInt(this.f4580f.getText().toString());
                }
                if (!a.B(this.g, "")) {
                    this.f4571I = Integer.parseInt(this.g.getText().toString());
                }
                if (!a.B(this.f4581i, "")) {
                    this.f4572J = Integer.parseInt(this.f4581i.getText().toString());
                }
                if (!a.B(this.f4582j, "")) {
                    int parseInt = Integer.parseInt(this.f4582j.getText().toString());
                    this.f4573K = parseInt;
                    if (parseInt < 12 && this.f4566C.getSelectedItem().toString().equals(getResources().getStringArray(R.array.timeDiv)[2])) {
                        this.f4573K += 12;
                    } else if (this.f4573K == 12 && this.f4566C.getSelectedItem().toString().equals(getResources().getStringArray(R.array.timeDiv)[1])) {
                        this.f4573K = 0;
                    }
                }
                if (!a.B(this.f4583o, "")) {
                    this.f4574L = Integer.parseInt(this.f4583o.getText().toString());
                }
                if (!a.B(this.f4584p, "")) {
                    this.f4575M = Integer.parseInt(this.f4584p.getText().toString());
                }
                Calendar instance = Calendar.getInstance();
                instance.set(this.f4572J, this.f4571I - 1, this.f4570H, this.f4573K, this.f4574L, this.f4575M);
                try {
                    instance.setLenient(false);
                    instance.getTime();
                    if (this.f4594z.isChecked()) {
                        str = "female";
                    } else {
                        str = "male";
                    }
                    Bundle bundle = new Bundle();
                    bundle.putString("name", this.f4579d.getText().toString());
                    bundle.putInt("day", this.f4570H);
                    bundle.putInt("month", this.f4571I);
                    bundle.putInt("year", this.f4572J);
                    bundle.putInt("hour", this.f4573K);
                    bundle.putInt("minute", this.f4574L);
                    bundle.putInt("second", this.f4575M);
                    bundle.putString("placeofbirth", this.f4576N.getText().toString());
                    bundle.putDouble("longitude", this.f4567D);
                    bundle.putDouble("latitude", this.f4568E);
                    bundle.putDouble("timezone", this.F * -1.0d);
                    bundle.putDouble("dst", this.f4569G);
                    bundle.putString("gender", str);
                    Intent intent = new Intent(this, Tabs.class);
                    intent.putExtras(bundle);
                    setResult(-1, intent);
                } catch (Exception unused) {
                    Toast.makeText(this, getResources().getString(R.string.detailerror), 1).show();
                    setResult(0);
                }
                finish();
                return;
            default:
                return;
        }
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView((int) R.layout.updateuserdetails);
        C0000a aVar = new C0000a(20);
        WeakHashMap weakHashMap = C0144b0.f2916a;
        O.u((RelativeLayout) findViewById(R.id.parent), aVar);
        P0 p02 = new P0(getWindow(), getWindow().getDecorView());
        p02.b(7);
        p02.a(true);
        if (new m((Context) this).Q("screenON")) {
            getWindow().addFlags(UserVerificationMethods.USER_VERIFY_PATTERN);
        } else {
            getWindow().clearFlags(UserVerificationMethods.USER_VERIFY_PATTERN);
        }
        Bundle extras = getIntent().getExtras();
        this.f4579d = (EditText) findViewById(R.id.getdetails_et_name);
        this.f4580f = (EditText) findViewById(R.id.getdetails_et_day);
        this.g = (EditText) findViewById(R.id.getdetails_et_month);
        this.f4581i = (EditText) findViewById(R.id.getdetails_et_year);
        this.f4582j = (EditText) findViewById(R.id.getdetails_et_hour);
        this.f4583o = (EditText) findViewById(R.id.getdetails_et_min);
        this.f4584p = (EditText) findViewById(R.id.getdetails_et_sec);
        this.f4576N = (Button) findViewById(R.id.getdetails_et_pob);
        this.f4585q = (EditText) findViewById(R.id.getdetails_et_long_hour);
        this.f4586r = (EditText) findViewById(R.id.getdetails_et_long_min);
        this.f4587s = (EditText) findViewById(R.id.getdetails_et_lat_hour);
        this.f4588t = (EditText) findViewById(R.id.getdetails_et_lat_min);
        this.f4589u = (EditText) findViewById(R.id.getdetails_et_tz_hour);
        this.f4590v = (EditText) findViewById(R.id.getdetails_et_tz_min);
        this.f4591w = (EditText) findViewById(R.id.getdetails_et_dst_hour);
        this.f4592x = (EditText) findViewById(R.id.getdetails_et_dst_min);
        this.f4564A = (Spinner) findViewById(R.id.ln_spinner);
        this.f4565B = (Spinner) findViewById(R.id.lt_spinner);
        this.f4566C = (Spinner) findViewById(R.id.timeDiv);
        TextView textView = (TextView) findViewById(R.id.tvdob);
        TextView textView2 = (TextView) findViewById(R.id.tvtob);
        TextView textView3 = (TextView) findViewById(R.id.tvpob);
        this.f4593y = (RadioButton) findViewById(R.id.radioMale);
        this.f4594z = (RadioButton) findViewById(R.id.radioFemale);
        this.f4580f.addTextChangedListener(new V1(this, 0));
        this.g.addTextChangedListener(new V1(this, 1));
        this.f4581i.addTextChangedListener(new V1(this, 2));
        this.f4582j.addTextChangedListener(new V1(this, 3));
        this.f4583o.addTextChangedListener(new V1(this, 4));
        this.f4576N.setOnClickListener(this);
        ((Button) findViewById(R.id.getdetails_submit)).setOnClickListener(this);
        ((Button) findViewById(R.id.getdetails_clear)).setOnClickListener(this);
        f(extras);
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
