package com.guruvashishta.brahmaved;

import A0.o;
import C.j;
import C0.m;
import H0.C0000a;
import I0.l;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.C0144b0;
import androidx.core.view.M0;
import androidx.core.view.O;
import androidx.core.view.O0;
import f.C0325n;
import java.util.WeakHashMap;

public class SearchedMuhurtha extends C0325n {

    /* renamed from: d  reason: collision with root package name */
    public static final /* synthetic */ int f4493d = 0;

    public final void onCreate(Bundle bundle) {
        O0 o02;
        super.onCreate(bundle);
        setContentView((int) R.layout.forshare);
        C0000a aVar = new C0000a(11);
        WeakHashMap weakHashMap = C0144b0.f2916a;
        O.u((LinearLayout) findViewById(R.id.parent), aVar);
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
        Intent intent = getIntent();
        int intExtra = intent.getIntExtra("day", 0);
        int intExtra2 = intent.getIntExtra("month", 0);
        int intExtra3 = intent.getIntExtra("year", 0);
        int intExtra4 = intent.getIntExtra("hour", 0);
        int intExtra5 = intent.getIntExtra("minute", 0);
        int intExtra6 = intent.getIntExtra("second", 0);
        double doubleExtra = intent.getDoubleExtra("longitude", 0.0d);
        double doubleExtra2 = intent.getDoubleExtra("latitude", 0.0d);
        double doubleExtra3 = intent.getDoubleExtra("timezone", 0.0d);
        double doubleExtra4 = intent.getDoubleExtra("dst", 0.0d);
        m mVar = new m((Context) this);
        TextView textView = (TextView) findViewById(R.id.firstTV);
        textView.setVisibility(0);
        TextView textView2 = textView;
        l lVar = new l(intExtra3, intExtra2, intExtra, (((double) intExtra6) / 3600.0d) + (((double) intExtra5) / 60.0d) + ((double) intExtra4));
        textView2.setText(getResources().getString(R.string.muhurtha) + ":" + mVar.k(lVar.f1310a));
        ((LinearLayout) findViewById(R.id.chart)).addView(new o(this, lVar, doubleExtra, doubleExtra2, doubleExtra3, doubleExtra4).g());
    }
}
