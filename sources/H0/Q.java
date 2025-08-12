package H0;

import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public final class Q implements TabLayoutMediator.TabConfigurationStrategy {
    public final void onConfigureTab(TabLayout.Tab tab, int i2) {
        tab.setText((CharSequence) new String[]{"Panchanga", "Kundali", "Hora Chart"}[i2]);
    }
}
