package androidx.core.view;

import android.animation.ValueAnimator;
import android.view.View;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import f.O;
import f.Q;

/* renamed from: androidx.core.view.k0  reason: case insensitive filesystem */
public final /* synthetic */ class C0162k0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2945a = 1;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f2946b;

    public /* synthetic */ C0162k0(ClippableRoundedCornerLayout clippableRoundedCornerLayout) {
        this.f2946b = clippableRoundedCornerLayout;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.f2945a) {
            case 0:
                ((View) ((Q) ((O) this.f2946b).f4755a).f4765d.getParent()).invalidate();
                return;
            default:
                ((ClippableRoundedCornerLayout) this.f2946b).updateCornerRadius(((Float) valueAnimator.getAnimatedValue()).floatValue());
                return;
        }
    }

    public /* synthetic */ C0162k0(O o2, View view) {
        this.f2946b = o2;
    }
}
