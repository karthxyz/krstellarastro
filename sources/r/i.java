package r;

public final class i {

    /* renamed from: a  reason: collision with root package name */
    public Object f5335a;

    /* renamed from: b  reason: collision with root package name */
    public l f5336b;

    /* renamed from: c  reason: collision with root package name */
    public n f5337c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f5338d;

    public final void a(Object obj) {
        this.f5338d = true;
        l lVar = this.f5336b;
        if (lVar != null) {
            k kVar = lVar.f5341d;
            kVar.getClass();
            if (obj == null) {
                obj = h.f5331o;
            }
            if (h.f5330j.i(kVar, (Object) null, obj)) {
                h.b(kVar);
                this.f5335a = null;
                this.f5336b = null;
                this.f5337c = null;
            }
        }
    }

    public final void b(Throwable th) {
        this.f5338d = true;
        l lVar = this.f5336b;
        if (lVar != null && lVar.f5341d.h(th)) {
            this.f5335a = null;
            this.f5336b = null;
            this.f5337c = null;
        }
    }

    public final void finalize() {
        n nVar;
        l lVar = this.f5336b;
        if (lVar != null) {
            k kVar = lVar.f5341d;
            if (!kVar.isDone()) {
                kVar.h(new C0390b("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.f5335a, 1));
            }
        }
        if (!this.f5338d && (nVar = this.f5337c) != null) {
            nVar.i((Object) null);
        }
    }
}
