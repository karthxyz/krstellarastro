package androidx.core.view;

import C.f;
import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;

public final class q0 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ x0 f2960a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ L0 f2961b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ L0 f2962c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f2963d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ View f2964e;

    public q0(x0 x0Var, L0 l02, L0 l03, int i2, View view) {
        this.f2960a = x0Var;
        this.f2961b = l02;
        this.f2962c = l03;
        this.f2963d = i2;
        this.f2964e = view;
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        C0 c02;
        float f2;
        x0 x0Var;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        x0 x0Var2 = this.f2960a;
        x0Var2.f2987a.d(animatedFraction);
        float b3 = x0Var2.f2987a.b();
        PathInterpolator pathInterpolator = t0.f2974e;
        int i2 = Build.VERSION.SDK_INT;
        L0 l02 = this.f2961b;
        if (i2 >= 30) {
            c02 = new B0(l02);
        } else if (i2 >= 29) {
            c02 = new A0(l02);
        } else {
            c02 = new z0(l02);
        }
        int i3 = 1;
        while (i3 <= 256) {
            if ((this.f2963d & i3) == 0) {
                c02.c(i3, l02.f2900a.f(i3));
                f2 = b3;
                x0Var = x0Var2;
            } else {
                f f3 = l02.f2900a.f(i3);
                f f4 = this.f2962c.f2900a.f(i3);
                float f5 = 1.0f - b3;
                f2 = b3;
                x0Var = x0Var2;
                c02.c(i3, L0.e(f3, (int) (((double) (((float) (f3.f93a - f4.f93a)) * f5)) + 0.5d), (int) (((double) (((float) (f3.f94b - f4.f94b)) * f5)) + 0.5d), (int) (((double) (((float) (f3.f95c - f4.f95c)) * f5)) + 0.5d), (int) (((double) (((float) (f3.f96d - f4.f96d)) * f5)) + 0.5d)));
            }
            i3 <<= 1;
            b3 = f2;
            x0Var2 = x0Var;
        }
        t0.g(this.f2964e, c02.b(), Collections.singletonList(x0Var2));
    }
}
