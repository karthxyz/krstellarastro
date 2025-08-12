package com.google.android.material.search;

import android.animation.ValueAnimator;
import android.view.View;
import com.google.android.material.shape.MaterialShapeDrawable;

public final /* synthetic */ class e implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MaterialShapeDrawable f4241a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f4242b;

    public /* synthetic */ e(View view, MaterialShapeDrawable materialShapeDrawable) {
        this.f4241a = materialShapeDrawable;
        this.f4242b = view;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        SearchBarAnimationHelper.lambda$getExpandedViewBackgroundUpdateListener$1(this.f4241a, this.f4242b, valueAnimator);
    }
}
