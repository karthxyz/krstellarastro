package g1;

import f1.g;
import java.util.Random;

public final class c extends a {

    /* renamed from: f  reason: collision with root package name */
    public final b f5001f = new ThreadLocal();

    public final Random c() {
        Object obj = this.f5001f.get();
        g.d(obj, "implStorage.get()");
        return (Random) obj;
    }
}
