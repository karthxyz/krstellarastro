package F0;

import C0.o;
import K1.C0512d;
import T0.i;
import X0.a;
import Y0.h;
import com.google.common.util.concurrent.ListenableFuture;
import e1.p;
import f.O;
import java.util.concurrent.atomic.AtomicInteger;
import m1.C0539t;

public final class d extends h implements p {

    /* renamed from: i  reason: collision with root package name */
    public int f246i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ O f247j;

    /* renamed from: o  reason: collision with root package name */
    public final /* synthetic */ o f248o;

    /* renamed from: p  reason: collision with root package name */
    public final /* synthetic */ AtomicInteger f249p;

    /* renamed from: q  reason: collision with root package name */
    public final /* synthetic */ ListenableFuture f250q;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d(O o2, o oVar, AtomicInteger atomicInteger, ListenableFuture listenableFuture, W0.d dVar) {
        super(2, dVar);
        this.f247j = o2;
        this.f248o = oVar;
        this.f249p = atomicInteger;
        this.f250q = listenableFuture;
    }

    public final Object e(Object obj, Object obj2) {
        return ((d) k((W0.d) obj2, (C0539t) obj)).m(i.f1776a);
    }

    public final W0.d k(W0.d dVar, Object obj) {
        return new d(this.f247j, this.f248o, this.f249p, this.f250q, dVar);
    }

    public final Object m(Object obj) {
        a aVar = a.f1858c;
        int i2 = this.f246i;
        if (i2 == 0) {
            C0512d.G(obj);
            this.f246i = 1;
            obj = m.a(this.f247j, this.f248o, this);
            if (obj == aVar) {
                return aVar;
            }
        } else if (i2 == 1) {
            C0512d.G(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this.f249p.set(((Number) obj).intValue());
        this.f250q.cancel(true);
        return i.f1776a;
    }
}
