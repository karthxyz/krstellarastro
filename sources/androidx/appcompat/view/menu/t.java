package androidx.appcompat.view.menu;

import android.view.MenuItem;

public final class t implements MenuItem.OnActionExpandListener {

    /* renamed from: a  reason: collision with root package name */
    public final MenuItem.OnActionExpandListener f2156a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ v f2157b;

    public t(v vVar, MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f2157b = vVar;
        this.f2156a = onActionExpandListener;
    }

    public final boolean onMenuItemActionCollapse(MenuItem menuItem) {
        return this.f2156a.onMenuItemActionCollapse(this.f2157b.f(menuItem));
    }

    public final boolean onMenuItemActionExpand(MenuItem menuItem) {
        return this.f2156a.onMenuItemActionExpand(this.f2157b.f(menuItem));
    }
}
