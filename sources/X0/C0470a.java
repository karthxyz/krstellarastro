package x0;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.Context;
import android.os.Build;
import f1.g;
import java.util.List;
import t0.x;

/* renamed from: x0.a  reason: case insensitive filesystem */
public abstract class C0470a {

    /* renamed from: a  reason: collision with root package name */
    public static final String f5900a;

    static {
        String g = x.g("SystemJobScheduler");
        g.d(g, "tagWithPrefix(\"SystemJobScheduler\")");
        f5900a = g;
    }

    public static final List a(JobScheduler jobScheduler) {
        g.e(jobScheduler, "<this>");
        try {
            List<JobInfo> allPendingJobs = jobScheduler.getAllPendingJobs();
            g.d(allPendingJobs, "jobScheduler.allPendingJobs");
            return allPendingJobs;
        } catch (Throwable th) {
            x.e().d(f5900a, "getAllPendingJobs() is not reliable on this device.", th);
            return null;
        }
    }

    public static final JobScheduler b(Context context) {
        g.e(context, "<this>");
        Object systemService = context.getSystemService("jobscheduler");
        g.c(systemService, "null cannot be cast to non-null type android.app.job.JobScheduler");
        JobScheduler jobScheduler = (JobScheduler) systemService;
        if (Build.VERSION.SDK_INT < 34) {
            return jobScheduler;
        }
        JobScheduler b3 = jobScheduler.forNamespace("androidx.work.systemjobscheduler");
        g.d(b3, "jobScheduler.forNamespace(WORKMANAGER_NAMESPACE)");
        return b3;
    }
}
