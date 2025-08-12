package r1;

import B0.b;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import m1.C0526f;
import m1.C0543x;
import m1.C0544y;
import m1.r;
import t1.k;

public final class i extends r implements C0544y {

    /* renamed from: p  reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f6651p = AtomicIntegerFieldUpdater.newUpdater(i.class, "runningWorkers");

    /* renamed from: f  reason: collision with root package name */
    public final r f6652f;
    public final int g;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ C0544y f6653i;

    /* renamed from: j  reason: collision with root package name */
    public final l f6654j;

    /* renamed from: o  reason: collision with root package name */
    public final Object f6655o;
    private volatile int runningWorkers;

    public i(k kVar, int i2) {
        C0544y yVar;
        this.f6652f = kVar;
        this.g = i2;
        if (kVar instanceof C0544y) {
            yVar = (C0544y) kVar;
        } else {
            yVar = null;
        }
        this.f6653i = yVar == null ? C0543x.f6454a : yVar;
        this.f6654j = new l();
        this.f6655o = new Object();
    }

    public final void b(long j2, C0526f fVar) {
        this.f6653i.b(j2, fVar);
    }

    public final void n(W0.i iVar, Runnable runnable) {
        Runnable q2;
        this.f6654j.a(runnable);
        if (f6651p.get(this) < this.g && r() && (q2 = q()) != null) {
            this.f6652f.n(this, new b(8, this, q2));
        }
    }

    public final void o(W0.i iVar, Runnable runnable) {
        Runnable q2;
        this.f6654j.a(runnable);
        if (f6651p.get(this) < this.g && r() && (q2 = q()) != null) {
            this.f6652f.o(this, new b(8, this, q2));
        }
    }

    public final Runnable q() {
        while (true) {
            Runnable runnable = (Runnable) this.f6654j.d();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.f6655o) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f6651p;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.f6654j.c() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }

    public final boolean r() {
        synchronized (this.f6655o) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f6651p;
            if (atomicIntegerFieldUpdater.get(this) >= this.g) {
                return false;
            }
            atomicIntegerFieldUpdater.incrementAndGet(this);
            return true;
        }
    }
}
