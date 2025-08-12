package androidx.lifecycle;

import b0.C0292d;

class LiveData$LifecycleBoundObserver extends C0231z implements r {

    /* renamed from: i  reason: collision with root package name */
    public final C0225t f3423i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ A f3424j;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LiveData$LifecycleBoundObserver(A a3, C0225t tVar, C0292d dVar) {
        super(a3, dVar);
        this.f3424j = a3;
        this.f3423i = tVar;
    }

    public final void a(C0225t tVar, C0219m mVar) {
        C0225t tVar2 = this.f3423i;
        C0220n nVar = ((C0227v) tVar2.getLifecycle()).f3475c;
        if (nVar == C0220n.f3465c) {
            this.f3424j.h(this.f3483c);
            return;
        }
        C0220n nVar2 = null;
        while (nVar2 != nVar) {
            b(e());
            nVar2 = nVar;
            nVar = ((C0227v) tVar2.getLifecycle()).f3475c;
        }
    }

    public final void c() {
        this.f3423i.getLifecycle().b(this);
    }

    public final boolean d(C0225t tVar) {
        return this.f3423i == tVar;
    }

    public final boolean e() {
        return ((C0227v) this.f3423i.getLifecycle()).f3475c.a(C0220n.g);
    }
}
