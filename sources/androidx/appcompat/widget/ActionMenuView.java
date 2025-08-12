package androidx.appcompat.widget;

import T1.g;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.C;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.view.menu.n;
import androidx.appcompat.view.menu.o;
import androidx.appcompat.view.menu.q;
import androidx.appcompat.view.menu.z;
import com.google.android.gms.common.api.Api;
import com.google.common.primitives.Ints;

public class ActionMenuView extends K0 implements n, C {

    /* renamed from: c  reason: collision with root package name */
    public o f2242c;

    /* renamed from: d  reason: collision with root package name */
    public Context f2243d;

    /* renamed from: f  reason: collision with root package name */
    public int f2244f = 0;
    public boolean g;

    /* renamed from: i  reason: collision with root package name */
    public C0116n f2245i;

    /* renamed from: j  reason: collision with root package name */
    public z f2246j;

    /* renamed from: o  reason: collision with root package name */
    public m f2247o;

    /* renamed from: p  reason: collision with root package name */
    public boolean f2248p;

    /* renamed from: q  reason: collision with root package name */
    public int f2249q;

    /* renamed from: r  reason: collision with root package name */
    public final int f2250r;

    /* renamed from: s  reason: collision with root package name */
    public final int f2251s;

    /* renamed from: t  reason: collision with root package name */
    public r f2252t;

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        setBaselineAligned(false);
        float f2 = context.getResources().getDisplayMetrics().density;
        this.f2250r = (int) (56.0f * f2);
        this.f2251s = (int) (f2 * 4.0f);
        this.f2243d = context;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [androidx.appcompat.widget.p, android.widget.LinearLayout$LayoutParams] */
    public static C0120p b() {
        ? layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.f2479a = false;
        layoutParams.gravity = 16;
        return layoutParams;
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [android.widget.LinearLayout$LayoutParams] */
    /* JADX WARNING: type inference failed for: r0v3, types: [androidx.appcompat.widget.p, android.widget.LinearLayout$LayoutParams] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static androidx.appcompat.widget.C0120p c(android.view.ViewGroup.LayoutParams r1) {
        /*
            if (r1 == 0) goto L_0x0020
            boolean r0 = r1 instanceof androidx.appcompat.widget.C0120p
            if (r0 == 0) goto L_0x0012
            androidx.appcompat.widget.p r0 = new androidx.appcompat.widget.p
            androidx.appcompat.widget.p r1 = (androidx.appcompat.widget.C0120p) r1
            r0.<init>(r1)
            boolean r1 = r1.f2479a
            r0.f2479a = r1
            goto L_0x0017
        L_0x0012:
            androidx.appcompat.widget.p r0 = new androidx.appcompat.widget.p
            r0.<init>(r1)
        L_0x0017:
            int r1 = r0.gravity
            if (r1 > 0) goto L_0x001f
            r1 = 16
            r0.gravity = r1
        L_0x001f:
            return r0
        L_0x0020:
            androidx.appcompat.widget.p r1 = b()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionMenuView.c(android.view.ViewGroup$LayoutParams):androidx.appcompat.widget.p");
    }

    public final boolean a(q qVar) {
        return this.f2242c.performItemAction(qVar, 0);
    }

    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0120p;
    }

    public final boolean d(int i2) {
        boolean z2 = false;
        if (i2 == 0) {
            return false;
        }
        View childAt = getChildAt(i2 - 1);
        View childAt2 = getChildAt(i2);
        if (i2 < getChildCount() && (childAt instanceof C0118o)) {
            z2 = ((C0118o) childAt).a();
        }
        return (i2 <= 0 || !(childAt2 instanceof C0118o)) ? z2 : z2 | ((C0118o) childAt2).b();
    }

    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LinearLayout.LayoutParams(getContext(), attributeSet);
    }

    public Menu getMenu() {
        if (this.f2242c == null) {
            Context context = getContext();
            o oVar = new o(context);
            this.f2242c = oVar;
            oVar.setCallback(new C0122q(this));
            C0116n nVar = new C0116n(context);
            this.f2245i = nVar;
            nVar.f2470u = true;
            nVar.f2471v = true;
            z zVar = this.f2246j;
            if (zVar == null) {
                zVar = new g(6);
            }
            nVar.f2462i = zVar;
            this.f2242c.addMenuPresenter(nVar, this.f2243d);
            C0116n nVar2 = this.f2245i;
            nVar2.f2465p = this;
            this.f2242c = nVar2.f2461f;
        }
        return this.f2242c;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        C0116n nVar = this.f2245i;
        C0112l lVar = nVar.f2467r;
        if (lVar != null) {
            return lVar.getDrawable();
        }
        if (nVar.f2469t) {
            return nVar.f2468s;
        }
        return null;
    }

    public int getPopupTheme() {
        return this.f2244f;
    }

    public int getWindowAnimations() {
        return 0;
    }

    public final void initialize(o oVar) {
        this.f2242c = oVar;
    }

    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        C0116n nVar = this.f2245i;
        if (nVar != null) {
            nVar.updateMenuView(false);
            if (this.f2245i.c()) {
                this.f2245i.b();
                this.f2245i.d();
            }
        }
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C0116n nVar = this.f2245i;
        if (nVar != null) {
            nVar.b();
            C0106i iVar = nVar.f2455C;
            if (iVar != null && iVar.b()) {
                iVar.f2172j.dismiss();
            }
        }
    }

    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        boolean z3;
        int i6;
        int i7;
        int i8;
        if (!this.f2248p) {
            super.onLayout(z2, i2, i3, i4, i5);
            return;
        }
        int childCount = getChildCount();
        int i9 = (i5 - i3) / 2;
        int dividerWidth = getDividerWidth();
        int i10 = i4 - i2;
        int paddingRight = (i10 - getPaddingRight()) - getPaddingLeft();
        boolean z4 = E1.f2273a;
        if (getLayoutDirection() == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                C0120p pVar = (C0120p) childAt.getLayoutParams();
                if (pVar.f2479a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (d(i13)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (z3) {
                        i7 = getPaddingLeft() + pVar.leftMargin;
                        i8 = i7 + measuredWidth;
                    } else {
                        i8 = (getWidth() - getPaddingRight()) - pVar.rightMargin;
                        i7 = i8 - measuredWidth;
                    }
                    int i14 = i9 - (measuredHeight / 2);
                    childAt.layout(i7, i14, i8, measuredHeight + i14);
                    paddingRight -= measuredWidth;
                    i11 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + pVar.leftMargin) + pVar.rightMargin;
                    d(i13);
                    i12++;
                }
            }
        }
        if (childCount == 1 && i11 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i15 = (i10 / 2) - (measuredWidth2 / 2);
            int i16 = i9 - (measuredHeight2 / 2);
            childAt2.layout(i15, i16, measuredWidth2 + i15, measuredHeight2 + i16);
            return;
        }
        int i17 = i12 - (i11 ^ 1);
        if (i17 > 0) {
            i6 = paddingRight / i17;
        } else {
            i6 = 0;
        }
        int max = Math.max(0, i6);
        if (z3) {
            int width = getWidth() - getPaddingRight();
            for (int i18 = 0; i18 < childCount; i18++) {
                View childAt3 = getChildAt(i18);
                C0120p pVar2 = (C0120p) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !pVar2.f2479a) {
                    int i19 = width - pVar2.rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i20 = i9 - (measuredHeight3 / 2);
                    childAt3.layout(i19 - measuredWidth3, i20, i19, measuredHeight3 + i20);
                    width = i19 - ((measuredWidth3 + pVar2.leftMargin) + max);
                }
            }
            return;
        }
        int paddingLeft = getPaddingLeft();
        for (int i21 = 0; i21 < childCount; i21++) {
            View childAt4 = getChildAt(i21);
            C0120p pVar3 = (C0120p) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !pVar3.f2479a) {
                int i22 = paddingLeft + pVar3.leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i23 = i9 - (measuredHeight4 / 2);
                childAt4.layout(i22, i23, i22 + measuredWidth4, measuredHeight4 + i23);
                paddingLeft = measuredWidth4 + pVar3.rightMargin + max + i22;
            }
        }
    }

    public final void onMeasure(int i2, int i3) {
        boolean z2;
        int i4;
        boolean z3;
        int i5;
        int i6;
        boolean z4;
        boolean z5;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        boolean z6;
        int i12;
        int i13;
        boolean z7;
        int i14;
        ActionMenuItemView actionMenuItemView;
        boolean z8;
        int i15;
        boolean z9;
        o oVar;
        boolean z10 = this.f2248p;
        if (View.MeasureSpec.getMode(i2) == 1073741824) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.f2248p = z2;
        if (z10 != z2) {
            this.f2249q = 0;
        }
        int size = View.MeasureSpec.getSize(i2);
        if (!(!this.f2248p || (oVar = this.f2242c) == null || size == this.f2249q)) {
            this.f2249q = size;
            oVar.onItemsChanged(true);
        }
        int childCount = getChildCount();
        if (!this.f2248p || childCount <= 0) {
            int i16 = i3;
            for (int i17 = 0; i17 < childCount; i17++) {
                C0120p pVar = (C0120p) getChildAt(i17).getLayoutParams();
                pVar.rightMargin = 0;
                pVar.leftMargin = 0;
            }
            super.onMeasure(i2, i3);
            return;
        }
        int mode = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i2);
        int size3 = View.MeasureSpec.getSize(i3);
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i3, paddingBottom, -2);
        int i18 = size2 - paddingRight;
        int i19 = this.f2250r;
        int i20 = i18 / i19;
        int i21 = i18 % i19;
        if (i20 == 0) {
            setMeasuredDimension(i18, 0);
            return;
        }
        int i22 = (i21 / i20) + i19;
        int childCount2 = getChildCount();
        int i23 = 0;
        int i24 = 0;
        int i25 = 0;
        boolean z11 = false;
        int i26 = 0;
        int i27 = 0;
        long j2 = 0;
        while (true) {
            i4 = this.f2251s;
            if (i25 >= childCount2) {
                break;
            }
            View childAt = getChildAt(i25);
            int i28 = size3;
            if (childAt.getVisibility() == 8) {
                i12 = i18;
                i13 = paddingBottom;
            } else {
                boolean z12 = childAt instanceof ActionMenuItemView;
                int i29 = i23 + 1;
                if (z12) {
                    childAt.setPadding(i4, 0, i4, 0);
                }
                C0120p pVar2 = (C0120p) childAt.getLayoutParams();
                pVar2.f2484f = false;
                pVar2.f2481c = 0;
                pVar2.f2480b = 0;
                pVar2.f2482d = false;
                pVar2.leftMargin = 0;
                pVar2.rightMargin = 0;
                if (!z12 || !(!TextUtils.isEmpty(((ActionMenuItemView) childAt).getText()))) {
                    z7 = false;
                } else {
                    z7 = true;
                }
                pVar2.f2483e = z7;
                if (pVar2.f2479a) {
                    i14 = 1;
                } else {
                    i14 = i20;
                }
                int i30 = i29;
                C0120p pVar3 = (C0120p) childAt.getLayoutParams();
                i12 = i18;
                i13 = paddingBottom;
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(childMeasureSpec) - paddingBottom, View.MeasureSpec.getMode(childMeasureSpec));
                if (z12) {
                    actionMenuItemView = (ActionMenuItemView) childAt;
                } else {
                    actionMenuItemView = null;
                }
                if (actionMenuItemView == null || !(!TextUtils.isEmpty(actionMenuItemView.getText()))) {
                    z8 = false;
                } else {
                    z8 = true;
                }
                if (i14 <= 0 || (z8 && i14 < 2)) {
                    i15 = 0;
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i14 * i22, Integer.MIN_VALUE), makeMeasureSpec);
                    int measuredWidth = childAt.getMeasuredWidth();
                    i15 = measuredWidth / i22;
                    if (measuredWidth % i22 != 0) {
                        i15++;
                    }
                    if (z8 && i15 < 2) {
                        i15 = 2;
                    }
                }
                if (pVar3.f2479a || !z8) {
                    z9 = false;
                } else {
                    z9 = true;
                }
                pVar3.f2482d = z9;
                pVar3.f2480b = i15;
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i15 * i22, Ints.MAX_POWER_OF_TWO), makeMeasureSpec);
                i24 = Math.max(i24, i15);
                if (pVar2.f2482d) {
                    i26++;
                }
                if (pVar2.f2479a) {
                    z11 = true;
                }
                i20 -= i15;
                i27 = Math.max(i27, childAt.getMeasuredHeight());
                if (i15 == 1) {
                    j2 |= (long) (1 << i25);
                }
                i23 = i30;
            }
            i25++;
            size3 = i28;
            paddingBottom = i13;
            i18 = i12;
        }
        int i31 = i18;
        int i32 = size3;
        int i33 = i27;
        if (!z11 || i23 != 2) {
            z3 = false;
        } else {
            z3 = true;
        }
        boolean z13 = false;
        while (true) {
            if (i26 <= 0 || i20 <= 0) {
                i5 = mode;
                i6 = i33;
                z4 = z13;
            } else {
                int i34 = Api.BaseClientBuilder.API_PRIORITY_OTHER;
                int i35 = 0;
                int i36 = 0;
                long j3 = 0;
                while (i36 < childCount2) {
                    int i37 = i33;
                    C0120p pVar4 = (C0120p) getChildAt(i36).getLayoutParams();
                    boolean z14 = z13;
                    if (pVar4.f2482d) {
                        int i38 = pVar4.f2480b;
                        if (i38 < i34) {
                            j3 = 1 << i36;
                            i34 = i38;
                            i35 = 1;
                        } else if (i38 == i34) {
                            i35++;
                            j3 |= 1 << i36;
                        }
                    }
                    i36++;
                    z13 = z14;
                    i33 = i37;
                }
                i6 = i33;
                z4 = z13;
                j2 |= j3;
                if (i35 > i20) {
                    i5 = mode;
                    break;
                }
                int i39 = i34 + 1;
                int i40 = 0;
                while (i40 < childCount2) {
                    View childAt2 = getChildAt(i40);
                    C0120p pVar5 = (C0120p) childAt2.getLayoutParams();
                    int i41 = mode;
                    int i42 = childMeasureSpec;
                    int i43 = childCount2;
                    long j4 = (long) (1 << i40);
                    if ((j3 & j4) != 0) {
                        if (!z3 || !pVar5.f2483e) {
                            z6 = true;
                        } else {
                            z6 = true;
                            if (i20 == 1) {
                                childAt2.setPadding(i4 + i22, 0, i4, 0);
                            }
                        }
                        pVar5.f2480b += z6 ? 1 : 0;
                        pVar5.f2484f = z6;
                        i20--;
                    } else if (pVar5.f2480b == i39) {
                        j2 |= j4;
                    }
                    i40++;
                    childMeasureSpec = i42;
                    mode = i41;
                    childCount2 = i43;
                }
                i33 = i6;
                z13 = true;
            }
        }
        i5 = mode;
        i6 = i33;
        z4 = z13;
        int i44 = childMeasureSpec;
        int i45 = childCount2;
        if (z11 || i23 != 1) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (i20 <= 0 || j2 == 0 || (i20 >= i23 - 1 && !z5 && i24 <= 1)) {
            i7 = i45;
        } else {
            float bitCount = (float) Long.bitCount(j2);
            if (!z5) {
                if ((j2 & 1) != 0 && !((C0120p) getChildAt(0).getLayoutParams()).f2483e) {
                    bitCount -= 0.5f;
                }
                int i46 = i45 - 1;
                if ((j2 & ((long) (1 << i46))) != 0 && !((C0120p) getChildAt(i46).getLayoutParams()).f2483e) {
                    bitCount -= 0.5f;
                }
            }
            if (bitCount > 0.0f) {
                i11 = (int) (((float) (i20 * i22)) / bitCount);
            } else {
                i11 = 0;
            }
            i7 = i45;
            for (int i47 = 0; i47 < i7; i47++) {
                if ((j2 & ((long) (1 << i47))) != 0) {
                    View childAt3 = getChildAt(i47);
                    C0120p pVar6 = (C0120p) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        pVar6.f2481c = i11;
                        pVar6.f2484f = true;
                        if (i47 == 0 && !pVar6.f2483e) {
                            pVar6.leftMargin = (-i11) / 2;
                        }
                        z4 = true;
                    } else if (pVar6.f2479a) {
                        pVar6.f2481c = i11;
                        pVar6.f2484f = true;
                        pVar6.rightMargin = (-i11) / 2;
                        z4 = true;
                    } else {
                        if (i47 != 0) {
                            pVar6.leftMargin = i11 / 2;
                        }
                        if (i47 != i7 - 1) {
                            pVar6.rightMargin = i11 / 2;
                        }
                    }
                }
            }
        }
        if (z4) {
            int i48 = 0;
            while (i48 < i7) {
                View childAt4 = getChildAt(i48);
                C0120p pVar7 = (C0120p) childAt4.getLayoutParams();
                if (!pVar7.f2484f) {
                    i10 = i44;
                } else {
                    i10 = i44;
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((pVar7.f2480b * i22) + pVar7.f2481c, Ints.MAX_POWER_OF_TWO), i10);
                }
                i48++;
                i44 = i10;
            }
        }
        if (i5 != 1073741824) {
            i9 = i31;
            i8 = i6;
        } else {
            i8 = i32;
            i9 = i31;
        }
        setMeasuredDimension(i9, i8);
    }

    public void setExpandedActionViewsExclusive(boolean z2) {
        this.f2245i.f2475z = z2;
    }

    public void setOnMenuItemClickListener(r rVar) {
        this.f2252t = rVar;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        C0116n nVar = this.f2245i;
        C0112l lVar = nVar.f2467r;
        if (lVar != null) {
            lVar.setImageDrawable(drawable);
            return;
        }
        nVar.f2469t = true;
        nVar.f2468s = drawable;
    }

    public void setOverflowReserved(boolean z2) {
        this.g = z2;
    }

    public void setPopupTheme(int i2) {
        if (this.f2244f != i2) {
            this.f2244f = i2;
            if (i2 == 0) {
                this.f2243d = getContext();
            } else {
                this.f2243d = new ContextThemeWrapper(getContext(), i2);
            }
        }
    }

    public void setPresenter(C0116n nVar) {
        this.f2245i = nVar;
        nVar.f2465p = this;
        this.f2242c = nVar.f2461f;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [android.widget.LinearLayout$LayoutParams, androidx.appcompat.widget.J0] */
    /* renamed from: generateLayoutParams  reason: collision with other method in class */
    public final J0 m2generateLayoutParams(AttributeSet attributeSet) {
        return new LinearLayout.LayoutParams(getContext(), attributeSet);
    }
}
