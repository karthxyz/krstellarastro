package com.google.android.material.timepicker;

import com.google.android.material.button.MaterialButtonToggleGroup;

public final /* synthetic */ class c implements MaterialButtonToggleGroup.OnButtonCheckedListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4285a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f4286b;

    public /* synthetic */ c(Object obj, int i2) {
        this.f4285a = i2;
        this.f4286b = obj;
    }

    public final void onButtonChecked(MaterialButtonToggleGroup materialButtonToggleGroup, int i2, boolean z2) {
        switch (this.f4285a) {
            case 0:
                ((TimePickerTextInputPresenter) this.f4286b).lambda$setupPeriodToggle$0(materialButtonToggleGroup, i2, z2);
                return;
            default:
                ((TimePickerView) this.f4286b).lambda$new$0(materialButtonToggleGroup, i2, z2);
                return;
        }
    }
}
