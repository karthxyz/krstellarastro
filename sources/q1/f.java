package q1;

import W0.d;
import W0.e;
import W0.i;
import X0.a;
import m1.C0535o;
import m1.C0541v;
import o1.q;
import p1.g;
import p1.h;
import r1.C0560a;

public final class f extends d {

    /* renamed from: d  reason: collision with root package name */
    public final g f6594d;

    public f(g gVar, i iVar, int i2, int i3) {
        super(iVar, i2, i3);
        this.f6594d = gVar;
    }

    public final Object a(h hVar, d dVar) {
        Object a3;
        i iVar;
        a aVar = a.f1858c;
        T0.i iVar2 = T0.i.f1776a;
        if (this.f6589b == -3) {
            i g = dVar.g();
            Boolean bool = Boolean.FALSE;
            C0535o oVar = C0535o.g;
            i iVar3 = this.f6588a;
            if (!((Boolean) iVar3.f(bool, oVar)).booleanValue()) {
                iVar = g.l(iVar3);
            } else {
                iVar = C0541v.f(g, iVar3, false);
            }
            if (f1.g.a(iVar, g)) {
                a3 = this.f6594d.a(hVar, dVar);
                if (a3 != aVar) {
                    a3 = iVar2;
                }
                if (a3 != aVar) {
                    return iVar2;
                }
            } else {
                e eVar = e.f1847c;
                if (f1.g.a(iVar.e(eVar), g.e(eVar))) {
                    i g2 = dVar.g();
                    if (!(hVar instanceof u) && !(hVar instanceof n)) {
                        hVar = new p1.e(hVar, g2);
                    }
                    Object a4 = o.a(iVar, hVar, C0560a.l(iVar), new e(this, (d) null), dVar);
                    if (a4 != aVar) {
                        a4 = iVar2;
                    }
                    if (a3 != aVar) {
                        return iVar2;
                    }
                }
            }
            return a3;
        }
        a3 = super.a(hVar, dVar);
        if (a3 != aVar) {
            return iVar2;
        }
        return a3;
    }

    public final Object b(q qVar, d dVar) {
        Object a3 = this.f6594d.a(new u(qVar), dVar);
        a aVar = a.f1858c;
        T0.i iVar = T0.i.f1776a;
        if (a3 != aVar) {
            a3 = iVar;
        }
        if (a3 == aVar) {
            return a3;
        }
        return iVar;
    }

    public final d c(i iVar, int i2, int i3) {
        return new f(this.f6594d, iVar, i2, i3);
    }

    public final String toString() {
        return this.f6594d + " -> " + super.toString();
    }
}
