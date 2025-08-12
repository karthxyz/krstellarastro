package s0;

import C0.i;
import K.p;
import K.x;
import android.view.View;
import androidx.viewpager2.widget.ViewPager2;

public final class j implements x {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f5413c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ i f5414d;

    public /* synthetic */ j(i iVar, int i2) {
        this.f5413c = i2;
        this.f5414d = iVar;
    }

    public final boolean perform(View view, p pVar) {
        int i2 = this.f5413c;
        int currentItem = ((ViewPager2) view).getCurrentItem();
        switch (i2) {
            case 0:
                int i3 = currentItem + 1;
                ViewPager2 viewPager2 = (ViewPager2) this.f5414d.g;
                if (viewPager2.f4043z) {
                    viewPager2.b(i3, true);
                }
                return true;
            default:
                int i4 = currentItem - 1;
                ViewPager2 viewPager22 = (ViewPager2) this.f5414d.g;
                if (viewPager22.f4043z) {
                    viewPager22.b(i4, true);
                }
                return true;
        }
    }
}
