package com.google.android.material.timepicker;

import K.f;
import K.l;
import android.content.Context;
import android.view.View;
import androidx.core.view.C0143b;

class ClickActionDelegate extends C0143b {
    private final f clickAction;

    public ClickActionDelegate(Context context, int i2) {
        this.clickAction = new f(16, context.getString(i2));
    }

    public void onInitializeAccessibilityNodeInfo(View view, l lVar) {
        super.onInitializeAccessibilityNodeInfo(view, lVar);
        lVar.b(this.clickAction);
    }
}
