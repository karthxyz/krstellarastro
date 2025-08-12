package Z0;

import f1.g;
import g1.c;
import g1.e;
import java.lang.reflect.Method;

public class b {
    public void a(Throwable th, Throwable th2) {
        g.e(th, "cause");
        g.e(th2, "exception");
        Method method = a.f1875a;
        if (method != null) {
            method.invoke(th, new Object[]{th2});
        }
    }

    public e b() {
        return new c();
    }
}
