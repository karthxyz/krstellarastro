package androidx.core.view;

import Y.a;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import com.guruvashishta.brahmaved.R;
import java.util.List;

public final class t0 extends w0 {

    /* renamed from: e  reason: collision with root package name */
    public static final PathInterpolator f2974e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);

    /* renamed from: f  reason: collision with root package name */
    public static final a f2975f = new a(0);
    public static final DecelerateInterpolator g = new DecelerateInterpolator();

    public static void e(View view, x0 x0Var) {
        C0172p0 j2 = j(view);
        if (j2 != null) {
            j2.onEnd(x0Var);
            if (j2.getDispatchMode() == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                e(viewGroup.getChildAt(i2), x0Var);
            }
        }
    }

    public static void f(View view, x0 x0Var, WindowInsets windowInsets, boolean z2) {
        C0172p0 j2 = j(view);
        if (j2 != null) {
            j2.mDispachedInsets = windowInsets;
            if (!z2) {
                j2.onPrepare(x0Var);
                z2 = j2.getDispatchMode() == 0;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                f(viewGroup.getChildAt(i2), x0Var, windowInsets, z2);
            }
        }
    }

    public static void g(View view, L0 l02, List list) {
        C0172p0 j2 = j(view);
        if (j2 != null) {
            l02 = j2.onProgress(l02, list);
            if (j2.getDispatchMode() == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                g(viewGroup.getChildAt(i2), l02, list);
            }
        }
    }

    public static void h(View view, x0 x0Var, C0170o0 o0Var) {
        C0172p0 j2 = j(view);
        if (j2 != null) {
            j2.onStart(x0Var, o0Var);
            if (j2.getDispatchMode() == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                h(viewGroup.getChildAt(i2), x0Var, o0Var);
            }
        }
    }

    public static WindowInsets i(View view, WindowInsets windowInsets) {
        return view.getTag(R.id.tag_on_apply_window_listener) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
    }

    public static C0172p0 j(View view) {
        Object tag = view.getTag(R.id.tag_window_insets_animation_callback);
        if (tag instanceof s0) {
            return ((s0) tag).f2967a;
        }
        return null;
    }
}
