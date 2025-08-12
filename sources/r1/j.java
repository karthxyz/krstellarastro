package r1;

import e1.a;
import f1.b;
import f1.g;
import f1.l;
import m1.C0541v;

public final /* synthetic */ class j extends b implements a, j1.a {

    /* renamed from: o  reason: collision with root package name */
    public final boolean f6656o = false;

    public j(Object obj) {
        super(obj, C0541v.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", true);
    }

    public final Object a() {
        return this.f4900d.getClass().getSimpleName();
    }

    public final j1.a d() {
        if (!this.f6656o) {
            j1.a aVar = this.f4899c;
            if (aVar != null) {
                return aVar;
            }
            g();
            this.f4899c = this;
        }
        return this;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof j) {
            j jVar = (j) obj;
            if (!b().equals(jVar.b()) || !this.g.equals(jVar.g) || !this.f4902i.equals(jVar.f4902i) || !g.a(this.f4900d, jVar.f4900d)) {
                return false;
            }
            return true;
        } else if (obj instanceof j) {
            return obj.equals(d());
        } else {
            return false;
        }
    }

    public final j1.a g() {
        l.f4915a.getClass();
        return this;
    }

    public final int hashCode() {
        int hashCode = this.g.hashCode();
        return this.f4902i.hashCode() + ((hashCode + (b().hashCode() * 31)) * 31);
    }

    public final String toString() {
        j1.a d2 = d();
        if (d2 != this) {
            return d2.toString();
        }
        return com.google.common.math.a.j(new StringBuilder("property "), this.g, " (Kotlin reflection is not available)");
    }
}
