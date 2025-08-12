package H0;

import A.i;
import android.view.View;
import android.widget.TextView;
import com.google.android.material.tabs.TabLayout;
import com.guruvashishta.brahmaved.R;
import com.guruvashishta.brahmaved.Tabs;

/* renamed from: H0.p1  reason: case insensitive filesystem */
public final class C0047p1 implements TabLayout.OnTabSelectedListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Tabs f1023a;

    public C0047p1(Tabs tabs) {
        this.f1023a = tabs;
    }

    public final void onTabSelected(TabLayout.Tab tab) {
        View customView = tab.getCustomView();
        if (customView != null) {
            ((TextView) customView.findViewById(R.id.username)).setTextColor(i.getColor(this.f1023a, R.color.WHITE));
        }
    }

    public final void onTabUnselected(TabLayout.Tab tab) {
        View customView = tab.getCustomView();
        if (customView != null) {
            ((TextView) customView.findViewById(R.id.username)).setTextColor(i.getColor(this.f1023a, R.color.BLACK));
        }
    }

    public final void onTabReselected(TabLayout.Tab tab) {
    }
}
