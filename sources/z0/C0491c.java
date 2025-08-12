package z0;

import A0.h;
import C0.o;
import W0.d;
import W0.j;
import f1.g;
import p1.c;
import t0.C0408d;

/* renamed from: z0.c  reason: case insensitive filesystem */
public abstract class C0491c implements e {

    /* renamed from: a  reason: collision with root package name */
    public final h f5986a;

    public C0491c(h hVar) {
        g.e(hVar, "tracker");
        this.f5986a = hVar;
    }

    public final c a(C0408d dVar) {
        g.e(dVar, "constraints");
        return new c(new C0490b(this, (d) null), j.f1848c, -2, 1);
    }

    public final boolean b(o oVar) {
        if (!c(oVar) || !e(this.f5986a.a())) {
            return false;
        }
        return true;
    }

    public abstract int d();

    public abstract boolean e(Object obj);
}
