package E0;

import C0.i;
import android.os.Handler;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

public final class a implements Executor {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f239c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f240d;

    public /* synthetic */ a(Object obj, int i2) {
        this.f239c = i2;
        this.f240d = obj;
    }

    public final void execute(Runnable runnable) {
        switch (this.f239c) {
            case 0:
                ((Handler) ((i) this.f240d).f139f).post(runnable);
                return;
            default:
                runnable.getClass();
                Handler handler = (Handler) this.f240d;
                if (!handler.post(runnable)) {
                    throw new RejectedExecutionException(handler + " is shutting down");
                }
                return;
        }
    }
}
