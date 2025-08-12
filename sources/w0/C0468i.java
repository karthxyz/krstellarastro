package w0;

import C0.c;
import C0.e;
import C0.i;
import C0.j;
import D0.z;
import E0.a;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import androidx.activity.h;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import g0.q;
import java.util.ArrayList;
import java.util.Iterator;
import t0.C0405a;
import t0.x;
import u0.C0428b;
import u0.C0432f;
import u0.C0438l;
import u0.u;

/* renamed from: w0.i  reason: case insensitive filesystem */
public final class C0468i implements C0428b {

    /* renamed from: s  reason: collision with root package name */
    public static final String f5888s = x.g("SystemAlarmDispatcher");

    /* renamed from: c  reason: collision with root package name */
    public final Context f5889c;

    /* renamed from: d  reason: collision with root package name */
    public final i f5890d;

    /* renamed from: f  reason: collision with root package name */
    public final z f5891f;
    public final C0432f g;

    /* renamed from: i  reason: collision with root package name */
    public final u f5892i;

    /* renamed from: j  reason: collision with root package name */
    public final C0461b f5893j;

    /* renamed from: o  reason: collision with root package name */
    public final ArrayList f5894o = new ArrayList();

    /* renamed from: p  reason: collision with root package name */
    public Intent f5895p = null;

    /* renamed from: q  reason: collision with root package name */
    public C0467h f5896q;

    /* renamed from: r  reason: collision with root package name */
    public final e f5897r;

    public C0468i(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f5889c = applicationContext;
        int i2 = C0438l.f5743a;
        c cVar = new c(new q(1));
        u G2 = u.G(context);
        this.f5892i = G2;
        C0405a aVar = G2.f5765q;
        this.f5893j = new C0461b(applicationContext, aVar.f5449d, cVar);
        this.f5891f = new z(aVar.g);
        C0432f fVar = G2.f5769u;
        this.g = fVar;
        i iVar = G2.f5767s;
        this.f5890d = iVar;
        this.f5897r = new e(fVar, iVar);
        fVar.a(this);
    }

    public static void b() {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("Needs to be invoked on the main thread.");
        }
    }

    public final void a(int i2, Intent intent) {
        x e2 = x.e();
        String str = f5888s;
        e2.a(str, "Adding command " + intent + " (" + i2 + ")");
        b();
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            x.e().h(str, "Unknown command. Ignoring");
        } else if (!"ACTION_CONSTRAINTS_CHANGED".equals(action) || !c()) {
            intent.putExtra("KEY_START_ID", i2);
            synchronized (this.f5894o) {
                try {
                    boolean z2 = !this.f5894o.isEmpty();
                    this.f5894o.add(intent);
                    if (!z2) {
                        d();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final boolean c() {
        b();
        synchronized (this.f5894o) {
            try {
                Iterator it = this.f5894o.iterator();
                while (it.hasNext()) {
                    if ("ACTION_CONSTRAINTS_CHANGED".equals(((Intent) it.next()).getAction())) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        b();
        PowerManager.WakeLock a3 = D0.q.a(this.f5889c, "ProcessCommand");
        try {
            a3.acquire();
            this.f5892i.f5767s.d(new C0466g(this, 0));
        } finally {
            a3.release();
        }
    }

    public final void e(j jVar, boolean z2) {
        String str = C0461b.f5859j;
        Intent intent = new Intent(this.f5889c, SystemAlarmService.class);
        intent.setAction("ACTION_EXECUTION_COMPLETED");
        intent.putExtra("KEY_NEEDS_RESCHEDULE", z2);
        C0461b.d(intent, jVar);
        ((a) this.f5890d.g).execute(new h(0, (Object) this, (Object) intent, 3));
    }
}
