package com.google.common.util.concurrent;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;

@GwtIncompatible
@CanIgnoreReturnValue
@Beta
public final class FakeTimeLimiter implements TimeLimiter {
    public <T> T callUninterruptiblyWithTimeout(Callable<T> callable, long j2, TimeUnit timeUnit) {
        return callWithTimeout(callable, j2, timeUnit);
    }

    public <T> T callWithTimeout(Callable<T> callable, long j2, TimeUnit timeUnit) {
        Preconditions.checkNotNull(callable);
        Preconditions.checkNotNull(timeUnit);
        try {
            return callable.call();
        } catch (RuntimeException e2) {
            throw new UncheckedExecutionException((Throwable) e2);
        } catch (Exception e3) {
            throw new ExecutionException(e3);
        } catch (Error e4) {
            throw new ExecutionError(e4);
        } catch (Throwable th) {
            throw new ExecutionException(th);
        }
    }

    public <T> T newProxy(T t2, Class<T> cls, long j2, TimeUnit timeUnit) {
        Preconditions.checkNotNull(t2);
        Preconditions.checkNotNull(cls);
        Preconditions.checkNotNull(timeUnit);
        return t2;
    }

    public void runUninterruptiblyWithTimeout(Runnable runnable, long j2, TimeUnit timeUnit) {
        runWithTimeout(runnable, j2, timeUnit);
    }

    public void runWithTimeout(Runnable runnable, long j2, TimeUnit timeUnit) {
        Preconditions.checkNotNull(runnable);
        Preconditions.checkNotNull(timeUnit);
        try {
            runnable.run();
        } catch (RuntimeException e2) {
            throw new UncheckedExecutionException((Throwable) e2);
        } catch (Error e3) {
            throw new ExecutionError(e3);
        } catch (Throwable th) {
            throw new UncheckedExecutionException(th);
        }
    }
}
