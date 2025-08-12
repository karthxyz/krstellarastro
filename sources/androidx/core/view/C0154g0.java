package androidx.core.view;

import android.view.ViewGroup;

/* renamed from: androidx.core.view.g0  reason: case insensitive filesystem */
public abstract class C0154g0 {
    public static int a(ViewGroup viewGroup) {
        return viewGroup.getNestedScrollAxes();
    }

    public static boolean b(ViewGroup viewGroup) {
        return viewGroup.isTransitionGroup();
    }

    public static void c(ViewGroup viewGroup, boolean z2) {
        viewGroup.setTransitionGroup(z2);
    }
}
