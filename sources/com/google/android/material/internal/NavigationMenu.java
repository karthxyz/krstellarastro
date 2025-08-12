package com.google.android.material.internal;

import android.content.Context;
import android.view.SubMenu;
import androidx.appcompat.view.menu.o;
import androidx.appcompat.view.menu.q;

public class NavigationMenu extends o {
    public NavigationMenu(Context context) {
        super(context);
    }

    public SubMenu addSubMenu(int i2, int i3, int i4, CharSequence charSequence) {
        q qVar = (q) addInternal(i2, i3, i4, charSequence);
        NavigationSubMenu navigationSubMenu = new NavigationSubMenu(getContext(), this, qVar);
        qVar.f2140o = navigationSubMenu;
        navigationSubMenu.setHeaderTitle(qVar.f2132e);
        return navigationSubMenu;
    }
}
