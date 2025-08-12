package com.google.android.material.animation;

import Y.a;
import Y.b;
import android.animation.TimeInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;

public class AnimationUtils {
    public static final TimeInterpolator DECELERATE_INTERPOLATOR = new DecelerateInterpolator();
    public static final TimeInterpolator FAST_OUT_LINEAR_IN_INTERPOLATOR = new a(0);
    public static final TimeInterpolator FAST_OUT_SLOW_IN_INTERPOLATOR = new b();
    public static final TimeInterpolator LINEAR_INTERPOLATOR = new LinearInterpolator();
    public static final TimeInterpolator LINEAR_OUT_SLOW_IN_INTERPOLATOR = new a(1);

    public static float lerp(float f2, float f3, float f4) {
        return com.google.common.math.a.e(f3, f2, f4, f2);
    }

    public static float lerp(float f2, float f3, float f4, float f5, float f6) {
        if (f6 <= f4) {
            return f2;
        }
        return f6 >= f5 ? f3 : lerp(f2, f3, (f6 - f4) / (f5 - f4));
    }

    public static int lerp(int i2, int i3, float f2) {
        return Math.round(f2 * ((float) (i3 - i2))) + i2;
    }
}
