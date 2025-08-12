package com.google.android.material.appbar;

import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import com.google.android.material.shape.MaterialShapeDrawable;

public final /* synthetic */ class a implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AppBarLayout f4188a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ColorStateList f4189b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ColorStateList f4190c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ MaterialShapeDrawable f4191d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Integer f4192e;

    public /* synthetic */ a(AppBarLayout appBarLayout, ColorStateList colorStateList, ColorStateList colorStateList2, MaterialShapeDrawable materialShapeDrawable, Integer num) {
        this.f4188a = appBarLayout;
        this.f4189b = colorStateList;
        this.f4190c = colorStateList2;
        this.f4191d = materialShapeDrawable;
        this.f4192e = num;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f4188a.lambda$initializeLiftOnScrollWithColor$0(this.f4189b, this.f4190c, this.f4191d, this.f4192e, valueAnimator);
    }
}
