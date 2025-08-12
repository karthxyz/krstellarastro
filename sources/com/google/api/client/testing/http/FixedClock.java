package com.google.api.client.testing.http;

import com.google.api.client.util.Beta;
import com.google.api.client.util.Clock;
import java.util.concurrent.atomic.AtomicLong;

@Beta
public class FixedClock implements Clock {
    private AtomicLong currentTime;

    public FixedClock() {
        this(0);
    }

    public long currentTimeMillis() {
        return this.currentTime.get();
    }

    public FixedClock setTime(long j2) {
        this.currentTime.set(j2);
        return this;
    }

    public FixedClock(long j2) {
        this.currentTime = new AtomicLong(j2);
    }
}
