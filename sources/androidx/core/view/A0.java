package androidx.core.view;

import C.f;
import H0.y1;
import android.view.View;
import android.view.WindowInsets;

public class A0 extends C0 {

    /* renamed from: c  reason: collision with root package name */
    public final WindowInsets.Builder f2866c;

    public A0() {
        this.f2866c = y1.f();
    }

    public L0 b() {
        a();
        L0 h2 = L0.h((View) null, this.f2866c.build());
        h2.f2900a.o(this.f2870b);
        return h2;
    }

    public void d(f fVar) {
        this.f2866c.setMandatorySystemGestureInsets(fVar.d());
    }

    public void e(f fVar) {
        this.f2866c.setStableInsets(fVar.d());
    }

    public void f(f fVar) {
        this.f2866c.setSystemGestureInsets(fVar.d());
    }

    public void g(f fVar) {
        this.f2866c.setSystemWindowInsets(fVar.d());
    }

    public void h(f fVar) {
        this.f2866c.setTappableElementInsets(fVar.d());
    }

    public A0(L0 l02) {
        super(l02);
        WindowInsets g = l02.g();
        this.f2866c = g != null ? y1.g(g) : y1.f();
    }
}
