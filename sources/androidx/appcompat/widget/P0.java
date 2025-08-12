package androidx.appcompat.widget;

import android.database.DataSetObserver;
import androidx.viewpager.widget.ViewPager;

public final class P0 extends DataSetObserver {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f2318a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f2319b;

    public /* synthetic */ P0(Object obj, int i2) {
        this.f2318a = i2;
        this.f2319b = obj;
    }

    public final void onChanged() {
        switch (this.f2318a) {
            case 0:
                S0 s02 = (S0) this.f2319b;
                if (s02.f2333H.isShowing()) {
                    s02.show();
                    return;
                }
                return;
            default:
                ((ViewPager) this.f2319b).e();
                return;
        }
    }

    public final void onInvalidated() {
        switch (this.f2318a) {
            case 0:
                ((S0) this.f2319b).dismiss();
                return;
            default:
                ((ViewPager) this.f2319b).e();
                return;
        }
    }
}
