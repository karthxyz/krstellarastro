package com.google.android.material.textfield;

import android.view.View;

public final /* synthetic */ class b implements View.OnFocusChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4273a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ EndIconDelegate f4274b;

    public /* synthetic */ b(EndIconDelegate endIconDelegate, int i2) {
        this.f4273a = i2;
        this.f4274b = endIconDelegate;
    }

    public final void onFocusChange(View view, boolean z2) {
        switch (this.f4273a) {
            case 0:
                ((ClearTextEndIconDelegate) this.f4274b).lambda$new$1(view, z2);
                return;
            default:
                ((DropdownMenuEndIconDelegate) this.f4274b).lambda$new$1(view, z2);
                return;
        }
    }
}
