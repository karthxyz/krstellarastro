package androidx.core.view;

import C.f;
import android.view.View;
import android.view.WindowInsets;

public class G0 extends F0 {
    public f n = null;

    /* renamed from: o  reason: collision with root package name */
    public f f2886o = null;

    /* renamed from: p  reason: collision with root package name */
    public f f2887p = null;

    public G0(L0 l02, WindowInsets windowInsets) {
        super(l02, windowInsets);
    }

    public f g() {
        if (this.f2886o == null) {
            this.f2886o = f.c(this.f2877c.getMandatorySystemGestureInsets());
        }
        return this.f2886o;
    }

    public f i() {
        if (this.n == null) {
            this.n = f.c(this.f2877c.getSystemGestureInsets());
        }
        return this.n;
    }

    public f k() {
        if (this.f2887p == null) {
            this.f2887p = f.c(this.f2877c.getTappableElementInsets());
        }
        return this.f2887p;
    }

    public L0 l(int i2, int i3, int i4, int i5) {
        return L0.h((View) null, this.f2877c.inset(i2, i3, i4, i5));
    }

    public void q(f fVar) {
    }
}
