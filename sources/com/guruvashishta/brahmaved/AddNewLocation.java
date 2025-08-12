package com.guruvashishta.brahmaved;

import C.j;
import C0.m;
import H0.C0000a;
import H0.C0015f;
import android.content.ContentValues;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.core.view.C0144b0;
import androidx.core.view.M0;
import androidx.core.view.O;
import androidx.core.view.O0;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import f.C0325n;
import java.util.WeakHashMap;

public class AddNewLocation extends C0325n implements View.OnClickListener {

    /* renamed from: v  reason: collision with root package name */
    public static final /* synthetic */ int f4338v = 0;

    /* renamed from: d  reason: collision with root package name */
    public EditText f4339d;

    /* renamed from: f  reason: collision with root package name */
    public EditText f4340f;
    public EditText g;

    /* renamed from: i  reason: collision with root package name */
    public EditText f4341i;

    /* renamed from: j  reason: collision with root package name */
    public EditText f4342j;

    /* renamed from: o  reason: collision with root package name */
    public EditText f4343o;

    /* renamed from: p  reason: collision with root package name */
    public EditText f4344p;

    /* renamed from: q  reason: collision with root package name */
    public EditText f4345q;

    /* renamed from: r  reason: collision with root package name */
    public EditText f4346r;

    /* renamed from: s  reason: collision with root package name */
    public EditText f4347s;

    /* renamed from: t  reason: collision with root package name */
    public Spinner f4348t;

    /* renamed from: u  reason: collision with root package name */
    public Spinner f4349u;

    public void onClick(View view) {
        String str;
        if (!this.f4339d.getText().toString().trim().isEmpty() && !this.f4340f.getText().toString().trim().isEmpty() && !this.g.getText().toString().trim().isEmpty() && !this.f4341i.getText().toString().trim().isEmpty() && !this.f4342j.getText().toString().trim().isEmpty() && !this.f4343o.getText().toString().trim().isEmpty() && !this.f4344p.getText().toString().trim().isEmpty() && !this.f4345q.getText().toString().trim().isEmpty() && !this.f4346r.getText().toString().trim().isEmpty() && !this.f4347s.getText().toString().trim().isEmpty()) {
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put("place", this.f4339d.getText().toString().trim());
                contentValues.put("district", this.f4340f.getText().toString().trim());
                contentValues.put("state", this.g.getText().toString().trim());
                contentValues.put("country", this.f4341i.getText().toString().trim());
                double intValue = (((double) Integer.valueOf(this.f4343o.getText().toString().trim()).intValue()) / 60.0d) + ((double) Integer.valueOf(this.f4342j.getText().toString().trim()).intValue());
                double intValue2 = (((double) Integer.valueOf(this.f4347s.getText().toString().trim()).intValue()) / 60.0d) + ((double) Integer.valueOf(this.f4346r.getText().toString().trim()).intValue());
                if (this.f4348t.getSelectedItemPosition() == 1) {
                    intValue = Math.abs(intValue) * -1.0d;
                    intValue2 = Math.abs(intValue2) * -1.0d;
                }
                contentValues.put("longitude", Double.valueOf(intValue));
                contentValues.put("gmt", Double.valueOf(intValue2));
                double intValue3 = (((double) Integer.valueOf(this.f4345q.getText().toString().trim()).intValue()) / 60.0d) + ((double) Integer.valueOf(this.f4344p.getText().toString().trim()).intValue());
                if (this.f4349u.getSelectedItemPosition() == 1) {
                    intValue3 = Math.abs(intValue3) * -1.0d;
                }
                contentValues.put("latitude", Double.valueOf(intValue3));
                contentValues.put("dst", Double.valueOf(0.0d));
                C0015f.a(contentValues);
                finish();
            } catch (NumberFormatException unused) {
                str = "Numbers entered does not seems to be correct, please coorect them and run again";
            }
        } else {
            str = getResources().getString(R.string.mandatory);
            Toast.makeText(this, str, 1).show();
        }
    }

    public final void onCreate(Bundle bundle) {
        O0 o02;
        super.onCreate(bundle);
        setContentView((int) R.layout.add_new_location);
        C0000a aVar = new C0000a(1);
        WeakHashMap weakHashMap = C0144b0.f2916a;
        O.u((RelativeLayout) findViewById(R.id.parent), aVar);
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
        if (new m((Context) this).Q("screenON")) {
            getWindow().addFlags(UserVerificationMethods.USER_VERIFY_PATTERN);
        } else {
            getWindow().clearFlags(UserVerificationMethods.USER_VERIFY_PATTERN);
        }
        this.f4339d = (EditText) findViewById(R.id.getdetails_et_place);
        this.f4340f = (EditText) findViewById(R.id.getdetails_et_district);
        this.g = (EditText) findViewById(R.id.getdetails_et_state);
        this.f4341i = (EditText) findViewById(R.id.getdetails_et_country);
        ((Button) findViewById(R.id.getdetails_submit)).setOnClickListener(this);
        this.f4342j = (EditText) findViewById(R.id.getdetails_et_long_hour);
        this.f4343o = (EditText) findViewById(R.id.getdetails_et_long_min);
        this.f4348t = (Spinner) findViewById(R.id.ln_spinner);
        this.f4344p = (EditText) findViewById(R.id.getdetails_et_lat_hour);
        this.f4345q = (EditText) findViewById(R.id.getdetails_et_lat_min);
        this.f4349u = (Spinner) findViewById(R.id.lt_spinner);
        this.f4346r = (EditText) findViewById(R.id.getdetails_et_tz_hour);
        this.f4347s = (EditText) findViewById(R.id.getdetails_et_tz_min);
        getWindow().setSoftInputMode(3);
    }
}
