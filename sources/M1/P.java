package m1;

import T0.i;
import e1.l;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

public final class P extends U {

    /* renamed from: j  reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f6388j = AtomicIntegerFieldUpdater.newUpdater(P.class, "_invoked");
    private volatile int _invoked;

    /* renamed from: i  reason: collision with root package name */
    public final l f6389i;

    public P(l lVar) {
        this.f6389i = lVar;
    }

    public final /* bridge */ /* synthetic */ Object f(Object obj) {
        p((Throwable) obj);
        return i.f1776a;
    }

    public final void p(Throwable th) {
        if (f6388j.compareAndSet(this, 0, 1)) {
            this.f6389i.f(th);
        }
    }
}
