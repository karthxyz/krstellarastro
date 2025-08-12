package androidx.transition;

import androidx.fragment.app.s0;

/* renamed from: androidx.transition.l  reason: case insensitive filesystem */
public final class C0272l implements C0282w {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Runnable f3851a;

    public C0272l(s0 s0Var) {
        this.f3851a = s0Var;
    }

    public final void onTransitionCancel(C0284y yVar) {
    }

    public final void onTransitionEnd(C0284y yVar) {
        this.f3851a.run();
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

    public final void onTransitionEnd(C0284y yVar, boolean z2) {
        onTransitionEnd(yVar);
    }
}
