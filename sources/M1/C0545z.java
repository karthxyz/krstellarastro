package m1;

import C0.f;
import e1.l;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import r1.C0560a;
import r1.t;

/* renamed from: m1.z  reason: case insensitive filesystem */
public final class C0545z extends t {

    /* renamed from: i  reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f6455i = AtomicIntegerFieldUpdater.newUpdater(C0545z.class, "_decision");
    private volatile int _decision;

    public final void r(Object obj) {
        s(obj);
    }

    public final void s(Object obj) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        do {
            atomicIntegerFieldUpdater = f6455i;
            int i2 = atomicIntegerFieldUpdater.get(this);
            if (i2 != 0) {
                if (i2 == 1) {
                    C0560a.i(f.r(this.g), C0541v.n(obj), (l) null);
                    return;
                }
                throw new IllegalStateException("Already resumed".toString());
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, 0, 2));
    }
}
