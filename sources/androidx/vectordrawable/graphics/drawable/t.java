package androidx.vectordrawable.graphics.drawable;

import B.c;
import D.a;
import D.b;
import a.C0073a;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import java.util.ArrayDeque;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p.C0379f;

public final class t extends k {

    /* renamed from: r  reason: collision with root package name */
    public static final PorterDuff.Mode f3945r = PorterDuff.Mode.SRC_IN;

    /* renamed from: d  reason: collision with root package name */
    public r f3946d;

    /* renamed from: f  reason: collision with root package name */
    public PorterDuffColorFilter f3947f;
    public ColorFilter g;

    /* renamed from: i  reason: collision with root package name */
    public boolean f3948i;

    /* renamed from: j  reason: collision with root package name */
    public boolean f3949j = true;

    /* renamed from: o  reason: collision with root package name */
    public final float[] f3950o = new float[9];

    /* renamed from: p  reason: collision with root package name */
    public final Matrix f3951p = new Matrix();

    /* renamed from: q  reason: collision with root package name */
    public final Rect f3952q = new Rect();

    /* JADX WARNING: type inference failed for: r0v5, types: [android.graphics.drawable.Drawable$ConstantState, androidx.vectordrawable.graphics.drawable.r] */
    public t() {
        ? constantState = new Drawable.ConstantState();
        constantState.f3935c = null;
        constantState.f3936d = f3945r;
        constantState.f3934b = new q();
        this.f3946d = constantState;
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x002d A[Catch:{ IOException | XmlPullParserException -> 0x003e }] */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0036 A[Catch:{ IOException | XmlPullParserException -> 0x003e }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static androidx.vectordrawable.graphics.drawable.t a(android.content.res.Resources r6, int r7, android.content.res.Resources.Theme r8) {
        /*
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 24
            if (r0 < r1) goto L_0x0014
            androidx.vectordrawable.graphics.drawable.t r0 = new androidx.vectordrawable.graphics.drawable.t
            r0.<init>()
            java.lang.ThreadLocal r1 = B.q.f64a
            android.graphics.drawable.Drawable r6 = B.j.a(r6, r7, r8)
            r0.f3894c = r6
            return r0
        L_0x0014:
            java.lang.String r0 = "parser error"
            java.lang.String r1 = "VectorDrawableCompat"
            android.content.res.XmlResourceParser r7 = r6.getXml(r7)     // Catch:{ XmlPullParserException -> 0x0040, IOException -> 0x003e }
            android.util.AttributeSet r2 = android.util.Xml.asAttributeSet(r7)     // Catch:{ XmlPullParserException -> 0x0040, IOException -> 0x003e }
        L_0x0020:
            int r3 = r7.next()     // Catch:{ XmlPullParserException -> 0x0040, IOException -> 0x003e }
            r4 = 2
            if (r3 == r4) goto L_0x002b
            r5 = 1
            if (r3 == r5) goto L_0x002b
            goto L_0x0020
        L_0x002b:
            if (r3 != r4) goto L_0x0036
            androidx.vectordrawable.graphics.drawable.t r3 = new androidx.vectordrawable.graphics.drawable.t     // Catch:{ XmlPullParserException -> 0x0040, IOException -> 0x003e }
            r3.<init>()     // Catch:{ XmlPullParserException -> 0x0040, IOException -> 0x003e }
            r3.inflate(r6, r7, r2, r8)     // Catch:{ XmlPullParserException -> 0x0040, IOException -> 0x003e }
            goto L_0x0045
        L_0x0036:
            org.xmlpull.v1.XmlPullParserException r6 = new org.xmlpull.v1.XmlPullParserException     // Catch:{ XmlPullParserException -> 0x0040, IOException -> 0x003e }
            java.lang.String r7 = "No start tag found"
            r6.<init>(r7)     // Catch:{ XmlPullParserException -> 0x0040, IOException -> 0x003e }
            throw r6     // Catch:{ XmlPullParserException -> 0x0040, IOException -> 0x003e }
        L_0x003e:
            r6 = move-exception
            goto L_0x0041
        L_0x0040:
            r6 = move-exception
        L_0x0041:
            android.util.Log.e(r1, r0, r6)
            r3 = 0
        L_0x0045:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.vectordrawable.graphics.drawable.t.a(android.content.res.Resources, int, android.content.res.Resources$Theme):androidx.vectordrawable.graphics.drawable.t");
    }

    public final PorterDuffColorFilter b(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    public final boolean canApplyTheme() {
        Drawable drawable = this.f3894c;
        if (drawable == null) {
            return false;
        }
        a.b(drawable);
        return false;
    }

    public final void draw(Canvas canvas) {
        Paint paint;
        Canvas canvas2 = canvas;
        Drawable drawable = this.f3894c;
        if (drawable != null) {
            drawable.draw(canvas2);
            return;
        }
        Rect rect = this.f3952q;
        copyBounds(rect);
        if (rect.width() > 0 && rect.height() > 0) {
            ColorFilter colorFilter = this.g;
            if (colorFilter == null) {
                colorFilter = this.f3947f;
            }
            Matrix matrix = this.f3951p;
            canvas2.getMatrix(matrix);
            float[] fArr = this.f3950o;
            matrix.getValues(fArr);
            float abs = Math.abs(fArr[0]);
            float abs2 = Math.abs(fArr[4]);
            float abs3 = Math.abs(fArr[1]);
            float abs4 = Math.abs(fArr[3]);
            if (!(abs3 == 0.0f && abs4 == 0.0f)) {
                abs = 1.0f;
                abs2 = 1.0f;
            }
            int min = Math.min(2048, (int) (((float) rect.width()) * abs));
            int min2 = Math.min(2048, (int) (((float) rect.height()) * abs2));
            if (min > 0 && min2 > 0) {
                int save = canvas.save();
                canvas2.translate((float) rect.left, (float) rect.top);
                if (isAutoMirrored() && b.a(this) == 1) {
                    canvas2.translate((float) rect.width(), 0.0f);
                    canvas2.scale(-1.0f, 1.0f);
                }
                rect.offsetTo(0, 0);
                r rVar = this.f3946d;
                Bitmap bitmap = rVar.f3938f;
                if (!(bitmap != null && min == bitmap.getWidth() && min2 == rVar.f3938f.getHeight())) {
                    rVar.f3938f = Bitmap.createBitmap(min, min2, Bitmap.Config.ARGB_8888);
                    rVar.f3942k = true;
                }
                if (!this.f3949j) {
                    r rVar2 = this.f3946d;
                    rVar2.f3938f.eraseColor(0);
                    Canvas canvas3 = new Canvas(rVar2.f3938f);
                    q qVar = rVar2.f3934b;
                    qVar.a(qVar.g, q.f3919p, canvas3, min, min2);
                } else {
                    r rVar3 = this.f3946d;
                    if (!(!rVar3.f3942k && rVar3.g == rVar3.f3935c && rVar3.f3939h == rVar3.f3936d && rVar3.f3941j == rVar3.f3937e && rVar3.f3940i == rVar3.f3934b.getRootAlpha())) {
                        r rVar4 = this.f3946d;
                        rVar4.f3938f.eraseColor(0);
                        Canvas canvas4 = new Canvas(rVar4.f3938f);
                        q qVar2 = rVar4.f3934b;
                        qVar2.a(qVar2.g, q.f3919p, canvas4, min, min2);
                        r rVar5 = this.f3946d;
                        rVar5.g = rVar5.f3935c;
                        rVar5.f3939h = rVar5.f3936d;
                        rVar5.f3940i = rVar5.f3934b.getRootAlpha();
                        rVar5.f3941j = rVar5.f3937e;
                        rVar5.f3942k = false;
                    }
                }
                r rVar6 = this.f3946d;
                if (rVar6.f3934b.getRootAlpha() >= 255 && colorFilter == null) {
                    paint = null;
                } else {
                    if (rVar6.f3943l == null) {
                        Paint paint2 = new Paint();
                        rVar6.f3943l = paint2;
                        paint2.setFilterBitmap(true);
                    }
                    rVar6.f3943l.setAlpha(rVar6.f3934b.getRootAlpha());
                    rVar6.f3943l.setColorFilter(colorFilter);
                    paint = rVar6.f3943l;
                }
                canvas2.drawBitmap(rVar6.f3938f, (Rect) null, rect, paint);
                canvas2.restoreToCount(save);
            }
        }
    }

    public final int getAlpha() {
        Drawable drawable = this.f3894c;
        if (drawable != null) {
            return drawable.getAlpha();
        }
        return this.f3946d.f3934b.getRootAlpha();
    }

    public final int getChangingConfigurations() {
        Drawable drawable = this.f3894c;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f3946d.getChangingConfigurations();
    }

    public final ColorFilter getColorFilter() {
        Drawable drawable = this.f3894c;
        if (drawable != null) {
            return a.c(drawable);
        }
        return this.g;
    }

    public final Drawable.ConstantState getConstantState() {
        if (this.f3894c != null && Build.VERSION.SDK_INT >= 24) {
            return new s(this.f3894c.getConstantState());
        }
        this.f3946d.f3933a = getChangingConfigurations();
        return this.f3946d;
    }

    public final int getIntrinsicHeight() {
        Drawable drawable = this.f3894c;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.f3946d.f3934b.f3927i;
    }

    public final int getIntrinsicWidth() {
        Drawable drawable = this.f3894c;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.f3946d.f3934b.f3926h;
    }

    public final int getOpacity() {
        Drawable drawable = this.f3894c;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        Drawable drawable = this.f3894c;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, (Resources.Theme) null);
        }
    }

    public final void invalidateSelf() {
        Drawable drawable = this.f3894c;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    public final boolean isAutoMirrored() {
        Drawable drawable = this.f3894c;
        if (drawable != null) {
            return drawable.isAutoMirrored();
        }
        return this.f3946d.f3937e;
    }

    public final boolean isStateful() {
        ColorStateList colorStateList;
        Drawable drawable = this.f3894c;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (!super.isStateful()) {
            r rVar = this.f3946d;
            if (rVar != null) {
                q qVar = rVar.f3934b;
                if (qVar.n == null) {
                    qVar.n = Boolean.valueOf(qVar.g.a());
                }
                if (qVar.n.booleanValue() || ((colorStateList = this.f3946d.f3935c) != null && colorStateList.isStateful())) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARNING: type inference failed for: r0v3, types: [android.graphics.drawable.Drawable$ConstantState, androidx.vectordrawable.graphics.drawable.r] */
    public final Drawable mutate() {
        Drawable drawable = this.f3894c;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f3948i && super.mutate() == this) {
            r rVar = this.f3946d;
            ? constantState = new Drawable.ConstantState();
            constantState.f3935c = null;
            constantState.f3936d = f3945r;
            if (rVar != null) {
                constantState.f3933a = rVar.f3933a;
                q qVar = new q(rVar.f3934b);
                constantState.f3934b = qVar;
                if (rVar.f3934b.f3924e != null) {
                    qVar.f3924e = new Paint(rVar.f3934b.f3924e);
                }
                if (rVar.f3934b.f3923d != null) {
                    constantState.f3934b.f3923d = new Paint(rVar.f3934b.f3923d);
                }
                constantState.f3935c = rVar.f3935c;
                constantState.f3936d = rVar.f3936d;
                constantState.f3937e = rVar.f3937e;
            }
            this.f3946d = constantState;
            this.f3948i = true;
        }
        return this;
    }

    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f3894c;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    public final boolean onStateChange(int[] iArr) {
        boolean z2;
        PorterDuff.Mode mode;
        Drawable drawable = this.f3894c;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        r rVar = this.f3946d;
        ColorStateList colorStateList = rVar.f3935c;
        if (colorStateList == null || (mode = rVar.f3936d) == null) {
            z2 = false;
        } else {
            this.f3947f = b(colorStateList, mode);
            invalidateSelf();
            z2 = true;
        }
        q qVar = rVar.f3934b;
        if (qVar.n == null) {
            qVar.n = Boolean.valueOf(qVar.g.a());
        }
        if (qVar.n.booleanValue()) {
            boolean b3 = rVar.f3934b.g.b(iArr);
            rVar.f3942k |= b3;
            if (b3) {
                invalidateSelf();
                return true;
            }
        }
        return z2;
    }

    public final void scheduleSelf(Runnable runnable, long j2) {
        Drawable drawable = this.f3894c;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j2);
        } else {
            super.scheduleSelf(runnable, j2);
        }
    }

    public final void setAlpha(int i2) {
        Drawable drawable = this.f3894c;
        if (drawable != null) {
            drawable.setAlpha(i2);
        } else if (this.f3946d.f3934b.getRootAlpha() != i2) {
            this.f3946d.f3934b.setRootAlpha(i2);
            invalidateSelf();
        }
    }

    public final void setAutoMirrored(boolean z2) {
        Drawable drawable = this.f3894c;
        if (drawable != null) {
            drawable.setAutoMirrored(z2);
        } else {
            this.f3946d.f3937e = z2;
        }
    }

    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f3894c;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
            return;
        }
        this.g = colorFilter;
        invalidateSelf();
    }

    public final void setTint(int i2) {
        Drawable drawable = this.f3894c;
        if (drawable != null) {
            android.support.v4.media.session.b.z(drawable, i2);
        } else {
            setTintList(ColorStateList.valueOf(i2));
        }
    }

    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f3894c;
        if (drawable != null) {
            a.h(drawable, colorStateList);
            return;
        }
        r rVar = this.f3946d;
        if (rVar.f3935c != colorStateList) {
            rVar.f3935c = colorStateList;
            this.f3947f = b(colorStateList, rVar.f3936d);
            invalidateSelf();
        }
    }

    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f3894c;
        if (drawable != null) {
            a.i(drawable, mode);
            return;
        }
        r rVar = this.f3946d;
        if (rVar.f3936d != mode) {
            rVar.f3936d = mode;
            this.f3947f = b(rVar.f3935c, mode);
            invalidateSelf();
        }
    }

    public final boolean setVisible(boolean z2, boolean z3) {
        Drawable drawable = this.f3894c;
        return drawable != null ? drawable.setVisible(z2, z3) : super.setVisible(z2, z3);
    }

    public final void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f3894c;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    /* JADX WARNING: type inference failed for: r9v19, types: [androidx.vectordrawable.graphics.drawable.p, androidx.vectordrawable.graphics.drawable.m, java.lang.Object] */
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        q qVar;
        int i2;
        int i3;
        boolean z2;
        int i4;
        boolean z3;
        Paint.Cap cap;
        Paint.Join join;
        Resources resources2 = resources;
        XmlPullParser xmlPullParser2 = xmlPullParser;
        AttributeSet attributeSet2 = attributeSet;
        Resources.Theme theme2 = theme;
        Drawable drawable = this.f3894c;
        if (drawable != null) {
            a.d(drawable, resources2, xmlPullParser2, attributeSet2, theme2);
            return;
        }
        r rVar = this.f3946d;
        rVar.f3934b = new q();
        TypedArray f2 = B.b.f(resources2, theme2, attributeSet2, a.f3869a);
        r rVar2 = this.f3946d;
        q qVar2 = rVar2.f3934b;
        int i5 = !B.b.c(xmlPullParser2, "tintMode") ? -1 : f2.getInt(6, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        int i6 = 3;
        if (i5 == 3) {
            mode = PorterDuff.Mode.SRC_OVER;
        } else if (i5 != 5) {
            if (i5 != 9) {
                switch (i5) {
                    case 14:
                        mode = PorterDuff.Mode.MULTIPLY;
                        break;
                    case 15:
                        mode = PorterDuff.Mode.SCREEN;
                        break;
                    case 16:
                        mode = PorterDuff.Mode.ADD;
                        break;
                }
            } else {
                mode = PorterDuff.Mode.SRC_ATOP;
            }
        }
        rVar2.f3936d = mode;
        int i7 = 1;
        ColorStateList colorStateList = null;
        boolean z4 = false;
        if (B.b.c(xmlPullParser2, "tint")) {
            TypedValue typedValue = new TypedValue();
            f2.getValue(1, typedValue);
            int i8 = typedValue.type;
            if (i8 == 2) {
                throw new UnsupportedOperationException("Failed to resolve attribute at index 1: " + typedValue);
            } else if (i8 < 28 || i8 > 31) {
                Resources resources3 = f2.getResources();
                int resourceId = f2.getResourceId(1, 0);
                ThreadLocal threadLocal = c.f41a;
                try {
                    colorStateList = c.a(resources3, resources3.getXml(resourceId), theme2);
                } catch (Exception e2) {
                    Log.e("CSLCompat", "Failed to inflate ColorStateList.", e2);
                }
            } else {
                colorStateList = ColorStateList.valueOf(typedValue.data);
            }
        }
        ColorStateList colorStateList2 = colorStateList;
        if (colorStateList2 != null) {
            rVar2.f3935c = colorStateList2;
        }
        boolean z5 = rVar2.f3937e;
        if (B.b.c(xmlPullParser2, "autoMirrored")) {
            z5 = f2.getBoolean(5, z5);
        }
        rVar2.f3937e = z5;
        float f3 = qVar2.f3928j;
        if (B.b.c(xmlPullParser2, "viewportWidth")) {
            f3 = f2.getFloat(7, f3);
        }
        qVar2.f3928j = f3;
        float f4 = qVar2.f3929k;
        if (B.b.c(xmlPullParser2, "viewportHeight")) {
            f4 = f2.getFloat(8, f4);
        }
        qVar2.f3929k = f4;
        if (qVar2.f3928j <= 0.0f) {
            throw new XmlPullParserException(f2.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        } else if (f4 > 0.0f) {
            qVar2.f3926h = f2.getDimension(3, qVar2.f3926h);
            float dimension = f2.getDimension(2, qVar2.f3927i);
            qVar2.f3927i = dimension;
            if (qVar2.f3926h <= 0.0f) {
                throw new XmlPullParserException(f2.getPositionDescription() + "<vector> tag requires width > 0");
            } else if (dimension > 0.0f) {
                float alpha = qVar2.getAlpha();
                if (B.b.c(xmlPullParser2, "alpha")) {
                    alpha = f2.getFloat(4, alpha);
                }
                qVar2.setAlpha(alpha);
                String string = f2.getString(0);
                if (string != null) {
                    qVar2.f3931m = string;
                    qVar2.f3932o.put(string, qVar2);
                }
                f2.recycle();
                rVar.f3933a = getChangingConfigurations();
                rVar.f3942k = true;
                r rVar3 = this.f3946d;
                q qVar3 = rVar3.f3934b;
                ArrayDeque arrayDeque = new ArrayDeque();
                arrayDeque.push(qVar3.g);
                int eventType = xmlPullParser.getEventType();
                int depth = xmlPullParser.getDepth() + 1;
                boolean z6 = true;
                while (eventType != i7 && (xmlPullParser.getDepth() >= depth || eventType != i6)) {
                    if (eventType == 2) {
                        String name = xmlPullParser.getName();
                        n nVar = (n) arrayDeque.peek();
                        if (nVar != null) {
                            boolean equals = "path".equals(name);
                            ArrayList arrayList = nVar.f3905b;
                            i2 = depth;
                            C0379f fVar = qVar3.f3932o;
                            if (equals) {
                                ? pVar = new p();
                                pVar.f3896f = 0.0f;
                                pVar.f3897h = 1.0f;
                                pVar.f3898i = 1.0f;
                                pVar.f3899j = 0.0f;
                                pVar.f3900k = 1.0f;
                                pVar.f3901l = 0.0f;
                                Paint.Cap cap2 = Paint.Cap.BUTT;
                                pVar.f3902m = cap2;
                                Paint.Join join2 = Paint.Join.MITER;
                                pVar.n = join2;
                                qVar = qVar3;
                                pVar.f3903o = 4.0f;
                                TypedArray f5 = B.b.f(resources2, theme2, attributeSet2, a.f3871c);
                                if (B.b.c(xmlPullParser2, "pathData")) {
                                    Paint.Cap cap3 = cap2;
                                    String string2 = f5.getString(0);
                                    if (string2 != null) {
                                        pVar.f3916b = string2;
                                    }
                                    String string3 = f5.getString(2);
                                    if (string3 != null) {
                                        pVar.f3915a = C0073a.j(string3);
                                    }
                                    pVar.g = B.b.a(f5, xmlPullParser2, theme2, "fillColor", 1);
                                    float f6 = pVar.f3898i;
                                    if (B.b.c(xmlPullParser2, "fillAlpha")) {
                                        f6 = f5.getFloat(12, f6);
                                    }
                                    pVar.f3898i = f6;
                                    int i9 = !B.b.c(xmlPullParser2, "strokeLineCap") ? -1 : f5.getInt(8, -1);
                                    Paint.Cap cap4 = pVar.f3902m;
                                    Paint.Join join3 = join2;
                                    if (i9 != 0) {
                                        cap = i9 != 1 ? i9 != 2 ? cap4 : Paint.Cap.SQUARE : Paint.Cap.ROUND;
                                    } else {
                                        cap = cap3;
                                    }
                                    pVar.f3902m = cap;
                                    int i10 = !B.b.c(xmlPullParser2, "strokeLineJoin") ? -1 : f5.getInt(9, -1);
                                    Paint.Join join4 = pVar.n;
                                    if (i10 != 0) {
                                        join = i10 != 1 ? i10 != 2 ? join4 : Paint.Join.BEVEL : Paint.Join.ROUND;
                                    } else {
                                        join = join3;
                                    }
                                    pVar.n = join;
                                    float f7 = pVar.f3903o;
                                    if (B.b.c(xmlPullParser2, "strokeMiterLimit")) {
                                        f7 = f5.getFloat(10, f7);
                                    }
                                    pVar.f3903o = f7;
                                    pVar.f3895e = B.b.a(f5, xmlPullParser2, theme2, "strokeColor", 3);
                                    float f8 = pVar.f3897h;
                                    if (B.b.c(xmlPullParser2, "strokeAlpha")) {
                                        f8 = f5.getFloat(11, f8);
                                    }
                                    pVar.f3897h = f8;
                                    float f9 = pVar.f3896f;
                                    if (B.b.c(xmlPullParser2, "strokeWidth")) {
                                        f9 = f5.getFloat(4, f9);
                                    }
                                    pVar.f3896f = f9;
                                    float f10 = pVar.f3900k;
                                    if (B.b.c(xmlPullParser2, "trimPathEnd")) {
                                        f10 = f5.getFloat(6, f10);
                                    }
                                    pVar.f3900k = f10;
                                    float f11 = pVar.f3901l;
                                    if (B.b.c(xmlPullParser2, "trimPathOffset")) {
                                        f11 = f5.getFloat(7, f11);
                                    }
                                    pVar.f3901l = f11;
                                    float f12 = pVar.f3899j;
                                    if (B.b.c(xmlPullParser2, "trimPathStart")) {
                                        f12 = f5.getFloat(5, f12);
                                    }
                                    pVar.f3899j = f12;
                                    int i11 = pVar.f3917c;
                                    if (B.b.c(xmlPullParser2, "fillType")) {
                                        i11 = f5.getInt(13, i11);
                                    }
                                    pVar.f3917c = i11;
                                }
                                f5.recycle();
                                arrayList.add(pVar);
                                if (pVar.getPathName() != null) {
                                    fVar.put(pVar.getPathName(), pVar);
                                }
                                rVar3.f3933a |= pVar.f3918d;
                                z3 = false;
                                i3 = 1;
                                z6 = false;
                            } else {
                                qVar = qVar3;
                                if ("clip-path".equals(name)) {
                                    p pVar2 = new p();
                                    if (B.b.c(xmlPullParser2, "pathData")) {
                                        TypedArray f13 = B.b.f(resources2, theme2, attributeSet2, a.f3872d);
                                        String string4 = f13.getString(0);
                                        if (string4 != null) {
                                            pVar2.f3916b = string4;
                                        }
                                        String string5 = f13.getString(1);
                                        if (string5 != null) {
                                            pVar2.f3915a = C0073a.j(string5);
                                        }
                                        pVar2.f3917c = !B.b.c(xmlPullParser2, "fillType") ? 0 : f13.getInt(2, 0);
                                        f13.recycle();
                                    }
                                    arrayList.add(pVar2);
                                    if (pVar2.getPathName() != null) {
                                        fVar.put(pVar2.getPathName(), pVar2);
                                    }
                                    rVar3.f3933a = pVar2.f3918d | rVar3.f3933a;
                                } else if ("group".equals(name)) {
                                    n nVar2 = new n();
                                    TypedArray f14 = B.b.f(resources2, theme2, attributeSet2, a.f3870b);
                                    float f15 = nVar2.f3906c;
                                    if (B.b.c(xmlPullParser2, "rotation")) {
                                        f15 = f14.getFloat(5, f15);
                                    }
                                    nVar2.f3906c = f15;
                                    i3 = 1;
                                    nVar2.f3907d = f14.getFloat(1, nVar2.f3907d);
                                    nVar2.f3908e = f14.getFloat(2, nVar2.f3908e);
                                    float f16 = nVar2.f3909f;
                                    if (B.b.c(xmlPullParser2, "scaleX")) {
                                        f16 = f14.getFloat(3, f16);
                                    }
                                    nVar2.f3909f = f16;
                                    float f17 = nVar2.g;
                                    if (B.b.c(xmlPullParser2, "scaleY")) {
                                        f17 = f14.getFloat(4, f17);
                                    }
                                    nVar2.g = f17;
                                    float f18 = nVar2.f3910h;
                                    if (B.b.c(xmlPullParser2, "translateX")) {
                                        f18 = f14.getFloat(6, f18);
                                    }
                                    nVar2.f3910h = f18;
                                    float f19 = nVar2.f3911i;
                                    if (B.b.c(xmlPullParser2, "translateY")) {
                                        f19 = f14.getFloat(7, f19);
                                    }
                                    nVar2.f3911i = f19;
                                    z3 = false;
                                    String string6 = f14.getString(0);
                                    if (string6 != null) {
                                        nVar2.f3914l = string6;
                                    }
                                    nVar2.c();
                                    f14.recycle();
                                    arrayList.add(nVar2);
                                    arrayDeque.push(nVar2);
                                    if (nVar2.getGroupName() != null) {
                                        fVar.put(nVar2.getGroupName(), nVar2);
                                    }
                                    rVar3.f3933a = nVar2.f3913k | rVar3.f3933a;
                                }
                                z3 = false;
                                i3 = 1;
                            }
                        } else {
                            qVar = qVar3;
                            i2 = depth;
                            i3 = i7;
                            z3 = z4;
                        }
                        z2 = z3;
                        i4 = 3;
                    } else {
                        qVar = qVar3;
                        i2 = depth;
                        i3 = i7;
                        z2 = z4;
                        i4 = 3;
                        if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                            arrayDeque.pop();
                        }
                    }
                    eventType = xmlPullParser.next();
                    i6 = i4;
                    z4 = z2;
                    i7 = i3;
                    depth = i2;
                    qVar3 = qVar;
                }
                if (!z6) {
                    this.f3947f = b(rVar.f3935c, rVar.f3936d);
                    return;
                }
                throw new XmlPullParserException("no path defined");
            } else {
                throw new XmlPullParserException(f2.getPositionDescription() + "<vector> tag requires height > 0");
            }
        } else {
            throw new XmlPullParserException(f2.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
    }

    public t(r rVar) {
        this.f3946d = rVar;
        this.f3947f = b(rVar.f3935c, rVar.f3936d);
    }
}
