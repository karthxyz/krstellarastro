package androidx.fragment.app;

import G.e;
import android.transition.Transition;

/* renamed from: androidx.fragment.app.l  reason: case insensitive filesystem */
public final class C0193l extends C0192k {

    /* renamed from: c  reason: collision with root package name */
    public final Object f3324c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f3325d;

    /* renamed from: e  reason: collision with root package name */
    public final Object f3326e;

    public C0193l(t0 t0Var, e eVar, boolean z2, boolean z3) {
        super(t0Var, eVar);
        Object obj;
        boolean z4;
        Object obj2;
        Object obj3;
        int i2 = t0Var.f3359a;
        Fragment fragment = t0Var.f3361c;
        if (i2 == 2) {
            if (z2) {
                obj3 = fragment.getReenterTransition();
            } else {
                obj3 = fragment.getEnterTransition();
            }
            this.f3324c = obj3;
            if (z2) {
                z4 = fragment.getAllowReturnTransitionOverlap();
            } else {
                z4 = fragment.getAllowEnterTransitionOverlap();
            }
        } else {
            if (z2) {
                obj = fragment.getReturnTransition();
            } else {
                obj = fragment.getExitTransition();
            }
            this.f3324c = obj;
            z4 = true;
        }
        this.f3325d = z4;
        if (!z3) {
            obj2 = null;
        } else if (z2) {
            obj2 = fragment.getSharedElementReturnTransition();
        } else {
            obj2 = fragment.getSharedElementEnterTransition();
        }
        this.f3326e = obj2;
    }

    public final p0 c(Object obj) {
        if (obj == null) {
            return null;
        }
        n0 n0Var = i0.f3313a;
        if (obj instanceof Transition) {
            return n0Var;
        }
        p0 p0Var = i0.f3314b;
        if (p0Var != null && p0Var.e(obj)) {
            return p0Var;
        }
        throw new IllegalArgumentException("Transition " + obj + " for fragment " + this.f3320a.f3361c + " is not a valid framework Transition or AndroidX Transition");
    }
}
