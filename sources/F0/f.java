package F0;

import W0.d;
import Y0.c;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import t0.w;

public final class f extends c {
    public ConstraintTrackingWorker g;

    /* renamed from: i  reason: collision with root package name */
    public w f258i;

    /* renamed from: j  reason: collision with root package name */
    public /* synthetic */ Object f259j;

    /* renamed from: o  reason: collision with root package name */
    public final /* synthetic */ ConstraintTrackingWorker f260o;

    /* renamed from: p  reason: collision with root package name */
    public int f261p;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public f(ConstraintTrackingWorker constraintTrackingWorker, d dVar) {
        super(dVar);
        this.f260o = constraintTrackingWorker;
    }

    public final Object m(Object obj) {
        this.f259j = obj;
        this.f261p |= Integer.MIN_VALUE;
        return ConstraintTrackingWorker.e(this.f260o, this);
    }
}
