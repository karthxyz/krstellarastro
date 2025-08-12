package androidx.fragment.app;

import androidx.lifecycle.C0219m;
import androidx.lifecycle.C0227v;
import f1.g;
import p.C0379f;

/* renamed from: androidx.fragment.app.i  reason: case insensitive filesystem */
public final class C0190i implements Runnable {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f3310c = 0;

    /* renamed from: d  reason: collision with root package name */
    public boolean f3311d;

    /* renamed from: f  reason: collision with root package name */
    public final Object f3312f;
    public final Object g;

    public C0190i(t0 t0Var, t0 t0Var2, boolean z2, C0379f fVar) {
        this.f3312f = t0Var;
        this.g = t0Var2;
        this.f3311d = z2;
    }

    public final void run() {
        Object obj = this.g;
        Object obj2 = this.f3312f;
        switch (this.f3310c) {
            case 0:
                Fragment fragment = ((t0) obj2).f3361c;
                Fragment fragment2 = ((t0) obj).f3361c;
                n0 n0Var = i0.f3313a;
                if (this.f3311d) {
                    fragment2.getEnterTransitionCallback();
                    return;
                } else {
                    fragment.getEnterTransitionCallback();
                    return;
                }
            default:
                if (!this.f3311d) {
                    ((C0227v) obj2).e((C0219m) obj);
                    this.f3311d = true;
                    return;
                }
                return;
        }
    }

    public C0190i(C0227v vVar, C0219m mVar) {
        g.e(vVar, "registry");
        g.e(mVar, "event");
        this.f3312f = vVar;
        this.g = mVar;
    }
}
