package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Paint;
import android.view.View;
import com.guruvashishta.brahmaved.R;

/* renamed from: androidx.transition.g  reason: case insensitive filesystem */
public final class C0267g extends AnimatorListenerAdapter implements C0282w {

    /* renamed from: a  reason: collision with root package name */
    public final View f3839a;

    /* renamed from: b  reason: collision with root package name */
    public boolean f3840b = false;

    public C0267g(View view) {
        this.f3839a = view;
    }

    public final void onAnimationCancel(Animator animator) {
        M.f3802a.B(this.f3839a, 1.0f);
    }

    public final void onAnimationEnd(Animator animator) {
        onAnimationEnd(animator, false);
    }

    public final void onAnimationStart(Animator animator) {
        View view = this.f3839a;
        if (view.hasOverlappingRendering() && view.getLayerType() == 0) {
            this.f3840b = true;
            view.setLayerType(2, (Paint) null);
        }
    }

    public final void onTransitionCancel(C0284y yVar) {
    }

    public final void onTransitionEnd(C0284y yVar) {
        throw null;
    }

    public final void onTransitionEnd(C0284y yVar, boolean z2) {
    }

    public final void onTransitionPause(C0284y yVar) {
        float f2;
        View view = this.f3839a;
        if (view.getVisibility() == 0) {
            f2 = M.f3802a.q(view);
        } else {
            f2 = 0.0f;
        }
        view.setTag(R.id.transition_pause_alpha, Float.valueOf(f2));
    }

    public final void onTransitionResume(C0284y yVar) {
        this.f3839a.setTag(R.id.transition_pause_alpha, (Object) null);
    }

    public final void onTransitionStart(C0284y yVar) {
        throw null;
    }

    public final void onTransitionStart(C0284y yVar, boolean z2) {
    }

    public final void onAnimationEnd(Animator animator, boolean z2) {
        boolean z3 = this.f3840b;
        View view = this.f3839a;
        if (z3) {
            view.setLayerType(0, (Paint) null);
        }
        if (!z2) {
            T t2 = M.f3802a;
            t2.B(view, 1.0f);
            t2.getClass();
        }
    }
}
