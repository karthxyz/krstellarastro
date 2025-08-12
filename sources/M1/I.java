package m1;

import J0.a;
import U0.d;
import W0.i;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import r1.n;
import r1.y;

public abstract class I extends J implements C0544y {

    /* renamed from: j  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f6380j;

    /* renamed from: o  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f6381o;

    /* renamed from: p  reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f6382p;
    private volatile Object _delayed;
    private volatile int _isCompleted = 0;
    private volatile Object _queue;

    static {
        Class<I> cls = I.class;
        Class<Object> cls2 = Object.class;
        f6380j = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "_queue");
        f6381o = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "_delayed");
        f6382p = AtomicIntegerFieldUpdater.newUpdater(cls, "_isCompleted");
    }

    /* JADX WARNING: Removed duplicated region for block: B:31:0x0055  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x006c A[LOOP:2: B:37:0x006c->B:40:0x0077, LOOP_START] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x008a  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x008e  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x0088 A[EDGE_INSN: B:80:0x0088->B:46:0x0088 ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final long A() {
        /*
            r10 = this;
            boolean r0 = r10.v()
            r1 = 0
            if (r0 == 0) goto L_0x0009
            return r1
        L_0x0009:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = f6381o
            java.lang.Object r0 = r0.get(r10)
            m1.H r0 = (m1.H) r0
            r3 = 0
            if (r0 == 0) goto L_0x004c
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r4 = r1.y.f6678b
            int r4 = r4.get(r0)
            if (r4 != 0) goto L_0x001d
            goto L_0x004c
        L_0x001d:
            long r4 = java.lang.System.nanoTime()
        L_0x0021:
            monitor-enter(r0)
            m1.G[] r6 = r0.f6679a     // Catch:{ all -> 0x0043 }
            r7 = 0
            if (r6 == 0) goto L_0x002a
            r6 = r6[r7]     // Catch:{ all -> 0x0043 }
            goto L_0x002b
        L_0x002a:
            r6 = r3
        L_0x002b:
            if (r6 != 0) goto L_0x0030
            monitor-exit(r0)
            r6 = r3
            goto L_0x0047
        L_0x0030:
            long r8 = r6.f6377c     // Catch:{ all -> 0x0043 }
            long r8 = r4 - r8
            int r8 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r8 < 0) goto L_0x0045
            boolean r6 = r10.y(r6)     // Catch:{ all -> 0x0043 }
            if (r6 == 0) goto L_0x0045
            m1.G r6 = r0.d(r7)     // Catch:{ all -> 0x0043 }
            goto L_0x0046
        L_0x0043:
            r1 = move-exception
            goto L_0x004a
        L_0x0045:
            r6 = r3
        L_0x0046:
            monitor-exit(r0)
        L_0x0047:
            if (r6 != 0) goto L_0x0021
            goto L_0x004c
        L_0x004a:
            monitor-exit(r0)
            throw r1
        L_0x004c:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = f6380j
            java.lang.Object r4 = r0.get(r10)
            if (r4 != 0) goto L_0x0055
            goto L_0x0088
        L_0x0055:
            boolean r5 = r4 instanceof r1.n
            if (r5 == 0) goto L_0x007a
            r5 = r4
            r1.n r5 = (r1.n) r5
            java.lang.Object r6 = r5.d()
            J0.a r7 = r1.n.g
            if (r6 == r7) goto L_0x0068
            r3 = r6
            java.lang.Runnable r3 = (java.lang.Runnable) r3
            goto L_0x0088
        L_0x0068:
            r1.n r5 = r5.c()
        L_0x006c:
            boolean r6 = r0.compareAndSet(r10, r4, r5)
            if (r6 == 0) goto L_0x0073
            goto L_0x004c
        L_0x0073:
            java.lang.Object r6 = r0.get(r10)
            if (r6 == r4) goto L_0x006c
            goto L_0x004c
        L_0x007a:
            J0.a r5 = m1.C0541v.f6445c
            if (r4 != r5) goto L_0x007f
            goto L_0x0088
        L_0x007f:
            boolean r5 = r0.compareAndSet(r10, r4, r3)
            if (r5 == 0) goto L_0x00ef
            r3 = r4
            java.lang.Runnable r3 = (java.lang.Runnable) r3
        L_0x0088:
            if (r3 == 0) goto L_0x008e
            r3.run()
            return r1
        L_0x008e:
            U0.d r0 = r10.f6384i
            r3 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            if (r0 != 0) goto L_0x0099
        L_0x0097:
            r5 = r3
            goto L_0x00a1
        L_0x0099:
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x00a0
            goto L_0x0097
        L_0x00a0:
            r5 = r1
        L_0x00a1:
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 != 0) goto L_0x00a6
            goto L_0x00ee
        L_0x00a6:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = f6380j
            java.lang.Object r0 = r0.get(r10)
            if (r0 == 0) goto L_0x00d2
            boolean r5 = r0 instanceof r1.n
            if (r5 == 0) goto L_0x00cc
            r1.n r0 = (r1.n) r0
            java.util.concurrent.atomic.AtomicLongFieldUpdater r5 = r1.n.f6663f
            long r5 = r5.get(r0)
            r7 = 1073741823(0x3fffffff, double:5.304989472E-315)
            long r7 = r7 & r5
            int r0 = (int) r7
            r7 = 1152921503533105152(0xfffffffc0000000, double:1.2882296003504729E-231)
            long r5 = r5 & r7
            r7 = 30
            long r5 = r5 >> r7
            int r5 = (int) r5
            if (r0 != r5) goto L_0x00ee
            goto L_0x00d2
        L_0x00cc:
            J0.a r5 = m1.C0541v.f6445c
            if (r0 != r5) goto L_0x00ee
        L_0x00d0:
            r1 = r3
            goto L_0x00ee
        L_0x00d2:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = f6381o
            java.lang.Object r0 = r0.get(r10)
            m1.H r0 = (m1.H) r0
            if (r0 == 0) goto L_0x00d0
            m1.G r0 = r0.b()
            if (r0 != 0) goto L_0x00e3
            goto L_0x00d0
        L_0x00e3:
            long r3 = r0.f6377c
            long r5 = java.lang.System.nanoTime()
            long r3 = r3 - r5
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 >= 0) goto L_0x00d0
        L_0x00ee:
            return r1
        L_0x00ef:
            java.lang.Object r5 = r0.get(r10)
            if (r5 == r4) goto L_0x007f
            goto L_0x004c
        */
        throw new UnsupportedOperationException("Method not decompiled: m1.I.A():long");
    }

    /* JADX WARNING: type inference failed for: r4v0, types: [java.lang.Object, m1.H] */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0022 A[LOOP:0: B:10:0x0022->B:13:0x002d, LOOP_START] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void B(long r6, m1.G r8) {
        /*
            r5 = this;
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = f6382p
            int r0 = r0.get(r5)
            r1 = 1
            if (r0 == 0) goto L_0x000b
            r0 = r1
            goto L_0x000c
        L_0x000b:
            r0 = 0
        L_0x000c:
            r2 = 0
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r3 = f6381o
            if (r0 == 0) goto L_0x0013
            r0 = r1
            goto L_0x003c
        L_0x0013:
            java.lang.Object r0 = r3.get(r5)
            m1.H r0 = (m1.H) r0
            if (r0 != 0) goto L_0x0038
            m1.H r4 = new m1.H
            r4.<init>()
            r4.f6379c = r6
        L_0x0022:
            boolean r0 = r3.compareAndSet(r5, r2, r4)
            if (r0 == 0) goto L_0x0029
            goto L_0x002f
        L_0x0029:
            java.lang.Object r0 = r3.get(r5)
            if (r0 == 0) goto L_0x0022
        L_0x002f:
            java.lang.Object r0 = r3.get(r5)
            f1.g.b(r0)
            m1.H r0 = (m1.H) r0
        L_0x0038:
            int r0 = r8.c(r6, r0, r5)
        L_0x003c:
            if (r0 == 0) goto L_0x0054
            if (r0 == r1) goto L_0x0050
            r6 = 2
            if (r0 != r6) goto L_0x0044
            goto L_0x006f
        L_0x0044:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "unexpected result"
            java.lang.String r7 = r7.toString()
            r6.<init>(r7)
            throw r6
        L_0x0050:
            r5.w(r6, r8)
            goto L_0x006f
        L_0x0054:
            java.lang.Object r6 = r3.get(r5)
            m1.H r6 = (m1.H) r6
            if (r6 == 0) goto L_0x0060
            m1.G r2 = r6.b()
        L_0x0060:
            if (r2 != r8) goto L_0x006f
            java.lang.Thread r6 = r5.s()
            java.lang.Thread r7 = java.lang.Thread.currentThread()
            if (r7 == r6) goto L_0x006f
            java.util.concurrent.locks.LockSupport.unpark(r6)
        L_0x006f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: m1.I.B(long, m1.G):void");
    }

    public final void b(long j2, C0526f fVar) {
        long j3 = 0;
        if (j2 > 0) {
            if (j2 >= 9223372036854L) {
                j3 = Long.MAX_VALUE;
            } else {
                j3 = 1000000 * j2;
            }
        }
        if (j3 < 4611686018427387903L) {
            long nanoTime = System.nanoTime();
            F f2 = new F(this, j3 + nanoTime, fVar);
            B(nanoTime, f2);
            fVar.t(new C0524d(f2, 1));
        }
    }

    public final void n(i iVar, Runnable runnable) {
        x(runnable);
    }

    public void shutdown() {
        G g;
        ThreadLocal threadLocal = i0.f6419a;
        i0.f6419a.set((Object) null);
        f6382p.set(this, 1);
        loop0:
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6380j;
            Object obj = atomicReferenceFieldUpdater.get(this);
            a aVar = C0541v.f6445c;
            if (obj != null) {
                if (!(obj instanceof n)) {
                    if (obj != aVar) {
                        n nVar = new n(8, true);
                        nVar.a((Runnable) obj);
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, nVar)) {
                            if (atomicReferenceFieldUpdater.get(this) != obj) {
                            }
                        }
                        break loop0;
                    }
                    break;
                }
                ((n) obj).b();
                break;
            }
            while (!atomicReferenceFieldUpdater.compareAndSet(this, (Object) null, aVar)) {
                if (atomicReferenceFieldUpdater.get(this) != null) {
                }
            }
            break loop0;
        }
        do {
        } while (A() <= 0);
        long nanoTime = System.nanoTime();
        while (true) {
            H h2 = (H) f6381o.get(this);
            if (h2 != null) {
                synchronized (h2) {
                    if (y.f6678b.get(h2) > 0) {
                        g = h2.d(0);
                    } else {
                        g = null;
                    }
                }
                if (g != null) {
                    w(nanoTime, g);
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }

    public void x(Runnable runnable) {
        if (y(runnable)) {
            Thread s2 = s();
            if (Thread.currentThread() != s2) {
                LockSupport.unpark(s2);
                return;
            }
            return;
        }
        C0542w.f6452q.x(runnable);
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x003f A[LOOP:2: B:21:0x003f->B:24:0x004a, LOOP_START] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean y(java.lang.Runnable r7) {
        /*
            r6 = this;
        L_0x0000:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = f6380j
            java.lang.Object r1 = r0.get(r6)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r2 = f6382p
            int r2 = r2.get(r6)
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L_0x0012
            r2 = r4
            goto L_0x0013
        L_0x0012:
            r2 = r3
        L_0x0013:
            if (r2 == 0) goto L_0x0016
            return r3
        L_0x0016:
            if (r1 != 0) goto L_0x0027
        L_0x0018:
            r1 = 0
            boolean r1 = r0.compareAndSet(r6, r1, r7)
            if (r1 == 0) goto L_0x0020
            return r4
        L_0x0020:
            java.lang.Object r1 = r0.get(r6)
            if (r1 == 0) goto L_0x0018
            goto L_0x0000
        L_0x0027:
            boolean r2 = r1 instanceof r1.n
            if (r2 == 0) goto L_0x004e
            r2 = r1
            r1.n r2 = (r1.n) r2
            int r5 = r2.a(r7)
            if (r5 == 0) goto L_0x004d
            if (r5 == r4) goto L_0x003b
            r0 = 2
            if (r5 == r0) goto L_0x003a
            goto L_0x0000
        L_0x003a:
            return r3
        L_0x003b:
            r1.n r2 = r2.c()
        L_0x003f:
            boolean r3 = r0.compareAndSet(r6, r1, r2)
            if (r3 == 0) goto L_0x0046
            goto L_0x0000
        L_0x0046:
            java.lang.Object r3 = r0.get(r6)
            if (r3 == r1) goto L_0x003f
            goto L_0x0000
        L_0x004d:
            return r4
        L_0x004e:
            J0.a r2 = m1.C0541v.f6445c
            if (r1 != r2) goto L_0x0053
            return r3
        L_0x0053:
            r1.n r2 = new r1.n
            r3 = 8
            r2.<init>(r3, r4)
            r3 = r1
            java.lang.Runnable r3 = (java.lang.Runnable) r3
            r2.a(r3)
            r2.a(r7)
        L_0x0063:
            boolean r3 = r0.compareAndSet(r6, r1, r2)
            if (r3 == 0) goto L_0x006a
            return r4
        L_0x006a:
            java.lang.Object r3 = r0.get(r6)
            if (r3 == r1) goto L_0x0063
            goto L_0x0000
        */
        throw new UnsupportedOperationException("Method not decompiled: m1.I.y(java.lang.Runnable):boolean");
    }

    public final boolean z() {
        boolean z2;
        d dVar = this.f6384i;
        if (dVar != null) {
            z2 = dVar.isEmpty();
        } else {
            z2 = true;
        }
        if (!z2) {
            return false;
        }
        H h2 = (H) f6381o.get(this);
        if (h2 != null && y.f6678b.get(h2) != 0) {
            return false;
        }
        Object obj = f6380j.get(this);
        if (obj == null) {
            return true;
        }
        if (obj instanceof n) {
            long j2 = n.f6663f.get((n) obj);
            if (((int) (1073741823 & j2)) == ((int) ((j2 & 1152921503533105152L) >> 30))) {
                return true;
            }
        } else if (obj == C0541v.f6445c) {
            return true;
        }
        return false;
    }
}
