package androidx.lifecycle;

import C0.m;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import f1.g;

/* renamed from: androidx.lifecycle.w  reason: case insensitive filesystem */
public abstract class C0228w extends Service implements C0225t {

    /* renamed from: c  reason: collision with root package name */
    public final m f3480c = new m((C0225t) this);

    public final C0221o getLifecycle() {
        return (C0227v) this.f3480c.f145b;
    }

    public final IBinder onBind(Intent intent) {
        g.e(intent, "intent");
        this.f3480c.K0(C0219m.ON_START);
        return null;
    }

    public void onCreate() {
        this.f3480c.K0(C0219m.ON_CREATE);
        super.onCreate();
    }

    public void onDestroy() {
        C0219m mVar = C0219m.ON_STOP;
        m mVar2 = this.f3480c;
        mVar2.K0(mVar);
        mVar2.K0(C0219m.ON_DESTROY);
        super.onDestroy();
    }

    public final void onStart(Intent intent, int i2) {
        this.f3480c.K0(C0219m.ON_START);
        super.onStart(intent, i2);
    }

    public int onStartCommand(Intent intent, int i2, int i3) {
        return super.onStartCommand(intent, i2, i3);
    }
}
