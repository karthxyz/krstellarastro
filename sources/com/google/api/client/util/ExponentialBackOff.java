package com.google.api.client.util;

public class ExponentialBackOff implements BackOff {
    public static final int DEFAULT_INITIAL_INTERVAL_MILLIS = 500;
    public static final int DEFAULT_MAX_ELAPSED_TIME_MILLIS = 900000;
    public static final int DEFAULT_MAX_INTERVAL_MILLIS = 60000;
    public static final double DEFAULT_MULTIPLIER = 1.5d;
    public static final double DEFAULT_RANDOMIZATION_FACTOR = 0.5d;
    private int currentIntervalMillis;
    private final int initialIntervalMillis;
    private final int maxElapsedTimeMillis;
    private final int maxIntervalMillis;
    private final double multiplier;
    private final NanoClock nanoClock;
    private final double randomizationFactor;
    long startTimeNanos;

    public static class Builder {
        int initialIntervalMillis = 500;
        int maxElapsedTimeMillis = 900000;
        int maxIntervalMillis = 60000;
        double multiplier = 1.5d;
        NanoClock nanoClock = NanoClock.SYSTEM;
        double randomizationFactor = 0.5d;

        public ExponentialBackOff build() {
            return new ExponentialBackOff(this);
        }

        public final int getInitialIntervalMillis() {
            return this.initialIntervalMillis;
        }

        public final int getMaxElapsedTimeMillis() {
            return this.maxElapsedTimeMillis;
        }

        public final int getMaxIntervalMillis() {
            return this.maxIntervalMillis;
        }

        public final double getMultiplier() {
            return this.multiplier;
        }

        public final NanoClock getNanoClock() {
            return this.nanoClock;
        }

        public final double getRandomizationFactor() {
            return this.randomizationFactor;
        }

        public Builder setInitialIntervalMillis(int i2) {
            this.initialIntervalMillis = i2;
            return this;
        }

        public Builder setMaxElapsedTimeMillis(int i2) {
            this.maxElapsedTimeMillis = i2;
            return this;
        }

        public Builder setMaxIntervalMillis(int i2) {
            this.maxIntervalMillis = i2;
            return this;
        }

        public Builder setMultiplier(double d2) {
            this.multiplier = d2;
            return this;
        }

        public Builder setNanoClock(NanoClock nanoClock2) {
            this.nanoClock = (NanoClock) Preconditions.checkNotNull(nanoClock2);
            return this;
        }

        public Builder setRandomizationFactor(double d2) {
            this.randomizationFactor = d2;
            return this;
        }
    }

    public ExponentialBackOff() {
        this(new Builder());
    }

    public static int getRandomValueFromInterval(double d2, double d3, int i2) {
        double d4 = (double) i2;
        double d5 = d2 * d4;
        double d6 = d4 - d5;
        return (int) (((((d4 + d5) - d6) + 1.0d) * d3) + d6);
    }

    private void incrementCurrentInterval() {
        int i2 = this.currentIntervalMillis;
        int i3 = this.maxIntervalMillis;
        double d2 = this.multiplier;
        if (((double) i2) >= ((double) i3) / d2) {
            this.currentIntervalMillis = i3;
        } else {
            this.currentIntervalMillis = (int) (((double) i2) * d2);
        }
    }

    public final int getCurrentIntervalMillis() {
        return this.currentIntervalMillis;
    }

    public final long getElapsedTimeMillis() {
        return (this.nanoClock.nanoTime() - this.startTimeNanos) / 1000000;
    }

    public final int getInitialIntervalMillis() {
        return this.initialIntervalMillis;
    }

    public final int getMaxElapsedTimeMillis() {
        return this.maxElapsedTimeMillis;
    }

    public final int getMaxIntervalMillis() {
        return this.maxIntervalMillis;
    }

    public final double getMultiplier() {
        return this.multiplier;
    }

    public final double getRandomizationFactor() {
        return this.randomizationFactor;
    }

    public long nextBackOffMillis() {
        if (getElapsedTimeMillis() > ((long) this.maxElapsedTimeMillis)) {
            return -1;
        }
        int randomValueFromInterval = getRandomValueFromInterval(this.randomizationFactor, Math.random(), this.currentIntervalMillis);
        incrementCurrentInterval();
        return (long) randomValueFromInterval;
    }

    public final void reset() {
        this.currentIntervalMillis = this.initialIntervalMillis;
        this.startTimeNanos = this.nanoClock.nanoTime();
    }

    public ExponentialBackOff(Builder builder) {
        int i2 = builder.initialIntervalMillis;
        this.initialIntervalMillis = i2;
        double d2 = builder.randomizationFactor;
        this.randomizationFactor = d2;
        double d3 = builder.multiplier;
        this.multiplier = d3;
        int i3 = builder.maxIntervalMillis;
        this.maxIntervalMillis = i3;
        int i4 = builder.maxElapsedTimeMillis;
        this.maxElapsedTimeMillis = i4;
        this.nanoClock = builder.nanoClock;
        boolean z2 = false;
        Preconditions.checkArgument(i2 > 0);
        Preconditions.checkArgument(0.0d <= d2 && d2 < 1.0d);
        Preconditions.checkArgument(d3 >= 1.0d);
        Preconditions.checkArgument(i3 >= i2);
        Preconditions.checkArgument(i4 > 0 ? true : z2);
        reset();
    }
}
