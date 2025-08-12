package androidx.appcompat.widget;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.view.MenuItem;
import android.widget.PopupWindow;
import androidx.appcompat.view.menu.o;
import androidx.appcompat.view.menu.q;
import java.lang.reflect.Method;

public final class X0 extends S0 implements T0 {

    /* renamed from: M  reason: collision with root package name */
    public static final Method f2374M;

    /* renamed from: L  reason: collision with root package name */
    public T0 f2375L;

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                f2374M = PopupWindow.class.getDeclaredMethod("setTouchModal", new Class[]{Boolean.TYPE});
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    public final void c(o oVar, MenuItem menuItem) {
        T0 t02 = this.f2375L;
        if (t02 != null) {
            t02.c(oVar, menuItem);
        }
    }

    public final void d(o oVar, q qVar) {
        T0 t02 = this.f2375L;
        if (t02 != null) {
            t02.d(oVar, qVar);
        }
    }

    public final F0 o(Context context, boolean z2) {
        W0 w02 = new W0(context, z2);
        w02.setHoverListener(this);
        return w02;
    }
}
