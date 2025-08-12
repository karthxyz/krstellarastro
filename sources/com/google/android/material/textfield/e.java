package com.google.android.material.textfield;

import android.view.MotionEvent;
import android.view.View;

public final /* synthetic */ class e implements View.OnTouchListener {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ DropdownMenuEndIconDelegate f4279c;

    public /* synthetic */ e(DropdownMenuEndIconDelegate dropdownMenuEndIconDelegate) {
        this.f4279c = dropdownMenuEndIconDelegate;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return this.f4279c.lambda$setUpDropdownShowHideBehavior$4(view, motionEvent);
    }
}
