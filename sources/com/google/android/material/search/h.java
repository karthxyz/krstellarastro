package com.google.android.material.search;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.C0179x;
import androidx.core.view.L0;

public final /* synthetic */ class h implements C0179x {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ViewGroup.MarginLayoutParams f4247c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f4248d;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ int f4249f;

    public /* synthetic */ h(ViewGroup.MarginLayoutParams marginLayoutParams, int i2, int i3) {
        this.f4247c = marginLayoutParams;
        this.f4248d = i2;
        this.f4249f = i3;
    }

    public final L0 onApplyWindowInsets(View view, L0 l02) {
        return SearchView.lambda$setUpDividerInsetListener$6(this.f4247c, this.f4248d, this.f4249f, view, l02);
    }
}
