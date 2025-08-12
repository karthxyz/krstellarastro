package androidx.fragment.app;

import androidx.lifecycle.N;

/* renamed from: androidx.fragment.app.t  reason: case insensitive filesystem */
public final class C0200t extends C0205y {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Fragment f3358a;

    public C0200t(Fragment fragment) {
        this.f3358a = fragment;
    }

    public final void a() {
        Fragment fragment = this.f3358a;
        fragment.mSavedStateRegistryController.a();
        N.e(fragment);
    }
}
