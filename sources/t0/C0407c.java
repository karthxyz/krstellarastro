package t0;

import android.net.Uri;
import f1.g;

/* renamed from: t0.c  reason: case insensitive filesystem */
public final class C0407c {

    /* renamed from: a  reason: collision with root package name */
    public final Uri f5460a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f5461b;

    public C0407c(Uri uri, boolean z2) {
        this.f5460a = uri;
        this.f5461b = z2;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!g.a(C0407c.class, cls)) {
            return false;
        }
        g.c(obj, "null cannot be cast to non-null type androidx.work.Constraints.ContentUriTrigger");
        C0407c cVar = (C0407c) obj;
        if (g.a(this.f5460a, cVar.f5460a) && this.f5461b == cVar.f5461b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i2;
        int hashCode = this.f5460a.hashCode() * 31;
        if (this.f5461b) {
            i2 = 1231;
        } else {
            i2 = 1237;
        }
        return hashCode + i2;
    }
}
