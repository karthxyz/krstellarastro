package H0;

import A.a;
import C0.m;
import android.content.ContentValues;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;

/* renamed from: H0.m0  reason: case insensitive filesystem */
public class C0037m0 extends Fragment {
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i2 = getArguments().getInt("day");
        int i3 = getArguments().getInt("month");
        int i4 = getArguments().getInt("year");
        double d2 = getArguments().getDouble("hour");
        ContentValues S = new m(getContext()).S();
        return new C0007c0(getContext(), i2, i3, i4, d2, S.getAsDouble("longitude").doubleValue(), S.getAsDouble("latitude").doubleValue(), a.f(S, "gmt", -1.0d), S.getAsDouble("dst").doubleValue()).a();
    }
}
