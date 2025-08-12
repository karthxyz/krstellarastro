package H0;

import androidx.fragment.app.E;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.d;
import com.guruvashishta.brahmaved.Tabs;

/* renamed from: H0.r1  reason: case insensitive filesystem */
public final class C0052r1 extends d {

    /* renamed from: j  reason: collision with root package name */
    public final int f1053j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ Tabs f1054k;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0052r1(Tabs tabs, E e2, int i2) {
        super(e2);
        this.f1054k = tabs;
        this.f1053j = i2;
    }

    public final Fragment c(int i2) {
        int i3;
        Tabs tabs = this.f1054k;
        boolean z2 = tabs.f4516u;
        if (!z2 || i2 <= 0) {
            i3 = i2;
        } else {
            i3 = i2 + 1;
        }
        if (z2 && i3 > 6) {
            i3 += 2;
        }
        switch (i3) {
            case 1:
                C0005b1 b1Var = new C0005b1();
                b1Var.setArguments(tabs.g());
                tabs.f4514s[i2] = b1Var;
                return b1Var;
            case 2:
                C0023h1 h1Var = new C0023h1();
                h1Var.setArguments(tabs.g());
                tabs.f4514s[i2] = h1Var;
                return h1Var;
            case 3:
                tabs.f4511p = i2;
                C0002a1 a1Var = new C0002a1();
                a1Var.setArguments(tabs.g());
                tabs.f4514s[i2] = a1Var;
                return a1Var;
            case 4:
                tabs.f4510o = i2;
                V0 v02 = new V0();
                v02.setArguments(tabs.g());
                tabs.f4514s[i2] = v02;
                return v02;
            case 5:
                Y0 y02 = new Y0();
                y02.setArguments(tabs.g());
                tabs.f4514s[i2] = y02;
                return y02;
            case 6:
                Z0 z02 = new Z0();
                z02.setArguments(tabs.g());
                tabs.f4514s[i2] = z02;
                return z02;
            case 7:
                C0038m1 m1Var = new C0038m1();
                m1Var.setArguments(tabs.g());
                tabs.f4514s[i2] = m1Var;
                return m1Var;
            case 8:
                E0 e02 = new E0();
                e02.setArguments(tabs.g());
                tabs.f4514s[i2] = e02;
                return e02;
            case 9:
                J0 j02 = new J0();
                j02.setArguments(tabs.g());
                tabs.f4514s[i2] = j02;
                return j02;
            case 10:
                S0 s02 = new S0();
                s02.setArguments(tabs.g());
                tabs.f4514s[i2] = s02;
                return s02;
            case 11:
                C0066w0 w0Var = new C0066w0();
                w0Var.setArguments(tabs.g());
                tabs.f4514s[i2] = w0Var;
                return w0Var;
            case 12:
                C0072z0 z0Var = new C0072z0();
                z0Var.setArguments(tabs.g());
                tabs.f4514s[i2] = z0Var;
                return z0Var;
            case 13:
                I0 i02 = new I0();
                i02.setArguments(tabs.g());
                tabs.f4514s[i2] = i02;
                return i02;
            case 14:
                C0035l1 l1Var = new C0035l1();
                l1Var.setArguments(tabs.g());
                tabs.f4514s[i2] = l1Var;
                return l1Var;
            case 15:
                C0029j1 j1Var = new C0029j1();
                j1Var.setArguments(tabs.g());
                tabs.f4514s[i2] = j1Var;
                return j1Var;
            case 16:
                L0 l02 = new L0();
                l02.setArguments(tabs.g());
                tabs.f4514s[i2] = l02;
                return l02;
            case 17:
                C0 c02 = new C0();
                c02.setArguments(tabs.g());
                tabs.f4514s[i2] = c02;
                return c02;
            case 18:
                C0068x0 x0Var = new C0068x0();
                x0Var.setArguments(tabs.g());
                tabs.f4514s[i2] = x0Var;
                return x0Var;
            case 19:
                B0 b02 = new B0();
                b02.setArguments(tabs.g());
                tabs.f4514s[i2] = b02;
                return b02;
            case 20:
                G0 g02 = new G0();
                g02.setArguments(tabs.g());
                tabs.f4514s[i2] = g02;
                return g02;
            default:
                C0011d1 d1Var = new C0011d1();
                d1Var.setArguments(tabs.g());
                tabs.f4514s[i2] = d1Var;
                return d1Var;
        }
    }

    public final int getItemCount() {
        return this.f1053j;
    }
}
