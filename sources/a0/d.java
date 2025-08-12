package A0;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.appcompat.view.menu.C0081d;
import f1.g;

public final class d extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f5b;

    public /* synthetic */ d(Object obj, int i2) {
        this.f4a = i2;
        this.f5b = obj;
    }

    public final void onReceive(Context context, Intent intent) {
        switch (this.f4a) {
            case 0:
                g.e(context, "context");
                g.e(intent, "intent");
                ((e) this.f5b).f(intent);
                return;
            default:
                ((C0081d) this.f5b).g();
                return;
        }
    }
}
