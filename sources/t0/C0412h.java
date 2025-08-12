package t0;

import e1.l;
import f1.g;
import f1.h;
import java.util.Arrays;
import java.util.Map;
import s.f;

/* renamed from: t0.h  reason: case insensitive filesystem */
public final class C0412h extends h implements l {

    /* renamed from: d  reason: collision with root package name */
    public static final C0412h f5476d = new h(1);

    public final Object f(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        g.e(entry, "<name for destructuring parameter 0>");
        Object value = entry.getValue();
        StringBuilder c3 = f.c((String) entry.getKey(), " : ");
        if (value instanceof Object[]) {
            value = Arrays.toString((Object[]) value);
            g.d(value, "toString(this)");
        }
        c3.append(value);
        return c3.toString();
    }
}
