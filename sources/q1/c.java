package q1;

import K1.C0512d;
import T0.i;
import W0.d;
import X0.a;
import Y0.h;
import e1.p;
import o1.q;

public final class c extends h implements p {

    /* renamed from: i  reason: collision with root package name */
    public int f6585i;

    /* renamed from: j  reason: collision with root package name */
    public /* synthetic */ Object f6586j;

    /* renamed from: o  reason: collision with root package name */
    public final /* synthetic */ d f6587o;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(d dVar, d dVar2) {
        super(2, dVar2);
        this.f6587o = dVar;
    }

    public final Object e(Object obj, Object obj2) {
        return ((c) k((d) obj2, (q) obj)).m(i.f1776a);
    }

    public final d k(d dVar, Object obj) {
        c cVar = new c(this.f6587o, dVar);
        cVar.f6586j = obj;
        return cVar;
    }

    public final Object m(Object obj) {
        a aVar = a.f1858c;
        int i2 = this.f6585i;
        if (i2 == 0) {
            C0512d.G(obj);
            this.f6585i = 1;
            if (this.f6587o.b((q) this.f6586j, this) == aVar) {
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
