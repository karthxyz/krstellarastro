package androidx.work.impl.diagnostics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.workers.DiagnosticsWorker;
import f1.g;
import t0.x;
import t0.y;
import t0.z;
import u0.u;

public class DiagnosticsReceiver extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public static final String f4078a = x.g("DiagnosticsRcvr");

    public final void onReceive(Context context, Intent intent) {
        if (intent != null) {
            x e2 = x.e();
            String str = f4078a;
            e2.a(str, "Requesting diagnostics");
            try {
                g.e(context, "context");
                u.G(context).m((z) new y(DiagnosticsWorker.class, 0).b());
            } catch (IllegalStateException e3) {
                x.e().d(str, "WorkManager is not initialized", e3);
            }
        }
    }
}
