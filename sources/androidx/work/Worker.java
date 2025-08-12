package androidx.work;

import K1.C0512d;
import android.content.Context;
import f1.g;
import java.util.concurrent.Executor;
import r.l;
import t0.C0404I;
import t0.u;
import t0.w;

public abstract class Worker extends w {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Worker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        g.e(context, "context");
        g.e(workerParameters, "workerParams");
    }

    public final l a() {
        Executor executor = this.f5500b.f4049c;
        g.d(executor, "backgroundExecutor");
        return C0512d.q(new com.google.android.datatransport.runtime.scheduling.jobscheduling.g(2, executor, new C0404I(this, 0)));
    }

    public final l b() {
        Executor executor = this.f5500b.f4049c;
        g.d(executor, "backgroundExecutor");
        return C0512d.q(new com.google.android.datatransport.runtime.scheduling.jobscheduling.g(2, executor, new C0404I(this, 1)));
    }

    public abstract u c();
}
