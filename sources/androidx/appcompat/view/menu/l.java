package androidx.appcompat.view.menu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;

public final class l extends BaseAdapter {

    /* renamed from: a  reason: collision with root package name */
    public final o f2115a;

    /* renamed from: b  reason: collision with root package name */
    public int f2116b = -1;

    /* renamed from: c  reason: collision with root package name */
    public boolean f2117c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f2118d;

    /* renamed from: e  reason: collision with root package name */
    public final LayoutInflater f2119e;

    /* renamed from: f  reason: collision with root package name */
    public final int f2120f;

    public l(o oVar, LayoutInflater layoutInflater, boolean z2, int i2) {
        this.f2118d = z2;
        this.f2119e = layoutInflater;
        this.f2115a = oVar;
        this.f2120f = i2;
        a();
    }

    public final void a() {
        o oVar = this.f2115a;
        q expandedItem = oVar.getExpandedItem();
        if (expandedItem != null) {
            ArrayList<q> nonActionItems = oVar.getNonActionItems();
            int size = nonActionItems.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (nonActionItems.get(i2) == expandedItem) {
                    this.f2116b = i2;
                    return;
                }
            }
        }
        this.f2116b = -1;
    }

    /* renamed from: b */
    public final q getItem(int i2) {
        boolean z2 = this.f2118d;
        o oVar = this.f2115a;
        ArrayList<q> nonActionItems = z2 ? oVar.getNonActionItems() : oVar.getVisibleItems();
        int i3 = this.f2116b;
        if (i3 >= 0 && i2 >= i3) {
            i2++;
        }
        return nonActionItems.get(i2);
    }

    public final int getCount() {
        boolean z2 = this.f2118d;
        o oVar = this.f2115a;
        ArrayList<q> nonActionItems = z2 ? oVar.getNonActionItems() : oVar.getVisibleItems();
        int i2 = this.f2116b;
        int size = nonActionItems.size();
        return i2 < 0 ? size : size - 1;
    }

    public final long getItemId(int i2) {
        return (long) i2;
    }

    public final View getView(int i2, View view, ViewGroup viewGroup) {
        int i3;
        boolean z2;
        if (view == null) {
            view = this.f2119e.inflate(this.f2120f, viewGroup, false);
        }
        int i4 = getItem(i2).f2129b;
        int i5 = i2 - 1;
        if (i5 >= 0) {
            i3 = getItem(i5).f2129b;
        } else {
            i3 = i4;
        }
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (!this.f2115a.isGroupDividerEnabled() || i4 == i3) {
            z2 = false;
        } else {
            z2 = true;
        }
        listMenuItemView.setGroupDividerEnabled(z2);
        B b3 = (B) view;
        if (this.f2117c) {
            listMenuItemView.setForceShowIcon(true);
        }
        b3.initialize(getItem(i2), 0);
        return view;
    }

    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
