package androidx.coordinatorlayout.widget;

import android.view.View;
import androidx.core.view.C0179x;
import androidx.core.view.L0;

public final class a implements C0179x {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ CoordinatorLayout f2815c;

    public a(CoordinatorLayout coordinatorLayout) {
        this.f2815c = coordinatorLayout;
    }

    public final L0 onApplyWindowInsets(View view, L0 l02) {
        return this.f2815c.setWindowInsets(l02);
    }
}
