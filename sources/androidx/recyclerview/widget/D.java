package androidx.recyclerview.widget;

import android.graphics.PointF;
import android.view.View;
import com.google.android.gms.common.api.Api;

public class D extends s0 {

    /* renamed from: a  reason: collision with root package name */
    public A f3506a;

    /* renamed from: b  reason: collision with root package name */
    public A f3507b;

    public static int a(View view, B b3) {
        return ((b3.c(view) / 2) + b3.e(view)) - ((b3.l() / 2) + b3.k());
    }

    public static View b(V v2, B b3) {
        int childCount = v2.getChildCount();
        View view = null;
        if (childCount == 0) {
            return null;
        }
        int l2 = (b3.l() / 2) + b3.k();
        int i2 = Api.BaseClientBuilder.API_PRIORITY_OTHER;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = v2.getChildAt(i3);
            int abs = Math.abs(((b3.c(childAt) / 2) + b3.e(childAt)) - l2);
            if (abs < i2) {
                view = childAt;
                i2 = abs;
            }
        }
        return view;
    }

    public final B c(V v2) {
        A a3 = this.f3507b;
        if (a3 == null || a3.f3497a != v2) {
            this.f3507b = new A(v2, 0);
        }
        return this.f3507b;
    }

    public final int[] calculateDistanceToFinalSnap(V v2, View view) {
        int[] iArr = new int[2];
        if (v2.canScrollHorizontally()) {
            iArr[0] = a(view, c(v2));
        } else {
            iArr[0] = 0;
        }
        if (v2.canScrollVertically()) {
            iArr[1] = a(view, d(v2));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    public final j0 createScroller(V v2) {
        if (!(v2 instanceof i0)) {
            return null;
        }
        return new C(this, this.mRecyclerView.getContext(), 0);
    }

    public final B d(V v2) {
        A a3 = this.f3506a;
        if (a3 == null || a3.f3497a != v2) {
            this.f3506a = new A(v2, 1);
        }
        return this.f3506a;
    }

    public View findSnapView(V v2) {
        B c3;
        if (v2.canScrollVertically()) {
            c3 = d(v2);
        } else if (!v2.canScrollHorizontally()) {
            return null;
        } else {
            c3 = c(v2);
        }
        return b(v2, c3);
    }

    public final int findTargetSnapPosition(V v2, int i2, int i3) {
        B b3;
        boolean z2;
        PointF computeScrollVectorForPosition;
        int itemCount = v2.getItemCount();
        if (itemCount == 0) {
            return -1;
        }
        View view = null;
        if (v2.canScrollVertically()) {
            b3 = d(v2);
        } else if (v2.canScrollHorizontally()) {
            b3 = c(v2);
        } else {
            b3 = null;
        }
        if (b3 == null) {
            return -1;
        }
        int childCount = v2.getChildCount();
        boolean z3 = false;
        int i4 = Integer.MAX_VALUE;
        int i5 = Integer.MIN_VALUE;
        View view2 = null;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = v2.getChildAt(i6);
            if (childAt != null) {
                int a3 = a(childAt, b3);
                if (a3 <= 0 && a3 > i5) {
                    view2 = childAt;
                    i5 = a3;
                }
                if (a3 >= 0 && a3 < i4) {
                    view = childAt;
                    i4 = a3;
                }
            }
        }
        int i7 = 1;
        if (!v2.canScrollHorizontally() ? i3 <= 0 : i2 <= 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2 && view != null) {
            return v2.getPosition(view);
        }
        if (!z2 && view2 != null) {
            return v2.getPosition(view2);
        }
        if (z2) {
            view = view2;
        }
        if (view == null) {
            return -1;
        }
        int position = v2.getPosition(view);
        int itemCount2 = v2.getItemCount();
        if ((v2 instanceof i0) && (computeScrollVectorForPosition = ((i0) v2).computeScrollVectorForPosition(itemCount2 - 1)) != null && (computeScrollVectorForPosition.x < 0.0f || computeScrollVectorForPosition.y < 0.0f)) {
            z3 = true;
        }
        if (z3 == z2) {
            i7 = -1;
        }
        int i8 = position + i7;
        if (i8 < 0 || i8 >= itemCount) {
            return -1;
        }
        return i8;
    }
}
