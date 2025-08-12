package androidx.core.view;

import C.j;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.inputmethod.InputMethodManager;
import java.util.concurrent.atomic.AtomicBoolean;

public final class E extends j {

    /* renamed from: f  reason: collision with root package name */
    public View f2881f;
    public WindowInsetsController g;

    public final void w() {
        WindowInsetsController windowInsetsController = this.g;
        View view = this.f2881f;
        if (windowInsetsController == null) {
            windowInsetsController = view != null ? view.getWindowInsetsController() : null;
        }
        if (windowInsetsController != null) {
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            D d2 = new D(atomicBoolean);
            windowInsetsController.addOnControllableInsetsChangedListener(d2);
            if (!atomicBoolean.get() && view != null) {
                ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
            }
            windowInsetsController.removeOnControllableInsetsChangedListener(d2);
            windowInsetsController.hide(WindowInsets.Type.ime());
            return;
        }
        super.w();
    }

    public final void x() {
        View view = this.f2881f;
        if (view != null && Build.VERSION.SDK_INT < 33) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).isActive();
        }
        WindowInsetsController windowInsetsController = this.g;
        if (windowInsetsController == null) {
            windowInsetsController = view != null ? view.getWindowInsetsController() : null;
        }
        if (windowInsetsController != null) {
            windowInsetsController.show(WindowInsets.Type.ime());
        } else {
            super.x();
        }
    }
}
