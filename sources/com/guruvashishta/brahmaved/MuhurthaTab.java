package com.guruvashishta.brahmaved;

import A.a;
import C0.m;
import H0.A;
import H0.V;
import H0.X;
import H0.Y;
import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Context;
import android.content.Intent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.Spinner;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import f.C0325n;
import java.util.Calendar;
import java.util.Locale;

public class MuhurthaTab extends C0325n implements View.OnClickListener {

    /* renamed from: t  reason: collision with root package name */
    public static final /* synthetic */ int f4480t = 0;

    /* renamed from: d  reason: collision with root package name */
    public ViewPager f4481d;

    /* renamed from: f  reason: collision with root package name */
    public TabLayout f4482f;
    public X g;

    /* renamed from: i  reason: collision with root package name */
    public Y f4483i;

    /* renamed from: j  reason: collision with root package name */
    public int f4484j = 0;

    /* renamed from: o  reason: collision with root package name */
    public Button f4485o;

    /* renamed from: p  reason: collision with root package name */
    public Button f4486p;

    /* renamed from: q  reason: collision with root package name */
    public Button f4487q;

    /* renamed from: r  reason: collision with root package name */
    public Fragment[] f4488r;

    /* renamed from: s  reason: collision with root package name */
    public Spinner f4489s;

    public final void f() {
        this.f4483i.f670a = Integer.parseInt(a.C(this.f4485o, "-")[0]);
        this.f4483i.f671b = Integer.parseInt(a.C(this.f4485o, "-")[1]);
        this.f4483i.f672c = Integer.parseInt(a.C(this.f4485o, "-")[2]);
        this.f4483i.f673d = Integer.parseInt(a.C(this.f4486p, ":")[0]);
        this.f4483i.f674e = Integer.parseInt(a.C(this.f4486p, ":")[1]);
        this.f4483i.getClass();
        X x2 = new X(this, getSupportFragmentManager(), this.f4482f.getTabCount());
        this.g = x2;
        this.f4481d.setAdapter(x2);
        this.f4481d.setCurrentItem(this.f4484j);
    }

    public final void g(int i2, boolean z2, int i3, int i4, int i5, int i6, int i7) {
        int i8;
        int i9 = i2;
        Calendar instance = Calendar.getInstance();
        instance.set(i5, i4 - 1, i3, i6, i7);
        if (z2) {
            i8 = -1;
        } else {
            i8 = 1;
        }
        if (i9 == 0) {
            instance.add(1, i8);
        } else if (i9 == 1) {
            instance.add(2, i8);
        } else if (i9 == 2) {
            instance.add(6, i8);
        } else if (i9 == 3) {
            instance.add(11, i8);
        } else if (i9 == 4) {
            instance.add(12, i8);
        }
        int i10 = instance.get(5);
        int i11 = instance.get(1);
        int i12 = instance.get(11);
        int i13 = instance.get(12);
        StringBuilder sb = new StringBuilder();
        Locale locale = Locale.US;
        a.z(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i10)}, sb, "-");
        a.z(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(instance.get(2) + 1)}, sb, "-");
        sb.append(i11);
        ((Button) findViewById(R.id.transitdate)).setText(sb.toString());
        StringBuilder sb2 = new StringBuilder();
        a.z(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i12)}, sb2, ":");
        sb2.append(String.format(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, new Object[]{Integer.valueOf(i13)}));
        ((Button) findViewById(R.id.transittime)).setText(sb2.toString());
    }

    public final void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (i3 == -1) {
            this.f4487q.setText(intent.getStringExtra("place"));
            this.f4483i.f675f = intent.getDoubleExtra("longitude", 0.0d);
            this.f4483i.g = intent.getDoubleExtra("latitude", 0.0d);
            this.f4483i.f676h = intent.getDoubleExtra("gmt", 0.0d) * -1.0d;
            this.f4483i.f677i = intent.getDoubleExtra("dst", 0.0d);
            f();
        }
    }

    public final void onBackPressed() {
        super.onBackPressed();
    }

    public void onClick(View view) {
        int selectedItemPosition;
        boolean z2;
        this.f4484j = this.f4481d.getCurrentItem();
        int parseInt = Integer.parseInt(a.C(this.f4485o, "-")[2]);
        int parseInt2 = Integer.parseInt(a.C(this.f4485o, "-")[1]);
        int parseInt3 = Integer.parseInt(a.C(this.f4485o, "-")[0]);
        int parseInt4 = Integer.parseInt(a.C(this.f4486p, ":")[0]);
        int parseInt5 = Integer.parseInt(a.C(this.f4486p, ":")[1]);
        switch (view.getId()) {
            case R.id.nxt /*2131297295*/:
                selectedItemPosition = this.f4489s.getSelectedItemPosition();
                z2 = false;
                break;
            case R.id.pob /*2131297384*/:
                startActivityForResult(new Intent(this, searchPlace.class), 0);
                return;
            case R.id.prev /*2131297396*/:
                selectedItemPosition = this.f4489s.getSelectedItemPosition();
                z2 = true;
                break;
            case R.id.transitdate /*2131297852*/:
                new DatePickerDialog(this, new A(this, 2), parseInt, parseInt2 - 1, parseInt3).show();
                return;
            case R.id.transittime /*2131297865*/:
                new TimePickerDialog(this, new V(this), parseInt4, parseInt5, false).show();
                return;
            default:
                return;
        }
        g(selectedItemPosition, z2, parseInt3, parseInt2, parseInt, parseInt4, parseInt5);
        f();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v4, resolved type: androidx.core.view.M0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v42, resolved type: androidx.core.view.M0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v43, resolved type: androidx.core.view.M0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v44, resolved type: androidx.core.view.O0} */
    /* JADX WARNING: type inference failed for: r1v4, types: [H0.Y, java.lang.Object] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onCreate(android.os.Bundle r8) {
        /*
            r7 = this;
            super.onCreate(r8)
            r8 = 2131492991(0x7f0c007f, float:1.860945E38)
            r7.setContentView((int) r8)
            r8 = 2131297366(0x7f090456, float:1.8212675E38)
            android.view.View r8 = r7.findViewById(r8)
            android.widget.LinearLayout r8 = (android.widget.LinearLayout) r8
            H0.a r0 = new H0.a
            r1 = 9
            r0.<init>(r1)
            java.util.WeakHashMap r1 = androidx.core.view.C0144b0.f2916a
            androidx.core.view.O.u(r8, r0)
            android.view.Window r8 = r7.getWindow()
            android.view.Window r0 = r7.getWindow()
            android.view.View r0 = r0.getDecorView()
            C.j r1 = new C.j
            r1.<init>((android.view.View) r0)
            int r0 = android.os.Build.VERSION.SDK_INT
            r2 = 30
            if (r0 < r2) goto L_0x0041
            androidx.core.view.O0 r0 = new androidx.core.view.O0
            android.view.WindowInsetsController r2 = r8.getInsetsController()
            r0.<init>(r2, r1)
            r0.f2908r = r8
            goto L_0x0050
        L_0x0041:
            r2 = 26
            if (r0 < r2) goto L_0x004b
            androidx.core.view.N0 r0 = new androidx.core.view.N0
            r0.<init>(r8, r1)
            goto L_0x0050
        L_0x004b:
            androidx.core.view.M0 r0 = new androidx.core.view.M0
            r0.<init>(r8, r1)
        L_0x0050:
            r8 = 7
            r0.D(r8)
            r8 = 1
            r0.A(r8)
            C0.m r8 = new C0.m
            r8.<init>((android.content.Context) r7)
            java.lang.String r0 = "screenON"
            boolean r0 = r8.Q(r0)
            r1 = 128(0x80, float:1.794E-43)
            if (r0 == 0) goto L_0x006f
            android.view.Window r0 = r7.getWindow()
            r0.addFlags(r1)
            goto L_0x0076
        L_0x006f:
            android.view.Window r0 = r7.getWindow()
            r0.clearFlags(r1)
        L_0x0076:
            android.content.ContentValues r8 = r8.S()
            I0.l r0 = new I0.l
            r0.<init>()
            H0.Y r1 = new H0.Y
            r1.<init>()
            r7.f4483i = r1
            int r2 = r0.f1314e
            r1.f670a = r2
            int r2 = r0.f1313d
            r1.f671b = r2
            int r2 = r0.f1312c
            r1.f672c = r2
            java.lang.String r2 = "longitude"
            java.lang.Double r2 = r8.getAsDouble(r2)
            double r2 = r2.doubleValue()
            r1.f675f = r2
            H0.Y r1 = r7.f4483i
            java.lang.String r2 = "latitude"
            java.lang.Double r2 = r8.getAsDouble(r2)
            double r2 = r2.doubleValue()
            r1.g = r2
            H0.Y r1 = r7.f4483i
            java.lang.String r2 = "gmt"
            r3 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            double r2 = A.a.f(r8, r2, r3)
            r1.f676h = r2
            double r1 = r0.f1310a
            H0.Y r3 = r7.f4483i
            double r3 = r3.f676h
            r5 = 4627448617123184640(0x4038000000000000, double:24.0)
            double r3 = r3 / r5
            double r1 = r1 - r3
            r0.j(r1)
            H0.Y r1 = r7.f4483i
            java.lang.String r2 = "dst"
            java.lang.Double r2 = r8.getAsDouble(r2)
            double r2 = r2.doubleValue()
            r1.f677i = r2
            double r0 = r0.f1315f
            H0.Y r2 = r7.f4483i
            int r3 = (int) r0
            r2.f673d = r3
            double r3 = (double) r3
            double r0 = r0 - r3
            r3 = 4633641066610819072(0x404e000000000000, double:60.0)
            double r0 = r0 * r3
            int r0 = (int) r0
            r2.f674e = r0
            r0 = 2131297852(0x7f09063c, float:1.821366E38)
            android.view.View r0 = r7.findViewById(r0)
            android.widget.Button r0 = (android.widget.Button) r0
            r7.f4485o = r0
            r0 = 2131297865(0x7f090649, float:1.8213687E38)
            android.view.View r0 = r7.findViewById(r0)
            android.widget.Button r0 = (android.widget.Button) r0
            r7.f4486p = r0
            android.widget.Button r0 = r7.f4485o
            r0.setOnClickListener(r7)
            android.widget.Button r0 = r7.f4486p
            r0.setOnClickListener(r7)
            android.widget.Button r0 = r7.f4485o
            H0.Y r1 = r7.f4483i
            int r2 = r1.f670a
            int r3 = r1.f671b
            int r1 = r1.f672c
            java.lang.String r1 = C0.m.G(r2, r3, r1)
            r0.setText(r1)
            android.widget.Button r0 = r7.f4486p
            H0.Y r1 = r7.f4483i
            int r2 = r1.f673d
            int r1 = r1.f674e
            r3 = -1
            java.lang.String r1 = C0.m.I(r2, r1, r3)
            r0.setText(r1)
            r0 = 2131297384(0x7f090468, float:1.8212711E38)
            android.view.View r0 = r7.findViewById(r0)
            android.widget.Button r0 = (android.widget.Button) r0
            r7.f4487q = r0
            java.lang.String r1 = "place"
            java.lang.String r8 = r8.getAsString(r1)
            r0.setText(r8)
            r8 = 2131297396(0x7f090474, float:1.8212736E38)
            android.view.View r8 = r7.findViewById(r8)
            android.widget.Button r8 = (android.widget.Button) r8
            r0 = 2131297295(0x7f09040f, float:1.821253E38)
            android.view.View r0 = r7.findViewById(r0)
            android.widget.Button r0 = (android.widget.Button) r0
            android.widget.Button r1 = r7.f4487q
            r1.setOnClickListener(r7)
            r8.setOnClickListener(r7)
            r0.setOnClickListener(r7)
            r8 = 2131297854(0x7f09063e, float:1.8213665E38)
            android.view.View r8 = r7.findViewById(r8)
            android.widget.Spinner r8 = (android.widget.Spinner) r8
            r7.f4489s = r8
            r8 = 2131297659(0x7f09057b, float:1.821327E38)
            android.view.View r8 = r7.findViewById(r8)
            com.google.android.material.tabs.TabLayout r8 = (com.google.android.material.tabs.TabLayout) r8
            r7.f4482f = r8
            r0 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r8.setTabTextColors(r0, r3)
            com.google.android.material.tabs.TabLayout r8 = r7.f4482f
            com.google.android.material.tabs.TabLayout$Tab r0 = r8.newTab()
            android.content.res.Resources r1 = r7.getResources()
            r2 = 2131886605(0x7f12020d, float:1.9407794E38)
            java.lang.String r1 = r1.getString(r2)
            com.google.android.material.tabs.TabLayout$Tab r0 = r0.setText((java.lang.CharSequence) r1)
            r8.addTab(r0)
            com.google.android.material.tabs.TabLayout r8 = r7.f4482f
            com.google.android.material.tabs.TabLayout$Tab r0 = r8.newTab()
            android.content.res.Resources r1 = r7.getResources()
            r2 = 2131886838(0x7f1202f6, float:1.9408266E38)
            java.lang.String r1 = r1.getString(r2)
            com.google.android.material.tabs.TabLayout$Tab r0 = r0.setText((java.lang.CharSequence) r1)
            r8.addTab(r0)
            r8 = 2131297360(0x7f090450, float:1.8212663E38)
            android.view.View r8 = r7.findViewById(r8)
            androidx.viewpager.widget.ViewPager r8 = (androidx.viewpager.widget.ViewPager) r8
            r7.f4481d = r8
            H0.X r8 = new H0.X
            androidx.fragment.app.X r0 = r7.getSupportFragmentManager()
            com.google.android.material.tabs.TabLayout r1 = r7.f4482f
            int r1 = r1.getTabCount()
            r8.<init>(r7, r0, r1)
            r7.g = r8
            com.google.android.material.tabs.TabLayout r8 = r7.f4482f
            int r8 = r8.getTabCount()
            androidx.fragment.app.Fragment[] r8 = new androidx.fragment.app.Fragment[r8]
            r7.f4488r = r8
            androidx.viewpager.widget.ViewPager r8 = r7.f4481d
            H0.X r0 = r7.g
            r8.setAdapter(r0)
            androidx.viewpager.widget.ViewPager r8 = r7.f4481d
            com.google.android.material.tabs.TabLayout$TabLayoutOnPageChangeListener r0 = new com.google.android.material.tabs.TabLayout$TabLayoutOnPageChangeListener
            com.google.android.material.tabs.TabLayout r1 = r7.f4482f
            r0.<init>(r1)
            java.util.ArrayList r1 = r8.f3981c0
            if (r1 != 0) goto L_0x01e0
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r8.f3981c0 = r1
        L_0x01e0:
            java.util.ArrayList r8 = r8.f3981c0
            r8.add(r0)
            com.google.android.material.tabs.TabLayout r8 = r7.f4482f
            H0.W r0 = new H0.W
            r0.<init>(r7)
            r8.addOnTabSelectedListener((com.google.android.material.tabs.TabLayout.OnTabSelectedListener) r0)
            r7.f()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.guruvashishta.brahmaved.MuhurthaTab.onCreate(android.os.Bundle):void");
    }

    public final boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.back, menu);
        return super.onCreateOptionsMenu(menu);
    }

    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        this.f4484j = this.f4481d.getCurrentItem();
        if (menuItem.getItemId() == R.id.action_back) {
            super.onBackPressed();
            return true;
        } else if (menuItem.getItemId() != R.id.screenShot) {
            return true;
        } else {
            View view = this.f4488r[this.f4484j].getView();
            if (view == null) {
                return false;
            }
            view.measure(0, 0);
            new m((Context) this).S0(view, getWindow().getDecorView().getBackground(), this);
            return true;
        }
    }
}
