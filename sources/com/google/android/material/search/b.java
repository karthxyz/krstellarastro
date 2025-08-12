package com.google.android.material.search;

import android.animation.ValueAnimator;
import android.view.View;
import com.google.android.material.internal.FadeThroughDrawable;
import h.C0338g;

public final /* synthetic */ class b implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4234a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f4235b;

    public /* synthetic */ b(Object obj, int i2) {
        this.f4234a = i2;
        this.f4235b = obj;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f4234a) {
            case 0:
                ((View) this.f4235b).setAlpha(0.0f);
                return;
            case 1:
                SearchViewAnimationHelper.lambda$addDrawerArrowDrawableAnimatorIfNeeded$3((C0338g) this.f4235b, valueAnimator);
                return;
            default:
                ((FadeThroughDrawable) this.f4235b).setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }
}
