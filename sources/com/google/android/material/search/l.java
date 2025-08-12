package com.google.android.material.search;

import android.animation.ValueAnimator;
import android.graphics.Rect;

public final /* synthetic */ class l implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SearchViewAnimationHelper f4252a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ float f4253b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ float f4254c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Rect f4255d;

    public /* synthetic */ l(SearchViewAnimationHelper searchViewAnimationHelper, float f2, float f3, Rect rect) {
        this.f4252a = searchViewAnimationHelper;
        this.f4253b = f2;
        this.f4254c = f3;
        this.f4255d = rect;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f4252a.lambda$getRootViewAnimator$2(this.f4253b, this.f4254c, this.f4255d, valueAnimator);
    }
}
