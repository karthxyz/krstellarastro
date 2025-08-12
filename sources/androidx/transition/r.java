package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import p.C0379f;

public final class r extends AnimatorListenerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ C0379f f3854a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C0284y f3855b;

    public r(C0284y yVar, C0379f fVar) {
        this.f3855b = yVar;
        this.f3854a = fVar;
    }

    public final void onAnimationEnd(Animator animator) {
        this.f3854a.remove(animator);
        this.f3855b.mCurrentAnimators.remove(animator);
    }

    public final void onAnimationStart(Animator animator) {
        this.f3855b.mCurrentAnimators.add(animator);
    }
}
