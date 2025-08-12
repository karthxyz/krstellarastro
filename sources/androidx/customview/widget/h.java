package androidx.customview.widget;

import H0.C0016f0;
import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.OverScroller;
import java.util.Arrays;

public final class h {

    /* renamed from: v  reason: collision with root package name */
    public static final f f3030v = new f(0);

    /* renamed from: a  reason: collision with root package name */
    public int f3031a;

    /* renamed from: b  reason: collision with root package name */
    public int f3032b;

    /* renamed from: c  reason: collision with root package name */
    public int f3033c = -1;

    /* renamed from: d  reason: collision with root package name */
    public float[] f3034d;

    /* renamed from: e  reason: collision with root package name */
    public float[] f3035e;

    /* renamed from: f  reason: collision with root package name */
    public float[] f3036f;
    public float[] g;

    /* renamed from: h  reason: collision with root package name */
    public int[] f3037h;

    /* renamed from: i  reason: collision with root package name */
    public int[] f3038i;

    /* renamed from: j  reason: collision with root package name */
    public int[] f3039j;

    /* renamed from: k  reason: collision with root package name */
    public int f3040k;

    /* renamed from: l  reason: collision with root package name */
    public VelocityTracker f3041l;

    /* renamed from: m  reason: collision with root package name */
    public final float f3042m;
    public final float n;

    /* renamed from: o  reason: collision with root package name */
    public final int f3043o;

    /* renamed from: p  reason: collision with root package name */
    public final OverScroller f3044p;

    /* renamed from: q  reason: collision with root package name */
    public final g f3045q;

    /* renamed from: r  reason: collision with root package name */
    public View f3046r;

    /* renamed from: s  reason: collision with root package name */
    public boolean f3047s;

    /* renamed from: t  reason: collision with root package name */
    public final ViewGroup f3048t;

    /* renamed from: u  reason: collision with root package name */
    public final C0016f0 f3049u = new C0016f0(this, 3);

    public h(Context context, ViewGroup viewGroup, g gVar) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        } else if (gVar != null) {
            this.f3048t = viewGroup;
            this.f3045q = gVar;
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            this.f3043o = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
            this.f3032b = viewConfiguration.getScaledTouchSlop();
            this.f3042m = (float) viewConfiguration.getScaledMaximumFlingVelocity();
            this.n = (float) viewConfiguration.getScaledMinimumFlingVelocity();
            this.f3044p = new OverScroller(context, f3030v);
        } else {
            throw new IllegalArgumentException("Callback may not be null");
        }
    }

    public final void a() {
        this.f3033c = -1;
        float[] fArr = this.f3034d;
        if (fArr != null) {
            Arrays.fill(fArr, 0.0f);
            Arrays.fill(this.f3035e, 0.0f);
            Arrays.fill(this.f3036f, 0.0f);
            Arrays.fill(this.g, 0.0f);
            Arrays.fill(this.f3037h, 0);
            Arrays.fill(this.f3038i, 0);
            Arrays.fill(this.f3039j, 0);
            this.f3040k = 0;
        }
        VelocityTracker velocityTracker = this.f3041l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f3041l = null;
        }
    }

    public final void b(int i2, View view) {
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = this.f3048t;
        if (parent == viewGroup) {
            this.f3046r = view;
            this.f3033c = i2;
            this.f3045q.onViewCaptured(view, i2);
            n(1);
            return;
        }
        throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + viewGroup + ")");
    }

    public final boolean c(View view, float f2, float f3) {
        if (view == null) {
            return false;
        }
        g gVar = this.f3045q;
        boolean z2 = gVar.getViewHorizontalDragRange(view) > 0;
        boolean z3 = gVar.getViewVerticalDragRange(view) > 0;
        if (!z2 || !z3) {
            return z2 ? Math.abs(f2) > ((float) this.f3032b) : z3 && Math.abs(f3) > ((float) this.f3032b);
        }
        float f4 = f3 * f3;
        int i2 = this.f3032b;
        return f4 + (f2 * f2) > ((float) (i2 * i2));
    }

    public final void d(int i2) {
        float[] fArr = this.f3034d;
        if (fArr != null) {
            int i3 = this.f3040k;
            int i4 = 1 << i2;
            if ((i3 & i4) != 0) {
                fArr[i2] = 0.0f;
                this.f3035e[i2] = 0.0f;
                this.f3036f[i2] = 0.0f;
                this.g[i2] = 0.0f;
                this.f3037h[i2] = 0;
                this.f3038i[i2] = 0;
                this.f3039j[i2] = 0;
                this.f3040k = (~i4) & i3;
            }
        }
    }

    public final int e(int i2, int i3, int i4) {
        int i5;
        if (i2 == 0) {
            return 0;
        }
        int width = this.f3048t.getWidth();
        float f2 = (float) (width / 2);
        float sin = (((float) Math.sin((double) ((Math.min(1.0f, ((float) Math.abs(i2)) / ((float) width)) - 0.5f) * 0.47123894f))) * f2) + f2;
        int abs = Math.abs(i3);
        if (abs > 0) {
            i5 = Math.round(Math.abs(sin / ((float) abs)) * 1000.0f) * 4;
        } else {
            i5 = (int) (((((float) Math.abs(i2)) / ((float) i4)) + 1.0f) * 256.0f);
        }
        return Math.min(i5, 600);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0054, code lost:
        if (r2 == false) goto L_0x0056;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean f() {
        /*
            r11 = this;
            int r0 = r11.f3031a
            r1 = 2
            if (r0 != r1) goto L_0x005d
            android.widget.OverScroller r0 = r11.f3044p
            boolean r2 = r0.computeScrollOffset()
            int r9 = r0.getCurrX()
            int r10 = r0.getCurrY()
            android.view.View r3 = r11.f3046r
            int r3 = r3.getLeft()
            int r7 = r9 - r3
            android.view.View r3 = r11.f3046r
            int r3 = r3.getTop()
            int r8 = r10 - r3
            if (r7 == 0) goto L_0x002c
            android.view.View r3 = r11.f3046r
            java.util.WeakHashMap r4 = androidx.core.view.C0144b0.f2916a
            r3.offsetLeftAndRight(r7)
        L_0x002c:
            if (r8 == 0) goto L_0x0035
            android.view.View r3 = r11.f3046r
            java.util.WeakHashMap r4 = androidx.core.view.C0144b0.f2916a
            r3.offsetTopAndBottom(r8)
        L_0x0035:
            if (r7 != 0) goto L_0x0039
            if (r8 == 0) goto L_0x0042
        L_0x0039:
            androidx.customview.widget.g r3 = r11.f3045q
            android.view.View r4 = r11.f3046r
            r5 = r9
            r6 = r10
            r3.onViewPositionChanged(r4, r5, r6, r7, r8)
        L_0x0042:
            if (r2 == 0) goto L_0x0054
            int r3 = r0.getFinalX()
            if (r9 != r3) goto L_0x0054
            int r3 = r0.getFinalY()
            if (r10 != r3) goto L_0x0054
            r0.abortAnimation()
            goto L_0x0056
        L_0x0054:
            if (r2 != 0) goto L_0x005d
        L_0x0056:
            H0.f0 r0 = r11.f3049u
            android.view.ViewGroup r2 = r11.f3048t
            r2.post(r0)
        L_0x005d:
            int r0 = r11.f3031a
            if (r0 != r1) goto L_0x0063
            r0 = 1
            goto L_0x0064
        L_0x0063:
            r0 = 0
        L_0x0064:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.customview.widget.h.f():boolean");
    }

    public final View g(int i2, int i3) {
        ViewGroup viewGroup = this.f3048t;
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = viewGroup.getChildAt(this.f3045q.getOrderedChildIndex(childCount));
            if (i2 >= childAt.getLeft() && i2 < childAt.getRight() && i3 >= childAt.getTop() && i3 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x005b  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x005f  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0064  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0068  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean h(int r11, int r12, int r13, int r14) {
        /*
            r10 = this;
            android.view.View r0 = r10.f3046r
            int r2 = r0.getLeft()
            android.view.View r0 = r10.f3046r
            int r3 = r0.getTop()
            int r4 = r11 - r2
            int r5 = r12 - r3
            android.widget.OverScroller r1 = r10.f3044p
            r11 = 0
            if (r4 != 0) goto L_0x001e
            if (r5 != 0) goto L_0x001e
            r1.abortAnimation()
            r10.n(r11)
            return r11
        L_0x001e:
            android.view.View r12 = r10.f3046r
            float r0 = r10.n
            int r0 = (int) r0
            float r6 = r10.f3042m
            int r6 = (int) r6
            int r7 = java.lang.Math.abs(r13)
            if (r7 >= r0) goto L_0x002e
            r13 = r11
            goto L_0x0035
        L_0x002e:
            if (r7 <= r6) goto L_0x0035
            if (r13 <= 0) goto L_0x0034
            r13 = r6
            goto L_0x0035
        L_0x0034:
            int r13 = -r6
        L_0x0035:
            int r7 = java.lang.Math.abs(r14)
            if (r7 >= r0) goto L_0x003d
        L_0x003b:
            r14 = r11
            goto L_0x0045
        L_0x003d:
            if (r7 <= r6) goto L_0x0045
            if (r14 <= 0) goto L_0x0043
            r14 = r6
            goto L_0x0045
        L_0x0043:
            int r11 = -r6
            goto L_0x003b
        L_0x0045:
            int r11 = java.lang.Math.abs(r4)
            int r0 = java.lang.Math.abs(r5)
            int r6 = java.lang.Math.abs(r13)
            int r7 = java.lang.Math.abs(r14)
            int r8 = r6 + r7
            int r9 = r11 + r0
            if (r13 == 0) goto L_0x005f
            float r11 = (float) r6
            float r6 = (float) r8
        L_0x005d:
            float r11 = r11 / r6
            goto L_0x0062
        L_0x005f:
            float r11 = (float) r11
            float r6 = (float) r9
            goto L_0x005d
        L_0x0062:
            if (r14 == 0) goto L_0x0068
            float r0 = (float) r7
            float r6 = (float) r8
        L_0x0066:
            float r0 = r0 / r6
            goto L_0x006b
        L_0x0068:
            float r0 = (float) r0
            float r6 = (float) r9
            goto L_0x0066
        L_0x006b:
            androidx.customview.widget.g r6 = r10.f3045q
            int r7 = r6.getViewHorizontalDragRange(r12)
            int r13 = r10.e(r4, r13, r7)
            int r12 = r6.getViewVerticalDragRange(r12)
            int r12 = r10.e(r5, r14, r12)
            float r13 = (float) r13
            float r13 = r13 * r11
            float r11 = (float) r12
            float r11 = r11 * r0
            float r11 = r11 + r13
            int r6 = (int) r11
            r1.startScroll(r2, r3, r4, r5, r6)
            r11 = 2
            r10.n(r11)
            r11 = 1
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.customview.widget.h.h(int, int, int, int):boolean");
    }

    public final boolean i(int i2) {
        if ((this.f3040k & (1 << i2)) != 0) {
            return true;
        }
        Log.e("ViewDragHelper", "Ignoring pointerId=" + i2 + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:30:0x006c, code lost:
        if (r0.f3033c == -1) goto L_0x0071;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0071, code lost:
        k();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void j(android.view.MotionEvent r19) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = 1
            int r3 = r19.getActionMasked()
            int r4 = r19.getActionIndex()
            if (r3 != 0) goto L_0x0012
            r18.a()
        L_0x0012:
            android.view.VelocityTracker r5 = r0.f3041l
            if (r5 != 0) goto L_0x001c
            android.view.VelocityTracker r5 = android.view.VelocityTracker.obtain()
            r0.f3041l = r5
        L_0x001c:
            android.view.VelocityTracker r5 = r0.f3041l
            r5.addMovement(r1)
            r5 = 0
            if (r3 == 0) goto L_0x01c6
            if (r3 == r2) goto L_0x01bd
            r6 = 2
            androidx.customview.widget.g r7 = r0.f3045q
            if (r3 == r6) goto L_0x00da
            r6 = 3
            if (r3 == r6) goto L_0x00c0
            r6 = 5
            if (r3 == r6) goto L_0x0079
            r6 = 6
            if (r3 == r6) goto L_0x0036
            goto L_0x01e2
        L_0x0036:
            int r3 = r1.getPointerId(r4)
            int r4 = r0.f3031a
            if (r4 != r2) goto L_0x0074
            int r4 = r0.f3033c
            if (r3 != r4) goto L_0x0074
            int r4 = r19.getPointerCount()
        L_0x0046:
            if (r5 >= r4) goto L_0x0071
            int r6 = r1.getPointerId(r5)
            int r7 = r0.f3033c
            if (r6 != r7) goto L_0x0051
            goto L_0x006f
        L_0x0051:
            float r7 = r1.getX(r5)
            float r8 = r1.getY(r5)
            int r7 = (int) r7
            int r8 = (int) r8
            android.view.View r7 = r0.g(r7, r8)
            android.view.View r8 = r0.f3046r
            if (r7 != r8) goto L_0x006f
            boolean r6 = r0.q(r6, r8)
            if (r6 == 0) goto L_0x006f
            int r1 = r0.f3033c
            r2 = -1
            if (r1 != r2) goto L_0x0074
            goto L_0x0071
        L_0x006f:
            int r5 = r5 + r2
            goto L_0x0046
        L_0x0071:
            r18.k()
        L_0x0074:
            r0.d(r3)
            goto L_0x01e2
        L_0x0079:
            int r2 = r1.getPointerId(r4)
            float r3 = r1.getX(r4)
            float r1 = r1.getY(r4)
            r0.l(r3, r1, r2)
            int r4 = r0.f3031a
            int r3 = (int) r3
            int r1 = (int) r1
            if (r4 != 0) goto L_0x009b
            android.view.View r1 = r0.g(r3, r1)
            r0.q(r2, r1)
            int[] r1 = r0.f3037h
            r1 = r1[r2]
            goto L_0x01e2
        L_0x009b:
            android.view.View r4 = r0.f3046r
            if (r4 != 0) goto L_0x00a1
            goto L_0x01e2
        L_0x00a1:
            int r5 = r4.getLeft()
            if (r3 < r5) goto L_0x01e2
            int r5 = r4.getRight()
            if (r3 >= r5) goto L_0x01e2
            int r3 = r4.getTop()
            if (r1 < r3) goto L_0x01e2
            int r3 = r4.getBottom()
            if (r1 >= r3) goto L_0x01e2
            android.view.View r1 = r0.f3046r
            r0.q(r2, r1)
            goto L_0x01e2
        L_0x00c0:
            int r1 = r0.f3031a
            if (r1 != r2) goto L_0x00d5
            r0.f3047s = r2
            android.view.View r1 = r0.f3046r
            r3 = 0
            r7.onViewReleased(r1, r3, r3)
            r0.f3047s = r5
            int r1 = r0.f3031a
            if (r1 != r2) goto L_0x00d5
            r0.n(r5)
        L_0x00d5:
            r18.a()
            goto L_0x01e2
        L_0x00da:
            int r3 = r0.f3031a
            if (r3 != r2) goto L_0x0156
            int r2 = r0.f3033c
            boolean r2 = r0.i(r2)
            if (r2 != 0) goto L_0x00e8
            goto L_0x01e2
        L_0x00e8:
            int r2 = r0.f3033c
            int r2 = r1.findPointerIndex(r2)
            float r3 = r1.getX(r2)
            float r2 = r1.getY(r2)
            float[] r4 = r0.f3036f
            int r5 = r0.f3033c
            r4 = r4[r5]
            float r3 = r3 - r4
            int r3 = (int) r3
            float[] r4 = r0.g
            r4 = r4[r5]
            float r2 = r2 - r4
            int r2 = (int) r2
            android.view.View r4 = r0.f3046r
            int r4 = r4.getLeft()
            int r4 = r4 + r3
            android.view.View r5 = r0.f3046r
            int r5 = r5.getTop()
            int r5 = r5 + r2
            android.view.View r6 = r0.f3046r
            int r6 = r6.getLeft()
            android.view.View r8 = r0.f3046r
            int r8 = r8.getTop()
            if (r3 == 0) goto L_0x012f
            android.view.View r9 = r0.f3046r
            int r4 = r7.clampViewPositionHorizontal(r9, r4, r3)
            android.view.View r9 = r0.f3046r
            int r10 = r4 - r6
            java.util.WeakHashMap r11 = androidx.core.view.C0144b0.f2916a
            r9.offsetLeftAndRight(r10)
        L_0x012f:
            r14 = r4
            if (r2 == 0) goto L_0x0141
            android.view.View r4 = r0.f3046r
            int r5 = r7.clampViewPositionVertical(r4, r5, r2)
            android.view.View r4 = r0.f3046r
            int r7 = r5 - r8
            java.util.WeakHashMap r9 = androidx.core.view.C0144b0.f2916a
            r4.offsetTopAndBottom(r7)
        L_0x0141:
            r15 = r5
            if (r3 != 0) goto L_0x0146
            if (r2 == 0) goto L_0x0151
        L_0x0146:
            int r16 = r14 - r6
            int r17 = r15 - r8
            androidx.customview.widget.g r12 = r0.f3045q
            android.view.View r13 = r0.f3046r
            r12.onViewPositionChanged(r13, r14, r15, r16, r17)
        L_0x0151:
            r18.m(r19)
            goto L_0x01e2
        L_0x0156:
            int r3 = r19.getPointerCount()
        L_0x015a:
            if (r5 >= r3) goto L_0x0151
            int r4 = r1.getPointerId(r5)
            boolean r6 = r0.i(r4)
            if (r6 != 0) goto L_0x0167
            goto L_0x01bb
        L_0x0167:
            float r6 = r1.getX(r5)
            float r7 = r1.getY(r5)
            float[] r8 = r0.f3034d
            r8 = r8[r4]
            float r8 = r6 - r8
            float[] r9 = r0.f3035e
            r9 = r9[r4]
            float r9 = r7 - r9
            java.lang.Math.abs(r8)
            java.lang.Math.abs(r9)
            int[] r10 = r0.f3037h
            r10 = r10[r4]
            java.lang.Math.abs(r9)
            java.lang.Math.abs(r8)
            int[] r10 = r0.f3037h
            r10 = r10[r4]
            java.lang.Math.abs(r8)
            java.lang.Math.abs(r9)
            int[] r10 = r0.f3037h
            r10 = r10[r4]
            java.lang.Math.abs(r9)
            java.lang.Math.abs(r8)
            int[] r10 = r0.f3037h
            r10 = r10[r4]
            int r10 = r0.f3031a
            if (r10 != r2) goto L_0x01a8
            goto L_0x0151
        L_0x01a8:
            int r6 = (int) r6
            int r7 = (int) r7
            android.view.View r6 = r0.g(r6, r7)
            boolean r7 = r0.c(r6, r8, r9)
            if (r7 == 0) goto L_0x01bb
            boolean r4 = r0.q(r4, r6)
            if (r4 == 0) goto L_0x01bb
            goto L_0x0151
        L_0x01bb:
            int r5 = r5 + r2
            goto L_0x015a
        L_0x01bd:
            int r1 = r0.f3031a
            if (r1 != r2) goto L_0x00d5
            r18.k()
            goto L_0x00d5
        L_0x01c6:
            float r2 = r19.getX()
            float r3 = r19.getY()
            int r1 = r1.getPointerId(r5)
            int r4 = (int) r2
            int r5 = (int) r3
            android.view.View r4 = r0.g(r4, r5)
            r0.l(r2, r3, r1)
            r0.q(r1, r4)
            int[] r2 = r0.f3037h
            r1 = r2[r1]
        L_0x01e2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.customview.widget.h.j(android.view.MotionEvent):void");
    }

    public final void k() {
        VelocityTracker velocityTracker = this.f3041l;
        float f2 = this.f3042m;
        velocityTracker.computeCurrentVelocity(1000, f2);
        float xVelocity = this.f3041l.getXVelocity(this.f3033c);
        float f3 = this.n;
        float abs = Math.abs(xVelocity);
        float f4 = 0.0f;
        if (abs < f3) {
            xVelocity = 0.0f;
        } else if (abs > f2) {
            if (xVelocity > 0.0f) {
                xVelocity = f2;
            } else {
                xVelocity = -f2;
            }
        }
        float yVelocity = this.f3041l.getYVelocity(this.f3033c);
        float abs2 = Math.abs(yVelocity);
        if (abs2 >= f3) {
            if (abs2 > f2) {
                if (yVelocity <= 0.0f) {
                    f2 = -f2;
                }
                f4 = f2;
            } else {
                f4 = yVelocity;
            }
        }
        this.f3047s = true;
        this.f3045q.onViewReleased(this.f3046r, xVelocity, f4);
        this.f3047s = false;
        if (this.f3031a == 1) {
            n(0);
        }
    }

    public final void l(float f2, float f3, int i2) {
        float[] fArr = this.f3034d;
        int i3 = 0;
        if (fArr == null || fArr.length <= i2) {
            int i4 = i2 + 1;
            float[] fArr2 = new float[i4];
            float[] fArr3 = new float[i4];
            float[] fArr4 = new float[i4];
            float[] fArr5 = new float[i4];
            int[] iArr = new int[i4];
            int[] iArr2 = new int[i4];
            int[] iArr3 = new int[i4];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f3035e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f3036f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f3037h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f3038i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f3039j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f3034d = fArr2;
            this.f3035e = fArr3;
            this.f3036f = fArr4;
            this.g = fArr5;
            this.f3037h = iArr;
            this.f3038i = iArr2;
            this.f3039j = iArr3;
        }
        float[] fArr9 = this.f3034d;
        this.f3036f[i2] = f2;
        fArr9[i2] = f2;
        float[] fArr10 = this.f3035e;
        this.g[i2] = f3;
        fArr10[i2] = f3;
        int[] iArr7 = this.f3037h;
        int i5 = (int) f2;
        int i6 = (int) f3;
        ViewGroup viewGroup = this.f3048t;
        int left = viewGroup.getLeft();
        int i7 = this.f3043o;
        if (i5 < left + i7) {
            i3 = 1;
        }
        if (i6 < viewGroup.getTop() + i7) {
            i3 |= 4;
        }
        if (i5 > viewGroup.getRight() - i7) {
            i3 |= 2;
        }
        if (i6 > viewGroup.getBottom() - i7) {
            i3 |= 8;
        }
        iArr7[i2] = i3;
        this.f3040k |= 1 << i2;
    }

    public final void m(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i2 = 0; i2 < pointerCount; i2++) {
            int pointerId = motionEvent.getPointerId(i2);
            if (i(pointerId)) {
                float x2 = motionEvent.getX(i2);
                float y2 = motionEvent.getY(i2);
                this.f3036f[pointerId] = x2;
                this.g[pointerId] = y2;
            }
        }
    }

    public final void n(int i2) {
        this.f3048t.removeCallbacks(this.f3049u);
        if (this.f3031a != i2) {
            this.f3031a = i2;
            this.f3045q.onViewDragStateChanged(i2);
            if (this.f3031a == 0) {
                this.f3046r = null;
            }
        }
    }

    public final boolean o(int i2, int i3) {
        if (this.f3047s) {
            return h(i2, i3, (int) this.f3041l.getXVelocity(this.f3033c), (int) this.f3041l.getYVelocity(this.f3033c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00cb, code lost:
        if (r12 != r11) goto L_0x00d4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean p(android.view.MotionEvent r17) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            int r2 = r17.getActionMasked()
            int r3 = r17.getActionIndex()
            if (r2 != 0) goto L_0x0011
            r16.a()
        L_0x0011:
            android.view.VelocityTracker r4 = r0.f3041l
            if (r4 != 0) goto L_0x001b
            android.view.VelocityTracker r4 = android.view.VelocityTracker.obtain()
            r0.f3041l = r4
        L_0x001b:
            android.view.VelocityTracker r4 = r0.f3041l
            r4.addMovement(r1)
            r4 = 1
            r5 = 2
            if (r2 == 0) goto L_0x0118
            if (r2 == r4) goto L_0x0113
            if (r2 == r5) goto L_0x0064
            r7 = 3
            if (r2 == r7) goto L_0x0113
            r7 = 5
            if (r2 == r7) goto L_0x003c
            r5 = 6
            if (r2 == r5) goto L_0x0034
        L_0x0031:
            r6 = 0
            goto L_0x013d
        L_0x0034:
            int r1 = r1.getPointerId(r3)
            r0.d(r1)
            goto L_0x0031
        L_0x003c:
            int r2 = r1.getPointerId(r3)
            float r7 = r1.getX(r3)
            float r1 = r1.getY(r3)
            r0.l(r7, r1, r2)
            int r3 = r0.f3031a
            if (r3 != 0) goto L_0x0054
            int[] r1 = r0.f3037h
            r1 = r1[r2]
            goto L_0x0031
        L_0x0054:
            if (r3 != r5) goto L_0x0031
            int r3 = (int) r7
            int r1 = (int) r1
            android.view.View r1 = r0.g(r3, r1)
            android.view.View r3 = r0.f3046r
            if (r1 != r3) goto L_0x0031
            r0.q(r2, r1)
            goto L_0x0031
        L_0x0064:
            float[] r2 = r0.f3034d
            if (r2 == 0) goto L_0x0031
            float[] r2 = r0.f3035e
            if (r2 != 0) goto L_0x006d
            goto L_0x0031
        L_0x006d:
            int r2 = r17.getPointerCount()
            r3 = 0
        L_0x0072:
            if (r3 >= r2) goto L_0x010e
            int r5 = r1.getPointerId(r3)
            boolean r7 = r0.i(r5)
            if (r7 != 0) goto L_0x0080
            goto L_0x010a
        L_0x0080:
            float r7 = r1.getX(r3)
            float r8 = r1.getY(r3)
            float[] r9 = r0.f3034d
            r9 = r9[r5]
            float r9 = r7 - r9
            float[] r10 = r0.f3035e
            r10 = r10[r5]
            float r10 = r8 - r10
            int r7 = (int) r7
            int r8 = (int) r8
            android.view.View r7 = r0.g(r7, r8)
            if (r7 == 0) goto L_0x00a4
            boolean r8 = r0.c(r7, r9, r10)
            if (r8 == 0) goto L_0x00a4
            r8 = r4
            goto L_0x00a5
        L_0x00a4:
            r8 = 0
        L_0x00a5:
            if (r8 == 0) goto L_0x00d4
            int r11 = r7.getLeft()
            int r12 = (int) r9
            int r13 = r11 + r12
            androidx.customview.widget.g r14 = r0.f3045q
            int r12 = r14.clampViewPositionHorizontal(r7, r13, r12)
            int r13 = r7.getTop()
            int r15 = (int) r10
            int r6 = r13 + r15
            int r6 = r14.clampViewPositionVertical(r7, r6, r15)
            int r15 = r14.getViewHorizontalDragRange(r7)
            int r14 = r14.getViewVerticalDragRange(r7)
            if (r15 == 0) goto L_0x00cd
            if (r15 <= 0) goto L_0x00d4
            if (r12 != r11) goto L_0x00d4
        L_0x00cd:
            if (r14 == 0) goto L_0x010e
            if (r14 <= 0) goto L_0x00d4
            if (r6 != r13) goto L_0x00d4
            goto L_0x010e
        L_0x00d4:
            java.lang.Math.abs(r9)
            java.lang.Math.abs(r10)
            int[] r6 = r0.f3037h
            r6 = r6[r5]
            java.lang.Math.abs(r10)
            java.lang.Math.abs(r9)
            int[] r6 = r0.f3037h
            r6 = r6[r5]
            java.lang.Math.abs(r9)
            java.lang.Math.abs(r10)
            int[] r6 = r0.f3037h
            r6 = r6[r5]
            java.lang.Math.abs(r10)
            java.lang.Math.abs(r9)
            int[] r6 = r0.f3037h
            r6 = r6[r5]
            int r6 = r0.f3031a
            if (r6 != r4) goto L_0x0101
            goto L_0x010e
        L_0x0101:
            if (r8 == 0) goto L_0x010a
            boolean r5 = r0.q(r5, r7)
            if (r5 == 0) goto L_0x010a
            goto L_0x010e
        L_0x010a:
            int r3 = r3 + 1
            goto L_0x0072
        L_0x010e:
            r16.m(r17)
            goto L_0x0031
        L_0x0113:
            r16.a()
            goto L_0x0031
        L_0x0118:
            float r2 = r17.getX()
            float r3 = r17.getY()
            r6 = 0
            int r1 = r1.getPointerId(r6)
            r0.l(r2, r3, r1)
            int r2 = (int) r2
            int r3 = (int) r3
            android.view.View r2 = r0.g(r2, r3)
            android.view.View r3 = r0.f3046r
            if (r2 != r3) goto L_0x0139
            int r3 = r0.f3031a
            if (r3 != r5) goto L_0x0139
            r0.q(r1, r2)
        L_0x0139:
            int[] r2 = r0.f3037h
            r1 = r2[r1]
        L_0x013d:
            int r1 = r0.f3031a
            if (r1 != r4) goto L_0x0142
            goto L_0x0143
        L_0x0142:
            r4 = r6
        L_0x0143:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.customview.widget.h.p(android.view.MotionEvent):boolean");
    }

    public final boolean q(int i2, View view) {
        if (view == this.f3046r && this.f3033c == i2) {
            return true;
        }
        if (view == null || !this.f3045q.tryCaptureView(view, i2)) {
            return false;
        }
        this.f3033c = i2;
        b(i2, view);
        return true;
    }
}
