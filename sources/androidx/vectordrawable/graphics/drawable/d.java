package androidx.vectordrawable.graphics.drawable;

import android.graphics.drawable.Drawable;

public final class d implements Drawable.Callback {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f3880c = 1;

    /* renamed from: d  reason: collision with root package name */
    public Object f3881d;

    public /* synthetic */ d() {
    }

    public final void invalidateDrawable(Drawable drawable) {
        switch (this.f3880c) {
            case 0:
                ((h) this.f3881d).invalidateSelf();
                return;
            default:
                return;
        }
    }

    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j2) {
        switch (this.f3880c) {
            case 0:
                ((h) this.f3881d).scheduleSelf(runnable, j2);
                return;
            default:
                Drawable.Callback callback = (Drawable.Callback) this.f3881d;
                if (callback != null) {
                    callback.scheduleDrawable(drawable, runnable, j2);
                    return;
                }
                return;
        }
    }

    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        switch (this.f3880c) {
            case 0:
                ((h) this.f3881d).unscheduleSelf(runnable);
                return;
            default:
                Drawable.Callback callback = (Drawable.Callback) this.f3881d;
                if (callback != null) {
                    callback.unscheduleDrawable(drawable, runnable);
                    return;
                }
                return;
        }
    }

    public d(h hVar) {
        this.f3881d = hVar;
    }

    private final void a(Drawable drawable) {
    }
}
