package androidx.core.view;

import android.view.animation.Interpolator;

public abstract class w0 {

    /* renamed from: a  reason: collision with root package name */
    public final int f2983a;

    /* renamed from: b  reason: collision with root package name */
    public float f2984b;

    /* renamed from: c  reason: collision with root package name */
    public final Interpolator f2985c;

    /* renamed from: d  reason: collision with root package name */
    public final long f2986d;

    public w0(int i2, Interpolator interpolator, long j2) {
        this.f2983a = i2;
        this.f2985c = interpolator;
        this.f2986d = j2;
    }

    public long a() {
        return this.f2986d;
    }

    public float b() {
        Interpolator interpolator = this.f2985c;
        return interpolator != null ? interpolator.getInterpolation(this.f2984b) : this.f2984b;
    }

    public int c() {
        return this.f2983a;
    }

    public void d(float f2) {
        this.f2984b = f2;
    }
}
