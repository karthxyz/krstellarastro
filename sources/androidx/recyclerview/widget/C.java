package androidx.recyclerview.widget;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;

public final class C extends C0260z {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3504a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ s0 f3505b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C(s0 s0Var, Context context, int i2) {
        super(context);
        this.f3504a = i2;
        this.f3505b = s0Var;
    }

    public final float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
        switch (this.f3504a) {
            case 0:
                return 100.0f / ((float) displayMetrics.densityDpi);
            default:
                return 100.0f / ((float) displayMetrics.densityDpi);
        }
    }

    public int calculateTimeForScrolling(int i2) {
        switch (this.f3504a) {
            case 0:
                return Math.min(100, super.calculateTimeForScrolling(i2));
            default:
                return super.calculateTimeForScrolling(i2);
        }
    }

    public final void onTargetFound(View view, k0 k0Var, h0 h0Var) {
        switch (this.f3504a) {
            case 0:
                D d2 = (D) this.f3505b;
                int[] calculateDistanceToFinalSnap = d2.calculateDistanceToFinalSnap(d2.mRecyclerView.getLayoutManager(), view);
                int i2 = calculateDistanceToFinalSnap[0];
                int i3 = calculateDistanceToFinalSnap[1];
                int calculateTimeForDeceleration = calculateTimeForDeceleration(Math.max(Math.abs(i2), Math.abs(i3)));
                if (calculateTimeForDeceleration > 0) {
                    h0Var.b(i2, i3, calculateTimeForDeceleration, this.mDecelerateInterpolator);
                    return;
                }
                return;
            default:
                s0 s0Var = this.f3505b;
                RecyclerView recyclerView = s0Var.mRecyclerView;
                if (recyclerView != null) {
                    int[] calculateDistanceToFinalSnap2 = s0Var.calculateDistanceToFinalSnap(recyclerView.getLayoutManager(), view);
                    int i4 = calculateDistanceToFinalSnap2[0];
                    int i5 = calculateDistanceToFinalSnap2[1];
                    int calculateTimeForDeceleration2 = calculateTimeForDeceleration(Math.max(Math.abs(i4), Math.abs(i5)));
                    if (calculateTimeForDeceleration2 > 0) {
                        h0Var.b(i4, i5, calculateTimeForDeceleration2, this.mDecelerateInterpolator);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
