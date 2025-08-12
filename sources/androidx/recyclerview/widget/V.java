package androidx.recyclerview.widget;

import A.a;
import K.j;
import K.k;
import K.l;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.core.view.C0144b0;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.common.primitives.Ints;
import f0.C0329a;
import java.util.ArrayList;
import java.util.WeakHashMap;
import p.C0384k;

public abstract class V {
    boolean mAutoMeasure = false;
    C0238d mChildHelper;
    private int mHeight;
    private int mHeightMode;
    A0 mHorizontalBoundCheck;
    private final z0 mHorizontalBoundCheckCallback;
    boolean mIsAttachedToWindow = false;
    private boolean mItemPrefetchEnabled = true;
    private boolean mMeasurementCacheEnabled = true;
    int mPrefetchMaxCountObserved;
    boolean mPrefetchMaxObservedInInitialPrefetch;
    RecyclerView mRecyclerView;
    boolean mRequestedSimpleAnimations = false;
    j0 mSmoothScroller;
    A0 mVerticalBoundCheck;
    private final z0 mVerticalBoundCheckCallback;
    private int mWidth;
    private int mWidthMode;

    public V() {
        S s2 = new S(this, 0);
        this.mHorizontalBoundCheckCallback = s2;
        S s3 = new S(this, 1);
        this.mVerticalBoundCheckCallback = s3;
        this.mHorizontalBoundCheck = new A0(s2);
        this.mVerticalBoundCheck = new A0(s3);
    }

    public static boolean b(int i2, int i3, int i4) {
        int mode = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        if (i4 > 0 && i2 != i4) {
            return false;
        }
        if (mode == Integer.MIN_VALUE) {
            return size >= i2;
        }
        if (mode != 0) {
            return mode == 1073741824 && size == i2;
        }
        return true;
    }

    public static int chooseSize(int i2, int i3, int i4) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        return mode != Integer.MIN_VALUE ? mode != 1073741824 ? Math.max(i3, i4) : size : Math.min(size, Math.max(i3, i4));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0018, code lost:
        if (r5 == 1073741824) goto L_0x0022;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int getChildMeasureSpec(int r4, int r5, int r6, int r7, boolean r8) {
        /*
            int r4 = r4 - r6
            r6 = 0
            int r4 = java.lang.Math.max(r6, r4)
            r0 = -2
            r1 = -1
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = 1073741824(0x40000000, float:2.0)
            if (r8 == 0) goto L_0x001d
            if (r7 < 0) goto L_0x0012
        L_0x0010:
            r5 = r3
            goto L_0x0030
        L_0x0012:
            if (r7 != r1) goto L_0x001a
            if (r5 == r2) goto L_0x0022
            if (r5 == 0) goto L_0x001a
            if (r5 == r3) goto L_0x0022
        L_0x001a:
            r5 = r6
            r7 = r5
            goto L_0x0030
        L_0x001d:
            if (r7 < 0) goto L_0x0020
            goto L_0x0010
        L_0x0020:
            if (r7 != r1) goto L_0x0024
        L_0x0022:
            r7 = r4
            goto L_0x0030
        L_0x0024:
            if (r7 != r0) goto L_0x001a
            if (r5 == r2) goto L_0x002e
            if (r5 != r3) goto L_0x002b
            goto L_0x002e
        L_0x002b:
            r7 = r4
            r5 = r6
            goto L_0x0030
        L_0x002e:
            r7 = r4
            r5 = r2
        L_0x0030:
            int r4 = android.view.View.MeasureSpec.makeMeasureSpec(r7, r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.V.getChildMeasureSpec(int, int, int, int, boolean):int");
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [androidx.recyclerview.widget.U, java.lang.Object] */
    public static U getProperties(Context context, AttributeSet attributeSet, int i2, int i3) {
        ? obj = new Object();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0329a.f4897a, i2, i3);
        obj.f3556a = obtainStyledAttributes.getInt(0, 1);
        obj.f3557b = obtainStyledAttributes.getInt(10, 1);
        obj.f3558c = obtainStyledAttributes.getBoolean(9, false);
        obj.f3559d = obtainStyledAttributes.getBoolean(11, false);
        obtainStyledAttributes.recycle();
        return obj;
    }

    public final void a(View view, int i2, boolean z2) {
        o0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        if (z2 || childViewHolderInt.isRemoved()) {
            C0384k kVar = this.mRecyclerView.mViewInfoStore.f3508a;
            B0 b02 = (B0) kVar.get(childViewHolderInt);
            if (b02 == null) {
                b02 = B0.a();
                kVar.put(childViewHolderInt, b02);
            }
            b02.f3501a |= 1;
        } else {
            this.mRecyclerView.mViewInfoStore.c(childViewHolderInt);
        }
        W w2 = (W) view.getLayoutParams();
        if (childViewHolderInt.wasReturnedFromScrap() || childViewHolderInt.isScrap()) {
            if (childViewHolderInt.isScrap()) {
                childViewHolderInt.unScrap();
            } else {
                childViewHolderInt.clearReturnedFromScrapFlag();
            }
            this.mChildHelper.b(view, i2, view.getLayoutParams(), false);
        } else if (view.getParent() == this.mRecyclerView) {
            int j2 = this.mChildHelper.j(view);
            if (i2 == -1) {
                i2 = this.mChildHelper.e();
            }
            if (j2 == -1) {
                StringBuilder sb = new StringBuilder("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:");
                sb.append(this.mRecyclerView.indexOfChild(view));
                throw new IllegalStateException(a.o(this.mRecyclerView, sb));
            } else if (j2 != i2) {
                this.mRecyclerView.mLayout.moveView(j2, i2);
            }
        } else {
            this.mChildHelper.a(view, i2, false);
            w2.f3562c = true;
            j0 j0Var = this.mSmoothScroller;
            if (j0Var != null && j0Var.isRunning()) {
                this.mSmoothScroller.onChildAttachedToWindow(view);
            }
        }
        if (w2.f3563d) {
            if (RecyclerView.sVerboseLoggingEnabled) {
                Log.d("RecyclerView", "consuming pending invalidate on child " + w2.f3560a);
            }
            childViewHolderInt.itemView.invalidate();
            w2.f3563d = false;
        }
    }

    @SuppressLint({"UnknownNullness"})
    public void addDisappearingView(View view) {
        addDisappearingView(view, -1);
    }

    @SuppressLint({"UnknownNullness"})
    public void addView(View view) {
        addView(view, -1);
    }

    public void assertInLayoutOrScroll(String str) {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            recyclerView.assertInLayoutOrScroll(str);
        }
    }

    @SuppressLint({"UnknownNullness"})
    public void assertNotInLayoutOrScroll(String str) {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            recyclerView.assertNotInLayoutOrScroll(str);
        }
    }

    public void attachView(View view) {
        attachView(view, -1);
    }

    public final void c(C0239d0 d0Var, int i2, View view) {
        o0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        if (childViewHolderInt.shouldIgnore()) {
            if (RecyclerView.sVerboseLoggingEnabled) {
                Log.d("RecyclerView", "ignoring view " + childViewHolderInt);
            }
        } else if (!childViewHolderInt.isInvalid() || childViewHolderInt.isRemoved() || this.mRecyclerView.mAdapter.hasStableIds()) {
            detachViewAt(i2);
            d0Var.k(view);
            this.mRecyclerView.mViewInfoStore.c(childViewHolderInt);
        } else {
            removeViewAt(i2);
            d0Var.j(childViewHolderInt);
        }
    }

    public void calculateItemDecorationsForChild(View view, Rect rect) {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView == null) {
            rect.set(0, 0, 0, 0);
        } else {
            rect.set(recyclerView.getItemDecorInsetsForChild(view));
        }
    }

    public abstract boolean canScrollHorizontally();

    public abstract boolean canScrollVertically();

    public boolean checkLayoutParams(W w2) {
        return w2 != null;
    }

    @SuppressLint({"UnknownNullness"})
    public void collectAdjacentPrefetchPositions(int i2, int i3, k0 k0Var, T t2) {
    }

    @SuppressLint({"UnknownNullness"})
    public void collectInitialPrefetchPositions(int i2, T t2) {
    }

    public abstract int computeHorizontalScrollExtent(k0 k0Var);

    public abstract int computeHorizontalScrollOffset(k0 k0Var);

    public abstract int computeHorizontalScrollRange(k0 k0Var);

    public abstract int computeVerticalScrollExtent(k0 k0Var);

    public abstract int computeVerticalScrollOffset(k0 k0Var);

    public abstract int computeVerticalScrollRange(k0 k0Var);

    public void detachAndScrapAttachedViews(C0239d0 d0Var) {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            c(d0Var, childCount, getChildAt(childCount));
        }
    }

    public void detachAndScrapView(View view, C0239d0 d0Var) {
        c(d0Var, this.mChildHelper.j(view), view);
    }

    public void detachAndScrapViewAt(int i2, C0239d0 d0Var) {
        c(d0Var, i2, getChildAt(i2));
    }

    public void detachView(View view) {
        int j2 = this.mChildHelper.j(view);
        if (j2 >= 0) {
            this.mChildHelper.c(j2);
        }
    }

    public void detachViewAt(int i2) {
        getChildAt(i2);
        this.mChildHelper.c(i2);
    }

    public void dispatchAttachedToWindow(RecyclerView recyclerView) {
        this.mIsAttachedToWindow = true;
        onAttachedToWindow(recyclerView);
    }

    public void dispatchDetachedFromWindow(RecyclerView recyclerView, C0239d0 d0Var) {
        this.mIsAttachedToWindow = false;
        onDetachedFromWindow(recyclerView, d0Var);
    }

    @SuppressLint({"UnknownNullness"})
    public void endAnimation(View view) {
        P p2 = this.mRecyclerView.mItemAnimator;
        if (p2 != null) {
            p2.d(RecyclerView.getChildViewHolderInt(view));
        }
    }

    public View findContainingItemView(View view) {
        View findContainingItemView;
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView == null || (findContainingItemView = recyclerView.findContainingItemView(view)) == null || this.mChildHelper.k(findContainingItemView)) {
            return null;
        }
        return findContainingItemView;
    }

    public View findViewByPosition(int i2) {
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            o0 childViewHolderInt = RecyclerView.getChildViewHolderInt(childAt);
            if (childViewHolderInt != null && childViewHolderInt.getLayoutPosition() == i2 && !childViewHolderInt.shouldIgnore() && (this.mRecyclerView.mState.g || !childViewHolderInt.isRemoved())) {
                return childAt;
            }
        }
        return null;
    }

    public abstract W generateDefaultLayoutParams();

    @SuppressLint({"UnknownNullness"})
    public W generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new W(context, attributeSet);
    }

    public int getBaseline() {
        return -1;
    }

    public int getBottomDecorationHeight(View view) {
        return ((W) view.getLayoutParams()).f3561b.bottom;
    }

    public View getChildAt(int i2) {
        C0238d dVar = this.mChildHelper;
        if (dVar != null) {
            return dVar.d(i2);
        }
        return null;
    }

    public int getChildCount() {
        C0238d dVar = this.mChildHelper;
        if (dVar != null) {
            return dVar.e();
        }
        return 0;
    }

    public boolean getClipToPadding() {
        RecyclerView recyclerView = this.mRecyclerView;
        return recyclerView != null && recyclerView.mClipToPadding;
    }

    public int getColumnCountForAccessibility(C0239d0 d0Var, k0 k0Var) {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView == null || recyclerView.mAdapter == null || !canScrollHorizontally()) {
            return 1;
        }
        return this.mRecyclerView.mAdapter.getItemCount();
    }

    public int getDecoratedBottom(View view) {
        return getBottomDecorationHeight(view) + view.getBottom();
    }

    public void getDecoratedBoundsWithMargins(View view, Rect rect) {
        RecyclerView.getDecoratedBoundsWithMarginsInt(view, rect);
    }

    public int getDecoratedLeft(View view) {
        return view.getLeft() - getLeftDecorationWidth(view);
    }

    public int getDecoratedMeasuredHeight(View view) {
        Rect rect = ((W) view.getLayoutParams()).f3561b;
        return view.getMeasuredHeight() + rect.top + rect.bottom;
    }

    public int getDecoratedMeasuredWidth(View view) {
        Rect rect = ((W) view.getLayoutParams()).f3561b;
        return view.getMeasuredWidth() + rect.left + rect.right;
    }

    public int getDecoratedRight(View view) {
        return getRightDecorationWidth(view) + view.getRight();
    }

    public int getDecoratedTop(View view) {
        return view.getTop() - getTopDecorationHeight(view);
    }

    public View getFocusedChild() {
        View focusedChild;
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView == null || (focusedChild = recyclerView.getFocusedChild()) == null || this.mChildHelper.k(focusedChild)) {
            return null;
        }
        return focusedChild;
    }

    public int getHeight() {
        return this.mHeight;
    }

    public int getHeightMode() {
        return this.mHeightMode;
    }

    public int getItemCount() {
        RecyclerView recyclerView = this.mRecyclerView;
        H adapter = recyclerView != null ? recyclerView.getAdapter() : null;
        if (adapter != null) {
            return adapter.getItemCount();
        }
        return 0;
    }

    public int getItemViewType(View view) {
        return RecyclerView.getChildViewHolderInt(view).getItemViewType();
    }

    public int getLayoutDirection() {
        return this.mRecyclerView.getLayoutDirection();
    }

    public int getLeftDecorationWidth(View view) {
        return ((W) view.getLayoutParams()).f3561b.left;
    }

    public int getMinimumHeight() {
        RecyclerView recyclerView = this.mRecyclerView;
        WeakHashMap weakHashMap = C0144b0.f2916a;
        return recyclerView.getMinimumHeight();
    }

    public int getMinimumWidth() {
        RecyclerView recyclerView = this.mRecyclerView;
        WeakHashMap weakHashMap = C0144b0.f2916a;
        return recyclerView.getMinimumWidth();
    }

    public int getPaddingBottom() {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            return recyclerView.getPaddingBottom();
        }
        return 0;
    }

    public int getPaddingEnd() {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView == null) {
            return 0;
        }
        WeakHashMap weakHashMap = C0144b0.f2916a;
        return recyclerView.getPaddingEnd();
    }

    public int getPaddingLeft() {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            return recyclerView.getPaddingLeft();
        }
        return 0;
    }

    public int getPaddingRight() {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            return recyclerView.getPaddingRight();
        }
        return 0;
    }

    public int getPaddingStart() {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView == null) {
            return 0;
        }
        WeakHashMap weakHashMap = C0144b0.f2916a;
        return recyclerView.getPaddingStart();
    }

    public int getPaddingTop() {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            return recyclerView.getPaddingTop();
        }
        return 0;
    }

    public int getPosition(View view) {
        return ((W) view.getLayoutParams()).f3560a.getLayoutPosition();
    }

    public int getRightDecorationWidth(View view) {
        return ((W) view.getLayoutParams()).f3561b.right;
    }

    public int getRowCountForAccessibility(C0239d0 d0Var, k0 k0Var) {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView == null || recyclerView.mAdapter == null || !canScrollVertically()) {
            return 1;
        }
        return this.mRecyclerView.mAdapter.getItemCount();
    }

    public int getSelectionModeForAccessibility(C0239d0 d0Var, k0 k0Var) {
        return 0;
    }

    public int getTopDecorationHeight(View view) {
        return ((W) view.getLayoutParams()).f3561b.top;
    }

    public void getTransformedBoundingBox(View view, boolean z2, Rect rect) {
        Matrix matrix;
        if (z2) {
            Rect rect2 = ((W) view.getLayoutParams()).f3561b;
            rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
        } else {
            rect.set(0, 0, view.getWidth(), view.getHeight());
        }
        if (!(this.mRecyclerView == null || (matrix = view.getMatrix()) == null || matrix.isIdentity())) {
            RectF rectF = this.mRecyclerView.mTempRectF;
            rectF.set(rect);
            matrix.mapRect(rectF);
            rect.set((int) Math.floor((double) rectF.left), (int) Math.floor((double) rectF.top), (int) Math.ceil((double) rectF.right), (int) Math.ceil((double) rectF.bottom));
        }
        rect.offset(view.getLeft(), view.getTop());
    }

    public int getWidth() {
        return this.mWidth;
    }

    public int getWidthMode() {
        return this.mWidthMode;
    }

    public boolean hasFlexibleChildInBothOrientations() {
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            ViewGroup.LayoutParams layoutParams = getChildAt(i2).getLayoutParams();
            if (layoutParams.width < 0 && layoutParams.height < 0) {
                return true;
            }
        }
        return false;
    }

    public boolean hasFocus() {
        RecyclerView recyclerView = this.mRecyclerView;
        return recyclerView != null && recyclerView.hasFocus();
    }

    public void ignoreView(View view) {
        ViewParent parent = view.getParent();
        RecyclerView recyclerView = this.mRecyclerView;
        if (parent != recyclerView || recyclerView.indexOfChild(view) == -1) {
            throw new IllegalArgumentException(a.o(this.mRecyclerView, new StringBuilder("View should be fully attached to be ignored")));
        }
        o0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        childViewHolderInt.addFlags(UserVerificationMethods.USER_VERIFY_PATTERN);
        this.mRecyclerView.mViewInfoStore.d(childViewHolderInt);
    }

    public boolean isAttachedToWindow() {
        return this.mIsAttachedToWindow;
    }

    public abstract boolean isAutoMeasureEnabled();

    public boolean isFocused() {
        RecyclerView recyclerView = this.mRecyclerView;
        return recyclerView != null && recyclerView.isFocused();
    }

    public final boolean isItemPrefetchEnabled() {
        return this.mItemPrefetchEnabled;
    }

    public boolean isLayoutHierarchical(C0239d0 d0Var, k0 k0Var) {
        return false;
    }

    public boolean isLayoutReversed() {
        return false;
    }

    public boolean isMeasurementCacheEnabled() {
        return this.mMeasurementCacheEnabled;
    }

    public boolean isSmoothScrolling() {
        j0 j0Var = this.mSmoothScroller;
        return j0Var != null && j0Var.isRunning();
    }

    public boolean isViewPartiallyVisible(View view, boolean z2, boolean z3) {
        boolean z4 = this.mHorizontalBoundCheck.b(view) && this.mVerticalBoundCheck.b(view);
        return z2 ? z4 : !z4;
    }

    public void layoutDecorated(View view, int i2, int i3, int i4, int i5) {
        Rect rect = ((W) view.getLayoutParams()).f3561b;
        view.layout(i2 + rect.left, i3 + rect.top, i4 - rect.right, i5 - rect.bottom);
    }

    public void layoutDecoratedWithMargins(View view, int i2, int i3, int i4, int i5) {
        W w2 = (W) view.getLayoutParams();
        Rect rect = w2.f3561b;
        view.layout(i2 + rect.left + w2.leftMargin, i3 + rect.top + w2.topMargin, (i4 - rect.right) - w2.rightMargin, (i5 - rect.bottom) - w2.bottomMargin);
    }

    public void measureChild(View view, int i2, int i3) {
        W w2 = (W) view.getLayoutParams();
        Rect itemDecorInsetsForChild = this.mRecyclerView.getItemDecorInsetsForChild(view);
        int i4 = itemDecorInsetsForChild.left + itemDecorInsetsForChild.right + i2;
        int i5 = itemDecorInsetsForChild.top + itemDecorInsetsForChild.bottom + i3;
        int childMeasureSpec = getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingRight() + getPaddingLeft() + i4, w2.width, canScrollHorizontally());
        int childMeasureSpec2 = getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingBottom() + getPaddingTop() + i5, w2.height, canScrollVertically());
        if (shouldMeasureChild(view, childMeasureSpec, childMeasureSpec2, w2)) {
            view.measure(childMeasureSpec, childMeasureSpec2);
        }
    }

    public void measureChildWithMargins(View view, int i2, int i3) {
        W w2 = (W) view.getLayoutParams();
        Rect itemDecorInsetsForChild = this.mRecyclerView.getItemDecorInsetsForChild(view);
        int i4 = itemDecorInsetsForChild.left + itemDecorInsetsForChild.right + i2;
        int i5 = itemDecorInsetsForChild.top + itemDecorInsetsForChild.bottom + i3;
        int childMeasureSpec = getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingRight() + getPaddingLeft() + w2.leftMargin + w2.rightMargin + i4, w2.width, canScrollHorizontally());
        int childMeasureSpec2 = getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingBottom() + getPaddingTop() + w2.topMargin + w2.bottomMargin + i5, w2.height, canScrollVertically());
        if (shouldMeasureChild(view, childMeasureSpec, childMeasureSpec2, w2)) {
            view.measure(childMeasureSpec, childMeasureSpec2);
        }
    }

    public void moveView(int i2, int i3) {
        View childAt = getChildAt(i2);
        if (childAt != null) {
            detachViewAt(i2);
            attachView(childAt, i3);
            return;
        }
        throw new IllegalArgumentException("Cannot move a child from non-existing index:" + i2 + this.mRecyclerView.toString());
    }

    public void offsetChildrenHorizontal(int i2) {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            recyclerView.offsetChildrenHorizontal(i2);
        }
    }

    public void offsetChildrenVertical(int i2) {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            recyclerView.offsetChildrenVertical(i2);
        }
    }

    public void onAdapterChanged(H h2, H h3) {
    }

    public boolean onAddFocusables(RecyclerView recyclerView, ArrayList<View> arrayList, int i2, int i3) {
        return false;
    }

    public void onAttachedToWindow(RecyclerView recyclerView) {
    }

    @Deprecated
    public void onDetachedFromWindow(RecyclerView recyclerView) {
    }

    public abstract void onDetachedFromWindow(RecyclerView recyclerView, C0239d0 d0Var);

    public abstract View onFocusSearchFailed(View view, int i2, C0239d0 d0Var, k0 k0Var);

    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        RecyclerView recyclerView = this.mRecyclerView;
        onInitializeAccessibilityEvent(recyclerView.mRecycler, recyclerView.mState, accessibilityEvent);
    }

    public void onInitializeAccessibilityNodeInfo(l lVar) {
        RecyclerView recyclerView = this.mRecyclerView;
        onInitializeAccessibilityNodeInfo(recyclerView.mRecycler, recyclerView.mState, lVar);
    }

    public void onInitializeAccessibilityNodeInfoForItem(View view, l lVar) {
        o0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        if (childViewHolderInt != null && !childViewHolderInt.isRemoved() && !this.mChildHelper.k(childViewHolderInt.itemView)) {
            RecyclerView recyclerView = this.mRecyclerView;
            onInitializeAccessibilityNodeInfoForItem(recyclerView.mRecycler, recyclerView.mState, view, lVar);
        }
    }

    public View onInterceptFocusSearch(View view, int i2) {
        return null;
    }

    public void onItemsAdded(RecyclerView recyclerView, int i2, int i3) {
    }

    public void onItemsChanged(RecyclerView recyclerView) {
    }

    public void onItemsMoved(RecyclerView recyclerView, int i2, int i3, int i4) {
    }

    public void onItemsRemoved(RecyclerView recyclerView, int i2, int i3) {
    }

    public void onItemsUpdated(RecyclerView recyclerView, int i2, int i3) {
    }

    public abstract void onLayoutChildren(C0239d0 d0Var, k0 k0Var);

    public abstract void onLayoutCompleted(k0 k0Var);

    public void onMeasure(C0239d0 d0Var, k0 k0Var, int i2, int i3) {
        this.mRecyclerView.defaultOnMeasure(i2, i3);
    }

    @Deprecated
    public boolean onRequestChildFocus(RecyclerView recyclerView, View view, View view2) {
        return isSmoothScrolling() || recyclerView.isComputingLayout();
    }

    @SuppressLint({"UnknownNullness"})
    public void onRestoreInstanceState(Parcelable parcelable) {
    }

    public Parcelable onSaveInstanceState() {
        return null;
    }

    public void onScrollStateChanged(int i2) {
    }

    public void onSmoothScrollerStopped(j0 j0Var) {
        if (this.mSmoothScroller == j0Var) {
            this.mSmoothScroller = null;
        }
    }

    public boolean performAccessibilityAction(int i2, Bundle bundle) {
        RecyclerView recyclerView = this.mRecyclerView;
        return performAccessibilityAction(recyclerView.mRecycler, recyclerView.mState, i2, bundle);
    }

    public boolean performAccessibilityActionForItem(View view, int i2, Bundle bundle) {
        RecyclerView recyclerView = this.mRecyclerView;
        return performAccessibilityActionForItem(recyclerView.mRecycler, recyclerView.mState, view, i2, bundle);
    }

    public void postOnAnimation(Runnable runnable) {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            WeakHashMap weakHashMap = C0144b0.f2916a;
            recyclerView.postOnAnimation(runnable);
        }
    }

    public void removeAllViews() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            this.mChildHelper.l(childCount);
        }
    }

    public void removeAndRecycleAllViews(C0239d0 d0Var) {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (!RecyclerView.getChildViewHolderInt(getChildAt(childCount)).shouldIgnore()) {
                removeAndRecycleViewAt(childCount, d0Var);
            }
        }
    }

    public void removeAndRecycleScrapInt(C0239d0 d0Var) {
        ArrayList arrayList;
        int size = d0Var.f3588a.size();
        int i2 = size - 1;
        while (true) {
            arrayList = d0Var.f3588a;
            if (i2 < 0) {
                break;
            }
            View view = ((o0) arrayList.get(i2)).itemView;
            o0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
            if (!childViewHolderInt.shouldIgnore()) {
                childViewHolderInt.setIsRecyclable(false);
                if (childViewHolderInt.isTmpDetached()) {
                    this.mRecyclerView.removeDetachedView(view, false);
                }
                P p2 = this.mRecyclerView.mItemAnimator;
                if (p2 != null) {
                    p2.d(childViewHolderInt);
                }
                childViewHolderInt.setIsRecyclable(true);
                o0 childViewHolderInt2 = RecyclerView.getChildViewHolderInt(view);
                childViewHolderInt2.mScrapContainer = null;
                childViewHolderInt2.mInChangeScrap = false;
                childViewHolderInt2.clearReturnedFromScrapFlag();
                d0Var.j(childViewHolderInt2);
            }
            i2--;
        }
        arrayList.clear();
        ArrayList arrayList2 = d0Var.f3589b;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        if (size > 0) {
            this.mRecyclerView.invalidate();
        }
    }

    public void removeAndRecycleView(View view, C0239d0 d0Var) {
        removeView(view);
        d0Var.i(view);
    }

    public void removeAndRecycleViewAt(int i2, C0239d0 d0Var) {
        View childAt = getChildAt(i2);
        removeViewAt(i2);
        d0Var.i(childAt);
    }

    public boolean removeCallbacks(Runnable runnable) {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            return recyclerView.removeCallbacks(runnable);
        }
        return false;
    }

    public void removeDetachedView(View view) {
        this.mRecyclerView.removeDetachedView(view, false);
    }

    @SuppressLint({"UnknownNullness"})
    public void removeView(View view) {
        C0238d dVar = this.mChildHelper;
        F f2 = dVar.f3583a;
        int i2 = dVar.f3586d;
        if (i2 == 1) {
            throw new IllegalStateException("Cannot call removeView(At) within removeView(At)");
        } else if (i2 != 2) {
            try {
                dVar.f3586d = 1;
                dVar.f3587e = view;
                int indexOfChild = f2.f3512c.indexOfChild(view);
                if (indexOfChild >= 0) {
                    if (dVar.f3584b.f(indexOfChild)) {
                        dVar.m(view);
                    }
                    f2.c(indexOfChild);
                }
                dVar.f3586d = 0;
                dVar.f3587e = null;
            } catch (Throwable th) {
                dVar.f3586d = 0;
                dVar.f3587e = null;
                throw th;
            }
        } else {
            throw new IllegalStateException("Cannot call removeView(At) within removeViewIfHidden");
        }
    }

    public void removeViewAt(int i2) {
        if (getChildAt(i2) != null) {
            this.mChildHelper.l(i2);
        }
    }

    public boolean requestChildRectangleOnScreen(RecyclerView recyclerView, View view, Rect rect, boolean z2) {
        return requestChildRectangleOnScreen(recyclerView, view, rect, z2, false);
    }

    public void requestLayout() {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            recyclerView.requestLayout();
        }
    }

    public void requestSimpleAnimationsInNextLayout() {
        this.mRequestedSimpleAnimations = true;
    }

    public abstract int scrollHorizontallyBy(int i2, C0239d0 d0Var, k0 k0Var);

    public abstract void scrollToPosition(int i2);

    public abstract int scrollVerticallyBy(int i2, C0239d0 d0Var, k0 k0Var);

    @Deprecated
    public void setAutoMeasureEnabled(boolean z2) {
        this.mAutoMeasure = z2;
    }

    public void setExactMeasureSpecsFrom(RecyclerView recyclerView) {
        setMeasureSpecs(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), Ints.MAX_POWER_OF_TWO), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), Ints.MAX_POWER_OF_TWO));
    }

    public final void setItemPrefetchEnabled(boolean z2) {
        if (z2 != this.mItemPrefetchEnabled) {
            this.mItemPrefetchEnabled = z2;
            this.mPrefetchMaxCountObserved = 0;
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                recyclerView.mRecycler.n();
            }
        }
    }

    public void setMeasureSpecs(int i2, int i3) {
        this.mWidth = View.MeasureSpec.getSize(i2);
        int mode = View.MeasureSpec.getMode(i2);
        this.mWidthMode = mode;
        if (mode == 0 && !RecyclerView.ALLOW_SIZE_IN_UNSPECIFIED_SPEC) {
            this.mWidth = 0;
        }
        this.mHeight = View.MeasureSpec.getSize(i3);
        int mode2 = View.MeasureSpec.getMode(i3);
        this.mHeightMode = mode2;
        if (mode2 == 0 && !RecyclerView.ALLOW_SIZE_IN_UNSPECIFIED_SPEC) {
            this.mHeight = 0;
        }
    }

    public void setMeasuredDimension(int i2, int i3) {
        this.mRecyclerView.setMeasuredDimension(i2, i3);
    }

    public void setMeasuredDimensionFromChildren(int i2, int i3) {
        int childCount = getChildCount();
        if (childCount == 0) {
            this.mRecyclerView.defaultOnMeasure(i2, i3);
            return;
        }
        int i4 = Integer.MIN_VALUE;
        int i5 = Integer.MAX_VALUE;
        int i6 = Integer.MIN_VALUE;
        int i7 = Integer.MAX_VALUE;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            Rect rect = this.mRecyclerView.mTempRect;
            getDecoratedBoundsWithMargins(childAt, rect);
            int i9 = rect.left;
            if (i9 < i7) {
                i7 = i9;
            }
            int i10 = rect.right;
            if (i10 > i4) {
                i4 = i10;
            }
            int i11 = rect.top;
            if (i11 < i5) {
                i5 = i11;
            }
            int i12 = rect.bottom;
            if (i12 > i6) {
                i6 = i12;
            }
        }
        this.mRecyclerView.mTempRect.set(i7, i5, i4, i6);
        setMeasuredDimension(this.mRecyclerView.mTempRect, i2, i3);
    }

    public void setMeasurementCacheEnabled(boolean z2) {
        this.mMeasurementCacheEnabled = z2;
    }

    public void setRecyclerView(RecyclerView recyclerView) {
        int height;
        if (recyclerView == null) {
            this.mRecyclerView = null;
            this.mChildHelper = null;
            height = 0;
            this.mWidth = 0;
        } else {
            this.mRecyclerView = recyclerView;
            this.mChildHelper = recyclerView.mChildHelper;
            this.mWidth = recyclerView.getWidth();
            height = recyclerView.getHeight();
        }
        this.mHeight = height;
        this.mWidthMode = Ints.MAX_POWER_OF_TWO;
        this.mHeightMode = Ints.MAX_POWER_OF_TWO;
    }

    public boolean shouldMeasureChild(View view, int i2, int i3, W w2) {
        return view.isLayoutRequested() || !this.mMeasurementCacheEnabled || !b(view.getWidth(), i2, w2.width) || !b(view.getHeight(), i3, w2.height);
    }

    public boolean shouldMeasureTwice() {
        return false;
    }

    public boolean shouldReMeasureChild(View view, int i2, int i3, W w2) {
        return !this.mMeasurementCacheEnabled || !b(view.getMeasuredWidth(), i2, w2.width) || !b(view.getMeasuredHeight(), i3, w2.height);
    }

    public abstract void smoothScrollToPosition(RecyclerView recyclerView, k0 k0Var, int i2);

    @SuppressLint({"UnknownNullness"})
    public void startSmoothScroll(j0 j0Var) {
        j0 j0Var2 = this.mSmoothScroller;
        if (!(j0Var2 == null || j0Var == j0Var2 || !j0Var2.isRunning())) {
            this.mSmoothScroller.stop();
        }
        this.mSmoothScroller = j0Var;
        j0Var.start(this.mRecyclerView, this);
    }

    public void stopIgnoringView(View view) {
        o0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        childViewHolderInt.stopIgnoring();
        childViewHolderInt.resetInternal();
        childViewHolderInt.addFlags(4);
    }

    public void stopSmoothScroller() {
        j0 j0Var = this.mSmoothScroller;
        if (j0Var != null) {
            j0Var.stop();
        }
    }

    public boolean supportsPredictiveItemAnimations() {
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000a, code lost:
        if (r3 >= 0) goto L_0x000c;
     */
    @java.lang.Deprecated
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int getChildMeasureSpec(int r1, int r2, int r3, boolean r4) {
        /*
            int r1 = r1 - r2
            r2 = 0
            int r1 = java.lang.Math.max(r2, r1)
            r0 = 1073741824(0x40000000, float:2.0)
            if (r4 == 0) goto L_0x0010
            if (r3 < 0) goto L_0x000e
        L_0x000c:
            r2 = r0
            goto L_0x001e
        L_0x000e:
            r3 = r2
            goto L_0x001e
        L_0x0010:
            if (r3 < 0) goto L_0x0013
            goto L_0x000c
        L_0x0013:
            r4 = -1
            if (r3 != r4) goto L_0x0018
            r3 = r1
            goto L_0x000c
        L_0x0018:
            r4 = -2
            if (r3 != r4) goto L_0x000e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1
        L_0x001e:
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r3, r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.V.getChildMeasureSpec(int, int, int, boolean):int");
    }

    @SuppressLint({"UnknownNullness"})
    public void addDisappearingView(View view, int i2) {
        a(view, i2, true);
    }

    @SuppressLint({"UnknownNullness"})
    public void addView(View view, int i2) {
        a(view, i2, false);
    }

    public void attachView(View view, int i2) {
        attachView(view, i2, (W) view.getLayoutParams());
    }

    @SuppressLint({"UnknownNullness"})
    public W generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof W) {
            return new W((W) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new W((ViewGroup.MarginLayoutParams) layoutParams) : new W(layoutParams);
    }

    public void onInitializeAccessibilityEvent(C0239d0 d0Var, k0 k0Var, AccessibilityEvent accessibilityEvent) {
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null && accessibilityEvent != null) {
            boolean z2 = true;
            if (!recyclerView.canScrollVertically(1) && !this.mRecyclerView.canScrollVertically(-1) && !this.mRecyclerView.canScrollHorizontally(-1) && !this.mRecyclerView.canScrollHorizontally(1)) {
                z2 = false;
            }
            accessibilityEvent.setScrollable(z2);
            H h2 = this.mRecyclerView.mAdapter;
            if (h2 != null) {
                accessibilityEvent.setItemCount(h2.getItemCount());
            }
        }
    }

    public void onInitializeAccessibilityNodeInfo(C0239d0 d0Var, k0 k0Var, l lVar) {
        if (this.mRecyclerView.canScrollVertically(-1) || this.mRecyclerView.canScrollHorizontally(-1)) {
            lVar.a(8192);
            lVar.m(true);
            lVar.h(67108864, true);
        }
        if (this.mRecyclerView.canScrollVertically(1) || this.mRecyclerView.canScrollHorizontally(1)) {
            lVar.a(4096);
            lVar.m(true);
            lVar.h(67108864, true);
        }
        j a3 = j.a(getRowCountForAccessibility(d0Var, k0Var), getColumnCountForAccessibility(d0Var, k0Var), getSelectionModeForAccessibility(d0Var, k0Var), isLayoutHierarchical(d0Var, k0Var));
        lVar.getClass();
        lVar.f1686a.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) a3.f1683a);
    }

    public void onInitializeAccessibilityNodeInfoForItem(C0239d0 d0Var, k0 k0Var, View view, l lVar) {
        int i2 = 0;
        int position = canScrollVertically() ? getPosition(view) : 0;
        if (canScrollHorizontally()) {
            i2 = getPosition(view);
        }
        lVar.j(k.a(position, 1, i2, 1, false, false));
    }

    public void onItemsUpdated(RecyclerView recyclerView, int i2, int i3, Object obj) {
        onItemsUpdated(recyclerView, i2, i3);
    }

    public boolean onRequestChildFocus(RecyclerView recyclerView, k0 k0Var, View view, View view2) {
        return onRequestChildFocus(recyclerView, view, view2);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00d1, code lost:
        if (r13 != 8192) goto L_0x00de;
     */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x008f A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0097  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00bf  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00c8  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00df  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean performAccessibilityAction(androidx.recyclerview.widget.C0239d0 r11, androidx.recyclerview.widget.k0 r12, int r13, android.os.Bundle r14) {
        /*
            r10 = this;
            androidx.recyclerview.widget.RecyclerView r11 = r10.mRecyclerView
            r12 = 0
            if (r11 != 0) goto L_0x0006
            return r12
        L_0x0006:
            int r11 = r10.getHeight()
            int r0 = r10.getWidth()
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>()
            androidx.recyclerview.widget.RecyclerView r2 = r10.mRecyclerView
            android.graphics.Matrix r2 = r2.getMatrix()
            boolean r2 = r2.isIdentity()
            if (r2 == 0) goto L_0x002f
            androidx.recyclerview.widget.RecyclerView r2 = r10.mRecyclerView
            boolean r2 = r2.getGlobalVisibleRect(r1)
            if (r2 == 0) goto L_0x002f
            int r11 = r1.height()
            int r0 = r1.width()
        L_0x002f:
            r1 = 8192(0x2000, float:1.14794E-41)
            r2 = 4096(0x1000, float:5.74E-42)
            r3 = 1
            if (r13 == r2) goto L_0x0067
            if (r13 == r1) goto L_0x003b
            r11 = r12
            r0 = r11
            goto L_0x008d
        L_0x003b:
            androidx.recyclerview.widget.RecyclerView r4 = r10.mRecyclerView
            r5 = -1
            boolean r4 = r4.canScrollVertically(r5)
            if (r4 == 0) goto L_0x0050
            int r4 = r10.getPaddingTop()
            int r11 = r11 - r4
            int r4 = r10.getPaddingBottom()
            int r11 = r11 - r4
            int r11 = -r11
            goto L_0x0051
        L_0x0050:
            r11 = r12
        L_0x0051:
            androidx.recyclerview.widget.RecyclerView r4 = r10.mRecyclerView
            boolean r4 = r4.canScrollHorizontally(r5)
            if (r4 == 0) goto L_0x0065
            int r4 = r10.getPaddingLeft()
            int r0 = r0 - r4
            int r4 = r10.getPaddingRight()
            int r0 = r0 - r4
            int r0 = -r0
            goto L_0x008d
        L_0x0065:
            r0 = r12
            goto L_0x008d
        L_0x0067:
            androidx.recyclerview.widget.RecyclerView r4 = r10.mRecyclerView
            boolean r4 = r4.canScrollVertically(r3)
            if (r4 == 0) goto L_0x007a
            int r4 = r10.getPaddingTop()
            int r11 = r11 - r4
            int r4 = r10.getPaddingBottom()
            int r11 = r11 - r4
            goto L_0x007b
        L_0x007a:
            r11 = r12
        L_0x007b:
            androidx.recyclerview.widget.RecyclerView r4 = r10.mRecyclerView
            boolean r4 = r4.canScrollHorizontally(r3)
            if (r4 == 0) goto L_0x0065
            int r4 = r10.getPaddingLeft()
            int r0 = r0 - r4
            int r4 = r10.getPaddingRight()
            int r0 = r0 - r4
        L_0x008d:
            if (r11 != 0) goto L_0x0092
            if (r0 != 0) goto L_0x0092
            return r12
        L_0x0092:
            r4 = 0
            r5 = 1065353216(0x3f800000, float:1.0)
            if (r14 == 0) goto L_0x00bf
            java.lang.String r6 = "androidx.core.view.accessibility.action.ARGUMENT_SCROLL_AMOUNT_FLOAT"
            float r14 = r14.getFloat(r6, r5)
            int r6 = (r14 > r4 ? 1 : (r14 == r4 ? 0 : -1))
            if (r6 >= 0) goto L_0x00c0
            boolean r11 = androidx.recyclerview.widget.RecyclerView.sDebugAssertionsEnabled
            if (r11 != 0) goto L_0x00a6
            return r12
        L_0x00a6:
            java.lang.IllegalArgumentException r11 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r13 = "attempting to use ACTION_ARGUMENT_SCROLL_AMOUNT_FLOAT with a negative value ("
            r12.<init>(r13)
            r12.append(r14)
            java.lang.String r13 = ")"
            r12.append(r13)
            java.lang.String r12 = r12.toString()
            r11.<init>(r12)
            throw r11
        L_0x00bf:
            r14 = r5
        L_0x00c0:
            r6 = 2139095040(0x7f800000, float:Infinity)
            int r6 = java.lang.Float.compare(r14, r6)
            if (r6 != 0) goto L_0x00df
            androidx.recyclerview.widget.RecyclerView r11 = r10.mRecyclerView
            androidx.recyclerview.widget.H r14 = r11.mAdapter
            if (r14 != 0) goto L_0x00cf
            return r12
        L_0x00cf:
            if (r13 == r2) goto L_0x00d8
            if (r13 == r1) goto L_0x00d4
            goto L_0x00de
        L_0x00d4:
            r11.smoothScrollToPosition(r12)
            goto L_0x00de
        L_0x00d8:
            int r12 = r14.getItemCount()
            int r12 = r12 - r3
            goto L_0x00d4
        L_0x00de:
            return r3
        L_0x00df:
            int r12 = java.lang.Float.compare(r5, r14)
            if (r12 == 0) goto L_0x00f1
            int r12 = java.lang.Float.compare(r4, r14)
            if (r12 == 0) goto L_0x00f1
            float r12 = (float) r0
            float r12 = r12 * r14
            int r0 = (int) r12
            float r11 = (float) r11
            float r11 = r11 * r14
            int r11 = (int) r11
        L_0x00f1:
            r6 = r11
            r5 = r0
            androidx.recyclerview.widget.RecyclerView r4 = r10.mRecyclerView
            r8 = -2147483648(0xffffffff80000000, float:-0.0)
            r9 = 1
            r7 = 0
            r4.smoothScrollBy(r5, r6, r7, r8, r9)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.V.performAccessibilityAction(androidx.recyclerview.widget.d0, androidx.recyclerview.widget.k0, int, android.os.Bundle):boolean");
    }

    public boolean performAccessibilityActionForItem(C0239d0 d0Var, k0 k0Var, View view, int i2, Bundle bundle) {
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x00b3, code lost:
        if ((r5.bottom - r10) > r2) goto L_0x00b6;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean requestChildRectangleOnScreen(androidx.recyclerview.widget.RecyclerView r9, android.view.View r10, android.graphics.Rect r11, boolean r12, boolean r13) {
        /*
            r8 = this;
            int r0 = r8.getPaddingLeft()
            int r1 = r8.getPaddingTop()
            int r2 = r8.getWidth()
            int r3 = r8.getPaddingRight()
            int r2 = r2 - r3
            int r3 = r8.getHeight()
            int r4 = r8.getPaddingBottom()
            int r3 = r3 - r4
            int r4 = r10.getLeft()
            int r5 = r11.left
            int r4 = r4 + r5
            int r5 = r10.getScrollX()
            int r4 = r4 - r5
            int r5 = r10.getTop()
            int r6 = r11.top
            int r5 = r5 + r6
            int r10 = r10.getScrollY()
            int r5 = r5 - r10
            int r10 = r11.width()
            int r10 = r10 + r4
            int r11 = r11.height()
            int r11 = r11 + r5
            int r4 = r4 - r0
            r0 = 0
            int r6 = java.lang.Math.min(r0, r4)
            int r5 = r5 - r1
            int r1 = java.lang.Math.min(r0, r5)
            int r10 = r10 - r2
            int r2 = java.lang.Math.max(r0, r10)
            int r11 = r11 - r3
            int r11 = java.lang.Math.max(r0, r11)
            int r3 = r8.getLayoutDirection()
            r7 = 1
            if (r3 != r7) goto L_0x0060
            if (r2 == 0) goto L_0x005b
            goto L_0x0068
        L_0x005b:
            int r2 = java.lang.Math.max(r6, r10)
            goto L_0x0068
        L_0x0060:
            if (r6 == 0) goto L_0x0063
            goto L_0x0067
        L_0x0063:
            int r6 = java.lang.Math.min(r4, r2)
        L_0x0067:
            r2 = r6
        L_0x0068:
            if (r1 == 0) goto L_0x006b
            goto L_0x006f
        L_0x006b:
            int r1 = java.lang.Math.min(r5, r11)
        L_0x006f:
            int[] r10 = new int[]{r2, r1}
            r11 = r10[r0]
            r10 = r10[r7]
            if (r13 == 0) goto L_0x00b6
            android.view.View r13 = r9.getFocusedChild()
            if (r13 != 0) goto L_0x0080
            goto L_0x00bb
        L_0x0080:
            int r1 = r8.getPaddingLeft()
            int r2 = r8.getPaddingTop()
            int r3 = r8.getWidth()
            int r4 = r8.getPaddingRight()
            int r3 = r3 - r4
            int r4 = r8.getHeight()
            int r5 = r8.getPaddingBottom()
            int r4 = r4 - r5
            androidx.recyclerview.widget.RecyclerView r5 = r8.mRecyclerView
            android.graphics.Rect r5 = r5.mTempRect
            r8.getDecoratedBoundsWithMargins(r13, r5)
            int r13 = r5.left
            int r13 = r13 - r11
            if (r13 >= r3) goto L_0x00bb
            int r13 = r5.right
            int r13 = r13 - r11
            if (r13 <= r1) goto L_0x00bb
            int r13 = r5.top
            int r13 = r13 - r10
            if (r13 >= r4) goto L_0x00bb
            int r13 = r5.bottom
            int r13 = r13 - r10
            if (r13 > r2) goto L_0x00b6
            goto L_0x00bb
        L_0x00b6:
            if (r11 != 0) goto L_0x00bc
            if (r10 == 0) goto L_0x00bb
            goto L_0x00bc
        L_0x00bb:
            return r0
        L_0x00bc:
            if (r12 == 0) goto L_0x00c2
            r9.scrollBy(r11, r10)
            goto L_0x00c5
        L_0x00c2:
            r9.smoothScrollBy(r11, r10)
        L_0x00c5:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.V.requestChildRectangleOnScreen(androidx.recyclerview.widget.RecyclerView, android.view.View, android.graphics.Rect, boolean, boolean):boolean");
    }

    public void setMeasuredDimension(Rect rect, int i2, int i3) {
        setMeasuredDimension(chooseSize(i2, getPaddingRight() + getPaddingLeft() + rect.width(), getMinimumWidth()), chooseSize(i3, getPaddingBottom() + getPaddingTop() + rect.height(), getMinimumHeight()));
    }

    public void attachView(View view, int i2, W w2) {
        o0 childViewHolderInt = RecyclerView.getChildViewHolderInt(view);
        if (childViewHolderInt.isRemoved()) {
            C0384k kVar = this.mRecyclerView.mViewInfoStore.f3508a;
            B0 b02 = (B0) kVar.get(childViewHolderInt);
            if (b02 == null) {
                b02 = B0.a();
                kVar.put(childViewHolderInt, b02);
            }
            b02.f3501a |= 1;
        } else {
            this.mRecyclerView.mViewInfoStore.c(childViewHolderInt);
        }
        this.mChildHelper.b(view, i2, w2, childViewHolderInt.isRemoved());
    }
}
