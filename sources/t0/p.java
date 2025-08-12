package t0;

import java.util.concurrent.atomic.AtomicBoolean;

public final /* synthetic */ class p implements Runnable {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f5488c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f5489d;

    public /* synthetic */ p(AtomicBoolean atomicBoolean, int i2) {
        this.f5488c = i2;
        this.f5489d = atomicBoolean;
    }

    public final void run() {
        switch (this.f5488c) {
            case 0:
                this.f5489d.set(true);
                return;
            default:
                this.f5489d.set(true);
                return;
        }
    }
}
