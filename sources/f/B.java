package f;

import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.appcompat.widget.ContentFrameLayout;
import k.C0357d;
import t0.C0402G;

public final class B extends ContentFrameLayout {

    /* renamed from: q  reason: collision with root package name */
    public final /* synthetic */ D f4676q;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public B(D d2, C0357d dVar) {
        super(dVar, (AttributeSet) null);
        this.f4676q = d2;
    }

    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (this.f4676q.w(keyEvent) || super.dispatchKeyEvent(keyEvent)) {
            return true;
        }
        return false;
    }

    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            int x2 = (int) motionEvent.getX();
            int y2 = (int) motionEvent.getY();
            if (x2 < -5 || y2 < -5 || x2 > getWidth() + 5 || y2 > getHeight() + 5) {
                D d2 = this.f4676q;
                d2.u(d2.C(0), true);
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public final void setBackgroundResource(int i2) {
        setBackgroundDrawable(C0402G.o(getContext(), i2));
    }
}
