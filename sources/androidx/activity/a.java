package androidx.activity;

import android.window.BackEvent;
import f1.g;

public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static final a f1937a = new Object();

    public final BackEvent a(float f2, float f3, float f4, int i2) {
        return new BackEvent(f2, f3, f4, i2);
    }

    public final float b(BackEvent backEvent) {
        g.e(backEvent, "backEvent");
        return backEvent.getProgress();
    }

    public final int c(BackEvent backEvent) {
        g.e(backEvent, "backEvent");
        return backEvent.getSwipeEdge();
    }

    public final float d(BackEvent backEvent) {
        g.e(backEvent, "backEvent");
        return backEvent.getTouchX();
    }

    public final float e(BackEvent backEvent) {
        g.e(backEvent, "backEvent");
        return backEvent.getTouchY();
    }
}
