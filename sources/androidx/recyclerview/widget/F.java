package androidx.recyclerview.widget;

import android.util.Log;
import android.view.View;
import androidx.core.view.C0155h;

public final class F implements C0155h, C0, N {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ RecyclerView f3512c;

    public /* synthetic */ F(RecyclerView recyclerView) {
        this.f3512c = recyclerView;
    }

    public void a(C0232a aVar) {
        int i2 = aVar.f3564a;
        RecyclerView recyclerView = this.f3512c;
        if (i2 == 1) {
            recyclerView.mLayout.onItemsAdded(recyclerView, aVar.f3565b, aVar.f3567d);
        } else if (i2 == 2) {
            recyclerView.mLayout.onItemsRemoved(recyclerView, aVar.f3565b, aVar.f3567d);
        } else if (i2 == 4) {
            recyclerView.mLayout.onItemsUpdated(recyclerView, aVar.f3565b, aVar.f3567d, aVar.f3566c);
        } else if (i2 == 8) {
            recyclerView.mLayout.onItemsMoved(recyclerView, aVar.f3565b, aVar.f3567d, 1);
        }
    }

    public o0 b(int i2) {
        RecyclerView recyclerView = this.f3512c;
        o0 findViewHolderForPosition = recyclerView.findViewHolderForPosition(i2, true);
        if (findViewHolderForPosition == null) {
            return null;
        }
        if (!recyclerView.mChildHelper.k(findViewHolderForPosition.itemView)) {
            return findViewHolderForPosition;
        }
        if (RecyclerView.sVerboseLoggingEnabled) {
            Log.d("RecyclerView", "assuming view holder cannot be find because it is hidden");
        }
        return null;
    }

    public void c(int i2) {
        RecyclerView recyclerView = this.f3512c;
        View childAt = recyclerView.getChildAt(i2);
        if (childAt != null) {
            recyclerView.dispatchChildDetached(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i2);
    }

    public boolean f(float f2) {
        int i2;
        int i3;
        RecyclerView recyclerView = this.f3512c;
        if (recyclerView.mLayout.canScrollVertically()) {
            i3 = (int) f2;
            i2 = 0;
        } else if (recyclerView.mLayout.canScrollHorizontally()) {
            i2 = (int) f2;
            i3 = 0;
        } else {
            i2 = 0;
            i3 = 0;
        }
        if (i2 == 0 && i3 == 0) {
            return false;
        }
        recyclerView.stopScroll();
        return recyclerView.flingNoThresholdCheck(i2, i3);
    }

    public float o() {
        float f2;
        RecyclerView recyclerView = this.f3512c;
        if (recyclerView.mLayout.canScrollVertically()) {
            f2 = recyclerView.mScaledVerticalScrollFactor;
        } else if (!recyclerView.mLayout.canScrollHorizontally()) {
            return 0.0f;
        } else {
            f2 = recyclerView.mScaledHorizontalScrollFactor;
        }
        return -f2;
    }

    public void p() {
        this.f3512c.stopScroll();
    }
}
