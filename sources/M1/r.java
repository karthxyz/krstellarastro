package m1;

import W0.a;
import W0.e;
import W0.f;
import W0.g;
import W0.h;
import W0.i;
import W0.j;

public abstract class r extends a implements f {

    /* renamed from: d  reason: collision with root package name */
    public static final C0537q f6440d = new C0537q(e.f1847c, C0536p.f6437d);

    public r() {
        super(e.f1847c);
    }

    public final g e(h hVar) {
        f1.g.e(hVar, "key");
        if (hVar instanceof C0537q) {
            C0537q qVar = (C0537q) hVar;
            h hVar2 = this.f1842c;
            f1.g.e(hVar2, "key");
            if (hVar2 != qVar && qVar.f6439d != hVar2) {
                return null;
            }
            g a3 = qVar.a(this);
            if (a3 instanceof g) {
                return a3;
            }
            return null;
        } else if (e.f1847c == hVar) {
            return this;
        } else {
            return null;
        }
    }

    public final i j(h hVar) {
        f1.g.e(hVar, "key");
        boolean z2 = hVar instanceof C0537q;
        j jVar = j.f1848c;
        if (z2) {
            C0537q qVar = (C0537q) hVar;
            h hVar2 = this.f1842c;
            f1.g.e(hVar2, "key");
            if ((hVar2 == qVar || qVar.f6439d == hVar2) && qVar.a(this) != null) {
                return jVar;
            }
        } else if (e.f1847c == hVar) {
            return jVar;
        }
        return this;
    }

    public abstract void n(i iVar, Runnable runnable);

    public void o(i iVar, Runnable runnable) {
        n(iVar, runnable);
    }

    public boolean p(i iVar) {
        return !(this instanceof j0);
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + C0541v.h(this);
    }
}
