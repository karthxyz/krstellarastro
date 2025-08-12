package J;

import java.util.Objects;

public final class b {

    /* renamed from: a  reason: collision with root package name */
    public final Object f1646a;

    /* renamed from: b  reason: collision with root package name */
    public final Object f1647b;

    public b(Object obj, Object obj2) {
        this.f1646a = obj;
        this.f1647b = obj2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (!Objects.equals(bVar.f1646a, this.f1646a) || !Objects.equals(bVar.f1647b, this.f1647b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i2;
        int i3 = 0;
        Object obj = this.f1646a;
        if (obj == null) {
            i2 = 0;
        } else {
            i2 = obj.hashCode();
        }
        Object obj2 = this.f1647b;
        if (obj2 != null) {
            i3 = obj2.hashCode();
        }
        return i3 ^ i2;
    }

    public final String toString() {
        return "Pair{" + this.f1646a + " " + this.f1647b + "}";
    }
}
