package androidx.recyclerview.widget;

import android.animation.ValueAnimator;

/* renamed from: androidx.recyclerview.widget.o  reason: case insensitive filesystem */
public final class C0250o implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0251p f3667a;

    public C0250o(C0251p pVar) {
        this.f3667a = pVar;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int floatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
        C0251p pVar = this.f3667a;
        pVar.f3674c.setAlpha(floatValue);
        pVar.f3675d.setAlpha(floatValue);
        pVar.f3688s.invalidate();
    }
}
