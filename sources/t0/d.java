package T0;

import f1.g;
import java.io.Serializable;

public final class d implements Serializable {

    /* renamed from: c  reason: collision with root package name */
    public final Object f1769c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f1770d;

    public d(Object obj, Object obj2) {
        this.f1769c = obj;
        this.f1770d = obj2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (g.a(this.f1769c, dVar.f1769c) && g.a(this.f1770d, dVar.f1770d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i2;
        int i3 = 0;
        Object obj = this.f1769c;
        if (obj == null) {
            i2 = 0;
        } else {
            i2 = obj.hashCode();
        }
        int i4 = i2 * 31;
        Object obj2 = this.f1770d;
        if (obj2 != null) {
            i3 = obj2.hashCode();
        }
        return i4 + i3;
    }

    public final String toString() {
        return "(" + this.f1769c + ", " + this.f1770d + ')';
    }
}
