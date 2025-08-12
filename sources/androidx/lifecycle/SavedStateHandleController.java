package androidx.lifecycle;

import f1.g;
import j0.C0351d;

public final class SavedStateHandleController implements r {

    /* renamed from: c  reason: collision with root package name */
    public final String f3443c;

    /* renamed from: d  reason: collision with root package name */
    public final L f3444d;

    /* renamed from: f  reason: collision with root package name */
    public boolean f3445f;

    public SavedStateHandleController(String str, L l2) {
        this.f3443c = str;
        this.f3444d = l2;
    }

    public final void a(C0225t tVar, C0219m mVar) {
        if (mVar == C0219m.ON_DESTROY) {
            this.f3445f = false;
            tVar.getLifecycle().b(this);
        }
    }

    public final void b(C0221o oVar, C0351d dVar) {
        g.e(dVar, "registry");
        g.e(oVar, "lifecycle");
        if (!this.f3445f) {
            this.f3445f = true;
            oVar.a(this);
            dVar.d(this.f3443c, this.f3444d.f3420e);
            return;
        }
        throw new IllegalStateException("Already attached to lifecycleOwner".toString());
    }
}
