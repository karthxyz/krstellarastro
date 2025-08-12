package androidx.core.view;

import C.f;
import android.view.View;
import android.view.WindowInsets;

public class E0 extends D0 {

    /* renamed from: m  reason: collision with root package name */
    public f f2882m = null;

    public E0(L0 l02, WindowInsets windowInsets) {
        super(l02, windowInsets);
    }

    public L0 b() {
        return L0.h((View) null, this.f2877c.consumeStableInsets());
    }

    public L0 c() {
        return L0.h((View) null, this.f2877c.consumeSystemWindowInsets());
    }

    public final f h() {
        if (this.f2882m == null) {
            WindowInsets windowInsets = this.f2877c;
            this.f2882m = f.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        }
        return this.f2882m;
    }

    public boolean m() {
        return this.f2877c.isConsumed();
    }

    public void q(f fVar) {
        this.f2882m = fVar;
    }
}
