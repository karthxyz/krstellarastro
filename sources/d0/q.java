package D0;

import android.content.Context;
import android.os.PowerManager;
import f1.g;
import t0.x;

public abstract class q {

    /* renamed from: a  reason: collision with root package name */
    public static final String f217a;

    static {
        String g = x.g("WakeLocks");
        g.d(g, "tagWithPrefix(\"WakeLocks\")");
        f217a = g;
    }

    public static final PowerManager.WakeLock a(Context context, String str) {
        g.e(context, "context");
        g.e(str, "tag");
        Object systemService = context.getApplicationContext().getSystemService("power");
        g.c(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        String concat = "WorkManager: ".concat(str);
        PowerManager.WakeLock newWakeLock = ((PowerManager) systemService).newWakeLock(1, concat);
        synchronized (r.f218a) {
            String str2 = (String) r.f219b.put(newWakeLock, concat);
        }
        g.d(newWakeLock, "wakeLock");
        return newWakeLock;
    }
}
