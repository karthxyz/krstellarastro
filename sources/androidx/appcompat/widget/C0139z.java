package androidx.appcompat.widget;

import H0.H;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.Log;

/* renamed from: androidx.appcompat.widget.z  reason: case insensitive filesystem */
public final class C0139z {

    /* renamed from: b  reason: collision with root package name */
    public static final PorterDuff.Mode f2559b = PorterDuff.Mode.SRC_IN;

    /* renamed from: c  reason: collision with root package name */
    public static C0139z f2560c;

    /* renamed from: a  reason: collision with root package name */
    public C0087a1 f2561a;

    public static synchronized C0139z a() {
        C0139z zVar;
        synchronized (C0139z.class) {
            try {
                if (f2560c == null) {
                    d();
                }
                zVar = f2560c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zVar;
    }

    public static synchronized PorterDuffColorFilter c(int i2, PorterDuff.Mode mode) {
        PorterDuffColorFilter h2;
        synchronized (C0139z.class) {
            h2 = C0087a1.h(i2, mode);
        }
        return h2;
    }

    /* JADX WARNING: type inference failed for: r1v2, types: [androidx.appcompat.widget.z, java.lang.Object] */
    public static synchronized void d() {
        synchronized (C0139z.class) {
            if (f2560c == null) {
                ? obj = new Object();
                f2560c = obj;
                obj.f2561a = C0087a1.d();
                f2560c.f2561a.l(new H());
            }
        }
    }

    public static void e(Drawable drawable, k1 k1Var, int[] iArr) {
        ColorStateList colorStateList;
        PorterDuff.Mode mode;
        PorterDuff.Mode mode2 = C0087a1.f2389h;
        int[] state = drawable.getState();
        if (drawable.mutate() == drawable) {
            if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
                drawable.setState(new int[0]);
                drawable.setState(state);
            }
            boolean z2 = k1Var.f2446d;
            if (z2 || k1Var.f2445c) {
                PorterDuffColorFilter porterDuffColorFilter = null;
                if (z2) {
                    colorStateList = k1Var.f2443a;
                } else {
                    colorStateList = null;
                }
                if (k1Var.f2445c) {
                    mode = k1Var.f2444b;
                } else {
                    mode = C0087a1.f2389h;
                }
                if (!(colorStateList == null || mode == null)) {
                    porterDuffColorFilter = C0087a1.h(colorStateList.getColorForState(iArr, 0), mode);
                }
                drawable.setColorFilter(porterDuffColorFilter);
            } else {
                drawable.clearColorFilter();
            }
            if (Build.VERSION.SDK_INT <= 23) {
                drawable.invalidateSelf();
                return;
            }
            return;
        }
        Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
    }

    public final synchronized Drawable b(Context context, int i2) {
        return this.f2561a.f(context, i2);
    }
}
