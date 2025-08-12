package com.google.android.datatransport.runtime.dagger.internal;

import Q0.a;

public final class DelegateFactory<T> implements Factory<T> {
    private a delegate;

    public static <T> void setDelegate(a aVar, a aVar2) {
        Preconditions.checkNotNull(aVar2);
        DelegateFactory delegateFactory = (DelegateFactory) aVar;
        if (delegateFactory.delegate == null) {
            delegateFactory.delegate = aVar2;
            return;
        }
        throw new IllegalStateException();
    }

    public T get() {
        a aVar = this.delegate;
        if (aVar != null) {
            return aVar.get();
        }
        throw new IllegalStateException();
    }

    public a getDelegate() {
        return (a) Preconditions.checkNotNull(this.delegate);
    }

    @Deprecated
    public void setDelegatedProvider(a aVar) {
        setDelegate(this, aVar);
    }
}
