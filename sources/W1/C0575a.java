package w1;

import B1.C0492a;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: w1.a  reason: case insensitive filesystem */
public final class C0575a {

    /* renamed from: a  reason: collision with root package name */
    public final ConcurrentHashMap f6738a = new ConcurrentHashMap();

    public final void a(String str, C0492a aVar) {
        this.f6738a.put(str.toLowerCase(Locale.ENGLISH), aVar);
    }
}
