package m1;

import e1.l;
import f1.g;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import r1.k;
import r1.r;

public abstract class W extends k implements D, N, l {
    public a0 g;

    public final void b() {
        a0 o2 = o();
        while (true) {
            Object E2 = o2.E();
            if (E2 instanceof W) {
                if (E2 == this) {
                    E e2 = C0541v.f6451j;
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a0.f6406c;
                        if (!atomicReferenceFieldUpdater.compareAndSet(o2, E2, e2)) {
                            if (atomicReferenceFieldUpdater.get(o2) != E2) {
                            }
                        } else {
                            return;
                        }
                    }
                } else {
                    return;
                }
            } else if ((E2 instanceof N) && ((N) E2).g() != null) {
                while (true) {
                    Object l2 = l();
                    if (l2 instanceof r) {
                        k kVar = ((r) l2).f6671a;
                        return;
                    } else if (l2 == this) {
                        k kVar2 = (k) l2;
                        return;
                    } else {
                        g.c(l2, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
                        k kVar3 = (k) l2;
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = k.f6659f;
                        r rVar = (r) atomicReferenceFieldUpdater2.get(kVar3);
                        if (rVar == null) {
                            rVar = new r(kVar3);
                            atomicReferenceFieldUpdater2.lazySet(kVar3, rVar);
                        }
                        while (true) {
                            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = k.f6657c;
                            if (atomicReferenceFieldUpdater3.compareAndSet(this, l2, rVar)) {
                                kVar3.i();
                                return;
                            } else if (atomicReferenceFieldUpdater3.get(this) != l2) {
                            }
                        }
                    }
                }
            } else {
                return;
            }
        }
    }

    public final c0 g() {
        return null;
    }

    public S getParent() {
        return o();
    }

    public final boolean isActive() {
        return true;
    }

    public final a0 o() {
        a0 a0Var = this.g;
        if (a0Var != null) {
            return a0Var;
        }
        g.h("job");
        throw null;
    }

    public abstract void p(Throwable th);

    public final String toString() {
        return getClass().getSimpleName() + '@' + C0541v.h(this) + "[job@" + C0541v.h(o()) + ']';
    }
}
