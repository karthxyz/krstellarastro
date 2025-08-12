package D0;

import f1.g;
import t0.x;

public final class k {

    /* renamed from: b  reason: collision with root package name */
    public static final String f205b;

    /* renamed from: a  reason: collision with root package name */
    public final Object f206a;

    static {
        String g = x.g("NetworkRequestCompat");
        g.d(g, "tagWithPrefix(\"NetworkRequestCompat\")");
        f205b = g;
    }

    public k(Object obj) {
        this.f206a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof k) && g.a(this.f206a, ((k) obj).f206a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f206a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return "NetworkRequestCompat(wrapped=" + this.f206a + ')';
    }
}
