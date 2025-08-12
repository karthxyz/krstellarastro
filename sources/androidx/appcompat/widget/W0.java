package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import androidx.appcompat.view.menu.l;
import androidx.appcompat.view.menu.o;
import androidx.appcompat.view.menu.q;

public final class W0 extends F0 {

    /* renamed from: u  reason: collision with root package name */
    public final int f2365u;

    /* renamed from: v  reason: collision with root package name */
    public final int f2366v;

    /* renamed from: w  reason: collision with root package name */
    public T0 f2367w;

    /* renamed from: x  reason: collision with root package name */
    public q f2368x;

    public W0(Context context, boolean z2) {
        super(context, z2);
        if (1 == context.getResources().getConfiguration().getLayoutDirection()) {
            this.f2365u = 21;
            this.f2366v = 22;
            return;
        }
        this.f2365u = 22;
        this.f2366v = 21;
    }

    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int i2;
        l lVar;
        q qVar;
        int pointToPosition;
        int i3;
        if (this.f2367w != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                i2 = headerViewListAdapter.getHeadersCount();
                lVar = (l) headerViewListAdapter.getWrappedAdapter();
            } else {
                lVar = (l) adapter;
                i2 = 0;
            }
            if (motionEvent.getAction() == 10 || (pointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i3 = pointToPosition - i2) < 0 || i3 >= lVar.getCount()) {
                qVar = null;
            } else {
                qVar = lVar.getItem(i3);
            }
            q qVar2 = this.f2368x;
            if (qVar2 != qVar) {
                o oVar = lVar.f2115a;
                if (qVar2 != null) {
                    this.f2367w.c(oVar, qVar2);
                }
                this.f2368x = qVar;
                if (qVar != null) {
                    this.f2367w.d(oVar, qVar);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    public final boolean onKeyDown(int i2, KeyEvent keyEvent) {
        ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
        if (listMenuItemView != null && i2 == this.f2365u) {
            if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
            }
            return true;
        } else if (listMenuItemView == null || i2 != this.f2366v) {
            return super.onKeyDown(i2, keyEvent);
        } else {
            setSelection(-1);
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((l) adapter).f2115a.close(false);
            return true;
        }
    }

    public void setHoverListener(T0 t02) {
        this.f2367w = t02;
    }

    public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
