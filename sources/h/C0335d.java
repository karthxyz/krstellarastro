package h;

import android.animation.TimeInterpolator;

/* renamed from: h.d  reason: case insensitive filesystem */
public final class C0335d implements TimeInterpolator {

    /* renamed from: a  reason: collision with root package name */
    public int[] f5041a;

    /* renamed from: b  reason: collision with root package name */
    public int f5042b;

    /* renamed from: c  reason: collision with root package name */
    public int f5043c;

    public final float getInterpolation(float f2) {
        float f3;
        int i2 = (int) ((f2 * ((float) this.f5043c)) + 0.5f);
        int i3 = this.f5042b;
        int[] iArr = this.f5041a;
        int i4 = 0;
        while (i4 < i3) {
            int i5 = iArr[i4];
            if (i2 < i5) {
                break;
            }
            i2 -= i5;
            i4++;
        }
        if (i4 < i3) {
            f3 = ((float) i2) / ((float) this.f5043c);
        } else {
            f3 = 0.0f;
        }
        return (((float) i4) / ((float) i3)) + f3;
    }
}
