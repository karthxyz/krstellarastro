package androidx.core.view;

import D0.e;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

public final class u0 extends WindowInsetsAnimation$Callback {

    /* renamed from: a  reason: collision with root package name */
    public final C0172p0 f2976a;

    /* renamed from: b  reason: collision with root package name */
    public List f2977b;

    /* renamed from: c  reason: collision with root package name */
    public ArrayList f2978c;

    /* renamed from: d  reason: collision with root package name */
    public final HashMap f2979d = new HashMap();

    public u0(C0172p0 p0Var) {
        super(p0Var.getDispatchMode());
        this.f2976a = p0Var;
    }

    public final x0 a(WindowInsetsAnimation windowInsetsAnimation) {
        x0 x0Var = (x0) this.f2979d.get(windowInsetsAnimation);
        if (x0Var == null) {
            x0Var = new x0(0, (Interpolator) null, 0);
            if (Build.VERSION.SDK_INT >= 30) {
                x0Var.f2987a = new v0(windowInsetsAnimation);
            }
            this.f2979d.put(windowInsetsAnimation, x0Var);
        }
        return x0Var;
    }

    public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
        this.f2976a.onEnd(a(windowInsetsAnimation));
        this.f2979d.remove(windowInsetsAnimation);
    }

    public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
        this.f2976a.onPrepare(a(windowInsetsAnimation));
    }

    public final WindowInsets onProgress(WindowInsets windowInsets, List list) {
        ArrayList arrayList = this.f2978c;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList(list.size());
            this.f2978c = arrayList2;
            this.f2977b = Collections.unmodifiableList(arrayList2);
        } else {
            arrayList.clear();
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            WindowInsetsAnimation m2 = e.m(list.get(size));
            x0 a3 = a(m2);
            a3.f2987a.d(m2.getFraction());
            this.f2978c.add(a3);
        }
        return this.f2976a.onProgress(L0.h((View) null, windowInsets), this.f2977b).g();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        C0170o0 onStart = this.f2976a.onStart(a(windowInsetsAnimation), new C0170o0(bounds));
        onStart.getClass();
        e.q();
        return e.k(onStart.f2955a.d(), onStart.f2956b.d());
    }
}
