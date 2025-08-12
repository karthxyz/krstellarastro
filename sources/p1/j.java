package p1;

import K1.C0512d;
import T0.i;
import W0.d;
import X0.a;
import Y0.h;
import e1.p;
import m1.C0539t;
import q1.n;

public final class j extends h implements p {

    /* renamed from: i  reason: collision with root package name */
    public int f6552i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ g f6553j;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public j(g gVar, d dVar) {
        super(2, dVar);
        this.f6553j = gVar;
    }

    public final Object e(Object obj, Object obj2) {
        return ((j) k((d) obj2, (C0539t) obj)).m(i.f1776a);
    }

    public final d k(d dVar, Object obj) {
        return new j(this.f6553j, dVar);
    }

    public final Object m(Object obj) {
        a aVar = a.f1858c;
        int i2 = this.f6552i;
        i iVar = i.f1776a;
        if (i2 == 0) {
            C0512d.G(obj);
            this.f6552i = 1;
            Object a3 = this.f6553j.a(n.f6617c, this);
            if (a3 != aVar) {
                a3 = iVar;
            }
            if (a3 == aVar) {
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
