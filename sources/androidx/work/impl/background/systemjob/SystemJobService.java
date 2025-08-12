package androidx.work.impl.background.systemjob;

import A.a;
import B0.f;
import C0.e;
import C0.i;
import C0.j;
import C0.s;
import D0.b;
import G.g;
import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.os.Build;
import android.os.Looper;
import android.os.PersistableBundle;
import g0.q;
import java.util.Arrays;
import java.util.HashMap;
import t0.x;
import u0.C0428b;
import u0.C0432f;
import u0.C0437k;
import u0.C0438l;
import u0.u;

public class SystemJobService extends JobService implements C0428b {

    /* renamed from: i  reason: collision with root package name */
    public static final String f4074i = x.g("SystemJobService");

    /* renamed from: c  reason: collision with root package name */
    public u f4075c;

    /* renamed from: d  reason: collision with root package name */
    public final HashMap f4076d = new HashMap();

    /* renamed from: f  reason: collision with root package name */
    public final q f4077f;
    public e g;

    public SystemJobService() {
        int i2 = C0438l.f5743a;
        this.f4077f = new q(1);
    }

    public static void a(String str) {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException(a.s("Cannot invoke ", str, " on a background thread"));
        }
    }

    public static j b(JobParameters jobParameters) {
        try {
            PersistableBundle extras = jobParameters.getExtras();
            if (extras == null || !extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new j(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION"));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    public final void e(j jVar, boolean z2) {
        a("onExecuted");
        x.e().a(f4074i, com.google.common.math.a.j(new StringBuilder(), jVar.f140a, " executed on JobScheduler"));
        JobParameters jobParameters = (JobParameters) this.f4076d.remove(jVar);
        this.f4077f.b(jVar);
        if (jobParameters != null) {
            jobFinished(jobParameters, z2);
        }
    }

    public final void onCreate() {
        super.onCreate();
        try {
            u G2 = u.G(getApplicationContext());
            this.f4075c = G2;
            C0432f fVar = G2.f5769u;
            this.g = new e(fVar, G2.f5767s);
            fVar.a(this);
        } catch (IllegalStateException e2) {
            if (Application.class.equals(getApplication().getClass())) {
                x.e().h(f4074i, "Could not find WorkManager instance; this may be because an auto-backup is in progress. Ignoring JobScheduler commands for now. Please make sure that you are initializing WorkManager if you have manually disabled WorkManagerInitializer.");
                return;
            }
            throw new IllegalStateException("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e2);
        }
    }

    public final void onDestroy() {
        super.onDestroy();
        u uVar = this.f4075c;
        if (uVar != null) {
            uVar.f5769u.g(this);
        }
    }

    public final boolean onStartJob(JobParameters jobParameters) {
        s sVar;
        a("onStartJob");
        u uVar = this.f4075c;
        String str = f4074i;
        if (uVar == null) {
            x.e().a(str, "WorkManager is not initialized; requesting retry.");
            jobFinished(jobParameters, true);
            return false;
        }
        j b3 = b(jobParameters);
        if (b3 == null) {
            x.e().c(str, "WorkSpec id not found!");
            return false;
        }
        HashMap hashMap = this.f4076d;
        if (hashMap.containsKey(b3)) {
            x e2 = x.e();
            e2.a(str, "Job is already being executed by SystemJobService: " + b3);
            return false;
        }
        x e3 = x.e();
        e3.a(str, "onStartJob for " + b3);
        hashMap.put(b3, jobParameters);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 24) {
            sVar = new s(6);
            if (x0.e.b(jobParameters) != null) {
                sVar.f190b = Arrays.asList(x0.e.b(jobParameters));
            }
            if (x0.e.a(jobParameters) != null) {
                sVar.f189a = Arrays.asList(x0.e.a(jobParameters));
            }
            if (i2 >= 28) {
                g.c(jobParameters);
            }
        } else {
            sVar = null;
        }
        e eVar = this.g;
        C0437k d2 = this.f4077f.d(b3);
        eVar.getClass();
        ((i) eVar.f128f).d(new b(eVar, 3, d2, sVar));
        return true;
    }

    public final boolean onStopJob(JobParameters jobParameters) {
        boolean contains;
        int i2;
        a("onStopJob");
        if (this.f4075c == null) {
            x.e().a(f4074i, "WorkManager is not initialized; requesting retry.");
            return true;
        }
        j b3 = b(jobParameters);
        if (b3 == null) {
            x.e().c(f4074i, "WorkSpec id not found!");
            return false;
        }
        x e2 = x.e();
        String str = f4074i;
        e2.a(str, "onStopJob for " + b3);
        this.f4076d.remove(b3);
        C0437k b4 = this.f4077f.b(b3);
        if (b4 != null) {
            if (Build.VERSION.SDK_INT >= 31) {
                i2 = f.a(jobParameters);
            } else {
                i2 = -512;
            }
            e eVar = this.g;
            eVar.getClass();
            eVar.j(b4, i2);
        }
        C0432f fVar = this.f4075c.f5769u;
        String str2 = b3.f140a;
        synchronized (fVar.f5735k) {
            contains = fVar.f5733i.contains(str2);
        }
        return !contains;
    }
}
