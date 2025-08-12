package q1;

import K1.C0512d;
import T0.i;
import W0.d;
import W0.e;
import X0.a;
import Y0.h;
import e1.p;
import m1.C;
import m1.C0539t;
import m1.C0541v;
import o1.C0549d;
import t0.C0402G;
import t1.C0570d;

public final class b extends h implements p {

    /* renamed from: i  reason: collision with root package name */
    public int f6581i;

    /* renamed from: j  reason: collision with root package name */
    public /* synthetic */ Object f6582j;

    /* renamed from: o  reason: collision with root package name */
    public final /* synthetic */ p1.h f6583o;

    /* renamed from: p  reason: collision with root package name */
    public final /* synthetic */ d f6584p;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b(p1.h hVar, d dVar, d dVar2) {
        super(2, dVar2);
        this.f6583o = hVar;
        this.f6584p = dVar;
    }

    public final Object e(Object obj, Object obj2) {
        return ((b) k((d) obj2, (C0539t) obj)).m(i.f1776a);
    }

    public final d k(d dVar, Object obj) {
        b bVar = new b(this.f6583o, this.f6584p, dVar);
        bVar.f6582j = obj;
        return bVar;
    }

    public final Object m(Object obj) {
        a aVar = a.f1858c;
        int i2 = this.f6581i;
        i iVar = i.f1776a;
        if (i2 == 0) {
            C0512d.G(obj);
            C0539t tVar = (C0539t) this.f6582j;
            d dVar = this.f6584p;
            int i3 = dVar.f6589b;
            if (i3 == -3) {
                i3 = -2;
            }
            c cVar = new c(dVar, (d) null);
            C0549d b3 = C0512d.b(i3, dVar.f6590c, 4);
            W0.i f2 = C0541v.f(tVar.h(), dVar.f6588a, true);
            C0570d dVar2 = C.f6373a;
            if (f2 != dVar2 && f2.e(e.f1847c) == null) {
                f2 = f2.l(dVar2);
            }
            o1.p pVar = new o1.p(f2, b3);
            pVar.W(3, pVar, cVar);
            this.f6581i = 1;
            Object l2 = C0402G.l(this.f6583o, pVar, true, this);
            if (l2 != aVar) {
                l2 = iVar;
            }
            if (l2 == aVar) {
                return aVar;
            }
        } else if (i2 == 1) {
            C0512d.G(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return iVar;
    }
}
