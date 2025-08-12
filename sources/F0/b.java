package F0;

import K1.C0512d;
import T0.i;
import W0.d;
import X0.a;
import Y0.h;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import e1.p;
import m1.C0539t;

public final class b extends h implements p {

    /* renamed from: i  reason: collision with root package name */
    public int f242i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ ConstraintTrackingWorker f243j;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b(ConstraintTrackingWorker constraintTrackingWorker, d dVar) {
        super(2, dVar);
        this.f243j = constraintTrackingWorker;
    }

    public final Object e(Object obj, Object obj2) {
        return ((b) k((d) obj2, (C0539t) obj)).m(i.f1776a);
    }

    public final d k(d dVar, Object obj) {
        return new b(this.f243j, dVar);
    }

    public final Object m(Object obj) {
        a aVar = a.f1858c;
        int i2 = this.f242i;
        if (i2 == 0) {
            C0512d.G(obj);
            this.f242i = 1;
            obj = ConstraintTrackingWorker.e(this.f243j, this);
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
