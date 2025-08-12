package C0;

import f1.g;

public final class d {

    /* renamed from: a  reason: collision with root package name */
    public final String f124a;

    /* renamed from: b  reason: collision with root package name */
    public final Long f125b;

    public d(String str, Long l2) {
        this.f124a = str;
        this.f125b = l2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (g.a(this.f124a, dVar.f124a) && g.a(this.f125b, dVar.f125b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i2;
        int hashCode = this.f124a.hashCode() * 31;
        Long l2 = this.f125b;
        if (l2 == null) {
            i2 = 0;
        } else {
            i2 = l2.hashCode();
        }
        return hashCode + i2;
    }

    public final String toString() {
        return "Preference(key=" + this.f124a + ", value=" + this.f125b + ')';
    }
}
