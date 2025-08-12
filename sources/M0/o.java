package M0;

import java.util.Arrays;

public final class o {

    /* renamed from: b  reason: collision with root package name */
    public static final o f1721b = new o((byte) 0);

    /* renamed from: a  reason: collision with root package name */
    public final byte f1722a;

    public o(byte b3) {
        this.f1722a = b3;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        if (this.f1722a == ((o) obj).f1722a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new byte[]{this.f1722a});
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TraceOptions{sampled=");
        boolean z2 = true;
        if ((this.f1722a & 1) == 0) {
            z2 = false;
        }
        sb.append(z2);
        sb.append("}");
        return sb.toString();
    }
}
