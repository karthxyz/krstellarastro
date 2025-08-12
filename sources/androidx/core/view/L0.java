package androidx.core.view;

import C.f;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;
import java.util.WeakHashMap;

public final class L0 {

    /* renamed from: b  reason: collision with root package name */
    public static final L0 f2899b = (Build.VERSION.SDK_INT >= 30 ? H0.f2889q : I0.f2895b);

    /* renamed from: a  reason: collision with root package name */
    public final I0 f2900a;

    public L0() {
        this.f2900a = new I0(this);
    }

    public static f e(f fVar, int i2, int i3, int i4, int i5) {
        int max = Math.max(0, fVar.f93a - i2);
        int max2 = Math.max(0, fVar.f94b - i3);
        int max3 = Math.max(0, fVar.f95c - i4);
        int max4 = Math.max(0, fVar.f96d - i5);
        if (max == i2 && max2 == i3 && max3 == i4 && max4 == i5) {
            return fVar;
        }
        return f.b(max, max2, max3, max4);
    }

    public static L0 h(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        L0 l02 = new L0(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap weakHashMap = C0144b0.f2916a;
            L0 a3 = P.a(view);
            I0 i02 = l02.f2900a;
            i02.p(a3);
            i02.d(view.getRootView());
        }
        return l02;
    }

    public final int a() {
        return this.f2900a.j().f96d;
    }

    public final int b() {
        return this.f2900a.j().f93a;
    }

    public final int c() {
        return this.f2900a.j().f95c;
    }

    public final int d() {
        return this.f2900a.j().f94b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof L0)) {
            return false;
        }
        return Objects.equals(this.f2900a, ((L0) obj).f2900a);
    }

    public final L0 f(int i2, int i3, int i4, int i5) {
        C0 c02;
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 30) {
            c02 = new B0(this);
        } else if (i6 >= 29) {
            c02 = new A0(this);
        } else {
            c02 = new z0(this);
        }
        c02.g(f.b(i2, i3, i4, i5));
        return c02.b();
    }

    public final WindowInsets g() {
        I0 i02 = this.f2900a;
        if (i02 instanceof D0) {
            return ((D0) i02).f2877c;
        }
        return null;
    }

    public final int hashCode() {
        I0 i02 = this.f2900a;
        if (i02 == null) {
            return 0;
        }
        return i02.hashCode();
    }

    public L0(WindowInsets windowInsets) {
        int i2 = Build.VERSION.SDK_INT;
        this.f2900a = i2 >= 30 ? new H0(this, windowInsets) : i2 >= 29 ? new G0(this, windowInsets) : i2 >= 28 ? new F0(this, windowInsets) : new E0(this, windowInsets);
    }
}
