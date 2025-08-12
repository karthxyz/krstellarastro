package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;

public final /* synthetic */ class b implements SynchronizationGuard.CriticalSection {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Uploader f4144c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ TransportContext f4145d;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ long f4146f;

    public /* synthetic */ b(Uploader uploader, TransportContext transportContext, long j2) {
        this.f4144c = uploader;
        this.f4145d = transportContext;
        this.f4146f = j2;
    }

    public final Object execute() {
        return this.f4144c.lambda$logAndUpdateState$8(this.f4145d, this.f4146f);
    }
}
