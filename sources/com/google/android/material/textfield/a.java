package com.google.android.material.textfield;

import android.view.View;

public final /* synthetic */ class a implements View.OnClickListener {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f4271c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ EndIconDelegate f4272d;

    public /* synthetic */ a(EndIconDelegate endIconDelegate, int i2) {
        this.f4271c = i2;
        this.f4272d = endIconDelegate;
    }

    public final void onClick(View view) {
        switch (this.f4271c) {
            case 0:
                ((ClearTextEndIconDelegate) this.f4272d).lambda$new$0(view);
                return;
            case 1:
                ((DropdownMenuEndIconDelegate) this.f4272d).lambda$new$0(view);
                return;
            default:
                ((PasswordToggleEndIconDelegate) this.f4272d).lambda$new$0(view);
                return;
        }
    }
}
