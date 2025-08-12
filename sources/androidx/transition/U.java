package androidx.transition;

import android.graphics.Matrix;
import android.view.View;

public final class U extends T {
    public final void B(View view, float f2) {
        view.setTransitionAlpha(f2);
    }

    public final void C(View view, int i2) {
        view.setTransitionVisibility(i2);
    }

    public final void F(View view, int i2, int i3, int i4, int i5) {
        view.setLeftTopRightBottom(i2, i3, i4, i5);
    }

    public final void G(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    public final void H(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }

    public final float q(View view) {
        return view.getTransitionAlpha();
    }
}
