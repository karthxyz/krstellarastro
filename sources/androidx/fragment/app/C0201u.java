package androidx.fragment.app;

import A.a;
import android.view.View;

/* renamed from: androidx.fragment.app.u  reason: case insensitive filesystem */
public final class C0201u extends G {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Fragment f3366c;

    public C0201u(Fragment fragment) {
        this.f3366c = fragment;
    }

    public final View b(int i2) {
        Fragment fragment = this.f3366c;
        View view = fragment.mView;
        if (view != null) {
            return view.findViewById(i2);
        }
        throw new IllegalStateException(a.q("Fragment ", fragment, " does not have a view"));
    }

    public final boolean c() {
        return this.f3366c.mView != null;
    }
}
