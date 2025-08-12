package F0;

import C0.o;
import K1.C0512d;
import T0.i;
import W0.d;
import X0.a;
import Y0.h;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import e1.p;
import f.O;
import m1.C0539t;
import t0.w;

public final class g extends h implements p {

    /* renamed from: i  reason: collision with root package name */
    public int f262i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ ConstraintTrackingWorker f263j;

    /* renamed from: o  reason: collision with root package name */
    public final /* synthetic */ w f264o;

    /* renamed from: p  reason: collision with root package name */
    public final /* synthetic */ O f265p;

    /* renamed from: q  reason: collision with root package name */
    public final /* synthetic */ o f266q;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public g(ConstraintTrackingWorker constraintTrackingWorker, w wVar, O o2, o oVar, d dVar) {
        super(2, dVar);
        this.f263j = constraintTrackingWorker;
        this.f264o = wVar;
        this.f265p = o2;
        this.f266q = oVar;
    }

    public final Object e(Object obj, Object obj2) {
        return ((g) k((d) obj2, (C0539t) obj)).m(i.f1776a);
    }

    public final d k(d dVar, Object obj) {
        return new g(this.f263j, this.f264o, this.f265p, this.f266q, dVar);
    }

    public final Object m(Object obj) {
        a aVar = a.f1858c;
        int i2 = this.f262i;
        if (i2 == 0) {
            C0512d.G(obj);
            this.f262i = 1;
            obj = ConstraintTrackingWorker.d(this.f263j, this.f264o, this.f265p, this.f266q, this);
            if (obj == aVar) {
                return aVar;
            }
        } else if (i2 == 1) {
            C0512d.G(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return obj;
    }
}
