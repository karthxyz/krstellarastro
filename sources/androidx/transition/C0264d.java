package androidx.transition;

import android.support.v4.media.session.b;
import android.view.ViewGroup;

/* renamed from: androidx.transition.d  reason: case insensitive filesystem */
public final class C0264d extends z {

    /* renamed from: a  reason: collision with root package name */
    public boolean f3826a = false;

    /* renamed from: b  reason: collision with root package name */
    public final ViewGroup f3827b;

    public C0264d(ViewGroup viewGroup) {
        this.f3827b = viewGroup;
    }

    public final void onTransitionCancel(C0284y yVar) {
        b.E(this.f3827b, false);
        this.f3826a = true;
    }

    public final void onTransitionEnd(C0284y yVar) {
        if (!this.f3826a) {
            b.E(this.f3827b, false);
        }
        yVar.removeListener(this);
    }

    public final void onTransitionPause(C0284y yVar) {
        b.E(this.f3827b, false);
    }

    public final void onTransitionResume(C0284y yVar) {
        b.E(this.f3827b, true);
    }
}
