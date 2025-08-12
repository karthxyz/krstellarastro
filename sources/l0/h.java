package l0;

import B.d;
import T0.g;
import android.content.Context;
import androidx.lifecycle.O;
import k0.c;

public final class h implements c {

    /* renamed from: c  reason: collision with root package name */
    public final Context f5215c;

    /* renamed from: d  reason: collision with root package name */
    public final String f5216d;

    /* renamed from: f  reason: collision with root package name */
    public final d f5217f;
    public final boolean g;

    /* renamed from: i  reason: collision with root package name */
    public final boolean f5218i;

    /* renamed from: j  reason: collision with root package name */
    public final g f5219j = new g(new O(this, 2));

    /* renamed from: o  reason: collision with root package name */
    public boolean f5220o;

    public h(Context context, String str, d dVar, boolean z2, boolean z3) {
        f1.g.e(context, "context");
        f1.g.e(dVar, "callback");
        this.f5215c = context;
        this.f5216d = str;
        this.f5217f = dVar;
        this.g = z2;
        this.f5218i = z3;
    }

    public final void close() {
        if (this.f5219j.f1773d != T0.h.f1775a) {
            ((g) this.f5219j.a()).close();
        }
    }

    public final c m() {
        return ((g) this.f5219j.a()).a(true);
    }

    public final void setWriteAheadLoggingEnabled(boolean z2) {
        if (this.f5219j.f1773d != T0.h.f1775a) {
            g gVar = (g) this.f5219j.a();
            f1.g.e(gVar, "sQLiteOpenHelper");
            gVar.setWriteAheadLoggingEnabled(z2);
        }
        this.f5220o = z2;
    }
}
