package androidx.recyclerview.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;

/* renamed from: androidx.recyclerview.widget.h  reason: case insensitive filesystem */
public final class C0243h extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3611a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0244i f3612b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ViewPropertyAnimator f3613c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ View f3614d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ C0246k f3615e;

    public /* synthetic */ C0243h(C0246k kVar, C0244i iVar, ViewPropertyAnimator viewPropertyAnimator, View view, int i2) {
        this.f3611a = i2;
        this.f3615e = kVar;
        this.f3612b = iVar;
        this.f3613c = viewPropertyAnimator;
        this.f3614d = view;
    }

    public final void onAnimationEnd(Animator animator) {
        switch (this.f3611a) {
            case 0:
                this.f3613c.setListener((Animator.AnimatorListener) null);
                View view = this.f3614d;
                view.setAlpha(1.0f);
                view.setTranslationX(0.0f);
                view.setTranslationY(0.0f);
                C0244i iVar = this.f3612b;
                o0 o0Var = iVar.f3622a;
                C0246k kVar = this.f3615e;
                kVar.c(o0Var);
                kVar.f3643r.remove(iVar.f3622a);
                kVar.i();
                return;
            default:
                this.f3613c.setListener((Animator.AnimatorListener) null);
                View view2 = this.f3614d;
                view2.setAlpha(1.0f);
                view2.setTranslationX(0.0f);
                view2.setTranslationY(0.0f);
                C0244i iVar2 = this.f3612b;
                o0 o0Var2 = iVar2.f3623b;
                C0246k kVar2 = this.f3615e;
                kVar2.c(o0Var2);
                kVar2.f3643r.remove(iVar2.f3623b);
                kVar2.i();
                return;
        }
    }

    public final void onAnimationStart(Animator animator) {
        switch (this.f3611a) {
            case 0:
                o0 o0Var = this.f3612b.f3622a;
                this.f3615e.getClass();
                return;
            default:
                o0 o0Var2 = this.f3612b.f3623b;
                this.f3615e.getClass();
                return;
        }
    }
}
