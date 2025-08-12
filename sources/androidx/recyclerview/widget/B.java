package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;

public abstract class B {

    /* renamed from: a  reason: collision with root package name */
    public final V f3497a;

    /* renamed from: b  reason: collision with root package name */
    public int f3498b = Integer.MIN_VALUE;

    /* renamed from: c  reason: collision with root package name */
    public final Rect f3499c = new Rect();

    public B(V v2) {
        this.f3497a = v2;
    }

    public static B a(V v2, int i2) {
        if (i2 == 0) {
            return new A(v2, 0);
        }
        if (i2 == 1) {
            return new A(v2, 1);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    public abstract int b(View view);

    public abstract int c(View view);

    public abstract int d(View view);

    public abstract int e(View view);

    public abstract int f();

    public abstract int g();

    public abstract int h();

    public abstract int i();

    public abstract int j();

    public abstract int k();

    public abstract int l();

    public final int m() {
        if (Integer.MIN_VALUE == this.f3498b) {
            return 0;
        }
        return l() - this.f3498b;
    }

    public abstract int n(View view);

    public abstract int o(View view);

    public abstract void p(int i2);
}
