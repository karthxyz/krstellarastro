package f;

import android.view.ViewGroup;
import androidx.core.view.C0144b0;
import androidx.core.view.C0164l0;

public final class t implements Runnable {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f4887c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ D f4888d;

    public /* synthetic */ t(D d2, int i2) {
        this.f4887c = i2;
        this.f4888d = d2;
    }

    public final void run() {
        boolean z2;
        ViewGroup viewGroup;
        switch (this.f4887c) {
            case 0:
                D d2 = this.f4888d;
                if ((d2.f4725h0 & 1) != 0) {
                    d2.x(0);
                }
                if ((d2.f4725h0 & 4096) != 0) {
                    d2.x(108);
                }
                d2.f4724g0 = false;
                d2.f4725h0 = 0;
                return;
            default:
                D d3 = this.f4888d;
                d3.f4698E.showAtLocation(d3.f4697D, 55, 0, 0);
                C0164l0 l0Var = d3.f4699G;
                if (l0Var != null) {
                    l0Var.b();
                }
                if (!d3.f4700H || (viewGroup = d3.f4701I) == null || !viewGroup.isLaidOut()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2) {
                    d3.f4697D.setAlpha(0.0f);
                    C0164l0 a3 = C0144b0.a(d3.f4697D);
                    a3.a(1.0f);
                    d3.f4699G = a3;
                    a3.d(new v(this, 0));
                    return;
                }
                d3.f4697D.setAlpha(1.0f);
                d3.f4697D.setVisibility(0);
                return;
        }
    }
}
