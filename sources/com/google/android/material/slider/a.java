package com.google.android.material.slider;

import android.view.ViewTreeObserver;

public final /* synthetic */ class a implements ViewTreeObserver.OnScrollChangedListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BaseSlider f4268a;

    public /* synthetic */ a(BaseSlider baseSlider) {
        this.f4268a = baseSlider;
    }

    public final void onScrollChanged() {
        this.f4268a.updateLabels();
    }
}
