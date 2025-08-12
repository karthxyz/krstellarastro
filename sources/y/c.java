package Y;

import android.view.animation.Interpolator;
import com.google.common.math.a;

public abstract class c implements Interpolator {

    /* renamed from: a  reason: collision with root package name */
    public final float[] f1867a;

    /* renamed from: b  reason: collision with root package name */
    public final float f1868b;

    public c(float[] fArr) {
        this.f1867a = fArr;
        this.f1868b = 1.0f / ((float) (fArr.length - 1));
    }

    public final float getInterpolation(float f2) {
        if (f2 >= 1.0f) {
            return 1.0f;
        }
        if (f2 <= 0.0f) {
            return 0.0f;
        }
        float[] fArr = this.f1867a;
        int min = Math.min((int) (((float) (fArr.length - 1)) * f2), fArr.length - 2);
        float f3 = this.f1868b;
        float f4 = fArr[min];
        return a.e(fArr[min + 1], f4, (f2 - (((float) min) * f3)) / f3, f4);
    }
}
