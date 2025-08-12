package com.google.android.material.datepicker;

public final /* synthetic */ class b implements Runnable {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ DateFormatTextWatcher f4226c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ long f4227d;

    public /* synthetic */ b(DateFormatTextWatcher dateFormatTextWatcher, long j2) {
        this.f4226c = dateFormatTextWatcher;
        this.f4227d = j2;
    }

    public final void run() {
        this.f4226c.lambda$createRangeErrorCallback$1(this.f4227d);
    }
}
