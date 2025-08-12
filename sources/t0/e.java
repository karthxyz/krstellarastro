package T0;

import f1.g;
import java.io.Serializable;

public final class e implements Serializable {

    /* renamed from: c  reason: collision with root package name */
    public final Throwable f1771c;

    public e(Throwable th) {
        g.e(th, "exception");
        this.f1771c = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e) {
            if (g.a(this.f1771c, ((e) obj).f1771c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f1771c.hashCode();
    }

    public final String toString() {
        return "Failure(" + this.f1771c + ')';
    }
}
