package com.google.common.util.concurrent;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.collect.ForwardingQueue;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Collection;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.TimeUnit;

@GwtIncompatible
@CanIgnoreReturnValue
public abstract class ForwardingBlockingQueue<E> extends ForwardingQueue<E> implements BlockingQueue<E> {
    public abstract BlockingQueue<E> delegate();

    public int drainTo(Collection<? super E> collection) {
        return delegate().drainTo(collection);
    }

    public boolean offer(E e2, long j2, TimeUnit timeUnit) {
        return delegate().offer(e2, j2, timeUnit);
    }

    public E poll(long j2, TimeUnit timeUnit) {
        return delegate().poll(j2, timeUnit);
    }

    public void put(E e2) {
        delegate().put(e2);
    }

    public int remainingCapacity() {
        return delegate().remainingCapacity();
    }

    public E take() {
        return delegate().take();
    }

    public int drainTo(Collection<? super E> collection, int i2) {
        return delegate().drainTo(collection, i2);
    }
}
