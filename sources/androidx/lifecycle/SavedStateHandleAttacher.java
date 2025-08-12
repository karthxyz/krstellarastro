package androidx.lifecycle;

public final class SavedStateHandleAttacher implements r {

    /* renamed from: c  reason: collision with root package name */
    public final P f3442c;

    public SavedStateHandleAttacher(P p2) {
        this.f3442c = p2;
    }

    public final void a(C0225t tVar, C0219m mVar) {
        if (mVar == C0219m.ON_CREATE) {
            tVar.getLifecycle().b(this);
            this.f3442c.c();
            return;
        }
        throw new IllegalStateException(("Next event must be ON_CREATE, it was " + mVar).toString());
    }
}
