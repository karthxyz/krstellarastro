package q1;

import K1.C0512d;
import T0.i;
import W0.d;
import X0.a;
import Y0.h;
import e1.p;

public final class e extends h implements p {

    /* renamed from: i  reason: collision with root package name */
    public int f6591i;

    /* renamed from: j  reason: collision with root package name */
    public /* synthetic */ Object f6592j;

    /* renamed from: o  reason: collision with root package name */
    public final /* synthetic */ f f6593o;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public e(f fVar, d dVar) {
        super(2, dVar);
        this.f6593o = fVar;
    }

    public final Object e(Object obj, Object obj2) {
        return ((e) k((d) obj2, (p1.h) obj)).m(i.f1776a);
    }

    public final d k(d dVar, Object obj) {
        e eVar = new e(this.f6593o, dVar);
        eVar.f6592j = obj;
        return eVar;
    }

    public final Object m(Object obj) {
        a aVar = a.f1858c;
        int i2 = this.f6591i;
        i iVar = i.f1776a;
        if (i2 == 0) {
            C0512d.G(obj);
            this.f6591i = 1;
            Object a3 = this.f6593o.f6594d.a((p1.h) this.f6592j, this);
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
