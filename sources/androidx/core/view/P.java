package androidx.core.view;

import android.view.View;
import android.view.WindowInsets;

public abstract class P {
    public static L0 a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        L0 h2 = L0.h((View) null, rootWindowInsets);
        I0 i02 = h2.f2900a;
        i02.p(h2);
        i02.d(view.getRootView());
        return h2;
    }

    public static int b(View view) {
        return view.getScrollIndicators();
    }

    public static void c(View view, int i2) {
        view.setScrollIndicators(i2);
    }

    public static void d(View view, int i2, int i3) {
        view.setScrollIndicators(i2, i3);
    }
}
