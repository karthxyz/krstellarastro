package androidx.coordinatorlayout.widget;

import A.a;
import A.i;
import D.b;
import H0.D;
import J.c;
import J.e;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.C0144b0;
import androidx.core.view.C0176u;
import androidx.core.view.C0177v;
import androidx.core.view.C0178w;
import androidx.core.view.C0179x;
import androidx.core.view.L0;
import androidx.core.view.M;
import androidx.core.view.O;
import com.guruvashishta.brahmaved.R;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;
import p.C0384k;
import x.C0469a;

public class CoordinatorLayout extends ViewGroup implements C0176u, C0177v {
    static final Class<?>[] CONSTRUCTOR_PARAMS = {Context.class, AttributeSet.class};
    static final int EVENT_NESTED_SCROLL = 1;
    static final int EVENT_PRE_DRAW = 0;
    static final int EVENT_VIEW_REMOVED = 2;
    static final String TAG = "CoordinatorLayout";
    static final Comparator<View> TOP_SORTED_CHILDREN_COMPARATOR = new D(5);
    private static final int TYPE_ON_INTERCEPT = 0;
    private static final int TYPE_ON_TOUCH = 1;
    static final String WIDGET_PACKAGE_NAME;
    static final ThreadLocal<Map<String, Constructor<c>>> sConstructors = new ThreadLocal<>();
    private static final c sRectPool = new e(12);
    private C0179x mApplyWindowInsetsListener;
    private final int[] mBehaviorConsumed = new int[2];
    private View mBehaviorTouchView;
    private final i mChildDag = new i();
    private final List<View> mDependencySortedChildren = new ArrayList();
    private boolean mDisallowInterceptReset;
    private boolean mDrawStatusBarBackground;
    private boolean mIsAttachedToWindow;
    private int[] mKeylines;
    private L0 mLastInsets;
    private boolean mNeedsPreDrawListener;
    private final C0178w mNestedScrollingParentHelper = new Object();
    private View mNestedScrollingTarget;
    private final int[] mNestedScrollingV2ConsumedCompat = new int[2];
    ViewGroup.OnHierarchyChangeListener mOnHierarchyChangeListener;
    private g mOnPreDrawListener;
    private Paint mScrimPaint;
    private Drawable mStatusBarBackground;
    private final List<View> mTempDependenciesList = new ArrayList();
    private final List<View> mTempList1 = new ArrayList();

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v5, resolved type: java.lang.Class<?>[]} */
    /* JADX WARNING: Multi-variable type inference failed */
    static {
        /*
            java.lang.Class<androidx.coordinatorlayout.widget.CoordinatorLayout> r0 = androidx.coordinatorlayout.widget.CoordinatorLayout.class
            java.lang.Package r0 = r0.getPackage()
            if (r0 == 0) goto L_0x000d
            java.lang.String r0 = r0.getName()
            goto L_0x000e
        L_0x000d:
            r0 = 0
        L_0x000e:
            WIDGET_PACKAGE_NAME = r0
            H0.D r0 = new H0.D
            r1 = 5
            r0.<init>(r1)
            TOP_SORTED_CHILDREN_COMPARATOR = r0
            r0 = 2
            java.lang.Class[] r0 = new java.lang.Class[r0]
            java.lang.Class<android.content.Context> r1 = android.content.Context.class
            r2 = 0
            r0[r2] = r1
            java.lang.Class<android.util.AttributeSet> r1 = android.util.AttributeSet.class
            r2 = 1
            r0[r2] = r1
            CONSTRUCTOR_PARAMS = r0
            java.lang.ThreadLocal r0 = new java.lang.ThreadLocal
            r0.<init>()
            sConstructors = r0
            J.e r0 = new J.e
            r1 = 12
            r0.<init>(r1)
            sRectPool = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.<clinit>():void");
    }

    /* JADX WARNING: type inference failed for: r2v6, types: [androidx.core.view.w, java.lang.Object] */
    public CoordinatorLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.coordinatorLayoutStyle);
        int[] iArr = C0469a.f5898a;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, R.attr.coordinatorLayoutStyle, 0);
        if (Build.VERSION.SDK_INT >= 29) {
            saveAttributeDataForStyleable(context, iArr, attributeSet, obtainStyledAttributes, R.attr.coordinatorLayoutStyle, 0);
        }
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            Resources resources = context.getResources();
            this.mKeylines = resources.getIntArray(resourceId);
            float f2 = resources.getDisplayMetrics().density;
            int length = this.mKeylines.length;
            for (int i2 = 0; i2 < length; i2++) {
                int[] iArr2 = this.mKeylines;
                iArr2[i2] = (int) (((float) iArr2[i2]) * f2);
            }
        }
        this.mStatusBarBackground = obtainStyledAttributes.getDrawable(1);
        obtainStyledAttributes.recycle();
        j();
        super.setOnHierarchyChangeListener(new e(this));
        WeakHashMap weakHashMap = C0144b0.f2916a;
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }

    public static Rect a() {
        Rect rect = (Rect) sRectPool.b();
        return rect == null ? new Rect() : rect;
    }

    public static void c(int i2, Rect rect, Rect rect2, f fVar, int i3, int i4) {
        int i5;
        int i6;
        int i7 = fVar.f2819c;
        if (i7 == 0) {
            i7 = 17;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i7, i2);
        int i8 = fVar.f2820d;
        if ((i8 & 7) == 0) {
            i8 |= 8388611;
        }
        if ((i8 & 112) == 0) {
            i8 |= 48;
        }
        int absoluteGravity2 = Gravity.getAbsoluteGravity(i8, i2);
        int i9 = absoluteGravity & 7;
        int i10 = absoluteGravity & 112;
        int i11 = absoluteGravity2 & 7;
        int i12 = absoluteGravity2 & 112;
        if (i11 == 1) {
            i5 = rect.left + (rect.width() / 2);
        } else if (i11 != 5) {
            i5 = rect.left;
        } else {
            i5 = rect.right;
        }
        if (i12 == 16) {
            i6 = rect.top + (rect.height() / 2);
        } else if (i12 != 80) {
            i6 = rect.top;
        } else {
            i6 = rect.bottom;
        }
        if (i9 == 1) {
            i5 -= i3 / 2;
        } else if (i9 != 5) {
            i5 -= i3;
        }
        if (i10 == 16) {
            i6 -= i4 / 2;
        } else if (i10 != 80) {
            i6 -= i4;
        }
        rect2.set(i5, i6, i3 + i5, i4 + i6);
    }

    public static void h(int i2, View view) {
        f fVar = (f) view.getLayoutParams();
        int i3 = fVar.f2824i;
        if (i3 != i2) {
            WeakHashMap weakHashMap = C0144b0.f2916a;
            view.offsetLeftAndRight(i2 - i3);
            fVar.f2824i = i2;
        }
    }

    public static void i(int i2, View view) {
        f fVar = (f) view.getLayoutParams();
        int i3 = fVar.f2825j;
        if (i3 != i2) {
            WeakHashMap weakHashMap = C0144b0.f2916a;
            view.offsetTopAndBottom(i2 - i3);
            fVar.f2825j = i2;
        }
    }

    public static c parseBehavior(Context context, AttributeSet attributeSet, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith(".")) {
            str = context.getPackageName() + str;
        } else if (str.indexOf(46) < 0) {
            String str2 = WIDGET_PACKAGE_NAME;
            if (!TextUtils.isEmpty(str2)) {
                str = str2 + '.' + str;
            }
        }
        try {
            ThreadLocal<Map<String, Constructor<c>>> threadLocal = sConstructors;
            Map map = threadLocal.get();
            if (map == null) {
                map = new HashMap();
                threadLocal.set(map);
            }
            Constructor<?> constructor = (Constructor) map.get(str);
            if (constructor == null) {
                constructor = Class.forName(str, false, context.getClassLoader()).getConstructor(CONSTRUCTOR_PARAMS);
                constructor.setAccessible(true);
                map.put(str, constructor);
            }
            return (c) constructor.newInstance(new Object[]{context, attributeSet});
        } catch (Exception e2) {
            throw new RuntimeException(a.r("Could not inflate Behavior subclass ", str), e2);
        }
    }

    public void addPreDrawListener() {
        if (this.mIsAttachedToWindow) {
            if (this.mOnPreDrawListener == null) {
                this.mOnPreDrawListener = new g(this);
            }
            getViewTreeObserver().addOnPreDrawListener(this.mOnPreDrawListener);
        }
        this.mNeedsPreDrawListener = true;
    }

    public final void b(f fVar, Rect rect, int i2, int i3) {
        int width = getWidth();
        int height = getHeight();
        int max = Math.max(getPaddingLeft() + fVar.leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i2) - fVar.rightMargin));
        int max2 = Math.max(getPaddingTop() + fVar.topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i3) - fVar.bottomMargin));
        rect.set(max, max2, i2 + max, i3 + max2);
    }

    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof f) && super.checkLayoutParams(layoutParams);
    }

    public final int d(int i2) {
        StringBuilder sb;
        int[] iArr = this.mKeylines;
        if (iArr == null) {
            sb = new StringBuilder("No keylines defined for ");
            sb.append(this);
            sb.append(" - attempted index lookup ");
            sb.append(i2);
        } else if (i2 >= 0 && i2 < iArr.length) {
            return iArr[i2];
        } else {
            sb = new StringBuilder("Keyline index ");
            sb.append(i2);
            sb.append(" out of range for ");
            sb.append(this);
        }
        Log.e(TAG, sb.toString());
        return 0;
    }

    public void dispatchDependentViewsChanged(View view) {
        List list = (List) this.mChildDag.f2836b.get(view);
        if (list != null && !list.isEmpty()) {
            for (int i2 = 0; i2 < list.size(); i2++) {
                View view2 = (View) list.get(i2);
                c cVar = ((f) view2.getLayoutParams()).f2817a;
                if (cVar != null) {
                    cVar.onDependentViewChanged(this, view2, view);
                }
            }
        }
    }

    public boolean doViewsOverlap(View view, View view2) {
        boolean z2;
        boolean z3;
        boolean z4 = false;
        if (view.getVisibility() != 0 || view2.getVisibility() != 0) {
            return false;
        }
        Rect a3 = a();
        if (view.getParent() != this) {
            z2 = true;
        } else {
            z2 = false;
        }
        getChildRect(view, z2, a3);
        Rect a4 = a();
        if (view2.getParent() != this) {
            z3 = true;
        } else {
            z3 = false;
        }
        getChildRect(view2, z3, a4);
        try {
            if (a3.left <= a4.right && a3.top <= a4.bottom && a3.right >= a4.left && a3.bottom >= a4.top) {
                z4 = true;
            }
            return z4;
        } finally {
            a3.setEmpty();
            c cVar = sRectPool;
            cVar.a(a3);
            a4.setEmpty();
            cVar.a(a4);
        }
    }

    public boolean drawChild(Canvas canvas, View view, long j2) {
        f fVar = (f) view.getLayoutParams();
        c cVar = fVar.f2817a;
        if (cVar != null) {
            float scrimOpacity = cVar.getScrimOpacity(this, view);
            if (scrimOpacity > 0.0f) {
                if (this.mScrimPaint == null) {
                    this.mScrimPaint = new Paint();
                }
                this.mScrimPaint.setColor(fVar.f2817a.getScrimColor(this, view));
                Paint paint = this.mScrimPaint;
                int round = Math.round(scrimOpacity * 255.0f);
                if (round < 0) {
                    round = 0;
                } else if (round > 255) {
                    round = 255;
                }
                paint.setAlpha(round);
                int save = canvas.save();
                if (view.isOpaque()) {
                    canvas.clipRect((float) view.getLeft(), (float) view.getTop(), (float) view.getRight(), (float) view.getBottom(), Region.Op.DIFFERENCE);
                }
                canvas.drawRect((float) getPaddingLeft(), (float) getPaddingTop(), (float) (getWidth() - getPaddingRight()), (float) (getHeight() - getPaddingBottom()), this.mScrimPaint);
                canvas.restoreToCount(save);
            }
        }
        return super.drawChild(canvas, view, j2);
    }

    public void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.mStatusBarBackground;
        if (drawable != null && drawable.isStateful() && drawable.setState(drawableState)) {
            invalidate();
        }
    }

    public final boolean e(MotionEvent motionEvent, int i2) {
        boolean z2;
        boolean z3;
        int i3;
        MotionEvent motionEvent2 = motionEvent;
        int i4 = i2;
        int actionMasked = motionEvent.getActionMasked();
        List<View> list = this.mTempList1;
        list.clear();
        boolean isChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i5 = childCount - 1; i5 >= 0; i5--) {
            if (isChildrenDrawingOrderEnabled) {
                i3 = getChildDrawingOrder(childCount, i5);
            } else {
                i3 = i5;
            }
            list.add(getChildAt(i3));
        }
        Comparator<View> comparator = TOP_SORTED_CHILDREN_COMPARATOR;
        if (comparator != null) {
            Collections.sort(list, comparator);
        }
        int size = list.size();
        MotionEvent motionEvent3 = null;
        boolean z4 = false;
        boolean z5 = false;
        for (int i6 = 0; i6 < size; i6++) {
            View view = list.get(i6);
            f fVar = (f) view.getLayoutParams();
            c cVar = fVar.f2817a;
            boolean z6 = true;
            if ((!z4 && !z5) || actionMasked == 0) {
                if (!z4 && cVar != null) {
                    if (i4 == 0) {
                        z4 = cVar.onInterceptTouchEvent(this, view, motionEvent2);
                    } else if (i4 == 1) {
                        z4 = cVar.onTouchEvent(this, view, motionEvent2);
                    }
                    if (z4) {
                        this.mBehaviorTouchView = view;
                    }
                }
                c cVar2 = fVar.f2817a;
                if (cVar2 == null) {
                    fVar.f2828m = false;
                }
                boolean z7 = fVar.f2828m;
                if (z7) {
                    z2 = true;
                } else {
                    if (cVar2 != null) {
                        z3 = cVar2.blocksInteractionBelow(this, view);
                    } else {
                        z3 = false;
                    }
                    z2 = z3 | z7;
                    fVar.f2828m = z2;
                }
                if (!z2 || z7) {
                    z6 = false;
                }
                if (z2 && !z6) {
                    break;
                }
                z5 = z6;
            } else if (cVar != null) {
                if (motionEvent3 == null) {
                    long uptimeMillis = SystemClock.uptimeMillis();
                    motionEvent3 = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                }
                if (i4 == 0) {
                    cVar.onInterceptTouchEvent(this, view, motionEvent3);
                } else if (i4 == 1) {
                    cVar.onTouchEvent(this, view, motionEvent3);
                }
            }
        }
        list.clear();
        return z4;
    }

    public void ensurePreDrawListener() {
        int childCount = getChildCount();
        boolean z2 = false;
        int i2 = 0;
        loop0:
        while (true) {
            if (i2 >= childCount) {
                break;
            }
            View childAt = getChildAt(i2);
            C0384k kVar = this.mChildDag.f2836b;
            int i3 = kVar.f5282f;
            for (int i4 = 0; i4 < i3; i4++) {
                ArrayList arrayList = (ArrayList) kVar.i(i4);
                if (arrayList != null && arrayList.contains(childAt)) {
                    z2 = true;
                    break loop0;
                }
            }
            i2++;
        }
        if (z2 == this.mNeedsPreDrawListener) {
            return;
        }
        if (z2) {
            addPreDrawListener();
        } else {
            removePreDrawListener();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:59:0x00ef, code lost:
        if ((android.view.Gravity.getAbsoluteGravity(r4.f2823h, r8) & r9) == r9) goto L_0x00fc;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void f() {
        /*
            r11 = this;
            java.util.List<android.view.View> r0 = r11.mDependencySortedChildren
            r0.clear()
            androidx.coordinatorlayout.widget.i r0 = r11.mChildDag
            p.k r1 = r0.f2836b
            int r2 = r1.f5282f
            r3 = 0
            r4 = r3
        L_0x000d:
            if (r4 >= r2) goto L_0x0022
            java.lang.Object r5 = r1.i(r4)
            java.util.ArrayList r5 = (java.util.ArrayList) r5
            if (r5 == 0) goto L_0x001f
            r5.clear()
            J.d r6 = r0.f2835a
            r6.a(r5)
        L_0x001f:
            int r4 = r4 + 1
            goto L_0x000d
        L_0x0022:
            r1.clear()
            int r0 = r11.getChildCount()
            r1 = r3
        L_0x002a:
            if (r1 >= r0) goto L_0x0174
            android.view.View r2 = r11.getChildAt(r1)
            androidx.coordinatorlayout.widget.f r4 = r11.getResolvedLayoutParams(r2)
            int r5 = r4.f2822f
            r6 = -1
            r7 = 0
            if (r5 != r6) goto L_0x0040
            r4.f2827l = r7
            r4.f2826k = r7
            goto L_0x00b8
        L_0x0040:
            android.view.View r6 = r4.f2826k
            if (r6 == 0) goto L_0x006c
            int r6 = r6.getId()
            if (r6 == r5) goto L_0x004b
            goto L_0x006c
        L_0x004b:
            android.view.View r6 = r4.f2826k
            android.view.ViewParent r8 = r6.getParent()
        L_0x0051:
            if (r8 == r11) goto L_0x0069
            if (r8 == 0) goto L_0x0064
            if (r8 != r2) goto L_0x0058
            goto L_0x0064
        L_0x0058:
            boolean r9 = r8 instanceof android.view.View
            if (r9 == 0) goto L_0x005f
            r6 = r8
            android.view.View r6 = (android.view.View) r6
        L_0x005f:
            android.view.ViewParent r8 = r8.getParent()
            goto L_0x0051
        L_0x0064:
            r4.f2827l = r7
            r4.f2826k = r7
            goto L_0x006c
        L_0x0069:
            r4.f2827l = r6
            goto L_0x00b8
        L_0x006c:
            android.view.View r6 = r11.findViewById(r5)
            r4.f2826k = r6
            if (r6 == 0) goto L_0x00b1
            if (r6 != r11) goto L_0x0089
            boolean r5 = r11.isInEditMode()
            if (r5 == 0) goto L_0x0081
        L_0x007c:
            r4.f2827l = r7
            r4.f2826k = r7
            goto L_0x00b8
        L_0x0081:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "View can not be anchored to the the parent CoordinatorLayout"
            r0.<init>(r1)
            throw r0
        L_0x0089:
            android.view.ViewParent r5 = r6.getParent()
        L_0x008d:
            if (r5 == r11) goto L_0x00ae
            if (r5 == 0) goto L_0x00ae
            if (r5 != r2) goto L_0x00a2
            boolean r5 = r11.isInEditMode()
            if (r5 == 0) goto L_0x009a
            goto L_0x007c
        L_0x009a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Anchor must not be a descendant of the anchored view"
            r0.<init>(r1)
            throw r0
        L_0x00a2:
            boolean r8 = r5 instanceof android.view.View
            if (r8 == 0) goto L_0x00a9
            r6 = r5
            android.view.View r6 = (android.view.View) r6
        L_0x00a9:
            android.view.ViewParent r5 = r5.getParent()
            goto L_0x008d
        L_0x00ae:
            r4.f2827l = r6
            goto L_0x00b8
        L_0x00b1:
            boolean r6 = r11.isInEditMode()
            if (r6 == 0) goto L_0x0150
            goto L_0x007c
        L_0x00b8:
            androidx.coordinatorlayout.widget.i r5 = r11.mChildDag
            p.k r5 = r5.f2836b
            boolean r6 = r5.containsKey(r2)
            if (r6 != 0) goto L_0x00c5
            r5.put(r2, r7)
        L_0x00c5:
            r5 = r3
        L_0x00c6:
            if (r5 >= r0) goto L_0x014c
            if (r5 != r1) goto L_0x00cc
            goto L_0x0141
        L_0x00cc:
            android.view.View r6 = r11.getChildAt(r5)
            android.view.View r8 = r4.f2827l
            if (r6 == r8) goto L_0x00fc
            java.util.WeakHashMap r8 = androidx.core.view.C0144b0.f2916a
            int r8 = r11.getLayoutDirection()
            android.view.ViewGroup$LayoutParams r9 = r6.getLayoutParams()
            androidx.coordinatorlayout.widget.f r9 = (androidx.coordinatorlayout.widget.f) r9
            int r9 = r9.g
            int r9 = android.view.Gravity.getAbsoluteGravity(r9, r8)
            if (r9 == 0) goto L_0x00f2
            int r10 = r4.f2823h
            int r8 = android.view.Gravity.getAbsoluteGravity(r10, r8)
            r8 = r8 & r9
            if (r8 != r9) goto L_0x00f2
            goto L_0x00fc
        L_0x00f2:
            androidx.coordinatorlayout.widget.c r8 = r4.f2817a
            if (r8 == 0) goto L_0x0141
            boolean r8 = r8.layoutDependsOn(r11, r2, r6)
            if (r8 == 0) goto L_0x0141
        L_0x00fc:
            androidx.coordinatorlayout.widget.i r8 = r11.mChildDag
            p.k r8 = r8.f2836b
            boolean r8 = r8.containsKey(r6)
            if (r8 != 0) goto L_0x0113
            androidx.coordinatorlayout.widget.i r8 = r11.mChildDag
            p.k r8 = r8.f2836b
            boolean r9 = r8.containsKey(r6)
            if (r9 != 0) goto L_0x0113
            r8.put(r6, r7)
        L_0x0113:
            androidx.coordinatorlayout.widget.i r8 = r11.mChildDag
            p.k r9 = r8.f2836b
            boolean r10 = r9.containsKey(r6)
            if (r10 == 0) goto L_0x0144
            boolean r10 = r9.containsKey(r2)
            if (r10 == 0) goto L_0x0144
            java.lang.Object r10 = r9.get(r6)
            java.util.ArrayList r10 = (java.util.ArrayList) r10
            if (r10 != 0) goto L_0x013e
            J.d r8 = r8.f2835a
            java.lang.Object r8 = r8.b()
            java.util.ArrayList r8 = (java.util.ArrayList) r8
            if (r8 != 0) goto L_0x013a
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
        L_0x013a:
            r10 = r8
            r9.put(r6, r10)
        L_0x013e:
            r10.add(r2)
        L_0x0141:
            int r5 = r5 + 1
            goto L_0x00c6
        L_0x0144:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "All nodes must be present in the graph before being added as an edge"
            r0.<init>(r1)
            throw r0
        L_0x014c:
            int r1 = r1 + 1
            goto L_0x002a
        L_0x0150:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Could not find CoordinatorLayout descendant view with id "
            r1.<init>(r3)
            android.content.res.Resources r3 = r11.getResources()
            java.lang.String r3 = r3.getResourceName(r5)
            r1.append(r3)
            java.lang.String r3 = " to anchor view "
            r1.append(r3)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x0174:
            java.util.List<android.view.View> r0 = r11.mDependencySortedChildren
            androidx.coordinatorlayout.widget.i r1 = r11.mChildDag
            java.util.ArrayList r2 = r1.f2837c
            r2.clear()
            java.util.HashSet r4 = r1.f2838d
            r4.clear()
            p.k r5 = r1.f2836b
            int r6 = r5.f5282f
        L_0x0186:
            if (r3 >= r6) goto L_0x0192
            java.lang.Object r7 = r5.f(r3)
            r1.a(r7, r2, r4)
            int r3 = r3 + 1
            goto L_0x0186
        L_0x0192:
            r0.addAll(r2)
            java.util.List<android.view.View> r0 = r11.mDependencySortedChildren
            java.util.Collections.reverse(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.f():void");
    }

    public final void g(boolean z2) {
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            c cVar = ((f) childAt.getLayoutParams()).f2817a;
            if (cVar != null) {
                long uptimeMillis = SystemClock.uptimeMillis();
                MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                if (z2) {
                    cVar.onInterceptTouchEvent(this, childAt, obtain);
                } else {
                    cVar.onTouchEvent(this, childAt, obtain);
                }
                obtain.recycle();
            }
        }
        for (int i3 = 0; i3 < childCount; i3++) {
            ((f) getChildAt(i3).getLayoutParams()).f2828m = false;
        }
        this.mBehaviorTouchView = null;
        this.mDisallowInterceptReset = false;
    }

    public void getChildRect(View view, boolean z2, Rect rect) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z2) {
            getDescendantRect(view, rect);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    public List<View> getDependencies(View view) {
        C0384k kVar = this.mChildDag.f2836b;
        int i2 = kVar.f5282f;
        ArrayList arrayList = null;
        for (int i3 = 0; i3 < i2; i3++) {
            ArrayList arrayList2 = (ArrayList) kVar.i(i3);
            if (arrayList2 != null && arrayList2.contains(view)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(kVar.f(i3));
            }
        }
        this.mTempDependenciesList.clear();
        if (arrayList != null) {
            this.mTempDependenciesList.addAll(arrayList);
        }
        return this.mTempDependenciesList;
    }

    public final List<View> getDependencySortedChildren() {
        f();
        return Collections.unmodifiableList(this.mDependencySortedChildren);
    }

    public List<View> getDependents(View view) {
        List list = (List) this.mChildDag.f2836b.get(view);
        this.mTempDependenciesList.clear();
        if (list != null) {
            this.mTempDependenciesList.addAll(list);
        }
        return this.mTempDependenciesList;
    }

    public void getDescendantRect(View view, Rect rect) {
        ThreadLocal threadLocal = j.f2839a;
        rect.set(0, 0, view.getWidth(), view.getHeight());
        ThreadLocal threadLocal2 = j.f2839a;
        Matrix matrix = (Matrix) threadLocal2.get();
        if (matrix == null) {
            matrix = new Matrix();
            threadLocal2.set(matrix);
        } else {
            matrix.reset();
        }
        j.a(this, view, matrix);
        ThreadLocal threadLocal3 = j.f2840b;
        RectF rectF = (RectF) threadLocal3.get();
        if (rectF == null) {
            rectF = new RectF();
            threadLocal3.set(rectF);
        }
        rectF.set(rect);
        matrix.mapRect(rectF);
        rect.set((int) (rectF.left + 0.5f), (int) (rectF.top + 0.5f), (int) (rectF.right + 0.5f), (int) (rectF.bottom + 0.5f));
    }

    public void getDesiredAnchoredChildRect(View view, int i2, Rect rect, Rect rect2) {
        f fVar = (f) view.getLayoutParams();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        c(i2, rect, rect2, fVar, measuredWidth, measuredHeight);
        b(fVar, rect2, measuredWidth, measuredHeight);
    }

    public void getLastChildRect(View view, Rect rect) {
        rect.set(((f) view.getLayoutParams()).f2831q);
    }

    public final L0 getLastWindowInsets() {
        return this.mLastInsets;
    }

    public int getNestedScrollAxes() {
        C0178w wVar = this.mNestedScrollingParentHelper;
        return wVar.f2982b | wVar.f2981a;
    }

    public f getResolvedLayoutParams(View view) {
        f fVar = (f) view.getLayoutParams();
        if (!fVar.f2818b) {
            if (view instanceof b) {
                c behavior = ((b) view).getBehavior();
                if (behavior == null) {
                    Log.e(TAG, "Attached behavior class is null");
                }
                fVar.b(behavior);
            } else {
                d dVar = null;
                for (Class cls = view.getClass(); cls != null; cls = cls.getSuperclass()) {
                    dVar = (d) cls.getAnnotation(d.class);
                    if (dVar != null) {
                        break;
                    }
                }
                if (dVar != null) {
                    try {
                        fVar.b((c) dVar.value().getDeclaredConstructor((Class[]) null).newInstance((Object[]) null));
                    } catch (Exception e2) {
                        Log.e(TAG, "Default behavior class " + dVar.value().getName() + " could not be instantiated. Did you forget a default constructor?", e2);
                    }
                }
            }
            fVar.f2818b = true;
        }
        return fVar;
    }

    public Drawable getStatusBarBackground() {
        return this.mStatusBarBackground;
    }

    public int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingBottom() + getPaddingTop());
    }

    public int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingRight() + getPaddingLeft());
    }

    public boolean isPointInChildBounds(View view, int i2, int i3) {
        Rect a3 = a();
        getDescendantRect(view, a3);
        try {
            return a3.contains(i2, i3);
        } finally {
            a3.setEmpty();
            sRectPool.a(a3);
        }
    }

    public final void j() {
        WeakHashMap weakHashMap = C0144b0.f2916a;
        if (getFitsSystemWindows()) {
            if (this.mApplyWindowInsetsListener == null) {
                this.mApplyWindowInsetsListener = new a(this);
            }
            O.u(this, this.mApplyWindowInsetsListener);
            setSystemUiVisibility(1280);
            return;
        }
        O.u(this, (C0179x) null);
    }

    public void offsetChildToAnchor(View view, int i2) {
        c cVar;
        f fVar = (f) view.getLayoutParams();
        if (fVar.f2826k != null) {
            Rect a3 = a();
            Rect a4 = a();
            Rect a5 = a();
            getDescendantRect(fVar.f2826k, a3);
            boolean z2 = false;
            getChildRect(view, false, a4);
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            c(i2, a3, a5, fVar, measuredWidth, measuredHeight);
            if (!(a5.left == a4.left && a5.top == a4.top)) {
                z2 = true;
            }
            b(fVar, a5, measuredWidth, measuredHeight);
            int i3 = a5.left - a4.left;
            int i4 = a5.top - a4.top;
            if (i3 != 0) {
                WeakHashMap weakHashMap = C0144b0.f2916a;
                view.offsetLeftAndRight(i3);
            }
            if (i4 != 0) {
                WeakHashMap weakHashMap2 = C0144b0.f2916a;
                view.offsetTopAndBottom(i4);
            }
            if (z2 && (cVar = fVar.f2817a) != null) {
                cVar.onDependentViewChanged(this, view, fVar.f2826k);
            }
            a3.setEmpty();
            c cVar2 = sRectPool;
            cVar2.a(a3);
            a4.setEmpty();
            cVar2.a(a4);
            a5.setEmpty();
            cVar2.a(a5);
        }
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        g(false);
        if (this.mNeedsPreDrawListener) {
            if (this.mOnPreDrawListener == null) {
                this.mOnPreDrawListener = new g(this);
            }
            getViewTreeObserver().addOnPreDrawListener(this.mOnPreDrawListener);
        }
        if (this.mLastInsets == null) {
            WeakHashMap weakHashMap = C0144b0.f2916a;
            if (getFitsSystemWindows()) {
                M.c(this);
            }
        }
        this.mIsAttachedToWindow = true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:83:0x01cb  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x01e3  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onChildViewsChanged(int r19) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            r4 = 80
            r5 = 48
            r6 = 1
            java.util.WeakHashMap r7 = androidx.core.view.C0144b0.f2916a
            int r7 = r18.getLayoutDirection()
            java.util.List<android.view.View> r8 = r0.mDependencySortedChildren
            int r8 = r8.size()
            android.graphics.Rect r9 = a()
            android.graphics.Rect r10 = a()
            android.graphics.Rect r11 = a()
            r13 = 0
        L_0x0022:
            if (r13 >= r8) goto L_0x0228
            java.util.List<android.view.View> r14 = r0.mDependencySortedChildren
            java.lang.Object r14 = r14.get(r13)
            android.view.View r14 = (android.view.View) r14
            android.view.ViewGroup$LayoutParams r15 = r14.getLayoutParams()
            androidx.coordinatorlayout.widget.f r15 = (androidx.coordinatorlayout.widget.f) r15
            if (r1 != 0) goto L_0x0042
            int r12 = r14.getVisibility()
            r2 = 8
            if (r12 != r2) goto L_0x0042
            r3 = r8
            r12 = 0
            r15 = 5
            r8 = r6
            goto L_0x021f
        L_0x0042:
            r2 = 0
        L_0x0043:
            if (r2 >= r13) goto L_0x0056
            java.util.List<android.view.View> r12 = r0.mDependencySortedChildren
            java.lang.Object r12 = r12.get(r2)
            android.view.View r12 = (android.view.View) r12
            android.view.View r3 = r15.f2827l
            if (r3 != r12) goto L_0x0054
            r0.offsetChildToAnchor(r14, r7)
        L_0x0054:
            int r2 = r2 + r6
            goto L_0x0043
        L_0x0056:
            r0.getChildRect(r14, r6, r10)
            int r2 = r15.g
            if (r2 == 0) goto L_0x00ad
            boolean r2 = r10.isEmpty()
            if (r2 != 0) goto L_0x00ad
            int r2 = r15.g
            int r2 = android.view.Gravity.getAbsoluteGravity(r2, r7)
            r3 = r2 & 112(0x70, float:1.57E-43)
            if (r3 == r5) goto L_0x0080
            if (r3 == r4) goto L_0x0070
            goto L_0x008a
        L_0x0070:
            int r3 = r9.bottom
            int r12 = r18.getHeight()
            int r6 = r10.top
            int r12 = r12 - r6
            int r3 = java.lang.Math.max(r3, r12)
            r9.bottom = r3
            goto L_0x008a
        L_0x0080:
            int r3 = r9.top
            int r6 = r10.bottom
            int r3 = java.lang.Math.max(r3, r6)
            r9.top = r3
        L_0x008a:
            r2 = r2 & 7
            r3 = 3
            if (r2 == r3) goto L_0x00a3
            r3 = 5
            if (r2 == r3) goto L_0x0093
            goto L_0x00ad
        L_0x0093:
            int r2 = r9.right
            int r3 = r18.getWidth()
            int r6 = r10.left
            int r3 = r3 - r6
            int r2 = java.lang.Math.max(r2, r3)
            r9.right = r2
            goto L_0x00ad
        L_0x00a3:
            int r2 = r9.left
            int r3 = r10.right
            int r2 = java.lang.Math.max(r2, r3)
            r9.left = r2
        L_0x00ad:
            int r2 = r15.f2823h
            if (r2 == 0) goto L_0x01c4
            int r2 = r14.getVisibility()
            if (r2 != 0) goto L_0x01c4
            java.util.WeakHashMap r2 = androidx.core.view.C0144b0.f2916a
            boolean r2 = r14.isLaidOut()
            if (r2 != 0) goto L_0x00c1
            goto L_0x01c4
        L_0x00c1:
            int r2 = r14.getWidth()
            if (r2 <= 0) goto L_0x01c4
            int r2 = r14.getHeight()
            if (r2 > 0) goto L_0x00cf
            goto L_0x01c4
        L_0x00cf:
            android.view.ViewGroup$LayoutParams r2 = r14.getLayoutParams()
            androidx.coordinatorlayout.widget.f r2 = (androidx.coordinatorlayout.widget.f) r2
            androidx.coordinatorlayout.widget.c r3 = r2.f2817a
            android.graphics.Rect r6 = a()
            android.graphics.Rect r12 = a()
            int r15 = r14.getLeft()
            int r4 = r14.getTop()
            int r5 = r14.getRight()
            r17 = r8
            int r8 = r14.getBottom()
            r12.set(r15, r4, r5, r8)
            if (r3 == 0) goto L_0x0127
            boolean r3 = r3.getInsetDodgeRect(r0, r14, r6)
            if (r3 == 0) goto L_0x0127
            boolean r3 = r12.contains(r6)
            if (r3 == 0) goto L_0x0103
            goto L_0x012a
        L_0x0103:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Rect should be within the child's bounds. Rect:"
            r2.<init>(r3)
            java.lang.String r3 = r6.toShortString()
            r2.append(r3)
            java.lang.String r3 = " | Bounds:"
            r2.append(r3)
            java.lang.String r3 = r12.toShortString()
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L_0x0127:
            r6.set(r12)
        L_0x012a:
            r12.setEmpty()
            J.c r3 = sRectPool
            r3.a(r12)
            boolean r4 = r6.isEmpty()
            if (r4 == 0) goto L_0x0142
            r6.setEmpty()
            r3.a(r6)
            r12 = 80
            goto L_0x01c7
        L_0x0142:
            int r4 = r2.f2823h
            int r4 = android.view.Gravity.getAbsoluteGravity(r4, r7)
            r5 = 48
            r8 = r4 & 48
            if (r8 != r5) goto L_0x0162
            int r8 = r6.top
            int r12 = r2.topMargin
            int r8 = r8 - r12
            int r12 = r2.f2825j
            int r8 = r8 - r12
            int r12 = r9.top
            if (r8 >= r12) goto L_0x0162
            int r12 = r12 - r8
            i(r12, r14)
            r8 = 1
        L_0x015f:
            r12 = 80
            goto L_0x0164
        L_0x0162:
            r8 = 0
            goto L_0x015f
        L_0x0164:
            r15 = r4 & 80
            if (r15 != r12) goto L_0x017e
            int r15 = r18.getHeight()
            int r5 = r6.bottom
            int r15 = r15 - r5
            int r5 = r2.bottomMargin
            int r15 = r15 - r5
            int r5 = r2.f2825j
            int r15 = r15 + r5
            int r5 = r9.bottom
            if (r15 >= r5) goto L_0x017e
            int r15 = r15 - r5
            i(r15, r14)
            goto L_0x0184
        L_0x017e:
            if (r8 != 0) goto L_0x0184
            r5 = 0
            i(r5, r14)
        L_0x0184:
            r5 = 3
            r8 = r4 & 3
            if (r8 != r5) goto L_0x019c
            int r8 = r6.left
            int r15 = r2.leftMargin
            int r8 = r8 - r15
            int r15 = r2.f2824i
            int r8 = r8 - r15
            int r15 = r9.left
            if (r8 >= r15) goto L_0x019c
            int r15 = r15 - r8
            h(r15, r14)
            r8 = 1
        L_0x019a:
            r15 = 5
            goto L_0x019e
        L_0x019c:
            r8 = 0
            goto L_0x019a
        L_0x019e:
            r4 = r4 & r15
            if (r4 != r15) goto L_0x01b7
            int r4 = r18.getWidth()
            int r5 = r6.right
            int r4 = r4 - r5
            int r5 = r2.rightMargin
            int r4 = r4 - r5
            int r2 = r2.f2824i
            int r4 = r4 + r2
            int r2 = r9.right
            if (r4 >= r2) goto L_0x01b7
            int r4 = r4 - r2
            h(r4, r14)
            goto L_0x01bd
        L_0x01b7:
            if (r8 != 0) goto L_0x01bd
            r2 = 0
            h(r2, r14)
        L_0x01bd:
            r6.setEmpty()
            r3.a(r6)
            goto L_0x01c8
        L_0x01c4:
            r12 = r4
            r17 = r8
        L_0x01c7:
            r15 = 5
        L_0x01c8:
            r2 = 2
            if (r1 == r2) goto L_0x01dc
            r0.getLastChildRect(r14, r11)
            boolean r3 = r11.equals(r10)
            if (r3 == 0) goto L_0x01d9
            r3 = r17
        L_0x01d6:
            r8 = 1
            r12 = 0
            goto L_0x021f
        L_0x01d9:
            r0.recordLastChildRect(r14, r10)
        L_0x01dc:
            r3 = 1
            int r6 = r13 + 1
            r3 = r17
        L_0x01e1:
            if (r6 >= r3) goto L_0x01d6
            java.util.List<android.view.View> r4 = r0.mDependencySortedChildren
            java.lang.Object r4 = r4.get(r6)
            android.view.View r4 = (android.view.View) r4
            android.view.ViewGroup$LayoutParams r5 = r4.getLayoutParams()
            androidx.coordinatorlayout.widget.f r5 = (androidx.coordinatorlayout.widget.f) r5
            androidx.coordinatorlayout.widget.c r8 = r5.f2817a
            if (r8 == 0) goto L_0x0219
            boolean r16 = r8.layoutDependsOn(r0, r4, r14)
            if (r16 == 0) goto L_0x0219
            if (r1 != 0) goto L_0x0206
            boolean r12 = r5.f2830p
            if (r12 == 0) goto L_0x0206
            r12 = 0
            r5.f2830p = r12
            r8 = 1
            goto L_0x021b
        L_0x0206:
            r12 = 0
            if (r1 == r2) goto L_0x020f
            boolean r4 = r8.onDependentViewChanged(r0, r4, r14)
        L_0x020d:
            r8 = 1
            goto L_0x0214
        L_0x020f:
            r8.onDependentViewRemoved(r0, r4, r14)
            r4 = 1
            goto L_0x020d
        L_0x0214:
            if (r1 != r8) goto L_0x021b
            r5.f2830p = r4
            goto L_0x021b
        L_0x0219:
            r8 = 1
            r12 = 0
        L_0x021b:
            int r6 = r6 + r8
            r12 = 80
            goto L_0x01e1
        L_0x021f:
            int r13 = r13 + r8
            r6 = r8
            r4 = 80
            r5 = 48
            r8 = r3
            goto L_0x0022
        L_0x0228:
            r9.setEmpty()
            J.c r1 = sRectPool
            r1.a(r9)
            r10.setEmpty()
            r1.a(r10)
            r11.setEmpty()
            r1.a(r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.onChildViewsChanged(int):void");
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        g(false);
        if (this.mNeedsPreDrawListener && this.mOnPreDrawListener != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.mOnPreDrawListener);
        }
        View view = this.mNestedScrollingTarget;
        if (view != null) {
            onStopNestedScroll(view);
        }
        this.mIsAttachedToWindow = false;
    }

    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.mDrawStatusBarBackground && this.mStatusBarBackground != null) {
            L0 l02 = this.mLastInsets;
            int d2 = l02 != null ? l02.d() : 0;
            if (d2 > 0) {
                this.mStatusBarBackground.setBounds(0, 0, getWidth(), d2);
                this.mStatusBarBackground.draw(canvas);
            }
        }
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            g(true);
        }
        boolean e2 = e(motionEvent, 0);
        if (actionMasked == 1 || actionMasked == 3) {
            g(true);
        }
        return e2;
    }

    public void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        c cVar;
        WeakHashMap weakHashMap = C0144b0.f2916a;
        int layoutDirection = getLayoutDirection();
        int size = this.mDependencySortedChildren.size();
        for (int i6 = 0; i6 < size; i6++) {
            View view = this.mDependencySortedChildren.get(i6);
            if (view.getVisibility() != 8 && ((cVar = ((f) view.getLayoutParams()).f2817a) == null || !cVar.onLayoutChild(this, view, layoutDirection))) {
                onLayoutChild(view, layoutDirection);
            }
        }
    }

    public void onLayoutChild(View view, int i2) {
        int i3;
        f fVar = (f) view.getLayoutParams();
        View view2 = fVar.f2826k;
        if (view2 == null && fVar.f2822f != -1) {
            throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
        } else if (view2 != null) {
            Rect a3 = a();
            Rect a4 = a();
            try {
                getDescendantRect(view2, a3);
                getDesiredAnchoredChildRect(view, i2, a3, a4);
                view.layout(a4.left, a4.top, a4.right, a4.bottom);
            } finally {
                a3.setEmpty();
                c cVar = sRectPool;
                cVar.a(a3);
                a4.setEmpty();
                cVar.a(a4);
            }
        } else {
            int i4 = fVar.f2821e;
            if (i4 >= 0) {
                f fVar2 = (f) view.getLayoutParams();
                int i5 = fVar2.f2819c;
                if (i5 == 0) {
                    i5 = 8388661;
                }
                int absoluteGravity = Gravity.getAbsoluteGravity(i5, i2);
                int i6 = absoluteGravity & 7;
                int i7 = absoluteGravity & 112;
                int width = getWidth();
                int height = getHeight();
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                if (i2 == 1) {
                    i4 = width - i4;
                }
                int d2 = d(i4) - measuredWidth;
                if (i6 == 1) {
                    d2 += measuredWidth / 2;
                } else if (i6 == 5) {
                    d2 += measuredWidth;
                }
                if (i7 == 16) {
                    i3 = measuredHeight / 2;
                } else if (i7 != 80) {
                    i3 = 0;
                } else {
                    i3 = measuredHeight;
                }
                int max = Math.max(getPaddingLeft() + fVar2.leftMargin, Math.min(d2, ((width - getPaddingRight()) - measuredWidth) - fVar2.rightMargin));
                int max2 = Math.max(getPaddingTop() + fVar2.topMargin, Math.min(i3, ((height - getPaddingBottom()) - measuredHeight) - fVar2.bottomMargin));
                view.layout(max, max2, measuredWidth + max, measuredHeight + max2);
                return;
            }
            f fVar3 = (f) view.getLayoutParams();
            Rect a5 = a();
            a5.set(getPaddingLeft() + fVar3.leftMargin, getPaddingTop() + fVar3.topMargin, (getWidth() - getPaddingRight()) - fVar3.rightMargin, (getHeight() - getPaddingBottom()) - fVar3.bottomMargin);
            if (this.mLastInsets != null) {
                WeakHashMap weakHashMap = C0144b0.f2916a;
                if (getFitsSystemWindows() && !view.getFitsSystemWindows()) {
                    a5.left = this.mLastInsets.b() + a5.left;
                    a5.top = this.mLastInsets.d() + a5.top;
                    a5.right -= this.mLastInsets.c();
                    a5.bottom -= this.mLastInsets.a();
                }
            }
            Rect a6 = a();
            int i8 = fVar3.f2819c;
            if ((i8 & 7) == 0) {
                i8 |= 8388611;
            }
            if ((i8 & 112) == 0) {
                i8 |= 48;
            }
            Gravity.apply(i8, view.getMeasuredWidth(), view.getMeasuredHeight(), a5, a6, i2);
            view.layout(a6.left, a6.top, a6.right, a6.bottom);
            a5.setEmpty();
            c cVar2 = sRectPool;
            cVar2.a(a5);
            a6.setEmpty();
            cVar2.a(a6);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:46:0x011c, code lost:
        if (r0.onMeasureChild(r30, r20, r12, r21, r23, 0) == false) goto L_0x012b;
     */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00cd  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00f7  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00ff  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x011f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onMeasure(int r31, int r32) {
        /*
            r30 = this;
            r7 = r30
            r8 = 1
            r30.f()
            r30.ensurePreDrawListener()
            int r9 = r30.getPaddingLeft()
            int r0 = r30.getPaddingTop()
            int r10 = r30.getPaddingRight()
            int r1 = r30.getPaddingBottom()
            java.util.WeakHashMap r2 = androidx.core.view.C0144b0.f2916a
            int r11 = r30.getLayoutDirection()
            if (r11 != r8) goto L_0x0023
            r13 = r8
            goto L_0x0024
        L_0x0023:
            r13 = 0
        L_0x0024:
            int r14 = android.view.View.MeasureSpec.getMode(r31)
            int r15 = android.view.View.MeasureSpec.getSize(r31)
            int r6 = android.view.View.MeasureSpec.getMode(r32)
            int r16 = android.view.View.MeasureSpec.getSize(r32)
            int r17 = r9 + r10
            int r18 = r0 + r1
            int r0 = r30.getSuggestedMinimumWidth()
            int r1 = r30.getSuggestedMinimumHeight()
            androidx.core.view.L0 r2 = r7.mLastInsets
            if (r2 == 0) goto L_0x004d
            boolean r2 = r30.getFitsSystemWindows()
            if (r2 == 0) goto L_0x004d
            r19 = r8
            goto L_0x004f
        L_0x004d:
            r19 = 0
        L_0x004f:
            java.util.List<android.view.View> r2 = r7.mDependencySortedChildren
            int r5 = r2.size()
            r4 = r0
            r3 = r1
            r1 = 0
            r2 = 0
        L_0x0059:
            if (r2 >= r5) goto L_0x0174
            java.util.List<android.view.View> r0 = r7.mDependencySortedChildren
            java.lang.Object r0 = r0.get(r2)
            r20 = r0
            android.view.View r20 = (android.view.View) r20
            int r0 = r20.getVisibility()
            r8 = 8
            if (r0 != r8) goto L_0x0076
            r22 = r2
            r28 = r5
            r29 = r6
        L_0x0073:
            r0 = 1
            goto L_0x016b
        L_0x0076:
            android.view.ViewGroup$LayoutParams r0 = r20.getLayoutParams()
            r8 = r0
            androidx.coordinatorlayout.widget.f r8 = (androidx.coordinatorlayout.widget.f) r8
            int r0 = r8.f2821e
            if (r0 < 0) goto L_0x00c0
            if (r14 == 0) goto L_0x00c0
            int r0 = r7.d(r0)
            int r12 = r8.f2819c
            if (r12 != 0) goto L_0x008e
            r12 = 8388661(0x800035, float:1.1755018E-38)
        L_0x008e:
            int r12 = android.view.Gravity.getAbsoluteGravity(r12, r11)
            r12 = r12 & 7
            r22 = r1
            r1 = 3
            if (r12 != r1) goto L_0x009b
            if (r13 == 0) goto L_0x00a0
        L_0x009b:
            r1 = 5
            if (r12 != r1) goto L_0x00ac
            if (r13 == 0) goto L_0x00ac
        L_0x00a0:
            int r1 = r15 - r10
            int r1 = r1 - r0
            r0 = 0
            int r1 = java.lang.Math.max(r0, r1)
            r12 = r0
            r21 = r1
            goto L_0x00c5
        L_0x00ac:
            if (r12 != r1) goto L_0x00b0
            if (r13 == 0) goto L_0x00b5
        L_0x00b0:
            r1 = 3
            if (r12 != r1) goto L_0x00be
            if (r13 == 0) goto L_0x00be
        L_0x00b5:
            int r0 = r0 - r9
            r12 = 0
            int r0 = java.lang.Math.max(r12, r0)
            r21 = r0
            goto L_0x00c5
        L_0x00be:
            r12 = 0
            goto L_0x00c3
        L_0x00c0:
            r22 = r1
            goto L_0x00be
        L_0x00c3:
            r21 = r12
        L_0x00c5:
            if (r19 == 0) goto L_0x00f7
            boolean r0 = r20.getFitsSystemWindows()
            if (r0 != 0) goto L_0x00f7
            androidx.core.view.L0 r0 = r7.mLastInsets
            int r0 = r0.b()
            androidx.core.view.L0 r1 = r7.mLastInsets
            int r1 = r1.c()
            int r1 = r1 + r0
            androidx.core.view.L0 r0 = r7.mLastInsets
            int r0 = r0.d()
            androidx.core.view.L0 r12 = r7.mLastInsets
            int r12 = r12.a()
            int r12 = r12 + r0
            int r0 = r15 - r1
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r14)
            int r1 = r16 - r12
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r6)
            r12 = r0
            r23 = r1
            goto L_0x00fb
        L_0x00f7:
            r12 = r31
            r23 = r32
        L_0x00fb:
            androidx.coordinatorlayout.widget.c r0 = r8.f2817a
            if (r0 == 0) goto L_0x011f
            r24 = 0
            r25 = r22
            r1 = r30
            r22 = r2
            r2 = r20
            r26 = r3
            r3 = r12
            r27 = r4
            r4 = r21
            r28 = r5
            r5 = r23
            r29 = r6
            r6 = r24
            boolean r0 = r0.onMeasureChild(r1, r2, r3, r4, r5, r6)
            if (r0 != 0) goto L_0x0138
            goto L_0x012b
        L_0x011f:
            r26 = r3
            r27 = r4
            r28 = r5
            r29 = r6
            r25 = r22
            r22 = r2
        L_0x012b:
            r5 = 0
            r0 = r30
            r1 = r20
            r2 = r12
            r3 = r21
            r4 = r23
            r0.onMeasureChild(r1, r2, r3, r4, r5)
        L_0x0138:
            int r0 = r20.getMeasuredWidth()
            int r0 = r0 + r17
            int r1 = r8.leftMargin
            int r0 = r0 + r1
            int r1 = r8.rightMargin
            int r0 = r0 + r1
            r1 = r27
            int r0 = java.lang.Math.max(r1, r0)
            int r1 = r20.getMeasuredHeight()
            int r1 = r1 + r18
            int r2 = r8.topMargin
            int r1 = r1 + r2
            int r2 = r8.bottomMargin
            int r1 = r1 + r2
            r2 = r26
            int r1 = java.lang.Math.max(r2, r1)
            int r2 = r20.getMeasuredState()
            r12 = r25
            int r2 = android.view.View.combineMeasuredStates(r12, r2)
            r4 = r0
            r3 = r1
            r1 = r2
            goto L_0x0073
        L_0x016b:
            int r2 = r22 + 1
            r8 = r0
            r5 = r28
            r6 = r29
            goto L_0x0059
        L_0x0174:
            r12 = r1
            r2 = r3
            r1 = r4
            r0 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r0 = r0 & r12
            r3 = r31
            int r0 = android.view.View.resolveSizeAndState(r1, r3, r0)
            int r1 = r12 << 16
            r3 = r32
            int r1 = android.view.View.resolveSizeAndState(r2, r3, r1)
            r7.setMeasuredDimension(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.onMeasure(int, int):void");
    }

    public void onMeasureChild(View view, int i2, int i3, int i4, int i5) {
        measureChildWithMargins(view, i2, i3, i4, i5);
    }

    public boolean onNestedFling(View view, float f2, float f3, boolean z2) {
        c cVar;
        int childCount = getChildCount();
        boolean z3 = false;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.a(0) && (cVar = fVar.f2817a) != null) {
                    z3 |= cVar.onNestedFling(this, childAt, view, f2, f3, z2);
                }
            }
        }
        if (z3) {
            onChildViewsChanged(1);
        }
        return z3;
    }

    public boolean onNestedPreFling(View view, float f2, float f3) {
        c cVar;
        int childCount = getChildCount();
        boolean z2 = false;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.a(0) && (cVar = fVar.f2817a) != null) {
                    z2 |= cVar.onNestedPreFling(this, childAt, view, f2, f3);
                }
            }
        }
        return z2;
    }

    public void onNestedPreScroll(View view, int i2, int i3, int[] iArr) {
        onNestedPreScroll(view, i2, i3, iArr, 0);
    }

    public void onNestedScroll(View view, int i2, int i3, int i4, int i5) {
        onNestedScroll(view, i2, i3, i4, i5, 0);
    }

    public void onNestedScrollAccepted(View view, View view2, int i2) {
        onNestedScrollAccepted(view, view2, i2, 0);
    }

    public void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof h)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        h hVar = (h) parcelable;
        super.onRestoreInstanceState(hVar.getSuperState());
        SparseArray sparseArray = hVar.f2834c;
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            int id = childAt.getId();
            c cVar = getResolvedLayoutParams(childAt).f2817a;
            if (!(id == -1 || cVar == null || (parcelable2 = (Parcelable) sparseArray.get(id)) == null)) {
                cVar.onRestoreInstanceState(this, childAt, parcelable2);
            }
        }
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [androidx.coordinatorlayout.widget.h, android.os.Parcelable, R.c] */
    public Parcelable onSaveInstanceState() {
        Parcelable onSaveInstanceState;
        ? cVar = new R.c(super.onSaveInstanceState());
        SparseArray sparseArray = new SparseArray();
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            int id = childAt.getId();
            c cVar2 = ((f) childAt.getLayoutParams()).f2817a;
            if (!(id == -1 || cVar2 == null || (onSaveInstanceState = cVar2.onSaveInstanceState(this, childAt)) == null)) {
                sparseArray.append(id, onSaveInstanceState);
            }
        }
        cVar.f2834c = sparseArray;
        return cVar;
    }

    public boolean onStartNestedScroll(View view, View view2, int i2) {
        return onStartNestedScroll(view, view2, i2, 0);
    }

    public void onStopNestedScroll(View view) {
        onStopNestedScroll(view, 0);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0012, code lost:
        if (r3 != false) goto L_0x0018;
     */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x002f  */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x004a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean onTouchEvent(android.view.MotionEvent r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            int r2 = r18.getActionMasked()
            android.view.View r3 = r0.mBehaviorTouchView
            r4 = 1
            r5 = 0
            if (r3 != 0) goto L_0x0017
            boolean r3 = r0.e(r1, r4)
            if (r3 == 0) goto L_0x0015
            goto L_0x0018
        L_0x0015:
            r6 = r5
            goto L_0x002a
        L_0x0017:
            r3 = r5
        L_0x0018:
            android.view.View r6 = r0.mBehaviorTouchView
            android.view.ViewGroup$LayoutParams r6 = r6.getLayoutParams()
            androidx.coordinatorlayout.widget.f r6 = (androidx.coordinatorlayout.widget.f) r6
            androidx.coordinatorlayout.widget.c r6 = r6.f2817a
            if (r6 == 0) goto L_0x0015
            android.view.View r7 = r0.mBehaviorTouchView
            boolean r6 = r6.onTouchEvent(r0, r7, r1)
        L_0x002a:
            android.view.View r7 = r0.mBehaviorTouchView
            r8 = 0
            if (r7 != 0) goto L_0x0035
            boolean r1 = super.onTouchEvent(r18)
            r6 = r6 | r1
            goto L_0x0048
        L_0x0035:
            if (r3 == 0) goto L_0x0048
            long r11 = android.os.SystemClock.uptimeMillis()
            r15 = 0
            r16 = 0
            r13 = 3
            r14 = 0
            r9 = r11
            android.view.MotionEvent r8 = android.view.MotionEvent.obtain(r9, r11, r13, r14, r15, r16)
            super.onTouchEvent(r8)
        L_0x0048:
            if (r8 == 0) goto L_0x004d
            r8.recycle()
        L_0x004d:
            if (r2 == r4) goto L_0x0052
            r1 = 3
            if (r2 != r1) goto L_0x0055
        L_0x0052:
            r0.g(r5)
        L_0x0055:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.coordinatorlayout.widget.CoordinatorLayout.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void recordLastChildRect(View view, Rect rect) {
        ((f) view.getLayoutParams()).f2831q.set(rect);
    }

    public void removePreDrawListener() {
        if (this.mIsAttachedToWindow && this.mOnPreDrawListener != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.mOnPreDrawListener);
        }
        this.mNeedsPreDrawListener = false;
    }

    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z2) {
        c cVar = ((f) view.getLayoutParams()).f2817a;
        if (cVar == null || !cVar.onRequestChildRectangleOnScreen(this, view, rect, z2)) {
            return super.requestChildRectangleOnScreen(view, rect, z2);
        }
        return true;
    }

    public void requestDisallowInterceptTouchEvent(boolean z2) {
        super.requestDisallowInterceptTouchEvent(z2);
        if (z2 && !this.mDisallowInterceptReset) {
            g(false);
            this.mDisallowInterceptReset = true;
        }
    }

    public void setFitsSystemWindows(boolean z2) {
        super.setFitsSystemWindows(z2);
        j();
    }

    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.mOnHierarchyChangeListener = onHierarchyChangeListener;
    }

    public void setStatusBarBackground(Drawable drawable) {
        boolean z2;
        Drawable drawable2 = this.mStatusBarBackground;
        if (drawable2 != drawable) {
            Drawable drawable3 = null;
            if (drawable2 != null) {
                drawable2.setCallback((Drawable.Callback) null);
            }
            if (drawable != null) {
                drawable3 = drawable.mutate();
            }
            this.mStatusBarBackground = drawable3;
            if (drawable3 != null) {
                if (drawable3.isStateful()) {
                    this.mStatusBarBackground.setState(getDrawableState());
                }
                Drawable drawable4 = this.mStatusBarBackground;
                WeakHashMap weakHashMap = C0144b0.f2916a;
                b.b(drawable4, getLayoutDirection());
                Drawable drawable5 = this.mStatusBarBackground;
                if (getVisibility() == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                drawable5.setVisible(z2, false);
                this.mStatusBarBackground.setCallback(this);
            }
            WeakHashMap weakHashMap2 = C0144b0.f2916a;
            postInvalidateOnAnimation();
        }
    }

    public void setStatusBarBackgroundColor(int i2) {
        setStatusBarBackground(new ColorDrawable(i2));
    }

    public void setStatusBarBackgroundResource(int i2) {
        setStatusBarBackground(i2 != 0 ? i.getDrawable(getContext(), i2) : null);
    }

    public void setVisibility(int i2) {
        super.setVisibility(i2);
        boolean z2 = i2 == 0;
        Drawable drawable = this.mStatusBarBackground;
        if (drawable != null && drawable.isVisible() != z2) {
            this.mStatusBarBackground.setVisible(z2, false);
        }
    }

    public final L0 setWindowInsets(L0 l02) {
        boolean z2;
        boolean z3;
        c cVar;
        if (!Objects.equals(this.mLastInsets, l02)) {
            this.mLastInsets = l02;
            if (l02 == null || l02.d() <= 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            this.mDrawStatusBarBackground = z2;
            if (z2 || getBackground() != null) {
                z3 = false;
            } else {
                z3 = true;
            }
            setWillNotDraw(z3);
            if (!l02.f2900a.m()) {
                int childCount = getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = getChildAt(i2);
                    WeakHashMap weakHashMap = C0144b0.f2916a;
                    if (childAt.getFitsSystemWindows() && (cVar = ((f) childAt.getLayoutParams()).f2817a) != null) {
                        l02 = cVar.onApplyWindowInsets(this, childAt, l02);
                        if (l02.f2900a.m()) {
                            break;
                        }
                    }
                }
            }
            requestLayout();
        }
        return l02;
    }

    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.mStatusBarBackground;
    }

    public f generateDefaultLayoutParams() {
        return new f();
    }

    public void onNestedPreScroll(View view, int i2, int i3, int[] iArr, int i4) {
        c cVar;
        int childCount = getChildCount();
        boolean z2 = false;
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() == 8) {
                int i8 = i4;
            } else {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.a(i4) && (cVar = fVar.f2817a) != null) {
                    int[] iArr2 = this.mBehaviorConsumed;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    cVar.onNestedPreScroll(this, childAt, view, i2, i3, iArr2, i4);
                    int[] iArr3 = this.mBehaviorConsumed;
                    i5 = i2 > 0 ? Math.max(i5, iArr3[0]) : Math.min(i5, iArr3[0]);
                    int[] iArr4 = this.mBehaviorConsumed;
                    i6 = i3 > 0 ? Math.max(i6, iArr4[1]) : Math.min(i6, iArr4[1]);
                    z2 = true;
                }
            }
        }
        iArr[0] = i5;
        iArr[1] = i6;
        if (z2) {
            onChildViewsChanged(1);
        }
    }

    public void onNestedScroll(View view, int i2, int i3, int i4, int i5, int i6) {
        onNestedScroll(view, i2, i3, i4, i5, 0, this.mNestedScrollingV2ConsumedCompat);
    }

    public void onNestedScrollAccepted(View view, View view2, int i2, int i3) {
        c cVar;
        C0178w wVar = this.mNestedScrollingParentHelper;
        if (i3 == 1) {
            wVar.f2982b = i2;
        } else {
            wVar.f2981a = i2;
        }
        this.mNestedScrollingTarget = view2;
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            f fVar = (f) childAt.getLayoutParams();
            if (fVar.a(i3) && (cVar = fVar.f2817a) != null) {
                cVar.onNestedScrollAccepted(this, childAt, view, view2, i2, i3);
            }
        }
    }

    public boolean onStartNestedScroll(View view, View view2, int i2, int i3) {
        int i4 = i3;
        int childCount = getChildCount();
        boolean z2 = false;
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                c cVar = fVar.f2817a;
                if (cVar != null) {
                    boolean onStartNestedScroll = cVar.onStartNestedScroll(this, childAt, view, view2, i2, i3);
                    z2 |= onStartNestedScroll;
                    if (i4 == 0) {
                        fVar.n = onStartNestedScroll;
                    } else if (i4 == 1) {
                        fVar.f2829o = onStartNestedScroll;
                    }
                } else if (i4 == 0) {
                    fVar.n = false;
                } else if (i4 == 1) {
                    fVar.f2829o = false;
                }
            }
        }
        return z2;
    }

    public void onStopNestedScroll(View view, int i2) {
        C0178w wVar = this.mNestedScrollingParentHelper;
        if (i2 == 1) {
            wVar.f2982b = 0;
        } else {
            wVar.f2981a = 0;
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            f fVar = (f) childAt.getLayoutParams();
            if (fVar.a(i2)) {
                c cVar = fVar.f2817a;
                if (cVar != null) {
                    cVar.onStopNestedScroll(this, childAt, view, i2);
                }
                if (i2 == 0) {
                    fVar.n = false;
                } else if (i2 == 1) {
                    fVar.f2829o = false;
                }
                fVar.f2830p = false;
            }
        }
        this.mNestedScrollingTarget = null;
    }

    public f generateLayoutParams(AttributeSet attributeSet) {
        return new f(getContext(), attributeSet);
    }

    public void onNestedScroll(View view, int i2, int i3, int i4, int i5, int i6, int[] iArr) {
        c cVar;
        boolean z2;
        int min;
        int childCount = getChildCount();
        boolean z3 = false;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.a(i6) && (cVar = fVar.f2817a) != null) {
                    int[] iArr2 = this.mBehaviorConsumed;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    cVar.onNestedScroll(this, childAt, view, i2, i3, i4, i5, i6, iArr2);
                    int[] iArr3 = this.mBehaviorConsumed;
                    i7 = i4 > 0 ? Math.max(i7, iArr3[0]) : Math.min(i7, iArr3[0]);
                    if (i5 > 0) {
                        z2 = true;
                        min = Math.max(i8, this.mBehaviorConsumed[1]);
                    } else {
                        z2 = true;
                        min = Math.min(i8, this.mBehaviorConsumed[1]);
                    }
                    i8 = min;
                    z3 = z2;
                }
            }
        }
        iArr[0] = iArr[0] + i7;
        iArr[1] = iArr[1] + i8;
        if (z3) {
            onChildViewsChanged(1);
        }
    }

    public f generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof f) {
            return new f((f) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new f((ViewGroup.MarginLayoutParams) layoutParams) : new f(layoutParams);
    }
}
