package w0;

import C0.j;
import C0.s;
import D0.o;
import D0.q;
import D0.x;
import D0.y;
import D0.z;
import E0.a;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.PowerManager;
import androidx.activity.h;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import f.O;
import java.util.concurrent.CancellationException;
import m1.S;
import m1.r;
import s.f;
import u0.C0437k;
import y0.C0474a;
import y0.C0476c;
import y0.i;
import y0.n;

/* renamed from: w0.f  reason: case insensitive filesystem */
public final class C0465f implements i, x {

    /* renamed from: w  reason: collision with root package name */
    public static final String f5872w = t0.x.g("DelayMetCommandHandler");

    /* renamed from: c  reason: collision with root package name */
    public final Context f5873c;

    /* renamed from: d  reason: collision with root package name */
    public final int f5874d;

    /* renamed from: f  reason: collision with root package name */
    public final j f5875f;
    public final C0468i g;

    /* renamed from: i  reason: collision with root package name */
    public final O f5876i;

    /* renamed from: j  reason: collision with root package name */
    public final Object f5877j = new Object();

    /* renamed from: o  reason: collision with root package name */
    public int f5878o = 0;

    /* renamed from: p  reason: collision with root package name */
    public final o f5879p;

    /* renamed from: q  reason: collision with root package name */
    public final a f5880q;

    /* renamed from: r  reason: collision with root package name */
    public PowerManager.WakeLock f5881r;

    /* renamed from: s  reason: collision with root package name */
    public boolean f5882s = false;

    /* renamed from: t  reason: collision with root package name */
    public final C0437k f5883t;

    /* renamed from: u  reason: collision with root package name */
    public final r f5884u;

    /* renamed from: v  reason: collision with root package name */
    public volatile S f5885v;

    public C0465f(Context context, int i2, C0468i iVar, C0437k kVar) {
        this.f5873c = context;
        this.f5874d = i2;
        this.g = iVar;
        this.f5875f = kVar.f5742a;
        this.f5883t = kVar;
        A0.o oVar = iVar.f5892i.f5773y;
        C0.i iVar2 = iVar.f5890d;
        this.f5879p = (o) iVar2.f137c;
        this.f5880q = (a) iVar2.g;
        this.f5884u = (r) iVar2.f138d;
        this.f5876i = new O(oVar);
    }

    public static void a(C0465f fVar) {
        t0.x xVar;
        StringBuilder sb;
        j jVar = fVar.f5875f;
        String str = jVar.f140a;
        int i2 = fVar.f5878o;
        String str2 = f5872w;
        if (i2 < 2) {
            fVar.f5878o = 2;
            t0.x e2 = t0.x.e();
            e2.a(str2, "Stopping work for WorkSpec " + str);
            Context context = fVar.f5873c;
            Class<SystemAlarmService> cls = SystemAlarmService.class;
            Intent intent = new Intent(context, cls);
            intent.setAction("ACTION_STOP_WORK");
            C0461b.d(intent, jVar);
            C0468i iVar = fVar.g;
            int i3 = fVar.f5874d;
            h hVar = new h(i3, (Object) iVar, (Object) intent, 3);
            a aVar = fVar.f5880q;
            aVar.execute(hVar);
            if (iVar.g.f(jVar.f140a)) {
                t0.x e3 = t0.x.e();
                e3.a(str2, "WorkSpec " + str + " needs to be rescheduled");
                Intent intent2 = new Intent(context, cls);
                intent2.setAction("ACTION_SCHEDULE_WORK");
                C0461b.d(intent2, jVar);
                aVar.execute(new h(i3, (Object) iVar, (Object) intent2, 3));
                return;
            }
            xVar = t0.x.e();
            sb = new StringBuilder("Processor does not have WorkSpec ");
            sb.append(str);
            str = ". No need to reschedule";
        } else {
            xVar = t0.x.e();
            sb = new StringBuilder("Already stopped work for ");
        }
        sb.append(str);
        xVar.a(str2, sb.toString());
    }

    public static void b(C0465f fVar) {
        if (fVar.f5878o == 0) {
            fVar.f5878o = 1;
            t0.x e2 = t0.x.e();
            String str = f5872w;
            e2.a(str, "onAllConstraintsMet for " + fVar.f5875f);
            if (fVar.g.g.h(fVar.f5883t, (s) null)) {
                z zVar = fVar.g.f5891f;
                j jVar = fVar.f5875f;
                synchronized (zVar.f238d) {
                    t0.x e3 = t0.x.e();
                    String str2 = z.f234e;
                    e3.a(str2, "Starting timer for " + jVar);
                    zVar.a(jVar);
                    y yVar = new y(zVar, jVar);
                    zVar.f236b.put(jVar, yVar);
                    zVar.f237c.put(jVar, fVar);
                    ((Handler) zVar.f235a.f4755a).postDelayed(yVar, 600000);
                }
                return;
            }
            fVar.d();
            return;
        }
        t0.x e4 = t0.x.e();
        String str3 = f5872w;
        e4.a(str3, "Already started work for " + fVar.f5875f);
    }

    public final void c(C0.o oVar, C0476c cVar) {
        C0464e eVar;
        boolean z2 = cVar instanceof C0474a;
        o oVar2 = this.f5879p;
        if (z2) {
            eVar = new C0464e(this, 1);
        } else {
            eVar = new C0464e(this, 0);
        }
        oVar2.execute(eVar);
    }

    public final void d() {
        synchronized (this.f5877j) {
            try {
                if (this.f5885v != null) {
                    this.f5885v.a((CancellationException) null);
                }
                this.g.f5891f.a(this.f5875f);
                PowerManager.WakeLock wakeLock = this.f5881r;
                if (wakeLock != null && wakeLock.isHeld()) {
                    t0.x e2 = t0.x.e();
                    String str = f5872w;
                    e2.a(str, "Releasing wakelock " + this.f5881r + "for WorkSpec " + this.f5875f);
                    this.f5881r.release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e() {
        String str = this.f5875f.f140a;
        Context context = this.f5873c;
        StringBuilder c3 = f.c(str, " (");
        c3.append(this.f5874d);
        c3.append(")");
        this.f5881r = q.a(context, c3.toString());
        t0.x e2 = t0.x.e();
        String str2 = f5872w;
        e2.a(str2, "Acquiring wakelock " + this.f5881r + "for WorkSpec " + str);
        this.f5881r.acquire();
        C0.o h2 = this.g.f5892i.f5766r.t().h(str);
        if (h2 == null) {
            this.f5879p.execute(new C0464e(this, 0));
            return;
        }
        boolean e3 = h2.e();
        this.f5882s = e3;
        if (!e3) {
            t0.x.e().a(str2, "No constraints for ".concat(str));
            this.f5879p.execute(new C0464e(this, 1));
            return;
        }
        this.f5885v = n.a(this.f5876i, h2, this.f5884u, this);
    }

    public final void f(boolean z2) {
        t0.x e2 = t0.x.e();
        StringBuilder sb = new StringBuilder("onExecuted ");
        j jVar = this.f5875f;
        sb.append(jVar);
        sb.append(", ");
        sb.append(z2);
        e2.a(f5872w, sb.toString());
        d();
        Class<SystemAlarmService> cls = SystemAlarmService.class;
        int i2 = this.f5874d;
        C0468i iVar = this.g;
        a aVar = this.f5880q;
        Context context = this.f5873c;
        if (z2) {
            Intent intent = new Intent(context, cls);
            intent.setAction("ACTION_SCHEDULE_WORK");
            C0461b.d(intent, jVar);
            aVar.execute(new h(i2, (Object) iVar, (Object) intent, 3));
        }
        if (this.f5882s) {
            Intent intent2 = new Intent(context, cls);
            intent2.setAction("ACTION_CONSTRAINTS_CHANGED");
            aVar.execute(new h(i2, (Object) iVar, (Object) intent2, 3));
        }
    }
}
