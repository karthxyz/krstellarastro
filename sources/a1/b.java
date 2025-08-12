package a1;

import f1.g;

public class b extends Z0.b {
    public final void a(Throwable th, Throwable th2) {
        g.e(th, "cause");
        g.e(th2, "exception");
        Integer num = a.f1881a;
        if (num == null || num.intValue() >= 19) {
            th.addSuppressed(th2);
        } else {
            super.a(th, th2);
        }
    }
}
