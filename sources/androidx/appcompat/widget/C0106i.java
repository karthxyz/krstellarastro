package androidx.appcompat.widget;

import android.content.Context;
import android.view.View;
import androidx.appcompat.view.menu.G;
import androidx.appcompat.view.menu.o;
import androidx.appcompat.view.menu.q;
import androidx.appcompat.view.menu.w;
import androidx.appcompat.view.menu.y;
import com.guruvashishta.brahmaved.R;

/* renamed from: androidx.appcompat.widget.i  reason: case insensitive filesystem */
public final class C0106i extends y {

    /* renamed from: m  reason: collision with root package name */
    public final /* synthetic */ int f2419m = 0;
    public final /* synthetic */ C0116n n;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0106i(C0116n nVar, Context context, o oVar, C0112l lVar) {
        super(R.attr.actionOverflowMenuStyle, 0, context, lVar, oVar, true);
        this.n = nVar;
        this.g = 8388613;
        C0122q qVar = nVar.F;
        this.f2171i = qVar;
        w wVar = this.f2172j;
        if (wVar != null) {
            wVar.setCallback(qVar);
        }
    }

    public final void c() {
        switch (this.f2419m) {
            case 0:
                C0116n nVar = this.n;
                nVar.f2455C = null;
                nVar.f2458G = 0;
                super.c();
                return;
            default:
                C0116n nVar2 = this.n;
                o oVar = nVar2.f2461f;
                if (oVar != null) {
                    oVar.close();
                }
                nVar2.f2454B = null;
                super.c();
                return;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0106i(C0116n nVar, Context context, G g, View view) {
        super(R.attr.actionOverflowMenuStyle, 0, context, view, g, false);
        this.n = nVar;
        if (!((q) g.getItem()).f()) {
            View view2 = nVar.f2467r;
            this.f2169f = view2 == null ? (View) nVar.f2465p : view2;
        }
        C0122q qVar = nVar.F;
        this.f2171i = qVar;
        w wVar = this.f2172j;
        if (wVar != null) {
            wVar.setCallback(qVar);
        }
    }
}
