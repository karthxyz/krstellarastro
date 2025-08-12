package H0;

import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import com.guruvashishta.brahmaved.Tabs;

/* renamed from: H0.o1  reason: case insensitive filesystem */
public final class C0044o1 implements TabLayoutMediator.TabConfigurationStrategy {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Tabs f1017a;

    public C0044o1(Tabs tabs) {
        this.f1017a = tabs;
    }

    public final void onConfigureTab(TabLayout.Tab tab, int i2) {
        String[] strArr = {"Horoscope Details", "Kundali", "Placidus Bhava", "Cuspal Significators", "Vimshottari Dasha", "Transit Analysis", "Extn Significators", "Transit Significators", "Progression", "Western Aspect", "Combinations", "KP Significators", "Nadi Significator", "Tarabalam", "Transit Chart", "Shadbala", "Ashtakavarga", "Planet Details", "Miscellaneous", "Notepad", "Ruling Planet Motion"};
        if (this.f1017a.f4516u) {
            strArr = new String[]{"Horoscope Details", "Placidus Bhava", "Cuspal Significators", "Vimshottari Dasha", "Transit Analysis", "Extn Significators", "Western Aspect", "Combinations", "KP Significators", "Nadi Significator"};
        }
        tab.setText((CharSequence) strArr[i2]);
    }
}
