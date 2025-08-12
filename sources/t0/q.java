package t0;

import e1.a;
import java.util.concurrent.atomic.AtomicBoolean;
import r.i;

public final /* synthetic */ class q implements Runnable {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f5490c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f5491d;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ i f5492f;
    public final /* synthetic */ a g;

    public /* synthetic */ q(AtomicBoolean atomicBoolean, i iVar, a aVar, int i2) {
        this.f5490c = i2;
        this.f5491d = atomicBoolean;
        this.f5492f = iVar;
        this.g = aVar;
    }

    public final void run() {
        switch (this.f5490c) {
            case 0:
                i iVar = this.f5492f;
                a aVar = this.g;
                if (!this.f5491d.get()) {
                    try {
                        iVar.a(aVar.a());
                        return;
                    } catch (Throwable th) {
                        iVar.b(th);
                        return;
                    }
                } else {
                    return;
                }
            default:
                i iVar2 = this.f5492f;
                a aVar2 = this.g;
                if (!this.f5491d.get()) {
                    try {
                        iVar2.a(aVar2.a());
                        return;
                    } catch (Throwable th2) {
                        iVar2.b(th2);
                        return;
                    }
                } else {
                    return;
                }
        }
    }
}
