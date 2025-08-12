package androidx.work.impl.foreground;

import B0.b;
import B0.c;
import B0.d;
import D0.o;
import android.app.NotificationManager;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import androidx.lifecycle.C0228w;
import f1.g;
import java.util.UUID;
import t0.C0402G;
import t0.k;
import t0.x;
import u0.u;

public class SystemForegroundService extends C0228w implements c {

    /* renamed from: i  reason: collision with root package name */
    public static final String f4079i = x.g("SystemFgService");

    /* renamed from: d  reason: collision with root package name */
    public boolean f4080d;

    /* renamed from: f  reason: collision with root package name */
    public d f4081f;
    public NotificationManager g;

    public final void a() {
        this.g = (NotificationManager) getApplicationContext().getSystemService("notification");
        d dVar = new d(getApplicationContext());
        this.f4081f = dVar;
        if (dVar.f88q != null) {
            x.e().c(d.f80r, "A callback already exists.");
        } else {
            dVar.f88q = this;
        }
    }

    public final void onCreate() {
        super.onCreate();
        a();
    }

    public final void onDestroy() {
        super.onDestroy();
        this.f4081f.d();
    }

    public final int onStartCommand(Intent intent, int i2, int i3) {
        super.onStartCommand(intent, i2, i3);
        boolean z2 = this.f4080d;
        String str = f4079i;
        if (z2) {
            x.e().f(str, "Re-initializing SystemForegroundService after a request to shut-down.");
            this.f4081f.d();
            a();
            this.f4080d = false;
        }
        if (intent == null) {
            return 3;
        }
        d dVar = this.f4081f;
        dVar.getClass();
        String action = intent.getAction();
        boolean equals = "ACTION_START_FOREGROUND".equals(action);
        String str2 = d.f80r;
        if (equals) {
            x e2 = x.e();
            e2.f(str2, "Started foreground service " + intent);
            dVar.f82d.d(new b(0, dVar, intent.getStringExtra("KEY_WORKSPEC_ID")));
        } else if (!"ACTION_NOTIFY".equals(action)) {
            if ("ACTION_CANCEL_WORK".equals(action)) {
                x e3 = x.e();
                e3.f(str2, "Stopping foreground work for " + intent);
                String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
                if (stringExtra == null || TextUtils.isEmpty(stringExtra)) {
                    return 3;
                }
                UUID fromString = UUID.fromString(stringExtra);
                u uVar = dVar.f81c;
                uVar.getClass();
                g.e(fromString, "id");
                k kVar = uVar.f5765q.f5457m;
                o oVar = (o) uVar.f5767s.f137c;
                g.d(oVar, "workManagerImpl.workTask…ecutor.serialTaskExecutor");
                C0402G.t(kVar, "CancelWorkById", oVar, new D0.c(0, uVar, fromString));
                return 3;
            } else if (!"ACTION_STOP_FOREGROUND".equals(action)) {
                return 3;
            } else {
                x.e().f(str2, "Stopping foreground service");
                c cVar = dVar.f88q;
                if (cVar == null) {
                    return 3;
                }
                SystemForegroundService systemForegroundService = (SystemForegroundService) cVar;
                systemForegroundService.f4080d = true;
                x.e().a(str, "Shutting down.");
                if (Build.VERSION.SDK_INT >= 26) {
                    systemForegroundService.stopForeground(true);
                }
                systemForegroundService.stopSelf();
                return 3;
            }
        }
        dVar.b(intent);
        return 3;
    }

    public final void onTimeout(int i2) {
        if (Build.VERSION.SDK_INT < 35) {
            this.f4081f.f(2048);
        }
    }

    public final void onTimeout(int i2, int i3) {
        this.f4081f.f(i3);
    }
}
