package B0;

import C0.f;
import C0.j;
import C0.o;
import D0.p;
import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.work.impl.foreground.SystemForegroundService;
import com.google.common.math.a;
import f.O;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;
import m1.S;
import t0.m;
import t0.x;
import u0.C0428b;
import u0.C0437k;
import u0.u;
import y0.C0475b;
import y0.C0476c;
import y0.i;

public final class d implements i, C0428b {

    /* renamed from: r  reason: collision with root package name */
    public static final String f80r = x.g("SystemFgDispatcher");

    /* renamed from: c  reason: collision with root package name */
    public final u f81c;

    /* renamed from: d  reason: collision with root package name */
    public final C0.i f82d;

    /* renamed from: f  reason: collision with root package name */
    public final Object f83f = new Object();
    public j g;

    /* renamed from: i  reason: collision with root package name */
    public final LinkedHashMap f84i;

    /* renamed from: j  reason: collision with root package name */
    public final HashMap f85j;

    /* renamed from: o  reason: collision with root package name */
    public final HashMap f86o;

    /* renamed from: p  reason: collision with root package name */
    public final O f87p;

    /* renamed from: q  reason: collision with root package name */
    public c f88q;

    public d(Context context) {
        u G2 = u.G(context);
        this.f81c = G2;
        this.f82d = G2.f5767s;
        this.g = null;
        this.f84i = new LinkedHashMap();
        this.f86o = new HashMap();
        this.f85j = new HashMap();
        this.f87p = new O(G2.f5773y);
        G2.f5769u.a(this);
    }

    public static Intent a(Context context, j jVar, m mVar) {
        Intent intent = new Intent(context, SystemForegroundService.class);
        intent.setAction("ACTION_START_FOREGROUND");
        intent.putExtra("KEY_WORKSPEC_ID", jVar.f140a);
        intent.putExtra("KEY_GENERATION", jVar.f141b);
        intent.putExtra("KEY_NOTIFICATION_ID", mVar.f5484a);
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", mVar.f5485b);
        intent.putExtra("KEY_NOTIFICATION", mVar.f5486c);
        return intent;
    }

    public final void b(Intent intent) {
        if (this.f88q != null) {
            int i2 = 0;
            int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
            int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
            String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
            j jVar = new j(stringExtra, intent.getIntExtra("KEY_GENERATION", 0));
            Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
            x e2 = x.e();
            StringBuilder sb = new StringBuilder("Notifying with (id:");
            sb.append(intExtra);
            sb.append(", workSpecId: ");
            sb.append(stringExtra);
            sb.append(", notificationType :");
            e2.a(f80r, a.i(sb, intExtra2, ")"));
            if (notification != null) {
                m mVar = new m(intExtra, notification, intExtra2);
                LinkedHashMap linkedHashMap = this.f84i;
                linkedHashMap.put(jVar, mVar);
                m mVar2 = (m) linkedHashMap.get(this.g);
                if (mVar2 == null) {
                    this.g = jVar;
                } else {
                    ((SystemForegroundService) this.f88q).g.notify(intExtra, notification);
                    if (Build.VERSION.SDK_INT >= 29) {
                        for (Map.Entry value : linkedHashMap.entrySet()) {
                            i2 |= ((m) value.getValue()).f5485b;
                        }
                        mVar = new m(mVar2.f5484a, mVar2.f5486c, i2);
                    } else {
                        mVar = mVar2;
                    }
                }
                SystemForegroundService systemForegroundService = (SystemForegroundService) this.f88q;
                systemForegroundService.getClass();
                int i3 = Build.VERSION.SDK_INT;
                int i4 = mVar.f5484a;
                int i5 = mVar.f5485b;
                Notification notification2 = mVar.f5486c;
                if (i3 >= 31) {
                    f.b(systemForegroundService, i4, notification2, i5);
                } else if (i3 >= 29) {
                    e.a(systemForegroundService, i4, notification2, i5);
                } else {
                    systemForegroundService.startForeground(i4, notification2);
                }
            } else {
                throw new IllegalArgumentException("Notification passed in the intent was null.");
            }
        } else {
            throw new IllegalStateException("handleNotify was called on the destroyed dispatcher");
        }
    }

    public final void c(o oVar, C0476c cVar) {
        if (cVar instanceof C0475b) {
            String str = oVar.f151a;
            x.e().a(f80r, A.a.r("Constraints unmet for WorkSpec ", str));
            j p2 = f.p(oVar);
            int i2 = ((C0475b) cVar).f5916a;
            u uVar = this.f81c;
            uVar.getClass();
            uVar.f5767s.d(new p(uVar.f5769u, new C0437k(p2), true, i2));
        }
    }

    public final void d() {
        this.f88q = null;
        synchronized (this.f83f) {
            try {
                for (S a3 : this.f86o.values()) {
                    a3.a((CancellationException) null);
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        this.f81c.f5769u.g(this);
    }

    public final void e(j jVar, boolean z2) {
        S s2;
        Map.Entry entry;
        synchronized (this.f83f) {
            try {
                if (((o) this.f85j.remove(jVar)) != null) {
                    s2 = (S) this.f86o.remove(jVar);
                } else {
                    s2 = null;
                }
                if (s2 != null) {
                    s2.a((CancellationException) null);
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        m mVar = (m) this.f84i.remove(jVar);
        if (jVar.equals(this.g)) {
            if (this.f84i.size() > 0) {
                Iterator it = this.f84i.entrySet().iterator();
                do {
                    entry = (Map.Entry) it.next();
                } while (it.hasNext());
                this.g = (j) entry.getKey();
                if (this.f88q != null) {
                    m mVar2 = (m) entry.getValue();
                    c cVar = this.f88q;
                    int i2 = mVar2.f5484a;
                    int i3 = mVar2.f5485b;
                    Notification notification = mVar2.f5486c;
                    SystemForegroundService systemForegroundService = (SystemForegroundService) cVar;
                    systemForegroundService.getClass();
                    int i4 = Build.VERSION.SDK_INT;
                    if (i4 >= 31) {
                        f.b(systemForegroundService, i2, notification, i3);
                    } else if (i4 >= 29) {
                        e.a(systemForegroundService, i2, notification, i3);
                    } else {
                        systemForegroundService.startForeground(i2, notification);
                    }
                    ((SystemForegroundService) this.f88q).g.cancel(mVar2.f5484a);
                }
            } else {
                this.g = null;
            }
        }
        c cVar2 = this.f88q;
        if (mVar != null && cVar2 != null) {
            x.e().a(f80r, "Removing Notification (id: " + mVar.f5484a + ", workSpecId: " + jVar + ", notificationType: " + mVar.f5485b);
            ((SystemForegroundService) cVar2).g.cancel(mVar.f5484a);
        }
    }

    public final void f(int i2) {
        x.e().f(f80r, A.a.n(i2, "Foreground service timed out, FGS type: "));
        for (Map.Entry entry : this.f84i.entrySet()) {
            if (((m) entry.getValue()).f5485b == i2) {
                u uVar = this.f81c;
                uVar.getClass();
                uVar.f5767s.d(new p(uVar.f5769u, new C0437k((j) entry.getKey()), true, -128));
            }
        }
        c cVar = this.f88q;
        if (cVar != null) {
            SystemForegroundService systemForegroundService = (SystemForegroundService) cVar;
            systemForegroundService.f4080d = true;
            x.e().a(SystemForegroundService.f4079i, "Shutting down.");
            if (Build.VERSION.SDK_INT >= 26) {
                systemForegroundService.stopForeground(true);
            }
            systemForegroundService.stopSelf();
        }
    }
}
