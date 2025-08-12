package M0;

import com.google.common.math.a;

public final class n implements Comparable {

    /* renamed from: c  reason: collision with root package name */
    public static final n f1720c = new Object();

    public final int compareTo(Object obj) {
        ((n) obj).getClass();
        return 0;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        ((n) obj).getClass();
        return true;
    }

    public final int hashCode() {
        int i2 = (int) 0;
        return ((31 + i2) * 31) + i2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TraceId{traceId=");
        char[] cArr = new char[32];
        c.b(cArr, 0);
        c.b(cArr, 16);
        return a.j(sb, new String(cArr), "}");
    }
}
