package m1;

import U0.d;

public abstract class J extends r {

    /* renamed from: f  reason: collision with root package name */
    public long f6383f;
    public boolean g;

    /* renamed from: i  reason: collision with root package name */
    public d f6384i;

    public final void q() {
        long j2 = this.f6383f - 4294967296L;
        this.f6383f = j2;
        if (j2 <= 0 && this.g) {
            shutdown();
        }
    }

    public final void r(C0520A a3) {
        d dVar = this.f6384i;
        if (dVar == null) {
            dVar = new d();
            this.f6384i = dVar;
        }
        dVar.addLast(a3);
    }

    public abstract Thread s();

    public abstract void shutdown();

    public final void t(boolean z2) {
        long j2;
        long j3 = this.f6383f;
        if (z2) {
            j2 = 4294967296L;
        } else {
            j2 = 1;
        }
        this.f6383f = j2 + j3;
        if (!z2) {
            this.g = true;
        }
    }

    public final boolean u() {
        if (this.f6383f >= 4294967296L) {
            return true;
        }
        return false;
    }

    public final boolean v() {
        Object obj;
        d dVar = this.f6384i;
        if (dVar == null) {
            return false;
        }
        if (dVar.isEmpty()) {
            obj = null;
        } else {
            obj = dVar.removeFirst();
        }
        C0520A a3 = (C0520A) obj;
        if (a3 == null) {
            return false;
        }
        a3.run();
        return true;
    }

    public void w(long j2, G g2) {
        C0542w.f6452q.B(j2, g2);
    }
}
