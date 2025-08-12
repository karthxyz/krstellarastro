package com.google.android.material.datepicker;

public final /* synthetic */ class a implements Runnable {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ DateFormatTextWatcher f4224c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f4225d;

    public /* synthetic */ a(DateFormatTextWatcher dateFormatTextWatcher, String str) {
        this.f4224c = dateFormatTextWatcher;
        this.f4225d = str;
    }

    public final void run() {
        this.f4224c.lambda$new$0(this.f4225d);
    }
}
