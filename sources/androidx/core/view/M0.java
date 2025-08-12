package androidx.core.view;

import C.j;
import android.view.View;
import android.view.Window;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import t0.C0402G;

public class M0 extends C0402G {

    /* renamed from: p  reason: collision with root package name */
    public final Window f2901p;

    /* renamed from: q  reason: collision with root package name */
    public final j f2902q;

    public M0(Window window, j jVar) {
        this.f2901p = window;
        this.f2902q = jVar;
    }

    public final void A(boolean z2) {
        if (z2) {
            Window window = this.f2901p;
            window.clearFlags(67108864);
            window.addFlags(Integer.MIN_VALUE);
            F(8192);
            return;
        }
        G(8192);
    }

    public final void D(int i2) {
        for (int i3 = 1; i3 <= 256; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                if (i3 == 1) {
                    G(4);
                    this.f2901p.clearFlags(UserVerificationMethods.USER_VERIFY_ALL);
                } else if (i3 == 2) {
                    G(2);
                } else if (i3 == 8) {
                    ((j) this.f2902q.f101d).x();
                }
            }
        }
    }

    public final void F(int i2) {
        View decorView = this.f2901p.getDecorView();
        decorView.setSystemUiVisibility(i2 | decorView.getSystemUiVisibility());
    }

    public final void G(int i2) {
        View decorView = this.f2901p.getDecorView();
        decorView.setSystemUiVisibility((~i2) & decorView.getSystemUiVisibility());
    }

    public final void r() {
        for (int i2 = 1; i2 <= 256; i2 <<= 1) {
            if ((8 & i2) != 0) {
                if (i2 == 1) {
                    F(4);
                } else if (i2 == 2) {
                    F(2);
                } else if (i2 == 8) {
                    ((j) this.f2902q.f101d).w();
                }
            }
        }
    }

    public final boolean s() {
        return (this.f2901p.getDecorView().getSystemUiVisibility() & 8192) != 0;
    }
}
