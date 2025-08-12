package androidx.appcompat.widget;

import android.graphics.Insets;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.support.v4.media.session.b;
import java.lang.reflect.InvocationTargetException;

/* renamed from: androidx.appcompat.widget.y0  reason: case insensitive filesystem */
public abstract class C0138y0 {

    /* renamed from: a  reason: collision with root package name */
    public static final int[] f2554a = {16842912};

    /* renamed from: b  reason: collision with root package name */
    public static final int[] f2555b = new int[0];

    /* renamed from: c  reason: collision with root package name */
    public static final Rect f2556c = new Rect();

    public static void a(Drawable drawable) {
        String name = drawable.getClass().getName();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29 && i2 < 31 && "android.graphics.drawable.ColorStateListDrawable".equals(name)) {
            int[] state = drawable.getState();
            if (state == null || state.length == 0) {
                drawable.setState(f2554a);
            } else {
                drawable.setState(f2555b);
            }
            drawable.setState(state);
        }
    }

    public static Rect b(Drawable drawable) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29) {
            Insets a3 = C0136x0.a(drawable);
            return new Rect(a3.left, a3.top, a3.right, a3.bottom);
        }
        Drawable G2 = b.G(drawable);
        if (i2 >= 29) {
            boolean z2 = C0134w0.f2523a;
        } else if (C0134w0.f2523a) {
            try {
                Object invoke = C0134w0.f2524b.invoke(G2, (Object[]) null);
                if (invoke != null) {
                    return new Rect(C0134w0.f2525c.getInt(invoke), C0134w0.f2526d.getInt(invoke), C0134w0.f2527e.getInt(invoke), C0134w0.f2528f.getInt(invoke));
                }
            } catch (IllegalAccessException | InvocationTargetException unused) {
            }
        }
        return f2556c;
    }

    public static PorterDuff.Mode c(int i2, PorterDuff.Mode mode) {
        if (i2 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i2 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i2 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i2) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }
}
