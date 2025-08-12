package com.google.android.datatransport.runtime.dagger.internal;

import Q0.a;

public final class SingleCheck<T> implements a {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final Object UNINITIALIZED = new Object();
    private volatile Object instance = UNINITIALIZED;
    private volatile a provider;

    private SingleCheck(a aVar) {
        this.provider = aVar;
    }

    public static <P extends a, T> a provider(P p2) {
        if ((p2 instanceof SingleCheck) || (p2 instanceof DoubleCheck)) {
            return p2;
        }
        return new SingleCheck((a) Preconditions.checkNotNull(p2));
    }

    public T get() {
        T t2 = this.instance;
        if (t2 != UNINITIALIZED) {
            return t2;
        }
        a aVar = this.provider;
        if (aVar == null) {
            return this.instance;
        }
        T t3 = aVar.get();
        this.instance = t3;
        this.provider = null;
        return t3;
    }
}
