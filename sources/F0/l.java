package F0;

import C0.o;
import K1.C0512d;
import T0.i;
import W0.d;
import Y0.h;
import e1.p;
import t0.x;
import y0.C0476c;

public final class l extends h implements p {

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ o f274i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public l(o oVar, d dVar) {
        super(2, dVar);
        this.f274i = oVar;
    }

    public final Object e(Object obj, Object obj2) {
        d dVar = (d) obj2;
        i iVar = i.f1776a;
        ((l) k(dVar, (C0476c) obj)).m(iVar);
        return iVar;
    }

    public final d k(d dVar, Object obj) {
        return new l(this.f274i, dVar);
    }

    public final Object m(Object obj) {
        C0512d.G(obj);
        String str = m.f275a;
        x e2 = x.e();
        e2.a(str, "Constraints changed for " + this.f274i);
        return i.f1776a;
    }
}
