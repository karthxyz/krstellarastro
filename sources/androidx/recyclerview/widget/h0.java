package androidx.recyclerview.widget;

import android.util.Log;
import android.view.animation.BaseInterpolator;
import android.view.animation.Interpolator;

public final class h0 {

    /* renamed from: a  reason: collision with root package name */
    public int f3616a;

    /* renamed from: b  reason: collision with root package name */
    public int f3617b;

    /* renamed from: c  reason: collision with root package name */
    public int f3618c;

    /* renamed from: d  reason: collision with root package name */
    public int f3619d;

    /* renamed from: e  reason: collision with root package name */
    public Interpolator f3620e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f3621f;
    public int g;

    public final void a(RecyclerView recyclerView) {
        int i2 = this.f3619d;
        if (i2 >= 0) {
            this.f3619d = -1;
            recyclerView.jumpToPositionForSmoothScroller(i2);
            this.f3621f = false;
        } else if (this.f3621f) {
            Interpolator interpolator = this.f3620e;
            if (interpolator == null || this.f3618c >= 1) {
                int i3 = this.f3618c;
                if (i3 >= 1) {
                    recyclerView.mViewFlinger.c(this.f3616a, this.f3617b, interpolator, i3);
                    int i4 = this.g + 1;
                    this.g = i4;
                    if (i4 > 10) {
                        Log.e("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
                    }
                    this.f3621f = false;
                    return;
                }
                throw new IllegalStateException("Scroll duration must be a positive number");
            }
            throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
        } else {
            this.g = 0;
        }
    }

    public final void b(int i2, int i3, int i4, BaseInterpolator baseInterpolator) {
        this.f3616a = i2;
        this.f3617b = i3;
        this.f3618c = i4;
        this.f3620e = baseInterpolator;
        this.f3621f = true;
    }
}
