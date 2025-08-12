package com.google.common.util.concurrent;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.collect.ForwardingDeque;
import java.util.Collection;
import java.util.concurrent.BlockingDeque;
import java.util.concurrent.TimeUnit;

@GwtIncompatible
public abstract class ForwardingBlockingDeque<E> extends ForwardingDeque<E> implements BlockingDeque<E> {
    public abstract BlockingDeque<E> delegate();

    public int drainTo(Collection<? super E> collection) {
        return delegate().drainTo(collection);
    }

    public boolean offer(E e2, long j2, TimeUnit timeUnit) {
        return delegate().offer(e2, j2, timeUnit);
    }

    public boolean offerFirst(E e2, long j2, TimeUnit timeUnit) {
        return delegate().offerFirst(e2, j2, timeUnit);
    }

    public boolean offerLast(E e2, long j2, TimeUnit timeUnit) {
        return delegate().offerLast(e2, j2, timeUnit);
    }

    public E poll(long j2, TimeUnit timeUnit) {
        return delegate().poll(j2, timeUnit);
    }

    public E pollFirst(long j2, TimeUnit timeUnit) {
        return delegate().pollFirst(j2, timeUnit);
    }

    public E pollLast(long j2, TimeUnit timeUnit) {
        return delegate().pollLast(j2, timeUnit);
    }

    public void put(E e2) {
        delegate().put(e2);
    }

    public void putFirst(E e2) {
        delegate().putFirst(e2);
    }

    public void putLast(E e2) {
        delegate().putLast(e2);
    }

    public int remainingCapacity() {
        return delegate().remainingCapacity();
    }

    public E take() {
        return delegate().take();
    }

    public E takeFirst() {
        return delegate().takeFirst();
    }

    public E takeLast() {
        return delegate().takeLast();
    }

    public int drainTo(Collection<? super E> collection, int i2) {
        return delegate().drainTo(collection, i2);
    }
}
