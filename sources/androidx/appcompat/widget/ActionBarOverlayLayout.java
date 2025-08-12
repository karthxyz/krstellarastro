package androidx.appcompat.widget;

import C.f;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import androidx.appcompat.view.menu.o;
import androidx.core.view.A0;
import androidx.core.view.B0;
import androidx.core.view.C0;
import androidx.core.view.C0144b0;
import androidx.core.view.C0176u;
import androidx.core.view.C0177v;
import androidx.core.view.C0178w;
import androidx.core.view.L0;
import androidx.core.view.M;
import androidx.core.view.z0;
import com.google.android.gms.common.api.Api;
import com.guruvashishta.brahmaved.R;
import f.Q;
import f.u;
import java.util.WeakHashMap;
import t0.C0402G;

@SuppressLint({"UnknownNullness"})
public class ActionBarOverlayLayout extends ViewGroup implements C0130u0, C0176u, C0177v {

    /* renamed from: K  reason: collision with root package name */
    public static final int[] f2213K = {R.attr.actionBarSize, 16842841};

    /* renamed from: L  reason: collision with root package name */
    public static final L0 f2214L;

    /* renamed from: M  reason: collision with root package name */
    public static final Rect f2215M = new Rect();

    /* renamed from: A  reason: collision with root package name */
    public L0 f2216A;

    /* renamed from: B  reason: collision with root package name */
    public L0 f2217B;

    /* renamed from: C  reason: collision with root package name */
    public C0100f f2218C;

    /* renamed from: D  reason: collision with root package name */
    public OverScroller f2219D;

    /* renamed from: E  reason: collision with root package name */
    public ViewPropertyAnimator f2220E;
    public final C0094d F;

    /* renamed from: G  reason: collision with root package name */
    public final C0097e f2221G;

    /* renamed from: H  reason: collision with root package name */
    public final C0097e f2222H;

    /* renamed from: I  reason: collision with root package name */
    public final C0178w f2223I;

    /* renamed from: J  reason: collision with root package name */
    public final C0104h f2224J;

    /* renamed from: c  reason: collision with root package name */
    public int f2225c;

    /* renamed from: d  reason: collision with root package name */
    public int f2226d = 0;

    /* renamed from: f  reason: collision with root package name */
    public ContentFrameLayout f2227f;
    public ActionBarContainer g;

    /* renamed from: i  reason: collision with root package name */
    public C0132v0 f2228i;

    /* renamed from: j  reason: collision with root package name */
    public Drawable f2229j;

    /* renamed from: o  reason: collision with root package name */
    public boolean f2230o;

    /* renamed from: p  reason: collision with root package name */
    public boolean f2231p;

    /* renamed from: q  reason: collision with root package name */
    public boolean f2232q;

    /* renamed from: r  reason: collision with root package name */
    public boolean f2233r;

    /* renamed from: s  reason: collision with root package name */
    public int f2234s;

    /* renamed from: t  reason: collision with root package name */
    public int f2235t;

    /* renamed from: u  reason: collision with root package name */
    public final Rect f2236u = new Rect();

    /* renamed from: v  reason: collision with root package name */
    public final Rect f2237v = new Rect();

    /* renamed from: w  reason: collision with root package name */
    public final Rect f2238w = new Rect();

    /* renamed from: x  reason: collision with root package name */
    public final Rect f2239x = new Rect();

    /* renamed from: y  reason: collision with root package name */
    public L0 f2240y;

    /* renamed from: z  reason: collision with root package name */
    public L0 f2241z;

    static {
        C0 c02;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            c02 = new B0();
        } else if (i2 >= 29) {
            c02 = new A0();
        } else {
            c02 = new z0();
        }
        c02.g(f.b(0, 1, 0, 1));
        f2214L = c02.b();
    }

    /* JADX WARNING: type inference failed for: r3v14, types: [androidx.core.view.w, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r3v15, types: [android.view.View, androidx.appcompat.widget.h] */
    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        new Rect();
        new Rect();
        new Rect();
        new Rect();
        L0 l02 = L0.f2899b;
        this.f2240y = l02;
        this.f2241z = l02;
        this.f2216A = l02;
        this.f2217B = l02;
        this.F = new C0094d((Object) this, 0);
        this.f2221G = new C0097e(this, 0);
        this.f2222H = new C0097e(this, 1);
        c(context);
        this.f2223I = new Object();
        ? view = new View(context);
        view.setWillNotDraw(true);
        this.f2224J = view;
        addView(view);
    }

    public static boolean a(FrameLayout frameLayout, Rect rect, boolean z2) {
        boolean z3;
        int i2;
        C0102g gVar = (C0102g) frameLayout.getLayoutParams();
        int i3 = gVar.leftMargin;
        int i4 = rect.left;
        if (i3 != i4) {
            gVar.leftMargin = i4;
            z3 = true;
        } else {
            z3 = false;
        }
        int i5 = gVar.topMargin;
        int i6 = rect.top;
        if (i5 != i6) {
            gVar.topMargin = i6;
            z3 = true;
        }
        int i7 = gVar.rightMargin;
        int i8 = rect.right;
        if (i7 != i8) {
            gVar.rightMargin = i8;
            z3 = true;
        }
        if (!z2 || gVar.bottomMargin == (i2 = rect.bottom)) {
            return z3;
        }
        gVar.bottomMargin = i2;
        return true;
    }

    public final void b() {
        removeCallbacks(this.f2221G);
        removeCallbacks(this.f2222H);
        ViewPropertyAnimator viewPropertyAnimator = this.f2220E;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public final void c(Context context) {
        TypedArray obtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(f2213K);
        boolean z2 = false;
        this.f2225c = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = obtainStyledAttributes.getDrawable(1);
        this.f2229j = drawable;
        if (drawable == null) {
            z2 = true;
        }
        setWillNotDraw(z2);
        obtainStyledAttributes.recycle();
        this.f2219D = new OverScroller(context);
    }

    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0102g;
    }

    public final void d(int i2) {
        e();
        if (i2 == 2) {
            ((w1) this.f2228i).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else if (i2 == 5) {
            ((w1) this.f2228i).getClass();
            Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
        } else if (i2 == 109) {
            setOverlayMode(true);
        }
    }

    public final void draw(Canvas canvas) {
        int i2;
        super.draw(canvas);
        if (this.f2229j != null) {
            if (this.g.getVisibility() == 0) {
                i2 = (int) (this.g.getTranslationY() + ((float) this.g.getBottom()) + 0.5f);
            } else {
                i2 = 0;
            }
            this.f2229j.setBounds(0, i2, getWidth(), this.f2229j.getIntrinsicHeight() + i2);
            this.f2229j.draw(canvas);
        }
    }

    public final void e() {
        C0132v0 v0Var;
        if (this.f2227f == null) {
            this.f2227f = (ContentFrameLayout) findViewById(R.id.action_bar_activity_content);
            this.g = (ActionBarContainer) findViewById(R.id.action_bar_container);
            View findViewById = findViewById(R.id.action_bar);
            if (findViewById instanceof C0132v0) {
                v0Var = (C0132v0) findViewById;
            } else if (findViewById instanceof Toolbar) {
                v0Var = ((Toolbar) findViewById).getWrapper();
            } else {
                throw new IllegalStateException("Can't make a decor toolbar out of ".concat(findViewById.getClass().getSimpleName()));
            }
            this.f2228i = v0Var;
        }
    }

    public final void f(o oVar, u uVar) {
        e();
        w1 w1Var = (w1) this.f2228i;
        C0116n nVar = w1Var.f2540m;
        Toolbar toolbar = w1Var.f2529a;
        if (nVar == null) {
            C0116n nVar2 = new C0116n(toolbar.getContext());
            w1Var.f2540m = nVar2;
            nVar2.f2466q = R.id.action_menu_presenter;
        }
        C0116n nVar3 = w1Var.f2540m;
        nVar3.f2462i = uVar;
        toolbar.setMenu(oVar, nVar3);
    }

    public final boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -1);
    }

    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.g;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    public int getNestedScrollAxes() {
        C0178w wVar = this.f2223I;
        return wVar.f2982b | wVar.f2981a;
    }

    public CharSequence getTitle() {
        e();
        return ((w1) this.f2228i).f2529a.getTitle();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0053, code lost:
        if (r0 != false) goto L_0x0055;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.view.WindowInsets onApplyWindowInsets(android.view.WindowInsets r7) {
        /*
            r6 = this;
            r6.e()
            androidx.core.view.L0 r7 = androidx.core.view.L0.h(r6, r7)
            android.graphics.Rect r0 = new android.graphics.Rect
            int r1 = r7.b()
            int r2 = r7.d()
            int r3 = r7.c()
            int r4 = r7.a()
            r0.<init>(r1, r2, r3, r4)
            androidx.appcompat.widget.ActionBarContainer r1 = r6.g
            r2 = 0
            boolean r0 = a(r1, r0, r2)
            java.util.WeakHashMap r1 = androidx.core.view.C0144b0.f2916a
            android.graphics.Rect r1 = r6.f2236u
            androidx.core.view.O.b(r6, r7, r1)
            int r2 = r1.left
            int r3 = r1.top
            int r4 = r1.right
            int r5 = r1.bottom
            androidx.core.view.I0 r7 = r7.f2900a
            androidx.core.view.L0 r2 = r7.l(r2, r3, r4, r5)
            r6.f2240y = r2
            androidx.core.view.L0 r3 = r6.f2241z
            boolean r2 = r3.equals(r2)
            if (r2 != 0) goto L_0x0047
            androidx.core.view.L0 r0 = r6.f2240y
            r6.f2241z = r0
            r0 = 1
        L_0x0047:
            android.graphics.Rect r2 = r6.f2237v
            boolean r3 = r2.equals(r1)
            if (r3 != 0) goto L_0x0053
            r2.set(r1)
            goto L_0x0055
        L_0x0053:
            if (r0 == 0) goto L_0x0058
        L_0x0055:
            r6.requestLayout()
        L_0x0058:
            androidx.core.view.L0 r7 = r7.a()
            androidx.core.view.I0 r7 = r7.f2900a
            androidx.core.view.L0 r7 = r7.c()
            androidx.core.view.I0 r7 = r7.f2900a
            androidx.core.view.L0 r7 = r7.b()
            android.view.WindowInsets r7 = r7.g()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarOverlayLayout.onApplyWindowInsets(android.view.WindowInsets):android.view.WindowInsets");
    }

    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        c(getContext());
        WeakHashMap weakHashMap = C0144b0.f2916a;
        M.c(this);
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b();
    }

    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8) {
                C0102g gVar = (C0102g) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i7 = gVar.leftMargin + paddingLeft;
                int i8 = gVar.topMargin + paddingTop;
                childAt.layout(i7, i8, measuredWidth + i7, measuredHeight + i8);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:31:0x00fc  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onMeasure(int r12, int r13) {
        /*
            r11 = this;
            r11.e()
            androidx.appcompat.widget.ActionBarContainer r1 = r11.g
            r3 = 0
            r5 = 0
            r0 = r11
            r2 = r12
            r4 = r13
            r0.measureChildWithMargins(r1, r2, r3, r4, r5)
            androidx.appcompat.widget.ActionBarContainer r0 = r11.g
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            androidx.appcompat.widget.g r0 = (androidx.appcompat.widget.C0102g) r0
            androidx.appcompat.widget.ActionBarContainer r1 = r11.g
            int r1 = r1.getMeasuredWidth()
            int r2 = r0.leftMargin
            int r1 = r1 + r2
            int r2 = r0.rightMargin
            int r1 = r1 + r2
            r2 = 0
            int r1 = java.lang.Math.max(r2, r1)
            androidx.appcompat.widget.ActionBarContainer r3 = r11.g
            int r3 = r3.getMeasuredHeight()
            int r4 = r0.topMargin
            int r3 = r3 + r4
            int r0 = r0.bottomMargin
            int r3 = r3 + r0
            int r0 = java.lang.Math.max(r2, r3)
            androidx.appcompat.widget.ActionBarContainer r3 = r11.g
            int r3 = r3.getMeasuredState()
            int r3 = android.view.View.combineMeasuredStates(r2, r3)
            java.util.WeakHashMap r4 = androidx.core.view.C0144b0.f2916a
            int r4 = r11.getWindowSystemUiVisibility()
            r4 = r4 & 256(0x100, float:3.59E-43)
            r5 = 1
            if (r4 == 0) goto L_0x004d
            r4 = r5
            goto L_0x004e
        L_0x004d:
            r4 = r2
        L_0x004e:
            if (r4 == 0) goto L_0x0062
            int r6 = r11.f2225c
            boolean r7 = r11.f2231p
            if (r7 == 0) goto L_0x0074
            androidx.appcompat.widget.ActionBarContainer r7 = r11.g
            android.view.View r7 = r7.getTabContainer()
            if (r7 == 0) goto L_0x0074
            int r7 = r11.f2225c
            int r6 = r6 + r7
            goto L_0x0074
        L_0x0062:
            androidx.appcompat.widget.ActionBarContainer r6 = r11.g
            int r6 = r6.getVisibility()
            r7 = 8
            if (r6 == r7) goto L_0x0073
            androidx.appcompat.widget.ActionBarContainer r6 = r11.g
            int r6 = r6.getMeasuredHeight()
            goto L_0x0074
        L_0x0073:
            r6 = r2
        L_0x0074:
            android.graphics.Rect r7 = r11.f2236u
            android.graphics.Rect r8 = r11.f2238w
            r8.set(r7)
            androidx.core.view.L0 r7 = r11.f2240y
            r11.f2216A = r7
            boolean r7 = r11.f2230o
            if (r7 != 0) goto L_0x00ab
            if (r4 != 0) goto L_0x00ab
            androidx.appcompat.widget.h r4 = r11.f2224J
            androidx.core.view.L0 r7 = f2214L
            android.graphics.Rect r9 = r11.f2239x
            androidx.core.view.O.b(r4, r7, r9)
            android.graphics.Rect r4 = f2215M
            boolean r4 = r9.equals(r4)
            r4 = r4 ^ r5
            if (r4 == 0) goto L_0x00ab
            int r4 = r8.top
            int r4 = r4 + r6
            r8.top = r4
            int r4 = r8.bottom
            r8.bottom = r4
            androidx.core.view.L0 r4 = r11.f2216A
            androidx.core.view.I0 r4 = r4.f2900a
            androidx.core.view.L0 r2 = r4.l(r2, r6, r2, r2)
        L_0x00a8:
            r11.f2216A = r2
            goto L_0x00ed
        L_0x00ab:
            androidx.core.view.L0 r2 = r11.f2216A
            int r2 = r2.b()
            androidx.core.view.L0 r4 = r11.f2216A
            int r4 = r4.d()
            int r4 = r4 + r6
            androidx.core.view.L0 r6 = r11.f2216A
            int r6 = r6.c()
            androidx.core.view.L0 r7 = r11.f2216A
            int r7 = r7.a()
            C.f r2 = C.f.b(r2, r4, r6, r7)
            androidx.core.view.L0 r4 = r11.f2216A
            int r6 = android.os.Build.VERSION.SDK_INT
            r7 = 30
            if (r6 < r7) goto L_0x00d6
            androidx.core.view.B0 r6 = new androidx.core.view.B0
            r6.<init>(r4)
            goto L_0x00e5
        L_0x00d6:
            r7 = 29
            if (r6 < r7) goto L_0x00e0
            androidx.core.view.A0 r6 = new androidx.core.view.A0
            r6.<init>(r4)
            goto L_0x00e5
        L_0x00e0:
            androidx.core.view.z0 r6 = new androidx.core.view.z0
            r6.<init>(r4)
        L_0x00e5:
            r6.g(r2)
            androidx.core.view.L0 r2 = r6.b()
            goto L_0x00a8
        L_0x00ed:
            androidx.appcompat.widget.ContentFrameLayout r2 = r11.f2227f
            a(r2, r8, r5)
            androidx.core.view.L0 r2 = r11.f2217B
            androidx.core.view.L0 r4 = r11.f2216A
            boolean r2 = r2.equals(r4)
            if (r2 != 0) goto L_0x0105
            androidx.core.view.L0 r2 = r11.f2216A
            r11.f2217B = r2
            androidx.appcompat.widget.ContentFrameLayout r4 = r11.f2227f
            androidx.core.view.C0144b0.b(r4, r2)
        L_0x0105:
            androidx.appcompat.widget.ContentFrameLayout r6 = r11.f2227f
            r8 = 0
            r10 = 0
            r5 = r11
            r7 = r12
            r9 = r13
            r5.measureChildWithMargins(r6, r7, r8, r9, r10)
            androidx.appcompat.widget.ContentFrameLayout r2 = r11.f2227f
            android.view.ViewGroup$LayoutParams r2 = r2.getLayoutParams()
            androidx.appcompat.widget.g r2 = (androidx.appcompat.widget.C0102g) r2
            androidx.appcompat.widget.ContentFrameLayout r4 = r11.f2227f
            int r4 = r4.getMeasuredWidth()
            int r5 = r2.leftMargin
            int r4 = r4 + r5
            int r5 = r2.rightMargin
            int r4 = r4 + r5
            int r1 = java.lang.Math.max(r1, r4)
            androidx.appcompat.widget.ContentFrameLayout r4 = r11.f2227f
            int r4 = r4.getMeasuredHeight()
            int r5 = r2.topMargin
            int r4 = r4 + r5
            int r2 = r2.bottomMargin
            int r4 = r4 + r2
            int r0 = java.lang.Math.max(r0, r4)
            androidx.appcompat.widget.ContentFrameLayout r2 = r11.f2227f
            int r2 = r2.getMeasuredState()
            int r2 = android.view.View.combineMeasuredStates(r3, r2)
            int r3 = r11.getPaddingLeft()
            int r4 = r11.getPaddingRight()
            int r4 = r4 + r3
            int r4 = r4 + r1
            int r1 = r11.getPaddingTop()
            int r3 = r11.getPaddingBottom()
            int r3 = r3 + r1
            int r3 = r3 + r0
            int r0 = r11.getSuggestedMinimumHeight()
            int r0 = java.lang.Math.max(r3, r0)
            int r1 = r11.getSuggestedMinimumWidth()
            int r1 = java.lang.Math.max(r4, r1)
            int r12 = android.view.View.resolveSizeAndState(r1, r12, r2)
            int r1 = r2 << 16
            int r13 = android.view.View.resolveSizeAndState(r0, r13, r1)
            r11.setMeasuredDimension(r12, r13)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarOverlayLayout.onMeasure(int, int):void");
    }

    public final boolean onNestedFling(View view, float f2, float f3, boolean z2) {
        if (!this.f2232q || !z2) {
            return false;
        }
        this.f2219D.fling(0, 0, 0, (int) f3, 0, 0, Integer.MIN_VALUE, Api.BaseClientBuilder.API_PRIORITY_OTHER);
        if (this.f2219D.getFinalY() > this.g.getHeight()) {
            b();
            this.f2222H.run();
        } else {
            b();
            this.f2221G.run();
        }
        this.f2233r = true;
        return true;
    }

    public final boolean onNestedPreFling(View view, float f2, float f3) {
        return false;
    }

    public final void onNestedPreScroll(View view, int i2, int i3, int[] iArr) {
    }

    public final void onNestedScroll(View view, int i2, int i3, int i4, int i5) {
        int i6 = this.f2234s + i3;
        this.f2234s = i6;
        setActionBarHideOffset(i6);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0011, code lost:
        r1 = (f.Q) r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onNestedScrollAccepted(android.view.View r1, android.view.View r2, int r3) {
        /*
            r0 = this;
            androidx.core.view.w r1 = r0.f2223I
            r1.f2981a = r3
            int r1 = r0.getActionBarHideOffset()
            r0.f2234s = r1
            r0.b()
            androidx.appcompat.widget.f r1 = r0.f2218C
            if (r1 == 0) goto L_0x001d
            f.Q r1 = (f.Q) r1
            k.j r2 = r1.f4778s
            if (r2 == 0) goto L_0x001d
            r2.a()
            r2 = 0
            r1.f4778s = r2
        L_0x001d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarOverlayLayout.onNestedScrollAccepted(android.view.View, android.view.View, int):void");
    }

    public final boolean onStartNestedScroll(View view, View view2, int i2) {
        if ((i2 & 2) == 0 || this.g.getVisibility() != 0) {
            return false;
        }
        return this.f2232q;
    }

    public final void onStopNestedScroll(View view) {
        if (this.f2232q && !this.f2233r) {
            if (this.f2234s <= this.g.getHeight()) {
                b();
                postDelayed(this.f2221G, 600);
                return;
            }
            b();
            postDelayed(this.f2222H, 600);
        }
    }

    public final void onWindowSystemUiVisibilityChanged(int i2) {
        boolean z2;
        boolean z3;
        super.onWindowSystemUiVisibilityChanged(i2);
        e();
        int i3 = this.f2235t ^ i2;
        this.f2235t = i2;
        if ((i2 & 4) == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((i2 & 256) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        C0100f fVar = this.f2218C;
        if (fVar != null) {
            ((Q) fVar).f4774o = !z3;
            if (z2 || !z3) {
                Q q2 = (Q) fVar;
                if (q2.f4775p) {
                    q2.f4775p = false;
                    q2.f(true);
                }
            } else {
                Q q3 = (Q) fVar;
                if (!q3.f4775p) {
                    q3.f4775p = true;
                    q3.f(true);
                }
            }
        }
        if ((i3 & 256) != 0 && this.f2218C != null) {
            WeakHashMap weakHashMap = C0144b0.f2916a;
            M.c(this);
        }
    }

    public final void onWindowVisibilityChanged(int i2) {
        super.onWindowVisibilityChanged(i2);
        this.f2226d = i2;
        C0100f fVar = this.f2218C;
        if (fVar != null) {
            ((Q) fVar).n = i2;
        }
    }

    public void setActionBarHideOffset(int i2) {
        b();
        this.g.setTranslationY((float) (-Math.max(0, Math.min(i2, this.g.getHeight()))));
    }

    public void setActionBarVisibilityCallback(C0100f fVar) {
        this.f2218C = fVar;
        if (getWindowToken() != null) {
            ((Q) this.f2218C).n = this.f2226d;
            int i2 = this.f2235t;
            if (i2 != 0) {
                onWindowSystemUiVisibilityChanged(i2);
                WeakHashMap weakHashMap = C0144b0.f2916a;
                M.c(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z2) {
        this.f2231p = z2;
    }

    public void setHideOnContentScrollEnabled(boolean z2) {
        if (z2 != this.f2232q) {
            this.f2232q = z2;
            if (!z2) {
                b();
                setActionBarHideOffset(0);
            }
        }
    }

    public void setIcon(int i2) {
        e();
        w1 w1Var = (w1) this.f2228i;
        w1Var.f2532d = i2 != 0 ? C0402G.o(w1Var.f2529a.getContext(), i2) : null;
        w1Var.c();
    }

    public void setLogo(int i2) {
        Drawable drawable;
        e();
        w1 w1Var = (w1) this.f2228i;
        if (i2 != 0) {
            drawable = C0402G.o(w1Var.f2529a.getContext(), i2);
        } else {
            drawable = null;
        }
        w1Var.f2533e = drawable;
        w1Var.c();
    }

    public void setOverlayMode(boolean z2) {
        this.f2230o = z2;
    }

    public void setShowingForActionMode(boolean z2) {
    }

    public void setUiOptions(int i2) {
    }

    public void setWindowCallback(Window.Callback callback) {
        e();
        ((w1) this.f2228i).f2538k = callback;
    }

    public void setWindowTitle(CharSequence charSequence) {
        e();
        w1 w1Var = (w1) this.f2228i;
        if (!w1Var.g) {
            w1Var.f2535h = charSequence;
            if ((w1Var.f2530b & 8) != 0) {
                Toolbar toolbar = w1Var.f2529a;
                toolbar.setTitle(charSequence);
                if (w1Var.g) {
                    C0144b0.p(toolbar.getRootView(), charSequence);
                }
            }
        }
    }

    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public final void onNestedPreScroll(View view, int i2, int i3, int[] iArr, int i4) {
    }

    public final void onNestedScroll(View view, int i2, int i3, int i4, int i5, int i6) {
        if (i6 == 0) {
            onNestedScroll(view, i2, i3, i4, i5);
        }
    }

    public final boolean onStartNestedScroll(View view, View view2, int i2, int i3) {
        return i3 == 0 && onStartNestedScroll(view, view2, i2);
    }

    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ViewGroup.MarginLayoutParams(layoutParams);
    }

    public final void onNestedScroll(View view, int i2, int i3, int i4, int i5, int i6, int[] iArr) {
        onNestedScroll(view, i2, i3, i4, i5, i6);
    }

    public final void onStopNestedScroll(View view, int i2) {
        if (i2 == 0) {
            onStopNestedScroll(view);
        }
    }

    public final void onNestedScrollAccepted(View view, View view2, int i2, int i3) {
        if (i3 == 0) {
            onNestedScrollAccepted(view, view2, i2);
        }
    }

    public void setIcon(Drawable drawable) {
        e();
        w1 w1Var = (w1) this.f2228i;
        w1Var.f2532d = drawable;
        w1Var.c();
    }
}
