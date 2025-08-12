package r1;

import C0.f;
import J0.a;
import T0.c;
import W0.i;
import com.google.android.gms.common.api.Api;
import e1.l;
import f1.g;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import m1.C0541v;
import m1.h0;
import n1.b;
import o1.C0550e;

/* renamed from: r1.a  reason: case insensitive filesystem */
public abstract class C0560a {

    /* renamed from: a  reason: collision with root package name */
    public static final a f6634a = new a("NO_DECISION", 3);

    /* renamed from: b  reason: collision with root package name */
    public static final a f6635b = new a("CLOSED", 3);

    /* renamed from: c  reason: collision with root package name */
    public static final a f6636c = new a("UNDEFINED", 3);

    /* renamed from: d  reason: collision with root package name */
    public static final a f6637d = new a("REUSABLE_CLAIMED", 3);

    /* renamed from: e  reason: collision with root package name */
    public static final a f6638e = new a("CONDITION_FALSE", 3);

    /* renamed from: f  reason: collision with root package name */
    public static final a f6639f = new a("NO_THREAD_ELEMENTS", 3);

    public static final void a(l lVar, Object obj, i iVar) {
        c b3 = b(lVar, obj, (c) null);
        if (b3 != null) {
            C0541v.j(iVar, b3);
        }
    }

    /* JADX WARNING: type inference failed for: r4v1, types: [T0.c, java.lang.RuntimeException] */
    public static final c b(l lVar, Object obj, c cVar) {
        try {
            lVar.f(obj);
        } catch (Throwable th) {
            if (cVar == null || cVar.getCause() == th) {
                return new RuntimeException("Exception in undelivered element handler for " + obj, th);
            }
            f.b(cVar, th);
        }
        return cVar;
    }

    public static final Object c(u uVar, long j2) {
        C0550e eVar = C0550e.f6478q;
        while (true) {
            long j3 = uVar.f6672f;
            if (j3 < j2 || uVar.c()) {
                Object obj = C0563d.f6642c.get(uVar);
                a aVar = f6635b;
                if (obj != aVar) {
                    u uVar2 = (u) ((C0563d) obj);
                    if (uVar2 == null) {
                        u uVar3 = (u) eVar.e(Long.valueOf(j3 + 1), uVar);
                        while (true) {
                            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C0563d.f6642c;
                            if (!atomicReferenceFieldUpdater.compareAndSet(uVar, (Object) null, uVar3)) {
                                if (atomicReferenceFieldUpdater.get(uVar) != null) {
                                    break;
                                }
                            } else {
                                if (uVar.c()) {
                                    uVar.d();
                                }
                                uVar = uVar3;
                            }
                        }
                    } else {
                        uVar = uVar2;
                    }
                } else {
                    return aVar;
                }
            } else {
                return uVar;
            }
        }
    }

    public static final u d(Object obj) {
        if (obj != f6635b) {
            g.c(obj, "null cannot be cast to non-null type S of kotlinx.coroutines.internal.SegmentOrClosed");
            return (u) obj;
        }
        throw new IllegalStateException("Does not contain segment".toString());
    }

    public static final void e(i iVar, Throwable th) {
        Throwable th2;
        for (b n : C0565f.f6645a) {
            try {
                n.n(iVar, th);
            } catch (Throwable th3) {
                if (th == th3) {
                    th2 = th;
                } else {
                    th2 = new RuntimeException("Exception while trying to handle coroutine exception", th3);
                    f.b(th2, th);
                }
                Thread currentThread = Thread.currentThread();
                currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th2);
            }
        }
        try {
            f.b(th, new C0566g(iVar));
        } catch (Throwable unused) {
        }
        Thread currentThread2 = Thread.currentThread();
        currentThread2.getUncaughtExceptionHandler().uncaughtException(currentThread2, th);
    }

    public static final boolean f(Object obj) {
        if (obj == f6635b) {
            return true;
        }
        return false;
    }

    public static final Object g(Object obj, Object obj2) {
        if (obj == null) {
            return obj2;
        }
        if (obj instanceof ArrayList) {
            ((ArrayList) obj).add(obj2);
            return obj;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return arrayList;
    }

    public static final void h(i iVar, Object obj) {
        if (obj != f6639f) {
            if (obj instanceof z) {
                z zVar = (z) obj;
                h0[] h0VarArr = zVar.f6681b;
                int length = h0VarArr.length - 1;
                if (length >= 0) {
                    h0 h0Var = h0VarArr[length];
                    g.b((Object) null);
                    Object obj2 = zVar.f6680a[length];
                    throw null;
                }
                return;
            }
            Object f2 = iVar.f((Object) null, x.g);
            g.c(f2, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
            A.a.x(f2);
            throw null;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0096, code lost:
        if (r4.X() != false) goto L_0x0098;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00ac, code lost:
        if (r4.X() != false) goto L_0x00ae;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void i(W0.d r5, java.lang.Object r6, e1.l r7) {
        /*
            boolean r0 = r5 instanceof r1.h
            if (r0 == 0) goto L_0x00bb
            r1.h r5 = (r1.h) r5
            java.lang.Throwable r0 = T0.f.a(r6)
            if (r0 != 0) goto L_0x0016
            if (r7 == 0) goto L_0x0014
            m1.n r0 = new m1.n
            r0.<init>(r6, r7)
            goto L_0x001d
        L_0x0014:
            r0 = r6
            goto L_0x001d
        L_0x0016:
            m1.m r7 = new m1.m
            r1 = 0
            r7.<init>(r0, r1)
            r0 = r7
        L_0x001d:
            m1.r r7 = r5.g
            W0.d r1 = r5.f6648i
            W0.i r2 = r1.g()
            boolean r7 = r7.p(r2)
            r2 = 1
            if (r7 == 0) goto L_0x003b
            r5.f6649j = r0
            r5.f6372f = r2
            W0.i r6 = r1.g()
            m1.r r7 = r5.g
            r7.n(r6, r5)
            goto L_0x00be
        L_0x003b:
            m1.J r7 = m1.i0.a()
            boolean r3 = r7.u()
            if (r3 == 0) goto L_0x004e
            r5.f6649j = r0
            r5.f6372f = r2
            r7.r(r5)
            goto L_0x00be
        L_0x004e:
            r7.t(r2)
            r2 = 0
            W0.i r3 = r1.g()     // Catch:{ all -> 0x0077 }
            m1.s r4 = m1.C0538s.f6442d     // Catch:{ all -> 0x0077 }
            W0.g r3 = r3.e(r4)     // Catch:{ all -> 0x0077 }
            m1.S r3 = (m1.S) r3     // Catch:{ all -> 0x0077 }
            if (r3 == 0) goto L_0x0079
            boolean r4 = r3.isActive()     // Catch:{ all -> 0x0077 }
            if (r4 != 0) goto L_0x0079
            m1.a0 r3 = (m1.a0) r3     // Catch:{ all -> 0x0077 }
            java.util.concurrent.CancellationException r6 = r3.B()     // Catch:{ all -> 0x0077 }
            r5.b(r0, r6)     // Catch:{ all -> 0x0077 }
            T0.e r6 = K1.C0512d.h(r6)     // Catch:{ all -> 0x0077 }
            r5.i(r6)     // Catch:{ all -> 0x0077 }
            goto L_0x009b
        L_0x0077:
            r6 = move-exception
            goto L_0x00b2
        L_0x0079:
            java.lang.Object r0 = r5.f6650o     // Catch:{ all -> 0x0077 }
            W0.i r3 = r1.g()     // Catch:{ all -> 0x0077 }
            java.lang.Object r0 = m(r3, r0)     // Catch:{ all -> 0x0077 }
            J0.a r4 = f6639f     // Catch:{ all -> 0x0077 }
            if (r0 == r4) goto L_0x008c
            m1.k0 r4 = m1.C0541v.q(r1, r3, r0)     // Catch:{ all -> 0x0077 }
            goto L_0x008d
        L_0x008c:
            r4 = r2
        L_0x008d:
            r1.i(r6)     // Catch:{ all -> 0x00a5 }
            if (r4 == 0) goto L_0x0098
            boolean r6 = r4.X()     // Catch:{ all -> 0x0077 }
            if (r6 == 0) goto L_0x009b
        L_0x0098:
            h(r3, r0)     // Catch:{ all -> 0x0077 }
        L_0x009b:
            boolean r6 = r7.v()     // Catch:{ all -> 0x0077 }
            if (r6 != 0) goto L_0x009b
        L_0x00a1:
            r7.q()
            goto L_0x00be
        L_0x00a5:
            r6 = move-exception
            if (r4 == 0) goto L_0x00ae
            boolean r1 = r4.X()     // Catch:{ all -> 0x0077 }
            if (r1 == 0) goto L_0x00b1
        L_0x00ae:
            h(r3, r0)     // Catch:{ all -> 0x0077 }
        L_0x00b1:
            throw r6     // Catch:{ all -> 0x0077 }
        L_0x00b2:
            r5.h(r6, r2)     // Catch:{ all -> 0x00b6 }
            goto L_0x00a1
        L_0x00b6:
            r5 = move-exception
            r7.q()
            throw r5
        L_0x00bb:
            r5.i(r6)
        L_0x00be:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: r1.C0560a.i(W0.d, java.lang.Object, e1.l):void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:31:0x0064  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x0099 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final long j(long r23, long r25, long r27, java.lang.String r29) {
        /*
            r0 = r25
            r2 = r27
            r4 = r29
            r5 = 1
            int r6 = r1.w.f6674a
            java.lang.String r7 = java.lang.System.getProperty(r29)     // Catch:{ SecurityException -> 0x000e }
            goto L_0x000f
        L_0x000e:
            r7 = 0
        L_0x000f:
            if (r7 != 0) goto L_0x0015
            r8 = r23
            goto L_0x00b7
        L_0x0015:
            i1.c r8 = new i1.c
            r9 = 2
            r10 = 36
            r8.<init>(r9, r10, r5)
            int r8 = r8.f5102d
            r11 = 10
            if (r11 > r8) goto L_0x010c
            int r8 = r7.length()
            if (r8 != 0) goto L_0x002e
        L_0x0029:
            r20 = r7
        L_0x002b:
            r6 = 0
            goto L_0x00a5
        L_0x002e:
            r9 = 0
            char r10 = r7.charAt(r9)
            r12 = 48
            if (r10 >= r12) goto L_0x0039
            r12 = -1
            goto L_0x003e
        L_0x0039:
            if (r10 != r12) goto L_0x003d
            r12 = r9
            goto L_0x003e
        L_0x003d:
            r12 = r5
        L_0x003e:
            r13 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r12 >= 0) goto L_0x004f
            if (r8 != r5) goto L_0x0048
            goto L_0x0029
        L_0x0048:
            r12 = 45
            if (r10 != r12) goto L_0x0051
            r13 = -9223372036854775808
            r9 = r5
        L_0x004f:
            r10 = r9
            goto L_0x0057
        L_0x0051:
            r12 = 43
            if (r10 != r12) goto L_0x0029
            r10 = r9
            r9 = r5
        L_0x0057:
            r15 = -256204778801521550(0xfc71c71c71c71c72, double:-2.772000429909333E291)
            r17 = 0
            r5 = r17
            r18 = r15
        L_0x0062:
            if (r9 >= r8) goto L_0x0099
            char r12 = r7.charAt(r9)
            int r12 = java.lang.Character.digit(r12, r11)
            if (r12 >= 0) goto L_0x006f
            goto L_0x0029
        L_0x006f:
            int r20 = (r5 > r18 ? 1 : (r5 == r18 ? 0 : -1))
            if (r20 >= 0) goto L_0x0083
            int r18 = (r18 > r15 ? 1 : (r18 == r15 ? 0 : -1))
            if (r18 != 0) goto L_0x0029
            r20 = r7
            r24 = r8
            long r7 = (long) r11
            long r18 = r13 / r7
            int r7 = (r5 > r18 ? 1 : (r5 == r18 ? 0 : -1))
            if (r7 >= 0) goto L_0x0087
        L_0x0082:
            goto L_0x002b
        L_0x0083:
            r20 = r7
            r24 = r8
        L_0x0087:
            long r7 = (long) r11
            long r5 = r5 * r7
            long r7 = (long) r12
            long r21 = r13 + r7
            int r12 = (r5 > r21 ? 1 : (r5 == r21 ? 0 : -1))
            if (r12 >= 0) goto L_0x0091
            goto L_0x0082
        L_0x0091:
            long r5 = r5 - r7
            r7 = 1
            int r9 = r9 + r7
            r8 = r24
            r7 = r20
            goto L_0x0062
        L_0x0099:
            r20 = r7
            if (r10 == 0) goto L_0x00a3
        L_0x009d:
            java.lang.Long r5 = java.lang.Long.valueOf(r5)
            r6 = r5
            goto L_0x00a5
        L_0x00a3:
            long r5 = -r5
            goto L_0x009d
        L_0x00a5:
            r5 = 39
            java.lang.String r7 = "System property '"
            if (r6 == 0) goto L_0x00e9
            long r8 = r6.longValue()
            int r6 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r6 > 0) goto L_0x00b8
            int r6 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r6 > 0) goto L_0x00b8
        L_0x00b7:
            return r8
        L_0x00b8:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>(r7)
            r10.append(r4)
            java.lang.String r4 = "' should be in range "
            r10.append(r4)
            r10.append(r0)
            java.lang.String r0 = ".."
            r10.append(r0)
            r10.append(r2)
            java.lang.String r0 = ", but is '"
            r10.append(r0)
            r10.append(r8)
            r10.append(r5)
            java.lang.String r0 = r10.toString()
            java.lang.String r0 = r0.toString()
            r6.<init>(r0)
            throw r6
        L_0x00e9:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r7)
            r1.append(r4)
            java.lang.String r2 = "' has unrecognized value '"
            r1.append(r2)
            r6 = r20
            r1.append(r6)
            r1.append(r5)
            java.lang.String r1 = r1.toString()
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x010c:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "radix 10 was not in valid range "
            r1.<init>(r2)
            i1.c r2 = new i1.c
            r3 = 1
            r2.<init>(r9, r10, r3)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: r1.C0560a.j(long, long, long, java.lang.String):long");
    }

    public static int k(String str, int i2, int i3, int i4, int i5) {
        if ((i5 & 4) != 0) {
            i3 = 1;
        }
        if ((i5 & 8) != 0) {
            i4 = Api.BaseClientBuilder.API_PRIORITY_OTHER;
        }
        return (int) j((long) i2, (long) i3, (long) i4, str);
    }

    public static final Object l(i iVar) {
        Object f2 = iVar.f(0, x.f6675f);
        g.b(f2);
        return f2;
    }

    public static final Object m(i iVar, Object obj) {
        if (obj == null) {
            obj = l(iVar);
        }
        if (obj == 0) {
            return f6639f;
        }
        if (obj instanceof Integer) {
            return iVar.f(new z(((Number) obj).intValue(), iVar), x.f6676i);
        }
        com.google.common.math.a.n(obj);
        throw null;
    }
}
