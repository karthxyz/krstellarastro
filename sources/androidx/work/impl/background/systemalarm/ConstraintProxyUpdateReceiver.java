package androidx.work.impl.background.systemalarm;

import A.a;
import H.m;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import t0.x;
import u0.u;

public class ConstraintProxyUpdateReceiver extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public static final String f4070a = x.g("ConstrntProxyUpdtRecvr");

    public final void onReceive(Context context, Intent intent) {
        String str;
        if (intent != null) {
            str = intent.getAction();
        } else {
            str = null;
        }
        if (!"androidx.work.impl.background.systemalarm.UpdateProxies".equals(str)) {
            x.e().a(f4070a, a.r("Ignoring unknown action ", str));
            return;
        }
        BroadcastReceiver.PendingResult goAsync = goAsync();
        u G2 = u.G(context);
        G2.f5767s.d(new m(intent, context, goAsync));
    }
}
