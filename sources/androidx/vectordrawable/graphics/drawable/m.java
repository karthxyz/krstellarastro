package androidx.vectordrawable.graphics.drawable;

import B.d;
import android.graphics.Paint;

public final class m extends p {

    /* renamed from: e  reason: collision with root package name */
    public d f3895e;

    /* renamed from: f  reason: collision with root package name */
    public float f3896f;
    public d g;

    /* renamed from: h  reason: collision with root package name */
    public float f3897h;

    /* renamed from: i  reason: collision with root package name */
    public float f3898i;

    /* renamed from: j  reason: collision with root package name */
    public float f3899j;

    /* renamed from: k  reason: collision with root package name */
    public float f3900k;

    /* renamed from: l  reason: collision with root package name */
    public float f3901l;

    /* renamed from: m  reason: collision with root package name */
    public Paint.Cap f3902m;
    public Paint.Join n;

    /* renamed from: o  reason: collision with root package name */
    public float f3903o;

    public final boolean a() {
        return this.g.h() || this.f3895e.h();
    }

    /* JADX WARNING: Removed duplicated region for block: B:8:0x0027  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean b(int[] r7) {
        /*
            r6 = this;
            B.d r0 = r6.g
            boolean r1 = r0.h()
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L_0x001e
            java.lang.Object r1 = r0.f44c
            android.content.res.ColorStateList r1 = (android.content.res.ColorStateList) r1
            int r4 = r1.getDefaultColor()
            int r1 = r1.getColorForState(r7, r4)
            int r4 = r0.f42a
            if (r1 == r4) goto L_0x001e
            r0.f42a = r1
            r0 = r3
            goto L_0x001f
        L_0x001e:
            r0 = r2
        L_0x001f:
            B.d r1 = r6.f3895e
            boolean r4 = r1.h()
            if (r4 == 0) goto L_0x003a
            java.lang.Object r4 = r1.f44c
            android.content.res.ColorStateList r4 = (android.content.res.ColorStateList) r4
            int r5 = r4.getDefaultColor()
            int r7 = r4.getColorForState(r7, r5)
            int r4 = r1.f42a
            if (r7 == r4) goto L_0x003a
            r1.f42a = r7
            r2 = r3
        L_0x003a:
            r7 = r0 | r2
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.vectordrawable.graphics.drawable.m.b(int[]):boolean");
    }

    public float getFillAlpha() {
        return this.f3898i;
    }

    public int getFillColor() {
        return this.g.f42a;
    }

    public float getStrokeAlpha() {
        return this.f3897h;
    }

    public int getStrokeColor() {
        return this.f3895e.f42a;
    }

    public float getStrokeWidth() {
        return this.f3896f;
    }

    public float getTrimPathEnd() {
        return this.f3900k;
    }

    public float getTrimPathOffset() {
        return this.f3901l;
    }

    public float getTrimPathStart() {
        return this.f3899j;
    }

    public void setFillAlpha(float f2) {
        this.f3898i = f2;
    }

    public void setFillColor(int i2) {
        this.g.f42a = i2;
    }

    public void setStrokeAlpha(float f2) {
        this.f3897h = f2;
    }

    public void setStrokeColor(int i2) {
        this.f3895e.f42a = i2;
    }

    public void setStrokeWidth(float f2) {
        this.f3896f = f2;
    }

    public void setTrimPathEnd(float f2) {
        this.f3900k = f2;
    }

    public void setTrimPathOffset(float f2) {
        this.f3901l = f2;
    }

    public void setTrimPathStart(float f2) {
        this.f3899j = f2;
    }
}
