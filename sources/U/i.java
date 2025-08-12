package u;

import java.util.ArrayList;
import v.C0452h;
import v.n;

public abstract class i extends d {

    /* renamed from: q0  reason: collision with root package name */
    public d[] f5676q0 = new d[4];

    /* renamed from: r0  reason: collision with root package name */
    public int f5677r0 = 0;

    public final void R(int i2, ArrayList arrayList, n nVar) {
        for (int i3 = 0; i3 < this.f5677r0; i3++) {
            d dVar = this.f5676q0[i3];
            ArrayList arrayList2 = nVar.f5817a;
            if (!arrayList2.contains(dVar)) {
                arrayList2.add(dVar);
            }
        }
        for (int i4 = 0; i4 < this.f5677r0; i4++) {
            C0452h.b(this.f5676q0[i4], i2, arrayList, nVar);
        }
    }

    public void S() {
    }
}
