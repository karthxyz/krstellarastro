package G0;

import D0.o;
import D0.u;
import G.d;
import androidx.fragment.app.s0;
import androidx.transition.C0284y;
import com.google.android.datatransport.runtime.EventInternal;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.scheduling.DefaultScheduler;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import e1.a;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import r.i;
import r.j;
import r.n;
import t0.l;
import t0.p;
import t0.q;

public final /* synthetic */ class b implements SynchronizationGuard.CriticalSection, d, j {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f295c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f296d;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Object f297f;

    public /* synthetic */ b(o oVar, u uVar) {
        this.f295c = oVar;
        this.f296d = "setForegroundAsync";
        this.f297f = uVar;
    }

    public void a() {
        Runnable runnable = (Runnable) this.f295c;
        if (runnable == null) {
            ((C0284y) this.f296d).cancel();
            runnable = (Runnable) this.f297f;
        }
        runnable.run();
    }

    public Object b(i iVar) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        p pVar = new p(atomicBoolean, 0);
        l lVar = l.f5482c;
        n nVar = iVar.f5337c;
        if (nVar != null) {
            nVar.addListener(pVar, lVar);
        }
        ((Executor) this.f295c).execute(new q(atomicBoolean, iVar, (a) this.f297f, 0));
        return (String) this.f296d;
    }

    public Object execute() {
        return ((DefaultScheduler) this.f295c).lambda$schedule$0((TransportContext) this.f296d, (EventInternal) this.f297f);
    }

    public /* synthetic */ b(C0284y yVar, s0 s0Var) {
        this.f295c = null;
        this.f296d = yVar;
        this.f297f = s0Var;
    }

    public /* synthetic */ b(DefaultScheduler defaultScheduler, TransportContext transportContext, EventInternal eventInternal) {
        this.f295c = defaultScheduler;
        this.f296d = transportContext;
        this.f297f = eventInternal;
    }
}
