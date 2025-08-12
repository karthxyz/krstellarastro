package com.guruvashishta.brahmaved;

import H0.C0000a;
import H0.E;
import H0.M0;
import H0.N0;
import H0.O0;
import H0.Q1;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.Toast;
import androidx.core.view.C0144b0;
import androidx.core.view.O;
import androidx.core.view.P0;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import f.C0321j;
import f.C0325n;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.WeakHashMap;

public class searchPlace extends C0325n implements View.OnClickListener {

    /* renamed from: t  reason: collision with root package name */
    public static final /* synthetic */ int f4553t = 0;

    /* renamed from: d  reason: collision with root package name */
    public EditText f4554d;

    /* renamed from: f  reason: collision with root package name */
    public Button f4555f;
    public boolean g = true;

    /* renamed from: i  reason: collision with root package name */
    public final String[] f4556i = new String[0];

    /* renamed from: j  reason: collision with root package name */
    public ArrayList f4557j;

    /* renamed from: o  reason: collision with root package name */
    public ArrayList f4558o;

    /* renamed from: p  reason: collision with root package name */
    public ListView f4559p;

    /* renamed from: q  reason: collision with root package name */
    public Intent f4560q;

    /* renamed from: r  reason: collision with root package name */
    public String f4561r;

    /* renamed from: s  reason: collision with root package name */
    public String f4562s;

    public static double f(double d2) {
        double d3 = (double) ((int) d2);
        double d4 = (d2 - d3) * 60.0d;
        double d5 = (double) ((int) d4);
        double d6 = (d4 - d5) * 60.0d;
        return (((double) ((int) ((d6 - ((double) ((int) d6))) * 60.0d))) / 216000.0d) + (d6 / 3600.0d) + (d5 / 60.0d) + d3;
    }

    public final void g() {
        this.f4557j = new ArrayList(Arrays.asList(this.f4556i));
        this.f4559p.setAdapter(new ArrayAdapter(this, R.layout.listview, R.id.textitems, this.f4557j));
    }

    public void onClick(View view) {
        if (view.getId() == R.id.searchgo) {
            if (!this.f4554d.getText().toString().trim().isEmpty()) {
                String str = this.f4561r;
                if (str == null || str.isEmpty()) {
                    Toast.makeText(this, getResources().getString(R.string.noMatch), 1).show();
                    return;
                }
                Log.d("BrahmaVed", "BrahmaVed:: searchPlace before split and return " + this.f4561r);
                this.f4560q.putExtra("place", this.f4561r.split("%")[1].trim());
                this.f4560q.putExtra("placeExtra", this.f4561r.split("%")[6].trim());
                try {
                    this.f4560q.putExtra("longitude", f(Double.parseDouble(this.f4561r.split("%")[2].trim())));
                } catch (NumberFormatException unused) {
                    Log.d("BrahmaVed", " Number exception occurred for value = " + this.f4561r.split("%")[2].trim());
                    this.f4560q.putExtra("longitude", 0.0d);
                }
                try {
                    this.f4560q.putExtra("latitude", f(Double.parseDouble(this.f4561r.split("%")[3].trim())));
                } catch (NumberFormatException unused2) {
                    Log.d("BrahmaVed", " Number exception occurred for value = " + this.f4561r.split("%")[3].trim());
                    this.f4560q.putExtra("latitude", 0.0d);
                }
                try {
                    this.f4560q.putExtra("gmt", f(Double.valueOf(this.f4561r.split("%")[4].trim()).doubleValue()));
                } catch (NumberFormatException unused3) {
                    Log.d("BrahmaVed", " Number exception occurred for value = " + this.f4561r.split("%")[4].trim());
                    this.f4560q.putExtra("gmt", 0.0d);
                }
                try {
                    this.f4560q.putExtra("dst", f(Double.valueOf(this.f4561r.split("%")[5].trim()).doubleValue()));
                } catch (NumberFormatException unused4) {
                    Log.d("BrahmaVed", " Number exception occurred for value = " + this.f4561r.split("%")[5].trim());
                    this.f4560q.putExtra("dst", 0.0d);
                }
                setResult(-1, this.f4560q);
            } else {
                setResult(0);
            }
            finish();
        } else if (view.getId() != R.id.del) {
            startActivity(new Intent(this, AddNewLocation.class));
        } else if (!this.f4554d.getText().toString().trim().isEmpty()) {
            String str2 = this.f4561r;
            if (str2 == null || str2.isEmpty()) {
                Toast.makeText(this, getResources().getString(R.string.noMatch), 1).show();
                return;
            }
            C0321j jVar = new C0321j(new ContextThemeWrapper(this, R.style.AppTheme));
            jVar.setMessage((CharSequence) "\n Place: " + this.f4561r.split("%")[1].trim() + "\n Longitude: " + this.f4561r.split("%")[2].trim() + "\n Latitude: " + this.f4561r.split("%")[3].trim() + "\n TimeZone: " + this.f4561r.split("%")[4].trim() + "\n\n");
            jVar.setCancelable(false);
            jVar.setPositiveButton((CharSequence) "Yes", (DialogInterface.OnClickListener) new Q1(this, 1));
            jVar.setNegativeButton((CharSequence) "No", (DialogInterface.OnClickListener) new Q1(this, 0));
            jVar.setTitle((CharSequence) "Do you really want to delete following location details ?\n");
            jVar.show();
        }
    }

    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView((int) R.layout.searchplaces);
        C0000a aVar = new C0000a(19);
        WeakHashMap weakHashMap = C0144b0.f2916a;
        O.u((RelativeLayout) findViewById(R.id.parent), aVar);
        P0 p02 = new P0(getWindow(), getWindow().getDecorView());
        p02.b(7);
        p02.a(true);
        boolean z2 = StaticDeclaration.f4496c;
        getWindow().clearFlags(UserVerificationMethods.USER_VERIFY_PATTERN);
        this.f4554d = (EditText) findViewById(R.id.searchplace);
        this.f4555f = (Button) findViewById(R.id.searchgo);
        this.f4559p = (ListView) findViewById(R.id.lv_place);
        ((Button) findViewById(R.id.addNew)).setOnClickListener(this);
        findViewById(R.id.del).setOnClickListener(this);
        this.f4560q = getIntent();
        g();
        this.f4555f.setOnClickListener(this);
        this.f4559p.setOnItemClickListener(new E(this, 1));
        this.f4554d.clearFocus();
        ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(this.f4554d.getWindowToken(), 0);
        ((InputMethodManager) getSystemService("input_method")).toggleSoftInput(2, 1);
        this.f4554d.addTextChangedListener(new M0(this, 2));
        this.f4554d.setOnFocusChangeListener(new N0(1));
        this.f4554d.setOnClickListener(new O0(1));
        this.f4554d.requestFocus();
    }

    public void showCustomKeyboard(View view) {
        throw null;
    }
}
