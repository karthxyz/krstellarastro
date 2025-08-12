package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.runtime.TransportContext;

public final /* synthetic */ class d implements Runnable {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Uploader f4150c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ TransportContext f4151d;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ int f4152f;
    public final /* synthetic */ Runnable g;

    public /* synthetic */ d(Uploader uploader, TransportContext transportContext, int i2, Runnable runnable) {
        this.f4150c = uploader;
        this.f4151d = transportContext;
        this.f4152f = i2;
        this.g = runnable;
    }

    public final void run() {
        this.f4150c.lambda$upload$1(this.f4151d, this.f4152f, this.g);
    }
}
