package androidx.core.view;

import C.f;
import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.Build;
import android.support.v4.media.session.b;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;

public abstract class D0 extends I0 {

    /* renamed from: h  reason: collision with root package name */
    public static boolean f2872h = false;

    /* renamed from: i  reason: collision with root package name */
    public static Method f2873i;

    /* renamed from: j  reason: collision with root package name */
    public static Class f2874j;

    /* renamed from: k  reason: collision with root package name */
    public static Field f2875k;

    /* renamed from: l  reason: collision with root package name */
    public static Field f2876l;

    /* renamed from: c  reason: collision with root package name */
    public final WindowInsets f2877c;

    /* renamed from: d  reason: collision with root package name */
    public f[] f2878d;

    /* renamed from: e  reason: collision with root package name */
    public f f2879e = null;

    /* renamed from: f  reason: collision with root package name */
    public L0 f2880f;
    public f g;

    public D0(L0 l02, WindowInsets windowInsets) {
        super(l02);
        this.f2877c = windowInsets;
    }

    @SuppressLint({"WrongConstant"})
    private f r(int i2, boolean z2) {
        f fVar = f.f92e;
        for (int i3 = 1; i3 <= 256; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                fVar = f.a(fVar, s(i3, z2));
            }
        }
        return fVar;
    }

    private f t() {
        L0 l02 = this.f2880f;
        if (l02 != null) {
            return l02.f2900a.h();
        }
        return f.f92e;
    }

    private f u(View view) {
        if (Build.VERSION.SDK_INT < 30) {
            if (!f2872h) {
                v();
            }
            Method method = f2873i;
            if (!(method == null || f2874j == null || f2875k == null)) {
                try {
                    Object invoke = method.invoke(view, (Object[]) null);
                    if (invoke == null) {
                        Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                        return null;
                    }
                    Rect rect = (Rect) f2875k.get(f2876l.get(invoke));
                    if (rect != null) {
                        return f.b(rect.left, rect.top, rect.right, rect.bottom);
                    }
                    return null;
                } catch (ReflectiveOperationException e2) {
                    Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e2.getMessage(), e2);
                }
            }
            return null;
        }
        throw new UnsupportedOperationException("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
    }

    @SuppressLint({"PrivateApi"})
    private static void v() {
        try {
            f2873i = View.class.getDeclaredMethod("getViewRootImpl", (Class[]) null);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            f2874j = cls;
            f2875k = cls.getDeclaredField("mVisibleInsets");
            f2876l = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            f2875k.setAccessible(true);
            f2876l.setAccessible(true);
        } catch (ReflectiveOperationException e2) {
            Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e2.getMessage(), e2);
        }
        f2872h = true;
    }

    public void d(View view) {
        f u2 = u(view);
        if (u2 == null) {
            u2 = f.f92e;
        }
        w(u2);
    }

    public boolean equals(Object obj) {
        if (!super.equals(obj)) {
            return false;
        }
        return Objects.equals(this.g, ((D0) obj).g);
    }

    public f f(int i2) {
        return r(i2, false);
    }

    public final f j() {
        if (this.f2879e == null) {
            WindowInsets windowInsets = this.f2877c;
            this.f2879e = f.b(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        return this.f2879e;
    }

    public L0 l(int i2, int i3, int i4, int i5) {
        C0 c02;
        L0 h2 = L0.h((View) null, this.f2877c);
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 30) {
            c02 = new B0(h2);
        } else if (i6 >= 29) {
            c02 = new A0(h2);
        } else {
            c02 = new z0(h2);
        }
        c02.g(L0.e(j(), i2, i3, i4, i5));
        c02.e(L0.e(h(), i2, i3, i4, i5));
        return c02.b();
    }

    public boolean n() {
        return this.f2877c.isRound();
    }

    public void o(f[] fVarArr) {
        this.f2878d = fVarArr;
    }

    public void p(L0 l02) {
        this.f2880f = l02;
    }

    public f s(int i2, boolean z2) {
        int i3;
        C0159j jVar;
        int i4;
        int i5;
        int i6;
        int i7 = 0;
        if (i2 != 1) {
            f fVar = null;
            if (i2 != 2) {
                f fVar2 = f.f92e;
                if (i2 == 8) {
                    f[] fVarArr = this.f2878d;
                    if (fVarArr != null) {
                        fVar = fVarArr[b.r(8)];
                    }
                    if (fVar != null) {
                        return fVar;
                    }
                    f j2 = j();
                    f t2 = t();
                    int i8 = j2.f96d;
                    if (i8 > t2.f96d) {
                        return f.b(0, 0, 0, i8);
                    }
                    f fVar3 = this.g;
                    if (fVar3 == null || fVar3.equals(fVar2) || (i3 = this.g.f96d) <= t2.f96d) {
                        return fVar2;
                    }
                    return f.b(0, 0, 0, i3);
                } else if (i2 == 16) {
                    return i();
                } else {
                    if (i2 == 32) {
                        return g();
                    }
                    if (i2 == 64) {
                        return k();
                    }
                    if (i2 != 128) {
                        return fVar2;
                    }
                    L0 l02 = this.f2880f;
                    if (l02 != null) {
                        jVar = l02.f2900a.e();
                    } else {
                        jVar = e();
                    }
                    if (jVar == null) {
                        return fVar2;
                    }
                    int i9 = Build.VERSION.SDK_INT;
                    if (i9 >= 28) {
                        i4 = C0157i.d(jVar.f2944a);
                    } else {
                        i4 = 0;
                    }
                    if (i9 >= 28) {
                        i5 = C0157i.f(jVar.f2944a);
                    } else {
                        i5 = 0;
                    }
                    if (i9 >= 28) {
                        i6 = C0157i.e(jVar.f2944a);
                    } else {
                        i6 = 0;
                    }
                    if (i9 >= 28) {
                        i7 = C0157i.c(jVar.f2944a);
                    }
                    return f.b(i4, i5, i6, i7);
                }
            } else if (z2) {
                f t3 = t();
                f h2 = h();
                return f.b(Math.max(t3.f93a, h2.f93a), 0, Math.max(t3.f95c, h2.f95c), Math.max(t3.f96d, h2.f96d));
            } else {
                f j3 = j();
                L0 l03 = this.f2880f;
                if (l03 != null) {
                    fVar = l03.f2900a.h();
                }
                int i10 = j3.f96d;
                if (fVar != null) {
                    i10 = Math.min(i10, fVar.f96d);
                }
                return f.b(j3.f93a, 0, j3.f95c, i10);
            }
        } else if (z2) {
            return f.b(0, Math.max(t().f94b, j().f94b), 0, 0);
        } else {
            return f.b(0, j().f94b, 0, 0);
        }
    }

    public void w(f fVar) {
        this.g = fVar;
    }
}
