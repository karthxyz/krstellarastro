package androidx.core.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

public final class r0 extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ x0 f2965a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f2966b;

    public r0(View view, x0 x0Var) {
        this.f2965a = x0Var;
        this.f2966b = view;
    }

    public final void onAnimationEnd(Animator animator) {
        x0 x0Var = this.f2965a;
        x0Var.f2987a.d(1.0f);
        t0.e(this.f2966b, x0Var);
    }
}
