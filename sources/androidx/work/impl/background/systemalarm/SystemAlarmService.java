package androidx.work.impl.background.systemalarm;

import D0.q;
import D0.r;
import android.content.Intent;
import android.os.PowerManager;
import androidx.lifecycle.C0228w;
import java.util.LinkedHashMap;
import java.util.Map;
import t0.x;
import w0.C0467h;
import w0.C0468i;

public class SystemAlarmService extends C0228w implements C0467h {
    public static final String g = x.g("SystemAlarmService");

    /* renamed from: d  reason: collision with root package name */
    public C0468i f4072d;

    /* renamed from: f  reason: collision with root package name */
    public boolean f4073f;

    public final void a() {
        this.f4073f = true;
        x.e().a(g, "All commands completed in dispatcher");
        String str = q.f217a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        synchronized (r.f218a) {
            linkedHashMap.putAll(r.f219b);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) entry.getKey();
            String str2 = (String) entry.getValue();
            if (wakeLock != null && wakeLock.isHeld()) {
                x e2 = x.e();
                String str3 = q.f217a;
                e2.h(str3, "WakeLock held for " + str2);
            }
        }
        stopSelf();
    }

    public final void onCreate() {
        super.onCreate();
        C0468i iVar = new C0468i(this);
        this.f4072d = iVar;
        if (iVar.f5896q != null) {
            x.e().c(C0468i.f5888s, "A completion listener for SystemAlarmDispatcher already exists.");
        } else {
            iVar.f5896q = this;
        }
        this.f4073f = false;
    }

    public final void onDestroy() {
        super.onDestroy();
        this.f4073f = true;
        C0468i iVar = this.f4072d;
        iVar.getClass();
        x.e().a(C0468i.f5888s, "Destroying SystemAlarmDispatcher");
        iVar.g.g(iVar);
        iVar.f5896q = null;
    }

    public final int onStartCommand(Intent intent, int i2, int i3) {
        super.onStartCommand(intent, i2, i3);
        if (this.f4073f) {
            x.e().f(g, "Re-initializing SystemAlarmDispatcher after a request to shut-down.");
            C0468i iVar = this.f4072d;
            iVar.getClass();
            x e2 = x.e();
            String str = C0468i.f5888s;
            e2.a(str, "Destroying SystemAlarmDispatcher");
            iVar.g.g(iVar);
            iVar.f5896q = null;
            C0468i iVar2 = new C0468i(this);
            this.f4072d = iVar2;
            if (iVar2.f5896q != null) {
                x.e().c(str, "A completion listener for SystemAlarmDispatcher already exists.");
            } else {
                iVar2.f5896q = this;
            }
            this.f4073f = false;
        }
        if (intent == null) {
            return 3;
        }
        this.f4072d.a(i3, intent);
        return 3;
    }
}
