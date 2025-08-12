package com.google.android.material.sidesheet;

import K.p;
import K.x;
import android.view.View;

public final /* synthetic */ class b implements x {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ SideSheetBehavior f4261c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f4262d;

    public /* synthetic */ b(SideSheetBehavior sideSheetBehavior, int i2) {
        this.f4261c = sideSheetBehavior;
        this.f4262d = i2;
    }

    public final boolean perform(View view, p pVar) {
        return this.f4261c.lambda$createAccessibilityViewCommandForState$2(this.f4262d, view, (p) null);
    }
}
