package r;

import com.google.common.util.concurrent.ListenableFuture;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

public final class l implements ListenableFuture {

    /* renamed from: c  reason: collision with root package name */
    public final WeakReference f5340c;

    /* renamed from: d  reason: collision with root package name */
    public final k f5341d = new k(this);

    public l(i iVar) {
        this.f5340c = new WeakReference(iVar);
    }

    public final void addListener(Runnable runnable, Executor executor) {
        this.f5341d.addListener(runnable, executor);
    }

    public final boolean cancel(boolean z2) {
        i iVar = (i) this.f5340c.get();
        boolean cancel = this.f5341d.cancel(z2);
        if (cancel && iVar != null) {
            iVar.f5335a = null;
            iVar.f5336b = null;
            iVar.f5337c.i((Object) null);
        }
        return cancel;
    }

    public final Object get() {
        return this.f5341d.get();
    }

    public final boolean isCancelled() {
        return this.f5341d.f5332c instanceof C0389a;
    }

    public final boolean isDone() {
        return this.f5341d.isDone();
    }

    public final String toString() {
        return this.f5341d.toString();
    }

    public final Object get(long j2, TimeUnit timeUnit) {
        return this.f5341d.get(j2, timeUnit);
    }
}
