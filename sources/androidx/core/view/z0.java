package androidx.core.view;

import C.f;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;

public final class z0 extends C0 {

    /* renamed from: e  reason: collision with root package name */
    public static Field f2992e = null;

    /* renamed from: f  reason: collision with root package name */
    public static boolean f2993f = false;
    public static Constructor g = null;

    /* renamed from: h  reason: collision with root package name */
    public static boolean f2994h = false;

    /* renamed from: c  reason: collision with root package name */
    public WindowInsets f2995c;

    /* renamed from: d  reason: collision with root package name */
    public f f2996d;

    public z0() {
        this.f2995c = i();
    }

    private static WindowInsets i() {
        Class<WindowInsets> cls = WindowInsets.class;
        if (!f2993f) {
            try {
                f2992e = cls.getDeclaredField("CONSUMED");
            } catch (ReflectiveOperationException e2) {
                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets.CONSUMED field", e2);
            }
            f2993f = true;
        }
        Field field = f2992e;
        if (field != null) {
            try {
                WindowInsets windowInsets = (WindowInsets) field.get((Object) null);
                if (windowInsets != null) {
                    return new WindowInsets(windowInsets);
                }
            } catch (ReflectiveOperationException e3) {
                Log.i("WindowInsetsCompat", "Could not get value from WindowInsets.CONSUMED field", e3);
            }
        }
        if (!f2994h) {
            try {
                g = cls.getConstructor(new Class[]{Rect.class});
            } catch (ReflectiveOperationException e4) {
                Log.i("WindowInsetsCompat", "Could not retrieve WindowInsets(Rect) constructor", e4);
            }
            f2994h = true;
        }
        Constructor constructor = g;
        if (constructor != null) {
            try {
                return (WindowInsets) constructor.newInstance(new Object[]{new Rect()});
            } catch (ReflectiveOperationException e5) {
                Log.i("WindowInsetsCompat", "Could not invoke WindowInsets(Rect) constructor", e5);
            }
        }
        return null;
    }

    public L0 b() {
        a();
        L0 h2 = L0.h((View) null, this.f2995c);
        f[] fVarArr = this.f2870b;
        I0 i02 = h2.f2900a;
        i02.o(fVarArr);
        i02.q(this.f2996d);
        return h2;
    }

    public void e(f fVar) {
        this.f2996d = fVar;
    }

    public void g(f fVar) {
        WindowInsets windowInsets = this.f2995c;
        if (windowInsets != null) {
            this.f2995c = windowInsets.replaceSystemWindowInsets(fVar.f93a, fVar.f94b, fVar.f95c, fVar.f96d);
        }
    }

    public z0(L0 l02) {
        super(l02);
        this.f2995c = l02.g();
    }
}
