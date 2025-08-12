package androidx.customview.widget;

import android.view.animation.Interpolator;

public final class f implements Interpolator {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3029a;

    public /* synthetic */ f(int i2) {
        this.f3029a = i2;
    }

    public final float getInterpolation(float f2) {
        switch (this.f3029a) {
            case 0:
                float f3 = f2 - 1.0f;
                return (f3 * f3 * f3 * f3 * f3) + 1.0f;
            case 1:
                float f4 = f2 - 1.0f;
                return (f4 * f4 * f4 * f4 * f4) + 1.0f;
            default:
                float f5 = f2 - 1.0f;
                return (f5 * f5 * f5 * f5 * f5) + 1.0f;
        }
    }
}
