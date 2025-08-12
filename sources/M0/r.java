package M0;

import java.util.Collections;
import java.util.List;
import t0.C0402G;

public final class r {

    /* renamed from: a  reason: collision with root package name */
    public static final b f1724a;

    static {
        List emptyList = Collections.emptyList();
        if (emptyList.size() <= 32) {
            f1724a = new b(Collections.unmodifiableList(emptyList));
            return;
        }
        throw new IllegalStateException("Invalid size");
    }

    public r(b bVar) {
        C0402G.d(bVar, "parent");
    }
}
