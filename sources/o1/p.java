package o1;

import W0.d;
import W0.i;
import java.util.concurrent.CancellationException;
import l1.j;
import m1.C0521a;
import m1.C0541v;
import m1.T;

public final class p extends C0521a implements q, C0553h {
    public final C0553h g;

    public p(i iVar, C0549d dVar) {
        super(iVar, true);
        this.g = dVar;
    }

    public final void U(Throwable th, boolean z2) {
        if (!this.g.c(th) && !z2) {
            C0541v.j(this.f6405f, th);
        }
    }

    public final void V(Object obj) {
        T0.i iVar = (T0.i) obj;
        this.g.c((Throwable) null);
    }

    public final void a(CancellationException cancellationException) {
        if (!J()) {
            if (cancellationException == null) {
                cancellationException = new T(w(), (Throwable) null, this);
            }
            u(cancellationException);
        }
    }

    public final Object b(d dVar, Object obj) {
        return this.g.b(dVar, obj);
    }

    public final boolean c(Throwable th) {
        return this.g.c(th);
    }

    public final boolean isActive() {
        return super.isActive();
    }

    public final C0546a iterator() {
        return this.g.iterator();
    }

    public final Object k(d dVar) {
        return this.g.k(dVar);
    }

    public final Object m() {
        return this.g.m();
    }

    public final Object n(Object obj) {
        return this.g.n(obj);
    }

    public final boolean o() {
        return this.g.o();
    }

    public final void p(j jVar) {
        this.g.p(jVar);
    }

    public final void u(CancellationException cancellationException) {
        this.g.a(cancellationException);
        t(cancellationException);
    }
}
