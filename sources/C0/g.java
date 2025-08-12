package C0;

public final class g {

    /* renamed from: a  reason: collision with root package name */
    public final String f133a;

    /* renamed from: b  reason: collision with root package name */
    public final int f134b;

    /* renamed from: c  reason: collision with root package name */
    public final int f135c;

    public g(String str, int i2, int i3) {
        f1.g.e(str, "workSpecId");
        this.f133a = str;
        this.f134b = i2;
        this.f135c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        if (f1.g.a(this.f133a, gVar.f133a) && this.f134b == gVar.f134b && this.f135c == gVar.f135c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((this.f133a.hashCode() * 31) + this.f134b) * 31) + this.f135c;
    }

    public final String toString() {
        return "SystemIdInfo(workSpecId=" + this.f133a + ", generation=" + this.f134b + ", systemId=" + this.f135c + ')';
    }
}
