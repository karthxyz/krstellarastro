package com.google.common.cache;

import com.google.common.annotations.GwtCompatible;

@GwtCompatible
interface LongAddable {
    void add(long j2);

    void increment();

    long sum();
}
