package z0;

import D0.c;
import K1.C0512d;
import T0.i;
import W0.d;
import X0.a;
import Y0.h;
import a.C0073a;
import e1.p;
import o1.q;
import t0.x;

/* renamed from: z0.b  reason: case insensitive filesystem */
public final class C0490b extends h implements p {

    /* renamed from: i  reason: collision with root package name */
    public int f5983i;

    /* renamed from: j  reason: collision with root package name */
    public /* synthetic */ Object f5984j;

    /* renamed from: o  reason: collision with root package name */
    public final /* synthetic */ C0491c f5985o;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0490b(C0491c cVar, d dVar) {
        super(2, dVar);
        this.f5985o = cVar;
    }

    public final Object e(Object obj, Object obj2) {
        return ((C0490b) k((d) obj2, (q) obj)).m(i.f1776a);
    }

    public final d k(d dVar, Object obj) {
        C0490b bVar = new C0490b(this.f5985o, dVar);
        bVar.f5984j = obj;
        return bVar;
    }

    public final Object m(Object obj) {
        a aVar = a.f1858c;
        int i2 = this.f5983i;
        if (i2 == 0) {
            C0512d.G(obj);
            q qVar = (q) this.f5984j;
            C0491c cVar = this.f5985o;
            C0489a aVar2 = new C0489a(cVar, qVar);
            A0.h hVar = cVar.f5986a;
            hVar.getClass();
            synchronized (hVar.f13c) {
                try {
                    if (hVar.f14d.add(aVar2)) {
                        if (hVar.f14d.size() == 1) {
                            hVar.f15e = hVar.a();
                            x e2 = x.e();
                            String str = A0.i.f16a;
                            e2.a(str, hVar.getClass().getSimpleName() + ": initial state = " + hVar.f15e);
                            hVar.c();
                        }
                        aVar2.a(hVar.f15e);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            c cVar2 = new c(1, this.f5985o, aVar2);
            this.f5983i = 1;
            if (C0073a.c(qVar, cVar2, this) == aVar) {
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
