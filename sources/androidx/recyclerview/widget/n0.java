package androidx.recyclerview.widget;

import android.os.Build;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.core.view.C0144b0;
import com.google.android.gms.common.api.Api;
import java.util.Arrays;
import java.util.WeakHashMap;

public final class n0 implements Runnable {

    /* renamed from: c  reason: collision with root package name */
    public int f3661c;

    /* renamed from: d  reason: collision with root package name */
    public int f3662d;

    /* renamed from: f  reason: collision with root package name */
    public OverScroller f3663f;
    public Interpolator g;

    /* renamed from: i  reason: collision with root package name */
    public boolean f3664i = false;

    /* renamed from: j  reason: collision with root package name */
    public boolean f3665j = false;

    /* renamed from: o  reason: collision with root package name */
    public final /* synthetic */ RecyclerView f3666o;

    public n0(RecyclerView recyclerView) {
        this.f3666o = recyclerView;
        Interpolator interpolator = RecyclerView.sQuinticInterpolator;
        this.g = interpolator;
        this.f3663f = new OverScroller(recyclerView.getContext(), interpolator);
    }

    public final void a(int i2, int i3) {
        RecyclerView recyclerView = this.f3666o;
        recyclerView.setScrollState(2);
        this.f3662d = 0;
        this.f3661c = 0;
        Interpolator interpolator = this.g;
        Interpolator interpolator2 = RecyclerView.sQuinticInterpolator;
        if (interpolator != interpolator2) {
            this.g = interpolator2;
            this.f3663f = new OverScroller(recyclerView.getContext(), interpolator2);
        }
        this.f3663f.fling(0, 0, i2, i3, Integer.MIN_VALUE, Api.BaseClientBuilder.API_PRIORITY_OTHER, Integer.MIN_VALUE, Api.BaseClientBuilder.API_PRIORITY_OTHER);
        b();
    }

    public final void b() {
        if (this.f3664i) {
            this.f3665j = true;
            return;
        }
        RecyclerView recyclerView = this.f3666o;
        recyclerView.removeCallbacks(this);
        WeakHashMap weakHashMap = C0144b0.f2916a;
        recyclerView.postOnAnimation(this);
    }

    public final void c(int i2, int i3, Interpolator interpolator, int i4) {
        boolean z2;
        int i5;
        RecyclerView recyclerView = this.f3666o;
        if (i4 == Integer.MIN_VALUE) {
            int abs = Math.abs(i2);
            int abs2 = Math.abs(i3);
            if (abs > abs2) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                i5 = recyclerView.getWidth();
            } else {
                i5 = recyclerView.getHeight();
            }
            if (!z2) {
                abs = abs2;
            }
            i4 = Math.min((int) (((((float) abs) / ((float) i5)) + 1.0f) * 300.0f), 2000);
        }
        int i6 = i4;
        if (interpolator == null) {
            interpolator = RecyclerView.sQuinticInterpolator;
        }
        if (this.g != interpolator) {
            this.g = interpolator;
            this.f3663f = new OverScroller(recyclerView.getContext(), interpolator);
        }
        this.f3662d = 0;
        this.f3661c = 0;
        recyclerView.setScrollState(2);
        this.f3663f.startScroll(0, 0, i2, i3, i6);
        b();
    }

    public final void run() {
        int i2;
        int i3;
        int i4;
        int i5;
        boolean z2;
        boolean z3;
        boolean z4;
        int i6;
        RecyclerView recyclerView = this.f3666o;
        if (recyclerView.mLayout == null) {
            recyclerView.removeCallbacks(this);
            this.f3663f.abortAnimation();
            return;
        }
        this.f3665j = false;
        this.f3664i = true;
        recyclerView.consumePendingUpdateOperations();
        OverScroller overScroller = this.f3663f;
        if (overScroller.computeScrollOffset()) {
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            this.f3661c = currX;
            this.f3662d = currY;
            int consumeFlingInHorizontalStretch = recyclerView.consumeFlingInHorizontalStretch(currX - this.f3661c);
            int consumeFlingInVerticalStretch = recyclerView.consumeFlingInVerticalStretch(currY - this.f3662d);
            int[] iArr = recyclerView.mReusableIntPair;
            iArr[0] = 0;
            iArr[1] = 0;
            if (recyclerView.dispatchNestedPreScroll(consumeFlingInHorizontalStretch, consumeFlingInVerticalStretch, iArr, (int[]) null, 1)) {
                int[] iArr2 = recyclerView.mReusableIntPair;
                consumeFlingInHorizontalStretch -= iArr2[0];
                consumeFlingInVerticalStretch -= iArr2[1];
            }
            if (recyclerView.getOverScrollMode() != 2) {
                recyclerView.considerReleasingGlowsOnScroll(consumeFlingInHorizontalStretch, consumeFlingInVerticalStretch);
            }
            if (recyclerView.mAdapter != null) {
                int[] iArr3 = recyclerView.mReusableIntPair;
                iArr3[0] = 0;
                iArr3[1] = 0;
                recyclerView.scrollStep(consumeFlingInHorizontalStretch, consumeFlingInVerticalStretch, iArr3);
                int[] iArr4 = recyclerView.mReusableIntPair;
                int i7 = iArr4[0];
                int i8 = iArr4[1];
                int i9 = consumeFlingInHorizontalStretch - i7;
                int i10 = consumeFlingInVerticalStretch - i8;
                j0 j0Var = recyclerView.mLayout.mSmoothScroller;
                if (j0Var != null && !j0Var.isPendingInitialRun() && j0Var.isRunning()) {
                    int b3 = recyclerView.mState.b();
                    if (b3 == 0) {
                        j0Var.stop();
                    } else {
                        if (j0Var.getTargetPosition() >= b3) {
                            j0Var.setTargetPosition(b3 - 1);
                        }
                        j0Var.onAnimation(i7, i8);
                    }
                }
                i5 = i8;
                i4 = i7;
                i3 = i9;
                i2 = i10;
            } else {
                i3 = consumeFlingInHorizontalStretch;
                i2 = consumeFlingInVerticalStretch;
                i5 = 0;
                i4 = 0;
            }
            if (!recyclerView.mItemDecorations.isEmpty()) {
                recyclerView.invalidate();
            }
            int[] iArr5 = recyclerView.mReusableIntPair;
            iArr5[0] = 0;
            iArr5[1] = 0;
            recyclerView.dispatchNestedScroll(i4, i5, i3, i2, (int[]) null, 1, iArr5);
            int[] iArr6 = recyclerView.mReusableIntPair;
            int i11 = i3 - iArr6[0];
            int i12 = i2 - iArr6[1];
            if (!(i4 == 0 && i5 == 0)) {
                recyclerView.dispatchOnScrolled(i4, i5);
            }
            if (!recyclerView.awakenScrollBars()) {
                recyclerView.invalidate();
            }
            if (overScroller.getCurrX() == overScroller.getFinalX()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (overScroller.getCurrY() == overScroller.getFinalY()) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (overScroller.isFinished() || ((z2 || i11 != 0) && (z3 || i12 != 0))) {
                z4 = true;
            } else {
                z4 = false;
            }
            j0 j0Var2 = recyclerView.mLayout.mSmoothScroller;
            if ((j0Var2 == null || !j0Var2.isPendingInitialRun()) && z4) {
                if (recyclerView.getOverScrollMode() != 2) {
                    int currVelocity = (int) overScroller.getCurrVelocity();
                    if (i11 < 0) {
                        i6 = -currVelocity;
                    } else if (i11 > 0) {
                        i6 = currVelocity;
                    } else {
                        i6 = 0;
                    }
                    if (i12 < 0) {
                        currVelocity = -currVelocity;
                    } else if (i12 <= 0) {
                        currVelocity = 0;
                    }
                    recyclerView.absorbGlows(i6, currVelocity);
                }
                if (RecyclerView.ALLOW_THREAD_GAP_WORK) {
                    C0252q qVar = recyclerView.mPrefetchRegistry;
                    int[] iArr7 = qVar.f3700c;
                    if (iArr7 != null) {
                        Arrays.fill(iArr7, -1);
                    }
                    qVar.f3701d = 0;
                }
            } else {
                b();
                C0253s sVar = recyclerView.mGapWorker;
                if (sVar != null) {
                    sVar.a(recyclerView, i4, i5);
                }
            }
            if (Build.VERSION.SDK_INT >= 35) {
                K.a(recyclerView, Math.abs(overScroller.getCurrVelocity()));
            }
        }
        j0 j0Var3 = recyclerView.mLayout.mSmoothScroller;
        if (j0Var3 != null && j0Var3.isPendingInitialRun()) {
            j0Var3.onAnimation(0, 0);
        }
        this.f3664i = false;
        if (this.f3665j) {
            recyclerView.removeCallbacks(this);
            WeakHashMap weakHashMap = C0144b0.f2916a;
            recyclerView.postOnAnimation(this);
            return;
        }
        recyclerView.setScrollState(0);
        recyclerView.stopNestedScroll(1);
    }
}
