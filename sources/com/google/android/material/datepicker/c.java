package com.google.android.material.datepicker;

import android.view.View;
import android.widget.EditText;

public final /* synthetic */ class c implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EditText[] f4228a;

    public /* synthetic */ c(EditText[] editTextArr) {
        this.f4228a = editTextArr;
    }

    public final void onFocusChange(View view, boolean z2) {
        d.a(this.f4228a, view, z2);
    }
}
