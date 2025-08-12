package r1;

import f1.g;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: r1.d  reason: case insensitive filesystem */
public abstract class C0563d {

    /* renamed from: c  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f6642c;

    /* renamed from: d  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f6643d;
    private volatile Object _next;
    private volatile Object _prev;

    static {
        Class<C0563d> cls = C0563d.class;
        Class<Object> cls2 = Object.class;
        f6642c = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "_next");
        f6643d = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "_prev");
    }

    public C0563d(C0563d dVar) {
        this._prev = dVar;
    }

    public final void a() {
        f6643d.lazySet(this, (Object) null);
    }

    public final C0563d b() {
        Object obj = f6642c.get(this);
        if (obj == C0560a.f6635b) {
            return null;
        }
        return (C0563d) obj;
    }

    public abstract boolean c();

    public final void d() {
        C0563d dVar;
        C0563d b3;
        if (b() != null) {
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6643d;
                C0563d dVar2 = (C0563d) atomicReferenceFieldUpdater.get(this);
                while (dVar2 != null && dVar2.c()) {
                    dVar2 = (C0563d) atomicReferenceFieldUpdater.get(dVar2);
                }
                C0563d b4 = b();
                g.b(b4);
                while (b4.c() && (b3 = b4.b()) != null) {
                    b4 = b3;
                }
                while (true) {
                    Object obj = atomicReferenceFieldUpdater.get(b4);
                    if (((C0563d) obj) == null) {
                        dVar = null;
                    } else {
                        dVar = dVar2;
                    }
                    while (true) {
                        if (atomicReferenceFieldUpdater.compareAndSet(b4, obj, dVar)) {
                            break;
                        } else if (atomicReferenceFieldUpdater.get(b4) != obj) {
                        }
                    }
                }
                if (dVar2 != null) {
                    f6642c.set(dVar2, b4);
                }
                if ((!b4.c() || b4.b() == null) && (dVar2 == null || !dVar2.c())) {
                    return;
                }
            }
        }
    }
}
