package androidx.core.view;

import C.f;
import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.animation.Interpolator;
import androidx.appcompat.view.menu.C0084g;
import java.util.Objects;
import java.util.WeakHashMap;

public final class s0 implements View.OnApplyWindowInsetsListener {

    /* renamed from: a  reason: collision with root package name */
    public final C0172p0 f2967a;

    /* renamed from: b  reason: collision with root package name */
    public L0 f2968b;

    public s0(View view, C0172p0 p0Var) {
        L0 l02;
        C0 c02;
        this.f2967a = p0Var;
        WeakHashMap weakHashMap = C0144b0.f2916a;
        L0 a3 = P.a(view);
        if (a3 != null) {
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 30) {
                c02 = new B0(a3);
            } else if (i2 >= 29) {
                c02 = new A0(a3);
            } else {
                c02 = new z0(a3);
            }
            l02 = c02.b();
        } else {
            l02 = null;
        }
        this.f2968b = l02;
    }

    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        I0 i02;
        Interpolator interpolator;
        View view2 = view;
        WindowInsets windowInsets2 = windowInsets;
        if (!view.isLaidOut()) {
            this.f2968b = L0.h(view, windowInsets);
            return t0.i(view, windowInsets);
        }
        L0 h2 = L0.h(view, windowInsets);
        if (this.f2968b == null) {
            WeakHashMap weakHashMap = C0144b0.f2916a;
            this.f2968b = P.a(view);
        }
        if (this.f2968b == null) {
            this.f2968b = h2;
            return t0.i(view, windowInsets);
        }
        C0172p0 j2 = t0.j(view);
        if (j2 != null && Objects.equals(j2.mDispachedInsets, windowInsets2)) {
            return t0.i(view, windowInsets);
        }
        L0 l02 = this.f2968b;
        int i2 = 1;
        int i3 = 0;
        while (true) {
            i02 = h2.f2900a;
            if (i2 > 256) {
                break;
            }
            if (!i02.f(i2).equals(l02.f2900a.f(i2))) {
                i3 |= i2;
            }
            i2 <<= 1;
        }
        if (i3 == 0) {
            return t0.i(view, windowInsets);
        }
        L0 l03 = this.f2968b;
        if ((i3 & 8) == 0) {
            interpolator = t0.g;
        } else if (i02.f(8).f96d > l03.f2900a.f(8).f96d) {
            interpolator = t0.f2974e;
        } else {
            interpolator = t0.f2975f;
        }
        x0 x0Var = new x0(i3, interpolator, 160);
        x0Var.f2987a.d(0.0f);
        ValueAnimator duration = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f}).setDuration(x0Var.f2987a.a());
        f f2 = i02.f(i3);
        f f3 = l03.f2900a.f(i3);
        int min = Math.min(f2.f93a, f3.f93a);
        int i4 = f2.f94b;
        int i5 = f3.f94b;
        int min2 = Math.min(i4, i5);
        int i6 = f2.f95c;
        int i7 = f3.f95c;
        int min3 = Math.min(i6, i7);
        ValueAnimator valueAnimator = duration;
        int i8 = f2.f96d;
        int i9 = i3;
        int i10 = f3.f96d;
        C0170o0 o0Var = new C0170o0(f.b(min, min2, min3, Math.min(i8, i10)), f.b(Math.max(f2.f93a, f3.f93a), Math.max(i4, i5), Math.max(i6, i7), Math.max(i8, i10)));
        t0.f(view2, x0Var, windowInsets2, false);
        ValueAnimator valueAnimator2 = valueAnimator;
        valueAnimator2.addUpdateListener(new q0(x0Var, h2, l03, i9, view));
        valueAnimator2.addListener(new r0(view2, x0Var));
        A.a(view2, new C0084g(view2, x0Var, o0Var, valueAnimator2));
        this.f2968b = h2;
        return t0.i(view, windowInsets);
    }
}
