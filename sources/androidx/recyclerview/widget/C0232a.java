package androidx.recyclerview.widget;

/* renamed from: androidx.recyclerview.widget.a  reason: case insensitive filesystem */
public final class C0232a {

    /* renamed from: a  reason: collision with root package name */
    public int f3564a;

    /* renamed from: b  reason: collision with root package name */
    public int f3565b;

    /* renamed from: c  reason: collision with root package name */
    public Object f3566c;

    /* renamed from: d  reason: collision with root package name */
    public int f3567d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0232a)) {
            return false;
        }
        C0232a aVar = (C0232a) obj;
        int i2 = this.f3564a;
        if (i2 != aVar.f3564a) {
            return false;
        }
        if (i2 == 8 && Math.abs(this.f3567d - this.f3565b) == 1 && this.f3567d == aVar.f3565b && this.f3565b == aVar.f3567d) {
            return true;
        }
        if (this.f3567d != aVar.f3567d || this.f3565b != aVar.f3565b) {
            return false;
        }
        Object obj2 = this.f3566c;
        Object obj3 = aVar.f3566c;
        if (obj2 != null) {
            if (!obj2.equals(obj3)) {
                return false;
            }
        } else if (obj3 != null) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return (((this.f3564a * 31) + this.f3565b) * 31) + this.f3567d;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[");
        int i2 = this.f3564a;
        if (i2 == 1) {
            str = "add";
        } else if (i2 == 2) {
            str = "rm";
        } else if (i2 == 4) {
            str = "up";
        } else if (i2 != 8) {
            str = "??";
        } else {
            str = "mv";
        }
        sb.append(str);
        sb.append(",s:");
        sb.append(this.f3565b);
        sb.append("c:");
        sb.append(this.f3567d);
        sb.append(",p:");
        sb.append(this.f3566c);
        sb.append("]");
        return sb.toString();
    }
}
