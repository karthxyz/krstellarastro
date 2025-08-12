package androidx.work.impl.utils;

import D0.f;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import t0.x;

public class ForceStopRunnable$BroadcastReceiver extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public static final String f4082a = x.g("ForceStopRunnable$Rcvr");

    public final void onReceive(Context context, Intent intent) {
        if (intent != null && "ACTION_FORCE_STOP_RESCHEDULE".equals(intent.getAction())) {
            if (x.e().f5505a <= 2) {
                Log.v(f4082a, "Rescheduling alarm that keeps track of force-stops.");
            }
            f.c(context);
        }
    }
}
