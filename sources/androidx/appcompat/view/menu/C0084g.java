package androidx.appcompat.view.menu;

import C.j;
import android.animation.ValueAnimator;
import android.view.MenuItem;
import android.view.View;
import androidx.core.view.C0170o0;
import androidx.core.view.t0;
import androidx.core.view.x0;

/* renamed from: androidx.appcompat.view.menu.g  reason: case insensitive filesystem */
public final class C0084g implements Runnable {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f2077c = 0;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f2078d;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Object f2079f;
    public final /* synthetic */ Object g;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ Object f2080i;

    public C0084g(j jVar, h hVar, q qVar, o oVar) {
        this.f2080i = jVar;
        this.f2078d = hVar;
        this.f2079f = qVar;
        this.g = oVar;
    }

    public final void run() {
        switch (this.f2077c) {
            case 0:
                h hVar = (h) this.f2078d;
                if (hVar != null) {
                    j jVar = (j) this.f2080i;
                    ((i) jVar.f101d).f2091I = true;
                    hVar.f2082b.close(false);
                    ((i) jVar.f101d).f2091I = false;
                }
                MenuItem menuItem = (MenuItem) this.f2079f;
                if (menuItem.isEnabled() && menuItem.hasSubMenu()) {
                    ((o) this.g).performItemAction(menuItem, 4);
                    return;
                }
                return;
            default:
                t0.h((View) this.f2078d, (x0) this.f2079f, (C0170o0) this.g);
                ((ValueAnimator) this.f2080i).start();
                return;
        }
    }

    public C0084g(View view, x0 x0Var, C0170o0 o0Var, ValueAnimator valueAnimator) {
        this.f2078d = view;
        this.f2079f = x0Var;
        this.g = o0Var;
        this.f2080i = valueAnimator;
    }
}
