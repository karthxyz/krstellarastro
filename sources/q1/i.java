package q1;

import K1.C0512d;
import W0.d;
import X0.a;
import Y0.h;
import e1.p;
import java.util.concurrent.atomic.AtomicInteger;
import m1.C0539t;
import o1.C0553h;
import p1.g;

public final class i extends h implements p {

    /* renamed from: i  reason: collision with root package name */
    public int f6599i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ g[] f6600j;

    /* renamed from: o  reason: collision with root package name */
    public final /* synthetic */ int f6601o;

    /* renamed from: p  reason: collision with root package name */
    public final /* synthetic */ AtomicInteger f6602p;

    /* renamed from: q  reason: collision with root package name */
    public final /* synthetic */ C0553h f6603q;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public i(g[] gVarArr, int i2, AtomicInteger atomicInteger, C0553h hVar, d dVar) {
        super(2, dVar);
        this.f6600j = gVarArr;
        this.f6601o = i2;
        this.f6602p = atomicInteger;
        this.f6603q = hVar;
    }

    public final Object e(Object obj, Object obj2) {
        return ((i) k((d) obj2, (C0539t) obj)).m(T0.i.f1776a);
    }

    public final d k(d dVar, Object obj) {
        return new i(this.f6600j, this.f6601o, this.f6602p, this.f6603q, dVar);
    }

    public final Object m(Object obj) {
        a aVar = a.f1858c;
        int i2 = this.f6599i;
        AtomicInteger atomicInteger = this.f6602p;
        C0553h hVar = this.f6603q;
        if (i2 == 0) {
            C0512d.G(obj);
            g[] gVarArr = this.f6600j;
            int i3 = this.f6601o;
            g gVar = gVarArr[i3];
            h hVar2 = new h(hVar, i3);
            this.f6599i = 1;
            if (gVar.a(hVar2, this) == aVar) {
                return aVar;
            }
        } else if (i2 == 1) {
            try {
                C0512d.G(obj);
            } catch (Throwable th) {
                if (atomicInteger.decrementAndGet() == 0) {
                    hVar.c((Throwable) null);
                }
                throw th;
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        if (atomicInteger.decrementAndGet() == 0) {
            hVar.c((Throwable) null);
        }
        return T0.i.f1776a;
    }
}
