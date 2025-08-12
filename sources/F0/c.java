package F0;

import C0.o;
import W0.d;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import f.O;
import t0.w;

public final class c extends Y0.c {
    public /* synthetic */ Object g;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ ConstraintTrackingWorker f244i;

    /* renamed from: j  reason: collision with root package name */
    public int f245j;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(ConstraintTrackingWorker constraintTrackingWorker, d dVar) {
        super(dVar);
        this.f244i = constraintTrackingWorker;
    }

    public final Object m(Object obj) {
        this.g = obj;
        this.f245j |= Integer.MIN_VALUE;
        return ConstraintTrackingWorker.d(this.f244i, (w) null, (O) null, (o) null, this);
    }
}
