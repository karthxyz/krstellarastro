package androidx.core.view;

import android.view.View;
import android.view.ViewTreeObserver;

public final class A implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* renamed from: c  reason: collision with root package name */
    public final View f2863c;

    /* renamed from: d  reason: collision with root package name */
    public ViewTreeObserver f2864d;

    /* renamed from: f  reason: collision with root package name */
    public final Runnable f2865f;

    public A(View view, Runnable runnable) {
        this.f2863c = view;
        this.f2864d = view.getViewTreeObserver();
        this.f2865f = runnable;
    }

    public static void a(View view, Runnable runnable) {
        if (view == null) {
            throw new NullPointerException("view == null");
        } else if (runnable != null) {
            A a3 = new A(view, runnable);
            view.getViewTreeObserver().addOnPreDrawListener(a3);
            view.addOnAttachStateChangeListener(a3);
        } else {
            throw new NullPointerException("runnable == null");
        }
    }

    public final boolean onPreDraw() {
        ViewTreeObserver viewTreeObserver;
        boolean isAlive = this.f2864d.isAlive();
        View view = this.f2863c;
        if (isAlive) {
            viewTreeObserver = this.f2864d;
        } else {
            viewTreeObserver = view.getViewTreeObserver();
        }
        viewTreeObserver.removeOnPreDrawListener(this);
        view.removeOnAttachStateChangeListener(this);
        this.f2865f.run();
        return true;
    }

    public final void onViewAttachedToWindow(View view) {
        this.f2864d = view.getViewTreeObserver();
    }

    public final void onViewDetachedFromWindow(View view) {
        ViewTreeObserver viewTreeObserver;
        boolean isAlive = this.f2864d.isAlive();
        View view2 = this.f2863c;
        if (isAlive) {
            viewTreeObserver = this.f2864d;
        } else {
            viewTreeObserver = view2.getViewTreeObserver();
        }
        viewTreeObserver.removeOnPreDrawListener(this);
        view2.removeOnAttachStateChangeListener(this);
    }
}
