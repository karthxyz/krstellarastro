package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;

public final /* synthetic */ class f implements SynchronizationGuard.CriticalSection {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Uploader f4156c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Iterable f4157d;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ TransportContext f4158f;
    public final /* synthetic */ long g;

    public /* synthetic */ f(Uploader uploader, Iterable iterable, TransportContext transportContext, long j2) {
        this.f4156c = uploader;
        this.f4157d = iterable;
        this.f4158f = transportContext;
        this.g = j2;
    }

    public final Object execute() {
        return this.f4156c.lambda$logAndUpdateState$4(this.f4157d, this.f4158f, this.g);
    }
}
