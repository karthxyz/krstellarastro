package m1;

import J0.a;
import r1.y;

public abstract class G implements Runnable, Comparable, D {
    private volatile Object _heap;

    /* renamed from: c  reason: collision with root package name */
    public long f6377c;

    /* renamed from: d  reason: collision with root package name */
    public int f6378d;

    public final y a() {
        Object obj = this._heap;
        if (obj instanceof y) {
            return (y) obj;
        }
        return null;
    }

    public final void b() {
        H h2;
        synchronized (this) {
            try {
                Object obj = this._heap;
                a aVar = C0541v.f6444b;
                if (obj != aVar) {
                    if (obj instanceof H) {
                        h2 = (H) obj;
                    } else {
                        h2 = null;
                    }
                    if (h2 != null) {
                        h2.c(this);
                    }
                    this._heap = aVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:35:0x004c A[Catch:{ all -> 0x002e }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int c(long r9, m1.H r11, m1.I r12) {
        /*
            r8 = this;
            monitor-enter(r8)
            java.lang.Object r0 = r8._heap     // Catch:{ all -> 0x0025 }
            J0.a r1 = m1.C0541v.f6444b     // Catch:{ all -> 0x0025 }
            if (r0 != r1) goto L_0x000a
            monitor-exit(r8)
            r9 = 2
            return r9
        L_0x000a:
            monitor-enter(r11)     // Catch:{ all -> 0x0025 }
            m1.G[] r0 = r11.f6679a     // Catch:{ all -> 0x002e }
            r1 = 0
            if (r0 == 0) goto L_0x0013
            r0 = r0[r1]     // Catch:{ all -> 0x002e }
            goto L_0x0014
        L_0x0013:
            r0 = 0
        L_0x0014:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r2 = m1.I.f6380j     // Catch:{ all -> 0x002e }
            r12.getClass()     // Catch:{ all -> 0x002e }
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r2 = m1.I.f6382p     // Catch:{ all -> 0x002e }
            int r12 = r2.get(r12)     // Catch:{ all -> 0x002e }
            if (r12 == 0) goto L_0x0027
            monitor-exit(r11)     // Catch:{ all -> 0x0025 }
            monitor-exit(r8)
            r9 = 1
            return r9
        L_0x0025:
            r9 = move-exception
            goto L_0x0056
        L_0x0027:
            r2 = 0
            if (r0 != 0) goto L_0x0030
        L_0x002b:
            r11.f6379c = r9     // Catch:{ all -> 0x002e }
            goto L_0x0043
        L_0x002e:
            r9 = move-exception
            goto L_0x0054
        L_0x0030:
            long r4 = r0.f6377c     // Catch:{ all -> 0x002e }
            long r6 = r4 - r9
            int r12 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r12 < 0) goto L_0x0039
            goto L_0x003a
        L_0x0039:
            r9 = r4
        L_0x003a:
            long r4 = r11.f6379c     // Catch:{ all -> 0x002e }
            long r4 = r9 - r4
            int r12 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r12 <= 0) goto L_0x0043
            goto L_0x002b
        L_0x0043:
            long r9 = r8.f6377c     // Catch:{ all -> 0x002e }
            long r4 = r11.f6379c     // Catch:{ all -> 0x002e }
            long r9 = r9 - r4
            int r9 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            if (r9 >= 0) goto L_0x004e
            r8.f6377c = r4     // Catch:{ all -> 0x002e }
        L_0x004e:
            r11.a(r8)     // Catch:{ all -> 0x002e }
            monitor-exit(r11)     // Catch:{ all -> 0x0025 }
            monitor-exit(r8)
            return r1
        L_0x0054:
            monitor-exit(r11)     // Catch:{ all -> 0x0025 }
            throw r9     // Catch:{ all -> 0x0025 }
        L_0x0056:
            monitor-exit(r8)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: m1.G.c(long, m1.H, m1.I):int");
    }

    public final int compareTo(Object obj) {
        int i2 = ((this.f6377c - ((G) obj).f6377c) > 0 ? 1 : ((this.f6377c - ((G) obj).f6377c) == 0 ? 0 : -1));
        if (i2 > 0) {
            return 1;
        }
        if (i2 < 0) {
            return -1;
        }
        return 0;
    }

    public final void e(H h2) {
        if (this._heap != C0541v.f6444b) {
            this._heap = h2;
            return;
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    public String toString() {
        return "Delayed[nanos=" + this.f6377c + ']';
    }
}
