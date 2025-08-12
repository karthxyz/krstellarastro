package androidx.lifecycle;

import l.C0368a;

public class B extends A {
    public void i(Object obj) {
        A.a("setValue");
        this.g++;
        this.f3397e = obj;
        c((C0231z) null);
    }

    public final void j(Object obj) {
        boolean z2;
        synchronized (this.f3393a) {
            if (this.f3398f == A.f3392k) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.f3398f = obj;
        }
        if (z2) {
            C0368a.E().F(this.f3401j);
        }
    }
}
