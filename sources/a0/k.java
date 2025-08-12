package A0;

import C0.i;
import android.content.Context;
import android.net.ConnectivityManager;
import f1.g;
import t0.x;

public final class k extends h {

    /* renamed from: f  reason: collision with root package name */
    public final ConnectivityManager f20f;
    public final j g = new j(this);

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public k(Context context, i iVar) {
        super(context, iVar);
        g.e(iVar, "taskExecutor");
        Object systemService = this.f12b.getSystemService("connectivity");
        g.c(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.f20f = (ConnectivityManager) systemService;
    }

    public final Object a() {
        return l.a(this.f20f);
    }

    public final void c() {
        x xVar;
        try {
            x.e().a(l.f21a, "Registering network callback");
            ConnectivityManager connectivityManager = this.f20f;
            j jVar = this.g;
            g.e(connectivityManager, "<this>");
            g.e(jVar, "networkCallback");
            connectivityManager.registerDefaultNetworkCallback(jVar);
            return;
        } catch (IllegalArgumentException e2) {
            e = e2;
            xVar = x.e();
        } catch (SecurityException e3) {
            e = e3;
            xVar = x.e();
        }
        xVar.d(l.f21a, "Received exception while registering network callback", e);
    }

    public final void d() {
        x xVar;
        try {
            x.e().a(l.f21a, "Unregistering network callback");
            ConnectivityManager connectivityManager = this.f20f;
            j jVar = this.g;
            g.e(connectivityManager, "<this>");
            g.e(jVar, "networkCallback");
            connectivityManager.unregisterNetworkCallback(jVar);
            return;
        } catch (IllegalArgumentException e2) {
            e = e2;
            xVar = x.e();
        } catch (SecurityException e3) {
            e = e3;
            xVar = x.e();
        }
        xVar.d(l.f21a, "Received exception while unregistering network callback", e);
    }
}
