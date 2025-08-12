package f1;

import T0.a;
import e1.l;
import e1.p;
import e1.q;
import e1.r;
import e1.t;

public abstract class n {
    public static void a(int i2, Object obj) {
        int i3;
        if (obj != null) {
            if (obj instanceof a) {
                if (obj instanceof e) {
                    i3 = ((e) obj).c();
                } else if (obj instanceof e1.a) {
                    i3 = 0;
                } else if (obj instanceof l) {
                    i3 = 1;
                } else if (obj instanceof p) {
                    i3 = 2;
                } else if (obj instanceof q) {
                    i3 = 3;
                } else if (obj instanceof r) {
                    i3 = 4;
                } else if (obj instanceof t) {
                    i3 = 6;
                } else {
                    i3 = -1;
                }
                if (i3 == i2) {
                    return;
                }
            }
            ClassCastException classCastException = new ClassCastException(com.google.common.math.a.h(obj.getClass().getName(), " cannot be cast to ", A.a.n(i2, "kotlin.jvm.functions.Function")));
            g.g(classCastException, n.class.getName());
            throw classCastException;
        }
    }
}
