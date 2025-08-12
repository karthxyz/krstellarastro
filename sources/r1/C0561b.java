package r1;

import J0.a;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: r1.b  reason: case insensitive filesystem */
public abstract class C0561b extends q {

    /* renamed from: a  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f6640a = AtomicReferenceFieldUpdater.newUpdater(C0561b.class, Object.class, "_consensus");
    private volatile Object _consensus = C0560a.f6634a;

    public final Object a(Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6640a;
        Object obj2 = atomicReferenceFieldUpdater.get(this);
        a aVar = C0560a.f6634a;
        if (obj2 == aVar) {
            a c3 = c(obj);
            obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 == aVar) {
                while (true) {
                    if (!atomicReferenceFieldUpdater.compareAndSet(this, aVar, c3)) {
                        if (atomicReferenceFieldUpdater.get(this) != aVar) {
                            obj2 = atomicReferenceFieldUpdater.get(this);
                            break;
                        }
                    } else {
                        obj2 = c3;
                        break;
                    }
                }
            }
        }
        b(obj, obj2);
        return obj2;
    }

    public abstract void b(Object obj, Object obj2);

    public abstract a c(Object obj);
}
