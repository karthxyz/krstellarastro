package androidx.recyclerview.widget;

import android.view.View;

public final class O {

    /* renamed from: a  reason: collision with root package name */
    public int f3526a;

    /* renamed from: b  reason: collision with root package name */
    public int f3527b;

    public final void a(o0 o0Var) {
        View view = o0Var.itemView;
        this.f3526a = view.getLeft();
        this.f3527b = view.getTop();
        view.getRight();
        view.getBottom();
    }
}
