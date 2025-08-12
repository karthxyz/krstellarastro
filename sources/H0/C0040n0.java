package H0;

import A0.o;
import I0.l;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;

/* renamed from: H0.n0  reason: case insensitive filesystem */
public class C0040n0 extends Fragment {
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i2 = getArguments().getInt("day");
        int i3 = getArguments().getInt("month");
        int i4 = getArguments().getInt("year");
        int i5 = getArguments().getInt("hour");
        int i6 = getArguments().getInt("minute");
        int i7 = getArguments().getInt("second");
        double d2 = getArguments().getDouble("placeLongitude");
        double d3 = getArguments().getDouble("placeLatitude");
        double d4 = getArguments().getDouble("timezone");
        double d5 = getArguments().getDouble("dst");
        return new o(getContext(), new l(i4, i3, i2, (((double) i7) / 3600.0d) + (((double) i6) / 60.0d) + ((double) i5)), d2, d3, d4, d5).g();
    }
}
