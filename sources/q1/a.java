package q1;

import java.util.concurrent.CancellationException;
import p1.h;

public final class a extends CancellationException {

    /* renamed from: c  reason: collision with root package name */
    public final transient h f6580c;

    public a(h hVar) {
        super("Flow was aborted, no more elements needed");
        this.f6580c = hVar;
    }

    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
