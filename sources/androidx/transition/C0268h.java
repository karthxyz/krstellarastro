package androidx.transition;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.guruvashishta.brahmaved.R;

/* renamed from: androidx.transition.h  reason: case insensitive filesystem */
public final class C0268h extends Y {
    public C0268h(int i2) {
        setMode(i2);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:1:0x0002, code lost:
        r1 = (java.lang.Float) r1.f3795a.get("android:fade:transitionAlpha");
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static float x(androidx.transition.J r1, float r2) {
        /*
            if (r1 == 0) goto L_0x0012
            java.util.HashMap r1 = r1.f3795a
            java.lang.String r0 = "android:fade:transitionAlpha"
            java.lang.Object r1 = r1.get(r0)
            java.lang.Float r1 = (java.lang.Float) r1
            if (r1 == 0) goto L_0x0012
            float r2 = r1.floatValue()
        L_0x0012:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.C0268h.x(androidx.transition.J, float):float");
    }

    public final void captureStartValues(J j2) {
        float f2;
        super.captureStartValues(j2);
        Float f3 = (Float) j2.f3796b.getTag(R.id.transition_pause_alpha);
        if (f3 == null) {
            if (j2.f3796b.getVisibility() == 0) {
                f2 = M.f3802a.q(j2.f3796b);
            } else {
                f2 = 0.0f;
            }
            f3 = Float.valueOf(f2);
        }
        j2.f3795a.put("android:fade:transitionAlpha", f3);
    }

    public final boolean isSeekingSupported() {
        return true;
    }

    public final Animator onAppear(ViewGroup viewGroup, View view, J j2, J j3) {
        M.f3802a.getClass();
        return w(view, x(j2, 0.0f), 1.0f);
    }

    public final Animator onDisappear(ViewGroup viewGroup, View view, J j2, J j3) {
        T t2 = M.f3802a;
        t2.getClass();
        ObjectAnimator w2 = w(view, x(j2, 1.0f), 0.0f);
        if (w2 == null) {
            t2.B(view, x(j3, 1.0f));
        }
        return w2;
    }

    public final ObjectAnimator w(View view, float f2, float f3) {
        if (f2 == f3) {
            return null;
        }
        M.f3802a.B(view, f2);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, M.f3803b, new float[]{f3});
        C0267g gVar = new C0267g(view);
        ofFloat.addListener(gVar);
        getRootTransition().addListener(gVar);
        return ofFloat;
    }
}
