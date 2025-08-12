package com.google.android.material.sidesheet;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;

public final /* synthetic */ class c implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SideSheetBehavior f4263a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ViewGroup.MarginLayoutParams f4264b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f4265c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ View f4266d;

    public /* synthetic */ c(SideSheetBehavior sideSheetBehavior, ViewGroup.MarginLayoutParams marginLayoutParams, int i2, View view) {
        this.f4263a = sideSheetBehavior;
        this.f4264b = marginLayoutParams;
        this.f4265c = i2;
        this.f4266d = view;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f4263a.lambda$getCoplanarFinishAnimatorUpdateListener$1(this.f4264b, this.f4265c, this.f4266d, valueAnimator);
    }
}
