package androidx.recyclerview.widget;

import A.a;
import K.f;
import K.l;
import K1.C0512d;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import java.util.List;

public class LinearLayoutManager extends V implements i0 {
    static final boolean DEBUG = false;
    public static final int HORIZONTAL = 0;
    public static final int INVALID_OFFSET = Integer.MIN_VALUE;
    private static final float MAX_SCROLL_FACTOR = 0.33333334f;
    private static final String TAG = "LinearLayoutManager";
    public static final int VERTICAL = 1;
    final C0256v mAnchorInfo = new C0256v();
    private int mInitialPrefetchItemCount = 2;
    private boolean mLastStackFromEnd;
    private final C0257w mLayoutChunkResult = new Object();
    private C0258x mLayoutState;
    int mOrientation = 1;
    B mOrientationHelper;
    C0259y mPendingSavedState = null;
    int mPendingScrollPosition = -1;
    int mPendingScrollPositionOffset = Integer.MIN_VALUE;
    private boolean mRecycleChildrenOnDetach;
    private int[] mReusableIntPair = new int[2];
    private boolean mReverseLayout = false;
    boolean mShouldReverseLayout = false;
    private boolean mSmoothScrollbarEnabled = true;
    private boolean mStackFromEnd = false;

    /* JADX WARNING: type inference failed for: r0v5, types: [androidx.recyclerview.widget.w, java.lang.Object] */
    public LinearLayoutManager(int i2, boolean z2) {
        setOrientation(i2);
        setReverseLayout(z2);
    }

    @SuppressLint({"UnknownNullness"})
    public void assertNotInLayoutOrScroll(String str) {
        if (this.mPendingSavedState == null) {
            super.assertNotInLayoutOrScroll(str);
        }
    }

    public void calculateExtraLayoutSpace(k0 k0Var, int[] iArr) {
        int i2;
        int extraLayoutSpace = getExtraLayoutSpace(k0Var);
        if (this.mLayoutState.f3757f == -1) {
            i2 = 0;
        } else {
            i2 = extraLayoutSpace;
            extraLayoutSpace = 0;
        }
        iArr[0] = extraLayoutSpace;
        iArr[1] = i2;
    }

    public boolean canScrollHorizontally() {
        return this.mOrientation == 0;
    }

    public boolean canScrollVertically() {
        return this.mOrientation == 1;
    }

    @SuppressLint({"UnknownNullness"})
    public void collectAdjacentPrefetchPositions(int i2, int i3, k0 k0Var, T t2) {
        if (this.mOrientation != 0) {
            i2 = i3;
        }
        if (getChildCount() != 0 && i2 != 0) {
            ensureLayoutState();
            m(i2 > 0 ? 1 : -1, Math.abs(i2), true, k0Var);
            collectPrefetchPositionsForLayoutState(k0Var, this.mLayoutState, t2);
        }
    }

    @SuppressLint({"UnknownNullness"})
    public void collectInitialPrefetchPositions(int i2, T t2) {
        int i3;
        boolean z2;
        C0259y yVar = this.mPendingSavedState;
        int i4 = -1;
        if (yVar == null || (i3 = yVar.f3769c) < 0) {
            l();
            z2 = this.mShouldReverseLayout;
            i3 = this.mPendingScrollPosition;
            if (i3 == -1) {
                if (z2) {
                    i3 = i2 - 1;
                } else {
                    i3 = 0;
                }
            }
        } else {
            z2 = yVar.f3771f;
        }
        if (!z2) {
            i4 = 1;
        }
        for (int i5 = 0; i5 < this.mInitialPrefetchItemCount && i3 >= 0 && i3 < i2; i5++) {
            ((C0252q) t2).a(i3, 0);
            i3 += i4;
        }
    }

    public void collectPrefetchPositionsForLayoutState(k0 k0Var, C0258x xVar, T t2) {
        int i2 = xVar.f3755d;
        if (i2 >= 0 && i2 < k0Var.b()) {
            ((C0252q) t2).a(i2, Math.max(0, xVar.g));
        }
    }

    @SuppressLint({"UnknownNullness"})
    public int computeHorizontalScrollExtent(k0 k0Var) {
        return d(k0Var);
    }

    @SuppressLint({"UnknownNullness"})
    public int computeHorizontalScrollOffset(k0 k0Var) {
        return e(k0Var);
    }

    @SuppressLint({"UnknownNullness"})
    public int computeHorizontalScrollRange(k0 k0Var) {
        return f(k0Var);
    }

    @SuppressLint({"UnknownNullness"})
    public PointF computeScrollVectorForPosition(int i2) {
        if (getChildCount() == 0) {
            return null;
        }
        boolean z2 = false;
        int i3 = 1;
        if (i2 < getPosition(getChildAt(0))) {
            z2 = true;
        }
        if (z2 != this.mShouldReverseLayout) {
            i3 = -1;
        }
        return this.mOrientation == 0 ? new PointF((float) i3, 0.0f) : new PointF(0.0f, (float) i3);
    }

    @SuppressLint({"UnknownNullness"})
    public int computeVerticalScrollExtent(k0 k0Var) {
        return d(k0Var);
    }

    @SuppressLint({"UnknownNullness"})
    public int computeVerticalScrollOffset(k0 k0Var) {
        return e(k0Var);
    }

    @SuppressLint({"UnknownNullness"})
    public int computeVerticalScrollRange(k0 k0Var) {
        return f(k0Var);
    }

    public int convertFocusDirectionToLayoutDirection(int i2) {
        if (i2 == 1) {
            return (this.mOrientation != 1 && isLayoutRTL()) ? 1 : -1;
        }
        if (i2 == 2) {
            return (this.mOrientation != 1 && isLayoutRTL()) ? -1 : 1;
        }
        if (i2 == 17) {
            return this.mOrientation == 0 ? -1 : Integer.MIN_VALUE;
        }
        if (i2 == 33) {
            return this.mOrientation == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i2 == 66) {
            return this.mOrientation == 0 ? 1 : Integer.MIN_VALUE;
        }
        if (i2 != 130) {
            return Integer.MIN_VALUE;
        }
        return this.mOrientation == 1 ? 1 : Integer.MIN_VALUE;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [androidx.recyclerview.widget.x, java.lang.Object] */
    public C0258x createLayoutState() {
        ? obj = new Object();
        obj.f3752a = true;
        obj.f3758h = 0;
        obj.f3759i = 0;
        obj.f3761k = null;
        return obj;
    }

    public final int d(k0 k0Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        ensureLayoutState();
        B b3 = this.mOrientationHelper;
        View findFirstVisibleChildClosestToStart = findFirstVisibleChildClosestToStart(!this.mSmoothScrollbarEnabled, true);
        return C0512d.d(k0Var, b3, findFirstVisibleChildClosestToStart, findFirstVisibleChildClosestToEnd(!this.mSmoothScrollbarEnabled, true), this, this.mSmoothScrollbarEnabled);
    }

    public final int e(k0 k0Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        ensureLayoutState();
        B b3 = this.mOrientationHelper;
        View findFirstVisibleChildClosestToStart = findFirstVisibleChildClosestToStart(!this.mSmoothScrollbarEnabled, true);
        return C0512d.e(k0Var, b3, findFirstVisibleChildClosestToStart, findFirstVisibleChildClosestToEnd(!this.mSmoothScrollbarEnabled, true), this, this.mSmoothScrollbarEnabled, this.mShouldReverseLayout);
    }

    public void ensureLayoutState() {
        if (this.mLayoutState == null) {
            this.mLayoutState = createLayoutState();
        }
    }

    public final int f(k0 k0Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        ensureLayoutState();
        B b3 = this.mOrientationHelper;
        View findFirstVisibleChildClosestToStart = findFirstVisibleChildClosestToStart(!this.mSmoothScrollbarEnabled, true);
        return C0512d.f(k0Var, b3, findFirstVisibleChildClosestToStart, findFirstVisibleChildClosestToEnd(!this.mSmoothScrollbarEnabled, true), this, this.mSmoothScrollbarEnabled);
    }

    public int fill(C0239d0 d0Var, C0258x xVar, k0 k0Var, boolean z2) {
        int i2;
        int i3 = xVar.f3754c;
        int i4 = xVar.g;
        if (i4 != Integer.MIN_VALUE) {
            if (i3 < 0) {
                xVar.g = i4 + i3;
            }
            j(d0Var, xVar);
        }
        int i5 = xVar.f3754c + xVar.f3758h;
        C0257w wVar = this.mLayoutChunkResult;
        while (true) {
            if ((!xVar.f3762l && i5 <= 0) || (i2 = xVar.f3755d) < 0 || i2 >= k0Var.b()) {
                break;
            }
            wVar.f3739a = 0;
            wVar.f3740b = false;
            wVar.f3741c = false;
            wVar.f3742d = false;
            layoutChunk(d0Var, k0Var, xVar, wVar);
            if (!wVar.f3740b) {
                int i6 = xVar.f3753b;
                int i7 = wVar.f3739a;
                xVar.f3753b = (xVar.f3757f * i7) + i6;
                if (!wVar.f3741c || xVar.f3761k != null || !k0Var.g) {
                    xVar.f3754c -= i7;
                    i5 -= i7;
                }
                int i8 = xVar.g;
                if (i8 != Integer.MIN_VALUE) {
                    int i9 = i8 + i7;
                    xVar.g = i9;
                    int i10 = xVar.f3754c;
                    if (i10 < 0) {
                        xVar.g = i9 + i10;
                    }
                    j(d0Var, xVar);
                }
                if (z2 && wVar.f3742d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i3 - xVar.f3754c;
    }

    public int findFirstCompletelyVisibleItemPosition() {
        View findOneVisibleChild = findOneVisibleChild(0, getChildCount(), true, false);
        if (findOneVisibleChild == null) {
            return -1;
        }
        return getPosition(findOneVisibleChild);
    }

    public View findFirstVisibleChildClosestToEnd(boolean z2, boolean z3) {
        int childCount;
        int i2;
        if (this.mShouldReverseLayout) {
            childCount = 0;
            i2 = getChildCount();
        } else {
            childCount = getChildCount() - 1;
            i2 = -1;
        }
        return findOneVisibleChild(childCount, i2, z2, z3);
    }

    public View findFirstVisibleChildClosestToStart(boolean z2, boolean z3) {
        int i2;
        int childCount;
        if (this.mShouldReverseLayout) {
            i2 = getChildCount() - 1;
            childCount = -1;
        } else {
            i2 = 0;
            childCount = getChildCount();
        }
        return findOneVisibleChild(i2, childCount, z2, z3);
    }

    public int findFirstVisibleItemPosition() {
        View findOneVisibleChild = findOneVisibleChild(0, getChildCount(), false, true);
        if (findOneVisibleChild == null) {
            return -1;
        }
        return getPosition(findOneVisibleChild);
    }

    public int findLastCompletelyVisibleItemPosition() {
        View findOneVisibleChild = findOneVisibleChild(getChildCount() - 1, -1, true, false);
        if (findOneVisibleChild == null) {
            return -1;
        }
        return getPosition(findOneVisibleChild);
    }

    public int findLastVisibleItemPosition() {
        View findOneVisibleChild = findOneVisibleChild(getChildCount() - 1, -1, false, true);
        if (findOneVisibleChild == null) {
            return -1;
        }
        return getPosition(findOneVisibleChild);
    }

    public View findOnePartiallyOrCompletelyInvisibleChild(int i2, int i3) {
        int i4;
        int i5;
        ensureLayoutState();
        if (i3 <= i2 && i3 >= i2) {
            return getChildAt(i2);
        }
        if (this.mOrientationHelper.e(getChildAt(i2)) < this.mOrientationHelper.k()) {
            i5 = 16644;
            i4 = 16388;
        } else {
            i5 = 4161;
            i4 = 4097;
        }
        return (this.mOrientation == 0 ? this.mHorizontalBoundCheck : this.mVerticalBoundCheck).a(i2, i3, i5, i4);
    }

    public View findOneVisibleChild(int i2, int i3, boolean z2, boolean z3) {
        ensureLayoutState();
        int i4 = 320;
        int i5 = z2 ? 24579 : 320;
        if (!z3) {
            i4 = 0;
        }
        return (this.mOrientation == 0 ? this.mHorizontalBoundCheck : this.mVerticalBoundCheck).a(i2, i3, i5, i4);
    }

    public View findReferenceChild(C0239d0 d0Var, k0 k0Var, boolean z2, boolean z3) {
        int i2;
        int i3;
        int i4;
        boolean z4;
        boolean z5;
        ensureLayoutState();
        int childCount = getChildCount();
        if (z3) {
            i4 = getChildCount() - 1;
            i3 = -1;
            i2 = -1;
        } else {
            i3 = childCount;
            i4 = 0;
            i2 = 1;
        }
        int b3 = k0Var.b();
        int k2 = this.mOrientationHelper.k();
        int g = this.mOrientationHelper.g();
        View view = null;
        View view2 = null;
        View view3 = null;
        while (i4 != i3) {
            View childAt = getChildAt(i4);
            int position = getPosition(childAt);
            int e2 = this.mOrientationHelper.e(childAt);
            int b4 = this.mOrientationHelper.b(childAt);
            if (position >= 0 && position < b3) {
                if (!((W) childAt.getLayoutParams()).f3560a.isRemoved()) {
                    if (b4 > k2 || e2 >= k2) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                    if (e2 < g || b4 <= g) {
                        z5 = false;
                    } else {
                        z5 = true;
                    }
                    if (!z4 && !z5) {
                        return childAt;
                    }
                    if (z2) {
                        if (!z5) {
                            if (view != null) {
                            }
                            view = childAt;
                        }
                    } else if (!z4) {
                        if (view != null) {
                        }
                        view = childAt;
                    }
                    view2 = childAt;
                } else if (view3 == null) {
                    view3 = childAt;
                }
            }
            i4 += i2;
        }
        if (view != null) {
            return view;
        }
        if (view2 != null) {
            return view2;
        }
        return view3;
    }

    @SuppressLint({"UnknownNullness"})
    public View findViewByPosition(int i2) {
        int childCount = getChildCount();
        if (childCount == 0) {
            return null;
        }
        int position = i2 - getPosition(getChildAt(0));
        if (position >= 0 && position < childCount) {
            View childAt = getChildAt(position);
            if (getPosition(childAt) == i2) {
                return childAt;
            }
        }
        return super.findViewByPosition(i2);
    }

    public final int g(int i2, C0239d0 d0Var, k0 k0Var, boolean z2) {
        int g;
        int g2 = this.mOrientationHelper.g() - i2;
        if (g2 <= 0) {
            return 0;
        }
        int i3 = -scrollBy(-g2, d0Var, k0Var);
        int i4 = i2 + i3;
        if (!z2 || (g = this.mOrientationHelper.g() - i4) <= 0) {
            return i3;
        }
        this.mOrientationHelper.p(g);
        return g + i3;
    }

    @SuppressLint({"UnknownNullness"})
    public W generateDefaultLayoutParams() {
        return new W(-2, -2);
    }

    public final View getChildClosestToEnd() {
        return getChildAt(this.mShouldReverseLayout ? 0 : getChildCount() - 1);
    }

    public final View getChildClosestToStart() {
        return getChildAt(this.mShouldReverseLayout ? getChildCount() - 1 : 0);
    }

    @Deprecated
    public int getExtraLayoutSpace(k0 k0Var) {
        if (k0Var.f3644a != -1) {
            return this.mOrientationHelper.l();
        }
        return 0;
    }

    public int getInitialPrefetchItemCount() {
        return this.mInitialPrefetchItemCount;
    }

    public int getOrientation() {
        return this.mOrientation;
    }

    public boolean getRecycleChildrenOnDetach() {
        return this.mRecycleChildrenOnDetach;
    }

    public boolean getReverseLayout() {
        return this.mReverseLayout;
    }

    public boolean getStackFromEnd() {
        return this.mStackFromEnd;
    }

    public final int h(int i2, C0239d0 d0Var, k0 k0Var, boolean z2) {
        int k2;
        int k3 = i2 - this.mOrientationHelper.k();
        if (k3 <= 0) {
            return 0;
        }
        int i3 = -scrollBy(k3, d0Var, k0Var);
        int i4 = i2 + i3;
        if (!z2 || (k2 = i4 - this.mOrientationHelper.k()) <= 0) {
            return i3;
        }
        this.mOrientationHelper.p(-k2);
        return i3 - k2;
    }

    public final void i() {
        Log.d(TAG, "internal representation of views on the screen");
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            Log.d(TAG, "item " + getPosition(childAt) + ", coord:" + this.mOrientationHelper.e(childAt));
        }
        Log.d(TAG, "==============");
    }

    public boolean isAutoMeasureEnabled() {
        return true;
    }

    public boolean isLayoutRTL() {
        return getLayoutDirection() == 1;
    }

    public boolean isLayoutReversed() {
        return this.mReverseLayout;
    }

    public boolean isSmoothScrollbarEnabled() {
        return this.mSmoothScrollbarEnabled;
    }

    public final void j(C0239d0 d0Var, C0258x xVar) {
        if (xVar.f3752a && !xVar.f3762l) {
            int i2 = xVar.g;
            int i3 = xVar.f3759i;
            if (xVar.f3757f == -1) {
                int childCount = getChildCount();
                if (i2 >= 0) {
                    int f2 = (this.mOrientationHelper.f() - i2) + i3;
                    if (this.mShouldReverseLayout) {
                        for (int i4 = 0; i4 < childCount; i4++) {
                            View childAt = getChildAt(i4);
                            if (this.mOrientationHelper.e(childAt) < f2 || this.mOrientationHelper.o(childAt) < f2) {
                                k(d0Var, 0, i4);
                                return;
                            }
                        }
                        return;
                    }
                    int i5 = childCount - 1;
                    for (int i6 = i5; i6 >= 0; i6--) {
                        View childAt2 = getChildAt(i6);
                        if (this.mOrientationHelper.e(childAt2) < f2 || this.mOrientationHelper.o(childAt2) < f2) {
                            k(d0Var, i5, i6);
                            return;
                        }
                    }
                }
            } else if (i2 >= 0) {
                int i7 = i2 - i3;
                int childCount2 = getChildCount();
                if (this.mShouldReverseLayout) {
                    int i8 = childCount2 - 1;
                    for (int i9 = i8; i9 >= 0; i9--) {
                        View childAt3 = getChildAt(i9);
                        if (this.mOrientationHelper.b(childAt3) > i7 || this.mOrientationHelper.n(childAt3) > i7) {
                            k(d0Var, i8, i9);
                            return;
                        }
                    }
                    return;
                }
                for (int i10 = 0; i10 < childCount2; i10++) {
                    View childAt4 = getChildAt(i10);
                    if (this.mOrientationHelper.b(childAt4) > i7 || this.mOrientationHelper.n(childAt4) > i7) {
                        k(d0Var, 0, i10);
                        return;
                    }
                }
            }
        }
    }

    public final void k(C0239d0 d0Var, int i2, int i3) {
        if (i2 != i3) {
            if (i3 > i2) {
                for (int i4 = i3 - 1; i4 >= i2; i4--) {
                    removeAndRecycleViewAt(i4, d0Var);
                }
                return;
            }
            while (i2 > i3) {
                removeAndRecycleViewAt(i2, d0Var);
                i2--;
            }
        }
    }

    public final void l() {
        this.mShouldReverseLayout = (this.mOrientation == 1 || !isLayoutRTL()) ? this.mReverseLayout : !this.mReverseLayout;
    }

    public void layoutChunk(C0239d0 d0Var, k0 k0Var, C0258x xVar, C0257w wVar) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        boolean z2;
        boolean z3;
        View b3 = xVar.b(d0Var);
        if (b3 == null) {
            wVar.f3740b = true;
            return;
        }
        W w2 = (W) b3.getLayoutParams();
        if (xVar.f3761k == null) {
            boolean z4 = this.mShouldReverseLayout;
            if (xVar.f3757f == -1) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z4 == z3) {
                addView(b3);
            } else {
                addView(b3, 0);
            }
        } else {
            boolean z5 = this.mShouldReverseLayout;
            if (xVar.f3757f == -1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z5 == z2) {
                addDisappearingView(b3);
            } else {
                addDisappearingView(b3, 0);
            }
        }
        measureChildWithMargins(b3, 0, 0);
        wVar.f3739a = this.mOrientationHelper.c(b3);
        if (this.mOrientation == 1) {
            if (isLayoutRTL()) {
                i6 = getWidth() - getPaddingRight();
                i5 = i6 - this.mOrientationHelper.d(b3);
            } else {
                i5 = getPaddingLeft();
                i6 = this.mOrientationHelper.d(b3) + i5;
            }
            int i7 = xVar.f3757f;
            int i8 = xVar.f3753b;
            if (i7 == -1) {
                i2 = i8;
                i3 = i6;
                i4 = i8 - wVar.f3739a;
            } else {
                i4 = i8;
                i3 = i6;
                i2 = wVar.f3739a + i8;
            }
        } else {
            int paddingTop = getPaddingTop();
            int d2 = this.mOrientationHelper.d(b3) + paddingTop;
            int i9 = xVar.f3757f;
            int i10 = xVar.f3753b;
            if (i9 == -1) {
                i3 = i10;
                i4 = paddingTop;
                i2 = d2;
                i5 = i10 - wVar.f3739a;
            } else {
                i4 = paddingTop;
                i3 = wVar.f3739a + i10;
                i2 = d2;
                i5 = i10;
            }
        }
        layoutDecoratedWithMargins(b3, i5, i4, i3, i2);
        if (w2.f3560a.isRemoved() || w2.f3560a.isUpdated()) {
            wVar.f3741c = true;
        }
        wVar.f3742d = b3.hasFocusable();
    }

    public final void m(int i2, int i3, boolean z2, k0 k0Var) {
        int i4;
        this.mLayoutState.f3762l = resolveIsInfinite();
        this.mLayoutState.f3757f = i2;
        int[] iArr = this.mReusableIntPair;
        boolean z3 = false;
        iArr[0] = 0;
        int i5 = 1;
        iArr[1] = 0;
        calculateExtraLayoutSpace(k0Var, iArr);
        int max = Math.max(0, this.mReusableIntPair[0]);
        int max2 = Math.max(0, this.mReusableIntPair[1]);
        if (i2 == 1) {
            z3 = true;
        }
        C0258x xVar = this.mLayoutState;
        int i6 = z3 ? max2 : max;
        xVar.f3758h = i6;
        if (!z3) {
            max = max2;
        }
        xVar.f3759i = max;
        if (z3) {
            xVar.f3758h = this.mOrientationHelper.h() + i6;
            View childClosestToEnd = getChildClosestToEnd();
            C0258x xVar2 = this.mLayoutState;
            if (this.mShouldReverseLayout) {
                i5 = -1;
            }
            xVar2.f3756e = i5;
            int position = getPosition(childClosestToEnd);
            C0258x xVar3 = this.mLayoutState;
            xVar2.f3755d = position + xVar3.f3756e;
            xVar3.f3753b = this.mOrientationHelper.b(childClosestToEnd);
            i4 = this.mOrientationHelper.b(childClosestToEnd) - this.mOrientationHelper.g();
        } else {
            View childClosestToStart = getChildClosestToStart();
            C0258x xVar4 = this.mLayoutState;
            xVar4.f3758h = this.mOrientationHelper.k() + xVar4.f3758h;
            C0258x xVar5 = this.mLayoutState;
            if (!this.mShouldReverseLayout) {
                i5 = -1;
            }
            xVar5.f3756e = i5;
            int position2 = getPosition(childClosestToStart);
            C0258x xVar6 = this.mLayoutState;
            xVar5.f3755d = position2 + xVar6.f3756e;
            xVar6.f3753b = this.mOrientationHelper.e(childClosestToStart);
            i4 = (-this.mOrientationHelper.e(childClosestToStart)) + this.mOrientationHelper.k();
        }
        C0258x xVar7 = this.mLayoutState;
        xVar7.f3754c = i3;
        if (z2) {
            xVar7.f3754c = i3 - i4;
        }
        xVar7.g = i4;
    }

    public final void n(int i2, int i3) {
        this.mLayoutState.f3754c = this.mOrientationHelper.g() - i3;
        C0258x xVar = this.mLayoutState;
        xVar.f3756e = this.mShouldReverseLayout ? -1 : 1;
        xVar.f3755d = i2;
        xVar.f3757f = 1;
        xVar.f3753b = i3;
        xVar.g = Integer.MIN_VALUE;
    }

    public final void o(int i2, int i3) {
        this.mLayoutState.f3754c = i3 - this.mOrientationHelper.k();
        C0258x xVar = this.mLayoutState;
        xVar.f3755d = i2;
        xVar.f3756e = this.mShouldReverseLayout ? 1 : -1;
        xVar.f3757f = -1;
        xVar.f3753b = i3;
        xVar.g = Integer.MIN_VALUE;
    }

    public void onAnchorReady(C0239d0 d0Var, k0 k0Var, C0256v vVar, int i2) {
    }

    @SuppressLint({"UnknownNullness"})
    public void onDetachedFromWindow(RecyclerView recyclerView, C0239d0 d0Var) {
        onDetachedFromWindow(recyclerView);
        if (this.mRecycleChildrenOnDetach) {
            removeAndRecycleAllViews(d0Var);
            d0Var.f3588a.clear();
            d0Var.g();
        }
    }

    @SuppressLint({"UnknownNullness"})
    public View onFocusSearchFailed(View view, int i2, C0239d0 d0Var, k0 k0Var) {
        int convertFocusDirectionToLayoutDirection;
        View view2;
        View view3;
        l();
        if (getChildCount() == 0 || (convertFocusDirectionToLayoutDirection = convertFocusDirectionToLayoutDirection(i2)) == Integer.MIN_VALUE) {
            return null;
        }
        ensureLayoutState();
        m(convertFocusDirectionToLayoutDirection, (int) (((float) this.mOrientationHelper.l()) * MAX_SCROLL_FACTOR), false, k0Var);
        C0258x xVar = this.mLayoutState;
        xVar.g = Integer.MIN_VALUE;
        xVar.f3752a = false;
        fill(d0Var, xVar, k0Var, true);
        if (convertFocusDirectionToLayoutDirection == -1) {
            if (this.mShouldReverseLayout) {
                view2 = findOnePartiallyOrCompletelyInvisibleChild(getChildCount() - 1, -1);
            } else {
                view2 = findOnePartiallyOrCompletelyInvisibleChild(0, getChildCount());
            }
        } else if (this.mShouldReverseLayout) {
            view2 = findOnePartiallyOrCompletelyInvisibleChild(0, getChildCount());
        } else {
            view2 = findOnePartiallyOrCompletelyInvisibleChild(getChildCount() - 1, -1);
        }
        if (convertFocusDirectionToLayoutDirection == -1) {
            view3 = getChildClosestToStart();
        } else {
            view3 = getChildClosestToEnd();
        }
        if (!view3.hasFocusable()) {
            return view2;
        }
        if (view2 == null) {
            return null;
        }
        return view3;
    }

    @SuppressLint({"UnknownNullness"})
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            accessibilityEvent.setFromIndex(findFirstVisibleItemPosition());
            accessibilityEvent.setToIndex(findLastVisibleItemPosition());
        }
    }

    public void onInitializeAccessibilityNodeInfo(C0239d0 d0Var, k0 k0Var, l lVar) {
        super.onInitializeAccessibilityNodeInfo(d0Var, k0Var, lVar);
        H h2 = this.mRecyclerView.mAdapter;
        if (h2 != null && h2.getItemCount() > 0) {
            lVar.b(f.f1675k);
        }
    }

    @SuppressLint({"UnknownNullness"})
    public void onLayoutChildren(C0239d0 d0Var, k0 k0Var) {
        int i2;
        int i3;
        int i4;
        boolean z2;
        int i5;
        int i6;
        int g;
        int i7;
        View findViewByPosition;
        int e2;
        int i8;
        int i9;
        View findReferenceChild;
        boolean z3;
        boolean z4;
        int i10;
        int k2;
        int i11;
        int g2;
        int i12;
        boolean z5;
        boolean z6;
        int i13;
        int i14;
        int i15;
        int i16 = -1;
        if (!(this.mPendingSavedState == null && this.mPendingScrollPosition == -1) && k0Var.b() == 0) {
            removeAndRecycleAllViews(d0Var);
            return;
        }
        C0259y yVar = this.mPendingSavedState;
        if (yVar != null && (i15 = yVar.f3769c) >= 0) {
            this.mPendingScrollPosition = i15;
        }
        ensureLayoutState();
        this.mLayoutState.f3752a = false;
        l();
        View focusedChild = getFocusedChild();
        C0256v vVar = this.mAnchorInfo;
        if (!vVar.f3735e || this.mPendingScrollPosition != -1 || this.mPendingSavedState != null) {
            vVar.d();
            C0256v vVar2 = this.mAnchorInfo;
            vVar2.f3734d = this.mShouldReverseLayout ^ this.mStackFromEnd;
            if (!k0Var.g && (i10 = this.mPendingScrollPosition) != -1) {
                if (i10 < 0 || i10 >= k0Var.b()) {
                    this.mPendingScrollPosition = -1;
                    this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
                } else {
                    int i17 = this.mPendingScrollPosition;
                    vVar2.f3732b = i17;
                    C0259y yVar2 = this.mPendingSavedState;
                    if (yVar2 != null && yVar2.f3769c >= 0) {
                        boolean z7 = yVar2.f3771f;
                        vVar2.f3734d = z7;
                        if (z7) {
                            g2 = this.mOrientationHelper.g();
                            i12 = this.mPendingSavedState.f3770d;
                        } else {
                            k2 = this.mOrientationHelper.k();
                            i11 = this.mPendingSavedState.f3770d;
                            i14 = k2 + i11;
                            vVar2.f3733c = i14;
                            this.mAnchorInfo.f3735e = true;
                        }
                    } else if (this.mPendingScrollPositionOffset == Integer.MIN_VALUE) {
                        View findViewByPosition2 = findViewByPosition(i17);
                        if (findViewByPosition2 != null) {
                            if (this.mOrientationHelper.c(findViewByPosition2) <= this.mOrientationHelper.l()) {
                                if (this.mOrientationHelper.e(findViewByPosition2) - this.mOrientationHelper.k() < 0) {
                                    vVar2.f3733c = this.mOrientationHelper.k();
                                    vVar2.f3734d = false;
                                } else if (this.mOrientationHelper.g() - this.mOrientationHelper.b(findViewByPosition2) < 0) {
                                    vVar2.f3733c = this.mOrientationHelper.g();
                                    vVar2.f3734d = true;
                                } else {
                                    if (vVar2.f3734d) {
                                        i13 = this.mOrientationHelper.m() + this.mOrientationHelper.b(findViewByPosition2);
                                    } else {
                                        i13 = this.mOrientationHelper.e(findViewByPosition2);
                                    }
                                    vVar2.f3733c = i13;
                                }
                                this.mAnchorInfo.f3735e = true;
                            }
                        } else if (getChildCount() > 0) {
                            if (this.mPendingScrollPosition < getPosition(getChildAt(0))) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            if (z5 == this.mShouldReverseLayout) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            vVar2.f3734d = z6;
                        }
                        vVar2.a();
                        this.mAnchorInfo.f3735e = true;
                    } else {
                        boolean z8 = this.mShouldReverseLayout;
                        vVar2.f3734d = z8;
                        if (z8) {
                            g2 = this.mOrientationHelper.g();
                            i12 = this.mPendingScrollPositionOffset;
                        } else {
                            k2 = this.mOrientationHelper.k();
                            i11 = this.mPendingScrollPositionOffset;
                            i14 = k2 + i11;
                            vVar2.f3733c = i14;
                            this.mAnchorInfo.f3735e = true;
                        }
                    }
                    i14 = g2 - i12;
                    vVar2.f3733c = i14;
                    this.mAnchorInfo.f3735e = true;
                }
            }
            if (getChildCount() != 0) {
                View focusedChild2 = getFocusedChild();
                if (focusedChild2 != null) {
                    W w2 = (W) focusedChild2.getLayoutParams();
                    if (!w2.f3560a.isRemoved() && w2.f3560a.getLayoutPosition() >= 0 && w2.f3560a.getLayoutPosition() < k0Var.b()) {
                        vVar2.c(getPosition(focusedChild2), focusedChild2);
                        this.mAnchorInfo.f3735e = true;
                    }
                }
                boolean z9 = this.mLastStackFromEnd;
                boolean z10 = this.mStackFromEnd;
                if (z9 == z10 && (findReferenceChild = findReferenceChild(d0Var, k0Var, vVar2.f3734d, z10)) != null) {
                    vVar2.b(getPosition(findReferenceChild), findReferenceChild);
                    if (!k0Var.g && supportsPredictiveItemAnimations()) {
                        int e3 = this.mOrientationHelper.e(findReferenceChild);
                        int b3 = this.mOrientationHelper.b(findReferenceChild);
                        int k3 = this.mOrientationHelper.k();
                        int g3 = this.mOrientationHelper.g();
                        if (b3 > k3 || e3 >= k3) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        if (e3 < g3 || b3 <= g3) {
                            z4 = false;
                        } else {
                            z4 = true;
                        }
                        if (z3 || z4) {
                            if (vVar2.f3734d) {
                                k3 = g3;
                            }
                            vVar2.f3733c = k3;
                        }
                    }
                    this.mAnchorInfo.f3735e = true;
                }
            }
            vVar2.a();
            if (this.mStackFromEnd) {
                i9 = k0Var.b() - 1;
            } else {
                i9 = 0;
            }
            vVar2.f3732b = i9;
            this.mAnchorInfo.f3735e = true;
        } else if (focusedChild != null && (this.mOrientationHelper.e(focusedChild) >= this.mOrientationHelper.g() || this.mOrientationHelper.b(focusedChild) <= this.mOrientationHelper.k())) {
            this.mAnchorInfo.c(getPosition(focusedChild), focusedChild);
        }
        C0258x xVar = this.mLayoutState;
        if (xVar.f3760j >= 0) {
            i2 = 1;
        } else {
            i2 = -1;
        }
        xVar.f3757f = i2;
        int[] iArr = this.mReusableIntPair;
        iArr[0] = 0;
        iArr[1] = 0;
        calculateExtraLayoutSpace(k0Var, iArr);
        int k4 = this.mOrientationHelper.k() + Math.max(0, this.mReusableIntPair[0]);
        int h2 = this.mOrientationHelper.h() + Math.max(0, this.mReusableIntPair[1]);
        if (!(!k0Var.g || (i7 = this.mPendingScrollPosition) == -1 || this.mPendingScrollPositionOffset == Integer.MIN_VALUE || (findViewByPosition = findViewByPosition(i7)) == null)) {
            if (this.mShouldReverseLayout) {
                i8 = this.mOrientationHelper.g() - this.mOrientationHelper.b(findViewByPosition);
                e2 = this.mPendingScrollPositionOffset;
            } else {
                e2 = this.mOrientationHelper.e(findViewByPosition) - this.mOrientationHelper.k();
                i8 = this.mPendingScrollPositionOffset;
            }
            int i18 = i8 - e2;
            if (i18 > 0) {
                k4 += i18;
            } else {
                h2 -= i18;
            }
        }
        C0256v vVar3 = this.mAnchorInfo;
        if (!vVar3.f3734d ? !this.mShouldReverseLayout : this.mShouldReverseLayout) {
            i16 = 1;
        }
        onAnchorReady(d0Var, k0Var, vVar3, i16);
        detachAndScrapAttachedViews(d0Var);
        this.mLayoutState.f3762l = resolveIsInfinite();
        this.mLayoutState.getClass();
        this.mLayoutState.f3759i = 0;
        C0256v vVar4 = this.mAnchorInfo;
        if (vVar4.f3734d) {
            o(vVar4.f3732b, vVar4.f3733c);
            C0258x xVar2 = this.mLayoutState;
            xVar2.f3758h = k4;
            fill(d0Var, xVar2, k0Var, false);
            C0258x xVar3 = this.mLayoutState;
            i4 = xVar3.f3753b;
            int i19 = xVar3.f3755d;
            int i20 = xVar3.f3754c;
            if (i20 > 0) {
                h2 += i20;
            }
            C0256v vVar5 = this.mAnchorInfo;
            n(vVar5.f3732b, vVar5.f3733c);
            C0258x xVar4 = this.mLayoutState;
            xVar4.f3758h = h2;
            xVar4.f3755d += xVar4.f3756e;
            fill(d0Var, xVar4, k0Var, false);
            C0258x xVar5 = this.mLayoutState;
            i3 = xVar5.f3753b;
            int i21 = xVar5.f3754c;
            if (i21 > 0) {
                o(i19, i4);
                C0258x xVar6 = this.mLayoutState;
                xVar6.f3758h = i21;
                fill(d0Var, xVar6, k0Var, false);
                i4 = this.mLayoutState.f3753b;
            }
        } else {
            n(vVar4.f3732b, vVar4.f3733c);
            C0258x xVar7 = this.mLayoutState;
            xVar7.f3758h = h2;
            fill(d0Var, xVar7, k0Var, false);
            C0258x xVar8 = this.mLayoutState;
            i3 = xVar8.f3753b;
            int i22 = xVar8.f3755d;
            int i23 = xVar8.f3754c;
            if (i23 > 0) {
                k4 += i23;
            }
            C0256v vVar6 = this.mAnchorInfo;
            o(vVar6.f3732b, vVar6.f3733c);
            C0258x xVar9 = this.mLayoutState;
            xVar9.f3758h = k4;
            xVar9.f3755d += xVar9.f3756e;
            fill(d0Var, xVar9, k0Var, false);
            C0258x xVar10 = this.mLayoutState;
            int i24 = xVar10.f3753b;
            int i25 = xVar10.f3754c;
            if (i25 > 0) {
                n(i22, i3);
                C0258x xVar11 = this.mLayoutState;
                xVar11.f3758h = i25;
                fill(d0Var, xVar11, k0Var, false);
                i3 = this.mLayoutState.f3753b;
            }
            i4 = i24;
        }
        if (getChildCount() > 0) {
            if (this.mShouldReverseLayout ^ this.mStackFromEnd) {
                int g4 = g(i3, d0Var, k0Var, true);
                i5 = i4 + g4;
                i6 = i3 + g4;
                g = h(i5, d0Var, k0Var, false);
            } else {
                int h3 = h(i4, d0Var, k0Var, true);
                i5 = i4 + h3;
                i6 = i3 + h3;
                g = g(i6, d0Var, k0Var, false);
            }
            i4 = i5 + g;
            i3 = i6 + g;
        }
        if (k0Var.f3653k && getChildCount() != 0 && !k0Var.g && supportsPredictiveItemAnimations()) {
            List list = d0Var.f3591d;
            int size = list.size();
            int position = getPosition(getChildAt(0));
            int i26 = 0;
            int i27 = 0;
            for (int i28 = 0; i28 < size; i28++) {
                o0 o0Var = (o0) list.get(i28);
                if (!o0Var.isRemoved()) {
                    if (o0Var.getLayoutPosition() < position) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2 != this.mShouldReverseLayout) {
                        i26 += this.mOrientationHelper.c(o0Var.itemView);
                    } else {
                        i27 += this.mOrientationHelper.c(o0Var.itemView);
                    }
                }
            }
            this.mLayoutState.f3761k = list;
            if (i26 > 0) {
                o(getPosition(getChildClosestToStart()), i4);
                C0258x xVar12 = this.mLayoutState;
                xVar12.f3758h = i26;
                xVar12.f3754c = 0;
                xVar12.a((View) null);
                fill(d0Var, this.mLayoutState, k0Var, false);
            }
            if (i27 > 0) {
                n(getPosition(getChildClosestToEnd()), i3);
                C0258x xVar13 = this.mLayoutState;
                xVar13.f3758h = i27;
                xVar13.f3754c = 0;
                xVar13.a((View) null);
                fill(d0Var, this.mLayoutState, k0Var, false);
            }
            this.mLayoutState.f3761k = null;
        }
        if (!k0Var.g) {
            B b4 = this.mOrientationHelper;
            b4.f3498b = b4.l();
        } else {
            this.mAnchorInfo.d();
        }
        this.mLastStackFromEnd = this.mStackFromEnd;
    }

    @SuppressLint({"UnknownNullness"})
    public void onLayoutCompleted(k0 k0Var) {
        this.mPendingSavedState = null;
        this.mPendingScrollPosition = -1;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        this.mAnchorInfo.d();
    }

    @SuppressLint({"UnknownNullness"})
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof C0259y) {
            C0259y yVar = (C0259y) parcelable;
            this.mPendingSavedState = yVar;
            if (this.mPendingScrollPosition != -1) {
                yVar.f3769c = -1;
            }
            requestLayout();
        }
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [android.os.Parcelable, androidx.recyclerview.widget.y, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r1v9, types: [android.os.Parcelable, androidx.recyclerview.widget.y, java.lang.Object] */
    @SuppressLint({"UnknownNullness"})
    public Parcelable onSaveInstanceState() {
        C0259y yVar = this.mPendingSavedState;
        if (yVar != null) {
            ? obj = new Object();
            obj.f3769c = yVar.f3769c;
            obj.f3770d = yVar.f3770d;
            obj.f3771f = yVar.f3771f;
            return obj;
        }
        ? obj2 = new Object();
        if (getChildCount() > 0) {
            ensureLayoutState();
            boolean z2 = this.mLastStackFromEnd ^ this.mShouldReverseLayout;
            obj2.f3771f = z2;
            if (z2) {
                View childClosestToEnd = getChildClosestToEnd();
                obj2.f3770d = this.mOrientationHelper.g() - this.mOrientationHelper.b(childClosestToEnd);
                obj2.f3769c = getPosition(childClosestToEnd);
            } else {
                View childClosestToStart = getChildClosestToStart();
                obj2.f3769c = getPosition(childClosestToStart);
                obj2.f3770d = this.mOrientationHelper.e(childClosestToStart) - this.mOrientationHelper.k();
            }
        } else {
            obj2.f3769c = -1;
        }
        return obj2;
    }

    public boolean performAccessibilityAction(int i2, Bundle bundle) {
        int i3;
        int columnCountForAccessibility;
        if (super.performAccessibilityAction(i2, bundle)) {
            return true;
        }
        if (i2 == 16908343 && bundle != null) {
            if (this.mOrientation == 1) {
                i3 = bundle.getInt("android.view.accessibility.action.ARGUMENT_ROW_INT", -1);
                if (i3 < 0) {
                    return false;
                }
                RecyclerView recyclerView = this.mRecyclerView;
                columnCountForAccessibility = getRowCountForAccessibility(recyclerView.mRecycler, recyclerView.mState);
            } else {
                i3 = bundle.getInt("android.view.accessibility.action.ARGUMENT_COLUMN_INT", -1);
                if (i3 < 0) {
                    return false;
                }
                RecyclerView recyclerView2 = this.mRecyclerView;
                columnCountForAccessibility = getColumnCountForAccessibility(recyclerView2.mRecycler, recyclerView2.mState);
            }
            int min = Math.min(i3, columnCountForAccessibility - 1);
            if (min >= 0) {
                scrollToPositionWithOffset(min, 0);
                return true;
            }
        }
        return false;
    }

    public void prepareForDrop(View view, View view2, int i2, int i3) {
        int e2;
        assertNotInLayoutOrScroll("Cannot drop a view during a scroll or layout calculation");
        ensureLayoutState();
        l();
        int position = getPosition(view);
        int position2 = getPosition(view2);
        boolean z2 = position < position2 ? true : true;
        if (this.mShouldReverseLayout) {
            if (z2) {
                scrollToPositionWithOffset(position2, this.mOrientationHelper.g() - (this.mOrientationHelper.c(view) + this.mOrientationHelper.e(view2)));
                return;
            }
            e2 = this.mOrientationHelper.g() - this.mOrientationHelper.b(view2);
        } else if (z2) {
            e2 = this.mOrientationHelper.e(view2);
        } else {
            scrollToPositionWithOffset(position2, this.mOrientationHelper.b(view2) - this.mOrientationHelper.c(view));
            return;
        }
        scrollToPositionWithOffset(position2, e2);
    }

    public boolean resolveIsInfinite() {
        return this.mOrientationHelper.i() == 0 && this.mOrientationHelper.f() == 0;
    }

    public int scrollBy(int i2, C0239d0 d0Var, k0 k0Var) {
        if (getChildCount() == 0 || i2 == 0) {
            return 0;
        }
        ensureLayoutState();
        this.mLayoutState.f3752a = true;
        int i3 = i2 > 0 ? 1 : -1;
        int abs = Math.abs(i2);
        m(i3, abs, true, k0Var);
        C0258x xVar = this.mLayoutState;
        int fill = fill(d0Var, xVar, k0Var, false) + xVar.g;
        if (fill < 0) {
            return 0;
        }
        if (abs > fill) {
            i2 = i3 * fill;
        }
        this.mOrientationHelper.p(-i2);
        this.mLayoutState.f3760j = i2;
        return i2;
    }

    @SuppressLint({"UnknownNullness"})
    public int scrollHorizontallyBy(int i2, C0239d0 d0Var, k0 k0Var) {
        if (this.mOrientation == 1) {
            return 0;
        }
        return scrollBy(i2, d0Var, k0Var);
    }

    public void scrollToPosition(int i2) {
        this.mPendingScrollPosition = i2;
        this.mPendingScrollPositionOffset = Integer.MIN_VALUE;
        C0259y yVar = this.mPendingSavedState;
        if (yVar != null) {
            yVar.f3769c = -1;
        }
        requestLayout();
    }

    public void scrollToPositionWithOffset(int i2, int i3) {
        this.mPendingScrollPosition = i2;
        this.mPendingScrollPositionOffset = i3;
        C0259y yVar = this.mPendingSavedState;
        if (yVar != null) {
            yVar.f3769c = -1;
        }
        requestLayout();
    }

    @SuppressLint({"UnknownNullness"})
    public int scrollVerticallyBy(int i2, C0239d0 d0Var, k0 k0Var) {
        if (this.mOrientation == 0) {
            return 0;
        }
        return scrollBy(i2, d0Var, k0Var);
    }

    public void setInitialPrefetchItemCount(int i2) {
        this.mInitialPrefetchItemCount = i2;
    }

    public void setOrientation(int i2) {
        if (i2 == 0 || i2 == 1) {
            assertNotInLayoutOrScroll((String) null);
            if (i2 != this.mOrientation || this.mOrientationHelper == null) {
                B a3 = B.a(this, i2);
                this.mOrientationHelper = a3;
                this.mAnchorInfo.f3731a = a3;
                this.mOrientation = i2;
                requestLayout();
                return;
            }
            return;
        }
        throw new IllegalArgumentException(a.n(i2, "invalid orientation:"));
    }

    public void setRecycleChildrenOnDetach(boolean z2) {
        this.mRecycleChildrenOnDetach = z2;
    }

    public void setReverseLayout(boolean z2) {
        assertNotInLayoutOrScroll((String) null);
        if (z2 != this.mReverseLayout) {
            this.mReverseLayout = z2;
            requestLayout();
        }
    }

    public void setSmoothScrollbarEnabled(boolean z2) {
        this.mSmoothScrollbarEnabled = z2;
    }

    public void setStackFromEnd(boolean z2) {
        assertNotInLayoutOrScroll((String) null);
        if (this.mStackFromEnd != z2) {
            this.mStackFromEnd = z2;
            requestLayout();
        }
    }

    public boolean shouldMeasureTwice() {
        return (getHeightMode() == 1073741824 || getWidthMode() == 1073741824 || !hasFlexibleChildInBothOrientations()) ? false : true;
    }

    public void smoothScrollToPosition(RecyclerView recyclerView, k0 k0Var, int i2) {
        C0260z zVar = new C0260z(recyclerView.getContext());
        zVar.setTargetPosition(i2);
        startSmoothScroll(zVar);
    }

    public boolean supportsPredictiveItemAnimations() {
        return this.mPendingSavedState == null && this.mLastStackFromEnd == this.mStackFromEnd;
    }

    public void validateChildOrder() {
        Log.d(TAG, "validating child count " + getChildCount());
        boolean z2 = true;
        if (getChildCount() >= 1) {
            int position = getPosition(getChildAt(0));
            int e2 = this.mOrientationHelper.e(getChildAt(0));
            if (this.mShouldReverseLayout) {
                int i2 = 1;
                while (i2 < getChildCount()) {
                    View childAt = getChildAt(i2);
                    int position2 = getPosition(childAt);
                    int e3 = this.mOrientationHelper.e(childAt);
                    if (position2 < position) {
                        i();
                        StringBuilder sb = new StringBuilder("detected invalid position. loc invalid? ");
                        if (e3 >= e2) {
                            z2 = false;
                        }
                        sb.append(z2);
                        throw new RuntimeException(sb.toString());
                    } else if (e3 <= e2) {
                        i2++;
                    } else {
                        i();
                        throw new RuntimeException("detected invalid location");
                    }
                }
                return;
            }
            int i3 = 1;
            while (i3 < getChildCount()) {
                View childAt2 = getChildAt(i3);
                int position3 = getPosition(childAt2);
                int e4 = this.mOrientationHelper.e(childAt2);
                if (position3 < position) {
                    i();
                    StringBuilder sb2 = new StringBuilder("detected invalid position. loc invalid? ");
                    if (e4 >= e2) {
                        z2 = false;
                    }
                    sb2.append(z2);
                    throw new RuntimeException(sb2.toString());
                } else if (e4 >= e2) {
                    i3++;
                } else {
                    i();
                    throw new RuntimeException("detected invalid location");
                }
            }
        }
    }

    /* JADX WARNING: type inference failed for: r0v5, types: [androidx.recyclerview.widget.w, java.lang.Object] */
    @SuppressLint({"UnknownNullness"})
    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i2, int i3) {
        U properties = V.getProperties(context, attributeSet, i2, i3);
        setOrientation(properties.f3556a);
        setReverseLayout(properties.f3558c);
        setStackFromEnd(properties.f3559d);
    }
}
