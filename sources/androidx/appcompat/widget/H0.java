package androidx.appcompat.widget;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;

public final class H0 implements Runnable {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f2293c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ I0 f2294d;

    public /* synthetic */ H0(I0 i02, int i2) {
        this.f2293c = i2;
        this.f2294d = i02;
    }

    public final void run() {
        switch (this.f2293c) {
            case 0:
                ViewParent parent = this.f2294d.g.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                    return;
                }
                return;
            default:
                I0 i02 = this.f2294d;
                i02.a();
                View view = i02.g;
                if (view.isEnabled() && !view.isLongClickable() && i02.c()) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                    long uptimeMillis = SystemClock.uptimeMillis();
                    MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    view.onTouchEvent(obtain);
                    obtain.recycle();
                    i02.f2300o = true;
                    return;
                }
                return;
        }
    }
}
