package com.google.android.material.internal;

import android.content.Context;
import androidx.appcompat.view.menu.G;
import androidx.appcompat.view.menu.o;
import androidx.appcompat.view.menu.q;

public class NavigationSubMenu extends G {
    public NavigationSubMenu(Context context, NavigationMenu navigationMenu, q qVar) {
        super(context, navigationMenu, qVar);
    }

    public void onItemsChanged(boolean z2) {
        super.onItemsChanged(z2);
        ((o) getParentMenu()).onItemsChanged(z2);
    }
}
