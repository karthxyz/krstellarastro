package t0;

import android.content.Context;
import androidx.work.WorkerParameters;
import f1.g;

public final class k {

    /* renamed from: a  reason: collision with root package name */
    public static final k f5480a = new Object();

    /* renamed from: b  reason: collision with root package name */
    public static final k f5481b = new Object();

    public static long b() {
        return System.currentTimeMillis();
    }

    public w a(Context context, String str, WorkerParameters workerParameters) {
        g.e(context, "appContext");
        g.e(str, "workerClassName");
        g.e(workerParameters, "workerParameters");
        try {
            Class<? extends U> asSubclass = Class.forName(str).asSubclass(w.class);
            g.d(asSubclass, "{\n                Class.…class.java)\n            }");
            try {
                Object newInstance = asSubclass.getDeclaredConstructor(new Class[]{Context.class, WorkerParameters.class}).newInstance(new Object[]{context, workerParameters});
                g.d(newInstance, "{\n                val co…Parameters)\n            }");
                w wVar = (w) newInstance;
                if (!wVar.f5502d) {
                    return wVar;
                }
                throw new IllegalStateException("WorkerFactory (" + getClass().getName() + ") returned an instance of a ListenableWorker (" + str + ") which has already been invoked. createWorker() must always return a new instance of a ListenableWorker.");
            } catch (Throwable th) {
                x.e().d(J.f5445a, "Could not instantiate ".concat(str), th);
                throw th;
            }
        } catch (Throwable th2) {
            x.e().d(J.f5445a, "Invalid class: ".concat(str), th2);
            throw th2;
        }
    }
}
