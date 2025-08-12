package androidx.recyclerview.widget;

import android.view.View;

/* renamed from: androidx.recyclerview.widget.v  reason: case insensitive filesystem */
public final class C0256v {

    /* renamed from: a  reason: collision with root package name */
    public B f3731a;

    /* renamed from: b  reason: collision with root package name */
    public int f3732b;

    /* renamed from: c  reason: collision with root package name */
    public int f3733c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f3734d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f3735e;

    public C0256v() {
        d();
    }

    public final void a() {
        this.f3733c = this.f3734d ? this.f3731a.g() : this.f3731a.k();
    }

    public final void b(int i2, View view) {
        if (this.f3734d) {
            this.f3733c = this.f3731a.m() + this.f3731a.b(view);
        } else {
            this.f3733c = this.f3731a.e(view);
        }
        this.f3732b = i2;
    }

    public final void c(int i2, View view) {
        int i3;
        int m2 = this.f3731a.m();
        if (m2 >= 0) {
            b(i2, view);
            return;
        }
        this.f3732b = i2;
        if (this.f3734d) {
            int g = (this.f3731a.g() - m2) - this.f3731a.b(view);
            this.f3733c = this.f3731a.g() - g;
            if (g > 0) {
                int c3 = this.f3733c - this.f3731a.c(view);
                int k2 = this.f3731a.k();
                int min = c3 - (Math.min(this.f3731a.e(view) - k2, 0) + k2);
                if (min < 0) {
                    i3 = Math.min(g, -min) + this.f3733c;
                } else {
                    return;
                }
            } else {
                return;
            }
        } else {
            int e2 = this.f3731a.e(view);
            int k3 = e2 - this.f3731a.k();
            this.f3733c = e2;
            if (k3 > 0) {
                int g2 = (this.f3731a.g() - Math.min(0, (this.f3731a.g() - m2) - this.f3731a.b(view))) - (this.f3731a.c(view) + e2);
                if (g2 < 0) {
                    i3 = this.f3733c - Math.min(k3, -g2);
                } else {
                    return;
                }
            } else {
                return;
            }
        }
        this.f3733c = i3;
    }

    public final void d() {
        this.f3732b = -1;
        this.f3733c = Integer.MIN_VALUE;
        this.f3734d = false;
        this.f3735e = false;
    }

    public final String toString() {
        return "AnchorInfo{mPosition=" + this.f3732b + ", mCoordinate=" + this.f3733c + ", mLayoutFromEnd=" + this.f3734d + ", mValid=" + this.f3735e + '}';
    }
}
