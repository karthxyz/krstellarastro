package f1;

public final class i implements c {

    /* renamed from: a  reason: collision with root package name */
    public final Class f4912a;

    public i(Class cls) {
        g.e(cls, "jClass");
        this.f4912a = cls;
    }

    public final Class a() {
        return this.f4912a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i) {
            if (g.a(this.f4912a, ((i) obj).f4912a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f4912a.hashCode();
    }

    public final String toString() {
        return this.f4912a.toString() + " (Kotlin reflection is not available)";
    }
}
