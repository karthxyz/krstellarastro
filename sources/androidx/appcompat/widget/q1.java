package androidx.appcompat.widget;

import android.content.Context;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.view.menu.A;
import androidx.appcompat.view.menu.G;
import androidx.appcompat.view.menu.o;
import androidx.appcompat.view.menu.q;
import androidx.appcompat.view.menu.s;
import k.C0356c;

public final class q1 implements A {

    /* renamed from: c  reason: collision with root package name */
    public o f2486c;

    /* renamed from: d  reason: collision with root package name */
    public q f2487d;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Toolbar f2488f;

    public q1(Toolbar toolbar) {
        this.f2488f = toolbar;
    }

    public final boolean collapseItemActionView(o oVar, q qVar) {
        Toolbar toolbar = this.f2488f;
        View view = toolbar.mExpandedActionView;
        if (view instanceof C0356c) {
            ((s) ((C0356c) view)).f2155c.onActionViewCollapsed();
        }
        toolbar.removeView(toolbar.mExpandedActionView);
        toolbar.removeView(toolbar.mCollapseButtonView);
        toolbar.mExpandedActionView = null;
        toolbar.addChildrenForExpandedActionView();
        this.f2487d = null;
        toolbar.requestLayout();
        qVar.f2126C = false;
        qVar.n.onItemsChanged(false);
        toolbar.updateBackInvokedCallbackState();
        return true;
    }

    public final boolean expandItemActionView(o oVar, q qVar) {
        Toolbar toolbar = this.f2488f;
        toolbar.ensureCollapseButtonView();
        ViewParent parent = toolbar.mCollapseButtonView.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.mCollapseButtonView);
            }
            toolbar.addView(toolbar.mCollapseButtonView);
        }
        View actionView = qVar.getActionView();
        toolbar.mExpandedActionView = actionView;
        this.f2487d = qVar;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.mExpandedActionView);
            }
            r1 generateDefaultLayoutParams = toolbar.generateDefaultLayoutParams();
            generateDefaultLayoutParams.f2501a = (toolbar.mButtonGravity & 112) | 8388611;
            generateDefaultLayoutParams.f2502b = 2;
            toolbar.mExpandedActionView.setLayoutParams(generateDefaultLayoutParams);
            toolbar.addView(toolbar.mExpandedActionView);
        }
        toolbar.removeChildrenForExpandedActionView();
        toolbar.requestLayout();
        qVar.f2126C = true;
        qVar.n.onItemsChanged(false);
        View view = toolbar.mExpandedActionView;
        if (view instanceof C0356c) {
            ((s) ((C0356c) view)).f2155c.onActionViewExpanded();
        }
        toolbar.updateBackInvokedCallbackState();
        return true;
    }

    public final boolean flagActionItems() {
        return false;
    }

    public final int getId() {
        return 0;
    }

    public final void initForMenu(Context context, o oVar) {
        q qVar;
        o oVar2 = this.f2486c;
        if (!(oVar2 == null || (qVar = this.f2487d) == null)) {
            oVar2.collapseItemActionView(qVar);
        }
        this.f2486c = oVar;
    }

    public final void onCloseMenu(o oVar, boolean z2) {
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
    }

    public final Parcelable onSaveInstanceState() {
        return null;
    }

    public final boolean onSubMenuSelected(G g) {
        return false;
    }

    public final void updateMenuView(boolean z2) {
        if (this.f2487d != null) {
            o oVar = this.f2486c;
            if (oVar != null) {
                int size = oVar.size();
                int i2 = 0;
                while (i2 < size) {
                    if (this.f2486c.getItem(i2) != this.f2487d) {
                        i2++;
                    } else {
                        return;
                    }
                }
            }
            collapseItemActionView(this.f2486c, this.f2487d);
        }
    }
}
