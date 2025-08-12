package androidx.cardview.widget;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

public final class f extends Drawable {

    /* renamed from: a  reason: collision with root package name */
    public float f2577a;

    /* renamed from: b  reason: collision with root package name */
    public final Paint f2578b;

    /* renamed from: c  reason: collision with root package name */
    public final RectF f2579c;

    /* renamed from: d  reason: collision with root package name */
    public final Rect f2580d;

    /* renamed from: e  reason: collision with root package name */
    public float f2581e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f2582f = false;
    public boolean g = true;

    /* renamed from: h  reason: collision with root package name */
    public ColorStateList f2583h;

    /* renamed from: i  reason: collision with root package name */
    public PorterDuffColorFilter f2584i;

    /* renamed from: j  reason: collision with root package name */
    public ColorStateList f2585j;

    /* renamed from: k  reason: collision with root package name */
    public PorterDuff.Mode f2586k = PorterDuff.Mode.SRC_IN;

    public f(float f2, ColorStateList colorStateList) {
        this.f2577a = f2;
        Paint paint = new Paint(5);
        this.f2578b = paint;
        colorStateList = colorStateList == null ? ColorStateList.valueOf(0) : colorStateList;
        this.f2583h = colorStateList;
        paint.setColor(colorStateList.getColorForState(getState(), this.f2583h.getDefaultColor()));
        this.f2579c = new RectF();
        this.f2580d = new Rect();
    }

    public final PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    public final void b(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        RectF rectF = this.f2579c;
        rectF.set((float) rect.left, (float) rect.top, (float) rect.right, (float) rect.bottom);
        Rect rect2 = this.f2580d;
        rect2.set(rect);
        if (this.f2582f) {
            rect2.inset((int) Math.ceil((double) g.a(this.f2581e, this.f2577a, this.g)), (int) Math.ceil((double) g.b(this.f2581e, this.f2577a, this.g)));
            rectF.set(rect2);
        }
    }

    public final void draw(Canvas canvas) {
        boolean z2;
        Paint paint = this.f2578b;
        if (this.f2584i == null || paint.getColorFilter() != null) {
            z2 = false;
        } else {
            paint.setColorFilter(this.f2584i);
            z2 = true;
        }
        RectF rectF = this.f2579c;
        float f2 = this.f2577a;
        canvas.drawRoundRect(rectF, f2, f2, paint);
        if (z2) {
            paint.setColorFilter((ColorFilter) null);
        }
    }

    public final int getOpacity() {
        return -3;
    }

    public final void getOutline(Outline outline) {
        outline.setRoundRect(this.f2580d, this.f2577a);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000a, code lost:
        r0 = r1.f2583h;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean isStateful() {
        /*
            r1 = this;
            android.content.res.ColorStateList r0 = r1.f2585j
            if (r0 == 0) goto L_0x000a
            boolean r0 = r0.isStateful()
            if (r0 != 0) goto L_0x001a
        L_0x000a:
            android.content.res.ColorStateList r0 = r1.f2583h
            if (r0 == 0) goto L_0x0014
            boolean r0 = r0.isStateful()
            if (r0 != 0) goto L_0x001a
        L_0x0014:
            boolean r0 = super.isStateful()
            if (r0 == 0) goto L_0x001c
        L_0x001a:
            r0 = 1
            goto L_0x001d
        L_0x001c:
            r0 = 0
        L_0x001d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.cardview.widget.f.isStateful():boolean");
    }

    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        b(rect);
    }

    public final boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f2583h;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        Paint paint = this.f2578b;
        boolean z2 = colorForState != paint.getColor();
        if (z2) {
            paint.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.f2585j;
        if (colorStateList2 == null || (mode = this.f2586k) == null) {
            return z2;
        }
        this.f2584i = a(colorStateList2, mode);
        return true;
    }

    public final void setAlpha(int i2) {
        this.f2578b.setAlpha(i2);
    }

    public final void setColorFilter(ColorFilter colorFilter) {
        this.f2578b.setColorFilter(colorFilter);
    }

    public final void setTintList(ColorStateList colorStateList) {
        this.f2585j = colorStateList;
        this.f2584i = a(colorStateList, this.f2586k);
        invalidateSelf();
    }

    public final void setTintMode(PorterDuff.Mode mode) {
        this.f2586k = mode;
        this.f2584i = a(this.f2585j, mode);
        invalidateSelf();
    }
}
