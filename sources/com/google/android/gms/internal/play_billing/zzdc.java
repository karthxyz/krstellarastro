package com.google.android.gms.internal.play_billing;

import java.util.concurrent.TimeoutException;

final class zzdc extends TimeoutException {
    public /* synthetic */ zzdc(String str, zzdd zzdd) {
        super(str);
    }

    public final synchronized Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
