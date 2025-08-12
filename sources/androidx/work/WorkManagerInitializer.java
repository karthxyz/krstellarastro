package androidx.work;

import a.C0073a;
import android.content.Context;
import f1.g;
import java.util.Collections;
import java.util.List;
import n0.b;
import t0.C0405a;
import t0.x;
import u0.u;

public final class WorkManagerInitializer implements b {

    /* renamed from: a  reason: collision with root package name */
    public static final String f4046a = x.g("WrkMgrInitializer");

    /* JADX WARNING: type inference failed for: r0v1, types: [java.lang.Object, t0.k] */
    public final Object a(Context context) {
        x.e().a(f4046a, "Initializing WorkManager with default configuration.");
        C0405a aVar = new C0405a(new Object());
        g.e(context, "context");
        synchronized (u.f5762B) {
            try {
                u uVar = u.f5763z;
                if (uVar != null) {
                    if (u.f5761A != null) {
                        throw new IllegalStateException("WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.");
                    }
                }
                if (uVar == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (u.f5761A == null) {
                        u.f5761A = C0073a.l(applicationContext, aVar);
                    }
                    u.f5763z = u.f5761A;
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        return u.G(context);
    }

    public final List dependencies() {
        return Collections.emptyList();
    }
}
