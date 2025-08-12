package r1;

import C0.f;
import W0.i;
import Y0.d;
import e1.l;
import m1.C0521a;
import m1.C0541v;

public class t extends C0521a implements d {
    public final W0.d g;

    public t(W0.d dVar, i iVar) {
        super(iVar, true);
        this.g = dVar;
    }

    public final boolean K() {
        return true;
    }

    public final d d() {
        W0.d dVar = this.g;
        if (dVar instanceof d) {
            return (d) dVar;
        }
        return null;
    }

    public void r(Object obj) {
        C0560a.i(f.r(this.g), C0541v.n(obj), (l) null);
    }

    public void s(Object obj) {
        this.g.i(C0541v.n(obj));
    }
}
