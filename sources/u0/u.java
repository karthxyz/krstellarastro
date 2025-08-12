package u0;

import A0.o;
import C0.i;
import C0.l;
import C0.p;
import C0.q;
import D0.f;
import D0.n;
import F0.j;
import Y0.h;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.os.Build;
import android.os.Trace;
import android.support.v4.media.session.b;
import androidx.activity.e;
import androidx.work.impl.WorkDatabase;
import f1.g;
import java.util.List;
import m1.C0541v;
import m1.r;
import q1.d;
import r1.C0564e;
import t0.C0402G;
import t0.C0405a;
import t0.k;
import t0.x;

public final class u extends C0402G {

    /* renamed from: A  reason: collision with root package name */
    public static u f5761A = null;

    /* renamed from: B  reason: collision with root package name */
    public static final Object f5762B = new Object();

    /* renamed from: z  reason: collision with root package name */
    public static u f5763z = null;

    /* renamed from: p  reason: collision with root package name */
    public final Context f5764p;

    /* renamed from: q  reason: collision with root package name */
    public final C0405a f5765q;

    /* renamed from: r  reason: collision with root package name */
    public final WorkDatabase f5766r;

    /* renamed from: s  reason: collision with root package name */
    public final i f5767s;

    /* renamed from: t  reason: collision with root package name */
    public final List f5768t;

    /* renamed from: u  reason: collision with root package name */
    public final C0432f f5769u;

    /* renamed from: v  reason: collision with root package name */
    public final l f5770v;

    /* renamed from: w  reason: collision with root package name */
    public boolean f5771w = false;

    /* renamed from: x  reason: collision with root package name */
    public BroadcastReceiver.PendingResult f5772x;

    /* renamed from: y  reason: collision with root package name */
    public final o f5773y;

    static {
        x.g("WorkManagerImpl");
    }

    public u(Context context, C0405a aVar, i iVar, WorkDatabase workDatabase, List list, C0432f fVar, o oVar) {
        d dVar;
        C0405a aVar2 = aVar;
        i iVar2 = iVar;
        WorkDatabase workDatabase2 = workDatabase;
        List list2 = list;
        C0432f fVar2 = fVar;
        Context applicationContext = context.getApplicationContext();
        if (Build.VERSION.SDK_INT < 24 || !applicationContext.isDeviceProtectedStorage()) {
            x xVar = new x(aVar2.f5452h);
            synchronized (x.f5503b) {
                try {
                    if (x.f5504c == null) {
                        x.f5504c = xVar;
                    }
                } catch (Throwable th) {
                    while (true) {
                        throw th;
                    }
                }
            }
            this.f5764p = applicationContext;
            this.f5767s = iVar2;
            this.f5766r = workDatabase2;
            this.f5769u = fVar2;
            this.f5773y = oVar;
            this.f5765q = aVar2;
            this.f5768t = list2;
            r rVar = (r) iVar2.f138d;
            g.d(rVar, "taskExecutor.taskCoroutineDispatcher");
            C0564e a3 = C0541v.a(rVar);
            this.f5770v = new l(workDatabase2, 2);
            String str = C0436j.f5741a;
            fVar2.a(new C0435i((D0.o) iVar2.f137c, list2, aVar, workDatabase2));
            iVar2.d(new f(applicationContext, this));
            String str2 = C0442p.f5749a;
            if (n.a(applicationContext, aVar)) {
                q t2 = workDatabase.t();
                t2.getClass();
                p1.q qVar = new p1.q(new j(new g0.d(false, t2.f175a, new String[]{"workspec"}, new p(t2, g0.r.b(0, "SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1")), (W0.d) null), 1), new h(4, (W0.d) null), 0);
                if (qVar instanceof d) {
                    dVar = (d) qVar;
                    W0.i iVar3 = dVar.f6588a;
                    g.e(iVar3, "context");
                    if (!(g.a(iVar3, iVar3) && dVar.f6589b == 0 && 2 == dVar.f6590c)) {
                        dVar = dVar.c(iVar3, 0, 2);
                    }
                } else {
                    dVar = new q1.f(qVar, W0.j.f1848c, 0, 2);
                }
                C0541v.m(a3, (r) null, 0, new p1.j(new p1.q(b.k(dVar), new C0441o(applicationContext, (W0.d) null), 1), (W0.d) null), 3);
                return;
            }
            return;
        }
        throw new IllegalStateException("Cannot initialize WorkManager in direct boot mode");
    }

    public static u F() {
        synchronized (f5762B) {
            try {
                u uVar = f5763z;
                if (uVar != null) {
                    return uVar;
                }
                u uVar2 = f5761A;
                return uVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static u G(Context context) {
        u F;
        synchronized (f5762B) {
            try {
                F = F();
                if (F == null) {
                    context.getApplicationContext();
                    throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return F;
    }

    public final void H() {
        synchronized (f5762B) {
            try {
                this.f5771w = true;
                BroadcastReceiver.PendingResult pendingResult = this.f5772x;
                if (pendingResult != null) {
                    pendingResult.finish();
                    this.f5772x = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void I() {
        k kVar = this.f5765q.f5457m;
        e eVar = new e(this, 2);
        g.e(kVar, "<this>");
        boolean t2 = C0.f.t();
        if (t2) {
            try {
                Trace.beginSection(C0.f.D("ReschedulingWork"));
            } catch (Throwable th) {
                if (t2) {
                    Trace.endSection();
                }
                throw th;
            }
        }
        eVar.a();
        if (t2) {
            Trace.endSection();
        }
    }
}
