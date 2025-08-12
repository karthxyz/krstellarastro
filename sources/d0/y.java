package D0;

import C0.j;
import t0.x;
import w0.C0464e;
import w0.C0465f;

public final class y implements Runnable {

    /* renamed from: c  reason: collision with root package name */
    public final z f232c;

    /* renamed from: d  reason: collision with root package name */
    public final j f233d;

    public y(z zVar, j jVar) {
        this.f232c = zVar;
        this.f233d = jVar;
    }

    public final void run() {
        synchronized (this.f232c.f238d) {
            try {
                if (((y) this.f232c.f236b.remove(this.f233d)) != null) {
                    x xVar = (x) this.f232c.f237c.remove(this.f233d);
                    if (xVar != null) {
                        j jVar = this.f233d;
                        C0465f fVar = (C0465f) xVar;
                        x e2 = x.e();
                        e2.a(C0465f.f5872w, "Exceeded time limits on execution for " + jVar);
                        fVar.f5879p.execute(new C0464e(fVar, 0));
                    }
                } else {
                    x e3 = x.e();
                    j jVar2 = this.f233d;
                    e3.a("WrkTimerRunnable", "Timer with " + jVar2 + " is already marked as complete.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
