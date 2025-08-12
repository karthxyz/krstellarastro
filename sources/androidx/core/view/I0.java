package androidx.core.view;

import C.f;
import android.os.Build;
import android.view.View;
import java.util.Objects;

public class I0 {

    /* renamed from: b  reason: collision with root package name */
    public static final L0 f2895b;

    /* renamed from: a  reason: collision with root package name */
    public final L0 f2896a;

    static {
        C0 c02;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            c02 = new B0();
        } else if (i2 >= 29) {
            c02 = new A0();
        } else {
            c02 = new z0();
        }
        f2895b = c02.b().f2900a.a().f2900a.b().f2900a.c();
    }

    public I0(L0 l02) {
        this.f2896a = l02;
    }

    public L0 a() {
        return this.f2896a;
    }

    public L0 b() {
        return this.f2896a;
    }

    public L0 c() {
        return this.f2896a;
    }

    public void d(View view) {
    }

    public C0159j e() {
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof I0)) {
            return false;
        }
        I0 i02 = (I0) obj;
        if (n() != i02.n() || m() != i02.m() || !Objects.equals(j(), i02.j()) || !Objects.equals(h(), i02.h()) || !Objects.equals(e(), i02.e())) {
            return false;
        }
        return true;
    }

    public f f(int i2) {
        return f.f92e;
    }

    public f g() {
        return j();
    }

    public f h() {
        return f.f92e;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{Boolean.valueOf(n()), Boolean.valueOf(m()), j(), h(), e()});
    }

    public f i() {
        return j();
    }

    public f j() {
        return f.f92e;
    }

    public f k() {
        return j();
    }

    public L0 l(int i2, int i3, int i4, int i5) {
        return f2895b;
    }

    public boolean m() {
        return false;
    }

    public boolean n() {
        return false;
    }

    public void p(L0 l02) {
    }

    public void o(f[] fVarArr) {
    }

    public void q(f fVar) {
    }
}
