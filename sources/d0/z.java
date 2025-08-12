package D0;

import C0.j;
import f.O;
import java.util.HashMap;
import t0.x;

public final class z {

    /* renamed from: e  reason: collision with root package name */
    public static final String f234e = x.g("WorkTimer");

    /* renamed from: a  reason: collision with root package name */
    public final O f235a;

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f236b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    public final HashMap f237c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    public final Object f238d = new Object();

    public z(O o2) {
        this.f235a = o2;
    }

    public final void a(j jVar) {
        synchronized (this.f238d) {
            try {
                if (((y) this.f236b.remove(jVar)) != null) {
                    x e2 = x.e();
                    String str = f234e;
                    e2.a(str, "Stopping timer for " + jVar);
                    this.f237c.remove(jVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
