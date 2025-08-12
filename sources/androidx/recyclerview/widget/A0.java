package androidx.recyclerview.widget;

import android.view.View;

public final class A0 {

    /* renamed from: a  reason: collision with root package name */
    public final z0 f3495a;

    /* renamed from: b  reason: collision with root package name */
    public final y0 f3496b;

    /* JADX WARNING: type inference failed for: r2v1, types: [androidx.recyclerview.widget.y0, java.lang.Object] */
    public A0(z0 z0Var) {
        this.f3495a = z0Var;
        ? obj = new Object();
        obj.f3772a = 0;
        this.f3496b = obj;
    }

    public final View a(int i2, int i3, int i4, int i5) {
        int i6;
        z0 z0Var = this.f3495a;
        int d2 = z0Var.d();
        int a3 = z0Var.a();
        if (i3 > i2) {
            i6 = 1;
        } else {
            i6 = -1;
        }
        View view = null;
        while (i2 != i3) {
            View c3 = z0Var.c(i2);
            int b3 = z0Var.b(c3);
            int e2 = z0Var.e(c3);
            y0 y0Var = this.f3496b;
            y0Var.f3773b = d2;
            y0Var.f3774c = a3;
            y0Var.f3775d = b3;
            y0Var.f3776e = e2;
            if (i4 != 0) {
                y0Var.f3772a = i4;
                if (y0Var.a()) {
                    return c3;
                }
            }
            if (i5 != 0) {
                y0Var.f3772a = i5;
                if (y0Var.a()) {
                    view = c3;
                }
            }
            i2 += i6;
        }
        return view;
    }

    public final boolean b(View view) {
        z0 z0Var = this.f3495a;
        int d2 = z0Var.d();
        int a3 = z0Var.a();
        int b3 = z0Var.b(view);
        int e2 = z0Var.e(view);
        y0 y0Var = this.f3496b;
        y0Var.f3773b = d2;
        y0Var.f3774c = a3;
        y0Var.f3775d = b3;
        y0Var.f3776e = e2;
        y0Var.f3772a = 24579;
        return y0Var.a();
    }
}
