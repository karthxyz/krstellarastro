package y0;

/* renamed from: y0.b  reason: case insensitive filesystem */
public final class C0475b extends C0476c {

    /* renamed from: a  reason: collision with root package name */
    public final int f5916a;

    public C0475b(int i2) {
        this.f5916a = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof C0475b) && this.f5916a == ((C0475b) obj).f5916a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f5916a;
    }

    public final String toString() {
        return "ConstraintsNotMet(reason=" + this.f5916a + ')';
    }
}
