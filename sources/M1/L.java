package m1;

import B0.b;
import W0.i;
import java.lang.reflect.Method;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import r1.C0562c;

public final class L extends K implements C0544y {

    /* renamed from: f  reason: collision with root package name */
    public final Executor f6385f;

    public L(Executor executor) {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor;
        this.f6385f = executor;
        Method method = C0562c.f6641a;
        try {
            if (executor instanceof ScheduledThreadPoolExecutor) {
                scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) executor;
            } else {
                scheduledThreadPoolExecutor = null;
            }
            if (scheduledThreadPoolExecutor != null) {
                Method method2 = C0562c.f6641a;
                if (method2 != null) {
                    method2.invoke(scheduledThreadPoolExecutor, new Object[]{Boolean.TRUE});
                }
            }
        } catch (Throwable unused) {
        }
    }

    public final void b(long j2, C0526f fVar) {
        ScheduledExecutorService scheduledExecutorService;
        Executor executor = this.f6385f;
        ScheduledFuture<?> scheduledFuture = null;
        if (executor instanceof ScheduledExecutorService) {
            scheduledExecutorService = (ScheduledExecutorService) executor;
        } else {
            scheduledExecutorService = null;
        }
        if (scheduledExecutorService != null) {
            try {
                scheduledFuture = scheduledExecutorService.schedule(new b(this, 6, fVar, false), j2, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e2) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e2);
                S s2 = (S) fVar.f6416i.e(C0538s.f6442d);
                if (s2 != null) {
                    s2.a(cancellationException);
                }
            }
        }
        if (scheduledFuture != null) {
            fVar.t(new C0524d(scheduledFuture, 0));
        } else {
            C0542w.f6452q.b(j2, fVar);
        }
    }

    public final void close() {
        ExecutorService executorService;
        Executor executor = this.f6385f;
        if (executor instanceof ExecutorService) {
            executorService = (ExecutorService) executor;
        } else {
            executorService = null;
        }
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof L) || ((L) obj).f6385f != this.f6385f) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f6385f);
    }

    public final void n(i iVar, Runnable runnable) {
        try {
            this.f6385f.execute(runnable);
        } catch (RejectedExecutionException e2) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e2);
            S s2 = (S) iVar.e(C0538s.f6442d);
            if (s2 != null) {
                s2.a(cancellationException);
            }
            C.f6374b.n(iVar, runnable);
        }
    }

    public final String toString() {
        return this.f6385f.toString();
    }
}
