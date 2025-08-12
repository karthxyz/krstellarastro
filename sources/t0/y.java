package t0;

import C0.o;
import g0.t;
import java.util.LinkedHashSet;
import java.util.UUID;

public final class y extends t {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f5506d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y(Class cls, int i2) {
        super(cls);
        this.f5506d = i2;
    }

    public final C0403H c() {
        switch (this.f5506d) {
            case 0:
                return new C0403H((UUID) this.f4997a, (o) this.f4998b, (LinkedHashSet) this.f4999c);
            default:
                o oVar = (o) this.f4998b;
                if (!oVar.f165q) {
                    return new C0403H((UUID) this.f4997a, oVar, (LinkedHashSet) this.f4999c);
                }
                throw new IllegalArgumentException("PeriodicWorkRequests cannot be expedited".toString());
        }
    }
}
