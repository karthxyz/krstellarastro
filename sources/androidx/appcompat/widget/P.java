package androidx.appcompat.widget;

import android.view.View;
import androidx.appcompat.view.menu.E;

public final class P extends I0 {

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ X f2316r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C0086a0 f2317s;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public P(C0086a0 a0Var, View view, X x2) {
        super(view);
        this.f2317s = a0Var;
        this.f2316r = x2;
    }

    public final E b() {
        return this.f2316r;
    }

    public final boolean c() {
        C0086a0 a0Var = this.f2317s;
        if (a0Var.getInternalPopup().a()) {
            return true;
        }
        a0Var.f2386j.k(a0Var.getTextDirection(), a0Var.getTextAlignment());
        return true;
    }
}
