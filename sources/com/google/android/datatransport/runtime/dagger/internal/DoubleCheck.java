package com.google.android.datatransport.runtime.dagger.internal;

import Q0.a;
import com.google.android.datatransport.runtime.dagger.Lazy;

public final class DoubleCheck<T> implements a, Lazy<T> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final Object UNINITIALIZED = new Object();
    private volatile Object instance = UNINITIALIZED;
    private volatile a provider;

    private DoubleCheck(a aVar) {
        this.provider = aVar;
    }

    public static <P extends a, T> Lazy<T> lazy(P p2) {
        if (p2 instanceof Lazy) {
            return (Lazy) p2;
        }
        return new DoubleCheck((a) Preconditions.checkNotNull(p2));
    }

    public static <P extends a, T> a provider(P p2) {
        Preconditions.checkNotNull(p2);
        if (p2 instanceof DoubleCheck) {
            return p2;
        }
        return new DoubleCheck(p2);
    }

    public static Object reentrantCheck(Object obj, Object obj2) {
        if (obj == UNINITIALIZED || (obj instanceof MemoizedSentinel) || obj == obj2) {
            return obj2;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    public T get() {
        T t2 = this.instance;
        T t3 = UNINITIALIZED;
        if (t2 == t3) {
            synchronized (this) {
                try {
                    t2 = this.instance;
                    if (t2 == t3) {
                        t2 = this.provider.get();
                        this.instance = reentrantCheck(this.instance, t2);
                        this.provider = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return t2;
    }
}
