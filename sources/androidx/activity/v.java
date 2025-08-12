package androidx.activity;

import U0.d;
import androidx.fragment.app.O;
import e1.a;
import f1.g;

public final class v implements c {

    /* renamed from: c  reason: collision with root package name */
    public final O f1996c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ x f1997d;

    public v(x xVar, O o2) {
        this.f1997d = xVar;
        this.f1996c = o2;
    }

    public final void cancel() {
        x xVar = this.f1997d;
        d dVar = xVar.f2000b;
        O o2 = this.f1996c;
        dVar.remove(o2);
        if (g.a(xVar.f2001c, o2)) {
            o2.getClass();
            xVar.f2001c = null;
        }
        o2.getClass();
        o2.f3171b.remove(this);
        a aVar = o2.f3172c;
        if (aVar != null) {
            aVar.a();
        }
        o2.f3172c = null;
    }
}
