package y0;

import T0.i;
import android.net.ConnectivityManager;
import e1.a;
import e1.l;
import f1.h;
import f1.j;
import java.io.Serializable;
import java.util.LinkedHashMap;
import t0.x;

/* renamed from: y0.d  reason: case insensitive filesystem */
public final class C0477d extends h implements a {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f5917d;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ ConnectivityManager f5918f;
    public final /* synthetic */ Object g;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ ConnectivityManager.NetworkCallback f5919i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0477d(Serializable serializable, ConnectivityManager connectivityManager, ConnectivityManager.NetworkCallback networkCallback, int i2) {
        super(0);
        this.f5917d = i2;
        this.g = serializable;
        this.f5918f = connectivityManager;
        this.f5919i = networkCallback;
    }

    public final Object a() {
        switch (this.f5917d) {
            case 0:
                if (((j) this.g).f4913c) {
                    x.e().a(n.f5944a, "NetworkRequestConstraintController unregister callback");
                    this.f5918f.unregisterNetworkCallback((A0.j) this.f5919i);
                }
                return i.f1776a;
            default:
                Object obj = j.f5934b;
                l lVar = (l) this.g;
                ConnectivityManager connectivityManager = this.f5918f;
                j jVar = (j) this.f5919i;
                synchronized (obj) {
                    LinkedHashMap linkedHashMap = j.f5935c;
                    linkedHashMap.remove(lVar);
                    if (linkedHashMap.isEmpty()) {
                        x.e().a(n.f5944a, "NetworkRequestConstraintController unregister shared callback");
                        connectivityManager.unregisterNetworkCallback(jVar);
                    }
                }
                return i.f1776a;
        }
    }
}
