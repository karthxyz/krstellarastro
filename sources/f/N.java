package f;

import K1.C0512d;
import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.core.view.C0144b0;
import androidx.core.view.M;
import java.util.WeakHashMap;
import k.C0354a;

public final class N extends C0512d {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f4753b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Q f4754c;

    public /* synthetic */ N(Q q2, int i2) {
        this.f4753b = i2;
        this.f4754c = q2;
    }

    public final void onAnimationEnd() {
        View view;
        Q q2 = this.f4754c;
        switch (this.f4753b) {
            case 0:
                if (q2.f4774o && (view = q2.g) != null) {
                    view.setTranslationY(0.0f);
                    q2.f4765d.setTranslationY(0.0f);
                }
                q2.f4765d.setVisibility(8);
                q2.f4765d.setTransitioning(false);
                q2.f4778s = null;
                C0354a aVar = q2.f4771k;
                if (aVar != null) {
                    aVar.f(q2.f4770j);
                    q2.f4770j = null;
                    q2.f4771k = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = q2.f4764c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = C0144b0.f2916a;
                    M.c(actionBarOverlayLayout);
                    return;
                }
                return;
            default:
                q2.f4778s = null;
                q2.f4765d.requestLayout();
                return;
        }
    }
}
