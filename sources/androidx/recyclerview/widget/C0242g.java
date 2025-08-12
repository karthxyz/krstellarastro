package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* renamed from: androidx.recyclerview.widget.g  reason: case insensitive filesystem */
public final class C0242g extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ o0 f3604a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f3605b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ View f3606c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f3607d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f3608e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ C0246k f3609f;

    public C0242g(C0246k kVar, o0 o0Var, int i2, View view, int i3, ViewPropertyAnimator viewPropertyAnimator) {
        this.f3609f = kVar;
        this.f3604a = o0Var;
        this.f3605b = i2;
        this.f3606c = view;
        this.f3607d = i3;
        this.f3608e = viewPropertyAnimator;
    }

    public final void onAnimationCancel(Animator animator) {
        int i2 = this.f3605b;
        View view = this.f3606c;
        if (i2 != 0) {
            view.setTranslationX(0.0f);
        }
        if (this.f3607d != 0) {
            view.setTranslationY(0.0f);
        }
    }

    public final void onAnimationEnd(Animator animator) {
        this.f3608e.setListener((Animator.AnimatorListener) null);
        C0246k kVar = this.f3609f;
        o0 o0Var = this.f3604a;
        kVar.c(o0Var);
        kVar.f3641p.remove(o0Var);
        kVar.i();
    }

    public final void onAnimationStart(Animator animator) {
        this.f3609f.getClass();
    }
}
