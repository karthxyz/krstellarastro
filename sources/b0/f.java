package B0;

import android.app.Notification;
import android.app.Service;
import android.app.job.JobParameters;
import android.util.Log;
import androidx.work.impl.background.systemjob.SystemJobService;
import androidx.work.impl.foreground.SystemForegroundService;
import t0.x;

public abstract class f {
    public static int a(JobParameters jobParameters) {
        int stopReason = jobParameters.getStopReason();
        String str = SystemJobService.f4074i;
        switch (stopReason) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return stopReason;
            default:
                return -512;
        }
    }

    public static void b(Service service, int i2, Notification notification, int i3) {
        try {
            service.startForeground(i2, notification, i3);
        } catch (SecurityException e2) {
            x e3 = x.e();
            String str = SystemForegroundService.f4079i;
            if (e3.f5505a <= 5) {
                Log.w(str, "Unable to start foreground service", e2);
            }
        }
    }
}
