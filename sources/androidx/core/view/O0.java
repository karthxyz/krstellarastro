package androidx.core.view;

import C.j;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import t0.C0402G;

public final class O0 extends C0402G {

    /* renamed from: p  reason: collision with root package name */
    public final WindowInsetsController f2906p;

    /* renamed from: q  reason: collision with root package name */
    public final j f2907q;

    /* renamed from: r  reason: collision with root package name */
    public Window f2908r;

    public O0(WindowInsetsController windowInsetsController, j jVar) {
        this.f2906p = windowInsetsController;
        this.f2907q = jVar;
    }

    public final void A(boolean z2) {
        Window window = this.f2908r;
        if (z2) {
            if (window != null) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
            }
            this.f2906p.setSystemBarsAppearance(8, 8);
            return;
        }
        if (window != null) {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & -8193);
        }
        this.f2906p.setSystemBarsAppearance(0, 8);
    }

    public final void D(int i2) {
        if ((i2 & 8) != 0) {
            ((j) this.f2907q.f101d).x();
        }
        this.f2906p.show(i2 & -9);
    }

    public final void r() {
        ((j) this.f2907q.f101d).w();
        this.f2906p.hide(0);
    }

    public final boolean s() {
        this.f2906p.setSystemBarsAppearance(0, 0);
        return (this.f2906p.getSystemBarsAppearance() & 8) != 0;
    }

    public final void z(boolean z2) {
        Window window = this.f2908r;
        if (z2) {
            if (window != null) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 16);
            }
            this.f2906p.setSystemBarsAppearance(16, 16);
            return;
        }
        if (window != null) {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & -17);
        }
        this.f2906p.setSystemBarsAppearance(0, 16);
    }
}
