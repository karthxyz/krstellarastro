package y0;

import K1.C0512d;
import T0.i;
import W0.d;
import X0.a;
import Y0.h;
import e1.p;
import m1.C0539t;
import m1.C0541v;
import o1.q;
import t0.x;

/* renamed from: y0.e  reason: case insensitive filesystem */
public final class C0478e extends h implements p {

    /* renamed from: i  reason: collision with root package name */
    public int f5920i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ C0480g f5921j;

    /* renamed from: o  reason: collision with root package name */
    public final /* synthetic */ q f5922o;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0478e(C0480g gVar, q qVar, d dVar) {
        super(2, dVar);
        this.f5921j = gVar;
        this.f5922o = qVar;
    }

    public final Object e(Object obj, Object obj2) {
        return ((C0478e) k((d) obj2, (C0539t) obj)).m(i.f1776a);
    }

    public final d k(d dVar, Object obj) {
        return new C0478e(this.f5921j, this.f5922o, dVar);
    }

    public final Object m(Object obj) {
        a aVar = a.f1858c;
        int i2 = this.f5920i;
        C0480g gVar = this.f5921j;
        if (i2 == 0) {
            C0512d.G(obj);
            long j2 = gVar.f5928b;
            this.f5920i = 1;
            if (C0541v.d(j2, this) == aVar) {
                return aVar;
            }
        } else if (i2 == 1) {
            C0512d.G(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        x e2 = x.e();
        String str = n.f5944a;
        e2.a(str, "NetworkRequestConstraintController didn't receive neither onCapabilitiesChanged/onLost callback, sending `ConstraintsNotMet` after " + gVar.f5928b + " ms");
        ((o1.p) this.f5922o).n(new C0475b(7));
        return i.f1776a;
    }
}
