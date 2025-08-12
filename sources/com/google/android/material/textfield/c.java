package com.google.android.material.textfield;

import android.animation.ValueAnimator;

public final /* synthetic */ class c implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4275a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ EndIconDelegate f4276b;

    public /* synthetic */ c(EndIconDelegate endIconDelegate, int i2) {
        this.f4275a = i2;
        this.f4276b = endIconDelegate;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f4275a) {
            case 0:
                ((ClearTextEndIconDelegate) this.f4276b).lambda$getAlphaAnimator$3(valueAnimator);
                return;
            case 1:
                ((ClearTextEndIconDelegate) this.f4276b).lambda$getScaleAnimator$4(valueAnimator);
                return;
            default:
                ((DropdownMenuEndIconDelegate) this.f4276b).lambda$getAlphaAnimator$6(valueAnimator);
                return;
        }
    }
}
