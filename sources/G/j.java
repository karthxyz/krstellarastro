package G;

import android.os.Build;
import java.util.Locale;

public final class j {

    /* renamed from: b  reason: collision with root package name */
    public static final j f283b = a(new Locale[0]);

    /* renamed from: a  reason: collision with root package name */
    public final l f284a;

    public j(l lVar) {
        this.f284a = lVar;
    }

    public static j a(Locale... localeArr) {
        if (Build.VERSION.SDK_INT >= 24) {
            return new j(new m(i.a(localeArr)));
        }
        return new j(new k(localeArr));
    }

    public static j b(String str) {
        if (str == null || str.isEmpty()) {
            return f283b;
        }
        String[] split = str.split(",", -1);
        int length = split.length;
        Locale[] localeArr = new Locale[length];
        for (int i2 = 0; i2 < length; i2++) {
            localeArr[i2] = h.a(split[i2]);
        }
        return a(localeArr);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j) {
            if (this.f284a.equals(((j) obj).f284a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f284a.hashCode();
    }

    public final String toString() {
        return this.f284a.toString();
    }
}
