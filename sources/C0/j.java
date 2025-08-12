package C0;

import f1.g;

public final class j {

    /* renamed from: a  reason: collision with root package name */
    public final String f140a;

    /* renamed from: b  reason: collision with root package name */
    public final int f141b;

    public j(String str, int i2) {
        g.e(str, "workSpecId");
        this.f140a = str;
        this.f141b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        if (g.a(this.f140a, jVar.f140a) && this.f141b == jVar.f141b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (this.f140a.hashCode() * 31) + this.f141b;
    }

    public final String toString() {
        return "WorkGenerationalId(workSpecId=" + this.f140a + ", generation=" + this.f141b + ')';
    }
}
