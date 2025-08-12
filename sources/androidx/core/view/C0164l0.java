package androidx.core.view;

import android.animation.Animator;
import android.view.View;
import androidx.appcompat.widget.C0094d;
import java.lang.ref.WeakReference;

/* renamed from: androidx.core.view.l0  reason: case insensitive filesystem */
public final class C0164l0 {

    /* renamed from: a  reason: collision with root package name */
    public final WeakReference f2947a;

    public C0164l0(View view) {
        this.f2947a = new WeakReference(view);
    }

    public final void a(float f2) {
        View view = (View) this.f2947a.get();
        if (view != null) {
            view.animate().alpha(f2);
        }
    }

    public final void b() {
        View view = (View) this.f2947a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public final void c(long j2) {
        View view = (View) this.f2947a.get();
        if (view != null) {
            view.animate().setDuration(j2);
        }
    }

    public final void d(C0166m0 m0Var) {
        View view = (View) this.f2947a.get();
        if (view == null) {
            return;
        }
        if (m0Var != null) {
            view.animate().setListener(new C0094d(m0Var, view));
        } else {
            view.animate().setListener((Animator.AnimatorListener) null);
        }
    }

    public final void e(float f2) {
        View view = (View) this.f2947a.get();
        if (view != null) {
            view.animate().translationY(f2);
        }
    }
}
