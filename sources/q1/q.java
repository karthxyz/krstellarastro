package q1;

import T0.f;
import W0.d;
import W0.i;
import W0.j;
import X0.a;
import Y0.c;
import f1.g;
import m1.C0541v;
import p1.h;

public final class q extends c implements h {
    public final h g;

    /* renamed from: i  reason: collision with root package name */
    public final i f6621i;

    /* renamed from: j  reason: collision with root package name */
    public final int f6622j;

    /* renamed from: o  reason: collision with root package name */
    public i f6623o;

    /* renamed from: p  reason: collision with root package name */
    public d f6624p;

    public q(h hVar, i iVar) {
        super(m.f6616c, j.f1848c);
        this.g = hVar;
        this.f6621i = iVar;
        this.f6622j = ((Number) iVar.f(0, p.f6620d)).intValue();
    }

    public final Object b(Object obj, d dVar) {
        try {
            Object o2 = o(dVar, obj);
            if (o2 == a.f1858c) {
                return o2;
            }
            return T0.i.f1776a;
        } catch (Throwable th) {
            this.f6623o = new k(dVar.g(), th);
            throw th;
        }
    }

    public final Y0.d d() {
        d dVar = this.f6624p;
        if (dVar instanceof Y0.d) {
            return (Y0.d) dVar;
        }
        return null;
    }

    public final i g() {
        i iVar = this.f6623o;
        if (iVar == null) {
            return j.f1848c;
        }
        return iVar;
    }

    public final StackTraceElement l() {
        return null;
    }

    public final Object m(Object obj) {
        Throwable a3 = f.a(obj);
        if (a3 != null) {
            this.f6623o = new k(g(), a3);
        }
        d dVar = this.f6624p;
        if (dVar != null) {
            dVar.i(obj);
        }
        return a.f1858c;
    }

    public final void n() {
        super.n();
    }

    public final Object o(d dVar, Object obj) {
        i g2 = dVar.g();
        C0541v.e(g2);
        i iVar = this.f6623o;
        if (iVar != g2) {
            if (iVar instanceof k) {
                throw new IllegalStateException(l1.c.F("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((k) iVar).f6614c + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
            } else if (((Number) g2.f(0, new t(this))).intValue() == this.f6622j) {
                this.f6623o = g2;
            } else {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.f6621i + ",\n\t\tbut emission happened in " + g2 + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
        }
        this.f6624p = dVar;
        e1.q qVar = s.f6626a;
        h hVar = this.g;
        g.c(hVar, "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>");
        Object j2 = qVar.j(hVar, obj, this);
        if (!g.a(j2, a.f1858c)) {
            this.f6624p = null;
        }
        return j2;
    }
}
