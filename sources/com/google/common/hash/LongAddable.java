package com.google.common.hash;

interface LongAddable {
    void add(long j2);

    void increment();

    long sum();
}
