package m1;

import W0.i;

public final class j0 extends r {

    /* renamed from: f  reason: collision with root package name */
    public static final /* synthetic */ int f6421f = 0;

    static {
        new r();
    }

    public final void n(i iVar, Runnable runnable) {
        n0 n0Var = (n0) iVar.e(n0.f6433f);
        if (n0Var != null) {
            n0Var.f6434d = true;
            return;
        }
        throw new UnsupportedOperationException("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
    }

    public final String toString() {
        return "Dispatchers.Unconfined";
    }
}
