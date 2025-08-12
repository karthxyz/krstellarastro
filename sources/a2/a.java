package a2;

import java.io.PrintStream;
import java.security.PrivilegedAction;
import u1.e;

public final class a implements PrivilegedAction {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f6286a;

    public /* synthetic */ a(int i2) {
        this.f6286a = i2;
    }

    public final Object run() {
        boolean z2;
        switch (this.f6286a) {
            case 0:
                b.f6289c = System.getProperty("org.mortbay.log.class", "org.mortbay.log.Slf4jLog");
                boolean z3 = false;
                if (System.getProperty("VERBOSE", (String) null) != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                b.f6290d = z2;
                if (System.getProperty("IGNORED", (String) null) != null) {
                    z3 = true;
                }
                b.f6291e = z3;
                return new Boolean(true);
            default:
                PrintStream printStream = e.f6724a;
                try {
                    return Thread.currentThread().getContextClassLoader();
                } catch (SecurityException unused) {
                    return null;
                }
        }
    }
}
