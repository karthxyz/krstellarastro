package G;

import D0.h;
import android.os.LocaleList;
import java.util.Locale;

public final class m implements l {

    /* renamed from: a  reason: collision with root package name */
    public final LocaleList f288a;

    public m(Object obj) {
        this.f288a = h.f(obj);
    }

    public final String a() {
        return this.f288a.toLanguageTags();
    }

    public final Object b() {
        return this.f288a;
    }

    public final boolean equals(Object obj) {
        return this.f288a.equals(((l) obj).b());
    }

    public final Locale get(int i2) {
        return this.f288a.get(i2);
    }

    public final int hashCode() {
        return this.f288a.hashCode();
    }

    public final boolean isEmpty() {
        return this.f288a.isEmpty();
    }

    public final int size() {
        return this.f288a.size();
    }

    public final String toString() {
        return this.f288a.toString();
    }
}
