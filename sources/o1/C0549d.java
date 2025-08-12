package o1;

import A.a;
import C0.f;
import K1.C0512d;
import T0.c;
import T0.i;
import W0.d;
import com.google.common.primitives.Longs;
import e1.l;
import f1.g;
import f1.n;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import l1.j;
import m1.C0525e;
import m1.C0526f;
import m1.m0;
import r1.C0560a;
import r1.p;
import r1.u;

/* renamed from: o1.d  reason: case insensitive filesystem */
public class C0549d implements C0553h {

    /* renamed from: f  reason: collision with root package name */
    public static final AtomicLongFieldUpdater f6468f;
    public static final AtomicLongFieldUpdater g;

    /* renamed from: i  reason: collision with root package name */
    public static final AtomicLongFieldUpdater f6469i;

    /* renamed from: j  reason: collision with root package name */
    public static final AtomicLongFieldUpdater f6470j;

    /* renamed from: o  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f6471o;

    /* renamed from: p  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f6472p;

    /* renamed from: q  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f6473q;

    /* renamed from: r  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f6474r;

    /* renamed from: s  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f6475s;
    private volatile Object _closeCause;
    private volatile long bufferEnd;
    private volatile Object bufferEndSegment;

    /* renamed from: c  reason: collision with root package name */
    public final int f6476c;
    private volatile Object closeHandler;
    private volatile long completedExpandBuffersAndPauseFlag;

    /* renamed from: d  reason: collision with root package name */
    public final l f6477d;
    private volatile Object receiveSegment;
    private volatile long receivers;
    private volatile Object sendSegment;
    private volatile long sendersAndCloseStatus;

    static {
        Class<C0549d> cls = C0549d.class;
        f6468f = AtomicLongFieldUpdater.newUpdater(cls, "sendersAndCloseStatus");
        g = AtomicLongFieldUpdater.newUpdater(cls, "receivers");
        f6469i = AtomicLongFieldUpdater.newUpdater(cls, "bufferEnd");
        f6470j = AtomicLongFieldUpdater.newUpdater(cls, "completedExpandBuffersAndPauseFlag");
        Class<Object> cls2 = Object.class;
        f6471o = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "sendSegment");
        f6472p = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "receiveSegment");
        f6473q = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "bufferEndSegment");
        f6474r = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "_closeCause");
        f6475s = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "closeHandler");
    }

    public C0549d(int i2, l lVar) {
        long j2;
        this.f6476c = i2;
        this.f6477d = lVar;
        if (i2 >= 0) {
            C0557l lVar2 = C0551f.f6479a;
            if (i2 == 0) {
                j2 = 0;
            } else if (i2 != Integer.MAX_VALUE) {
                j2 = (long) i2;
            } else {
                j2 = Long.MAX_VALUE;
            }
            this.bufferEnd = j2;
            this.completedExpandBuffersAndPauseFlag = f6469i.get(this);
            C0557l lVar3 = new C0557l(0, (C0557l) null, this, 3);
            this.sendSegment = lVar3;
            this.receiveSegment = lVar3;
            if (x()) {
                lVar3 = C0551f.f6479a;
                g.c(lVar3, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
            }
            this.bufferEndSegment = lVar3;
            this._closeCause = C0551f.f6495s;
            return;
        }
        throw new IllegalArgumentException(a.p("Invalid channel capacity: ", i2, ", should be >=0").toString());
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0036  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.Object A(o1.C0549d r13, W0.d r14) {
        /*
            boolean r0 = r14 instanceof o1.C0547b
            if (r0 == 0) goto L_0x0014
            r0 = r14
            o1.b r0 = (o1.C0547b) r0
            int r1 = r0.f6465j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0014
            int r1 = r1 - r2
            r0.f6465j = r1
        L_0x0012:
            r6 = r0
            goto L_0x001a
        L_0x0014:
            o1.b r0 = new o1.b
            r0.<init>(r13, r14)
            goto L_0x0012
        L_0x001a:
            java.lang.Object r14 = r6.g
            X0.a r0 = X0.a.f1858c
            int r1 = r6.f6465j
            r2 = 1
            if (r1 == 0) goto L_0x0036
            if (r1 != r2) goto L_0x002e
            K1.C0512d.G(r14)
            o1.k r14 = (o1.C0556k) r14
            java.lang.Object r13 = r14.f6501a
            goto L_0x00a2
        L_0x002e:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L_0x0036:
            K1.C0512d.G(r14)
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r14 = f6472p
            java.lang.Object r14 = r14.get(r13)
            o1.l r14 = (o1.C0557l) r14
        L_0x0041:
            r13.getClass()
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = f6468f
            long r3 = r1.get(r13)
            boolean r1 = r13.v(r3, r2)
            if (r1 == 0) goto L_0x005a
            java.lang.Throwable r13 = r13.r()
            o1.i r14 = new o1.i
            r14.<init>(r13)
            goto L_0x00a8
        L_0x005a:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = g
            long r4 = r1.getAndIncrement(r13)
            int r1 = o1.C0551f.f6480b
            long r7 = (long) r1
            long r9 = r4 / r7
            long r7 = r4 % r7
            int r3 = (int) r7
            long r7 = r14.f6672f
            int r1 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r1 == 0) goto L_0x0076
            o1.l r1 = r13.q(r9, r14)
            if (r1 != 0) goto L_0x0075
            goto L_0x0041
        L_0x0075:
            r14 = r1
        L_0x0076:
            r12 = 0
            r7 = r13
            r8 = r14
            r9 = r3
            r10 = r4
            java.lang.Object r1 = r7.F(r8, r9, r10, r12)
            J0.a r7 = o1.C0551f.f6490m
            if (r1 == r7) goto L_0x00a9
            J0.a r7 = o1.C0551f.f6491o
            if (r1 != r7) goto L_0x0093
            long r7 = r13.t()
            int r1 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r1 >= 0) goto L_0x0041
            r14.a()
            goto L_0x0041
        L_0x0093:
            J0.a r7 = o1.C0551f.n
            if (r1 != r7) goto L_0x00a4
            r6.f6465j = r2
            r1 = r13
            r2 = r14
            java.lang.Object r13 = r1.B(r2, r3, r4, r6)
            if (r13 != r0) goto L_0x00a2
            return r0
        L_0x00a2:
            r14 = r13
            goto L_0x00a8
        L_0x00a4:
            r14.a()
            r14 = r1
        L_0x00a8:
            return r14
        L_0x00a9:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "unexpected"
            java.lang.String r14 = r14.toString()
            r13.<init>(r14)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: o1.C0549d.A(o1.d, W0.d):java.lang.Object");
    }

    public static boolean E(Object obj) {
        if (obj instanceof C0525e) {
            g.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            return C0551f.a((C0525e) obj, i.f1776a, (l) null);
        }
        throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
    }

    public static final C0557l d(C0549d dVar, long j2, C0557l lVar) {
        Object c3;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j3;
        long j4;
        dVar.getClass();
        C0557l lVar2 = C0551f.f6479a;
        C0550e eVar = C0550e.f6478q;
        loop0:
        while (true) {
            c3 = C0560a.c(lVar, j2);
            if (C0560a.f(c3)) {
                break;
            }
            u d2 = C0560a.d(c3);
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6471o;
                u uVar = (u) atomicReferenceFieldUpdater.get(dVar);
                if (uVar.f6672f >= d2.f6672f) {
                    break loop0;
                } else if (d2.i()) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(dVar, uVar, d2)) {
                        if (atomicReferenceFieldUpdater.get(dVar) != uVar) {
                            if (d2.e()) {
                                d2.d();
                            }
                        }
                    }
                    if (uVar.e()) {
                        uVar.d();
                    }
                }
            }
        }
        boolean f2 = C0560a.f(c3);
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = g;
        if (f2) {
            dVar.o();
            if (lVar.f6672f * ((long) C0551f.f6480b) >= atomicLongFieldUpdater2.get(dVar)) {
                return null;
            }
        } else {
            lVar = (C0557l) C0560a.d(c3);
            long j5 = lVar.f6672f;
            if (j5 <= j2) {
                return lVar;
            }
            long j6 = ((long) C0551f.f6480b) * j5;
            do {
                atomicLongFieldUpdater = f6468f;
                j3 = atomicLongFieldUpdater.get(dVar);
                j4 = 1152921504606846975L & j3;
                if (j4 >= j6) {
                    break;
                }
            } while (!atomicLongFieldUpdater.compareAndSet(dVar, j3, j4 + (((long) ((int) (j3 >> 60))) << 60)));
            if (j5 * ((long) C0551f.f6480b) >= atomicLongFieldUpdater2.get(dVar)) {
                return null;
            }
        }
        lVar.a();
        return null;
    }

    public static final void e(C0549d dVar, Object obj, C0526f fVar) {
        l lVar = dVar.f6477d;
        if (lVar != null) {
            C0560a.a(lVar, obj, fVar.f6416i);
        }
        fVar.i(C0512d.h(dVar.s()));
    }

    public static final int f(C0549d dVar, C0557l lVar, int i2, Object obj, long j2, Object obj2, boolean z2) {
        dVar.getClass();
        lVar.m(i2, obj);
        if (!z2) {
            Object k2 = lVar.k(i2);
            if (k2 == null) {
                if (dVar.g(j2)) {
                    if (lVar.j(i2, (Object) null, C0551f.f6482d)) {
                        return 1;
                    }
                } else if (obj2 == null) {
                    return 3;
                } else {
                    if (lVar.j(i2, (Object) null, obj2)) {
                        return 2;
                    }
                }
            } else if (k2 instanceof m0) {
                lVar.m(i2, (Object) null);
                if (dVar.D(k2, obj)) {
                    lVar.n(i2, C0551f.f6486i);
                    return 0;
                }
                J0.a aVar = C0551f.f6488k;
                if (lVar.f6503j.getAndSet((i2 * 2) + 1, aVar) != aVar) {
                    lVar.l(i2, true);
                }
                return 5;
            }
        }
        return dVar.G(lVar, i2, obj, j2, obj2, z2);
    }

    public static void u(C0549d dVar) {
        dVar.getClass();
        AtomicLongFieldUpdater atomicLongFieldUpdater = f6470j;
        if ((atomicLongFieldUpdater.addAndGet(dVar, 1) & Longs.MAX_POWER_OF_TWO) != 0) {
            do {
            } while ((atomicLongFieldUpdater.get(dVar) & Longs.MAX_POWER_OF_TWO) != 0);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0034  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0025  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object B(o1.C0557l r17, int r18, long r19, W0.d r21) {
        /*
            r16 = this;
            r7 = r16
            r0 = r21
            boolean r1 = r0 instanceof o1.C0548c
            if (r1 == 0) goto L_0x0017
            r1 = r0
            o1.c r1 = (o1.C0548c) r1
            int r2 = r1.f6467j
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L_0x0017
            int r2 = r2 - r3
            r1.f6467j = r2
            goto L_0x001c
        L_0x0017:
            o1.c r1 = new o1.c
            r1.<init>(r7, r0)
        L_0x001c:
            java.lang.Object r0 = r1.g
            X0.a r8 = X0.a.f1858c
            int r2 = r1.f6467j
            r9 = 1
            if (r2 == 0) goto L_0x0034
            if (r2 != r9) goto L_0x002c
            K1.C0512d.G(r0)
            goto L_0x012c
        L_0x002c:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0034:
            K1.C0512d.G(r0)
            r1.getClass()
            r1.getClass()
            r1.f6467j = r9
            W0.d r0 = C0.f.r(r1)
            m1.f r10 = m1.C0541v.i(r0)
            o1.r r0 = new o1.r     // Catch:{ all -> 0x007c }
            r0.<init>(r10)     // Catch:{ all -> 0x007c }
            r1 = r16
            r2 = r17
            r3 = r18
            r4 = r19
            r6 = r0
            java.lang.Object r1 = r1.F(r2, r3, r4, r6)     // Catch:{ all -> 0x007c }
            J0.a r2 = o1.C0551f.f6490m     // Catch:{ all -> 0x007c }
            if (r1 != r2) goto L_0x0066
            r2 = r17
            r3 = r18
            r0.a(r2, r3)     // Catch:{ all -> 0x007c }
            goto L_0x0125
        L_0x0066:
            r2 = r17
            J0.a r3 = o1.C0551f.f6491o     // Catch:{ all -> 0x007c }
            e1.l r12 = r7.f6477d
            W0.i r13 = r10.f6416i
            if (r1 != r3) goto L_0x0111
            long r3 = r16.t()     // Catch:{ all -> 0x007c }
            int r1 = (r19 > r3 ? 1 : (r19 == r3 ? 0 : -1))
            if (r1 >= 0) goto L_0x007f
            r17.a()     // Catch:{ all -> 0x007c }
            goto L_0x007f
        L_0x007c:
            r0 = move-exception
            goto L_0x0131
        L_0x007f:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = f6472p     // Catch:{ all -> 0x007c }
            java.lang.Object r1 = r1.get(r7)     // Catch:{ all -> 0x007c }
            o1.l r1 = (o1.C0557l) r1     // Catch:{ all -> 0x007c }
        L_0x0087:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = f6468f     // Catch:{ all -> 0x007c }
            long r2 = r2.get(r7)     // Catch:{ all -> 0x007c }
            boolean r2 = r7.v(r2, r9)     // Catch:{ all -> 0x007c }
            if (r2 == 0) goto L_0x00a6
            java.lang.Throwable r0 = r16.r()     // Catch:{ all -> 0x007c }
            o1.i r1 = new o1.i     // Catch:{ all -> 0x007c }
            r1.<init>(r0)     // Catch:{ all -> 0x007c }
            o1.k r0 = new o1.k     // Catch:{ all -> 0x007c }
            r0.<init>(r1)     // Catch:{ all -> 0x007c }
            r10.i(r0)     // Catch:{ all -> 0x007c }
            goto L_0x0125
        L_0x00a6:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = g     // Catch:{ all -> 0x007c }
            long r14 = r2.getAndIncrement(r7)     // Catch:{ all -> 0x007c }
            int r2 = o1.C0551f.f6480b     // Catch:{ all -> 0x007c }
            long r2 = (long) r2     // Catch:{ all -> 0x007c }
            long r4 = r14 / r2
            long r2 = r14 % r2
            int r6 = (int) r2     // Catch:{ all -> 0x007c }
            long r2 = r1.f6672f     // Catch:{ all -> 0x007c }
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L_0x00c3
            o1.l r2 = r7.q(r4, r1)     // Catch:{ all -> 0x007c }
            if (r2 != 0) goto L_0x00c1
            goto L_0x0087
        L_0x00c1:
            r4 = r2
            goto L_0x00c4
        L_0x00c3:
            r4 = r1
        L_0x00c4:
            r1 = r16
            r2 = r4
            r3 = r6
            r9 = r4
            r4 = r14
            r11 = r6
            r6 = r0
            java.lang.Object r1 = r1.F(r2, r3, r4, r6)     // Catch:{ all -> 0x007c }
            J0.a r2 = o1.C0551f.f6490m     // Catch:{ all -> 0x007c }
            if (r1 != r2) goto L_0x00d8
            r0.a(r9, r11)     // Catch:{ all -> 0x007c }
            goto L_0x0125
        L_0x00d8:
            J0.a r2 = o1.C0551f.f6491o     // Catch:{ all -> 0x007c }
            if (r1 != r2) goto L_0x00ea
            long r1 = r16.t()     // Catch:{ all -> 0x007c }
            int r1 = (r14 > r1 ? 1 : (r14 == r1 ? 0 : -1))
            if (r1 >= 0) goto L_0x00e7
            r9.a()     // Catch:{ all -> 0x007c }
        L_0x00e7:
            r1 = r9
            r9 = 1
            goto L_0x0087
        L_0x00ea:
            J0.a r0 = o1.C0551f.n     // Catch:{ all -> 0x007c }
            if (r1 == r0) goto L_0x0105
            r9.a()     // Catch:{ all -> 0x007c }
            o1.k r0 = new o1.k     // Catch:{ all -> 0x007c }
            r0.<init>(r1)     // Catch:{ all -> 0x007c }
            if (r12 == 0) goto L_0x00fe
            r1.p r11 = new r1.p     // Catch:{ all -> 0x007c }
            r11.<init>(r12, r1, r13)     // Catch:{ all -> 0x007c }
            goto L_0x00ff
        L_0x00fe:
            r11 = 0
        L_0x00ff:
            int r1 = r10.f6372f     // Catch:{ all -> 0x007c }
        L_0x0101:
            r10.y(r0, r1, r11)     // Catch:{ all -> 0x007c }
            goto L_0x0125
        L_0x0105:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ all -> 0x007c }
            java.lang.String r1 = "unexpected"
            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x007c }
            r0.<init>(r1)     // Catch:{ all -> 0x007c }
            throw r0     // Catch:{ all -> 0x007c }
        L_0x0111:
            r17.a()     // Catch:{ all -> 0x007c }
            o1.k r0 = new o1.k     // Catch:{ all -> 0x007c }
            r0.<init>(r1)     // Catch:{ all -> 0x007c }
            if (r12 == 0) goto L_0x0121
            r1.p r11 = new r1.p     // Catch:{ all -> 0x007c }
            r11.<init>(r12, r1, r13)     // Catch:{ all -> 0x007c }
            goto L_0x0122
        L_0x0121:
            r11 = 0
        L_0x0122:
            int r1 = r10.f6372f     // Catch:{ all -> 0x007c }
            goto L_0x0101
        L_0x0125:
            java.lang.Object r0 = r10.q()
            if (r0 != r8) goto L_0x012c
            return r8
        L_0x012c:
            o1.k r0 = (o1.C0556k) r0
            java.lang.Object r0 = r0.f6501a
            return r0
        L_0x0131:
            r10.x()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: o1.C0549d.B(o1.l, int, long, W0.d):java.lang.Object");
    }

    public final void C(m0 m0Var, boolean z2) {
        Object h2;
        Throwable th;
        if (m0Var instanceof C0525e) {
            d dVar = (d) m0Var;
            if (z2) {
                th = r();
                if (th == null) {
                    th = new NoSuchElementException("Channel was closed");
                }
            } else {
                th = s();
            }
            dVar.i(C0512d.h(th));
        } else if (m0Var instanceof r) {
            ((r) m0Var).f6507c.i(new C0556k(new C0554i(r())));
        } else if (m0Var instanceof C0546a) {
            C0546a aVar = (C0546a) m0Var;
            C0526f fVar = aVar.f6462d;
            g.b(fVar);
            aVar.f6462d = null;
            aVar.f6461c = C0551f.f6489l;
            Throwable r2 = aVar.f6463f.r();
            if (r2 == null) {
                h2 = Boolean.FALSE;
            } else {
                h2 = C0512d.h(r2);
            }
            fVar.i(h2);
        } else {
            throw new IllegalStateException(("Unexpected waiter: " + m0Var).toString());
        }
    }

    public final boolean D(Object obj, Object obj2) {
        boolean z2 = obj instanceof r;
        l lVar = this.f6477d;
        p pVar = null;
        if (z2) {
            g.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.ReceiveCatching<E of kotlinx.coroutines.channels.BufferedChannel>");
            C0526f fVar = ((r) obj).f6507c;
            C0556k kVar = new C0556k(obj2);
            if (lVar != null) {
                pVar = new p(lVar, obj2, fVar.f6416i);
            }
            return C0551f.a(fVar, kVar, pVar);
        } else if (obj instanceof C0546a) {
            g.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
            C0546a aVar = (C0546a) obj;
            C0526f fVar2 = aVar.f6462d;
            g.b(fVar2);
            aVar.f6462d = null;
            aVar.f6461c = obj2;
            Boolean bool = Boolean.TRUE;
            l lVar2 = aVar.f6463f.f6477d;
            if (lVar2 != null) {
                pVar = new p(lVar2, obj2, fVar2.f6416i);
            }
            return C0551f.a(fVar2, bool, pVar);
        } else if (obj instanceof C0525e) {
            g.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
            C0525e eVar = (C0525e) obj;
            if (lVar != null) {
                pVar = new p(lVar, obj2, ((C0526f) eVar).f6416i);
            }
            return C0551f.a(eVar, obj2, pVar);
        } else {
            throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:26:0x005d, code lost:
        r11 = r2.get(r10 * 2);
        r9.m(r10, (java.lang.Object) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:?, code lost:
        return r11;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object F(o1.C0557l r9, int r10, long r11, java.lang.Object r13) {
        /*
            r8 = this;
            java.lang.Object r0 = r9.k(r10)
            r1 = 0
            java.util.concurrent.atomic.AtomicReferenceArray r2 = r9.f6503j
            r3 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r5 = f6468f
            if (r0 != 0) goto L_0x002a
            long r6 = r5.get(r8)
            long r6 = r6 & r3
            int r6 = (r11 > r6 ? 1 : (r11 == r6 ? 0 : -1))
            if (r6 < 0) goto L_0x0043
            if (r13 != 0) goto L_0x001e
            J0.a r9 = o1.C0551f.n
            return r9
        L_0x001e:
            boolean r0 = r9.j(r10, r0, r13)
            if (r0 == 0) goto L_0x0043
            r8.l()
            J0.a r9 = o1.C0551f.f6490m
            return r9
        L_0x002a:
            J0.a r6 = o1.C0551f.f6482d
            if (r0 != r6) goto L_0x0043
            J0.a r6 = o1.C0551f.f6486i
            boolean r0 = r9.j(r10, r0, r6)
            if (r0 == 0) goto L_0x0043
            r8.l()
            int r11 = r10 * 2
            java.lang.Object r11 = r2.get(r11)
            r9.m(r10, r1)
            return r11
        L_0x0043:
            java.lang.Object r0 = r9.k(r10)
            if (r0 == 0) goto L_0x00af
            J0.a r6 = o1.C0551f.f6483e
            if (r0 != r6) goto L_0x004e
            goto L_0x00af
        L_0x004e:
            J0.a r6 = o1.C0551f.f6482d
            if (r0 != r6) goto L_0x0068
            J0.a r6 = o1.C0551f.f6486i
            boolean r0 = r9.j(r10, r0, r6)
            if (r0 == 0) goto L_0x0043
            r8.l()
        L_0x005d:
            int r11 = r10 * 2
            java.lang.Object r11 = r2.get(r11)
            r9.m(r10, r1)
            goto L_0x00d1
        L_0x0068:
            J0.a r6 = o1.C0551f.f6487j
            if (r0 != r6) goto L_0x006f
        L_0x006c:
            J0.a r11 = o1.C0551f.f6491o
            goto L_0x00d1
        L_0x006f:
            J0.a r7 = o1.C0551f.f6485h
            if (r0 != r7) goto L_0x0074
            goto L_0x006c
        L_0x0074:
            J0.a r7 = o1.C0551f.f6489l
            if (r0 != r7) goto L_0x007c
        L_0x0078:
            r8.l()
            goto L_0x006c
        L_0x007c:
            J0.a r7 = o1.C0551f.g
            if (r0 == r7) goto L_0x0043
            J0.a r7 = o1.C0551f.f6484f
            boolean r7 = r9.j(r10, r0, r7)
            if (r7 == 0) goto L_0x0043
            boolean r11 = r0 instanceof o1.u
            if (r11 == 0) goto L_0x0090
            o1.u r0 = (o1.u) r0
            m1.m0 r0 = r0.f6508a
        L_0x0090:
            boolean r12 = E(r0)
            if (r12 == 0) goto L_0x009f
            J0.a r11 = o1.C0551f.f6486i
            r9.n(r10, r11)
            r8.l()
            goto L_0x005d
        L_0x009f:
            r9.n(r10, r6)
            r12 = 0
            r9.l(r10, r12)
            if (r11 == 0) goto L_0x00ab
            r8.l()
        L_0x00ab:
            J0.a r9 = o1.C0551f.f6491o
            r11 = r9
            goto L_0x00d1
        L_0x00af:
            long r6 = r5.get(r8)
            long r6 = r6 & r3
            int r6 = (r11 > r6 ? 1 : (r11 == r6 ? 0 : -1))
            if (r6 >= 0) goto L_0x00c1
            J0.a r6 = o1.C0551f.f6485h
            boolean r0 = r9.j(r10, r0, r6)
            if (r0 == 0) goto L_0x0043
            goto L_0x0078
        L_0x00c1:
            if (r13 != 0) goto L_0x00c6
            J0.a r11 = o1.C0551f.n
            goto L_0x00d1
        L_0x00c6:
            boolean r0 = r9.j(r10, r0, r13)
            if (r0 == 0) goto L_0x0043
            r8.l()
            J0.a r11 = o1.C0551f.f6490m
        L_0x00d1:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: o1.C0549d.F(o1.l, int, long, java.lang.Object):java.lang.Object");
    }

    public final int G(C0557l lVar, int i2, Object obj, long j2, Object obj2, boolean z2) {
        while (true) {
            Object k2 = lVar.k(i2);
            if (k2 == null) {
                if (!g(j2) || z2) {
                    if (z2) {
                        if (lVar.j(i2, (Object) null, C0551f.f6487j)) {
                            lVar.l(i2, false);
                            return 4;
                        }
                    } else if (obj2 == null) {
                        return 3;
                    } else {
                        if (lVar.j(i2, (Object) null, obj2)) {
                            return 2;
                        }
                    }
                } else if (lVar.j(i2, (Object) null, C0551f.f6482d)) {
                    return 1;
                }
            } else if (k2 != C0551f.f6483e) {
                J0.a aVar = C0551f.f6488k;
                if (k2 == aVar) {
                    lVar.m(i2, (Object) null);
                    return 5;
                } else if (k2 == C0551f.f6485h) {
                    lVar.m(i2, (Object) null);
                    return 5;
                } else if (k2 == C0551f.f6489l) {
                    lVar.m(i2, (Object) null);
                    o();
                    return 4;
                } else {
                    lVar.m(i2, (Object) null);
                    if (k2 instanceof u) {
                        k2 = ((u) k2).f6508a;
                    }
                    if (D(k2, obj)) {
                        lVar.n(i2, C0551f.f6486i);
                        return 0;
                    }
                    if (lVar.f6503j.getAndSet((i2 * 2) + 1, aVar) != aVar) {
                        lVar.l(i2, true);
                    }
                    return 5;
                }
            } else if (lVar.j(i2, k2, C0551f.f6482d)) {
                return 1;
            }
        }
    }

    public final void H(long j2) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j3;
        boolean z2;
        long j4;
        if (!x()) {
            do {
                atomicLongFieldUpdater = f6469i;
            } while (atomicLongFieldUpdater.get(this) <= j2);
            int i2 = C0551f.f6481c;
            int i3 = 0;
            while (true) {
                AtomicLongFieldUpdater atomicLongFieldUpdater2 = f6470j;
                if (i3 < i2) {
                    long j5 = atomicLongFieldUpdater.get(this);
                    if (j5 != (atomicLongFieldUpdater2.get(this) & 4611686018427387903L) || j5 != atomicLongFieldUpdater.get(this)) {
                        i3++;
                    } else {
                        return;
                    }
                } else {
                    do {
                        j3 = atomicLongFieldUpdater2.get(this);
                    } while (!atomicLongFieldUpdater2.compareAndSet(this, j3, Longs.MAX_POWER_OF_TWO + (j3 & 4611686018427387903L)));
                    while (true) {
                        long j6 = atomicLongFieldUpdater.get(this);
                        long j7 = atomicLongFieldUpdater2.get(this);
                        long j8 = j7 & 4611686018427387903L;
                        if ((j7 & Longs.MAX_POWER_OF_TWO) != 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (j6 == j8 && j6 == atomicLongFieldUpdater.get(this)) {
                            break;
                        } else if (!z2) {
                            atomicLongFieldUpdater2.compareAndSet(this, j7, j8 + Longs.MAX_POWER_OF_TWO);
                        }
                    }
                    do {
                        j4 = atomicLongFieldUpdater2.get(this);
                    } while (!atomicLongFieldUpdater2.compareAndSet(this, j4, j4 & 4611686018427387903L));
                    return;
                }
            }
        }
    }

    public final void a(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        h(cancellationException, true);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:135:?, code lost:
        return r21;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00ee, code lost:
        r5 = r27;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:?, code lost:
        e(r9, r28, r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x00f5, code lost:
        r2 = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x00fa, code lost:
        r0 = th;
     */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x01cc  */
    /* JADX WARNING: Removed duplicated region for block: B:120:0x01e6 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:124:0x0183 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:136:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x005f  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x012b A[Catch:{ all -> 0x013f }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.Object b(W0.d r27, java.lang.Object r28) {
        /*
            r26 = this;
            r9 = r26
            r0 = r28
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r10 = f6471o
            java.lang.Object r1 = r10.get(r9)
            o1.l r1 = (o1.C0557l) r1
        L_0x000c:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r11 = f6468f
            long r2 = r11.getAndIncrement(r9)
            r12 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            long r14 = r2 & r12
            r8 = 0
            boolean r16 = r9.v(r2, r8)
            int r7 = o1.C0551f.f6480b
            long r2 = (long) r7
            long r4 = r14 / r2
            long r2 = r14 % r2
            int r6 = (int) r2
            long r2 = r1.f6672f
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            T0.i r3 = T0.i.f1776a
            X0.a r12 = X0.a.f1858c
            if (r2 == 0) goto L_0x0043
            o1.l r2 = d(r9, r4, r1)
            if (r2 != 0) goto L_0x0041
            if (r16 == 0) goto L_0x000c
            java.lang.Object r0 = r26.z(r27, r28)
            if (r0 != r12) goto L_0x01eb
        L_0x003e:
            r3 = r0
            goto L_0x01eb
        L_0x0041:
            r13 = r2
            goto L_0x0044
        L_0x0043:
            r13 = r1
        L_0x0044:
            r19 = 0
            r1 = r26
            r2 = r13
            r5 = r3
            r3 = r6
            r4 = r28
            r21 = r5
            r20 = r6
            r5 = r14
            r22 = r7
            r7 = r19
            r0 = r8
            r8 = r16
            int r1 = f(r1, r2, r3, r4, r5, r7, r8)
            if (r1 == 0) goto L_0x01e6
            r8 = 1
            if (r1 == r8) goto L_0x008b
            r7 = 2
            if (r1 == r7) goto L_0x01d5
            java.util.concurrent.atomic.AtomicLongFieldUpdater r5 = g
            r6 = 5
            r4 = 4
            r3 = 3
            if (r1 == r3) goto L_0x008f
            if (r1 == r4) goto L_0x0078
            if (r1 == r6) goto L_0x0071
            goto L_0x0074
        L_0x0071:
            r13.a()
        L_0x0074:
            r0 = r28
            r1 = r13
            goto L_0x000c
        L_0x0078:
            long r0 = r5.get(r9)
            int r0 = (r14 > r0 ? 1 : (r14 == r0 ? 0 : -1))
            if (r0 >= 0) goto L_0x0083
            r13.a()
        L_0x0083:
            java.lang.Object r3 = r26.z(r27, r28)
            if (r3 != r12) goto L_0x008b
            goto L_0x01eb
        L_0x008b:
            r3 = r21
            goto L_0x01eb
        L_0x008f:
            W0.d r1 = C0.f.r(r27)
            m1.f r2 = m1.C0541v.i(r1)
            r16 = 0
            r1 = r26
            r27 = r2
            r2 = r13
            r3 = r20
            r0 = r4
            r4 = r28
            r23 = r5
            r5 = r14
            r0 = r7
            r7 = r27
            r0 = r8
            r8 = r16
            int r1 = f(r1, r2, r3, r4, r5, r7, r8)     // Catch:{ all -> 0x013f }
            if (r1 == 0) goto L_0x01bd
            if (r1 == r0) goto L_0x017b
            r2 = 2
            if (r1 == r2) goto L_0x01b3
            r2 = 4
            if (r1 == r2) goto L_0x019c
            java.lang.String r14 = "unexpected"
            r15 = 5
            if (r1 != r15) goto L_0x0190
            r13.a()     // Catch:{ all -> 0x013f }
            java.lang.Object r1 = r10.get(r9)     // Catch:{ all -> 0x013f }
            o1.l r1 = (o1.C0557l) r1     // Catch:{ all -> 0x013f }
        L_0x00c8:
            long r2 = r11.getAndIncrement(r9)     // Catch:{ all -> 0x013f }
            r16 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            long r24 = r2 & r16
            r4 = 0
            boolean r10 = r9.v(r2, r4)     // Catch:{ all -> 0x013f }
            int r13 = o1.C0551f.f6480b     // Catch:{ all -> 0x013f }
            long r2 = (long) r13     // Catch:{ all -> 0x013f }
            long r5 = r24 / r2
            long r2 = r24 % r2
            int r8 = (int) r2     // Catch:{ all -> 0x013f }
            long r2 = r1.f6672f     // Catch:{ all -> 0x013f }
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 == 0) goto L_0x010d
            o1.l r2 = d(r9, r5, r1)     // Catch:{ all -> 0x0109 }
            if (r2 != 0) goto L_0x0101
            if (r10 == 0) goto L_0x00fe
            r5 = r27
            r7 = r28
            e(r9, r7, r5)     // Catch:{ all -> 0x00fa }
            r2 = r5
        L_0x00f6:
            r3 = r21
            goto L_0x01c5
        L_0x00fa:
            r0 = move-exception
        L_0x00fb:
            r2 = r5
            goto L_0x01d1
        L_0x00fe:
            r7 = r28
            goto L_0x00c8
        L_0x0101:
            r5 = r27
            r7 = r28
            r18 = r4
            r6 = r2
            goto L_0x0114
        L_0x0109:
            r0 = move-exception
            r5 = r27
            goto L_0x00fb
        L_0x010d:
            r5 = r27
            r7 = r28
            r18 = r4
            r6 = r1
        L_0x0114:
            r1 = r26
            r2 = r6
            r3 = r8
            r4 = r28
            r27 = r5
            r19 = r6
            r5 = r24
            r7 = r27
            r20 = r8
            r8 = r10
            int r1 = f(r1, r2, r3, r4, r5, r7, r8)     // Catch:{ all -> 0x013f }
            if (r1 == 0) goto L_0x0183
            if (r1 == r0) goto L_0x017b
            r2 = 2
            if (r1 == r2) goto L_0x0168
            r3 = 3
            if (r1 == r3) goto L_0x0159
            r4 = 4
            if (r1 == r4) goto L_0x0144
            if (r1 == r15) goto L_0x0139
            goto L_0x013c
        L_0x0139:
            r19.a()     // Catch:{ all -> 0x013f }
        L_0x013c:
            r1 = r19
            goto L_0x00c8
        L_0x013f:
            r0 = move-exception
            r2 = r27
            goto L_0x01d1
        L_0x0144:
            r0 = r23
            long r0 = r0.get(r9)     // Catch:{ all -> 0x013f }
            int r0 = (r24 > r0 ? 1 : (r24 == r0 ? 0 : -1))
            if (r0 >= 0) goto L_0x0151
            r19.a()     // Catch:{ all -> 0x013f }
        L_0x0151:
            r2 = r27
            r1 = r28
        L_0x0155:
            e(r9, r1, r2)     // Catch:{ all -> 0x0165 }
            goto L_0x00f6
        L_0x0159:
            r2 = r27
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0165 }
            java.lang.String r1 = r14.toString()     // Catch:{ all -> 0x0165 }
            r0.<init>(r1)     // Catch:{ all -> 0x0165 }
            throw r0     // Catch:{ all -> 0x0165 }
        L_0x0165:
            r0 = move-exception
            goto L_0x01d1
        L_0x0168:
            r2 = r27
            r1 = r28
            if (r10 == 0) goto L_0x0172
            r19.h()     // Catch:{ all -> 0x0165 }
            goto L_0x0155
        L_0x0172:
            int r8 = r20 + r13
            r1 = r19
            r2.a(r1, r8)     // Catch:{ all -> 0x0165 }
            goto L_0x00f6
        L_0x017b:
            r2 = r27
            r3 = r21
            r2.i(r3)     // Catch:{ all -> 0x0165 }
            goto L_0x01c5
        L_0x0183:
            r2 = r27
            r1 = r19
            r3 = r21
            r1.a()     // Catch:{ all -> 0x0165 }
        L_0x018c:
            r2.i(r3)     // Catch:{ all -> 0x0165 }
            goto L_0x01c5
        L_0x0190:
            r2 = r27
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ all -> 0x0165 }
            java.lang.String r1 = r14.toString()     // Catch:{ all -> 0x0165 }
            r0.<init>(r1)     // Catch:{ all -> 0x0165 }
            throw r0     // Catch:{ all -> 0x0165 }
        L_0x019c:
            r2 = r27
            r1 = r28
            r3 = r21
            r0 = r23
            long r4 = r0.get(r9)     // Catch:{ all -> 0x0165 }
            int r0 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            if (r0 >= 0) goto L_0x01af
            r13.a()     // Catch:{ all -> 0x0165 }
        L_0x01af:
            e(r9, r1, r2)     // Catch:{ all -> 0x0165 }
            goto L_0x01c5
        L_0x01b3:
            r2 = r27
            r3 = r21
            int r6 = r20 + r22
            r2.a(r13, r6)     // Catch:{ all -> 0x0165 }
            goto L_0x01c5
        L_0x01bd:
            r2 = r27
            r3 = r21
            r13.a()     // Catch:{ all -> 0x0165 }
            goto L_0x018c
        L_0x01c5:
            java.lang.Object r0 = r2.q()
            if (r0 != r12) goto L_0x01cc
            goto L_0x01cd
        L_0x01cc:
            r0 = r3
        L_0x01cd:
            if (r0 != r12) goto L_0x01eb
            goto L_0x003e
        L_0x01d1:
            r2.x()
            throw r0
        L_0x01d5:
            r1 = r28
            r3 = r21
            if (r16 == 0) goto L_0x01eb
            r13.h()
            java.lang.Object r0 = r26.z(r27, r28)
            if (r0 != r12) goto L_0x01eb
            goto L_0x003e
        L_0x01e6:
            r3 = r21
            r13.a()
        L_0x01eb:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: o1.C0549d.b(W0.d, java.lang.Object):java.lang.Object");
    }

    public final boolean c(Throwable th) {
        return h(th, false);
    }

    public final boolean g(long j2) {
        if (j2 < f6469i.get(this) || j2 < g.get(this) + ((long) this.f6476c)) {
            return true;
        }
        return false;
    }

    public final boolean h(Throwable th, boolean z2) {
        boolean z3;
        Object obj;
        J0.a aVar;
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f6468f;
        if (z2) {
            do {
                j6 = atomicLongFieldUpdater.get(this);
                if (((int) (j6 >> 60)) != 0) {
                    break;
                }
                C0557l lVar = C0551f.f6479a;
            } while (!atomicLongFieldUpdater.compareAndSet(this, j6, (((long) 1) << 60) + (j6 & 1152921504606846975L)));
        }
        J0.a aVar2 = C0551f.f6495s;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6474r;
            if (!atomicReferenceFieldUpdater.compareAndSet(this, aVar2, th)) {
                if (atomicReferenceFieldUpdater.get(this) != aVar2) {
                    z3 = false;
                    break;
                }
            } else {
                z3 = true;
                break;
            }
        }
        if (z2) {
            do {
                j5 = atomicLongFieldUpdater.get(this);
            } while (!atomicLongFieldUpdater.compareAndSet(this, j5, (((long) 3) << 60) + (j5 & 1152921504606846975L)));
        } else {
            do {
                j2 = atomicLongFieldUpdater.get(this);
                int i2 = (int) (j2 >> 60);
                if (i2 == 0) {
                    j3 = j2 & 1152921504606846975L;
                    j4 = (long) 2;
                } else if (i2 != 1) {
                    break;
                } else {
                    j3 = j2 & 1152921504606846975L;
                    j4 = (long) 3;
                }
            } while (!atomicLongFieldUpdater.compareAndSet(this, j2, (j4 << 60) + j3));
        }
        o();
        if (z3) {
            loop4:
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f6475s;
                obj = atomicReferenceFieldUpdater2.get(this);
                if (obj == null) {
                    aVar = C0551f.f6493q;
                } else {
                    aVar = C0551f.f6494r;
                }
                while (true) {
                    if (atomicReferenceFieldUpdater2.compareAndSet(this, obj, aVar)) {
                        break loop4;
                    } else if (atomicReferenceFieldUpdater2.get(this) != obj) {
                    }
                }
            }
            if (obj != null) {
                n.a(1, obj);
                ((l) obj).f(r());
            }
        }
        return z3;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x006f, code lost:
        r10 = -1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x008f, code lost:
        r1 = (o1.C0557l) ((r1.C0563d) r1.C0563d.f6643d.get(r1));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x00d2, code lost:
        r3 = r1.C0560a.g(r3, r6);
        r1.l(r5, true);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final o1.C0557l i(long r13) {
        /*
            r12 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = f6473q
            java.lang.Object r0 = r0.get(r12)
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = f6471o
            java.lang.Object r1 = r1.get(r12)
            o1.l r1 = (o1.C0557l) r1
            long r2 = r1.f6672f
            r4 = r0
            o1.l r4 = (o1.C0557l) r4
            long r4 = r4.f6672f
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 <= 0) goto L_0x001a
            r0 = r1
        L_0x001a:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = f6472p
            java.lang.Object r1 = r1.get(r12)
            o1.l r1 = (o1.C0557l) r1
            long r2 = r1.f6672f
            r4 = r0
            o1.l r4 = (o1.C0557l) r4
            long r4 = r4.f6672f
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 <= 0) goto L_0x002e
            r0 = r1
        L_0x002e:
            r1.d r0 = (r1.C0563d) r0
        L_0x0030:
            r0.getClass()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = r1.C0563d.f6642c
            java.lang.Object r1 = r1.get(r0)
            J0.a r2 = r1.C0560a.f6635b
            r3 = 0
            if (r1 != r2) goto L_0x003f
            goto L_0x004b
        L_0x003f:
            r1.d r1 = (r1.C0563d) r1
            if (r1 != 0) goto L_0x012a
        L_0x0043:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = r1.C0563d.f6642c
            boolean r4 = r1.compareAndSet(r0, r3, r2)
            if (r4 == 0) goto L_0x0122
        L_0x004b:
            o1.l r0 = (o1.C0557l) r0
            boolean r1 = r12.w()
            r2 = -1
            r4 = 1
            if (r1 == 0) goto L_0x00a3
            r1 = r0
        L_0x0056:
            int r5 = o1.C0551f.f6480b
            int r5 = r5 - r4
        L_0x0059:
            r6 = -1
            if (r2 >= r5) goto L_0x008f
            int r8 = o1.C0551f.f6480b
            long r8 = (long) r8
            long r10 = r1.f6672f
            long r10 = r10 * r8
            long r8 = (long) r5
            long r10 = r10 + r8
            java.util.concurrent.atomic.AtomicLongFieldUpdater r8 = g
            long r8 = r8.get(r12)
            int r8 = (r10 > r8 ? 1 : (r10 == r8 ? 0 : -1))
            if (r8 >= 0) goto L_0x0071
        L_0x006f:
            r10 = r6
            goto L_0x009c
        L_0x0071:
            java.lang.Object r8 = r1.k(r5)
            if (r8 == 0) goto L_0x0081
            J0.a r9 = o1.C0551f.f6483e
            if (r8 != r9) goto L_0x007c
            goto L_0x0081
        L_0x007c:
            J0.a r9 = o1.C0551f.f6482d
            if (r8 != r9) goto L_0x008c
            goto L_0x009c
        L_0x0081:
            J0.a r9 = o1.C0551f.f6489l
            boolean r8 = r1.j(r5, r8, r9)
            if (r8 == 0) goto L_0x0071
            r1.h()
        L_0x008c:
            int r5 = r5 + -1
            goto L_0x0059
        L_0x008f:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = r1.C0563d.f6643d
            java.lang.Object r1 = r5.get(r1)
            r1.d r1 = (r1.C0563d) r1
            o1.l r1 = (o1.C0557l) r1
            if (r1 != 0) goto L_0x0056
            goto L_0x006f
        L_0x009c:
            int r1 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            if (r1 == 0) goto L_0x00a3
            r12.j(r10)
        L_0x00a3:
            r1 = r0
        L_0x00a4:
            if (r1 == 0) goto L_0x0100
            int r5 = o1.C0551f.f6480b
            int r5 = r5 - r4
        L_0x00a9:
            if (r2 >= r5) goto L_0x00f5
            int r6 = o1.C0551f.f6480b
            long r6 = (long) r6
            long r8 = r1.f6672f
            long r8 = r8 * r6
            long r6 = (long) r5
            long r8 = r8 + r6
            int r6 = (r8 > r13 ? 1 : (r8 == r13 ? 0 : -1))
            if (r6 < 0) goto L_0x0100
        L_0x00b7:
            java.lang.Object r6 = r1.k(r5)
            if (r6 == 0) goto L_0x00e7
            J0.a r7 = o1.C0551f.f6483e
            if (r6 != r7) goto L_0x00c2
            goto L_0x00e7
        L_0x00c2:
            boolean r7 = r6 instanceof o1.u
            if (r7 == 0) goto L_0x00da
            J0.a r7 = o1.C0551f.f6489l
            boolean r7 = r1.j(r5, r6, r7)
            if (r7 == 0) goto L_0x00b7
            o1.u r6 = (o1.u) r6
            m1.m0 r6 = r6.f6508a
        L_0x00d2:
            java.lang.Object r3 = r1.C0560a.g(r3, r6)
            r1.l(r5, r4)
            goto L_0x00f2
        L_0x00da:
            boolean r7 = r6 instanceof m1.m0
            if (r7 == 0) goto L_0x00f2
            J0.a r7 = o1.C0551f.f6489l
            boolean r7 = r1.j(r5, r6, r7)
            if (r7 == 0) goto L_0x00b7
            goto L_0x00d2
        L_0x00e7:
            J0.a r7 = o1.C0551f.f6489l
            boolean r6 = r1.j(r5, r6, r7)
            if (r6 == 0) goto L_0x00b7
            r1.h()
        L_0x00f2:
            int r5 = r5 + -1
            goto L_0x00a9
        L_0x00f5:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = r1.C0563d.f6643d
            java.lang.Object r1 = r5.get(r1)
            r1.d r1 = (r1.C0563d) r1
            o1.l r1 = (o1.C0557l) r1
            goto L_0x00a4
        L_0x0100:
            if (r3 == 0) goto L_0x0121
            boolean r13 = r3 instanceof java.util.ArrayList
            if (r13 != 0) goto L_0x010c
            m1.m0 r3 = (m1.m0) r3
            r12.C(r3, r4)
            goto L_0x0121
        L_0x010c:
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            int r13 = r3.size()
            int r13 = r13 - r4
        L_0x0113:
            if (r2 >= r13) goto L_0x0121
            java.lang.Object r14 = r3.get(r13)
            m1.m0 r14 = (m1.m0) r14
            r12.C(r14, r4)
            int r13 = r13 + -1
            goto L_0x0113
        L_0x0121:
            return r0
        L_0x0122:
            java.lang.Object r1 = r1.get(r0)
            if (r1 == 0) goto L_0x0043
            goto L_0x0030
        L_0x012a:
            r0 = r1
            goto L_0x0030
        */
        throw new UnsupportedOperationException("Method not decompiled: o1.C0549d.i(long):o1.l");
    }

    public final C0546a iterator() {
        return new C0546a(this);
    }

    public final void j(long j2) {
        c b3;
        C0557l lVar = (C0557l) f6472p.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = g;
            long j3 = atomicLongFieldUpdater.get(this);
            if (j2 >= Math.max(((long) this.f6476c) + j3, f6469i.get(this))) {
                if (atomicLongFieldUpdater.compareAndSet(this, j3, j3 + 1)) {
                    long j4 = (long) C0551f.f6480b;
                    long j5 = j3 / j4;
                    int i2 = (int) (j3 % j4);
                    if (lVar.f6672f != j5) {
                        C0557l q2 = q(j5, lVar);
                        if (q2 == null) {
                            continue;
                        } else {
                            lVar = q2;
                        }
                    }
                    Object F = F(lVar, i2, j3, (Object) null);
                    if (F != C0551f.f6491o) {
                        lVar.a();
                        l lVar2 = this.f6477d;
                        if (!(lVar2 == null || (b3 = C0560a.b(lVar2, F, (c) null)) == null)) {
                            throw b3;
                        }
                    } else if (j3 < t()) {
                        lVar.a();
                    }
                }
            } else {
                return;
            }
        }
    }

    public final Object k(d dVar) {
        return A(this, dVar);
    }

    /* JADX WARNING: Removed duplicated region for block: B:104:0x0012 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00d5  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void l() {
        /*
            r16 = this;
            r6 = r16
            boolean r0 = r16.x()
            if (r0 == 0) goto L_0x0009
            return
        L_0x0009:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r7 = f6473q
            java.lang.Object r0 = r7.get(r6)
            o1.l r0 = (o1.C0557l) r0
            r8 = r0
        L_0x0012:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = f6469i
            long r9 = r0.getAndIncrement(r6)
            int r0 = o1.C0551f.f6480b
            long r0 = (long) r0
            long r0 = r9 / r0
            long r2 = r16.t()
            int r2 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            if (r2 > 0) goto L_0x0038
            long r2 = r8.f6672f
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 >= 0) goto L_0x0034
            r1.d r2 = r8.b()
            if (r2 == 0) goto L_0x0034
            r6.y(r0, r8)
        L_0x0034:
            u(r16)
            return
        L_0x0038:
            long r2 = r8.f6672f
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 == 0) goto L_0x00d6
            o1.e r2 = o1.C0550e.f6478q
        L_0x0040:
            java.lang.Object r2 = r1.C0560a.c(r8, r0)
            boolean r3 = r1.C0560a.f(r2)
            if (r3 != 0) goto L_0x0084
            r1.u r3 = r1.C0560a.d(r2)
        L_0x004e:
            java.lang.Object r4 = r7.get(r6)
            r1.u r4 = (r1.u) r4
            long r11 = r4.f6672f
            long r13 = r3.f6672f
            int r5 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r5 < 0) goto L_0x005d
            goto L_0x0084
        L_0x005d:
            boolean r5 = r3.i()
            if (r5 != 0) goto L_0x0064
            goto L_0x0040
        L_0x0064:
            boolean r5 = r7.compareAndSet(r6, r4, r3)
            if (r5 == 0) goto L_0x0074
            boolean r3 = r4.e()
            if (r3 == 0) goto L_0x0084
            r4.d()
            goto L_0x0084
        L_0x0074:
            java.lang.Object r5 = r7.get(r6)
            if (r5 == r4) goto L_0x0064
            boolean r4 = r3.e()
            if (r4 == 0) goto L_0x004e
            r3.d()
            goto L_0x004e
        L_0x0084:
            boolean r3 = r1.C0560a.f(r2)
            r11 = 0
            if (r3 == 0) goto L_0x0095
            r16.o()
            r6.y(r0, r8)
        L_0x0091:
            u(r16)
            goto L_0x00d1
        L_0x0095:
            r1.u r2 = r1.C0560a.d(r2)
            o1.l r2 = (o1.C0557l) r2
            long r3 = r2.f6672f
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 <= 0) goto L_0x00d0
            r0 = 1
            long r12 = r9 + r0
            int r0 = o1.C0551f.f6480b
            long r0 = (long) r0
            long r14 = r3 * r0
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = f6469i
            r1 = r16
            r2 = r12
            r4 = r14
            boolean r0 = r0.compareAndSet(r1, r2, r4)
            if (r0 == 0) goto L_0x0091
            long r14 = r14 - r9
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = f6470j
            long r1 = r0.addAndGet(r6, r14)
            r3 = 4611686018427387904(0x4000000000000000, double:2.0)
            long r1 = r1 & r3
            r12 = 0
            int r1 = (r1 > r12 ? 1 : (r1 == r12 ? 0 : -1))
            if (r1 == 0) goto L_0x00d1
        L_0x00c6:
            long r1 = r0.get(r6)
            long r1 = r1 & r3
            int r1 = (r1 > r12 ? 1 : (r1 == r12 ? 0 : -1))
            if (r1 == 0) goto L_0x00d1
            goto L_0x00c6
        L_0x00d0:
            r11 = r2
        L_0x00d1:
            if (r11 != 0) goto L_0x00d5
            goto L_0x0012
        L_0x00d5:
            r8 = r11
        L_0x00d6:
            int r0 = o1.C0551f.f6480b
            long r0 = (long) r0
            long r0 = r9 % r0
            int r0 = (int) r0
            java.lang.Object r1 = r8.k(r0)
            boolean r2 = r1 instanceof m1.m0
            java.util.concurrent.atomic.AtomicLongFieldUpdater r3 = g
            r4 = 0
            if (r2 == 0) goto L_0x010d
            long r11 = r3.get(r6)
            int r2 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r2 < 0) goto L_0x010d
            J0.a r2 = o1.C0551f.g
            boolean r2 = r8.j(r0, r1, r2)
            if (r2 == 0) goto L_0x010d
            boolean r1 = E(r1)
            if (r1 == 0) goto L_0x0104
            J0.a r1 = o1.C0551f.f6482d
            r8.n(r0, r1)
            goto L_0x0192
        L_0x0104:
            J0.a r1 = o1.C0551f.f6487j
            r8.n(r0, r1)
            r8.l(r0, r4)
            goto L_0x014e
        L_0x010d:
            java.lang.Object r1 = r8.k(r0)
            boolean r2 = r1 instanceof m1.m0
            if (r2 == 0) goto L_0x014a
            long r11 = r3.get(r6)
            int r2 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r2 >= 0) goto L_0x012d
            o1.u r2 = new o1.u
            r5 = r1
            m1.m0 r5 = (m1.m0) r5
            r2.<init>(r5)
            boolean r1 = r8.j(r0, r1, r2)
            if (r1 == 0) goto L_0x010d
            goto L_0x0192
        L_0x012d:
            J0.a r2 = o1.C0551f.g
            boolean r2 = r8.j(r0, r1, r2)
            if (r2 == 0) goto L_0x010d
            boolean r1 = E(r1)
            if (r1 == 0) goto L_0x0141
            J0.a r1 = o1.C0551f.f6482d
            r8.n(r0, r1)
            goto L_0x0192
        L_0x0141:
            J0.a r1 = o1.C0551f.f6487j
            r8.n(r0, r1)
            r8.l(r0, r4)
            goto L_0x014e
        L_0x014a:
            J0.a r2 = o1.C0551f.f6487j
            if (r1 != r2) goto L_0x0153
        L_0x014e:
            u(r16)
            goto L_0x0012
        L_0x0153:
            if (r1 != 0) goto L_0x015e
            J0.a r2 = o1.C0551f.f6483e
            boolean r1 = r8.j(r0, r1, r2)
            if (r1 == 0) goto L_0x010d
            goto L_0x0192
        L_0x015e:
            J0.a r2 = o1.C0551f.f6482d
            if (r1 != r2) goto L_0x0163
            goto L_0x0192
        L_0x0163:
            J0.a r2 = o1.C0551f.f6485h
            if (r1 == r2) goto L_0x0192
            J0.a r2 = o1.C0551f.f6486i
            if (r1 == r2) goto L_0x0192
            J0.a r2 = o1.C0551f.f6488k
            if (r1 != r2) goto L_0x0170
            goto L_0x0192
        L_0x0170:
            J0.a r2 = o1.C0551f.f6489l
            if (r1 != r2) goto L_0x0175
            goto L_0x0192
        L_0x0175:
            J0.a r2 = o1.C0551f.f6484f
            if (r1 != r2) goto L_0x017a
            goto L_0x010d
        L_0x017a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Unexpected cell state: "
            r2.<init>(r3)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x0192:
            u(r16)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: o1.C0549d.l():void");
    }

    public final Object m() {
        m0 m0Var;
        AtomicLongFieldUpdater atomicLongFieldUpdater = g;
        long j2 = atomicLongFieldUpdater.get(this);
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f6468f;
        long j3 = atomicLongFieldUpdater2.get(this);
        if (v(j3, true)) {
            return new C0554i(r());
        }
        int i2 = (j2 > (j3 & 1152921504606846975L) ? 1 : (j2 == (j3 & 1152921504606846975L) ? 0 : -1));
        Object obj = C0556k.f6500b;
        if (i2 >= 0) {
            return obj;
        }
        J0.a aVar = C0551f.f6488k;
        C0557l lVar = (C0557l) f6472p.get(this);
        while (!v(atomicLongFieldUpdater2.get(this), true)) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j4 = (long) C0551f.f6480b;
            long j5 = andIncrement / j4;
            int i3 = (int) (andIncrement % j4);
            if (lVar.f6672f != j5) {
                C0557l q2 = q(j5, lVar);
                if (q2 == null) {
                    continue;
                } else {
                    lVar = q2;
                }
            }
            Object F = F(lVar, i3, andIncrement, aVar);
            if (F == C0551f.f6490m) {
                if (aVar instanceof m0) {
                    m0Var = (m0) aVar;
                } else {
                    m0Var = null;
                }
                if (m0Var != null) {
                    m0Var.a(lVar, i3);
                }
                H(andIncrement);
                lVar.h();
            } else if (F == C0551f.f6491o) {
                if (andIncrement < t()) {
                    lVar.a();
                }
            } else if (F != C0551f.n) {
                lVar.a();
                obj = F;
            } else {
                throw new IllegalStateException("unexpected".toString());
            }
            return obj;
        }
        return new C0554i(r());
    }

    public Object n(Object obj) {
        C0557l lVar;
        i iVar;
        m0 m0Var;
        C0557l lVar2;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f6468f;
        long j2 = atomicLongFieldUpdater.get(this);
        boolean v2 = v(j2, false);
        C0555j jVar = C0556k.f6500b;
        if (!v2 && (!g(j2 & 1152921504606846975L))) {
            return jVar;
        }
        J0.a aVar = C0551f.f6487j;
        C0557l lVar3 = (C0557l) f6471o.get(this);
        while (true) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j3 = andIncrement & 1152921504606846975L;
            boolean v3 = v(andIncrement, false);
            int i2 = C0551f.f6480b;
            long j4 = (long) i2;
            long j5 = j3 / j4;
            int i3 = (int) (j3 % j4);
            if (lVar3.f6672f != j5) {
                C0557l d2 = d(this, j5, lVar3);
                if (d2 != null) {
                    lVar = d2;
                } else if (v3) {
                    return new C0554i(s());
                }
            } else {
                lVar = lVar3;
            }
            C0557l lVar4 = lVar;
            int i4 = i3;
            int i5 = i2;
            int f2 = f(this, lVar, i3, obj, j3, aVar, v3);
            iVar = i.f1776a;
            if (f2 != 0) {
                if (f2 == 1) {
                    break;
                } else if (f2 != 2) {
                    if (f2 == 3) {
                        throw new IllegalStateException("unexpected".toString());
                    } else if (f2 != 4) {
                        if (f2 == 5) {
                            lVar4.a();
                        }
                        lVar3 = lVar4;
                    } else {
                        if (j3 < g.get(this)) {
                            lVar4.a();
                        }
                        return new C0554i(s());
                    }
                } else if (v3) {
                    lVar4.h();
                    return new C0554i(s());
                } else {
                    if (aVar instanceof m0) {
                        m0Var = (m0) aVar;
                    } else {
                        m0Var = null;
                    }
                    if (m0Var != null) {
                        lVar2 = lVar4;
                        m0Var.a(lVar2, i4 + i5);
                    } else {
                        lVar2 = lVar4;
                    }
                    lVar2.h();
                    return jVar;
                }
            } else {
                lVar4.a();
                break;
            }
        }
        return iVar;
    }

    public final boolean o() {
        return v(f6468f.get(this), false);
    }

    public final void p(j jVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = f6475s;
            if (atomicReferenceFieldUpdater.compareAndSet(this, (Object) null, jVar)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            J0.a aVar = C0551f.f6493q;
            if (obj == aVar) {
                J0.a aVar2 = C0551f.f6494r;
                while (true) {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, aVar, aVar2)) {
                        jVar.f(r());
                        return;
                    } else if (atomicReferenceFieldUpdater.get(this) != aVar) {
                    }
                }
            } else if (obj == C0551f.f6494r) {
                throw new IllegalStateException("Another handler was already registered and successfully invoked".toString());
            } else {
                throw new IllegalStateException(("Another handler is already registered: " + obj).toString());
            }
        }
    }

    public final C0557l q(long j2, C0557l lVar) {
        Object c3;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j3;
        C0557l lVar2 = C0551f.f6479a;
        C0550e eVar = C0550e.f6478q;
        loop0:
        while (true) {
            c3 = C0560a.c(lVar, j2);
            if (C0560a.f(c3)) {
                break;
            }
            u d2 = C0560a.d(c3);
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6472p;
                u uVar = (u) atomicReferenceFieldUpdater.get(this);
                if (uVar.f6672f >= d2.f6672f) {
                    break loop0;
                } else if (d2.i()) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, uVar, d2)) {
                        if (atomicReferenceFieldUpdater.get(this) != uVar) {
                            if (d2.e()) {
                                d2.d();
                            }
                        }
                    }
                    if (uVar.e()) {
                        uVar.d();
                    }
                }
            }
        }
        if (C0560a.f(c3)) {
            o();
            if (lVar.f6672f * ((long) C0551f.f6480b) >= t()) {
                return null;
            }
        } else {
            lVar = (C0557l) C0560a.d(c3);
            boolean x2 = x();
            long j4 = lVar.f6672f;
            if (!x2 && j2 <= f6469i.get(this) / ((long) C0551f.f6480b)) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f6473q;
                    u uVar2 = (u) atomicReferenceFieldUpdater2.get(this);
                    if (uVar2.f6672f >= j4 || !lVar.i()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater2.compareAndSet(this, uVar2, lVar)) {
                        if (atomicReferenceFieldUpdater2.get(this) != uVar2) {
                            if (lVar.e()) {
                                lVar.d();
                            }
                        }
                    }
                    if (uVar2.e()) {
                        uVar2.d();
                    }
                }
            }
            if (j4 <= j2) {
                return lVar;
            }
            long j5 = ((long) C0551f.f6480b) * j4;
            do {
                atomicLongFieldUpdater = g;
                j3 = atomicLongFieldUpdater.get(this);
                if (j3 >= j5 || atomicLongFieldUpdater.compareAndSet(this, j3, j5)) {
                }
                atomicLongFieldUpdater = g;
                j3 = atomicLongFieldUpdater.get(this);
                break;
            } while (atomicLongFieldUpdater.compareAndSet(this, j3, j5));
            if (j4 * ((long) C0551f.f6480b) >= t()) {
                return null;
            }
        }
        lVar.a();
        return null;
    }

    public final Throwable r() {
        return (Throwable) f6474r.get(this);
    }

    public final Throwable s() {
        Throwable r2 = r();
        if (r2 == null) {
            return new IllegalStateException("Channel was closed");
        }
        return r2;
    }

    public final long t() {
        return f6468f.get(this) & 1152921504606846975L;
    }

    /* JADX WARNING: type inference failed for: r2v13, types: [r1.d] */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x0198, code lost:
        r3 = r3.b();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x019f, code lost:
        if (r3 != null) goto L_0x01d2;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0086  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x01d6  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x006d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String toString() {
        /*
            r16 = this;
            r0 = r16
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = f6468f
            long r2 = r2.get(r0)
            r4 = 60
            long r2 = r2 >> r4
            int r2 = (int) r2
            r3 = 2
            r4 = 3
            if (r2 == r3) goto L_0x001e
            if (r2 == r4) goto L_0x0018
            goto L_0x0021
        L_0x0018:
            java.lang.String r2 = "cancelled,"
        L_0x001a:
            r1.append(r2)
            goto L_0x0021
        L_0x001e:
            java.lang.String r2 = "closed,"
            goto L_0x001a
        L_0x0021:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r5 = "capacity="
            r2.<init>(r5)
            int r5 = r0.f6476c
            r2.append(r5)
            r5 = 44
            r2.append(r5)
            java.lang.String r2 = r2.toString()
            r1.append(r2)
            java.lang.String r2 = "data=["
            r1.append(r2)
            o1.l[] r2 = new o1.C0557l[r4]
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = f6472p
            java.lang.Object r4 = r4.get(r0)
            r6 = 0
            r2[r6] = r4
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = f6471o
            java.lang.Object r4 = r4.get(r0)
            r7 = 1
            r2[r7] = r4
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = f6473q
            java.lang.Object r4 = r4.get(r0)
            r2[r3] = r4
            java.util.List r2 = U0.g.I(r2)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r2.iterator()
        L_0x0067:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L_0x007c
            java.lang.Object r4 = r2.next()
            r8 = r4
            o1.l r8 = (o1.C0557l) r8
            o1.l r9 = o1.C0551f.f6479a
            if (r8 == r9) goto L_0x0067
            r3.add(r4)
            goto L_0x0067
        L_0x007c:
            java.util.Iterator r2 = r3.iterator()
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x01d6
            java.lang.Object r3 = r2.next()
            boolean r4 = r2.hasNext()
            if (r4 != 0) goto L_0x0091
            goto L_0x00ab
        L_0x0091:
            r4 = r3
            o1.l r4 = (o1.C0557l) r4
            long r8 = r4.f6672f
        L_0x0096:
            java.lang.Object r4 = r2.next()
            r10 = r4
            o1.l r10 = (o1.C0557l) r10
            long r10 = r10.f6672f
            int r12 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r12 <= 0) goto L_0x00a5
            r3 = r4
            r8 = r10
        L_0x00a5:
            boolean r4 = r2.hasNext()
            if (r4 != 0) goto L_0x0096
        L_0x00ab:
            o1.l r3 = (o1.C0557l) r3
            java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = g
            long r10 = r2.get(r0)
            long r12 = r16.t()
        L_0x00b7:
            int r2 = o1.C0551f.f6480b
            r4 = r6
        L_0x00ba:
            if (r4 >= r2) goto L_0x0198
            long r8 = r3.f6672f
            int r14 = o1.C0551f.f6480b
            long r14 = (long) r14
            long r8 = r8 * r14
            long r14 = (long) r4
            long r8 = r8 + r14
            int r14 = (r8 > r12 ? 1 : (r8 == r12 ? 0 : -1))
            if (r14 < 0) goto L_0x00cc
            int r15 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r15 >= 0) goto L_0x01a1
        L_0x00cc:
            java.lang.Object r15 = r3.k(r4)
            java.util.concurrent.atomic.AtomicReferenceArray r6 = r3.f6503j
            int r7 = r4 * 2
            java.lang.Object r6 = r6.get(r7)
            boolean r7 = r15 instanceof m1.C0525e
            if (r7 == 0) goto L_0x00f2
            int r7 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r7 >= 0) goto L_0x00e6
            if (r14 < 0) goto L_0x00e6
            java.lang.String r7 = "receive"
            goto L_0x0163
        L_0x00e6:
            if (r14 >= 0) goto L_0x00ee
            if (r7 < 0) goto L_0x00ee
            java.lang.String r7 = "send"
            goto L_0x0163
        L_0x00ee:
            java.lang.String r7 = "cont"
            goto L_0x0163
        L_0x00f2:
            boolean r7 = r15 instanceof o1.r
            if (r7 == 0) goto L_0x00fa
            java.lang.String r7 = "receiveCatching"
            goto L_0x0163
        L_0x00fa:
            boolean r7 = r15 instanceof o1.u
            if (r7 == 0) goto L_0x0112
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "EB("
            r7.<init>(r8)
            r7.append(r15)
            r8 = 41
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            goto L_0x0163
        L_0x0112:
            J0.a r7 = o1.C0551f.f6484f
            boolean r7 = f1.g.a(r15, r7)
            if (r7 == 0) goto L_0x011b
            goto L_0x0123
        L_0x011b:
            J0.a r7 = o1.C0551f.g
            boolean r7 = f1.g.a(r15, r7)
            if (r7 == 0) goto L_0x0126
        L_0x0123:
            java.lang.String r7 = "resuming_sender"
            goto L_0x0163
        L_0x0126:
            if (r15 != 0) goto L_0x012a
            goto L_0x0192
        L_0x012a:
            J0.a r7 = o1.C0551f.f6483e
            boolean r7 = f1.g.a(r15, r7)
            if (r7 == 0) goto L_0x0133
            goto L_0x0192
        L_0x0133:
            J0.a r7 = o1.C0551f.f6486i
            boolean r7 = f1.g.a(r15, r7)
            if (r7 == 0) goto L_0x013c
            goto L_0x0192
        L_0x013c:
            J0.a r7 = o1.C0551f.f6485h
            boolean r7 = f1.g.a(r15, r7)
            if (r7 == 0) goto L_0x0145
            goto L_0x0192
        L_0x0145:
            J0.a r7 = o1.C0551f.f6488k
            boolean r7 = f1.g.a(r15, r7)
            if (r7 == 0) goto L_0x014e
            goto L_0x0192
        L_0x014e:
            J0.a r7 = o1.C0551f.f6487j
            boolean r7 = f1.g.a(r15, r7)
            if (r7 == 0) goto L_0x0157
            goto L_0x0192
        L_0x0157:
            J0.a r7 = o1.C0551f.f6489l
            boolean r7 = f1.g.a(r15, r7)
            if (r7 != 0) goto L_0x0192
            java.lang.String r7 = r15.toString()
        L_0x0163:
            if (r6 == 0) goto L_0x0182
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "("
            r8.<init>(r9)
            r8.append(r7)
            r8.append(r5)
            r8.append(r6)
            java.lang.String r6 = "),"
            r8.append(r6)
            java.lang.String r6 = r8.toString()
        L_0x017e:
            r1.append(r6)
            goto L_0x0192
        L_0x0182:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r7)
            r6.append(r5)
            java.lang.String r6 = r6.toString()
            goto L_0x017e
        L_0x0192:
            int r4 = r4 + 1
            r6 = 0
            r7 = 1
            goto L_0x00ba
        L_0x0198:
            r1.d r2 = r3.b()
            r3 = r2
            o1.l r3 = (o1.C0557l) r3
            if (r3 != 0) goto L_0x01d2
        L_0x01a1:
            int r2 = r1.length()
            if (r2 == 0) goto L_0x01ca
            int r2 = l1.k.I(r1)
            char r2 = r1.charAt(r2)
            if (r2 != r5) goto L_0x01c0
            int r2 = r1.length()
            r4 = 1
            int r2 = r2 - r4
            java.lang.StringBuilder r2 = r1.deleteCharAt(r2)
            java.lang.String r3 = "this.deleteCharAt(index)"
            f1.g.d(r2, r3)
        L_0x01c0:
            java.lang.String r2 = "]"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            return r1
        L_0x01ca:
            java.util.NoSuchElementException r1 = new java.util.NoSuchElementException
            java.lang.String r2 = "Char sequence is empty."
            r1.<init>(r2)
            throw r1
        L_0x01d2:
            r6 = 0
            r7 = 1
            goto L_0x00b7
        L_0x01d6:
            java.util.NoSuchElementException r1 = new java.util.NoSuchElementException
            r1.<init>()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: o1.C0549d.toString():java.lang.String");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x005d, code lost:
        r0.m(r4, (java.lang.Object) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0060, code lost:
        r0.h();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x00bd, code lost:
        r0 = (o1.C0557l) ((r1.C0563d) r1.C0563d.f6643d.get(r0));
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean v(long r19, boolean r21) {
        /*
            r18 = this;
            r6 = r18
            r0 = 60
            long r0 = r19 >> r0
            int r0 = (int) r0
            r7 = 0
            if (r0 == 0) goto L_0x0190
            r8 = 1
            if (r0 == r8) goto L_0x0190
            r1 = 2
            java.util.concurrent.atomic.AtomicLongFieldUpdater r9 = g
            r2 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            if (r0 == r1) goto L_0x0101
            r1 = 3
            if (r0 != r1) goto L_0x00f1
            long r0 = r19 & r2
            o1.l r0 = r6.i(r0)
            r1 = 0
            r2 = r1
            r3 = r2
        L_0x0023:
            int r4 = o1.C0551f.f6480b
            int r4 = r4 - r8
        L_0x0026:
            r5 = -1
            if (r5 >= r4) goto L_0x00bd
            int r10 = o1.C0551f.f6480b
            long r10 = (long) r10
            long r12 = r0.f6672f
            long r12 = r12 * r10
            long r10 = (long) r4
            long r12 = r12 + r10
        L_0x0031:
            java.lang.Object r10 = r0.k(r4)
            J0.a r11 = o1.C0551f.f6486i
            if (r10 == r11) goto L_0x00c9
            J0.a r11 = o1.C0551f.f6482d
            java.util.concurrent.atomic.AtomicReferenceArray r14 = r0.f6503j
            e1.l r15 = r6.f6477d
            if (r10 != r11) goto L_0x0064
            long r16 = r9.get(r6)
            int r11 = (r12 > r16 ? 1 : (r12 == r16 ? 0 : -1))
            if (r11 < 0) goto L_0x00c9
            J0.a r11 = o1.C0551f.f6489l
            boolean r10 = r0.j(r4, r10, r11)
            if (r10 == 0) goto L_0x0031
            if (r15 == 0) goto L_0x005d
            int r5 = r4 * 2
            java.lang.Object r5 = r14.get(r5)
            T0.c r2 = r1.C0560a.b(r15, r5, r2)
        L_0x005d:
            r0.m(r4, r1)
        L_0x0060:
            r0.h()
            goto L_0x00b9
        L_0x0064:
            J0.a r11 = o1.C0551f.f6483e
            if (r10 == r11) goto L_0x00b0
            if (r10 != 0) goto L_0x006b
            goto L_0x00b0
        L_0x006b:
            boolean r11 = r10 instanceof m1.m0
            if (r11 != 0) goto L_0x0080
            boolean r11 = r10 instanceof o1.u
            if (r11 == 0) goto L_0x0074
            goto L_0x0080
        L_0x0074:
            J0.a r11 = o1.C0551f.g
            if (r10 == r11) goto L_0x00c9
            J0.a r14 = o1.C0551f.f6484f
            if (r10 != r14) goto L_0x007d
            goto L_0x00c9
        L_0x007d:
            if (r10 == r11) goto L_0x0031
            goto L_0x00b9
        L_0x0080:
            long r16 = r9.get(r6)
            int r11 = (r12 > r16 ? 1 : (r12 == r16 ? 0 : -1))
            if (r11 < 0) goto L_0x00c9
            boolean r11 = r10 instanceof o1.u
            if (r11 == 0) goto L_0x0092
            r11 = r10
            o1.u r11 = (o1.u) r11
            m1.m0 r11 = r11.f6508a
            goto L_0x0095
        L_0x0092:
            r11 = r10
            m1.m0 r11 = (m1.m0) r11
        L_0x0095:
            J0.a r5 = o1.C0551f.f6489l
            boolean r5 = r0.j(r4, r10, r5)
            if (r5 == 0) goto L_0x00ae
            if (r15 == 0) goto L_0x00a9
            int r5 = r4 * 2
            java.lang.Object r5 = r14.get(r5)
            T0.c r2 = r1.C0560a.b(r15, r5, r2)
        L_0x00a9:
            java.lang.Object r3 = r1.C0560a.g(r3, r11)
            goto L_0x005d
        L_0x00ae:
            r5 = -1
            goto L_0x0031
        L_0x00b0:
            J0.a r5 = o1.C0551f.f6489l
            boolean r5 = r0.j(r4, r10, r5)
            if (r5 == 0) goto L_0x00ae
            goto L_0x0060
        L_0x00b9:
            int r4 = r4 + -1
            goto L_0x0026
        L_0x00bd:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = r1.C0563d.f6643d
            java.lang.Object r0 = r4.get(r0)
            r1.d r0 = (r1.C0563d) r0
            o1.l r0 = (o1.C0557l) r0
            if (r0 != 0) goto L_0x0023
        L_0x00c9:
            if (r3 == 0) goto L_0x00eb
            boolean r0 = r3 instanceof java.util.ArrayList
            if (r0 != 0) goto L_0x00d5
            m1.m0 r3 = (m1.m0) r3
            r6.C(r3, r7)
            goto L_0x00eb
        L_0x00d5:
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            int r0 = r3.size()
            int r0 = r0 - r8
            r1 = -1
        L_0x00dd:
            if (r1 >= r0) goto L_0x00eb
            java.lang.Object r4 = r3.get(r0)
            m1.m0 r4 = (m1.m0) r4
            r6.C(r4, r7)
            int r0 = r0 + -1
            goto L_0x00dd
        L_0x00eb:
            if (r2 != 0) goto L_0x00f0
        L_0x00ed:
            r7 = r8
            goto L_0x0190
        L_0x00f0:
            throw r2
        L_0x00f1:
            java.lang.String r1 = "unexpected close status: "
            java.lang.String r0 = A.a.n(r0, r1)
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L_0x0101:
            long r0 = r19 & r2
            r6.i(r0)
            if (r21 == 0) goto L_0x00ed
        L_0x0108:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = f6472p
            java.lang.Object r1 = r0.get(r6)
            o1.l r1 = (o1.C0557l) r1
            long r2 = r9.get(r6)
            long r4 = r18.t()
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 > 0) goto L_0x011d
            goto L_0x013a
        L_0x011d:
            int r4 = o1.C0551f.f6480b
            long r4 = (long) r4
            long r10 = r2 / r4
            long r12 = r1.f6672f
            int r12 = (r12 > r10 ? 1 : (r12 == r10 ? 0 : -1))
            if (r12 == 0) goto L_0x013b
            o1.l r1 = r6.q(r10, r1)
            if (r1 != 0) goto L_0x013b
            java.lang.Object r0 = r0.get(r6)
            o1.l r0 = (o1.C0557l) r0
            long r0 = r0.f6672f
            int r0 = (r0 > r10 ? 1 : (r0 == r10 ? 0 : -1))
            if (r0 >= 0) goto L_0x0108
        L_0x013a:
            goto L_0x00ed
        L_0x013b:
            r1.a()
            long r4 = r2 % r4
            int r0 = (int) r4
        L_0x0141:
            java.lang.Object r4 = r1.k(r0)
            if (r4 == 0) goto L_0x0178
            J0.a r5 = o1.C0551f.f6483e
            if (r4 != r5) goto L_0x014c
            goto L_0x0178
        L_0x014c:
            J0.a r0 = o1.C0551f.f6482d
            if (r4 != r0) goto L_0x0151
            goto L_0x0190
        L_0x0151:
            J0.a r0 = o1.C0551f.f6487j
            if (r4 != r0) goto L_0x0156
            goto L_0x0183
        L_0x0156:
            J0.a r0 = o1.C0551f.f6489l
            if (r4 != r0) goto L_0x015b
            goto L_0x0183
        L_0x015b:
            J0.a r0 = o1.C0551f.f6486i
            if (r4 != r0) goto L_0x0160
            goto L_0x0183
        L_0x0160:
            J0.a r0 = o1.C0551f.f6485h
            if (r4 != r0) goto L_0x0165
            goto L_0x0183
        L_0x0165:
            J0.a r0 = o1.C0551f.g
            if (r4 != r0) goto L_0x016a
            goto L_0x0190
        L_0x016a:
            J0.a r0 = o1.C0551f.f6484f
            if (r4 != r0) goto L_0x016f
            goto L_0x0183
        L_0x016f:
            long r0 = r9.get(r6)
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0183
            goto L_0x0190
        L_0x0178:
            J0.a r5 = o1.C0551f.f6485h
            boolean r4 = r1.j(r0, r4, r5)
            if (r4 == 0) goto L_0x0141
            r18.l()
        L_0x0183:
            r0 = 1
            long r4 = r2 + r0
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = g
            r1 = r18
            r0.compareAndSet(r1, r2, r4)
            goto L_0x0108
        L_0x0190:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: o1.C0549d.v(long, boolean):boolean");
    }

    public boolean w() {
        return false;
    }

    public final boolean x() {
        long j2 = f6469i.get(this);
        if (j2 == 0 || j2 == Long.MAX_VALUE) {
            return true;
        }
        return false;
    }

    public final void y(long j2, C0557l lVar) {
        C0557l lVar2;
        C0557l lVar3;
        while (lVar.f6672f < j2 && (lVar3 = (C0557l) lVar.b()) != null) {
            lVar = lVar3;
        }
        while (true) {
            if (!lVar.c() || (lVar2 = (C0557l) lVar.b()) == null) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6473q;
                    u uVar = (u) atomicReferenceFieldUpdater.get(this);
                    if (uVar.f6672f < lVar.f6672f) {
                        if (!lVar.i()) {
                            continue;
                            break;
                        }
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, uVar, lVar)) {
                            if (atomicReferenceFieldUpdater.get(this) != uVar) {
                                if (lVar.e()) {
                                    lVar.d();
                                }
                            }
                        }
                        if (uVar.e()) {
                            uVar.d();
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
            lVar = lVar2;
        }
    }

    public final Object z(d dVar, Object obj) {
        Throwable s2;
        C0526f fVar = new C0526f(1, f.r(dVar));
        fVar.r();
        l lVar = this.f6477d;
        if (lVar == null || (s2 = C0560a.b(lVar, obj, (c) null)) == null) {
            s2 = s();
        } else {
            f.b(s2, s());
        }
        fVar.i(C0512d.h(s2));
        Object q2 = fVar.q();
        if (q2 == X0.a.f1858c) {
            return q2;
        }
        return i.f1776a;
    }
}
