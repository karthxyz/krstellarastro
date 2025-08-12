package androidx.fragment.app;

import A.l;
import A.m;
import J.a;
import android.view.View;
import android.view.Window;
import androidx.activity.result.g;
import androidx.activity.result.h;
import androidx.activity.x;
import androidx.activity.y;
import androidx.core.view.C0163l;
import androidx.core.view.r;
import androidx.lifecycle.C0221o;
import androidx.lifecycle.Y;
import androidx.lifecycle.Z;
import j0.C0351d;
import j0.C0353f;
import z.C;

public final class D extends I implements l, m, C, z.D, Z, y, h, C0353f, b0, C0163l {

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ E f3148i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public D(E e2) {
        super(e2);
        this.f3148i = e2;
    }

    public final void a(Fragment fragment) {
        this.f3148i.onAttachFragment(fragment);
    }

    public final void addMenuProvider(r rVar) {
        this.f3148i.addMenuProvider(rVar);
    }

    public final void addOnConfigurationChangedListener(a aVar) {
        this.f3148i.addOnConfigurationChangedListener(aVar);
    }

    public final void addOnMultiWindowModeChangedListener(a aVar) {
        this.f3148i.addOnMultiWindowModeChangedListener(aVar);
    }

    public final void addOnPictureInPictureModeChangedListener(a aVar) {
        this.f3148i.addOnPictureInPictureModeChangedListener(aVar);
    }

    public final void addOnTrimMemoryListener(a aVar) {
        this.f3148i.addOnTrimMemoryListener(aVar);
    }

    public final View b(int i2) {
        return this.f3148i.findViewById(i2);
    }

    public final boolean c() {
        Window window = this.f3148i.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }

    public final g getActivityResultRegistry() {
        return this.f3148i.getActivityResultRegistry();
    }

    public final C0221o getLifecycle() {
        return this.f3148i.mFragmentLifecycleRegistry;
    }

    public final x getOnBackPressedDispatcher() {
        return this.f3148i.getOnBackPressedDispatcher();
    }

    public final C0351d getSavedStateRegistry() {
        return this.f3148i.getSavedStateRegistry();
    }

    public final Y getViewModelStore() {
        return this.f3148i.getViewModelStore();
    }

    public final void removeMenuProvider(r rVar) {
        this.f3148i.removeMenuProvider(rVar);
    }

    public final void removeOnConfigurationChangedListener(a aVar) {
        this.f3148i.removeOnConfigurationChangedListener(aVar);
    }

    public final void removeOnMultiWindowModeChangedListener(a aVar) {
        this.f3148i.removeOnMultiWindowModeChangedListener(aVar);
    }

    public final void removeOnPictureInPictureModeChangedListener(a aVar) {
        this.f3148i.removeOnPictureInPictureModeChangedListener(aVar);
    }

    public final void removeOnTrimMemoryListener(a aVar) {
        this.f3148i.removeOnTrimMemoryListener(aVar);
    }
}
