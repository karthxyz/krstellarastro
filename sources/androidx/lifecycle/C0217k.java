package androidx.lifecycle;

import f1.g;

/* renamed from: androidx.lifecycle.k  reason: case insensitive filesystem */
public final class C0217k {
    public static C0219m a(C0220n nVar) {
        g.e(nVar, "state");
        int ordinal = nVar.ordinal();
        if (ordinal == 2) {
            return C0219m.ON_DESTROY;
        }
        if (ordinal == 3) {
            return C0219m.ON_STOP;
        }
        if (ordinal != 4) {
            return null;
        }
        return C0219m.ON_PAUSE;
    }

    public static C0219m b(C0220n nVar) {
        g.e(nVar, "state");
        int ordinal = nVar.ordinal();
        if (ordinal == 1) {
            return C0219m.ON_CREATE;
        }
        if (ordinal == 2) {
            return C0219m.ON_START;
        }
        if (ordinal != 3) {
            return null;
        }
        return C0219m.ON_RESUME;
    }
}
