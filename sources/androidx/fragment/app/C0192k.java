package androidx.fragment.app;

import A.a;
import G.e;
import java.util.HashSet;

/* renamed from: androidx.fragment.app.k  reason: case insensitive filesystem */
public abstract class C0192k {

    /* renamed from: a  reason: collision with root package name */
    public final t0 f3320a;

    /* renamed from: b  reason: collision with root package name */
    public final e f3321b;

    public C0192k(t0 t0Var, e eVar) {
        this.f3320a = t0Var;
        this.f3321b = eVar;
    }

    public final void a() {
        t0 t0Var = this.f3320a;
        HashSet hashSet = t0Var.f3363e;
        if (hashSet.remove(this.f3321b) && hashSet.isEmpty()) {
            t0Var.b();
        }
    }

    public final boolean b() {
        t0 t0Var = this.f3320a;
        int c3 = a.c(t0Var.f3361c.mView);
        int i2 = t0Var.f3359a;
        if (c3 == i2 || (c3 != 2 && i2 != 2)) {
            return true;
        }
        return false;
    }
}
