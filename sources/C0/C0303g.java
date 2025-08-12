package c0;

import android.util.Log;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

/* renamed from: c0.g  reason: case insensitive filesystem */
public final class C0303g extends FutureTask {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0297a f4111c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0303g(C0297a aVar, C0302f fVar) {
        super(fVar);
        this.f4111c = aVar;
    }

    public final void done() {
        C0297a aVar = this.f4111c;
        try {
            Object obj = get();
            if (!aVar.g.get()) {
                aVar.a(obj);
            }
        } catch (InterruptedException e2) {
            Log.w("AsyncTask", e2);
        } catch (ExecutionException e3) {
            throw new RuntimeException("An error occurred while executing doInBackground()", e3.getCause());
        } catch (CancellationException unused) {
            if (!aVar.g.get()) {
                aVar.a((Object) null);
            }
        } catch (Throwable th) {
            throw new RuntimeException("An error occurred while executing doInBackground()", th);
        }
    }
}
