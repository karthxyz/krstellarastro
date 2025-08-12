package androidx.appcompat.widget;

import android.view.ViewTreeObserver;
import android.widget.PopupWindow;

public final class W implements PopupWindow.OnDismissListener {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ViewTreeObserver.OnGlobalLayoutListener f2363c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ X f2364d;

    public W(X x2, Q q2) {
        this.f2364d = x2;
        this.f2363c = q2;
    }

    public final void onDismiss() {
        ViewTreeObserver viewTreeObserver = this.f2364d.f2373P.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.removeGlobalOnLayoutListener(this.f2363c);
        }
    }
}
