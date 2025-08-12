package t1;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

public final class l {

    /* renamed from: b  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f6714b;

    /* renamed from: c  reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f6715c;

    /* renamed from: d  reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f6716d;

    /* renamed from: e  reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f6717e;

    /* renamed from: a  reason: collision with root package name */
    public final AtomicReferenceArray f6718a = new AtomicReferenceArray(UserVerificationMethods.USER_VERIFY_PATTERN);
    private volatile int blockingTasksInBuffer;
    private volatile int consumerIndex;
    private volatile Object lastScheduledTask;
    private volatile int producerIndex;

    static {
        Class<l> cls = l.class;
        f6714b = AtomicReferenceFieldUpdater.newUpdater(cls, Object.class, "lastScheduledTask");
        f6715c = AtomicIntegerFieldUpdater.newUpdater(cls, "producerIndex");
        f6716d = AtomicIntegerFieldUpdater.newUpdater(cls, "consumerIndex");
        f6717e = AtomicIntegerFieldUpdater.newUpdater(cls, "blockingTasksInBuffer");
    }

    public final h a(h hVar) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f6715c;
        if (atomicIntegerFieldUpdater.get(this) - f6716d.get(this) == 127) {
            return hVar;
        }
        if (hVar.f6704d.f1284a == 1) {
            f6717e.incrementAndGet(this);
        }
        int i2 = atomicIntegerFieldUpdater.get(this) & 127;
        while (true) {
            AtomicReferenceArray atomicReferenceArray = this.f6718a;
            if (atomicReferenceArray.get(i2) != null) {
                Thread.yield();
            } else {
                atomicReferenceArray.lazySet(i2, hVar);
                atomicIntegerFieldUpdater.incrementAndGet(this);
                return null;
            }
        }
    }

    public final h b() {
        h hVar;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f6716d;
            int i2 = atomicIntegerFieldUpdater.get(this);
            if (i2 - f6715c.get(this) == 0) {
                return null;
            }
            int i3 = i2 & 127;
            if (atomicIntegerFieldUpdater.compareAndSet(this, i2, i2 + 1) && (hVar = (h) this.f6718a.getAndSet(i3, (Object) null)) != null) {
                if (hVar.f6704d.f1284a == 1) {
                    f6717e.decrementAndGet(this);
                }
                return hVar;
            }
        }
    }

    public final h c(int i2, boolean z2) {
        int i3 = i2 & 127;
        AtomicReferenceArray atomicReferenceArray = this.f6718a;
        h hVar = (h) atomicReferenceArray.get(i3);
        if (hVar != null) {
            boolean z3 = true;
            if (hVar.f6704d.f1284a != 1) {
                z3 = false;
            }
            if (z3 == z2) {
                while (!atomicReferenceArray.compareAndSet(i3, hVar, (Object) null)) {
                    if (atomicReferenceArray.get(i3) != hVar) {
                    }
                }
                if (z2) {
                    f6717e.decrementAndGet(this);
                }
                return hVar;
            }
        }
        return null;
    }
}
