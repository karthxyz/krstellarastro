package androidx.core.view;

import android.os.Build;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Map;
import java.util.WeakHashMap;

public final class L implements ViewTreeObserver.OnGlobalLayoutListener, View.OnAttachStateChangeListener {

    /* renamed from: c  reason: collision with root package name */
    public final WeakHashMap f2898c = new WeakHashMap();

    public final void onGlobalLayout() {
        boolean z2;
        int i2;
        if (Build.VERSION.SDK_INT < 28) {
            for (Map.Entry entry : this.f2898c.entrySet()) {
                View view = (View) entry.getKey();
                boolean booleanValue = ((Boolean) entry.getValue()).booleanValue();
                if (!view.isShown() || view.getWindowVisibility() != 0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (booleanValue != z2) {
                    if (z2) {
                        i2 = 16;
                    } else {
                        i2 = 32;
                    }
                    C0144b0.i(i2, view);
                    entry.setValue(Boolean.valueOf(z2));
                }
            }
        }
    }

    public final void onViewAttachedToWindow(View view) {
        view.getViewTreeObserver().addOnGlobalLayoutListener(this);
    }

    public final void onViewDetachedFromWindow(View view) {
    }
}
