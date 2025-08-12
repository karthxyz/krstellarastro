package P;

import H0.C0016f0;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.widget.ListView;

public final class g implements View.OnTouchListener {

    /* renamed from: z  reason: collision with root package name */
    public static final int f1742z = ViewConfiguration.getTapTimeout();

    /* renamed from: c  reason: collision with root package name */
    public final a f1743c;

    /* renamed from: d  reason: collision with root package name */
    public final AccelerateInterpolator f1744d = new AccelerateInterpolator();

    /* renamed from: f  reason: collision with root package name */
    public final View f1745f;
    public C0016f0 g;

    /* renamed from: i  reason: collision with root package name */
    public final float[] f1746i;

    /* renamed from: j  reason: collision with root package name */
    public final float[] f1747j;

    /* renamed from: o  reason: collision with root package name */
    public final int f1748o;

    /* renamed from: p  reason: collision with root package name */
    public final int f1749p;

    /* renamed from: q  reason: collision with root package name */
    public final float[] f1750q;

    /* renamed from: r  reason: collision with root package name */
    public final float[] f1751r;

    /* renamed from: s  reason: collision with root package name */
    public final float[] f1752s;

    /* renamed from: t  reason: collision with root package name */
    public boolean f1753t;

    /* renamed from: u  reason: collision with root package name */
    public boolean f1754u;

    /* renamed from: v  reason: collision with root package name */
    public boolean f1755v;

    /* renamed from: w  reason: collision with root package name */
    public boolean f1756w;

    /* renamed from: x  reason: collision with root package name */
    public boolean f1757x;

    /* renamed from: y  reason: collision with root package name */
    public final ListView f1758y;

    /* JADX WARNING: type inference failed for: r1v0, types: [P.a, java.lang.Object] */
    public g(ListView listView) {
        ? obj = new Object();
        obj.f1738e = Long.MIN_VALUE;
        obj.g = -1;
        obj.f1739f = 0;
        this.f1743c = obj;
        float[] fArr = {0.0f, 0.0f};
        this.f1746i = fArr;
        float[] fArr2 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f1747j = fArr2;
        float[] fArr3 = {0.0f, 0.0f};
        this.f1750q = fArr3;
        float[] fArr4 = {0.0f, 0.0f};
        this.f1751r = fArr4;
        float[] fArr5 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f1752s = fArr5;
        this.f1745f = listView;
        float f2 = Resources.getSystem().getDisplayMetrics().density;
        float f3 = ((float) ((int) ((1575.0f * f2) + 0.5f))) / 1000.0f;
        fArr5[0] = f3;
        fArr5[1] = f3;
        float f4 = ((float) ((int) ((f2 * 315.0f) + 0.5f))) / 1000.0f;
        fArr4[0] = f4;
        fArr4[1] = f4;
        this.f1748o = 1;
        fArr2[0] = Float.MAX_VALUE;
        fArr2[1] = Float.MAX_VALUE;
        fArr[0] = 0.2f;
        fArr[1] = 0.2f;
        fArr3[0] = 0.001f;
        fArr3[1] = 0.001f;
        this.f1749p = f1742z;
        obj.f1734a = 500;
        obj.f1735b = 500;
        this.f1758y = listView;
    }

    public static float b(float f2, float f3, float f4) {
        if (f2 > f4) {
            return f4;
        }
        if (f2 < f3) {
            return f3;
        }
        return f2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x003b A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x003c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final float a(int r4, float r5, float r6, float r7) {
        /*
            r3 = this;
            float[] r0 = r3.f1746i
            r0 = r0[r4]
            float[] r1 = r3.f1747j
            r1 = r1[r4]
            float r0 = r0 * r6
            r2 = 0
            float r0 = b(r0, r2, r1)
            float r1 = r3.c(r5, r0)
            float r6 = r6 - r5
            float r5 = r3.c(r6, r0)
            float r5 = r5 - r1
            int r6 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            android.view.animation.AccelerateInterpolator r0 = r3.f1744d
            if (r6 >= 0) goto L_0x0025
            float r5 = -r5
            float r5 = r0.getInterpolation(r5)
            float r5 = -r5
            goto L_0x002d
        L_0x0025:
            int r6 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r6 <= 0) goto L_0x0036
            float r5 = r0.getInterpolation(r5)
        L_0x002d:
            r6 = -1082130432(0xffffffffbf800000, float:-1.0)
            r0 = 1065353216(0x3f800000, float:1.0)
            float r5 = b(r5, r6, r0)
            goto L_0x0037
        L_0x0036:
            r5 = r2
        L_0x0037:
            int r6 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r6 != 0) goto L_0x003c
            return r2
        L_0x003c:
            float[] r0 = r3.f1750q
            r0 = r0[r4]
            float[] r1 = r3.f1751r
            r1 = r1[r4]
            float[] r2 = r3.f1752s
            r4 = r2[r4]
            float r0 = r0 * r7
            if (r6 <= 0) goto L_0x0051
            float r5 = r5 * r0
            float r4 = b(r5, r1, r4)
            return r4
        L_0x0051:
            float r5 = -r5
            float r5 = r5 * r0
            float r4 = b(r5, r1, r4)
            float r4 = -r4
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: P.g.a(int, float, float, float):float");
    }

    public final float c(float f2, float f3) {
        if (f3 == 0.0f) {
            return 0.0f;
        }
        int i2 = this.f1748o;
        if (i2 == 0 || i2 == 1) {
            if (f2 < f3) {
                if (f2 >= 0.0f) {
                    return 1.0f - (f2 / f3);
                }
                if (!this.f1756w || i2 != 1) {
                    return 0.0f;
                }
                return 1.0f;
            }
        } else if (i2 == 2 && f2 < 0.0f) {
            return f2 / (-f3);
        }
        return 0.0f;
    }

    public final void d() {
        int i2 = 0;
        if (this.f1754u) {
            this.f1756w = false;
            return;
        }
        a aVar = this.f1743c;
        aVar.getClass();
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        int i3 = (int) (currentAnimationTimeMillis - aVar.f1738e);
        int i4 = aVar.f1735b;
        if (i3 > i4) {
            i2 = i4;
        } else if (i3 >= 0) {
            i2 = i3;
        }
        aVar.f1741i = i2;
        aVar.f1740h = aVar.a(currentAnimationTimeMillis);
        aVar.g = currentAnimationTimeMillis;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0012, code lost:
        r2 = r8.f1758y;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean e() {
        /*
            r8 = this;
            P.a r0 = r8.f1743c
            float r1 = r0.f1737d
            float r2 = java.lang.Math.abs(r1)
            float r1 = r1 / r2
            int r1 = (int) r1
            float r0 = r0.f1736c
            java.lang.Math.abs(r0)
            r0 = 0
            if (r1 == 0) goto L_0x004a
            android.widget.ListView r2 = r8.f1758y
            int r3 = r2.getCount()
            if (r3 != 0) goto L_0x001b
            goto L_0x004a
        L_0x001b:
            int r4 = r2.getChildCount()
            int r5 = r2.getFirstVisiblePosition()
            int r6 = r5 + r4
            r7 = 1
            if (r1 <= 0) goto L_0x003a
            if (r6 < r3) goto L_0x0049
            int r4 = r4 - r7
            android.view.View r1 = r2.getChildAt(r4)
            int r1 = r1.getBottom()
            int r2 = r2.getHeight()
            if (r1 > r2) goto L_0x0049
            goto L_0x004a
        L_0x003a:
            if (r1 >= 0) goto L_0x004a
            if (r5 > 0) goto L_0x0049
            android.view.View r1 = r2.getChildAt(r0)
            int r1 = r1.getTop()
            if (r1 < 0) goto L_0x0049
            goto L_0x004a
        L_0x0049:
            r0 = r7
        L_0x004a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: P.g.e():boolean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0013, code lost:
        if (r1 != 3) goto L_0x007b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onTouch(android.view.View r8, android.view.MotionEvent r9) {
        /*
            r7 = this;
            r0 = 1
            boolean r1 = r7.f1757x
            r2 = 0
            if (r1 != 0) goto L_0x0007
            return r2
        L_0x0007:
            int r1 = r9.getActionMasked()
            if (r1 == 0) goto L_0x001a
            if (r1 == r0) goto L_0x0016
            r3 = 2
            if (r1 == r3) goto L_0x001e
            r8 = 3
            if (r1 == r8) goto L_0x0016
            goto L_0x007b
        L_0x0016:
            r7.d()
            goto L_0x007b
        L_0x001a:
            r7.f1755v = r0
            r7.f1753t = r2
        L_0x001e:
            float r1 = r9.getX()
            int r3 = r8.getWidth()
            float r3 = (float) r3
            android.view.View r4 = r7.f1745f
            int r5 = r4.getWidth()
            float r5 = (float) r5
            float r1 = r7.a(r2, r1, r3, r5)
            float r9 = r9.getY()
            int r8 = r8.getHeight()
            float r8 = (float) r8
            int r3 = r4.getHeight()
            float r3 = (float) r3
            float r8 = r7.a(r0, r9, r8, r3)
            P.a r9 = r7.f1743c
            r9.f1736c = r1
            r9.f1737d = r8
            boolean r8 = r7.f1756w
            if (r8 != 0) goto L_0x007b
            boolean r8 = r7.e()
            if (r8 == 0) goto L_0x007b
            H0.f0 r8 = r7.g
            if (r8 != 0) goto L_0x005f
            H0.f0 r8 = new H0.f0
            r8.<init>(r7, r0)
            r7.g = r8
        L_0x005f:
            r7.f1756w = r0
            r7.f1754u = r0
            boolean r8 = r7.f1753t
            if (r8 != 0) goto L_0x0074
            int r8 = r7.f1749p
            if (r8 <= 0) goto L_0x0074
            H0.f0 r9 = r7.g
            long r5 = (long) r8
            java.util.WeakHashMap r8 = androidx.core.view.C0144b0.f2916a
            r4.postOnAnimationDelayed(r9, r5)
            goto L_0x0079
        L_0x0074:
            H0.f0 r8 = r7.g
            r8.run()
        L_0x0079:
            r7.f1753t = r0
        L_0x007b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: P.g.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}
