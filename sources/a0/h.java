package A0;

import C0.i;
import E0.a;
import U0.f;
import android.content.Context;
import f1.g;
import java.util.LinkedHashSet;

public abstract class h {

    /* renamed from: a  reason: collision with root package name */
    public final i f11a;

    /* renamed from: b  reason: collision with root package name */
    public final Context f12b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f13c = new Object();

    /* renamed from: d  reason: collision with root package name */
    public final LinkedHashSet f14d = new LinkedHashSet();

    /* renamed from: e  reason: collision with root package name */
    public Object f15e;

    public h(Context context, i iVar) {
        g.e(iVar, "taskExecutor");
        this.f11a = iVar;
        Context applicationContext = context.getApplicationContext();
        g.d(applicationContext, "context.applicationContext");
        this.f12b = applicationContext;
    }

    public abstract Object a();

    public final void b(Object obj) {
        synchronized (this.f13c) {
            Object obj2 = this.f15e;
            if (obj2 == null || !g.a(obj2, obj)) {
                this.f15e = obj;
                ((a) this.f11a.g).execute(new g(0, f.Q(this.f14d), this));
            }
        }
    }

    public abstract void c();

    public abstract void d();
}
