package androidx.coordinatorlayout.widget;

import android.view.ViewTreeObserver;

public final class g implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ CoordinatorLayout f2833c;

    public g(CoordinatorLayout coordinatorLayout) {
        this.f2833c = coordinatorLayout;
    }

    public final boolean onPreDraw() {
        this.f2833c.onChildViewsChanged(0);
        return true;
    }
}
