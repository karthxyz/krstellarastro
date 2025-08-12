package t1;

import I0.g;
import java.util.concurrent.TimeUnit;
import r1.C0560a;
import r1.w;

public abstract class j {

    /* renamed from: a  reason: collision with root package name */
    public static final String f6706a;

    /* renamed from: b  reason: collision with root package name */
    public static final long f6707b = C0560a.j(100000, 1, Long.MAX_VALUE, "kotlinx.coroutines.scheduler.resolution.ns");

    /* renamed from: c  reason: collision with root package name */
    public static final int f6708c;

    /* renamed from: d  reason: collision with root package name */
    public static final int f6709d = C0560a.k("kotlinx.coroutines.scheduler.max.pool.size", 2097150, 0, 2097150, 4);

    /* renamed from: e  reason: collision with root package name */
    public static final long f6710e = TimeUnit.SECONDS.toNanos(C0560a.j(60, 1, Long.MAX_VALUE, "kotlinx.coroutines.scheduler.keep.alive.sec"));

    /* renamed from: f  reason: collision with root package name */
    public static final C0572f f6711f = C0572f.f6701a;
    public static final g g = new g(0);

    /* renamed from: h  reason: collision with root package name */
    public static final g f6712h = new g(1);

    static {
        String str;
        int i2 = w.f6674a;
        try {
            str = System.getProperty("kotlinx.coroutines.scheduler.default.name");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str == null) {
            str = "DefaultDispatcher";
        }
        f6706a = str;
        int i3 = w.f6674a;
        if (i3 < 2) {
            i3 = 2;
        }
        f6708c = C0560a.k("kotlinx.coroutines.scheduler.core.pool.size", i3, 1, 0, 8);
    }
}
