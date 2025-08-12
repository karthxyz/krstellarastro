package androidx.appcompat.widget;

import android.view.MotionEvent;
import android.view.View;

public final class R0 implements View.OnTouchListener {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ S0 f2323c;

    public R0(S0 s02) {
        this.f2323c = s02;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        I i2;
        int action = motionEvent.getAction();
        int x2 = (int) motionEvent.getX();
        int y2 = (int) motionEvent.getY();
        S0 s02 = this.f2323c;
        if (action == 0 && (i2 = s02.f2333H) != null && i2.isShowing() && x2 >= 0 && x2 < s02.f2333H.getWidth() && y2 >= 0 && y2 < s02.f2333H.getHeight()) {
            s02.f2330D.postDelayed(s02.f2350z, 250);
            return false;
        } else if (action != 1) {
            return false;
        } else {
            s02.f2330D.removeCallbacks(s02.f2350z);
            return false;
        }
    }
}
