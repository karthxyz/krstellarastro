package androidx.core.view;

import android.view.ViewConfiguration;

/* renamed from: androidx.core.view.d0  reason: case insensitive filesystem */
public abstract class C0148d0 {
    public static int a(ViewConfiguration viewConfiguration) {
        return viewConfiguration.getScaledHoverSlop();
    }

    public static boolean b(ViewConfiguration viewConfiguration) {
        return viewConfiguration.shouldShowMenuShortcutsWhenKeyboardPresent();
    }
}
