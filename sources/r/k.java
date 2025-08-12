package r;

public final class k extends h {

    /* renamed from: p  reason: collision with root package name */
    public final /* synthetic */ l f5339p;

    public k(l lVar) {
        this.f5339p = lVar;
    }

    public final String f() {
        i iVar = (i) this.f5339p.f5340c.get();
        if (iVar == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + iVar.f5335a + "]";
    }
}
