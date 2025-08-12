package f1;

import j1.a;

public abstract class f extends b implements e, a, T0.a {

    /* renamed from: o  reason: collision with root package name */
    public final int f4908o;

    /* renamed from: p  reason: collision with root package name */
    public final int f4909p;

    public f(int i2, Class cls, String str, String str2, int i3) {
        this(i2, a.f4898c, cls, str, str2, i3);
    }

    public final int c() {
        return this.f4908o;
    }

    public final a d() {
        l.f4915a.getClass();
        return this;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (!this.g.equals(fVar.g) || !this.f4902i.equals(fVar.f4902i) || this.f4909p != fVar.f4909p || this.f4908o != fVar.f4908o || !g.a(this.f4900d, fVar.f4900d) || !g.a(b(), fVar.b())) {
                return false;
            }
            return true;
        } else if (!(obj instanceof f)) {
            return false;
        } else {
            a aVar = this.f4899c;
            if (aVar == null) {
                d();
                this.f4899c = this;
                aVar = this;
            }
            return obj.equals(aVar);
        }
    }

    public final int hashCode() {
        int i2;
        if (b() == null) {
            i2 = 0;
        } else {
            i2 = b().hashCode() * 31;
        }
        return this.f4902i.hashCode() + ((this.g.hashCode() + i2) * 31);
    }

    public final String toString() {
        a aVar = this.f4899c;
        if (aVar == null) {
            d();
            this.f4899c = this;
            aVar = this;
        }
        if (aVar != this) {
            return aVar.toString();
        }
        String str = this.g;
        if ("<init>".equals(str)) {
            return "constructor (Kotlin reflection is not available)";
        }
        return A.a.s("function ", str, " (Kotlin reflection is not available)");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public f(int i2, Object obj, Class cls, String str, String str2, int i3) {
        super(obj, cls, str, str2, (i3 & 1) == 1);
        this.f4908o = i2;
        this.f4909p = 0;
    }
}
