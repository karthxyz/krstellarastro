package androidx.vectordrawable.graphics.drawable;

import android.graphics.drawable.Animatable2;
import android.graphics.drawable.Drawable;

public final class b extends Animatable2.AnimationCallback {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c f3879a;

    public b(c cVar) {
        this.f3879a = cVar;
    }

    public final void onAnimationEnd(Drawable drawable) {
        this.f3879a.onAnimationEnd(drawable);
    }

    public final void onAnimationStart(Drawable drawable) {
        this.f3879a.onAnimationStart(drawable);
    }
}
