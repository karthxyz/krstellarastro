package androidx.fragment.app;

import android.view.View;
import androidx.core.view.C0144b0;
import androidx.core.view.M;
import java.util.WeakHashMap;

public final class d0 implements View.OnAttachStateChangeListener {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ View f3267c;

    public d0(View view) {
        this.f3267c = view;
    }

    public final void onViewAttachedToWindow(View view) {
        View view2 = this.f3267c;
        view2.removeOnAttachStateChangeListener(this);
        WeakHashMap weakHashMap = C0144b0.f2916a;
        M.c(view2);
    }

    public final void onViewDetachedFromWindow(View view) {
    }
}
