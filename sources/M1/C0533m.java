package m1;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* renamed from: m1.m  reason: case insensitive filesystem */
public class C0533m {

    /* renamed from: b  reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f6429b = AtomicIntegerFieldUpdater.newUpdater(C0533m.class, "_handled");
    private volatile int _handled;

    /* renamed from: a  reason: collision with root package name */
    public final Throwable f6430a;

    public C0533m(Throwable th, boolean z2) {
        this.f6430a = th;
        this._handled = z2 ? 1 : 0;
    }

    public final String toString() {
        return getClass().getSimpleName() + '[' + this.f6430a + ']';
    }
}
