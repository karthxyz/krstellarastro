package L1;

import B1.C0492a;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: L1.c  reason: case insensitive filesystem */
public final class C0515c {

    /* renamed from: a  reason: collision with root package name */
    public final ConcurrentHashMap f6036a = new ConcurrentHashMap();

    public final void a(String str, C0492a aVar) {
        this.f6036a.put(str.toLowerCase(Locale.ENGLISH), aVar);
    }
}
