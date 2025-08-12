package androidx.activity;

import C0.h;
import C0.q;
import D0.d;
import D0.l;
import T0.i;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.Context;
import android.os.Build;
import androidx.work.impl.WorkDatabase;
import e1.a;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import l0.j;
import t0.C0405a;
import u0.C0436j;
import u0.C0443q;
import u0.u;
import x0.C0470a;

public final /* synthetic */ class e implements a {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f1944c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f1945d;

    public /* synthetic */ e(Object obj, int i2) {
        this.f1944c = i2;
        this.f1945d = obj;
    }

    public final Object a() {
        i iVar = i.f1776a;
        Object obj = this.f1945d;
        switch (this.f1944c) {
            case 0:
                ((ComponentActivity) obj).reportFullyDrawn();
                return null;
            case 1:
                C0443q qVar = (C0443q) obj;
                qVar.getClass();
                String str = d.f196a;
                if (!C0443q.E(qVar, new HashSet())) {
                    u uVar = qVar.f5752e;
                    WorkDatabase workDatabase = uVar.f5766r;
                    C0405a aVar = uVar.f5765q;
                    workDatabase.c();
                    try {
                        l.b(workDatabase, aVar, qVar);
                        boolean a3 = d.a(qVar);
                        workDatabase.o();
                        if (a3) {
                            C0436j.b(aVar, uVar.f5766r, uVar.f5768t);
                        }
                        return iVar;
                    } finally {
                        workDatabase.k();
                    }
                } else {
                    throw new IllegalStateException("WorkContinuation has cycles (" + qVar + ")");
                }
            default:
                u uVar2 = (u) obj;
                uVar2.getClass();
                int i2 = Build.VERSION.SDK_INT;
                String str2 = x0.d.f5905j;
                Context context = uVar2.f5764p;
                if (i2 >= 34) {
                    C0470a.b(context).cancelAll();
                }
                JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
                ArrayList f2 = x0.d.f(context, jobScheduler);
                if (f2 != null && !f2.isEmpty()) {
                    Iterator it = f2.iterator();
                    while (it.hasNext()) {
                        x0.d.c(jobScheduler, ((JobInfo) it.next()).getId());
                    }
                }
                WorkDatabase workDatabase2 = uVar2.f5766r;
                q t2 = workDatabase2.t();
                WorkDatabase workDatabase3 = t2.f175a;
                workDatabase3.b();
                h hVar = t2.f186m;
                j a4 = hVar.a();
                try {
                    workDatabase3.c();
                    a4.b();
                    workDatabase3.o();
                    workDatabase3.k();
                    hVar.f(a4);
                    C0436j.b(uVar2.f5765q, workDatabase2, uVar2.f5768t);
                    return iVar;
                } catch (Throwable th) {
                    hVar.f(a4);
                    throw th;
                }
        }
    }
}
