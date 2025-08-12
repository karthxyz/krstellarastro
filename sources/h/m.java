package H;

import B0.b;
import J.a;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver;
import java.util.concurrent.Callable;
import t0.x;

public final class m implements Runnable {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f327c = 0;

    /* renamed from: d  reason: collision with root package name */
    public Object f328d;

    /* renamed from: f  reason: collision with root package name */
    public Object f329f;
    public Object g;

    public /* synthetic */ m() {
    }

    public final void run() {
        Object obj;
        switch (this.f327c) {
            case 0:
                try {
                    obj = ((Callable) this.f328d).call();
                } catch (Exception unused) {
                    obj = null;
                }
                ((Handler) this.g).post(new b((a) this.f329f, 3, obj, false));
                return;
            default:
                BroadcastReceiver.PendingResult pendingResult = (BroadcastReceiver.PendingResult) this.g;
                Context context = (Context) this.f329f;
                Intent intent = (Intent) this.f328d;
                try {
                    boolean booleanExtra = intent.getBooleanExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", false);
                    boolean booleanExtra2 = intent.getBooleanExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", false);
                    boolean booleanExtra3 = intent.getBooleanExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", false);
                    boolean booleanExtra4 = intent.getBooleanExtra("KEY_NETWORK_STATE_PROXY_ENABLED", false);
                    x.e().a(ConstraintProxyUpdateReceiver.f4070a, "Updating proxies: (BatteryNotLowProxy (" + booleanExtra + "), BatteryChargingProxy (" + booleanExtra2 + "), StorageNotLowProxy (" + booleanExtra3 + "), NetworkStateProxy (" + booleanExtra4 + "), ");
                    D0.m.a(context, ConstraintProxy$BatteryNotLowProxy.class, booleanExtra);
                    D0.m.a(context, ConstraintProxy$BatteryChargingProxy.class, booleanExtra2);
                    D0.m.a(context, ConstraintProxy$StorageNotLowProxy.class, booleanExtra3);
                    D0.m.a(context, ConstraintProxy$NetworkStateProxy.class, booleanExtra4);
                    return;
                } finally {
                    pendingResult.finish();
                }
        }
    }

    public m(Intent intent, Context context, BroadcastReceiver.PendingResult pendingResult) {
        this.f328d = intent;
        this.f329f = context;
        this.g = pendingResult;
    }
}
