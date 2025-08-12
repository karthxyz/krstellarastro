package androidx.lifecycle;

import C.j;
import android.os.Handler;
import androidx.activity.d;
import f1.g;

public final class H implements C0225t {

    /* renamed from: q  reason: collision with root package name */
    public static final H f3405q = new H();

    /* renamed from: c  reason: collision with root package name */
    public int f3406c;

    /* renamed from: d  reason: collision with root package name */
    public int f3407d;

    /* renamed from: f  reason: collision with root package name */
    public boolean f3408f = true;
    public boolean g = true;

    /* renamed from: i  reason: collision with root package name */
    public Handler f3409i;

    /* renamed from: j  reason: collision with root package name */
    public final C0227v f3410j = new C0227v(this);

    /* renamed from: o  reason: collision with root package name */
    public final d f3411o = new d(this, 4);

    /* renamed from: p  reason: collision with root package name */
    public final j f3412p = new j((Object) this, 26);

    public final void a() {
        int i2 = this.f3407d + 1;
        this.f3407d = i2;
        if (i2 != 1) {
            return;
        }
        if (this.f3408f) {
            this.f3410j.e(C0219m.ON_RESUME);
            this.f3408f = false;
            return;
        }
        Handler handler = this.f3409i;
        g.b(handler);
        handler.removeCallbacks(this.f3411o);
    }

    public final C0221o getLifecycle() {
        return this.f3410j;
    }
}
