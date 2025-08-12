package com.google.android.material.timepicker;

public final /* synthetic */ class b implements Runnable {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f4283c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f4284d;

    public /* synthetic */ b(Object obj, int i2) {
        this.f4283c = i2;
        this.f4284d = obj;
    }

    public final void run() {
        switch (this.f4283c) {
            case 0:
                ((RadialViewGroup) this.f4284d).updateLayoutParams();
                return;
            default:
                ((MaterialTimePicker) this.f4284d).lambda$onViewCreated$0();
                return;
        }
    }
}
