package y0;

import U0.f;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import e1.l;
import f1.g;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import t0.x;

public final class j extends ConnectivityManager.NetworkCallback {

    /* renamed from: a  reason: collision with root package name */
    public static final j f5933a = new ConnectivityManager.NetworkCallback();

    /* renamed from: b  reason: collision with root package name */
    public static final Object f5934b = new Object();

    /* renamed from: c  reason: collision with root package name */
    public static final LinkedHashMap f5935c = new LinkedHashMap();

    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        List<Map.Entry> Q2;
        Object obj;
        g.e(network, "network");
        g.e(networkCapabilities, "networkCapabilities");
        x.e().a(n.f5944a, "NetworkRequestConstraintController onCapabilitiesChanged callback");
        synchronized (f5934b) {
            Q2 = f.Q(f5935c.entrySet());
        }
        for (Map.Entry entry : Q2) {
            l lVar = (l) entry.getKey();
            if (((NetworkRequest) entry.getValue()).canBeSatisfiedBy(networkCapabilities)) {
                obj = C0474a.f5915a;
            } else {
                obj = new C0475b(7);
            }
            lVar.f(obj);
        }
    }

    public final void onLost(Network network) {
        List<l> Q2;
        g.e(network, "network");
        x.e().a(n.f5944a, "NetworkRequestConstraintController onLost callback");
        synchronized (f5934b) {
            Q2 = f.Q(f5935c.keySet());
        }
        for (l f2 : Q2) {
            f2.f(new C0475b(7));
        }
    }
}
