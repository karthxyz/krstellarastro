package o1;

import f1.g;

/* renamed from: o1.k  reason: case insensitive filesystem */
public final class C0556k {

    /* renamed from: b  reason: collision with root package name */
    public static final C0555j f6500b = new Object();

    /* renamed from: a  reason: collision with root package name */
    public final Object f6501a;

    public /* synthetic */ C0556k(Object obj) {
        this.f6501a = obj;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0556k)) {
            return false;
        }
        if (!g.a(this.f6501a, ((C0556k) obj).f6501a)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        Object obj = this.f6501a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.f6501a;
        if (obj instanceof C0554i) {
            return ((C0554i) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
