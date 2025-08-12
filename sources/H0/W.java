package H0;

import com.google.android.material.tabs.TabLayout;
import com.guruvashishta.brahmaved.MuhurthaTab;

public final class W implements TabLayout.OnTabSelectedListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MuhurthaTab f637a;

    public W(MuhurthaTab muhurthaTab) {
        this.f637a = muhurthaTab;
    }

    public final void onTabSelected(TabLayout.Tab tab) {
        this.f637a.f4481d.setCurrentItem(tab.getPosition());
    }

    public final void onTabReselected(TabLayout.Tab tab) {
    }

    public final void onTabUnselected(TabLayout.Tab tab) {
    }
}
