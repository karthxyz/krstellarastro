package y0;

import C0.o;
import K1.C0512d;
import T0.i;
import W0.d;
import X0.a;
import Y0.h;
import e1.p;
import f.O;
import m1.C0539t;
import p1.f;

public final class m extends h implements p {

    /* renamed from: i  reason: collision with root package name */
    public int f5940i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ O f5941j;

    /* renamed from: o  reason: collision with root package name */
    public final /* synthetic */ o f5942o;

    /* renamed from: p  reason: collision with root package name */
    public final /* synthetic */ i f5943p;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public m(O o2, o oVar, i iVar, d dVar) {
        super(2, dVar);
        this.f5941j = o2;
        this.f5942o = oVar;
        this.f5943p = iVar;
    }

    public final Object e(Object obj, Object obj2) {
        return ((m) k((d) obj2, (C0539t) obj)).m(i.f1776a);
    }

    public final d k(d dVar, Object obj) {
        return new m(this.f5941j, this.f5942o, this.f5943p, dVar);
    }

    public final Object m(Object obj) {
        a aVar = a.f1858c;
        int i2 = this.f5940i;
        if (i2 == 0) {
            C0512d.G(obj);
            O o2 = this.f5941j;
            o oVar = this.f5942o;
            f d2 = o2.d(oVar);
            p1.o oVar2 = new p1.o(2, this.f5943p, oVar);
            this.f5940i = 1;
            if (d2.a(oVar2, this) == aVar) {
                return aVar;
            }
        } else if (i2 == 1) {
            C0512d.G(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return i.f1776a;
    }
}
