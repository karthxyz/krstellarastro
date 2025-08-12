package com.guruvashishta.brahmaved;

import A.a;
import A.i;
import C0.m;
import H0.C0044o1;
import H0.C0047p1;
import H0.C0050q1;
import H0.C0052r1;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import f.C0325n;

public class Tabs extends C0325n implements View.OnClickListener {

    /* renamed from: w  reason: collision with root package name */
    public static final /* synthetic */ int f4505w = 0;

    /* renamed from: d  reason: collision with root package name */
    public TabLayout f4506d;

    /* renamed from: f  reason: collision with root package name */
    public ViewPager2 f4507f;
    public C0050q1 g;

    /* renamed from: i  reason: collision with root package name */
    public C0050q1 f4508i;

    /* renamed from: j  reason: collision with root package name */
    public int f4509j = 0;

    /* renamed from: o  reason: collision with root package name */
    public int f4510o = 4;

    /* renamed from: p  reason: collision with root package name */
    public int f4511p = 3;

    /* renamed from: q  reason: collision with root package name */
    public Button f4512q;

    /* renamed from: r  reason: collision with root package name */
    public Button f4513r;

    /* renamed from: s  reason: collision with root package name */
    public Fragment[] f4514s;

    /* renamed from: t  reason: collision with root package name */
    public m f4515t;

    /* renamed from: u  reason: collision with root package name */
    public boolean f4516u = false;

    /* renamed from: v  reason: collision with root package name */
    public Spinner f4517v;

    public final void f() {
        int i2;
        View customView;
        this.f4508i.f1031a = Integer.parseInt(a.C(this.f4512q, "-")[0]);
        this.f4508i.f1032b = Integer.parseInt(a.C(this.f4512q, "-")[1]);
        this.f4508i.f1033c = Integer.parseInt(a.C(this.f4512q, "-")[2]);
        this.f4508i.f1035e = Integer.parseInt(a.C(this.f4513r, ":")[0]);
        this.f4508i.f1036f = Integer.parseInt(a.C(this.f4513r, ":")[1]);
        try {
            this.f4508i.g = Integer.parseInt(this.f4513r.getText().toString().split(":")[2]);
        } catch (ArrayIndexOutOfBoundsException unused) {
            this.f4508i.g = 0;
        }
        if (this.f4516u) {
            i2 = 10;
        } else {
            i2 = 21;
        }
        this.f4514s = new Fragment[i2];
        this.f4509j = this.f4507f.getCurrentItem();
        this.f4507f.setAdapter(new C0052r1(this, this, i2));
        this.f4507f.setOffscreenPageLimit(1);
        new TabLayoutMediator(this.f4506d, this.f4507f, new C0044o1(this)).attach();
        for (int i3 = 0; i3 < this.f4506d.getTabCount(); i3++) {
            TabLayout.Tab tabAt = this.f4506d.getTabAt(i3);
            if (tabAt != null) {
                View inflate = LayoutInflater.from(this).inflate(R.layout.textview_for_tabs, (ViewGroup) null);
                TextView textView = (TextView) inflate.findViewById(R.id.username);
                textView.setAllCaps(false);
                textView.setSingleLine(true);
                inflate.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
                textView.setGravity(1);
                textView.setTextSize(getResources().getDimension(R.dimen.sp5));
                textView.setText(tabAt.getText());
                tabAt.setCustomView(inflate);
            }
        }
        this.f4506d.addOnTabSelectedListener((TabLayout.OnTabSelectedListener) new C0047p1(this));
        TabLayout.Tab tabAt2 = this.f4506d.getTabAt(0);
        if (!(tabAt2 == null || (customView = tabAt2.getCustomView()) == null)) {
            ((TextView) customView.findViewById(R.id.username)).setTextColor(i.getColor(this, R.color.WHITE));
        }
        this.f4507f.setCurrentItem(this.f4509j);
    }

    public final Bundle g() {
        Bundle bundle = new Bundle();
        bundle.putInt("day", this.g.f1031a);
        bundle.putInt("month", this.g.f1032b);
        bundle.putInt("year", this.g.f1033c);
        bundle.putInt("hour", this.g.f1035e);
        bundle.putInt("minute", this.g.f1036f);
        bundle.putInt("second", this.g.g);
        bundle.putDouble("placeLongitude", this.g.f1037h);
        bundle.putDouble("placeLatitude", this.g.f1038i);
        bundle.putDouble("timezone", this.g.f1039j);
        bundle.putDouble("dst", this.g.f1040k);
        bundle.putString("name", this.g.f1041l);
        bundle.putString("gender", this.g.f1042m);
        bundle.putString("placeofbirth", this.g.n);
        bundle.putInt("prashna", this.g.f1034d);
        bundle.putString("filename", this.g.f1043o);
        bundle.putString("notes", this.g.f1044p);
        bundle.putInt("rotation", this.f4517v.getSelectedItemPosition());
        bundle.putInt("transit_day", this.f4508i.f1031a);
        bundle.putInt("transit_month", this.f4508i.f1032b);
        bundle.putInt("transit_year", this.f4508i.f1033c);
        bundle.putInt("transit_hour", this.f4508i.f1035e);
        bundle.putInt("transit_minute", this.f4508i.f1036f);
        bundle.putInt("transit_second", this.f4508i.g);
        bundle.putDouble("transit_placeLongitude", this.g.f1037h);
        bundle.putDouble("transit_placeLatitude", this.g.f1038i);
        bundle.putDouble("transit_timezone", this.g.f1039j);
        bundle.putDouble("transit_dst", this.g.f1040k);
        return bundle;
    }

    public final void onBackPressed() {
        super.onBackPressed();
    }

    /* JADX WARNING: type inference failed for: r0v23, types: [H0.l0, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r5v18, types: [H0.k0, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r5v34, types: [H0.k0, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r4v9, types: [H0.k0, java.lang.Object] */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x04a1  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onClick(android.view.View r23) {
        /*
            r22 = this;
            r7 = r22
            androidx.viewpager2.widget.ViewPager2 r0 = r7.f4507f
            int r0 = r0.getCurrentItem()
            r7.f4509j = r0
            android.widget.Button r0 = r7.f4512q
            java.lang.String r1 = "-"
            java.lang.String[] r0 = A.a.C(r0, r1)
            r2 = 2
            r0 = r0[r2]
            int r4 = java.lang.Integer.parseInt(r0)
            android.widget.Button r0 = r7.f4512q
            java.lang.String[] r0 = A.a.C(r0, r1)
            r3 = 1
            r0 = r0[r3]
            int r0 = java.lang.Integer.parseInt(r0)
            android.widget.Button r5 = r7.f4512q
            java.lang.String[] r5 = A.a.C(r5, r1)
            r6 = 0
            r5 = r5[r6]
            int r8 = java.lang.Integer.parseInt(r5)
            android.widget.Button r5 = r7.f4513r
            java.lang.String r9 = ":"
            java.lang.String[] r5 = A.a.C(r5, r9)
            r5 = r5[r6]
            int r5 = java.lang.Integer.parseInt(r5)
            android.widget.Button r10 = r7.f4513r
            java.lang.String[] r10 = A.a.C(r10, r9)
            r10 = r10[r3]
            int r10 = java.lang.Integer.parseInt(r10)
            android.widget.Button r11 = r7.f4513r     // Catch:{ ArrayIndexOutOfBoundsException -> 0x0063 }
            java.lang.CharSequence r11 = r11.getText()     // Catch:{ ArrayIndexOutOfBoundsException -> 0x0063 }
            java.lang.String r11 = r11.toString()     // Catch:{ ArrayIndexOutOfBoundsException -> 0x0063 }
            java.lang.String[] r11 = r11.split(r9)     // Catch:{ ArrayIndexOutOfBoundsException -> 0x0063 }
            r2 = r11[r2]     // Catch:{ ArrayIndexOutOfBoundsException -> 0x0063 }
            int r2 = java.lang.Integer.parseInt(r2)     // Catch:{ ArrayIndexOutOfBoundsException -> 0x0063 }
            r11 = r2
            goto L_0x0064
        L_0x0063:
            r11 = r6
        L_0x0064:
            int r2 = r23.getId()
            r12 = 4633641066610819072(0x404e000000000000, double:60.0)
            switch(r2) {
                case 2131296474: goto L_0x0561;
                case 2131297285: goto L_0x04d8;
                case 2131297568: goto L_0x009d;
                case 2131297852: goto L_0x0085;
                case 2131297865: goto L_0x006f;
                default: goto L_0x006d;
            }
        L_0x006d:
            goto L_0x0564
        L_0x006f:
            H0.a0 r0 = new H0.a0
            C.j r3 = new C.j
            r1 = 7
            r3.<init>((java.lang.Object) r7, (int) r1)
            r1 = r0
            r2 = r22
            r4 = r5
            r5 = r10
            r6 = r11
            r1.<init>(r2, r3, r4, r5, r6)
            r0.show()
            goto L_0x0564
        L_0x0085:
            android.app.DatePickerDialog r9 = new android.app.DatePickerDialog
            H0.A r5 = new H0.A
            r1 = 8
            r5.<init>(r7, r1)
            int r0 = r0 - r3
            r1 = r9
            r2 = r22
            r3 = r5
            r5 = r0
            r6 = r8
            r1.<init>(r2, r3, r4, r5, r6)
            r9.show()
            goto L_0x0564
        L_0x009d:
            androidx.fragment.app.Fragment[] r0 = r7.f4514s
            int r1 = r7.f4509j
            r0 = r0[r1]
            android.view.View r0 = r0.getView()
            if (r0 != 0) goto L_0x00ab
            goto L_0x0564
        L_0x00ab:
            android.view.Window r1 = r22.getWindow()
            android.view.View r1 = r1.getDecorView()
            android.graphics.drawable.Drawable r1 = r1.getBackground()
            C0.m r2 = new C0.m
            r2.<init>((android.content.Context) r7)
            int r4 = r7.f4509j
            int r5 = r7.f4510o
            if (r4 != r5) goto L_0x0173
            java.lang.String r4 = "android.permission.WRITE_EXTERNAL_STORAGE"
            int r5 = A.i.checkSelfPermission(r7, r4)     // Catch:{ OutOfMemoryError -> 0x0170, Exception -> 0x00d2 }
            if (r5 == 0) goto L_0x00d5
            java.lang.String[] r4 = new java.lang.String[]{r4}     // Catch:{ OutOfMemoryError -> 0x0170, Exception -> 0x00d2 }
            z.C0488f.a(r7, r4, r6)     // Catch:{ OutOfMemoryError -> 0x0170, Exception -> 0x00d2 }
            goto L_0x00d5
        L_0x00d2:
            r0 = move-exception
            goto L_0x0155
        L_0x00d5:
            int r4 = r0.getHeight()     // Catch:{ OutOfMemoryError -> 0x0170, Exception -> 0x00d2 }
            int r5 = r0.getWidth()     // Catch:{ OutOfMemoryError -> 0x0170, Exception -> 0x00d2 }
            r0.measure(r6, r6)     // Catch:{ OutOfMemoryError -> 0x0170, Exception -> 0x00d2 }
            int r6 = r0.getMeasuredHeight()     // Catch:{ OutOfMemoryError -> 0x0170, Exception -> 0x00d2 }
            if (r4 >= r6) goto L_0x00ea
            int r4 = r0.getMeasuredHeight()     // Catch:{ OutOfMemoryError -> 0x0170, Exception -> 0x00d2 }
        L_0x00ea:
            int r6 = r0.getMeasuredWidth()     // Catch:{ OutOfMemoryError -> 0x0170, Exception -> 0x00d2 }
            if (r5 >= r6) goto L_0x00f4
            int r5 = r0.getMeasuredWidth()     // Catch:{ OutOfMemoryError -> 0x0170, Exception -> 0x00d2 }
        L_0x00f4:
            r6 = 1073741824(0x40000000, float:2.0)
            int r5 = android.view.View.MeasureSpec.makeMeasureSpec(r5, r6)     // Catch:{ OutOfMemoryError -> 0x0170, Exception -> 0x00d2 }
            int r4 = android.view.View.MeasureSpec.makeMeasureSpec(r4, r6)     // Catch:{ OutOfMemoryError -> 0x0170, Exception -> 0x00d2 }
            r0.measure(r5, r4)     // Catch:{ OutOfMemoryError -> 0x0170, Exception -> 0x00d2 }
            int r4 = r0.getMeasuredWidth()     // Catch:{ OutOfMemoryError -> 0x0170, Exception -> 0x00d2 }
            int r5 = r0.getMeasuredHeight()     // Catch:{ OutOfMemoryError -> 0x0170, Exception -> 0x00d2 }
            android.graphics.Bitmap$Config r6 = android.graphics.Bitmap.Config.ARGB_8888     // Catch:{ OutOfMemoryError -> 0x0170, Exception -> 0x00d2 }
            android.graphics.Bitmap r4 = android.graphics.Bitmap.createBitmap(r4, r5, r6)     // Catch:{ OutOfMemoryError -> 0x0170, Exception -> 0x00d2 }
            android.graphics.Canvas r5 = new android.graphics.Canvas     // Catch:{ OutOfMemoryError -> 0x0170, Exception -> 0x00d2 }
            r5.<init>(r4)     // Catch:{ OutOfMemoryError -> 0x0170, Exception -> 0x00d2 }
            r1.draw(r5)     // Catch:{ OutOfMemoryError -> 0x0170, Exception -> 0x00d2 }
            r0.draw(r5)     // Catch:{ OutOfMemoryError -> 0x0170, Exception -> 0x00d2 }
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream     // Catch:{ OutOfMemoryError -> 0x0170, Exception -> 0x00d2 }
            r0.<init>()     // Catch:{ OutOfMemoryError -> 0x0170, Exception -> 0x00d2 }
            android.graphics.Bitmap$CompressFormat r1 = android.graphics.Bitmap.CompressFormat.JPEG     // Catch:{ OutOfMemoryError -> 0x0170, Exception -> 0x00d2 }
            r5 = 50
            r4.compress(r1, r5, r0)     // Catch:{ OutOfMemoryError -> 0x0170, Exception -> 0x00d2 }
            android.content.Intent r0 = new android.content.Intent     // Catch:{ OutOfMemoryError -> 0x0170, Exception -> 0x00d2 }
            java.lang.String r1 = "android.intent.action.SEND"
            r0.<init>(r1)     // Catch:{ OutOfMemoryError -> 0x0170, Exception -> 0x00d2 }
            java.lang.String r1 = "image/jpeg"
            r0.setType(r1)     // Catch:{ OutOfMemoryError -> 0x0170, Exception -> 0x00d2 }
            java.io.File r1 = r2.P0(r4)     // Catch:{ OutOfMemoryError -> 0x0170, Exception -> 0x00d2 }
            if (r1 == 0) goto L_0x014a
            r2 = 3
            r0.addFlags(r2)     // Catch:{ OutOfMemoryError -> 0x0170, Exception -> 0x00d2 }
            java.lang.String r2 = "android.intent.extra.STREAM"
            android.net.Uri r1 = androidx.core.content.FileProvider.d(r7, r1)     // Catch:{ OutOfMemoryError -> 0x0170, Exception -> 0x00d2 }
            r0.putExtra(r2, r1)     // Catch:{ OutOfMemoryError -> 0x0170, Exception -> 0x00d2 }
            r7.startActivity(r0)     // Catch:{ OutOfMemoryError -> 0x0170, Exception -> 0x00d2 }
            goto L_0x0564
        L_0x014a:
            java.lang.String r0 = "Could not create screen shot"
            android.widget.Toast r0 = android.widget.Toast.makeText(r7, r0, r3)     // Catch:{ OutOfMemoryError -> 0x0170, Exception -> 0x00d2 }
            r0.show()     // Catch:{ OutOfMemoryError -> 0x0170, Exception -> 0x00d2 }
            goto L_0x0564
        L_0x0155:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Could not create screen shot: "
            r1.<init>(r2)
            java.lang.String r0 = r0.toString()
            r1.append(r0)
            java.lang.String r0 = r1.toString()
        L_0x0167:
            android.widget.Toast r0 = android.widget.Toast.makeText(r7, r0, r3)
            r0.show()
            goto L_0x0564
        L_0x0170:
            java.lang.String r0 = "Not sufficient Memory available, hence cannot continue"
            goto L_0x0167
        L_0x0173:
            int r5 = r7.f4511p
            if (r4 != r5) goto L_0x04d3
            H0.l0 r0 = new H0.l0
            r0.<init>()
            r0.n = r7
            android.os.Bundle r4 = r22.g()
            java.lang.String r5 = "layout_inflater"
            java.lang.Object r5 = r7.getSystemService(r5)
            android.view.LayoutInflater r5 = (android.view.LayoutInflater) r5
            r0.f964o = r5
            r6 = 2131493026(0x7f0c00a2, float:1.860952E38)
            r8 = 0
            android.view.View r5 = r5.inflate(r6, r8)
            r0.f963m = r5
            C0.m r5 = new C0.m
            r5.<init>((android.content.Context) r7)
            r0.f955d = r5
            H0.b r5 = new H0.b
            r5.<init>(r7)
            r0.f956e = r5
            H0.k0 r5 = new H0.k0
            r5.<init>()
            r0.f952a = r5
            java.lang.String r6 = "name"
            java.lang.String r8 = ""
            java.lang.String r6 = r4.getString(r6, r8)
            r5.f920a = r6
            H0.k0 r5 = r0.f952a
            java.lang.String r6 = "gender"
            java.lang.String r6 = r4.getString(r6, r8)
            r5.f922c = r6
            H0.k0 r5 = r0.f952a
            java.lang.String r6 = "placeofbirth"
            java.lang.String r6 = r4.getString(r6, r8)
            r5.f923d = r6
            H0.k0 r5 = r0.f952a
            java.lang.String r6 = "filename"
            java.lang.String r6 = r4.getString(r6, r8)
            r5.f921b = r6
            H0.k0 r5 = r0.f952a
            java.lang.String r6 = "day"
            int r6 = r4.getInt(r6)
            r5.f924e = r6
            H0.k0 r5 = r0.f952a
            java.lang.String r6 = "month"
            int r6 = r4.getInt(r6)
            r5.f925f = r6
            H0.k0 r5 = r0.f952a
            java.lang.String r6 = "year"
            int r6 = r4.getInt(r6)
            r5.g = r6
            H0.k0 r5 = r0.f952a
            java.lang.String r6 = "hour"
            int r6 = r4.getInt(r6)
            r5.f926h = r6
            H0.k0 r5 = r0.f952a
            java.lang.String r6 = "minute"
            int r6 = r4.getInt(r6)
            r5.f927i = r6
            H0.k0 r5 = r0.f952a
            java.lang.String r6 = "second"
            int r6 = r4.getInt(r6)
            r5.f928j = r6
            H0.k0 r5 = r0.f952a
            java.lang.String r6 = "placeLongitude"
            double r8 = r4.getDouble(r6)
            r5.f930l = r8
            H0.k0 r5 = r0.f952a
            java.lang.String r6 = "placeLatitude"
            double r8 = r4.getDouble(r6)
            r5.f931m = r8
            H0.k0 r5 = r0.f952a
            java.lang.String r6 = "timezone"
            double r8 = r4.getDouble(r6)
            r5.n = r8
            H0.k0 r5 = r0.f952a
            java.lang.String r6 = "dst"
            double r8 = r4.getDouble(r6)
            r5.f932o = r8
            H0.k0 r5 = r0.f952a
            java.lang.String r8 = "rp"
            double r8 = r4.getDouble(r8)
            r5.f933p = r8
            H0.k0 r5 = r0.f952a
            java.lang.String r8 = "prashna"
            int r8 = r4.getInt(r8)
            r5.f929k = r8
            H0.k0 r5 = new H0.k0
            r5.<init>()
            r0.f954c = r5
            java.lang.String r8 = "transit_day"
            int r8 = r4.getInt(r8)
            r5.f924e = r8
            H0.k0 r5 = r0.f954c
            java.lang.String r8 = "transit_month"
            int r8 = r4.getInt(r8)
            r5.f925f = r8
            H0.k0 r5 = r0.f954c
            java.lang.String r8 = "transit_year"
            int r8 = r4.getInt(r8)
            r5.g = r8
            H0.k0 r5 = r0.f954c
            java.lang.String r8 = "transit_hour"
            int r8 = r4.getInt(r8)
            r5.f926h = r8
            H0.k0 r5 = r0.f954c
            java.lang.String r8 = "transit_minute"
            int r8 = r4.getInt(r8)
            r5.f927i = r8
            H0.k0 r5 = r0.f954c
            java.lang.String r8 = "transit_second"
            int r8 = r4.getInt(r8)
            r5.f928j = r8
            H0.k0 r5 = r0.f954c
            java.lang.String r8 = "transit_placeLongitude"
            double r8 = r4.getDouble(r8)
            r5.f930l = r8
            H0.k0 r5 = r0.f954c
            java.lang.String r8 = "transit_placeLatitude"
            double r8 = r4.getDouble(r8)
            r5.f931m = r8
            H0.k0 r5 = r0.f954c
            java.lang.String r8 = "transit_timezone"
            double r8 = r4.getDouble(r8)
            r5.n = r8
            H0.k0 r5 = r0.f954c
            java.lang.String r8 = "transit_dst"
            double r8 = r4.getDouble(r8)
            r5.f932o = r8
            H0.k0 r4 = r0.f952a
            int r5 = r4.f926h
            double r8 = (double) r5
            int r5 = r4.f927i
            double r10 = (double) r5
            double r10 = r10 / r12
            double r10 = r10 + r8
            int r5 = r4.f928j
            double r8 = (double) r5
            r14 = 4660134898793709568(0x40ac200000000000, double:3600.0)
            double r8 = r8 / r14
            double r20 = r8 + r10
            I0.l r5 = new I0.l
            H0.k0 r8 = r0.f952a
            int r9 = r8.g
            int r10 = r8.f925f
            int r8 = r8.f924e
            r16 = r5
            r17 = r9
            r18 = r10
            r19 = r8
            r16.<init>(r17, r18, r19, r20)
            r4.f936s = r5
            H0.k0 r4 = r0.f954c
            int r5 = r4.f926h
            double r8 = (double) r5
            int r5 = r4.f927i
            double r10 = (double) r5
            double r10 = r10 / r12
            double r10 = r10 + r8
            int r5 = r4.f928j
            double r8 = (double) r5
            double r8 = r8 / r14
            double r18 = r8 + r10
            I0.l r5 = new I0.l
            H0.k0 r8 = r0.f954c
            int r15 = r8.g
            int r9 = r8.f925f
            int r8 = r8.f924e
            r14 = r5
            r16 = r9
            r17 = r8
            r14.<init>(r15, r16, r17, r18)
            r4.f936s = r5
            H0.k0 r4 = new H0.k0
            r4.<init>()
            r0.f953b = r4
            C0.m r4 = r0.f955d
            android.content.ContentValues r4 = r4.S()
            H0.k0 r5 = r0.f952a
            java.lang.String r5 = r5.f921b
            java.lang.String r14 = "place"
            java.lang.String r15 = "gmt"
            java.lang.String r8 = "latitude"
            java.lang.String r9 = "longitude"
            if (r5 == 0) goto L_0x0429
            boolean r5 = r5.isEmpty()
            if (r5 != 0) goto L_0x0429
            C0.m r5 = r0.f955d
            H0.k0 r10 = r0.f952a
            java.lang.String r10 = r10.f921b
            android.content.ContentValues r5 = r5.j0(r10)
            H0.k0 r10 = r0.f952a
            C0.m r11 = r0.f955d
            java.lang.String r3 = r10.f921b
            double r12 = r11.P(r3)
            r10.f934q = r12
            H0.k0 r3 = r0.f952a
            if (r5 == 0) goto L_0x03c3
            java.lang.String r10 = "RP"
            java.lang.Double r10 = r5.getAsDouble(r10)
            double r10 = r10.doubleValue()
            r3.f933p = r10
            H0.k0 r3 = r0.f953b
            java.lang.String r10 = "rplongitude"
            double r9 = H0.C0034l0.h(r5, r4, r10, r9)
            r3.f930l = r9
            H0.k0 r3 = r0.f953b
            java.lang.String r9 = "rplatitude"
            double r8 = H0.C0034l0.h(r5, r4, r9, r8)
            r3.f931m = r8
            H0.k0 r3 = r0.f953b
            java.lang.String r8 = "rptimezone"
            double r8 = H0.C0034l0.h(r5, r4, r8, r15)
            r3.n = r8
            H0.k0 r3 = r0.f953b
            java.lang.String r8 = "rpdst"
            double r8 = H0.C0034l0.h(r5, r4, r8, r6)
            r3.f932o = r8
            H0.k0 r3 = r0.f953b
            java.lang.String r6 = "rpplaceofbirth"
            boolean r8 = r5.containsKey(r6)
            if (r8 == 0) goto L_0x0382
            java.lang.String r4 = r5.getAsString(r6)
            goto L_0x0386
        L_0x0382:
            java.lang.String r4 = r4.getAsString(r14)
        L_0x0386:
            r3.f923d = r4
            H0.k0 r3 = r0.f953b
            I0.l r4 = new I0.l
            r4.<init>()
            r3.f936s = r4
            H0.k0 r3 = r0.f953b
            I0.l r3 = r3.f936s
            H0.k0 r4 = r0.f952a
            double r4 = r4.f933p
            r3.j(r4)
            H0.k0 r3 = r0.f953b
            I0.l r4 = r3.f936s
            double r5 = r4.f1315f
            int r8 = (int) r5
            double r9 = (double) r8
            double r5 = r5 - r9
            r9 = 4633641066610819072(0x404e000000000000, double:60.0)
            double r5 = r5 * r9
            int r11 = (int) r5
            double r12 = (double) r11
            double r5 = r5 - r12
            double r5 = r5 * r9
            int r5 = (int) r5
            r6 = 1
            int r5 = r5 + r6
            r3.f928j = r5
            int r5 = r4.f1314e
            r3.f924e = r5
            int r5 = r4.f1313d
            r3.f925f = r5
            int r4 = r4.f1312c
            r3.g = r4
            r3.f926h = r8
            r3.f927i = r11
            goto L_0x0497
        L_0x03c3:
            r10 = 0
            r3.f933p = r10
            H0.k0 r3 = r0.f953b
            java.lang.Double r5 = r4.getAsDouble(r9)
            double r9 = r5.doubleValue()
            r3.f930l = r9
            H0.k0 r3 = r0.f953b
            java.lang.Double r5 = r4.getAsDouble(r8)
            double r8 = r5.doubleValue()
            r3.f931m = r8
            H0.k0 r3 = r0.f953b
            r8 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            double r8 = A.a.f(r4, r15, r8)
            r3.n = r8
            H0.k0 r3 = r0.f953b
            java.lang.Double r5 = r4.getAsDouble(r6)
            double r5 = r5.doubleValue()
            r3.f932o = r5
            H0.k0 r3 = r0.f953b
            java.lang.String r4 = r4.getAsString(r14)
            r3.f923d = r4
            H0.k0 r3 = r0.f953b
            H0.k0 r4 = r0.f954c
            int r5 = r4.f924e
            r3.f924e = r5
            int r5 = r4.f925f
            r3.f925f = r5
            int r5 = r4.g
            r3.g = r5
            int r5 = r4.f926h
            r3.f926h = r5
            int r5 = r4.f927i
            r3.f927i = r5
            int r4 = r4.f928j
            r3.f928j = r4
            I0.l r4 = new I0.l
            r4.<init>()
            r3.f936s = r4
            H0.k0 r3 = r0.f953b
            I0.l r3 = r3.f936s
            H0.k0 r4 = r0.f954c
            I0.l r4 = r4.f936s
            goto L_0x0492
        L_0x0429:
            H0.k0 r3 = r0.f952a
            r10 = 0
            r3.f934q = r10
            r3.f933p = r10
            H0.k0 r3 = r0.f953b
            java.lang.Double r5 = r4.getAsDouble(r9)
            double r9 = r5.doubleValue()
            r3.f930l = r9
            H0.k0 r3 = r0.f953b
            java.lang.Double r5 = r4.getAsDouble(r8)
            double r8 = r5.doubleValue()
            r3.f931m = r8
            H0.k0 r3 = r0.f953b
            r8 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            double r8 = A.a.f(r4, r15, r8)
            r3.n = r8
            H0.k0 r3 = r0.f953b
            java.lang.Double r5 = r4.getAsDouble(r6)
            double r5 = r5.doubleValue()
            r3.f932o = r5
            H0.k0 r3 = r0.f953b
            java.lang.String r4 = r4.getAsString(r14)
            r3.f923d = r4
            H0.k0 r3 = r0.f953b
            H0.k0 r4 = r0.f954c
            int r5 = r4.f924e
            r3.f924e = r5
            int r5 = r4.f925f
            r3.f925f = r5
            int r5 = r4.g
            r3.g = r5
            int r5 = r4.f926h
            r3.f926h = r5
            int r5 = r4.f927i
            r3.f927i = r5
            int r4 = r4.f928j
            r3.f928j = r4
            I0.l r4 = new I0.l
            r4.<init>()
            r3.f936s = r4
            H0.k0 r3 = r0.f953b
            I0.l r3 = r3.f936s
            H0.k0 r4 = r0.f954c
            I0.l r4 = r4.f936s
        L_0x0492:
            double r4 = r4.f1310a
            r3.j(r4)
        L_0x0497:
            H0.k0 r3 = r0.f952a
            double r3 = r3.f934q
            r5 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 <= 0) goto L_0x04ce
            I0.l r3 = new I0.l
            r3.<init>()
            H0.k0 r4 = r0.f952a
            double r4 = r4.f934q
            r3.j(r4)
            H0.k0 r4 = r0.f952a
            int r5 = r3.f1314e
            r4.f924e = r5
            int r5 = r3.f1313d
            r4.f925f = r5
            int r5 = r3.f1312c
            r4.g = r5
            double r5 = r3.f1315f
            int r3 = (int) r5
            double r8 = (double) r3
            double r5 = r5 - r8
            r8 = 4633641066610819072(0x404e000000000000, double:60.0)
            double r5 = r5 * r8
            int r10 = (int) r5
            double r11 = (double) r10
            double r5 = r5 - r11
            double r5 = r5 * r8
            int r5 = (int) r5
            r4.f926h = r3
            r4.f927i = r10
            r4.f928j = r5
        L_0x04ce:
            r0.d()
            android.view.View r0 = r0.f963m
        L_0x04d3:
            r2.S0(r0, r1, r7)
            goto L_0x0564
        L_0x04d8:
            I0.l r0 = new I0.l
            r0.<init>()
            double r2 = r0.f1310a
            H0.q1 r4 = r7.f4508i
            double r4 = r4.f1039j
            r10 = 4627448617123184640(0x4038000000000000, double:24.0)
            double r4 = r4 / r10
            double r2 = r2 - r4
            r0.j(r2)
            android.widget.Button r2 = r7.f4512q
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.util.Locale r4 = java.util.Locale.US
            int r5 = r0.f1314e
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r8 = 1
            java.lang.Object[] r10 = new java.lang.Object[r8]
            r10[r6] = r5
            java.lang.String r5 = "%02d"
            A.a.z(r4, r5, r10, r3, r1)
            int r10 = r0.f1313d
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            java.lang.Object[] r11 = new java.lang.Object[r8]
            r11[r6] = r10
            A.a.z(r4, r5, r11, r3, r1)
            int r1 = r0.f1312c
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            r2.setText(r1)
            double r0 = r0.f1315f
            int r2 = (int) r0
            double r10 = (double) r2
            double r0 = r0 - r10
            r10 = 4633641066610819072(0x404e000000000000, double:60.0)
            double r0 = r0 * r10
            int r3 = (int) r0
            double r12 = (double) r3
            double r0 = r0 - r12
            double r0 = r0 * r10
            int r0 = (int) r0
            android.widget.Button r1 = r7.f4513r
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r10 = 1
            java.lang.Object[] r11 = new java.lang.Object[r10]
            r11[r6] = r2
            A.a.z(r4, r5, r11, r8, r9)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r3 = new java.lang.Object[r10]
            r3[r6] = r2
            A.a.z(r4, r5, r3, r8, r9)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r2 = new java.lang.Object[r10]
            r2[r6] = r0
            java.lang.String r0 = java.lang.String.format(r4, r5, r2)
            r8.append(r0)
            java.lang.String r0 = r8.toString()
            r1.setText(r0)
            r22.f()
            goto L_0x0564
        L_0x0561:
            super.onBackPressed()
        L_0x0564:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.guruvashishta.brahmaved.Tabs.onClick(android.view.View):void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v4, resolved type: androidx.core.view.M0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v46, resolved type: androidx.core.view.M0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v47, resolved type: androidx.core.view.M0} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v48, resolved type: androidx.core.view.O0} */
    /* JADX WARNING: type inference failed for: r1v11, types: [java.lang.Object, H0.q1] */
    /* JADX WARNING: type inference failed for: r1v30, types: [java.lang.Object, H0.q1] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onCreate(android.os.Bundle r12) {
        /*
            r11 = this;
            super.onCreate(r12)
            r12 = 2131493028(0x7f0c00a4, float:1.8609525E38)
            r11.setContentView((int) r12)
            android.content.Intent r12 = r11.getIntent()
            android.os.Bundle r12 = r12.getExtras()
            C0.m r0 = new C0.m
            r0.<init>((android.content.Context) r11)
            r11.f4515t = r0
            r0 = 2131297366(0x7f090456, float:1.8212675E38)
            android.view.View r0 = r11.findViewById(r0)
            android.widget.LinearLayout r0 = (android.widget.LinearLayout) r0
            H0.a r1 = new H0.a
            r2 = 14
            r1.<init>(r2)
            java.util.WeakHashMap r2 = androidx.core.view.C0144b0.f2916a
            androidx.core.view.O.u(r0, r1)
            android.view.Window r0 = r11.getWindow()
            android.view.Window r1 = r11.getWindow()
            android.view.View r1 = r1.getDecorView()
            C.j r2 = new C.j
            r2.<init>((android.view.View) r1)
            int r1 = android.os.Build.VERSION.SDK_INT
            r3 = 30
            if (r1 < r3) goto L_0x0050
            androidx.core.view.O0 r1 = new androidx.core.view.O0
            android.view.WindowInsetsController r3 = r0.getInsetsController()
            r1.<init>(r3, r2)
            r1.f2908r = r0
            goto L_0x005f
        L_0x0050:
            r3 = 26
            if (r1 < r3) goto L_0x005a
            androidx.core.view.N0 r1 = new androidx.core.view.N0
            r1.<init>(r0, r2)
            goto L_0x005f
        L_0x005a:
            androidx.core.view.M0 r1 = new androidx.core.view.M0
            r1.<init>(r0, r2)
        L_0x005f:
            r0 = 7
            r1.D(r0)
            r0 = 1
            r1.A(r0)
            C0.m r1 = r11.f4515t
            java.lang.String r2 = "screenON"
            boolean r1 = r1.Q(r2)
            r2 = 128(0x80, float:1.794E-43)
            if (r1 == 0) goto L_0x007b
            android.view.Window r1 = r11.getWindow()
            r1.addFlags(r2)
            goto L_0x0082
        L_0x007b:
            android.view.Window r1 = r11.getWindow()
            r1.clearFlags(r2)
        L_0x0082:
            r1 = 2131297137(0x7f090371, float:1.821221E38)
            android.view.View r1 = r11.findViewById(r1)
            android.widget.Spinner r1 = (android.widget.Spinner) r1
            r11.f4517v = r1
            android.widget.ArrayAdapter r1 = new android.widget.ArrayAdapter
            android.content.res.Resources r2 = r11.getResources()
            r3 = 2130903054(0x7f03000e, float:1.7412915E38)
            java.lang.String[] r2 = r2.getStringArray(r3)
            java.util.List r2 = java.util.Arrays.asList(r2)
            r3 = 2131493032(0x7f0c00a8, float:1.8609533E38)
            r1.<init>(r11, r3, r2)
            r1.setDropDownViewResource(r3)
            android.widget.Spinner r2 = r11.f4517v
            r2.setAdapter(r1)
            H0.q1 r1 = new H0.q1
            r1.<init>()
            r11.g = r1
            java.lang.String r2 = "day"
            r3 = 0
            int r2 = r12.getInt(r2, r3)
            r1.f1031a = r2
            H0.q1 r1 = r11.g
            java.lang.String r2 = "month"
            int r2 = r12.getInt(r2, r3)
            r1.f1032b = r2
            H0.q1 r1 = r11.g
            java.lang.String r2 = "year"
            int r2 = r12.getInt(r2, r3)
            r1.f1033c = r2
            H0.q1 r1 = r11.g
            java.lang.String r2 = "hour"
            int r2 = r12.getInt(r2, r3)
            r1.f1035e = r2
            H0.q1 r1 = r11.g
            java.lang.String r2 = "minute"
            int r2 = r12.getInt(r2, r3)
            r1.f1036f = r2
            H0.q1 r1 = r11.g
            java.lang.String r2 = "second"
            int r2 = r12.getInt(r2, r3)
            r1.g = r2
            H0.q1 r1 = r11.g
            java.lang.String r2 = "longitude"
            r3 = 0
            double r5 = r12.getDouble(r2, r3)
            r1.f1037h = r5
            H0.q1 r1 = r11.g
            java.lang.String r5 = "latitude"
            double r6 = r12.getDouble(r5, r3)
            r1.f1038i = r6
            H0.q1 r1 = r11.g
            java.lang.String r6 = "timezone"
            double r7 = r12.getDouble(r6, r3)
            r1.f1039j = r7
            H0.q1 r1 = r11.g
            java.lang.String r7 = "dst"
            double r8 = r12.getDouble(r7, r3)
            r1.f1040k = r8
            H0.q1 r1 = r11.g
            java.lang.String r8 = "name"
            java.lang.String r9 = ""
            java.lang.String r8 = r12.getString(r8, r9)
            r1.f1041l = r8
            H0.q1 r1 = r11.g
            java.lang.String r8 = "placeofbirth"
            java.lang.String r8 = r12.getString(r8, r9)
            r1.n = r8
            H0.q1 r1 = r11.g
            java.lang.String r8 = "gender"
            java.lang.String r8 = r12.getString(r8, r9)
            r1.f1042m = r8
            H0.q1 r1 = r11.g
            java.lang.String r8 = "prashna"
            r10 = -1
            int r8 = r12.getInt(r8, r10)
            r1.f1034d = r8
            H0.q1 r1 = r11.g
            java.lang.String r8 = "filename"
            java.lang.String r8 = r12.getString(r8, r9)
            r1.f1043o = r8
            H0.q1 r1 = r11.g
            java.lang.String r8 = "notes"
            java.lang.String r8 = r12.getString(r8, r9)
            r1.f1044p = r8
            H0.q1 r1 = r11.g
            int r1 = r1.f1034d
            if (r1 == r10) goto L_0x015f
            r11.f4516u = r0
        L_0x015f:
            r0 = 2131297663(0x7f09057f, float:1.8213277E38)
            android.view.View r0 = r11.findViewById(r0)
            com.google.android.material.tabs.TabLayout r0 = (com.google.android.material.tabs.TabLayout) r0
            r11.f4506d = r0
            r1 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r0.setTabTextColors(r1, r10)
            r0 = 2131297360(0x7f090450, float:1.8212663E38)
            android.view.View r0 = r11.findViewById(r0)
            androidx.viewpager2.widget.ViewPager2 r0 = (androidx.viewpager2.widget.ViewPager2) r0
            r11.f4507f = r0
            I0.l r0 = new I0.l
            r0.<init>()
            H0.q1 r1 = new H0.q1
            r1.<init>()
            r11.f4508i = r1
            int r8 = r0.f1314e
            r1.f1031a = r8
            int r8 = r0.f1313d
            r1.f1032b = r8
            int r8 = r0.f1312c
            r1.f1033c = r8
            double r8 = r12.getDouble(r2, r3)
            r1.f1037h = r8
            H0.q1 r1 = r11.f4508i
            double r8 = r12.getDouble(r5, r3)
            r1.f1038i = r8
            H0.q1 r1 = r11.f4508i
            double r5 = r12.getDouble(r6, r3)
            r1.f1039j = r5
            double r1 = r0.f1310a
            H0.q1 r5 = r11.f4508i
            double r5 = r5.f1039j
            r8 = 4627448617123184640(0x4038000000000000, double:24.0)
            double r5 = r5 / r8
            double r1 = r1 - r5
            r0.j(r1)
            H0.q1 r1 = r11.f4508i
            double r2 = r12.getDouble(r7, r3)
            r1.f1040k = r2
            double r0 = r0.f1315f
            H0.q1 r12 = r11.f4508i
            int r2 = (int) r0
            r12.f1035e = r2
            double r2 = (double) r2
            double r0 = r0 - r2
            r2 = 4633641066610819072(0x404e000000000000, double:60.0)
            double r0 = r0 * r2
            int r4 = (int) r0
            r12.f1036f = r4
            double r4 = (double) r4
            double r0 = r0 - r4
            double r0 = r0 * r2
            int r0 = (int) r0
            r12.g = r0
            r12 = 2131297852(0x7f09063c, float:1.821366E38)
            android.view.View r12 = r11.findViewById(r12)
            android.widget.Button r12 = (android.widget.Button) r12
            r11.f4512q = r12
            r12 = 2131297865(0x7f090649, float:1.8213687E38)
            android.view.View r12 = r11.findViewById(r12)
            android.widget.Button r12 = (android.widget.Button) r12
            r11.f4513r = r12
            android.widget.Button r12 = r11.f4512q
            r12.setOnClickListener(r11)
            android.widget.Button r12 = r11.f4513r
            r12.setOnClickListener(r11)
            android.widget.Button r12 = r11.f4512q
            C0.m r0 = r11.f4515t
            H0.q1 r1 = r11.f4508i
            int r2 = r1.f1031a
            int r3 = r1.f1032b
            int r1 = r1.f1033c
            r0.getClass()
            java.lang.String r0 = C0.m.G(r2, r3, r1)
            r12.setText(r0)
            android.widget.Button r12 = r11.f4513r
            C0.m r0 = r11.f4515t
            H0.q1 r1 = r11.f4508i
            int r2 = r1.f1035e
            int r3 = r1.f1036f
            int r1 = r1.g
            r0.getClass()
            java.lang.String r0 = C0.m.I(r2, r3, r1)
            r12.setText(r0)
            r12 = 2131296474(0x7f0900da, float:1.8210866E38)
            android.view.View r12 = r11.findViewById(r12)
            r12.setOnClickListener(r11)
            r12 = 2131297568(0x7f090520, float:1.8213085E38)
            android.view.View r12 = r11.findViewById(r12)
            r12.setOnClickListener(r11)
            r12 = 2131297285(0x7f090405, float:1.821251E38)
            android.view.View r12 = r11.findViewById(r12)
            r12.setOnClickListener(r11)
            android.widget.Spinner r12 = r11.f4517v
            H0.q0 r0 = new H0.q0
            r1 = 2
            r0.<init>(r11, r1)
            r12.setOnItemSelectedListener(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.guruvashishta.brahmaved.Tabs.onCreate(android.os.Bundle):void");
    }
}
