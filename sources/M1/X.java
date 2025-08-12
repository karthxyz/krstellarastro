package m1;

import T0.i;

public final class X extends W {

    /* renamed from: i  reason: collision with root package name */
    public final a0 f6394i;

    /* renamed from: j  reason: collision with root package name */
    public final Y f6395j;

    /* renamed from: o  reason: collision with root package name */
    public final C0530j f6396o;

    /* renamed from: p  reason: collision with root package name */
    public final Object f6397p;

    public X(a0 a0Var, Y y2, C0530j jVar, Object obj) {
        this.f6394i = a0Var;
        this.f6395j = y2;
        this.f6396o = jVar;
        this.f6397p = obj;
    }

    public final /* bridge */ /* synthetic */ Object f(Object obj) {
        p((Throwable) obj);
        return i.f1776a;
    }

    public final void p(Throwable th) {
        a0 a0Var = this.f6394i;
        a0Var.getClass();
        C0530j N2 = a0.N(this.f6396o);
        Y y2 = this.f6395j;
        Object obj = this.f6397p;
        if (N2 != null) {
            do {
                if (C0541v.k(N2.f6420i, false, new X(a0Var, y2, N2, obj), 1) == d0.f6412c) {
                    N2 = a0.N(N2);
                } else {
                    return;
                }
            } while (N2 != null);
        }
        a0Var.r(a0Var.A(y2, obj));
    }
}
