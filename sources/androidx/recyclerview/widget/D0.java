package androidx.recyclerview.widget;

import p.C0381h;
import p.C0382i;
import p.C0384k;

public final class D0 {

    /* renamed from: a  reason: collision with root package name */
    public final C0384k f3508a = new C0384k();

    /* renamed from: b  reason: collision with root package name */
    public final C0381h f3509b = new C0381h();

    public final void a(o0 o0Var, O o2) {
        C0384k kVar = this.f3508a;
        B0 b02 = (B0) kVar.get(o0Var);
        if (b02 == null) {
            b02 = B0.a();
            kVar.put(o0Var, b02);
        }
        b02.f3503c = o2;
        b02.f3501a |= 8;
    }

    public final O b(o0 o0Var, int i2) {
        B0 b02;
        O o2;
        C0384k kVar = this.f3508a;
        int d2 = kVar.d(o0Var);
        if (d2 >= 0 && (b02 = (B0) kVar.i(d2)) != null) {
            int i3 = b02.f3501a;
            if ((i3 & i2) != 0) {
                int i4 = i3 & (~i2);
                b02.f3501a = i4;
                if (i2 == 4) {
                    o2 = b02.f3502b;
                } else if (i2 == 8) {
                    o2 = b02.f3503c;
                } else {
                    throw new IllegalArgumentException("Must provide flag PRE or POST");
                }
                if ((i4 & 12) == 0) {
                    kVar.g(d2);
                    b02.f3501a = 0;
                    b02.f3502b = null;
                    b02.f3503c = null;
                    B0.f3500d.a(b02);
                }
                return o2;
            }
        }
        return null;
    }

    public final void c(o0 o0Var) {
        B0 b02 = (B0) this.f3508a.get(o0Var);
        if (b02 != null) {
            b02.f3501a &= -2;
        }
    }

    public final void d(o0 o0Var) {
        C0381h hVar = this.f3509b;
        int x2 = hVar.x() - 1;
        while (true) {
            if (x2 < 0) {
                break;
            } else if (o0Var == hVar.y(x2)) {
                Object[] objArr = hVar.f5277f;
                Object obj = objArr[x2];
                Object obj2 = C0382i.f5278a;
                if (obj != obj2) {
                    objArr[x2] = obj2;
                    hVar.f5275c = true;
                }
            } else {
                x2--;
            }
        }
        B0 b02 = (B0) this.f3508a.remove(o0Var);
        if (b02 != null) {
            b02.f3501a = 0;
            b02.f3502b = null;
            b02.f3503c = null;
            B0.f3500d.a(b02);
        }
    }
}
