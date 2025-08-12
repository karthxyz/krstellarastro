package f;

import C0.e;
import K1.C0512d;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import androidx.core.view.C0144b0;
import androidx.core.view.C0166m0;
import androidx.core.view.M;
import java.util.WeakHashMap;

public final class v extends C0512d {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f4891b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f4892c;

    public /* synthetic */ v(Object obj, int i2) {
        this.f4891b = i2;
        this.f4892c = obj;
    }

    public void a() {
        Object obj = this.f4892c;
        switch (this.f4891b) {
            case 0:
                ((t) obj).f4888d.f4697D.setVisibility(0);
                return;
            case 1:
                D d2 = (D) obj;
                d2.f4697D.setVisibility(0);
                if (d2.f4697D.getParent() instanceof View) {
                    WeakHashMap weakHashMap = C0144b0.f2916a;
                    M.c((View) d2.f4697D.getParent());
                    return;
                }
                return;
            default:
                return;
        }
    }

    public final void onAnimationEnd() {
        Object obj = this.f4892c;
        switch (this.f4891b) {
            case 0:
                t tVar = (t) obj;
                tVar.f4888d.f4697D.setAlpha(1.0f);
                D d2 = tVar.f4888d;
                d2.f4699G.d((C0166m0) null);
                d2.f4699G = null;
                return;
            case 1:
                D d3 = (D) obj;
                d3.f4697D.setAlpha(1.0f);
                d3.f4699G.d((C0166m0) null);
                d3.f4699G = null;
                return;
            default:
                e eVar = (e) obj;
                ((D) eVar.f128f).f4697D.setVisibility(8);
                D d4 = (D) eVar.f128f;
                PopupWindow popupWindow = d4.f4698E;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (d4.f4697D.getParent() instanceof View) {
                    WeakHashMap weakHashMap = C0144b0.f2916a;
                    M.c((View) d4.f4697D.getParent());
                }
                d4.f4697D.e();
                d4.f4699G.d((C0166m0) null);
                d4.f4699G = null;
                ViewGroup viewGroup = d4.f4701I;
                WeakHashMap weakHashMap2 = C0144b0.f2916a;
                M.c(viewGroup);
                return;
        }
    }
}
