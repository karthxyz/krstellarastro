package m1;

import e1.l;
import f1.g;

/* renamed from: m1.n  reason: case insensitive filesystem */
public final class C0534n {

    /* renamed from: a  reason: collision with root package name */
    public final Object f6431a;

    /* renamed from: b  reason: collision with root package name */
    public final l f6432b;

    public C0534n(Object obj, l lVar) {
        this.f6431a = obj;
        this.f6432b = lVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0534n)) {
            return false;
        }
        C0534n nVar = (C0534n) obj;
        if (g.a(this.f6431a, nVar.f6431a) && g.a(this.f6432b, nVar.f6432b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i2;
        Object obj = this.f6431a;
        if (obj == null) {
            i2 = 0;
        } else {
            i2 = obj.hashCode();
        }
        return this.f6432b.hashCode() + (i2 * 31);
    }

    public final String toString() {
        return "CompletedWithCancellation(result=" + this.f6431a + ", onCancellation=" + this.f6432b + ')';
    }
}
