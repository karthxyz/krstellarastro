package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import e1.a;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import r.i;
import r.j;
import r.n;
import t0.l;
import t0.p;
import t0.q;

public final /* synthetic */ class g implements SynchronizationGuard.CriticalSection, j {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f4159c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f4160d;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Object f4161f;

    public /* synthetic */ g(int i2, Object obj, Object obj2) {
        this.f4159c = i2;
        this.f4160d = obj;
        this.f4161f = obj2;
    }

    public Object b(i iVar) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        p pVar = new p(atomicBoolean, 1);
        l lVar = l.f5482c;
        n nVar = iVar.f5337c;
        if (nVar != null) {
            nVar.addListener(pVar, lVar);
        }
        ((Executor) this.f4160d).execute(new q(atomicBoolean, iVar, (a) this.f4161f, 1));
        return T0.i.f1776a;
    }

    public Object execute() {
        switch (this.f4159c) {
            case 0:
                return ((Uploader) this.f4160d).lambda$logAndUpdateState$5((Iterable) this.f4161f);
            default:
                return ((Uploader) this.f4160d).lambda$logAndUpdateState$7((Map) this.f4161f);
        }
    }
}
