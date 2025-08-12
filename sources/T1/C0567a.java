package t1;

import J0.a;
import com.google.android.gms.common.api.Api;
import f1.g;
import f1.k;
import g1.e;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* renamed from: t1.a  reason: case insensitive filesystem */
public final class C0567a extends Thread {

    /* renamed from: q  reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f6682q = AtomicIntegerFieldUpdater.newUpdater(C0567a.class, "workerCtl");

    /* renamed from: c  reason: collision with root package name */
    public final l f6683c = new l();

    /* renamed from: d  reason: collision with root package name */
    public final k f6684d = new Object();

    /* renamed from: f  reason: collision with root package name */
    public int f6685f = 4;
    public long g;

    /* renamed from: i  reason: collision with root package name */
    public long f6686i;
    private volatile int indexInArray;

    /* renamed from: j  reason: collision with root package name */
    public int f6687j;
    private volatile Object nextParkedWorker = C0568b.f6693s;

    /* renamed from: o  reason: collision with root package name */
    public boolean f6688o;

    /* renamed from: p  reason: collision with root package name */
    public final /* synthetic */ C0568b f6689p;
    private volatile int workerCtl;

    /* JADX WARNING: type inference failed for: r1v3, types: [f1.k, java.lang.Object] */
    public C0567a(C0568b bVar, int i2) {
        this.f6689p = bVar;
        setDaemon(true);
        e.f5002c.getClass();
        this.f6687j = e.f5003d.a();
        f(i2);
    }

    public final h a(boolean z2) {
        h e2;
        h e3;
        C0568b bVar;
        long j2;
        int i2 = this.f6685f;
        boolean z3 = true;
        h hVar = null;
        l lVar = this.f6683c;
        C0568b bVar2 = this.f6689p;
        if (i2 != 1) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = C0568b.f6691q;
            do {
                bVar = this.f6689p;
                j2 = atomicLongFieldUpdater.get(bVar);
                if (((int) ((9223367638808264704L & j2) >> 42)) == 0) {
                    lVar.getClass();
                    loop1:
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = l.f6714b;
                        h hVar2 = (h) atomicReferenceFieldUpdater.get(lVar);
                        if (hVar2 != null && hVar2.f6704d.f1284a == 1) {
                            while (true) {
                                if (atomicReferenceFieldUpdater.compareAndSet(lVar, hVar2, (Object) null)) {
                                    hVar = hVar2;
                                    break loop1;
                                } else if (atomicReferenceFieldUpdater.get(lVar) != hVar2) {
                                }
                            }
                        }
                    }
                    int i3 = l.f6716d.get(lVar);
                    int i4 = l.f6715c.get(lVar);
                    while (true) {
                        if (i3 != i4 && l.f6717e.get(lVar) != 0) {
                            i4--;
                            h c3 = lVar.c(i4, true);
                            if (c3 != null) {
                                hVar = c3;
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    if (hVar != null) {
                        return hVar;
                    }
                    h hVar3 = (h) bVar2.f6698j.d();
                    if (hVar3 == null) {
                        return i(1);
                    }
                    return hVar3;
                }
            } while (!C0568b.f6691q.compareAndSet(bVar, j2, j2 - 4398046511104L));
            this.f6685f = 1;
        }
        if (z2) {
            if (d(bVar2.f6694c * 2) != 0) {
                z3 = false;
            }
            if (z3 && (e3 = e()) != null) {
                return e3;
            }
            lVar.getClass();
            h hVar4 = (h) l.f6714b.getAndSet(lVar, (Object) null);
            if (hVar4 == null) {
                hVar4 = lVar.b();
            }
            if (hVar4 != null) {
                return hVar4;
            }
            if (!z3 && (e2 = e()) != null) {
                return e2;
            }
        } else {
            h e4 = e();
            if (e4 != null) {
                return e4;
            }
        }
        return i(3);
    }

    public final int b() {
        return this.indexInArray;
    }

    public final Object c() {
        return this.nextParkedWorker;
    }

    public final int d(int i2) {
        int i3 = this.f6687j;
        int i4 = i3 ^ (i3 << 13);
        int i5 = i4 ^ (i4 >> 17);
        int i6 = i5 ^ (i5 << 5);
        this.f6687j = i6;
        int i7 = i2 - 1;
        if ((i7 & i2) == 0) {
            return i6 & i7;
        }
        return (i6 & Api.BaseClientBuilder.API_PRIORITY_OTHER) % i2;
    }

    public final h e() {
        C0571e eVar;
        int d2 = d(2);
        C0568b bVar = this.f6689p;
        if (d2 == 0) {
            h hVar = (h) bVar.f6697i.d();
            if (hVar != null) {
                return hVar;
            }
            eVar = bVar.f6698j;
        } else {
            h hVar2 = (h) bVar.f6698j.d();
            if (hVar2 != null) {
                return hVar2;
            }
            eVar = bVar.f6697i;
        }
        return (h) eVar.d();
    }

    public final void f(int i2) {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f6689p.g);
        sb.append("-worker-");
        if (i2 == 0) {
            str = "TERMINATED";
        } else {
            str = String.valueOf(i2);
        }
        sb.append(str);
        setName(sb.toString());
        this.indexInArray = i2;
    }

    public final void g(Object obj) {
        this.nextParkedWorker = obj;
    }

    public final boolean h(int i2) {
        int i3 = this.f6685f;
        boolean z2 = true;
        if (i3 != 1) {
            z2 = false;
        }
        if (z2) {
            C0568b.f6691q.addAndGet(this.f6689p, 4398046511104L);
        }
        if (i3 != i2) {
            this.f6685f = i2;
        }
        return z2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0082, code lost:
        r19 = r6;
        r6 = -2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final t1.h i(int r24) {
        /*
            r23 = this;
            r0 = r23
            r1 = r24
            java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = t1.C0568b.f6691q
            t1.b r3 = r0.f6689p
            long r4 = r2.get(r3)
            r6 = 2097151(0x1fffff, double:1.0361303E-317)
            long r4 = r4 & r6
            int r2 = (int) r4
            r4 = 2
            r5 = 0
            if (r2 >= r4) goto L_0x0016
            return r5
        L_0x0016:
            int r6 = r0.d(r2)
            r10 = 0
            r11 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
        L_0x0020:
            if (r10 >= r2) goto L_0x00e7
            r15 = 1
            int r6 = r6 + r15
            if (r6 <= r2) goto L_0x0027
            r6 = r15
        L_0x0027:
            r1.s r4 = r3.f6699o
            java.lang.Object r4 = r4.b(r6)
            t1.a r4 = (t1.C0567a) r4
            if (r4 == 0) goto L_0x00dd
            if (r4 == r0) goto L_0x00dd
            r7 = 3
            t1.l r4 = r4.f6683c
            if (r1 != r7) goto L_0x003d
            t1.h r7 = r4.b()
            goto L_0x0069
        L_0x003d:
            r4.getClass()
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r7 = t1.l.f6716d
            int r7 = r7.get(r4)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r8 = t1.l.f6715c
            int r8 = r8.get(r4)
            if (r1 != r15) goto L_0x0050
            r9 = r15
            goto L_0x0051
        L_0x0050:
            r9 = 0
        L_0x0051:
            if (r7 == r8) goto L_0x005d
            if (r9 == 0) goto L_0x005f
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r13 = t1.l.f6717e
            int r13 = r13.get(r4)
            if (r13 != 0) goto L_0x005f
        L_0x005d:
            r7 = r5
            goto L_0x0069
        L_0x005f:
            int r13 = r7 + 1
            t1.h r7 = r4.c(r7, r9)
            if (r7 != 0) goto L_0x0069
            r7 = r13
            goto L_0x0051
        L_0x0069:
            f1.k r13 = r0.f6684d
            if (r7 == 0) goto L_0x0076
            r13.f4914c = r7
            r19 = r6
        L_0x0071:
            r6 = -1
        L_0x0073:
            r8 = -1
            goto L_0x00b9
        L_0x0076:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r7 = t1.l.f6714b
            java.lang.Object r14 = r7.get(r4)
            t1.h r14 = (t1.h) r14
            r18 = -2
            if (r14 != 0) goto L_0x0089
        L_0x0082:
            r21 = r18
            r19 = r6
            r6 = r21
            goto L_0x0073
        L_0x0089:
            I0.g r8 = r14.f6704d
            int r8 = r8.f1284a
            if (r8 != r15) goto L_0x0091
            r8 = r15
            goto L_0x0092
        L_0x0091:
            r8 = 2
        L_0x0092:
            r8 = r8 & r1
            if (r8 != 0) goto L_0x0096
            goto L_0x0082
        L_0x0096:
            t1.f r8 = t1.j.f6711f
            r8.getClass()
            long r8 = java.lang.System.nanoTime()
            r19 = r6
            long r5 = r14.f6703c
            long r8 = r8 - r5
            long r5 = t1.j.f6707b
            int r20 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r20 >= 0) goto L_0x00af
            long r4 = r5 - r8
            r6 = r4
            r5 = 0
            goto L_0x0073
        L_0x00af:
            r5 = 0
            boolean r6 = r7.compareAndSet(r4, r14, r5)
            if (r6 == 0) goto L_0x00cf
            r13.f4914c = r14
            goto L_0x0071
        L_0x00b9:
            int r4 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r4 != 0) goto L_0x00c4
            java.lang.Object r1 = r13.f4914c
            t1.h r1 = (t1.h) r1
            r13.f4914c = r5
            return r1
        L_0x00c4:
            r16 = 0
            int r4 = (r6 > r16 ? 1 : (r6 == r16 ? 0 : -1))
            if (r4 <= 0) goto L_0x00df
            long r11 = java.lang.Math.min(r11, r6)
            goto L_0x00df
        L_0x00cf:
            r8 = -1
            r16 = 0
            java.lang.Object r5 = r7.get(r4)
            if (r5 == r14) goto L_0x00af
            r6 = r19
            r5 = 0
            goto L_0x0076
        L_0x00dd:
            r19 = r6
        L_0x00df:
            int r10 = r10 + 1
            r6 = r19
            r4 = 2
            r5 = 0
            goto L_0x0020
        L_0x00e7:
            r4 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r16 = 0
            int r1 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r1 == 0) goto L_0x00f3
            goto L_0x00f5
        L_0x00f3:
            r11 = r16
        L_0x00f5:
            r0.f6686i = r11
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: t1.C0567a.i(int):t1.h");
    }

    public final void run() {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j2;
        int i2;
        loop0:
        while (true) {
            boolean z2 = false;
            while (true) {
                C0568b bVar = this.f6689p;
                bVar.getClass();
                int i3 = 5;
                if (C0568b.f6692r.get(bVar) == 0 && this.f6685f != 5) {
                    h a3 = a(this.f6688o);
                    int i4 = 3;
                    if (a3 == null) {
                        this.f6688o = false;
                        if (this.f6686i != 0) {
                            if (z2) {
                                h(3);
                                Thread.interrupted();
                                LockSupport.parkNanos(this.f6686i);
                                this.f6686i = 0;
                                break;
                            }
                            z2 = true;
                        } else {
                            Object obj = this.nextParkedWorker;
                            a aVar = C0568b.f6693s;
                            if (obj != aVar) {
                                f6682q.set(this, -1);
                                while (this.nextParkedWorker != C0568b.f6693s) {
                                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f6682q;
                                    if (atomicIntegerFieldUpdater.get(this) != -1) {
                                        break;
                                    }
                                    C0568b bVar2 = this.f6689p;
                                    bVar2.getClass();
                                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = C0568b.f6692r;
                                    if (atomicIntegerFieldUpdater2.get(bVar2) != 0 || this.f6685f == i3) {
                                        break;
                                    }
                                    h(i4);
                                    Thread.interrupted();
                                    if (this.g == 0) {
                                        this.g = System.nanoTime() + this.f6689p.f6696f;
                                    }
                                    LockSupport.parkNanos(this.f6689p.f6696f);
                                    if (System.nanoTime() - this.g >= 0) {
                                        this.g = 0;
                                        C0568b bVar3 = this.f6689p;
                                        synchronized (bVar3.f6699o) {
                                            try {
                                                if (!(atomicIntegerFieldUpdater2.get(bVar3) != 0)) {
                                                    AtomicLongFieldUpdater atomicLongFieldUpdater2 = C0568b.f6691q;
                                                    if (((int) (atomicLongFieldUpdater2.get(bVar3) & 2097151)) > bVar3.f6694c) {
                                                        if (atomicIntegerFieldUpdater.compareAndSet(this, -1, 1)) {
                                                            int i5 = this.indexInArray;
                                                            f(0);
                                                            bVar3.f(this, i5, 0);
                                                            int andDecrement = (int) (atomicLongFieldUpdater2.getAndDecrement(bVar3) & 2097151);
                                                            if (andDecrement != i5) {
                                                                Object b3 = bVar3.f6699o.b(andDecrement);
                                                                g.b(b3);
                                                                C0567a aVar2 = (C0567a) b3;
                                                                bVar3.f6699o.c(i5, aVar2);
                                                                aVar2.f(i5);
                                                                bVar3.f(aVar2, andDecrement, i5);
                                                            }
                                                            bVar3.f6699o.c(andDecrement, (C0567a) null);
                                                            this.f6685f = 5;
                                                        }
                                                    }
                                                }
                                            } catch (Throwable th) {
                                                throw th;
                                            }
                                        }
                                    }
                                    i3 = 5;
                                    i4 = 3;
                                }
                            } else {
                                C0568b bVar4 = this.f6689p;
                                bVar4.getClass();
                                if (this.nextParkedWorker == aVar) {
                                    do {
                                        atomicLongFieldUpdater = C0568b.f6690p;
                                        j2 = atomicLongFieldUpdater.get(bVar4);
                                        i2 = this.indexInArray;
                                        this.nextParkedWorker = bVar4.f6699o.b((int) (j2 & 2097151));
                                    } while (!atomicLongFieldUpdater.compareAndSet(bVar4, j2, ((j2 + 2097152) & -2097152) | ((long) i2)));
                                }
                            }
                        }
                    } else {
                        this.f6686i = 0;
                        int i6 = a3.f6704d.f1284a;
                        this.g = 0;
                        if (this.f6685f == 3) {
                            this.f6685f = 2;
                        }
                        C0568b bVar5 = this.f6689p;
                        if (i6 != 0 && h(2) && !bVar5.l() && !bVar5.j(C0568b.f6691q.get(bVar5))) {
                            bVar5.l();
                        }
                        bVar5.getClass();
                        try {
                            a3.run();
                        } catch (Throwable th2) {
                            Throwable th3 = th2;
                            Thread currentThread = Thread.currentThread();
                            currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th3);
                        }
                        if (i6 != 0) {
                            C0568b.f6691q.addAndGet(bVar5, -2097152);
                            if (this.f6685f != 5) {
                                this.f6685f = 4;
                            }
                        }
                    }
                }
            }
        }
        h(5);
    }
}
