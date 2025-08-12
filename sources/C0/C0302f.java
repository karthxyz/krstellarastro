package c0;

import android.os.Binder;
import android.os.Process;
import java.util.concurrent.Callable;

/* renamed from: c0.f  reason: case insensitive filesystem */
public final class C0302f implements Callable {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0297a f4110c;

    public C0302f(C0297a aVar) {
        this.f4110c = aVar;
    }

    public final Object call() {
        C0297a aVar = this.f4110c;
        aVar.g.set(true);
        Object obj = null;
        try {
            Process.setThreadPriority(10);
            obj = aVar.f4109j.onLoadInBackground();
            Binder.flushPendingCommands();
            aVar.a(obj);
            return obj;
        } catch (Throwable th) {
            aVar.a(obj);
            throw th;
        }
    }
}
