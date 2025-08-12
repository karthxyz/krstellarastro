package t1;

import I0.g;
import J0.a;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import m1.C0541v;
import r1.l;
import r1.s;
import s.f;

/* renamed from: t1.b  reason: case insensitive filesystem */
public final class C0568b implements Executor, Closeable {

    /* renamed from: p  reason: collision with root package name */
    public static final AtomicLongFieldUpdater f6690p;

    /* renamed from: q  reason: collision with root package name */
    public static final AtomicLongFieldUpdater f6691q;

    /* renamed from: r  reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f6692r;

    /* renamed from: s  reason: collision with root package name */
    public static final a f6693s = new a("NOT_IN_STACK", 3);
    private volatile int _isTerminated;

    /* renamed from: c  reason: collision with root package name */
    public final int f6694c;
    private volatile long controlState;

    /* renamed from: d  reason: collision with root package name */
    public final int f6695d;

    /* renamed from: f  reason: collision with root package name */
    public final long f6696f;
    public final String g;

    /* renamed from: i  reason: collision with root package name */
    public final C0571e f6697i;

    /* renamed from: j  reason: collision with root package name */
    public final C0571e f6698j;

    /* renamed from: o  reason: collision with root package name */
    public final s f6699o;
    private volatile long parkedWorkersStack;

    static {
        Class<C0568b> cls = C0568b.class;
        f6690p = AtomicLongFieldUpdater.newUpdater(cls, "parkedWorkersStack");
        f6691q = AtomicLongFieldUpdater.newUpdater(cls, "controlState");
        f6692r = AtomicIntegerFieldUpdater.newUpdater(cls, "_isTerminated");
    }

    /* JADX WARNING: type inference failed for: r4v9, types: [t1.e, r1.l] */
    /* JADX WARNING: type inference failed for: r4v10, types: [t1.e, r1.l] */
    public C0568b(int i2, int i3, long j2, String str) {
        this.f6694c = i2;
        this.f6695d = i3;
        this.f6696f = j2;
        this.g = str;
        if (i2 < 1) {
            throw new IllegalArgumentException(A.a.p("Core pool size ", i2, " should be at least 1").toString());
        } else if (i3 < i2) {
            throw new IllegalArgumentException(com.google.common.math.a.f("Max pool size ", i3, i2, " should be greater than or equals to core pool size ").toString());
        } else if (i3 > 2097150) {
            throw new IllegalArgumentException(A.a.p("Max pool size ", i3, " should not exceed maximal supported number of threads 2097150").toString());
        } else if (j2 > 0) {
            this.f6697i = new l();
            this.f6698j = new l();
            this.f6699o = new s((i2 + 1) * 2);
            this.controlState = ((long) i2) << 42;
            this._isTerminated = 0;
        } else {
            throw new IllegalArgumentException(("Idle worker keep alive time " + j2 + " must be positive").toString());
        }
    }

    public static /* synthetic */ void e(C0568b bVar, Runnable runnable, boolean z2, int i2) {
        g gVar = j.g;
        if ((i2 & 4) != 0) {
            z2 = false;
        }
        bVar.b(runnable, gVar, z2);
    }

    public final int a() {
        synchronized (this.f6699o) {
            try {
                if (f6692r.get(this) != 0) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = f6691q;
                long j2 = atomicLongFieldUpdater.get(this);
                int i2 = (int) (j2 & 2097151);
                int i3 = i2 - ((int) ((j2 & 4398044413952L) >> 21));
                if (i3 < 0) {
                    i3 = 0;
                }
                if (i3 >= this.f6694c) {
                    return 0;
                }
                if (i2 >= this.f6695d) {
                    return 0;
                }
                int i4 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
                if (i4 <= 0 || this.f6699o.b(i4) != null) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                C0567a aVar = new C0567a(this, i4);
                this.f6699o.c(i4, aVar);
                if (i4 == ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                    int i5 = i3 + 1;
                    aVar.start();
                    return i5;
                }
                throw new IllegalArgumentException("Failed requirement.".toString());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(Runnable runnable, g gVar, boolean z2) {
        h hVar;
        boolean z3;
        long j2;
        C0567a aVar;
        C0571e eVar;
        int i2;
        j.f6711f.getClass();
        long nanoTime = System.nanoTime();
        if (runnable instanceof h) {
            hVar = (h) runnable;
            hVar.f6703c = nanoTime;
            hVar.f6704d = gVar;
        } else {
            hVar = new i(runnable, nanoTime, gVar);
        }
        boolean z4 = false;
        if (hVar.f6704d.f1284a == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = f6691q;
        if (z3) {
            j2 = atomicLongFieldUpdater.addAndGet(this, 2097152);
        } else {
            j2 = 0;
        }
        Thread currentThread = Thread.currentThread();
        if (currentThread instanceof C0567a) {
            aVar = (C0567a) currentThread;
        } else {
            aVar = null;
        }
        if (aVar == null || !f1.g.a(aVar.f6689p, this)) {
            aVar = null;
        }
        if (!(aVar == null || (i2 = aVar.f6685f) == 5 || (hVar.f6704d.f1284a == 0 && i2 == 2))) {
            aVar.f6688o = true;
            l lVar = aVar.f6683c;
            if (z2) {
                hVar = lVar.a(hVar);
            } else {
                lVar.getClass();
                h hVar2 = (h) l.f6714b.getAndSet(lVar, hVar);
                if (hVar2 == null) {
                    hVar = null;
                } else {
                    hVar = lVar.a(hVar2);
                }
            }
        }
        if (hVar != null) {
            if (hVar.f6704d.f1284a == 1) {
                eVar = this.f6698j;
            } else {
                eVar = this.f6697i;
            }
            if (!eVar.a(hVar)) {
                throw new RejectedExecutionException(com.google.common.math.a.j(new StringBuilder(), this.g, " was terminated"));
            }
        }
        if (z2 && aVar != null) {
            z4 = true;
        }
        if (z3) {
            if (!z4 && !l() && !j(j2)) {
                l();
            }
        } else if (!z4 && !l() && !j(atomicLongFieldUpdater.get(this))) {
            l();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0087, code lost:
        if (r1 == null) goto L_0x0089;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void close() {
        /*
            r8 = this;
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = f6692r
            r1 = 0
            r2 = 1
            boolean r0 = r0.compareAndSet(r8, r1, r2)
            if (r0 != 0) goto L_0x000c
            goto L_0x00af
        L_0x000c:
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            boolean r1 = r0 instanceof t1.C0567a
            r3 = 0
            if (r1 == 0) goto L_0x0018
            t1.a r0 = (t1.C0567a) r0
            goto L_0x0019
        L_0x0018:
            r0 = r3
        L_0x0019:
            if (r0 == 0) goto L_0x0024
            t1.b r1 = r0.f6689p
            boolean r1 = f1.g.a(r1, r8)
            if (r1 == 0) goto L_0x0024
            goto L_0x0025
        L_0x0024:
            r0 = r3
        L_0x0025:
            r1.s r1 = r8.f6699o
            monitor-enter(r1)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r4 = f6691q     // Catch:{ all -> 0x00c1 }
            long r4 = r4.get(r8)     // Catch:{ all -> 0x00c1 }
            r6 = 2097151(0x1fffff, double:1.0361303E-317)
            long r4 = r4 & r6
            int r4 = (int) r4
            monitor-exit(r1)
            if (r2 > r4) goto L_0x0077
            r1 = r2
        L_0x0037:
            r1.s r5 = r8.f6699o
            java.lang.Object r5 = r5.b(r1)
            f1.g.b(r5)
            t1.a r5 = (t1.C0567a) r5
            if (r5 == r0) goto L_0x0072
        L_0x0044:
            boolean r6 = r5.isAlive()
            if (r6 == 0) goto L_0x0053
            java.util.concurrent.locks.LockSupport.unpark(r5)
            r6 = 10000(0x2710, double:4.9407E-320)
            r5.join(r6)
            goto L_0x0044
        L_0x0053:
            t1.l r5 = r5.f6683c
            t1.e r6 = r8.f6698j
            r5.getClass()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r7 = t1.l.f6714b
            java.lang.Object r7 = r7.getAndSet(r5, r3)
            t1.h r7 = (t1.h) r7
            if (r7 == 0) goto L_0x0067
            r6.a(r7)
        L_0x0067:
            t1.h r7 = r5.b()
            if (r7 != 0) goto L_0x006e
            goto L_0x0072
        L_0x006e:
            r6.a(r7)
            goto L_0x0067
        L_0x0072:
            if (r1 == r4) goto L_0x0077
            int r1 = r1 + 1
            goto L_0x0037
        L_0x0077:
            t1.e r1 = r8.f6698j
            r1.b()
            t1.e r1 = r8.f6697i
            r1.b()
        L_0x0081:
            if (r0 == 0) goto L_0x0089
            t1.h r1 = r0.a(r2)
            if (r1 != 0) goto L_0x00b0
        L_0x0089:
            t1.e r1 = r8.f6697i
            java.lang.Object r1 = r1.d()
            t1.h r1 = (t1.h) r1
            if (r1 != 0) goto L_0x00b0
            t1.e r1 = r8.f6698j
            java.lang.Object r1 = r1.d()
            t1.h r1 = (t1.h) r1
            if (r1 != 0) goto L_0x00b0
            if (r0 == 0) goto L_0x00a3
            r1 = 5
            r0.h(r1)
        L_0x00a3:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = f6690p
            r1 = 0
            r0.set(r8, r1)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = f6691q
            r0.set(r8, r1)
        L_0x00af:
            return
        L_0x00b0:
            r1.run()     // Catch:{ all -> 0x00b4 }
            goto L_0x0081
        L_0x00b4:
            r1 = move-exception
            java.lang.Thread r3 = java.lang.Thread.currentThread()
            java.lang.Thread$UncaughtExceptionHandler r4 = r3.getUncaughtExceptionHandler()
            r4.uncaughtException(r3, r1)
            goto L_0x0081
        L_0x00c1:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: t1.C0568b.close():void");
    }

    public final void execute(Runnable runnable) {
        e(this, runnable, false, 6);
    }

    public final void f(C0567a aVar, int i2, int i3) {
        while (true) {
            long j2 = f6690p.get(this);
            int i4 = (int) (2097151 & j2);
            long j3 = (2097152 + j2) & -2097152;
            if (i4 == i2) {
                if (i3 == 0) {
                    Object c3 = aVar.c();
                    while (true) {
                        if (c3 == f6693s) {
                            i4 = -1;
                            break;
                        } else if (c3 == null) {
                            i4 = 0;
                            break;
                        } else {
                            C0567a aVar2 = (C0567a) c3;
                            int b3 = aVar2.b();
                            if (b3 != 0) {
                                i4 = b3;
                                break;
                            }
                            c3 = aVar2.c();
                        }
                    }
                } else {
                    i4 = i3;
                }
            }
            if (i4 >= 0) {
                if (f6690p.compareAndSet(this, j2, ((long) i4) | j3)) {
                    return;
                }
            }
        }
    }

    public final boolean j(long j2) {
        int i2 = ((int) (2097151 & j2)) - ((int) ((j2 & 4398044413952L) >> 21));
        if (i2 < 0) {
            i2 = 0;
        }
        int i3 = this.f6694c;
        if (i2 < i3) {
            int a3 = a();
            if (a3 == 1 && i3 > 1) {
                a();
            }
            if (a3 > 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean l() {
        a aVar;
        int i2;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f6690p;
            long j2 = atomicLongFieldUpdater.get(this);
            C0567a aVar2 = (C0567a) this.f6699o.b((int) (2097151 & j2));
            if (aVar2 == null) {
                aVar2 = null;
            } else {
                long j3 = (2097152 + j2) & -2097152;
                Object c3 = aVar2.c();
                while (true) {
                    aVar = f6693s;
                    if (c3 == aVar) {
                        i2 = -1;
                        break;
                    } else if (c3 == null) {
                        i2 = 0;
                        break;
                    } else {
                        C0567a aVar3 = (C0567a) c3;
                        i2 = aVar3.b();
                        if (i2 != 0) {
                            break;
                        }
                        c3 = aVar3.c();
                    }
                }
                if (i2 >= 0) {
                    if (atomicLongFieldUpdater.compareAndSet(this, j2, j3 | ((long) i2))) {
                        aVar2.g(aVar);
                    } else {
                        continue;
                    }
                } else {
                    continue;
                }
            }
            if (aVar2 == null) {
                return false;
            }
            if (C0567a.f6682q.compareAndSet(aVar2, -1, 0)) {
                LockSupport.unpark(aVar2);
                return true;
            }
        }
    }

    public final String toString() {
        int i2;
        StringBuilder sb;
        char c3;
        ArrayList arrayList = new ArrayList();
        s sVar = this.f6699o;
        int a3 = sVar.a();
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 1; i8 < a3; i8++) {
            C0567a aVar = (C0567a) sVar.b(i8);
            if (aVar != null) {
                l lVar = aVar.f6683c;
                lVar.getClass();
                if (l.f6714b.get(lVar) != null) {
                    i2 = (l.f6715c.get(lVar) - l.f6716d.get(lVar)) + 1;
                } else {
                    i2 = l.f6715c.get(lVar) - l.f6716d.get(lVar);
                }
                int d2 = f.d(aVar.f6685f);
                if (d2 == 0) {
                    i3++;
                    sb = new StringBuilder();
                    sb.append(i2);
                    c3 = 'c';
                } else if (d2 == 1) {
                    i4++;
                    sb = new StringBuilder();
                    sb.append(i2);
                    c3 = 'b';
                } else if (d2 == 2) {
                    i5++;
                } else if (d2 == 3) {
                    i6++;
                    if (i2 > 0) {
                        sb = new StringBuilder();
                        sb.append(i2);
                        c3 = 'd';
                    }
                } else if (d2 == 4) {
                    i7++;
                }
                sb.append(c3);
                arrayList.add(sb.toString());
            }
        }
        long j2 = f6691q.get(this);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.g);
        sb2.append('@');
        sb2.append(C0541v.h(this));
        sb2.append("[Pool Size {core = ");
        int i9 = this.f6694c;
        sb2.append(i9);
        sb2.append(", max = ");
        sb2.append(this.f6695d);
        sb2.append("}, Worker States {CPU = ");
        sb2.append(i3);
        sb2.append(", blocking = ");
        sb2.append(i4);
        sb2.append(", parked = ");
        sb2.append(i5);
        sb2.append(", dormant = ");
        sb2.append(i6);
        sb2.append(", terminated = ");
        sb2.append(i7);
        sb2.append("}, running workers queues = ");
        sb2.append(arrayList);
        sb2.append(", global CPU queue size = ");
        sb2.append(this.f6697i.c());
        sb2.append(", global blocking queue size = ");
        sb2.append(this.f6698j.c());
        sb2.append(", Control State {created workers= ");
        sb2.append((int) (2097151 & j2));
        sb2.append(", blocking tasks = ");
        sb2.append((int) ((4398044413952L & j2) >> 21));
        sb2.append(", CPUs acquired = ");
        sb2.append(i9 - ((int) ((j2 & 9223367638808264704L) >> 42)));
        sb2.append("}]");
        return sb2.toString();
    }
}
