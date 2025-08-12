package m1;

import J0.a;
import T0.c;
import W0.h;
import W0.i;
import e1.l;
import e1.p;
import f1.g;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import r1.k;
import r1.q;
import t0.C0402G;

public class a0 implements S, C0531k, f0 {

    /* renamed from: c  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f6406c;

    /* renamed from: d  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f6407d;
    private volatile Object _parentHandle;
    private volatile Object _state;

    static {
        Class<a0> cls = a0.class;
        Class<Object> cls2 = Object.class;
        f6406c = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "_state");
        f6407d = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "_parentHandle");
    }

    public a0(boolean z2) {
        E e2;
        if (z2) {
            e2 = C0541v.f6451j;
        } else {
            e2 = C0541v.f6450i;
        }
        this._state = e2;
    }

    public static C0530j N(k kVar) {
        while (kVar.n()) {
            k i2 = kVar.i();
            if (i2 == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = k.f6658d;
                Object obj = atomicReferenceFieldUpdater.get(kVar);
                while (true) {
                    kVar = (k) obj;
                    if (!kVar.n()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(kVar);
                }
            } else {
                kVar = i2;
            }
        }
        while (true) {
            kVar = kVar.m();
            if (!kVar.n()) {
                if (kVar instanceof C0530j) {
                    return (C0530j) kVar;
                }
                if (kVar instanceof c0) {
                    return null;
                }
            }
        }
    }

    public static String S(Object obj) {
        if (obj instanceof Y) {
            Y y2 = (Y) obj;
            if (y2.c()) {
                return "Cancelling";
            }
            if (y2.d()) {
                return "Completing";
            }
            return "Active";
        } else if (obj instanceof N) {
            if (((N) obj).isActive()) {
                return "Active";
            }
            return "New";
        } else if (obj instanceof C0533m) {
            return "Cancelled";
        } else {
            return "Completed";
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v0, resolved type: java.lang.Throwable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v7, resolved type: java.lang.Throwable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v5, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v2, resolved type: java.lang.Throwable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v11, resolved type: java.lang.Throwable} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00c5 A[LOOP:2: B:53:0x00c5->B:56:0x00d0, LOOP_START] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object A(m1.Y r9, java.lang.Object r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof m1.C0533m
            r1 = 0
            if (r0 == 0) goto L_0x0009
            r0 = r10
            m1.m r0 = (m1.C0533m) r0
            goto L_0x000a
        L_0x0009:
            r0 = r1
        L_0x000a:
            if (r0 == 0) goto L_0x000f
            java.lang.Throwable r0 = r0.f6430a
            goto L_0x0010
        L_0x000f:
            r0 = r1
        L_0x0010:
            monitor-enter(r9)
            r9.c()     // Catch:{ all -> 0x00d6 }
            java.util.ArrayList r2 = r9.e(r0)     // Catch:{ all -> 0x00d6 }
            boolean r3 = r2.isEmpty()     // Catch:{ all -> 0x00d6 }
            r4 = 1
            r5 = 0
            if (r3 == 0) goto L_0x0031
            boolean r3 = r9.c()     // Catch:{ all -> 0x00d6 }
            if (r3 == 0) goto L_0x0053
            m1.T r3 = new m1.T     // Catch:{ all -> 0x00d6 }
            java.lang.String r6 = r8.w()     // Catch:{ all -> 0x00d6 }
            r3.<init>(r6, r1, r8)     // Catch:{ all -> 0x00d6 }
            r1 = r3
            goto L_0x0053
        L_0x0031:
            java.util.Iterator r3 = r2.iterator()     // Catch:{ all -> 0x00d6 }
        L_0x0035:
            boolean r6 = r3.hasNext()     // Catch:{ all -> 0x00d6 }
            if (r6 == 0) goto L_0x0048
            java.lang.Object r6 = r3.next()     // Catch:{ all -> 0x00d6 }
            r7 = r6
            java.lang.Throwable r7 = (java.lang.Throwable) r7     // Catch:{ all -> 0x00d6 }
            boolean r7 = r7 instanceof java.util.concurrent.CancellationException     // Catch:{ all -> 0x00d6 }
            r7 = r7 ^ r4
            if (r7 == 0) goto L_0x0035
            r1 = r6
        L_0x0048:
            java.lang.Throwable r1 = (java.lang.Throwable) r1     // Catch:{ all -> 0x00d6 }
            if (r1 == 0) goto L_0x004d
            goto L_0x0053
        L_0x004d:
            java.lang.Object r1 = r2.get(r5)     // Catch:{ all -> 0x00d6 }
            java.lang.Throwable r1 = (java.lang.Throwable) r1     // Catch:{ all -> 0x00d6 }
        L_0x0053:
            if (r1 == 0) goto L_0x008b
            int r3 = r2.size()     // Catch:{ all -> 0x00d6 }
            if (r3 > r4) goto L_0x005c
            goto L_0x008b
        L_0x005c:
            int r3 = r2.size()     // Catch:{ all -> 0x00d6 }
            java.util.IdentityHashMap r6 = new java.util.IdentityHashMap     // Catch:{ all -> 0x00d6 }
            r6.<init>(r3)     // Catch:{ all -> 0x00d6 }
            java.util.Set r3 = java.util.Collections.newSetFromMap(r6)     // Catch:{ all -> 0x00d6 }
            java.util.Iterator r2 = r2.iterator()     // Catch:{ all -> 0x00d6 }
        L_0x006d:
            boolean r6 = r2.hasNext()     // Catch:{ all -> 0x00d6 }
            if (r6 == 0) goto L_0x008b
            java.lang.Object r6 = r2.next()     // Catch:{ all -> 0x00d6 }
            java.lang.Throwable r6 = (java.lang.Throwable) r6     // Catch:{ all -> 0x00d6 }
            if (r6 == r1) goto L_0x006d
            if (r6 == r1) goto L_0x006d
            boolean r7 = r6 instanceof java.util.concurrent.CancellationException     // Catch:{ all -> 0x00d6 }
            if (r7 != 0) goto L_0x006d
            boolean r7 = r3.add(r6)     // Catch:{ all -> 0x00d6 }
            if (r7 == 0) goto L_0x006d
            C0.f.b(r1, r6)     // Catch:{ all -> 0x00d6 }
            goto L_0x006d
        L_0x008b:
            monitor-exit(r9)
            if (r1 != 0) goto L_0x008f
            goto L_0x0097
        L_0x008f:
            if (r1 != r0) goto L_0x0092
            goto L_0x0097
        L_0x0092:
            m1.m r10 = new m1.m
            r10.<init>(r1, r5)
        L_0x0097:
            if (r1 == 0) goto L_0x00b2
            boolean r0 = r8.v(r1)
            if (r0 != 0) goto L_0x00a5
            boolean r0 = r8.F(r1)
            if (r0 == 0) goto L_0x00b2
        L_0x00a5:
            java.lang.String r0 = "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally"
            f1.g.c(r10, r0)
            r0 = r10
            m1.m r0 = (m1.C0533m) r0
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r1 = m1.C0533m.f6429b
            r1.compareAndSet(r0, r5, r4)
        L_0x00b2:
            r8.P(r10)
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = f6406c
            boolean r1 = r10 instanceof m1.N
            if (r1 == 0) goto L_0x00c4
            m1.O r1 = new m1.O
            r2 = r10
            m1.N r2 = (m1.N) r2
            r1.<init>(r2)
            goto L_0x00c5
        L_0x00c4:
            r1 = r10
        L_0x00c5:
            boolean r2 = r0.compareAndSet(r8, r9, r1)
            if (r2 == 0) goto L_0x00cc
            goto L_0x00d2
        L_0x00cc:
            java.lang.Object r2 = r0.get(r8)
            if (r2 == r9) goto L_0x00c5
        L_0x00d2:
            r8.y(r9, r10)
            return r10
        L_0x00d6:
            r10 = move-exception
            monitor-exit(r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: m1.a0.A(m1.Y, java.lang.Object):java.lang.Object");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v4, resolved type: java.lang.Throwable} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v5, resolved type: java.util.concurrent.CancellationException} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.util.concurrent.CancellationException B() {
        /*
            r4 = this;
            java.lang.Object r0 = r4.E()
            boolean r1 = r0 instanceof m1.Y
            r2 = 0
            java.lang.String r3 = "Job is still new or active: "
            if (r1 == 0) goto L_0x004c
            m1.Y r0 = (m1.Y) r0
            java.lang.Throwable r0 = r0.b()
            if (r0 == 0) goto L_0x0036
            java.lang.Class r1 = r4.getClass()
            java.lang.String r1 = r1.getSimpleName()
            java.lang.String r3 = " is cancelling"
            java.lang.String r1 = r1.concat(r3)
            boolean r3 = r0 instanceof java.util.concurrent.CancellationException
            if (r3 == 0) goto L_0x0028
            r2 = r0
            java.util.concurrent.CancellationException r2 = (java.util.concurrent.CancellationException) r2
        L_0x0028:
            if (r2 != 0) goto L_0x0080
            m1.T r2 = new m1.T
            if (r1 != 0) goto L_0x0032
            java.lang.String r1 = r4.w()
        L_0x0032:
            r2.<init>(r1, r0, r4)
            goto L_0x0080
        L_0x0036:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r3)
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x004c:
            boolean r1 = r0 instanceof m1.N
            if (r1 != 0) goto L_0x0081
            boolean r1 = r0 instanceof m1.C0533m
            if (r1 == 0) goto L_0x006c
            m1.m r0 = (m1.C0533m) r0
            java.lang.Throwable r0 = r0.f6430a
            boolean r1 = r0 instanceof java.util.concurrent.CancellationException
            if (r1 == 0) goto L_0x005f
            r2 = r0
            java.util.concurrent.CancellationException r2 = (java.util.concurrent.CancellationException) r2
        L_0x005f:
            if (r2 != 0) goto L_0x0080
            m1.T r1 = new m1.T
            java.lang.String r2 = r4.w()
            r1.<init>(r2, r0, r4)
            r2 = r1
            goto L_0x0080
        L_0x006c:
            m1.T r0 = new m1.T
            java.lang.Class r1 = r4.getClass()
            java.lang.String r1 = r1.getSimpleName()
            java.lang.String r3 = " has completed normally"
            java.lang.String r1 = r1.concat(r3)
            r0.<init>(r1, r2, r4)
            r2 = r0
        L_0x0080:
            return r2
        L_0x0081:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r3)
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: m1.a0.B():java.util.concurrent.CancellationException");
    }

    public boolean C() {
        return true;
    }

    /* JADX WARNING: type inference failed for: r0v5, types: [m1.c0, r1.k] */
    public final c0 D(N n) {
        c0 g = n.g();
        if (g != null) {
            return g;
        }
        if (n instanceof E) {
            return new k();
        }
        if (n instanceof W) {
            R((W) n);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + n).toString());
    }

    public final Object E() {
        while (true) {
            Object obj = f6406c.get(this);
            if (!(obj instanceof q)) {
                return obj;
            }
            ((q) obj).a(this);
        }
    }

    public boolean F(Throwable th) {
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x004f A[ADDED_TO_REGION, LOOP:0: B:5:0x000c->B:24:0x004f, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0052 A[EDGE_INSN: B:28:0x0052->B:25:0x0052 ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void H(m1.S r9) {
        /*
            r8 = this;
            m1.d0 r0 = m1.d0.f6412c
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = f6407d
            if (r9 != 0) goto L_0x000a
            r1.set(r8, r0)
            return
        L_0x000a:
            m1.a0 r9 = (m1.a0) r9
        L_0x000c:
            java.lang.Object r2 = r9.E()
            boolean r3 = r2 instanceof m1.E
            r4 = 1
            r5 = 0
            r6 = -1
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r7 = f6406c
            if (r3 == 0) goto L_0x0036
            r3 = r2
            m1.E r3 = (m1.E) r3
            boolean r3 = r3.f6375c
            if (r3 == 0) goto L_0x0021
            goto L_0x004d
        L_0x0021:
            m1.E r3 = m1.C0541v.f6451j
        L_0x0023:
            boolean r5 = r7.compareAndSet(r9, r2, r3)
            if (r5 == 0) goto L_0x002e
        L_0x0029:
            r9.Q()
            r5 = r4
            goto L_0x004d
        L_0x002e:
            java.lang.Object r5 = r7.get(r9)
            if (r5 == r2) goto L_0x0023
        L_0x0034:
            r5 = r6
            goto L_0x004d
        L_0x0036:
            boolean r3 = r2 instanceof m1.M
            if (r3 == 0) goto L_0x004d
            r3 = r2
            m1.M r3 = (m1.M) r3
            m1.c0 r3 = r3.f6386c
        L_0x003f:
            boolean r5 = r7.compareAndSet(r9, r2, r3)
            if (r5 == 0) goto L_0x0046
            goto L_0x0029
        L_0x0046:
            java.lang.Object r5 = r7.get(r9)
            if (r5 == r2) goto L_0x003f
            goto L_0x0034
        L_0x004d:
            if (r5 == 0) goto L_0x0052
            if (r5 == r4) goto L_0x0052
            goto L_0x000c
        L_0x0052:
            m1.j r2 = new m1.j
            r2.<init>(r8)
            r3 = 2
            m1.D r9 = m1.C0541v.k(r9, r4, r2, r3)
            m1.i r9 = (m1.C0529i) r9
            r1.set(r8, r9)
            java.lang.Object r2 = r8.E()
            boolean r2 = r2 instanceof m1.N
            r2 = r2 ^ r4
            if (r2 == 0) goto L_0x0070
            r9.b()
            r1.set(r8, r0)
        L_0x0070:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: m1.a0.H(m1.S):void");
    }

    /* JADX WARNING: type inference failed for: r2v7, types: [m1.c0, r1.k] */
    public final D I(boolean z2, boolean z3, l lVar) {
        W w2;
        C0533m mVar;
        Throwable th;
        M m2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        W w3;
        Throwable th2 = null;
        if (z2) {
            if (lVar instanceof U) {
                w2 = (U) lVar;
            } else {
                w2 = null;
            }
            if (w2 == null) {
                w2 = new P(lVar);
            }
        } else {
            if (lVar instanceof W) {
                w3 = (W) lVar;
            } else {
                w3 = null;
            }
            if (w2 == null) {
                w2 = new Q(lVar);
            }
        }
        w2.g = this;
        while (true) {
            Object E2 = E();
            if (E2 instanceof E) {
                E e2 = (E) E2;
                if (!e2.f6375c) {
                    ? kVar = new k();
                    if (e2.f6375c) {
                        m2 = kVar;
                    } else {
                        m2 = new M(kVar);
                    }
                    do {
                        atomicReferenceFieldUpdater = f6406c;
                        if (atomicReferenceFieldUpdater.compareAndSet(this, e2, m2)) {
                            break;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == e2);
                } else {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f6406c;
                    while (!atomicReferenceFieldUpdater2.compareAndSet(this, E2, w2)) {
                        if (atomicReferenceFieldUpdater2.get(this) != E2) {
                        }
                    }
                    return w2;
                }
            } else if (E2 instanceof N) {
                c0 g = ((N) E2).g();
                if (g == null) {
                    g.c(E2, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    R((W) E2);
                } else {
                    D d2 = d0.f6412c;
                    if (!z2 || !(E2 instanceof Y)) {
                        th = null;
                    } else {
                        synchronized (E2) {
                            try {
                                th = ((Y) E2).b();
                                if (th != null) {
                                    if ((lVar instanceof C0530j) && !((Y) E2).d()) {
                                    }
                                }
                                if (q((N) E2, g, w2)) {
                                    if (th == null) {
                                        return w2;
                                    }
                                    d2 = w2;
                                }
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        }
                    }
                    if (th != null) {
                        if (z3) {
                            lVar.f(th);
                        }
                        return d2;
                    } else if (q((N) E2, g, w2)) {
                        return w2;
                    }
                }
            } else {
                if (z3) {
                    if (E2 instanceof C0533m) {
                        mVar = (C0533m) E2;
                    } else {
                        mVar = null;
                    }
                    if (mVar != null) {
                        th2 = mVar.f6430a;
                    }
                    lVar.f(th2);
                }
                return d0.f6412c;
            }
        }
    }

    public final boolean J() {
        Object E2 = E();
        if ((E2 instanceof C0533m) || ((E2 instanceof Y) && ((Y) E2).c())) {
            return true;
        }
        return false;
    }

    public boolean K() {
        return false;
    }

    public final Object L(Object obj) {
        Object T2;
        C0533m mVar;
        do {
            T2 = T(E(), obj);
            if (T2 == C0541v.f6446d) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                Throwable th = null;
                if (obj instanceof C0533m) {
                    mVar = (C0533m) obj;
                } else {
                    mVar = null;
                }
                if (mVar != null) {
                    th = mVar.f6430a;
                }
                throw new IllegalStateException(str, th);
            }
        } while (T2 == C0541v.f6448f);
        return T2;
    }

    public String M() {
        return getClass().getSimpleName();
    }

    /* JADX WARNING: type inference failed for: r1v4, types: [java.lang.RuntimeException] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void O(m1.c0 r7, java.lang.Throwable r8) {
        /*
            r6 = this;
            java.lang.Object r0 = r7.l()
            java.lang.String r1 = "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }"
            f1.g.c(r0, r1)
            r1.k r0 = (r1.k) r0
            r1 = 0
        L_0x000c:
            boolean r2 = f1.g.a(r0, r7)
            if (r2 != 0) goto L_0x0044
            boolean r2 = r0 instanceof m1.U
            if (r2 == 0) goto L_0x003f
            r2 = r0
            m1.W r2 = (m1.W) r2
            r2.p(r8)     // Catch:{ all -> 0x001d }
            goto L_0x003f
        L_0x001d:
            r3 = move-exception
            if (r1 == 0) goto L_0x0024
            C0.f.b(r1, r3)
            goto L_0x003f
        L_0x0024:
            T0.c r1 = new T0.c
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Exception in completion handler "
            r4.<init>(r5)
            r4.append(r2)
            java.lang.String r2 = " for "
            r4.append(r2)
            r4.append(r6)
            java.lang.String r2 = r4.toString()
            r1.<init>(r2, r3)
        L_0x003f:
            r1.k r0 = r0.m()
            goto L_0x000c
        L_0x0044:
            if (r1 == 0) goto L_0x0049
            r6.G(r1)
        L_0x0049:
            r6.v(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: m1.a0.O(m1.c0, java.lang.Throwable):void");
    }

    public final void R(W w2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        k kVar = new k();
        w2.getClass();
        k.f6658d.lazySet(kVar, w2);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = k.f6657c;
        atomicReferenceFieldUpdater2.lazySet(kVar, w2);
        loop0:
        while (true) {
            if (w2.l() != w2) {
                break;
            }
            while (true) {
                if (atomicReferenceFieldUpdater2.compareAndSet(w2, w2, kVar)) {
                    kVar.k(w2);
                    break loop0;
                } else if (atomicReferenceFieldUpdater2.get(w2) != w2) {
                }
            }
        }
        k m2 = w2.m();
        do {
            atomicReferenceFieldUpdater = f6406c;
            if (atomicReferenceFieldUpdater.compareAndSet(this, w2, m2) || atomicReferenceFieldUpdater.get(this) != w2) {
            }
            atomicReferenceFieldUpdater = f6406c;
            return;
        } while (atomicReferenceFieldUpdater.get(this) != w2);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:63:0x00a5, code lost:
        if (r5 == null) goto L_0x00aa;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x00a7, code lost:
        O(r0, r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x00ac, code lost:
        if ((r7 instanceof m1.C0530j) == false) goto L_0x00b2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x00ae, code lost:
        r0 = (m1.C0530j) r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x00b2, code lost:
        r0 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x00b3, code lost:
        if (r0 != null) goto L_0x00c0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x00b5, code lost:
        r7 = r7.g();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x00b9, code lost:
        if (r7 == null) goto L_0x00c1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x00bb, code lost:
        r2 = N(r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x00c0, code lost:
        r2 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x00c1, code lost:
        if (r2 == null) goto L_0x00dc;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x00d1, code lost:
        if (m1.C0541v.k(r2.f6420i, false, new m1.X(r6, r1, r2, r8), 1) == m1.d0.f6412c) goto L_0x00d6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x00d6, code lost:
        r2 = N(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x00da, code lost:
        if (r2 != null) goto L_0x00c3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:?, code lost:
        return A(r1, r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:?, code lost:
        return m1.C0541v.f6447e;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object T(java.lang.Object r7, java.lang.Object r8) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof m1.N
            if (r0 != 0) goto L_0x0007
            J0.a r7 = m1.C0541v.f6446d
            return r7
        L_0x0007:
            boolean r0 = r7 instanceof m1.E
            if (r0 != 0) goto L_0x000f
            boolean r0 = r7 instanceof m1.W
            if (r0 == 0) goto L_0x0041
        L_0x000f:
            boolean r0 = r7 instanceof m1.C0530j
            if (r0 != 0) goto L_0x0041
            boolean r0 = r8 instanceof m1.C0533m
            if (r0 != 0) goto L_0x0041
            r0 = r7
            m1.N r0 = (m1.N) r0
            boolean r7 = r8 instanceof m1.N
            if (r7 == 0) goto L_0x0028
            m1.O r7 = new m1.O
            r1 = r8
            m1.N r1 = (m1.N) r1
            r7.<init>(r1)
            r1 = r7
            goto L_0x0029
        L_0x0028:
            r1 = r8
        L_0x0029:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r7 = f6406c
            boolean r2 = r7.compareAndSet(r6, r0, r1)
            if (r2 == 0) goto L_0x0038
            r6.P(r8)
            r6.y(r0, r8)
            return r8
        L_0x0038:
            java.lang.Object r7 = r7.get(r6)
            if (r7 == r0) goto L_0x0029
            J0.a r7 = m1.C0541v.f6448f
            return r7
        L_0x0041:
            m1.N r7 = (m1.N) r7
            m1.c0 r0 = r6.D(r7)
            if (r0 != 0) goto L_0x004d
            J0.a r7 = m1.C0541v.f6448f
            goto L_0x00e0
        L_0x004d:
            boolean r1 = r7 instanceof m1.Y
            r2 = 0
            if (r1 == 0) goto L_0x0056
            r1 = r7
            m1.Y r1 = (m1.Y) r1
            goto L_0x0057
        L_0x0056:
            r1 = r2
        L_0x0057:
            if (r1 != 0) goto L_0x005e
            m1.Y r1 = new m1.Y
            r1.<init>(r0, r2)
        L_0x005e:
            monitor-enter(r1)
            boolean r3 = r1.d()     // Catch:{ all -> 0x0085 }
            if (r3 == 0) goto L_0x006a
            J0.a r7 = m1.C0541v.f6446d     // Catch:{ all -> 0x0085 }
            monitor-exit(r1)
            goto L_0x00e0
        L_0x006a:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r3 = m1.Y.f6398d     // Catch:{ all -> 0x0085 }
            r4 = 1
            r3.set(r1, r4)     // Catch:{ all -> 0x0085 }
            if (r1 == r7) goto L_0x0087
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r3 = f6406c     // Catch:{ all -> 0x0085 }
        L_0x0074:
            boolean r5 = r3.compareAndSet(r6, r7, r1)     // Catch:{ all -> 0x0085 }
            if (r5 == 0) goto L_0x007b
            goto L_0x0087
        L_0x007b:
            java.lang.Object r5 = r3.get(r6)     // Catch:{ all -> 0x0085 }
            if (r5 == r7) goto L_0x0074
            J0.a r7 = m1.C0541v.f6448f     // Catch:{ all -> 0x0085 }
            monitor-exit(r1)
            goto L_0x00e0
        L_0x0085:
            r7 = move-exception
            goto L_0x00e1
        L_0x0087:
            boolean r3 = r1.c()     // Catch:{ all -> 0x0085 }
            boolean r5 = r8 instanceof m1.C0533m     // Catch:{ all -> 0x0085 }
            if (r5 == 0) goto L_0x0093
            r5 = r8
            m1.m r5 = (m1.C0533m) r5     // Catch:{ all -> 0x0085 }
            goto L_0x0094
        L_0x0093:
            r5 = r2
        L_0x0094:
            if (r5 == 0) goto L_0x009b
            java.lang.Throwable r5 = r5.f6430a     // Catch:{ all -> 0x0085 }
            r1.a(r5)     // Catch:{ all -> 0x0085 }
        L_0x009b:
            java.lang.Throwable r5 = r1.b()     // Catch:{ all -> 0x0085 }
            r3 = r3 ^ r4
            if (r3 == 0) goto L_0x00a3
            goto L_0x00a4
        L_0x00a3:
            r5 = r2
        L_0x00a4:
            monitor-exit(r1)
            if (r5 == 0) goto L_0x00aa
            r6.O(r0, r5)
        L_0x00aa:
            boolean r0 = r7 instanceof m1.C0530j
            if (r0 == 0) goto L_0x00b2
            r0 = r7
            m1.j r0 = (m1.C0530j) r0
            goto L_0x00b3
        L_0x00b2:
            r0 = r2
        L_0x00b3:
            if (r0 != 0) goto L_0x00c0
            m1.c0 r7 = r7.g()
            if (r7 == 0) goto L_0x00c1
            m1.j r2 = N(r7)
            goto L_0x00c1
        L_0x00c0:
            r2 = r0
        L_0x00c1:
            if (r2 == 0) goto L_0x00dc
        L_0x00c3:
            m1.X r7 = new m1.X
            r7.<init>(r6, r1, r2, r8)
            m1.k r0 = r2.f6420i
            r3 = 0
            m1.D r7 = m1.C0541v.k(r0, r3, r7, r4)
            m1.d0 r0 = m1.d0.f6412c
            if (r7 == r0) goto L_0x00d6
            J0.a r7 = m1.C0541v.f6447e
            goto L_0x00e0
        L_0x00d6:
            m1.j r2 = N(r2)
            if (r2 != 0) goto L_0x00c3
        L_0x00dc:
            java.lang.Object r7 = r6.A(r1, r8)
        L_0x00e0:
            return r7
        L_0x00e1:
            monitor-exit(r1)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: m1.a0.T(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public void a(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new T(w(), (Throwable) null, this);
        }
        u(cancellationException);
    }

    public final W0.g e(h hVar) {
        return C0402G.n(this, hVar);
    }

    public final Object f(Object obj, p pVar) {
        return pVar.e(obj, this);
    }

    public final h getKey() {
        return C0538s.f6442d;
    }

    public boolean isActive() {
        Object E2 = E();
        if (!(E2 instanceof N) || !((N) E2).isActive()) {
            return false;
        }
        return true;
    }

    public final i j(h hVar) {
        return C0402G.u(this, hVar);
    }

    public final i l(i iVar) {
        return C0402G.w(this, iVar);
    }

    public final boolean q(N n, c0 c0Var, W w2) {
        boolean z2;
        Z z3 = new Z(w2, this, n);
        do {
            k i2 = c0Var.i();
            if (i2 == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = k.f6658d;
                Object obj = atomicReferenceFieldUpdater.get(c0Var);
                while (true) {
                    i2 = (k) obj;
                    if (!i2.n()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(i2);
                }
            }
            k.f6658d.lazySet(w2, i2);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = k.f6657c;
            atomicReferenceFieldUpdater2.lazySet(w2, c0Var);
            z3.f6402c = c0Var;
            while (true) {
                if (!atomicReferenceFieldUpdater2.compareAndSet(i2, c0Var, z3)) {
                    if (atomicReferenceFieldUpdater2.get(i2) != c0Var) {
                        z2 = false;
                        break;
                    }
                } else if (z3.a(i2) == null) {
                    z2 = true;
                } else {
                    z2 = true;
                }
            }
            if (z2) {
                return true;
            }
        } while (!z2);
        return false;
    }

    public void s(Object obj) {
        r(obj);
    }

    public final boolean t(Object obj) {
        a aVar;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        a aVar2 = C0541v.f6446d;
        if (this instanceof V) {
            while (true) {
                Object E2 = E();
                if ((E2 instanceof N) && (!(E2 instanceof Y) || !((Y) E2).d())) {
                    aVar2 = T(E2, new C0533m(z(obj), false));
                    if (aVar2 != C0541v.f6448f) {
                        break;
                    }
                } else {
                    aVar2 = C0541v.f6446d;
                }
            }
            aVar2 = C0541v.f6446d;
            if (aVar2 == C0541v.f6447e) {
                return true;
            }
        }
        if (aVar2 == C0541v.f6446d) {
            Throwable th = null;
            Throwable th2 = null;
            loop1:
            while (true) {
                Object E3 = E();
                if (!(E3 instanceof Y)) {
                    if (!(E3 instanceof N)) {
                        aVar = C0541v.g;
                        break;
                    }
                    if (th2 == null) {
                        th2 = z(obj);
                    }
                    N n = (N) E3;
                    if (n.isActive()) {
                        c0 D2 = D(n);
                        if (D2 == null) {
                            continue;
                        } else {
                            Y y2 = new Y(D2, th2);
                            do {
                                atomicReferenceFieldUpdater = f6406c;
                                if (atomicReferenceFieldUpdater.compareAndSet(this, n, y2)) {
                                    O(D2, th2);
                                    break loop1;
                                }
                            } while (atomicReferenceFieldUpdater.get(this) == n);
                        }
                    } else {
                        Object T2 = T(E3, new C0533m(th2, false));
                        if (T2 == C0541v.f6446d) {
                            throw new IllegalStateException(("Cannot happen in " + E3).toString());
                        } else if (T2 != C0541v.f6448f) {
                            aVar2 = T2;
                            break;
                        }
                    }
                } else {
                    synchronized (E3) {
                        try {
                            Y y3 = (Y) E3;
                            y3.getClass();
                            if (Y.g.get(y3) == C0541v.f6449h) {
                                aVar = C0541v.g;
                            } else {
                                boolean c3 = ((Y) E3).c();
                                if (th2 == null) {
                                    th2 = z(obj);
                                }
                                ((Y) E3).a(th2);
                                Throwable b3 = ((Y) E3).b();
                                if (!c3) {
                                    th = b3;
                                }
                                if (th != null) {
                                    O(((Y) E3).f6400c, th);
                                }
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                }
            }
            aVar = C0541v.f6446d;
            aVar2 = aVar;
        }
        if (!(aVar2 == C0541v.f6446d || aVar2 == C0541v.f6447e)) {
            if (aVar2 == C0541v.g) {
                return false;
            }
            r(aVar2);
        }
        return true;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(M() + '{' + S(E()) + '}');
        sb.append('@');
        sb.append(C0541v.h(this));
        return sb.toString();
    }

    public void u(CancellationException cancellationException) {
        t(cancellationException);
    }

    public final boolean v(Throwable th) {
        if (K()) {
            return true;
        }
        boolean z2 = th instanceof CancellationException;
        C0529i iVar = (C0529i) f6407d.get(this);
        if (iVar == null || iVar == d0.f6412c) {
            return z2;
        }
        if (iVar.d(th) || z2) {
            return true;
        }
        return false;
    }

    public String w() {
        return "Job was cancelled";
    }

    public boolean x(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        if (!t(th) || !C()) {
            return false;
        }
        return true;
    }

    /* JADX WARNING: type inference failed for: r1v5, types: [java.lang.RuntimeException] */
    /* JADX WARNING: type inference failed for: r0v8, types: [T0.c, java.lang.RuntimeException] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void y(m1.N r8, java.lang.Object r9) {
        /*
            r7 = this;
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = f6407d
            java.lang.Object r1 = r0.get(r7)
            m1.i r1 = (m1.C0529i) r1
            if (r1 == 0) goto L_0x0012
            r1.b()
            m1.d0 r1 = m1.d0.f6412c
            r0.set(r7, r1)
        L_0x0012:
            boolean r0 = r9 instanceof m1.C0533m
            r1 = 0
            if (r0 == 0) goto L_0x001a
            m1.m r9 = (m1.C0533m) r9
            goto L_0x001b
        L_0x001a:
            r9 = r1
        L_0x001b:
            if (r9 == 0) goto L_0x0020
            java.lang.Throwable r9 = r9.f6430a
            goto L_0x0021
        L_0x0020:
            r9 = r1
        L_0x0021:
            boolean r0 = r8 instanceof m1.W
            java.lang.String r2 = " for "
            java.lang.String r3 = "Exception in completion handler "
            if (r0 == 0) goto L_0x004c
            r0 = r8
            m1.W r0 = (m1.W) r0     // Catch:{ all -> 0x0030 }
            r0.p(r9)     // Catch:{ all -> 0x0030 }
            goto L_0x0096
        L_0x0030:
            r9 = move-exception
            T0.c r0 = new T0.c
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r3)
            r1.append(r8)
            r1.append(r2)
            r1.append(r7)
            java.lang.String r8 = r1.toString()
            r0.<init>(r8, r9)
            r7.G(r0)
            goto L_0x0096
        L_0x004c:
            m1.c0 r8 = r8.g()
            if (r8 == 0) goto L_0x0096
            java.lang.Object r0 = r8.l()
            java.lang.String r4 = "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }"
            f1.g.c(r0, r4)
            r1.k r0 = (r1.k) r0
        L_0x005d:
            boolean r4 = f1.g.a(r0, r8)
            if (r4 != 0) goto L_0x0091
            boolean r4 = r0 instanceof m1.W
            if (r4 == 0) goto L_0x008c
            r4 = r0
            m1.W r4 = (m1.W) r4
            r4.p(r9)     // Catch:{ all -> 0x006e }
            goto L_0x008c
        L_0x006e:
            r5 = move-exception
            if (r1 == 0) goto L_0x0075
            C0.f.b(r1, r5)
            goto L_0x008c
        L_0x0075:
            T0.c r1 = new T0.c
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>(r3)
            r6.append(r4)
            r6.append(r2)
            r6.append(r7)
            java.lang.String r4 = r6.toString()
            r1.<init>(r4, r5)
        L_0x008c:
            r1.k r0 = r0.m()
            goto L_0x005d
        L_0x0091:
            if (r1 == 0) goto L_0x0096
            r7.G(r1)
        L_0x0096:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: m1.a0.y(m1.N, java.lang.Object):void");
    }

    public final Throwable z(Object obj) {
        Throwable th;
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        a0 a0Var = (a0) ((f0) obj);
        Object E2 = a0Var.E();
        CancellationException cancellationException = null;
        if (E2 instanceof Y) {
            th = ((Y) E2).b();
        } else if (E2 instanceof C0533m) {
            th = ((C0533m) E2).f6430a;
        } else if (!(E2 instanceof N)) {
            th = null;
        } else {
            throw new IllegalStateException(("Cannot be cancelling child in this state: " + E2).toString());
        }
        if (th instanceof CancellationException) {
            cancellationException = (CancellationException) th;
        }
        if (cancellationException == null) {
            cancellationException = new T("Parent job is ".concat(S(E2)), th, a0Var);
        }
        return cancellationException;
    }

    public void Q() {
    }

    public void G(c cVar) {
        throw cVar;
    }

    public void P(Object obj) {
    }

    public void r(Object obj) {
    }
}
