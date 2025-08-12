package G;

import android.app.job.JobParameters;
import android.os.Handler;
import android.os.Looper;

public abstract class g {
    public static Handler a(Looper looper) {
        return Handler.createAsync(looper);
    }

    public static Handler b(Looper looper) {
        return Handler.createAsync(looper);
    }

    public static void c(JobParameters jobParameters) {
        jobParameters.getNetwork();
    }
}
