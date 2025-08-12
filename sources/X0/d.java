package x0;

import C0.f;
import C0.g;
import C0.h;
import C0.i;
import C0.j;
import C0.l;
import C0.o;
import U0.e;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import t0.C0405a;
import t0.x;
import u0.C0434h;

public final class d implements C0434h {

    /* renamed from: j  reason: collision with root package name */
    public static final String f5905j = x.g("SystemJobScheduler");

    /* renamed from: c  reason: collision with root package name */
    public final Context f5906c;

    /* renamed from: d  reason: collision with root package name */
    public final JobScheduler f5907d;

    /* renamed from: f  reason: collision with root package name */
    public final C0472c f5908f;
    public final WorkDatabase g;

    /* renamed from: i  reason: collision with root package name */
    public final C0405a f5909i;

    public d(Context context, WorkDatabase workDatabase, C0405a aVar) {
        JobScheduler b3 = C0470a.b(context);
        C0472c cVar = new C0472c(context, aVar.f5449d, aVar.f5456l);
        this.f5906c = context;
        this.f5907d = b3;
        this.f5908f = cVar;
        this.g = workDatabase;
        this.f5909i = aVar;
    }

    public static void c(JobScheduler jobScheduler, int i2) {
        try {
            jobScheduler.cancel(i2);
        } catch (Throwable th) {
            x.e().d(f5905j, String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", new Object[]{Integer.valueOf(i2)}), th);
        }
    }

    public static ArrayList e(Context context, JobScheduler jobScheduler, String str) {
        ArrayList f2 = f(context, jobScheduler);
        if (f2 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(2);
        Iterator it = f2.iterator();
        while (it.hasNext()) {
            JobInfo jobInfo = (JobInfo) it.next();
            j g2 = g(jobInfo);
            if (g2 != null && str.equals(g2.f140a)) {
                arrayList.add(Integer.valueOf(jobInfo.getId()));
            }
        }
        return arrayList;
    }

    public static ArrayList f(Context context, JobScheduler jobScheduler) {
        List<JobInfo> a3 = C0470a.a(jobScheduler);
        if (a3 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(a3.size());
        ComponentName componentName = new ComponentName(context, SystemJobService.class);
        for (JobInfo jobInfo : a3) {
            if (componentName.equals(jobInfo.getService())) {
                arrayList.add(jobInfo);
            }
        }
        return arrayList;
    }

    public static j g(JobInfo jobInfo) {
        PersistableBundle extras = jobInfo.getExtras();
        if (extras == null) {
            return null;
        }
        try {
            if (!extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new j(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION", 0));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    public final void a(String str) {
        Context context = this.f5906c;
        JobScheduler jobScheduler = this.f5907d;
        ArrayList e2 = e(context, jobScheduler, str);
        if (e2 != null && !e2.isEmpty()) {
            Iterator it = e2.iterator();
            while (it.hasNext()) {
                c(jobScheduler, ((Integer) it.next()).intValue());
            }
            i p2 = this.g.p();
            WorkDatabase workDatabase = (WorkDatabase) p2.f137c;
            workDatabase.b();
            h hVar = (h) p2.g;
            l0.j a3 = hVar.a();
            a3.c(1, str);
            try {
                workDatabase.c();
                a3.b();
                workDatabase.o();
                workDatabase.k();
                hVar.f(a3);
            } catch (Throwable th) {
                hVar.f(a3);
                throw th;
            }
        }
    }

    public final void b(o... oVarArr) {
        int i2;
        ArrayList e2;
        int i3;
        WorkDatabase workDatabase = this.g;
        l lVar = new l(workDatabase, 1);
        int length = oVarArr.length;
        int i4 = 0;
        while (i4 < length) {
            o oVar = oVarArr[i4];
            workDatabase.c();
            try {
                o h2 = workDatabase.t().h(oVar.f151a);
                String str = f5905j;
                String str2 = oVar.f151a;
                if (h2 == null) {
                    x.e().h(str, "Skipping scheduling " + str2 + " because it's no longer in the DB");
                    workDatabase.o();
                } else {
                    if (h2.f152b != 1) {
                        x.e().h(str, "Skipping scheduling " + str2 + " because it is no longer enqueued");
                    } else {
                        j p2 = f.p(oVar);
                        g l2 = workDatabase.p().l(p2);
                        WorkDatabase workDatabase2 = lVar.f142a;
                        C0405a aVar = this.f5909i;
                        if (l2 != null) {
                            i2 = l2.f135c;
                        } else {
                            aVar.getClass();
                            Object n = workDatabase2.n(new D0.g(lVar, 0, aVar.f5453i));
                            f1.g.d(n, "workDatabase.runInTransa…d\n            }\n        )");
                            i2 = ((Number) n).intValue();
                        }
                        if (l2 == null) {
                            workDatabase.p().m(new g(p2.f140a, p2.f141b, i2));
                        }
                        h(oVar, i2);
                        if (Build.VERSION.SDK_INT == 23 && (e2 = e(this.f5906c, this.f5907d, str2)) != null) {
                            int indexOf = e2.indexOf(Integer.valueOf(i2));
                            if (indexOf >= 0) {
                                e2.remove(indexOf);
                            }
                            if (!e2.isEmpty()) {
                                i3 = ((Integer) e2.get(0)).intValue();
                            } else {
                                aVar.getClass();
                                Object n2 = workDatabase2.n(new D0.g(lVar, 0, aVar.f5453i));
                                f1.g.d(n2, "workDatabase.runInTransa…d\n            }\n        )");
                                i3 = ((Number) n2).intValue();
                            }
                            h(oVar, i3);
                        }
                    }
                    workDatabase.o();
                }
                i4++;
            } finally {
                workDatabase.k();
            }
        }
    }

    public final boolean d() {
        return true;
    }

    public final void h(o oVar, int i2) {
        int i3;
        int i4;
        String str;
        String str2;
        JobInfo a3 = this.f5908f.a(oVar, i2);
        x e2 = x.e();
        StringBuilder sb = new StringBuilder("Scheduling work ID ");
        String str3 = oVar.f151a;
        sb.append(str3);
        sb.append("Job ID ");
        sb.append(i2);
        String sb2 = sb.toString();
        String str4 = f5905j;
        e2.a(str4, sb2);
        int i5 = 0;
        try {
            if (this.f5907d.schedule(a3) == 0) {
                x.e().h(str4, "Unable to schedule work ID " + str3);
                if (oVar.f165q && oVar.f166r == 1) {
                    oVar.f165q = false;
                    x.e().a(str4, "Scheduling a non-expedited job (work ID " + str3 + ")");
                    h(oVar, i2);
                }
            }
        } catch (IllegalStateException e3) {
            String str5 = C0470a.f5900a;
            Context context = this.f5906c;
            f1.g.e(context, "context");
            WorkDatabase workDatabase = this.g;
            f1.g.e(workDatabase, "workDatabase");
            C0405a aVar = this.f5909i;
            f1.g.e(aVar, "configuration");
            int i6 = Build.VERSION.SDK_INT;
            if (i6 >= 31) {
                i3 = 150;
            } else {
                i3 = 100;
            }
            int size = workDatabase.t().f().size();
            String str6 = "<faulty JobScheduler failed to getPendingJobs>";
            if (i6 >= 34) {
                JobScheduler b3 = C0470a.b(context);
                List a4 = C0470a.a(b3);
                if (a4 != null) {
                    ArrayList f2 = f(context, b3);
                    if (f2 != null) {
                        i4 = a4.size() - f2.size();
                    } else {
                        i4 = 0;
                    }
                    if (i4 == 0) {
                        str = null;
                    } else {
                        str = i4 + " of which are not owned by WorkManager";
                    }
                    Object systemService = context.getSystemService("jobscheduler");
                    f1.g.c(systemService, "null cannot be cast to non-null type android.app.job.JobScheduler");
                    ArrayList f3 = f(context, (JobScheduler) systemService);
                    if (f3 != null) {
                        i5 = f3.size();
                    }
                    if (i5 == 0) {
                        str2 = null;
                    } else {
                        str2 = i5 + " from WorkManager in the default namespace";
                    }
                    str6 = U0.f.O(e.L(new String[]{a4.size() + " jobs in \"androidx.work.systemjobscheduler\" namespace", str, str2}), ",\n", (e1.l) null, 62);
                }
            } else {
                ArrayList f4 = f(context, C0470a.b(context));
                if (f4 != null) {
                    str6 = f4.size() + " jobs from WorkManager";
                }
            }
            String str7 = "JobScheduler " + i3 + " job limit exceeded.\nIn JobScheduler there are " + str6 + ".\nThere are " + size + " jobs tracked by WorkManager's database;\nthe Configuration limit is " + aVar.f5455k + '.';
            x.e().c(str4, str7);
            throw new IllegalStateException(str7, e3);
        } catch (Throwable th) {
            x.e().d(str4, "Unable to schedule " + oVar, th);
        }
    }
}
