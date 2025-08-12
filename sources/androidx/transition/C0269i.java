package androidx.transition;

import android.graphics.Rect;

/* renamed from: androidx.transition.i  reason: case insensitive filesystem */
public final class C0269i extends C0279t {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3841a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Rect f3842b;

    public /* synthetic */ C0269i(int i2, Rect rect) {
        this.f3841a = i2;
        this.f3842b = rect;
    }

    public final Rect a() {
        switch (this.f3841a) {
            case 0:
                return this.f3842b;
            default:
                Rect rect = this.f3842b;
                if (rect == null || rect.isEmpty()) {
                    return null;
                }
                return rect;
        }
    }
}
