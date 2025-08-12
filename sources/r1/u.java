package r1;

import W0.i;
import com.google.android.gms.drive.ExecutionOptions;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import m1.e0;
import o1.C0551f;

public abstract class u extends C0563d implements e0 {
    public static final AtomicIntegerFieldUpdater g = AtomicIntegerFieldUpdater.newUpdater(u.class, "cleanedAndPointers");
    private volatile int cleanedAndPointers;

    /* renamed from: f  reason: collision with root package name */
    public final long f6672f;

    public u(long j2, u uVar, int i2) {
        super(uVar);
        this.f6672f = j2;
        this.cleanedAndPointers = i2 << 16;
    }

    public final boolean c() {
        if (g.get(this) != f() || b() == null) {
            return false;
        }
        return true;
    }

    public final boolean e() {
        if (g.addAndGet(this, -65536) != f() || b() == null) {
            return false;
        }
        return true;
    }

    public abstract int f();

    public abstract void g(int i2, i iVar);

    public final void h() {
        if (g.incrementAndGet(this) == C0551f.f6480b) {
            d();
        }
    }

    public final boolean i() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i2;
        do {
            atomicIntegerFieldUpdater = g;
            i2 = atomicIntegerFieldUpdater.get(this);
            if (i2 == f() && b() != null) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, ExecutionOptions.MAX_TRACKING_TAG_STRING_LENGTH + i2));
        return true;
    }
}
