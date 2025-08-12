package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;

public final class J implements View.OnAttachStateChangeListener {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ e0 f3161c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ K f3162d;

    public J(K k2, e0 e0Var) {
        this.f3162d = k2;
        this.f3161c = e0Var;
    }

    public final void onViewAttachedToWindow(View view) {
        e0 e0Var = this.f3161c;
        Fragment fragment = e0Var.f3275c;
        e0Var.j();
        C0194m.i((ViewGroup) fragment.mView.getParent(), this.f3162d.f3163c).g();
    }

    public final void onViewDetachedFromWindow(View view) {
    }
}
