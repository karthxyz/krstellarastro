package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Rect;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;

public abstract class w implements E, A, AdapterView.OnItemClickListener {

    /* renamed from: c  reason: collision with root package name */
    public Rect f2162c;

    public static int c(l lVar, Context context, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        int count = lVar.getCount();
        int i3 = 0;
        int i4 = 0;
        FrameLayout frameLayout = null;
        View view = null;
        for (int i5 = 0; i5 < count; i5++) {
            int itemViewType = lVar.getItemViewType(i5);
            if (itemViewType != i4) {
                view = null;
                i4 = itemViewType;
            }
            if (frameLayout == null) {
                frameLayout = new FrameLayout(context);
            }
            view = lVar.getView(i5, view, frameLayout);
            view.measure(makeMeasureSpec, makeMeasureSpec2);
            int measuredWidth = view.getMeasuredWidth();
            if (measuredWidth >= i2) {
                return i2;
            }
            if (measuredWidth > i3) {
                i3 = measuredWidth;
            }
        }
        return i3;
    }

    public abstract void b(o oVar);

    public final boolean collapseItemActionView(o oVar, q qVar) {
        return false;
    }

    public abstract void d(View view);

    public abstract void e(boolean z2);

    public final boolean expandItemActionView(o oVar, q qVar) {
        return false;
    }

    public abstract void g(int i2);

    public final int getId() {
        return 0;
    }

    public abstract void h(int i2);

    public abstract void i(PopupWindow.OnDismissListener onDismissListener);

    public final void initForMenu(Context context, o oVar) {
    }

    public abstract void j(boolean z2);

    public abstract void k(int i2);

    public final void onItemClick(AdapterView adapterView, View view, int i2, long j2) {
        l lVar;
        int i3;
        ListAdapter listAdapter = (ListAdapter) adapterView.getAdapter();
        if (listAdapter instanceof HeaderViewListAdapter) {
            lVar = (l) ((HeaderViewListAdapter) listAdapter).getWrappedAdapter();
        } else {
            lVar = (l) listAdapter;
        }
        o oVar = lVar.f2115a;
        MenuItem menuItem = (MenuItem) listAdapter.getItem(i2);
        if (!(this instanceof i)) {
            i3 = 0;
        } else {
            i3 = 4;
        }
        oVar.performItemAction(menuItem, this, i3);
    }
}
