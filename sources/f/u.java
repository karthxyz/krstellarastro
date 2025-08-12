package f;

import A.i;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.appcompat.view.menu.o;
import androidx.appcompat.view.menu.z;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.C0128t0;
import androidx.appcompat.widget.D1;
import androidx.appcompat.widget.E1;
import androidx.core.view.C0144b0;
import androidx.core.view.C0179x;
import androidx.core.view.L0;
import androidx.core.view.P;
import com.guruvashishta.brahmaved.R;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

public final class u implements C0179x, C0128t0, z {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f4889c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ D f4890d;

    public /* synthetic */ u(D d2, int i2) {
        this.f4889c = i2;
        this.f4890d = d2;
    }

    public boolean c(o oVar) {
        Window.Callback callback;
        switch (this.f4889c) {
            case 2:
                Window.Callback callback2 = this.f4890d.f4735t.getCallback();
                if (callback2 == null) {
                    return true;
                }
                callback2.onMenuOpened(108, oVar);
                return true;
            default:
                if (oVar != oVar.getRootMenu()) {
                    return true;
                }
                D d2 = this.f4890d;
                if (!d2.f4706N || (callback = d2.f4735t.getCallback()) == null || d2.f4716Y) {
                    return true;
                }
                callback.onMenuOpened(108, oVar);
                return true;
        }
    }

    public L0 onApplyWindowInsets(View view, L0 l02) {
        boolean z2;
        View view2;
        L0 l03;
        int i2;
        int i3;
        boolean z3;
        int i4;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i5;
        boolean z4 = true;
        int i6 = 0;
        int d2 = l02.d();
        D d3 = this.f4890d;
        d3.getClass();
        int d4 = l02.d();
        ActionBarContextView actionBarContextView = d3.f4697D;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z2 = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) d3.f4697D.getLayoutParams();
            if (d3.f4697D.isShown()) {
                if (d3.f4728k0 == null) {
                    d3.f4728k0 = new Rect();
                    d3.f4729l0 = new Rect();
                }
                Rect rect = d3.f4728k0;
                Rect rect2 = d3.f4729l0;
                rect.set(l02.b(), l02.d(), l02.c(), l02.a());
                ViewGroup viewGroup = d3.f4701I;
                if (Build.VERSION.SDK_INT >= 29) {
                    boolean z5 = E1.f2273a;
                    D1.a(viewGroup, rect, rect2);
                } else {
                    if (!E1.f2273a) {
                        E1.f2273a = true;
                        try {
                            Class<Rect> cls = Rect.class;
                            Method declaredMethod = View.class.getDeclaredMethod("computeFitSystemWindows", new Class[]{cls, cls});
                            E1.f2274b = declaredMethod;
                            if (!declaredMethod.isAccessible()) {
                                E1.f2274b.setAccessible(true);
                            }
                        } catch (NoSuchMethodException unused) {
                            Log.d("ViewUtils", "Could not find method computeFitSystemWindows. Oh well.");
                        }
                    }
                    Method method = E1.f2274b;
                    if (method != null) {
                        try {
                            method.invoke(viewGroup, new Object[]{rect, rect2});
                        } catch (Exception e2) {
                            Log.d("ViewUtils", "Could not invoke computeFitSystemWindows", e2);
                        }
                    }
                }
                int i7 = rect.top;
                int i8 = rect.left;
                int i9 = rect.right;
                ViewGroup viewGroup2 = d3.f4701I;
                WeakHashMap weakHashMap = C0144b0.f2916a;
                L0 a3 = P.a(viewGroup2);
                if (a3 == null) {
                    i2 = 0;
                } else {
                    i2 = a3.b();
                }
                if (a3 == null) {
                    i3 = 0;
                } else {
                    i3 = a3.c();
                }
                if (marginLayoutParams2.topMargin == i7 && marginLayoutParams2.leftMargin == i8 && marginLayoutParams2.rightMargin == i9) {
                    z3 = false;
                } else {
                    marginLayoutParams2.topMargin = i7;
                    marginLayoutParams2.leftMargin = i8;
                    marginLayoutParams2.rightMargin = i9;
                    z3 = true;
                }
                Context context = d3.f4734s;
                if (i7 <= 0 || d3.f4703K != null) {
                    View view3 = d3.f4703K;
                    if (!(view3 == null || ((marginLayoutParams = (ViewGroup.MarginLayoutParams) view3.getLayoutParams()).height == (i5 = marginLayoutParams2.topMargin) && marginLayoutParams.leftMargin == i2 && marginLayoutParams.rightMargin == i3))) {
                        marginLayoutParams.height = i5;
                        marginLayoutParams.leftMargin = i2;
                        marginLayoutParams.rightMargin = i3;
                        d3.f4703K.setLayoutParams(marginLayoutParams);
                    }
                } else {
                    View view4 = new View(context);
                    d3.f4703K = view4;
                    view4.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams2.topMargin, 51);
                    layoutParams.leftMargin = i2;
                    layoutParams.rightMargin = i3;
                    d3.f4701I.addView(d3.f4703K, -1, layoutParams);
                }
                View view5 = d3.f4703K;
                if (view5 == null) {
                    z4 = false;
                }
                if (z4 && view5.getVisibility() != 0) {
                    View view6 = d3.f4703K;
                    if ((view6.getWindowSystemUiVisibility() & 8192) != 0) {
                        i4 = R.color.abc_decor_view_status_guard_light;
                    } else {
                        i4 = R.color.abc_decor_view_status_guard;
                    }
                    view6.setBackgroundColor(i.getColor(context, i4));
                }
                if (!d3.f4708P && z4) {
                    d4 = 0;
                }
                z2 = z4;
                z4 = z3;
            } else if (marginLayoutParams2.topMargin != 0) {
                marginLayoutParams2.topMargin = 0;
                z2 = false;
            } else {
                z2 = false;
                z4 = false;
            }
            if (z4) {
                d3.f4697D.setLayoutParams(marginLayoutParams2);
            }
        }
        View view7 = d3.f4703K;
        if (view7 != null) {
            if (!z2) {
                i6 = 8;
            }
            view7.setVisibility(i6);
        }
        if (d2 != d4) {
            l03 = l02.f(l02.b(), d4, l02.c(), l02.a());
            view2 = view;
        } else {
            view2 = view;
            l03 = l02;
        }
        return C0144b0.j(view2, l03);
    }

    public void onCloseMenu(o oVar, boolean z2) {
        boolean z3;
        int i2;
        C c3;
        switch (this.f4889c) {
            case 2:
                this.f4890d.t(oVar);
                return;
            default:
                o rootMenu = oVar.getRootMenu();
                int i3 = 0;
                if (rootMenu != oVar) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    oVar = rootMenu;
                }
                D d2 = this.f4890d;
                C[] cArr = d2.f4711T;
                if (cArr != null) {
                    i2 = cArr.length;
                } else {
                    i2 = 0;
                }
                while (true) {
                    if (i3 >= i2) {
                        c3 = null;
                    } else {
                        c3 = cArr[i3];
                        if (c3 == null || c3.f4683h != oVar) {
                            i3++;
                        }
                    }
                }
                if (c3 == null) {
                    return;
                }
                if (z3) {
                    d2.s(c3.f4677a, c3, rootMenu);
                    d2.u(c3, true);
                    return;
                }
                d2.u(c3, z2);
                return;
        }
    }
}
