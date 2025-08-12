package s0;

import androidx.viewpager2.widget.ViewPager2;

public final class f extends i {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5410a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ViewPager2 f5411b;

    public /* synthetic */ f(ViewPager2 viewPager2, int i2) {
        this.f5410a = i2;
        this.f5411b = viewPager2;
    }

    public void onPageScrollStateChanged(int i2) {
        switch (this.f5410a) {
            case 0:
                if (i2 == 0) {
                    this.f5411b.c();
                    return;
                }
                return;
            default:
                return;
        }
    }

    public final void onPageSelected(int i2) {
        switch (this.f5410a) {
            case 0:
                ViewPager2 viewPager2 = this.f5411b;
                if (viewPager2.g != i2) {
                    viewPager2.g = i2;
                    viewPager2.f4026B.p();
                    return;
                }
                return;
            default:
                ViewPager2 viewPager22 = this.f5411b;
                viewPager22.clearFocus();
                if (viewPager22.hasFocus()) {
                    viewPager22.f4035r.requestFocus(2);
                    return;
                }
                return;
        }
    }
}
