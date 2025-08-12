package androidx.appcompat.widget;

import K1.C0512d;
import androidx.core.view.C0166m0;
import k.C0363j;

public final class v1 extends C0512d {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f2516b = 0;

    /* renamed from: c  reason: collision with root package name */
    public boolean f2517c;

    /* renamed from: d  reason: collision with root package name */
    public int f2518d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Object f2519e;

    public v1(w1 w1Var, int i2) {
        this.f2519e = w1Var;
        this.f2518d = i2;
        this.f2517c = false;
    }

    public final void a() {
        switch (this.f2516b) {
            case 0:
                ((w1) this.f2519e).f2529a.setVisibility(0);
                return;
            default:
                if (!this.f2517c) {
                    this.f2517c = true;
                    C0166m0 m0Var = ((C0363j) this.f2519e).f5174d;
                    if (m0Var != null) {
                        m0Var.a();
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public void onAnimationCancel() {
        switch (this.f2516b) {
            case 0:
                this.f2517c = true;
                return;
            default:
                return;
        }
    }

    public final void onAnimationEnd() {
        switch (this.f2516b) {
            case 0:
                if (!this.f2517c) {
                    ((w1) this.f2519e).f2529a.setVisibility(this.f2518d);
                    return;
                }
                return;
            default:
                int i2 = this.f2518d + 1;
                this.f2518d = i2;
                C0363j jVar = (C0363j) this.f2519e;
                if (i2 == jVar.f5171a.size()) {
                    C0166m0 m0Var = jVar.f5174d;
                    if (m0Var != null) {
                        m0Var.onAnimationEnd();
                    }
                    this.f2518d = 0;
                    this.f2517c = false;
                    jVar.f5175e = false;
                    return;
                }
                return;
        }
    }

    public v1(C0363j jVar) {
        this.f2519e = jVar;
        this.f2517c = false;
        this.f2518d = 0;
    }
}
