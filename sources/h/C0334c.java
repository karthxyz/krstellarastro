package h;

import C0.f;
import android.animation.ObjectAnimator;
import android.graphics.drawable.AnimationDrawable;

/* renamed from: h.c  reason: case insensitive filesystem */
public final class C0334c extends f {

    /* renamed from: e  reason: collision with root package name */
    public final ObjectAnimator f5039e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f5040f;

    /* JADX WARNING: type inference failed for: r4v0, types: [android.animation.TimeInterpolator, java.lang.Object, h.d] */
    public C0334c(AnimationDrawable animationDrawable, boolean z2, boolean z3) {
        int i2;
        int i3;
        int i4;
        int numberOfFrames = animationDrawable.getNumberOfFrames();
        if (z2) {
            i2 = numberOfFrames - 1;
        } else {
            i2 = 0;
        }
        if (z2) {
            i3 = 0;
        } else {
            i3 = numberOfFrames - 1;
        }
        ? obj = new Object();
        int numberOfFrames2 = animationDrawable.getNumberOfFrames();
        obj.f5042b = numberOfFrames2;
        int[] iArr = obj.f5041a;
        if (iArr == null || iArr.length < numberOfFrames2) {
            obj.f5041a = new int[numberOfFrames2];
        }
        int[] iArr2 = obj.f5041a;
        int i5 = 0;
        for (int i6 = 0; i6 < numberOfFrames2; i6++) {
            if (z2) {
                i4 = (numberOfFrames2 - i6) - 1;
            } else {
                i4 = i6;
            }
            int duration = animationDrawable.getDuration(i4);
            iArr2[i6] = duration;
            i5 += duration;
        }
        obj.f5043c = i5;
        ObjectAnimator ofInt = ObjectAnimator.ofInt(animationDrawable, "currentIndex", new int[]{i2, i3});
        ofInt.setAutoCancel(true);
        ofInt.setDuration((long) obj.f5043c);
        ofInt.setInterpolator(obj);
        this.f5040f = z3;
        this.f5039e = ofInt;
    }

    public final void A() {
        this.f5039e.start();
    }

    public final void B() {
        this.f5039e.cancel();
    }

    public final boolean g() {
        return this.f5040f;
    }

    public final void z() {
        this.f5039e.reverse();
    }
}
