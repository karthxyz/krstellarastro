package androidx.appcompat.view.menu;

import android.view.MenuItem;

public final class u implements MenuItem.OnMenuItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final MenuItem.OnMenuItemClickListener f2158a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ v f2159b;

    public u(v vVar, MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f2159b = vVar;
        this.f2158a = onMenuItemClickListener;
    }

    public final boolean onMenuItemClick(MenuItem menuItem) {
        return this.f2158a.onMenuItemClick(this.f2159b.f(menuItem));
    }
}
