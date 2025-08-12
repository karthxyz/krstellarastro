package w0;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import t0.x;

/* renamed from: w0.c  reason: case insensitive filesystem */
public abstract class C0462c extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public static final String f5864a = x.g("ConstraintProxy");

    public final void onReceive(Context context, Intent intent) {
        x e2 = x.e();
        e2.a(f5864a, "onReceive : " + intent);
        String str = C0461b.f5859j;
        Intent intent2 = new Intent(context, SystemAlarmService.class);
        intent2.setAction("ACTION_CONSTRAINTS_CHANGED");
        context.startService(intent2);
    }
}
