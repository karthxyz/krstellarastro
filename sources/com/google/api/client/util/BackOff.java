package com.google.api.client.util;

public interface BackOff {
    public static final long STOP = -1;
    public static final BackOff STOP_BACKOFF = new BackOff() {
        public long nextBackOffMillis() {
            return -1;
        }

        public void reset() {
        }
    };
    public static final BackOff ZERO_BACKOFF = new BackOff() {
        public long nextBackOffMillis() {
            return 0;
        }

        public void reset() {
        }
    };

    long nextBackOffMillis();

    void reset();
}
