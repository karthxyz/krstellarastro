package m1;

import C0.f;
import J0.a;
import K1.C0512d;
import W0.d;
import W0.e;
import W0.g;
import W0.i;
import W0.j;
import e1.p;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import n1.b;
import r1.C0560a;
import r1.C0564e;
import r1.h;
import r1.t;
import t0.C0402G;

/* renamed from: m1.v  reason: case insensitive filesystem */
public abstract class C0541v {

    /* renamed from: a  reason: collision with root package name */
    public static final a f6443a = new a("RESUME_TOKEN", 3);

    /* renamed from: b  reason: collision with root package name */
    public static final a f6444b = new a("REMOVED_TASK", 3);

    /* renamed from: c  reason: collision with root package name */
    public static final a f6445c = new a("CLOSED_EMPTY", 3);

    /* renamed from: d  reason: collision with root package name */
    public static final a f6446d = new a("COMPLETING_ALREADY", 3);

    /* renamed from: e  reason: collision with root package name */
    public static final a f6447e = new a("COMPLETING_WAITING_CHILDREN", 3);

    /* renamed from: f  reason: collision with root package name */
    public static final a f6448f = new a("COMPLETING_RETRY", 3);
    public static final a g = new a("TOO_LATE_TO_CANCEL", 3);

    /* renamed from: h  reason: collision with root package name */
    public static final a f6449h = new a("SEALED", 3);

    /* renamed from: i  reason: collision with root package name */
    public static final E f6450i = new E(false);

    /* renamed from: j  reason: collision with root package name */
    public static final E f6451j = new E(true);

    public static final C0564e a(i iVar) {
        if (iVar.e(C0538s.f6442d) == null) {
            iVar = iVar.l(b());
        }
        return new C0564e(iVar);
    }

    public static V b() {
        return new V((S) null);
    }

    public static final Object c(p pVar, d dVar) {
        t tVar = new t(dVar, dVar.g());
        return C0402G.E(tVar, tVar, pVar);
    }

    public static final Object d(long j2, d dVar) {
        C0544y yVar;
        int i2 = (j2 > 0 ? 1 : (j2 == 0 ? 0 : -1));
        T0.i iVar = T0.i.f1776a;
        if (i2 <= 0) {
            return iVar;
        }
        C0526f fVar = new C0526f(1, f.r(dVar));
        fVar.r();
        if (j2 < Long.MAX_VALUE) {
            g e2 = fVar.f6416i.e(e.f1847c);
            if (e2 instanceof C0544y) {
                yVar = (C0544y) e2;
            } else {
                yVar = null;
            }
            if (yVar == null) {
                yVar = C0543x.f6454a;
            }
            yVar.b(j2, fVar);
        }
        Object q2 = fVar.q();
        if (q2 == X0.a.f1858c) {
            return q2;
        }
        return iVar;
    }

    public static final void e(i iVar) {
        S s2 = (S) iVar.e(C0538s.f6442d);
        if (s2 != null && !s2.isActive()) {
            throw ((a0) s2).B();
        }
    }

    public static final i f(i iVar, i iVar2, boolean z2) {
        Boolean bool = Boolean.FALSE;
        C0535o oVar = C0535o.g;
        boolean booleanValue = ((Boolean) iVar.f(bool, oVar)).booleanValue();
        boolean booleanValue2 = ((Boolean) iVar2.f(bool, oVar)).booleanValue();
        if (!booleanValue && !booleanValue2) {
            return iVar.l(iVar2);
        }
        j jVar = j.f1848c;
        i iVar3 = (i) iVar.f(jVar, new C0535o(2, 2));
        Object obj = iVar2;
        if (booleanValue2) {
            obj = iVar2.f(jVar, C0535o.f6435f);
        }
        return iVar3.l((i) obj);
    }

    public static final r g(Executor executor) {
        if (executor instanceof B) {
            B b3 = (B) executor;
        }
        return new L(executor);
    }

    public static final String h(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final C0526f i(d dVar) {
        C0526f fVar;
        C0526f fVar2;
        if (!(dVar instanceof h)) {
            return new C0526f(1, dVar);
        }
        h hVar = (h) dVar;
        loop0:
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h.f6647p;
            Object obj = atomicReferenceFieldUpdater.get(hVar);
            a aVar = C0560a.f6637d;
            fVar = null;
            if (obj == null) {
                atomicReferenceFieldUpdater.set(hVar, aVar);
                fVar2 = null;
                break;
            } else if (obj instanceof C0526f) {
                while (!atomicReferenceFieldUpdater.compareAndSet(hVar, obj, aVar)) {
                    if (atomicReferenceFieldUpdater.get(hVar) != obj) {
                    }
                }
                fVar2 = (C0526f) obj;
                break loop0;
            } else if (obj != aVar && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
        if (fVar2 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C0526f.f6414o;
            Object obj2 = atomicReferenceFieldUpdater2.get(fVar2);
            if (!(obj2 instanceof C0532l) || ((C0532l) obj2).f6426d == null) {
                C0526f.f6413j.set(fVar2, 536870911);
                atomicReferenceFieldUpdater2.set(fVar2, C0522b.f6408c);
                fVar = fVar2;
            } else {
                fVar2.o();
            }
            if (fVar != null) {
                return fVar;
            }
        }
        return new C0526f(2, dVar);
    }

    public static final void j(i iVar, Throwable th) {
        try {
            b bVar = (b) iVar.e(C0538s.f6441c);
            if (bVar != null) {
                bVar.n(iVar, th);
            } else {
                C0560a.e(iVar, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                f.b(runtimeException, th);
                th = runtimeException;
            }
            C0560a.e(iVar, th);
        }
    }

    public static /* synthetic */ D k(S s2, boolean z2, W w2, int i2) {
        boolean z3 = false;
        if ((i2 & 1) != 0) {
            z2 = false;
        }
        if ((i2 & 2) != 0) {
            z3 = true;
        }
        return ((a0) s2).I(z2, z3, w2);
    }

    public static final boolean l(int i2) {
        if (i2 == 1 || i2 == 2) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: type inference failed for: r3v4, types: [m1.a] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static m1.g0 m(m1.C0539t r2, m1.r r3, int r4, e1.p r5, int r6) {
        /*
            r0 = r6 & 1
            if (r0 == 0) goto L_0x0006
            W0.j r3 = W0.j.f1848c
        L_0x0006:
            r0 = 2
            r6 = r6 & r0
            r1 = 1
            if (r6 == 0) goto L_0x000c
            r4 = r1
        L_0x000c:
            W0.i r2 = r2.h()
            W0.i r2 = f(r2, r3, r1)
            t1.d r3 = m1.C.f6373a
            if (r2 == r3) goto L_0x0024
            W0.e r6 = W0.e.f1847c
            W0.g r6 = r2.e(r6)
            if (r6 != 0) goto L_0x0024
            W0.i r2 = r2.l(r3)
        L_0x0024:
            if (r4 == 0) goto L_0x0037
            if (r4 != r0) goto L_0x002e
            m1.b0 r3 = new m1.b0
            r3.<init>(r2, r5)
            goto L_0x0033
        L_0x002e:
            m1.g0 r3 = new m1.g0
            r3.<init>(r2, r1)
        L_0x0033:
            r3.W(r4, r3, r5)
            return r3
        L_0x0037:
            r2 = 0
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: m1.C0541v.m(m1.t, m1.r, int, e1.p, int):m1.g0");
    }

    public static final Object n(Object obj) {
        if (obj instanceof C0533m) {
            return C0512d.h(((C0533m) obj).f6430a);
        }
        return obj;
    }

    public static final void o(C0520A a3, d dVar, boolean z2) {
        Object obj;
        k0 k0Var;
        Object j2 = a3.j();
        Throwable e2 = a3.e(j2);
        if (e2 != null) {
            obj = C0512d.h(e2);
        } else {
            obj = a3.f(j2);
        }
        if (z2) {
            f1.g.c(dVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
            h hVar = (h) dVar;
            d dVar2 = hVar.f6648i;
            i g2 = dVar2.g();
            Object m2 = C0560a.m(g2, hVar.f6650o);
            if (m2 != C0560a.f6639f) {
                k0Var = q(dVar2, g2, m2);
            } else {
                k0Var = null;
            }
            try {
                dVar2.i(obj);
            } finally {
                if (k0Var == null || k0Var.X()) {
                    C0560a.h(g2, m2);
                }
            }
        } else {
            dVar.i(obj);
        }
    }

    public static final String p(d dVar) {
        String str;
        if (dVar instanceof h) {
            return dVar.toString();
        }
        try {
            str = dVar + '@' + h(dVar);
        } catch (Throwable th) {
            str = C0512d.h(th);
        }
        Throwable a3 = T0.f.a(str);
        String str2 = str;
        if (a3 != null) {
            str2 = dVar.getClass().getName() + '@' + h(dVar);
        }
        return (String) str2;
    }

    public static final k0 q(d dVar, i iVar, Object obj) {
        k0 k0Var = null;
        if (!(dVar instanceof Y0.d)) {
            return null;
        }
        if (iVar.e(l0.f6428c) != null) {
            Y0.d dVar2 = (Y0.d) dVar;
            while (true) {
                if (!(dVar2 instanceof C0545z) && (dVar2 = dVar2.d()) != null) {
                    if (dVar2 instanceof k0) {
                        k0Var = (k0) dVar2;
                        break;
                    }
                } else {
                    break;
                }
            }
            if (k0Var != null) {
                k0Var.Y(iVar, obj);
            }
        }
        return k0Var;
    }

    /* JADX INFO: finally extract failed */
    public static final Object r(g gVar, p pVar, d dVar) {
        i iVar;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        Object obj;
        i g2 = dVar.g();
        if (!((Boolean) gVar.f(Boolean.FALSE, C0535o.g)).booleanValue()) {
            iVar = g2.l(gVar);
        } else {
            iVar = f(g2, gVar, false);
        }
        e(iVar);
        if (iVar == g2) {
            t tVar = new t(dVar, iVar);
            return C0402G.E(tVar, tVar, pVar);
        }
        e eVar = e.f1847c;
        boolean a3 = f1.g.a(iVar.e(eVar), g2.e(eVar));
        O o2 = null;
        if (a3) {
            k0 k0Var = new k0(dVar, iVar);
            i iVar2 = k0Var.f6405f;
            Object m2 = C0560a.m(iVar2, (Object) null);
            try {
                Object E2 = C0402G.E(k0Var, k0Var, pVar);
                C0560a.h(iVar2, m2);
                return E2;
            } catch (Throwable th) {
                C0560a.h(iVar2, m2);
                throw th;
            }
        } else {
            t tVar2 = new t(dVar, iVar);
            android.support.v4.media.session.b.D(pVar, tVar2, tVar2);
            do {
                atomicIntegerFieldUpdater = C0545z.f6455i;
                int i2 = atomicIntegerFieldUpdater.get(tVar2);
                if (i2 != 0) {
                    if (i2 == 2) {
                        Object E3 = tVar2.E();
                        if (E3 instanceof O) {
                            o2 = (O) E3;
                        }
                        if (!(o2 == null || (obj = o2.f6387a) == null)) {
                            E3 = obj;
                        }
                        if (!(E3 instanceof C0533m)) {
                            return E3;
                        }
                        throw ((C0533m) E3).f6430a;
                    }
                    throw new IllegalStateException("Already suspended".toString());
                }
            } while (!atomicIntegerFieldUpdater.compareAndSet(tVar2, 0, 1));
            return X0.a.f1858c;
        }
    }
}
