package r;

import C0.f;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

public final class e extends f {

    /* renamed from: e  reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f5322e;

    /* renamed from: f  reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f5323f;
    public final AtomicReferenceFieldUpdater g;

    /* renamed from: h  reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f5324h;

    /* renamed from: i  reason: collision with root package name */
    public final AtomicReferenceFieldUpdater f5325i;

    public e(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.f5322e = atomicReferenceFieldUpdater;
        this.f5323f = atomicReferenceFieldUpdater2;
        this.g = atomicReferenceFieldUpdater3;
        this.f5324h = atomicReferenceFieldUpdater4;
        this.f5325i = atomicReferenceFieldUpdater5;
    }

    public final boolean h(h hVar, d dVar, d dVar2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f5324h;
            if (atomicReferenceFieldUpdater.compareAndSet(hVar, dVar, dVar2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(hVar) == dVar);
        return false;
    }

    public final boolean i(h hVar, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.f5325i;
            if (atomicReferenceFieldUpdater.compareAndSet(hVar, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(hVar) == obj);
        return false;
    }

    public final boolean j(h hVar, g gVar, g gVar2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.g;
            if (atomicReferenceFieldUpdater.compareAndSet(hVar, gVar, gVar2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(hVar) == gVar);
        return false;
    }

    public final void x(g gVar, g gVar2) {
        this.f5323f.lazySet(gVar, gVar2);
    }

    public final void y(g gVar, Thread thread) {
        this.f5322e.lazySet(gVar, thread);
    }
}
