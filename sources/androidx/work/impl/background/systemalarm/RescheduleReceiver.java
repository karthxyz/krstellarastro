package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import t0.x;
import u0.u;

public class RescheduleReceiver extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public static final String f4071a = x.g("RescheduleReceiver");

    public final void onReceive(Context context, Intent intent) {
        x e2 = x.e();
        String str = f4071a;
        e2.a(str, "Received intent " + intent);
        try {
            u G2 = u.G(context);
            BroadcastReceiver.PendingResult goAsync = goAsync();
            synchronized (u.f5762B) {
                BroadcastReceiver.PendingResult pendingResult = G2.f5772x;
                if (pendingResult != null) {
                    pendingResult.finish();
                }
                G2.f5772x = goAsync;
                if (G2.f5771w) {
                    goAsync.finish();
                    G2.f5772x = null;
                }
            }
        } catch (IllegalStateException e3) {
            x.e().d(f4071a, "Cannot reschedule jobs. WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e3);
        } catch (Throwable th) {
            throw th;
        }
    }
}
