package androidx.appcompat.widget;

import android.view.ViewTreeObserver;

public final class Q implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f2320c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f2321d;

    public /* synthetic */ Q(Object obj, int i2) {
        this.f2320c = i2;
        this.f2321d = obj;
    }

    public final void onGlobalLayout() {
        switch (this.f2320c) {
            case 0:
                C0086a0 a0Var = (C0086a0) this.f2321d;
                if (!a0Var.getInternalPopup().a()) {
                    a0Var.f2386j.k(a0Var.getTextDirection(), a0Var.getTextAlignment());
                }
                ViewTreeObserver viewTreeObserver = a0Var.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeOnGlobalLayoutListener(this);
                    return;
                }
                return;
            default:
                X x2 = (X) this.f2321d;
                C0086a0 a0Var2 = x2.f2373P;
                x2.getClass();
                if (!a0Var2.isAttachedToWindow() || !a0Var2.getGlobalVisibleRect(x2.f2371N)) {
                    x2.dismiss();
                    return;
                }
                x2.q();
                x2.show();
                return;
        }
    }
}
