package m1;

import f1.g;
import java.util.concurrent.CancellationException;

public final class T extends CancellationException {

    /* renamed from: c  reason: collision with root package name */
    public final transient S f6392c;

    public T(String str, Throwable th, S s2) {
        super(str);
        this.f6392c = s2;
        if (th != null) {
            initCause(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof T) {
                T t2 = (T) obj;
                if (!g.a(t2.getMessage(), getMessage()) || !g.a(t2.f6392c, this.f6392c) || !g.a(t2.getCause(), getCause())) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }

    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public final int hashCode() {
        int i2;
        String message = getMessage();
        g.b(message);
        int hashCode = (this.f6392c.hashCode() + (message.hashCode() * 31)) * 31;
        Throwable cause = getCause();
        if (cause != null) {
            i2 = cause.hashCode();
        } else {
            i2 = 0;
        }
        return hashCode + i2;
    }

    public final String toString() {
        return super.toString() + "; job=" + this.f6392c;
    }
}
