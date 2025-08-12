package q1;

import K1.C0512d;
import T0.i;
import W0.d;
import X0.a;
import Y0.h;
import e1.p;

public final class w extends h implements p {

    /* renamed from: i  reason: collision with root package name */
    public int f6631i;

    /* renamed from: j  reason: collision with root package name */
    public /* synthetic */ Object f6632j;

    /* renamed from: o  reason: collision with root package name */
    public final /* synthetic */ p1.h f6633o;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public w(p1.h hVar, d dVar) {
        super(2, dVar);
        this.f6633o = hVar;
    }

    public final Object e(Object obj, Object obj2) {
        return ((w) k((d) obj2, obj)).m(i.f1776a);
    }

    public final d k(d dVar, Object obj) {
        w wVar = new w(this.f6633o, dVar);
        wVar.f6632j = obj;
        return wVar;
    }

    public final Object m(Object obj) {
        a aVar = a.f1858c;
        int i2 = this.f6631i;
        if (i2 == 0) {
            C0512d.G(obj);
            Object obj2 = this.f6632j;
            this.f6631i = 1;
            if (this.f6633o.b(obj2, this) == aVar) {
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
