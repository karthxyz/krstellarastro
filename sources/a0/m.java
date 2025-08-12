package A0;

import C0.i;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import f1.g;
import t0.x;

public final class m extends e {
    public final ConnectivityManager g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public m(Context context, i iVar) {
        super(context, iVar);
        g.e(iVar, "taskExecutor");
        Object systemService = this.f12b.getSystemService("connectivity");
        g.c(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.g = (ConnectivityManager) systemService;
    }

    public final Object a() {
        return l.a(this.g);
    }

    public final IntentFilter e() {
        return new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
    }

    public final void f(Intent intent) {
        g.e(intent, "intent");
        if (g.a(intent.getAction(), "android.net.conn.CONNECTIVITY_CHANGE")) {
            x.e().a(l.f21a, "Network broadcast received");
            b(l.a(this.g));
        }
    }
}
