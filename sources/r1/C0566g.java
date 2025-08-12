package r1;

import W0.i;

/* renamed from: r1.g  reason: case insensitive filesystem */
public final class C0566g extends RuntimeException {

    /* renamed from: c  reason: collision with root package name */
    public final transient i f6646c;

    public C0566g(i iVar) {
        this.f6646c = iVar;
    }

    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public final String getLocalizedMessage() {
        return this.f6646c.toString();
    }
}
