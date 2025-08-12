package androidx.activity;

import androidx.fragment.app.O;
import androidx.lifecycle.C0219m;
import androidx.lifecycle.C0221o;
import androidx.lifecycle.C0225t;
import androidx.lifecycle.r;
import f1.g;

final class OnBackPressedDispatcher$LifecycleOnBackPressedCancellable implements r, c {

    /* renamed from: c  reason: collision with root package name */
    public final C0221o f1934c;

    /* renamed from: d  reason: collision with root package name */
    public final O f1935d;

    /* renamed from: f  reason: collision with root package name */
    public v f1936f;
    public final /* synthetic */ x g;

    public OnBackPressedDispatcher$LifecycleOnBackPressedCancellable(x xVar, C0221o oVar, O o2) {
        g.e(o2, "onBackPressedCallback");
        this.g = xVar;
        this.f1934c = oVar;
        this.f1935d = o2;
        oVar.a(this);
    }

    public final void a(C0225t tVar, C0219m mVar) {
        if (mVar == C0219m.ON_START) {
            x xVar = this.g;
            xVar.getClass();
            O o2 = this.f1935d;
            g.e(o2, "onBackPressedCallback");
            xVar.f2000b.addLast(o2);
            v vVar = new v(xVar, o2);
            o2.f3171b.add(vVar);
            xVar.d();
            o2.f3172c = new w(0, xVar, x.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, 1);
            this.f1936f = vVar;
        } else if (mVar == C0219m.ON_STOP) {
            v vVar2 = this.f1936f;
            if (vVar2 != null) {
                vVar2.cancel();
            }
        } else if (mVar == C0219m.ON_DESTROY) {
            cancel();
        }
    }

    public final void cancel() {
        this.f1934c.b(this);
        O o2 = this.f1935d;
        o2.getClass();
        o2.f3171b.remove(this);
        v vVar = this.f1936f;
        if (vVar != null) {
            vVar.cancel();
        }
        this.f1936f = null;
    }
}
