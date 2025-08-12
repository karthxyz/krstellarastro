package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* renamed from: androidx.recyclerview.widget.n  reason: case insensitive filesystem */
public final class C0249n extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public boolean f3659a = false;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0251p f3660b;

    public C0249n(C0251p pVar) {
        this.f3660b = pVar;
    }

    public final void onAnimationCancel(Animator animator) {
        this.f3659a = true;
    }

    public final void onAnimationEnd(Animator animator) {
        if (this.f3659a) {
            this.f3659a = false;
            return;
        }
        C0251p pVar = this.f3660b;
        if (((Float) pVar.f3695z.getAnimatedValue()).floatValue() == 0.0f) {
            pVar.f3670A = 0;
            pVar.d(0);
            return;
        }
        pVar.f3670A = 2;
        pVar.f3688s.invalidate();
    }
}
