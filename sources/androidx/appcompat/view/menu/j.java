package androidx.appcompat.view.menu;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.guruvashishta.brahmaved.R;
import java.util.ArrayList;

public final class j extends BaseAdapter {

    /* renamed from: a  reason: collision with root package name */
    public int f2108a = -1;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ k f2109b;

    public j(k kVar) {
        this.f2109b = kVar;
        a();
    }

    public final void a() {
        k kVar = this.f2109b;
        q expandedItem = kVar.f2112f.getExpandedItem();
        if (expandedItem != null) {
            ArrayList<q> nonActionItems = kVar.f2112f.getNonActionItems();
            int size = nonActionItems.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (nonActionItems.get(i2) == expandedItem) {
                    this.f2108a = i2;
                    return;
                }
            }
        }
        this.f2108a = -1;
    }

    /* renamed from: b */
    public final q getItem(int i2) {
        k kVar = this.f2109b;
        ArrayList<q> nonActionItems = kVar.f2112f.getNonActionItems();
        kVar.getClass();
        int i3 = this.f2108a;
        if (i3 >= 0 && i2 >= i3) {
            i2++;
        }
        return nonActionItems.get(i2);
    }

    public final int getCount() {
        k kVar = this.f2109b;
        int size = kVar.f2112f.getNonActionItems().size();
        kVar.getClass();
        return this.f2108a < 0 ? size : size - 1;
    }

    public final long getItemId(int i2) {
        return (long) i2;
    }

    public final View getView(int i2, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f2109b.f2111d.inflate(R.layout.abc_list_menu_item_layout, viewGroup, false);
        }
        ((B) view).initialize(getItem(i2), 0);
        return view;
    }

    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
