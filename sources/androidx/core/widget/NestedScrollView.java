package androidx.core.widget;

import C.j;
import C0.f;
import K1.C0512d;
import P.e;
import P.h;
import P.i;
import P.k;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import androidx.core.view.C0143b;
import androidx.core.view.C0144b0;
import androidx.core.view.C0153g;
import androidx.core.view.C0174s;
import androidx.core.view.C0175t;
import androidx.core.view.C0177v;
import androidx.core.view.C0178w;
import androidx.core.view.O;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.drive.MetadataChangeSet;
import com.google.api.client.googleapis.media.MediaHttpUploader;
import com.google.common.primitives.Ints;
import com.guruvashishta.brahmaved.R;
import java.util.ArrayList;
import java.util.WeakHashMap;

public class NestedScrollView extends FrameLayout implements C0177v, C0174s {

    /* renamed from: J  reason: collision with root package name */
    public static final float f2997J = ((float) (Math.log(0.78d) / Math.log(0.9d)));

    /* renamed from: K  reason: collision with root package name */
    public static final h f2998K = new C0143b();

    /* renamed from: L  reason: collision with root package name */
    public static final int[] f2999L = {16843130};

    /* renamed from: A  reason: collision with root package name */
    public final int[] f3000A = new int[2];

    /* renamed from: B  reason: collision with root package name */
    public final int[] f3001B = new int[2];

    /* renamed from: C  reason: collision with root package name */
    public int f3002C;

    /* renamed from: D  reason: collision with root package name */
    public int f3003D;

    /* renamed from: E  reason: collision with root package name */
    public k f3004E;
    public final C0178w F;

    /* renamed from: G  reason: collision with root package name */
    public final C0175t f3005G;

    /* renamed from: H  reason: collision with root package name */
    public float f3006H;

    /* renamed from: I  reason: collision with root package name */
    public final C0153g f3007I = new C0153g(getContext(), new j((Object) this, 13));

    /* renamed from: c  reason: collision with root package name */
    public final float f3008c;

    /* renamed from: d  reason: collision with root package name */
    public long f3009d;

    /* renamed from: f  reason: collision with root package name */
    public final Rect f3010f = new Rect();
    public final OverScroller g;

    /* renamed from: i  reason: collision with root package name */
    public final EdgeEffect f3011i;

    /* renamed from: j  reason: collision with root package name */
    public final EdgeEffect f3012j;

    /* renamed from: o  reason: collision with root package name */
    public int f3013o;

    /* renamed from: p  reason: collision with root package name */
    public boolean f3014p = true;

    /* renamed from: q  reason: collision with root package name */
    public boolean f3015q = false;

    /* renamed from: r  reason: collision with root package name */
    public View f3016r = null;

    /* renamed from: s  reason: collision with root package name */
    public boolean f3017s = false;

    /* renamed from: t  reason: collision with root package name */
    public VelocityTracker f3018t;

    /* renamed from: u  reason: collision with root package name */
    public boolean f3019u;

    /* renamed from: v  reason: collision with root package name */
    public boolean f3020v = true;

    /* renamed from: w  reason: collision with root package name */
    public final int f3021w;

    /* renamed from: x  reason: collision with root package name */
    public final int f3022x;

    /* renamed from: y  reason: collision with root package name */
    public final int f3023y;

    /* renamed from: z  reason: collision with root package name */
    public int f3024z = -1;

    /* JADX WARNING: type inference failed for: r7v2, types: [androidx.core.view.w, java.lang.Object] */
    public NestedScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.nestedScrollViewStyle);
        EdgeEffect edgeEffect;
        EdgeEffect edgeEffect2;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31) {
            edgeEffect = e.a(context, attributeSet);
        } else {
            edgeEffect = new EdgeEffect(context);
        }
        this.f3011i = edgeEffect;
        if (i2 >= 31) {
            edgeEffect2 = e.a(context, attributeSet);
        } else {
            edgeEffect2 = new EdgeEffect(context);
        }
        this.f3012j = edgeEffect2;
        this.f3008c = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        this.g = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(MediaHttpUploader.MINIMUM_CHUNK_SIZE);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f3021w = viewConfiguration.getScaledTouchSlop();
        this.f3022x = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f3023y = viewConfiguration.getScaledMaximumFlingVelocity();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f2999L, R.attr.nestedScrollViewStyle, 0);
        setFillViewport(obtainStyledAttributes.getBoolean(0, false));
        obtainStyledAttributes.recycle();
        this.F = new Object();
        this.f3005G = new C0175t(this);
        setNestedScrollingEnabled(true);
        C0144b0.o(this, f2998K);
    }

    public static boolean g(View view, View view2) {
        if (view == view2) {
            return true;
        }
        ViewParent parent = view.getParent();
        return (parent instanceof ViewGroup) && g((View) parent, view2);
    }

    public final boolean a(int i2) {
        View findFocus = findFocus();
        if (findFocus == this) {
            findFocus = null;
        }
        View findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, i2);
        int maxScrollAmount = getMaxScrollAmount();
        if (findNextFocus == null || !h(findNextFocus, maxScrollAmount, getHeight())) {
            if (i2 == 33 && getScrollY() < maxScrollAmount) {
                maxScrollAmount = getScrollY();
            } else if (i2 == 130 && getChildCount() > 0) {
                View childAt = getChildAt(0);
                maxScrollAmount = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((getHeight() + getScrollY()) - getPaddingBottom()), maxScrollAmount);
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i2 != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            n(maxScrollAmount, 0, 1, true);
        } else {
            Rect rect = this.f3010f;
            findNextFocus.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(findNextFocus, rect);
            n(b(rect), 0, 1, true);
            findNextFocus.requestFocus(i2);
        }
        if (findFocus != null && findFocus.isFocused() && (!h(findFocus, 0, getHeight()))) {
            int descendantFocusability = getDescendantFocusability();
            setDescendantFocusability(MetadataChangeSet.INDEXABLE_TEXT_SIZE_LIMIT_BYTES);
            requestFocus();
            setDescendantFocusability(descendantFocusability);
        }
        return true;
    }

    public final void addView(View view) {
        if (getChildCount() <= 0) {
            super.addView(view);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    public final int b(Rect rect) {
        if (getChildCount() == 0) {
            return 0;
        }
        int height = getHeight();
        int scrollY = getScrollY();
        int i2 = scrollY + height;
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        if (rect.top > 0) {
            scrollY += verticalFadingEdgeLength;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int i3 = rect.bottom < (childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin ? i2 - verticalFadingEdgeLength : i2;
        int i4 = rect.bottom;
        if (i4 > i3 && rect.top > scrollY) {
            return Math.min(rect.height() > height ? rect.top - scrollY : rect.bottom - i3, (childAt.getBottom() + layoutParams.bottomMargin) - i2);
        } else if (rect.top >= scrollY || i4 >= i3) {
            return 0;
        } else {
            return Math.max(rect.height() > height ? 0 - (i3 - rect.bottom) : 0 - (scrollY - rect.top), -getScrollY());
        }
    }

    public final boolean c(int i2, int i3, int[] iArr, int[] iArr2, int i4) {
        return this.f3005G.c(i2, i3, iArr, (int[]) null, i4);
    }

    public final int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    public final int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    public final int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x007f  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x00a4  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00e1  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00e5  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void computeScroll() {
        /*
            r14 = this;
            android.widget.OverScroller r0 = r14.g
            boolean r0 = r0.isFinished()
            if (r0 == 0) goto L_0x0009
            return
        L_0x0009:
            android.widget.OverScroller r0 = r14.g
            r0.computeScrollOffset()
            android.widget.OverScroller r0 = r14.g
            int r0 = r0.getCurrY()
            int r1 = r14.f3003D
            int r1 = r0 - r1
            int r2 = r14.getHeight()
            android.widget.EdgeEffect r3 = r14.f3012j
            android.widget.EdgeEffect r4 = r14.f3011i
            r5 = 1056964608(0x3f000000, float:0.5)
            r6 = 0
            r7 = 1082130432(0x40800000, float:4.0)
            if (r1 <= 0) goto L_0x0047
            float r8 = K1.C0512d.o(r4)
            int r8 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r8 == 0) goto L_0x0047
            int r6 = -r1
            float r6 = (float) r6
            float r6 = r6 * r7
            float r8 = (float) r2
            float r6 = r6 / r8
            int r2 = -r2
            float r2 = (float) r2
            float r2 = r2 / r7
            float r5 = K1.C0512d.B(r4, r6, r5)
            float r5 = r5 * r2
            int r2 = java.lang.Math.round(r5)
            if (r2 == r1) goto L_0x0045
            r4.finish()
        L_0x0045:
            int r1 = r1 - r2
            goto L_0x0065
        L_0x0047:
            if (r1 >= 0) goto L_0x0065
            float r8 = K1.C0512d.o(r3)
            int r6 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r6 == 0) goto L_0x0065
            float r6 = (float) r1
            float r6 = r6 * r7
            float r2 = (float) r2
            float r6 = r6 / r2
            float r2 = r2 / r7
            float r5 = K1.C0512d.B(r3, r6, r5)
            float r5 = r5 * r2
            int r2 = java.lang.Math.round(r5)
            if (r2 == r1) goto L_0x0045
            r3.finish()
            goto L_0x0045
        L_0x0065:
            r14.f3003D = r0
            int[] r0 = r14.f3001B
            r2 = 1
            r11 = 0
            r0[r2] = r11
            r10 = 1
            r6 = 0
            r9 = 0
            r5 = r14
            r7 = r1
            r8 = r0
            r5.c(r6, r7, r8, r9, r10)
            r5 = r0[r2]
            int r1 = r1 - r5
            int r13 = r14.getScrollRange()
            if (r1 == 0) goto L_0x00a2
            int r5 = r14.getScrollY()
            int r6 = r14.getScrollX()
            r14.k(r1, r6, r5, r13)
            int r6 = r14.getScrollY()
            int r7 = r6 - r5
            int r1 = r1 - r7
            r0[r2] = r11
            r6 = 0
            r8 = 0
            androidx.core.view.t r5 = r14.f3005G
            int[] r10 = r14.f3000A
            r11 = 1
            r9 = r1
            r12 = r0
            r5.e(r6, r7, r8, r9, r10, r11, r12)
            r0 = r0[r2]
            int r1 = r1 - r0
        L_0x00a2:
            if (r1 == 0) goto L_0x00d9
            int r0 = r14.getOverScrollMode()
            if (r0 == 0) goto L_0x00ae
            if (r0 != r2) goto L_0x00d1
            if (r13 <= 0) goto L_0x00d1
        L_0x00ae:
            if (r1 >= 0) goto L_0x00c1
            boolean r0 = r4.isFinished()
            if (r0 == 0) goto L_0x00d1
            android.widget.OverScroller r0 = r14.g
            float r0 = r0.getCurrVelocity()
            int r0 = (int) r0
            r4.onAbsorb(r0)
            goto L_0x00d1
        L_0x00c1:
            boolean r0 = r3.isFinished()
            if (r0 == 0) goto L_0x00d1
            android.widget.OverScroller r0 = r14.g
            float r0 = r0.getCurrVelocity()
            int r0 = (int) r0
            r3.onAbsorb(r0)
        L_0x00d1:
            android.widget.OverScroller r0 = r14.g
            r0.abortAnimation()
            r14.s(r2)
        L_0x00d9:
            android.widget.OverScroller r0 = r14.g
            boolean r0 = r0.isFinished()
            if (r0 != 0) goto L_0x00e5
            r14.postInvalidateOnAnimation()
            goto L_0x00e8
        L_0x00e5:
            r14.s(r2)
        L_0x00e8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.NestedScrollView.computeScroll():void");
    }

    public final int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    public final int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    public final int computeVerticalScrollRange() {
        int childCount = getChildCount();
        int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (childCount == 0) {
            return height;
        }
        View childAt = getChildAt(0);
        int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
        int scrollY = getScrollY();
        int max = Math.max(0, bottom - height);
        return scrollY < 0 ? bottom - scrollY : scrollY > max ? bottom + (scrollY - max) : bottom;
    }

    public final boolean d(KeyEvent keyEvent) {
        this.f3010f.setEmpty();
        int i2 = 130;
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            if (childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom()) {
                if (keyEvent.getAction() != 0) {
                    return false;
                }
                int keyCode = keyEvent.getKeyCode();
                if (keyCode != 19) {
                    if (keyCode != 20) {
                        if (keyCode != 62) {
                            if (keyCode != 92) {
                                if (keyCode != 93) {
                                    if (keyCode == 122) {
                                        l(33);
                                        return false;
                                    } else if (keyCode != 123) {
                                        return false;
                                    }
                                }
                            }
                        } else if (keyEvent.isShiftPressed()) {
                            i2 = 33;
                        }
                        l(i2);
                        return false;
                    } else if (!keyEvent.isAltPressed()) {
                        return a(130);
                    }
                    return f(130);
                } else if (!keyEvent.isAltPressed()) {
                    return a(33);
                }
                return f(33);
            }
        }
        if (!isFocused() || keyEvent.getKeyCode() == 4) {
            return false;
        }
        View findFocus = findFocus();
        if (findFocus == this) {
            findFocus = null;
        }
        View findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, 130);
        if (findNextFocus == null || findNextFocus == this || !findNextFocus.requestFocus(130)) {
            return false;
        }
        return true;
    }

    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || d(keyEvent);
    }

    public final boolean dispatchNestedFling(float f2, float f3, boolean z2) {
        return this.f3005G.a(f2, f3, z2);
    }

    public final boolean dispatchNestedPreFling(float f2, float f3) {
        return this.f3005G.b(f2, f3);
    }

    public final boolean dispatchNestedPreScroll(int i2, int i3, int[] iArr, int[] iArr2) {
        return this.f3005G.c(i2, i3, iArr, iArr2, 0);
    }

    public final boolean dispatchNestedScroll(int i2, int i3, int i4, int i5, int[] iArr) {
        return this.f3005G.e(i2, i3, i4, i5, iArr, 0, (int[]) null);
    }

    public final void draw(Canvas canvas) {
        int i2;
        super.draw(canvas);
        int scrollY = getScrollY();
        EdgeEffect edgeEffect = this.f3011i;
        int i3 = 0;
        if (!edgeEffect.isFinished()) {
            int save = canvas.save();
            int width = getWidth();
            int height = getHeight();
            int min = Math.min(0, scrollY);
            if (i.a(this)) {
                width -= getPaddingRight() + getPaddingLeft();
                i2 = getPaddingLeft();
            } else {
                i2 = 0;
            }
            if (i.a(this)) {
                height -= getPaddingBottom() + getPaddingTop();
                min += getPaddingTop();
            }
            canvas.translate((float) i2, (float) min);
            edgeEffect.setSize(width, height);
            if (edgeEffect.draw(canvas)) {
                postInvalidateOnAnimation();
            }
            canvas.restoreToCount(save);
        }
        EdgeEffect edgeEffect2 = this.f3012j;
        if (!edgeEffect2.isFinished()) {
            int save2 = canvas.save();
            int width2 = getWidth();
            int height2 = getHeight();
            int max = Math.max(getScrollRange(), scrollY) + height2;
            if (i.a(this)) {
                width2 -= getPaddingRight() + getPaddingLeft();
                i3 = getPaddingLeft();
            }
            if (i.a(this)) {
                height2 -= getPaddingBottom() + getPaddingTop();
                max -= getPaddingBottom();
            }
            canvas.translate((float) (i3 - width2), (float) max);
            canvas.rotate(180.0f, (float) width2, 0.0f);
            edgeEffect2.setSize(width2, height2);
            if (edgeEffect2.draw(canvas)) {
                postInvalidateOnAnimation();
            }
            canvas.restoreToCount(save2);
        }
    }

    public final void e(int i2) {
        if (getChildCount() > 0) {
            this.g.fling(getScrollX(), getScrollY(), 0, i2, 0, 0, Integer.MIN_VALUE, Api.BaseClientBuilder.API_PRIORITY_OTHER, 0, 0);
            q(2, 1);
            this.f3003D = getScrollY();
            postInvalidateOnAnimation();
        }
    }

    public final boolean f(int i2) {
        int childCount;
        boolean z2 = i2 == 130;
        int height = getHeight();
        Rect rect = this.f3010f;
        rect.top = 0;
        rect.bottom = height;
        if (z2 && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            int paddingBottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
            rect.bottom = paddingBottom;
            rect.top = paddingBottom - height;
        }
        return m(i2, rect.top, rect.bottom);
    }

    public float getBottomFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        View childAt = getChildAt(0);
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int bottom = ((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - getScrollY()) - (getHeight() - getPaddingBottom());
        if (bottom < verticalFadingEdgeLength) {
            return ((float) bottom) / ((float) verticalFadingEdgeLength);
        }
        return 1.0f;
    }

    public int getMaxScrollAmount() {
        return (int) (((float) getHeight()) * 0.5f);
    }

    public int getNestedScrollAxes() {
        C0178w wVar = this.F;
        return wVar.f2982b | wVar.f2981a;
    }

    public int getScrollRange() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    }

    public float getTopFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int scrollY = getScrollY();
        if (scrollY < verticalFadingEdgeLength) {
            return ((float) scrollY) / ((float) verticalFadingEdgeLength);
        }
        return 1.0f;
    }

    public float getVerticalScrollFactorCompat() {
        if (this.f3006H == 0.0f) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (context.getTheme().resolveAttribute(16842829, typedValue, true)) {
                this.f3006H = typedValue.getDimension(context.getResources().getDisplayMetrics());
            } else {
                throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
            }
        }
        return this.f3006H;
    }

    public final boolean h(View view, int i2, int i3) {
        Rect rect = this.f3010f;
        view.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(view, rect);
        return rect.bottom + i2 >= getScrollY() && rect.top - i2 <= getScrollY() + i3;
    }

    public final boolean hasNestedScrollingParent() {
        return this.f3005G.g(0);
    }

    public final void i(int i2, int i3, int[] iArr) {
        int scrollY = getScrollY();
        scrollBy(0, i2);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        this.f3005G.d(scrollY2, i2 - scrollY2, iArr, i3);
    }

    public final boolean isNestedScrollingEnabled() {
        return this.f3005G.f2972d;
    }

    public final void j(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f3024z) {
            int i2 = actionIndex == 0 ? 1 : 0;
            this.f3013o = (int) motionEvent.getY(i2);
            this.f3024z = motionEvent.getPointerId(i2);
            VelocityTracker velocityTracker = this.f3018t;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    public final boolean k(int i2, int i3, int i4, int i5) {
        boolean z2;
        boolean z3;
        int overScrollMode = getOverScrollMode();
        super.computeHorizontalScrollRange();
        super.computeHorizontalScrollExtent();
        computeVerticalScrollRange();
        super.computeVerticalScrollExtent();
        int i6 = i4 + i2;
        if (i3 <= 0 && i3 >= 0) {
            z2 = false;
        } else {
            i3 = 0;
            z2 = true;
        }
        if (i6 <= i5) {
            if (i6 < 0) {
                i5 = 0;
            } else {
                i5 = i6;
                z3 = false;
                if (z3 && !this.f3005G.g(1)) {
                    this.g.springBack(i3, i5, 0, 0, 0, getScrollRange());
                }
                super.scrollTo(i3, i5);
                if (z2 && !z3) {
                    return false;
                }
            }
        }
        z3 = true;
        this.g.springBack(i3, i5, 0, 0, 0, getScrollRange());
        super.scrollTo(i3, i5);
        return z2 ? true : true;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0043, code lost:
        if (r0 < 0) goto L_0x0045;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void l(int r6) {
        /*
            r5 = this;
            r0 = 130(0x82, float:1.82E-43)
            r1 = 0
            r2 = 1
            if (r6 != r0) goto L_0x0008
            r0 = r2
            goto L_0x0009
        L_0x0008:
            r0 = r1
        L_0x0009:
            int r3 = r5.getHeight()
            android.graphics.Rect r4 = r5.f3010f
            if (r0 == 0) goto L_0x003c
            int r0 = r5.getScrollY()
            int r0 = r0 + r3
            r4.top = r0
            int r0 = r5.getChildCount()
            if (r0 <= 0) goto L_0x0047
            int r0 = r0 - r2
            android.view.View r0 = r5.getChildAt(r0)
            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
            android.widget.FrameLayout$LayoutParams r1 = (android.widget.FrameLayout.LayoutParams) r1
            int r0 = r0.getBottom()
            int r1 = r1.bottomMargin
            int r0 = r0 + r1
            int r1 = r5.getPaddingBottom()
            int r1 = r1 + r0
            int r0 = r4.top
            int r0 = r0 + r3
            if (r0 <= r1) goto L_0x0047
            int r1 = r1 - r3
            goto L_0x0045
        L_0x003c:
            int r0 = r5.getScrollY()
            int r0 = r0 - r3
            r4.top = r0
            if (r0 >= 0) goto L_0x0047
        L_0x0045:
            r4.top = r1
        L_0x0047:
            int r0 = r4.top
            int r3 = r3 + r0
            r4.bottom = r3
            r5.m(r6, r0, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.widget.NestedScrollView.l(int):void");
    }

    public final boolean m(int i2, int i3, int i4) {
        boolean z2;
        boolean z3;
        int i5;
        boolean z4;
        boolean z5;
        int i6 = i2;
        int i7 = i3;
        int i8 = i4;
        int height = getHeight();
        int scrollY = getScrollY();
        int i9 = height + scrollY;
        if (i6 == 33) {
            z2 = true;
        } else {
            z2 = false;
        }
        ArrayList<View> focusables = getFocusables(2);
        int size = focusables.size();
        View view = null;
        boolean z6 = false;
        for (int i10 = 0; i10 < size; i10++) {
            View view2 = focusables.get(i10);
            int top = view2.getTop();
            int bottom = view2.getBottom();
            if (i7 < bottom && top < i8) {
                if (i7 >= top || bottom >= i8) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                if (view == null) {
                    view = view2;
                    z6 = z4;
                } else {
                    if ((!z2 || top >= view.getTop()) && (z2 || bottom <= view.getBottom())) {
                        z5 = false;
                    } else {
                        z5 = true;
                    }
                    if (z6) {
                        if (z4) {
                            if (!z5) {
                            }
                        }
                    } else if (z4) {
                        view = view2;
                        z6 = true;
                    } else if (!z5) {
                    }
                    view = view2;
                }
            }
        }
        if (view == null) {
            view = this;
        }
        if (i7 < scrollY || i8 > i9) {
            if (z2) {
                i5 = i7 - scrollY;
            } else {
                i5 = i8 - i9;
            }
            n(i5, 0, 1, true);
            z3 = true;
        } else {
            z3 = false;
        }
        if (view != findFocus()) {
            view.requestFocus(i6);
        }
        return z3;
    }

    public final void measureChild(View view, int i2, int i3) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i2, getPaddingRight() + getPaddingLeft(), layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    public final void measureChildWithMargins(View view, int i2, int i3, int i4, int i5) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i2, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i3, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    public final int n(int i2, int i3, int i4, boolean z2) {
        int i5;
        int i6;
        boolean z3;
        boolean z4;
        VelocityTracker velocityTracker;
        int i7 = i3;
        int i8 = i4;
        if (i8 == 1) {
            q(2, i8);
        }
        boolean c3 = this.f3005G.c(0, i2, this.f3001B, this.f3000A, i4);
        int[] iArr = this.f3001B;
        int[] iArr2 = this.f3000A;
        if (c3) {
            i6 = i2 - iArr[1];
            i5 = iArr2[1];
        } else {
            i6 = i2;
            i5 = 0;
        }
        int scrollY = getScrollY();
        int scrollRange = getScrollRange();
        int overScrollMode = getOverScrollMode();
        if ((overScrollMode == 0 || (overScrollMode == 1 && getScrollRange() > 0)) && !z2) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!k(i6, 0, scrollY, scrollRange) || this.f3005G.g(i8)) {
            z4 = false;
        } else {
            z4 = true;
        }
        int scrollY2 = getScrollY() - scrollY;
        iArr[1] = 0;
        int i9 = scrollRange;
        this.f3005G.e(0, scrollY2, 0, i6 - scrollY2, this.f3000A, i4, iArr);
        int i10 = i5 + iArr2[1];
        int i11 = i6 - iArr[1];
        int i12 = scrollY + i11;
        EdgeEffect edgeEffect = this.f3012j;
        EdgeEffect edgeEffect2 = this.f3011i;
        if (i12 < 0) {
            if (z3) {
                C0512d.B(edgeEffect2, ((float) (-i11)) / ((float) getHeight()), ((float) i7) / ((float) getWidth()));
                if (!edgeEffect.isFinished()) {
                    edgeEffect.onRelease();
                }
            }
        } else if (i12 > i9 && z3) {
            C0512d.B(edgeEffect, ((float) i11) / ((float) getHeight()), 1.0f - (((float) i7) / ((float) getWidth())));
            if (!edgeEffect2.isFinished()) {
                edgeEffect2.onRelease();
            }
        }
        if (!edgeEffect2.isFinished() || !edgeEffect.isFinished()) {
            postInvalidateOnAnimation();
        } else if (z4 && i8 == 0 && (velocityTracker = this.f3018t) != null) {
            velocityTracker.clear();
        }
        if (i8 == 1) {
            s(i8);
            edgeEffect2.onRelease();
            edgeEffect.onRelease();
        }
        return i10;
    }

    public final boolean o(EdgeEffect edgeEffect, int i2) {
        if (i2 > 0) {
            return true;
        }
        float o2 = C0512d.o(edgeEffect) * ((float) getHeight());
        float f2 = this.f3008c * 0.015f;
        double log = Math.log((double) ((((float) Math.abs(-i2)) * 0.35f) / f2));
        double d2 = (double) f2997J;
        if (((float) (Math.exp((d2 / (d2 - 1.0d)) * log) * ((double) f2))) < o2) {
            return true;
        }
        return false;
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f3015q = false;
    }

    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        int i2;
        float f2;
        int i3;
        if (motionEvent.getAction() == 8 && !this.f3017s) {
            if (f.u(motionEvent, 2)) {
                i3 = 9;
                f2 = motionEvent.getAxisValue(9);
                i2 = (int) motionEvent.getX();
            } else if (f.u(motionEvent, 4194304)) {
                float axisValue = motionEvent.getAxisValue(26);
                i2 = getWidth() / 2;
                i3 = 26;
                f2 = axisValue;
            } else {
                i3 = 0;
                i2 = 0;
                f2 = 0.0f;
            }
            if (f2 != 0.0f) {
                n(-((int) (getVerticalScrollFactorCompat() * f2)), i2, 1, f.u(motionEvent, 8194));
                if (i3 != 0) {
                    this.f3007I.a(motionEvent, i3);
                }
                return true;
            }
        }
        return false;
    }

    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        boolean z2 = true;
        if (action == 2 && this.f3017s) {
            return true;
        }
        int i2 = action & 255;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    int i3 = this.f3024z;
                    if (i3 != -1) {
                        int findPointerIndex = motionEvent.findPointerIndex(i3);
                        if (findPointerIndex == -1) {
                            Log.e("NestedScrollView", "Invalid pointerId=" + i3 + " in onInterceptTouchEvent");
                        } else {
                            int y2 = (int) motionEvent.getY(findPointerIndex);
                            if (Math.abs(y2 - this.f3013o) > this.f3021w && (2 & getNestedScrollAxes()) == 0) {
                                this.f3017s = true;
                                this.f3013o = y2;
                                if (this.f3018t == null) {
                                    this.f3018t = VelocityTracker.obtain();
                                }
                                this.f3018t.addMovement(motionEvent);
                                this.f3002C = 0;
                                ViewParent parent = getParent();
                                if (parent != null) {
                                    parent.requestDisallowInterceptTouchEvent(true);
                                }
                            }
                        }
                    }
                } else if (i2 != 3) {
                    if (i2 == 6) {
                        j(motionEvent);
                    }
                }
            }
            this.f3017s = false;
            this.f3024z = -1;
            VelocityTracker velocityTracker = this.f3018t;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f3018t = null;
            }
            if (this.g.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                postInvalidateOnAnimation();
            }
            s(0);
        } else {
            int y3 = (int) motionEvent.getY();
            int x2 = (int) motionEvent.getX();
            if (getChildCount() > 0) {
                int scrollY = getScrollY();
                View childAt = getChildAt(0);
                if (y3 >= childAt.getTop() - scrollY && y3 < childAt.getBottom() - scrollY && x2 >= childAt.getLeft() && x2 < childAt.getRight()) {
                    this.f3013o = y3;
                    this.f3024z = motionEvent.getPointerId(0);
                    VelocityTracker velocityTracker2 = this.f3018t;
                    if (velocityTracker2 == null) {
                        this.f3018t = VelocityTracker.obtain();
                    } else {
                        velocityTracker2.clear();
                    }
                    this.f3018t.addMovement(motionEvent);
                    this.g.computeScrollOffset();
                    if (!r(motionEvent) && this.g.isFinished()) {
                        z2 = false;
                    }
                    this.f3017s = z2;
                    q(2, 0);
                }
            }
            if (!r(motionEvent) && this.g.isFinished()) {
                z2 = false;
            }
            this.f3017s = z2;
            VelocityTracker velocityTracker3 = this.f3018t;
            if (velocityTracker3 != null) {
                velocityTracker3.recycle();
                this.f3018t = null;
            }
        }
        return this.f3017s;
    }

    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        int i6;
        super.onLayout(z2, i2, i3, i4, i5);
        int i7 = 0;
        this.f3014p = false;
        View view = this.f3016r;
        if (view != null && g(view, this)) {
            View view2 = this.f3016r;
            Rect rect = this.f3010f;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int b3 = b(rect);
            if (b3 != 0) {
                scrollBy(0, b3);
            }
        }
        this.f3016r = null;
        if (!this.f3015q) {
            if (this.f3004E != null) {
                scrollTo(getScrollX(), this.f3004E.f1759c);
                this.f3004E = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                i6 = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            } else {
                i6 = 0;
            }
            int paddingTop = ((i5 - i3) - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            if (paddingTop < i6 && scrollY >= 0) {
                i7 = paddingTop + scrollY > i6 ? i6 - paddingTop : scrollY;
            }
            if (i7 != scrollY) {
                scrollTo(getScrollX(), i7);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.f3015q = true;
    }

    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        if (this.f3019u && View.MeasureSpec.getMode(i3) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
            if (measuredHeight < measuredHeight2) {
                childAt.measure(ViewGroup.getChildMeasureSpec(i2, getPaddingRight() + getPaddingLeft() + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, Ints.MAX_POWER_OF_TWO));
            }
        }
    }

    public final boolean onNestedFling(View view, float f2, float f3, boolean z2) {
        if (z2) {
            return false;
        }
        dispatchNestedFling(0.0f, f3, true);
        e((int) f3);
        return true;
    }

    public final boolean onNestedPreFling(View view, float f2, float f3) {
        return this.f3005G.b(f2, f3);
    }

    public final void onNestedPreScroll(View view, int i2, int i3, int[] iArr) {
        c(i2, i3, iArr, (int[]) null, 0);
    }

    public final void onNestedScroll(View view, int i2, int i3, int i4, int i5) {
        i(i5, 0, (int[]) null);
    }

    public final void onNestedScrollAccepted(View view, View view2, int i2) {
        onNestedScrollAccepted(view, view2, i2, 0);
    }

    public final void onOverScrolled(int i2, int i3, boolean z2, boolean z3) {
        super.scrollTo(i2, i3);
    }

    public final boolean onRequestFocusInDescendants(int i2, Rect rect) {
        View view;
        if (i2 == 2) {
            i2 = 130;
        } else if (i2 == 1) {
            i2 = 33;
        }
        FocusFinder instance = FocusFinder.getInstance();
        if (rect == null) {
            view = instance.findNextFocus(this, (View) null, i2);
        } else {
            view = instance.findNextFocusFromRect(this, rect, i2);
        }
        if (view != null && !(true ^ h(view, 0, getHeight()))) {
            return view.requestFocus(i2, rect);
        }
        return false;
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof k)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        k kVar = (k) parcelable;
        super.onRestoreInstanceState(kVar.getSuperState());
        this.f3004E = kVar;
        requestLayout();
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [android.view.View$BaseSavedState, android.os.Parcelable, P.k] */
    public final Parcelable onSaveInstanceState() {
        ? baseSavedState = new View.BaseSavedState(super.onSaveInstanceState());
        baseSavedState.f1759c = getScrollY();
        return baseSavedState;
    }

    public final void onScrollChanged(int i2, int i3, int i4, int i5) {
        super.onScrollChanged(i2, i3, i4, i5);
    }

    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        View findFocus = findFocus();
        if (findFocus != null && this != findFocus && h(findFocus, 0, i5)) {
            Rect rect = this.f3010f;
            findFocus.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(findFocus, rect);
            int b3 = b(rect);
            if (b3 == 0) {
                return;
            }
            if (this.f3020v) {
                p(0, b3, false);
            } else {
                scrollBy(0, b3);
            }
        }
    }

    public final boolean onStartNestedScroll(View view, View view2, int i2) {
        return onStartNestedScroll(view, view2, i2, 0);
    }

    public final void onStopNestedScroll(View view) {
        onStopNestedScroll(view, 0);
    }

    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        int i2;
        MotionEvent motionEvent2 = motionEvent;
        if (this.f3018t == null) {
            this.f3018t = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f3002C = 0;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        float f2 = 0.0f;
        obtain.offsetLocation(0.0f, (float) this.f3002C);
        if (actionMasked != 0) {
            EdgeEffect edgeEffect = this.f3012j;
            EdgeEffect edgeEffect2 = this.f3011i;
            if (actionMasked == 1) {
                VelocityTracker velocityTracker = this.f3018t;
                velocityTracker.computeCurrentVelocity(1000, (float) this.f3023y);
                int yVelocity = (int) velocityTracker.getYVelocity(this.f3024z);
                if (Math.abs(yVelocity) >= this.f3022x) {
                    if (C0512d.o(edgeEffect2) != 0.0f) {
                        if (o(edgeEffect2, yVelocity)) {
                            edgeEffect2.onAbsorb(yVelocity);
                        } else {
                            i2 = -yVelocity;
                        }
                    } else if (C0512d.o(edgeEffect) != 0.0f) {
                        i2 = -yVelocity;
                        if (o(edgeEffect, i2)) {
                            edgeEffect.onAbsorb(i2);
                        }
                    } else {
                        int i3 = -yVelocity;
                        float f3 = (float) i3;
                        if (!this.f3005G.b(0.0f, f3)) {
                            dispatchNestedFling(0.0f, f3, true);
                            e(i3);
                        }
                    }
                    e(i2);
                } else if (this.g.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    postInvalidateOnAnimation();
                }
                this.f3024z = -1;
                this.f3017s = false;
                VelocityTracker velocityTracker2 = this.f3018t;
                if (velocityTracker2 != null) {
                    velocityTracker2.recycle();
                    this.f3018t = null;
                }
                s(0);
                this.f3011i.onRelease();
                this.f3012j.onRelease();
            } else if (actionMasked == 2) {
                int findPointerIndex = motionEvent2.findPointerIndex(this.f3024z);
                if (findPointerIndex == -1) {
                    Log.e("NestedScrollView", "Invalid pointerId=" + this.f3024z + " in onTouchEvent");
                } else {
                    int y2 = (int) motionEvent2.getY(findPointerIndex);
                    int i4 = this.f3013o - y2;
                    float x2 = motionEvent2.getX(findPointerIndex) / ((float) getWidth());
                    float height = ((float) i4) / ((float) getHeight());
                    if (C0512d.o(edgeEffect2) != 0.0f) {
                        float f4 = -C0512d.B(edgeEffect2, -height, x2);
                        if (C0512d.o(edgeEffect2) == 0.0f) {
                            edgeEffect2.onRelease();
                        }
                        f2 = f4;
                    } else if (C0512d.o(edgeEffect) != 0.0f) {
                        float B2 = C0512d.B(edgeEffect, height, 1.0f - x2);
                        if (C0512d.o(edgeEffect) == 0.0f) {
                            edgeEffect.onRelease();
                        }
                        f2 = B2;
                    }
                    int round = Math.round(f2 * ((float) getHeight()));
                    if (round != 0) {
                        invalidate();
                    }
                    int i5 = i4 - round;
                    if (!this.f3017s && Math.abs(i5) > this.f3021w) {
                        ViewParent parent2 = getParent();
                        if (parent2 != null) {
                            parent2.requestDisallowInterceptTouchEvent(true);
                        }
                        this.f3017s = true;
                        int i6 = this.f3021w;
                        i5 = i5 > 0 ? i5 - i6 : i5 + i6;
                    }
                    if (this.f3017s) {
                        int n = n(i5, (int) motionEvent2.getX(findPointerIndex), 0, false);
                        this.f3013o = y2 - n;
                        this.f3002C += n;
                    }
                }
            } else if (actionMasked == 3) {
                if (this.f3017s && getChildCount() > 0 && this.g.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    postInvalidateOnAnimation();
                }
                this.f3024z = -1;
                this.f3017s = false;
                VelocityTracker velocityTracker3 = this.f3018t;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                    this.f3018t = null;
                }
                s(0);
                this.f3011i.onRelease();
                this.f3012j.onRelease();
            } else if (actionMasked == 5) {
                int actionIndex = motionEvent.getActionIndex();
                this.f3013o = (int) motionEvent2.getY(actionIndex);
                this.f3024z = motionEvent2.getPointerId(actionIndex);
            } else if (actionMasked == 6) {
                j(motionEvent);
                this.f3013o = (int) motionEvent2.getY(motionEvent2.findPointerIndex(this.f3024z));
            }
        } else if (getChildCount() == 0) {
            return false;
        } else {
            if (this.f3017s && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            if (!this.g.isFinished()) {
                this.g.abortAnimation();
                s(1);
            }
            int pointerId = motionEvent2.getPointerId(0);
            this.f3013o = (int) motionEvent.getY();
            this.f3024z = pointerId;
            q(2, 0);
        }
        VelocityTracker velocityTracker4 = this.f3018t;
        if (velocityTracker4 != null) {
            velocityTracker4.addMovement(obtain);
        }
        obtain.recycle();
        return true;
    }

    public final void p(int i2, int i3, boolean z2) {
        if (getChildCount() != 0) {
            if (AnimationUtils.currentAnimationTimeMillis() - this.f3009d > 250) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int scrollY = getScrollY();
                OverScroller overScroller = this.g;
                int scrollX = getScrollX();
                overScroller.startScroll(scrollX, scrollY, 0, Math.max(0, Math.min(i3 + scrollY, Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom())))) - scrollY, 250);
                if (z2) {
                    q(2, 1);
                } else {
                    s(1);
                }
                this.f3003D = getScrollY();
                postInvalidateOnAnimation();
            } else {
                if (!this.g.isFinished()) {
                    this.g.abortAnimation();
                    s(1);
                }
                scrollBy(i2, i3);
            }
            this.f3009d = AnimationUtils.currentAnimationTimeMillis();
        }
    }

    public final boolean q(int i2, int i3) {
        return this.f3005G.h(2, i3);
    }

    public final boolean r(MotionEvent motionEvent) {
        boolean z2;
        EdgeEffect edgeEffect = this.f3011i;
        if (C0512d.o(edgeEffect) != 0.0f) {
            C0512d.B(edgeEffect, 0.0f, motionEvent.getX() / ((float) getWidth()));
            z2 = true;
        } else {
            z2 = false;
        }
        EdgeEffect edgeEffect2 = this.f3012j;
        if (C0512d.o(edgeEffect2) == 0.0f) {
            return z2;
        }
        C0512d.B(edgeEffect2, 0.0f, 1.0f - (motionEvent.getX() / ((float) getWidth())));
        return true;
    }

    public final void requestChildFocus(View view, View view2) {
        if (!this.f3014p) {
            Rect rect = this.f3010f;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int b3 = b(rect);
            if (b3 != 0) {
                scrollBy(0, b3);
            }
        } else {
            this.f3016r = view2;
        }
        super.requestChildFocus(view, view2);
    }

    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z2) {
        boolean z3;
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        int b3 = b(rect);
        if (b3 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            if (z2) {
                scrollBy(0, b3);
            } else {
                p(0, b3, false);
            }
        }
        return z3;
    }

    public final void requestDisallowInterceptTouchEvent(boolean z2) {
        VelocityTracker velocityTracker;
        if (z2 && (velocityTracker = this.f3018t) != null) {
            velocityTracker.recycle();
            this.f3018t = null;
        }
        super.requestDisallowInterceptTouchEvent(z2);
    }

    public final void requestLayout() {
        this.f3014p = true;
        super.requestLayout();
    }

    public final void s(int i2) {
        this.f3005G.i(i2);
    }

    public final void scrollTo(int i2, int i3) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int width2 = childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int height2 = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            if (width >= width2 || i2 < 0) {
                i2 = 0;
            } else if (width + i2 > width2) {
                i2 = width2 - width;
            }
            if (height >= height2 || i3 < 0) {
                i3 = 0;
            } else if (height + i3 > height2) {
                i3 = height2 - height;
            }
            if (i2 != getScrollX() || i3 != getScrollY()) {
                super.scrollTo(i2, i3);
            }
        }
    }

    public void setFillViewport(boolean z2) {
        if (z2 != this.f3019u) {
            this.f3019u = z2;
            requestLayout();
        }
    }

    public void setNestedScrollingEnabled(boolean z2) {
        C0175t tVar = this.f3005G;
        if (tVar.f2972d) {
            WeakHashMap weakHashMap = C0144b0.f2916a;
            O.z(tVar.f2971c);
        }
        tVar.f2972d = z2;
    }

    public void setSmoothScrollingEnabled(boolean z2) {
        this.f3020v = z2;
    }

    public final boolean shouldDelayChildPressedState() {
        return true;
    }

    public final boolean startNestedScroll(int i2) {
        return this.f3005G.h(i2, 0);
    }

    public final void stopNestedScroll() {
        s(0);
    }

    public final void addView(View view, int i2) {
        if (getChildCount() <= 0) {
            super.addView(view, i2);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    public final void onNestedPreScroll(View view, int i2, int i3, int[] iArr, int i4) {
        c(i2, i3, iArr, (int[]) null, i4);
    }

    public final void onNestedScroll(View view, int i2, int i3, int i4, int i5, int i6) {
        i(i5, i6, (int[]) null);
    }

    public final void onNestedScrollAccepted(View view, View view2, int i2, int i3) {
        C0178w wVar = this.F;
        if (i3 == 1) {
            wVar.f2982b = i2;
        } else {
            wVar.f2981a = i2;
        }
        q(2, i3);
    }

    public final boolean onStartNestedScroll(View view, View view2, int i2, int i3) {
        return (i2 & 2) != 0;
    }

    public final void onStopNestedScroll(View view, int i2) {
        C0178w wVar = this.F;
        if (i2 == 1) {
            wVar.f2982b = 0;
        } else {
            wVar.f2981a = 0;
        }
        s(i2);
    }

    public final void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, i2, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    public final void onNestedScroll(View view, int i2, int i3, int i4, int i5, int i6, int[] iArr) {
        i(i5, i6, iArr);
    }

    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    public void setOnScrollChangeListener(P.j jVar) {
    }
}
