package androidx.viewpager.widget;

import A.a;
import A.i;
import H0.C0016f0;
import H0.C0040n0;
import H0.C0057t0;
import H0.D;
import H0.X;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import androidx.appcompat.widget.P0;
import androidx.core.view.C0144b0;
import androidx.core.view.O;
import androidx.customview.widget.f;
import androidx.fragment.app.C0182a;
import androidx.fragment.app.C0206z;
import androidx.fragment.app.Fragment;
import com.google.api.client.googleapis.media.MediaHttpUploader;
import com.google.common.primitives.Ints;
import com.guruvashishta.brahmaved.MuhurthaTab;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;
import q0.C0388a;
import q0.b;
import q0.c;
import q0.d;
import q0.e;
import q0.g;
import q0.h;

public class ViewPager extends ViewGroup {

    /* renamed from: h0  reason: collision with root package name */
    public static final int[] f3954h0 = {16842931};

    /* renamed from: i0  reason: collision with root package name */
    public static final D f3955i0 = new D(7);

    /* renamed from: j0  reason: collision with root package name */
    public static final f f3956j0 = new f(2);

    /* renamed from: A  reason: collision with root package name */
    public int f3957A;

    /* renamed from: B  reason: collision with root package name */
    public boolean f3958B;

    /* renamed from: C  reason: collision with root package name */
    public boolean f3959C;

    /* renamed from: D  reason: collision with root package name */
    public boolean f3960D;

    /* renamed from: E  reason: collision with root package name */
    public int f3961E = 1;
    public boolean F;

    /* renamed from: G  reason: collision with root package name */
    public boolean f3962G;

    /* renamed from: H  reason: collision with root package name */
    public final int f3963H;

    /* renamed from: I  reason: collision with root package name */
    public int f3964I;

    /* renamed from: J  reason: collision with root package name */
    public final int f3965J;

    /* renamed from: K  reason: collision with root package name */
    public float f3966K;

    /* renamed from: L  reason: collision with root package name */
    public float f3967L;

    /* renamed from: M  reason: collision with root package name */
    public float f3968M;

    /* renamed from: N  reason: collision with root package name */
    public float f3969N;

    /* renamed from: O  reason: collision with root package name */
    public int f3970O = -1;

    /* renamed from: P  reason: collision with root package name */
    public VelocityTracker f3971P;

    /* renamed from: Q  reason: collision with root package name */
    public final int f3972Q;

    /* renamed from: R  reason: collision with root package name */
    public final int f3973R;
    public final int S;

    /* renamed from: T  reason: collision with root package name */
    public final int f3974T;

    /* renamed from: U  reason: collision with root package name */
    public final EdgeEffect f3975U;

    /* renamed from: V  reason: collision with root package name */
    public final EdgeEffect f3976V;

    /* renamed from: W  reason: collision with root package name */
    public boolean f3977W = true;

    /* renamed from: a0  reason: collision with root package name */
    public boolean f3978a0;

    /* renamed from: b0  reason: collision with root package name */
    public int f3979b0;

    /* renamed from: c  reason: collision with root package name */
    public int f3980c;

    /* renamed from: c0  reason: collision with root package name */
    public ArrayList f3981c0;

    /* renamed from: d  reason: collision with root package name */
    public final ArrayList f3982d = new ArrayList();

    /* renamed from: d0  reason: collision with root package name */
    public g f3983d0;

    /* renamed from: e0  reason: collision with root package name */
    public ArrayList f3984e0;

    /* renamed from: f  reason: collision with root package name */
    public final c f3985f = new Object();

    /* renamed from: f0  reason: collision with root package name */
    public final C0016f0 f3986f0 = new C0016f0(this, 8);
    public final Rect g = new Rect();

    /* renamed from: g0  reason: collision with root package name */
    public int f3987g0 = 0;

    /* renamed from: i  reason: collision with root package name */
    public C0388a f3988i;

    /* renamed from: j  reason: collision with root package name */
    public int f3989j;

    /* renamed from: o  reason: collision with root package name */
    public int f3990o = -1;

    /* renamed from: p  reason: collision with root package name */
    public Parcelable f3991p = null;

    /* renamed from: q  reason: collision with root package name */
    public ClassLoader f3992q = null;

    /* renamed from: r  reason: collision with root package name */
    public final Scroller f3993r;

    /* renamed from: s  reason: collision with root package name */
    public boolean f3994s;

    /* renamed from: t  reason: collision with root package name */
    public P0 f3995t;

    /* renamed from: u  reason: collision with root package name */
    public int f3996u;

    /* renamed from: v  reason: collision with root package name */
    public Drawable f3997v;

    /* renamed from: w  reason: collision with root package name */
    public int f3998w;

    /* renamed from: x  reason: collision with root package name */
    public int f3999x;

    /* renamed from: y  reason: collision with root package name */
    public float f4000y = -3.4028235E38f;

    /* renamed from: z  reason: collision with root package name */
    public float f4001z = Float.MAX_VALUE;

    /* JADX WARNING: type inference failed for: r4v2, types: [q0.c, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r4v19, types: [androidx.core.view.x, java.lang.Object, C0.c] */
    public ViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setWillNotDraw(false);
        setDescendantFocusability(MediaHttpUploader.MINIMUM_CHUNK_SIZE);
        setFocusable(true);
        Context context2 = getContext();
        this.f3993r = new Scroller(context2, f3956j0);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context2);
        float f2 = context2.getResources().getDisplayMetrics().density;
        this.f3965J = viewConfiguration.getScaledPagingTouchSlop();
        this.f3972Q = (int) (400.0f * f2);
        this.f3973R = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f3975U = new EdgeEffect(context2);
        this.f3976V = new EdgeEffect(context2);
        this.S = (int) (25.0f * f2);
        this.f3974T = (int) (2.0f * f2);
        this.f3963H = (int) (f2 * 16.0f);
        C0144b0.o(this, new e(this));
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        ? obj = new Object();
        obj.f123d = this;
        obj.f122c = new Rect();
        O.u(this, obj);
    }

    public static boolean c(int i2, int i3, int i4, View view, boolean z2) {
        int i5;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i6 = i3 + scrollX;
                if (i6 >= childAt.getLeft() && i6 < childAt.getRight() && (i5 = i4 + scrollY) >= childAt.getTop() && i5 < childAt.getBottom() && c(i2, i6 - childAt.getLeft(), i5 - childAt.getTop(), childAt, true)) {
                    return true;
                }
            }
        }
        if (!z2 || !view.canScrollHorizontally(-i2)) {
            return false;
        }
        return true;
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private void setScrollingCacheEnabled(boolean z2) {
        if (this.f3959C != z2) {
            this.f3959C = z2;
        }
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [q0.c, java.lang.Object] */
    public final c a(int i2, int i3) {
        Fragment fragment;
        Fragment fragment2;
        C0206z zVar;
        ? obj = new Object();
        obj.f5301b = i2;
        X x2 = (X) this.f3988i;
        ArrayList arrayList = x2.f644e;
        if (arrayList.size() <= i2 || (fragment = (Fragment) arrayList.get(i2)) == null) {
            if (x2.f642c == null) {
                androidx.fragment.app.X x3 = x2.f641b;
                x3.getClass();
                x2.f642c = new C0182a(x3);
            }
            MuhurthaTab muhurthaTab = x2.f647i;
            if (i2 != 1) {
                fragment2 = new C0040n0();
                fragment2.setArguments(x2.f());
                muhurthaTab.f4488r[0] = fragment2;
            } else {
                fragment2 = new C0057t0();
                fragment2.setArguments(x2.f());
                muhurthaTab.f4488r[1] = fragment2;
            }
            ArrayList arrayList2 = x2.f643d;
            if (arrayList2.size() > i2 && (zVar = (C0206z) arrayList2.get(i2)) != null) {
                fragment2.setInitialSavedState(zVar);
            }
            while (arrayList.size() <= i2) {
                arrayList.add((Object) null);
            }
            fragment2.setMenuVisibility(false);
            fragment2.setUserVisibleHint(false);
            arrayList.set(i2, fragment2);
            x2.f642c.c(getId(), fragment2, (String) null, 1);
            fragment = fragment2;
        }
        obj.f5300a = fragment;
        this.f3988i.getClass();
        obj.f5303d = 1.0f;
        ArrayList arrayList3 = this.f3982d;
        if (i3 < 0 || i3 >= arrayList3.size()) {
            arrayList3.add(obj);
        } else {
            arrayList3.add(i3, obj);
        }
        return obj;
    }

    public final void addFocusables(ArrayList arrayList, int i2, int i3) {
        c h2;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i4 = 0; i4 < getChildCount(); i4++) {
                View childAt = getChildAt(i4);
                if (childAt.getVisibility() == 0 && (h2 = h(childAt)) != null && h2.f5301b == this.f3989j) {
                    childAt.addFocusables(arrayList, i2, i3);
                }
            }
        }
        if ((descendantFocusability == 262144 && size != arrayList.size()) || !isFocusable()) {
            return;
        }
        if ((i3 & 1) != 1 || !isInTouchMode() || isFocusableInTouchMode()) {
            arrayList.add(this);
        }
    }

    public final void addTouchables(ArrayList arrayList) {
        c h2;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() == 0 && (h2 = h(childAt)) != null && h2.f5301b == this.f3989j) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    public final void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        boolean z2;
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateDefaultLayoutParams();
        }
        d dVar = (d) layoutParams;
        boolean z3 = dVar.f5305a;
        if (view.getClass().getAnnotation(b.class) != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean z4 = z3 | z2;
        dVar.f5305a = z4;
        if (!this.f3958B) {
            super.addView(view, i2, layoutParams);
        } else if (!z4) {
            dVar.f5308d = true;
            addViewInLayout(view, i2, layoutParams);
        } else {
            throw new IllegalStateException("Cannot add pager decor view during layout");
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:40:0x00be  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00c9  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean b(int r8) {
        /*
            r7 = this;
            android.view.View r0 = r7.findFocus()
            r1 = 0
            if (r0 != r7) goto L_0x0009
        L_0x0007:
            r0 = r1
            goto L_0x0060
        L_0x0009:
            if (r0 == 0) goto L_0x0060
            android.view.ViewParent r2 = r0.getParent()
        L_0x000f:
            boolean r3 = r2 instanceof android.view.ViewGroup
            if (r3 == 0) goto L_0x001b
            if (r2 != r7) goto L_0x0016
            goto L_0x0060
        L_0x0016:
            android.view.ViewParent r2 = r2.getParent()
            goto L_0x000f
        L_0x001b:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.Class r3 = r0.getClass()
            java.lang.String r3 = r3.getSimpleName()
            r2.append(r3)
            android.view.ViewParent r0 = r0.getParent()
        L_0x002f:
            boolean r3 = r0 instanceof android.view.ViewGroup
            if (r3 == 0) goto L_0x0048
            java.lang.String r3 = " => "
            r2.append(r3)
            java.lang.Class r3 = r0.getClass()
            java.lang.String r3 = r3.getSimpleName()
            r2.append(r3)
            android.view.ViewParent r0 = r0.getParent()
            goto L_0x002f
        L_0x0048:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "arrowScroll tried to find focus based on non-child current focused view "
            r0.<init>(r3)
            java.lang.String r2 = r2.toString()
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.String r2 = "ViewPager"
            android.util.Log.e(r2, r0)
            goto L_0x0007
        L_0x0060:
            android.view.FocusFinder r1 = android.view.FocusFinder.getInstance()
            android.view.View r1 = r1.findNextFocus(r7, r0, r8)
            r2 = 1
            r3 = 0
            r4 = 66
            r5 = 17
            if (r1 == 0) goto L_0x00ab
            if (r1 == r0) goto L_0x00ab
            android.graphics.Rect r6 = r7.g
            if (r8 != r5) goto L_0x0094
            android.graphics.Rect r4 = r7.g(r6, r1)
            int r4 = r4.left
            android.graphics.Rect r5 = r7.g(r6, r0)
            int r5 = r5.left
            if (r0 == 0) goto L_0x008e
            if (r4 < r5) goto L_0x008e
            int r0 = r7.f3989j
            if (r0 <= 0) goto L_0x00c5
            int r0 = r0 - r2
            r7.f3960D = r3
            goto L_0x00c1
        L_0x008e:
            boolean r0 = r1.requestFocus()
        L_0x0092:
            r3 = r0
            goto L_0x00c7
        L_0x0094:
            if (r8 != r4) goto L_0x00c7
            android.graphics.Rect r2 = r7.g(r6, r1)
            int r2 = r2.left
            android.graphics.Rect r3 = r7.g(r6, r0)
            int r3 = r3.left
            if (r0 == 0) goto L_0x008e
            if (r2 > r3) goto L_0x008e
            boolean r0 = r7.m()
            goto L_0x0092
        L_0x00ab:
            if (r8 == r5) goto L_0x00ba
            if (r8 != r2) goto L_0x00b0
            goto L_0x00ba
        L_0x00b0:
            if (r8 == r4) goto L_0x00b5
            r0 = 2
            if (r8 != r0) goto L_0x00c7
        L_0x00b5:
            boolean r3 = r7.m()
            goto L_0x00c7
        L_0x00ba:
            int r0 = r7.f3989j
            if (r0 <= 0) goto L_0x00c5
            int r0 = r0 - r2
            r7.f3960D = r3
        L_0x00c1:
            r7.u(r0, r3, r2, r3)
            goto L_0x00c6
        L_0x00c5:
            r2 = r3
        L_0x00c6:
            r3 = r2
        L_0x00c7:
            if (r3 == 0) goto L_0x00d0
            int r8 = android.view.SoundEffectConstants.getContantForFocusDirection(r8)
            r7.playSoundEffect(r8)
        L_0x00d0:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.b(int):boolean");
    }

    public final boolean canScrollHorizontally(int i2) {
        if (this.f3988i == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        return i2 < 0 ? scrollX > ((int) (((float) clientWidth) * this.f4000y)) : i2 > 0 && scrollX < ((int) (((float) clientWidth) * this.f4001z));
    }

    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof d) && super.checkLayoutParams(layoutParams);
    }

    public final void computeScroll() {
        this.f3994s = true;
        Scroller scroller = this.f3993r;
        if (scroller.isFinished() || !scroller.computeScrollOffset()) {
            d(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = scroller.getCurrX();
        int currY = scroller.getCurrY();
        if (!(scrollX == currX && scrollY == currY)) {
            scrollTo(currX, currY);
            if (!n(currX)) {
                scroller.abortAnimation();
                scrollTo(0, currY);
            }
        }
        WeakHashMap weakHashMap = C0144b0.f2916a;
        postInvalidateOnAnimation();
    }

    public final void d(boolean z2) {
        boolean z3;
        Scroller scroller = this.f3993r;
        if (this.f3987g0 == 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            setScrollingCacheEnabled(false);
            if (!scroller.isFinished()) {
                scroller.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = scroller.getCurrX();
                int currY = scroller.getCurrY();
                if (!(scrollX == currX && scrollY == currY)) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        n(currX);
                    }
                }
            }
        }
        this.f3960D = false;
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f3982d;
            if (i2 >= arrayList.size()) {
                break;
            }
            c cVar = (c) arrayList.get(i2);
            if (cVar.f5302c) {
                cVar.f5302c = false;
                z3 = true;
            }
            i2++;
        }
        if (z3) {
            C0016f0 f0Var = this.f3986f0;
            if (z2) {
                WeakHashMap weakHashMap = C0144b0.f2916a;
                postOnAnimation(f0Var);
                return;
            }
            f0Var.run();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean dispatchKeyEvent(android.view.KeyEvent r6) {
        /*
            r5 = this;
            boolean r0 = super.dispatchKeyEvent(r6)
            r1 = 1
            if (r0 != 0) goto L_0x0060
            int r0 = r6.getAction()
            r2 = 0
            if (r0 != 0) goto L_0x005f
            int r0 = r6.getKeyCode()
            r3 = 21
            r4 = 2
            if (r0 == r3) goto L_0x0048
            r3 = 22
            if (r0 == r3) goto L_0x0036
            r3 = 61
            if (r0 == r3) goto L_0x0020
            goto L_0x005f
        L_0x0020:
            boolean r0 = r6.hasNoModifiers()
            if (r0 == 0) goto L_0x002b
            boolean r6 = r5.b(r4)
            goto L_0x005c
        L_0x002b:
            boolean r6 = r6.hasModifiers(r1)
            if (r6 == 0) goto L_0x005f
            boolean r6 = r5.b(r1)
            goto L_0x005c
        L_0x0036:
            boolean r6 = r6.hasModifiers(r4)
            if (r6 == 0) goto L_0x0041
            boolean r6 = r5.m()
            goto L_0x005c
        L_0x0041:
            r6 = 66
        L_0x0043:
            boolean r6 = r5.b(r6)
            goto L_0x005c
        L_0x0048:
            boolean r6 = r6.hasModifiers(r4)
            if (r6 == 0) goto L_0x0059
            int r6 = r5.f3989j
            if (r6 <= 0) goto L_0x005f
            int r6 = r6 - r1
            r5.f3960D = r2
            r5.u(r6, r2, r1, r2)
            goto L_0x0060
        L_0x0059:
            r6 = 17
            goto L_0x0043
        L_0x005c:
            if (r6 == 0) goto L_0x005f
            goto L_0x0060
        L_0x005f:
            r1 = r2
        L_0x0060:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        c h2;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() == 0 && (h2 = h(childAt)) != null && h2.f5301b == this.f3989j && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    public final void draw(Canvas canvas) {
        boolean z2;
        C0388a aVar;
        EdgeEffect edgeEffect = this.f3976V;
        EdgeEffect edgeEffect2 = this.f3975U;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        if (overScrollMode == 0 || (overScrollMode == 1 && (aVar = this.f3988i) != null && ((X) aVar).f646h > 1)) {
            if (!edgeEffect2.isFinished()) {
                int save = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate((float) (getPaddingTop() + (-height)), this.f4000y * ((float) width));
                edgeEffect2.setSize(height, width);
                z2 = edgeEffect2.draw(canvas);
                canvas.restoreToCount(save);
            } else {
                z2 = false;
            }
            if (!edgeEffect.isFinished()) {
                int save2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate((float) (-getPaddingTop()), (-(this.f4001z + 1.0f)) * ((float) width2));
                edgeEffect.setSize(height2, width2);
                z2 |= edgeEffect.draw(canvas);
                canvas.restoreToCount(save2);
            }
            if (z2) {
                WeakHashMap weakHashMap = C0144b0.f2916a;
                postInvalidateOnAnimation();
                return;
            }
            return;
        }
        edgeEffect2.finish();
        edgeEffect.finish();
    }

    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f3997v;
        if (drawable != null && drawable.isStateful()) {
            drawable.setState(getDrawableState());
        }
    }

    public final void e() {
        boolean z2;
        int i2 = ((X) this.f3988i).f646h;
        this.f3980c = i2;
        ArrayList arrayList = this.f3982d;
        if (arrayList.size() >= (this.f3961E * 2) + 1 || arrayList.size() >= i2) {
            z2 = false;
        } else {
            z2 = true;
        }
        int i3 = this.f3989j;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            C0388a aVar = this.f3988i;
            Fragment fragment = ((c) arrayList.get(i4)).f5300a;
            aVar.getClass();
        }
        Collections.sort(arrayList, f3955i0);
        if (z2) {
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                d dVar = (d) getChildAt(i5).getLayoutParams();
                if (!dVar.f5305a) {
                    dVar.f5307c = 0.0f;
                }
            }
            u(i3, 0, false, true);
            requestLayout();
        }
    }

    public final void f(int i2) {
        g gVar = this.f3983d0;
        if (gVar != null) {
            gVar.onPageSelected(i2);
        }
        ArrayList arrayList = this.f3981c0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                g gVar2 = (g) this.f3981c0.get(i3);
                if (gVar2 != null) {
                    gVar2.onPageSelected(i2);
                }
            }
        }
    }

    public final Rect g(Rect rect, View view) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        while (true) {
            ViewParent parent = view.getParent();
            if (!(parent instanceof ViewGroup) || parent == this) {
                return rect;
            }
            view = (ViewGroup) parent;
            rect.left = view.getLeft() + rect.left;
            rect.right = view.getRight() + rect.right;
            rect.top = view.getTop() + rect.top;
            rect.bottom = view.getBottom() + rect.bottom;
        }
        return rect;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [q0.d, android.view.ViewGroup$LayoutParams] */
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        ? layoutParams = new ViewGroup.LayoutParams(-1, -1);
        layoutParams.f5307c = 0.0f;
        return layoutParams;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [q0.d, android.view.ViewGroup$LayoutParams] */
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        ? layoutParams = new ViewGroup.LayoutParams(context, attributeSet);
        layoutParams.f5307c = 0.0f;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f3954h0);
        layoutParams.f5306b = obtainStyledAttributes.getInteger(0, 48);
        obtainStyledAttributes.recycle();
        return layoutParams;
    }

    public C0388a getAdapter() {
        return this.f3988i;
    }

    public final int getChildDrawingOrder(int i2, int i3) {
        throw null;
    }

    public int getCurrentItem() {
        return this.f3989j;
    }

    public int getOffscreenPageLimit() {
        return this.f3961E;
    }

    public int getPageMargin() {
        return this.f3996u;
    }

    public final c h(View view) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f3982d;
            if (i2 >= arrayList.size()) {
                return null;
            }
            c cVar = (c) arrayList.get(i2);
            C0388a aVar = this.f3988i;
            Fragment fragment = cVar.f5300a;
            ((X) aVar).getClass();
            if (fragment.getView() == view) {
                return cVar;
            }
            i2++;
        }
    }

    public final c i() {
        float f2;
        float f3;
        c cVar;
        int i2;
        int clientWidth = getClientWidth();
        float f4 = 0.0f;
        if (clientWidth > 0) {
            f2 = ((float) getScrollX()) / ((float) clientWidth);
        } else {
            f2 = 0.0f;
        }
        if (clientWidth > 0) {
            f3 = ((float) this.f3996u) / ((float) clientWidth);
        } else {
            f3 = 0.0f;
        }
        int i3 = 0;
        boolean z2 = true;
        c cVar2 = null;
        int i4 = -1;
        float f5 = 0.0f;
        while (true) {
            ArrayList arrayList = this.f3982d;
            if (i3 >= arrayList.size()) {
                return cVar2;
            }
            c cVar3 = (c) arrayList.get(i3);
            if (z2 || cVar3.f5301b == (i2 = i4 + 1)) {
                cVar = cVar3;
            } else {
                c cVar4 = this.f3985f;
                cVar4.f5304e = f4 + f5 + f3;
                cVar4.f5301b = i2;
                this.f3988i.getClass();
                cVar4.f5303d = 1.0f;
                i3--;
                cVar = cVar4;
            }
            f4 = cVar.f5304e;
            float f6 = cVar.f5303d + f4 + f3;
            if (!z2 && f2 < f4) {
                return cVar2;
            }
            if (f2 < f6 || i3 == arrayList.size() - 1) {
                return cVar;
            }
            int i5 = cVar.f5301b;
            float f7 = cVar.f5303d;
            i3++;
            z2 = false;
            c cVar5 = cVar;
            i4 = i5;
            f5 = f7;
            cVar2 = cVar5;
        }
        return cVar;
    }

    public final c j(int i2) {
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.f3982d;
            if (i3 >= arrayList.size()) {
                return null;
            }
            c cVar = (c) arrayList.get(i3);
            if (cVar.f5301b == i2) {
                return cVar;
            }
            i3++;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0065  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void k(int r13, float r14, int r15) {
        /*
            r12 = this;
            int r0 = r12.f3979b0
            r1 = 0
            r2 = 1
            if (r0 <= 0) goto L_0x006c
            int r0 = r12.getScrollX()
            int r3 = r12.getPaddingLeft()
            int r4 = r12.getPaddingRight()
            int r5 = r12.getWidth()
            int r6 = r12.getChildCount()
            r7 = r1
        L_0x001b:
            if (r7 >= r6) goto L_0x006c
            android.view.View r8 = r12.getChildAt(r7)
            android.view.ViewGroup$LayoutParams r9 = r8.getLayoutParams()
            q0.d r9 = (q0.d) r9
            boolean r10 = r9.f5305a
            if (r10 != 0) goto L_0x002c
            goto L_0x0069
        L_0x002c:
            int r9 = r9.f5306b
            r9 = r9 & 7
            if (r9 == r2) goto L_0x0050
            r10 = 3
            if (r9 == r10) goto L_0x004a
            r10 = 5
            if (r9 == r10) goto L_0x003a
            r9 = r3
            goto L_0x005d
        L_0x003a:
            int r9 = r5 - r4
            int r10 = r8.getMeasuredWidth()
            int r9 = r9 - r10
            int r10 = r8.getMeasuredWidth()
            int r4 = r4 + r10
        L_0x0046:
            r11 = r9
            r9 = r3
            r3 = r11
            goto L_0x005d
        L_0x004a:
            int r9 = r8.getWidth()
            int r9 = r9 + r3
            goto L_0x005d
        L_0x0050:
            int r9 = r8.getMeasuredWidth()
            int r9 = r5 - r9
            int r9 = r9 / 2
            int r9 = java.lang.Math.max(r9, r3)
            goto L_0x0046
        L_0x005d:
            int r3 = r3 + r0
            int r10 = r8.getLeft()
            int r3 = r3 - r10
            if (r3 == 0) goto L_0x0068
            r8.offsetLeftAndRight(r3)
        L_0x0068:
            r3 = r9
        L_0x0069:
            int r7 = r7 + 1
            goto L_0x001b
        L_0x006c:
            q0.g r0 = r12.f3983d0
            if (r0 == 0) goto L_0x0073
            r0.onPageScrolled(r13, r14, r15)
        L_0x0073:
            java.util.ArrayList r0 = r12.f3981c0
            if (r0 == 0) goto L_0x008d
            int r0 = r0.size()
        L_0x007b:
            if (r1 >= r0) goto L_0x008d
            java.util.ArrayList r3 = r12.f3981c0
            java.lang.Object r3 = r3.get(r1)
            q0.g r3 = (q0.g) r3
            if (r3 == 0) goto L_0x008a
            r3.onPageScrolled(r13, r14, r15)
        L_0x008a:
            int r1 = r1 + 1
            goto L_0x007b
        L_0x008d:
            r12.f3978a0 = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.k(int, float, int):void");
    }

    public final void l(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f3970O) {
            int i2 = actionIndex == 0 ? 1 : 0;
            this.f3966K = motionEvent.getX(i2);
            this.f3970O = motionEvent.getPointerId(i2);
            VelocityTracker velocityTracker = this.f3971P;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    public final boolean m() {
        int i2;
        C0388a aVar = this.f3988i;
        if (aVar == null || (i2 = this.f3989j) >= ((X) aVar).f646h - 1) {
            return false;
        }
        this.f3960D = false;
        u(i2 + 1, 0, true, false);
        return true;
    }

    public final boolean n(int i2) {
        if (this.f3982d.size() != 0) {
            c i3 = i();
            int clientWidth = getClientWidth();
            int i4 = this.f3996u;
            int i5 = clientWidth + i4;
            float f2 = (float) clientWidth;
            int i6 = i3.f5301b;
            float f3 = ((((float) i2) / f2) - i3.f5304e) / (i3.f5303d + (((float) i4) / f2));
            this.f3978a0 = false;
            k(i6, f3, (int) (((float) i5) * f3));
            if (this.f3978a0) {
                return true;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        } else if (this.f3977W) {
            return false;
        } else {
            this.f3978a0 = false;
            k(0, 0.0f, 0);
            if (this.f3978a0) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
    }

    public final boolean o(float f2) {
        boolean z2;
        boolean z3;
        float f3 = this.f3966K - f2;
        this.f3966K = f2;
        float scrollX = ((float) getScrollX()) + f3;
        float clientWidth = (float) getClientWidth();
        float f4 = this.f4000y * clientWidth;
        float f5 = this.f4001z * clientWidth;
        ArrayList arrayList = this.f3982d;
        boolean z4 = false;
        c cVar = (c) arrayList.get(0);
        c cVar2 = (c) arrayList.get(arrayList.size() - 1);
        if (cVar.f5301b != 0) {
            f4 = cVar.f5304e * clientWidth;
            z2 = false;
        } else {
            z2 = true;
        }
        if (cVar2.f5301b != ((X) this.f3988i).f646h - 1) {
            f5 = cVar2.f5304e * clientWidth;
            z3 = false;
        } else {
            z3 = true;
        }
        if (scrollX < f4) {
            if (z2) {
                this.f3975U.onPull(Math.abs(f4 - scrollX) / clientWidth);
                z4 = true;
            }
            scrollX = f4;
        } else if (scrollX > f5) {
            if (z3) {
                this.f3976V.onPull(Math.abs(scrollX - f5) / clientWidth);
                z4 = true;
            }
            scrollX = f5;
        }
        int i2 = (int) scrollX;
        this.f3966K = (scrollX - ((float) i2)) + this.f3966K;
        scrollTo(i2, getScrollY());
        n(i2);
        return z4;
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f3977W = true;
    }

    public final void onDetachedFromWindow() {
        removeCallbacks(this.f3986f0);
        Scroller scroller = this.f3993r;
        if (scroller != null && !scroller.isFinished()) {
            this.f3993r.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0052  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x005c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onDraw(android.graphics.Canvas r19) {
        /*
            r18 = this;
            r0 = r18
            super.onDraw(r19)
            int r1 = r0.f3996u
            if (r1 <= 0) goto L_0x00a8
            android.graphics.drawable.Drawable r1 = r0.f3997v
            if (r1 == 0) goto L_0x00a8
            java.util.ArrayList r1 = r0.f3982d
            int r2 = r1.size()
            if (r2 <= 0) goto L_0x00a8
            q0.a r2 = r0.f3988i
            if (r2 == 0) goto L_0x00a8
            int r2 = r18.getScrollX()
            int r3 = r18.getWidth()
            int r4 = r0.f3996u
            float r4 = (float) r4
            float r5 = (float) r3
            float r4 = r4 / r5
            r6 = 0
            java.lang.Object r7 = r1.get(r6)
            q0.c r7 = (q0.c) r7
            float r8 = r7.f5304e
            int r9 = r1.size()
            int r10 = r7.f5301b
            int r11 = r9 + -1
            java.lang.Object r11 = r1.get(r11)
            q0.c r11 = (q0.c) r11
            int r11 = r11.f5301b
        L_0x003f:
            if (r10 >= r11) goto L_0x00a8
        L_0x0041:
            int r12 = r7.f5301b
            if (r10 <= r12) goto L_0x0050
            if (r6 >= r9) goto L_0x0050
            int r6 = r6 + 1
            java.lang.Object r7 = r1.get(r6)
            q0.c r7 = (q0.c) r7
            goto L_0x0041
        L_0x0050:
            if (r10 != r12) goto L_0x005c
            float r8 = r7.f5304e
            float r12 = r7.f5303d
            float r13 = r8 + r12
            float r13 = r13 * r5
            float r8 = r8 + r12
            float r8 = r8 + r4
            goto L_0x0069
        L_0x005c:
            q0.a r12 = r0.f3988i
            r12.getClass()
            r12 = 1065353216(0x3f800000, float:1.0)
            float r13 = r8 + r12
            float r13 = r13 * r5
            float r12 = r12 + r4
            float r12 = r12 + r8
            r8 = r12
        L_0x0069:
            int r12 = r0.f3996u
            float r12 = (float) r12
            float r12 = r12 + r13
            float r14 = (float) r2
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 <= 0) goto L_0x0093
            android.graphics.drawable.Drawable r12 = r0.f3997v
            int r14 = java.lang.Math.round(r13)
            int r15 = r0.f3998w
            r16 = r1
            int r1 = r0.f3996u
            float r1 = (float) r1
            float r1 = r1 + r13
            int r1 = java.lang.Math.round(r1)
            r17 = r4
            int r4 = r0.f3999x
            r12.setBounds(r14, r15, r1, r4)
            android.graphics.drawable.Drawable r1 = r0.f3997v
            r4 = r19
            r1.draw(r4)
            goto L_0x0099
        L_0x0093:
            r16 = r1
            r17 = r4
            r4 = r19
        L_0x0099:
            int r1 = r2 + r3
            float r1 = (float) r1
            int r1 = (r13 > r1 ? 1 : (r13 == r1 ? 0 : -1))
            if (r1 <= 0) goto L_0x00a1
            goto L_0x00a8
        L_0x00a1:
            int r10 = r10 + 1
            r1 = r16
            r4 = r17
            goto L_0x003f
        L_0x00a8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.onDraw(android.graphics.Canvas):void");
    }

    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        float f2;
        int i2 = this.f3965J;
        Scroller scroller = this.f3993r;
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            s();
            return false;
        }
        if (action != 0) {
            if (this.F) {
                return true;
            }
            if (this.f3962G) {
                return false;
            }
        }
        if (action == 0) {
            float x2 = motionEvent.getX();
            this.f3968M = x2;
            this.f3966K = x2;
            float y2 = motionEvent.getY();
            this.f3969N = y2;
            this.f3967L = y2;
            this.f3970O = motionEvent.getPointerId(0);
            this.f3962G = false;
            this.f3994s = true;
            scroller.computeScrollOffset();
            if (this.f3987g0 != 2 || Math.abs(scroller.getFinalX() - scroller.getCurrX()) <= this.f3974T) {
                d(false);
                this.F = false;
            } else {
                scroller.abortAnimation();
                this.f3960D = false;
                p();
                this.F = true;
                ViewParent parent = getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                setScrollState(1);
            }
        } else if (action == 2) {
            int i3 = this.f3970O;
            if (i3 != -1) {
                int findPointerIndex = motionEvent.findPointerIndex(i3);
                float x3 = motionEvent.getX(findPointerIndex);
                float f3 = x3 - this.f3966K;
                float abs = Math.abs(f3);
                float y3 = motionEvent.getY(findPointerIndex);
                float abs2 = Math.abs(y3 - this.f3969N);
                int i4 = (f3 > 0.0f ? 1 : (f3 == 0.0f ? 0 : -1));
                if (i4 != 0) {
                    float f4 = this.f3966K;
                    if ((f4 >= ((float) this.f3964I) || i4 <= 0) && ((f4 <= ((float) (getWidth() - this.f3964I)) || f3 >= 0.0f) && c((int) f3, (int) x3, (int) y3, this, false))) {
                        this.f3966K = x3;
                        this.f3967L = y3;
                        this.f3962G = true;
                        return false;
                    }
                }
                float f5 = (float) i2;
                if (abs > f5 && abs * 0.5f > abs2) {
                    this.F = true;
                    ViewParent parent2 = getParent();
                    if (parent2 != null) {
                        parent2.requestDisallowInterceptTouchEvent(true);
                    }
                    setScrollState(1);
                    float f6 = this.f3968M;
                    float f7 = (float) i2;
                    if (i4 > 0) {
                        f2 = f6 + f7;
                    } else {
                        f2 = f6 - f7;
                    }
                    this.f3966K = f2;
                    this.f3967L = y3;
                    setScrollingCacheEnabled(true);
                } else if (abs2 > f5) {
                    this.f3962G = true;
                }
                if (this.F && o(x3)) {
                    WeakHashMap weakHashMap = C0144b0.f2916a;
                    postInvalidateOnAnimation();
                }
            }
        } else if (action == 6) {
            l(motionEvent);
        }
        if (this.f3971P == null) {
            this.f3971P = VelocityTracker.obtain();
        }
        this.f3971P.addMovement(motionEvent);
        return this.F;
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0072  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0094  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onLayout(boolean r19, int r20, int r21, int r22, int r23) {
        /*
            r18 = this;
            r0 = r18
            int r1 = r18.getChildCount()
            int r2 = r22 - r20
            int r3 = r23 - r21
            int r4 = r18.getPaddingLeft()
            int r5 = r18.getPaddingTop()
            int r6 = r18.getPaddingRight()
            int r7 = r18.getPaddingBottom()
            int r8 = r18.getScrollX()
            r10 = 0
            r11 = 0
        L_0x0020:
            r12 = 8
            if (r10 >= r1) goto L_0x00b8
            android.view.View r13 = r0.getChildAt(r10)
            int r14 = r13.getVisibility()
            if (r14 == r12) goto L_0x00b4
            android.view.ViewGroup$LayoutParams r12 = r13.getLayoutParams()
            q0.d r12 = (q0.d) r12
            boolean r14 = r12.f5305a
            if (r14 == 0) goto L_0x00b4
            int r12 = r12.f5306b
            r14 = r12 & 7
            r12 = r12 & 112(0x70, float:1.57E-43)
            r15 = 1
            if (r14 == r15) goto L_0x0061
            r15 = 3
            if (r14 == r15) goto L_0x005b
            r15 = 5
            if (r14 == r15) goto L_0x0049
            r14 = r4
            goto L_0x006e
        L_0x0049:
            int r14 = r2 - r6
            int r15 = r13.getMeasuredWidth()
            int r14 = r14 - r15
            int r15 = r13.getMeasuredWidth()
            int r6 = r6 + r15
        L_0x0055:
            r17 = r14
            r14 = r4
            r4 = r17
            goto L_0x006e
        L_0x005b:
            int r14 = r13.getMeasuredWidth()
            int r14 = r14 + r4
            goto L_0x006e
        L_0x0061:
            int r14 = r13.getMeasuredWidth()
            int r14 = r2 - r14
            int r14 = r14 / 2
            int r14 = java.lang.Math.max(r14, r4)
            goto L_0x0055
        L_0x006e:
            r15 = 16
            if (r12 == r15) goto L_0x0094
            r15 = 48
            if (r12 == r15) goto L_0x008e
            r15 = 80
            if (r12 == r15) goto L_0x007c
            r12 = r5
            goto L_0x00a1
        L_0x007c:
            int r12 = r3 - r7
            int r15 = r13.getMeasuredHeight()
            int r12 = r12 - r15
            int r15 = r13.getMeasuredHeight()
            int r7 = r7 + r15
        L_0x0088:
            r17 = r12
            r12 = r5
            r5 = r17
            goto L_0x00a1
        L_0x008e:
            int r12 = r13.getMeasuredHeight()
            int r12 = r12 + r5
            goto L_0x00a1
        L_0x0094:
            int r12 = r13.getMeasuredHeight()
            int r12 = r3 - r12
            int r12 = r12 / 2
            int r12 = java.lang.Math.max(r12, r5)
            goto L_0x0088
        L_0x00a1:
            int r4 = r4 + r8
            int r15 = r13.getMeasuredWidth()
            int r15 = r15 + r4
            int r16 = r13.getMeasuredHeight()
            int r9 = r16 + r5
            r13.layout(r4, r5, r15, r9)
            int r11 = r11 + 1
            r5 = r12
            r4 = r14
        L_0x00b4:
            int r10 = r10 + 1
            goto L_0x0020
        L_0x00b8:
            int r2 = r2 - r4
            int r2 = r2 - r6
            r6 = 0
        L_0x00bb:
            if (r6 >= r1) goto L_0x0108
            android.view.View r8 = r0.getChildAt(r6)
            int r9 = r8.getVisibility()
            if (r9 == r12) goto L_0x0105
            android.view.ViewGroup$LayoutParams r9 = r8.getLayoutParams()
            q0.d r9 = (q0.d) r9
            boolean r10 = r9.f5305a
            if (r10 != 0) goto L_0x0105
            q0.c r10 = r0.h(r8)
            if (r10 == 0) goto L_0x0105
            float r13 = (float) r2
            float r10 = r10.f5304e
            float r10 = r10 * r13
            int r10 = (int) r10
            int r10 = r10 + r4
            boolean r14 = r9.f5308d
            if (r14 == 0) goto L_0x00f8
            r14 = 0
            r9.f5308d = r14
            float r9 = r9.f5307c
            float r13 = r13 * r9
            int r9 = (int) r13
            r13 = 1073741824(0x40000000, float:2.0)
            int r9 = android.view.View.MeasureSpec.makeMeasureSpec(r9, r13)
            int r14 = r3 - r5
            int r14 = r14 - r7
            int r13 = android.view.View.MeasureSpec.makeMeasureSpec(r14, r13)
            r8.measure(r9, r13)
        L_0x00f8:
            int r9 = r8.getMeasuredWidth()
            int r9 = r9 + r10
            int r13 = r8.getMeasuredHeight()
            int r13 = r13 + r5
            r8.layout(r10, r5, r9, r13)
        L_0x0105:
            int r6 = r6 + 1
            goto L_0x00bb
        L_0x0108:
            r0.f3998w = r5
            int r3 = r3 - r7
            r0.f3999x = r3
            r0.f3979b0 = r11
            boolean r1 = r0.f3977W
            if (r1 == 0) goto L_0x011a
            int r1 = r0.f3989j
            r2 = 0
            r0.t(r1, r2, r2, r2)
            goto L_0x011b
        L_0x011a:
            r2 = 0
        L_0x011b:
            r0.f3977W = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.onLayout(boolean, int, int, int, int):void");
    }

    public final void onMeasure(int i2, int i3) {
        d dVar;
        d dVar2;
        int i4;
        setMeasuredDimension(View.getDefaultSize(0, i2), View.getDefaultSize(0, i3));
        int measuredWidth = getMeasuredWidth();
        this.f3964I = Math.min(measuredWidth / 10, this.f3963H);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i5 = 0;
        while (true) {
            boolean z2 = true;
            int i6 = Ints.MAX_POWER_OF_TWO;
            if (i5 >= childCount) {
                break;
            }
            View childAt = getChildAt(i5);
            if (!(childAt.getVisibility() == 8 || (dVar2 = (d) childAt.getLayoutParams()) == null || !dVar2.f5305a)) {
                int i7 = dVar2.f5306b;
                int i8 = i7 & 7;
                int i9 = i7 & 112;
                boolean z3 = i9 == 48 || i9 == 80;
                if (!(i8 == 3 || i8 == 5)) {
                    z2 = false;
                }
                int i10 = Integer.MIN_VALUE;
                if (z3) {
                    i4 = Integer.MIN_VALUE;
                    i10 = 1073741824;
                } else {
                    i4 = z2 ? 1073741824 : Integer.MIN_VALUE;
                }
                int i11 = dVar2.width;
                if (i11 != -2) {
                    if (i11 == -1) {
                        i11 = paddingLeft;
                    }
                    i10 = 1073741824;
                } else {
                    i11 = paddingLeft;
                }
                int i12 = dVar2.height;
                if (i12 == -2) {
                    i12 = measuredHeight;
                    i6 = i4;
                } else if (i12 == -1) {
                    i12 = measuredHeight;
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i11, i10), View.MeasureSpec.makeMeasureSpec(i12, i6));
                if (z3) {
                    measuredHeight -= childAt.getMeasuredHeight();
                } else if (z2) {
                    paddingLeft -= childAt.getMeasuredWidth();
                }
            }
            i5++;
        }
        View.MeasureSpec.makeMeasureSpec(paddingLeft, Ints.MAX_POWER_OF_TWO);
        this.f3957A = View.MeasureSpec.makeMeasureSpec(measuredHeight, Ints.MAX_POWER_OF_TWO);
        this.f3958B = true;
        p();
        this.f3958B = false;
        int childCount2 = getChildCount();
        for (int i13 = 0; i13 < childCount2; i13++) {
            View childAt2 = getChildAt(i13);
            if (childAt2.getVisibility() != 8 && ((dVar = (d) childAt2.getLayoutParams()) == null || !dVar.f5305a)) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (((float) paddingLeft) * dVar.f5307c), Ints.MAX_POWER_OF_TWO), this.f3957A);
            }
        }
    }

    public final boolean onRequestFocusInDescendants(int i2, Rect rect) {
        int i3;
        int i4;
        int i5;
        c h2;
        int childCount = getChildCount();
        if ((i2 & 2) != 0) {
            i4 = childCount;
            i5 = 0;
            i3 = 1;
        } else {
            i5 = childCount - 1;
            i4 = -1;
            i3 = -1;
        }
        while (i5 != i4) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() == 0 && (h2 = h(childAt)) != null && h2.f5301b == this.f3989j && childAt.requestFocus(i2, rect)) {
                return true;
            }
            i5 += i3;
        }
        return false;
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof h)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        h hVar = (h) parcelable;
        super.onRestoreInstanceState(hVar.getSuperState());
        C0388a aVar = this.f3988i;
        ClassLoader classLoader = hVar.f5312f;
        if (aVar != null) {
            aVar.c(hVar.f5311d, classLoader);
            u(hVar.f5310c, 0, false, true);
            return;
        }
        this.f3990o = hVar.f5310c;
        this.f3991p = hVar.f5311d;
        this.f3992q = classLoader;
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [android.os.Parcelable, R.c, q0.h] */
    public final Parcelable onSaveInstanceState() {
        Bundle bundle;
        ? cVar = new R.c(super.onSaveInstanceState());
        cVar.f5310c = this.f3989j;
        C0388a aVar = this.f3988i;
        if (aVar != null) {
            X x2 = (X) aVar;
            ArrayList arrayList = x2.f643d;
            if (arrayList.size() > 0) {
                bundle = new Bundle();
                C0206z[] zVarArr = new C0206z[arrayList.size()];
                arrayList.toArray(zVarArr);
                bundle.putParcelableArray("states", zVarArr);
            } else {
                bundle = null;
            }
            int i2 = 0;
            while (true) {
                ArrayList arrayList2 = x2.f644e;
                if (i2 >= arrayList2.size()) {
                    break;
                }
                Fragment fragment = (Fragment) arrayList2.get(i2);
                if (fragment != null && fragment.isAdded()) {
                    if (bundle == null) {
                        bundle = new Bundle();
                    }
                    x2.f641b.Q(bundle, a.n(i2, "f"), fragment);
                }
                i2++;
            }
            cVar.f5311d = bundle;
        }
        return cVar;
    }

    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        if (i2 != i4) {
            int i6 = this.f3996u;
            r(i2, i4, i6, i6);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:69:0x0173  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onTouchEvent(android.view.MotionEvent r9) {
        /*
            r8 = this;
            r0 = 1
            int r1 = r8.f3965J
            int r2 = r9.getAction()
            r3 = 0
            if (r2 != 0) goto L_0x0011
            int r2 = r9.getEdgeFlags()
            if (r2 == 0) goto L_0x0011
            return r3
        L_0x0011:
            q0.a r2 = r8.f3988i
            if (r2 == 0) goto L_0x019a
            H0.X r2 = (H0.X) r2
            int r2 = r2.f646h
            if (r2 != 0) goto L_0x001d
            goto L_0x019a
        L_0x001d:
            android.view.VelocityTracker r2 = r8.f3971P
            if (r2 != 0) goto L_0x0027
            android.view.VelocityTracker r2 = android.view.VelocityTracker.obtain()
            r8.f3971P = r2
        L_0x0027:
            android.view.VelocityTracker r2 = r8.f3971P
            r2.addMovement(r9)
            int r2 = r9.getAction()
            r2 = r2 & 255(0xff, float:3.57E-43)
            if (r2 == 0) goto L_0x0179
            if (r2 == r0) goto L_0x00e3
            r4 = 2
            if (r2 == r4) goto L_0x0076
            r1 = 3
            if (r2 == r1) goto L_0x0067
            r1 = 5
            if (r2 == r1) goto L_0x0055
            r1 = 6
            if (r2 == r1) goto L_0x0044
            goto L_0x0199
        L_0x0044:
            r8.l(r9)
            int r1 = r8.f3970O
            int r1 = r9.findPointerIndex(r1)
            float r9 = r9.getX(r1)
            r8.f3966K = r9
            goto L_0x0199
        L_0x0055:
            int r1 = r9.getActionIndex()
            float r2 = r9.getX(r1)
            r8.f3966K = r2
            int r9 = r9.getPointerId(r1)
        L_0x0063:
            r8.f3970O = r9
            goto L_0x0199
        L_0x0067:
            boolean r9 = r8.F
            if (r9 == 0) goto L_0x0199
            int r9 = r8.f3989j
            r8.t(r9, r3, r0, r3)
        L_0x0070:
            boolean r9 = r8.s()
            goto L_0x0171
        L_0x0076:
            boolean r2 = r8.F
            if (r2 != 0) goto L_0x00cf
            int r2 = r8.f3970O
            int r2 = r9.findPointerIndex(r2)
            r3 = -1
            if (r2 != r3) goto L_0x0084
            goto L_0x0070
        L_0x0084:
            float r3 = r9.getX(r2)
            float r4 = r8.f3966K
            float r4 = r3 - r4
            float r4 = java.lang.Math.abs(r4)
            float r2 = r9.getY(r2)
            float r5 = r8.f3967L
            float r5 = r2 - r5
            float r5 = java.lang.Math.abs(r5)
            float r6 = (float) r1
            int r6 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r6 <= 0) goto L_0x00cf
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 <= 0) goto L_0x00cf
            r8.F = r0
            android.view.ViewParent r4 = r8.getParent()
            if (r4 == 0) goto L_0x00b0
            r4.requestDisallowInterceptTouchEvent(r0)
        L_0x00b0:
            float r4 = r8.f3968M
            float r3 = r3 - r4
            r5 = 0
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            float r1 = (float) r1
            if (r3 <= 0) goto L_0x00bb
            float r4 = r4 + r1
            goto L_0x00bc
        L_0x00bb:
            float r4 = r4 - r1
        L_0x00bc:
            r8.f3966K = r4
            r8.f3967L = r2
            r8.setScrollState(r0)
            r8.setScrollingCacheEnabled(r0)
            android.view.ViewParent r1 = r8.getParent()
            if (r1 == 0) goto L_0x00cf
            r1.requestDisallowInterceptTouchEvent(r0)
        L_0x00cf:
            boolean r1 = r8.F
            if (r1 == 0) goto L_0x0199
            int r1 = r8.f3970O
            int r1 = r9.findPointerIndex(r1)
            float r9 = r9.getX(r1)
            boolean r9 = r8.o(r9)
            goto L_0x0171
        L_0x00e3:
            boolean r1 = r8.F
            if (r1 == 0) goto L_0x0199
            android.view.VelocityTracker r1 = r8.f3971P
            int r2 = r8.f3973R
            float r2 = (float) r2
            r4 = 1000(0x3e8, float:1.401E-42)
            r1.computeCurrentVelocity(r4, r2)
            int r2 = r8.f3970O
            float r1 = r1.getXVelocity(r2)
            int r1 = (int) r1
            r8.f3960D = r0
            int r2 = r8.getClientWidth()
            int r4 = r8.getScrollX()
            q0.c r5 = r8.i()
            int r6 = r8.f3996u
            float r6 = (float) r6
            float r2 = (float) r2
            float r6 = r6 / r2
            int r7 = r5.f5301b
            float r4 = (float) r4
            float r4 = r4 / r2
            float r2 = r5.f5304e
            float r4 = r4 - r2
            float r2 = r5.f5303d
            float r2 = r2 + r6
            float r4 = r4 / r2
            int r2 = r8.f3970O
            int r2 = r9.findPointerIndex(r2)
            float r9 = r9.getX(r2)
            float r2 = r8.f3968M
            float r9 = r9 - r2
            int r9 = (int) r9
            int r9 = java.lang.Math.abs(r9)
            int r2 = r8.S
            if (r9 <= r2) goto L_0x0139
            int r9 = java.lang.Math.abs(r1)
            int r2 = r8.f3972Q
            if (r9 <= r2) goto L_0x0139
            if (r1 <= 0) goto L_0x0137
            goto L_0x0147
        L_0x0137:
            int r7 = r7 + r0
            goto L_0x0147
        L_0x0139:
            int r9 = r8.f3989j
            if (r7 < r9) goto L_0x0141
            r9 = 1053609165(0x3ecccccd, float:0.4)
            goto L_0x0144
        L_0x0141:
            r9 = 1058642330(0x3f19999a, float:0.6)
        L_0x0144:
            float r4 = r4 + r9
            int r9 = (int) r4
            int r7 = r7 + r9
        L_0x0147:
            java.util.ArrayList r9 = r8.f3982d
            int r2 = r9.size()
            if (r2 <= 0) goto L_0x016c
            java.lang.Object r2 = r9.get(r3)
            q0.c r2 = (q0.c) r2
            int r3 = r9.size()
            int r3 = r3 - r0
            java.lang.Object r9 = r9.get(r3)
            q0.c r9 = (q0.c) r9
            int r2 = r2.f5301b
            int r9 = r9.f5301b
            int r9 = java.lang.Math.min(r7, r9)
            int r7 = java.lang.Math.max(r2, r9)
        L_0x016c:
            r8.u(r7, r1, r0, r0)
            goto L_0x0070
        L_0x0171:
            if (r9 == 0) goto L_0x0199
            java.util.WeakHashMap r9 = androidx.core.view.C0144b0.f2916a
            r8.postInvalidateOnAnimation()
            goto L_0x0199
        L_0x0179:
            android.widget.Scroller r1 = r8.f3993r
            r1.abortAnimation()
            r8.f3960D = r3
            r8.p()
            float r1 = r9.getX()
            r8.f3968M = r1
            r8.f3966K = r1
            float r1 = r9.getY()
            r8.f3969N = r1
            r8.f3967L = r1
            int r9 = r9.getPointerId(r3)
            goto L_0x0063
        L_0x0199:
            return r0
        L_0x019a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void p() {
        q(this.f3989j);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0058, code lost:
        if (r10 == r11) goto L_0x005f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00b4, code lost:
        if (r11 >= 0) goto L_0x00b6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x00bd, code lost:
        r5 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x00cc, code lost:
        if (r11 >= 0) goto L_0x00b6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x00db, code lost:
        if (r11 >= 0) goto L_0x00b6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x0129, code lost:
        if (r12 < r8.size()) goto L_0x012b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x0132, code lost:
        r5 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x0143, code lost:
        if (r12 < r8.size()) goto L_0x012b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x0153, code lost:
        if (r12 < r8.size()) goto L_0x012b;
     */
    /* JADX WARNING: Removed duplicated region for block: B:183:0x02ea  */
    /* JADX WARNING: Removed duplicated region for block: B:246:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void q(int r19) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            int r2 = r0.f3989j
            if (r2 == r1) goto L_0x000f
            q0.c r2 = r0.j(r2)
            r0.f3989j = r1
            goto L_0x0010
        L_0x000f:
            r2 = 0
        L_0x0010:
            q0.a r1 = r0.f3988i
            if (r1 != 0) goto L_0x0015
            return
        L_0x0015:
            boolean r1 = r0.f3960D
            if (r1 == 0) goto L_0x001a
            return
        L_0x001a:
            android.os.IBinder r1 = r18.getWindowToken()
            if (r1 != 0) goto L_0x0021
            return
        L_0x0021:
            q0.a r1 = r0.f3988i
            r1.e(r0)
            int r1 = r0.f3961E
            int r4 = r0.f3989j
            int r4 = r4 - r1
            r5 = 0
            int r4 = java.lang.Math.max(r5, r4)
            q0.a r6 = r0.f3988i
            H0.X r6 = (H0.X) r6
            int r6 = r6.f646h
            int r7 = r6 + -1
            int r8 = r0.f3989j
            int r8 = r8 + r1
            int r1 = java.lang.Math.min(r7, r8)
            int r7 = r0.f3980c
            if (r6 != r7) goto L_0x030d
            r7 = r5
        L_0x0044:
            java.util.ArrayList r8 = r0.f3982d
            int r9 = r8.size()
            if (r7 >= r9) goto L_0x005e
            java.lang.Object r9 = r8.get(r7)
            q0.c r9 = (q0.c) r9
            int r10 = r9.f5301b
            int r11 = r0.f3989j
            if (r10 < r11) goto L_0x005b
            if (r10 != r11) goto L_0x005e
            goto L_0x005f
        L_0x005b:
            int r7 = r7 + 1
            goto L_0x0044
        L_0x005e:
            r9 = 0
        L_0x005f:
            if (r9 != 0) goto L_0x0069
            if (r6 <= 0) goto L_0x0069
            int r9 = r0.f3989j
            q0.c r9 = r0.a(r9, r7)
        L_0x0069:
            if (r9 == 0) goto L_0x0286
            int r11 = r7 + -1
            if (r11 < 0) goto L_0x0076
            java.lang.Object r12 = r8.get(r11)
            q0.c r12 = (q0.c) r12
            goto L_0x0077
        L_0x0076:
            r12 = 0
        L_0x0077:
            int r13 = r18.getClientWidth()
            r14 = 1073741824(0x40000000, float:2.0)
            if (r13 > 0) goto L_0x0081
            r3 = 0
            goto L_0x008d
        L_0x0081:
            float r15 = r9.f5303d
            float r15 = r14 - r15
            int r3 = r18.getPaddingLeft()
            float r3 = (float) r3
            float r10 = (float) r13
            float r3 = r3 / r10
            float r3 = r3 + r15
        L_0x008d:
            int r10 = r0.f3989j
            r15 = 1
            int r10 = r10 - r15
            r16 = 0
        L_0x0093:
            if (r10 < 0) goto L_0x00e2
            int r17 = (r16 > r3 ? 1 : (r16 == r3 ? 0 : -1))
            if (r17 < 0) goto L_0x00c0
            if (r10 >= r4) goto L_0x00c0
            if (r12 != 0) goto L_0x009e
            goto L_0x00e2
        L_0x009e:
            int r5 = r12.f5301b
            if (r10 != r5) goto L_0x00de
            boolean r5 = r12.f5302c
            if (r5 != 0) goto L_0x00de
            r8.remove(r11)
            q0.a r5 = r0.f3988i
            androidx.fragment.app.Fragment r12 = r12.f5300a
            r5.a(r12, r10)
            int r11 = r11 + -1
            int r7 = r7 + -1
            if (r11 < 0) goto L_0x00bd
        L_0x00b6:
            java.lang.Object r5 = r8.get(r11)
            q0.c r5 = (q0.c) r5
            goto L_0x00be
        L_0x00bd:
            r5 = 0
        L_0x00be:
            r12 = r5
            goto L_0x00de
        L_0x00c0:
            if (r12 == 0) goto L_0x00cf
            int r5 = r12.f5301b
            if (r10 != r5) goto L_0x00cf
            float r5 = r12.f5303d
            float r16 = r16 + r5
            int r11 = r11 + -1
            if (r11 < 0) goto L_0x00bd
            goto L_0x00b6
        L_0x00cf:
            int r5 = r11 + 1
            q0.c r5 = r0.a(r10, r5)
            float r5 = r5.f5303d
            float r16 = r16 + r5
            int r7 = r7 + 1
            if (r11 < 0) goto L_0x00bd
            goto L_0x00b6
        L_0x00de:
            int r10 = r10 + -1
            r5 = 0
            goto L_0x0093
        L_0x00e2:
            float r3 = r9.f5303d
            int r4 = r7 + 1
            int r5 = (r3 > r14 ? 1 : (r3 == r14 ? 0 : -1))
            if (r5 >= 0) goto L_0x0159
            int r5 = r8.size()
            if (r4 >= r5) goto L_0x00f7
            java.lang.Object r5 = r8.get(r4)
            q0.c r5 = (q0.c) r5
            goto L_0x00f8
        L_0x00f7:
            r5 = 0
        L_0x00f8:
            if (r13 > 0) goto L_0x00fc
            r10 = 0
            goto L_0x0104
        L_0x00fc:
            int r10 = r18.getPaddingRight()
            float r10 = (float) r10
            float r11 = (float) r13
            float r10 = r10 / r11
            float r10 = r10 + r14
        L_0x0104:
            int r11 = r0.f3989j
            int r11 = r11 + r15
            r12 = r4
        L_0x0108:
            if (r11 >= r6) goto L_0x0159
            int r13 = (r3 > r10 ? 1 : (r3 == r10 ? 0 : -1))
            if (r13 < 0) goto L_0x0134
            if (r11 <= r1) goto L_0x0134
            if (r5 != 0) goto L_0x0113
            goto L_0x0159
        L_0x0113:
            int r13 = r5.f5301b
            if (r11 != r13) goto L_0x0156
            boolean r13 = r5.f5302c
            if (r13 != 0) goto L_0x0156
            r8.remove(r12)
            q0.a r13 = r0.f3988i
            androidx.fragment.app.Fragment r5 = r5.f5300a
            r13.a(r5, r11)
            int r5 = r8.size()
            if (r12 >= r5) goto L_0x0132
        L_0x012b:
            java.lang.Object r5 = r8.get(r12)
            q0.c r5 = (q0.c) r5
            goto L_0x0156
        L_0x0132:
            r5 = 0
            goto L_0x0156
        L_0x0134:
            if (r5 == 0) goto L_0x0146
            int r13 = r5.f5301b
            if (r11 != r13) goto L_0x0146
            float r5 = r5.f5303d
            float r3 = r3 + r5
            int r12 = r12 + 1
            int r5 = r8.size()
            if (r12 >= r5) goto L_0x0132
            goto L_0x012b
        L_0x0146:
            q0.c r5 = r0.a(r11, r12)
            int r12 = r12 + 1
            float r5 = r5.f5303d
            float r3 = r3 + r5
            int r5 = r8.size()
            if (r12 >= r5) goto L_0x0132
            goto L_0x012b
        L_0x0156:
            int r11 = r11 + 1
            goto L_0x0108
        L_0x0159:
            q0.a r1 = r0.f3988i
            H0.X r1 = (H0.X) r1
            int r1 = r1.f646h
            int r3 = r18.getClientWidth()
            if (r3 <= 0) goto L_0x016b
            int r5 = r0.f3996u
            float r5 = (float) r5
            float r3 = (float) r3
            float r5 = r5 / r3
            goto L_0x016c
        L_0x016b:
            r5 = 0
        L_0x016c:
            r3 = 1065353216(0x3f800000, float:1.0)
            if (r2 == 0) goto L_0x01eb
            int r6 = r2.f5301b
            int r10 = r9.f5301b
            if (r6 >= r10) goto L_0x01b4
            float r10 = r2.f5304e
            float r2 = r2.f5303d
            float r10 = r10 + r2
            float r10 = r10 + r5
            int r6 = r6 + r15
            r2 = 0
        L_0x017e:
            int r11 = r9.f5301b
            if (r6 > r11) goto L_0x01eb
            int r11 = r8.size()
            if (r2 >= r11) goto L_0x01eb
        L_0x0188:
            java.lang.Object r11 = r8.get(r2)
            q0.c r11 = (q0.c) r11
            int r12 = r11.f5301b
            if (r6 <= r12) goto L_0x019c
            int r12 = r8.size()
            int r12 = r12 - r15
            if (r2 >= r12) goto L_0x019c
            int r2 = r2 + 1
            goto L_0x0188
        L_0x019c:
            int r12 = r11.f5301b
            if (r6 >= r12) goto L_0x01ab
            q0.a r12 = r0.f3988i
            r12.getClass()
            float r12 = r3 + r5
            float r10 = r10 + r12
            int r6 = r6 + 1
            goto L_0x019c
        L_0x01ab:
            r11.f5304e = r10
            float r11 = r11.f5303d
            float r11 = r11 + r5
            float r10 = r10 + r11
            int r6 = r6 + 1
            goto L_0x017e
        L_0x01b4:
            if (r6 <= r10) goto L_0x01eb
            int r10 = r8.size()
            int r10 = r10 - r15
            float r2 = r2.f5304e
            int r6 = r6 - r15
        L_0x01be:
            int r11 = r9.f5301b
            if (r6 < r11) goto L_0x01eb
            if (r10 < 0) goto L_0x01eb
        L_0x01c4:
            java.lang.Object r11 = r8.get(r10)
            q0.c r11 = (q0.c) r11
            int r12 = r11.f5301b
            if (r6 >= r12) goto L_0x01d3
            if (r10 <= 0) goto L_0x01d3
            int r10 = r10 + -1
            goto L_0x01c4
        L_0x01d3:
            int r12 = r11.f5301b
            if (r6 <= r12) goto L_0x01e2
            q0.a r12 = r0.f3988i
            r12.getClass()
            float r12 = r3 + r5
            float r2 = r2 - r12
            int r6 = r6 + -1
            goto L_0x01d3
        L_0x01e2:
            float r12 = r11.f5303d
            float r12 = r12 + r5
            float r2 = r2 - r12
            r11.f5304e = r2
            int r6 = r6 + -1
            goto L_0x01be
        L_0x01eb:
            int r2 = r8.size()
            float r6 = r9.f5304e
            int r10 = r9.f5301b
            int r11 = r10 + -1
            if (r10 != 0) goto L_0x01f9
            r12 = r6
            goto L_0x01fc
        L_0x01f9:
            r12 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
        L_0x01fc:
            r0.f4000y = r12
            int r1 = r1 - r15
            if (r10 != r1) goto L_0x0206
            float r10 = r9.f5303d
            float r10 = r10 + r6
            float r10 = r10 - r3
            goto L_0x0209
        L_0x0206:
            r10 = 2139095039(0x7f7fffff, float:3.4028235E38)
        L_0x0209:
            r0.f4001z = r10
            int r7 = r7 - r15
        L_0x020c:
            if (r7 < 0) goto L_0x0232
            java.lang.Object r10 = r8.get(r7)
            q0.c r10 = (q0.c) r10
        L_0x0214:
            int r12 = r10.f5301b
            if (r11 <= r12) goto L_0x0223
            q0.a r12 = r0.f3988i
            int r11 = r11 + -1
            r12.getClass()
            float r12 = r3 + r5
            float r6 = r6 - r12
            goto L_0x0214
        L_0x0223:
            float r13 = r10.f5303d
            float r13 = r13 + r5
            float r6 = r6 - r13
            r10.f5304e = r6
            if (r12 != 0) goto L_0x022d
            r0.f4000y = r6
        L_0x022d:
            int r7 = r7 + -1
            int r11 = r11 + -1
            goto L_0x020c
        L_0x0232:
            float r6 = r9.f5304e
            float r7 = r9.f5303d
            float r6 = r6 + r7
            float r6 = r6 + r5
            int r7 = r9.f5301b
            int r7 = r7 + r15
        L_0x023b:
            if (r4 >= r2) goto L_0x0265
            java.lang.Object r10 = r8.get(r4)
            q0.c r10 = (q0.c) r10
        L_0x0243:
            int r11 = r10.f5301b
            if (r7 >= r11) goto L_0x0252
            q0.a r11 = r0.f3988i
            int r7 = r7 + 1
            r11.getClass()
            float r11 = r3 + r5
            float r6 = r6 + r11
            goto L_0x0243
        L_0x0252:
            if (r11 != r1) goto L_0x025a
            float r11 = r10.f5303d
            float r11 = r11 + r6
            float r11 = r11 - r3
            r0.f4001z = r11
        L_0x025a:
            r10.f5304e = r6
            float r10 = r10.f5303d
            float r10 = r10 + r5
            float r6 = r6 + r10
            int r4 = r4 + 1
            int r7 = r7 + 1
            goto L_0x023b
        L_0x0265:
            q0.a r1 = r0.f3988i
            androidx.fragment.app.Fragment r2 = r9.f5300a
            H0.X r1 = (H0.X) r1
            r1.getClass()
            androidx.fragment.app.Fragment r3 = r1.f645f
            r4 = 0
            if (r2 == r3) goto L_0x0287
            if (r3 == 0) goto L_0x027d
            r3.setMenuVisibility(r4)
            androidx.fragment.app.Fragment r3 = r1.f645f
            r3.setUserVisibleHint(r4)
        L_0x027d:
            r2.setMenuVisibility(r15)
            r2.setUserVisibleHint(r15)
            r1.f645f = r2
            goto L_0x0287
        L_0x0286:
            r4 = r5
        L_0x0287:
            q0.a r1 = r0.f3988i
            r1.b()
            int r1 = r18.getChildCount()
            r2 = r4
        L_0x0291:
            if (r2 >= r1) goto L_0x02bf
            android.view.View r3 = r0.getChildAt(r2)
            android.view.ViewGroup$LayoutParams r5 = r3.getLayoutParams()
            q0.d r5 = (q0.d) r5
            r5.getClass()
            boolean r6 = r5.f5305a
            if (r6 != 0) goto L_0x02bb
            float r6 = r5.f5307c
            r7 = 0
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r6 != 0) goto L_0x02bc
            q0.c r3 = r0.h(r3)
            if (r3 == 0) goto L_0x02bc
            float r6 = r3.f5303d
            r5.f5307c = r6
            int r3 = r3.f5301b
            r5.getClass()
            goto L_0x02bc
        L_0x02bb:
            r7 = 0
        L_0x02bc:
            int r2 = r2 + 1
            goto L_0x0291
        L_0x02bf:
            boolean r1 = r18.hasFocus()
            if (r1 == 0) goto L_0x030c
            android.view.View r1 = r18.findFocus()
            if (r1 == 0) goto L_0x02e1
        L_0x02cb:
            android.view.ViewParent r2 = r1.getParent()
            if (r2 == r0) goto L_0x02dc
            if (r2 == 0) goto L_0x02e1
            boolean r1 = r2 instanceof android.view.View
            if (r1 != 0) goto L_0x02d8
            goto L_0x02e1
        L_0x02d8:
            r1 = r2
            android.view.View r1 = (android.view.View) r1
            goto L_0x02cb
        L_0x02dc:
            q0.c r3 = r0.h(r1)
            goto L_0x02e2
        L_0x02e1:
            r3 = 0
        L_0x02e2:
            if (r3 == 0) goto L_0x02ea
            int r1 = r3.f5301b
            int r2 = r0.f3989j
            if (r1 == r2) goto L_0x030c
        L_0x02ea:
            r5 = r4
        L_0x02eb:
            int r1 = r18.getChildCount()
            if (r5 >= r1) goto L_0x030c
            android.view.View r1 = r0.getChildAt(r5)
            q0.c r2 = r0.h(r1)
            if (r2 == 0) goto L_0x0309
            int r2 = r2.f5301b
            int r3 = r0.f3989j
            if (r2 != r3) goto L_0x0309
            r2 = 2
            boolean r1 = r1.requestFocus(r2)
            if (r1 == 0) goto L_0x0309
            goto L_0x030c
        L_0x0309:
            int r5 = r5 + 1
            goto L_0x02eb
        L_0x030c:
            return
        L_0x030d:
            android.content.res.Resources r1 = r18.getResources()     // Catch:{ NotFoundException -> 0x031a }
            int r2 = r18.getId()     // Catch:{ NotFoundException -> 0x031a }
            java.lang.String r1 = r1.getResourceName(r2)     // Catch:{ NotFoundException -> 0x031a }
            goto L_0x0322
        L_0x031a:
            int r1 = r18.getId()
            java.lang.String r1 = java.lang.Integer.toHexString(r1)
        L_0x0322:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "The application's PagerAdapter changed the adapter's contents without calling PagerAdapter#notifyDataSetChanged! Expected adapter item count: "
            r3.<init>(r4)
            int r4 = r0.f3980c
            r3.append(r4)
            java.lang.String r4 = ", found: "
            r3.append(r4)
            r3.append(r6)
            java.lang.String r4 = " Pager id: "
            r3.append(r4)
            r3.append(r1)
            java.lang.String r1 = " Pager class: "
            r3.append(r1)
            java.lang.Class r1 = r18.getClass()
            r3.append(r1)
            java.lang.String r1 = " Problematic adapter: "
            r3.append(r1)
            q0.a r1 = r0.f3988i
            java.lang.Class r1 = r1.getClass()
            r3.append(r1)
            java.lang.String r1 = r3.toString()
            r2.<init>(r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.viewpager.widget.ViewPager.q(int):void");
    }

    public final void r(int i2, int i3, int i4, int i5) {
        int min;
        if (i3 <= 0 || this.f3982d.isEmpty()) {
            c j2 = j(this.f3989j);
            min = (int) ((j2 != null ? Math.min(j2.f5304e, this.f4001z) : 0.0f) * ((float) ((i2 - getPaddingLeft()) - getPaddingRight())));
            if (min != getScrollX()) {
                d(false);
            } else {
                return;
            }
        } else if (!this.f3993r.isFinished()) {
            this.f3993r.setFinalX(getCurrentItem() * getClientWidth());
            return;
        } else {
            min = (int) ((((float) getScrollX()) / ((float) (((i3 - getPaddingLeft()) - getPaddingRight()) + i5))) * ((float) (((i2 - getPaddingLeft()) - getPaddingRight()) + i4)));
        }
        scrollTo(min, getScrollY());
    }

    public final void removeView(View view) {
        if (this.f3958B) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    public final boolean s() {
        this.f3970O = -1;
        this.F = false;
        this.f3962G = false;
        VelocityTracker velocityTracker = this.f3971P;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f3971P = null;
        }
        this.f3975U.onRelease();
        this.f3976V.onRelease();
        if (this.f3975U.isFinished() || this.f3976V.isFinished()) {
            return true;
        }
        return false;
    }

    public void setAdapter(C0388a aVar) {
        ArrayList arrayList;
        C0388a aVar2 = this.f3988i;
        if (aVar2 != null) {
            synchronized (aVar2) {
            }
            this.f3988i.e(this);
            int i2 = 0;
            while (true) {
                arrayList = this.f3982d;
                if (i2 >= arrayList.size()) {
                    break;
                }
                c cVar = (c) arrayList.get(i2);
                this.f3988i.a(cVar.f5300a, cVar.f5301b);
                i2++;
            }
            this.f3988i.b();
            arrayList.clear();
            int i3 = 0;
            while (i3 < getChildCount()) {
                if (!((d) getChildAt(i3).getLayoutParams()).f5305a) {
                    removeViewAt(i3);
                    i3--;
                }
                i3++;
            }
            this.f3989j = 0;
            scrollTo(0, 0);
        }
        C0388a aVar3 = this.f3988i;
        this.f3988i = aVar;
        this.f3980c = 0;
        if (aVar != null) {
            if (this.f3995t == null) {
                this.f3995t = new P0(this, 1);
            }
            this.f3988i.d();
            this.f3960D = false;
            boolean z2 = this.f3977W;
            this.f3977W = true;
            C0388a aVar4 = this.f3988i;
            this.f3980c = ((X) aVar4).f646h;
            if (this.f3990o >= 0) {
                aVar4.c(this.f3991p, this.f3992q);
                u(this.f3990o, 0, false, true);
                this.f3990o = -1;
                this.f3991p = null;
                this.f3992q = null;
            } else if (!z2) {
                p();
            } else {
                requestLayout();
            }
        }
        ArrayList arrayList2 = this.f3984e0;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            int size = this.f3984e0.size();
            for (int i4 = 0; i4 < size; i4++) {
                ((q0.f) this.f3984e0.get(i4)).onAdapterChanged(this, aVar3, aVar);
            }
        }
    }

    public void setCurrentItem(int i2) {
        this.f3960D = false;
        u(i2, 0, !this.f3977W, false);
    }

    public void setOffscreenPageLimit(int i2) {
        if (i2 < 1) {
            Log.w("ViewPager", "Requested offscreen page limit " + i2 + " too small; defaulting to 1");
            i2 = 1;
        }
        if (i2 != this.f3961E) {
            this.f3961E = i2;
            p();
        }
    }

    @Deprecated
    public void setOnPageChangeListener(g gVar) {
        this.f3983d0 = gVar;
    }

    public void setPageMargin(int i2) {
        int i3 = this.f3996u;
        this.f3996u = i2;
        int width = getWidth();
        r(width, width, i2, i3);
        requestLayout();
    }

    public void setPageMarginDrawable(int i2) {
        setPageMarginDrawable(i.getDrawable(getContext(), i2));
    }

    public void setScrollState(int i2) {
        if (this.f3987g0 != i2) {
            this.f3987g0 = i2;
            g gVar = this.f3983d0;
            if (gVar != null) {
                gVar.onPageScrollStateChanged(i2);
            }
            ArrayList arrayList = this.f3981c0;
            if (arrayList != null) {
                int size = arrayList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    g gVar2 = (g) this.f3981c0.get(i3);
                    if (gVar2 != null) {
                        gVar2.onPageScrollStateChanged(i2);
                    }
                }
            }
        }
    }

    public final void t(int i2, int i3, boolean z2, boolean z3) {
        int i4;
        int scrollX;
        int i5;
        Scroller scroller = this.f3993r;
        c j2 = j(i2);
        if (j2 != null) {
            i4 = (int) (Math.max(this.f4000y, Math.min(j2.f5304e, this.f4001z)) * ((float) getClientWidth()));
        } else {
            i4 = 0;
        }
        if (z2) {
            if (getChildCount() == 0) {
                setScrollingCacheEnabled(false);
            } else {
                if (scroller == null || scroller.isFinished()) {
                    scrollX = getScrollX();
                } else {
                    if (this.f3994s) {
                        scrollX = scroller.getCurrX();
                    } else {
                        scrollX = scroller.getStartX();
                    }
                    scroller.abortAnimation();
                    setScrollingCacheEnabled(false);
                }
                int i6 = scrollX;
                int scrollY = getScrollY();
                int i7 = i4 - i6;
                int i8 = 0 - scrollY;
                if (i7 == 0 && i8 == 0) {
                    d(false);
                    p();
                    setScrollState(0);
                } else {
                    setScrollingCacheEnabled(true);
                    setScrollState(2);
                    int clientWidth = getClientWidth();
                    int i9 = clientWidth / 2;
                    float f2 = (float) clientWidth;
                    float f3 = (float) i9;
                    float sin = (((float) Math.sin((double) ((Math.min(1.0f, (((float) Math.abs(i7)) * 1.0f) / f2) - 0.5f) * 0.47123894f))) * f3) + f3;
                    int abs = Math.abs(i3);
                    if (abs > 0) {
                        i5 = Math.round(Math.abs(sin / ((float) abs)) * 1000.0f) * 4;
                    } else {
                        this.f3988i.getClass();
                        i5 = (int) (((((float) Math.abs(i7)) / ((f2 * 1.0f) + ((float) this.f3996u))) + 1.0f) * 100.0f);
                    }
                    int min = Math.min(i5, 600);
                    this.f3994s = false;
                    this.f3993r.startScroll(i6, scrollY, i7, i8, min);
                    WeakHashMap weakHashMap = C0144b0.f2916a;
                    postInvalidateOnAnimation();
                }
            }
            if (z3) {
                f(i2);
                return;
            }
            return;
        }
        if (z3) {
            f(i2);
        }
        d(false);
        scrollTo(i4, 0);
        n(i4);
    }

    public final void u(int i2, int i3, boolean z2, boolean z3) {
        C0388a aVar = this.f3988i;
        boolean z4 = false;
        if (aVar == null || ((X) aVar).f646h <= 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        ArrayList arrayList = this.f3982d;
        if (z3 || this.f3989j != i2 || arrayList.size() == 0) {
            if (i2 < 0) {
                i2 = 0;
            } else {
                int i4 = ((X) this.f3988i).f646h;
                if (i2 >= i4) {
                    i2 = i4 - 1;
                }
            }
            int i5 = this.f3961E;
            int i6 = this.f3989j;
            if (i2 > i6 + i5 || i2 < i6 - i5) {
                for (int i7 = 0; i7 < arrayList.size(); i7++) {
                    ((c) arrayList.get(i7)).f5302c = true;
                }
            }
            if (this.f3989j != i2) {
                z4 = true;
            }
            if (this.f3977W) {
                this.f3989j = i2;
                if (z4) {
                    f(i2);
                }
                requestLayout();
                return;
            }
            q(i2);
            t(i2, i3, z2, z4);
            return;
        }
        setScrollingCacheEnabled(false);
    }

    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f3997v;
    }

    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.f3997v = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }
}
