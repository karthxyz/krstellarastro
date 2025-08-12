package D0;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import f1.g;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import t0.C0402G;
import t0.C0405a;
import t0.x;

public abstract class n {

    /* renamed from: a  reason: collision with root package name */
    public static final String f209a;

    static {
        String g = x.g("ProcessUtils");
        g.d(g, "tagWithPrefix(\"ProcessUtils\")");
        f209a = g;
    }

    public static final boolean a(Context context, C0405a aVar) {
        String str;
        T t2;
        g.e(context, "context");
        g.e(aVar, "configuration");
        if (Build.VERSION.SDK_INT >= 28) {
            str = a.a();
        } else {
            str = null;
            try {
                Method declaredMethod = Class.forName("android.app.ActivityThread", false, C0402G.class.getClassLoader()).getDeclaredMethod("currentProcessName", (Class[]) null);
                declaredMethod.setAccessible(true);
                Object invoke = declaredMethod.invoke((Object) null, (Object[]) null);
                g.b(invoke);
                if (invoke instanceof String) {
                    str = (String) invoke;
                }
            } catch (Throwable th) {
                x.e().b(f209a, "Unable to check ActivityThread for processName", th);
            }
            int myPid = Process.myPid();
            Object systemService = context.getSystemService("activity");
            g.c(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) systemService).getRunningAppProcesses();
            if (runningAppProcesses != null) {
                Iterator<T> it = runningAppProcesses.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        t2 = null;
                        break;
                    }
                    t2 = it.next();
                    if (((ActivityManager.RunningAppProcessInfo) t2).pid == myPid) {
                        break;
                    }
                }
                ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) t2;
                if (runningAppProcessInfo != null) {
                    str = runningAppProcessInfo.processName;
                }
            }
        }
        return g.a(str, context.getApplicationInfo().processName);
    }
}
