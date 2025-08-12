package com.google.android.material.carousel;

import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.C0260z;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.V;
import androidx.recyclerview.widget.h0;
import androidx.recyclerview.widget.i0;
import androidx.recyclerview.widget.j0;
import androidx.recyclerview.widget.k0;
import androidx.recyclerview.widget.s0;
import com.google.android.gms.common.api.Api;

public class CarouselSnapHelper extends s0 {
    private static final float HORIZONTAL_SNAP_SPEED = 100.0f;
    private static final float VERTICAL_SNAP_SPEED = 50.0f;
    private final boolean disableFling;
    /* access modifiers changed from: private */
    public RecyclerView recyclerView;

    public CarouselSnapHelper() {
        this(true);
    }

    /* access modifiers changed from: private */
    public int[] calculateDistanceToSnap(V v2, View view, boolean z2) {
        if (!(v2 instanceof CarouselLayoutManager)) {
            return new int[]{0, 0};
        }
        int distanceToFirstFocalKeyline = distanceToFirstFocalKeyline(view, (CarouselLayoutManager) v2, z2);
        return v2.canScrollHorizontally() ? new int[]{distanceToFirstFocalKeyline, 0} : v2.canScrollVertically() ? new int[]{0, distanceToFirstFocalKeyline} : new int[]{0, 0};
    }

    private int distanceToFirstFocalKeyline(View view, CarouselLayoutManager carouselLayoutManager, boolean z2) {
        return carouselLayoutManager.getOffsetToScrollToPositionForSnap(carouselLayoutManager.getPosition(view), z2);
    }

    private View findViewNearestFirstKeyline(V v2) {
        int childCount = v2.getChildCount();
        View view = null;
        if (childCount != 0 && (v2 instanceof CarouselLayoutManager)) {
            CarouselLayoutManager carouselLayoutManager = (CarouselLayoutManager) v2;
            int i2 = Api.BaseClientBuilder.API_PRIORITY_OTHER;
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = v2.getChildAt(i3);
                int abs = Math.abs(carouselLayoutManager.getOffsetToScrollToPositionForSnap(v2.getPosition(childAt), false));
                if (abs < i2) {
                    view = childAt;
                    i2 = abs;
                }
            }
        }
        return view;
    }

    private boolean isForwardFling(V v2, int i2, int i3) {
        return v2.canScrollHorizontally() ? i2 > 0 : i3 > 0;
    }

    private boolean isReverseLayout(V v2) {
        PointF computeScrollVectorForPosition;
        int itemCount = v2.getItemCount();
        if (!(v2 instanceof i0) || (computeScrollVectorForPosition = ((i0) v2).computeScrollVectorForPosition(itemCount - 1)) == null) {
            return false;
        }
        return computeScrollVectorForPosition.x < 0.0f || computeScrollVectorForPosition.y < 0.0f;
    }

    public void attachToRecyclerView(RecyclerView recyclerView2) {
        super.attachToRecyclerView(recyclerView2);
        this.recyclerView = recyclerView2;
    }

    public int[] calculateDistanceToFinalSnap(V v2, View view) {
        return calculateDistanceToSnap(v2, view, false);
    }

    public j0 createScroller(final V v2) {
        if (v2 instanceof i0) {
            return new C0260z(this.recyclerView.getContext()) {
                public float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                    boolean canScrollVertically = v2.canScrollVertically();
                    return (canScrollVertically ? CarouselSnapHelper.VERTICAL_SNAP_SPEED : CarouselSnapHelper.HORIZONTAL_SNAP_SPEED) / ((float) displayMetrics.densityDpi);
                }

                public void onTargetFound(View view, k0 k0Var, h0 h0Var) {
                    if (CarouselSnapHelper.this.recyclerView != null) {
                        CarouselSnapHelper carouselSnapHelper = CarouselSnapHelper.this;
                        int[] access$100 = carouselSnapHelper.calculateDistanceToSnap(carouselSnapHelper.recyclerView.getLayoutManager(), view, true);
                        int i2 = access$100[0];
                        int i3 = access$100[1];
                        int calculateTimeForDeceleration = calculateTimeForDeceleration(Math.max(Math.abs(i2), Math.abs(i3)));
                        if (calculateTimeForDeceleration > 0) {
                            h0Var.b(i2, i3, calculateTimeForDeceleration, this.mDecelerateInterpolator);
                        }
                    }
                }
            };
        }
        return null;
    }

    public View findSnapView(V v2) {
        return findViewNearestFirstKeyline(v2);
    }

    public int findTargetSnapPosition(V v2, int i2, int i3) {
        int itemCount;
        if (!this.disableFling || (itemCount = v2.getItemCount()) == 0) {
            return -1;
        }
        int childCount = v2.getChildCount();
        View view = null;
        int i4 = Integer.MAX_VALUE;
        int i5 = Integer.MIN_VALUE;
        View view2 = null;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = v2.getChildAt(i6);
            if (childAt != null) {
                int distanceToFirstFocalKeyline = distanceToFirstFocalKeyline(childAt, (CarouselLayoutManager) v2, false);
                if (distanceToFirstFocalKeyline <= 0 && distanceToFirstFocalKeyline > i5) {
                    view2 = childAt;
                    i5 = distanceToFirstFocalKeyline;
                }
                if (distanceToFirstFocalKeyline >= 0 && distanceToFirstFocalKeyline < i4) {
                    view = childAt;
                    i4 = distanceToFirstFocalKeyline;
                }
            }
        }
        boolean isForwardFling = isForwardFling(v2, i2, i3);
        if (isForwardFling && view != null) {
            return v2.getPosition(view);
        }
        if (!isForwardFling && view2 != null) {
            return v2.getPosition(view2);
        }
        if (isForwardFling) {
            view = view2;
        }
        if (view == null) {
            return -1;
        }
        int position = v2.getPosition(view) + (isReverseLayout(v2) == isForwardFling ? -1 : 1);
        if (position < 0 || position >= itemCount) {
            return -1;
        }
        return position;
    }

    public CarouselSnapHelper(boolean z2) {
        this.disableFling = z2;
    }
}
