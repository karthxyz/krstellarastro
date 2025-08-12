package androidx.recyclerview.widget;

import C0.c;
import K.k;
import K.l;
import K1.C0512d;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import com.google.android.gms.common.api.Api;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;

public class StaggeredGridLayoutManager extends V implements i0 {

    /* renamed from: a  reason: collision with root package name */
    public final int f3536a = -1;

    /* renamed from: b  reason: collision with root package name */
    public final x0[] f3537b;

    /* renamed from: c  reason: collision with root package name */
    public final B f3538c;

    /* renamed from: d  reason: collision with root package name */
    public final B f3539d;

    /* renamed from: e  reason: collision with root package name */
    public final int f3540e;

    /* renamed from: f  reason: collision with root package name */
    public int f3541f;
    public final C0255u g;

    /* renamed from: h  reason: collision with root package name */
    public boolean f3542h = false;

    /* renamed from: i  reason: collision with root package name */
    public boolean f3543i = false;

    /* renamed from: j  reason: collision with root package name */
    public final BitSet f3544j;

    /* renamed from: k  reason: collision with root package name */
    public int f3545k = -1;

    /* renamed from: l  reason: collision with root package name */
    public int f3546l = Integer.MIN_VALUE;

    /* renamed from: m  reason: collision with root package name */
    public final c f3547m;
    public final int n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f3548o;

    /* renamed from: p  reason: collision with root package name */
    public boolean f3549p;

    /* renamed from: q  reason: collision with root package name */
    public w0 f3550q;

    /* renamed from: r  reason: collision with root package name */
    public final Rect f3551r;

    /* renamed from: s  reason: collision with root package name */
    public final t0 f3552s;

    /* renamed from: t  reason: collision with root package name */
    public final boolean f3553t;

    /* renamed from: u  reason: collision with root package name */
    public int[] f3554u;

    /* renamed from: v  reason: collision with root package name */
    public final C0247l f3555v;

    /* JADX WARNING: type inference failed for: r0v2, types: [java.lang.Object, C0.c] */
    /* JADX WARNING: type inference failed for: r6v3, types: [androidx.recyclerview.widget.u, java.lang.Object] */
    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i2, int i3) {
        ? obj = new Object();
        this.f3547m = obj;
        this.n = 2;
        this.f3551r = new Rect();
        this.f3552s = new t0(this);
        this.f3553t = true;
        this.f3555v = new C0247l(this, 1);
        U properties = V.getProperties(context, attributeSet, i2, i3);
        int i4 = properties.f3556a;
        if (i4 == 0 || i4 == 1) {
            assertNotInLayoutOrScroll((String) null);
            if (i4 != this.f3540e) {
                this.f3540e = i4;
                B b3 = this.f3538c;
                this.f3538c = this.f3539d;
                this.f3539d = b3;
                requestLayout();
            }
            int i5 = properties.f3557b;
            assertNotInLayoutOrScroll((String) null);
            if (i5 != this.f3536a) {
                obj.e();
                requestLayout();
                this.f3536a = i5;
                this.f3544j = new BitSet(this.f3536a);
                this.f3537b = new x0[this.f3536a];
                for (int i6 = 0; i6 < this.f3536a; i6++) {
                    this.f3537b[i6] = new x0(this, i6);
                }
                requestLayout();
            }
            boolean z2 = properties.f3558c;
            assertNotInLayoutOrScroll((String) null);
            w0 w0Var = this.f3550q;
            if (!(w0Var == null || w0Var.f3749p == z2)) {
                w0Var.f3749p = z2;
            }
            this.f3542h = z2;
            requestLayout();
            ? obj2 = new Object();
            obj2.f3722a = true;
            obj2.f3727f = 0;
            obj2.g = 0;
            this.g = obj2;
            this.f3538c = B.a(this, this.f3540e);
            this.f3539d = B.a(this, 1 - this.f3540e);
            return;
        }
        throw new IllegalArgumentException("invalid orientation.");
    }

    public static int E(int i2, int i3, int i4) {
        if (i3 == 0 && i4 == 0) {
            return i2;
        }
        int mode = View.MeasureSpec.getMode(i2);
        if (mode == Integer.MIN_VALUE || mode == 1073741824) {
            return View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i2) - i3) - i4), mode);
        }
        return i2;
    }

    public final void A() {
        boolean z2;
        if (this.f3540e == 1 || !isLayoutRTL()) {
            z2 = this.f3542h;
        } else {
            z2 = !this.f3542h;
        }
        this.f3543i = z2;
    }

    public final void B(int i2) {
        C0255u uVar = this.g;
        uVar.f3726e = i2;
        int i3 = 1;
        if (this.f3543i != (i2 == -1)) {
            i3 = -1;
        }
        uVar.f3725d = i3;
    }

    public final void C(int i2, k0 k0Var) {
        int i3;
        int i4;
        int i5;
        boolean z2;
        C0255u uVar = this.g;
        boolean z3 = false;
        uVar.f3723b = 0;
        uVar.f3724c = i2;
        if (!isSmoothScrolling() || (i5 = k0Var.f3644a) == -1) {
            i4 = 0;
            i3 = 0;
        } else {
            boolean z4 = this.f3543i;
            if (i5 < i2) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z4 == z2) {
                i4 = this.f3538c.l();
                i3 = 0;
            } else {
                i3 = this.f3538c.l();
                i4 = 0;
            }
        }
        if (getClipToPadding()) {
            uVar.f3727f = this.f3538c.k() - i3;
            uVar.g = this.f3538c.g() + i4;
        } else {
            uVar.g = this.f3538c.f() + i4;
            uVar.f3727f = -i3;
        }
        uVar.f3728h = false;
        uVar.f3722a = true;
        if (this.f3538c.i() == 0 && this.f3538c.f() == 0) {
            z3 = true;
        }
        uVar.f3729i = z3;
    }

    public final void D(x0 x0Var, int i2, int i3) {
        int i4 = x0Var.f3766d;
        int i5 = x0Var.f3767e;
        if (i2 == -1) {
            int i6 = x0Var.f3764b;
            if (i6 == Integer.MIN_VALUE) {
                View view = (View) x0Var.f3763a.get(0);
                x0Var.f3764b = x0Var.f3768f.f3538c.e(view);
                ((u0) view.getLayoutParams()).getClass();
                i6 = x0Var.f3764b;
            }
            if (i6 + i4 > i3) {
                return;
            }
        } else {
            int i7 = x0Var.f3765c;
            if (i7 == Integer.MIN_VALUE) {
                x0Var.a();
                i7 = x0Var.f3765c;
            }
            if (i7 - i4 < i3) {
                return;
            }
        }
        this.f3544j.set(i5, false);
    }

    public final void assertNotInLayoutOrScroll(String str) {
        if (this.f3550q == null) {
            super.assertNotInLayoutOrScroll(str);
        }
    }

    public final boolean canScrollHorizontally() {
        return this.f3540e == 0;
    }

    public final boolean canScrollVertically() {
        return this.f3540e == 1;
    }

    public final boolean checkLayoutParams(W w2) {
        return w2 instanceof u0;
    }

    public final void collectAdjacentPrefetchPositions(int i2, int i3, k0 k0Var, T t2) {
        C0255u uVar;
        int f2;
        int i4;
        if (this.f3540e != 0) {
            i2 = i3;
        }
        if (getChildCount() != 0 && i2 != 0) {
            w(i2, k0Var);
            int[] iArr = this.f3554u;
            if (iArr == null || iArr.length < this.f3536a) {
                this.f3554u = new int[this.f3536a];
            }
            int i5 = 0;
            int i6 = 0;
            int i7 = 0;
            while (true) {
                int i8 = this.f3536a;
                uVar = this.g;
                if (i6 >= i8) {
                    break;
                }
                if (uVar.f3725d == -1) {
                    f2 = uVar.f3727f;
                    i4 = this.f3537b[i6].h(f2);
                } else {
                    f2 = this.f3537b[i6].f(uVar.g);
                    i4 = uVar.g;
                }
                int i9 = f2 - i4;
                if (i9 >= 0) {
                    this.f3554u[i7] = i9;
                    i7++;
                }
                i6++;
            }
            Arrays.sort(this.f3554u, 0, i7);
            while (i5 < i7) {
                int i10 = uVar.f3724c;
                if (i10 >= 0 && i10 < k0Var.b()) {
                    ((C0252q) t2).a(uVar.f3724c, this.f3554u[i5]);
                    uVar.f3724c += uVar.f3725d;
                    i5++;
                } else {
                    return;
                }
            }
        }
    }

    public final int computeHorizontalScrollExtent(k0 k0Var) {
        return f(k0Var);
    }

    public final int computeHorizontalScrollOffset(k0 k0Var) {
        return g(k0Var);
    }

    public final int computeHorizontalScrollRange(k0 k0Var) {
        return h(k0Var);
    }

    public final PointF computeScrollVectorForPosition(int i2) {
        int d2 = d(i2);
        PointF pointF = new PointF();
        if (d2 == 0) {
            return null;
        }
        if (this.f3540e == 0) {
            pointF.x = (float) d2;
            pointF.y = 0.0f;
        } else {
            pointF.x = 0.0f;
            pointF.y = (float) d2;
        }
        return pointF;
    }

    public final int computeVerticalScrollExtent(k0 k0Var) {
        return f(k0Var);
    }

    public final int computeVerticalScrollOffset(k0 k0Var) {
        return g(k0Var);
    }

    public final int computeVerticalScrollRange(k0 k0Var) {
        return h(k0Var);
    }

    public final int d(int i2) {
        if (getChildCount() == 0) {
            return this.f3543i ? 1 : -1;
        }
        return (i2 < n()) != this.f3543i ? -1 : 1;
    }

    public final boolean e() {
        int i2;
        if (!(getChildCount() == 0 || this.n == 0 || !isAttachedToWindow())) {
            if (this.f3543i) {
                i2 = o();
                n();
            } else {
                i2 = n();
                o();
            }
            c cVar = this.f3547m;
            if (i2 == 0 && s() != null) {
                cVar.e();
                requestSimpleAnimationsInNextLayout();
                requestLayout();
                return true;
            }
        }
        return false;
    }

    public final int f(k0 k0Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        B b3 = this.f3538c;
        boolean z2 = this.f3553t;
        return C0512d.d(k0Var, b3, k(!z2), j(!z2), this, this.f3553t);
    }

    public final int g(k0 k0Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        B b3 = this.f3538c;
        boolean z2 = this.f3553t;
        return C0512d.e(k0Var, b3, k(!z2), j(!z2), this, this.f3553t, this.f3543i);
    }

    public final W generateDefaultLayoutParams() {
        if (this.f3540e == 0) {
            return new W(-2, -1);
        }
        return new W(-1, -2);
    }

    public final W generateLayoutParams(Context context, AttributeSet attributeSet) {
        return new W(context, attributeSet);
    }

    public final int getColumnCountForAccessibility(C0239d0 d0Var, k0 k0Var) {
        if (this.f3540e == 1) {
            return Math.min(this.f3536a, k0Var.b());
        }
        return -1;
    }

    public final int getRowCountForAccessibility(C0239d0 d0Var, k0 k0Var) {
        if (this.f3540e == 0) {
            return Math.min(this.f3536a, k0Var.b());
        }
        return -1;
    }

    public final int h(k0 k0Var) {
        if (getChildCount() == 0) {
            return 0;
        }
        B b3 = this.f3538c;
        boolean z2 = this.f3553t;
        return C0512d.f(k0Var, b3, k(!z2), j(!z2), this, this.f3553t);
    }

    public final int i(C0239d0 d0Var, C0255u uVar, k0 k0Var) {
        int i2;
        int k2;
        int i3;
        int i4;
        int i5;
        x0 x0Var;
        boolean z2;
        int i6;
        int i7;
        int k3;
        int c3;
        View view;
        StaggeredGridLayoutManager staggeredGridLayoutManager;
        View view2;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        C0239d0 d0Var2 = d0Var;
        C0255u uVar2 = uVar;
        int i15 = 0;
        int i16 = 1;
        this.f3544j.set(0, this.f3536a, true);
        C0255u uVar3 = this.g;
        if (!uVar3.f3729i) {
            if (uVar2.f3726e == 1) {
                i14 = uVar2.g + uVar2.f3723b;
            } else {
                i14 = uVar2.f3727f - uVar2.f3723b;
            }
            i2 = i14;
        } else if (uVar2.f3726e == 1) {
            i2 = Api.BaseClientBuilder.API_PRIORITY_OTHER;
        } else {
            i2 = Integer.MIN_VALUE;
        }
        int i17 = uVar2.f3726e;
        for (int i18 = 0; i18 < this.f3536a; i18++) {
            if (!this.f3537b[i18].f3763a.isEmpty()) {
                D(this.f3537b[i18], i17, i2);
            }
        }
        if (this.f3543i) {
            k2 = this.f3538c.g();
        } else {
            k2 = this.f3538c.k();
        }
        int i19 = k2;
        boolean z3 = false;
        while (true) {
            int i20 = uVar2.f3724c;
            if (i20 < 0 || i20 >= k0Var.b()) {
                i3 = i15;
            } else {
                i3 = i16;
            }
            int i21 = -1;
            if (i3 == 0 || (!uVar3.f3729i && this.f3544j.isEmpty())) {
                C0239d0 d0Var3 = d0Var2;
                int i22 = i15;
            } else {
                View view3 = d0Var2.l(uVar2.f3724c, Long.MAX_VALUE).itemView;
                uVar2.f3724c += uVar2.f3725d;
                u0 u0Var = (u0) view3.getLayoutParams();
                int layoutPosition = u0Var.f3560a.getLayoutPosition();
                c cVar = this.f3547m;
                int[] iArr = (int[]) cVar.f122c;
                if (iArr == null || layoutPosition >= iArr.length) {
                    i5 = -1;
                } else {
                    i5 = iArr[layoutPosition];
                }
                if (i5 == -1) {
                    if (v(uVar2.f3726e)) {
                        i12 = this.f3536a - i16;
                        i13 = -1;
                    } else {
                        i21 = this.f3536a;
                        i12 = i15;
                        i13 = i16;
                    }
                    x0 x0Var2 = null;
                    if (uVar2.f3726e == i16) {
                        int k4 = this.f3538c.k();
                        int i23 = Api.BaseClientBuilder.API_PRIORITY_OTHER;
                        while (i12 != i21) {
                            x0 x0Var3 = this.f3537b[i12];
                            int f2 = x0Var3.f(k4);
                            if (f2 < i23) {
                                i23 = f2;
                                x0Var2 = x0Var3;
                            }
                            i12 += i13;
                            C0239d0 d0Var4 = d0Var;
                        }
                    } else {
                        int g2 = this.f3538c.g();
                        int i24 = Integer.MIN_VALUE;
                        while (i12 != i21) {
                            x0 x0Var4 = this.f3537b[i12];
                            int h2 = x0Var4.h(g2);
                            if (h2 > i24) {
                                x0Var2 = x0Var4;
                                i24 = h2;
                            }
                            i12 += i13;
                        }
                    }
                    x0Var = x0Var2;
                    cVar.g(layoutPosition);
                    ((int[]) cVar.f122c)[layoutPosition] = x0Var.f3767e;
                } else {
                    x0Var = this.f3537b[i5];
                }
                x0 x0Var5 = x0Var;
                u0Var.f3730e = x0Var5;
                if (uVar2.f3726e == 1) {
                    addView(view3);
                    z2 = false;
                } else {
                    z2 = false;
                    addView(view3, 0);
                }
                if (this.f3540e == 1) {
                    t(view3, V.getChildMeasureSpec(this.f3541f, getWidthMode(), z2 ? 1 : 0, u0Var.width, z2), V.getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingBottom() + getPaddingTop(), u0Var.height, true));
                } else {
                    t(view3, V.getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingRight() + getPaddingLeft(), u0Var.width, true), V.getChildMeasureSpec(this.f3541f, getHeightMode(), 0, u0Var.height, false));
                }
                if (uVar2.f3726e == 1) {
                    int f3 = x0Var5.f(i19);
                    i7 = f3;
                    i6 = this.f3538c.c(view3) + f3;
                } else {
                    int h3 = x0Var5.h(i19);
                    i6 = h3;
                    i7 = h3 - this.f3538c.c(view3);
                }
                int i25 = uVar2.f3726e;
                x0 x0Var6 = u0Var.f3730e;
                x0Var6.getClass();
                if (i25 == 1) {
                    u0 u0Var2 = (u0) view3.getLayoutParams();
                    u0Var2.f3730e = x0Var6;
                    ArrayList arrayList = x0Var6.f3763a;
                    arrayList.add(view3);
                    x0Var6.f3765c = Integer.MIN_VALUE;
                    if (arrayList.size() == 1) {
                        x0Var6.f3764b = Integer.MIN_VALUE;
                    }
                    if (u0Var2.f3560a.isRemoved() || u0Var2.f3560a.isUpdated()) {
                        x0Var6.f3766d = x0Var6.f3768f.f3538c.c(view3) + x0Var6.f3766d;
                    }
                } else {
                    u0 u0Var3 = (u0) view3.getLayoutParams();
                    u0Var3.f3730e = x0Var6;
                    ArrayList arrayList2 = x0Var6.f3763a;
                    arrayList2.add(0, view3);
                    x0Var6.f3764b = Integer.MIN_VALUE;
                    if (arrayList2.size() == 1) {
                        x0Var6.f3765c = Integer.MIN_VALUE;
                    }
                    if (u0Var3.f3560a.isRemoved() || u0Var3.f3560a.isUpdated()) {
                        x0Var6.f3766d = x0Var6.f3768f.f3538c.c(view3) + x0Var6.f3766d;
                    }
                }
                if (!isLayoutRTL() || this.f3540e != 1) {
                    k3 = this.f3539d.k() + (x0Var5.f3767e * this.f3541f);
                    c3 = this.f3539d.c(view3) + k3;
                } else {
                    c3 = this.f3539d.g() - (((this.f3536a - 1) - x0Var5.f3767e) * this.f3541f);
                    k3 = c3 - this.f3539d.c(view3);
                }
                int i26 = c3;
                int i27 = k3;
                if (this.f3540e == 1) {
                    staggeredGridLayoutManager = this;
                    view2 = view3;
                    i8 = i27;
                    i9 = i26;
                    view = view3;
                    i10 = i6;
                } else {
                    view = view3;
                    staggeredGridLayoutManager = this;
                    view2 = view;
                    i8 = i7;
                    i7 = i27;
                    i9 = i6;
                    i10 = i26;
                }
                staggeredGridLayoutManager.layoutDecoratedWithMargins(view2, i8, i7, i9, i10);
                D(x0Var5, uVar3.f3726e, i2);
                C0239d0 d0Var5 = d0Var;
                x(d0Var5, uVar3);
                if (!uVar3.f3728h || !view.hasFocusable()) {
                    i11 = 0;
                } else {
                    i11 = 0;
                    this.f3544j.set(x0Var5.f3767e, false);
                }
                d0Var2 = d0Var5;
                i15 = i11;
                z3 = true;
                i16 = 1;
            }
        }
        C0239d0 d0Var32 = d0Var2;
        int i222 = i15;
        if (!z3) {
            x(d0Var32, uVar3);
        }
        if (uVar3.f3726e == -1) {
            i4 = this.f3538c.k() - q(this.f3538c.k());
        } else {
            i4 = p(this.f3538c.g()) - this.f3538c.g();
        }
        if (i4 > 0) {
            return Math.min(uVar2.f3723b, i4);
        }
        return i222;
    }

    public final boolean isAutoMeasureEnabled() {
        return this.n != 0;
    }

    public final boolean isLayoutRTL() {
        return getLayoutDirection() == 1;
    }

    public final boolean isLayoutReversed() {
        return this.f3542h;
    }

    public final View j(boolean z2) {
        int k2 = this.f3538c.k();
        int g2 = this.f3538c.g();
        View view = null;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            int e2 = this.f3538c.e(childAt);
            int b3 = this.f3538c.b(childAt);
            if (b3 > k2 && e2 < g2) {
                if (b3 <= g2 || !z2) {
                    return childAt;
                }
                if (view == null) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    public final View k(boolean z2) {
        int k2 = this.f3538c.k();
        int g2 = this.f3538c.g();
        int childCount = getChildCount();
        View view = null;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            int e2 = this.f3538c.e(childAt);
            if (this.f3538c.b(childAt) > k2 && e2 < g2) {
                if (e2 >= k2 || !z2) {
                    return childAt;
                }
                if (view == null) {
                    view = childAt;
                }
            }
        }
        return view;
    }

    public final void l(C0239d0 d0Var, k0 k0Var, boolean z2) {
        int g2;
        int p2 = p(Integer.MIN_VALUE);
        if (p2 != Integer.MIN_VALUE && (g2 = this.f3538c.g() - p2) > 0) {
            int i2 = g2 - (-scrollBy(-g2, d0Var, k0Var));
            if (z2 && i2 > 0) {
                this.f3538c.p(i2);
            }
        }
    }

    public final void m(C0239d0 d0Var, k0 k0Var, boolean z2) {
        int k2;
        int q2 = q(Api.BaseClientBuilder.API_PRIORITY_OTHER);
        if (q2 != Integer.MAX_VALUE && (k2 = q2 - this.f3538c.k()) > 0) {
            int scrollBy = k2 - scrollBy(k2, d0Var, k0Var);
            if (z2 && scrollBy > 0) {
                this.f3538c.p(-scrollBy);
            }
        }
    }

    public final int n() {
        if (getChildCount() == 0) {
            return 0;
        }
        return getPosition(getChildAt(0));
    }

    public final int o() {
        int childCount = getChildCount();
        if (childCount == 0) {
            return 0;
        }
        return getPosition(getChildAt(childCount - 1));
    }

    public final void offsetChildrenHorizontal(int i2) {
        super.offsetChildrenHorizontal(i2);
        for (int i3 = 0; i3 < this.f3536a; i3++) {
            x0 x0Var = this.f3537b[i3];
            int i4 = x0Var.f3764b;
            if (i4 != Integer.MIN_VALUE) {
                x0Var.f3764b = i4 + i2;
            }
            int i5 = x0Var.f3765c;
            if (i5 != Integer.MIN_VALUE) {
                x0Var.f3765c = i5 + i2;
            }
        }
    }

    public final void offsetChildrenVertical(int i2) {
        super.offsetChildrenVertical(i2);
        for (int i3 = 0; i3 < this.f3536a; i3++) {
            x0 x0Var = this.f3537b[i3];
            int i4 = x0Var.f3764b;
            if (i4 != Integer.MIN_VALUE) {
                x0Var.f3764b = i4 + i2;
            }
            int i5 = x0Var.f3765c;
            if (i5 != Integer.MIN_VALUE) {
                x0Var.f3765c = i5 + i2;
            }
        }
    }

    public final void onAdapterChanged(H h2, H h3) {
        this.f3547m.e();
        for (int i2 = 0; i2 < this.f3536a; i2++) {
            this.f3537b[i2].b();
        }
    }

    public final void onDetachedFromWindow(RecyclerView recyclerView, C0239d0 d0Var) {
        onDetachedFromWindow(recyclerView);
        removeCallbacks(this.f3555v);
        for (int i2 = 0; i2 < this.f3536a; i2++) {
            this.f3537b[i2].b();
        }
        recyclerView.requestLayout();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0039, code lost:
        if (r8.f3540e == 1) goto L_0x004d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x003e, code lost:
        if (r8.f3540e == 0) goto L_0x004d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x004b, code lost:
        if (isLayoutRTL() == false) goto L_0x0045;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0058, code lost:
        if (isLayoutRTL() == false) goto L_0x004d;
     */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x005d A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x005e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.view.View onFocusSearchFailed(android.view.View r9, int r10, androidx.recyclerview.widget.C0239d0 r11, androidx.recyclerview.widget.k0 r12) {
        /*
            r8 = this;
            int r0 = r8.getChildCount()
            r1 = 0
            if (r0 != 0) goto L_0x0008
            return r1
        L_0x0008:
            android.view.View r9 = r8.findContainingItemView(r9)
            if (r9 != 0) goto L_0x000f
            return r1
        L_0x000f:
            r8.A()
            r0 = 1
            r2 = -1
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r10 == r0) goto L_0x004f
            r4 = 2
            if (r10 == r4) goto L_0x0041
            r4 = 17
            if (r10 == r4) goto L_0x003c
            r4 = 33
            if (r10 == r4) goto L_0x0037
            r4 = 66
            if (r10 == r4) goto L_0x0032
            r4 = 130(0x82, float:1.82E-43)
            if (r10 == r4) goto L_0x002d
        L_0x002b:
            r10 = r3
            goto L_0x005b
        L_0x002d:
            int r10 = r8.f3540e
            if (r10 != r0) goto L_0x002b
            goto L_0x0045
        L_0x0032:
            int r10 = r8.f3540e
            if (r10 != 0) goto L_0x002b
            goto L_0x0045
        L_0x0037:
            int r10 = r8.f3540e
            if (r10 != r0) goto L_0x002b
            goto L_0x004d
        L_0x003c:
            int r10 = r8.f3540e
            if (r10 != 0) goto L_0x002b
            goto L_0x004d
        L_0x0041:
            int r10 = r8.f3540e
            if (r10 != r0) goto L_0x0047
        L_0x0045:
            r10 = r0
            goto L_0x005b
        L_0x0047:
            boolean r10 = r8.isLayoutRTL()
            if (r10 == 0) goto L_0x0045
        L_0x004d:
            r10 = r2
            goto L_0x005b
        L_0x004f:
            int r10 = r8.f3540e
            if (r10 != r0) goto L_0x0054
            goto L_0x004d
        L_0x0054:
            boolean r10 = r8.isLayoutRTL()
            if (r10 == 0) goto L_0x004d
            goto L_0x0045
        L_0x005b:
            if (r10 != r3) goto L_0x005e
            return r1
        L_0x005e:
            android.view.ViewGroup$LayoutParams r3 = r9.getLayoutParams()
            androidx.recyclerview.widget.u0 r3 = (androidx.recyclerview.widget.u0) r3
            r3.getClass()
            androidx.recyclerview.widget.x0 r3 = r3.f3730e
            if (r10 != r0) goto L_0x0070
            int r4 = r8.o()
            goto L_0x0074
        L_0x0070:
            int r4 = r8.n()
        L_0x0074:
            r8.C(r4, r12)
            r8.B(r10)
            androidx.recyclerview.widget.u r5 = r8.g
            int r6 = r5.f3725d
            int r6 = r6 + r4
            r5.f3724c = r6
            androidx.recyclerview.widget.B r6 = r8.f3538c
            int r6 = r6.l()
            float r6 = (float) r6
            r7 = 1051372203(0x3eaaaaab, float:0.33333334)
            float r6 = r6 * r7
            int r6 = (int) r6
            r5.f3723b = r6
            r5.f3728h = r0
            r6 = 0
            r5.f3722a = r6
            r8.i(r11, r5, r12)
            boolean r11 = r8.f3543i
            r8.f3548o = r11
            android.view.View r11 = r3.g(r4, r10)
            if (r11 == 0) goto L_0x00a4
            if (r11 == r9) goto L_0x00a4
            return r11
        L_0x00a4:
            boolean r11 = r8.v(r10)
            if (r11 == 0) goto L_0x00bf
            int r11 = r8.f3536a
            int r11 = r11 - r0
        L_0x00ad:
            if (r11 < 0) goto L_0x00d4
            androidx.recyclerview.widget.x0[] r12 = r8.f3537b
            r12 = r12[r11]
            android.view.View r12 = r12.g(r4, r10)
            if (r12 == 0) goto L_0x00bc
            if (r12 == r9) goto L_0x00bc
            return r12
        L_0x00bc:
            int r11 = r11 + -1
            goto L_0x00ad
        L_0x00bf:
            r11 = r6
        L_0x00c0:
            int r12 = r8.f3536a
            if (r11 >= r12) goto L_0x00d4
            androidx.recyclerview.widget.x0[] r12 = r8.f3537b
            r12 = r12[r11]
            android.view.View r12 = r12.g(r4, r10)
            if (r12 == 0) goto L_0x00d1
            if (r12 == r9) goto L_0x00d1
            return r12
        L_0x00d1:
            int r11 = r11 + 1
            goto L_0x00c0
        L_0x00d4:
            boolean r11 = r8.f3542h
            r11 = r11 ^ r0
            if (r10 != r2) goto L_0x00db
            r12 = r0
            goto L_0x00dc
        L_0x00db:
            r12 = r6
        L_0x00dc:
            if (r11 != r12) goto L_0x00e0
            r11 = r0
            goto L_0x00e1
        L_0x00e0:
            r11 = r6
        L_0x00e1:
            if (r11 == 0) goto L_0x00e8
            int r12 = r3.c()
            goto L_0x00ec
        L_0x00e8:
            int r12 = r3.d()
        L_0x00ec:
            android.view.View r12 = r8.findViewByPosition(r12)
            if (r12 == 0) goto L_0x00f5
            if (r12 == r9) goto L_0x00f5
            return r12
        L_0x00f5:
            boolean r10 = r8.v(r10)
            if (r10 == 0) goto L_0x0122
            int r10 = r8.f3536a
            int r10 = r10 - r0
        L_0x00fe:
            if (r10 < 0) goto L_0x0143
            int r12 = r3.f3767e
            if (r10 != r12) goto L_0x0105
            goto L_0x011f
        L_0x0105:
            androidx.recyclerview.widget.x0[] r12 = r8.f3537b
            if (r11 == 0) goto L_0x0110
            r12 = r12[r10]
            int r12 = r12.c()
            goto L_0x0116
        L_0x0110:
            r12 = r12[r10]
            int r12 = r12.d()
        L_0x0116:
            android.view.View r12 = r8.findViewByPosition(r12)
            if (r12 == 0) goto L_0x011f
            if (r12 == r9) goto L_0x011f
            return r12
        L_0x011f:
            int r10 = r10 + -1
            goto L_0x00fe
        L_0x0122:
            int r10 = r8.f3536a
            if (r6 >= r10) goto L_0x0143
            androidx.recyclerview.widget.x0[] r10 = r8.f3537b
            if (r11 == 0) goto L_0x0131
            r10 = r10[r6]
            int r10 = r10.c()
            goto L_0x0137
        L_0x0131:
            r10 = r10[r6]
            int r10 = r10.d()
        L_0x0137:
            android.view.View r10 = r8.findViewByPosition(r10)
            if (r10 == 0) goto L_0x0140
            if (r10 == r9) goto L_0x0140
            return r10
        L_0x0140:
            int r6 = r6 + 1
            goto L_0x0122
        L_0x0143:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.onFocusSearchFailed(android.view.View, int, androidx.recyclerview.widget.d0, androidx.recyclerview.widget.k0):android.view.View");
    }

    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            View k2 = k(false);
            View j2 = j(false);
            if (k2 != null && j2 != null) {
                int position = getPosition(k2);
                int position2 = getPosition(j2);
                if (position < position2) {
                    accessibilityEvent.setFromIndex(position);
                    accessibilityEvent.setToIndex(position2);
                    return;
                }
                accessibilityEvent.setFromIndex(position2);
                accessibilityEvent.setToIndex(position);
            }
        }
    }

    public final void onInitializeAccessibilityNodeInfo(C0239d0 d0Var, k0 k0Var, l lVar) {
        super.onInitializeAccessibilityNodeInfo(d0Var, k0Var, lVar);
        lVar.i("androidx.recyclerview.widget.StaggeredGridLayoutManager");
    }

    public final void onInitializeAccessibilityNodeInfoForItem(C0239d0 d0Var, k0 k0Var, View view, l lVar) {
        int i2;
        int i3;
        int i4;
        int i5;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof u0)) {
            super.onInitializeAccessibilityNodeInfoForItem(view, lVar);
            return;
        }
        u0 u0Var = (u0) layoutParams;
        int i6 = -1;
        if (this.f3540e == 0) {
            x0 x0Var = u0Var.f3730e;
            if (x0Var != null) {
                i6 = x0Var.f3767e;
            }
            i5 = i6;
            i2 = -1;
            i4 = -1;
            i3 = 1;
        } else {
            x0 x0Var2 = u0Var.f3730e;
            if (x0Var2 != null) {
                i6 = x0Var2.f3767e;
            }
            i2 = i6;
            i3 = -1;
            i4 = 1;
            i5 = -1;
        }
        lVar.j(k.a(i5, i3, i2, i4, false, false));
    }

    public final void onItemsAdded(RecyclerView recyclerView, int i2, int i3) {
        r(i2, i3, 1);
    }

    public final void onItemsChanged(RecyclerView recyclerView) {
        this.f3547m.e();
        requestLayout();
    }

    public final void onItemsMoved(RecyclerView recyclerView, int i2, int i3, int i4) {
        r(i2, i3, 8);
    }

    public final void onItemsRemoved(RecyclerView recyclerView, int i2, int i3) {
        r(i2, i3, 2);
    }

    public final void onItemsUpdated(RecyclerView recyclerView, int i2, int i3, Object obj) {
        r(i2, i3, 4);
    }

    public final void onLayoutChildren(C0239d0 d0Var, k0 k0Var) {
        u(d0Var, k0Var, true);
    }

    public final void onLayoutCompleted(k0 k0Var) {
        this.f3545k = -1;
        this.f3546l = Integer.MIN_VALUE;
        this.f3550q = null;
        this.f3552s.a();
    }

    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof w0) {
            w0 w0Var = (w0) parcelable;
            this.f3550q = w0Var;
            if (this.f3545k != -1) {
                w0Var.g = null;
                w0Var.f3745f = 0;
                w0Var.f3743c = -1;
                w0Var.f3744d = -1;
                w0Var.g = null;
                w0Var.f3745f = 0;
                w0Var.f3746i = 0;
                w0Var.f3747j = null;
                w0Var.f3748o = null;
            }
            requestLayout();
        }
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [android.os.Parcelable, androidx.recyclerview.widget.w0, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r1v6, types: [android.os.Parcelable, androidx.recyclerview.widget.w0, java.lang.Object] */
    public final Parcelable onSaveInstanceState() {
        int i2;
        View view;
        int i3;
        int k2;
        int[] iArr;
        w0 w0Var = this.f3550q;
        if (w0Var != null) {
            ? obj = new Object();
            obj.f3745f = w0Var.f3745f;
            obj.f3743c = w0Var.f3743c;
            obj.f3744d = w0Var.f3744d;
            obj.g = w0Var.g;
            obj.f3746i = w0Var.f3746i;
            obj.f3747j = w0Var.f3747j;
            obj.f3749p = w0Var.f3749p;
            obj.f3750q = w0Var.f3750q;
            obj.f3751r = w0Var.f3751r;
            obj.f3748o = w0Var.f3748o;
            return obj;
        }
        ? obj2 = new Object();
        obj2.f3749p = this.f3542h;
        obj2.f3750q = this.f3548o;
        obj2.f3751r = this.f3549p;
        c cVar = this.f3547m;
        if (cVar == null || (iArr = (int[]) cVar.f122c) == null) {
            obj2.f3746i = 0;
        } else {
            obj2.f3747j = iArr;
            obj2.f3746i = iArr.length;
            obj2.f3748o = (List) cVar.f123d;
        }
        int i4 = -1;
        if (getChildCount() > 0) {
            if (this.f3548o) {
                i2 = o();
            } else {
                i2 = n();
            }
            obj2.f3743c = i2;
            if (this.f3543i) {
                view = j(true);
            } else {
                view = k(true);
            }
            if (view != null) {
                i4 = getPosition(view);
            }
            obj2.f3744d = i4;
            int i5 = this.f3536a;
            obj2.f3745f = i5;
            obj2.g = new int[i5];
            for (int i6 = 0; i6 < this.f3536a; i6++) {
                if (this.f3548o) {
                    i3 = this.f3537b[i6].f(Integer.MIN_VALUE);
                    if (i3 != Integer.MIN_VALUE) {
                        k2 = this.f3538c.g();
                    } else {
                        obj2.g[i6] = i3;
                    }
                } else {
                    i3 = this.f3537b[i6].h(Integer.MIN_VALUE);
                    if (i3 != Integer.MIN_VALUE) {
                        k2 = this.f3538c.k();
                    } else {
                        obj2.g[i6] = i3;
                    }
                }
                i3 -= k2;
                obj2.g[i6] = i3;
            }
        } else {
            obj2.f3743c = -1;
            obj2.f3744d = -1;
            obj2.f3745f = 0;
        }
        return obj2;
    }

    public final void onScrollStateChanged(int i2) {
        if (i2 == 0) {
            e();
        }
    }

    public final int p(int i2) {
        int f2 = this.f3537b[0].f(i2);
        for (int i3 = 1; i3 < this.f3536a; i3++) {
            int f3 = this.f3537b[i3].f(i2);
            if (f3 > f2) {
                f2 = f3;
            }
        }
        return f2;
    }

    public final int q(int i2) {
        int h2 = this.f3537b[0].h(i2);
        for (int i3 = 1; i3 < this.f3536a; i3++) {
            int h3 = this.f3537b[i3].h(i2);
            if (h3 < h2) {
                h2 = h3;
            }
        }
        return h2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0026  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0037  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x003c A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x003d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void r(int r8, int r9, int r10) {
        /*
            r7 = this;
            boolean r0 = r7.f3543i
            if (r0 == 0) goto L_0x0009
            int r0 = r7.o()
            goto L_0x000d
        L_0x0009:
            int r0 = r7.n()
        L_0x000d:
            r1 = 8
            if (r10 != r1) goto L_0x001b
            if (r8 >= r9) goto L_0x0017
            int r2 = r9 + 1
        L_0x0015:
            r3 = r8
            goto L_0x001e
        L_0x0017:
            int r2 = r8 + 1
            r3 = r9
            goto L_0x001e
        L_0x001b:
            int r2 = r8 + r9
            goto L_0x0015
        L_0x001e:
            C0.c r4 = r7.f3547m
            r4.j(r3)
            r5 = 1
            if (r10 == r5) goto L_0x0037
            r6 = 2
            if (r10 == r6) goto L_0x0033
            if (r10 == r1) goto L_0x002c
            goto L_0x003a
        L_0x002c:
            r4.n(r8, r5)
            r4.m(r9, r5)
            goto L_0x003a
        L_0x0033:
            r4.n(r8, r9)
            goto L_0x003a
        L_0x0037:
            r4.m(r8, r9)
        L_0x003a:
            if (r2 > r0) goto L_0x003d
            return
        L_0x003d:
            boolean r8 = r7.f3543i
            if (r8 == 0) goto L_0x0046
            int r8 = r7.n()
            goto L_0x004a
        L_0x0046:
            int r8 = r7.o()
        L_0x004a:
            if (r3 > r8) goto L_0x004f
            r7.requestLayout()
        L_0x004f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.r(int, int, int):void");
    }

    public final View s() {
        char c3;
        boolean z2;
        boolean z3;
        View view;
        int childCount = getChildCount();
        int i2 = childCount - 1;
        BitSet bitSet = new BitSet(this.f3536a);
        bitSet.set(0, this.f3536a, true);
        int i3 = -1;
        if (this.f3540e != 1 || !isLayoutRTL()) {
            c3 = 65535;
        } else {
            c3 = 1;
        }
        if (this.f3543i) {
            childCount = -1;
        } else {
            i2 = 0;
        }
        if (i2 < childCount) {
            i3 = 1;
        }
        while (i2 != childCount) {
            View childAt = getChildAt(i2);
            u0 u0Var = (u0) childAt.getLayoutParams();
            if (bitSet.get(u0Var.f3730e.f3767e)) {
                x0 x0Var = u0Var.f3730e;
                if (this.f3543i) {
                    int i4 = x0Var.f3765c;
                    if (i4 == Integer.MIN_VALUE) {
                        x0Var.a();
                        i4 = x0Var.f3765c;
                    }
                    if (i4 < this.f3538c.g()) {
                        ArrayList arrayList = x0Var.f3763a;
                        view = (View) arrayList.get(arrayList.size() - 1);
                    }
                    bitSet.clear(u0Var.f3730e.f3767e);
                } else {
                    int i5 = x0Var.f3764b;
                    if (i5 == Integer.MIN_VALUE) {
                        View view2 = (View) x0Var.f3763a.get(0);
                        x0Var.f3764b = x0Var.f3768f.f3538c.e(view2);
                        ((u0) view2.getLayoutParams()).getClass();
                        i5 = x0Var.f3764b;
                    }
                    if (i5 > this.f3538c.k()) {
                        view = (View) x0Var.f3763a.get(0);
                    }
                    bitSet.clear(u0Var.f3730e.f3767e);
                }
                ((u0) view.getLayoutParams()).getClass();
                return childAt;
            }
            i2 += i3;
            if (i2 != childCount) {
                View childAt2 = getChildAt(i2);
                if (this.f3543i) {
                    int b3 = this.f3538c.b(childAt);
                    int b4 = this.f3538c.b(childAt2);
                    if (b3 < b4) {
                        return childAt;
                    }
                    if (b3 != b4) {
                        continue;
                    }
                } else {
                    int e2 = this.f3538c.e(childAt);
                    int e3 = this.f3538c.e(childAt2);
                    if (e2 > e3) {
                        return childAt;
                    }
                    if (e2 != e3) {
                        continue;
                    }
                }
                if (u0Var.f3730e.f3767e - ((u0) childAt2.getLayoutParams()).f3730e.f3767e < 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (c3 < 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z2 != z3) {
                    return childAt;
                }
            }
        }
        return null;
    }

    public final int scrollBy(int i2, C0239d0 d0Var, k0 k0Var) {
        if (getChildCount() == 0 || i2 == 0) {
            return 0;
        }
        w(i2, k0Var);
        C0255u uVar = this.g;
        int i3 = i(d0Var, uVar, k0Var);
        if (uVar.f3723b >= i3) {
            i2 = i2 < 0 ? -i3 : i3;
        }
        this.f3538c.p(-i2);
        this.f3548o = this.f3543i;
        uVar.f3723b = 0;
        x(d0Var, uVar);
        return i2;
    }

    public final int scrollHorizontallyBy(int i2, C0239d0 d0Var, k0 k0Var) {
        return scrollBy(i2, d0Var, k0Var);
    }

    public final void scrollToPosition(int i2) {
        w0 w0Var = this.f3550q;
        if (!(w0Var == null || w0Var.f3743c == i2)) {
            w0Var.g = null;
            w0Var.f3745f = 0;
            w0Var.f3743c = -1;
            w0Var.f3744d = -1;
        }
        this.f3545k = i2;
        this.f3546l = Integer.MIN_VALUE;
        requestLayout();
    }

    public final int scrollVerticallyBy(int i2, C0239d0 d0Var, k0 k0Var) {
        return scrollBy(i2, d0Var, k0Var);
    }

    public final void setMeasuredDimension(Rect rect, int i2, int i3) {
        int i4;
        int i5;
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        if (this.f3540e == 1) {
            i5 = V.chooseSize(i3, rect.height() + paddingBottom, getMinimumHeight());
            i4 = V.chooseSize(i2, (this.f3541f * this.f3536a) + paddingRight, getMinimumWidth());
        } else {
            i4 = V.chooseSize(i2, rect.width() + paddingRight, getMinimumWidth());
            i5 = V.chooseSize(i3, (this.f3541f * this.f3536a) + paddingBottom, getMinimumHeight());
        }
        setMeasuredDimension(i4, i5);
    }

    public final void smoothScrollToPosition(RecyclerView recyclerView, k0 k0Var, int i2) {
        C0260z zVar = new C0260z(recyclerView.getContext());
        zVar.setTargetPosition(i2);
        startSmoothScroll(zVar);
    }

    public final boolean supportsPredictiveItemAnimations() {
        return this.f3550q == null;
    }

    public final void t(View view, int i2, int i3) {
        Rect rect = this.f3551r;
        calculateItemDecorationsForChild(view, rect);
        u0 u0Var = (u0) view.getLayoutParams();
        int E2 = E(i2, u0Var.leftMargin + rect.left, u0Var.rightMargin + rect.right);
        int E3 = E(i3, u0Var.topMargin + rect.top, u0Var.bottomMargin + rect.bottom);
        if (shouldMeasureChild(view, E2, E3, u0Var)) {
            view.measure(E2, E3);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:232:0x03e5, code lost:
        if (e() != false) goto L_0x03e9;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void u(androidx.recyclerview.widget.C0239d0 r17, androidx.recyclerview.widget.k0 r18, boolean r19) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = r18
            androidx.recyclerview.widget.w0 r3 = r0.f3550q
            r4 = -1
            androidx.recyclerview.widget.t0 r5 = r0.f3552s
            if (r3 != 0) goto L_0x0011
            int r3 = r0.f3545k
            if (r3 == r4) goto L_0x001e
        L_0x0011:
            int r3 = r18.b()
            if (r3 != 0) goto L_0x001e
            r16.removeAndRecycleAllViews(r17)
            r5.a()
            return
        L_0x001e:
            boolean r3 = r5.f3720e
            r6 = 0
            r7 = 1
            if (r3 == 0) goto L_0x002f
            int r3 = r0.f3545k
            if (r3 != r4) goto L_0x002f
            androidx.recyclerview.widget.w0 r3 = r0.f3550q
            if (r3 == 0) goto L_0x002d
            goto L_0x002f
        L_0x002d:
            r3 = r6
            goto L_0x0030
        L_0x002f:
            r3 = r7
        L_0x0030:
            C0.c r8 = r0.f3547m
            androidx.recyclerview.widget.StaggeredGridLayoutManager r9 = r5.g
            r10 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r3 == 0) goto L_0x0202
            r5.a()
            androidx.recyclerview.widget.w0 r11 = r0.f3550q
            if (r11 == 0) goto L_0x00c2
            int r12 = r11.f3745f
            r13 = 0
            if (r12 <= 0) goto L_0x0088
            int r14 = r0.f3536a
            if (r12 != r14) goto L_0x007a
            r11 = r6
        L_0x0049:
            int r12 = r0.f3536a
            if (r11 >= r12) goto L_0x0088
            androidx.recyclerview.widget.x0[] r12 = r0.f3537b
            r12 = r12[r11]
            r12.b()
            androidx.recyclerview.widget.w0 r12 = r0.f3550q
            int[] r14 = r12.g
            r14 = r14[r11]
            if (r14 == r10) goto L_0x006f
            boolean r12 = r12.f3750q
            if (r12 == 0) goto L_0x0068
            androidx.recyclerview.widget.B r12 = r0.f3538c
            int r12 = r12.g()
        L_0x0066:
            int r14 = r14 + r12
            goto L_0x006f
        L_0x0068:
            androidx.recyclerview.widget.B r12 = r0.f3538c
            int r12 = r12.k()
            goto L_0x0066
        L_0x006f:
            androidx.recyclerview.widget.x0[] r12 = r0.f3537b
            r12 = r12[r11]
            r12.f3764b = r14
            r12.f3765c = r14
            int r11 = r11 + 1
            goto L_0x0049
        L_0x007a:
            r11.g = r13
            r11.f3745f = r6
            r11.f3746i = r6
            r11.f3747j = r13
            r11.f3748o = r13
            int r12 = r11.f3744d
            r11.f3743c = r12
        L_0x0088:
            androidx.recyclerview.widget.w0 r11 = r0.f3550q
            boolean r12 = r11.f3751r
            r0.f3549p = r12
            boolean r11 = r11.f3749p
            r0.assertNotInLayoutOrScroll(r13)
            androidx.recyclerview.widget.w0 r12 = r0.f3550q
            if (r12 == 0) goto L_0x009d
            boolean r13 = r12.f3749p
            if (r13 == r11) goto L_0x009d
            r12.f3749p = r11
        L_0x009d:
            r0.f3542h = r11
            r16.requestLayout()
            r16.A()
            androidx.recyclerview.widget.w0 r11 = r0.f3550q
            int r12 = r11.f3743c
            if (r12 == r4) goto L_0x00b2
            r0.f3545k = r12
            boolean r12 = r11.f3750q
        L_0x00af:
            r5.f3718c = r12
            goto L_0x00b5
        L_0x00b2:
            boolean r12 = r0.f3543i
            goto L_0x00af
        L_0x00b5:
            int r12 = r11.f3746i
            if (r12 <= r7) goto L_0x00c9
            int[] r12 = r11.f3747j
            r8.f122c = r12
            java.util.List r11 = r11.f3748o
            r8.f123d = r11
            goto L_0x00c9
        L_0x00c2:
            r16.A()
            boolean r11 = r0.f3543i
            r5.f3718c = r11
        L_0x00c9:
            boolean r11 = r2.g
            if (r11 != 0) goto L_0x01bf
            int r11 = r0.f3545k
            if (r11 != r4) goto L_0x00d3
            goto L_0x01bf
        L_0x00d3:
            if (r11 < 0) goto L_0x01bb
            int r12 = r18.b()
            if (r11 < r12) goto L_0x00dd
            goto L_0x01bb
        L_0x00dd:
            androidx.recyclerview.widget.w0 r11 = r0.f3550q
            if (r11 == 0) goto L_0x00f2
            int r12 = r11.f3743c
            if (r12 == r4) goto L_0x00f2
            int r11 = r11.f3745f
            if (r11 >= r7) goto L_0x00ea
            goto L_0x00f2
        L_0x00ea:
            r5.f3717b = r10
            int r11 = r0.f3545k
            r5.f3716a = r11
            goto L_0x0200
        L_0x00f2:
            int r11 = r0.f3545k
            android.view.View r11 = r0.findViewByPosition(r11)
            if (r11 == 0) goto L_0x017d
            boolean r12 = r0.f3543i
            if (r12 == 0) goto L_0x0103
            int r12 = r16.o()
            goto L_0x0107
        L_0x0103:
            int r12 = r16.n()
        L_0x0107:
            r5.f3716a = r12
            int r12 = r0.f3546l
            if (r12 == r10) goto L_0x0135
            boolean r12 = r5.f3718c
            if (r12 == 0) goto L_0x0125
            androidx.recyclerview.widget.B r12 = r0.f3538c
            int r12 = r12.g()
            int r13 = r0.f3546l
            int r12 = r12 - r13
            androidx.recyclerview.widget.B r13 = r0.f3538c
            int r11 = r13.b(r11)
        L_0x0120:
            int r12 = r12 - r11
        L_0x0121:
            r5.f3717b = r12
            goto L_0x0200
        L_0x0125:
            androidx.recyclerview.widget.B r12 = r0.f3538c
            int r12 = r12.k()
            int r13 = r0.f3546l
            int r12 = r12 + r13
            androidx.recyclerview.widget.B r13 = r0.f3538c
            int r11 = r13.e(r11)
            goto L_0x0120
        L_0x0135:
            androidx.recyclerview.widget.B r12 = r0.f3538c
            int r12 = r12.c(r11)
            androidx.recyclerview.widget.B r13 = r0.f3538c
            int r13 = r13.l()
            if (r12 <= r13) goto L_0x0158
            boolean r11 = r5.f3718c
            if (r11 == 0) goto L_0x014e
            androidx.recyclerview.widget.B r11 = r0.f3538c
            int r11 = r11.g()
            goto L_0x0154
        L_0x014e:
            androidx.recyclerview.widget.B r11 = r0.f3538c
            int r11 = r11.k()
        L_0x0154:
            r5.f3717b = r11
            goto L_0x0200
        L_0x0158:
            androidx.recyclerview.widget.B r12 = r0.f3538c
            int r12 = r12.e(r11)
            androidx.recyclerview.widget.B r13 = r0.f3538c
            int r13 = r13.k()
            int r12 = r12 - r13
            if (r12 >= 0) goto L_0x0169
            int r11 = -r12
            goto L_0x0154
        L_0x0169:
            androidx.recyclerview.widget.B r12 = r0.f3538c
            int r12 = r12.g()
            androidx.recyclerview.widget.B r13 = r0.f3538c
            int r11 = r13.b(r11)
            int r12 = r12 - r11
            if (r12 >= 0) goto L_0x0179
            goto L_0x0121
        L_0x0179:
            r5.f3717b = r10
            goto L_0x0200
        L_0x017d:
            int r11 = r0.f3545k
            r5.f3716a = r11
            int r12 = r0.f3546l
            if (r12 != r10) goto L_0x01a2
            int r11 = r0.d(r11)
            if (r11 != r7) goto L_0x018d
            r11 = r7
            goto L_0x018e
        L_0x018d:
            r11 = r6
        L_0x018e:
            r5.f3718c = r11
            if (r11 == 0) goto L_0x0199
            androidx.recyclerview.widget.B r11 = r9.f3538c
            int r11 = r11.g()
            goto L_0x019f
        L_0x0199:
            androidx.recyclerview.widget.B r11 = r9.f3538c
            int r11 = r11.k()
        L_0x019f:
            r5.f3717b = r11
            goto L_0x01b8
        L_0x01a2:
            boolean r11 = r5.f3718c
            if (r11 == 0) goto L_0x01b0
            androidx.recyclerview.widget.B r11 = r9.f3538c
            int r11 = r11.g()
            int r11 = r11 - r12
        L_0x01ad:
            r5.f3717b = r11
            goto L_0x01b8
        L_0x01b0:
            androidx.recyclerview.widget.B r11 = r9.f3538c
            int r11 = r11.k()
            int r11 = r11 + r12
            goto L_0x01ad
        L_0x01b8:
            r5.f3719d = r7
            goto L_0x0200
        L_0x01bb:
            r0.f3545k = r4
            r0.f3546l = r10
        L_0x01bf:
            boolean r11 = r0.f3548o
            if (r11 == 0) goto L_0x01e0
            int r11 = r18.b()
            int r12 = r16.getChildCount()
            int r12 = r12 - r7
        L_0x01cc:
            if (r12 < 0) goto L_0x01de
            android.view.View r13 = r0.getChildAt(r12)
            int r13 = r0.getPosition(r13)
            if (r13 < 0) goto L_0x01db
            if (r13 >= r11) goto L_0x01db
            goto L_0x01fc
        L_0x01db:
            int r12 = r12 + -1
            goto L_0x01cc
        L_0x01de:
            r13 = r6
            goto L_0x01fc
        L_0x01e0:
            int r11 = r18.b()
            int r12 = r16.getChildCount()
            r13 = r6
        L_0x01e9:
            if (r13 >= r12) goto L_0x01de
            android.view.View r14 = r0.getChildAt(r13)
            int r14 = r0.getPosition(r14)
            if (r14 < 0) goto L_0x01f9
            if (r14 >= r11) goto L_0x01f9
            r13 = r14
            goto L_0x01fc
        L_0x01f9:
            int r13 = r13 + 1
            goto L_0x01e9
        L_0x01fc:
            r5.f3716a = r13
            r5.f3717b = r10
        L_0x0200:
            r5.f3720e = r7
        L_0x0202:
            androidx.recyclerview.widget.w0 r11 = r0.f3550q
            if (r11 != 0) goto L_0x021d
            int r11 = r0.f3545k
            if (r11 != r4) goto L_0x021d
            boolean r11 = r5.f3718c
            boolean r12 = r0.f3548o
            if (r11 != r12) goto L_0x0218
            boolean r11 = r16.isLayoutRTL()
            boolean r12 = r0.f3549p
            if (r11 == r12) goto L_0x021d
        L_0x0218:
            r8.e()
            r5.f3719d = r7
        L_0x021d:
            int r8 = r16.getChildCount()
            if (r8 <= 0) goto L_0x02c8
            androidx.recyclerview.widget.w0 r8 = r0.f3550q
            if (r8 == 0) goto L_0x022b
            int r8 = r8.f3745f
            if (r8 >= r7) goto L_0x02c8
        L_0x022b:
            boolean r8 = r5.f3719d
            if (r8 == 0) goto L_0x024a
            r3 = r6
        L_0x0230:
            int r8 = r0.f3536a
            if (r3 >= r8) goto L_0x02c8
            androidx.recyclerview.widget.x0[] r8 = r0.f3537b
            r8 = r8[r3]
            r8.b()
            int r8 = r5.f3717b
            if (r8 == r10) goto L_0x0247
            androidx.recyclerview.widget.x0[] r9 = r0.f3537b
            r9 = r9[r3]
            r9.f3764b = r8
            r9.f3765c = r8
        L_0x0247:
            int r3 = r3 + 1
            goto L_0x0230
        L_0x024a:
            if (r3 != 0) goto L_0x0268
            int[] r3 = r5.f3721f
            if (r3 != 0) goto L_0x0251
            goto L_0x0268
        L_0x0251:
            r3 = r6
        L_0x0252:
            int r8 = r0.f3536a
            if (r3 >= r8) goto L_0x02c8
            androidx.recyclerview.widget.x0[] r8 = r0.f3537b
            r8 = r8[r3]
            r8.b()
            int[] r9 = r5.f3721f
            r9 = r9[r3]
            r8.f3764b = r9
            r8.f3765c = r9
            int r3 = r3 + 1
            goto L_0x0252
        L_0x0268:
            r3 = r6
        L_0x0269:
            int r8 = r0.f3536a
            if (r3 >= r8) goto L_0x02a7
            androidx.recyclerview.widget.x0[] r8 = r0.f3537b
            r8 = r8[r3]
            boolean r11 = r0.f3543i
            int r12 = r5.f3717b
            if (r11 == 0) goto L_0x027c
            int r13 = r8.f(r10)
            goto L_0x0280
        L_0x027c:
            int r13 = r8.h(r10)
        L_0x0280:
            r8.b()
            if (r13 != r10) goto L_0x0286
            goto L_0x02a4
        L_0x0286:
            androidx.recyclerview.widget.StaggeredGridLayoutManager r14 = r8.f3768f
            if (r11 == 0) goto L_0x0292
            androidx.recyclerview.widget.B r15 = r14.f3538c
            int r15 = r15.g()
            if (r13 < r15) goto L_0x02a4
        L_0x0292:
            if (r11 != 0) goto L_0x029d
            androidx.recyclerview.widget.B r11 = r14.f3538c
            int r11 = r11.k()
            if (r13 <= r11) goto L_0x029d
            goto L_0x02a4
        L_0x029d:
            if (r12 == r10) goto L_0x02a0
            int r13 = r13 + r12
        L_0x02a0:
            r8.f3765c = r13
            r8.f3764b = r13
        L_0x02a4:
            int r3 = r3 + 1
            goto L_0x0269
        L_0x02a7:
            androidx.recyclerview.widget.x0[] r3 = r0.f3537b
            int r8 = r3.length
            int[] r11 = r5.f3721f
            if (r11 == 0) goto L_0x02b1
            int r11 = r11.length
            if (r11 >= r8) goto L_0x02b8
        L_0x02b1:
            androidx.recyclerview.widget.x0[] r9 = r9.f3537b
            int r9 = r9.length
            int[] r9 = new int[r9]
            r5.f3721f = r9
        L_0x02b8:
            r9 = r6
        L_0x02b9:
            if (r9 >= r8) goto L_0x02c8
            int[] r11 = r5.f3721f
            r12 = r3[r9]
            int r12 = r12.h(r10)
            r11[r9] = r12
            int r9 = r9 + 1
            goto L_0x02b9
        L_0x02c8:
            r16.detachAndScrapAttachedViews(r17)
            androidx.recyclerview.widget.u r3 = r0.g
            r3.f3722a = r6
            androidx.recyclerview.widget.B r8 = r0.f3539d
            int r8 = r8.l()
            int r9 = r0.f3536a
            int r9 = r8 / r9
            r0.f3541f = r9
            androidx.recyclerview.widget.B r9 = r0.f3539d
            int r9 = r9.i()
            android.view.View.MeasureSpec.makeMeasureSpec(r8, r9)
            int r8 = r5.f3716a
            r0.C(r8, r2)
            boolean r8 = r5.f3718c
            if (r8 == 0) goto L_0x0301
            r0.B(r4)
            r0.i(r1, r3, r2)
            r0.B(r7)
        L_0x02f6:
            int r4 = r5.f3716a
            int r8 = r3.f3725d
            int r4 = r4 + r8
            r3.f3724c = r4
            r0.i(r1, r3, r2)
            goto L_0x030b
        L_0x0301:
            r0.B(r7)
            r0.i(r1, r3, r2)
            r0.B(r4)
            goto L_0x02f6
        L_0x030b:
            androidx.recyclerview.widget.B r3 = r0.f3539d
            int r3 = r3.i()
            r4 = 1073741824(0x40000000, float:2.0)
            if (r3 != r4) goto L_0x0317
            goto L_0x03af
        L_0x0317:
            int r3 = r16.getChildCount()
            r4 = 0
            r8 = r6
        L_0x031d:
            if (r8 >= r3) goto L_0x033f
            android.view.View r9 = r0.getChildAt(r8)
            androidx.recyclerview.widget.B r11 = r0.f3539d
            int r11 = r11.c(r9)
            float r11 = (float) r11
            int r12 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r12 >= 0) goto L_0x032f
            goto L_0x033c
        L_0x032f:
            android.view.ViewGroup$LayoutParams r9 = r9.getLayoutParams()
            androidx.recyclerview.widget.u0 r9 = (androidx.recyclerview.widget.u0) r9
            r9.getClass()
            float r4 = java.lang.Math.max(r4, r11)
        L_0x033c:
            int r8 = r8 + 1
            goto L_0x031d
        L_0x033f:
            int r8 = r0.f3541f
            int r9 = r0.f3536a
            float r9 = (float) r9
            float r4 = r4 * r9
            int r4 = java.lang.Math.round(r4)
            androidx.recyclerview.widget.B r9 = r0.f3539d
            int r9 = r9.i()
            if (r9 != r10) goto L_0x035b
            androidx.recyclerview.widget.B r9 = r0.f3539d
            int r9 = r9.l()
            int r4 = java.lang.Math.min(r4, r9)
        L_0x035b:
            int r9 = r0.f3536a
            int r9 = r4 / r9
            r0.f3541f = r9
            androidx.recyclerview.widget.B r9 = r0.f3539d
            int r9 = r9.i()
            android.view.View.MeasureSpec.makeMeasureSpec(r4, r9)
            int r4 = r0.f3541f
            if (r4 != r8) goto L_0x036f
            goto L_0x03af
        L_0x036f:
            r4 = r6
        L_0x0370:
            if (r4 >= r3) goto L_0x03af
            android.view.View r9 = r0.getChildAt(r4)
            android.view.ViewGroup$LayoutParams r10 = r9.getLayoutParams()
            androidx.recyclerview.widget.u0 r10 = (androidx.recyclerview.widget.u0) r10
            r10.getClass()
            boolean r11 = r16.isLayoutRTL()
            if (r11 == 0) goto L_0x039b
            int r11 = r0.f3540e
            if (r11 != r7) goto L_0x039b
            int r11 = r0.f3536a
            int r11 = r11 - r7
            androidx.recyclerview.widget.x0 r10 = r10.f3730e
            int r10 = r10.f3767e
            int r11 = r11 - r10
            int r10 = -r11
            int r11 = r0.f3541f
            int r11 = r11 * r10
            int r10 = r10 * r8
            int r11 = r11 - r10
        L_0x0397:
            r9.offsetLeftAndRight(r11)
            goto L_0x03ac
        L_0x039b:
            androidx.recyclerview.widget.x0 r10 = r10.f3730e
            int r10 = r10.f3767e
            int r11 = r0.f3541f
            int r11 = r11 * r10
            int r10 = r10 * r8
            int r12 = r0.f3540e
            int r11 = r11 - r10
            if (r12 != r7) goto L_0x03a9
            goto L_0x0397
        L_0x03a9:
            r9.offsetTopAndBottom(r11)
        L_0x03ac:
            int r4 = r4 + 1
            goto L_0x0370
        L_0x03af:
            int r3 = r16.getChildCount()
            if (r3 <= 0) goto L_0x03c6
            boolean r3 = r0.f3543i
            if (r3 == 0) goto L_0x03c0
            r0.l(r1, r2, r7)
            r0.m(r1, r2, r6)
            goto L_0x03c6
        L_0x03c0:
            r0.m(r1, r2, r7)
            r0.l(r1, r2, r6)
        L_0x03c6:
            if (r19 == 0) goto L_0x03e8
            boolean r3 = r2.g
            if (r3 != 0) goto L_0x03e8
            int r3 = r0.n
            if (r3 == 0) goto L_0x03e8
            int r3 = r16.getChildCount()
            if (r3 <= 0) goto L_0x03e8
            android.view.View r3 = r16.s()
            if (r3 == 0) goto L_0x03e8
            androidx.recyclerview.widget.l r3 = r0.f3555v
            r0.removeCallbacks(r3)
            boolean r3 = r16.e()
            if (r3 == 0) goto L_0x03e8
            goto L_0x03e9
        L_0x03e8:
            r7 = r6
        L_0x03e9:
            boolean r3 = r2.g
            if (r3 == 0) goto L_0x03f0
            r5.a()
        L_0x03f0:
            boolean r3 = r5.f3718c
            r0.f3548o = r3
            boolean r3 = r16.isLayoutRTL()
            r0.f3549p = r3
            if (r7 == 0) goto L_0x0402
            r5.a()
            r0.u(r1, r2, r6)
        L_0x0402:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.StaggeredGridLayoutManager.u(androidx.recyclerview.widget.d0, androidx.recyclerview.widget.k0, boolean):void");
    }

    public final boolean v(int i2) {
        if (this.f3540e == 0) {
            return (i2 == -1) != this.f3543i;
        }
        return ((i2 == -1) == this.f3543i) == isLayoutRTL();
    }

    public final void w(int i2, k0 k0Var) {
        int i3;
        int i4;
        if (i2 > 0) {
            i4 = o();
            i3 = 1;
        } else {
            i4 = n();
            i3 = -1;
        }
        C0255u uVar = this.g;
        uVar.f3722a = true;
        C(i4, k0Var);
        B(i3);
        uVar.f3724c = i4 + uVar.f3725d;
        uVar.f3723b = Math.abs(i2);
    }

    public final void x(C0239d0 d0Var, C0255u uVar) {
        int i2;
        int i3;
        if (uVar.f3722a && !uVar.f3729i) {
            if (uVar.f3723b != 0) {
                int i4 = 1;
                if (uVar.f3726e == -1) {
                    int i5 = uVar.f3727f;
                    int h2 = this.f3537b[0].h(i5);
                    while (i4 < this.f3536a) {
                        int h3 = this.f3537b[i4].h(i5);
                        if (h3 > h2) {
                            h2 = h3;
                        }
                        i4++;
                    }
                    int i6 = i5 - h2;
                    if (i6 < 0) {
                        i3 = uVar.g;
                    } else {
                        i3 = uVar.g - Math.min(i6, uVar.f3723b);
                    }
                    y(d0Var, i3);
                    return;
                }
                int i7 = uVar.g;
                int f2 = this.f3537b[0].f(i7);
                while (i4 < this.f3536a) {
                    int f3 = this.f3537b[i4].f(i7);
                    if (f3 < f2) {
                        f2 = f3;
                    }
                    i4++;
                }
                int i8 = f2 - uVar.g;
                if (i8 < 0) {
                    i2 = uVar.f3727f;
                } else {
                    i2 = Math.min(i8, uVar.f3723b) + uVar.f3727f;
                }
                z(d0Var, i2);
            } else if (uVar.f3726e == -1) {
                y(d0Var, uVar.g);
            } else {
                z(d0Var, uVar.f3727f);
            }
        }
    }

    public final void y(C0239d0 d0Var, int i2) {
        int childCount = getChildCount() - 1;
        while (childCount >= 0) {
            View childAt = getChildAt(childCount);
            if (this.f3538c.e(childAt) >= i2 && this.f3538c.o(childAt) >= i2) {
                u0 u0Var = (u0) childAt.getLayoutParams();
                u0Var.getClass();
                if (u0Var.f3730e.f3763a.size() != 1) {
                    x0 x0Var = u0Var.f3730e;
                    ArrayList arrayList = x0Var.f3763a;
                    int size = arrayList.size();
                    View view = (View) arrayList.remove(size - 1);
                    u0 u0Var2 = (u0) view.getLayoutParams();
                    u0Var2.f3730e = null;
                    if (u0Var2.f3560a.isRemoved() || u0Var2.f3560a.isUpdated()) {
                        x0Var.f3766d -= x0Var.f3768f.f3538c.c(view);
                    }
                    if (size == 1) {
                        x0Var.f3764b = Integer.MIN_VALUE;
                    }
                    x0Var.f3765c = Integer.MIN_VALUE;
                    removeAndRecycleView(childAt, d0Var);
                    childCount--;
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }

    public final void z(C0239d0 d0Var, int i2) {
        while (getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (this.f3538c.b(childAt) <= i2 && this.f3538c.n(childAt) <= i2) {
                u0 u0Var = (u0) childAt.getLayoutParams();
                u0Var.getClass();
                if (u0Var.f3730e.f3763a.size() != 1) {
                    x0 x0Var = u0Var.f3730e;
                    ArrayList arrayList = x0Var.f3763a;
                    View view = (View) arrayList.remove(0);
                    u0 u0Var2 = (u0) view.getLayoutParams();
                    u0Var2.f3730e = null;
                    if (arrayList.size() == 0) {
                        x0Var.f3765c = Integer.MIN_VALUE;
                    }
                    if (u0Var2.f3560a.isRemoved() || u0Var2.f3560a.isUpdated()) {
                        x0Var.f3766d -= x0Var.f3768f.f3538c.c(view);
                    }
                    x0Var.f3764b = Integer.MIN_VALUE;
                    removeAndRecycleView(childAt, d0Var);
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }

    public final W generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new W((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new W(layoutParams);
    }
}
