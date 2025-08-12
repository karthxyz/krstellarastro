package m1;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;

/* renamed from: m1.w  reason: case insensitive filesystem */
public final class C0542w extends I implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    /* renamed from: q  reason: collision with root package name */
    public static final C0542w f6452q;

    /* renamed from: r  reason: collision with root package name */
    public static final long f6453r;

    /* JADX WARNING: type inference failed for: r0v0, types: [m1.J, m1.I, m1.w] */
    static {
        Long l2;
        ? i2 = new I();
        f6452q = i2;
        i2.t(false);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l2 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000);
        } catch (SecurityException unused) {
            l2 = 1000L;
        }
        f6453r = timeUnit.toNanos(l2.longValue());
    }

    public final synchronized void C() {
        int i2 = debugStatus;
        if (i2 == 2 || i2 == 3) {
            debugStatus = 3;
            I.f6380j.set(this, (Object) null);
            I.f6381o.set(this, (Object) null);
            notifyAll();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0018, code lost:
        r6 = Long.MAX_VALUE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x001e, code lost:
        java.lang.Thread.interrupted();
        r8 = A();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0029, code lost:
        if (r8 != Long.MAX_VALUE) goto L_0x0054;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x002b, code lost:
        r12 = java.lang.System.nanoTime();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0031, code lost:
        if (r6 != Long.MAX_VALUE) goto L_0x0039;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0035, code lost:
        r6 = f6453r + r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0039, code lost:
        r12 = r6 - r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x003d, code lost:
        if (r12 > 0) goto L_0x004e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x003f, code lost:
        _thread = null;
        C();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0048, code lost:
        if (z() != false) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x004a, code lost:
        s();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0050, code lost:
        if (r8 <= r12) goto L_0x0055;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0052, code lost:
        r8 = r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0054, code lost:
        r6 = Long.MAX_VALUE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0057, code lost:
        if (r8 <= 0) goto L_0x001e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:?, code lost:
        r1 = debugStatus;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x005b, code lost:
        if (r1 == 2) goto L_0x0064;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x005d, code lost:
        if (r1 != 3) goto L_0x0060;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0060, code lost:
        java.util.concurrent.locks.LockSupport.parkNanos(r14, r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x0064, code lost:
        _thread = null;
        C();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x006d, code lost:
        if (z() != false) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x006f, code lost:
        s();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x0076, code lost:
        _thread = null;
        C();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x007f, code lost:
        if (z() != false) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0081, code lost:
        s();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r14 = this;
            java.lang.ThreadLocal r0 = m1.i0.f6419a
            r0.set(r14)
            r0 = 0
            monitor-enter(r14)     // Catch:{ all -> 0x0037 }
            int r1 = debugStatus     // Catch:{ all -> 0x0073 }
            r2 = 2
            if (r1 == r2) goto L_0x0075
            r3 = 3
            if (r1 != r3) goto L_0x0011
            goto L_0x0075
        L_0x0011:
            r1 = 1
            debugStatus = r1     // Catch:{ all -> 0x0073 }
            r14.notifyAll()     // Catch:{ all -> 0x0073 }
            monitor-exit(r14)     // Catch:{ all -> 0x0037 }
            r4 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r6 = r4
        L_0x001e:
            java.lang.Thread.interrupted()     // Catch:{ all -> 0x0037 }
            long r8 = r14.A()     // Catch:{ all -> 0x0037 }
            int r1 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            r10 = 0
            if (r1 != 0) goto L_0x0054
            long r12 = java.lang.System.nanoTime()     // Catch:{ all -> 0x0037 }
            int r1 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r1 != 0) goto L_0x0039
            long r6 = f6453r     // Catch:{ all -> 0x0037 }
            long r6 = r6 + r12
            goto L_0x0039
        L_0x0037:
            r1 = move-exception
            goto L_0x0087
        L_0x0039:
            long r12 = r6 - r12
            int r1 = (r12 > r10 ? 1 : (r12 == r10 ? 0 : -1))
            if (r1 > 0) goto L_0x004e
            _thread = r0
            r14.C()
            boolean r0 = r14.z()
            if (r0 != 0) goto L_0x004d
            r14.s()
        L_0x004d:
            return
        L_0x004e:
            int r1 = (r8 > r12 ? 1 : (r8 == r12 ? 0 : -1))
            if (r1 <= 0) goto L_0x0055
            r8 = r12
            goto L_0x0055
        L_0x0054:
            r6 = r4
        L_0x0055:
            int r1 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r1 <= 0) goto L_0x001e
            int r1 = debugStatus     // Catch:{ all -> 0x0037 }
            if (r1 == r2) goto L_0x0064
            if (r1 != r3) goto L_0x0060
            goto L_0x0064
        L_0x0060:
            java.util.concurrent.locks.LockSupport.parkNanos(r14, r8)     // Catch:{ all -> 0x0037 }
            goto L_0x001e
        L_0x0064:
            _thread = r0
            r14.C()
            boolean r0 = r14.z()
            if (r0 != 0) goto L_0x0072
            r14.s()
        L_0x0072:
            return
        L_0x0073:
            r1 = move-exception
            goto L_0x0085
        L_0x0075:
            monitor-exit(r14)     // Catch:{ all -> 0x0037 }
            _thread = r0
            r14.C()
            boolean r0 = r14.z()
            if (r0 != 0) goto L_0x0084
            r14.s()
        L_0x0084:
            return
        L_0x0085:
            monitor-exit(r14)     // Catch:{ all -> 0x0037 }
            throw r1     // Catch:{ all -> 0x0037 }
        L_0x0087:
            _thread = r0
            r14.C()
            boolean r0 = r14.z()
            if (r0 != 0) goto L_0x0095
            r14.s()
        L_0x0095:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: m1.C0542w.run():void");
    }

    public final Thread s() {
        Thread thread = _thread;
        if (thread == null) {
            synchronized (this) {
                thread = _thread;
                if (thread == null) {
                    thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
                    _thread = thread;
                    thread.setDaemon(true);
                    thread.start();
                }
            }
        }
        return thread;
    }

    public final void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    public final void w(long j2, G g) {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    public final void x(Runnable runnable) {
        if (debugStatus != 4) {
            super.x(runnable);
            return;
        }
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }
}
