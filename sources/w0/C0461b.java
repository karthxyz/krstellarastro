package w0;

import A.a;
import C0.c;
import C0.e;
import C0.f;
import C0.i;
import C0.j;
import C0.o;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.activity.h;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import f1.g;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import t0.C0408d;
import t0.k;
import t0.x;
import u0.C0428b;
import u0.C0437k;
import u0.C0439m;

/* renamed from: w0.b  reason: case insensitive filesystem */
public final class C0461b implements C0428b {

    /* renamed from: j  reason: collision with root package name */
    public static final String f5859j = x.g("CommandHandler");

    /* renamed from: c  reason: collision with root package name */
    public final Context f5860c;

    /* renamed from: d  reason: collision with root package name */
    public final HashMap f5861d = new HashMap();

    /* renamed from: f  reason: collision with root package name */
    public final Object f5862f = new Object();
    public final k g;

    /* renamed from: i  reason: collision with root package name */
    public final C0439m f5863i;

    public C0461b(Context context, k kVar, c cVar) {
        this.f5860c = context;
        this.g = kVar;
        this.f5863i = cVar;
    }

    public static j c(Intent intent) {
        return new j(intent.getStringExtra("KEY_WORKSPEC_ID"), intent.getIntExtra("KEY_WORKSPEC_GENERATION", 0));
    }

    public static void d(Intent intent, j jVar) {
        intent.putExtra("KEY_WORKSPEC_ID", jVar.f140a);
        intent.putExtra("KEY_WORKSPEC_GENERATION", jVar.f141b);
    }

    public final boolean a() {
        boolean z2;
        synchronized (this.f5862f) {
            z2 = !this.f5861d.isEmpty();
        }
        return z2;
    }

    public final void b(Intent intent, int i2, C0468i iVar) {
        List<C0437k> list;
        x e2;
        String str;
        boolean z2;
        String action = intent.getAction();
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            x.e().a(f5859j, "Handling constraints changed " + intent);
            C0463d dVar = new C0463d(this.f5860c, this.g, i2, iVar);
            ArrayList f2 = iVar.f5892i.f5766r.t().f();
            String str2 = C0462c.f5864a;
            Iterator it = f2.iterator();
            boolean z3 = false;
            boolean z4 = false;
            boolean z5 = false;
            boolean z6 = false;
            while (it.hasNext()) {
                C0408d dVar2 = ((o) it.next()).f159j;
                z3 |= dVar2.f5467e;
                z4 |= dVar2.f5465c;
                z5 |= dVar2.f5468f;
                if (dVar2.f5463a != 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z6 |= z2;
                if (z3 && z4 && z5 && z6) {
                    break;
                }
            }
            String str3 = ConstraintProxyUpdateReceiver.f4070a;
            Intent intent2 = new Intent("androidx.work.impl.background.systemalarm.UpdateProxies");
            Context context = dVar.f5866a;
            intent2.setComponent(new ComponentName(context, ConstraintProxyUpdateReceiver.class));
            intent2.putExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", z3).putExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", z4).putExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", z5).putExtra("KEY_NETWORK_STATE_PROXY_ENABLED", z6);
            context.sendBroadcast(intent2);
            ArrayList arrayList = new ArrayList(f2.size());
            dVar.f5867b.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            Iterator it2 = f2.iterator();
            while (it2.hasNext()) {
                o oVar = (o) it2.next();
                if (currentTimeMillis >= oVar.a() && (!oVar.e() || dVar.f5869d.a(oVar))) {
                    arrayList.add(oVar);
                }
            }
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                o oVar2 = (o) it3.next();
                String str4 = oVar2.f151a;
                j p2 = f.p(oVar2);
                Intent intent3 = new Intent(context, SystemAlarmService.class);
                intent3.setAction("ACTION_DELAY_MET");
                d(intent3, p2);
                x.e().a(C0463d.f5865e, a.s("Creating a delay_met command for workSpec with id (", str4, ")"));
                ((E0.a) iVar.f5890d.g).execute(new h(dVar.f5868c, (Object) iVar, (Object) intent3, 3));
            }
        } else if ("ACTION_RESCHEDULE".equals(action)) {
            x.e().a(f5859j, "Handling reschedule " + intent + ", " + i2);
            iVar.f5892i.I();
        } else {
            Bundle extras = intent.getExtras();
            String[] strArr = {"KEY_WORKSPEC_ID"};
            if (extras == null || extras.isEmpty() || extras.get(strArr[0]) == null) {
                x.e().c(f5859j, "Invalid request for " + action + " , requires KEY_WORKSPEC_ID .");
            } else if ("ACTION_SCHEDULE_WORK".equals(action)) {
                j c3 = c(intent);
                String str5 = f5859j;
                x.e().a(str5, "Handling schedule work for " + c3);
                WorkDatabase workDatabase = iVar.f5892i.f5766r;
                workDatabase.c();
                try {
                    o h2 = workDatabase.t().h(c3.f140a);
                    if (h2 == null) {
                        e2 = x.e();
                        str = "Skipping scheduling " + c3 + " because it's no longer in the DB";
                    } else if (com.google.common.math.a.a(h2.f152b)) {
                        e2 = x.e();
                        str = "Skipping scheduling " + c3 + "because it is finished.";
                    } else {
                        long a3 = h2.a();
                        boolean e3 = h2.e();
                        Context context2 = this.f5860c;
                        if (!e3) {
                            x.e().a(str5, "Setting up Alarms for " + c3 + "at " + a3);
                            C0460a.b(context2, workDatabase, c3, a3);
                        } else {
                            x.e().a(str5, "Opportunistically setting an alarm for " + c3 + "at " + a3);
                            C0460a.b(context2, workDatabase, c3, a3);
                            Intent intent4 = new Intent(context2, SystemAlarmService.class);
                            intent4.setAction("ACTION_CONSTRAINTS_CHANGED");
                            ((E0.a) iVar.f5890d.g).execute(new h(i2, (Object) iVar, (Object) intent4, 3));
                        }
                        workDatabase.o();
                    }
                    e2.h(str5, str);
                } finally {
                    workDatabase.k();
                }
            } else if ("ACTION_DELAY_MET".equals(action)) {
                synchronized (this.f5862f) {
                    try {
                        j c4 = c(intent);
                        x e4 = x.e();
                        String str6 = f5859j;
                        e4.a(str6, "Handing delay met for " + c4);
                        if (!this.f5861d.containsKey(c4)) {
                            C0465f fVar = new C0465f(this.f5860c, i2, iVar, this.f5863i.d(c4));
                            this.f5861d.put(c4, fVar);
                            fVar.e();
                        } else {
                            x.e().a(str6, "WorkSpec " + c4 + " is is already being handled for ACTION_DELAY_MET");
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } else if ("ACTION_STOP_WORK".equals(action)) {
                Bundle extras2 = intent.getExtras();
                String string = extras2.getString("KEY_WORKSPEC_ID");
                boolean containsKey = extras2.containsKey("KEY_WORKSPEC_GENERATION");
                C0439m mVar = this.f5863i;
                if (containsKey) {
                    int i3 = extras2.getInt("KEY_WORKSPEC_GENERATION");
                    ArrayList arrayList2 = new ArrayList(1);
                    C0437k b3 = mVar.b(new j(string, i3));
                    list = arrayList2;
                    if (b3 != null) {
                        arrayList2.add(b3);
                        list = arrayList2;
                    }
                } else {
                    list = mVar.c(string);
                }
                for (C0437k kVar : list) {
                    x.e().a(f5859j, a.r("Handing stopWork work for ", string));
                    e eVar = iVar.f5897r;
                    eVar.getClass();
                    g.e(kVar, "workSpecId");
                    eVar.j(kVar, -512);
                    WorkDatabase workDatabase2 = iVar.f5892i.f5766r;
                    String str7 = C0460a.f5858a;
                    i p3 = workDatabase2.p();
                    j jVar = kVar.f5742a;
                    C0.g l2 = p3.l(jVar);
                    if (l2 != null) {
                        C0460a.a(this.f5860c, jVar, l2.f135c);
                        x.e().a(C0460a.f5858a, "Removing SystemIdInfo for workSpecId (" + jVar + ")");
                        WorkDatabase workDatabase3 = (WorkDatabase) p3.f137c;
                        workDatabase3.b();
                        C0.h hVar = (C0.h) p3.f139f;
                        l0.j a4 = hVar.a();
                        a4.c(1, jVar.f140a);
                        a4.i(2, (long) jVar.f141b);
                        try {
                            workDatabase3.c();
                            a4.b();
                            workDatabase3.o();
                            workDatabase3.k();
                            hVar.f(a4);
                        } catch (Throwable th2) {
                            hVar.f(a4);
                            throw th2;
                        }
                    }
                    iVar.e(jVar, false);
                }
            } else if ("ACTION_EXECUTION_COMPLETED".equals(action)) {
                j c5 = c(intent);
                boolean z7 = intent.getExtras().getBoolean("KEY_NEEDS_RESCHEDULE");
                x.e().a(f5859j, "Handling onExecutionCompleted " + intent + ", " + i2);
                e(c5, z7);
            } else {
                x.e().h(f5859j, "Ignoring intent " + intent);
            }
        }
    }

    public final void e(j jVar, boolean z2) {
        synchronized (this.f5862f) {
            try {
                C0465f fVar = (C0465f) this.f5861d.remove(jVar);
                this.f5863i.b(jVar);
                if (fVar != null) {
                    fVar.f(z2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
