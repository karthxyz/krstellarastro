package androidx.appcompat.widget;

import android.view.MenuItem;
import androidx.appcompat.view.menu.G;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.view.menu.o;
import androidx.appcompat.view.menu.z;

/* renamed from: androidx.appcompat.widget.q  reason: case insensitive filesystem */
public class C0122q implements m, z, C0109j0 {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f2485c;

    public /* synthetic */ C0122q(Object obj) {
        this.f2485c = obj;
    }

    public boolean c(o oVar) {
        C0116n nVar = (C0116n) this.f2485c;
        if (oVar == nVar.f2461f) {
            return false;
        }
        nVar.f2458G = ((G) oVar).getItem().getItemId();
        z zVar = nVar.f2462i;
        if (zVar != null) {
            return zVar.c(oVar);
        }
        return false;
    }

    public void onCloseMenu(o oVar, boolean z2) {
        if (oVar instanceof G) {
            oVar.getRootMenu().close(false);
        }
        z zVar = ((C0116n) this.f2485c).f2462i;
        if (zVar != null) {
            zVar.onCloseMenu(oVar, z2);
        }
    }

    public boolean onMenuItemSelected(o oVar, MenuItem menuItem) {
        r rVar = ((ActionMenuView) this.f2485c).f2252t;
        if (rVar == null || !((o1) rVar).f2478c.mMenuHostHelper.c(menuItem)) {
            return false;
        }
        return true;
    }

    public void onMenuModeChange(o oVar) {
        m mVar = ((ActionMenuView) this.f2485c).f2247o;
        if (mVar != null) {
            mVar.onMenuModeChange(oVar);
        }
    }

    public void a(int i2) {
    }

    public void b(int i2) {
    }

    public void d(int i2, float f2) {
    }
}
