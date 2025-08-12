package com.google.api.client.util;

public interface Sleeper {
    public static final Sleeper DEFAULT = new Sleeper() {
        public void sleep(long j2) {
            Thread.sleep(j2);
        }
    };

    void sleep(long j2);
}
