package C0;

import com.google.common.math.a;
import f1.g;
import s.f;

public final class n {

    /* renamed from: a  reason: collision with root package name */
    public String f148a;

    /* renamed from: b  reason: collision with root package name */
    public int f149b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        if (g.a(this.f148a, nVar.f148a) && this.f149b == nVar.f149b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return f.d(this.f149b) + (this.f148a.hashCode() * 31);
    }

    public final String toString() {
        return "IdAndState(id=" + this.f148a + ", state=" + a.u(this.f149b) + ')';
    }
}
