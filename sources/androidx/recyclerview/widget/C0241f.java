package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* renamed from: androidx.recyclerview.widget.f  reason: case insensitive filesystem */
public final class C0241f extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3598a = 1;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ o0 f3599b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ View f3600c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f3601d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ C0246k f3602e;

    public C0241f(C0246k kVar, o0 o0Var, View view, ViewPropertyAnimator viewPropertyAnimator) {
        this.f3602e = kVar;
        this.f3599b = o0Var;
        this.f3600c = view;
        this.f3601d = viewPropertyAnimator;
    }

    public void onAnimationCancel(Animator animator) {
        switch (this.f3598a) {
            case 1:
                this.f3600c.setAlpha(1.0f);
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    public final void onAnimationEnd(Animator animator) {
        switch (this.f3598a) {
            case 0:
                this.f3601d.setListener((Animator.AnimatorListener) null);
                this.f3600c.setAlpha(1.0f);
                C0246k kVar = this.f3602e;
                o0 o0Var = this.f3599b;
                kVar.c(o0Var);
                kVar.f3642q.remove(o0Var);
                kVar.i();
                return;
            default:
                this.f3601d.setListener((Animator.AnimatorListener) null);
                C0246k kVar2 = this.f3602e;
                o0 o0Var2 = this.f3599b;
                kVar2.c(o0Var2);
                kVar2.f3640o.remove(o0Var2);
                kVar2.i();
                return;
        }
    }

    public final void onAnimationStart(Animator animator) {
        switch (this.f3598a) {
            case 0:
                this.f3602e.getClass();
                return;
            default:
                this.f3602e.getClass();
                return;
        }
    }

    public C0241f(C0246k kVar, o0 o0Var, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.f3602e = kVar;
        this.f3599b = o0Var;
        this.f3601d = viewPropertyAnimator;
        this.f3600c = view;
    }
}
