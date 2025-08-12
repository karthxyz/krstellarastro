package i0;

import f1.g;
import java.util.List;

/* renamed from: i0.b  reason: case insensitive filesystem */
public final class C0343b {

    /* renamed from: a  reason: collision with root package name */
    public final String f5085a;

    /* renamed from: b  reason: collision with root package name */
    public final String f5086b;

    /* renamed from: c  reason: collision with root package name */
    public final String f5087c;

    /* renamed from: d  reason: collision with root package name */
    public final List f5088d;

    /* renamed from: e  reason: collision with root package name */
    public final List f5089e;

    public C0343b(String str, String str2, String str3, List list, List list2) {
        g.e(list, "columnNames");
        g.e(list2, "referenceColumnNames");
        this.f5085a = str;
        this.f5086b = str2;
        this.f5087c = str3;
        this.f5088d = list;
        this.f5089e = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0343b)) {
            return false;
        }
        C0343b bVar = (C0343b) obj;
        if (g.a(this.f5085a, bVar.f5085a) && g.a(this.f5086b, bVar.f5086b) && g.a(this.f5087c, bVar.f5087c) && g.a(this.f5088d, bVar.f5088d)) {
            return g.a(this.f5089e, bVar.f5089e);
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.f5086b.hashCode();
        int hashCode2 = this.f5087c.hashCode();
        int hashCode3 = this.f5088d.hashCode();
        return this.f5089e.hashCode() + ((hashCode3 + ((hashCode2 + ((hashCode + (this.f5085a.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ForeignKey{referenceTable='" + this.f5085a + "', onDelete='" + this.f5086b + " +', onUpdate='" + this.f5087c + "', columnNames=" + this.f5088d + ", referenceColumnNames=" + this.f5089e + '}';
    }
}
