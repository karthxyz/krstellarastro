package A0;

import C0.i;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import f1.g;
import t0.x;

public abstract class e extends h {

    /* renamed from: f  reason: collision with root package name */
    public final d f6f = new d(this, 0);

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public e(Context context, i iVar) {
        super(context, iVar);
        g.e(iVar, "taskExecutor");
    }

    public final void c() {
        x.e().a(f.f7a, getClass().getSimpleName().concat(": registering receiver"));
        this.f12b.registerReceiver(this.f6f, e());
    }

    public final void d() {
        x.e().a(f.f7a, getClass().getSimpleName().concat(": unregistering receiver"));
        this.f12b.unregisterReceiver(this.f6f);
    }

    public abstract IntentFilter e();

    public abstract void f(Intent intent);
}
