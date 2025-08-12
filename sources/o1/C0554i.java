package o1;

import f1.g;

/* renamed from: o1.i  reason: case insensitive filesystem */
public final class C0554i extends C0555j {

    /* renamed from: a  reason: collision with root package name */
    public final Throwable f6499a;

    public C0554i(Throwable th) {
        this.f6499a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0554i) {
            if (g.a(this.f6499a, ((C0554i) obj).f6499a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Throwable th = this.f6499a;
        if (th != null) {
            return th.hashCode();
        }
        return 0;
    }

    public final String toString() {
        return "Closed(" + this.f6499a + ')';
    }
}
