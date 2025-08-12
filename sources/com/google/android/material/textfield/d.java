package com.google.android.material.textfield;

public final /* synthetic */ class d implements Runnable {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f4277c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f4278d;

    public /* synthetic */ d(Object obj, int i2) {
        this.f4277c = i2;
        this.f4278d = obj;
    }

    public final void run() {
        switch (this.f4277c) {
            case 0:
                ((ClearTextEndIconDelegate) this.f4278d).lambda$tearDown$2();
                return;
            case 1:
                ((DropdownMenuEndIconDelegate) this.f4278d).lambda$afterEditTextChanged$3();
                return;
            default:
                ((TextInputLayout) this.f4278d).lambda$onGlobalLayout$1();
                return;
        }
    }
}
