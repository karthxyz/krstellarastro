package androidx.recyclerview.widget;

import A.a;
import K1.C0512d;
import R.c;
import a.C0073a;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.support.v4.media.session.b;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.core.view.C0144b0;
import androidx.core.view.C0153g;
import androidx.core.view.C0155h;
import androidx.core.view.C0174s;
import androidx.core.view.C0175t;
import androidx.core.view.O;
import androidx.customview.widget.f;
import com.google.android.gms.common.api.Api;
import com.google.common.primitives.Ints;
import com.guruvashishta.brahmaved.R;
import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import p.C0384k;
import s0.g;

public class RecyclerView extends ViewGroup implements C0174s {
    static final boolean ALLOW_SIZE_IN_UNSPECIFIED_SPEC = true;
    static final boolean ALLOW_THREAD_GAP_WORK = true;
    private static final float DECELERATION_RATE = ((float) (Math.log(0.78d) / Math.log(0.9d)));
    static final int DEFAULT_ORIENTATION = 1;
    static final boolean DISPATCH_TEMP_DETACH = false;
    private static final float FLING_DESTRETCH_FACTOR = 4.0f;
    static final boolean FORCE_INVALIDATE_DISPLAY_LIST = false;
    static final long FOREVER_NS = Long.MAX_VALUE;
    public static final int HORIZONTAL = 0;
    private static final float INFLEXION = 0.35f;
    private static final int INVALID_POINTER = -1;
    public static final int INVALID_TYPE = -1;
    private static final Class<?>[] LAYOUT_MANAGER_CONSTRUCTOR_SIGNATURE;
    static final String LOW_RES_ROTARY_ENCODER_FEATURE = "android.hardware.rotaryencoder.lowres";
    static final int MAX_SCROLL_DURATION = 2000;
    private static final int[] NESTED_SCROLLING_ATTRS = {16843830};
    public static final long NO_ID = -1;
    public static final int NO_POSITION = -1;
    private static final float SCROLL_FRICTION = 0.015f;
    public static final int SCROLL_STATE_DRAGGING = 1;
    public static final int SCROLL_STATE_IDLE = 0;
    public static final int SCROLL_STATE_SETTLING = 2;
    static final String TAG = "RecyclerView";
    public static final int TOUCH_SLOP_DEFAULT = 0;
    public static final int TOUCH_SLOP_PAGING = 1;
    static final String TRACE_CREATE_VIEW_TAG = "RV CreateView";
    private static final String TRACE_HANDLE_ADAPTER_UPDATES_TAG = "RV PartialInvalidate";
    private static final String TRACE_ON_DATA_SET_CHANGE_LAYOUT_TAG = "RV FullInvalidate";
    private static final String TRACE_ON_LAYOUT_TAG = "RV OnLayout";
    static final String TRACE_PREFETCH_TAG = "RV Prefetch";
    static final String TRACE_SCROLL_TAG = "RV Scroll";
    public static final int UNDEFINED_DURATION = Integer.MIN_VALUE;
    static final boolean VERBOSE_TRACING = false;
    public static final int VERTICAL = 1;
    static boolean sDebugAssertionsEnabled = false;
    static final l0 sDefaultEdgeEffectFactory = new Object();
    static final Interpolator sQuinticInterpolator = new f(1);
    static boolean sVerboseLoggingEnabled = false;
    q0 mAccessibilityDelegate;
    private final AccessibilityManager mAccessibilityManager;
    H mAdapter;
    C0234b mAdapterHelper;
    boolean mAdapterUpdateDuringMeasure;
    private EdgeEffect mBottomGlow;
    private L mChildDrawingOrderCallback;
    C0238d mChildHelper;
    boolean mClipToPadding;
    boolean mDataSetHasChangedAfterLayout;
    C0153g mDifferentialMotionFlingController;
    private final C0155h mDifferentialMotionFlingTarget;
    boolean mDispatchItemsChangedEvent;
    private int mDispatchScrollCounter;
    private int mEatenAccessibilityChangeFlags;
    private M mEdgeEffectFactory;
    boolean mEnableFastScroller;
    boolean mFirstLayoutComplete;
    C0253s mGapWorker;
    boolean mHasFixedSize;
    private boolean mIgnoreMotionEventTillDown;
    private int mInitialTouchX;
    private int mInitialTouchY;
    private int mInterceptRequestLayoutDepth;
    private Z mInterceptingOnItemTouchListener;
    boolean mIsAttached;
    P mItemAnimator;
    private N mItemAnimatorListener;
    private Runnable mItemAnimatorRunner;
    final ArrayList<Q> mItemDecorations;
    boolean mItemsAddedOrRemoved;
    boolean mItemsChanged;
    private int mLastAutoMeasureNonExactMeasuredHeight;
    private int mLastAutoMeasureNonExactMeasuredWidth;
    private boolean mLastAutoMeasureSkippedDueToExact;
    private int mLastTouchX;
    private int mLastTouchY;
    V mLayout;
    private int mLayoutOrScrollCounter;
    boolean mLayoutSuppressed;
    boolean mLayoutWasDefered;
    private EdgeEffect mLeftGlow;
    boolean mLowResRotaryEncoderFeature;
    private final int mMaxFlingVelocity;
    private final int mMinFlingVelocity;
    private final int[] mMinMaxLayoutPositions;
    private final int[] mNestedOffsets;
    private final f0 mObserver;
    private List<X> mOnChildAttachStateListeners;
    private Y mOnFlingListener;
    private final ArrayList<Z> mOnItemTouchListeners;
    final List<o0> mPendingAccessibilityImportanceChange;
    g0 mPendingSavedState;
    private final float mPhysicalCoef;
    boolean mPostedAnimatorRunner;
    C0252q mPrefetchRegistry;
    private boolean mPreserveFocusAfterLayout;
    final C0239d0 mRecycler;
    e0 mRecyclerListener;
    final List<e0> mRecyclerListeners;
    final int[] mReusableIntPair;
    private EdgeEffect mRightGlow;
    float mScaledHorizontalScrollFactor;
    float mScaledVerticalScrollFactor;
    private C0233a0 mScrollListener;
    private List<C0233a0> mScrollListeners;
    private final int[] mScrollOffset;
    private int mScrollPointerId;
    private int mScrollState;
    private C0175t mScrollingChildHelper;
    final k0 mState;
    final Rect mTempRect;
    private final Rect mTempRect2;
    final RectF mTempRectF;
    private EdgeEffect mTopGlow;
    private int mTouchSlop;
    final Runnable mUpdateChildViewsRunnable;
    private VelocityTracker mVelocityTracker;
    final n0 mViewFlinger;
    private final C0 mViewInfoProcessCallback;
    final D0 mViewInfoStore;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v7, resolved type: java.lang.Class<?>[]} */
    /* JADX WARNING: type inference failed for: r0v4, types: [androidx.recyclerview.widget.l0, java.lang.Object] */
    /* JADX WARNING: Multi-variable type inference failed */
    static {
        /*
            r0 = 0
            r1 = 1
            r2 = 16843830(0x1010436, float:2.369658E-38)
            int[] r2 = new int[]{r2}
            NESTED_SCROLLING_ATTRS = r2
            r2 = 4605200834963974390(0x3fe8f5c28f5c28f6, double:0.78)
            double r2 = java.lang.Math.log(r2)
            r4 = 4606281698874543309(0x3feccccccccccccd, double:0.9)
            double r4 = java.lang.Math.log(r4)
            double r2 = r2 / r4
            float r2 = (float) r2
            DECELERATION_RATE = r2
            FORCE_INVALIDATE_DISPLAY_LIST = r0
            ALLOW_SIZE_IN_UNSPECIFIED_SPEC = r1
            ALLOW_THREAD_GAP_WORK = r1
            r2 = 4
            java.lang.Class[] r2 = new java.lang.Class[r2]
            java.lang.Class<android.content.Context> r3 = android.content.Context.class
            r2[r0] = r3
            java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
            r2[r1] = r0
            java.lang.Class r0 = java.lang.Integer.TYPE
            r3 = 2
            r2[r3] = r0
            r3 = 3
            r2[r3] = r0
            LAYOUT_MANAGER_CONSTRUCTOR_SIGNATURE = r2
            androidx.customview.widget.f r0 = new androidx.customview.widget.f
            r0.<init>(r1)
            sQuinticInterpolator = r0
            androidx.recyclerview.widget.l0 r0 = new androidx.recyclerview.widget.l0
            r0.<init>()
            sDefaultEdgeEffectFactory = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.<clinit>():void");
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.recyclerViewStyle);
    }

    public static int b(int i2, EdgeEffect edgeEffect, EdgeEffect edgeEffect2, int i3) {
        if (i2 > 0 && edgeEffect != null && C0512d.o(edgeEffect) != DECELERATION_RATE) {
            int round = Math.round(C0512d.B(edgeEffect, (((float) (-i2)) * FLING_DESTRETCH_FACTOR) / ((float) i3), 0.5f) * (((float) (-i3)) / FLING_DESTRETCH_FACTOR));
            if (round != i2) {
                edgeEffect.finish();
            }
            return i2 - round;
        } else if (i2 >= 0 || edgeEffect2 == null || C0512d.o(edgeEffect2) == DECELERATION_RATE) {
            return i2;
        } else {
            float f2 = (float) i3;
            float f3 = (((float) i2) * FLING_DESTRETCH_FACTOR) / f2;
            int round2 = Math.round(C0512d.B(edgeEffect2, f3, 0.5f) * (f2 / FLING_DESTRETCH_FACTOR));
            if (round2 != i2) {
                edgeEffect2.finish();
            }
            return i2 - round2;
        }
    }

    public static void clearNestedRecyclerViewIfNotNested(o0 o0Var) {
        Reference reference = o0Var.mNestedRecyclerView;
        if (reference != null) {
            Object obj = reference.get();
            while (true) {
                View view = (View) obj;
                while (true) {
                    if (view == null) {
                        o0Var.mNestedRecyclerView = null;
                        return;
                    } else if (view != o0Var.itemView) {
                        obj = view.getParent();
                        if (!(obj instanceof View)) {
                            view = null;
                        }
                    } else {
                        return;
                    }
                }
            }
        }
    }

    public static RecyclerView findNestedRecyclerView(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            RecyclerView findNestedRecyclerView = findNestedRecyclerView(viewGroup.getChildAt(i2));
            if (findNestedRecyclerView != null) {
                return findNestedRecyclerView;
            }
        }
        return null;
    }

    public static o0 getChildViewHolderInt(View view) {
        if (view == null) {
            return null;
        }
        return ((W) view.getLayoutParams()).f3560a;
    }

    public static void getDecoratedBoundsWithMarginsInt(View view, Rect rect) {
        W w2 = (W) view.getLayoutParams();
        Rect rect2 = w2.f3561b;
        rect.set((view.getLeft() - rect2.left) - w2.leftMargin, (view.getTop() - rect2.top) - w2.topMargin, view.getRight() + rect2.right + w2.rightMargin, view.getBottom() + rect2.bottom + w2.bottomMargin);
    }

    private C0175t getScrollingChildHelper() {
        if (this.mScrollingChildHelper == null) {
            this.mScrollingChildHelper = new C0175t(this);
        }
        return this.mScrollingChildHelper;
    }

    public static void setDebugAssertionsEnabled(boolean z2) {
        sDebugAssertionsEnabled = z2;
    }

    public static void setVerboseLoggingEnabled(boolean z2) {
        sVerboseLoggingEnabled = z2;
    }

    public final void a(o0 o0Var) {
        boolean z2;
        View view = o0Var.itemView;
        if (view.getParent() == this) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.mRecycler.m(getChildViewHolder(view));
        if (o0Var.isTmpDetached()) {
            this.mChildHelper.b(view, -1, view.getLayoutParams(), true);
        } else if (!z2) {
            this.mChildHelper.a(view, -1, true);
        } else {
            C0238d dVar = this.mChildHelper;
            int indexOfChild = dVar.f3583a.f3512c.indexOfChild(view);
            if (indexOfChild >= 0) {
                dVar.f3584b.h(indexOfChild);
                dVar.i(view);
                return;
            }
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    public void absorbGlows(int i2, int i3) {
        if (i2 < 0) {
            ensureLeftGlow();
            if (this.mLeftGlow.isFinished()) {
                this.mLeftGlow.onAbsorb(-i2);
            }
        } else if (i2 > 0) {
            ensureRightGlow();
            if (this.mRightGlow.isFinished()) {
                this.mRightGlow.onAbsorb(i2);
            }
        }
        if (i3 < 0) {
            ensureTopGlow();
            if (this.mTopGlow.isFinished()) {
                this.mTopGlow.onAbsorb(-i3);
            }
        } else if (i3 > 0) {
            ensureBottomGlow();
            if (this.mBottomGlow.isFinished()) {
                this.mBottomGlow.onAbsorb(i3);
            }
        }
        if (i2 != 0 || i3 != 0) {
            postInvalidateOnAnimation();
        }
    }

    public void addFocusables(ArrayList<View> arrayList, int i2, int i3) {
        V v2 = this.mLayout;
        if (v2 == null || !v2.onAddFocusables(this, arrayList, i2, i3)) {
            super.addFocusables(arrayList, i2, i3);
        }
    }

    public void addItemDecoration(Q q2) {
        addItemDecoration(q2, -1);
    }

    public void addOnChildAttachStateChangeListener(X x2) {
        if (this.mOnChildAttachStateListeners == null) {
            this.mOnChildAttachStateListeners = new ArrayList();
        }
        this.mOnChildAttachStateListeners.add(x2);
    }

    public void addOnItemTouchListener(Z z2) {
        this.mOnItemTouchListeners.add(z2);
    }

    public void addOnScrollListener(C0233a0 a0Var) {
        if (this.mScrollListeners == null) {
            this.mScrollListeners = new ArrayList();
        }
        this.mScrollListeners.add(a0Var);
    }

    public void addRecyclerListener(e0 e0Var) {
        C0073a.e("'listener' arg cannot be null.", e0Var != null);
        this.mRecyclerListeners.add(e0Var);
    }

    public void animateAppearance(o0 o0Var, O o2, O o3) {
        o0Var.setIsRecyclable(false);
        C0246k kVar = (C0246k) this.mItemAnimator;
        if (o2 != null) {
            kVar.getClass();
            int i2 = o2.f3526a;
            int i3 = o3.f3526a;
            if (!(i2 == i3 && o2.f3527b == o3.f3527b)) {
                if (!kVar.g(o0Var, i2, o2.f3527b, i3, o3.f3527b)) {
                    return;
                }
                postAnimationRunner();
            }
        }
        kVar.l(o0Var);
        o0Var.itemView.setAlpha(DECELERATION_RATE);
        kVar.f3635i.add(o0Var);
        postAnimationRunner();
    }

    public void animateDisappearance(o0 o0Var, O o2, O o3) {
        int i2;
        int i3;
        a(o0Var);
        o0Var.setIsRecyclable(false);
        C0246k kVar = (C0246k) this.mItemAnimator;
        kVar.getClass();
        int i4 = o2.f3526a;
        int i5 = o2.f3527b;
        View view = o0Var.itemView;
        if (o3 == null) {
            i2 = view.getLeft();
        } else {
            i2 = o3.f3526a;
        }
        int i6 = i2;
        if (o3 == null) {
            i3 = view.getTop();
        } else {
            i3 = o3.f3527b;
        }
        int i7 = i3;
        if (o0Var.isRemoved() || (i4 == i6 && i5 == i7)) {
            kVar.l(o0Var);
            kVar.f3634h.add(o0Var);
        } else {
            view.layout(i6, i7, view.getWidth() + i6, view.getHeight() + i7);
            if (!kVar.g(o0Var, i4, i5, i6, i7)) {
                return;
            }
        }
        postAnimationRunner();
    }

    public void assertInLayoutOrScroll(String str) {
        if (isComputingLayout()) {
            return;
        }
        if (str == null) {
            throw new IllegalStateException(a.o(this, new StringBuilder("Cannot call this method unless RecyclerView is computing a layout or scrolling")));
        }
        throw new IllegalStateException(a.o(this, s.f.b(str)));
    }

    public void assertNotInLayoutOrScroll(String str) {
        if (isComputingLayout()) {
            if (str == null) {
                throw new IllegalStateException(a.o(this, new StringBuilder("Cannot call this method while RecyclerView is computing a layout or scrolling")));
            }
            throw new IllegalStateException(str);
        } else if (this.mDispatchScrollCounter > 0) {
            Log.w(TAG, "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException(a.o(this, new StringBuilder(""))));
        }
    }

    /* JADX WARNING: type inference failed for: r5v2, types: [androidx.recyclerview.widget.O, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r4v16, types: [androidx.recyclerview.widget.O, java.lang.Object] */
    public final void c() {
        View view;
        B0 b02;
        int i2;
        int id;
        boolean z2 = true;
        this.mState.a(1);
        fillRemainingScrollValues(this.mState);
        this.mState.f3651i = false;
        startInterceptRequestLayout();
        D0 d02 = this.mViewInfoStore;
        d02.f3508a.clear();
        d02.f3509b.clear();
        onEnterLayoutOrScroll();
        j();
        o0 o0Var = null;
        if (!this.mPreserveFocusAfterLayout || !hasFocus() || this.mAdapter == null) {
            view = null;
        } else {
            view = getFocusedChild();
        }
        if (view != null) {
            o0Var = findContainingViewHolder(view);
        }
        long j2 = -1;
        if (o0Var == null) {
            k0 k0Var = this.mState;
            k0Var.f3655m = -1;
            k0Var.f3654l = -1;
            k0Var.n = -1;
        } else {
            k0 k0Var2 = this.mState;
            if (this.mAdapter.hasStableIds()) {
                j2 = o0Var.getItemId();
            }
            k0Var2.f3655m = j2;
            k0 k0Var3 = this.mState;
            if (this.mDataSetHasChangedAfterLayout) {
                i2 = -1;
            } else if (o0Var.isRemoved()) {
                i2 = o0Var.mOldPosition;
            } else {
                i2 = o0Var.getAbsoluteAdapterPosition();
            }
            k0Var3.f3654l = i2;
            k0 k0Var4 = this.mState;
            View view2 = o0Var.itemView;
            loop0:
            while (true) {
                id = view2.getId();
                while (true) {
                    if (view2.isFocused() || !(view2 instanceof ViewGroup) || !view2.hasFocus()) {
                        k0Var4.n = id;
                    } else {
                        view2 = ((ViewGroup) view2).getFocusedChild();
                        if (view2.getId() != -1) {
                        }
                    }
                }
            }
            k0Var4.n = id;
        }
        k0 k0Var5 = this.mState;
        if (!k0Var5.f3652j || !this.mItemsChanged) {
            z2 = false;
        }
        k0Var5.f3650h = z2;
        this.mItemsChanged = false;
        this.mItemsAddedOrRemoved = false;
        k0Var5.g = k0Var5.f3653k;
        k0Var5.f3648e = this.mAdapter.getItemCount();
        f(this.mMinMaxLayoutPositions);
        if (this.mState.f3652j) {
            int e2 = this.mChildHelper.e();
            for (int i3 = 0; i3 < e2; i3++) {
                o0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.d(i3));
                if (!childViewHolderInt.shouldIgnore() && (!childViewHolderInt.isInvalid() || this.mAdapter.hasStableIds())) {
                    P p2 = this.mItemAnimator;
                    P.b(childViewHolderInt);
                    childViewHolderInt.getUnmodifiedPayloads();
                    p2.getClass();
                    ? obj = new Object();
                    obj.a(childViewHolderInt);
                    C0384k kVar = this.mViewInfoStore.f3508a;
                    B0 b03 = (B0) kVar.get(childViewHolderInt);
                    if (b03 == null) {
                        b03 = B0.a();
                        kVar.put(childViewHolderInt, b03);
                    }
                    b03.f3502b = obj;
                    b03.f3501a |= 4;
                    if (this.mState.f3650h && childViewHolderInt.isUpdated() && !childViewHolderInt.isRemoved() && !childViewHolderInt.shouldIgnore() && !childViewHolderInt.isInvalid()) {
                        this.mViewInfoStore.f3509b.v(getChangedHolderKey(childViewHolderInt), childViewHolderInt);
                    }
                }
            }
        }
        if (this.mState.f3653k) {
            saveOldPositions();
            k0 k0Var6 = this.mState;
            boolean z3 = k0Var6.f3649f;
            k0Var6.f3649f = false;
            this.mLayout.onLayoutChildren(this.mRecycler, k0Var6);
            this.mState.f3649f = z3;
            for (int i4 = 0; i4 < this.mChildHelper.e(); i4++) {
                o0 childViewHolderInt2 = getChildViewHolderInt(this.mChildHelper.d(i4));
                if (!childViewHolderInt2.shouldIgnore() && ((b02 = (B0) this.mViewInfoStore.f3508a.get(childViewHolderInt2)) == null || (b02.f3501a & 4) == 0)) {
                    P.b(childViewHolderInt2);
                    boolean hasAnyOfTheFlags = childViewHolderInt2.hasAnyOfTheFlags(8192);
                    P p3 = this.mItemAnimator;
                    childViewHolderInt2.getUnmodifiedPayloads();
                    p3.getClass();
                    ? obj2 = new Object();
                    obj2.a(childViewHolderInt2);
                    if (hasAnyOfTheFlags) {
                        recordAnimationInfoIfBouncedHiddenView(childViewHolderInt2, obj2);
                    } else {
                        C0384k kVar2 = this.mViewInfoStore.f3508a;
                        B0 b04 = (B0) kVar2.get(childViewHolderInt2);
                        if (b04 == null) {
                            b04 = B0.a();
                            kVar2.put(childViewHolderInt2, b04);
                        }
                        b04.f3501a |= 2;
                        b04.f3502b = obj2;
                    }
                }
            }
        }
        clearOldPositions();
        onExitLayoutOrScroll();
        stopInterceptRequestLayout(false);
        this.mState.f3647d = 2;
    }

    public boolean canReuseUpdatedViewHolder(o0 o0Var) {
        P p2 = this.mItemAnimator;
        if (p2 != null) {
            List<Object> unmodifiedPayloads = o0Var.getUnmodifiedPayloads();
            C0246k kVar = (C0246k) p2;
            kVar.getClass();
            if (!unmodifiedPayloads.isEmpty() || !kVar.g || o0Var.isInvalid()) {
                return true;
            }
            return false;
        }
        return true;
    }

    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof W) && this.mLayout.checkLayoutParams((W) layoutParams);
    }

    public void clearOldPositions() {
        int h2 = this.mChildHelper.h();
        for (int i2 = 0; i2 < h2; i2++) {
            o0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.g(i2));
            if (!childViewHolderInt.shouldIgnore()) {
                childViewHolderInt.clearOldPosition();
            }
        }
        C0239d0 d0Var = this.mRecycler;
        ArrayList arrayList = d0Var.f3590c;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((o0) arrayList.get(i3)).clearOldPosition();
        }
        ArrayList arrayList2 = d0Var.f3588a;
        int size2 = arrayList2.size();
        for (int i4 = 0; i4 < size2; i4++) {
            ((o0) arrayList2.get(i4)).clearOldPosition();
        }
        ArrayList arrayList3 = d0Var.f3589b;
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            for (int i5 = 0; i5 < size3; i5++) {
                ((o0) d0Var.f3589b.get(i5)).clearOldPosition();
            }
        }
    }

    public void clearOnChildAttachStateChangeListeners() {
        List<X> list = this.mOnChildAttachStateListeners;
        if (list != null) {
            list.clear();
        }
    }

    public void clearOnScrollListeners() {
        List<C0233a0> list = this.mScrollListeners;
        if (list != null) {
            list.clear();
        }
    }

    public int computeHorizontalScrollExtent() {
        V v2 = this.mLayout;
        if (v2 != null && v2.canScrollHorizontally()) {
            return this.mLayout.computeHorizontalScrollExtent(this.mState);
        }
        return 0;
    }

    public int computeHorizontalScrollOffset() {
        V v2 = this.mLayout;
        if (v2 != null && v2.canScrollHorizontally()) {
            return this.mLayout.computeHorizontalScrollOffset(this.mState);
        }
        return 0;
    }

    public int computeHorizontalScrollRange() {
        V v2 = this.mLayout;
        if (v2 != null && v2.canScrollHorizontally()) {
            return this.mLayout.computeHorizontalScrollRange(this.mState);
        }
        return 0;
    }

    public int computeVerticalScrollExtent() {
        V v2 = this.mLayout;
        if (v2 != null && v2.canScrollVertically()) {
            return this.mLayout.computeVerticalScrollExtent(this.mState);
        }
        return 0;
    }

    public int computeVerticalScrollOffset() {
        V v2 = this.mLayout;
        if (v2 != null && v2.canScrollVertically()) {
            return this.mLayout.computeVerticalScrollOffset(this.mState);
        }
        return 0;
    }

    public int computeVerticalScrollRange() {
        V v2 = this.mLayout;
        if (v2 != null && v2.canScrollVertically()) {
            return this.mLayout.computeVerticalScrollRange(this.mState);
        }
        return 0;
    }

    public void considerReleasingGlowsOnScroll(int i2, int i3) {
        boolean z2;
        EdgeEffect edgeEffect = this.mLeftGlow;
        if (edgeEffect == null || edgeEffect.isFinished() || i2 <= 0) {
            z2 = false;
        } else {
            this.mLeftGlow.onRelease();
            z2 = this.mLeftGlow.isFinished();
        }
        EdgeEffect edgeEffect2 = this.mRightGlow;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i2 < 0) {
            this.mRightGlow.onRelease();
            z2 |= this.mRightGlow.isFinished();
        }
        EdgeEffect edgeEffect3 = this.mTopGlow;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i3 > 0) {
            this.mTopGlow.onRelease();
            z2 |= this.mTopGlow.isFinished();
        }
        EdgeEffect edgeEffect4 = this.mBottomGlow;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i3 < 0) {
            this.mBottomGlow.onRelease();
            z2 |= this.mBottomGlow.isFinished();
        }
        if (z2) {
            postInvalidateOnAnimation();
        }
    }

    public int consumeFlingInHorizontalStretch(int i2) {
        return b(i2, this.mLeftGlow, this.mRightGlow, getWidth());
    }

    public int consumeFlingInVerticalStretch(int i2) {
        return b(i2, this.mTopGlow, this.mBottomGlow, getHeight());
    }

    public void consumePendingUpdateOperations() {
        if (!this.mFirstLayoutComplete || this.mDataSetHasChangedAfterLayout) {
            Trace.beginSection(TRACE_ON_DATA_SET_CHANGE_LAYOUT_TAG);
            dispatchLayout();
            Trace.endSection();
        } else if (this.mAdapterHelper.g()) {
            C0234b bVar = this.mAdapterHelper;
            int i2 = bVar.f3573f;
            if ((i2 & 4) != 0 && (i2 & 11) == 0) {
                Trace.beginSection(TRACE_HANDLE_ADAPTER_UPDATES_TAG);
                startInterceptRequestLayout();
                onEnterLayoutOrScroll();
                this.mAdapterHelper.j();
                if (!this.mLayoutWasDefered) {
                    int e2 = this.mChildHelper.e();
                    int i3 = 0;
                    while (true) {
                        if (i3 < e2) {
                            o0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.d(i3));
                            if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore() && childViewHolderInt.isUpdated()) {
                                dispatchLayout();
                                break;
                            }
                            i3++;
                        } else {
                            this.mAdapterHelper.b();
                            break;
                        }
                    }
                }
                stopInterceptRequestLayout(true);
                onExitLayoutOrScroll();
            } else if (bVar.g()) {
                Trace.beginSection(TRACE_ON_DATA_SET_CHANGE_LAYOUT_TAG);
                dispatchLayout();
            } else {
                return;
            }
            Trace.endSection();
        }
    }

    public final void d() {
        startInterceptRequestLayout();
        onEnterLayoutOrScroll();
        this.mState.a(6);
        this.mAdapterHelper.c();
        this.mState.f3648e = this.mAdapter.getItemCount();
        this.mState.f3646c = 0;
        if (this.mPendingSavedState != null && this.mAdapter.canRestoreState()) {
            Parcelable parcelable = this.mPendingSavedState.f3610c;
            if (parcelable != null) {
                this.mLayout.onRestoreInstanceState(parcelable);
            }
            this.mPendingSavedState = null;
        }
        k0 k0Var = this.mState;
        k0Var.g = false;
        this.mLayout.onLayoutChildren(this.mRecycler, k0Var);
        k0 k0Var2 = this.mState;
        k0Var2.f3649f = false;
        k0Var2.f3652j = k0Var2.f3652j && this.mItemAnimator != null;
        k0Var2.f3647d = 4;
        onExitLayoutOrScroll();
        stopInterceptRequestLayout(false);
    }

    public void defaultOnMeasure(int i2, int i3) {
        int paddingRight = getPaddingRight() + getPaddingLeft();
        WeakHashMap weakHashMap = C0144b0.f2916a;
        setMeasuredDimension(V.chooseSize(i2, paddingRight, getMinimumWidth()), V.chooseSize(i3, getPaddingBottom() + getPaddingTop(), getMinimumHeight()));
    }

    public void dispatchChildAttached(View view) {
        o0 childViewHolderInt = getChildViewHolderInt(view);
        onChildAttachedToWindow(view);
        H h2 = this.mAdapter;
        if (!(h2 == null || childViewHolderInt == null)) {
            h2.onViewAttachedToWindow(childViewHolderInt);
        }
        List<X> list = this.mOnChildAttachStateListeners;
        if (list != null) {
            int size = list.size() - 1;
            while (size >= 0) {
                ((g) this.mOnChildAttachStateListeners.get(size)).getClass();
                W w2 = (W) view.getLayoutParams();
                if (w2.width == -1 && w2.height == -1) {
                    size--;
                } else {
                    throw new IllegalStateException("Pages must fill the whole ViewPager2 (use match_parent)");
                }
            }
        }
    }

    public void dispatchChildDetached(View view) {
        o0 childViewHolderInt = getChildViewHolderInt(view);
        onChildDetachedFromWindow(view);
        H h2 = this.mAdapter;
        if (!(h2 == null || childViewHolderInt == null)) {
            h2.onViewDetachedFromWindow(childViewHolderInt);
        }
        List<X> list = this.mOnChildAttachStateListeners;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.mOnChildAttachStateListeners.get(size).getClass();
            }
        }
    }

    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (super.dispatchKeyEvent(keyEvent)) {
            return true;
        }
        V layoutManager = getLayoutManager();
        int i2 = 0;
        if (layoutManager == null) {
            return false;
        }
        if (layoutManager.canScrollVertically()) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 92 || keyCode == 93) {
                int measuredHeight = getMeasuredHeight();
                if (keyCode == 93) {
                    smoothScrollBy(0, measuredHeight, (Interpolator) null, Integer.MIN_VALUE);
                } else {
                    smoothScrollBy(0, -measuredHeight, (Interpolator) null, Integer.MIN_VALUE);
                }
                return true;
            } else if (keyCode == 122 || keyCode == 123) {
                boolean isLayoutReversed = layoutManager.isLayoutReversed();
                if (keyCode != 122 ? !isLayoutReversed : isLayoutReversed) {
                    i2 = getAdapter().getItemCount();
                }
                smoothScrollToPosition(i2);
                return true;
            }
        } else if (layoutManager.canScrollHorizontally()) {
            int keyCode2 = keyEvent.getKeyCode();
            if (keyCode2 == 92 || keyCode2 == 93) {
                int measuredWidth = getMeasuredWidth();
                if (keyCode2 == 93) {
                    smoothScrollBy(measuredWidth, 0, (Interpolator) null, Integer.MIN_VALUE);
                } else {
                    smoothScrollBy(-measuredWidth, 0, (Interpolator) null, Integer.MIN_VALUE);
                }
                return true;
            } else if (keyCode2 == 122 || keyCode2 == 123) {
                boolean isLayoutReversed2 = layoutManager.isLayoutReversed();
                if (keyCode2 != 122 ? !isLayoutReversed2 : isLayoutReversed2) {
                    i2 = getAdapter().getItemCount();
                }
                smoothScrollToPosition(i2);
                return true;
            }
        }
        return false;
    }

    /* JADX WARNING: type inference failed for: r10v14, types: [androidx.recyclerview.widget.O, java.lang.Object] */
    /* JADX WARNING: Code restructure failed: missing block: B:145:0x0351, code lost:
        if (r0.mChildHelper.f3585c.contains(getFocusedChild()) == false) goto L_0x03ec;
     */
    /* JADX WARNING: Removed duplicated region for block: B:180:0x03d3  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void dispatchLayout() {
        /*
            r16 = this;
            r0 = r16
            androidx.recyclerview.widget.H r1 = r0.mAdapter
            java.lang.String r2 = "RecyclerView"
            if (r1 != 0) goto L_0x000e
            java.lang.String r1 = "No adapter attached; skipping layout"
            android.util.Log.w(r2, r1)
            return
        L_0x000e:
            androidx.recyclerview.widget.V r1 = r0.mLayout
            if (r1 != 0) goto L_0x0018
            java.lang.String r1 = "No layout manager attached; skipping layout"
            android.util.Log.e(r2, r1)
            return
        L_0x0018:
            androidx.recyclerview.widget.k0 r1 = r0.mState
            r3 = 0
            r1.f3651i = r3
            boolean r1 = r0.mLastAutoMeasureSkippedDueToExact
            r4 = 1
            if (r1 == 0) goto L_0x0034
            int r1 = r0.mLastAutoMeasureNonExactMeasuredWidth
            int r5 = r16.getWidth()
            if (r1 != r5) goto L_0x0032
            int r1 = r0.mLastAutoMeasureNonExactMeasuredHeight
            int r5 = r16.getHeight()
            if (r1 == r5) goto L_0x0034
        L_0x0032:
            r1 = r4
            goto L_0x0035
        L_0x0034:
            r1 = r3
        L_0x0035:
            r0.mLastAutoMeasureNonExactMeasuredWidth = r3
            r0.mLastAutoMeasureNonExactMeasuredHeight = r3
            r0.mLastAutoMeasureSkippedDueToExact = r3
            androidx.recyclerview.widget.k0 r5 = r0.mState
            int r5 = r5.f3647d
            if (r5 != r4) goto L_0x004d
            r16.c()
            androidx.recyclerview.widget.V r1 = r0.mLayout
            r1.setExactMeasureSpecsFrom(r0)
            r16.d()
            goto L_0x0089
        L_0x004d:
            androidx.recyclerview.widget.b r5 = r0.mAdapterHelper
            java.util.ArrayList r6 = r5.f3570c
            boolean r6 = r6.isEmpty()
            if (r6 != 0) goto L_0x0060
            java.util.ArrayList r5 = r5.f3569b
            boolean r5 = r5.isEmpty()
            if (r5 != 0) goto L_0x0060
            goto L_0x0081
        L_0x0060:
            if (r1 != 0) goto L_0x0081
            androidx.recyclerview.widget.V r1 = r0.mLayout
            int r1 = r1.getWidth()
            int r5 = r16.getWidth()
            if (r1 != r5) goto L_0x0081
            androidx.recyclerview.widget.V r1 = r0.mLayout
            int r1 = r1.getHeight()
            int r5 = r16.getHeight()
            if (r1 == r5) goto L_0x007b
            goto L_0x0081
        L_0x007b:
            androidx.recyclerview.widget.V r1 = r0.mLayout
            r1.setExactMeasureSpecsFrom(r0)
            goto L_0x0089
        L_0x0081:
            androidx.recyclerview.widget.V r1 = r0.mLayout
            r1.setExactMeasureSpecsFrom(r0)
            r16.d()
        L_0x0089:
            androidx.recyclerview.widget.k0 r1 = r0.mState
            r5 = 4
            r1.a(r5)
            r16.startInterceptRequestLayout()
            r16.onEnterLayoutOrScroll()
            androidx.recyclerview.widget.k0 r1 = r0.mState
            r1.f3647d = r4
            boolean r1 = r1.f3652j
            r6 = 0
            if (r1 == 0) goto L_0x02b5
            androidx.recyclerview.widget.d r1 = r0.mChildHelper
            int r1 = r1.e()
            int r1 = r1 - r4
        L_0x00a5:
            if (r1 < 0) goto L_0x01d4
            androidx.recyclerview.widget.d r7 = r0.mChildHelper
            android.view.View r7 = r7.d(r1)
            androidx.recyclerview.widget.o0 r7 = getChildViewHolderInt(r7)
            boolean r8 = r7.shouldIgnore()
            if (r8 == 0) goto L_0x00b9
            goto L_0x01d0
        L_0x00b9:
            long r8 = r0.getChangedHolderKey(r7)
            androidx.recyclerview.widget.P r10 = r0.mItemAnimator
            r10.getClass()
            androidx.recyclerview.widget.O r10 = new androidx.recyclerview.widget.O
            r10.<init>()
            r10.a(r7)
            androidx.recyclerview.widget.D0 r11 = r0.mViewInfoStore
            p.h r11 = r11.f3509b
            java.lang.Object r11 = r11.r(r8)
            androidx.recyclerview.widget.o0 r11 = (androidx.recyclerview.widget.o0) r11
            if (r11 == 0) goto L_0x01cb
            boolean r12 = r11.shouldIgnore()
            if (r12 != 0) goto L_0x01cb
            androidx.recyclerview.widget.D0 r12 = r0.mViewInfoStore
            p.k r12 = r12.f3508a
            java.lang.Object r12 = r12.get(r11)
            androidx.recyclerview.widget.B0 r12 = (androidx.recyclerview.widget.B0) r12
            if (r12 == 0) goto L_0x00ef
            int r12 = r12.f3501a
            r12 = r12 & r4
            if (r12 == 0) goto L_0x00ef
            r12 = r4
            goto L_0x00f0
        L_0x00ef:
            r12 = r3
        L_0x00f0:
            androidx.recyclerview.widget.D0 r13 = r0.mViewInfoStore
            p.k r13 = r13.f3508a
            java.lang.Object r13 = r13.get(r7)
            androidx.recyclerview.widget.B0 r13 = (androidx.recyclerview.widget.B0) r13
            if (r13 == 0) goto L_0x0103
            int r13 = r13.f3501a
            r13 = r13 & r4
            if (r13 == 0) goto L_0x0103
            r13 = r4
            goto L_0x0104
        L_0x0103:
            r13 = r3
        L_0x0104:
            if (r12 == 0) goto L_0x010a
            if (r11 != r7) goto L_0x010a
            goto L_0x01cb
        L_0x010a:
            androidx.recyclerview.widget.D0 r14 = r0.mViewInfoStore
            androidx.recyclerview.widget.O r14 = r14.b(r11, r5)
            androidx.recyclerview.widget.D0 r15 = r0.mViewInfoStore
            r15.a(r7, r10)
            androidx.recyclerview.widget.D0 r10 = r0.mViewInfoStore
            r15 = 8
            androidx.recyclerview.widget.O r10 = r10.b(r7, r15)
            if (r14 != 0) goto L_0x01a1
            androidx.recyclerview.widget.d r10 = r0.mChildHelper
            int r10 = r10.e()
            r12 = r3
        L_0x0126:
            if (r12 >= r10) goto L_0x0180
            androidx.recyclerview.widget.d r13 = r0.mChildHelper
            android.view.View r13 = r13.d(r12)
            androidx.recyclerview.widget.o0 r13 = getChildViewHolderInt(r13)
            if (r13 != r7) goto L_0x0135
            goto L_0x017d
        L_0x0135:
            long r14 = r0.getChangedHolderKey(r13)
            int r14 = (r14 > r8 ? 1 : (r14 == r8 ? 0 : -1))
            if (r14 != 0) goto L_0x017d
            androidx.recyclerview.widget.H r1 = r0.mAdapter
            java.lang.String r2 = " \n View Holder 2:"
            if (r1 == 0) goto L_0x0163
            boolean r1 = r1.hasStableIds()
            if (r1 == 0) goto L_0x0163
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:"
            r3.<init>(r4)
            r3.append(r13)
            r3.append(r2)
            r3.append(r7)
            java.lang.String r2 = A.a.o(r0, r3)
            r1.<init>(r2)
            throw r1
        L_0x0163:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:"
            r3.<init>(r4)
            r3.append(r13)
            r3.append(r2)
            r3.append(r7)
            java.lang.String r2 = A.a.o(r0, r3)
            r1.<init>(r2)
            throw r1
        L_0x017d:
            int r12 = r12 + 1
            goto L_0x0126
        L_0x0180:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "Problem while matching changed view holders with the newones. The pre-layout information for the change holder "
            r8.<init>(r9)
            r8.append(r11)
            java.lang.String r9 = " cannot be found but it is necessary for "
            r8.append(r9)
            r8.append(r7)
            java.lang.String r7 = r16.exceptionLabel()
            r8.append(r7)
            java.lang.String r7 = r8.toString()
            android.util.Log.e(r2, r7)
            goto L_0x01d0
        L_0x01a1:
            r11.setIsRecyclable(r3)
            if (r12 == 0) goto L_0x01a9
            r0.a(r11)
        L_0x01a9:
            if (r11 == r7) goto L_0x01bf
            if (r13 == 0) goto L_0x01b0
            r0.a(r7)
        L_0x01b0:
            r11.mShadowedHolder = r7
            r0.a(r11)
            androidx.recyclerview.widget.d0 r8 = r0.mRecycler
            r8.m(r11)
            r7.setIsRecyclable(r3)
            r7.mShadowingHolder = r11
        L_0x01bf:
            androidx.recyclerview.widget.P r8 = r0.mItemAnimator
            boolean r7 = r8.a(r11, r7, r14, r10)
            if (r7 == 0) goto L_0x01d0
            r16.postAnimationRunner()
            goto L_0x01d0
        L_0x01cb:
            androidx.recyclerview.widget.D0 r8 = r0.mViewInfoStore
            r8.a(r7, r10)
        L_0x01d0:
            int r1 = r1 + -1
            goto L_0x00a5
        L_0x01d4:
            androidx.recyclerview.widget.D0 r1 = r0.mViewInfoStore
            androidx.recyclerview.widget.C0 r2 = r0.mViewInfoProcessCallback
            p.k r1 = r1.f3508a
            int r5 = r1.f5282f
            int r5 = r5 - r4
        L_0x01dd:
            if (r5 < 0) goto L_0x02b5
            java.lang.Object r7 = r1.f(r5)
            r9 = r7
            androidx.recyclerview.widget.o0 r9 = (androidx.recyclerview.widget.o0) r9
            java.lang.Object r7 = r1.g(r5)
            androidx.recyclerview.widget.B0 r7 = (androidx.recyclerview.widget.B0) r7
            int r8 = r7.f3501a
            r10 = r8 & 3
            r11 = 3
            if (r10 != r11) goto L_0x0203
        L_0x01f3:
            r8 = r2
            androidx.recyclerview.widget.F r8 = (androidx.recyclerview.widget.F) r8
            androidx.recyclerview.widget.RecyclerView r8 = r8.f3512c
            androidx.recyclerview.widget.V r10 = r8.mLayout
            android.view.View r9 = r9.itemView
            androidx.recyclerview.widget.d0 r8 = r8.mRecycler
            r10.removeAndRecycleView(r9, r8)
            goto L_0x02a5
        L_0x0203:
            r10 = r8 & 1
            if (r10 == 0) goto L_0x021d
            androidx.recyclerview.widget.O r8 = r7.f3502b
            if (r8 != 0) goto L_0x020c
            goto L_0x01f3
        L_0x020c:
            androidx.recyclerview.widget.O r10 = r7.f3503c
            r11 = r2
            androidx.recyclerview.widget.F r11 = (androidx.recyclerview.widget.F) r11
            androidx.recyclerview.widget.RecyclerView r11 = r11.f3512c
            androidx.recyclerview.widget.d0 r12 = r11.mRecycler
            r12.m(r9)
            r11.animateDisappearance(r9, r8, r10)
            goto L_0x02a5
        L_0x021d:
            r10 = r8 & 14
            r11 = 14
            if (r10 != r11) goto L_0x0231
            androidx.recyclerview.widget.O r8 = r7.f3502b
            androidx.recyclerview.widget.O r10 = r7.f3503c
            r11 = r2
            androidx.recyclerview.widget.F r11 = (androidx.recyclerview.widget.F) r11
            androidx.recyclerview.widget.RecyclerView r11 = r11.f3512c
            r11.animateAppearance(r9, r8, r10)
            goto L_0x02a5
        L_0x0231:
            r10 = r8 & 12
            r11 = 12
            if (r10 != r11) goto L_0x0281
            androidx.recyclerview.widget.O r8 = r7.f3502b
            androidx.recyclerview.widget.O r10 = r7.f3503c
            r11 = r2
            androidx.recyclerview.widget.F r11 = (androidx.recyclerview.widget.F) r11
            r11.getClass()
            r9.setIsRecyclable(r3)
            androidx.recyclerview.widget.RecyclerView r14 = r11.f3512c
            boolean r11 = r14.mDataSetHasChangedAfterLayout
            if (r11 == 0) goto L_0x0256
            androidx.recyclerview.widget.P r11 = r14.mItemAnimator
            boolean r8 = r11.a(r9, r9, r8, r10)
            if (r8 == 0) goto L_0x02a5
            r14.postAnimationRunner()
            goto L_0x02a5
        L_0x0256:
            androidx.recyclerview.widget.P r11 = r14.mItemAnimator
            androidx.recyclerview.widget.k r11 = (androidx.recyclerview.widget.C0246k) r11
            r11.getClass()
            int r12 = r8.f3526a
            int r13 = r10.f3526a
            if (r12 != r13) goto L_0x026e
            int r15 = r8.f3527b
            int r4 = r10.f3527b
            if (r15 == r4) goto L_0x026a
            goto L_0x026e
        L_0x026a:
            r11.c(r9)
            goto L_0x02a5
        L_0x026e:
            int r4 = r8.f3527b
            int r15 = r10.f3527b
            r8 = r11
            r10 = r12
            r11 = r4
            r12 = r13
            r13 = r15
            boolean r4 = r8.g(r9, r10, r11, r12, r13)
            if (r4 == 0) goto L_0x02a5
            r14.postAnimationRunner()
            goto L_0x02a5
        L_0x0281:
            r4 = r8 & 4
            if (r4 == 0) goto L_0x0295
            androidx.recyclerview.widget.O r4 = r7.f3502b
            r8 = r2
            androidx.recyclerview.widget.F r8 = (androidx.recyclerview.widget.F) r8
            androidx.recyclerview.widget.RecyclerView r8 = r8.f3512c
            androidx.recyclerview.widget.d0 r10 = r8.mRecycler
            r10.m(r9)
            r8.animateDisappearance(r9, r4, r6)
            goto L_0x02a5
        L_0x0295:
            r4 = r8 & 8
            if (r4 == 0) goto L_0x02a5
            androidx.recyclerview.widget.O r4 = r7.f3502b
            androidx.recyclerview.widget.O r8 = r7.f3503c
            r10 = r2
            androidx.recyclerview.widget.F r10 = (androidx.recyclerview.widget.F) r10
            androidx.recyclerview.widget.RecyclerView r10 = r10.f3512c
            r10.animateAppearance(r9, r4, r8)
        L_0x02a5:
            r7.f3501a = r3
            r7.f3502b = r6
            r7.f3503c = r6
            J.d r4 = androidx.recyclerview.widget.B0.f3500d
            r4.a(r7)
            int r5 = r5 + -1
            r4 = 1
            goto L_0x01dd
        L_0x02b5:
            androidx.recyclerview.widget.V r1 = r0.mLayout
            androidx.recyclerview.widget.d0 r2 = r0.mRecycler
            r1.removeAndRecycleScrapInt(r2)
            androidx.recyclerview.widget.k0 r1 = r0.mState
            int r2 = r1.f3648e
            r1.f3645b = r2
            r0.mDataSetHasChangedAfterLayout = r3
            r0.mDispatchItemsChangedEvent = r3
            r1.f3652j = r3
            r1.f3653k = r3
            androidx.recyclerview.widget.V r1 = r0.mLayout
            r1.mRequestedSimpleAnimations = r3
            androidx.recyclerview.widget.d0 r1 = r0.mRecycler
            java.util.ArrayList r1 = r1.f3589b
            if (r1 == 0) goto L_0x02d7
            r1.clear()
        L_0x02d7:
            androidx.recyclerview.widget.V r1 = r0.mLayout
            boolean r2 = r1.mPrefetchMaxObservedInInitialPrefetch
            if (r2 == 0) goto L_0x02e6
            r1.mPrefetchMaxCountObserved = r3
            r1.mPrefetchMaxObservedInInitialPrefetch = r3
            androidx.recyclerview.widget.d0 r1 = r0.mRecycler
            r1.n()
        L_0x02e6:
            androidx.recyclerview.widget.V r1 = r0.mLayout
            androidx.recyclerview.widget.k0 r2 = r0.mState
            r1.onLayoutCompleted(r2)
            r16.onExitLayoutOrScroll()
            r0.stopInterceptRequestLayout(r3)
            androidx.recyclerview.widget.D0 r1 = r0.mViewInfoStore
            p.k r2 = r1.f3508a
            r2.clear()
            p.h r1 = r1.f3509b
            r1.clear()
            int[] r1 = r0.mMinMaxLayoutPositions
            r2 = r1[r3]
            r4 = 1
            r5 = r1[r4]
            r0.f(r1)
            int[] r1 = r0.mMinMaxLayoutPositions
            r7 = r1[r3]
            if (r7 != r2) goto L_0x0313
            r1 = r1[r4]
            if (r1 == r5) goto L_0x0316
        L_0x0313:
            r0.dispatchOnScrolled(r3, r3)
        L_0x0316:
            boolean r1 = r0.mPreserveFocusAfterLayout
            r4 = -1
            r2 = -1
            if (r1 == 0) goto L_0x03ec
            androidx.recyclerview.widget.H r1 = r0.mAdapter
            if (r1 == 0) goto L_0x03ec
            boolean r1 = r16.hasFocus()
            if (r1 == 0) goto L_0x03ec
            int r1 = r16.getDescendantFocusability()
            r7 = 393216(0x60000, float:5.51013E-40)
            if (r1 == r7) goto L_0x03ec
            int r1 = r16.getDescendantFocusability()
            r7 = 131072(0x20000, float:1.83671E-40)
            if (r1 != r7) goto L_0x033f
            boolean r1 = r16.isFocused()
            if (r1 == 0) goto L_0x033f
            goto L_0x03ec
        L_0x033f:
            boolean r1 = r16.isFocused()
            if (r1 != 0) goto L_0x0355
            android.view.View r1 = r16.getFocusedChild()
            androidx.recyclerview.widget.d r7 = r0.mChildHelper
            java.util.ArrayList r7 = r7.f3585c
            boolean r1 = r7.contains(r1)
            if (r1 != 0) goto L_0x0355
            goto L_0x03ec
        L_0x0355:
            androidx.recyclerview.widget.k0 r1 = r0.mState
            long r7 = r1.f3655m
            int r1 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r1 == 0) goto L_0x036e
            androidx.recyclerview.widget.H r1 = r0.mAdapter
            boolean r1 = r1.hasStableIds()
            if (r1 == 0) goto L_0x036e
            androidx.recyclerview.widget.k0 r1 = r0.mState
            long r7 = r1.f3655m
            androidx.recyclerview.widget.o0 r1 = r0.findViewHolderForItemId(r7)
            goto L_0x036f
        L_0x036e:
            r1 = r6
        L_0x036f:
            if (r1 == 0) goto L_0x0389
            androidx.recyclerview.widget.d r7 = r0.mChildHelper
            android.view.View r8 = r1.itemView
            java.util.ArrayList r7 = r7.f3585c
            boolean r7 = r7.contains(r8)
            if (r7 != 0) goto L_0x0389
            android.view.View r7 = r1.itemView
            boolean r7 = r7.hasFocusable()
            if (r7 != 0) goto L_0x0386
            goto L_0x0389
        L_0x0386:
            android.view.View r6 = r1.itemView
            goto L_0x03d1
        L_0x0389:
            androidx.recyclerview.widget.d r1 = r0.mChildHelper
            int r1 = r1.e()
            if (r1 <= 0) goto L_0x03d1
            androidx.recyclerview.widget.k0 r1 = r0.mState
            int r7 = r1.f3654l
            if (r7 == r2) goto L_0x0398
            r3 = r7
        L_0x0398:
            int r1 = r1.b()
            r7 = r3
        L_0x039d:
            if (r7 >= r1) goto L_0x03b4
            androidx.recyclerview.widget.o0 r8 = r0.findViewHolderForAdapterPosition(r7)
            if (r8 != 0) goto L_0x03a6
            goto L_0x03b4
        L_0x03a6:
            android.view.View r9 = r8.itemView
            boolean r9 = r9.hasFocusable()
            if (r9 == 0) goto L_0x03b1
            android.view.View r6 = r8.itemView
            goto L_0x03d1
        L_0x03b1:
            int r7 = r7 + 1
            goto L_0x039d
        L_0x03b4:
            int r1 = java.lang.Math.min(r1, r3)
            r3 = 1
            int r1 = r1 - r3
        L_0x03ba:
            if (r1 < 0) goto L_0x03d1
            androidx.recyclerview.widget.o0 r3 = r0.findViewHolderForAdapterPosition(r1)
            if (r3 != 0) goto L_0x03c3
            goto L_0x03d1
        L_0x03c3:
            android.view.View r7 = r3.itemView
            boolean r7 = r7.hasFocusable()
            if (r7 == 0) goto L_0x03ce
            android.view.View r6 = r3.itemView
            goto L_0x03d1
        L_0x03ce:
            int r1 = r1 + -1
            goto L_0x03ba
        L_0x03d1:
            if (r6 == 0) goto L_0x03ec
            androidx.recyclerview.widget.k0 r1 = r0.mState
            int r1 = r1.n
            long r7 = (long) r1
            int r3 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r3 == 0) goto L_0x03e9
            android.view.View r1 = r6.findViewById(r1)
            if (r1 == 0) goto L_0x03e9
            boolean r3 = r1.isFocusable()
            if (r3 == 0) goto L_0x03e9
            r6 = r1
        L_0x03e9:
            r6.requestFocus()
        L_0x03ec:
            androidx.recyclerview.widget.k0 r1 = r0.mState
            r1.f3655m = r4
            r1.f3654l = r2
            r1.n = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.dispatchLayout():void");
    }

    public boolean dispatchNestedFling(float f2, float f3, boolean z2) {
        return getScrollingChildHelper().a(f2, f3, z2);
    }

    public boolean dispatchNestedPreFling(float f2, float f3) {
        return getScrollingChildHelper().b(f2, f3);
    }

    public boolean dispatchNestedPreScroll(int i2, int i3, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i2, i3, iArr, iArr2, 0);
    }

    public final void dispatchNestedScroll(int i2, int i3, int i4, int i5, int[] iArr, int i6, int[] iArr2) {
        getScrollingChildHelper().e(i2, i3, i4, i5, iArr, i6, iArr2);
    }

    public void dispatchOnScrollStateChanged(int i2) {
        V v2 = this.mLayout;
        if (v2 != null) {
            v2.onScrollStateChanged(i2);
        }
        onScrollStateChanged(i2);
        C0233a0 a0Var = this.mScrollListener;
        if (a0Var != null) {
            a0Var.onScrollStateChanged(this, i2);
        }
        List<C0233a0> list = this.mScrollListeners;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.mScrollListeners.get(size).onScrollStateChanged(this, i2);
            }
        }
    }

    public void dispatchOnScrolled(int i2, int i3) {
        this.mDispatchScrollCounter++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i2, scrollY - i3);
        onScrolled(i2, i3);
        C0233a0 a0Var = this.mScrollListener;
        if (a0Var != null) {
            a0Var.onScrolled(this, i2, i3);
        }
        List<C0233a0> list = this.mScrollListeners;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.mScrollListeners.get(size).onScrolled(this, i2, i3);
            }
        }
        this.mDispatchScrollCounter--;
    }

    public void dispatchPendingImportantForAccessibilityChanges() {
        int i2;
        for (int size = this.mPendingAccessibilityImportanceChange.size() - 1; size >= 0; size--) {
            o0 o0Var = this.mPendingAccessibilityImportanceChange.get(size);
            if (o0Var.itemView.getParent() == this && !o0Var.shouldIgnore() && (i2 = o0Var.mPendingAccessibilityState) != -1) {
                o0Var.itemView.setImportantForAccessibility(i2);
                o0Var.mPendingAccessibilityState = -1;
            }
        }
        this.mPendingAccessibilityImportanceChange.clear();
    }

    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    public void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    public void dispatchSaveInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    public void draw(Canvas canvas) {
        boolean z2;
        float f2;
        float f3;
        super.draw(canvas);
        int size = this.mItemDecorations.size();
        boolean z3 = false;
        for (int i2 = 0; i2 < size; i2++) {
            this.mItemDecorations.get(i2).onDrawOver(canvas, this, this.mState);
        }
        EdgeEffect edgeEffect = this.mLeftGlow;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z2 = false;
        } else {
            int save = canvas.save();
            int paddingBottom = this.mClipToPadding ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((float) ((-getHeight()) + paddingBottom), DECELERATION_RATE);
            EdgeEffect edgeEffect2 = this.mLeftGlow;
            z2 = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(save);
        }
        EdgeEffect edgeEffect3 = this.mTopGlow;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int save2 = canvas.save();
            if (this.mClipToPadding) {
                canvas.translate((float) getPaddingLeft(), (float) getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.mTopGlow;
            z2 |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(save2);
        }
        EdgeEffect edgeEffect5 = this.mRightGlow;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int save3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.mClipToPadding ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate((float) paddingTop, (float) (-width));
            EdgeEffect edgeEffect6 = this.mRightGlow;
            z2 |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(save3);
        }
        EdgeEffect edgeEffect7 = this.mBottomGlow;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int save4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.mClipToPadding) {
                f2 = (float) (getPaddingRight() + (-getWidth()));
                f3 = (float) (getPaddingBottom() + (-getHeight()));
            } else {
                f2 = (float) (-getWidth());
                f3 = (float) (-getHeight());
            }
            canvas.translate(f2, f3);
            EdgeEffect edgeEffect8 = this.mBottomGlow;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z3 = true;
            }
            z2 |= z3;
            canvas.restoreToCount(save4);
        }
        if ((!z2 && this.mItemAnimator != null && this.mItemDecorations.size() > 0 && this.mItemAnimator.f()) || z2) {
            postInvalidateOnAnimation();
        }
    }

    public boolean drawChild(Canvas canvas, View view, long j2) {
        return super.drawChild(canvas, view, j2);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x005e, code lost:
        if (r6 == 2) goto L_0x0060;
     */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x006b A[LOOP:0: B:1:0x000c->B:21:0x006b, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0068 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean e(android.view.MotionEvent r12) {
        /*
            r11 = this;
            int r0 = r12.getAction()
            java.util.ArrayList<androidx.recyclerview.widget.Z> r1 = r11.mOnItemTouchListeners
            int r1 = r1.size()
            r2 = 0
            r3 = r2
        L_0x000c:
            if (r3 >= r1) goto L_0x006e
            java.util.ArrayList<androidx.recyclerview.widget.Z> r4 = r11.mOnItemTouchListeners
            java.lang.Object r4 = r4.get(r3)
            androidx.recyclerview.widget.Z r4 = (androidx.recyclerview.widget.Z) r4
            r5 = r4
            androidx.recyclerview.widget.p r5 = (androidx.recyclerview.widget.C0251p) r5
            int r6 = r5.f3691v
            r7 = 1
            r8 = 2
            if (r6 != r7) goto L_0x005e
            float r6 = r12.getX()
            float r9 = r12.getY()
            boolean r6 = r5.b(r6, r9)
            float r9 = r12.getX()
            float r10 = r12.getY()
            boolean r9 = r5.a(r9, r10)
            int r10 = r12.getAction()
            if (r10 != 0) goto L_0x0062
            if (r6 != 0) goto L_0x0041
            if (r9 == 0) goto L_0x0062
        L_0x0041:
            if (r9 == 0) goto L_0x004e
            r5.f3692w = r7
            float r6 = r12.getX()
            int r6 = (int) r6
            float r6 = (float) r6
            r5.f3685p = r6
            goto L_0x005a
        L_0x004e:
            if (r6 == 0) goto L_0x005a
            r5.f3692w = r8
            float r6 = r12.getY()
            int r6 = (int) r6
            float r6 = (float) r6
            r5.f3683m = r6
        L_0x005a:
            r5.d(r8)
            goto L_0x0060
        L_0x005e:
            if (r6 != r8) goto L_0x0062
        L_0x0060:
            r5 = r7
            goto L_0x0063
        L_0x0062:
            r5 = r2
        L_0x0063:
            if (r5 == 0) goto L_0x006b
            r5 = 3
            if (r0 == r5) goto L_0x006b
            r11.mInterceptingOnItemTouchListener = r4
            return r7
        L_0x006b:
            int r3 = r3 + 1
            goto L_0x000c
        L_0x006e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.e(android.view.MotionEvent):boolean");
    }

    public void ensureBottomGlow() {
        int measuredWidth;
        int measuredHeight;
        if (this.mBottomGlow == null) {
            ((l0) this.mEdgeEffectFactory).getClass();
            EdgeEffect edgeEffect = new EdgeEffect(getContext());
            this.mBottomGlow = edgeEffect;
            if (this.mClipToPadding) {
                measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
                measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
            } else {
                measuredWidth = getMeasuredWidth();
                measuredHeight = getMeasuredHeight();
            }
            edgeEffect.setSize(measuredWidth, measuredHeight);
        }
    }

    public void ensureLeftGlow() {
        int measuredHeight;
        int measuredWidth;
        if (this.mLeftGlow == null) {
            ((l0) this.mEdgeEffectFactory).getClass();
            EdgeEffect edgeEffect = new EdgeEffect(getContext());
            this.mLeftGlow = edgeEffect;
            if (this.mClipToPadding) {
                measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
                measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
            } else {
                measuredHeight = getMeasuredHeight();
                measuredWidth = getMeasuredWidth();
            }
            edgeEffect.setSize(measuredHeight, measuredWidth);
        }
    }

    public void ensureRightGlow() {
        int measuredHeight;
        int measuredWidth;
        if (this.mRightGlow == null) {
            ((l0) this.mEdgeEffectFactory).getClass();
            EdgeEffect edgeEffect = new EdgeEffect(getContext());
            this.mRightGlow = edgeEffect;
            if (this.mClipToPadding) {
                measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
                measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
            } else {
                measuredHeight = getMeasuredHeight();
                measuredWidth = getMeasuredWidth();
            }
            edgeEffect.setSize(measuredHeight, measuredWidth);
        }
    }

    public void ensureTopGlow() {
        int measuredWidth;
        int measuredHeight;
        if (this.mTopGlow == null) {
            ((l0) this.mEdgeEffectFactory).getClass();
            EdgeEffect edgeEffect = new EdgeEffect(getContext());
            this.mTopGlow = edgeEffect;
            if (this.mClipToPadding) {
                measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
                measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
            } else {
                measuredWidth = getMeasuredWidth();
                measuredHeight = getMeasuredHeight();
            }
            edgeEffect.setSize(measuredWidth, measuredHeight);
        }
    }

    public String exceptionLabel() {
        return " " + super.toString() + ", adapter:" + this.mAdapter + ", layout:" + this.mLayout + ", context:" + getContext();
    }

    public final void f(int[] iArr) {
        int e2 = this.mChildHelper.e();
        if (e2 == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i2 = Api.BaseClientBuilder.API_PRIORITY_OTHER;
        int i3 = Integer.MIN_VALUE;
        for (int i4 = 0; i4 < e2; i4++) {
            o0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.d(i4));
            if (!childViewHolderInt.shouldIgnore()) {
                int layoutPosition = childViewHolderInt.getLayoutPosition();
                if (layoutPosition < i2) {
                    i2 = layoutPosition;
                }
                if (layoutPosition > i3) {
                    i3 = layoutPosition;
                }
            }
        }
        iArr[0] = i2;
        iArr[1] = i3;
    }

    public final void fillRemainingScrollValues(k0 k0Var) {
        if (getScrollState() == 2) {
            OverScroller overScroller = this.mViewFlinger.f3663f;
            overScroller.getFinalX();
            overScroller.getCurrX();
            k0Var.getClass();
            overScroller.getFinalY();
            overScroller.getCurrY();
            return;
        }
        k0Var.getClass();
    }

    public View findChildViewUnder(float f2, float f3) {
        for (int e2 = this.mChildHelper.e() - 1; e2 >= 0; e2--) {
            View d2 = this.mChildHelper.d(e2);
            float translationX = d2.getTranslationX();
            float translationY = d2.getTranslationY();
            if (f2 >= ((float) d2.getLeft()) + translationX && f2 <= ((float) d2.getRight()) + translationX && f3 >= ((float) d2.getTop()) + translationY && f3 <= ((float) d2.getBottom()) + translationY) {
                return d2;
            }
        }
        return null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:7:0x0013 A[ORIG_RETURN, RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.view.View findContainingItemView(android.view.View r3) {
        /*
            r2 = this;
        L_0x0000:
            android.view.ViewParent r0 = r3.getParent()
            if (r0 == 0) goto L_0x0010
            if (r0 == r2) goto L_0x0010
            boolean r1 = r0 instanceof android.view.View
            if (r1 == 0) goto L_0x0010
            r3 = r0
            android.view.View r3 = (android.view.View) r3
            goto L_0x0000
        L_0x0010:
            if (r0 != r2) goto L_0x0013
            goto L_0x0014
        L_0x0013:
            r3 = 0
        L_0x0014:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.findContainingItemView(android.view.View):android.view.View");
    }

    public o0 findContainingViewHolder(View view) {
        View findContainingItemView = findContainingItemView(view);
        if (findContainingItemView == null) {
            return null;
        }
        return getChildViewHolder(findContainingItemView);
    }

    public o0 findViewHolderForAdapterPosition(int i2) {
        o0 o0Var = null;
        if (this.mDataSetHasChangedAfterLayout) {
            return null;
        }
        int h2 = this.mChildHelper.h();
        for (int i3 = 0; i3 < h2; i3++) {
            o0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.g(i3));
            if (childViewHolderInt != null && !childViewHolderInt.isRemoved() && getAdapterPositionInRecyclerView(childViewHolderInt) == i2) {
                if (!this.mChildHelper.k(childViewHolderInt.itemView)) {
                    return childViewHolderInt;
                }
                o0Var = childViewHolderInt;
            }
        }
        return o0Var;
    }

    public o0 findViewHolderForItemId(long j2) {
        H h2 = this.mAdapter;
        o0 o0Var = null;
        if (h2 != null && h2.hasStableIds()) {
            int h3 = this.mChildHelper.h();
            for (int i2 = 0; i2 < h3; i2++) {
                o0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.g(i2));
                if (childViewHolderInt != null && !childViewHolderInt.isRemoved() && childViewHolderInt.getItemId() == j2) {
                    if (!this.mChildHelper.k(childViewHolderInt.itemView)) {
                        return childViewHolderInt;
                    }
                    o0Var = childViewHolderInt;
                }
            }
        }
        return o0Var;
    }

    public o0 findViewHolderForLayoutPosition(int i2) {
        return findViewHolderForPosition(i2, false);
    }

    @Deprecated
    public o0 findViewHolderForPosition(int i2) {
        return findViewHolderForPosition(i2, false);
    }

    public boolean fling(int i2, int i3) {
        return g(i2, i3, this.mMinFlingVelocity, this.mMaxFlingVelocity);
    }

    public boolean flingNoThresholdCheck(int i2, int i3) {
        return g(i2, i3, 0, Api.BaseClientBuilder.API_PRIORITY_OTHER);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:41:0x0072, code lost:
        if (r6.findNextFocus(r0, r1, r3) == null) goto L_0x0077;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x0075, code lost:
        if (r3 != false) goto L_0x0077;
     */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0057  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0075  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0080 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0081  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.view.View focusSearch(android.view.View r18, int r19) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            androidx.recyclerview.widget.V r3 = r0.mLayout
            android.view.View r3 = r3.onInterceptFocusSearch(r1, r2)
            if (r3 == 0) goto L_0x000f
            return r3
        L_0x000f:
            androidx.recyclerview.widget.H r3 = r0.mAdapter
            r4 = 1
            r5 = 0
            if (r3 == 0) goto L_0x0025
            androidx.recyclerview.widget.V r3 = r0.mLayout
            if (r3 == 0) goto L_0x0025
            boolean r3 = r17.isComputingLayout()
            if (r3 != 0) goto L_0x0025
            boolean r3 = r0.mLayoutSuppressed
            if (r3 != 0) goto L_0x0025
            r3 = r4
            goto L_0x0026
        L_0x0025:
            r3 = r5
        L_0x0026:
            android.view.FocusFinder r6 = android.view.FocusFinder.getInstance()
            r7 = 17
            r9 = 33
            r11 = 0
            r12 = 2
            if (r3 == 0) goto L_0x0095
            if (r2 == r12) goto L_0x0036
            if (r2 != r4) goto L_0x0095
        L_0x0036:
            androidx.recyclerview.widget.V r3 = r0.mLayout
            boolean r3 = r3.canScrollVertically()
            if (r3 == 0) goto L_0x004c
            if (r2 != r12) goto L_0x0043
            r3 = 130(0x82, float:1.82E-43)
            goto L_0x0044
        L_0x0043:
            r3 = r9
        L_0x0044:
            android.view.View r3 = r6.findNextFocus(r0, r1, r3)
            if (r3 != 0) goto L_0x004c
            r3 = r4
            goto L_0x004d
        L_0x004c:
            r3 = r5
        L_0x004d:
            if (r3 != 0) goto L_0x0075
            androidx.recyclerview.widget.V r13 = r0.mLayout
            boolean r13 = r13.canScrollHorizontally()
            if (r13 == 0) goto L_0x0075
            androidx.recyclerview.widget.V r3 = r0.mLayout
            int r3 = r3.getLayoutDirection()
            if (r3 != r4) goto L_0x0061
            r3 = r4
            goto L_0x0062
        L_0x0061:
            r3 = r5
        L_0x0062:
            if (r2 != r12) goto L_0x0066
            r13 = r4
            goto L_0x0067
        L_0x0066:
            r13 = r5
        L_0x0067:
            r3 = r3 ^ r13
            if (r3 == 0) goto L_0x006d
            r3 = 66
            goto L_0x006e
        L_0x006d:
            r3 = r7
        L_0x006e:
            android.view.View r3 = r6.findNextFocus(r0, r1, r3)
            if (r3 != 0) goto L_0x0090
            goto L_0x0077
        L_0x0075:
            if (r3 == 0) goto L_0x0090
        L_0x0077:
            r17.consumePendingUpdateOperations()
            android.view.View r3 = r17.findContainingItemView(r18)
            if (r3 != 0) goto L_0x0081
            return r11
        L_0x0081:
            r17.startInterceptRequestLayout()
            androidx.recyclerview.widget.V r3 = r0.mLayout
            androidx.recyclerview.widget.d0 r13 = r0.mRecycler
            androidx.recyclerview.widget.k0 r14 = r0.mState
            r3.onFocusSearchFailed(r1, r2, r13, r14)
            r0.stopInterceptRequestLayout(r5)
        L_0x0090:
            android.view.View r3 = r6.findNextFocus(r0, r1, r2)
            goto L_0x00b9
        L_0x0095:
            android.view.View r6 = r6.findNextFocus(r0, r1, r2)
            if (r6 != 0) goto L_0x00b8
            if (r3 == 0) goto L_0x00b8
            r17.consumePendingUpdateOperations()
            android.view.View r3 = r17.findContainingItemView(r18)
            if (r3 != 0) goto L_0x00a7
            return r11
        L_0x00a7:
            r17.startInterceptRequestLayout()
            androidx.recyclerview.widget.V r3 = r0.mLayout
            androidx.recyclerview.widget.d0 r6 = r0.mRecycler
            androidx.recyclerview.widget.k0 r13 = r0.mState
            android.view.View r3 = r3.onFocusSearchFailed(r1, r2, r6, r13)
            r0.stopInterceptRequestLayout(r5)
            goto L_0x00b9
        L_0x00b8:
            r3 = r6
        L_0x00b9:
            if (r3 == 0) goto L_0x00d0
            boolean r6 = r3.hasFocusable()
            if (r6 != 0) goto L_0x00d0
            android.view.View r4 = r17.getFocusedChild()
            if (r4 != 0) goto L_0x00cc
            android.view.View r1 = super.focusSearch(r18, r19)
            return r1
        L_0x00cc:
            r0.n(r3, r11)
            return r1
        L_0x00d0:
            if (r3 == 0) goto L_0x01a0
            if (r3 == r0) goto L_0x01a0
            if (r3 != r1) goto L_0x00d8
            goto L_0x01a0
        L_0x00d8:
            android.view.View r6 = r0.findContainingItemView(r3)
            if (r6 != 0) goto L_0x00e0
            goto L_0x01a0
        L_0x00e0:
            if (r1 != 0) goto L_0x00e4
            goto L_0x01a4
        L_0x00e4:
            android.view.View r6 = r17.findContainingItemView(r18)
            if (r6 != 0) goto L_0x00ec
            goto L_0x01a4
        L_0x00ec:
            android.graphics.Rect r6 = r0.mTempRect
            int r11 = r18.getWidth()
            int r13 = r18.getHeight()
            r6.set(r5, r5, r11, r13)
            android.graphics.Rect r6 = r0.mTempRect2
            int r11 = r3.getWidth()
            int r13 = r3.getHeight()
            r6.set(r5, r5, r11, r13)
            android.graphics.Rect r6 = r0.mTempRect
            r0.offsetDescendantRectToMyCoords(r1, r6)
            android.graphics.Rect r6 = r0.mTempRect2
            r0.offsetDescendantRectToMyCoords(r3, r6)
            androidx.recyclerview.widget.V r6 = r0.mLayout
            int r6 = r6.getLayoutDirection()
            if (r6 != r4) goto L_0x011a
            r6 = -1
            goto L_0x011b
        L_0x011a:
            r6 = r4
        L_0x011b:
            android.graphics.Rect r13 = r0.mTempRect
            int r14 = r13.left
            android.graphics.Rect r15 = r0.mTempRect2
            int r5 = r15.left
            if (r14 < r5) goto L_0x0129
            int r11 = r13.right
            if (r11 > r5) goto L_0x0131
        L_0x0129:
            int r11 = r13.right
            int r10 = r15.right
            if (r11 >= r10) goto L_0x0131
            r5 = r4
            goto L_0x013e
        L_0x0131:
            int r10 = r13.right
            int r11 = r15.right
            if (r10 > r11) goto L_0x0139
            if (r14 < r11) goto L_0x013d
        L_0x0139:
            if (r14 <= r5) goto L_0x013d
            r5 = -1
            goto L_0x013e
        L_0x013d:
            r5 = 0
        L_0x013e:
            int r10 = r13.top
            int r11 = r15.top
            if (r10 < r11) goto L_0x0148
            int r14 = r13.bottom
            if (r14 > r11) goto L_0x0151
        L_0x0148:
            int r14 = r13.bottom
            int r8 = r15.bottom
            if (r14 >= r8) goto L_0x0151
            r16 = r4
            goto L_0x0160
        L_0x0151:
            int r8 = r13.bottom
            int r13 = r15.bottom
            if (r8 > r13) goto L_0x0159
            if (r10 < r13) goto L_0x015e
        L_0x0159:
            if (r10 <= r11) goto L_0x015e
            r16 = -1
            goto L_0x0160
        L_0x015e:
            r16 = 0
        L_0x0160:
            if (r2 == r4) goto L_0x0198
            if (r2 == r12) goto L_0x0190
            if (r2 == r7) goto L_0x018d
            if (r2 == r9) goto L_0x018a
            r4 = 66
            if (r2 == r4) goto L_0x0187
            r4 = 130(0x82, float:1.82E-43)
            if (r2 != r4) goto L_0x0173
            if (r16 <= 0) goto L_0x01a0
            goto L_0x01a4
        L_0x0173:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Invalid direction: "
            r3.<init>(r4)
            r3.append(r2)
            java.lang.String r2 = A.a.o(r0, r3)
            r1.<init>(r2)
            throw r1
        L_0x0187:
            if (r5 <= 0) goto L_0x01a0
            goto L_0x01a4
        L_0x018a:
            if (r16 >= 0) goto L_0x01a0
            goto L_0x01a4
        L_0x018d:
            if (r5 >= 0) goto L_0x01a0
            goto L_0x01a4
        L_0x0190:
            if (r16 > 0) goto L_0x01a4
            if (r16 != 0) goto L_0x01a0
            int r5 = r5 * r6
            if (r5 <= 0) goto L_0x01a0
            goto L_0x01a4
        L_0x0198:
            if (r16 < 0) goto L_0x01a4
            if (r16 != 0) goto L_0x01a0
            int r5 = r5 * r6
            if (r5 >= 0) goto L_0x01a0
            goto L_0x01a4
        L_0x01a0:
            android.view.View r3 = super.focusSearch(r18, r19)
        L_0x01a4:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.focusSearch(android.view.View, int):android.view.View");
    }

    /* JADX WARNING: Removed duplicated region for block: B:39:0x0079  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x00da A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x00ea  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean g(int r7, int r8, int r9, int r10) {
        /*
            r6 = this;
            androidx.recyclerview.widget.V r0 = r6.mLayout
            r1 = 0
            if (r0 != 0) goto L_0x000d
            java.lang.String r7 = "RecyclerView"
            java.lang.String r8 = "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument."
            android.util.Log.e(r7, r8)
            return r1
        L_0x000d:
            boolean r2 = r6.mLayoutSuppressed
            if (r2 == 0) goto L_0x0012
            return r1
        L_0x0012:
            boolean r0 = r0.canScrollHorizontally()
            androidx.recyclerview.widget.V r2 = r6.mLayout
            boolean r2 = r2.canScrollVertically()
            if (r0 == 0) goto L_0x0024
            int r3 = java.lang.Math.abs(r7)
            if (r3 >= r9) goto L_0x0025
        L_0x0024:
            r7 = r1
        L_0x0025:
            if (r2 == 0) goto L_0x002d
            int r3 = java.lang.Math.abs(r8)
            if (r3 >= r9) goto L_0x002e
        L_0x002d:
            r8 = r1
        L_0x002e:
            if (r7 != 0) goto L_0x0033
            if (r8 != 0) goto L_0x0033
            return r1
        L_0x0033:
            r9 = 0
            if (r7 == 0) goto L_0x0076
            android.widget.EdgeEffect r3 = r6.mLeftGlow
            if (r3 == 0) goto L_0x0058
            float r3 = K1.C0512d.o(r3)
            int r3 = (r3 > r9 ? 1 : (r3 == r9 ? 0 : -1))
            if (r3 == 0) goto L_0x0058
            android.widget.EdgeEffect r3 = r6.mLeftGlow
            int r4 = -r7
            int r5 = r6.getWidth()
            boolean r3 = r6.p(r3, r4, r5)
            if (r3 == 0) goto L_0x0055
            android.widget.EdgeEffect r7 = r6.mLeftGlow
            r7.onAbsorb(r4)
        L_0x0054:
            r7 = r1
        L_0x0055:
            r3 = r7
            r7 = r1
            goto L_0x0077
        L_0x0058:
            android.widget.EdgeEffect r3 = r6.mRightGlow
            if (r3 == 0) goto L_0x0076
            float r3 = K1.C0512d.o(r3)
            int r3 = (r3 > r9 ? 1 : (r3 == r9 ? 0 : -1))
            if (r3 == 0) goto L_0x0076
            android.widget.EdgeEffect r3 = r6.mRightGlow
            int r4 = r6.getWidth()
            boolean r3 = r6.p(r3, r7, r4)
            if (r3 == 0) goto L_0x0055
            android.widget.EdgeEffect r3 = r6.mRightGlow
            r3.onAbsorb(r7)
            goto L_0x0054
        L_0x0076:
            r3 = r1
        L_0x0077:
            if (r8 == 0) goto L_0x00b8
            android.widget.EdgeEffect r4 = r6.mTopGlow
            if (r4 == 0) goto L_0x009a
            float r4 = K1.C0512d.o(r4)
            int r4 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            if (r4 == 0) goto L_0x009a
            android.widget.EdgeEffect r9 = r6.mTopGlow
            int r4 = -r8
            int r5 = r6.getHeight()
            boolean r9 = r6.p(r9, r4, r5)
            if (r9 == 0) goto L_0x0098
            android.widget.EdgeEffect r8 = r6.mTopGlow
            r8.onAbsorb(r4)
        L_0x0097:
            r8 = r1
        L_0x0098:
            r9 = r1
            goto L_0x00ba
        L_0x009a:
            android.widget.EdgeEffect r4 = r6.mBottomGlow
            if (r4 == 0) goto L_0x00b8
            float r4 = K1.C0512d.o(r4)
            int r9 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            if (r9 == 0) goto L_0x00b8
            android.widget.EdgeEffect r9 = r6.mBottomGlow
            int r4 = r6.getHeight()
            boolean r9 = r6.p(r9, r8, r4)
            if (r9 == 0) goto L_0x0098
            android.widget.EdgeEffect r9 = r6.mBottomGlow
            r9.onAbsorb(r8)
            goto L_0x0097
        L_0x00b8:
            r9 = r8
            r8 = r1
        L_0x00ba:
            r4 = 1
            if (r3 != 0) goto L_0x00bf
            if (r8 == 0) goto L_0x00d8
        L_0x00bf:
            int r5 = -r10
            int r3 = java.lang.Math.min(r3, r10)
            int r3 = java.lang.Math.max(r5, r3)
            int r8 = java.lang.Math.min(r8, r10)
            int r8 = java.lang.Math.max(r5, r8)
            r6.q(r4)
            androidx.recyclerview.widget.n0 r5 = r6.mViewFlinger
            r5.a(r3, r8)
        L_0x00d8:
            if (r7 != 0) goto L_0x00e2
            if (r9 != 0) goto L_0x00e2
            if (r3 != 0) goto L_0x00e0
            if (r8 == 0) goto L_0x00e1
        L_0x00e0:
            r1 = r4
        L_0x00e1:
            return r1
        L_0x00e2:
            float r8 = (float) r7
            float r3 = (float) r9
            boolean r5 = r6.dispatchNestedPreFling(r8, r3)
            if (r5 != 0) goto L_0x011c
            if (r0 != 0) goto L_0x00f1
            if (r2 == 0) goto L_0x00ef
            goto L_0x00f1
        L_0x00ef:
            r0 = r1
            goto L_0x00f2
        L_0x00f1:
            r0 = r4
        L_0x00f2:
            r6.dispatchNestedFling(r8, r3, r0)
            androidx.recyclerview.widget.Y r8 = r6.mOnFlingListener
            if (r8 == 0) goto L_0x0100
            boolean r8 = r8.onFling(r7, r9)
            if (r8 == 0) goto L_0x0100
            return r4
        L_0x0100:
            if (r0 == 0) goto L_0x011c
            r6.q(r4)
            int r8 = -r10
            int r7 = java.lang.Math.min(r7, r10)
            int r7 = java.lang.Math.max(r8, r7)
            int r9 = java.lang.Math.min(r9, r10)
            int r8 = java.lang.Math.max(r8, r9)
            androidx.recyclerview.widget.n0 r9 = r6.mViewFlinger
            r9.a(r7, r8)
            return r4
        L_0x011c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.g(int, int, int, int):boolean");
    }

    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        V v2 = this.mLayout;
        if (v2 != null) {
            return v2.generateDefaultLayoutParams();
        }
        throw new IllegalStateException(a.o(this, new StringBuilder("RecyclerView has no LayoutManager")));
    }

    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        V v2 = this.mLayout;
        if (v2 != null) {
            return v2.generateLayoutParams(getContext(), attributeSet);
        }
        throw new IllegalStateException(a.o(this, new StringBuilder("RecyclerView has no LayoutManager")));
    }

    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public H getAdapter() {
        return this.mAdapter;
    }

    public int getAdapterPositionInRecyclerView(o0 o0Var) {
        if (o0Var.hasAnyOfTheFlags(524) || !o0Var.isBound()) {
            return -1;
        }
        C0234b bVar = this.mAdapterHelper;
        int i2 = o0Var.mPosition;
        ArrayList arrayList = bVar.f3569b;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            C0232a aVar = (C0232a) arrayList.get(i3);
            int i4 = aVar.f3564a;
            if (i4 != 1) {
                if (i4 == 2) {
                    int i5 = aVar.f3565b;
                    if (i5 <= i2) {
                        int i6 = aVar.f3567d;
                        if (i5 + i6 > i2) {
                            return -1;
                        }
                        i2 -= i6;
                    } else {
                        continue;
                    }
                } else if (i4 == 8) {
                    int i7 = aVar.f3565b;
                    if (i7 == i2) {
                        i2 = aVar.f3567d;
                    } else {
                        if (i7 < i2) {
                            i2--;
                        }
                        if (aVar.f3567d <= i2) {
                            i2++;
                        }
                    }
                }
            } else if (aVar.f3565b <= i2) {
                i2 += aVar.f3567d;
            }
        }
        return i2;
    }

    public int getBaseline() {
        V v2 = this.mLayout;
        return v2 != null ? v2.getBaseline() : super.getBaseline();
    }

    public long getChangedHolderKey(o0 o0Var) {
        return this.mAdapter.hasStableIds() ? o0Var.getItemId() : (long) o0Var.mPosition;
    }

    public int getChildAdapterPosition(View view) {
        o0 childViewHolderInt = getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            return childViewHolderInt.getAbsoluteAdapterPosition();
        }
        return -1;
    }

    public int getChildDrawingOrder(int i2, int i3) {
        return super.getChildDrawingOrder(i2, i3);
    }

    public long getChildItemId(View view) {
        o0 childViewHolderInt;
        H h2 = this.mAdapter;
        if (h2 == null || !h2.hasStableIds() || (childViewHolderInt = getChildViewHolderInt(view)) == null) {
            return -1;
        }
        return childViewHolderInt.getItemId();
    }

    public int getChildLayoutPosition(View view) {
        o0 childViewHolderInt = getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            return childViewHolderInt.getLayoutPosition();
        }
        return -1;
    }

    @Deprecated
    public int getChildPosition(View view) {
        return getChildAdapterPosition(view);
    }

    public o0 getChildViewHolder(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return getChildViewHolderInt(view);
        }
        throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    public boolean getClipToPadding() {
        return this.mClipToPadding;
    }

    public q0 getCompatAccessibilityDelegate() {
        return this.mAccessibilityDelegate;
    }

    public void getDecoratedBoundsWithMargins(View view, Rect rect) {
        getDecoratedBoundsWithMarginsInt(view, rect);
    }

    public M getEdgeEffectFactory() {
        return this.mEdgeEffectFactory;
    }

    public P getItemAnimator() {
        return this.mItemAnimator;
    }

    public Rect getItemDecorInsetsForChild(View view) {
        W w2 = (W) view.getLayoutParams();
        boolean z2 = w2.f3562c;
        Rect rect = w2.f3561b;
        if (!z2) {
            return rect;
        }
        if (this.mState.g && (w2.f3560a.isUpdated() || w2.f3560a.isInvalid())) {
            return rect;
        }
        rect.set(0, 0, 0, 0);
        int size = this.mItemDecorations.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.mTempRect.set(0, 0, 0, 0);
            this.mItemDecorations.get(i2).getItemOffsets(this.mTempRect, view, this, this.mState);
            int i3 = rect.left;
            Rect rect2 = this.mTempRect;
            rect.left = i3 + rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        w2.f3562c = false;
        return rect;
    }

    public Q getItemDecorationAt(int i2) {
        int itemDecorationCount = getItemDecorationCount();
        if (i2 >= 0 && i2 < itemDecorationCount) {
            return this.mItemDecorations.get(i2);
        }
        throw new IndexOutOfBoundsException(i2 + " is an invalid index for size " + itemDecorationCount);
    }

    public int getItemDecorationCount() {
        return this.mItemDecorations.size();
    }

    public V getLayoutManager() {
        return this.mLayout;
    }

    public int getMaxFlingVelocity() {
        return this.mMaxFlingVelocity;
    }

    public int getMinFlingVelocity() {
        return this.mMinFlingVelocity;
    }

    public long getNanoTime() {
        if (ALLOW_THREAD_GAP_WORK) {
            return System.nanoTime();
        }
        return 0;
    }

    public Y getOnFlingListener() {
        return this.mOnFlingListener;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.mPreserveFocusAfterLayout;
    }

    public C0237c0 getRecycledViewPool() {
        return this.mRecycler.c();
    }

    public int getScrollState() {
        return this.mScrollState;
    }

    public final void h(int i2, int i3, MotionEvent motionEvent) {
        boolean z2;
        float f2;
        float f3;
        int i4;
        int i5;
        int i6;
        V v2 = this.mLayout;
        if (v2 == null) {
            Log.e(TAG, "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else if (!this.mLayoutSuppressed) {
            int[] iArr = this.mReusableIntPair;
            int i7 = 0;
            iArr[0] = 0;
            iArr[1] = 0;
            boolean canScrollHorizontally = v2.canScrollHorizontally();
            boolean canScrollVertically = this.mLayout.canScrollVertically();
            if (canScrollVertically) {
                z2 = canScrollHorizontally | true;
            } else {
                z2 = canScrollHorizontally;
            }
            if (motionEvent == null) {
                f2 = ((float) getHeight()) / 2.0f;
            } else {
                f2 = motionEvent.getY();
            }
            if (motionEvent == null) {
                f3 = ((float) getWidth()) / 2.0f;
            } else {
                f3 = motionEvent.getX();
            }
            int l2 = i2 - l(i2, f2);
            int m2 = i3 - m(i3, f3);
            startNestedScroll(z2 ? 1 : 0, 1);
            if (canScrollHorizontally) {
                i4 = l2;
            } else {
                i4 = 0;
            }
            if (canScrollVertically) {
                i5 = m2;
            } else {
                i5 = 0;
            }
            if (dispatchNestedPreScroll(i4, i5, this.mReusableIntPair, this.mScrollOffset, 1)) {
                int[] iArr2 = this.mReusableIntPair;
                l2 -= iArr2[0];
                m2 -= iArr2[1];
            }
            if (canScrollHorizontally) {
                i6 = l2;
            } else {
                i6 = 0;
            }
            if (canScrollVertically) {
                i7 = m2;
            }
            scrollByInternal(i6, i7, motionEvent, 1);
            C0253s sVar = this.mGapWorker;
            if (!(sVar == null || (l2 == 0 && m2 == 0))) {
                sVar.a(this, l2, m2);
            }
            stopNestedScroll(1);
        }
    }

    public boolean hasFixedSize() {
        return this.mHasFixedSize;
    }

    public boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().g(0);
    }

    public boolean hasPendingAdapterUpdates() {
        return !this.mFirstLayoutComplete || this.mDataSetHasChangedAfterLayout || this.mAdapterHelper.g();
    }

    public final void i(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.mScrollPointerId) {
            int i2 = actionIndex == 0 ? 1 : 0;
            this.mScrollPointerId = motionEvent.getPointerId(i2);
            int x2 = (int) (motionEvent.getX(i2) + 0.5f);
            this.mLastTouchX = x2;
            this.mInitialTouchX = x2;
            int y2 = (int) (motionEvent.getY(i2) + 0.5f);
            this.mLastTouchY = y2;
            this.mInitialTouchY = y2;
        }
    }

    public void initAdapterManager() {
        this.mAdapterHelper = new C0234b(new F(this));
    }

    public void initFastScroller(StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2) {
        if (stateListDrawable == null || drawable == null || stateListDrawable2 == null || drawable2 == null) {
            throw new IllegalArgumentException(a.o(this, new StringBuilder("Trying to set fast scroller without both required drawables.")));
        }
        Resources resources = getContext().getResources();
        new C0251p(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(R.dimen.fastscroll_default_thickness), resources.getDimensionPixelSize(R.dimen.fastscroll_minimum_range), resources.getDimensionPixelOffset(R.dimen.fastscroll_margin));
    }

    public void invalidateGlows() {
        this.mBottomGlow = null;
        this.mTopGlow = null;
        this.mRightGlow = null;
        this.mLeftGlow = null;
    }

    public void invalidateItemDecorations() {
        if (this.mItemDecorations.size() != 0) {
            V v2 = this.mLayout;
            if (v2 != null) {
                v2.assertNotInLayoutOrScroll("Cannot invalidate item decorations during a scroll or layout");
            }
            markItemDecorInsetsDirty();
            requestLayout();
        }
    }

    public boolean isAccessibilityEnabled() {
        AccessibilityManager accessibilityManager = this.mAccessibilityManager;
        return accessibilityManager != null && accessibilityManager.isEnabled();
    }

    public boolean isAnimating() {
        P p2 = this.mItemAnimator;
        return p2 != null && p2.f();
    }

    public boolean isAttachedToWindow() {
        return this.mIsAttached;
    }

    public boolean isComputingLayout() {
        return this.mLayoutOrScrollCounter > 0;
    }

    @Deprecated
    public boolean isLayoutFrozen() {
        return isLayoutSuppressed();
    }

    public final boolean isLayoutSuppressed() {
        return this.mLayoutSuppressed;
    }

    public boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().f2972d;
    }

    public final void j() {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5 = false;
        if (this.mDataSetHasChangedAfterLayout) {
            C0234b bVar = this.mAdapterHelper;
            bVar.l(bVar.f3569b);
            bVar.l(bVar.f3570c);
            bVar.f3573f = 0;
            if (this.mDispatchItemsChangedEvent) {
                this.mLayout.onItemsChanged(this);
            }
        }
        if (this.mItemAnimator == null || !this.mLayout.supportsPredictiveItemAnimations()) {
            this.mAdapterHelper.c();
        } else {
            this.mAdapterHelper.j();
        }
        if (this.mItemsAddedOrRemoved || this.mItemsChanged) {
            z2 = true;
        } else {
            z2 = false;
        }
        k0 k0Var = this.mState;
        if (!this.mFirstLayoutComplete || this.mItemAnimator == null || ((!(z4 = this.mDataSetHasChangedAfterLayout) && !z2 && !this.mLayout.mRequestedSimpleAnimations) || (z4 && !this.mAdapter.hasStableIds()))) {
            z3 = false;
        } else {
            z3 = true;
        }
        k0Var.f3652j = z3;
        k0 k0Var2 = this.mState;
        if (k0Var2.f3652j && z2 && !this.mDataSetHasChangedAfterLayout && this.mItemAnimator != null && this.mLayout.supportsPredictiveItemAnimations()) {
            z5 = true;
        }
        k0Var2.f3653k = z5;
    }

    public void jumpToPositionForSmoothScroller(int i2) {
        if (this.mLayout != null) {
            setScrollState(2);
            this.mLayout.scrollToPosition(i2);
            awakenScrollBars();
        }
    }

    public final void k() {
        boolean z2;
        EdgeEffect edgeEffect = this.mLeftGlow;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            z2 = this.mLeftGlow.isFinished();
        } else {
            z2 = false;
        }
        EdgeEffect edgeEffect2 = this.mTopGlow;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            z2 |= this.mTopGlow.isFinished();
        }
        EdgeEffect edgeEffect3 = this.mRightGlow;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            z2 |= this.mRightGlow.isFinished();
        }
        EdgeEffect edgeEffect4 = this.mBottomGlow;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            z2 |= this.mBottomGlow.isFinished();
        }
        if (z2) {
            postInvalidateOnAnimation();
        }
    }

    public final int l(int i2, float f2) {
        float B2;
        EdgeEffect edgeEffect;
        float height = f2 / ((float) getHeight());
        float width = ((float) i2) / ((float) getWidth());
        EdgeEffect edgeEffect2 = this.mLeftGlow;
        float f3 = DECELERATION_RATE;
        if (edgeEffect2 == null || C0512d.o(edgeEffect2) == DECELERATION_RATE) {
            EdgeEffect edgeEffect3 = this.mRightGlow;
            if (!(edgeEffect3 == null || C0512d.o(edgeEffect3) == DECELERATION_RATE)) {
                if (canScrollHorizontally(1)) {
                    edgeEffect = this.mRightGlow;
                } else {
                    B2 = C0512d.B(this.mRightGlow, width, height);
                    if (C0512d.o(this.mRightGlow) == DECELERATION_RATE) {
                        this.mRightGlow.onRelease();
                    }
                    f3 = B2;
                    invalidate();
                }
            }
            return Math.round(f3 * ((float) getWidth()));
        } else if (canScrollHorizontally(-1)) {
            edgeEffect = this.mLeftGlow;
        } else {
            B2 = -C0512d.B(this.mLeftGlow, -width, 1.0f - height);
            if (C0512d.o(this.mLeftGlow) == DECELERATION_RATE) {
                this.mLeftGlow.onRelease();
            }
            f3 = B2;
            invalidate();
            return Math.round(f3 * ((float) getWidth()));
        }
        edgeEffect.onRelease();
        invalidate();
        return Math.round(f3 * ((float) getWidth()));
    }

    public final int m(int i2, float f2) {
        float B2;
        EdgeEffect edgeEffect;
        float width = f2 / ((float) getWidth());
        float height = ((float) i2) / ((float) getHeight());
        EdgeEffect edgeEffect2 = this.mTopGlow;
        float f3 = DECELERATION_RATE;
        if (edgeEffect2 == null || C0512d.o(edgeEffect2) == DECELERATION_RATE) {
            EdgeEffect edgeEffect3 = this.mBottomGlow;
            if (!(edgeEffect3 == null || C0512d.o(edgeEffect3) == DECELERATION_RATE)) {
                if (canScrollVertically(1)) {
                    edgeEffect = this.mBottomGlow;
                } else {
                    B2 = C0512d.B(this.mBottomGlow, height, 1.0f - width);
                    if (C0512d.o(this.mBottomGlow) == DECELERATION_RATE) {
                        this.mBottomGlow.onRelease();
                    }
                    f3 = B2;
                    invalidate();
                }
            }
            return Math.round(f3 * ((float) getHeight()));
        } else if (canScrollVertically(-1)) {
            edgeEffect = this.mTopGlow;
        } else {
            B2 = -C0512d.B(this.mTopGlow, -height, width);
            if (C0512d.o(this.mTopGlow) == DECELERATION_RATE) {
                this.mTopGlow.onRelease();
            }
            f3 = B2;
            invalidate();
            return Math.round(f3 * ((float) getHeight()));
        }
        edgeEffect.onRelease();
        invalidate();
        return Math.round(f3 * ((float) getHeight()));
    }

    public void markItemDecorInsetsDirty() {
        int h2 = this.mChildHelper.h();
        for (int i2 = 0; i2 < h2; i2++) {
            ((W) this.mChildHelper.g(i2).getLayoutParams()).f3562c = true;
        }
        ArrayList arrayList = this.mRecycler.f3590c;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            W w2 = (W) ((o0) arrayList.get(i3)).itemView.getLayoutParams();
            if (w2 != null) {
                w2.f3562c = true;
            }
        }
    }

    public void markKnownViewsInvalid() {
        int h2 = this.mChildHelper.h();
        for (int i2 = 0; i2 < h2; i2++) {
            o0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.g(i2));
            if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore()) {
                childViewHolderInt.addFlags(6);
            }
        }
        markItemDecorInsetsDirty();
        C0239d0 d0Var = this.mRecycler;
        ArrayList arrayList = d0Var.f3590c;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            o0 o0Var = (o0) arrayList.get(i3);
            if (o0Var != null) {
                o0Var.addFlags(6);
                o0Var.addChangePayload((Object) null);
            }
        }
        H h3 = d0Var.f3594h.mAdapter;
        if (h3 == null || !h3.hasStableIds()) {
            d0Var.g();
        }
    }

    public final void n(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        this.mTempRect.set(0, 0, view3.getWidth(), view3.getHeight());
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof W) {
            W w2 = (W) layoutParams;
            if (!w2.f3562c) {
                Rect rect = this.mTempRect;
                int i2 = rect.left;
                Rect rect2 = w2.f3561b;
                rect.left = i2 - rect2.left;
                rect.right += rect2.right;
                rect.top -= rect2.top;
                rect.bottom += rect2.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, this.mTempRect);
            offsetRectIntoDescendantCoords(view, this.mTempRect);
        }
        this.mLayout.requestChildRectangleOnScreen(this, view, this.mTempRect, !this.mFirstLayoutComplete, view2 == null);
    }

    public void nestedScrollBy(int i2, int i3) {
        h(i2, i3, (MotionEvent) null);
    }

    public final void o(H h2, boolean z2, boolean z3) {
        H h3 = this.mAdapter;
        if (h3 != null) {
            h3.unregisterAdapterDataObserver(this.mObserver);
            this.mAdapter.onDetachedFromRecyclerView(this);
        }
        if (!z2 || z3) {
            removeAndRecycleViews();
        }
        C0234b bVar = this.mAdapterHelper;
        bVar.l(bVar.f3569b);
        bVar.l(bVar.f3570c);
        int i2 = 0;
        bVar.f3573f = 0;
        H h4 = this.mAdapter;
        this.mAdapter = h2;
        if (h2 != null) {
            h2.registerAdapterDataObserver(this.mObserver);
            h2.onAttachedToRecyclerView(this);
        }
        V v2 = this.mLayout;
        if (v2 != null) {
            v2.onAdapterChanged(h4, this.mAdapter);
        }
        C0239d0 d0Var = this.mRecycler;
        H h5 = this.mAdapter;
        d0Var.f3588a.clear();
        d0Var.g();
        d0Var.f(h4, true);
        C0237c0 c3 = d0Var.c();
        if (h4 != null) {
            c3.f3581b--;
        }
        if (!z2 && c3.f3581b == 0) {
            while (true) {
                SparseArray sparseArray = c3.f3580a;
                if (i2 >= sparseArray.size()) {
                    break;
                }
                C0235b0 b0Var = (C0235b0) sparseArray.valueAt(i2);
                Iterator it = b0Var.f3574a.iterator();
                while (it.hasNext()) {
                    b.b(((o0) it.next()).itemView);
                }
                b0Var.f3574a.clear();
                i2++;
            }
        }
        if (h5 != null) {
            c3.f3581b++;
        } else {
            c3.getClass();
        }
        d0Var.e();
        this.mState.f3649f = true;
    }

    public void offsetChildrenHorizontal(int i2) {
        int e2 = this.mChildHelper.e();
        for (int i3 = 0; i3 < e2; i3++) {
            this.mChildHelper.d(i3).offsetLeftAndRight(i2);
        }
    }

    public void offsetChildrenVertical(int i2) {
        int e2 = this.mChildHelper.e();
        for (int i3 = 0; i3 < e2; i3++) {
            this.mChildHelper.d(i3).offsetTopAndBottom(i2);
        }
    }

    public void offsetPositionRecordsForInsert(int i2, int i3) {
        int h2 = this.mChildHelper.h();
        for (int i4 = 0; i4 < h2; i4++) {
            o0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.g(i4));
            if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore() && childViewHolderInt.mPosition >= i2) {
                if (sVerboseLoggingEnabled) {
                    Log.d(TAG, "offsetPositionRecordsForInsert attached child " + i4 + " holder " + childViewHolderInt + " now at position " + (childViewHolderInt.mPosition + i3));
                }
                childViewHolderInt.offsetPosition(i3, false);
                this.mState.f3649f = true;
            }
        }
        ArrayList arrayList = this.mRecycler.f3590c;
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            o0 o0Var = (o0) arrayList.get(i5);
            if (o0Var != null && o0Var.mPosition >= i2) {
                if (sVerboseLoggingEnabled) {
                    Log.d(TAG, "offsetPositionRecordsForInsert cached " + i5 + " holder " + o0Var + " now at position " + (o0Var.mPosition + i3));
                }
                o0Var.offsetPosition(i3, false);
            }
        }
        requestLayout();
    }

    public void offsetPositionRecordsForMove(int i2, int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int h2 = this.mChildHelper.h();
        int i11 = -1;
        if (i2 < i3) {
            i6 = i2;
            i5 = i3;
            i4 = -1;
        } else {
            i5 = i2;
            i6 = i3;
            i4 = 1;
        }
        for (int i12 = 0; i12 < h2; i12++) {
            o0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.g(i12));
            if (childViewHolderInt != null && (i10 = childViewHolderInt.mPosition) >= i6 && i10 <= i5) {
                if (sVerboseLoggingEnabled) {
                    Log.d(TAG, "offsetPositionRecordsForMove attached child " + i12 + " holder " + childViewHolderInt);
                }
                if (childViewHolderInt.mPosition == i2) {
                    childViewHolderInt.offsetPosition(i3 - i2, false);
                } else {
                    childViewHolderInt.offsetPosition(i4, false);
                }
                this.mState.f3649f = true;
            }
        }
        C0239d0 d0Var = this.mRecycler;
        d0Var.getClass();
        if (i2 < i3) {
            i8 = i2;
            i7 = i3;
        } else {
            i7 = i2;
            i11 = 1;
            i8 = i3;
        }
        ArrayList arrayList = d0Var.f3590c;
        int size = arrayList.size();
        for (int i13 = 0; i13 < size; i13++) {
            o0 o0Var = (o0) arrayList.get(i13);
            if (o0Var != null && (i9 = o0Var.mPosition) >= i8 && i9 <= i7) {
                if (i9 == i2) {
                    o0Var.offsetPosition(i3 - i2, false);
                } else {
                    o0Var.offsetPosition(i11, false);
                }
                if (sVerboseLoggingEnabled) {
                    Log.d(TAG, "offsetPositionRecordsForMove cached child " + i13 + " holder " + o0Var);
                }
            }
        }
        requestLayout();
    }

    public void offsetPositionRecordsForRemove(int i2, int i3, boolean z2) {
        int i4 = i2 + i3;
        int h2 = this.mChildHelper.h();
        for (int i5 = 0; i5 < h2; i5++) {
            o0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.g(i5));
            if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore()) {
                int i6 = childViewHolderInt.mPosition;
                if (i6 >= i4) {
                    if (sVerboseLoggingEnabled) {
                        Log.d(TAG, "offsetPositionRecordsForRemove attached child " + i5 + " holder " + childViewHolderInt + " now at position " + (childViewHolderInt.mPosition - i3));
                    }
                    childViewHolderInt.offsetPosition(-i3, z2);
                } else if (i6 >= i2) {
                    if (sVerboseLoggingEnabled) {
                        Log.d(TAG, "offsetPositionRecordsForRemove attached child " + i5 + " holder " + childViewHolderInt + " now REMOVED");
                    }
                    childViewHolderInt.flagRemovedAndOffsetPosition(i2 - 1, -i3, z2);
                }
                this.mState.f3649f = true;
            }
        }
        C0239d0 d0Var = this.mRecycler;
        ArrayList arrayList = d0Var.f3590c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            o0 o0Var = (o0) arrayList.get(size);
            if (o0Var != null) {
                int i7 = o0Var.mPosition;
                if (i7 >= i4) {
                    if (sVerboseLoggingEnabled) {
                        Log.d(TAG, "offsetPositionRecordsForRemove cached " + size + " holder " + o0Var + " now at position " + (o0Var.mPosition - i3));
                    }
                    o0Var.offsetPosition(-i3, z2);
                } else if (i7 >= i2) {
                    o0Var.addFlags(8);
                    d0Var.h(size);
                }
            }
        }
        requestLayout();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0052, code lost:
        if (r1 >= 30.0f) goto L_0x0057;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onAttachedToWindow() {
        /*
            r5 = this;
            super.onAttachedToWindow()
            r0 = 0
            r5.mLayoutOrScrollCounter = r0
            r1 = 1
            r5.mIsAttached = r1
            boolean r2 = r5.mFirstLayoutComplete
            if (r2 == 0) goto L_0x0014
            boolean r2 = r5.isLayoutRequested()
            if (r2 != 0) goto L_0x0014
            goto L_0x0015
        L_0x0014:
            r1 = r0
        L_0x0015:
            r5.mFirstLayoutComplete = r1
            androidx.recyclerview.widget.d0 r1 = r5.mRecycler
            r1.e()
            androidx.recyclerview.widget.V r1 = r5.mLayout
            if (r1 == 0) goto L_0x0023
            r1.dispatchAttachedToWindow(r5)
        L_0x0023:
            r5.mPostedAnimatorRunner = r0
            boolean r0 = ALLOW_THREAD_GAP_WORK
            if (r0 == 0) goto L_0x0080
            java.lang.ThreadLocal r0 = androidx.recyclerview.widget.C0253s.f3709i
            java.lang.Object r1 = r0.get()
            androidx.recyclerview.widget.s r1 = (androidx.recyclerview.widget.C0253s) r1
            r5.mGapWorker = r1
            if (r1 != 0) goto L_0x0063
            androidx.recyclerview.widget.s r1 = new androidx.recyclerview.widget.s
            r1.<init>()
            r5.mGapWorker = r1
            java.util.WeakHashMap r1 = androidx.core.view.C0144b0.f2916a
            android.view.Display r1 = r5.getDisplay()
            boolean r2 = r5.isInEditMode()
            if (r2 != 0) goto L_0x0055
            if (r1 == 0) goto L_0x0055
            float r1 = r1.getRefreshRate()
            r2 = 1106247680(0x41f00000, float:30.0)
            int r2 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r2 < 0) goto L_0x0055
            goto L_0x0057
        L_0x0055:
            r1 = 1114636288(0x42700000, float:60.0)
        L_0x0057:
            androidx.recyclerview.widget.s r2 = r5.mGapWorker
            r3 = 1315859240(0x4e6e6b28, float:1.0E9)
            float r3 = r3 / r1
            long r3 = (long) r3
            r2.f3713f = r3
            r0.set(r2)
        L_0x0063:
            androidx.recyclerview.widget.s r0 = r5.mGapWorker
            r0.getClass()
            boolean r1 = sDebugAssertionsEnabled
            java.util.ArrayList r0 = r0.f3711c
            if (r1 == 0) goto L_0x007d
            boolean r1 = r0.contains(r5)
            if (r1 != 0) goto L_0x0075
            goto L_0x007d
        L_0x0075:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "RecyclerView already present in worker list!"
            r0.<init>(r1)
            throw r0
        L_0x007d:
            r0.add(r5)
        L_0x0080:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onAttachedToWindow():void");
    }

    public void onChildAttachedToWindow(View view) {
    }

    public void onChildDetachedFromWindow(View view) {
    }

    public void onDetachedFromWindow() {
        C0253s sVar;
        super.onDetachedFromWindow();
        P p2 = this.mItemAnimator;
        if (p2 != null) {
            p2.e();
        }
        stopScroll();
        int i2 = 0;
        this.mIsAttached = false;
        V v2 = this.mLayout;
        if (v2 != null) {
            v2.dispatchDetachedFromWindow(this, this.mRecycler);
        }
        this.mPendingAccessibilityImportanceChange.clear();
        removeCallbacks(this.mItemAnimatorRunner);
        this.mViewInfoStore.getClass();
        do {
        } while (B0.f3500d.b() != null);
        C0239d0 d0Var = this.mRecycler;
        int i3 = 0;
        while (true) {
            ArrayList arrayList = d0Var.f3590c;
            if (i3 >= arrayList.size()) {
                break;
            }
            b.b(((o0) arrayList.get(i3)).itemView);
            i3++;
        }
        d0Var.f(d0Var.f3594h.mAdapter, false);
        while (i2 < getChildCount()) {
            int i4 = i2 + 1;
            View childAt = getChildAt(i2);
            if (childAt != null) {
                Q.a aVar = (Q.a) childAt.getTag(R.id.pooling_container_listener_holder_tag);
                if (aVar == null) {
                    aVar = new Q.a();
                    childAt.setTag(R.id.pooling_container_listener_holder_tag, aVar);
                }
                ArrayList arrayList2 = aVar.f1767a;
                int H2 = U0.g.H(arrayList2);
                if (-1 >= H2) {
                    i2 = i4;
                } else {
                    com.google.common.math.a.n(arrayList2.get(H2));
                    throw null;
                }
            } else {
                throw new IndexOutOfBoundsException();
            }
        }
        if (ALLOW_THREAD_GAP_WORK && (sVar = this.mGapWorker) != null) {
            boolean remove = sVar.f3711c.remove(this);
            if (!sDebugAssertionsEnabled || remove) {
                this.mGapWorker = null;
                return;
            }
            throw new IllegalStateException("RecyclerView removal failed!");
        }
    }

    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int size = this.mItemDecorations.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.mItemDecorations.get(i2).onDraw(canvas, this, this.mState);
        }
    }

    public void onEnterLayoutOrScroll() {
        this.mLayoutOrScrollCounter++;
    }

    public void onExitLayoutOrScroll() {
        onExitLayoutOrScroll(true);
    }

    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        boolean z2;
        float f2;
        int i2;
        if (this.mLayout != null && !this.mLayoutSuppressed && motionEvent.getAction() == 8) {
            int source = motionEvent.getSource() & 2;
            float f3 = DECELERATION_RATE;
            if (source != 0) {
                float f4 = this.mLayout.canScrollVertically() ? -motionEvent.getAxisValue(9) : 0.0f;
                if (this.mLayout.canScrollHorizontally()) {
                    f3 = motionEvent.getAxisValue(10);
                }
                z2 = false;
                f2 = f3;
                f3 = f4;
                i2 = 0;
            } else if ((motionEvent.getSource() & 4194304) != 0) {
                i2 = 26;
                f2 = motionEvent.getAxisValue(26);
                if (this.mLayout.canScrollVertically()) {
                    float f5 = -f2;
                    f2 = 0.0f;
                    f3 = f5;
                } else if (!this.mLayout.canScrollHorizontally()) {
                    f2 = 0.0f;
                }
                z2 = this.mLowResRotaryEncoderFeature;
            } else {
                i2 = 0;
                z2 = false;
                f2 = 0.0f;
            }
            int i3 = (int) (f3 * this.mScaledVerticalScrollFactor);
            int i4 = (int) (f2 * this.mScaledHorizontalScrollFactor);
            if (z2) {
                OverScroller overScroller = this.mViewFlinger.f3663f;
                smoothScrollBy((overScroller.getFinalX() - overScroller.getCurrX()) + i4, (overScroller.getFinalY() - overScroller.getCurrY()) + i3, (Interpolator) null, Integer.MIN_VALUE, true);
            } else {
                h(i4, i3, motionEvent);
            }
            if (i2 != 0 && !z2) {
                this.mDifferentialMotionFlingController.a(motionEvent, i2);
            }
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:48:0x00e5, code lost:
        if (r0 != false) goto L_0x00e7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x01ab, code lost:
        if (r9.mScrollState != 2) goto L_0x01ba;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r10) {
        /*
            r9 = this;
            boolean r0 = r9.mLayoutSuppressed
            r1 = 0
            if (r0 == 0) goto L_0x0006
            return r1
        L_0x0006:
            r0 = 0
            r9.mInterceptingOnItemTouchListener = r0
            boolean r0 = r9.e(r10)
            r2 = 1
            if (r0 == 0) goto L_0x0021
            android.view.VelocityTracker r10 = r9.mVelocityTracker
            if (r10 == 0) goto L_0x0017
            r10.clear()
        L_0x0017:
            r9.stopNestedScroll(r1)
            r9.k()
            r9.setScrollState(r1)
            return r2
        L_0x0021:
            androidx.recyclerview.widget.V r0 = r9.mLayout
            if (r0 != 0) goto L_0x0026
            return r1
        L_0x0026:
            boolean r0 = r0.canScrollHorizontally()
            androidx.recyclerview.widget.V r3 = r9.mLayout
            boolean r3 = r3.canScrollVertically()
            android.view.VelocityTracker r4 = r9.mVelocityTracker
            if (r4 != 0) goto L_0x003a
            android.view.VelocityTracker r4 = android.view.VelocityTracker.obtain()
            r9.mVelocityTracker = r4
        L_0x003a:
            android.view.VelocityTracker r4 = r9.mVelocityTracker
            r4.addMovement(r10)
            int r4 = r10.getActionMasked()
            int r5 = r10.getActionIndex()
            r6 = 2
            r7 = 1056964608(0x3f000000, float:0.5)
            if (r4 == 0) goto L_0x00f6
            if (r4 == r2) goto L_0x00ec
            if (r4 == r6) goto L_0x008e
            r0 = 3
            if (r4 == r0) goto L_0x007c
            r0 = 5
            if (r4 == r0) goto L_0x0060
            r0 = 6
            if (r4 == r0) goto L_0x005b
            goto L_0x01c3
        L_0x005b:
            r9.i(r10)
            goto L_0x01c3
        L_0x0060:
            int r0 = r10.getPointerId(r5)
            r9.mScrollPointerId = r0
            float r0 = r10.getX(r5)
            float r0 = r0 + r7
            int r0 = (int) r0
            r9.mLastTouchX = r0
            r9.mInitialTouchX = r0
            float r10 = r10.getY(r5)
            float r10 = r10 + r7
            int r10 = (int) r10
            r9.mLastTouchY = r10
            r9.mInitialTouchY = r10
            goto L_0x01c3
        L_0x007c:
            android.view.VelocityTracker r10 = r9.mVelocityTracker
            if (r10 == 0) goto L_0x0083
            r10.clear()
        L_0x0083:
            r9.stopNestedScroll(r1)
            r9.k()
            r9.setScrollState(r1)
            goto L_0x01c3
        L_0x008e:
            int r4 = r9.mScrollPointerId
            int r4 = r10.findPointerIndex(r4)
            if (r4 >= 0) goto L_0x00b1
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r0 = "Error processing scroll; pointer index for id "
            r10.<init>(r0)
            int r0 = r9.mScrollPointerId
            r10.append(r0)
            java.lang.String r0 = " not found. Did any MotionEvents get skipped?"
            r10.append(r0)
            java.lang.String r10 = r10.toString()
            java.lang.String r0 = "RecyclerView"
            android.util.Log.e(r0, r10)
            return r1
        L_0x00b1:
            float r5 = r10.getX(r4)
            float r5 = r5 + r7
            int r5 = (int) r5
            float r10 = r10.getY(r4)
            float r10 = r10 + r7
            int r10 = (int) r10
            int r4 = r9.mScrollState
            if (r4 == r2) goto L_0x01c3
            int r4 = r9.mInitialTouchX
            int r4 = r5 - r4
            int r6 = r9.mInitialTouchY
            int r6 = r10 - r6
            if (r0 == 0) goto L_0x00d7
            int r0 = java.lang.Math.abs(r4)
            int r4 = r9.mTouchSlop
            if (r0 <= r4) goto L_0x00d7
            r9.mLastTouchX = r5
            r0 = r2
            goto L_0x00d8
        L_0x00d7:
            r0 = r1
        L_0x00d8:
            if (r3 == 0) goto L_0x00e5
            int r3 = java.lang.Math.abs(r6)
            int r4 = r9.mTouchSlop
            if (r3 <= r4) goto L_0x00e5
            r9.mLastTouchY = r10
            goto L_0x00e7
        L_0x00e5:
            if (r0 == 0) goto L_0x01c3
        L_0x00e7:
            r9.setScrollState(r2)
            goto L_0x01c3
        L_0x00ec:
            android.view.VelocityTracker r10 = r9.mVelocityTracker
            r10.clear()
            r9.stopNestedScroll(r1)
            goto L_0x01c3
        L_0x00f6:
            boolean r0 = r9.mIgnoreMotionEventTillDown
            if (r0 == 0) goto L_0x00fc
            r9.mIgnoreMotionEventTillDown = r1
        L_0x00fc:
            int r0 = r10.getPointerId(r1)
            r9.mScrollPointerId = r0
            float r0 = r10.getX()
            float r0 = r0 + r7
            int r0 = (int) r0
            r9.mLastTouchX = r0
            r9.mInitialTouchX = r0
            float r0 = r10.getY()
            float r0 = r0 + r7
            int r0 = (int) r0
            r9.mLastTouchY = r0
            r9.mInitialTouchY = r0
            android.widget.EdgeEffect r0 = r9.mLeftGlow
            r3 = 1065353216(0x3f800000, float:1.0)
            r4 = -1
            r5 = 0
            if (r0 == 0) goto L_0x013f
            float r0 = K1.C0512d.o(r0)
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 == 0) goto L_0x013f
            boolean r0 = r9.canScrollHorizontally(r4)
            if (r0 != 0) goto L_0x013f
            android.widget.EdgeEffect r0 = r9.mLeftGlow
            float r7 = r10.getY()
            int r8 = r9.getHeight()
            float r8 = (float) r8
            float r7 = r7 / r8
            float r7 = r3 - r7
            K1.C0512d.B(r0, r5, r7)
            r0 = r2
            goto L_0x0140
        L_0x013f:
            r0 = r1
        L_0x0140:
            android.widget.EdgeEffect r7 = r9.mRightGlow
            if (r7 == 0) goto L_0x0162
            float r7 = K1.C0512d.o(r7)
            int r7 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r7 == 0) goto L_0x0162
            boolean r7 = r9.canScrollHorizontally(r2)
            if (r7 != 0) goto L_0x0162
            android.widget.EdgeEffect r0 = r9.mRightGlow
            float r7 = r10.getY()
            int r8 = r9.getHeight()
            float r8 = (float) r8
            float r7 = r7 / r8
            K1.C0512d.B(r0, r5, r7)
            r0 = r2
        L_0x0162:
            android.widget.EdgeEffect r7 = r9.mTopGlow
            if (r7 == 0) goto L_0x0184
            float r7 = K1.C0512d.o(r7)
            int r7 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r7 == 0) goto L_0x0184
            boolean r4 = r9.canScrollVertically(r4)
            if (r4 != 0) goto L_0x0184
            android.widget.EdgeEffect r0 = r9.mTopGlow
            float r4 = r10.getX()
            int r7 = r9.getWidth()
            float r7 = (float) r7
            float r4 = r4 / r7
            K1.C0512d.B(r0, r5, r4)
            r0 = r2
        L_0x0184:
            android.widget.EdgeEffect r4 = r9.mBottomGlow
            if (r4 == 0) goto L_0x01a7
            float r4 = K1.C0512d.o(r4)
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 == 0) goto L_0x01a7
            boolean r4 = r9.canScrollVertically(r2)
            if (r4 != 0) goto L_0x01a7
            android.widget.EdgeEffect r0 = r9.mBottomGlow
            float r10 = r10.getX()
            int r4 = r9.getWidth()
            float r4 = (float) r4
            float r10 = r10 / r4
            float r3 = r3 - r10
            K1.C0512d.B(r0, r5, r3)
            goto L_0x01ad
        L_0x01a7:
            if (r0 != 0) goto L_0x01ad
            int r10 = r9.mScrollState
            if (r10 != r6) goto L_0x01ba
        L_0x01ad:
            android.view.ViewParent r10 = r9.getParent()
            r10.requestDisallowInterceptTouchEvent(r2)
            r9.setScrollState(r2)
            r9.stopNestedScroll(r2)
        L_0x01ba:
            int[] r10 = r9.mNestedOffsets
            r10[r2] = r1
            r10[r1] = r1
            r9.q(r1)
        L_0x01c3:
            int r10 = r9.mScrollState
            if (r10 != r2) goto L_0x01c8
            r1 = r2
        L_0x01c8:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    public void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        Trace.beginSection(TRACE_ON_LAYOUT_TAG);
        dispatchLayout();
        Trace.endSection();
        this.mFirstLayoutComplete = true;
    }

    public void onMeasure(int i2, int i3) {
        V v2 = this.mLayout;
        if (v2 == null) {
            defaultOnMeasure(i2, i3);
            return;
        }
        boolean z2 = false;
        if (v2.isAutoMeasureEnabled()) {
            int mode = View.MeasureSpec.getMode(i2);
            int mode2 = View.MeasureSpec.getMode(i3);
            this.mLayout.onMeasure(this.mRecycler, this.mState, i2, i3);
            if (mode == 1073741824 && mode2 == 1073741824) {
                z2 = true;
            }
            this.mLastAutoMeasureSkippedDueToExact = z2;
            if (!z2 && this.mAdapter != null) {
                if (this.mState.f3647d == 1) {
                    c();
                }
                this.mLayout.setMeasureSpecs(i2, i3);
                this.mState.f3651i = true;
                d();
                this.mLayout.setMeasuredDimensionFromChildren(i2, i3);
                if (this.mLayout.shouldMeasureTwice()) {
                    this.mLayout.setMeasureSpecs(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), Ints.MAX_POWER_OF_TWO), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), Ints.MAX_POWER_OF_TWO));
                    this.mState.f3651i = true;
                    d();
                    this.mLayout.setMeasuredDimensionFromChildren(i2, i3);
                }
                this.mLastAutoMeasureNonExactMeasuredWidth = getMeasuredWidth();
                this.mLastAutoMeasureNonExactMeasuredHeight = getMeasuredHeight();
            }
        } else if (this.mHasFixedSize) {
            this.mLayout.onMeasure(this.mRecycler, this.mState, i2, i3);
        } else {
            if (this.mAdapterUpdateDuringMeasure) {
                startInterceptRequestLayout();
                onEnterLayoutOrScroll();
                j();
                onExitLayoutOrScroll();
                k0 k0Var = this.mState;
                if (k0Var.f3653k) {
                    k0Var.g = true;
                } else {
                    this.mAdapterHelper.c();
                    this.mState.g = false;
                }
                this.mAdapterUpdateDuringMeasure = false;
                stopInterceptRequestLayout(false);
            } else if (this.mState.f3653k) {
                setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
                return;
            }
            H h2 = this.mAdapter;
            if (h2 != null) {
                this.mState.f3648e = h2.getItemCount();
            } else {
                this.mState.f3648e = 0;
            }
            startInterceptRequestLayout();
            this.mLayout.onMeasure(this.mRecycler, this.mState, i2, i3);
            stopInterceptRequestLayout(false);
            this.mState.g = false;
        }
    }

    public boolean onRequestFocusInDescendants(int i2, Rect rect) {
        if (isComputingLayout()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i2, rect);
    }

    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof g0)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        g0 g0Var = (g0) parcelable;
        this.mPendingSavedState = g0Var;
        super.onRestoreInstanceState(g0Var.getSuperState());
        requestLayout();
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [android.os.Parcelable, R.c, androidx.recyclerview.widget.g0] */
    public Parcelable onSaveInstanceState() {
        Parcelable parcelable;
        ? cVar = new c(super.onSaveInstanceState());
        g0 g0Var = this.mPendingSavedState;
        if (g0Var != null) {
            cVar.f3610c = g0Var.f3610c;
        } else {
            V v2 = this.mLayout;
            if (v2 != null) {
                parcelable = v2.onSaveInstanceState();
            } else {
                parcelable = null;
            }
            cVar.f3610c = parcelable;
        }
        return cVar;
    }

    public void onScrollStateChanged(int i2) {
    }

    public void onScrolled(int i2, int i3) {
    }

    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        if (i2 != i4 || i3 != i5) {
            invalidateGlows();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:49:0x00f4  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0108  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean onTouchEvent(android.view.MotionEvent r18) {
        /*
            r17 = this;
            r6 = r17
            r7 = r18
            boolean r0 = r6.mLayoutSuppressed
            r8 = 0
            if (r0 != 0) goto L_0x031a
            boolean r0 = r6.mIgnoreMotionEventTillDown
            if (r0 == 0) goto L_0x000f
            goto L_0x031a
        L_0x000f:
            androidx.recyclerview.widget.Z r0 = r6.mInterceptingOnItemTouchListener
            r1 = 3
            r2 = 2
            r3 = 0
            r9 = 1
            if (r0 != 0) goto L_0x0204
            int r0 = r18.getAction()
            if (r0 != 0) goto L_0x001e
            goto L_0x0026
        L_0x001e:
            boolean r0 = r17.e(r18)
            if (r0 == 0) goto L_0x0026
            goto L_0x0309
        L_0x0026:
            androidx.recyclerview.widget.V r0 = r6.mLayout
            if (r0 != 0) goto L_0x002b
            return r8
        L_0x002b:
            boolean r10 = r0.canScrollHorizontally()
            androidx.recyclerview.widget.V r0 = r6.mLayout
            boolean r11 = r0.canScrollVertically()
            android.view.VelocityTracker r0 = r6.mVelocityTracker
            if (r0 != 0) goto L_0x003f
            android.view.VelocityTracker r0 = android.view.VelocityTracker.obtain()
            r6.mVelocityTracker = r0
        L_0x003f:
            int r0 = r18.getActionMasked()
            int r4 = r18.getActionIndex()
            if (r0 != 0) goto L_0x004f
            int[] r5 = r6.mNestedOffsets
            r5[r9] = r8
            r5[r8] = r8
        L_0x004f:
            android.view.MotionEvent r12 = android.view.MotionEvent.obtain(r18)
            int[] r5 = r6.mNestedOffsets
            r13 = r5[r8]
            float r13 = (float) r13
            r5 = r5[r9]
            float r5 = (float) r5
            r12.offsetLocation(r13, r5)
            r5 = 1056964608(0x3f000000, float:0.5)
            if (r0 == 0) goto L_0x01de
            if (r0 == r9) goto L_0x0194
            if (r0 == r2) goto L_0x00a3
            if (r0 == r1) goto L_0x0091
            r1 = 5
            if (r0 == r1) goto L_0x0075
            r1 = 6
            if (r0 == r1) goto L_0x0070
            goto L_0x01fb
        L_0x0070:
            r17.i(r18)
            goto L_0x01fb
        L_0x0075:
            int r0 = r7.getPointerId(r4)
            r6.mScrollPointerId = r0
            float r0 = r7.getX(r4)
            float r0 = r0 + r5
            int r0 = (int) r0
            r6.mLastTouchX = r0
            r6.mInitialTouchX = r0
            float r0 = r7.getY(r4)
            float r0 = r0 + r5
            int r0 = (int) r0
            r6.mLastTouchY = r0
            r6.mInitialTouchY = r0
            goto L_0x01fb
        L_0x0091:
            android.view.VelocityTracker r0 = r6.mVelocityTracker
            if (r0 == 0) goto L_0x0098
            r0.clear()
        L_0x0098:
            r6.stopNestedScroll(r8)
            r17.k()
            r6.setScrollState(r8)
            goto L_0x01fb
        L_0x00a3:
            int r0 = r6.mScrollPointerId
            int r0 = r7.findPointerIndex(r0)
            if (r0 >= 0) goto L_0x00c6
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Error processing scroll; pointer index for id "
            r0.<init>(r1)
            int r1 = r6.mScrollPointerId
            r0.append(r1)
            java.lang.String r1 = " not found. Did any MotionEvents get skipped?"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "RecyclerView"
            android.util.Log.e(r1, r0)
            return r8
        L_0x00c6:
            float r1 = r7.getX(r0)
            float r1 = r1 + r5
            int r13 = (int) r1
            float r0 = r7.getY(r0)
            float r0 = r0 + r5
            int r14 = (int) r0
            int r0 = r6.mLastTouchX
            int r0 = r0 - r13
            int r1 = r6.mLastTouchY
            int r1 = r1 - r14
            int r2 = r6.mScrollState
            if (r2 == r9) goto L_0x010b
            if (r10 == 0) goto L_0x00f1
            int r2 = r6.mTouchSlop
            if (r0 <= 0) goto L_0x00e8
            int r0 = r0 - r2
            int r0 = java.lang.Math.max(r8, r0)
            goto L_0x00ed
        L_0x00e8:
            int r0 = r0 + r2
            int r0 = java.lang.Math.min(r8, r0)
        L_0x00ed:
            if (r0 == 0) goto L_0x00f1
            r2 = r9
            goto L_0x00f2
        L_0x00f1:
            r2 = r8
        L_0x00f2:
            if (r11 == 0) goto L_0x0106
            int r3 = r6.mTouchSlop
            if (r1 <= 0) goto L_0x00fe
            int r1 = r1 - r3
            int r1 = java.lang.Math.max(r8, r1)
            goto L_0x0103
        L_0x00fe:
            int r1 = r1 + r3
            int r1 = java.lang.Math.min(r8, r1)
        L_0x0103:
            if (r1 == 0) goto L_0x0106
            r2 = r9
        L_0x0106:
            if (r2 == 0) goto L_0x010b
            r6.setScrollState(r9)
        L_0x010b:
            int r2 = r6.mScrollState
            if (r2 != r9) goto L_0x01fb
            int[] r2 = r6.mReusableIntPair
            r2[r8] = r8
            r2[r9] = r8
            float r2 = r18.getY()
            int r2 = r6.l(r0, r2)
            int r15 = r0 - r2
            float r0 = r18.getX()
            int r0 = r6.m(r1, r0)
            int r16 = r1 - r0
            if (r10 == 0) goto L_0x012d
            r1 = r15
            goto L_0x012e
        L_0x012d:
            r1 = r8
        L_0x012e:
            if (r11 == 0) goto L_0x0133
            r2 = r16
            goto L_0x0134
        L_0x0133:
            r2 = r8
        L_0x0134:
            int[] r3 = r6.mReusableIntPair
            int[] r4 = r6.mScrollOffset
            r5 = 0
            r0 = r17
            boolean r0 = r0.dispatchNestedPreScroll(r1, r2, r3, r4, r5)
            if (r0 == 0) goto L_0x0163
            int[] r0 = r6.mReusableIntPair
            r1 = r0[r8]
            int r15 = r15 - r1
            r0 = r0[r9]
            int r16 = r16 - r0
            int[] r0 = r6.mNestedOffsets
            r1 = r0[r8]
            int[] r2 = r6.mScrollOffset
            r3 = r2[r8]
            int r1 = r1 + r3
            r0[r8] = r1
            r1 = r0[r9]
            r2 = r2[r9]
            int r1 = r1 + r2
            r0[r9] = r1
            android.view.ViewParent r0 = r17.getParent()
            r0.requestDisallowInterceptTouchEvent(r9)
        L_0x0163:
            r0 = r16
            int[] r1 = r6.mScrollOffset
            r2 = r1[r8]
            int r13 = r13 - r2
            r6.mLastTouchX = r13
            r1 = r1[r9]
            int r14 = r14 - r1
            r6.mLastTouchY = r14
            if (r10 == 0) goto L_0x0175
            r1 = r15
            goto L_0x0176
        L_0x0175:
            r1 = r8
        L_0x0176:
            if (r11 == 0) goto L_0x017a
            r2 = r0
            goto L_0x017b
        L_0x017a:
            r2 = r8
        L_0x017b:
            boolean r1 = r6.scrollByInternal(r1, r2, r7, r8)
            if (r1 == 0) goto L_0x0188
            android.view.ViewParent r1 = r17.getParent()
            r1.requestDisallowInterceptTouchEvent(r9)
        L_0x0188:
            androidx.recyclerview.widget.s r1 = r6.mGapWorker
            if (r1 == 0) goto L_0x01fb
            if (r15 != 0) goto L_0x0190
            if (r0 == 0) goto L_0x01fb
        L_0x0190:
            r1.a(r6, r15, r0)
            goto L_0x01fb
        L_0x0194:
            android.view.VelocityTracker r0 = r6.mVelocityTracker
            r0.addMovement(r12)
            android.view.VelocityTracker r0 = r6.mVelocityTracker
            int r1 = r6.mMaxFlingVelocity
            float r1 = (float) r1
            r2 = 1000(0x3e8, float:1.401E-42)
            r0.computeCurrentVelocity(r2, r1)
            if (r10 == 0) goto L_0x01af
            android.view.VelocityTracker r0 = r6.mVelocityTracker
            int r1 = r6.mScrollPointerId
            float r0 = r0.getXVelocity(r1)
            float r0 = -r0
            goto L_0x01b0
        L_0x01af:
            r0 = r3
        L_0x01b0:
            if (r11 == 0) goto L_0x01bc
            android.view.VelocityTracker r1 = r6.mVelocityTracker
            int r2 = r6.mScrollPointerId
            float r1 = r1.getYVelocity(r2)
            float r1 = -r1
            goto L_0x01bd
        L_0x01bc:
            r1 = r3
        L_0x01bd:
            int r2 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r2 != 0) goto L_0x01c5
            int r2 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r2 == 0) goto L_0x01cd
        L_0x01c5:
            int r0 = (int) r0
            int r1 = (int) r1
            boolean r0 = r6.fling(r0, r1)
            if (r0 != 0) goto L_0x01d0
        L_0x01cd:
            r6.setScrollState(r8)
        L_0x01d0:
            android.view.VelocityTracker r0 = r6.mVelocityTracker
            if (r0 == 0) goto L_0x01d7
            r0.clear()
        L_0x01d7:
            r6.stopNestedScroll(r8)
            r17.k()
            goto L_0x0200
        L_0x01de:
            int r0 = r7.getPointerId(r8)
            r6.mScrollPointerId = r0
            float r0 = r18.getX()
            float r0 = r0 + r5
            int r0 = (int) r0
            r6.mLastTouchX = r0
            r6.mInitialTouchX = r0
            float r0 = r18.getY()
            float r0 = r0 + r5
            int r0 = (int) r0
            r6.mLastTouchY = r0
            r6.mInitialTouchY = r0
            r6.q(r8)
        L_0x01fb:
            android.view.VelocityTracker r0 = r6.mVelocityTracker
            r0.addMovement(r12)
        L_0x0200:
            r12.recycle()
            return r9
        L_0x0204:
            androidx.recyclerview.widget.p r0 = (androidx.recyclerview.widget.C0251p) r0
            int r4 = r0.f3691v
            if (r4 != 0) goto L_0x020c
            goto L_0x02fe
        L_0x020c:
            int r4 = r18.getAction()
            if (r4 != 0) goto L_0x024c
            float r3 = r18.getX()
            float r4 = r18.getY()
            boolean r3 = r0.b(r3, r4)
            float r4 = r18.getX()
            float r5 = r18.getY()
            boolean r4 = r0.a(r4, r5)
            if (r3 != 0) goto L_0x022e
            if (r4 == 0) goto L_0x02fe
        L_0x022e:
            if (r4 == 0) goto L_0x023b
            r0.f3692w = r9
            float r3 = r18.getX()
            int r3 = (int) r3
            float r3 = (float) r3
            r0.f3685p = r3
            goto L_0x0247
        L_0x023b:
            if (r3 == 0) goto L_0x0247
            r0.f3692w = r2
            float r3 = r18.getY()
            int r3 = (int) r3
            float r3 = (float) r3
            r0.f3683m = r3
        L_0x0247:
            r0.d(r2)
            goto L_0x02fe
        L_0x024c:
            int r4 = r18.getAction()
            if (r4 != r9) goto L_0x0261
            int r4 = r0.f3691v
            if (r4 != r2) goto L_0x0261
            r0.f3683m = r3
            r0.f3685p = r3
            r0.d(r9)
            r0.f3692w = r8
            goto L_0x02fe
        L_0x0261:
            int r3 = r18.getAction()
            if (r3 != r2) goto L_0x02fe
            int r3 = r0.f3691v
            if (r3 != r2) goto L_0x02fe
            r0.e()
            int r3 = r0.f3692w
            r4 = 1073741824(0x40000000, float:2.0)
            int r5 = r0.f3673b
            if (r3 != r9) goto L_0x02b8
            float r3 = r18.getX()
            int[] r12 = r0.f3694y
            r12[r8] = r5
            int r10 = r0.f3686q
            int r10 = r10 - r5
            r12[r9] = r10
            float r11 = (float) r5
            float r10 = (float) r10
            float r3 = java.lang.Math.min(r10, r3)
            float r3 = java.lang.Math.max(r11, r3)
            int r10 = r0.f3684o
            float r10 = (float) r10
            float r10 = r10 - r3
            float r10 = java.lang.Math.abs(r10)
            int r10 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r10 >= 0) goto L_0x029a
            goto L_0x02b8
        L_0x029a:
            float r10 = r0.f3685p
            androidx.recyclerview.widget.RecyclerView r11 = r0.f3688s
            int r13 = r11.computeHorizontalScrollRange()
            androidx.recyclerview.widget.RecyclerView r11 = r0.f3688s
            int r14 = r11.computeHorizontalScrollOffset()
            int r15 = r0.f3686q
            r11 = r3
            int r10 = androidx.recyclerview.widget.C0251p.c(r10, r11, r12, r13, r14, r15)
            if (r10 == 0) goto L_0x02b6
            androidx.recyclerview.widget.RecyclerView r11 = r0.f3688s
            r11.scrollBy(r10, r8)
        L_0x02b6:
            r0.f3685p = r3
        L_0x02b8:
            int r3 = r0.f3692w
            if (r3 != r2) goto L_0x02fe
            float r2 = r18.getY()
            int[] r12 = r0.f3693x
            r12[r8] = r5
            int r3 = r0.f3687r
            int r3 = r3 - r5
            r12[r9] = r3
            float r5 = (float) r5
            float r3 = (float) r3
            float r2 = java.lang.Math.min(r3, r2)
            float r2 = java.lang.Math.max(r5, r2)
            int r3 = r0.f3682l
            float r3 = (float) r3
            float r3 = r3 - r2
            float r3 = java.lang.Math.abs(r3)
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 >= 0) goto L_0x02e0
            goto L_0x02fe
        L_0x02e0:
            float r10 = r0.f3683m
            androidx.recyclerview.widget.RecyclerView r3 = r0.f3688s
            int r13 = r3.computeVerticalScrollRange()
            androidx.recyclerview.widget.RecyclerView r3 = r0.f3688s
            int r14 = r3.computeVerticalScrollOffset()
            int r15 = r0.f3687r
            r11 = r2
            int r3 = androidx.recyclerview.widget.C0251p.c(r10, r11, r12, r13, r14, r15)
            if (r3 == 0) goto L_0x02fc
            androidx.recyclerview.widget.RecyclerView r4 = r0.f3688s
            r4.scrollBy(r8, r3)
        L_0x02fc:
            r0.f3683m = r2
        L_0x02fe:
            int r0 = r18.getAction()
            if (r0 == r1) goto L_0x0306
            if (r0 != r9) goto L_0x0309
        L_0x0306:
            r0 = 0
            r6.mInterceptingOnItemTouchListener = r0
        L_0x0309:
            android.view.VelocityTracker r0 = r6.mVelocityTracker
            if (r0 == 0) goto L_0x0310
            r0.clear()
        L_0x0310:
            r6.stopNestedScroll(r8)
            r17.k()
            r6.setScrollState(r8)
            return r9
        L_0x031a:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final boolean p(EdgeEffect edgeEffect, int i2, int i3) {
        if (i2 > 0) {
            return true;
        }
        float o2 = C0512d.o(edgeEffect) * ((float) i3);
        double log = Math.log((double) ((((float) Math.abs(-i2)) * INFLEXION) / (this.mPhysicalCoef * SCROLL_FRICTION)));
        double d2 = (double) DECELERATION_RATE;
        if (((float) (Math.exp((d2 / (d2 - 1.0d)) * log) * ((double) (this.mPhysicalCoef * SCROLL_FRICTION)))) < o2) {
            return true;
        }
        return false;
    }

    public void postAnimationRunner() {
        if (!this.mPostedAnimatorRunner && this.mIsAttached) {
            Runnable runnable = this.mItemAnimatorRunner;
            WeakHashMap weakHashMap = C0144b0.f2916a;
            postOnAnimation(runnable);
            this.mPostedAnimatorRunner = true;
        }
    }

    public void processDataSetCompletelyChanged(boolean z2) {
        this.mDispatchItemsChangedEvent = z2 | this.mDispatchItemsChangedEvent;
        this.mDataSetHasChangedAfterLayout = true;
        markKnownViewsInvalid();
    }

    public final void q(int i2) {
        boolean canScrollHorizontally = this.mLayout.canScrollHorizontally();
        if (this.mLayout.canScrollVertically()) {
            canScrollHorizontally |= true;
        }
        startNestedScroll(canScrollHorizontally ? 1 : 0, i2);
    }

    public void recordAnimationInfoIfBouncedHiddenView(o0 o0Var, O o2) {
        o0Var.setFlags(0, 8192);
        if (this.mState.f3650h && o0Var.isUpdated() && !o0Var.isRemoved() && !o0Var.shouldIgnore()) {
            this.mViewInfoStore.f3509b.v(getChangedHolderKey(o0Var), o0Var);
        }
        C0384k kVar = this.mViewInfoStore.f3508a;
        B0 b02 = (B0) kVar.get(o0Var);
        if (b02 == null) {
            b02 = B0.a();
            kVar.put(o0Var, b02);
        }
        b02.f3502b = o2;
        b02.f3501a |= 4;
    }

    public void removeAndRecycleViews() {
        P p2 = this.mItemAnimator;
        if (p2 != null) {
            p2.e();
        }
        V v2 = this.mLayout;
        if (v2 != null) {
            v2.removeAndRecycleAllViews(this.mRecycler);
            this.mLayout.removeAndRecycleScrapInt(this.mRecycler);
        }
        C0239d0 d0Var = this.mRecycler;
        d0Var.f3588a.clear();
        d0Var.g();
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0048  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean removeAnimatingView(android.view.View r8) {
        /*
            r7 = this;
            r7.startInterceptRequestLayout()
            androidx.recyclerview.widget.d r0 = r7.mChildHelper
            androidx.recyclerview.widget.c r1 = r0.f3584b
            androidx.recyclerview.widget.F r2 = r0.f3583a
            int r3 = r0.f3586d
            r4 = 1
            r5 = 0
            if (r3 != r4) goto L_0x001d
            android.view.View r0 = r0.f3587e
            if (r0 != r8) goto L_0x0015
        L_0x0013:
            r4 = r5
            goto L_0x0046
        L_0x0015:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "Cannot call removeViewIfHidden within removeView(At) for a different view"
            r8.<init>(r0)
            throw r8
        L_0x001d:
            r6 = 2
            if (r3 == r6) goto L_0x007e
            r0.f3586d = r6     // Catch:{ all -> 0x0031 }
            androidx.recyclerview.widget.RecyclerView r3 = r2.f3512c     // Catch:{ all -> 0x0031 }
            int r3 = r3.indexOfChild(r8)     // Catch:{ all -> 0x0031 }
            r6 = -1
            if (r3 != r6) goto L_0x0033
            r0.m(r8)     // Catch:{ all -> 0x0031 }
        L_0x002e:
            r0.f3586d = r5
            goto L_0x0046
        L_0x0031:
            r8 = move-exception
            goto L_0x007b
        L_0x0033:
            boolean r6 = r1.d(r3)     // Catch:{ all -> 0x0031 }
            if (r6 == 0) goto L_0x0043
            r1.f(r3)     // Catch:{ all -> 0x0031 }
            r0.m(r8)     // Catch:{ all -> 0x0031 }
            r2.c(r3)     // Catch:{ all -> 0x0031 }
            goto L_0x002e
        L_0x0043:
            r0.f3586d = r5
            goto L_0x0013
        L_0x0046:
            if (r4 == 0) goto L_0x0075
            androidx.recyclerview.widget.o0 r0 = getChildViewHolderInt(r8)
            androidx.recyclerview.widget.d0 r1 = r7.mRecycler
            r1.m(r0)
            androidx.recyclerview.widget.d0 r1 = r7.mRecycler
            r1.j(r0)
            boolean r0 = sVerboseLoggingEnabled
            if (r0 == 0) goto L_0x0075
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "after removing animated view: "
            r0.<init>(r1)
            r0.append(r8)
            java.lang.String r8 = ", "
            r0.append(r8)
            r0.append(r7)
            java.lang.String r8 = r0.toString()
            java.lang.String r0 = "RecyclerView"
            android.util.Log.d(r0, r8)
        L_0x0075:
            r8 = r4 ^ 1
            r7.stopInterceptRequestLayout(r8)
            return r4
        L_0x007b:
            r0.f3586d = r5
            throw r8
        L_0x007e:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "Cannot call removeViewIfHidden within removeViewIfHidden"
            r8.<init>(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.removeAnimatingView(android.view.View):boolean");
    }

    public void removeDetachedView(View view, boolean z2) {
        o0 childViewHolderInt = getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            if (childViewHolderInt.isTmpDetached()) {
                childViewHolderInt.clearTmpDetachFlag();
            } else if (!childViewHolderInt.shouldIgnore()) {
                StringBuilder sb = new StringBuilder("Called removeDetachedView with a view which is not flagged as tmp detached.");
                sb.append(childViewHolderInt);
                throw new IllegalArgumentException(a.o(this, sb));
            }
        } else if (sDebugAssertionsEnabled) {
            StringBuilder sb2 = new StringBuilder("No ViewHolder found for child: ");
            sb2.append(view);
            throw new IllegalArgumentException(a.o(this, sb2));
        }
        view.clearAnimation();
        dispatchChildDetached(view);
        super.removeDetachedView(view, z2);
    }

    public void removeItemDecoration(Q q2) {
        V v2 = this.mLayout;
        if (v2 != null) {
            v2.assertNotInLayoutOrScroll("Cannot remove item decoration during a scroll  or layout");
        }
        this.mItemDecorations.remove(q2);
        if (this.mItemDecorations.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        markItemDecorInsetsDirty();
        requestLayout();
    }

    public void removeItemDecorationAt(int i2) {
        int itemDecorationCount = getItemDecorationCount();
        if (i2 < 0 || i2 >= itemDecorationCount) {
            throw new IndexOutOfBoundsException(i2 + " is an invalid index for size " + itemDecorationCount);
        }
        removeItemDecoration(getItemDecorationAt(i2));
    }

    public void removeOnChildAttachStateChangeListener(X x2) {
        List<X> list = this.mOnChildAttachStateListeners;
        if (list != null) {
            list.remove(x2);
        }
    }

    public void removeOnItemTouchListener(Z z2) {
        this.mOnItemTouchListeners.remove(z2);
        if (this.mInterceptingOnItemTouchListener == z2) {
            this.mInterceptingOnItemTouchListener = null;
        }
    }

    public void removeOnScrollListener(C0233a0 a0Var) {
        List<C0233a0> list = this.mScrollListeners;
        if (list != null) {
            list.remove(a0Var);
        }
    }

    public void removeRecyclerListener(e0 e0Var) {
        this.mRecyclerListeners.remove(e0Var);
    }

    public void repositionShadowingViews() {
        o0 o0Var;
        int e2 = this.mChildHelper.e();
        for (int i2 = 0; i2 < e2; i2++) {
            View d2 = this.mChildHelper.d(i2);
            o0 childViewHolder = getChildViewHolder(d2);
            if (!(childViewHolder == null || (o0Var = childViewHolder.mShadowingHolder) == null)) {
                View view = o0Var.itemView;
                int left = d2.getLeft();
                int top = d2.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
    }

    public void requestChildFocus(View view, View view2) {
        if (!this.mLayout.onRequestChildFocus(this, this.mState, view, view2) && view2 != null) {
            n(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z2) {
        return this.mLayout.requestChildRectangleOnScreen(this, view, rect, z2);
    }

    public void requestDisallowInterceptTouchEvent(boolean z2) {
        int size = this.mOnItemTouchListeners.size();
        for (int i2 = 0; i2 < size; i2++) {
            this.mOnItemTouchListeners.get(i2).getClass();
        }
        super.requestDisallowInterceptTouchEvent(z2);
    }

    public void requestLayout() {
        if (this.mInterceptRequestLayoutDepth != 0 || this.mLayoutSuppressed) {
            this.mLayoutWasDefered = true;
        } else {
            super.requestLayout();
        }
    }

    public void saveOldPositions() {
        int h2 = this.mChildHelper.h();
        int i2 = 0;
        while (i2 < h2) {
            o0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.g(i2));
            if (!sDebugAssertionsEnabled || childViewHolderInt.mPosition != -1 || childViewHolderInt.isRemoved()) {
                if (!childViewHolderInt.shouldIgnore()) {
                    childViewHolderInt.saveOldPosition();
                }
                i2++;
            } else {
                throw new IllegalStateException(a.o(this, new StringBuilder("view holder cannot have position -1 unless it is removed")));
            }
        }
    }

    public void scrollBy(int i2, int i3) {
        V v2 = this.mLayout;
        if (v2 == null) {
            Log.e(TAG, "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else if (!this.mLayoutSuppressed) {
            boolean canScrollHorizontally = v2.canScrollHorizontally();
            boolean canScrollVertically = this.mLayout.canScrollVertically();
            if (canScrollHorizontally || canScrollVertically) {
                if (!canScrollHorizontally) {
                    i2 = 0;
                }
                if (!canScrollVertically) {
                    i3 = 0;
                }
                scrollByInternal(i2, i3, (MotionEvent) null, 0);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:34:0x010c, code lost:
        if (r6 == 0) goto L_0x0111;
     */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00d6  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00ec  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean scrollByInternal(int r19, int r20, android.view.MotionEvent r21, int r22) {
        /*
            r18 = this;
            r8 = r18
            r9 = r19
            r10 = r20
            r11 = r21
            r18.consumePendingUpdateOperations()
            androidx.recyclerview.widget.H r0 = r8.mAdapter
            r12 = 1
            r13 = 0
            if (r0 == 0) goto L_0x002b
            int[] r0 = r8.mReusableIntPair
            r0[r13] = r13
            r0[r12] = r13
            r8.scrollStep(r9, r10, r0)
            int[] r0 = r8.mReusableIntPair
            r1 = r0[r13]
            r0 = r0[r12]
            int r2 = r9 - r1
            int r3 = r10 - r0
            r14 = r0
            r15 = r1
            r16 = r2
            r17 = r3
            goto L_0x0031
        L_0x002b:
            r14 = r13
            r15 = r14
            r16 = r15
            r17 = r16
        L_0x0031:
            java.util.ArrayList<androidx.recyclerview.widget.Q> r0 = r8.mItemDecorations
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L_0x003c
            r18.invalidate()
        L_0x003c:
            int[] r7 = r8.mReusableIntPair
            r7[r13] = r13
            r7[r12] = r13
            int[] r5 = r8.mScrollOffset
            r0 = r18
            r1 = r15
            r2 = r14
            r3 = r16
            r4 = r17
            r6 = r22
            r0.dispatchNestedScroll(r1, r2, r3, r4, r5, r6, r7)
            int[] r0 = r8.mReusableIntPair
            r1 = r0[r13]
            int r2 = r16 - r1
            r0 = r0[r12]
            int r3 = r17 - r0
            if (r1 != 0) goto L_0x0062
            if (r0 == 0) goto L_0x0060
            goto L_0x0062
        L_0x0060:
            r0 = r13
            goto L_0x0063
        L_0x0062:
            r0 = r12
        L_0x0063:
            int r1 = r8.mLastTouchX
            int[] r4 = r8.mScrollOffset
            r5 = r4[r13]
            int r1 = r1 - r5
            r8.mLastTouchX = r1
            int r1 = r8.mLastTouchY
            r4 = r4[r12]
            int r1 = r1 - r4
            r8.mLastTouchY = r1
            int[] r1 = r8.mNestedOffsets
            r6 = r1[r13]
            int r6 = r6 + r5
            r1[r13] = r6
            r5 = r1[r12]
            int r5 = r5 + r4
            r1[r12] = r5
            int r1 = r18.getOverScrollMode()
            r4 = 2
            if (r1 == r4) goto L_0x0125
            if (r11 == 0) goto L_0x0122
            r1 = 8194(0x2002, float:1.1482E-41)
            boolean r1 = C0.f.u(r11, r1)
            if (r1 != 0) goto L_0x0122
            float r1 = r21.getX()
            float r2 = (float) r2
            float r4 = r21.getY()
            float r3 = (float) r3
            r5 = 0
            int r6 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            r7 = 1065353216(0x3f800000, float:1.0)
            if (r6 >= 0) goto L_0x00ba
            r18.ensureLeftGlow()
            android.widget.EdgeEffect r6 = r8.mLeftGlow
            float r12 = -r2
            int r13 = r18.getWidth()
            float r13 = (float) r13
            float r12 = r12 / r13
            int r13 = r18.getHeight()
            float r13 = (float) r13
            float r4 = r4 / r13
            float r4 = r7 - r4
        L_0x00b5:
            K1.C0512d.B(r6, r12, r4)
            r4 = 1
            goto L_0x00d2
        L_0x00ba:
            int r6 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r6 <= 0) goto L_0x00d1
            r18.ensureRightGlow()
            android.widget.EdgeEffect r6 = r8.mRightGlow
            int r12 = r18.getWidth()
            float r12 = (float) r12
            float r12 = r2 / r12
            int r13 = r18.getHeight()
            float r13 = (float) r13
            float r4 = r4 / r13
            goto L_0x00b5
        L_0x00d1:
            r4 = 0
        L_0x00d2:
            int r6 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r6 >= 0) goto L_0x00ec
            r18.ensureTopGlow()
            android.widget.EdgeEffect r2 = r8.mTopGlow
            float r3 = -r3
            int r4 = r18.getHeight()
            float r4 = (float) r4
            float r3 = r3 / r4
            int r4 = r18.getWidth()
            float r4 = (float) r4
            float r1 = r1 / r4
            K1.C0512d.B(r2, r3, r1)
            goto L_0x010e
        L_0x00ec:
            int r6 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r6 <= 0) goto L_0x0106
            r18.ensureBottomGlow()
            android.widget.EdgeEffect r2 = r8.mBottomGlow
            int r4 = r18.getHeight()
            float r4 = (float) r4
            float r3 = r3 / r4
            int r4 = r18.getWidth()
            float r4 = (float) r4
            float r1 = r1 / r4
            float r7 = r7 - r1
            K1.C0512d.B(r2, r3, r7)
            goto L_0x010e
        L_0x0106:
            if (r4 != 0) goto L_0x010e
            int r1 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r1 != 0) goto L_0x010e
            if (r6 == 0) goto L_0x0111
        L_0x010e:
            r18.postInvalidateOnAnimation()
        L_0x0111:
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 31
            if (r1 < r2) goto L_0x0122
            r1 = 4194304(0x400000, float:5.877472E-39)
            boolean r1 = C0.f.u(r11, r1)
            if (r1 == 0) goto L_0x0122
            r18.k()
        L_0x0122:
            r18.considerReleasingGlowsOnScroll(r19, r20)
        L_0x0125:
            if (r15 != 0) goto L_0x0129
            if (r14 == 0) goto L_0x012c
        L_0x0129:
            r8.dispatchOnScrolled(r15, r14)
        L_0x012c:
            boolean r1 = r18.awakenScrollBars()
            if (r1 != 0) goto L_0x0135
            r18.invalidate()
        L_0x0135:
            if (r0 != 0) goto L_0x013e
            if (r15 != 0) goto L_0x013e
            if (r14 == 0) goto L_0x013c
            goto L_0x013e
        L_0x013c:
            r12 = 0
            goto L_0x013f
        L_0x013e:
            r12 = 1
        L_0x013f:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.scrollByInternal(int, int, android.view.MotionEvent, int):boolean");
    }

    public void scrollStep(int i2, int i3, int[] iArr) {
        startInterceptRequestLayout();
        onEnterLayoutOrScroll();
        Trace.beginSection(TRACE_SCROLL_TAG);
        fillRemainingScrollValues(this.mState);
        int scrollHorizontallyBy = i2 != 0 ? this.mLayout.scrollHorizontallyBy(i2, this.mRecycler, this.mState) : 0;
        int scrollVerticallyBy = i3 != 0 ? this.mLayout.scrollVerticallyBy(i3, this.mRecycler, this.mState) : 0;
        Trace.endSection();
        repositionShadowingViews();
        onExitLayoutOrScroll();
        stopInterceptRequestLayout(false);
        if (iArr != null) {
            iArr[0] = scrollHorizontallyBy;
            iArr[1] = scrollVerticallyBy;
        }
    }

    public void scrollTo(int i2, int i3) {
        Log.w(TAG, "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    public void scrollToPosition(int i2) {
        if (!this.mLayoutSuppressed) {
            stopScroll();
            V v2 = this.mLayout;
            if (v2 == null) {
                Log.e(TAG, "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
                return;
            }
            v2.scrollToPosition(i2);
            awakenScrollBars();
        }
    }

    public void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (!shouldDeferAccessibilityEvent(accessibilityEvent)) {
            super.sendAccessibilityEventUnchecked(accessibilityEvent);
        }
    }

    public void setAccessibilityDelegateCompat(q0 q0Var) {
        this.mAccessibilityDelegate = q0Var;
        C0144b0.o(this, q0Var);
    }

    public void setAdapter(H h2) {
        setLayoutFrozen(false);
        o(h2, false, true);
        processDataSetCompletelyChanged(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(L l2) {
        if (l2 != null) {
            setChildrenDrawingOrderEnabled(false);
        }
    }

    public boolean setChildImportantForAccessibilityInternal(o0 o0Var, int i2) {
        if (isComputingLayout()) {
            o0Var.mPendingAccessibilityState = i2;
            this.mPendingAccessibilityImportanceChange.add(o0Var);
            return false;
        }
        o0Var.itemView.setImportantForAccessibility(i2);
        return true;
    }

    public void setClipToPadding(boolean z2) {
        if (z2 != this.mClipToPadding) {
            invalidateGlows();
        }
        this.mClipToPadding = z2;
        super.setClipToPadding(z2);
        if (this.mFirstLayoutComplete) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(M m2) {
        m2.getClass();
        this.mEdgeEffectFactory = m2;
        invalidateGlows();
    }

    public void setHasFixedSize(boolean z2) {
        this.mHasFixedSize = z2;
    }

    public void setItemAnimator(P p2) {
        P p3 = this.mItemAnimator;
        if (p3 != null) {
            p3.e();
            this.mItemAnimator.f3528a = null;
        }
        this.mItemAnimator = p2;
        if (p2 != null) {
            p2.f3528a = this.mItemAnimatorListener;
        }
    }

    public void setItemViewCacheSize(int i2) {
        C0239d0 d0Var = this.mRecycler;
        d0Var.f3592e = i2;
        d0Var.n();
    }

    @Deprecated
    public void setLayoutFrozen(boolean z2) {
        suppressLayout(z2);
    }

    public void setLayoutManager(V v2) {
        F f2;
        if (v2 != this.mLayout) {
            stopScroll();
            if (this.mLayout != null) {
                P p2 = this.mItemAnimator;
                if (p2 != null) {
                    p2.e();
                }
                this.mLayout.removeAndRecycleAllViews(this.mRecycler);
                this.mLayout.removeAndRecycleScrapInt(this.mRecycler);
                C0239d0 d0Var = this.mRecycler;
                d0Var.f3588a.clear();
                d0Var.g();
                if (this.mIsAttached) {
                    this.mLayout.dispatchDetachedFromWindow(this, this.mRecycler);
                }
                this.mLayout.setRecyclerView((RecyclerView) null);
                this.mLayout = null;
            } else {
                C0239d0 d0Var2 = this.mRecycler;
                d0Var2.f3588a.clear();
                d0Var2.g();
            }
            C0238d dVar = this.mChildHelper;
            dVar.f3584b.g();
            ArrayList arrayList = dVar.f3585c;
            int size = arrayList.size();
            while (true) {
                size--;
                f2 = dVar.f3583a;
                if (size < 0) {
                    break;
                }
                f2.getClass();
                o0 childViewHolderInt = getChildViewHolderInt((View) arrayList.get(size));
                if (childViewHolderInt != null) {
                    childViewHolderInt.onLeftHiddenState(f2.f3512c);
                }
                arrayList.remove(size);
            }
            RecyclerView recyclerView = f2.f3512c;
            int childCount = recyclerView.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = recyclerView.getChildAt(i2);
                recyclerView.dispatchChildDetached(childAt);
                childAt.clearAnimation();
            }
            recyclerView.removeAllViews();
            this.mLayout = v2;
            if (v2 != null) {
                if (v2.mRecyclerView == null) {
                    v2.setRecyclerView(this);
                    if (this.mIsAttached) {
                        this.mLayout.dispatchAttachedToWindow(this);
                    }
                } else {
                    StringBuilder sb = new StringBuilder("LayoutManager ");
                    sb.append(v2);
                    sb.append(" is already attached to a RecyclerView:");
                    throw new IllegalArgumentException(a.o(v2.mRecyclerView, sb));
                }
            }
            this.mRecycler.n();
            requestLayout();
        }
    }

    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition == null) {
            super.setLayoutTransition((LayoutTransition) null);
            return;
        }
        throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
    }

    public void setNestedScrollingEnabled(boolean z2) {
        C0175t scrollingChildHelper = getScrollingChildHelper();
        if (scrollingChildHelper.f2972d) {
            WeakHashMap weakHashMap = C0144b0.f2916a;
            O.z(scrollingChildHelper.f2971c);
        }
        scrollingChildHelper.f2972d = z2;
    }

    public void setOnFlingListener(Y y2) {
        this.mOnFlingListener = y2;
    }

    @Deprecated
    public void setOnScrollListener(C0233a0 a0Var) {
        this.mScrollListener = a0Var;
    }

    public void setPreserveFocusAfterLayout(boolean z2) {
        this.mPreserveFocusAfterLayout = z2;
    }

    public void setRecycledViewPool(C0237c0 c0Var) {
        C0239d0 d0Var = this.mRecycler;
        RecyclerView recyclerView = d0Var.f3594h;
        d0Var.f(recyclerView.mAdapter, false);
        C0237c0 c0Var2 = d0Var.g;
        if (c0Var2 != null) {
            c0Var2.f3581b--;
        }
        d0Var.g = c0Var;
        if (!(c0Var == null || recyclerView.getAdapter() == null)) {
            d0Var.g.f3581b++;
        }
        d0Var.e();
    }

    @Deprecated
    public void setRecyclerListener(e0 e0Var) {
    }

    public void setScrollState(int i2) {
        if (i2 != this.mScrollState) {
            if (sVerboseLoggingEnabled) {
                Log.d(TAG, "setting scroll state to " + i2 + " from " + this.mScrollState, new Exception());
            }
            this.mScrollState = i2;
            if (i2 != 2) {
                n0 n0Var = this.mViewFlinger;
                n0Var.f3666o.removeCallbacks(n0Var);
                n0Var.f3663f.abortAnimation();
                V v2 = this.mLayout;
                if (v2 != null) {
                    v2.stopSmoothScroller();
                }
            }
            dispatchOnScrollStateChanged(i2);
        }
    }

    public void setScrollingTouchSlop(int i2) {
        int scaledTouchSlop;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i2 != 0) {
            if (i2 != 1) {
                Log.w(TAG, "setScrollingTouchSlop(): bad argument constant " + i2 + "; using default value");
            } else {
                scaledTouchSlop = viewConfiguration.getScaledPagingTouchSlop();
                this.mTouchSlop = scaledTouchSlop;
            }
        }
        scaledTouchSlop = viewConfiguration.getScaledTouchSlop();
        this.mTouchSlop = scaledTouchSlop;
    }

    public void setViewCacheExtension(m0 m0Var) {
        this.mRecycler.getClass();
    }

    public boolean shouldDeferAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        int i2;
        int i3 = 0;
        if (!isComputingLayout()) {
            return false;
        }
        if (accessibilityEvent != null) {
            i2 = accessibilityEvent.getContentChangeTypes();
        } else {
            i2 = 0;
        }
        if (i2 != 0) {
            i3 = i2;
        }
        this.mEatenAccessibilityChangeFlags |= i3;
        return true;
    }

    public void smoothScrollBy(int i2, int i3) {
        smoothScrollBy(i2, i3, (Interpolator) null);
    }

    public void smoothScrollToPosition(int i2) {
        if (!this.mLayoutSuppressed) {
            V v2 = this.mLayout;
            if (v2 == null) {
                Log.e(TAG, "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            } else {
                v2.smoothScrollToPosition(this, this.mState, i2);
            }
        }
    }

    public void startInterceptRequestLayout() {
        int i2 = this.mInterceptRequestLayoutDepth + 1;
        this.mInterceptRequestLayoutDepth = i2;
        if (i2 == 1 && !this.mLayoutSuppressed) {
            this.mLayoutWasDefered = false;
        }
    }

    public boolean startNestedScroll(int i2) {
        return getScrollingChildHelper().h(i2, 0);
    }

    public void stopInterceptRequestLayout(boolean z2) {
        if (this.mInterceptRequestLayoutDepth < 1) {
            if (!sDebugAssertionsEnabled) {
                this.mInterceptRequestLayoutDepth = 1;
            } else {
                throw new IllegalStateException(a.o(this, new StringBuilder("stopInterceptRequestLayout was called more times than startInterceptRequestLayout.")));
            }
        }
        if (!z2 && !this.mLayoutSuppressed) {
            this.mLayoutWasDefered = false;
        }
        if (this.mInterceptRequestLayoutDepth == 1) {
            if (z2 && this.mLayoutWasDefered && !this.mLayoutSuppressed && this.mLayout != null && this.mAdapter != null) {
                dispatchLayout();
            }
            if (!this.mLayoutSuppressed) {
                this.mLayoutWasDefered = false;
            }
        }
        this.mInterceptRequestLayoutDepth--;
    }

    public void stopNestedScroll() {
        getScrollingChildHelper().i(0);
    }

    public void stopScroll() {
        setScrollState(0);
        n0 n0Var = this.mViewFlinger;
        n0Var.f3666o.removeCallbacks(n0Var);
        n0Var.f3663f.abortAnimation();
        V v2 = this.mLayout;
        if (v2 != null) {
            v2.stopSmoothScroller();
        }
    }

    public final void suppressLayout(boolean z2) {
        if (z2 != this.mLayoutSuppressed) {
            assertNotInLayoutOrScroll("Do not suppressLayout in layout or scroll");
            if (!z2) {
                this.mLayoutSuppressed = false;
                if (!(!this.mLayoutWasDefered || this.mLayout == null || this.mAdapter == null)) {
                    requestLayout();
                }
                this.mLayoutWasDefered = false;
                return;
            }
            long uptimeMillis = SystemClock.uptimeMillis();
            onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, DECELERATION_RATE, DECELERATION_RATE, 0));
            this.mLayoutSuppressed = true;
            this.mIgnoreMotionEventTillDown = true;
            stopScroll();
        }
    }

    public void swapAdapter(H h2, boolean z2) {
        setLayoutFrozen(false);
        o(h2, true, z2);
        processDataSetCompletelyChanged(true);
        requestLayout();
    }

    public void viewRangeUpdate(int i2, int i3, Object obj) {
        int i4;
        int i5;
        int h2 = this.mChildHelper.h();
        int i6 = i3 + i2;
        for (int i7 = 0; i7 < h2; i7++) {
            View g = this.mChildHelper.g(i7);
            o0 childViewHolderInt = getChildViewHolderInt(g);
            if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore() && (i5 = childViewHolderInt.mPosition) >= i2 && i5 < i6) {
                childViewHolderInt.addFlags(2);
                childViewHolderInt.addChangePayload(obj);
                ((W) g.getLayoutParams()).f3562c = true;
            }
        }
        C0239d0 d0Var = this.mRecycler;
        ArrayList arrayList = d0Var.f3590c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            o0 o0Var = (o0) arrayList.get(size);
            if (o0Var != null && (i4 = o0Var.mPosition) >= i2 && i4 < i6) {
                o0Var.addFlags(2);
                d0Var.h(size);
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v17, resolved type: androidx.recyclerview.widget.q} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v62, resolved type: androidx.recyclerview.widget.q} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v63, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v64, resolved type: androidx.recyclerview.widget.q} */
    /* JADX WARNING: type inference failed for: r0v11, types: [androidx.recyclerview.widget.k, androidx.recyclerview.widget.P, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r1v18, types: [androidx.recyclerview.widget.k0, java.lang.Object] */
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x02a1 A[Catch:{ NoSuchMethodException -> 0x02f6, ClassNotFoundException -> 0x02b5, InvocationTargetException -> 0x02b2, InstantiationException -> 0x02af, IllegalAccessException -> 0x02ac, ClassCastException -> 0x02aa }] */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x02b8 A[Catch:{ NoSuchMethodException -> 0x02f6, ClassNotFoundException -> 0x02b5, InvocationTargetException -> 0x02b2, InstantiationException -> 0x02af, IllegalAccessException -> 0x02ac, ClassCastException -> 0x02aa }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public RecyclerView(android.content.Context r17, android.util.AttributeSet r18, int r19) {
        /*
            r16 = this;
            r7 = r16
            r8 = r17
            r9 = r18
            r10 = r19
            r11 = 1
            r16.<init>(r17, r18, r19)
            androidx.recyclerview.widget.f0 r0 = new androidx.recyclerview.widget.f0
            r0.<init>(r7)
            r7.mObserver = r0
            androidx.recyclerview.widget.d0 r0 = new androidx.recyclerview.widget.d0
            r0.<init>(r7)
            r7.mRecycler = r0
            androidx.recyclerview.widget.D0 r0 = new androidx.recyclerview.widget.D0
            r0.<init>()
            r7.mViewInfoStore = r0
            androidx.recyclerview.widget.E r0 = new androidx.recyclerview.widget.E
            r12 = 0
            r0.<init>(r7, r12)
            r7.mUpdateChildViewsRunnable = r0
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r7.mTempRect = r0
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r7.mTempRect2 = r0
            android.graphics.RectF r0 = new android.graphics.RectF
            r0.<init>()
            r7.mTempRectF = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r7.mRecyclerListeners = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r7.mItemDecorations = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r7.mOnItemTouchListeners = r0
            r7.mInterceptRequestLayoutDepth = r12
            r7.mDataSetHasChangedAfterLayout = r12
            r7.mDispatchItemsChangedEvent = r12
            r7.mLayoutOrScrollCounter = r12
            r7.mDispatchScrollCounter = r12
            androidx.recyclerview.widget.l0 r0 = sDefaultEdgeEffectFactory
            r7.mEdgeEffectFactory = r0
            androidx.recyclerview.widget.k r0 = new androidx.recyclerview.widget.k
            r0.<init>()
            r13 = 0
            r0.f3528a = r13
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.f3529b = r1
            r1 = 120(0x78, double:5.93E-322)
            r0.f3530c = r1
            r0.f3531d = r1
            r1 = 250(0xfa, double:1.235E-321)
            r0.f3532e = r1
            r0.f3533f = r1
            r0.g = r11
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.f3634h = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.f3635i = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.f3636j = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.f3637k = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.f3638l = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.f3639m = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.n = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.f3640o = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.f3641p = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.f3642q = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r0.f3643r = r1
            r7.mItemAnimator = r0
            r7.mScrollState = r12
            r0 = -1
            r7.mScrollPointerId = r0
            r1 = 1
            r7.mScaledHorizontalScrollFactor = r1
            r7.mScaledVerticalScrollFactor = r1
            r7.mPreserveFocusAfterLayout = r11
            androidx.recyclerview.widget.n0 r1 = new androidx.recyclerview.widget.n0
            r1.<init>(r7)
            r7.mViewFlinger = r1
            boolean r1 = ALLOW_THREAD_GAP_WORK
            if (r1 == 0) goto L_0x00ea
            androidx.recyclerview.widget.q r1 = new androidx.recyclerview.widget.q
            r1.<init>()
            goto L_0x00eb
        L_0x00ea:
            r1 = r13
        L_0x00eb:
            r7.mPrefetchRegistry = r1
            androidx.recyclerview.widget.k0 r1 = new androidx.recyclerview.widget.k0
            r1.<init>()
            r1.f3644a = r0
            r1.f3645b = r12
            r1.f3646c = r12
            r1.f3647d = r11
            r1.f3648e = r12
            r1.f3649f = r12
            r1.g = r12
            r1.f3650h = r12
            r1.f3651i = r12
            r1.f3652j = r12
            r1.f3653k = r12
            r7.mState = r1
            r7.mItemsAddedOrRemoved = r12
            r7.mItemsChanged = r12
            androidx.recyclerview.widget.F r1 = new androidx.recyclerview.widget.F
            r1.<init>(r7)
            r7.mItemAnimatorListener = r1
            r7.mPostedAnimatorRunner = r12
            r14 = 2
            int[] r1 = new int[r14]
            r7.mMinMaxLayoutPositions = r1
            int[] r1 = new int[r14]
            r7.mScrollOffset = r1
            int[] r1 = new int[r14]
            r7.mNestedOffsets = r1
            int[] r1 = new int[r14]
            r7.mReusableIntPair = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r7.mPendingAccessibilityImportanceChange = r1
            androidx.recyclerview.widget.E r1 = new androidx.recyclerview.widget.E
            r1.<init>(r7, r11)
            r7.mItemAnimatorRunner = r1
            r7.mLastAutoMeasureNonExactMeasuredWidth = r12
            r7.mLastAutoMeasureNonExactMeasuredHeight = r12
            androidx.recyclerview.widget.F r1 = new androidx.recyclerview.widget.F
            r1.<init>(r7)
            r7.mViewInfoProcessCallback = r1
            androidx.recyclerview.widget.F r1 = new androidx.recyclerview.widget.F
            r1.<init>(r7)
            r7.mDifferentialMotionFlingTarget = r1
            androidx.core.view.g r2 = new androidx.core.view.g
            android.content.Context r3 = r16.getContext()
            r2.<init>(r3, r1)
            r7.mDifferentialMotionFlingController = r2
            r7.setScrollContainer(r11)
            r7.setFocusableInTouchMode(r11)
            android.view.ViewConfiguration r1 = android.view.ViewConfiguration.get(r17)
            int r2 = r1.getScaledTouchSlop()
            r7.mTouchSlop = r2
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 26
            if (r2 < r3) goto L_0x0170
            java.lang.reflect.Method r4 = androidx.core.view.C0152f0.f2928a
            float r4 = androidx.core.view.C0146c0.a(r1)
            goto L_0x0174
        L_0x0170:
            float r4 = androidx.core.view.C0152f0.a(r1, r8)
        L_0x0174:
            r7.mScaledHorizontalScrollFactor = r4
            if (r2 < r3) goto L_0x017d
            float r4 = androidx.core.view.C0146c0.b(r1)
            goto L_0x0181
        L_0x017d:
            float r4 = androidx.core.view.C0152f0.a(r1, r8)
        L_0x0181:
            r7.mScaledVerticalScrollFactor = r4
            int r4 = r1.getScaledMinimumFlingVelocity()
            r7.mMinFlingVelocity = r4
            int r1 = r1.getScaledMaximumFlingVelocity()
            r7.mMaxFlingVelocity = r1
            android.content.res.Resources r1 = r17.getResources()
            android.util.DisplayMetrics r1 = r1.getDisplayMetrics()
            float r1 = r1.density
            r4 = 1126170624(0x43200000, float:160.0)
            float r1 = r1 * r4
            r4 = 1136724797(0x43c10b3d, float:386.0878)
            float r1 = r1 * r4
            r4 = 1062668861(0x3f570a3d, float:0.84)
            float r1 = r1 * r4
            r7.mPhysicalCoef = r1
            int r1 = r16.getOverScrollMode()
            if (r1 != r14) goto L_0x01ae
            r1 = r11
            goto L_0x01af
        L_0x01ae:
            r1 = r12
        L_0x01af:
            r7.setWillNotDraw(r1)
            androidx.recyclerview.widget.P r1 = r7.mItemAnimator
            androidx.recyclerview.widget.N r4 = r7.mItemAnimatorListener
            r1.f3528a = r4
            r16.initAdapterManager()
            androidx.recyclerview.widget.d r1 = new androidx.recyclerview.widget.d
            androidx.recyclerview.widget.F r4 = new androidx.recyclerview.widget.F
            r4.<init>(r7)
            r1.<init>(r4)
            r7.mChildHelper = r1
            java.util.WeakHashMap r1 = androidx.core.view.C0144b0.f2916a
            r15 = 8
            if (r2 < r3) goto L_0x01d3
            int r1 = androidx.core.view.S.c(r16)
            if (r1 != 0) goto L_0x01d8
        L_0x01d3:
            if (r2 < r3) goto L_0x01d8
            androidx.core.view.S.m(r7, r15)
        L_0x01d8:
            int r1 = r16.getImportantForAccessibility()
            if (r1 != 0) goto L_0x01e1
            r7.setImportantForAccessibility(r11)
        L_0x01e1:
            android.content.Context r1 = r16.getContext()
            java.lang.String r2 = "accessibility"
            java.lang.Object r1 = r1.getSystemService(r2)
            android.view.accessibility.AccessibilityManager r1 = (android.view.accessibility.AccessibilityManager) r1
            r7.mAccessibilityManager = r1
            androidx.recyclerview.widget.q0 r1 = new androidx.recyclerview.widget.q0
            r1.<init>(r7)
            r7.setAccessibilityDelegateCompat(r1)
            int[] r3 = f0.C0329a.f4897a
            android.content.res.TypedArray r6 = r8.obtainStyledAttributes(r9, r3, r10, r12)
            r1 = r16
            r2 = r17
            r4 = r18
            r5 = r6
            r13 = r6
            r6 = r19
            androidx.core.view.C0144b0.n(r1, r2, r3, r4, r5, r6)
            java.lang.String r1 = r13.getString(r15)
            int r2 = r13.getInt(r14, r0)
            if (r2 != r0) goto L_0x0219
            r0 = 262144(0x40000, float:3.67342E-40)
            r7.setDescendantFocusability(r0)
        L_0x0219:
            boolean r0 = r13.getBoolean(r11, r11)
            r7.mClipToPadding = r0
            r0 = 3
            boolean r2 = r13.getBoolean(r0, r12)
            r7.mEnableFastScroller = r2
            r3 = 4
            if (r2 == 0) goto L_0x0243
            r2 = 6
            android.graphics.drawable.Drawable r2 = r13.getDrawable(r2)
            android.graphics.drawable.StateListDrawable r2 = (android.graphics.drawable.StateListDrawable) r2
            r4 = 7
            android.graphics.drawable.Drawable r4 = r13.getDrawable(r4)
            android.graphics.drawable.Drawable r5 = r13.getDrawable(r3)
            android.graphics.drawable.StateListDrawable r5 = (android.graphics.drawable.StateListDrawable) r5
            r6 = 5
            android.graphics.drawable.Drawable r6 = r13.getDrawable(r6)
            r7.initFastScroller(r2, r4, r5, r6)
        L_0x0243:
            r13.recycle()
            android.content.pm.PackageManager r2 = r17.getPackageManager()
            java.lang.String r4 = "android.hardware.rotaryencoder.lowres"
            boolean r2 = r2.hasSystemFeature(r4)
            r7.mLowResRotaryEncoderFeature = r2
            java.lang.String r2 = ": Could not instantiate the LayoutManager: "
            if (r1 == 0) goto L_0x03ab
            java.lang.String r1 = r1.trim()
            boolean r4 = r1.isEmpty()
            if (r4 != 0) goto L_0x03ab
            char r4 = r1.charAt(r12)
            r5 = 46
            if (r4 != r5) goto L_0x027c
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = r17.getPackageName()
            r4.append(r5)
        L_0x0274:
            r4.append(r1)
            java.lang.String r1 = r4.toString()
            goto L_0x029b
        L_0x027c:
            java.lang.String r4 = "."
            boolean r4 = r1.contains(r4)
            if (r4 == 0) goto L_0x0285
            goto L_0x029b
        L_0x0285:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.Class<androidx.recyclerview.widget.RecyclerView> r6 = androidx.recyclerview.widget.RecyclerView.class
            java.lang.Package r6 = r6.getPackage()
            java.lang.String r6 = r6.getName()
            r4.append(r6)
            r4.append(r5)
            goto L_0x0274
        L_0x029b:
            boolean r4 = r16.isInEditMode()     // Catch:{ ClassNotFoundException -> 0x02b5, InvocationTargetException -> 0x02b2, InstantiationException -> 0x02af, IllegalAccessException -> 0x02ac, ClassCastException -> 0x02aa }
            if (r4 == 0) goto L_0x02b8
            java.lang.Class r4 = r16.getClass()     // Catch:{ ClassNotFoundException -> 0x02b5, InvocationTargetException -> 0x02b2, InstantiationException -> 0x02af, IllegalAccessException -> 0x02ac, ClassCastException -> 0x02aa }
            java.lang.ClassLoader r4 = r4.getClassLoader()     // Catch:{ ClassNotFoundException -> 0x02b5, InvocationTargetException -> 0x02b2, InstantiationException -> 0x02af, IllegalAccessException -> 0x02ac, ClassCastException -> 0x02aa }
            goto L_0x02bc
        L_0x02aa:
            r0 = move-exception
            goto L_0x0319
        L_0x02ac:
            r0 = move-exception
            goto L_0x0337
        L_0x02af:
            r0 = move-exception
            goto L_0x0355
        L_0x02b2:
            r0 = move-exception
            goto L_0x0371
        L_0x02b5:
            r0 = move-exception
            goto L_0x038d
        L_0x02b8:
            java.lang.ClassLoader r4 = r17.getClassLoader()     // Catch:{ ClassNotFoundException -> 0x02b5, InvocationTargetException -> 0x02b2, InstantiationException -> 0x02af, IllegalAccessException -> 0x02ac, ClassCastException -> 0x02aa }
        L_0x02bc:
            java.lang.Class r4 = java.lang.Class.forName(r1, r12, r4)     // Catch:{ ClassNotFoundException -> 0x02b5, InvocationTargetException -> 0x02b2, InstantiationException -> 0x02af, IllegalAccessException -> 0x02ac, ClassCastException -> 0x02aa }
            java.lang.Class<androidx.recyclerview.widget.V> r5 = androidx.recyclerview.widget.V.class
            java.lang.Class r4 = r4.asSubclass(r5)     // Catch:{ ClassNotFoundException -> 0x02b5, InvocationTargetException -> 0x02b2, InstantiationException -> 0x02af, IllegalAccessException -> 0x02ac, ClassCastException -> 0x02aa }
            java.lang.Class<?>[] r5 = LAYOUT_MANAGER_CONSTRUCTOR_SIGNATURE     // Catch:{ NoSuchMethodException -> 0x02e0 }
            java.lang.reflect.Constructor r5 = r4.getConstructor(r5)     // Catch:{ NoSuchMethodException -> 0x02e0 }
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch:{ NoSuchMethodException -> 0x02e0 }
            r3[r12] = r8     // Catch:{ NoSuchMethodException -> 0x02e0 }
            r3[r11] = r9     // Catch:{ NoSuchMethodException -> 0x02e0 }
            java.lang.Integer r6 = java.lang.Integer.valueOf(r19)     // Catch:{ NoSuchMethodException -> 0x02e0 }
            r3[r14] = r6     // Catch:{ NoSuchMethodException -> 0x02e0 }
            java.lang.Integer r6 = java.lang.Integer.valueOf(r12)     // Catch:{ NoSuchMethodException -> 0x02e0 }
            r3[r0] = r6     // Catch:{ NoSuchMethodException -> 0x02e0 }
        L_0x02de:
            r13 = r3
            goto L_0x02e8
        L_0x02e0:
            r0 = move-exception
            r5 = r0
            r3 = 0
            java.lang.reflect.Constructor r5 = r4.getConstructor(r3)     // Catch:{ NoSuchMethodException -> 0x02f6 }
            goto L_0x02de
        L_0x02e8:
            r5.setAccessible(r11)     // Catch:{ ClassNotFoundException -> 0x02b5, InvocationTargetException -> 0x02b2, InstantiationException -> 0x02af, IllegalAccessException -> 0x02ac, ClassCastException -> 0x02aa }
            java.lang.Object r0 = r5.newInstance(r13)     // Catch:{ ClassNotFoundException -> 0x02b5, InvocationTargetException -> 0x02b2, InstantiationException -> 0x02af, IllegalAccessException -> 0x02ac, ClassCastException -> 0x02aa }
            androidx.recyclerview.widget.V r0 = (androidx.recyclerview.widget.V) r0     // Catch:{ ClassNotFoundException -> 0x02b5, InvocationTargetException -> 0x02b2, InstantiationException -> 0x02af, IllegalAccessException -> 0x02ac, ClassCastException -> 0x02aa }
            r7.setLayoutManager(r0)     // Catch:{ ClassNotFoundException -> 0x02b5, InvocationTargetException -> 0x02b2, InstantiationException -> 0x02af, IllegalAccessException -> 0x02ac, ClassCastException -> 0x02aa }
            goto L_0x03ab
        L_0x02f6:
            r0 = move-exception
            r3 = r0
            r3.initCause(r5)     // Catch:{ ClassNotFoundException -> 0x02b5, InvocationTargetException -> 0x02b2, InstantiationException -> 0x02af, IllegalAccessException -> 0x02ac, ClassCastException -> 0x02aa }
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ ClassNotFoundException -> 0x02b5, InvocationTargetException -> 0x02b2, InstantiationException -> 0x02af, IllegalAccessException -> 0x02ac, ClassCastException -> 0x02aa }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ ClassNotFoundException -> 0x02b5, InvocationTargetException -> 0x02b2, InstantiationException -> 0x02af, IllegalAccessException -> 0x02ac, ClassCastException -> 0x02aa }
            r4.<init>()     // Catch:{ ClassNotFoundException -> 0x02b5, InvocationTargetException -> 0x02b2, InstantiationException -> 0x02af, IllegalAccessException -> 0x02ac, ClassCastException -> 0x02aa }
            java.lang.String r5 = r18.getPositionDescription()     // Catch:{ ClassNotFoundException -> 0x02b5, InvocationTargetException -> 0x02b2, InstantiationException -> 0x02af, IllegalAccessException -> 0x02ac, ClassCastException -> 0x02aa }
            r4.append(r5)     // Catch:{ ClassNotFoundException -> 0x02b5, InvocationTargetException -> 0x02b2, InstantiationException -> 0x02af, IllegalAccessException -> 0x02ac, ClassCastException -> 0x02aa }
            java.lang.String r5 = ": Error creating LayoutManager "
            r4.append(r5)     // Catch:{ ClassNotFoundException -> 0x02b5, InvocationTargetException -> 0x02b2, InstantiationException -> 0x02af, IllegalAccessException -> 0x02ac, ClassCastException -> 0x02aa }
            r4.append(r1)     // Catch:{ ClassNotFoundException -> 0x02b5, InvocationTargetException -> 0x02b2, InstantiationException -> 0x02af, IllegalAccessException -> 0x02ac, ClassCastException -> 0x02aa }
            java.lang.String r4 = r4.toString()     // Catch:{ ClassNotFoundException -> 0x02b5, InvocationTargetException -> 0x02b2, InstantiationException -> 0x02af, IllegalAccessException -> 0x02ac, ClassCastException -> 0x02aa }
            r0.<init>(r4, r3)     // Catch:{ ClassNotFoundException -> 0x02b5, InvocationTargetException -> 0x02b2, InstantiationException -> 0x02af, IllegalAccessException -> 0x02ac, ClassCastException -> 0x02aa }
            throw r0     // Catch:{ ClassNotFoundException -> 0x02b5, InvocationTargetException -> 0x02b2, InstantiationException -> 0x02af, IllegalAccessException -> 0x02ac, ClassCastException -> 0x02aa }
        L_0x0319:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = r18.getPositionDescription()
            r3.append(r4)
            java.lang.String r4 = ": Class is not a LayoutManager "
            r3.append(r4)
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            r2.<init>(r1, r0)
            throw r2
        L_0x0337:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = r18.getPositionDescription()
            r3.append(r4)
            java.lang.String r4 = ": Cannot access non-public constructor "
            r3.append(r4)
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            r2.<init>(r1, r0)
            throw r2
        L_0x0355:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = r18.getPositionDescription()
            r4.append(r5)
            r4.append(r2)
            r4.append(r1)
            java.lang.String r1 = r4.toString()
            r3.<init>(r1, r0)
            throw r3
        L_0x0371:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = r18.getPositionDescription()
            r4.append(r5)
            r4.append(r2)
            r4.append(r1)
            java.lang.String r1 = r4.toString()
            r3.<init>(r1, r0)
            throw r3
        L_0x038d:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = r18.getPositionDescription()
            r3.append(r4)
            java.lang.String r4 = ": Unable to find LayoutManager "
            r3.append(r4)
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            r2.<init>(r1, r0)
            throw r2
        L_0x03ab:
            int[] r3 = NESTED_SCROLLING_ATTRS
            android.content.res.TypedArray r0 = r8.obtainStyledAttributes(r9, r3, r10, r12)
            r1 = r16
            r2 = r17
            r4 = r18
            r5 = r0
            r6 = r19
            androidx.core.view.C0144b0.n(r1, r2, r3, r4, r5, r6)
            boolean r1 = r0.getBoolean(r12, r11)
            r0.recycle()
            r7.setNestedScrollingEnabled(r1)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1 = 2131297018(0x7f0902fa, float:1.821197E38)
            r7.setTag(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public void addItemDecoration(Q q2, int i2) {
        V v2 = this.mLayout;
        if (v2 != null) {
            v2.assertNotInLayoutOrScroll("Cannot add item decoration during a scroll  or layout");
        }
        if (this.mItemDecorations.isEmpty()) {
            setWillNotDraw(false);
        }
        if (i2 < 0) {
            this.mItemDecorations.add(q2);
        } else {
            this.mItemDecorations.add(i2, q2);
        }
        markItemDecorInsetsDirty();
        requestLayout();
    }

    public boolean dispatchNestedPreScroll(int i2, int i3, int[] iArr, int[] iArr2, int i4) {
        return getScrollingChildHelper().c(i2, i3, iArr, iArr2, i4);
    }

    public boolean dispatchNestedScroll(int i2, int i3, int i4, int i5, int[] iArr) {
        return getScrollingChildHelper().e(i2, i3, i4, i5, iArr, 0, (int[]) null);
    }

    public o0 findViewHolderForPosition(int i2, boolean z2) {
        int h2 = this.mChildHelper.h();
        o0 o0Var = null;
        for (int i3 = 0; i3 < h2; i3++) {
            o0 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.g(i3));
            if (childViewHolderInt != null && !childViewHolderInt.isRemoved()) {
                if (z2) {
                    if (childViewHolderInt.mPosition != i2) {
                        continue;
                    }
                } else if (childViewHolderInt.getLayoutPosition() != i2) {
                    continue;
                }
                if (!this.mChildHelper.k(childViewHolderInt.itemView)) {
                    return childViewHolderInt;
                }
                o0Var = childViewHolderInt;
            }
        }
        return o0Var;
    }

    public boolean hasNestedScrollingParent(int i2) {
        return getScrollingChildHelper().g(i2);
    }

    public void onExitLayoutOrScroll(boolean z2) {
        int i2 = this.mLayoutOrScrollCounter - 1;
        this.mLayoutOrScrollCounter = i2;
        if (i2 >= 1) {
            return;
        }
        if (!sDebugAssertionsEnabled || i2 >= 0) {
            this.mLayoutOrScrollCounter = 0;
            if (z2) {
                int i3 = this.mEatenAccessibilityChangeFlags;
                this.mEatenAccessibilityChangeFlags = 0;
                if (i3 != 0 && isAccessibilityEnabled()) {
                    AccessibilityEvent obtain = AccessibilityEvent.obtain();
                    obtain.setEventType(2048);
                    obtain.setContentChangeTypes(i3);
                    sendAccessibilityEventUnchecked(obtain);
                }
                dispatchPendingImportantForAccessibilityChanges();
                return;
            }
            return;
        }
        throw new IllegalStateException(a.o(this, new StringBuilder("layout or scroll counter cannot go below zero.Some calls are not matching")));
    }

    public void smoothScrollBy(int i2, int i3, Interpolator interpolator) {
        smoothScrollBy(i2, i3, interpolator, Integer.MIN_VALUE);
    }

    public boolean startNestedScroll(int i2, int i3) {
        return getScrollingChildHelper().h(i2, i3);
    }

    public void stopNestedScroll(int i2) {
        getScrollingChildHelper().i(i2);
    }

    public boolean dispatchNestedScroll(int i2, int i3, int i4, int i5, int[] iArr, int i6) {
        return getScrollingChildHelper().e(i2, i3, i4, i5, iArr, i6, (int[]) null);
    }

    public void smoothScrollBy(int i2, int i3, Interpolator interpolator, int i4) {
        smoothScrollBy(i2, i3, interpolator, i4, false);
    }

    public void smoothScrollBy(int i2, int i3, Interpolator interpolator, int i4, boolean z2) {
        V v2 = this.mLayout;
        if (v2 == null) {
            Log.e(TAG, "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else if (!this.mLayoutSuppressed) {
            int i5 = 0;
            if (!v2.canScrollHorizontally()) {
                i2 = 0;
            }
            if (!this.mLayout.canScrollVertically()) {
                i3 = 0;
            }
            if (i2 != 0 || i3 != 0) {
                if (i4 == Integer.MIN_VALUE || i4 > 0) {
                    if (z2) {
                        if (i2 != 0) {
                            i5 = 1;
                        }
                        if (i3 != 0) {
                            i5 |= 2;
                        }
                        startNestedScroll(i5, 1);
                    }
                    this.mViewFlinger.c(i2, i3, interpolator, i4);
                    return;
                }
                scrollBy(i2, i3);
            }
        }
    }

    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        V v2 = this.mLayout;
        if (v2 != null) {
            return v2.generateLayoutParams(layoutParams);
        }
        throw new IllegalStateException(a.o(this, new StringBuilder("RecyclerView has no LayoutManager")));
    }
}
