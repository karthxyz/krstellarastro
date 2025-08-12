package v0;

import C0.e;
import android.os.Handler;
import f.O;
import f1.g;
import java.util.LinkedHashMap;
import java.util.concurrent.TimeUnit;
import u0.C0437k;

/* renamed from: v0.d  reason: case insensitive filesystem */
public final class C0458d {

    /* renamed from: a  reason: collision with root package name */
    public final O f5852a;

    /* renamed from: b  reason: collision with root package name */
    public final e f5853b;

    /* renamed from: c  reason: collision with root package name */
    public final long f5854c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f5855d = new Object();

    /* renamed from: e  reason: collision with root package name */
    public final LinkedHashMap f5856e = new LinkedHashMap();

    public C0458d(O o2, e eVar) {
        g.e(o2, "runnableScheduler");
        long millis = TimeUnit.MINUTES.toMillis(90);
        this.f5852a = o2;
        this.f5853b = eVar;
        this.f5854c = millis;
    }

    public final void a(C0437k kVar) {
        Runnable runnable;
        g.e(kVar, "token");
        synchronized (this.f5855d) {
            runnable = (Runnable) this.f5856e.remove(kVar);
        }
        if (runnable != null) {
            ((Handler) this.f5852a.f4755a).removeCallbacks(runnable);
        }
    }

    public final void b(C0437k kVar) {
        g.e(kVar, "token");
        A0.g gVar = new A0.g(5, this, kVar);
        synchronized (this.f5855d) {
            Runnable runnable = (Runnable) this.f5856e.put(kVar, gVar);
        }
        O o2 = this.f5852a;
        ((Handler) o2.f4755a).postDelayed(gVar, this.f5854c);
    }
}
