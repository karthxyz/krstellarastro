package r1;

import J0.a;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

public final class n {

    /* renamed from: e  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f6662e;

    /* renamed from: f  reason: collision with root package name */
    public static final AtomicLongFieldUpdater f6663f;
    public static final a g = new a("REMOVE_FROZEN", 3);
    private volatile Object _next;
    private volatile long _state;

    /* renamed from: a  reason: collision with root package name */
    public final int f6664a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f6665b;

    /* renamed from: c  reason: collision with root package name */
    public final int f6666c;

    /* renamed from: d  reason: collision with root package name */
    public final AtomicReferenceArray f6667d;

    static {
        Class<n> cls = n.class;
        f6662e = AtomicReferenceFieldUpdater.newUpdater(cls, Object.class, "_next");
        f6663f = AtomicLongFieldUpdater.newUpdater(cls, "_state");
    }

    public n(int i2, boolean z2) {
        this.f6664a = i2;
        this.f6665b = z2;
        int i3 = i2 - 1;
        this.f6666c = i3;
        this.f6667d = new AtomicReferenceArray(i2);
        if (i3 > 1073741823) {
            throw new IllegalStateException("Check failed.".toString());
        } else if ((i2 & i3) != 0) {
            throw new IllegalStateException("Check failed.".toString());
        }
    }

    public final int a(Object obj) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f6663f;
            long j2 = atomicLongFieldUpdater.get(this);
            if ((3458764513820540928L & j2) == 0) {
                int i2 = (int) (1073741823 & j2);
                int i3 = (int) ((1152921503533105152L & j2) >> 30);
                int i4 = this.f6666c;
                if (((i3 + 2) & i4) == (i2 & i4)) {
                    return 1;
                }
                boolean z2 = this.f6665b;
                AtomicReferenceArray atomicReferenceArray = this.f6667d;
                if (z2 || atomicReferenceArray.get(i3 & i4) == null) {
                    if (f6663f.compareAndSet(this, j2, (-1152921503533105153L & j2) | (((long) ((i3 + 1) & 1073741823)) << 30))) {
                        atomicReferenceArray.set(i3 & i4, obj);
                        n nVar = this;
                        while ((atomicLongFieldUpdater.get(nVar) & 1152921504606846976L) != 0) {
                            nVar = nVar.c();
                            AtomicReferenceArray atomicReferenceArray2 = nVar.f6667d;
                            int i5 = nVar.f6666c & i3;
                            Object obj2 = atomicReferenceArray2.get(i5);
                            if (!(obj2 instanceof m) || ((m) obj2).f6661a != i3) {
                                nVar = null;
                                continue;
                            } else {
                                atomicReferenceArray2.set(i5, obj);
                                continue;
                            }
                            if (nVar == null) {
                                return 0;
                            }
                        }
                        return 0;
                    }
                } else {
                    int i6 = this.f6664a;
                    if (i6 < 1024 || ((i3 - i2) & 1073741823) > (i6 >> 1)) {
                        return 1;
                    }
                }
            } else if ((2305843009213693952L & j2) != 0) {
                return 2;
            } else {
                return 1;
            }
        }
        return 1;
    }

    public final boolean b() {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j2;
        do {
            atomicLongFieldUpdater = f6663f;
            j2 = atomicLongFieldUpdater.get(this);
            if ((j2 & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j2) != 0) {
                return false;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j2, 2305843009213693952L | j2));
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:0:0x0000 A[LOOP_START, MTH_ENTER_BLOCK] */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x006a A[LOOP:3: B:16:0x006a->B:19:0x0076, LOOP_START] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final r1.n c() {
        /*
            r10 = this;
        L_0x0000:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r6 = f6663f
            long r2 = r6.get(r10)
            r0 = 1152921504606846976(0x1000000000000000, double:1.2882297539194267E-231)
            long r4 = r2 & r0
            r7 = 0
            int r4 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r4 == 0) goto L_0x0011
            goto L_0x001d
        L_0x0011:
            long r7 = r2 | r0
            r0 = r6
            r1 = r10
            r4 = r7
            boolean r0 = r0.compareAndSet(r1, r2, r4)
            if (r0 == 0) goto L_0x0000
            r2 = r7
        L_0x001d:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = f6662e
            java.lang.Object r1 = r0.get(r10)
            r1.n r1 = (r1.n) r1
            if (r1 == 0) goto L_0x0028
            return r1
        L_0x0028:
            r1.n r1 = new r1.n
            int r4 = r10.f6664a
            int r4 = r4 * 2
            boolean r5 = r10.f6665b
            r1.<init>(r4, r5)
            r4 = 1073741823(0x3fffffff, double:5.304989472E-315)
            long r4 = r4 & r2
            int r4 = (int) r4
            r7 = 1152921503533105152(0xfffffffc0000000, double:1.2882296003504729E-231)
            long r7 = r7 & r2
            r5 = 30
            long r7 = r7 >> r5
            int r5 = (int) r7
        L_0x0042:
            int r7 = r10.f6666c
            r8 = r4 & r7
            r7 = r7 & r5
            if (r8 == r7) goto L_0x0061
            java.util.concurrent.atomic.AtomicReferenceArray r7 = r10.f6667d
            java.lang.Object r7 = r7.get(r8)
            if (r7 != 0) goto L_0x0056
            r1.m r7 = new r1.m
            r7.<init>(r4)
        L_0x0056:
            java.util.concurrent.atomic.AtomicReferenceArray r8 = r1.f6667d
            int r9 = r1.f6666c
            r9 = r9 & r4
            r8.set(r9, r7)
            int r4 = r4 + 1
            goto L_0x0042
        L_0x0061:
            r4 = -1152921504606846977(0xefffffffffffffff, double:-3.1050361846014175E231)
            long r4 = r4 & r2
            r6.set(r1, r4)
        L_0x006a:
            r4 = 0
            boolean r4 = r0.compareAndSet(r10, r4, r1)
            if (r4 == 0) goto L_0x0072
            goto L_0x001d
        L_0x0072:
            java.lang.Object r4 = r0.get(r10)
            if (r4 == 0) goto L_0x006a
            goto L_0x001d
        */
        throw new UnsupportedOperationException("Method not decompiled: r1.n.c():r1.n");
    }

    public final Object d() {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f6663f;
            long j2 = atomicLongFieldUpdater.get(this);
            if ((j2 & 1152921504606846976L) != 0) {
                return g;
            }
            int i2 = (int) (j2 & 1073741823);
            int i3 = this.f6666c;
            int i4 = i2 & i3;
            if ((((int) ((1152921503533105152L & j2) >> 30)) & i3) == i4) {
                return null;
            }
            AtomicReferenceArray atomicReferenceArray = this.f6667d;
            Object obj = atomicReferenceArray.get(i4);
            boolean z2 = this.f6665b;
            if (obj == null) {
                if (z2) {
                    return null;
                }
            } else if (obj instanceof m) {
                return null;
            } else {
                long j3 = (long) ((i2 + 1) & 1073741823);
                Object obj2 = obj;
                boolean z3 = z2;
                if (atomicLongFieldUpdater.compareAndSet(this, j2, (j2 & -1073741824) | j3)) {
                    atomicReferenceArray.set(i4, (Object) null);
                    return obj2;
                } else if (z3) {
                    n nVar = this;
                    while (true) {
                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f6663f;
                        long j4 = atomicLongFieldUpdater2.get(nVar);
                        int i5 = (int) (j4 & 1073741823);
                        if ((j4 & 1152921504606846976L) != 0) {
                            nVar = nVar.c();
                        } else {
                            if (atomicLongFieldUpdater2.compareAndSet(nVar, j4, (j4 & -1073741824) | j3)) {
                                nVar.f6667d.set(nVar.f6666c & i5, (Object) null);
                                nVar = null;
                            } else {
                                continue;
                            }
                        }
                        if (nVar == null) {
                            return obj2;
                        }
                    }
                }
            }
        }
    }
}
