package com.google.android.material.appbar;

import android.animation.ValueAnimator;
import android.graphics.Rect;
import com.google.android.material.internal.ExpandCollapseAnimationHelper;
import com.google.android.material.shape.MaterialShapeDrawable;

public final /* synthetic */ class b implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4193a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f4194b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f4195c;

    public /* synthetic */ b(int i2, Object obj, Object obj2) {
        this.f4193a = i2;
        this.f4194b = obj;
        this.f4195c = obj2;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f4193a) {
            case 0:
                ((AppBarLayout) this.f4194b).lambda$initializeLiftOnScrollWithElevation$1((MaterialShapeDrawable) this.f4195c, valueAnimator);
                return;
            default:
                ((ExpandCollapseAnimationHelper) this.f4194b).lambda$getExpandCollapseAnimator$0((Rect) this.f4195c, valueAnimator);
                return;
        }
    }
}
