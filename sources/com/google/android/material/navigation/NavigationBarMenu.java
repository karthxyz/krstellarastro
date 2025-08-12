package com.google.android.material.navigation;

import A.a;
import android.content.Context;
import android.view.MenuItem;
import android.view.SubMenu;
import androidx.appcompat.view.menu.o;
import androidx.appcompat.view.menu.q;

public final class NavigationBarMenu extends o {
    private final int maxItemCount;
    private final Class<?> viewClass;

    public NavigationBarMenu(Context context, Class<?> cls, int i2) {
        super(context);
        this.viewClass = cls;
        this.maxItemCount = i2;
    }

    public MenuItem addInternal(int i2, int i3, int i4, CharSequence charSequence) {
        if (size() + 1 <= this.maxItemCount) {
            stopDispatchingItemsChanged();
            MenuItem addInternal = super.addInternal(i2, i3, i4, charSequence);
            if (addInternal instanceof q) {
                ((q) addInternal).g(true);
            }
            startDispatchingItemsChanged();
            return addInternal;
        }
        String simpleName = this.viewClass.getSimpleName();
        StringBuilder t2 = a.t("Maximum number of items supported by ", simpleName, " is ");
        t2.append(this.maxItemCount);
        t2.append(". Limit can be checked with ");
        t2.append(simpleName);
        t2.append("#getMaxItemCount()");
        throw new IllegalArgumentException(t2.toString());
    }

    public SubMenu addSubMenu(int i2, int i3, int i4, CharSequence charSequence) {
        throw new UnsupportedOperationException(this.viewClass.getSimpleName().concat(" does not support submenus"));
    }

    public int getMaxItemCount() {
        return this.maxItemCount;
    }
}
