package androidx.core.view;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;

public final class N implements View.OnApplyWindowInsetsListener {

    /* renamed from: a  reason: collision with root package name */
    public L0 f2903a = null;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f2904b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ C0179x f2905c;

    public N(View view, C0179x xVar) {
        this.f2904b = view;
        this.f2905c = xVar;
    }

    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        L0 h2 = L0.h(view, windowInsets);
        int i2 = Build.VERSION.SDK_INT;
        C0179x xVar = this.f2905c;
        if (i2 < 30) {
            O.a(windowInsets, this.f2904b);
            if (h2.equals(this.f2903a)) {
                return xVar.onApplyWindowInsets(view, h2).g();
            }
        }
        this.f2903a = h2;
        L0 onApplyWindowInsets = xVar.onApplyWindowInsets(view, h2);
        if (i2 >= 30) {
            return onApplyWindowInsets.g();
        }
        WeakHashMap weakHashMap = C0144b0.f2916a;
        M.c(view);
        return onApplyWindowInsets.g();
    }
}
