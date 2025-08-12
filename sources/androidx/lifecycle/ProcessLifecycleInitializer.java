package androidx.lifecycle;

import U0.n;
import android.app.Application;
import android.content.Context;
import android.os.Handler;
import f1.g;
import java.util.List;
import n0.C0371a;
import n0.b;

public final class ProcessLifecycleInitializer implements b {
    public final Object a(Context context) {
        g.e(context, "context");
        C0371a c3 = C0371a.c(context);
        g.d(c3, "getInstance(context)");
        if (c3.f5257b.contains(ProcessLifecycleInitializer.class)) {
            if (!C0223q.f3470a.getAndSet(true)) {
                Context applicationContext = context.getApplicationContext();
                g.c(applicationContext, "null cannot be cast to non-null type android.app.Application");
                ((Application) applicationContext).registerActivityLifecycleCallbacks(new C0222p());
            }
            H h2 = H.f3405q;
            h2.getClass();
            h2.f3409i = new Handler();
            h2.f3410j.e(C0219m.ON_CREATE);
            Context applicationContext2 = context.getApplicationContext();
            g.c(applicationContext2, "null cannot be cast to non-null type android.app.Application");
            ((Application) applicationContext2).registerActivityLifecycleCallbacks(new G(h2));
            return h2;
        }
        throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml".toString());
    }

    public final List dependencies() {
        return n.f1787c;
    }
}
