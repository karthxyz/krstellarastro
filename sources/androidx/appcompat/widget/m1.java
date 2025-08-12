package androidx.appcompat.widget;

import A.i;
import B.q;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;

public final class m1 {

    /* renamed from: a  reason: collision with root package name */
    public final Context f2450a;

    /* renamed from: b  reason: collision with root package name */
    public final TypedArray f2451b;

    /* renamed from: c  reason: collision with root package name */
    public TypedValue f2452c;

    public m1(Context context, TypedArray typedArray) {
        this.f2450a = context;
        this.f2451b = typedArray;
    }

    public static m1 e(Context context, AttributeSet attributeSet, int[] iArr) {
        return new m1(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    public static m1 f(Context context, AttributeSet attributeSet, int[] iArr, int i2, int i3) {
        return new m1(context, context.obtainStyledAttributes(attributeSet, iArr, i2, i3));
    }

    public final ColorStateList a(int i2) {
        int resourceId;
        ColorStateList colorStateList;
        TypedArray typedArray = this.f2451b;
        if (!typedArray.hasValue(i2) || (resourceId = typedArray.getResourceId(i2, 0)) == 0 || (colorStateList = i.getColorStateList(this.f2450a, resourceId)) == null) {
            return typedArray.getColorStateList(i2);
        }
        return colorStateList;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0008, code lost:
        r1 = r0.getResourceId(r3, 0);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.drawable.Drawable b(int r3) {
        /*
            r2 = this;
            android.content.res.TypedArray r0 = r2.f2451b
            boolean r1 = r0.hasValue(r3)
            if (r1 == 0) goto L_0x0016
            r1 = 0
            int r1 = r0.getResourceId(r3, r1)
            if (r1 == 0) goto L_0x0016
            android.content.Context r3 = r2.f2450a
            android.graphics.drawable.Drawable r3 = t0.C0402G.o(r3, r1)
            return r3
        L_0x0016:
            android.graphics.drawable.Drawable r3 = r0.getDrawable(r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.m1.b(int):android.graphics.drawable.Drawable");
    }

    public final Drawable c(int i2) {
        int resourceId;
        Drawable g;
        if (!this.f2451b.hasValue(i2) || (resourceId = this.f2451b.getResourceId(i2, 0)) == 0) {
            return null;
        }
        C0139z a3 = C0139z.a();
        Context context = this.f2450a;
        synchronized (a3) {
            g = a3.f2561a.g(context, resourceId, true);
        }
        return g;
    }

    public final Typeface d(int i2, int i3, C0095d0 d0Var) {
        int resourceId = this.f2451b.getResourceId(i2, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.f2452c == null) {
            this.f2452c = new TypedValue();
        }
        TypedValue typedValue = this.f2452c;
        ThreadLocal threadLocal = q.f64a;
        Context context = this.f2450a;
        if (context.isRestricted()) {
            return null;
        }
        return q.c(context, resourceId, typedValue, i3, d0Var, true, false);
    }

    public final void g() {
        this.f2451b.recycle();
    }
}
