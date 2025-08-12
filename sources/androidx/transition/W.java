package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import com.guruvashishta.brahmaved.R;

public final class W extends AnimatorListenerAdapter implements C0282w {

    /* renamed from: a  reason: collision with root package name */
    public final ViewGroup f3814a;

    /* renamed from: b  reason: collision with root package name */
    public final View f3815b;

    /* renamed from: c  reason: collision with root package name */
    public final View f3816c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f3817d = true;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Y f3818e;

    public W(Y y2, ViewGroup viewGroup, View view, View view2) {
        this.f3818e = y2;
        this.f3814a = viewGroup;
        this.f3815b = view;
        this.f3816c = view2;
    }

    public final void a() {
        this.f3816c.setTag(R.id.save_overlay_view, (Object) null);
        this.f3814a.getOverlay().remove(this.f3815b);
        this.f3817d = false;
    }

    public final void onAnimationEnd(Animator animator) {
        a();
    }

    public final void onAnimationPause(Animator animator) {
        this.f3814a.getOverlay().remove(this.f3815b);
    }

    public final void onAnimationResume(Animator animator) {
        View view = this.f3815b;
        if (view.getParent() == null) {
            this.f3814a.getOverlay().add(view);
        } else {
            this.f3818e.cancel();
        }
    }

    public final void onAnimationStart(Animator animator, boolean z2) {
        if (z2) {
            View view = this.f3816c;
            View view2 = this.f3815b;
            view.setTag(R.id.save_overlay_view, view2);
            this.f3814a.getOverlay().add(view2);
            this.f3817d = true;
        }
    }

    public final void onTransitionCancel(C0284y yVar) {
        if (this.f3817d) {
            a();
        }
    }

    public final void onTransitionEnd(C0284y yVar) {
        yVar.removeListener(this);
    }

    public final void onTransitionPause(C0284y yVar) {
    }

    public final void onTransitionResume(C0284y yVar) {
    }

    public final void onTransitionStart(C0284y yVar) {
        throw null;
    }

    public final void onTransitionStart(C0284y yVar, boolean z2) {
    }

    public final void onAnimationEnd(Animator animator, boolean z2) {
        if (!z2) {
            a();
        }
    }

    public final void onTransitionEnd(C0284y yVar, boolean z2) {
        yVar.removeListener(this);
    }
}
