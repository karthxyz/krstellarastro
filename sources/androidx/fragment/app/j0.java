package androidx.fragment.app;

import android.graphics.Rect;
import android.transition.Transition;

public final class j0 extends Transition.EpicenterCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3318a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Rect f3319b;

    public /* synthetic */ j0(int i2, Rect rect) {
        this.f3318a = i2;
        this.f3319b = rect;
    }

    public final Rect onGetEpicenter(Transition transition) {
        switch (this.f3318a) {
            case 0:
                return this.f3319b;
            default:
                Rect rect = this.f3319b;
                if (rect == null || rect.isEmpty()) {
                    return null;
                }
                return rect;
        }
    }
}
