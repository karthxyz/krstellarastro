package androidx.core.view;

import android.view.WindowInsetsAnimation;
import android.view.animation.Interpolator;

public final class v0 extends w0 {

    /* renamed from: e  reason: collision with root package name */
    public final WindowInsetsAnimation f2980e;

    public v0(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, (Interpolator) null, 0);
        this.f2980e = windowInsetsAnimation;
    }

    public final long a() {
        return this.f2980e.getDurationMillis();
    }

    public final float b() {
        return this.f2980e.getInterpolatedFraction();
    }

    public final int c() {
        return this.f2980e.getTypeMask();
    }

    public final void d(float f2) {
        this.f2980e.setFraction(f2);
    }
}
