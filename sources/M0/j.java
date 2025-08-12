package M0;

import java.util.Arrays;

public final class j {

    /* renamed from: a  reason: collision with root package name */
    public static final j f1707a = new Object();

    /* JADX WARNING: type inference failed for: r0v1, types: [java.lang.Object, M0.j] */
    static {
        new r(r.f1724a);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        ((j) obj).getClass();
        n nVar = n.f1720c;
        if (nVar.equals(nVar)) {
            k kVar = k.f1708c;
            if (kVar.equals(kVar)) {
                o oVar = o.f1721b;
                if (oVar.equals(oVar)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{n.f1720c, k.f1708c, o.f1721b});
    }

    public final String toString() {
        return "SpanContext{traceId=" + n.f1720c + ", spanId=" + k.f1708c + ", traceOptions=" + o.f1721b + "}";
    }
}
