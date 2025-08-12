package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.common.math.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import s.c;
import s.d;
import u.e;
import u.h;
import u.i;

public class ConstraintLayout extends ViewGroup {
    private static final boolean DEBUG = false;
    private static final boolean DEBUG_DRAW_CONSTRAINTS = false;
    public static final int DESIGN_INFO_ID = 0;
    private static final boolean OPTIMIZE_HEIGHT_CHANGE = false;
    private static final String TAG = "ConstraintLayout";
    private static final boolean USE_CONSTRAINTS_HELPER = true;
    public static final String VERSION = "ConstraintLayout-2.2.0-alpha04";
    private static v sSharedValues;
    SparseArray<View> mChildrenByIds = new SparseArray<>();
    /* access modifiers changed from: private */
    public ArrayList<c> mConstraintHelpers = new ArrayList<>(4);
    protected j mConstraintLayoutSpec = null;
    private q mConstraintSet = null;
    private int mConstraintSetId = -1;
    private HashMap<String, Integer> mDesignIds = new HashMap<>();
    protected boolean mDirtyHierarchy = USE_CONSTRAINTS_HELPER;
    private int mLastMeasureHeight = -1;
    int mLastMeasureHeightMode = 0;
    int mLastMeasureHeightSize = -1;
    private int mLastMeasureWidth = -1;
    int mLastMeasureWidthMode = 0;
    int mLastMeasureWidthSize = -1;
    protected e mLayoutWidget = new e();
    private int mMaxHeight = Api.BaseClientBuilder.API_PRIORITY_OTHER;
    private int mMaxWidth = Api.BaseClientBuilder.API_PRIORITY_OTHER;
    f mMeasurer = new f(this, this);
    private d mMetrics;
    private int mMinHeight = 0;
    private int mMinWidth = 0;
    private ArrayList<g> mModifiers;
    private int mOnMeasureHeightMeasureSpec = 0;
    private int mOnMeasureWidthMeasureSpec = 0;
    /* access modifiers changed from: private */
    public int mOptimizationLevel = 257;
    private SparseArray<u.d> mTempMapIdToWidget = new SparseArray<>();

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(attributeSet, 0);
    }

    private int getPaddingWidth() {
        int max = Math.max(0, getPaddingRight()) + Math.max(0, getPaddingLeft());
        int max2 = Math.max(0, getPaddingEnd()) + Math.max(0, getPaddingStart());
        return max2 > 0 ? max2 : max;
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [androidx.constraintlayout.widget.v, java.lang.Object] */
    public static v getSharedValues() {
        if (sSharedValues == null) {
            ? obj = new Object();
            new SparseIntArray();
            new HashMap();
            sSharedValues = obj;
        }
        return sSharedValues;
    }

    public final void a(AttributeSet attributeSet, int i2) {
        e eVar = this.mLayoutWidget;
        eVar.f5569f0 = this;
        f fVar = this.mMeasurer;
        eVar.f5613u0 = fVar;
        eVar.f5611s0.f5796f = fVar;
        this.mChildrenByIds.put(getId(), this);
        this.mConstraintSet = null;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, u.f2805b, i2, 0);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = obtainStyledAttributes.getIndex(i3);
                if (index == 16) {
                    this.mMinWidth = obtainStyledAttributes.getDimensionPixelOffset(index, this.mMinWidth);
                } else if (index == 17) {
                    this.mMinHeight = obtainStyledAttributes.getDimensionPixelOffset(index, this.mMinHeight);
                } else if (index == 14) {
                    this.mMaxWidth = obtainStyledAttributes.getDimensionPixelOffset(index, this.mMaxWidth);
                } else if (index == 15) {
                    this.mMaxHeight = obtainStyledAttributes.getDimensionPixelOffset(index, this.mMaxHeight);
                } else if (index == 113) {
                    this.mOptimizationLevel = obtainStyledAttributes.getInt(index, this.mOptimizationLevel);
                } else if (index == 56) {
                    int resourceId = obtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            parseLayoutDescription(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.mConstraintLayoutSpec = null;
                        }
                    }
                } else if (index == 34) {
                    int resourceId2 = obtainStyledAttributes.getResourceId(index, 0);
                    try {
                        q qVar = new q();
                        this.mConstraintSet = qVar;
                        qVar.e(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.mConstraintSet = null;
                    }
                    this.mConstraintSetId = resourceId2;
                }
            }
            obtainStyledAttributes.recycle();
        }
        e eVar2 = this.mLayoutWidget;
        eVar2.f5601D0 = this.mOptimizationLevel;
        c.f5362q = eVar2.W(UserVerificationMethods.USER_VERIFY_NONE);
    }

    public void addValueModifier(g gVar) {
        if (this.mModifiers == null) {
            this.mModifiers = new ArrayList<>();
        }
        this.mModifiers.add(gVar);
    }

    /* JADX WARNING: Removed duplicated region for block: B:155:0x02a9  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00ce  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00e0 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00fa  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x010c  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0129  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x013c  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x0159  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x0167  */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x0188  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x0190  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void applyConstraintsFromLayoutParams(boolean r19, android.view.View r20, u.d r21, androidx.constraintlayout.widget.e r22, android.util.SparseArray<u.d> r23) {
        /*
            r18 = this;
            r0 = r20
            r6 = r21
            r7 = r22
            r8 = r23
            r22.a()
            int r1 = r20.getVisibility()
            r6.f5570g0 = r1
            r6.f5569f0 = r0
            boolean r1 = r0 instanceof androidx.constraintlayout.widget.c
            if (r1 == 0) goto L_0x0023
            androidx.constraintlayout.widget.c r0 = (androidx.constraintlayout.widget.c) r0
            r9 = r18
            u.e r1 = r9.mLayoutWidget
            boolean r1 = r1.f5614v0
            r0.h(r6, r1)
            goto L_0x0025
        L_0x0023:
            r9 = r18
        L_0x0025:
            boolean r0 = r7.f2636d0
            r10 = -1
            if (r0 == 0) goto L_0x005b
            r0 = r6
            u.h r0 = (u.h) r0
            int r1 = r7.f2653m0
            int r2 = r7.f2654n0
            float r3 = r7.f2656o0
            r4 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r5 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r5 == 0) goto L_0x0043
            if (r5 <= 0) goto L_0x030e
            r0.f5670q0 = r3
            r0.f5671r0 = r10
            r0.f5672s0 = r10
            goto L_0x030e
        L_0x0043:
            if (r1 == r10) goto L_0x004f
            if (r1 <= r10) goto L_0x030e
            r0.f5670q0 = r4
            r0.f5671r0 = r1
            r0.f5672s0 = r10
            goto L_0x030e
        L_0x004f:
            if (r2 == r10) goto L_0x030e
            if (r2 <= r10) goto L_0x030e
            r0.f5670q0 = r4
            r0.f5671r0 = r10
            r0.f5672s0 = r2
            goto L_0x030e
        L_0x005b:
            int r0 = r7.f2640f0
            int r1 = r7.f2641g0
            int r11 = r7.f2643h0
            int r12 = r7.f2645i0
            int r4 = r7.f2647j0
            int r13 = r7.f2649k0
            float r14 = r7.f2651l0
            int r2 = r7.f2657p
            r5 = 2
            r3 = 0
            r15 = 3
            if (r2 == r10) goto L_0x0094
            java.lang.Object r0 = r8.get(r2)
            r8 = r0
            u.d r8 = (u.d) r8
            if (r8 == 0) goto L_0x008d
            float r11 = r7.f2660r
            int r4 = r7.f2659q
            r2 = 7
            r12 = 0
            r0 = r21
            r1 = r2
            r13 = r3
            r3 = r4
            r4 = r12
            r12 = r5
            r5 = r8
            r0.v(r1, r2, r3, r4, r5)
            r6.f5537D = r11
            goto L_0x008f
        L_0x008d:
            r13 = r3
            r12 = r5
        L_0x008f:
            r17 = r12
            r0 = r13
            goto L_0x0192
        L_0x0094:
            if (r0 == r10) goto L_0x00b2
            java.lang.Object r0 = r8.get(r0)
            r16 = r0
            u.d r16 = (u.d) r16
            if (r16 == 0) goto L_0x00af
            int r2 = r7.leftMargin
            r0 = r21
            r1 = r5
            r17 = r2
            r2 = r5
            r3 = r17
            r17 = r5
            r5 = r16
            goto L_0x00c9
        L_0x00af:
            r17 = r5
            goto L_0x00cc
        L_0x00b2:
            r17 = r5
            if (r1 == r10) goto L_0x00cc
            java.lang.Object r0 = r8.get(r1)
            r5 = r0
            u.d r5 = (u.d) r5
            if (r5 == 0) goto L_0x00cc
            int r3 = r7.leftMargin
            r0 = r21
            r1 = r17
            r16 = 4
            r2 = r16
        L_0x00c9:
            r0.v(r1, r2, r3, r4, r5)
        L_0x00cc:
            if (r11 == r10) goto L_0x00e0
            java.lang.Object r0 = r8.get(r11)
            r5 = r0
            u.d r5 = (u.d) r5
            if (r5 == 0) goto L_0x00f6
            int r3 = r7.rightMargin
            r0 = r21
            r2 = 4
            r1 = r2
            r2 = r17
            goto L_0x00f2
        L_0x00e0:
            if (r12 == r10) goto L_0x00f6
            java.lang.Object r0 = r8.get(r12)
            r5 = r0
            u.d r5 = (u.d) r5
            if (r5 == 0) goto L_0x00f6
            int r3 = r7.rightMargin
            r0 = r21
            r4 = 4
            r1 = r4
            r2 = r4
        L_0x00f2:
            r4 = r13
            r0.v(r1, r2, r3, r4, r5)
        L_0x00f6:
            int r0 = r7.f2644i
            if (r0 == r10) goto L_0x010c
            java.lang.Object r0 = r8.get(r0)
            r5 = r0
            u.d r5 = (u.d) r5
            if (r5 == 0) goto L_0x0125
            int r3 = r7.topMargin
            int r4 = r7.f2666x
            r0 = r21
            r1 = r15
            r2 = r15
            goto L_0x0122
        L_0x010c:
            int r0 = r7.f2646j
            if (r0 == r10) goto L_0x0125
            java.lang.Object r0 = r8.get(r0)
            r5 = r0
            u.d r5 = (u.d) r5
            if (r5 == 0) goto L_0x0125
            int r3 = r7.topMargin
            int r4 = r7.f2666x
            r0 = r21
            r1 = r15
            r11 = 5
            r2 = r11
        L_0x0122:
            r0.v(r1, r2, r3, r4, r5)
        L_0x0125:
            int r0 = r7.f2648k
            if (r0 == r10) goto L_0x013c
            java.lang.Object r0 = r8.get(r0)
            r5 = r0
            u.d r5 = (u.d) r5
            if (r5 == 0) goto L_0x0155
            int r3 = r7.bottomMargin
            int r4 = r7.f2668z
            r0 = r21
            r2 = 5
            r1 = r2
            r2 = r15
            goto L_0x0152
        L_0x013c:
            int r0 = r7.f2650l
            if (r0 == r10) goto L_0x0155
            java.lang.Object r0 = r8.get(r0)
            r5 = r0
            u.d r5 = (u.d) r5
            if (r5 == 0) goto L_0x0155
            int r3 = r7.bottomMargin
            int r4 = r7.f2668z
            r0 = r21
            r11 = 5
            r1 = r11
            r2 = r11
        L_0x0152:
            r0.v(r1, r2, r3, r4, r5)
        L_0x0155:
            int r4 = r7.f2652m
            if (r4 == r10) goto L_0x0167
            r5 = 6
            r0 = r18
            r1 = r21
            r2 = r22
            r3 = r23
        L_0x0162:
            r0.b(r1, r2, r3, r4, r5)
        L_0x0165:
            r0 = 0
            goto L_0x0184
        L_0x0167:
            int r4 = r7.n
            if (r4 == r10) goto L_0x0175
            r0 = r18
            r1 = r21
            r2 = r22
            r3 = r23
            r5 = r15
            goto L_0x0162
        L_0x0175:
            int r4 = r7.f2655o
            if (r4 == r10) goto L_0x0165
            r0 = r18
            r1 = r21
            r2 = r22
            r3 = r23
            r8 = 5
            r5 = r8
            goto L_0x0162
        L_0x0184:
            int r1 = (r14 > r0 ? 1 : (r14 == r0 ? 0 : -1))
            if (r1 < 0) goto L_0x018a
            r6.f5565d0 = r14
        L_0x018a:
            float r1 = r7.F
            int r2 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r2 < 0) goto L_0x0192
            r6.f5567e0 = r1
        L_0x0192:
            if (r19 == 0) goto L_0x01a2
            int r1 = r7.f2622T
            if (r1 != r10) goto L_0x019c
            int r2 = r7.f2623U
            if (r2 == r10) goto L_0x01a2
        L_0x019c:
            int r2 = r7.f2623U
            r6.f5556Y = r1
            r6.f5557Z = r2
        L_0x01a2:
            boolean r1 = r7.f2630a0
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = -2
            r8 = 4
            r11 = 0
            if (r1 != 0) goto L_0x01d7
            int r1 = r7.width
            if (r1 != r10) goto L_0x01d0
            boolean r1 = r7.f2625W
            if (r1 == 0) goto L_0x01ba
            r6.M(r2)
        L_0x01b7:
            r1 = r17
            goto L_0x01be
        L_0x01ba:
            r6.M(r8)
            goto L_0x01b7
        L_0x01be:
            u.c r1 = r6.i(r1)
            int r12 = r7.leftMargin
            r1.g = r12
            r1 = 4
            u.c r1 = r6.i(r1)
            int r12 = r7.rightMargin
            r1.g = r12
            goto L_0x01e6
        L_0x01d0:
            r6.M(r2)
            r6.O(r11)
            goto L_0x01e6
        L_0x01d7:
            r6.M(r4)
            int r1 = r7.width
            r6.O(r1)
            int r1 = r7.width
            if (r1 != r5) goto L_0x01e6
            r6.M(r3)
        L_0x01e6:
            boolean r1 = r7.f2632b0
            if (r1 != 0) goto L_0x0212
            int r1 = r7.height
            if (r1 != r10) goto L_0x020b
            boolean r1 = r7.f2626X
            if (r1 == 0) goto L_0x01f6
            r6.N(r2)
            goto L_0x01f9
        L_0x01f6:
            r6.N(r8)
        L_0x01f9:
            u.c r1 = r6.i(r15)
            int r5 = r7.topMargin
            r1.g = r5
            r1 = 5
            u.c r1 = r6.i(r1)
            int r5 = r7.bottomMargin
            r1.g = r5
            goto L_0x0221
        L_0x020b:
            r6.N(r2)
            r6.L(r11)
            goto L_0x0221
        L_0x0212:
            r6.N(r4)
            int r1 = r7.height
            r6.L(r1)
            int r1 = r7.height
            if (r1 != r5) goto L_0x0221
            r6.N(r3)
        L_0x0221:
            java.lang.String r1 = r7.f2610G
            if (r1 == 0) goto L_0x02ae
            int r5 = r1.length()
            if (r5 != 0) goto L_0x022d
            goto L_0x02ae
        L_0x022d:
            int r5 = r1.length()
            r8 = 44
            int r8 = r1.indexOf(r8)
            if (r8 <= 0) goto L_0x0256
            int r12 = r5 + -1
            if (r8 >= r12) goto L_0x0256
            java.lang.String r12 = r1.substring(r11, r8)
            java.lang.String r13 = "W"
            boolean r13 = r12.equalsIgnoreCase(r13)
            if (r13 == 0) goto L_0x024b
            r10 = r11
            goto L_0x0254
        L_0x024b:
            java.lang.String r13 = "H"
            boolean r12 = r12.equalsIgnoreCase(r13)
            if (r12 == 0) goto L_0x0254
            r10 = r4
        L_0x0254:
            int r8 = r8 + r4
            goto L_0x0257
        L_0x0256:
            r8 = r11
        L_0x0257:
            r12 = 58
            int r12 = r1.indexOf(r12)
            if (r12 < 0) goto L_0x0295
            int r5 = r5 - r4
            if (r12 >= r5) goto L_0x0295
            java.lang.String r5 = r1.substring(r8, r12)
            int r12 = r12 + r4
            java.lang.String r1 = r1.substring(r12)
            int r8 = r5.length()
            if (r8 <= 0) goto L_0x02a4
            int r8 = r1.length()
            if (r8 <= 0) goto L_0x02a4
            float r5 = java.lang.Float.parseFloat(r5)     // Catch:{ NumberFormatException -> 0x02a4 }
            float r1 = java.lang.Float.parseFloat(r1)     // Catch:{ NumberFormatException -> 0x02a4 }
            int r8 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r8 <= 0) goto L_0x02a4
            int r8 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r8 <= 0) goto L_0x02a4
            if (r10 != r4) goto L_0x028f
            float r1 = r1 / r5
            float r1 = java.lang.Math.abs(r1)     // Catch:{ NumberFormatException -> 0x02a4 }
            goto L_0x02a5
        L_0x028f:
            float r5 = r5 / r1
            float r1 = java.lang.Math.abs(r5)     // Catch:{ NumberFormatException -> 0x02a4 }
            goto L_0x02a5
        L_0x0295:
            java.lang.String r1 = r1.substring(r8)
            int r5 = r1.length()
            if (r5 <= 0) goto L_0x02a4
            float r1 = java.lang.Float.parseFloat(r1)     // Catch:{ NumberFormatException -> 0x02a4 }
            goto L_0x02a5
        L_0x02a4:
            r1 = r0
        L_0x02a5:
            int r5 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r5 <= 0) goto L_0x02b0
            r6.f5554W = r1
            r6.f5555X = r10
            goto L_0x02b0
        L_0x02ae:
            r6.f5554W = r0
        L_0x02b0:
            float r1 = r7.f2611H
            float[] r5 = r6.f5578k0
            r5[r11] = r1
            float r1 = r7.f2612I
            r5[r4] = r1
            int r1 = r7.f2613J
            r6.f5574i0 = r1
            int r1 = r7.f2614K
            r6.f5576j0 = r1
            int r1 = r7.f2628Z
            if (r1 < 0) goto L_0x02ca
            if (r1 > r2) goto L_0x02ca
            r6.f5588q = r1
        L_0x02ca:
            int r1 = r7.f2615L
            int r2 = r7.f2617N
            int r4 = r7.f2619P
            float r5 = r7.f2621R
            r6.f5589r = r1
            r6.f5592u = r2
            r2 = 2147483647(0x7fffffff, float:NaN)
            if (r4 != r2) goto L_0x02dc
            r4 = r11
        L_0x02dc:
            r6.f5593v = r4
            r6.f5594w = r5
            int r4 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            r8 = 1065353216(0x3f800000, float:1.0)
            if (r4 <= 0) goto L_0x02ee
            int r4 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            if (r4 >= 0) goto L_0x02ee
            if (r1 != 0) goto L_0x02ee
            r6.f5589r = r3
        L_0x02ee:
            int r1 = r7.f2616M
            int r4 = r7.f2618O
            int r5 = r7.f2620Q
            float r7 = r7.S
            r6.f5590s = r1
            r6.f5595x = r4
            if (r5 != r2) goto L_0x02fd
            goto L_0x02fe
        L_0x02fd:
            r11 = r5
        L_0x02fe:
            r6.f5596y = r11
            r6.f5597z = r7
            int r0 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r0 <= 0) goto L_0x030e
            int r0 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            if (r0 >= 0) goto L_0x030e
            if (r1 != 0) goto L_0x030e
            r6.f5590s = r3
        L_0x030e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.applyConstraintsFromLayoutParams(boolean, android.view.View, u.d, androidx.constraintlayout.widget.e, android.util.SparseArray):void");
    }

    public final void b(u.d dVar, e eVar, SparseArray sparseArray, int i2, int i3) {
        View view = this.mChildrenByIds.get(i2);
        u.d dVar2 = (u.d) sparseArray.get(i2);
        if (dVar2 != null && view != null && (view.getLayoutParams() instanceof e)) {
            eVar.f2634c0 = USE_CONSTRAINTS_HELPER;
            if (i3 == 6) {
                e eVar2 = (e) view.getLayoutParams();
                eVar2.f2634c0 = USE_CONSTRAINTS_HELPER;
                eVar2.f2658p0.f5538E = USE_CONSTRAINTS_HELPER;
            }
            dVar.i(6).b(dVar2.i(i3), eVar.f2608D, eVar.f2607C, USE_CONSTRAINTS_HELPER);
            dVar.f5538E = USE_CONSTRAINTS_HELPER;
            dVar.i(3).j();
            dVar.i(5).j();
        }
    }

    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof e;
    }

    public void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList<c> arrayList = this.mConstraintHelpers;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i2 = 0; i2 < size; i2++) {
                this.mConstraintHelpers.get(i2).getClass();
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            float width = (float) getWidth();
            float height = (float) getHeight();
            int childCount = getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                if (!(childAt.getVisibility() == 8 || (tag = childAt.getTag()) == null || !(tag instanceof String))) {
                    String[] split = ((String) tag).split(",");
                    if (split.length == 4) {
                        int parseInt = Integer.parseInt(split[0]);
                        int parseInt2 = Integer.parseInt(split[1]);
                        int parseInt3 = Integer.parseInt(split[2]);
                        int i4 = (int) ((((float) parseInt) / 1080.0f) * width);
                        int i5 = (int) ((((float) parseInt2) / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f2 = (float) i4;
                        float f3 = (float) i5;
                        float f4 = (float) (i4 + ((int) ((((float) parseInt3) / 1080.0f) * width)));
                        Canvas canvas2 = canvas;
                        float f5 = f3;
                        float f6 = f3;
                        float f7 = f4;
                        float f8 = f2;
                        Paint paint2 = paint;
                        canvas2.drawLine(f2, f5, f7, f6, paint);
                        float parseInt4 = (float) (i5 + ((int) ((((float) Integer.parseInt(split[3])) / 1920.0f) * height)));
                        float f9 = f4;
                        float f10 = parseInt4;
                        canvas2.drawLine(f9, f6, f7, f10, paint);
                        float f11 = parseInt4;
                        float f12 = f8;
                        canvas2.drawLine(f9, f11, f12, f10, paint);
                        float f13 = f8;
                        canvas2.drawLine(f13, f11, f12, f6, paint);
                        paint.setColor(-16711936);
                        float f14 = f4;
                        Paint paint3 = paint;
                        canvas2.drawLine(f13, f6, f14, parseInt4, paint);
                        canvas2.drawLine(f13, parseInt4, f14, f6, paint);
                    }
                }
            }
        }
    }

    public boolean dynamicUpdateConstraints(int i2, int i3) {
        if (this.mModifiers == null) {
            return false;
        }
        View.MeasureSpec.getSize(i2);
        View.MeasureSpec.getSize(i3);
        Iterator<g> it = this.mModifiers.iterator();
        while (it.hasNext()) {
            a.n(it.next());
            Iterator it2 = this.mLayoutWidget.f5609q0.iterator();
            if (it2.hasNext()) {
                View view = (View) ((u.d) it2.next()).f5569f0;
                view.getId();
                e eVar = (e) view.getLayoutParams();
                throw null;
            }
        }
        return false;
    }

    public void fillMetrics(d dVar) {
        this.mLayoutWidget.f5615w0.getClass();
    }

    public void forceLayout() {
        this.mDirtyHierarchy = USE_CONSTRAINTS_HELPER;
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        super.forceLayout();
    }

    public Object getDesignInformation(int i2, Object obj) {
        if (i2 != 0 || !(obj instanceof String)) {
            return null;
        }
        String str = (String) obj;
        HashMap<String, Integer> hashMap = this.mDesignIds;
        if (hashMap == null || !hashMap.containsKey(str)) {
            return null;
        }
        return this.mDesignIds.get(str);
    }

    public int getMaxHeight() {
        return this.mMaxHeight;
    }

    public int getMaxWidth() {
        return this.mMaxWidth;
    }

    public int getMinHeight() {
        return this.mMinHeight;
    }

    public int getMinWidth() {
        return this.mMinWidth;
    }

    public int getOptimizationLevel() {
        return this.mLayoutWidget.f5601D0;
    }

    public String getSceneString() {
        int id;
        StringBuilder sb = new StringBuilder();
        if (this.mLayoutWidget.f5575j == null) {
            int id2 = getId();
            if (id2 != -1) {
                this.mLayoutWidget.f5575j = getContext().getResources().getResourceEntryName(id2);
            } else {
                this.mLayoutWidget.f5575j = "parent";
            }
        }
        e eVar = this.mLayoutWidget;
        if (eVar.f5572h0 == null) {
            eVar.f5572h0 = eVar.f5575j;
            Log.v(TAG, " setDebugName " + this.mLayoutWidget.f5572h0);
        }
        Iterator it = this.mLayoutWidget.f5609q0.iterator();
        while (it.hasNext()) {
            u.d dVar = (u.d) it.next();
            View view = (View) dVar.f5569f0;
            if (view != null) {
                if (dVar.f5575j == null && (id = view.getId()) != -1) {
                    dVar.f5575j = getContext().getResources().getResourceEntryName(id);
                }
                if (dVar.f5572h0 == null) {
                    dVar.f5572h0 = dVar.f5575j;
                    Log.v(TAG, " setDebugName " + dVar.f5572h0);
                }
            }
        }
        this.mLayoutWidget.n(sb);
        return sb.toString();
    }

    public View getViewById(int i2) {
        return this.mChildrenByIds.get(i2);
    }

    public final u.d getViewWidget(View view) {
        if (view == this) {
            return this.mLayoutWidget;
        }
        if (view == null) {
            return null;
        }
        if (!(view.getLayoutParams() instanceof e)) {
            view.setLayoutParams(generateLayoutParams(view.getLayoutParams()));
            if (!(view.getLayoutParams() instanceof e)) {
                return null;
            }
        }
        return ((e) view.getLayoutParams()).f2658p0;
    }

    public boolean isRtl() {
        if ((getContext().getApplicationInfo().flags & 4194304) == 0 || 1 != getLayoutDirection()) {
            return false;
        }
        return USE_CONSTRAINTS_HELPER;
    }

    public void loadLayoutDescription(int i2) {
        if (i2 != 0) {
            try {
                this.mConstraintLayoutSpec = new j(getContext(), this, i2);
                return;
            } catch (Resources.NotFoundException unused) {
            }
        }
        this.mConstraintLayoutSpec = null;
    }

    public void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        int childCount = getChildCount();
        boolean isInEditMode = isInEditMode();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            e eVar = (e) childAt.getLayoutParams();
            u.d dVar = eVar.f2658p0;
            if (childAt.getVisibility() != 8 || eVar.f2636d0 || eVar.f2638e0 || isInEditMode) {
                int r2 = dVar.r();
                int s2 = dVar.s();
                childAt.layout(r2, s2, dVar.q() + r2, dVar.k() + s2);
            }
        }
        int size = this.mConstraintHelpers.size();
        if (size > 0) {
            for (int i7 = 0; i7 < size; i7++) {
                this.mConstraintHelpers.get(i7).getClass();
            }
        }
    }

    public void onMeasure(int i2, int i3) {
        boolean z2;
        u.d dVar;
        int i4 = i2;
        int i5 = i3;
        boolean dynamicUpdateConstraints = this.mDirtyHierarchy | dynamicUpdateConstraints(i2, i3);
        this.mDirtyHierarchy = dynamicUpdateConstraints;
        int i6 = 0;
        if (!dynamicUpdateConstraints) {
            int childCount = getChildCount();
            int i7 = 0;
            while (true) {
                if (i7 >= childCount) {
                    break;
                } else if (getChildAt(i7).isLayoutRequested()) {
                    this.mDirtyHierarchy = USE_CONSTRAINTS_HELPER;
                    break;
                } else {
                    i7++;
                }
            }
        }
        this.mOnMeasureWidthMeasureSpec = i4;
        this.mOnMeasureHeightMeasureSpec = i5;
        this.mLayoutWidget.f5614v0 = isRtl();
        if (this.mDirtyHierarchy) {
            this.mDirtyHierarchy = false;
            int childCount2 = getChildCount();
            int i8 = 0;
            while (true) {
                if (i8 >= childCount2) {
                    z2 = false;
                    break;
                } else if (getChildAt(i8).isLayoutRequested()) {
                    z2 = true;
                    break;
                } else {
                    i8++;
                }
            }
            if (z2) {
                boolean isInEditMode = isInEditMode();
                int childCount3 = getChildCount();
                for (int i9 = 0; i9 < childCount3; i9++) {
                    u.d viewWidget = getViewWidget(getChildAt(i9));
                    if (viewWidget != null) {
                        viewWidget.C();
                    }
                }
                Object obj = null;
                if (isInEditMode) {
                    for (int i10 = 0; i10 < childCount3; i10++) {
                        View childAt = getChildAt(i10);
                        try {
                            String resourceName = getResources().getResourceName(childAt.getId());
                            setDesignInformation(0, resourceName, Integer.valueOf(childAt.getId()));
                            int indexOf = resourceName.indexOf(47);
                            if (indexOf != -1) {
                                resourceName = resourceName.substring(indexOf + 1);
                            }
                            int id = childAt.getId();
                            if (id != 0) {
                                View view = this.mChildrenByIds.get(id);
                                if (view == null && (view = findViewById(id)) != null && view != this && view.getParent() == this) {
                                    onViewAdded(view);
                                }
                                if (view != this) {
                                    if (view == null) {
                                        dVar = null;
                                    } else {
                                        dVar = ((e) view.getLayoutParams()).f2658p0;
                                    }
                                    dVar.f5572h0 = resourceName;
                                }
                            }
                            dVar = this.mLayoutWidget;
                            dVar.f5572h0 = resourceName;
                        } catch (Resources.NotFoundException unused) {
                        }
                    }
                }
                if (this.mConstraintSetId != -1) {
                    for (int i11 = 0; i11 < childCount3; i11++) {
                        getChildAt(i11).getId();
                    }
                }
                q qVar = this.mConstraintSet;
                if (qVar != null) {
                    qVar.a(this);
                }
                this.mLayoutWidget.f5609q0.clear();
                int size = this.mConstraintHelpers.size();
                if (size > 0) {
                    int i12 = 0;
                    while (i12 < size) {
                        c cVar = this.mConstraintHelpers.get(i12);
                        if (cVar.isInEditMode()) {
                            cVar.setIds(cVar.f2601i);
                        }
                        i iVar = cVar.g;
                        if (iVar != null) {
                            iVar.f5677r0 = i6;
                            Arrays.fill(iVar.f5676q0, obj);
                            for (int i13 = i6; i13 < cVar.f2599d; i13++) {
                                int i14 = cVar.f2598c[i13];
                                View viewById = getViewById(i14);
                                if (viewById == null) {
                                    Integer valueOf = Integer.valueOf(i14);
                                    HashMap hashMap = cVar.f2603o;
                                    String str = (String) hashMap.get(valueOf);
                                    int f2 = cVar.f(this, str);
                                    if (f2 != 0) {
                                        cVar.f2598c[i13] = f2;
                                        hashMap.put(Integer.valueOf(f2), str);
                                        viewById = getViewById(f2);
                                    }
                                }
                                if (viewById != null) {
                                    i iVar2 = cVar.g;
                                    u.d viewWidget2 = getViewWidget(viewById);
                                    iVar2.getClass();
                                    if (!(viewWidget2 == iVar2 || viewWidget2 == null)) {
                                        int i15 = iVar2.f5677r0 + 1;
                                        u.d[] dVarArr = iVar2.f5676q0;
                                        if (i15 > dVarArr.length) {
                                            iVar2.f5676q0 = (u.d[]) Arrays.copyOf(dVarArr, dVarArr.length * 2);
                                        }
                                        u.d[] dVarArr2 = iVar2.f5676q0;
                                        int i16 = iVar2.f5677r0;
                                        dVarArr2[i16] = viewWidget2;
                                        iVar2.f5677r0 = i16 + 1;
                                    }
                                }
                            }
                            cVar.g.S();
                        }
                        i12++;
                        obj = null;
                        i6 = 0;
                    }
                }
                for (int i17 = 0; i17 < childCount3; i17++) {
                    getChildAt(i17);
                }
                this.mTempMapIdToWidget.clear();
                this.mTempMapIdToWidget.put(0, this.mLayoutWidget);
                this.mTempMapIdToWidget.put(getId(), this.mLayoutWidget);
                for (int i18 = 0; i18 < childCount3; i18++) {
                    View childAt2 = getChildAt(i18);
                    this.mTempMapIdToWidget.put(childAt2.getId(), getViewWidget(childAt2));
                }
                for (int i19 = 0; i19 < childCount3; i19++) {
                    View childAt3 = getChildAt(i19);
                    u.d viewWidget3 = getViewWidget(childAt3);
                    if (viewWidget3 != null) {
                        e eVar = (e) childAt3.getLayoutParams();
                        e eVar2 = this.mLayoutWidget;
                        eVar2.f5609q0.add(viewWidget3);
                        u.d dVar2 = viewWidget3.f5551T;
                        if (dVar2 != null) {
                            ((e) dVar2).f5609q0.remove(viewWidget3);
                            viewWidget3.C();
                        }
                        viewWidget3.f5551T = eVar2;
                        applyConstraintsFromLayoutParams(isInEditMode, childAt3, viewWidget3, eVar, this.mTempMapIdToWidget);
                    }
                }
            }
            if (z2) {
                e eVar3 = this.mLayoutWidget;
                eVar3.f5610r0.c1(eVar3);
            }
        }
        this.mLayoutWidget.f5615w0.getClass();
        resolveSystem(this.mLayoutWidget, this.mOptimizationLevel, i4, i5);
        int q2 = this.mLayoutWidget.q();
        int k2 = this.mLayoutWidget.k();
        e eVar4 = this.mLayoutWidget;
        resolveMeasuredDimension(i2, i3, q2, k2, eVar4.f5602E0, eVar4.f5603F0);
    }

    public void onViewAdded(View view) {
        super.onViewAdded(view);
        u.d viewWidget = getViewWidget(view);
        if ((view instanceof s) && !(viewWidget instanceof h)) {
            e eVar = (e) view.getLayoutParams();
            h hVar = new h();
            eVar.f2658p0 = hVar;
            eVar.f2636d0 = USE_CONSTRAINTS_HELPER;
            hVar.S(eVar.f2624V);
        }
        if (view instanceof c) {
            c cVar = (c) view;
            cVar.i();
            ((e) view.getLayoutParams()).f2638e0 = USE_CONSTRAINTS_HELPER;
            if (!this.mConstraintHelpers.contains(cVar)) {
                this.mConstraintHelpers.add(cVar);
            }
        }
        this.mChildrenByIds.put(view.getId(), view);
        this.mDirtyHierarchy = USE_CONSTRAINTS_HELPER;
    }

    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.mChildrenByIds.remove(view.getId());
        u.d viewWidget = getViewWidget(view);
        this.mLayoutWidget.f5609q0.remove(viewWidget);
        viewWidget.C();
        this.mConstraintHelpers.remove(view);
        this.mDirtyHierarchy = USE_CONSTRAINTS_HELPER;
    }

    public void parseLayoutDescription(int i2) {
        this.mConstraintLayoutSpec = new j(getContext(), this, i2);
    }

    public void removeValueModifier(g gVar) {
        if (gVar != null) {
            this.mModifiers.remove(gVar);
        }
    }

    public void requestLayout() {
        this.mDirtyHierarchy = USE_CONSTRAINTS_HELPER;
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        super.requestLayout();
    }

    public void resolveMeasuredDimension(int i2, int i3, int i4, int i5, boolean z2, boolean z3) {
        f fVar = this.mMeasurer;
        int i6 = fVar.f2673e;
        int resolveSizeAndState = View.resolveSizeAndState(i4 + fVar.f2672d, i2, 0);
        int min = Math.min(this.mMaxWidth, resolveSizeAndState & 16777215);
        int min2 = Math.min(this.mMaxHeight, View.resolveSizeAndState(i5 + i6, i3, 0) & 16777215);
        if (z2) {
            min |= 16777216;
        }
        if (z3) {
            min2 |= 16777216;
        }
        setMeasuredDimension(min, min2);
        this.mLastMeasureWidth = min;
        this.mLastMeasureHeight = min2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:106:0x0230  */
    /* JADX WARNING: Removed duplicated region for block: B:107:0x0232  */
    /* JADX WARNING: Removed duplicated region for block: B:116:0x0273  */
    /* JADX WARNING: Removed duplicated region for block: B:124:0x0290  */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x009e  */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x00a0  */
    /* JADX WARNING: Removed duplicated region for block: B:165:0x0369  */
    /* JADX WARNING: Removed duplicated region for block: B:169:0x0378  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x00a5  */
    /* JADX WARNING: Removed duplicated region for block: B:342:0x02bf A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:366:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x0108 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0112  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void resolveSystem(u.e r24, int r25, int r26, int r27) {
        /*
            r23 = this;
            r6 = r24
            r7 = r25
            int r8 = android.view.View.MeasureSpec.getMode(r26)
            int r0 = android.view.View.MeasureSpec.getSize(r26)
            int r9 = android.view.View.MeasureSpec.getMode(r27)
            int r1 = android.view.View.MeasureSpec.getSize(r27)
            int r2 = r23.getPaddingTop()
            r10 = 0
            int r11 = java.lang.Math.max(r10, r2)
            int r2 = r23.getPaddingBottom()
            int r2 = java.lang.Math.max(r10, r2)
            int r3 = r11 + r2
            int r4 = r23.getPaddingWidth()
            r12 = r23
            androidx.constraintlayout.widget.f r5 = r12.mMeasurer
            r5.f2670b = r11
            r5.f2671c = r2
            r5.f2672d = r4
            r5.f2673e = r3
            r2 = r26
            r5.f2674f = r2
            r2 = r27
            r5.g = r2
            int r2 = r23.getPaddingStart()
            int r2 = java.lang.Math.max(r10, r2)
            int r5 = r23.getPaddingEnd()
            int r5 = java.lang.Math.max(r10, r5)
            if (r2 > 0) goto L_0x005e
            if (r5 <= 0) goto L_0x0054
            goto L_0x005e
        L_0x0054:
            int r2 = r23.getPaddingLeft()
            int r2 = java.lang.Math.max(r10, r2)
        L_0x005c:
            r13 = r2
            goto L_0x0065
        L_0x005e:
            boolean r13 = r23.isRtl()
            if (r13 == 0) goto L_0x005c
            r13 = r5
        L_0x0065:
            int r14 = r0 - r4
            int r15 = r1 - r3
            r0 = r23
            r1 = r24
            r2 = r8
            r3 = r14
            r4 = r9
            r5 = r15
            r0.setSelfDimensionBehaviour(r1, r2, r3, r4, r5)
            r6.f5616x0 = r13
            r6.f5617y0 = r11
            C0.m r0 = r6.f5610r0
            r0.getClass()
            androidx.constraintlayout.widget.f r1 = r6.f5613u0
            java.util.ArrayList r2 = r6.f5609q0
            int r2 = r2.size()
            int r3 = r24.q()
            int r4 = r24.k()
            r5 = 128(0x80, float:1.794E-43)
            boolean r5 = u.j.c(r7, r5)
            r13 = 64
            if (r5 != 0) goto L_0x00a0
            boolean r7 = u.j.c(r7, r13)
            if (r7 == 0) goto L_0x009e
            goto L_0x00a0
        L_0x009e:
            r7 = r10
            goto L_0x00a1
        L_0x00a0:
            r7 = 1
        L_0x00a1:
            r16 = 0
            if (r7 == 0) goto L_0x0100
            r11 = r10
        L_0x00a6:
            if (r11 >= r2) goto L_0x0100
            java.util.ArrayList r13 = r6.f5609q0
            java.lang.Object r13 = r13.get(r11)
            u.d r13 = (u.d) r13
            r17 = r7
            int[] r7 = r13.f5587p0
            r12 = r7[r10]
            r10 = 3
            if (r12 != r10) goto L_0x00bd
            r12 = 1
        L_0x00ba:
            r18 = 1
            goto L_0x00bf
        L_0x00bd:
            r12 = 0
            goto L_0x00ba
        L_0x00bf:
            r7 = r7[r18]
            if (r7 != r10) goto L_0x00c5
            r7 = 1
            goto L_0x00c6
        L_0x00c5:
            r7 = 0
        L_0x00c6:
            if (r12 == 0) goto L_0x00d2
            if (r7 == 0) goto L_0x00d2
            float r7 = r13.f5554W
            int r7 = (r7 > r16 ? 1 : (r7 == r16 ? 0 : -1))
            if (r7 <= 0) goto L_0x00d2
            r7 = 1
            goto L_0x00d3
        L_0x00d2:
            r7 = 0
        L_0x00d3:
            boolean r10 = r13.x()
            if (r10 == 0) goto L_0x00dd
            if (r7 == 0) goto L_0x00dd
        L_0x00db:
            r7 = 0
            goto L_0x0104
        L_0x00dd:
            boolean r10 = r13.y()
            if (r10 == 0) goto L_0x00e6
            if (r7 == 0) goto L_0x00e6
            goto L_0x00db
        L_0x00e6:
            boolean r7 = r13 instanceof u.g
            if (r7 == 0) goto L_0x00eb
            goto L_0x00db
        L_0x00eb:
            boolean r7 = r13.x()
            if (r7 != 0) goto L_0x00db
            boolean r7 = r13.y()
            if (r7 == 0) goto L_0x00f8
            goto L_0x00db
        L_0x00f8:
            int r11 = r11 + 1
            r12 = r23
            r7 = r17
            r10 = 0
            goto L_0x00a6
        L_0x0100:
            r17 = r7
            r7 = r17
        L_0x0104:
            r10 = 1073741824(0x40000000, float:2.0)
            if (r8 != r10) goto L_0x010a
            if (r9 == r10) goto L_0x010c
        L_0x010a:
            if (r5 == 0) goto L_0x010e
        L_0x010c:
            r11 = 1
            goto L_0x010f
        L_0x010e:
            r11 = 0
        L_0x010f:
            r7 = r7 & r11
            if (r7 == 0) goto L_0x0369
            int[] r13 = r6.f5536C
            r17 = 0
            r11 = r13[r17]
            int r11 = java.lang.Math.min(r11, r14)
            r14 = 1
            r13 = r13[r14]
            int r13 = java.lang.Math.min(r13, r15)
            if (r8 != r10) goto L_0x0132
            int r15 = r24.q()
            if (r15 == r11) goto L_0x0132
            r6.O(r11)
            v.e r11 = r6.f5611s0
            r11.f5792b = r14
        L_0x0132:
            if (r9 != r10) goto L_0x0141
            int r11 = r24.k()
            if (r11 == r13) goto L_0x0141
            r6.L(r13)
            v.e r11 = r6.f5611s0
            r11.f5792b = r14
        L_0x0141:
            v.e r11 = r6.f5611s0
            if (r8 != r10) goto L_0x02cc
            if (r9 != r10) goto L_0x02cc
            r5 = r5 & r14
            boolean r13 = r11.f5792b
            u.e r14 = r11.f5791a
            if (r13 != 0) goto L_0x0155
            boolean r13 = r11.f5793c
            if (r13 == 0) goto L_0x0153
            goto L_0x0155
        L_0x0153:
            r10 = 0
            goto L_0x018c
        L_0x0155:
            java.util.ArrayList r13 = r14.f5609q0
            java.util.Iterator r13 = r13.iterator()
        L_0x015b:
            boolean r15 = r13.hasNext()
            if (r15 == 0) goto L_0x017a
            java.lang.Object r15 = r13.next()
            u.d r15 = (u.d) r15
            r15.h()
            r10 = 0
            r15.f5558a = r10
            v.k r12 = r15.f5564d
            r12.n()
            v.m r12 = r15.f5566e
            r12.m()
            r10 = 1073741824(0x40000000, float:2.0)
            goto L_0x015b
        L_0x017a:
            r10 = 0
            r14.h()
            r14.f5558a = r10
            v.k r12 = r14.f5564d
            r12.n()
            v.m r12 = r14.f5566e
            r12.m()
            r11.f5793c = r10
        L_0x018c:
            u.e r12 = r11.f5794d
            r11.b(r12)
            r14.f5556Y = r10
            r14.f5557Z = r10
            int r12 = r14.j(r10)
            r10 = 1
            int r13 = r14.j(r10)
            boolean r10 = r11.f5792b
            if (r10 == 0) goto L_0x01a5
            r11.c()
        L_0x01a5:
            int r10 = r14.r()
            int r15 = r14.s()
            r19 = r7
            v.k r7 = r14.f5564d
            v.f r7 = r7.f5828h
            r7.d(r10)
            v.m r7 = r14.f5566e
            v.f r7 = r7.f5828h
            r7.d(r15)
            r11.g()
            java.util.ArrayList r7 = r11.f5795e
            r20 = r1
            r1 = 2
            if (r12 == r1) goto L_0x01ce
            if (r13 != r1) goto L_0x01ca
            goto L_0x01ce
        L_0x01ca:
            r21 = r3
        L_0x01cc:
            r1 = 1
            goto L_0x0223
        L_0x01ce:
            if (r5 == 0) goto L_0x01e7
            java.util.Iterator r1 = r7.iterator()
        L_0x01d4:
            boolean r21 = r1.hasNext()
            if (r21 == 0) goto L_0x01e7
            java.lang.Object r21 = r1.next()
            v.o r21 = (v.o) r21
            boolean r21 = r21.k()
            if (r21 != 0) goto L_0x01d4
            r5 = 0
        L_0x01e7:
            if (r5 == 0) goto L_0x0206
            r1 = 2
            if (r12 != r1) goto L_0x0206
            r1 = 1
            r14.M(r1)
            r21 = r3
            r1 = 0
            int r3 = r11.d(r14, r1)
            r14.O(r3)
            v.k r1 = r14.f5564d
            v.g r1 = r1.f5826e
            int r3 = r14.q()
            r1.d(r3)
            goto L_0x0208
        L_0x0206:
            r21 = r3
        L_0x0208:
            if (r5 == 0) goto L_0x01cc
            r1 = 2
            if (r13 != r1) goto L_0x01cc
            r1 = 1
            r14.N(r1)
            int r3 = r11.d(r14, r1)
            r14.L(r3)
            v.m r3 = r14.f5566e
            v.g r3 = r3.f5826e
            int r5 = r14.k()
            r3.d(r5)
        L_0x0223:
            int[] r3 = r14.f5587p0
            r22 = r4
            r5 = 0
            r4 = r3[r5]
            if (r4 == r1) goto L_0x0232
            r1 = 4
            if (r4 != r1) goto L_0x0230
            goto L_0x0232
        L_0x0230:
            r1 = 0
            goto L_0x0269
        L_0x0232:
            int r1 = r14.q()
            int r1 = r1 + r10
            v.k r4 = r14.f5564d
            v.f r4 = r4.f5829i
            r4.d(r1)
            v.k r4 = r14.f5564d
            v.g r4 = r4.f5826e
            int r1 = r1 - r10
            r4.d(r1)
            r11.g()
            r1 = 1
            r3 = r3[r1]
            if (r3 == r1) goto L_0x0251
            r1 = 4
            if (r3 != r1) goto L_0x0265
        L_0x0251:
            int r1 = r14.k()
            int r1 = r1 + r15
            v.m r3 = r14.f5566e
            v.f r3 = r3.f5829i
            r3.d(r1)
            v.m r3 = r14.f5566e
            v.g r3 = r3.f5826e
            int r1 = r1 - r15
            r3.d(r1)
        L_0x0265:
            r11.g()
            r1 = 1
        L_0x0269:
            java.util.Iterator r3 = r7.iterator()
        L_0x026d:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0286
            java.lang.Object r4 = r3.next()
            v.o r4 = (v.o) r4
            u.d r5 = r4.f5823b
            if (r5 != r14) goto L_0x0282
            boolean r5 = r4.g
            if (r5 != 0) goto L_0x0282
            goto L_0x026d
        L_0x0282:
            r4.e()
            goto L_0x026d
        L_0x0286:
            java.util.Iterator r3 = r7.iterator()
        L_0x028a:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x02bf
            java.lang.Object r4 = r3.next()
            v.o r4 = (v.o) r4
            if (r1 != 0) goto L_0x029d
            u.d r5 = r4.f5823b
            if (r5 != r14) goto L_0x029d
            goto L_0x028a
        L_0x029d:
            v.f r5 = r4.f5828h
            boolean r5 = r5.f5806j
            if (r5 != 0) goto L_0x02a5
        L_0x02a3:
            r1 = 0
            goto L_0x02c0
        L_0x02a5:
            v.f r5 = r4.f5829i
            boolean r5 = r5.f5806j
            if (r5 != 0) goto L_0x02b0
            boolean r5 = r4 instanceof v.C0453i
            if (r5 != 0) goto L_0x02b0
            goto L_0x02a3
        L_0x02b0:
            v.g r5 = r4.f5826e
            boolean r5 = r5.f5806j
            if (r5 != 0) goto L_0x028a
            boolean r5 = r4 instanceof v.C0447c
            if (r5 != 0) goto L_0x028a
            boolean r4 = r4 instanceof v.C0453i
            if (r4 != 0) goto L_0x028a
            goto L_0x02a3
        L_0x02bf:
            r1 = 1
        L_0x02c0:
            r14.M(r12)
            r14.N(r13)
            r3 = r1
            r1 = 1073741824(0x40000000, float:2.0)
            r7 = 2
            goto L_0x0359
        L_0x02cc:
            r20 = r1
            r21 = r3
            r22 = r4
            r19 = r7
            boolean r1 = r11.f5792b
            u.e r3 = r11.f5791a
            if (r1 == 0) goto L_0x0329
            java.util.ArrayList r1 = r3.f5609q0
            java.util.Iterator r1 = r1.iterator()
        L_0x02e0:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L_0x0309
            java.lang.Object r4 = r1.next()
            u.d r4 = (u.d) r4
            r4.h()
            r7 = 0
            r4.f5558a = r7
            v.k r10 = r4.f5564d
            v.g r12 = r10.f5826e
            r12.f5806j = r7
            r10.g = r7
            r10.n()
            v.m r4 = r4.f5566e
            v.g r10 = r4.f5826e
            r10.f5806j = r7
            r4.g = r7
            r4.m()
            goto L_0x02e0
        L_0x0309:
            r7 = 0
            r3.h()
            r3.f5558a = r7
            v.k r1 = r3.f5564d
            v.g r4 = r1.f5826e
            r4.f5806j = r7
            r1.g = r7
            r1.n()
            v.m r1 = r3.f5566e
            v.g r4 = r1.f5826e
            r4.f5806j = r7
            r1.g = r7
            r1.m()
            r11.c()
            goto L_0x032a
        L_0x0329:
            r7 = 0
        L_0x032a:
            u.e r1 = r11.f5794d
            r11.b(r1)
            r3.f5556Y = r7
            r3.f5557Z = r7
            v.k r1 = r3.f5564d
            v.f r1 = r1.f5828h
            r1.d(r7)
            v.m r1 = r3.f5566e
            v.f r1 = r1.f5828h
            r1.d(r7)
            r1 = 1073741824(0x40000000, float:2.0)
            if (r8 != r1) goto L_0x034d
            boolean r3 = r6.T(r7, r5)
            r4 = 1
            r3 = r3 & r4
            r7 = r4
            goto L_0x0350
        L_0x034d:
            r4 = 1
            r3 = r4
            r7 = 0
        L_0x0350:
            if (r9 != r1) goto L_0x0359
            boolean r5 = r6.T(r4, r5)
            r3 = r3 & r5
            int r7 = r7 + 1
        L_0x0359:
            if (r3 == 0) goto L_0x0373
            if (r8 != r1) goto L_0x035f
            r4 = 1
            goto L_0x0360
        L_0x035f:
            r4 = 0
        L_0x0360:
            if (r9 != r1) goto L_0x0364
            r1 = 1
            goto L_0x0365
        L_0x0364:
            r1 = 0
        L_0x0365:
            r6.P(r4, r1)
            goto L_0x0373
        L_0x0369:
            r20 = r1
            r21 = r3
            r22 = r4
            r19 = r7
            r3 = 0
            r7 = 0
        L_0x0373:
            if (r3 == 0) goto L_0x0378
            r1 = 2
            if (r7 == r1) goto L_0x061d
        L_0x0378:
            int r1 = r6.f5601D0
            if (r2 <= 0) goto L_0x0445
            java.util.ArrayList r3 = r6.f5609q0
            int r3 = r3.size()
            r4 = 64
            boolean r4 = r6.W(r4)
            androidx.constraintlayout.widget.f r5 = r6.f5613u0
            r7 = 0
        L_0x038b:
            if (r7 >= r3) goto L_0x0419
            java.util.ArrayList r8 = r6.f5609q0
            java.lang.Object r8 = r8.get(r7)
            u.d r8 = (u.d) r8
            boolean r9 = r8 instanceof u.h
            if (r9 == 0) goto L_0x039c
        L_0x0399:
            r9 = 3
            goto L_0x0415
        L_0x039c:
            boolean r9 = r8 instanceof u.C0415a
            if (r9 == 0) goto L_0x03a1
            goto L_0x0399
        L_0x03a1:
            boolean r9 = r8.F
            if (r9 == 0) goto L_0x03a6
            goto L_0x0399
        L_0x03a6:
            if (r4 == 0) goto L_0x03bd
            v.k r9 = r8.f5564d
            if (r9 == 0) goto L_0x03bd
            v.m r10 = r8.f5566e
            if (r10 == 0) goto L_0x03bd
            v.g r9 = r9.f5826e
            boolean r9 = r9.f5806j
            if (r9 == 0) goto L_0x03bd
            v.g r9 = r10.f5826e
            boolean r9 = r9.f5806j
            if (r9 == 0) goto L_0x03bd
            goto L_0x0399
        L_0x03bd:
            r9 = 0
            int r10 = r8.j(r9)
            r9 = 1
            int r11 = r8.j(r9)
            r12 = 3
            if (r10 != r12) goto L_0x03d6
            int r13 = r8.f5589r
            if (r13 == r9) goto L_0x03d6
            if (r11 != r12) goto L_0x03d6
            int r12 = r8.f5590s
            if (r12 == r9) goto L_0x03d6
            r12 = r9
            goto L_0x03d7
        L_0x03d6:
            r12 = 0
        L_0x03d7:
            if (r12 != 0) goto L_0x040d
            boolean r13 = r6.W(r9)
            if (r13 == 0) goto L_0x040d
            boolean r9 = r8 instanceof u.g
            if (r9 != 0) goto L_0x040d
            r9 = 3
            if (r10 != r9) goto L_0x03f3
            int r13 = r8.f5589r
            if (r13 != 0) goto L_0x03f3
            if (r11 == r9) goto L_0x03f3
            boolean r13 = r8.x()
            if (r13 != 0) goto L_0x03f3
            r12 = 1
        L_0x03f3:
            if (r11 != r9) goto L_0x0402
            int r13 = r8.f5590s
            if (r13 != 0) goto L_0x0402
            if (r10 == r9) goto L_0x0402
            boolean r13 = r8.x()
            if (r13 != 0) goto L_0x0402
            r12 = 1
        L_0x0402:
            if (r10 == r9) goto L_0x0406
            if (r11 != r9) goto L_0x040e
        L_0x0406:
            float r10 = r8.f5554W
            int r10 = (r10 > r16 ? 1 : (r10 == r16 ? 0 : -1))
            if (r10 <= 0) goto L_0x040e
            goto L_0x0415
        L_0x040d:
            r9 = 3
        L_0x040e:
            if (r12 == 0) goto L_0x0411
            goto L_0x0415
        L_0x0411:
            r10 = 0
            r0.G0(r10, r5, r8)
        L_0x0415:
            int r7 = r7 + 1
            goto L_0x038b
        L_0x0419:
            androidx.constraintlayout.widget.ConstraintLayout r3 = r5.f2669a
            int r4 = r3.getChildCount()
            r5 = 0
        L_0x0420:
            if (r5 >= r4) goto L_0x0428
            r3.getChildAt(r5)
            int r5 = r5 + 1
            goto L_0x0420
        L_0x0428:
            java.util.ArrayList r4 = r3.mConstraintHelpers
            int r4 = r4.size()
            if (r4 <= 0) goto L_0x0445
            r5 = 0
        L_0x0433:
            if (r5 >= r4) goto L_0x0445
            java.util.ArrayList r7 = r3.mConstraintHelpers
            java.lang.Object r7 = r7.get(r5)
            androidx.constraintlayout.widget.c r7 = (androidx.constraintlayout.widget.c) r7
            r7.getClass()
            int r5 = r5 + 1
            goto L_0x0433
        L_0x0445:
            r0.c1(r6)
            java.lang.Object r3 = r0.f145b
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            int r4 = r3.size()
            r5 = r21
            r7 = r22
            if (r2 <= 0) goto L_0x045b
            r2 = 0
            r0.W0(r6, r2, r5, r7)
            goto L_0x045c
        L_0x045b:
            r2 = 0
        L_0x045c:
            if (r4 <= 0) goto L_0x0612
            int[] r8 = r6.f5587p0
            r9 = r8[r2]
            r10 = 2
            if (r9 != r10) goto L_0x0468
            r9 = 1
        L_0x0466:
            r11 = 1
            goto L_0x046a
        L_0x0468:
            r9 = r2
            goto L_0x0466
        L_0x046a:
            r8 = r8[r11]
            if (r8 != r10) goto L_0x0470
            r8 = 1
            goto L_0x0471
        L_0x0470:
            r8 = r2
        L_0x0471:
            int r10 = r24.q()
            java.lang.Object r11 = r0.f147d
            u.e r11 = (u.e) r11
            int r12 = r11.f5561b0
            int r10 = java.lang.Math.max(r10, r12)
            int r12 = r24.k()
            int r11 = r11.f5563c0
            int r11 = java.lang.Math.max(r12, r11)
            r12 = r2
            r17 = r12
        L_0x048c:
            if (r12 >= r4) goto L_0x0520
            java.lang.Object r14 = r3.get(r12)
            u.d r14 = (u.d) r14
            boolean r15 = r14 instanceof u.g
            if (r15 != 0) goto L_0x04a0
            r16 = r1
            r21 = r5
            r13 = r20
            goto L_0x0515
        L_0x04a0:
            int r15 = r14.q()
            int r2 = r14.k()
            r16 = r1
            r13 = r20
            r1 = 1
            boolean r20 = r0.G0(r1, r13, r14)
            r1 = r17 | r20
            r26 = r1
            int r1 = r14.q()
            r21 = r5
            int r5 = r14.k()
            if (r1 == r15) goto L_0x04e6
            r14.O(r1)
            if (r9 == 0) goto L_0x04e4
            int r1 = r14.r()
            int r15 = r14.f5552U
            int r1 = r1 + r15
            if (r1 <= r10) goto L_0x04e4
            int r1 = r14.r()
            int r15 = r14.f5552U
            int r1 = r1 + r15
            r15 = 4
            u.c r17 = r14.i(r15)
            int r15 = r17.e()
            int r15 = r15 + r1
            int r10 = java.lang.Math.max(r10, r15)
        L_0x04e4:
            r1 = 1
            goto L_0x04e8
        L_0x04e6:
            r1 = r26
        L_0x04e8:
            if (r5 == r2) goto L_0x050e
            r14.L(r5)
            if (r8 == 0) goto L_0x050d
            int r1 = r14.s()
            int r2 = r14.f5553V
            int r1 = r1 + r2
            if (r1 <= r11) goto L_0x050d
            int r1 = r14.s()
            int r2 = r14.f5553V
            int r1 = r1 + r2
            r2 = 5
            u.c r2 = r14.i(r2)
            int r2 = r2.e()
            int r2 = r2 + r1
            int r11 = java.lang.Math.max(r11, r2)
        L_0x050d:
            r1 = 1
        L_0x050e:
            u.g r14 = (u.g) r14
            boolean r2 = r14.f5668y0
            r1 = r1 | r2
            r17 = r1
        L_0x0515:
            int r12 = r12 + 1
            r20 = r13
            r1 = r16
            r5 = r21
            r2 = 0
            goto L_0x048c
        L_0x0520:
            r16 = r1
            r21 = r5
            r13 = r20
            r1 = 0
            r2 = 2
        L_0x0528:
            if (r1 >= r2) goto L_0x060f
            r5 = 0
        L_0x052b:
            if (r5 >= r4) goto L_0x05f7
            java.lang.Object r12 = r3.get(r5)
            u.d r12 = (u.d) r12
            boolean r14 = r12 instanceof u.i
            if (r14 == 0) goto L_0x053b
            boolean r14 = r12 instanceof u.g
            if (r14 == 0) goto L_0x055e
        L_0x053b:
            boolean r14 = r12 instanceof u.h
            if (r14 == 0) goto L_0x0540
            goto L_0x055e
        L_0x0540:
            int r14 = r12.f5570g0
            r15 = 8
            if (r14 != r15) goto L_0x0547
            goto L_0x055e
        L_0x0547:
            if (r19 == 0) goto L_0x055a
            v.k r14 = r12.f5564d
            v.g r14 = r14.f5826e
            boolean r14 = r14.f5806j
            if (r14 == 0) goto L_0x055a
            v.m r14 = r12.f5566e
            v.g r14 = r14.f5826e
            boolean r14 = r14.f5806j
            if (r14 == 0) goto L_0x055a
            goto L_0x055e
        L_0x055a:
            boolean r14 = r12 instanceof u.g
            if (r14 == 0) goto L_0x0566
        L_0x055e:
            r26 = r3
            r20 = r4
            r4 = 5
            r14 = 4
            goto L_0x05ee
        L_0x0566:
            int r14 = r12.q()
            int r15 = r12.k()
            int r2 = r12.f5559a0
            r26 = r3
            r3 = 1
            if (r1 != r3) goto L_0x0576
            r3 = 2
        L_0x0576:
            boolean r3 = r0.G0(r3, r13, r12)
            r3 = r17 | r3
            r17 = r3
            int r3 = r12.q()
            r20 = r4
            int r4 = r12.k()
            if (r3 == r14) goto L_0x05b3
            r12.O(r3)
            if (r9 == 0) goto L_0x05af
            int r3 = r12.r()
            int r14 = r12.f5552U
            int r3 = r3 + r14
            if (r3 <= r10) goto L_0x05af
            int r3 = r12.r()
            int r14 = r12.f5552U
            int r3 = r3 + r14
            r14 = 4
            u.c r17 = r12.i(r14)
            int r17 = r17.e()
            int r3 = r17 + r3
            int r10 = java.lang.Math.max(r10, r3)
            goto L_0x05b0
        L_0x05af:
            r14 = 4
        L_0x05b0:
            r18 = 1
            goto L_0x05b6
        L_0x05b3:
            r14 = 4
            r18 = r17
        L_0x05b6:
            if (r4 == r15) goto L_0x05e0
            r12.L(r4)
            if (r8 == 0) goto L_0x05dc
            int r3 = r12.s()
            int r4 = r12.f5553V
            int r3 = r3 + r4
            if (r3 <= r11) goto L_0x05dc
            int r3 = r12.s()
            int r4 = r12.f5553V
            int r3 = r3 + r4
            r4 = 5
            u.c r15 = r12.i(r4)
            int r15 = r15.e()
            int r15 = r15 + r3
            int r11 = java.lang.Math.max(r11, r15)
            goto L_0x05dd
        L_0x05dc:
            r4 = 5
        L_0x05dd:
            r18 = 1
            goto L_0x05e1
        L_0x05e0:
            r4 = 5
        L_0x05e1:
            boolean r3 = r12.f5538E
            if (r3 == 0) goto L_0x05ec
            int r3 = r12.f5559a0
            if (r2 == r3) goto L_0x05ec
            r17 = 1
            goto L_0x05ee
        L_0x05ec:
            r17 = r18
        L_0x05ee:
            int r5 = r5 + 1
            r3 = r26
            r4 = r20
            r2 = 2
            goto L_0x052b
        L_0x05f7:
            r26 = r3
            r20 = r4
            r4 = 5
            r14 = 4
            if (r17 == 0) goto L_0x060f
            int r1 = r1 + 1
            r2 = r21
            r0.W0(r6, r1, r2, r7)
            r3 = r26
            r4 = r20
            r2 = 2
            r17 = 0
            goto L_0x0528
        L_0x060f:
            r0 = r16
            goto L_0x0613
        L_0x0612:
            r0 = r1
        L_0x0613:
            r6.f5601D0 = r0
            r0 = 512(0x200, float:7.175E-43)
            boolean r0 = r6.W(r0)
            s.c.f5362q = r0
        L_0x061d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.resolveSystem(u.e, int, int, int):void");
    }

    public void setConstraintSet(q qVar) {
        this.mConstraintSet = qVar;
    }

    public void setDesignInformation(int i2, Object obj, Object obj2) {
        if (i2 == 0 && (obj instanceof String) && (obj2 instanceof Integer)) {
            if (this.mDesignIds == null) {
                this.mDesignIds = new HashMap<>();
            }
            String str = (String) obj;
            int indexOf = str.indexOf("/");
            if (indexOf != -1) {
                str = str.substring(indexOf + 1);
            }
            Integer num = (Integer) obj2;
            num.intValue();
            this.mDesignIds.put(str, num);
        }
    }

    public void setId(int i2) {
        this.mChildrenByIds.remove(getId());
        super.setId(i2);
        this.mChildrenByIds.put(getId(), this);
    }

    public void setMaxHeight(int i2) {
        if (i2 != this.mMaxHeight) {
            this.mMaxHeight = i2;
            requestLayout();
        }
    }

    public void setMaxWidth(int i2) {
        if (i2 != this.mMaxWidth) {
            this.mMaxWidth = i2;
            requestLayout();
        }
    }

    public void setMinHeight(int i2) {
        if (i2 != this.mMinHeight) {
            this.mMinHeight = i2;
            requestLayout();
        }
    }

    public void setMinWidth(int i2) {
        if (i2 != this.mMinWidth) {
            this.mMinWidth = i2;
            requestLayout();
        }
    }

    public void setOnConstraintsChanged(r rVar) {
        j jVar = this.mConstraintLayoutSpec;
        if (jVar != null) {
            jVar.getClass();
        }
    }

    public void setOptimizationLevel(int i2) {
        this.mOptimizationLevel = i2;
        e eVar = this.mLayoutWidget;
        eVar.f5601D0 = i2;
        c.f5362q = eVar.W(UserVerificationMethods.USER_VERIFY_NONE);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x002e, code lost:
        if (r2 == 0) goto L_0x0024;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x004d, code lost:
        if (r2 == 0) goto L_0x0044;
     */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x004d  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0085  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0088  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x008f  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0092  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void setSelfDimensionBehaviour(u.e r9, int r10, int r11, int r12, int r13) {
        /*
            r8 = this;
            androidx.constraintlayout.widget.f r0 = r8.mMeasurer
            int r1 = r0.f2673e
            int r0 = r0.f2672d
            int r2 = r8.getChildCount()
            r3 = 0
            r4 = 1
            r5 = 1073741824(0x40000000, float:2.0)
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = 2
            if (r10 == r6) goto L_0x002e
            if (r10 == 0) goto L_0x0022
            if (r10 == r5) goto L_0x001a
            r11 = r3
        L_0x0018:
            r10 = r4
            goto L_0x0031
        L_0x001a:
            int r10 = r8.mMaxWidth
            int r10 = r10 - r0
            int r11 = java.lang.Math.min(r10, r11)
            goto L_0x0018
        L_0x0022:
            if (r2 != 0) goto L_0x002c
        L_0x0024:
            int r10 = r8.mMinWidth
            int r11 = java.lang.Math.max(r3, r10)
        L_0x002a:
            r10 = r7
            goto L_0x0031
        L_0x002c:
            r11 = r3
            goto L_0x002a
        L_0x002e:
            if (r2 != 0) goto L_0x002a
            goto L_0x0024
        L_0x0031:
            if (r12 == r6) goto L_0x004d
            if (r12 == 0) goto L_0x0042
            if (r12 == r5) goto L_0x003a
            r13 = r3
        L_0x0038:
            r7 = r4
            goto L_0x0050
        L_0x003a:
            int r12 = r8.mMaxHeight
            int r12 = r12 - r1
            int r13 = java.lang.Math.min(r12, r13)
            goto L_0x0038
        L_0x0042:
            if (r2 != 0) goto L_0x004b
        L_0x0044:
            int r12 = r8.mMinHeight
            int r13 = java.lang.Math.max(r3, r12)
            goto L_0x0050
        L_0x004b:
            r13 = r3
            goto L_0x0050
        L_0x004d:
            if (r2 != 0) goto L_0x0050
            goto L_0x0044
        L_0x0050:
            int r12 = r9.q()
            if (r11 != r12) goto L_0x005c
            int r12 = r9.k()
            if (r13 == r12) goto L_0x0060
        L_0x005c:
            v.e r12 = r9.f5611s0
            r12.f5793c = r4
        L_0x0060:
            r9.f5556Y = r3
            r9.f5557Z = r3
            int r12 = r8.mMaxWidth
            int r12 = r12 - r0
            int[] r2 = r9.f5536C
            r2[r3] = r12
            int r12 = r8.mMaxHeight
            int r12 = r12 - r1
            r2[r4] = r12
            r9.f5561b0 = r3
            r9.f5563c0 = r3
            r9.M(r10)
            r9.O(r11)
            r9.N(r7)
            r9.L(r13)
            int r10 = r8.mMinWidth
            int r10 = r10 - r0
            if (r10 >= 0) goto L_0x0088
            r9.f5561b0 = r3
            goto L_0x008a
        L_0x0088:
            r9.f5561b0 = r10
        L_0x008a:
            int r10 = r8.mMinHeight
            int r10 = r10 - r1
            if (r10 >= 0) goto L_0x0092
            r9.f5563c0 = r3
            goto L_0x0094
        L_0x0092:
            r9.f5563c0 = r10
        L_0x0094:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.setSelfDimensionBehaviour(u.e, int, int, int, int):void");
    }

    public void setState(int i2, int i3, int i4) {
        q qVar;
        Object obj;
        q qVar2;
        j jVar = this.mConstraintLayoutSpec;
        if (jVar != null) {
            float f2 = (float) i3;
            float f3 = (float) i4;
            int i5 = jVar.f2687b;
            SparseArray sparseArray = jVar.f2689d;
            int i6 = 0;
            ConstraintLayout constraintLayout = jVar.f2686a;
            if (i5 == i2) {
                if (i2 == -1) {
                    obj = sparseArray.valueAt(0);
                } else {
                    obj = sparseArray.get(i5);
                }
                h hVar = (h) obj;
                int i7 = jVar.f2688c;
                if (i7 == -1 || !((i) hVar.f2677b.get(i7)).a(f2, f3)) {
                    while (true) {
                        ArrayList arrayList = hVar.f2677b;
                        if (i6 >= arrayList.size()) {
                            i6 = -1;
                            break;
                        } else if (((i) arrayList.get(i6)).a(f2, f3)) {
                            break;
                        } else {
                            i6++;
                        }
                    }
                    if (jVar.f2688c != i6) {
                        ArrayList arrayList2 = hVar.f2677b;
                        if (i6 == -1) {
                            qVar2 = null;
                        } else {
                            qVar2 = ((i) arrayList2.get(i6)).f2685f;
                        }
                        if (i6 != -1) {
                            int i8 = ((i) arrayList2.get(i6)).f2684e;
                        }
                        if (qVar2 != null) {
                            jVar.f2688c = i6;
                            qVar2.a(constraintLayout);
                        } else {
                            return;
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            } else {
                jVar.f2687b = i2;
                h hVar2 = (h) sparseArray.get(i2);
                while (true) {
                    ArrayList arrayList3 = hVar2.f2677b;
                    if (i6 >= arrayList3.size()) {
                        i6 = -1;
                        break;
                    } else if (((i) arrayList3.get(i6)).a(f2, f3)) {
                        break;
                    } else {
                        i6++;
                    }
                }
                ArrayList arrayList4 = hVar2.f2677b;
                if (i6 == -1) {
                    qVar = hVar2.f2679d;
                } else {
                    qVar = ((i) arrayList4.get(i6)).f2685f;
                }
                if (i6 != -1) {
                    int i9 = ((i) arrayList4.get(i6)).f2684e;
                }
                if (qVar == null) {
                    Log.v("ConstraintLayoutStates", "NO Constraint set found ! id=" + i2 + ", dim =" + f2 + ", " + f3);
                    return;
                }
                jVar.f2688c = i6;
                qVar.a(constraintLayout);
            }
            constraintLayout.setConstraintSet((q) null);
            constraintLayout.requestLayout();
        }
    }

    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        a(attributeSet, i2);
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [androidx.constraintlayout.widget.e, android.view.ViewGroup$MarginLayoutParams] */
    public e generateDefaultLayoutParams() {
        ? marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        marginLayoutParams.f2629a = -1;
        marginLayoutParams.f2631b = -1;
        marginLayoutParams.f2633c = -1.0f;
        marginLayoutParams.f2635d = USE_CONSTRAINTS_HELPER;
        marginLayoutParams.f2637e = -1;
        marginLayoutParams.f2639f = -1;
        marginLayoutParams.g = -1;
        marginLayoutParams.f2642h = -1;
        marginLayoutParams.f2644i = -1;
        marginLayoutParams.f2646j = -1;
        marginLayoutParams.f2648k = -1;
        marginLayoutParams.f2650l = -1;
        marginLayoutParams.f2652m = -1;
        marginLayoutParams.n = -1;
        marginLayoutParams.f2655o = -1;
        marginLayoutParams.f2657p = -1;
        marginLayoutParams.f2659q = 0;
        marginLayoutParams.f2660r = 0.0f;
        marginLayoutParams.f2661s = -1;
        marginLayoutParams.f2662t = -1;
        marginLayoutParams.f2663u = -1;
        marginLayoutParams.f2664v = -1;
        marginLayoutParams.f2665w = Integer.MIN_VALUE;
        marginLayoutParams.f2666x = Integer.MIN_VALUE;
        marginLayoutParams.f2667y = Integer.MIN_VALUE;
        marginLayoutParams.f2668z = Integer.MIN_VALUE;
        marginLayoutParams.f2605A = Integer.MIN_VALUE;
        marginLayoutParams.f2606B = Integer.MIN_VALUE;
        marginLayoutParams.f2607C = Integer.MIN_VALUE;
        marginLayoutParams.f2608D = 0;
        marginLayoutParams.f2609E = 0.5f;
        marginLayoutParams.F = 0.5f;
        marginLayoutParams.f2610G = null;
        marginLayoutParams.f2611H = -1.0f;
        marginLayoutParams.f2612I = -1.0f;
        marginLayoutParams.f2613J = 0;
        marginLayoutParams.f2614K = 0;
        marginLayoutParams.f2615L = 0;
        marginLayoutParams.f2616M = 0;
        marginLayoutParams.f2617N = 0;
        marginLayoutParams.f2618O = 0;
        marginLayoutParams.f2619P = 0;
        marginLayoutParams.f2620Q = 0;
        marginLayoutParams.f2621R = 1.0f;
        marginLayoutParams.S = 1.0f;
        marginLayoutParams.f2622T = -1;
        marginLayoutParams.f2623U = -1;
        marginLayoutParams.f2624V = -1;
        marginLayoutParams.f2625W = false;
        marginLayoutParams.f2626X = false;
        marginLayoutParams.f2627Y = null;
        marginLayoutParams.f2628Z = 0;
        marginLayoutParams.f2630a0 = USE_CONSTRAINTS_HELPER;
        marginLayoutParams.f2632b0 = USE_CONSTRAINTS_HELPER;
        marginLayoutParams.f2634c0 = false;
        marginLayoutParams.f2636d0 = false;
        marginLayoutParams.f2638e0 = false;
        marginLayoutParams.f2640f0 = -1;
        marginLayoutParams.f2641g0 = -1;
        marginLayoutParams.f2643h0 = -1;
        marginLayoutParams.f2645i0 = -1;
        marginLayoutParams.f2647j0 = Integer.MIN_VALUE;
        marginLayoutParams.f2649k0 = Integer.MIN_VALUE;
        marginLayoutParams.f2651l0 = 0.5f;
        marginLayoutParams.f2658p0 = new u.d();
        return marginLayoutParams;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [androidx.constraintlayout.widget.e, android.view.ViewGroup$LayoutParams, android.view.ViewGroup$MarginLayoutParams] */
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        ? marginLayoutParams = new ViewGroup.MarginLayoutParams(layoutParams);
        marginLayoutParams.f2629a = -1;
        marginLayoutParams.f2631b = -1;
        marginLayoutParams.f2633c = -1.0f;
        marginLayoutParams.f2635d = USE_CONSTRAINTS_HELPER;
        marginLayoutParams.f2637e = -1;
        marginLayoutParams.f2639f = -1;
        marginLayoutParams.g = -1;
        marginLayoutParams.f2642h = -1;
        marginLayoutParams.f2644i = -1;
        marginLayoutParams.f2646j = -1;
        marginLayoutParams.f2648k = -1;
        marginLayoutParams.f2650l = -1;
        marginLayoutParams.f2652m = -1;
        marginLayoutParams.n = -1;
        marginLayoutParams.f2655o = -1;
        marginLayoutParams.f2657p = -1;
        marginLayoutParams.f2659q = 0;
        marginLayoutParams.f2660r = 0.0f;
        marginLayoutParams.f2661s = -1;
        marginLayoutParams.f2662t = -1;
        marginLayoutParams.f2663u = -1;
        marginLayoutParams.f2664v = -1;
        marginLayoutParams.f2665w = Integer.MIN_VALUE;
        marginLayoutParams.f2666x = Integer.MIN_VALUE;
        marginLayoutParams.f2667y = Integer.MIN_VALUE;
        marginLayoutParams.f2668z = Integer.MIN_VALUE;
        marginLayoutParams.f2605A = Integer.MIN_VALUE;
        marginLayoutParams.f2606B = Integer.MIN_VALUE;
        marginLayoutParams.f2607C = Integer.MIN_VALUE;
        marginLayoutParams.f2608D = 0;
        marginLayoutParams.f2609E = 0.5f;
        marginLayoutParams.F = 0.5f;
        marginLayoutParams.f2610G = null;
        marginLayoutParams.f2611H = -1.0f;
        marginLayoutParams.f2612I = -1.0f;
        marginLayoutParams.f2613J = 0;
        marginLayoutParams.f2614K = 0;
        marginLayoutParams.f2615L = 0;
        marginLayoutParams.f2616M = 0;
        marginLayoutParams.f2617N = 0;
        marginLayoutParams.f2618O = 0;
        marginLayoutParams.f2619P = 0;
        marginLayoutParams.f2620Q = 0;
        marginLayoutParams.f2621R = 1.0f;
        marginLayoutParams.S = 1.0f;
        marginLayoutParams.f2622T = -1;
        marginLayoutParams.f2623U = -1;
        marginLayoutParams.f2624V = -1;
        marginLayoutParams.f2625W = false;
        marginLayoutParams.f2626X = false;
        marginLayoutParams.f2627Y = null;
        marginLayoutParams.f2628Z = 0;
        marginLayoutParams.f2630a0 = USE_CONSTRAINTS_HELPER;
        marginLayoutParams.f2632b0 = USE_CONSTRAINTS_HELPER;
        marginLayoutParams.f2634c0 = false;
        marginLayoutParams.f2636d0 = false;
        marginLayoutParams.f2638e0 = false;
        marginLayoutParams.f2640f0 = -1;
        marginLayoutParams.f2641g0 = -1;
        marginLayoutParams.f2643h0 = -1;
        marginLayoutParams.f2645i0 = -1;
        marginLayoutParams.f2647j0 = Integer.MIN_VALUE;
        marginLayoutParams.f2649k0 = Integer.MIN_VALUE;
        marginLayoutParams.f2651l0 = 0.5f;
        marginLayoutParams.f2658p0 = new u.d();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.leftMargin = marginLayoutParams2.leftMargin;
            marginLayoutParams.rightMargin = marginLayoutParams2.rightMargin;
            marginLayoutParams.topMargin = marginLayoutParams2.topMargin;
            marginLayoutParams.bottomMargin = marginLayoutParams2.bottomMargin;
            marginLayoutParams.setMarginStart(marginLayoutParams2.getMarginStart());
            marginLayoutParams.setMarginEnd(marginLayoutParams2.getMarginEnd());
        }
        if (layoutParams instanceof e) {
            e eVar = (e) layoutParams;
            marginLayoutParams.f2629a = eVar.f2629a;
            marginLayoutParams.f2631b = eVar.f2631b;
            marginLayoutParams.f2633c = eVar.f2633c;
            marginLayoutParams.f2635d = eVar.f2635d;
            marginLayoutParams.f2637e = eVar.f2637e;
            marginLayoutParams.f2639f = eVar.f2639f;
            marginLayoutParams.g = eVar.g;
            marginLayoutParams.f2642h = eVar.f2642h;
            marginLayoutParams.f2644i = eVar.f2644i;
            marginLayoutParams.f2646j = eVar.f2646j;
            marginLayoutParams.f2648k = eVar.f2648k;
            marginLayoutParams.f2650l = eVar.f2650l;
            marginLayoutParams.f2652m = eVar.f2652m;
            marginLayoutParams.n = eVar.n;
            marginLayoutParams.f2655o = eVar.f2655o;
            marginLayoutParams.f2657p = eVar.f2657p;
            marginLayoutParams.f2659q = eVar.f2659q;
            marginLayoutParams.f2660r = eVar.f2660r;
            marginLayoutParams.f2661s = eVar.f2661s;
            marginLayoutParams.f2662t = eVar.f2662t;
            marginLayoutParams.f2663u = eVar.f2663u;
            marginLayoutParams.f2664v = eVar.f2664v;
            marginLayoutParams.f2665w = eVar.f2665w;
            marginLayoutParams.f2666x = eVar.f2666x;
            marginLayoutParams.f2667y = eVar.f2667y;
            marginLayoutParams.f2668z = eVar.f2668z;
            marginLayoutParams.f2605A = eVar.f2605A;
            marginLayoutParams.f2606B = eVar.f2606B;
            marginLayoutParams.f2607C = eVar.f2607C;
            marginLayoutParams.f2608D = eVar.f2608D;
            marginLayoutParams.f2609E = eVar.f2609E;
            marginLayoutParams.F = eVar.F;
            marginLayoutParams.f2610G = eVar.f2610G;
            marginLayoutParams.f2611H = eVar.f2611H;
            marginLayoutParams.f2612I = eVar.f2612I;
            marginLayoutParams.f2613J = eVar.f2613J;
            marginLayoutParams.f2614K = eVar.f2614K;
            marginLayoutParams.f2625W = eVar.f2625W;
            marginLayoutParams.f2626X = eVar.f2626X;
            marginLayoutParams.f2615L = eVar.f2615L;
            marginLayoutParams.f2616M = eVar.f2616M;
            marginLayoutParams.f2617N = eVar.f2617N;
            marginLayoutParams.f2619P = eVar.f2619P;
            marginLayoutParams.f2618O = eVar.f2618O;
            marginLayoutParams.f2620Q = eVar.f2620Q;
            marginLayoutParams.f2621R = eVar.f2621R;
            marginLayoutParams.S = eVar.S;
            marginLayoutParams.f2622T = eVar.f2622T;
            marginLayoutParams.f2623U = eVar.f2623U;
            marginLayoutParams.f2624V = eVar.f2624V;
            marginLayoutParams.f2630a0 = eVar.f2630a0;
            marginLayoutParams.f2632b0 = eVar.f2632b0;
            marginLayoutParams.f2634c0 = eVar.f2634c0;
            marginLayoutParams.f2636d0 = eVar.f2636d0;
            marginLayoutParams.f2640f0 = eVar.f2640f0;
            marginLayoutParams.f2641g0 = eVar.f2641g0;
            marginLayoutParams.f2643h0 = eVar.f2643h0;
            marginLayoutParams.f2645i0 = eVar.f2645i0;
            marginLayoutParams.f2647j0 = eVar.f2647j0;
            marginLayoutParams.f2649k0 = eVar.f2649k0;
            marginLayoutParams.f2651l0 = eVar.f2651l0;
            marginLayoutParams.f2627Y = eVar.f2627Y;
            marginLayoutParams.f2628Z = eVar.f2628Z;
            marginLayoutParams.f2658p0 = eVar.f2658p0;
        }
        return marginLayoutParams;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [androidx.constraintlayout.widget.e, android.view.ViewGroup$MarginLayoutParams, java.lang.Object] */
    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x01e4, code lost:
        android.util.Log.e(TAG, r7);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public androidx.constraintlayout.widget.e generateLayoutParams(android.util.AttributeSet r13) {
        /*
            r12 = this;
            androidx.constraintlayout.widget.e r0 = new androidx.constraintlayout.widget.e
            android.content.Context r1 = r12.getContext()
            r0.<init>(r1, r13)
            r2 = -1
            r0.f2629a = r2
            r0.f2631b = r2
            r3 = -1082130432(0xffffffffbf800000, float:-1.0)
            r0.f2633c = r3
            r4 = 1
            r0.f2635d = r4
            r0.f2637e = r2
            r0.f2639f = r2
            r0.g = r2
            r0.f2642h = r2
            r0.f2644i = r2
            r0.f2646j = r2
            r0.f2648k = r2
            r0.f2650l = r2
            r0.f2652m = r2
            r0.n = r2
            r0.f2655o = r2
            r0.f2657p = r2
            r5 = 0
            r0.f2659q = r5
            r6 = 0
            r0.f2660r = r6
            r0.f2661s = r2
            r0.f2662t = r2
            r0.f2663u = r2
            r0.f2664v = r2
            r7 = -2147483648(0xffffffff80000000, float:-0.0)
            r0.f2665w = r7
            r0.f2666x = r7
            r0.f2667y = r7
            r0.f2668z = r7
            r0.f2605A = r7
            r0.f2606B = r7
            r0.f2607C = r7
            r0.f2608D = r5
            r8 = 1056964608(0x3f000000, float:0.5)
            r0.f2609E = r8
            r0.F = r8
            r9 = 0
            r0.f2610G = r9
            r0.f2611H = r3
            r0.f2612I = r3
            r0.f2613J = r5
            r0.f2614K = r5
            r0.f2615L = r5
            r0.f2616M = r5
            r0.f2617N = r5
            r0.f2618O = r5
            r0.f2619P = r5
            r0.f2620Q = r5
            r3 = 1065353216(0x3f800000, float:1.0)
            r0.f2621R = r3
            r0.S = r3
            r0.f2622T = r2
            r0.f2623U = r2
            r0.f2624V = r2
            r0.f2625W = r5
            r0.f2626X = r5
            r0.f2627Y = r9
            r0.f2628Z = r5
            r0.f2630a0 = r4
            r0.f2632b0 = r4
            r0.f2634c0 = r5
            r0.f2636d0 = r5
            r0.f2638e0 = r5
            r0.f2640f0 = r2
            r0.f2641g0 = r2
            r0.f2643h0 = r2
            r0.f2645i0 = r2
            r0.f2647j0 = r7
            r0.f2649k0 = r7
            r0.f2651l0 = r8
            u.d r3 = new u.d
            r3.<init>()
            r0.f2658p0 = r3
            int[] r3 = androidx.constraintlayout.widget.u.f2805b
            android.content.res.TypedArray r13 = r1.obtainStyledAttributes(r13, r3)
            int r1 = r13.getIndexCount()
            r3 = r5
        L_0x00a8:
            if (r3 >= r1) goto L_0x0396
            int r7 = r13.getIndex(r3)
            android.util.SparseIntArray r8 = androidx.constraintlayout.widget.d.f2604a
            int r8 = r8.get(r7)
            java.lang.String r9 = "ConstraintLayout"
            r10 = 2
            r11 = -2
            switch(r8) {
                case 1: goto L_0x038a;
                case 2: goto L_0x0379;
                case 3: goto L_0x0370;
                case 4: goto L_0x035b;
                case 5: goto L_0x0352;
                case 6: goto L_0x0349;
                case 7: goto L_0x0340;
                case 8: goto L_0x032f;
                case 9: goto L_0x031e;
                case 10: goto L_0x030c;
                case 11: goto L_0x02fa;
                case 12: goto L_0x02e8;
                case 13: goto L_0x02d6;
                case 14: goto L_0x02c4;
                case 15: goto L_0x02b2;
                case 16: goto L_0x02a0;
                case 17: goto L_0x028e;
                case 18: goto L_0x027c;
                case 19: goto L_0x026a;
                case 20: goto L_0x0258;
                case 21: goto L_0x024e;
                case 22: goto L_0x0244;
                case 23: goto L_0x023a;
                case 24: goto L_0x0230;
                case 25: goto L_0x0226;
                case 26: goto L_0x021c;
                case 27: goto L_0x0212;
                case 28: goto L_0x0208;
                case 29: goto L_0x01fe;
                case 30: goto L_0x01f4;
                case 31: goto L_0x01e9;
                case 32: goto L_0x01da;
                case 33: goto L_0x01c4;
                case 34: goto L_0x01ae;
                case 35: goto L_0x019e;
                case 36: goto L_0x0188;
                case 37: goto L_0x0172;
                case 38: goto L_0x0162;
                default: goto L_0x00bb;
            }
        L_0x00bb:
            switch(r8) {
                case 44: goto L_0x0159;
                case 45: goto L_0x014f;
                case 46: goto L_0x0145;
                case 47: goto L_0x013d;
                case 48: goto L_0x0135;
                case 49: goto L_0x012b;
                case 50: goto L_0x0121;
                case 51: goto L_0x0119;
                case 52: goto L_0x0107;
                case 53: goto L_0x00f5;
                case 54: goto L_0x00eb;
                case 55: goto L_0x00e1;
                default: goto L_0x00be;
            }
        L_0x00be:
            switch(r8) {
                case 64: goto L_0x00dc;
                case 65: goto L_0x00d7;
                case 66: goto L_0x00cd;
                case 67: goto L_0x00c3;
                default: goto L_0x00c1;
            }
        L_0x00c1:
            goto L_0x0392
        L_0x00c3:
            boolean r8 = r0.f2635d
            boolean r7 = r13.getBoolean(r7, r8)
            r0.f2635d = r7
            goto L_0x0392
        L_0x00cd:
            int r8 = r0.f2628Z
            int r7 = r13.getInt(r7, r8)
            r0.f2628Z = r7
            goto L_0x0392
        L_0x00d7:
            androidx.constraintlayout.widget.q.g(r0, r13, r7, r4)
            goto L_0x0392
        L_0x00dc:
            androidx.constraintlayout.widget.q.g(r0, r13, r7, r5)
            goto L_0x0392
        L_0x00e1:
            int r8 = r0.f2607C
            int r7 = r13.getDimensionPixelSize(r7, r8)
            r0.f2607C = r7
            goto L_0x0392
        L_0x00eb:
            int r8 = r0.f2608D
            int r7 = r13.getDimensionPixelSize(r7, r8)
            r0.f2608D = r7
            goto L_0x0392
        L_0x00f5:
            int r8 = r0.f2655o
            int r8 = r13.getResourceId(r7, r8)
            r0.f2655o = r8
            if (r8 != r2) goto L_0x0392
            int r7 = r13.getInt(r7, r2)
            r0.f2655o = r7
            goto L_0x0392
        L_0x0107:
            int r8 = r0.n
            int r8 = r13.getResourceId(r7, r8)
            r0.n = r8
            if (r8 != r2) goto L_0x0392
            int r7 = r13.getInt(r7, r2)
            r0.n = r7
            goto L_0x0392
        L_0x0119:
            java.lang.String r7 = r13.getString(r7)
            r0.f2627Y = r7
            goto L_0x0392
        L_0x0121:
            int r8 = r0.f2623U
            int r7 = r13.getDimensionPixelOffset(r7, r8)
            r0.f2623U = r7
            goto L_0x0392
        L_0x012b:
            int r8 = r0.f2622T
            int r7 = r13.getDimensionPixelOffset(r7, r8)
            r0.f2622T = r7
            goto L_0x0392
        L_0x0135:
            int r7 = r13.getInt(r7, r5)
            r0.f2614K = r7
            goto L_0x0392
        L_0x013d:
            int r7 = r13.getInt(r7, r5)
            r0.f2613J = r7
            goto L_0x0392
        L_0x0145:
            float r8 = r0.f2612I
            float r7 = r13.getFloat(r7, r8)
            r0.f2612I = r7
            goto L_0x0392
        L_0x014f:
            float r8 = r0.f2611H
            float r7 = r13.getFloat(r7, r8)
            r0.f2611H = r7
            goto L_0x0392
        L_0x0159:
            java.lang.String r7 = r13.getString(r7)
            androidx.constraintlayout.widget.q.h(r0, r7)
            goto L_0x0392
        L_0x0162:
            float r8 = r0.S
            float r7 = r13.getFloat(r7, r8)
            float r7 = java.lang.Math.max(r6, r7)
            r0.S = r7
            r0.f2616M = r10
            goto L_0x0392
        L_0x0172:
            int r8 = r0.f2620Q     // Catch:{ Exception -> 0x017c }
            int r8 = r13.getDimensionPixelSize(r7, r8)     // Catch:{ Exception -> 0x017c }
            r0.f2620Q = r8     // Catch:{ Exception -> 0x017c }
            goto L_0x0392
        L_0x017c:
            int r8 = r0.f2620Q
            int r7 = r13.getInt(r7, r8)
            if (r7 != r11) goto L_0x0392
            r0.f2620Q = r11
            goto L_0x0392
        L_0x0188:
            int r8 = r0.f2618O     // Catch:{ Exception -> 0x0192 }
            int r8 = r13.getDimensionPixelSize(r7, r8)     // Catch:{ Exception -> 0x0192 }
            r0.f2618O = r8     // Catch:{ Exception -> 0x0192 }
            goto L_0x0392
        L_0x0192:
            int r8 = r0.f2618O
            int r7 = r13.getInt(r7, r8)
            if (r7 != r11) goto L_0x0392
            r0.f2618O = r11
            goto L_0x0392
        L_0x019e:
            float r8 = r0.f2621R
            float r7 = r13.getFloat(r7, r8)
            float r7 = java.lang.Math.max(r6, r7)
            r0.f2621R = r7
            r0.f2615L = r10
            goto L_0x0392
        L_0x01ae:
            int r8 = r0.f2619P     // Catch:{ Exception -> 0x01b8 }
            int r8 = r13.getDimensionPixelSize(r7, r8)     // Catch:{ Exception -> 0x01b8 }
            r0.f2619P = r8     // Catch:{ Exception -> 0x01b8 }
            goto L_0x0392
        L_0x01b8:
            int r8 = r0.f2619P
            int r7 = r13.getInt(r7, r8)
            if (r7 != r11) goto L_0x0392
            r0.f2619P = r11
            goto L_0x0392
        L_0x01c4:
            int r8 = r0.f2617N     // Catch:{ Exception -> 0x01ce }
            int r8 = r13.getDimensionPixelSize(r7, r8)     // Catch:{ Exception -> 0x01ce }
            r0.f2617N = r8     // Catch:{ Exception -> 0x01ce }
            goto L_0x0392
        L_0x01ce:
            int r8 = r0.f2617N
            int r7 = r13.getInt(r7, r8)
            if (r7 != r11) goto L_0x0392
            r0.f2617N = r11
            goto L_0x0392
        L_0x01da:
            int r7 = r13.getInt(r7, r5)
            r0.f2616M = r7
            if (r7 != r4) goto L_0x0392
            java.lang.String r7 = "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead."
        L_0x01e4:
            android.util.Log.e(r9, r7)
            goto L_0x0392
        L_0x01e9:
            int r7 = r13.getInt(r7, r5)
            r0.f2615L = r7
            if (r7 != r4) goto L_0x0392
            java.lang.String r7 = "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead."
            goto L_0x01e4
        L_0x01f4:
            float r8 = r0.F
            float r7 = r13.getFloat(r7, r8)
            r0.F = r7
            goto L_0x0392
        L_0x01fe:
            float r8 = r0.f2609E
            float r7 = r13.getFloat(r7, r8)
            r0.f2609E = r7
            goto L_0x0392
        L_0x0208:
            boolean r8 = r0.f2626X
            boolean r7 = r13.getBoolean(r7, r8)
            r0.f2626X = r7
            goto L_0x0392
        L_0x0212:
            boolean r8 = r0.f2625W
            boolean r7 = r13.getBoolean(r7, r8)
            r0.f2625W = r7
            goto L_0x0392
        L_0x021c:
            int r8 = r0.f2606B
            int r7 = r13.getDimensionPixelSize(r7, r8)
            r0.f2606B = r7
            goto L_0x0392
        L_0x0226:
            int r8 = r0.f2605A
            int r7 = r13.getDimensionPixelSize(r7, r8)
            r0.f2605A = r7
            goto L_0x0392
        L_0x0230:
            int r8 = r0.f2668z
            int r7 = r13.getDimensionPixelSize(r7, r8)
            r0.f2668z = r7
            goto L_0x0392
        L_0x023a:
            int r8 = r0.f2667y
            int r7 = r13.getDimensionPixelSize(r7, r8)
            r0.f2667y = r7
            goto L_0x0392
        L_0x0244:
            int r8 = r0.f2666x
            int r7 = r13.getDimensionPixelSize(r7, r8)
            r0.f2666x = r7
            goto L_0x0392
        L_0x024e:
            int r8 = r0.f2665w
            int r7 = r13.getDimensionPixelSize(r7, r8)
            r0.f2665w = r7
            goto L_0x0392
        L_0x0258:
            int r8 = r0.f2664v
            int r8 = r13.getResourceId(r7, r8)
            r0.f2664v = r8
            if (r8 != r2) goto L_0x0392
            int r7 = r13.getInt(r7, r2)
            r0.f2664v = r7
            goto L_0x0392
        L_0x026a:
            int r8 = r0.f2663u
            int r8 = r13.getResourceId(r7, r8)
            r0.f2663u = r8
            if (r8 != r2) goto L_0x0392
            int r7 = r13.getInt(r7, r2)
            r0.f2663u = r7
            goto L_0x0392
        L_0x027c:
            int r8 = r0.f2662t
            int r8 = r13.getResourceId(r7, r8)
            r0.f2662t = r8
            if (r8 != r2) goto L_0x0392
            int r7 = r13.getInt(r7, r2)
            r0.f2662t = r7
            goto L_0x0392
        L_0x028e:
            int r8 = r0.f2661s
            int r8 = r13.getResourceId(r7, r8)
            r0.f2661s = r8
            if (r8 != r2) goto L_0x0392
            int r7 = r13.getInt(r7, r2)
            r0.f2661s = r7
            goto L_0x0392
        L_0x02a0:
            int r8 = r0.f2652m
            int r8 = r13.getResourceId(r7, r8)
            r0.f2652m = r8
            if (r8 != r2) goto L_0x0392
            int r7 = r13.getInt(r7, r2)
            r0.f2652m = r7
            goto L_0x0392
        L_0x02b2:
            int r8 = r0.f2650l
            int r8 = r13.getResourceId(r7, r8)
            r0.f2650l = r8
            if (r8 != r2) goto L_0x0392
            int r7 = r13.getInt(r7, r2)
            r0.f2650l = r7
            goto L_0x0392
        L_0x02c4:
            int r8 = r0.f2648k
            int r8 = r13.getResourceId(r7, r8)
            r0.f2648k = r8
            if (r8 != r2) goto L_0x0392
            int r7 = r13.getInt(r7, r2)
            r0.f2648k = r7
            goto L_0x0392
        L_0x02d6:
            int r8 = r0.f2646j
            int r8 = r13.getResourceId(r7, r8)
            r0.f2646j = r8
            if (r8 != r2) goto L_0x0392
            int r7 = r13.getInt(r7, r2)
            r0.f2646j = r7
            goto L_0x0392
        L_0x02e8:
            int r8 = r0.f2644i
            int r8 = r13.getResourceId(r7, r8)
            r0.f2644i = r8
            if (r8 != r2) goto L_0x0392
            int r7 = r13.getInt(r7, r2)
            r0.f2644i = r7
            goto L_0x0392
        L_0x02fa:
            int r8 = r0.f2642h
            int r8 = r13.getResourceId(r7, r8)
            r0.f2642h = r8
            if (r8 != r2) goto L_0x0392
            int r7 = r13.getInt(r7, r2)
            r0.f2642h = r7
            goto L_0x0392
        L_0x030c:
            int r8 = r0.g
            int r8 = r13.getResourceId(r7, r8)
            r0.g = r8
            if (r8 != r2) goto L_0x0392
            int r7 = r13.getInt(r7, r2)
            r0.g = r7
            goto L_0x0392
        L_0x031e:
            int r8 = r0.f2639f
            int r8 = r13.getResourceId(r7, r8)
            r0.f2639f = r8
            if (r8 != r2) goto L_0x0392
            int r7 = r13.getInt(r7, r2)
            r0.f2639f = r7
            goto L_0x0392
        L_0x032f:
            int r8 = r0.f2637e
            int r8 = r13.getResourceId(r7, r8)
            r0.f2637e = r8
            if (r8 != r2) goto L_0x0392
            int r7 = r13.getInt(r7, r2)
            r0.f2637e = r7
            goto L_0x0392
        L_0x0340:
            float r8 = r0.f2633c
            float r7 = r13.getFloat(r7, r8)
            r0.f2633c = r7
            goto L_0x0392
        L_0x0349:
            int r8 = r0.f2631b
            int r7 = r13.getDimensionPixelOffset(r7, r8)
            r0.f2631b = r7
            goto L_0x0392
        L_0x0352:
            int r8 = r0.f2629a
            int r7 = r13.getDimensionPixelOffset(r7, r8)
            r0.f2629a = r7
            goto L_0x0392
        L_0x035b:
            float r8 = r0.f2660r
            float r7 = r13.getFloat(r7, r8)
            r8 = 1135869952(0x43b40000, float:360.0)
            float r7 = r7 % r8
            r0.f2660r = r7
            int r9 = (r7 > r6 ? 1 : (r7 == r6 ? 0 : -1))
            if (r9 >= 0) goto L_0x0392
            float r7 = r8 - r7
            float r7 = r7 % r8
            r0.f2660r = r7
            goto L_0x0392
        L_0x0370:
            int r8 = r0.f2659q
            int r7 = r13.getDimensionPixelSize(r7, r8)
            r0.f2659q = r7
            goto L_0x0392
        L_0x0379:
            int r8 = r0.f2657p
            int r8 = r13.getResourceId(r7, r8)
            r0.f2657p = r8
            if (r8 != r2) goto L_0x0392
            int r7 = r13.getInt(r7, r2)
            r0.f2657p = r7
            goto L_0x0392
        L_0x038a:
            int r8 = r0.f2624V
            int r7 = r13.getInt(r7, r8)
            r0.f2624V = r7
        L_0x0392:
            int r3 = r3 + 1
            goto L_0x00a8
        L_0x0396:
            r13.recycle()
            r0.a()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.ConstraintLayout.generateLayoutParams(android.util.AttributeSet):androidx.constraintlayout.widget.e");
    }
}
