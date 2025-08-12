package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import W0.i;
import androidx.activity.d;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import e1.p;
import m1.C0538s;
import m1.C0541v;
import m1.S;
import m1.r;
import r.j;
import r.n;
import t0.l;

public final /* synthetic */ class c implements SynchronizationGuard.CriticalSection, j {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f4147c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f4148d;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Object f4149f;

    public /* synthetic */ c(i iVar, int i2, p pVar) {
        this.f4148d = iVar;
        this.f4147c = i2;
        this.f4149f = pVar;
    }

    public Object b(r.i iVar) {
        C0538s sVar = C0538s.f6442d;
        i iVar2 = (i) this.f4148d;
        d dVar = new d((S) iVar2.e(sVar), 8);
        l lVar = l.f5482c;
        n nVar = iVar.f5337c;
        if (nVar != null) {
            nVar.addListener(dVar, lVar);
        }
        return C0541v.m(C0541v.a(iVar2), (r) null, this.f4147c, new t0.r((p) this.f4149f, iVar, (W0.d) null), 1);
    }

    public Object execute() {
        int i2 = this.f4147c;
        return ((Uploader) this.f4148d).lambda$upload$0((TransportContext) this.f4149f, i2);
    }

    public /* synthetic */ c(Uploader uploader, TransportContext transportContext, int i2) {
        this.f4148d = uploader;
        this.f4149f = transportContext;
        this.f4147c = i2;
    }
}
