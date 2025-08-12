package M0;

import java.util.List;

public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final List f1694a;

    public b(List list) {
        if (list != null) {
            this.f1694a = list;
            return;
        }
        throw new NullPointerException("Null entries");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        return this.f1694a.equals(((b) obj).f1694a);
    }

    public final int hashCode() {
        return this.f1694a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "Tracestate{entries=" + this.f1694a + "}";
    }
}
