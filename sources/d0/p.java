package D0;

import f1.g;
import t0.x;
import u0.C0425H;
import u0.C0432f;
import u0.C0437k;

public final class p implements Runnable {

    /* renamed from: c  reason: collision with root package name */
    public final C0432f f214c;

    /* renamed from: d  reason: collision with root package name */
    public final C0437k f215d;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f216f;
    public final int g;

    public p(C0432f fVar, C0437k kVar, boolean z2, int i2) {
        g.e(fVar, "processor");
        g.e(kVar, "token");
        this.f214c = fVar;
        this.f215d = kVar;
        this.f216f = z2;
        this.g = i2;
    }

    public final void run() {
        boolean z2;
        C0425H b3;
        if (this.f216f) {
            C0432f fVar = this.f214c;
            C0437k kVar = this.f215d;
            int i2 = this.g;
            fVar.getClass();
            String str = kVar.f5742a.f140a;
            synchronized (fVar.f5735k) {
                b3 = fVar.b(str);
            }
            z2 = C0432f.e(str, b3, i2);
        } else {
            z2 = this.f214c.i(this.f215d, this.g);
        }
        x e2 = x.e();
        String g2 = x.g("StopWorkRunnable");
        e2.a(g2, "StopWorkRunnable for " + this.f215d.f5742a.f140a + "; Processor.stopWork = " + z2);
    }
}
