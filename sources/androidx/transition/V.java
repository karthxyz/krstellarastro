package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.support.v4.media.session.b;
import android.view.View;
import android.view.ViewGroup;

public final class V extends AnimatorListenerAdapter implements C0282w {

    /* renamed from: a  reason: collision with root package name */
    public final View f3808a;

    /* renamed from: b  reason: collision with root package name */
    public final int f3809b;

    /* renamed from: c  reason: collision with root package name */
    public final ViewGroup f3810c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f3811d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f3812e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f3813f = false;

    public V(int i2, View view) {
        this.f3808a = view;
        this.f3809b = i2;
        this.f3810c = (ViewGroup) view.getParent();
        this.f3811d = true;
        a(true);
    }

    public final void a(boolean z2) {
        ViewGroup viewGroup;
        if (this.f3811d && this.f3812e != z2 && (viewGroup = this.f3810c) != null) {
            this.f3812e = z2;
            b.E(viewGroup, z2);
        }
    }

    public final void onAnimationCancel(Animator animator) {
        this.f3813f = true;
    }

    public final void onAnimationEnd(Animator animator) {
        if (!this.f3813f) {
            M.b(this.f3808a, this.f3809b);
            ViewGroup viewGroup = this.f3810c;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
        a(false);
    }

    public final void onAnimationRepeat(Animator animator) {
    }

    public final void onAnimationStart(Animator animator) {
    }

    public final void onTransitionCancel(C0284y yVar) {
    }

    public final void onTransitionEnd(C0284y yVar) {
        yVar.removeListener(this);
    }

    public final void onTransitionPause(C0284y yVar) {
        a(false);
        if (!this.f3813f) {
            M.b(this.f3808a, this.f3809b);
        }
    }

    public final void onTransitionResume(C0284y yVar) {
        a(true);
        if (!this.f3813f) {
            M.b(this.f3808a, 0);
        }
    }

    public final void onTransitionStart(C0284y yVar) {
        throw null;
    }

    public final void onTransitionStart(C0284y yVar, boolean z2) {
    }

    public final void onAnimationEnd(Animator animator, boolean z2) {
        if (!z2) {
            if (!this.f3813f) {
                M.b(this.f3808a, this.f3809b);
                ViewGroup viewGroup = this.f3810c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            a(false);
        }
    }

    public final void onAnimationStart(Animator animator, boolean z2) {
        if (z2) {
            M.b(this.f3808a, 0);
            ViewGroup viewGroup = this.f3810c;
            if (viewGroup != null) {
                viewGroup.invalidate();
            }
        }
    }

    public final void onTransitionEnd(C0284y yVar, boolean z2) {
        yVar.removeListener(this);
    }
}
