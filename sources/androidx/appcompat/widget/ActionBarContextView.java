package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.view.menu.o;
import androidx.core.view.C0144b0;
import androidx.core.view.C0164l0;
import com.google.common.primitives.Ints;
import com.guruvashishta.brahmaved.R;
import e.C0310a;
import t0.C0402G;

public class ActionBarContextView extends ViewGroup {

    /* renamed from: A  reason: collision with root package name */
    public boolean f2194A;

    /* renamed from: B  reason: collision with root package name */
    public final int f2195B;

    /* renamed from: c  reason: collision with root package name */
    public final C0085a f2196c = new C0085a(this);

    /* renamed from: d  reason: collision with root package name */
    public final Context f2197d;

    /* renamed from: f  reason: collision with root package name */
    public ActionMenuView f2198f;
    public C0116n g;

    /* renamed from: i  reason: collision with root package name */
    public int f2199i;

    /* renamed from: j  reason: collision with root package name */
    public C0164l0 f2200j;

    /* renamed from: o  reason: collision with root package name */
    public boolean f2201o;

    /* renamed from: p  reason: collision with root package name */
    public boolean f2202p;

    /* renamed from: q  reason: collision with root package name */
    public CharSequence f2203q;

    /* renamed from: r  reason: collision with root package name */
    public CharSequence f2204r;

    /* renamed from: s  reason: collision with root package name */
    public View f2205s;

    /* renamed from: t  reason: collision with root package name */
    public View f2206t;

    /* renamed from: u  reason: collision with root package name */
    public View f2207u;

    /* renamed from: v  reason: collision with root package name */
    public LinearLayout f2208v;

    /* renamed from: w  reason: collision with root package name */
    public TextView f2209w;

    /* renamed from: x  reason: collision with root package name */
    public TextView f2210x;

    /* renamed from: y  reason: collision with root package name */
    public final int f2211y;

    /* renamed from: z  reason: collision with root package name */
    public final int f2212z;

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.actionModeStyle);
        Drawable drawable;
        int resourceId;
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(R.attr.actionBarPopupTheme, typedValue, true) || typedValue.resourceId == 0) {
            this.f2197d = context;
        } else {
            this.f2197d = new ContextThemeWrapper(context, typedValue.resourceId);
        }
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C0310a.f4610d, R.attr.actionModeStyle, 0);
        if (!obtainStyledAttributes.hasValue(0) || (resourceId = obtainStyledAttributes.getResourceId(0, 0)) == 0) {
            drawable = obtainStyledAttributes.getDrawable(0);
        } else {
            drawable = C0402G.o(context, resourceId);
        }
        setBackground(drawable);
        this.f2211y = obtainStyledAttributes.getResourceId(5, 0);
        this.f2212z = obtainStyledAttributes.getResourceId(4, 0);
        this.f2199i = obtainStyledAttributes.getLayoutDimension(3, 0);
        this.f2195B = obtainStyledAttributes.getResourceId(2, R.layout.abc_action_mode_close_item_material);
        obtainStyledAttributes.recycle();
    }

    public static int f(View view, int i2, int i3) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE), i3);
        return Math.max(0, i2 - view.getMeasuredWidth());
    }

    public static int g(int i2, int i3, int i4, View view, boolean z2) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i5 = ((i4 - measuredHeight) / 2) + i3;
        if (z2) {
            view.layout(i2 - measuredWidth, i5, i2, measuredHeight + i5);
        } else {
            view.layout(i2, i5, i2 + measuredWidth, measuredHeight + i5);
        }
        if (z2) {
            return -measuredWidth;
        }
        return measuredWidth;
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0074  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x008c  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x003e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c(k.C0355b r7) {
        /*
            r6 = this;
            android.view.View r0 = r6.f2205s
            r1 = 0
            if (r0 != 0) goto L_0x0019
            android.content.Context r0 = r6.getContext()
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            int r2 = r6.f2195B
            android.view.View r0 = r0.inflate(r2, r6, r1)
            r6.f2205s = r0
        L_0x0015:
            r6.addView(r0)
            goto L_0x0022
        L_0x0019:
            android.view.ViewParent r0 = r0.getParent()
            if (r0 != 0) goto L_0x0022
            android.view.View r0 = r6.f2205s
            goto L_0x0015
        L_0x0022:
            android.view.View r0 = r6.f2205s
            r2 = 2131296381(0x7f09007d, float:1.8210677E38)
            android.view.View r0 = r0.findViewById(r2)
            r6.f2206t = r0
            androidx.appcompat.widget.c r2 = new androidx.appcompat.widget.c
            r3 = 0
            r2.<init>(r7, r3)
            r0.setOnClickListener(r2)
            androidx.appcompat.view.menu.o r7 = r7.c()
            androidx.appcompat.widget.n r0 = r6.g
            if (r0 == 0) goto L_0x0050
            r0.b()
            androidx.appcompat.widget.i r0 = r0.f2455C
            if (r0 == 0) goto L_0x0050
            boolean r2 = r0.b()
            if (r2 == 0) goto L_0x0050
            androidx.appcompat.view.menu.w r0 = r0.f2172j
            r0.dismiss()
        L_0x0050:
            androidx.appcompat.widget.n r0 = new androidx.appcompat.widget.n
            android.content.Context r2 = r6.getContext()
            r0.<init>(r2)
            r6.g = r0
            r2 = 1
            r0.f2470u = r2
            r0.f2471v = r2
            android.view.ViewGroup$LayoutParams r0 = new android.view.ViewGroup$LayoutParams
            r3 = -2
            r4 = -1
            r0.<init>(r3, r4)
            androidx.appcompat.widget.n r3 = r6.g
            android.content.Context r4 = r6.f2197d
            r7.addMenuPresenter(r3, r4)
            androidx.appcompat.widget.n r7 = r6.g
            androidx.appcompat.view.menu.C r3 = r7.f2465p
            if (r3 != 0) goto L_0x0088
            android.view.LayoutInflater r4 = r7.g
            int r5 = r7.f2463j
            android.view.View r1 = r4.inflate(r5, r6, r1)
            androidx.appcompat.view.menu.C r1 = (androidx.appcompat.view.menu.C) r1
            r7.f2465p = r1
            androidx.appcompat.view.menu.o r4 = r7.f2461f
            r1.initialize(r4)
            r7.updateMenuView(r2)
        L_0x0088:
            androidx.appcompat.view.menu.C r1 = r7.f2465p
            if (r3 == r1) goto L_0x0092
            r2 = r1
            androidx.appcompat.widget.ActionMenuView r2 = (androidx.appcompat.widget.ActionMenuView) r2
            r2.setPresenter(r7)
        L_0x0092:
            androidx.appcompat.widget.ActionMenuView r1 = (androidx.appcompat.widget.ActionMenuView) r1
            r6.f2198f = r1
            r7 = 0
            r1.setBackground(r7)
            androidx.appcompat.widget.ActionMenuView r7 = r6.f2198f
            r6.addView(r7, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionBarContextView.c(k.b):void");
    }

    public final void d() {
        if (this.f2208v == null) {
            LayoutInflater.from(getContext()).inflate(R.layout.abc_action_bar_title_item, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f2208v = linearLayout;
            this.f2209w = (TextView) linearLayout.findViewById(R.id.action_bar_title);
            this.f2210x = (TextView) this.f2208v.findViewById(R.id.action_bar_subtitle);
            int i2 = this.f2211y;
            if (i2 != 0) {
                this.f2209w.setTextAppearance(getContext(), i2);
            }
            int i3 = this.f2212z;
            if (i3 != 0) {
                this.f2210x.setTextAppearance(getContext(), i3);
            }
        }
        this.f2209w.setText(this.f2203q);
        this.f2210x.setText(this.f2204r);
        boolean z2 = !TextUtils.isEmpty(this.f2203q);
        boolean z3 = !TextUtils.isEmpty(this.f2204r);
        int i4 = 8;
        this.f2210x.setVisibility(z3 ? 0 : 8);
        LinearLayout linearLayout2 = this.f2208v;
        if (z2 || z3) {
            i4 = 0;
        }
        linearLayout2.setVisibility(i4);
        if (this.f2208v.getParent() == null) {
            addView(this.f2208v);
        }
    }

    public final void e() {
        removeAllViews();
        this.f2207u = null;
        this.f2198f = null;
        this.g = null;
        View view = this.f2206t;
        if (view != null) {
            view.setOnClickListener((View.OnClickListener) null);
        }
    }

    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    public int getAnimatedVisibility() {
        if (this.f2200j != null) {
            return this.f2196c.f2379b;
        }
        return getVisibility();
    }

    public int getContentHeight() {
        return this.f2199i;
    }

    public CharSequence getSubtitle() {
        return this.f2204r;
    }

    public CharSequence getTitle() {
        return this.f2203q;
    }

    /* renamed from: h */
    public final void setVisibility(int i2) {
        if (i2 != getVisibility()) {
            C0164l0 l0Var = this.f2200j;
            if (l0Var != null) {
                l0Var.b();
            }
            super.setVisibility(i2);
        }
    }

    public final C0164l0 i(int i2, long j2) {
        C0164l0 l0Var = this.f2200j;
        if (l0Var != null) {
            l0Var.b();
        }
        C0085a aVar = this.f2196c;
        if (i2 == 0) {
            if (getVisibility() != 0) {
                setAlpha(0.0f);
            }
            C0164l0 a3 = C0144b0.a(this);
            a3.a(1.0f);
            a3.c(j2);
            aVar.f2380c.f2200j = a3;
            aVar.f2379b = i2;
            a3.d(aVar);
            return a3;
        }
        C0164l0 a4 = C0144b0.a(this);
        a4.a(0.0f);
        a4.c(j2);
        aVar.f2380c.f2200j = a4;
        aVar.f2379b = i2;
        a4.d(aVar);
        return a4;
    }

    public final void onConfigurationChanged(Configuration configuration) {
        int i2;
        super.onConfigurationChanged(configuration);
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes((AttributeSet) null, C0310a.f4607a, R.attr.actionBarStyle, 0);
        setContentHeight(obtainStyledAttributes.getLayoutDimension(13, 0));
        obtainStyledAttributes.recycle();
        C0116n nVar = this.g;
        if (nVar != null) {
            Configuration configuration2 = nVar.f2460d.getResources().getConfiguration();
            int i3 = configuration2.screenWidthDp;
            int i4 = configuration2.screenHeightDp;
            if (configuration2.smallestScreenWidthDp > 600 || i3 > 600 || ((i3 > 960 && i4 > 720) || (i3 > 720 && i4 > 960))) {
                i2 = 5;
            } else if (i3 >= 500 || ((i3 > 640 && i4 > 480) || (i3 > 480 && i4 > 640))) {
                i2 = 4;
            } else if (i3 >= 360) {
                i2 = 3;
            } else {
                i2 = 2;
            }
            nVar.f2474y = i2;
            o oVar = nVar.f2461f;
            if (oVar != null) {
                oVar.onItemsChanged(true);
            }
        }
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C0116n nVar = this.g;
        if (nVar != null) {
            nVar.b();
            C0106i iVar = this.g.f2455C;
            if (iVar != null && iVar.b()) {
                iVar.f2172j.dismiss();
            }
        }
    }

    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f2202p = false;
        }
        if (!this.f2202p) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.f2202p = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.f2202p = false;
        }
        return true;
    }

    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        boolean z3;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        boolean z4 = E1.f2273a;
        if (getLayoutDirection() == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            i6 = (i4 - i2) - getPaddingRight();
        } else {
            i6 = getPaddingLeft();
        }
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i5 - i3) - getPaddingTop()) - getPaddingBottom();
        View view = this.f2205s;
        if (!(view == null || view.getVisibility() == 8)) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f2205s.getLayoutParams();
            if (z3) {
                i8 = marginLayoutParams.rightMargin;
            } else {
                i8 = marginLayoutParams.leftMargin;
            }
            if (z3) {
                i9 = marginLayoutParams.leftMargin;
            } else {
                i9 = marginLayoutParams.rightMargin;
            }
            if (z3) {
                i10 = i6 - i8;
            } else {
                i10 = i6 + i8;
            }
            int g2 = g(i10, paddingTop, paddingTop2, this.f2205s, z3) + i10;
            if (z3) {
                i11 = g2 - i9;
            } else {
                i11 = g2 + i9;
            }
            i6 = i11;
        }
        LinearLayout linearLayout = this.f2208v;
        if (!(linearLayout == null || this.f2207u != null || linearLayout.getVisibility() == 8)) {
            i6 += g(i6, paddingTop, paddingTop2, this.f2208v, z3);
        }
        View view2 = this.f2207u;
        if (view2 != null) {
            g(i6, paddingTop, paddingTop2, view2, z3);
        }
        if (z3) {
            i7 = getPaddingLeft();
        } else {
            i7 = (i4 - i2) - getPaddingRight();
        }
        ActionMenuView actionMenuView = this.f2198f;
        if (actionMenuView != null) {
            g(i7, paddingTop, paddingTop2, actionMenuView, !z3);
        }
    }

    public final void onMeasure(int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i2);
        int i4 = Ints.MAX_POWER_OF_TWO;
        if (mode != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_width=\"match_parent\" (or fill_parent)"));
        } else if (View.MeasureSpec.getMode(i3) != 0) {
            int size = View.MeasureSpec.getSize(i2);
            int i5 = this.f2199i;
            if (i5 <= 0) {
                i5 = View.MeasureSpec.getSize(i3);
            }
            int paddingBottom = getPaddingBottom() + getPaddingTop();
            int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
            int i6 = i5 - paddingBottom;
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i6, Integer.MIN_VALUE);
            View view = this.f2205s;
            if (view != null) {
                int f2 = f(view, paddingLeft, makeMeasureSpec);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f2205s.getLayoutParams();
                paddingLeft = f2 - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
            }
            ActionMenuView actionMenuView = this.f2198f;
            if (actionMenuView != null && actionMenuView.getParent() == this) {
                paddingLeft = f(this.f2198f, paddingLeft, makeMeasureSpec);
            }
            LinearLayout linearLayout = this.f2208v;
            if (linearLayout != null && this.f2207u == null) {
                if (this.f2194A) {
                    this.f2208v.measure(View.MeasureSpec.makeMeasureSpec(0, 0), makeMeasureSpec);
                    int measuredWidth = this.f2208v.getMeasuredWidth();
                    boolean z2 = measuredWidth <= paddingLeft;
                    if (z2) {
                        paddingLeft -= measuredWidth;
                    }
                    this.f2208v.setVisibility(z2 ? 0 : 8);
                } else {
                    paddingLeft = f(linearLayout, paddingLeft, makeMeasureSpec);
                }
            }
            View view2 = this.f2207u;
            if (view2 != null) {
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                int i7 = layoutParams.width;
                int i8 = i7 != -2 ? 1073741824 : Integer.MIN_VALUE;
                if (i7 >= 0) {
                    paddingLeft = Math.min(i7, paddingLeft);
                }
                int i9 = layoutParams.height;
                if (i9 == -2) {
                    i4 = Integer.MIN_VALUE;
                }
                if (i9 >= 0) {
                    i6 = Math.min(i9, i6);
                }
                this.f2207u.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i8), View.MeasureSpec.makeMeasureSpec(i6, i4));
            }
            if (this.f2199i <= 0) {
                int childCount = getChildCount();
                i5 = 0;
                for (int i10 = 0; i10 < childCount; i10++) {
                    int measuredHeight = getChildAt(i10).getMeasuredHeight() + paddingBottom;
                    if (measuredHeight > i5) {
                        i5 = measuredHeight;
                    }
                }
            }
            setMeasuredDimension(size, i5);
        } else {
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_height=\"wrap_content\""));
        }
    }

    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f2201o = false;
        }
        if (!this.f2201o) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.f2201o = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.f2201o = false;
        }
        return true;
    }

    public void setContentHeight(int i2) {
        this.f2199i = i2;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.f2207u;
        if (view2 != null) {
            removeView(view2);
        }
        this.f2207u = view;
        if (!(view == null || (linearLayout = this.f2208v) == null)) {
            removeView(linearLayout);
            this.f2208v = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f2204r = charSequence;
        d();
    }

    public void setTitle(CharSequence charSequence) {
        this.f2203q = charSequence;
        d();
        C0144b0.p(this, charSequence);
    }

    public void setTitleOptional(boolean z2) {
        if (z2 != this.f2194A) {
            requestLayout();
        }
        this.f2194A = z2;
    }

    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
