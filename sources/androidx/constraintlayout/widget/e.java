package androidx.constraintlayout.widget;

import android.view.ViewGroup;
import u.d;
import u.h;

public final class e extends ViewGroup.MarginLayoutParams {

    /* renamed from: A  reason: collision with root package name */
    public int f2605A;

    /* renamed from: B  reason: collision with root package name */
    public int f2606B;

    /* renamed from: C  reason: collision with root package name */
    public int f2607C;

    /* renamed from: D  reason: collision with root package name */
    public int f2608D;

    /* renamed from: E  reason: collision with root package name */
    public float f2609E;
    public float F;

    /* renamed from: G  reason: collision with root package name */
    public String f2610G;

    /* renamed from: H  reason: collision with root package name */
    public float f2611H;

    /* renamed from: I  reason: collision with root package name */
    public float f2612I;

    /* renamed from: J  reason: collision with root package name */
    public int f2613J;

    /* renamed from: K  reason: collision with root package name */
    public int f2614K;

    /* renamed from: L  reason: collision with root package name */
    public int f2615L;

    /* renamed from: M  reason: collision with root package name */
    public int f2616M;

    /* renamed from: N  reason: collision with root package name */
    public int f2617N;

    /* renamed from: O  reason: collision with root package name */
    public int f2618O;

    /* renamed from: P  reason: collision with root package name */
    public int f2619P;

    /* renamed from: Q  reason: collision with root package name */
    public int f2620Q;

    /* renamed from: R  reason: collision with root package name */
    public float f2621R;
    public float S;

    /* renamed from: T  reason: collision with root package name */
    public int f2622T;

    /* renamed from: U  reason: collision with root package name */
    public int f2623U;

    /* renamed from: V  reason: collision with root package name */
    public int f2624V;

    /* renamed from: W  reason: collision with root package name */
    public boolean f2625W;

    /* renamed from: X  reason: collision with root package name */
    public boolean f2626X;

    /* renamed from: Y  reason: collision with root package name */
    public String f2627Y;

    /* renamed from: Z  reason: collision with root package name */
    public int f2628Z;

    /* renamed from: a  reason: collision with root package name */
    public int f2629a;

    /* renamed from: a0  reason: collision with root package name */
    public boolean f2630a0;

    /* renamed from: b  reason: collision with root package name */
    public int f2631b;

    /* renamed from: b0  reason: collision with root package name */
    public boolean f2632b0;

    /* renamed from: c  reason: collision with root package name */
    public float f2633c;

    /* renamed from: c0  reason: collision with root package name */
    public boolean f2634c0;

    /* renamed from: d  reason: collision with root package name */
    public boolean f2635d;

    /* renamed from: d0  reason: collision with root package name */
    public boolean f2636d0;

    /* renamed from: e  reason: collision with root package name */
    public int f2637e;

    /* renamed from: e0  reason: collision with root package name */
    public boolean f2638e0;

    /* renamed from: f  reason: collision with root package name */
    public int f2639f;

    /* renamed from: f0  reason: collision with root package name */
    public int f2640f0;
    public int g;

    /* renamed from: g0  reason: collision with root package name */
    public int f2641g0;

    /* renamed from: h  reason: collision with root package name */
    public int f2642h;

    /* renamed from: h0  reason: collision with root package name */
    public int f2643h0;

    /* renamed from: i  reason: collision with root package name */
    public int f2644i;

    /* renamed from: i0  reason: collision with root package name */
    public int f2645i0;

    /* renamed from: j  reason: collision with root package name */
    public int f2646j;

    /* renamed from: j0  reason: collision with root package name */
    public int f2647j0;

    /* renamed from: k  reason: collision with root package name */
    public int f2648k;

    /* renamed from: k0  reason: collision with root package name */
    public int f2649k0;

    /* renamed from: l  reason: collision with root package name */
    public int f2650l;

    /* renamed from: l0  reason: collision with root package name */
    public float f2651l0;

    /* renamed from: m  reason: collision with root package name */
    public int f2652m;

    /* renamed from: m0  reason: collision with root package name */
    public int f2653m0;
    public int n;

    /* renamed from: n0  reason: collision with root package name */
    public int f2654n0;

    /* renamed from: o  reason: collision with root package name */
    public int f2655o;

    /* renamed from: o0  reason: collision with root package name */
    public float f2656o0;

    /* renamed from: p  reason: collision with root package name */
    public int f2657p;

    /* renamed from: p0  reason: collision with root package name */
    public d f2658p0;

    /* renamed from: q  reason: collision with root package name */
    public int f2659q;

    /* renamed from: r  reason: collision with root package name */
    public float f2660r;

    /* renamed from: s  reason: collision with root package name */
    public int f2661s;

    /* renamed from: t  reason: collision with root package name */
    public int f2662t;

    /* renamed from: u  reason: collision with root package name */
    public int f2663u;

    /* renamed from: v  reason: collision with root package name */
    public int f2664v;

    /* renamed from: w  reason: collision with root package name */
    public int f2665w;

    /* renamed from: x  reason: collision with root package name */
    public int f2666x;

    /* renamed from: y  reason: collision with root package name */
    public int f2667y;

    /* renamed from: z  reason: collision with root package name */
    public int f2668z;

    public final void a() {
        this.f2636d0 = false;
        this.f2630a0 = true;
        this.f2632b0 = true;
        int i2 = this.width;
        if (i2 == -2 && this.f2625W) {
            this.f2630a0 = false;
            if (this.f2615L == 0) {
                this.f2615L = 1;
            }
        }
        int i3 = this.height;
        if (i3 == -2 && this.f2626X) {
            this.f2632b0 = false;
            if (this.f2616M == 0) {
                this.f2616M = 1;
            }
        }
        if (i2 == 0 || i2 == -1) {
            this.f2630a0 = false;
            if (i2 == 0 && this.f2615L == 1) {
                this.width = -2;
                this.f2625W = true;
            }
        }
        if (i3 == 0 || i3 == -1) {
            this.f2632b0 = false;
            if (i3 == 0 && this.f2616M == 1) {
                this.height = -2;
                this.f2626X = true;
            }
        }
        if (this.f2633c != -1.0f || this.f2629a != -1 || this.f2631b != -1) {
            this.f2636d0 = true;
            this.f2630a0 = true;
            this.f2632b0 = true;
            if (!(this.f2658p0 instanceof h)) {
                this.f2658p0 = new h();
            }
            ((h) this.f2658p0).S(this.f2624V);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:72:0x00d0, code lost:
        if (r1 > 0) goto L_0x00d2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x00df, code lost:
        if (r1 > 0) goto L_0x00d2;
     */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x004a  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0051  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0058  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x005e  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0064  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x007a  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0082  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x00e6  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x00f1  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void resolveLayoutDirection(int r11) {
        /*
            r10 = this;
            int r0 = r10.leftMargin
            int r1 = r10.rightMargin
            super.resolveLayoutDirection(r11)
            int r11 = r10.getLayoutDirection()
            r2 = 0
            r3 = 1
            if (r3 != r11) goto L_0x0011
            r11 = r3
            goto L_0x0012
        L_0x0011:
            r11 = r2
        L_0x0012:
            r4 = -1
            r10.f2643h0 = r4
            r10.f2645i0 = r4
            r10.f2640f0 = r4
            r10.f2641g0 = r4
            int r5 = r10.f2665w
            r10.f2647j0 = r5
            int r5 = r10.f2667y
            r10.f2649k0 = r5
            float r5 = r10.f2609E
            r10.f2651l0 = r5
            int r6 = r10.f2629a
            r10.f2653m0 = r6
            int r7 = r10.f2631b
            r10.f2654n0 = r7
            float r8 = r10.f2633c
            r10.f2656o0 = r8
            r9 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r11 == 0) goto L_0x0092
            int r11 = r10.f2661s
            if (r11 == r4) goto L_0x003f
            r10.f2643h0 = r11
        L_0x003d:
            r2 = r3
            goto L_0x0046
        L_0x003f:
            int r11 = r10.f2662t
            if (r11 == r4) goto L_0x0046
            r10.f2645i0 = r11
            goto L_0x003d
        L_0x0046:
            int r11 = r10.f2663u
            if (r11 == r4) goto L_0x004d
            r10.f2641g0 = r11
            r2 = r3
        L_0x004d:
            int r11 = r10.f2664v
            if (r11 == r4) goto L_0x0054
            r10.f2640f0 = r11
            r2 = r3
        L_0x0054:
            int r11 = r10.f2605A
            if (r11 == r9) goto L_0x005a
            r10.f2649k0 = r11
        L_0x005a:
            int r11 = r10.f2606B
            if (r11 == r9) goto L_0x0060
            r10.f2647j0 = r11
        L_0x0060:
            r11 = 1065353216(0x3f800000, float:1.0)
            if (r2 == 0) goto L_0x0068
            float r2 = r11 - r5
            r10.f2651l0 = r2
        L_0x0068:
            boolean r2 = r10.f2636d0
            if (r2 == 0) goto L_0x00b6
            int r2 = r10.f2624V
            if (r2 != r3) goto L_0x00b6
            boolean r2 = r10.f2635d
            if (r2 == 0) goto L_0x00b6
            r2 = -1082130432(0xffffffffbf800000, float:-1.0)
            int r3 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r3 == 0) goto L_0x0082
            float r11 = r11 - r8
            r10.f2656o0 = r11
            r10.f2653m0 = r4
            r10.f2654n0 = r4
            goto L_0x00b6
        L_0x0082:
            if (r6 == r4) goto L_0x008b
            r10.f2654n0 = r6
            r10.f2653m0 = r4
        L_0x0088:
            r10.f2656o0 = r2
            goto L_0x00b6
        L_0x008b:
            if (r7 == r4) goto L_0x00b6
            r10.f2653m0 = r7
            r10.f2654n0 = r4
            goto L_0x0088
        L_0x0092:
            int r11 = r10.f2661s
            if (r11 == r4) goto L_0x0098
            r10.f2641g0 = r11
        L_0x0098:
            int r11 = r10.f2662t
            if (r11 == r4) goto L_0x009e
            r10.f2640f0 = r11
        L_0x009e:
            int r11 = r10.f2663u
            if (r11 == r4) goto L_0x00a4
            r10.f2643h0 = r11
        L_0x00a4:
            int r11 = r10.f2664v
            if (r11 == r4) goto L_0x00aa
            r10.f2645i0 = r11
        L_0x00aa:
            int r11 = r10.f2605A
            if (r11 == r9) goto L_0x00b0
            r10.f2647j0 = r11
        L_0x00b0:
            int r11 = r10.f2606B
            if (r11 == r9) goto L_0x00b6
            r10.f2649k0 = r11
        L_0x00b6:
            int r11 = r10.f2663u
            if (r11 != r4) goto L_0x00fe
            int r11 = r10.f2664v
            if (r11 != r4) goto L_0x00fe
            int r11 = r10.f2662t
            if (r11 != r4) goto L_0x00fe
            int r11 = r10.f2661s
            if (r11 != r4) goto L_0x00fe
            int r11 = r10.g
            if (r11 == r4) goto L_0x00d5
            r10.f2643h0 = r11
            int r11 = r10.rightMargin
            if (r11 > 0) goto L_0x00e2
            if (r1 <= 0) goto L_0x00e2
        L_0x00d2:
            r10.rightMargin = r1
            goto L_0x00e2
        L_0x00d5:
            int r11 = r10.f2642h
            if (r11 == r4) goto L_0x00e2
            r10.f2645i0 = r11
            int r11 = r10.rightMargin
            if (r11 > 0) goto L_0x00e2
            if (r1 <= 0) goto L_0x00e2
            goto L_0x00d2
        L_0x00e2:
            int r11 = r10.f2637e
            if (r11 == r4) goto L_0x00f1
            r10.f2640f0 = r11
            int r11 = r10.leftMargin
            if (r11 > 0) goto L_0x00fe
            if (r0 <= 0) goto L_0x00fe
        L_0x00ee:
            r10.leftMargin = r0
            goto L_0x00fe
        L_0x00f1:
            int r11 = r10.f2639f
            if (r11 == r4) goto L_0x00fe
            r10.f2641g0 = r11
            int r11 = r10.leftMargin
            if (r11 > 0) goto L_0x00fe
            if (r0 <= 0) goto L_0x00fe
            goto L_0x00ee
        L_0x00fe:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.e.resolveLayoutDirection(int):void");
    }
}
