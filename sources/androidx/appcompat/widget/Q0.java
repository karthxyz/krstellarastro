package androidx.appcompat.widget;

import android.os.Handler;
import android.widget.AbsListView;

public final class Q0 implements AbsListView.OnScrollListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ S0 f2322a;

    public Q0(S0 s02) {
        this.f2322a = s02;
    }

    public final void onScroll(AbsListView absListView, int i2, int i3, int i4) {
    }

    public final void onScrollStateChanged(AbsListView absListView, int i2) {
        if (i2 == 1) {
            S0 s02 = this.f2322a;
            if (s02.f2333H.getInputMethodMode() != 2 && s02.f2333H.getContentView() != null) {
                Handler handler = s02.f2330D;
                O0 o02 = s02.f2350z;
                handler.removeCallbacks(o02);
                o02.run();
            }
        }
    }
}
