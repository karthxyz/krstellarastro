package s0;

import C0.i;
import androidx.recyclerview.widget.J;
import androidx.viewpager2.widget.ViewPager2;

public final class e extends J {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5408a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f5409b;

    public /* synthetic */ e(Object obj, int i2) {
        this.f5408a = i2;
        this.f5409b = obj;
    }

    public final void onChanged() {
        switch (this.f5408a) {
            case 0:
                ViewPager2 viewPager2 = (ViewPager2) this.f5409b;
                viewPager2.f4030i = true;
                viewPager2.f4037t.f5406l = true;
                return;
            default:
                ((i) this.f5409b).p();
                return;
        }
    }

    public final void onItemRangeChanged(int i2, int i3, Object obj) {
        onChanged();
    }

    public final void onItemRangeInserted(int i2, int i3) {
        onChanged();
    }

    public final void onItemRangeMoved(int i2, int i3, int i4) {
        onChanged();
    }

    public final void onItemRangeRemoved(int i2, int i3) {
        onChanged();
    }
}
