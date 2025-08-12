package y0;

import C0.o;
import W0.d;
import W0.j;
import android.net.ConnectivityManager;
import f1.g;
import p1.c;
import t0.C0408d;
import z0.e;

/* renamed from: y0.g  reason: case insensitive filesystem */
public final class C0480g implements e {

    /* renamed from: a  reason: collision with root package name */
    public final ConnectivityManager f5927a;

    /* renamed from: b  reason: collision with root package name */
    public final long f5928b = 1000;

    public C0480g(ConnectivityManager connectivityManager) {
        this.f5927a = connectivityManager;
    }

    public final c a(C0408d dVar) {
        g.e(dVar, "constraints");
        return new c(new C0479f(dVar, this, (d) null), j.f1848c, -2, 1);
    }

    public final boolean b(o oVar) {
        if (!c(oVar)) {
            return false;
        }
        throw new IllegalStateException("isCurrentlyConstrained() must never be called onNetworkRequestConstraintController. isCurrentlyConstrained() is called only on older platforms where NetworkRequest isn't supported");
    }

    public final boolean c(o oVar) {
        g.e(oVar, "workSpec");
        if (oVar.f159j.d() != null) {
            return true;
        }
        return false;
    }
}
