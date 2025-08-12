package androidx.lifecycle;

import java.io.Closeable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

public final class Y {

    /* renamed from: a  reason: collision with root package name */
    public final LinkedHashMap f3455a = new LinkedHashMap();

    public final void a() {
        for (U u2 : this.f3455a.values()) {
            u2.f3450c = true;
            HashMap hashMap = u2.f3448a;
            if (hashMap != null) {
                synchronized (hashMap) {
                    try {
                        for (Object a3 : u2.f3448a.values()) {
                            U.a(a3);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            LinkedHashSet linkedHashSet = u2.f3449b;
            if (linkedHashSet != null) {
                synchronized (linkedHashSet) {
                    try {
                        for (Closeable a4 : u2.f3449b) {
                            U.a(a4);
                        }
                    } finally {
                    }
                }
            }
            u2.b();
        }
        this.f3455a.clear();
    }
}
