package androidx.recyclerview.widget;

import android.animation.ValueAnimator;

/* renamed from: androidx.recyclerview.widget.l  reason: case insensitive filesystem */
public final class C0247l implements Runnable {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f3656c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f3657d;

    public /* synthetic */ C0247l(Object obj, int i2) {
        this.f3656c = i2;
        this.f3657d = obj;
    }

    public final void run() {
        Object obj = this.f3657d;
        switch (this.f3656c) {
            case 0:
                C0251p pVar = (C0251p) obj;
                int i2 = pVar.f3670A;
                ValueAnimator valueAnimator = pVar.f3695z;
                if (i2 == 1) {
                    valueAnimator.cancel();
                } else if (i2 != 2) {
                    return;
                }
                pVar.f3670A = 3;
                valueAnimator.setFloatValues(new float[]{((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f});
                valueAnimator.setDuration((long) 500);
                valueAnimator.start();
                return;
            default:
                ((StaggeredGridLayoutManager) obj).e();
                return;
        }
    }
}
