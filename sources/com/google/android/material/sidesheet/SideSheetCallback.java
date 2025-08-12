package com.google.android.material.sidesheet;

import android.view.View;

public abstract class SideSheetCallback implements SheetCallback {
    public void onLayout(View view) {
    }

    public abstract void onSlide(View view, float f2);

    public abstract void onStateChanged(View view, int i2);
}
