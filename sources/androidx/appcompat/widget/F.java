package androidx.appcompat.widget;

import P.f;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.core.view.C0144b0;
import e.C0310a;
import t0.C0402G;

public final class F {

    /* renamed from: a  reason: collision with root package name */
    public final ImageView f2276a;

    /* renamed from: b  reason: collision with root package name */
    public k1 f2277b;

    /* renamed from: c  reason: collision with root package name */
    public int f2278c = 0;

    public F(ImageView imageView) {
        this.f2276a = imageView;
    }

    public final void a() {
        k1 k1Var;
        ImageView imageView = this.f2276a;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            C0138y0.a(drawable);
        }
        if (drawable != null && (k1Var = this.f2277b) != null) {
            C0139z.e(drawable, k1Var, imageView.getDrawableState());
        }
    }

    public final void b(AttributeSet attributeSet, int i2) {
        ImageView imageView = this.f2276a;
        Context context = imageView.getContext();
        int[] iArr = C0310a.f4612f;
        m1 f2 = m1.f(context, attributeSet, iArr, i2, 0);
        C0144b0.n(imageView, imageView.getContext(), iArr, attributeSet, f2.f2451b, i2);
        try {
            Drawable drawable = imageView.getDrawable();
            TypedArray typedArray = f2.f2451b;
            if (drawable == null) {
                int resourceId = typedArray.getResourceId(1, -1);
                if (!(resourceId == -1 || (drawable = C0402G.o(imageView.getContext(), resourceId)) == null)) {
                    imageView.setImageDrawable(drawable);
                }
            }
            if (drawable != null) {
                C0138y0.a(drawable);
            }
            if (typedArray.hasValue(2)) {
                f.c(imageView, f2.a(2));
            }
            if (typedArray.hasValue(3)) {
                f.d(imageView, C0138y0.c(typedArray.getInt(3, -1), (PorterDuff.Mode) null));
            }
            f2.g();
        } catch (Throwable th) {
            f2.g();
            throw th;
        }
    }

    public final void c(int i2) {
        Drawable drawable;
        ImageView imageView = this.f2276a;
        if (i2 != 0) {
            drawable = C0402G.o(imageView.getContext(), i2);
            if (drawable != null) {
                C0138y0.a(drawable);
            }
        } else {
            drawable = null;
        }
        imageView.setImageDrawable(drawable);
        a();
    }
}
