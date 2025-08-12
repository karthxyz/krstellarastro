package J;

import f1.g;

public final class e extends d {

    /* renamed from: c  reason: collision with root package name */
    public final Object f1650c = new Object();

    public e(int i2) {
        super(i2);
    }

    public final boolean a(Object obj) {
        boolean a3;
        g.e(obj, "instance");
        synchronized (this.f1650c) {
            a3 = super.a(obj);
        }
        return a3;
    }

    public final Object b() {
        Object b3;
        synchronized (this.f1650c) {
            b3 = super.b();
        }
        return b3;
    }
}
