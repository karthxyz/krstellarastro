package C;

import android.graphics.Insets;

public final class f {

    /* renamed from: e  reason: collision with root package name */
    public static final f f92e = new f(0, 0, 0, 0);

    /* renamed from: a  reason: collision with root package name */
    public final int f93a;

    /* renamed from: b  reason: collision with root package name */
    public final int f94b;

    /* renamed from: c  reason: collision with root package name */
    public final int f95c;

    /* renamed from: d  reason: collision with root package name */
    public final int f96d;

    public f(int i2, int i3, int i4, int i5) {
        this.f93a = i2;
        this.f94b = i3;
        this.f95c = i4;
        this.f96d = i5;
    }

    public static f a(f fVar, f fVar2) {
        return b(Math.max(fVar.f93a, fVar2.f93a), Math.max(fVar.f94b, fVar2.f94b), Math.max(fVar.f95c, fVar2.f95c), Math.max(fVar.f96d, fVar2.f96d));
    }

    public static f b(int i2, int i3, int i4, int i5) {
        if (i2 == 0 && i3 == 0 && i4 == 0 && i5 == 0) {
            return f92e;
        }
        return new f(i2, i3, i4, i5);
    }

    public static f c(Insets insets) {
        return b(insets.left, insets.top, insets.right, insets.bottom);
    }

    public final Insets d() {
        return e.a(this.f93a, this.f94b, this.f95c, this.f96d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || f.class != obj.getClass()) {
            return false;
        }
        f fVar = (f) obj;
        if (this.f96d == fVar.f96d && this.f93a == fVar.f93a && this.f95c == fVar.f95c && this.f94b == fVar.f94b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((((this.f93a * 31) + this.f94b) * 31) + this.f95c) * 31) + this.f96d;
    }

    public final String toString() {
        return "Insets{left=" + this.f93a + ", top=" + this.f94b + ", right=" + this.f95c + ", bottom=" + this.f96d + '}';
    }
}
