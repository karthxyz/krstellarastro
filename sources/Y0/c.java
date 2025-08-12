package Y0;

import W0.d;
import W0.e;
import W0.f;
import W0.i;
import f1.g;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import m1.C0526f;
import r1.C0560a;
import r1.h;

public abstract class c extends a {

    /* renamed from: d  reason: collision with root package name */
    public final i f1871d;

    /* renamed from: f  reason: collision with root package name */
    public transient d f1872f;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public c(d dVar) {
        this(dVar, dVar != null ? dVar.g() : null);
    }

    public i g() {
        i iVar = this.f1871d;
        g.b(iVar);
        return iVar;
    }

    public void n() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        C0526f fVar;
        d dVar = this.f1872f;
        if (!(dVar == null || dVar == this)) {
            W0.g e2 = g().e(e.f1847c);
            g.b(e2);
            f fVar2 = (f) e2;
            h hVar = (h) dVar;
            do {
                atomicReferenceFieldUpdater = h.f6647p;
            } while (atomicReferenceFieldUpdater.get(hVar) == C0560a.f6637d);
            Object obj = atomicReferenceFieldUpdater.get(hVar);
            if (obj instanceof C0526f) {
                fVar = (C0526f) obj;
            } else {
                fVar = null;
            }
            if (fVar != null) {
                fVar.o();
            }
        }
        this.f1872f = b.f1870c;
    }

    public c(d dVar, i iVar) {
        super(dVar);
        this.f1871d = iVar;
    }
}
