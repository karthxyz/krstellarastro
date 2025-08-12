package m1;

import f1.g;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

public final class Y implements N {

    /* renamed from: d  reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f6398d;

    /* renamed from: f  reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f6399f;
    public static final AtomicReferenceFieldUpdater g;
    private volatile Object _exceptionsHolder;
    private volatile int _isCompleting = 0;
    private volatile Object _rootCause;

    /* renamed from: c  reason: collision with root package name */
    public final c0 f6400c;

    static {
        Class<Y> cls = Y.class;
        f6398d = AtomicIntegerFieldUpdater.newUpdater(cls, "_isCompleting");
        Class<Object> cls2 = Object.class;
        f6399f = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "_rootCause");
        g = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "_exceptionsHolder");
    }

    public Y(c0 c0Var, Throwable th) {
        this.f6400c = c0Var;
        this._rootCause = th;
    }

    public final void a(Throwable th) {
        Throwable b3 = b();
        if (b3 == null) {
            f6399f.set(this, th);
        } else if (th != b3) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                atomicReferenceFieldUpdater.set(this, th);
            } else if (obj instanceof Throwable) {
                if (th != obj) {
                    ArrayList arrayList = new ArrayList(4);
                    arrayList.add(obj);
                    arrayList.add(th);
                    atomicReferenceFieldUpdater.set(this, arrayList);
                }
            } else if (obj instanceof ArrayList) {
                ((ArrayList) obj).add(th);
            } else {
                throw new IllegalStateException(("State is " + obj).toString());
            }
        }
    }

    public final Throwable b() {
        return (Throwable) f6399f.get(this);
    }

    public final boolean c() {
        if (b() != null) {
            return true;
        }
        return false;
    }

    public final boolean d() {
        if (f6398d.get(this) != 0) {
            return true;
        }
        return false;
    }

    public final ArrayList e(Throwable th) {
        ArrayList arrayList;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
        Object obj = atomicReferenceFieldUpdater.get(this);
        if (obj == null) {
            arrayList = new ArrayList(4);
        } else if (obj instanceof Throwable) {
            ArrayList arrayList2 = new ArrayList(4);
            arrayList2.add(obj);
            arrayList = arrayList2;
        } else if (obj instanceof ArrayList) {
            arrayList = (ArrayList) obj;
        } else {
            throw new IllegalStateException(("State is " + obj).toString());
        }
        Throwable b3 = b();
        if (b3 != null) {
            arrayList.add(0, b3);
        }
        if (th != null && !g.a(th, b3)) {
            arrayList.add(th);
        }
        atomicReferenceFieldUpdater.set(this, C0541v.f6449h);
        return arrayList;
    }

    public final c0 g() {
        return this.f6400c;
    }

    public final boolean isActive() {
        if (b() == null) {
            return true;
        }
        return false;
    }

    public final String toString() {
        return "Finishing[cancelling=" + c() + ", completing=" + d() + ", rootCause=" + b() + ", exceptions=" + g.get(this) + ", list=" + this.f6400c + ']';
    }
}
