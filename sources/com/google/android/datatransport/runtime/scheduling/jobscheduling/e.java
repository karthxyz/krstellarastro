package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;

public final /* synthetic */ class e implements SynchronizationGuard.CriticalSection {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f4153c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Uploader f4154d;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ TransportContext f4155f;

    public /* synthetic */ e(Uploader uploader, TransportContext transportContext, int i2) {
        this.f4153c = i2;
        this.f4154d = uploader;
        this.f4155f = transportContext;
    }

    public final Object execute() {
        switch (this.f4153c) {
            case 0:
                return this.f4154d.lambda$logAndUpdateState$2(this.f4155f);
            default:
                return this.f4154d.lambda$logAndUpdateState$3(this.f4155f);
        }
    }
}
