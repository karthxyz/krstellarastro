package androidx.core.view;

import C.f;
import android.support.v4.media.session.b;

public abstract class C0 {

    /* renamed from: a  reason: collision with root package name */
    public final L0 f2869a;

    /* renamed from: b  reason: collision with root package name */
    public f[] f2870b;

    public C0() {
        this(new L0());
    }

    public final void a() {
        f[] fVarArr = this.f2870b;
        if (fVarArr != null) {
            f fVar = fVarArr[b.r(1)];
            f fVar2 = this.f2870b[b.r(2)];
            L0 l02 = this.f2869a;
            if (fVar2 == null) {
                fVar2 = l02.f2900a.f(2);
            }
            if (fVar == null) {
                fVar = l02.f2900a.f(1);
            }
            g(f.a(fVar, fVar2));
            f fVar3 = this.f2870b[b.r(16)];
            if (fVar3 != null) {
                f(fVar3);
            }
            f fVar4 = this.f2870b[b.r(32)];
            if (fVar4 != null) {
                d(fVar4);
            }
            f fVar5 = this.f2870b[b.r(64)];
            if (fVar5 != null) {
                h(fVar5);
            }
        }
    }

    public abstract L0 b();

    public void c(int i2, f fVar) {
        if (this.f2870b == null) {
            this.f2870b = new f[9];
        }
        for (int i3 = 1; i3 <= 256; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                this.f2870b[b.r(i3)] = fVar;
            }
        }
    }

    public abstract void e(f fVar);

    public abstract void g(f fVar);

    public C0(L0 l02) {
        this.f2869a = l02;
    }

    public void d(f fVar) {
    }

    public void f(f fVar) {
    }

    public void h(f fVar) {
    }
}
