package androidx.recyclerview.widget;

import A.a;
import C0.s;
import K.f;
import K.k;
import K.l;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import com.google.common.primitives.Ints;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class GridLayoutManager extends LinearLayoutManager {

    /* renamed from: l  reason: collision with root package name */
    public static final Set f3515l = Collections.unmodifiableSet(new HashSet(Arrays.asList(new Integer[]{17, 66, 33, 130})));

    /* renamed from: a  reason: collision with root package name */
    public boolean f3516a = false;

    /* renamed from: b  reason: collision with root package name */
    public int f3517b = -1;

    /* renamed from: c  reason: collision with root package name */
    public int[] f3518c;

    /* renamed from: d  reason: collision with root package name */
    public View[] f3519d;

    /* renamed from: e  reason: collision with root package name */
    public final SparseIntArray f3520e = new SparseIntArray();

    /* renamed from: f  reason: collision with root package name */
    public final SparseIntArray f3521f = new SparseIntArray();
    public final s g = new s(4);

    /* renamed from: h  reason: collision with root package name */
    public final Rect f3522h = new Rect();

    /* renamed from: i  reason: collision with root package name */
    public int f3523i = -1;

    /* renamed from: j  reason: collision with root package name */
    public int f3524j = -1;

    /* renamed from: k  reason: collision with root package name */
    public int f3525k = -1;

    public GridLayoutManager(int i2) {
        super(1, false);
        A(i2);
    }

    public final void A(int i2) {
        if (i2 != this.f3517b) {
            this.f3516a = true;
            if (i2 >= 1) {
                this.f3517b = i2;
                this.g.E();
                requestLayout();
                return;
            }
            throw new IllegalArgumentException(a.n(i2, "Span count should be at least 1. Provided "));
        }
    }

    public final void B() {
        int height;
        int paddingTop;
        if (getOrientation() == 1) {
            height = getWidth() - getPaddingRight();
            paddingTop = getPaddingLeft();
        } else {
            height = getHeight() - getPaddingBottom();
            paddingTop = getPaddingTop();
        }
        p(height - paddingTop);
    }

    public final boolean checkLayoutParams(W w2) {
        return w2 instanceof C0254t;
    }

    public final void collectPrefetchPositionsForLayoutState(k0 k0Var, C0258x xVar, T t2) {
        int i2 = this.f3517b;
        for (int i3 = 0; i3 < this.f3517b && (r3 = xVar.f3755d) >= 0 && r3 < k0Var.b() && i2 > 0; i3++) {
            ((C0252q) t2).a(xVar.f3755d, Math.max(0, xVar.g));
            this.g.getClass();
            i2--;
            xVar.f3755d += xVar.f3756e;
        }
    }

    public final int computeHorizontalScrollOffset(k0 k0Var) {
        return super.computeHorizontalScrollOffset(k0Var);
    }

    public final int computeHorizontalScrollRange(k0 k0Var) {
        return super.computeHorizontalScrollRange(k0Var);
    }

    public final int computeVerticalScrollOffset(k0 k0Var) {
        return super.computeVerticalScrollOffset(k0Var);
    }

    public final int computeVerticalScrollRange(k0 k0Var) {
        return super.computeVerticalScrollRange(k0Var);
    }

    public final View findReferenceChild(C0239d0 d0Var, k0 k0Var, boolean z2, boolean z3) {
        int i2;
        int i3;
        int childCount = getChildCount();
        int i4 = 1;
        if (z3) {
            i3 = getChildCount() - 1;
            i2 = -1;
            i4 = -1;
        } else {
            i2 = childCount;
            i3 = 0;
        }
        int b3 = k0Var.b();
        ensureLayoutState();
        int k2 = this.mOrientationHelper.k();
        int g2 = this.mOrientationHelper.g();
        View view = null;
        View view2 = null;
        while (i3 != i2) {
            View childAt = getChildAt(i3);
            int position = getPosition(childAt);
            if (position >= 0 && position < b3 && x(position, d0Var, k0Var) == 0) {
                if (((W) childAt.getLayoutParams()).f3560a.isRemoved()) {
                    if (view2 == null) {
                        view2 = childAt;
                    }
                } else if (this.mOrientationHelper.e(childAt) < g2 && this.mOrientationHelper.b(childAt) >= k2) {
                    return childAt;
                } else {
                    if (view == null) {
                        view = childAt;
                    }
                }
            }
            i3 += i4;
        }
        if (view != null) {
            return view;
        }
        return view2;
    }

    public final W generateDefaultLayoutParams() {
        return this.mOrientation == 0 ? new C0254t(-2, -1) : new C0254t(-1, -2);
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [androidx.recyclerview.widget.W, androidx.recyclerview.widget.t] */
    public final W generateLayoutParams(Context context, AttributeSet attributeSet) {
        ? w2 = new W(context, attributeSet);
        w2.f3714e = -1;
        w2.f3715f = 0;
        return w2;
    }

    public final int getColumnCountForAccessibility(C0239d0 d0Var, k0 k0Var) {
        if (this.mOrientation == 1) {
            return Math.min(this.f3517b, getItemCount());
        }
        if (k0Var.b() < 1) {
            return 0;
        }
        return w(k0Var.b() - 1, d0Var, k0Var) + 1;
    }

    public final int getRowCountForAccessibility(C0239d0 d0Var, k0 k0Var) {
        if (this.mOrientation == 0) {
            return Math.min(this.f3517b, getItemCount());
        }
        if (k0Var.b() < 1) {
            return 0;
        }
        return w(k0Var.b() - 1, d0Var, k0Var) + 1;
    }

    public final void layoutChunk(C0239d0 d0Var, k0 k0Var, C0258x xVar, C0257w wVar) {
        boolean z2;
        int i2;
        boolean z3;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        boolean z4;
        View b3;
        C0239d0 d0Var2 = d0Var;
        k0 k0Var2 = k0Var;
        C0258x xVar2 = xVar;
        C0257w wVar2 = wVar;
        int j2 = this.mOrientationHelper.j();
        if (j2 != 1073741824) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (getChildCount() > 0) {
            i2 = this.f3518c[this.f3517b];
        } else {
            i2 = 0;
        }
        if (z2) {
            B();
        }
        if (xVar2.f3756e == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        int i16 = this.f3517b;
        if (!z3) {
            i16 = x(xVar2.f3755d, d0Var2, k0Var2) + y(xVar2.f3755d, d0Var2, k0Var2);
        }
        int i17 = 0;
        while (i17 < this.f3517b && (r14 = xVar2.f3755d) >= 0 && r14 < k0Var.b() && i16 > 0) {
            int i18 = xVar2.f3755d;
            int y2 = y(i18, d0Var2, k0Var2);
            if (y2 <= this.f3517b) {
                i16 -= y2;
                if (i16 < 0 || (b3 = xVar2.b(d0Var2)) == null) {
                    break;
                }
                this.f3519d[i17] = b3;
                i17++;
            } else {
                StringBuilder sb = new StringBuilder("Item at position ");
                sb.append(i18);
                sb.append(" requires ");
                sb.append(y2);
                sb.append(" spans but GridLayoutManager has only ");
                throw new IllegalArgumentException(com.google.common.math.a.i(sb, this.f3517b, " spans."));
            }
        }
        if (i17 == 0) {
            wVar2.f3740b = true;
            return;
        }
        if (z3) {
            i3 = 1;
            i4 = i17;
            i5 = 0;
        } else {
            i5 = i17 - 1;
            i4 = -1;
            i3 = -1;
        }
        int i19 = 0;
        while (i5 != i4) {
            View view = this.f3519d[i5];
            C0254t tVar = (C0254t) view.getLayoutParams();
            int y3 = y(getPosition(view), d0Var2, k0Var2);
            tVar.f3715f = y3;
            tVar.f3714e = i19;
            i19 += y3;
            i5 += i3;
        }
        float f2 = 0.0f;
        int i20 = 0;
        for (int i21 = 0; i21 < i17; i21++) {
            View view2 = this.f3519d[i21];
            if (xVar2.f3761k != null) {
                z4 = false;
                if (z3) {
                    addDisappearingView(view2);
                } else {
                    addDisappearingView(view2, 0);
                }
            } else if (z3) {
                addView(view2);
                z4 = false;
            } else {
                z4 = false;
                addView(view2, 0);
            }
            calculateItemDecorationsForChild(view2, this.f3522h);
            z(view2, j2, z4);
            int c3 = this.mOrientationHelper.c(view2);
            if (c3 > i20) {
                i20 = c3;
            }
            float d2 = (((float) this.mOrientationHelper.d(view2)) * 1.0f) / ((float) ((C0254t) view2.getLayoutParams()).f3715f);
            if (d2 > f2) {
                f2 = d2;
            }
        }
        if (z2) {
            p(Math.max(Math.round(f2 * ((float) this.f3517b)), i2));
            i20 = 0;
            for (int i22 = 0; i22 < i17; i22++) {
                View view3 = this.f3519d[i22];
                z(view3, Ints.MAX_POWER_OF_TWO, true);
                int c4 = this.mOrientationHelper.c(view3);
                if (c4 > i20) {
                    i20 = c4;
                }
            }
        }
        for (int i23 = 0; i23 < i17; i23++) {
            View view4 = this.f3519d[i23];
            if (this.mOrientationHelper.c(view4) != i20) {
                C0254t tVar2 = (C0254t) view4.getLayoutParams();
                Rect rect = tVar2.f3561b;
                int i24 = rect.top + rect.bottom + tVar2.topMargin + tVar2.bottomMargin;
                int i25 = rect.left + rect.right + tVar2.leftMargin + tVar2.rightMargin;
                int v2 = v(tVar2.f3714e, tVar2.f3715f);
                if (this.mOrientation == 1) {
                    i15 = V.getChildMeasureSpec(v2, Ints.MAX_POWER_OF_TWO, i25, tVar2.width, false);
                    i14 = View.MeasureSpec.makeMeasureSpec(i20 - i24, Ints.MAX_POWER_OF_TWO);
                } else {
                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i20 - i25, Ints.MAX_POWER_OF_TWO);
                    i14 = V.getChildMeasureSpec(v2, Ints.MAX_POWER_OF_TWO, i24, tVar2.height, false);
                    i15 = makeMeasureSpec;
                }
                if (shouldReMeasureChild(view4, i15, i14, (W) view4.getLayoutParams())) {
                    view4.measure(i15, i14);
                }
            }
        }
        int i26 = 0;
        wVar2.f3739a = i20;
        if (this.mOrientation == 1) {
            int i27 = xVar2.f3757f;
            i6 = xVar2.f3753b;
            if (i27 == -1) {
                i7 = i6 - i20;
                i9 = 0;
                i8 = 0;
            } else {
                i7 = i6;
                i8 = 0;
                i6 += i20;
                i9 = 0;
            }
        } else {
            int i28 = xVar2.f3757f;
            int i29 = xVar2.f3753b;
            if (i28 == -1) {
                i9 = i29 - i20;
                i8 = i29;
            } else {
                i8 = i29 + i20;
                i9 = i29;
            }
            i7 = 0;
            i6 = 0;
        }
        while (i26 < i17) {
            View view5 = this.f3519d[i26];
            C0254t tVar3 = (C0254t) view5.getLayoutParams();
            if (this.mOrientation != 1) {
                int paddingTop = getPaddingTop() + this.f3518c[tVar3.f3714e];
                i13 = i9;
                i12 = i8;
                i11 = paddingTop;
                i10 = this.mOrientationHelper.d(view5) + paddingTop;
            } else if (isLayoutRTL()) {
                int paddingLeft = getPaddingLeft() + this.f3518c[this.f3517b - tVar3.f3714e];
                i12 = paddingLeft;
                i11 = i7;
                i10 = i6;
                i13 = paddingLeft - this.mOrientationHelper.d(view5);
            } else {
                int paddingLeft2 = getPaddingLeft() + this.f3518c[tVar3.f3714e];
                i12 = this.mOrientationHelper.d(view5) + paddingLeft2;
                i11 = i7;
                i10 = i6;
                i13 = paddingLeft2;
            }
            layoutDecoratedWithMargins(view5, i13, i11, i12, i10);
            if (tVar3.f3560a.isRemoved() || tVar3.f3560a.isUpdated()) {
                wVar2.f3741c = true;
            }
            wVar2.f3742d |= view5.hasFocusable();
            i26++;
            i9 = i13;
            i8 = i12;
            i7 = i11;
            i6 = i10;
        }
        Arrays.fill(this.f3519d, (Object) null);
    }

    public final void onAnchorReady(C0239d0 d0Var, k0 k0Var, C0256v vVar, int i2) {
        boolean z2;
        super.onAnchorReady(d0Var, k0Var, vVar, i2);
        B();
        if (k0Var.b() > 0 && !k0Var.g) {
            if (i2 == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            int x2 = x(vVar.f3732b, d0Var, k0Var);
            if (z2) {
                while (x2 > 0) {
                    int i3 = vVar.f3732b;
                    if (i3 <= 0) {
                        break;
                    }
                    int i4 = i3 - 1;
                    vVar.f3732b = i4;
                    x2 = x(i4, d0Var, k0Var);
                }
            } else {
                int b3 = k0Var.b() - 1;
                int i5 = vVar.f3732b;
                while (i5 < b3) {
                    int i6 = i5 + 1;
                    int x3 = x(i6, d0Var, k0Var);
                    if (x3 <= x2) {
                        break;
                    }
                    i5 = i6;
                    x2 = x3;
                }
                vVar.f3732b = i5;
            }
        }
        q();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:52:0x00d1, code lost:
        if (r13 == (r2 > r15)) goto L_0x00ac;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x00f1, code lost:
        if (r13 == r10) goto L_0x00f3;
     */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x00f9  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x010f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.view.View onFocusSearchFailed(android.view.View r24, int r25, androidx.recyclerview.widget.C0239d0 r26, androidx.recyclerview.widget.k0 r27) {
        /*
            r23 = this;
            r0 = r23
            r1 = r26
            r2 = r27
            android.view.View r3 = r23.findContainingItemView(r24)
            r4 = 0
            if (r3 != 0) goto L_0x000e
            return r4
        L_0x000e:
            android.view.ViewGroup$LayoutParams r5 = r3.getLayoutParams()
            androidx.recyclerview.widget.t r5 = (androidx.recyclerview.widget.C0254t) r5
            int r6 = r5.f3714e
            int r5 = r5.f3715f
            int r5 = r5 + r6
            android.view.View r7 = super.onFocusSearchFailed(r24, r25, r26, r27)
            if (r7 != 0) goto L_0x0020
            return r4
        L_0x0020:
            r7 = r25
            int r7 = r0.convertFocusDirectionToLayoutDirection(r7)
            r9 = 1
            if (r7 != r9) goto L_0x002b
            r7 = r9
            goto L_0x002c
        L_0x002b:
            r7 = 0
        L_0x002c:
            boolean r10 = r0.mShouldReverseLayout
            r11 = -1
            if (r7 == r10) goto L_0x0039
            int r7 = r23.getChildCount()
            int r7 = r7 - r9
            r10 = r11
            r12 = r10
            goto L_0x0040
        L_0x0039:
            int r7 = r23.getChildCount()
            r10 = r7
            r12 = r9
            r7 = 0
        L_0x0040:
            int r13 = r0.mOrientation
            if (r13 != r9) goto L_0x004c
            boolean r13 = r23.isLayoutRTL()
            if (r13 == 0) goto L_0x004c
            r13 = r9
            goto L_0x004d
        L_0x004c:
            r13 = 0
        L_0x004d:
            int r14 = r0.w(r7, r1, r2)
            r15 = r11
            r16 = r15
            r8 = 0
            r17 = 0
            r11 = r7
            r7 = r4
        L_0x0059:
            if (r11 == r10) goto L_0x0065
            int r9 = r0.w(r11, r1, r2)
            android.view.View r1 = r0.getChildAt(r11)
            if (r1 != r3) goto L_0x0069
        L_0x0065:
            r21 = r7
            goto L_0x0137
        L_0x0069:
            boolean r18 = r1.hasFocusable()
            if (r18 == 0) goto L_0x0082
            if (r9 == r14) goto L_0x0082
            if (r4 == 0) goto L_0x0074
            goto L_0x0065
        L_0x0074:
            r18 = r3
            r21 = r7
        L_0x0078:
            r19 = r8
            r20 = r10
        L_0x007c:
            r7 = r16
            r8 = r17
            goto L_0x0123
        L_0x0082:
            android.view.ViewGroup$LayoutParams r9 = r1.getLayoutParams()
            androidx.recyclerview.widget.t r9 = (androidx.recyclerview.widget.C0254t) r9
            int r2 = r9.f3714e
            r18 = r3
            int r3 = r9.f3715f
            int r3 = r3 + r2
            boolean r19 = r1.hasFocusable()
            if (r19 == 0) goto L_0x009a
            if (r2 != r6) goto L_0x009a
            if (r3 != r5) goto L_0x009a
            return r1
        L_0x009a:
            boolean r19 = r1.hasFocusable()
            if (r19 == 0) goto L_0x00a2
            if (r4 == 0) goto L_0x00aa
        L_0x00a2:
            boolean r19 = r1.hasFocusable()
            if (r19 != 0) goto L_0x00b5
            if (r7 != 0) goto L_0x00b5
        L_0x00aa:
            r21 = r7
        L_0x00ac:
            r19 = r8
            r20 = r10
            r7 = r16
            r8 = r17
            goto L_0x00f3
        L_0x00b5:
            int r19 = java.lang.Math.max(r2, r6)
            int r20 = java.lang.Math.min(r3, r5)
            r21 = r7
            int r7 = r20 - r19
            boolean r19 = r1.hasFocusable()
            if (r19 == 0) goto L_0x00d4
            if (r7 <= r8) goto L_0x00ca
        L_0x00c9:
            goto L_0x00ac
        L_0x00ca:
            if (r7 != r8) goto L_0x0078
            if (r2 <= r15) goto L_0x00d0
            r7 = 1
            goto L_0x00d1
        L_0x00d0:
            r7 = 0
        L_0x00d1:
            if (r13 != r7) goto L_0x0078
            goto L_0x00c9
        L_0x00d4:
            if (r4 != 0) goto L_0x0078
            r19 = r8
            r20 = r10
            r8 = 0
            r10 = 1
            boolean r22 = r0.isViewPartiallyVisible(r1, r8, r10)
            if (r22 == 0) goto L_0x007c
            r8 = r17
            if (r7 <= r8) goto L_0x00e9
            r7 = r16
            goto L_0x00f3
        L_0x00e9:
            if (r7 != r8) goto L_0x0121
            r7 = r16
            if (r2 <= r7) goto L_0x00f0
            goto L_0x00f1
        L_0x00f0:
            r10 = 0
        L_0x00f1:
            if (r13 != r10) goto L_0x0123
        L_0x00f3:
            boolean r10 = r1.hasFocusable()
            if (r10 == 0) goto L_0x010f
            int r4 = r9.f3714e
            int r3 = java.lang.Math.min(r3, r5)
            int r2 = java.lang.Math.max(r2, r6)
            int r2 = r3 - r2
            r15 = r4
            r16 = r7
            r17 = r8
            r7 = r21
            r4 = r1
            r8 = r2
            goto L_0x012b
        L_0x010f:
            int r7 = r9.f3714e
            int r3 = java.lang.Math.min(r3, r5)
            int r2 = java.lang.Math.max(r2, r6)
            int r17 = r3 - r2
            r16 = r7
            r8 = r19
            r7 = r1
            goto L_0x012b
        L_0x0121:
            r7 = r16
        L_0x0123:
            r16 = r7
            r17 = r8
            r8 = r19
            r7 = r21
        L_0x012b:
            int r11 = r11 + r12
            r1 = r26
            r2 = r27
            r3 = r18
            r10 = r20
            r9 = 1
            goto L_0x0059
        L_0x0137:
            if (r4 == 0) goto L_0x013a
            goto L_0x013c
        L_0x013a:
            r4 = r21
        L_0x013c:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.onFocusSearchFailed(android.view.View, int, androidx.recyclerview.widget.d0, androidx.recyclerview.widget.k0):android.view.View");
    }

    public final void onInitializeAccessibilityNodeInfo(C0239d0 d0Var, k0 k0Var, l lVar) {
        super.onInitializeAccessibilityNodeInfo(d0Var, k0Var, lVar);
        lVar.i(GridView.class.getName());
        H h2 = this.mRecyclerView.mAdapter;
        if (h2 != null && h2.getItemCount() > 1) {
            lVar.b(f.f1678o);
        }
    }

    public final void onInitializeAccessibilityNodeInfoForItem(C0239d0 d0Var, k0 k0Var, View view, l lVar) {
        int i2;
        int i3;
        boolean z2;
        int i4;
        boolean z3;
        int i5;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof C0254t)) {
            super.onInitializeAccessibilityNodeInfoForItem(view, lVar);
            return;
        }
        C0254t tVar = (C0254t) layoutParams;
        int w2 = w(tVar.f3560a.getLayoutPosition(), d0Var, k0Var);
        if (this.mOrientation == 0) {
            i5 = tVar.f3714e;
            i4 = tVar.f3715f;
            z2 = false;
            i3 = 1;
            z3 = false;
            i2 = w2;
        } else {
            i2 = tVar.f3714e;
            i3 = tVar.f3715f;
            z2 = false;
            i4 = 1;
            z3 = false;
            i5 = w2;
        }
        lVar.j(k.a(i5, i4, i2, i3, z3, z2));
    }

    public final void onItemsAdded(RecyclerView recyclerView, int i2, int i3) {
        s sVar = this.g;
        sVar.E();
        ((SparseIntArray) sVar.f190b).clear();
    }

    public final void onItemsChanged(RecyclerView recyclerView) {
        s sVar = this.g;
        sVar.E();
        ((SparseIntArray) sVar.f190b).clear();
    }

    public final void onItemsMoved(RecyclerView recyclerView, int i2, int i3, int i4) {
        s sVar = this.g;
        sVar.E();
        ((SparseIntArray) sVar.f190b).clear();
    }

    public final void onItemsRemoved(RecyclerView recyclerView, int i2, int i3) {
        s sVar = this.g;
        sVar.E();
        ((SparseIntArray) sVar.f190b).clear();
    }

    public final void onItemsUpdated(RecyclerView recyclerView, int i2, int i3, Object obj) {
        s sVar = this.g;
        sVar.E();
        ((SparseIntArray) sVar.f190b).clear();
    }

    public final void onLayoutChildren(C0239d0 d0Var, k0 k0Var) {
        boolean z2 = k0Var.g;
        SparseIntArray sparseIntArray = this.f3521f;
        SparseIntArray sparseIntArray2 = this.f3520e;
        if (z2) {
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                C0254t tVar = (C0254t) getChildAt(i2).getLayoutParams();
                int layoutPosition = tVar.f3560a.getLayoutPosition();
                sparseIntArray2.put(layoutPosition, tVar.f3715f);
                sparseIntArray.put(layoutPosition, tVar.f3714e);
            }
        }
        super.onLayoutChildren(d0Var, k0Var);
        sparseIntArray2.clear();
        sparseIntArray.clear();
    }

    public final void onLayoutCompleted(k0 k0Var) {
        View findViewByPosition;
        super.onLayoutCompleted(k0Var);
        this.f3516a = false;
        int i2 = this.f3523i;
        if (i2 != -1 && (findViewByPosition = findViewByPosition(i2)) != null) {
            findViewByPosition.sendAccessibilityEvent(67108864);
            this.f3523i = -1;
        }
    }

    public final void p(int i2) {
        int i3;
        int[] iArr = this.f3518c;
        int i4 = this.f3517b;
        if (!(iArr != null && iArr.length == i4 + 1 && iArr[iArr.length - 1] == i2)) {
            iArr = new int[(i4 + 1)];
        }
        int i5 = 0;
        iArr[0] = 0;
        int i6 = i2 / i4;
        int i7 = i2 % i4;
        int i8 = 0;
        for (int i9 = 1; i9 <= i4; i9++) {
            i5 += i7;
            if (i5 <= 0 || i4 - i5 >= i7) {
                i3 = i6;
            } else {
                i3 = i6 + 1;
                i5 -= i4;
            }
            i8 += i3;
            iArr[i9] = i8;
        }
        this.f3518c = iArr;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:72:0x0104, code lost:
        r11.f3524j = r8;
     */
    /* JADX WARNING: Removed duplicated region for block: B:113:0x019d A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:132:0x0209  */
    /* JADX WARNING: Removed duplicated region for block: B:154:0x0274  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean performAccessibilityAction(int r12, android.os.Bundle r13) {
        /*
            r11 = this;
            K.f r0 = K.f.f1678o
            int r0 = r0.a()
            r1 = 0
            r2 = 1
            r3 = -1
            if (r12 != r0) goto L_0x027b
            if (r12 == r3) goto L_0x027b
            r12 = r1
        L_0x000e:
            int r0 = r11.getChildCount()
            if (r12 >= r0) goto L_0x0029
            android.view.View r0 = r11.getChildAt(r12)
            java.util.Objects.requireNonNull(r0)
            boolean r0 = r0.isAccessibilityFocused()
            if (r0 == 0) goto L_0x0026
            android.view.View r12 = r11.getChildAt(r12)
            goto L_0x002a
        L_0x0026:
            int r12 = r12 + 1
            goto L_0x000e
        L_0x0029:
            r12 = 0
        L_0x002a:
            if (r12 != 0) goto L_0x002d
            return r1
        L_0x002d:
            if (r13 != 0) goto L_0x0030
            return r1
        L_0x0030:
            java.lang.String r0 = "android.view.accessibility.action.ARGUMENT_DIRECTION_INT"
            int r13 = r13.getInt(r0, r3)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r13)
            java.util.Set r4 = f3515l
            boolean r0 = r4.contains(r0)
            if (r0 != 0) goto L_0x0043
            return r1
        L_0x0043:
            androidx.recyclerview.widget.RecyclerView r0 = r11.mRecyclerView
            androidx.recyclerview.widget.o0 r12 = r0.getChildViewHolder(r12)
            if (r12 != 0) goto L_0x004c
            return r1
        L_0x004c:
            int r12 = r12.getAbsoluteAdapterPosition()
            int r0 = r11.s(r12)
            int r4 = r11.r(r12)
            if (r0 < 0) goto L_0x027a
            if (r4 >= 0) goto L_0x005e
            goto L_0x027a
        L_0x005e:
            java.util.HashSet r5 = r11.t(r12)
            int r6 = r11.f3524j
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            boolean r5 = r5.contains(r6)
            if (r5 == 0) goto L_0x0082
            int r5 = r11.r(r12)
            java.util.HashSet r5 = r11.u(r5, r12)
            int r6 = r11.f3525k
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            boolean r5 = r5.contains(r6)
            if (r5 != 0) goto L_0x0086
        L_0x0082:
            r11.f3524j = r0
            r11.f3525k = r4
        L_0x0086:
            int r5 = r11.f3524j
            if (r5 != r3) goto L_0x008b
            r5 = r0
        L_0x008b:
            int r6 = r11.f3525k
            if (r6 != r3) goto L_0x0090
            goto L_0x0091
        L_0x0090:
            r4 = r6
        L_0x0091:
            r6 = 66
            r7 = 17
            if (r13 == r7) goto L_0x0161
            r8 = 33
            if (r13 == r8) goto L_0x011e
            if (r13 == r6) goto L_0x00e6
            r8 = 130(0x82, float:1.82E-43)
            if (r13 == r8) goto L_0x00a2
            return r1
        L_0x00a2:
            int r12 = r12 + r2
        L_0x00a3:
            int r8 = r11.getItemCount()
            if (r12 >= r8) goto L_0x00e3
            int r8 = r11.s(r12)
            int r9 = r11.r(r12)
            if (r8 < 0) goto L_0x00e3
            if (r9 >= 0) goto L_0x00b6
            goto L_0x00e3
        L_0x00b6:
            int r10 = r11.mOrientation
            if (r10 != r2) goto L_0x00d4
            if (r8 <= r5) goto L_0x00e0
            if (r9 == r4) goto L_0x00d0
            int r9 = r11.r(r12)
            java.util.HashSet r9 = r11.u(r9, r12)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r4)
            boolean r9 = r9.contains(r10)
            if (r9 == 0) goto L_0x00e0
        L_0x00d0:
            r11.f3524j = r8
            goto L_0x0195
        L_0x00d4:
            if (r8 <= r5) goto L_0x00e0
            if (r9 != r4) goto L_0x00e0
            int r4 = r11.s(r12)
            r11.f3524j = r4
            goto L_0x0195
        L_0x00e0:
            int r12 = r12 + 1
            goto L_0x00a3
        L_0x00e3:
            r12 = r3
            goto L_0x0195
        L_0x00e6:
            int r12 = r12 + r2
        L_0x00e7:
            int r8 = r11.getItemCount()
            if (r12 >= r8) goto L_0x00e3
            int r8 = r11.s(r12)
            int r9 = r11.r(r12)
            if (r8 < 0) goto L_0x00e3
            if (r9 >= 0) goto L_0x00fa
            goto L_0x00e3
        L_0x00fa:
            int r10 = r11.mOrientation
            if (r10 != r2) goto L_0x010a
            if (r8 != r5) goto L_0x0102
            if (r9 > r4) goto L_0x0104
        L_0x0102:
            if (r8 <= r5) goto L_0x011b
        L_0x0104:
            r11.f3524j = r8
        L_0x0106:
            r11.f3525k = r9
            goto L_0x0195
        L_0x010a:
            if (r9 <= r4) goto L_0x011b
            java.util.HashSet r8 = r11.t(r12)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r5)
            boolean r8 = r8.contains(r10)
            if (r8 == 0) goto L_0x011b
            goto L_0x0106
        L_0x011b:
            int r12 = r12 + 1
            goto L_0x00e7
        L_0x011e:
            int r12 = r12 - r2
        L_0x011f:
            if (r12 < 0) goto L_0x00e3
            int r8 = r11.s(r12)
            int r9 = r11.r(r12)
            if (r8 < 0) goto L_0x00e3
            if (r9 >= 0) goto L_0x012e
            goto L_0x00e3
        L_0x012e:
            int r10 = r11.mOrientation
            if (r10 != r2) goto L_0x0149
            if (r8 >= r5) goto L_0x015e
            int r9 = r11.r(r12)
            java.util.HashSet r9 = r11.u(r9, r12)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r4)
            boolean r9 = r9.contains(r10)
            if (r9 == 0) goto L_0x015e
            r11.f3524j = r8
            goto L_0x0195
        L_0x0149:
            if (r8 >= r5) goto L_0x015e
            if (r9 != r4) goto L_0x015e
            java.util.HashSet r4 = r11.t(r12)
            java.lang.Object r4 = java.util.Collections.max(r4)
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r4 = r4.intValue()
            r11.f3524j = r4
            goto L_0x0195
        L_0x015e:
            int r12 = r12 + -1
            goto L_0x011f
        L_0x0161:
            int r12 = r12 - r2
        L_0x0162:
            if (r12 < 0) goto L_0x00e3
            int r8 = r11.s(r12)
            int r9 = r11.r(r12)
            if (r8 < 0) goto L_0x00e3
            if (r9 >= 0) goto L_0x0172
            goto L_0x00e3
        L_0x0172:
            int r10 = r11.mOrientation
            if (r10 != r2) goto L_0x0181
            if (r8 != r5) goto L_0x017a
            if (r9 < r4) goto L_0x017c
        L_0x017a:
            if (r8 >= r5) goto L_0x0192
        L_0x017c:
            r11.f3524j = r8
        L_0x017e:
            r11.f3525k = r9
            goto L_0x0195
        L_0x0181:
            java.util.HashSet r8 = r11.t(r12)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r5)
            boolean r8 = r8.contains(r10)
            if (r8 == 0) goto L_0x0192
            if (r9 >= r4) goto L_0x0192
            goto L_0x017e
        L_0x0192:
            int r12 = r12 + -1
            goto L_0x0162
        L_0x0195:
            if (r12 != r3) goto L_0x0272
            int r4 = r11.mOrientation
            if (r4 != 0) goto L_0x0272
            if (r13 != r7) goto L_0x0209
            if (r0 >= 0) goto L_0x01a2
        L_0x019f:
            r12 = r3
            goto L_0x0272
        L_0x01a2:
            if (r4 != r2) goto L_0x01a5
            goto L_0x019f
        L_0x01a5:
            java.util.TreeMap r12 = new java.util.TreeMap
            java.util.Comparator r13 = java.util.Collections.reverseOrder()
            r12.<init>(r13)
            r13 = r1
        L_0x01af:
            int r4 = r11.getItemCount()
            if (r13 >= r4) goto L_0x01db
            java.util.HashSet r4 = r11.t(r13)
            java.util.Iterator r4 = r4.iterator()
        L_0x01bd:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x01d8
            java.lang.Object r5 = r4.next()
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r6 = r5.intValue()
            if (r6 >= 0) goto L_0x01d0
            goto L_0x019f
        L_0x01d0:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r13)
            r12.put(r5, r6)
            goto L_0x01bd
        L_0x01d8:
            int r13 = r13 + 1
            goto L_0x01af
        L_0x01db:
            java.util.Set r13 = r12.keySet()
            java.util.Iterator r13 = r13.iterator()
        L_0x01e3:
            boolean r4 = r13.hasNext()
            if (r4 == 0) goto L_0x019f
            java.lang.Object r4 = r13.next()
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r5 = r4.intValue()
            if (r5 >= r0) goto L_0x01e3
            java.lang.Object r12 = r12.get(r4)
            java.lang.Integer r12 = (java.lang.Integer) r12
            int r12 = r12.intValue()
            r11.f3524j = r5
            int r13 = r11.r(r12)
            r11.f3525k = r13
            goto L_0x0272
        L_0x0209:
            if (r13 != r6) goto L_0x0272
            if (r0 >= 0) goto L_0x020e
            goto L_0x019f
        L_0x020e:
            if (r4 != r2) goto L_0x0211
            goto L_0x019f
        L_0x0211:
            java.util.TreeMap r12 = new java.util.TreeMap
            r12.<init>()
            r13 = r1
        L_0x0217:
            int r4 = r11.getItemCount()
            if (r13 >= r4) goto L_0x024a
            java.util.HashSet r4 = r11.t(r13)
            java.util.Iterator r4 = r4.iterator()
        L_0x0225:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x0247
            java.lang.Object r5 = r4.next()
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r6 = r5.intValue()
            if (r6 >= 0) goto L_0x0239
            goto L_0x019f
        L_0x0239:
            boolean r6 = r12.containsKey(r5)
            if (r6 != 0) goto L_0x0225
            java.lang.Integer r6 = java.lang.Integer.valueOf(r13)
            r12.put(r5, r6)
            goto L_0x0225
        L_0x0247:
            int r13 = r13 + 1
            goto L_0x0217
        L_0x024a:
            java.util.Set r13 = r12.keySet()
            java.util.Iterator r13 = r13.iterator()
        L_0x0252:
            boolean r4 = r13.hasNext()
            if (r4 == 0) goto L_0x019f
            java.lang.Object r4 = r13.next()
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r5 = r4.intValue()
            if (r5 <= r0) goto L_0x0252
            java.lang.Object r12 = r12.get(r4)
            java.lang.Integer r12 = (java.lang.Integer) r12
            int r12 = r12.intValue()
            r11.f3524j = r5
            r11.f3525k = r1
        L_0x0272:
            if (r12 == r3) goto L_0x027a
            r11.scrollToPosition(r12)
            r11.f3523i = r12
            return r2
        L_0x027a:
            return r1
        L_0x027b:
            r0 = 16908343(0x1020037, float:2.3877383E-38)
            if (r12 != r0) goto L_0x02cb
            if (r13 == 0) goto L_0x02cb
            java.lang.String r12 = "android.view.accessibility.action.ARGUMENT_ROW_INT"
            int r12 = r13.getInt(r12, r3)
            java.lang.String r0 = "android.view.accessibility.action.ARGUMENT_COLUMN_INT"
            int r13 = r13.getInt(r0, r3)
            if (r12 == r3) goto L_0x02ca
            if (r13 != r3) goto L_0x0293
            goto L_0x02ca
        L_0x0293:
            androidx.recyclerview.widget.RecyclerView r0 = r11.mRecyclerView
            androidx.recyclerview.widget.H r0 = r0.mAdapter
            int r0 = r0.getItemCount()
            r4 = r1
        L_0x029c:
            if (r4 >= r0) goto L_0x02c3
            androidx.recyclerview.widget.RecyclerView r5 = r11.mRecyclerView
            androidx.recyclerview.widget.d0 r6 = r5.mRecycler
            androidx.recyclerview.widget.k0 r5 = r5.mState
            int r5 = r11.x(r4, r6, r5)
            androidx.recyclerview.widget.RecyclerView r6 = r11.mRecyclerView
            androidx.recyclerview.widget.d0 r7 = r6.mRecycler
            androidx.recyclerview.widget.k0 r6 = r6.mState
            int r6 = r11.w(r4, r7, r6)
            int r7 = r11.mOrientation
            if (r7 != r2) goto L_0x02bb
            if (r5 != r13) goto L_0x02c0
            if (r6 != r12) goto L_0x02c0
            goto L_0x02c4
        L_0x02bb:
            if (r5 != r12) goto L_0x02c0
            if (r6 != r13) goto L_0x02c0
            goto L_0x02c4
        L_0x02c0:
            int r4 = r4 + 1
            goto L_0x029c
        L_0x02c3:
            r4 = r3
        L_0x02c4:
            if (r4 <= r3) goto L_0x02ca
            r11.scrollToPositionWithOffset(r4, r1)
            return r2
        L_0x02ca:
            return r1
        L_0x02cb:
            boolean r12 = super.performAccessibilityAction(r12, r13)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.GridLayoutManager.performAccessibilityAction(int, android.os.Bundle):boolean");
    }

    public final void q() {
        View[] viewArr = this.f3519d;
        if (viewArr == null || viewArr.length != this.f3517b) {
            this.f3519d = new View[this.f3517b];
        }
    }

    public final int r(int i2) {
        if (this.mOrientation == 0) {
            RecyclerView recyclerView = this.mRecyclerView;
            return w(i2, recyclerView.mRecycler, recyclerView.mState);
        }
        RecyclerView recyclerView2 = this.mRecyclerView;
        return x(i2, recyclerView2.mRecycler, recyclerView2.mState);
    }

    public final int s(int i2) {
        if (this.mOrientation == 1) {
            RecyclerView recyclerView = this.mRecyclerView;
            return w(i2, recyclerView.mRecycler, recyclerView.mState);
        }
        RecyclerView recyclerView2 = this.mRecyclerView;
        return x(i2, recyclerView2.mRecycler, recyclerView2.mState);
    }

    public final int scrollHorizontallyBy(int i2, C0239d0 d0Var, k0 k0Var) {
        B();
        q();
        return super.scrollHorizontallyBy(i2, d0Var, k0Var);
    }

    public final int scrollVerticallyBy(int i2, C0239d0 d0Var, k0 k0Var) {
        B();
        q();
        return super.scrollVerticallyBy(i2, d0Var, k0Var);
    }

    public final void setMeasuredDimension(Rect rect, int i2, int i3) {
        int i4;
        int i5;
        if (this.f3518c == null) {
            super.setMeasuredDimension(rect, i2, i3);
        }
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        if (this.mOrientation == 1) {
            i5 = V.chooseSize(i3, rect.height() + paddingBottom, getMinimumHeight());
            int[] iArr = this.f3518c;
            i4 = V.chooseSize(i2, iArr[iArr.length - 1] + paddingRight, getMinimumWidth());
        } else {
            i4 = V.chooseSize(i2, rect.width() + paddingRight, getMinimumWidth());
            int[] iArr2 = this.f3518c;
            i5 = V.chooseSize(i3, iArr2[iArr2.length - 1] + paddingBottom, getMinimumHeight());
        }
        setMeasuredDimension(i4, i5);
    }

    public final void setStackFromEnd(boolean z2) {
        if (!z2) {
            super.setStackFromEnd(false);
            return;
        }
        throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
    }

    public final boolean supportsPredictiveItemAnimations() {
        return this.mPendingSavedState == null && !this.f3516a;
    }

    public final HashSet t(int i2) {
        return u(s(i2), i2);
    }

    public final HashSet u(int i2, int i3) {
        HashSet hashSet = new HashSet();
        RecyclerView recyclerView = this.mRecyclerView;
        int y2 = y(i3, recyclerView.mRecycler, recyclerView.mState);
        for (int i4 = i2; i4 < i2 + y2; i4++) {
            hashSet.add(Integer.valueOf(i4));
        }
        return hashSet;
    }

    public final int v(int i2, int i3) {
        if (this.mOrientation != 1 || !isLayoutRTL()) {
            int[] iArr = this.f3518c;
            return iArr[i3 + i2] - iArr[i2];
        }
        int[] iArr2 = this.f3518c;
        int i4 = this.f3517b;
        return iArr2[i4 - i2] - iArr2[(i4 - i2) - i3];
    }

    public final int w(int i2, C0239d0 d0Var, k0 k0Var) {
        boolean z2 = k0Var.g;
        s sVar = this.g;
        if (!z2) {
            int i3 = this.f3517b;
            sVar.getClass();
            return s.C(i2, i3);
        }
        int b3 = d0Var.b(i2);
        if (b3 == -1) {
            Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i2);
            return 0;
        }
        int i4 = this.f3517b;
        sVar.getClass();
        return s.C(b3, i4);
    }

    public final int x(int i2, C0239d0 d0Var, k0 k0Var) {
        boolean z2 = k0Var.g;
        s sVar = this.g;
        if (!z2) {
            int i3 = this.f3517b;
            sVar.getClass();
            return i2 % i3;
        }
        int i4 = this.f3521f.get(i2, -1);
        if (i4 != -1) {
            return i4;
        }
        int b3 = d0Var.b(i2);
        if (b3 == -1) {
            Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i2);
            return 0;
        }
        int i5 = this.f3517b;
        sVar.getClass();
        return b3 % i5;
    }

    public final int y(int i2, C0239d0 d0Var, k0 k0Var) {
        boolean z2 = k0Var.g;
        s sVar = this.g;
        if (!z2) {
            sVar.getClass();
            return 1;
        }
        int i3 = this.f3520e.get(i2, -1);
        if (i3 != -1) {
            return i3;
        }
        if (d0Var.b(i2) == -1) {
            Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i2);
            return 1;
        }
        sVar.getClass();
        return 1;
    }

    public final void z(View view, int i2, boolean z2) {
        int i3;
        int i4;
        boolean z3;
        C0254t tVar = (C0254t) view.getLayoutParams();
        Rect rect = tVar.f3561b;
        int i5 = rect.top + rect.bottom + tVar.topMargin + tVar.bottomMargin;
        int i6 = rect.left + rect.right + tVar.leftMargin + tVar.rightMargin;
        int v2 = v(tVar.f3714e, tVar.f3715f);
        if (this.mOrientation == 1) {
            i3 = V.getChildMeasureSpec(v2, i2, i6, tVar.width, false);
            i4 = V.getChildMeasureSpec(this.mOrientationHelper.l(), getHeightMode(), i5, tVar.height, true);
        } else {
            int childMeasureSpec = V.getChildMeasureSpec(v2, i2, i5, tVar.height, false);
            int childMeasureSpec2 = V.getChildMeasureSpec(this.mOrientationHelper.l(), getWidthMode(), i6, tVar.width, true);
            i4 = childMeasureSpec;
            i3 = childMeasureSpec2;
        }
        W w2 = (W) view.getLayoutParams();
        if (z2) {
            z3 = shouldReMeasureChild(view, i3, i4, w2);
        } else {
            z3 = shouldMeasureChild(view, i3, i4, w2);
        }
        if (z3) {
            view.measure(i3, i4);
        }
    }

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        A(V.getProperties(context, attributeSet, i2, i3).f3557b);
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [androidx.recyclerview.widget.W, androidx.recyclerview.widget.t] */
    /* JADX WARNING: type inference failed for: r0v2, types: [androidx.recyclerview.widget.W, androidx.recyclerview.widget.t] */
    public final W generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ? w2 = new W((ViewGroup.MarginLayoutParams) layoutParams);
            w2.f3714e = -1;
            w2.f3715f = 0;
            return w2;
        }
        ? w3 = new W(layoutParams);
        w3.f3714e = -1;
        w3.f3715f = 0;
        return w3;
    }
}
