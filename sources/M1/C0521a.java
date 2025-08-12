package m1;

import K1.C0512d;
import T0.c;
import W0.d;
import W0.i;
import X0.a;
import android.support.v4.media.session.b;
import e1.p;
import f1.n;
import r1.C0560a;
import s.f;

/* renamed from: m1.a  reason: case insensitive filesystem */
public abstract class C0521a extends a0 implements d, C0539t {

    /* renamed from: f  reason: collision with root package name */
    public final i f6405f;

    public C0521a(i iVar, boolean z2) {
        super(z2);
        H((S) iVar.e(C0538s.f6442d));
        this.f6405f = iVar.l(this);
    }

    public final void G(c cVar) {
        C0541v.j(this.f6405f, cVar);
    }

    public final String M() {
        return super.M();
    }

    public final void P(Object obj) {
        boolean z2;
        if (obj instanceof C0533m) {
            C0533m mVar = (C0533m) obj;
            Throwable th = mVar.f6430a;
            mVar.getClass();
            if (C0533m.f6429b.get(mVar) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            U(th, z2);
            return;
        }
        V(obj);
    }

    public final void W(int i2, C0521a aVar, p pVar) {
        i iVar;
        Object m2;
        int d2 = f.d(i2);
        if (d2 == 0) {
            b.D(pVar, aVar, this);
        } else if (d2 == 1) {
        } else {
            if (d2 == 2) {
                C0.f.r(C0.f.n(this, pVar, aVar)).i(T0.i.f1776a);
            } else if (d2 == 3) {
                try {
                    iVar = this.f6405f;
                    m2 = C0560a.m(iVar, (Object) null);
                    n.a(2, pVar);
                    Object e2 = pVar.e(aVar, this);
                    C0560a.h(iVar, m2);
                    if (e2 != a.f1858c) {
                        i(e2);
                    }
                } catch (Throwable th) {
                    i(C0512d.h(th));
                }
            } else {
                throw new RuntimeException();
            }
        }
    }

    public final i g() {
        return this.f6405f;
    }

    public final i h() {
        return this.f6405f;
    }

    public final void i(Object obj) {
        Throwable a3 = T0.f.a(obj);
        if (a3 != null) {
            obj = new C0533m(a3, false);
        }
        Object L2 = L(obj);
        if (L2 != C0541v.f6447e) {
            s(L2);
        }
    }

    public boolean isActive() {
        return super.isActive();
    }

    public final String w() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    public void V(Object obj) {
    }

    public void U(Throwable th, boolean z2) {
    }
}
