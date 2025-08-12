package androidx.appcompat.view.menu;

import android.view.View;
import android.view.ViewTreeObserver;

/* renamed from: androidx.appcompat.view.menu.f  reason: case insensitive filesystem */
public final class C0083f implements View.OnAttachStateChangeListener {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f2075c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ w f2076d;

    public /* synthetic */ C0083f(w wVar, int i2) {
        this.f2075c = i2;
        this.f2076d = wVar;
    }

    public final void onViewAttachedToWindow(View view) {
        int i2 = this.f2075c;
    }

    public final void onViewDetachedFromWindow(View view) {
        switch (this.f2075c) {
            case 0:
                i iVar = (i) this.f2076d;
                ViewTreeObserver viewTreeObserver = iVar.f2089G;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        iVar.f2089G = view.getViewTreeObserver();
                    }
                    iVar.f2089G.removeGlobalOnLayoutListener(iVar.f2099r);
                }
                view.removeOnAttachStateChangeListener(this);
                return;
            default:
                F f2 = (F) this.f2076d;
                ViewTreeObserver viewTreeObserver2 = f2.f2036x;
                if (viewTreeObserver2 != null) {
                    if (!viewTreeObserver2.isAlive()) {
                        f2.f2036x = view.getViewTreeObserver();
                    }
                    f2.f2036x.removeGlobalOnLayoutListener(f2.f2030r);
                }
                view.removeOnAttachStateChangeListener(this);
                return;
        }
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }
}
