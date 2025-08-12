package s0;

import K.k;
import K.l;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.C0239d0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.k0;
import androidx.viewpager2.widget.ViewPager2;

public final class h extends LinearLayoutManager {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ViewPager2 f5412a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public h(ViewPager2 viewPager2) {
        super(1, false);
        this.f5412a = viewPager2;
    }

    public final void calculateExtraLayoutSpace(k0 k0Var, int[] iArr) {
        ViewPager2 viewPager2 = this.f5412a;
        int offscreenPageLimit = viewPager2.getOffscreenPageLimit();
        if (offscreenPageLimit == -1) {
            super.calculateExtraLayoutSpace(k0Var, iArr);
            return;
        }
        int pageSize = viewPager2.getPageSize() * offscreenPageLimit;
        iArr[0] = pageSize;
        iArr[1] = pageSize;
    }

    public final void onInitializeAccessibilityNodeInfo(C0239d0 d0Var, k0 k0Var, l lVar) {
        super.onInitializeAccessibilityNodeInfo(d0Var, k0Var, lVar);
        this.f5412a.f4026B.getClass();
    }

    public final void onInitializeAccessibilityNodeInfoForItem(C0239d0 d0Var, k0 k0Var, View view, l lVar) {
        int i2;
        ViewPager2 viewPager2 = (ViewPager2) this.f5412a.f4026B.g;
        int i3 = 0;
        if (viewPager2.getOrientation() == 1) {
            i2 = viewPager2.f4032o.getPosition(view);
        } else {
            i2 = 0;
        }
        if (viewPager2.getOrientation() == 0) {
            i3 = viewPager2.f4032o.getPosition(view);
        }
        lVar.j(k.a(i2, 1, i3, 1, false, false));
    }

    public final boolean performAccessibilityAction(C0239d0 d0Var, k0 k0Var, int i2, Bundle bundle) {
        this.f5412a.f4026B.getClass();
        return super.performAccessibilityAction(d0Var, k0Var, i2, bundle);
    }

    public final boolean requestChildRectangleOnScreen(RecyclerView recyclerView, View view, Rect rect, boolean z2, boolean z3) {
        return false;
    }
}
