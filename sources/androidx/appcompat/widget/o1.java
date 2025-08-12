package androidx.appcompat.widget;

import android.view.MenuItem;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.view.menu.o;
import androidx.core.view.r;
import androidx.fragment.app.P;
import java.util.Iterator;

public final class o1 implements m, r {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Toolbar f2478c;

    public /* synthetic */ o1(Toolbar toolbar) {
        this.f2478c = toolbar;
    }

    public boolean onMenuItemSelected(o oVar, MenuItem menuItem) {
        m mVar = this.f2478c.mMenuBuilderCallback;
        return mVar != null && mVar.onMenuItemSelected(oVar, menuItem);
    }

    public void onMenuModeChange(o oVar) {
        Toolbar toolbar = this.f2478c;
        C0116n nVar = toolbar.mMenuView.f2245i;
        if (nVar == null || !nVar.c()) {
            Iterator it = toolbar.mMenuHostHelper.f2958b.iterator();
            while (it.hasNext()) {
                ((P) ((r) it.next())).f3174a.s(oVar);
            }
        }
        m mVar = toolbar.mMenuBuilderCallback;
        if (mVar != null) {
            mVar.onMenuModeChange(oVar);
        }
    }
}
