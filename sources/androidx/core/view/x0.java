package androidx.core.view;

import D0.e;
import android.os.Build;
import android.view.animation.Interpolator;

public final class x0 {

    /* renamed from: a  reason: collision with root package name */
    public w0 f2987a;

    public x0(int i2, Interpolator interpolator, long j2) {
        w0 w0Var;
        if (Build.VERSION.SDK_INT >= 30) {
            w0Var = new v0(e.l(i2, interpolator, j2));
        } else {
            w0Var = new w0(i2, interpolator, j2);
        }
        this.f2987a = w0Var;
    }
}
