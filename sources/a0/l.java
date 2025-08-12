package A0;

import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import f1.g;
import t0.x;
import y0.C0481h;

public abstract class l {

    /* renamed from: a  reason: collision with root package name */
    public static final String f21a;

    static {
        String g = x.g("NetworkStateTracker");
        g.d(g, "tagWithPrefix(\"NetworkStateTracker\")");
        f21a = g;
    }

    public static final C0481h a(ConnectivityManager connectivityManager) {
        boolean z2;
        boolean z3;
        g.e(connectivityManager, "<this>");
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        boolean z4 = true;
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            z2 = false;
        } else {
            z2 = true;
        }
        try {
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            if (networkCapabilities != null) {
                z3 = networkCapabilities.hasCapability(16);
                boolean isActiveNetworkMetered = connectivityManager.isActiveNetworkMetered();
                if (activeNetworkInfo == null || activeNetworkInfo.isRoaming()) {
                    z4 = false;
                }
                return new C0481h(z2, z3, isActiveNetworkMetered, z4);
            }
        } catch (SecurityException e2) {
            x.e().d(f21a, "Unable to validate active network", e2);
        }
        z3 = false;
        boolean isActiveNetworkMetered2 = connectivityManager.isActiveNetworkMetered();
        z4 = false;
        return new C0481h(z2, z3, isActiveNetworkMetered2, z4);
    }
}
