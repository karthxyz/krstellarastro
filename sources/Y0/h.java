package Y0;

import W0.d;
import f1.e;
import f1.g;
import f1.l;
import f1.m;

public abstract class h extends c implements e {
    public final int g;

    public h(int i2, d dVar) {
        super(dVar);
        this.g = i2;
    }

    public final int c() {
        return this.g;
    }

    public final String toString() {
        if (this.f1869c != null) {
            return super.toString();
        }
        l.f4915a.getClass();
        String a3 = m.a(this);
        g.d(a3, "renderLambdaToString(this)");
        return a3;
    }
}
