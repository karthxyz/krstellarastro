package t0;

import android.content.Context;
import androidx.work.WorkerParameters;
import java.util.concurrent.atomic.AtomicInteger;
import r.l;

public abstract class w {

    /* renamed from: a  reason: collision with root package name */
    public final Context f5499a;

    /* renamed from: b  reason: collision with root package name */
    public final WorkerParameters f5500b;

    /* renamed from: c  reason: collision with root package name */
    public final AtomicInteger f5501c = new AtomicInteger(-256);

    /* renamed from: d  reason: collision with root package name */
    public boolean f5502d;

    public w(Context context, WorkerParameters workerParameters) {
        if (context == null) {
            throw new IllegalArgumentException("Application Context is null");
        } else if (workerParameters != null) {
            this.f5499a = context;
            this.f5500b = workerParameters;
        } else {
            throw new IllegalArgumentException("WorkerParameters is null");
        }
    }

    public abstract l a();

    public abstract l b();
}
