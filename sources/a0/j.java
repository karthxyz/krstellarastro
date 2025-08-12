package A0;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import e1.l;
import f1.g;
import n1.c;
import t0.x;
import y0.C0474a;
import y0.C0475b;
import y0.C0481h;
import y0.n;

public final class j extends ConnectivityManager.NetworkCallback {

    /* renamed from: c  reason: collision with root package name */
    public static final /* synthetic */ int f17c = 0;

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f18a = 0;

    /* renamed from: b  reason: collision with root package name */
    public final Object f19b;

    public j(k kVar) {
        this.f19b = kVar;
    }

    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        C0481h hVar;
        switch (this.f18a) {
            case 0:
                g.e(network, "network");
                g.e(networkCapabilities, "capabilities");
                x e2 = x.e();
                String str = l.f21a;
                e2.a(str, "Network capabilities changed: " + networkCapabilities);
                int i2 = Build.VERSION.SDK_INT;
                k kVar = (k) this.f19b;
                if (i2 >= 28) {
                    hVar = new C0481h(networkCapabilities.hasCapability(12), networkCapabilities.hasCapability(16), !networkCapabilities.hasCapability(11), networkCapabilities.hasCapability(18));
                } else {
                    hVar = l.a(kVar.f20f);
                }
                kVar.b(hVar);
                return;
            default:
                g.e(network, "network");
                g.e(networkCapabilities, "networkCapabilities");
                x.e().a(n.f5944a, "NetworkRequestConstraintController onCapabilitiesChanged callback");
                ((l) this.f19b).f(C0474a.f5915a);
                return;
        }
    }

    public final void onLost(Network network) {
        switch (this.f18a) {
            case 0:
                g.e(network, "network");
                x.e().a(l.f21a, "Network connection lost");
                k kVar = (k) this.f19b;
                kVar.b(l.a(kVar.f20f));
                return;
            default:
                g.e(network, "network");
                x.e().a(n.f5944a, "NetworkRequestConstraintController onLost callback");
                ((l) this.f19b).f(new C0475b(7));
                return;
        }
    }

    public j(c cVar) {
        this.f19b = cVar;
    }
}
