package androidx.recyclerview.widget;

import androidx.core.view.C0144b0;
import java.util.ArrayList;
import java.util.WeakHashMap;

public final class f0 extends J {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RecyclerView f3603a;

    public f0(RecyclerView recyclerView) {
        this.f3603a = recyclerView;
    }

    public final void a() {
        RecyclerView recyclerView = this.f3603a;
        if (!recyclerView.mHasFixedSize || !recyclerView.mIsAttached) {
            recyclerView.mAdapterUpdateDuringMeasure = true;
            recyclerView.requestLayout();
            return;
        }
        Runnable runnable = recyclerView.mUpdateChildViewsRunnable;
        WeakHashMap weakHashMap = C0144b0.f2916a;
        recyclerView.postOnAnimation(runnable);
    }

    public final void onChanged() {
        RecyclerView recyclerView = this.f3603a;
        recyclerView.assertNotInLayoutOrScroll((String) null);
        recyclerView.mState.f3649f = true;
        recyclerView.processDataSetCompletelyChanged(true);
        if (!recyclerView.mAdapterHelper.g()) {
            recyclerView.requestLayout();
        }
    }

    public final void onItemRangeChanged(int i2, int i3, Object obj) {
        RecyclerView recyclerView = this.f3603a;
        recyclerView.assertNotInLayoutOrScroll((String) null);
        C0234b bVar = recyclerView.mAdapterHelper;
        if (i3 < 1) {
            bVar.getClass();
            return;
        }
        ArrayList arrayList = bVar.f3569b;
        arrayList.add(bVar.h(4, obj, i2, i3));
        bVar.f3573f |= 4;
        if (arrayList.size() == 1) {
            a();
        }
    }

    public final void onItemRangeInserted(int i2, int i3) {
        RecyclerView recyclerView = this.f3603a;
        recyclerView.assertNotInLayoutOrScroll((String) null);
        C0234b bVar = recyclerView.mAdapterHelper;
        if (i3 < 1) {
            bVar.getClass();
            return;
        }
        ArrayList arrayList = bVar.f3569b;
        arrayList.add(bVar.h(1, (Object) null, i2, i3));
        bVar.f3573f |= 1;
        if (arrayList.size() == 1) {
            a();
        }
    }

    public final void onItemRangeMoved(int i2, int i3, int i4) {
        RecyclerView recyclerView = this.f3603a;
        recyclerView.assertNotInLayoutOrScroll((String) null);
        C0234b bVar = recyclerView.mAdapterHelper;
        bVar.getClass();
        if (i2 != i3) {
            ArrayList arrayList = bVar.f3569b;
            arrayList.add(bVar.h(8, (Object) null, i2, i3));
            bVar.f3573f |= 8;
            if (arrayList.size() == 1) {
                a();
            }
        }
    }

    public final void onItemRangeRemoved(int i2, int i3) {
        RecyclerView recyclerView = this.f3603a;
        recyclerView.assertNotInLayoutOrScroll((String) null);
        C0234b bVar = recyclerView.mAdapterHelper;
        if (i3 < 1) {
            bVar.getClass();
            return;
        }
        ArrayList arrayList = bVar.f3569b;
        arrayList.add(bVar.h(2, (Object) null, i2, i3));
        bVar.f3573f |= 2;
        if (arrayList.size() == 1) {
            a();
        }
    }

    public final void onStateRestorationPolicyChanged() {
        H h2;
        RecyclerView recyclerView = this.f3603a;
        if (recyclerView.mPendingSavedState != null && (h2 = recyclerView.mAdapter) != null && h2.canRestoreState()) {
            recyclerView.requestLayout();
        }
    }
}
