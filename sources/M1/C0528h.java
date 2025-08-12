package m1;

import J0.a;
import T0.i;
import W0.d;
import f1.g;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import r1.C0560a;
import r1.h;

/* renamed from: m1.h  reason: case insensitive filesystem */
public final class C0528h extends U {

    /* renamed from: i  reason: collision with root package name */
    public final C0526f f6418i;

    public C0528h(C0526f fVar) {
        this.f6418i = fVar;
    }

    public final /* bridge */ /* synthetic */ Object f(Object obj) {
        p((Throwable) obj);
        return i.f1776a;
    }

    public final void p(Throwable th) {
        a0 o2 = o();
        C0526f fVar = this.f6418i;
        fVar.getClass();
        CancellationException B2 = o2.B();
        if (fVar.v()) {
            d dVar = fVar.g;
            g.c(dVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
            h hVar = (h) dVar;
            loop0:
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = h.f6647p;
                Object obj = atomicReferenceFieldUpdater.get(hVar);
                a aVar = C0560a.f6637d;
                if (!g.a(obj, aVar)) {
                    if (!(obj instanceof Throwable)) {
                        while (!atomicReferenceFieldUpdater.compareAndSet(hVar, obj, (Object) null)) {
                            if (atomicReferenceFieldUpdater.get(hVar) != obj) {
                            }
                        }
                        break loop0;
                    }
                    return;
                }
                while (!atomicReferenceFieldUpdater.compareAndSet(hVar, aVar, B2)) {
                    if (atomicReferenceFieldUpdater.get(hVar) != aVar) {
                    }
                }
                return;
            }
        }
        fVar.n(B2);
        if (!fVar.v()) {
            fVar.o();
        }
    }
}
