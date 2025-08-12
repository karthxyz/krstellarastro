package androidx.appcompat.widget;

import android.view.View;
import android.widget.AdapterView;

public final class L0 implements AdapterView.OnItemSelectedListener {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ S0 f2307c;

    public L0(S0 s02) {
        this.f2307c = s02;
    }

    public final void onItemSelected(AdapterView adapterView, View view, int i2, long j2) {
        F0 f02;
        if (i2 != -1 && (f02 = this.f2307c.f2336f) != null) {
            f02.setListSelectionHidden(false);
        }
    }

    public final void onNothingSelected(AdapterView adapterView) {
    }
}
