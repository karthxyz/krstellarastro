package androidx.constraintlayout.widget;

import android.view.View;

public final class f {

    /* renamed from: a  reason: collision with root package name */
    public final ConstraintLayout f2669a;

    /* renamed from: b  reason: collision with root package name */
    public int f2670b;

    /* renamed from: c  reason: collision with root package name */
    public int f2671c;

    /* renamed from: d  reason: collision with root package name */
    public int f2672d;

    /* renamed from: e  reason: collision with root package name */
    public int f2673e;

    /* renamed from: f  reason: collision with root package name */
    public int f2674f;
    public int g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ ConstraintLayout f2675h;

    public f(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2) {
        this.f2675h = constraintLayout;
        this.f2669a = constraintLayout2;
    }

    public static boolean a(int i2, int i3, int i4) {
        if (i2 == i3) {
            return true;
        }
        int mode = View.MeasureSpec.getMode(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        if (mode2 == 1073741824 && ((mode == Integer.MIN_VALUE || mode == 0) && i4 == size)) {
            return true;
        }
        return false;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:70:0x00ed, code lost:
        if (r10 == 2) goto L_0x00f1;
     */
    /* JADX WARNING: Removed duplicated region for block: B:106:0x0185  */
    /* JADX WARNING: Removed duplicated region for block: B:108:0x0196  */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00b5  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x011f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(u.d r19, v.C0446b r20) {
        /*
            r18 = this;
            r0 = r18
            r1 = r19
            r2 = r20
            if (r1 != 0) goto L_0x0009
            return
        L_0x0009:
            int r3 = r1.f5570g0
            r4 = 8
            r5 = 0
            if (r3 != r4) goto L_0x0017
            r2.f5784e = r5
            r2.f5785f = r5
            r2.g = r5
            return
        L_0x0017:
            u.d r3 = r1.f5551T
            if (r3 != 0) goto L_0x001c
            return
        L_0x001c:
            androidx.constraintlayout.widget.ConstraintLayout r3 = r0.f2675h
            s.d unused = r3.getClass()
            int r4 = r2.f5780a
            int r6 = r2.f5781b
            int r7 = r2.f5782c
            int r8 = r2.f5783d
            int r9 = r0.f2670b
            int r10 = r0.f2671c
            int r9 = r9 + r10
            int r10 = r0.f2672d
            java.lang.Object r11 = r1.f5569f0
            android.view.View r11 = (android.view.View) r11
            int r12 = s.f.d(r4)
            u.c r13 = r1.f5543K
            u.c r14 = r1.f5541I
            r15 = 1
            r5 = 2
            if (r12 == 0) goto L_0x00a8
            if (r12 == r15) goto L_0x009e
            if (r12 == r5) goto L_0x005e
            r7 = 3
            if (r12 == r7) goto L_0x004a
            r7 = 0
            goto L_0x00af
        L_0x004a:
            int r7 = r0.f2674f
            if (r14 == 0) goto L_0x0051
            int r12 = r14.g
            goto L_0x0052
        L_0x0051:
            r12 = 0
        L_0x0052:
            if (r13 == 0) goto L_0x0057
            int r5 = r13.g
            int r12 = r12 + r5
        L_0x0057:
            int r10 = r10 + r12
            r5 = -1
            int r7 = android.view.ViewGroup.getChildMeasureSpec(r7, r10, r5)
            goto L_0x00af
        L_0x005e:
            int r5 = r0.f2674f
            r7 = -2
            int r5 = android.view.ViewGroup.getChildMeasureSpec(r5, r10, r7)
            int r7 = r1.f5589r
            if (r7 != r15) goto L_0x006b
            r7 = r15
            goto L_0x006c
        L_0x006b:
            r7 = 0
        L_0x006c:
            int r10 = r2.f5788j
            r12 = 2
            if (r10 == r15) goto L_0x0073
            if (r10 != r12) goto L_0x0091
        L_0x0073:
            int r10 = r11.getMeasuredHeight()
            int r15 = r19.k()
            if (r10 != r15) goto L_0x007f
            r10 = 1
            goto L_0x0080
        L_0x007f:
            r10 = 0
        L_0x0080:
            int r15 = r2.f5788j
            if (r15 == r12) goto L_0x0093
            if (r7 == 0) goto L_0x0093
            if (r7 == 0) goto L_0x008a
            if (r10 != 0) goto L_0x0093
        L_0x008a:
            boolean r7 = r19.A()
            if (r7 == 0) goto L_0x0091
            goto L_0x0093
        L_0x0091:
            r7 = r5
            goto L_0x00af
        L_0x0093:
            int r5 = r19.q()
            r12 = 1073741824(0x40000000, float:2.0)
            int r5 = android.view.View.MeasureSpec.makeMeasureSpec(r5, r12)
            goto L_0x0091
        L_0x009e:
            r12 = 1073741824(0x40000000, float:2.0)
            int r5 = r0.f2674f
            r7 = -2
            int r5 = android.view.ViewGroup.getChildMeasureSpec(r5, r10, r7)
            goto L_0x0091
        L_0x00a8:
            r12 = 1073741824(0x40000000, float:2.0)
            int r5 = android.view.View.MeasureSpec.makeMeasureSpec(r7, r12)
            goto L_0x0091
        L_0x00af:
            int r5 = s.f.d(r6)
            if (r5 == 0) goto L_0x011f
            r10 = 1
            if (r5 == r10) goto L_0x0119
            r8 = 2
            if (r5 == r8) goto L_0x00d9
            r8 = 3
            if (r5 == r8) goto L_0x00c1
            r5 = 0
            goto L_0x0125
        L_0x00c1:
            int r5 = r0.g
            if (r14 == 0) goto L_0x00ca
            u.c r8 = r1.f5542J
            int r8 = r8.g
            goto L_0x00cb
        L_0x00ca:
            r8 = 0
        L_0x00cb:
            if (r13 == 0) goto L_0x00d2
            u.c r10 = r1.f5544L
            int r10 = r10.g
            int r8 = r8 + r10
        L_0x00d2:
            int r9 = r9 + r8
            r8 = -1
        L_0x00d4:
            int r5 = android.view.ViewGroup.getChildMeasureSpec(r5, r9, r8)
            goto L_0x0125
        L_0x00d9:
            int r5 = r0.g
            r8 = -2
            int r5 = android.view.ViewGroup.getChildMeasureSpec(r5, r9, r8)
            int r8 = r1.f5590s
            r9 = 1
            if (r8 != r9) goto L_0x00e7
            r8 = r9
            goto L_0x00e8
        L_0x00e7:
            r8 = 0
        L_0x00e8:
            int r10 = r2.f5788j
            if (r10 == r9) goto L_0x00f0
            r9 = 2
            if (r10 != r9) goto L_0x0125
            goto L_0x00f1
        L_0x00f0:
            r9 = 2
        L_0x00f1:
            int r10 = r11.getMeasuredWidth()
            int r12 = r19.q()
            if (r10 != r12) goto L_0x00fd
            r10 = 1
            goto L_0x00fe
        L_0x00fd:
            r10 = 0
        L_0x00fe:
            int r12 = r2.f5788j
            if (r12 == r9) goto L_0x010e
            if (r8 == 0) goto L_0x010e
            if (r8 == 0) goto L_0x0108
            if (r10 != 0) goto L_0x010e
        L_0x0108:
            boolean r8 = r19.B()
            if (r8 == 0) goto L_0x0125
        L_0x010e:
            int r5 = r19.k()
            r10 = 1073741824(0x40000000, float:2.0)
            int r5 = android.view.View.MeasureSpec.makeMeasureSpec(r5, r10)
            goto L_0x0125
        L_0x0119:
            r10 = 1073741824(0x40000000, float:2.0)
            int r5 = r0.g
            r8 = -2
            goto L_0x00d4
        L_0x011f:
            r10 = 1073741824(0x40000000, float:2.0)
            int r5 = android.view.View.MeasureSpec.makeMeasureSpec(r8, r10)
        L_0x0125:
            u.d r8 = r1.f5551T
            u.e r8 = (u.e) r8
            if (r8 == 0) goto L_0x0196
            int r9 = r3.mOptimizationLevel
            r10 = 256(0x100, float:3.59E-43)
            boolean r9 = u.j.c(r9, r10)
            if (r9 == 0) goto L_0x0196
            int r9 = r11.getMeasuredWidth()
            int r10 = r19.q()
            if (r9 != r10) goto L_0x0196
            int r9 = r11.getMeasuredWidth()
            int r10 = r8.q()
            if (r9 >= r10) goto L_0x0196
            int r9 = r11.getMeasuredHeight()
            int r10 = r19.k()
            if (r9 != r10) goto L_0x0196
            int r9 = r11.getMeasuredHeight()
            int r8 = r8.k()
            if (r9 >= r8) goto L_0x0196
            int r8 = r11.getBaseline()
            int r9 = r1.f5559a0
            if (r8 != r9) goto L_0x0196
            boolean r8 = r19.z()
            if (r8 != 0) goto L_0x0196
            int r8 = r1.f5539G
            int r9 = r19.q()
            boolean r8 = a(r8, r7, r9)
            if (r8 == 0) goto L_0x0196
            int r8 = r1.f5540H
            int r9 = r19.k()
            boolean r8 = a(r8, r5, r9)
            if (r8 == 0) goto L_0x0196
            int r3 = r19.q()
            r2.f5784e = r3
            int r3 = r19.k()
            r2.f5785f = r3
            int r1 = r1.f5559a0
            r2.g = r1
            return
        L_0x0196:
            r8 = 3
            if (r4 != r8) goto L_0x019b
            r9 = 1
            goto L_0x019c
        L_0x019b:
            r9 = 0
        L_0x019c:
            if (r6 != r8) goto L_0x01a0
            r8 = 1
            goto L_0x01a1
        L_0x01a0:
            r8 = 0
        L_0x01a1:
            r10 = 4
            r12 = 1
            if (r6 == r10) goto L_0x01aa
            if (r6 != r12) goto L_0x01a8
            goto L_0x01aa
        L_0x01a8:
            r6 = 0
            goto L_0x01ab
        L_0x01aa:
            r6 = r12
        L_0x01ab:
            if (r4 == r10) goto L_0x01b2
            if (r4 != r12) goto L_0x01b0
            goto L_0x01b2
        L_0x01b0:
            r10 = 0
            goto L_0x01b3
        L_0x01b2:
            r10 = 1
        L_0x01b3:
            r4 = 0
            if (r9 == 0) goto L_0x01be
            float r12 = r1.f5554W
            int r12 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r12 <= 0) goto L_0x01be
            r12 = 1
            goto L_0x01bf
        L_0x01be:
            r12 = 0
        L_0x01bf:
            if (r8 == 0) goto L_0x01c9
            float r13 = r1.f5554W
            int r4 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            if (r4 <= 0) goto L_0x01c9
            r4 = 1
            goto L_0x01ca
        L_0x01c9:
            r4 = 0
        L_0x01ca:
            if (r11 != 0) goto L_0x01cd
            return
        L_0x01cd:
            android.view.ViewGroup$LayoutParams r13 = r11.getLayoutParams()
            androidx.constraintlayout.widget.e r13 = (androidx.constraintlayout.widget.e) r13
            int r14 = r2.f5788j
            r15 = 1
            if (r14 == r15) goto L_0x01ef
            r15 = 2
            if (r14 == r15) goto L_0x01ef
            if (r9 == 0) goto L_0x01ef
            int r9 = r1.f5589r
            if (r9 != 0) goto L_0x01ef
            if (r8 == 0) goto L_0x01ef
            int r8 = r1.f5590s
            if (r8 == 0) goto L_0x01e8
            goto L_0x01ef
        L_0x01e8:
            r0 = 0
            r4 = -1
            r8 = 0
            r10 = 0
            r15 = 0
            goto L_0x029a
        L_0x01ef:
            boolean r8 = r11 instanceof androidx.constraintlayout.widget.w
            if (r8 == 0) goto L_0x0201
            boolean r8 = r1 instanceof u.g
            if (r8 == 0) goto L_0x0201
            r8 = r1
            u.g r8 = (u.g) r8
            r9 = r11
            androidx.constraintlayout.widget.w r9 = (androidx.constraintlayout.widget.w) r9
            r9.j(r8, r7, r5)
            goto L_0x0204
        L_0x0201:
            r11.measure(r7, r5)
        L_0x0204:
            r1.f5539G = r7
            r1.f5540H = r5
            r8 = 0
            r1.g = r8
            int r8 = r11.getMeasuredWidth()
            int r9 = r11.getMeasuredHeight()
            int r14 = r11.getBaseline()
            int r15 = r1.f5592u
            if (r15 <= 0) goto L_0x0220
            int r15 = java.lang.Math.max(r15, r8)
            goto L_0x0221
        L_0x0220:
            r15 = r8
        L_0x0221:
            int r0 = r1.f5593v
            if (r0 <= 0) goto L_0x0229
            int r15 = java.lang.Math.min(r0, r15)
        L_0x0229:
            int r0 = r1.f5595x
            if (r0 <= 0) goto L_0x0234
            int r0 = java.lang.Math.max(r0, r9)
            r16 = r5
            goto L_0x0237
        L_0x0234:
            r16 = r5
            r0 = r9
        L_0x0237:
            int r5 = r1.f5596y
            if (r5 <= 0) goto L_0x023f
            int r0 = java.lang.Math.min(r5, r0)
        L_0x023f:
            int r5 = r3.mOptimizationLevel
            r17 = r7
            r7 = 1
            boolean r5 = u.j.c(r5, r7)
            if (r5 != 0) goto L_0x0264
            r5 = 1056964608(0x3f000000, float:0.5)
            if (r12 == 0) goto L_0x025a
            if (r6 == 0) goto L_0x025a
            float r4 = r1.f5554W
            float r6 = (float) r0
            float r6 = r6 * r4
            float r6 = r6 + r5
            int r4 = (int) r6
            r15 = r4
            goto L_0x0264
        L_0x025a:
            if (r4 == 0) goto L_0x0264
            if (r10 == 0) goto L_0x0264
            float r0 = r1.f5554W
            float r4 = (float) r15
            float r4 = r4 / r0
            float r4 = r4 + r5
            int r0 = (int) r4
        L_0x0264:
            if (r8 != r15) goto L_0x026d
            if (r9 == r0) goto L_0x0269
            goto L_0x026d
        L_0x0269:
            r8 = r14
            r4 = -1
            r10 = 0
            goto L_0x029a
        L_0x026d:
            r4 = 1073741824(0x40000000, float:2.0)
            if (r8 == r15) goto L_0x0276
            int r7 = android.view.View.MeasureSpec.makeMeasureSpec(r15, r4)
            goto L_0x0278
        L_0x0276:
            r7 = r17
        L_0x0278:
            if (r9 == r0) goto L_0x027f
            int r5 = android.view.View.MeasureSpec.makeMeasureSpec(r0, r4)
            goto L_0x0281
        L_0x027f:
            r5 = r16
        L_0x0281:
            r11.measure(r7, r5)
            r1.f5539G = r7
            r1.f5540H = r5
            r10 = 0
            r1.g = r10
            int r8 = r11.getMeasuredWidth()
            int r0 = r11.getMeasuredHeight()
            int r4 = r11.getBaseline()
            r15 = r8
            r8 = r4
            r4 = -1
        L_0x029a:
            if (r8 == r4) goto L_0x029e
            r4 = 1
            goto L_0x029f
        L_0x029e:
            r4 = r10
        L_0x029f:
            int r5 = r2.f5782c
            if (r15 != r5) goto L_0x02aa
            int r5 = r2.f5783d
            if (r0 == r5) goto L_0x02a8
            goto L_0x02aa
        L_0x02a8:
            r5 = r10
            goto L_0x02ab
        L_0x02aa:
            r5 = 1
        L_0x02ab:
            r2.f5787i = r5
            boolean r5 = r13.f2634c0
            if (r5 == 0) goto L_0x02b3
            r10 = 1
            goto L_0x02b4
        L_0x02b3:
            r10 = r4
        L_0x02b4:
            if (r10 == 0) goto L_0x02c0
            r4 = -1
            if (r8 == r4) goto L_0x02c0
            int r1 = r1.f5559a0
            if (r1 == r8) goto L_0x02c0
            r1 = 1
            r2.f5787i = r1
        L_0x02c0:
            r2.f5784e = r15
            r2.f5785f = r0
            r2.f5786h = r10
            r2.g = r8
            s.d unused = r3.getClass()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.f.b(u.d, v.b):void");
    }
}
