package v;

import java.util.Iterator;
import u.C0415a;
import u.d;

/* renamed from: v.j  reason: case insensitive filesystem */
public final class C0454j extends o {
    public final void a(C0448d dVar) {
        C0415a aVar = (C0415a) this.f5823b;
        int i2 = aVar.f5507s0;
        C0450f fVar = this.f5828h;
        Iterator it = fVar.f5808l.iterator();
        int i3 = 0;
        int i4 = -1;
        while (it.hasNext()) {
            int i5 = ((C0450f) it.next()).g;
            if (i4 == -1 || i5 < i4) {
                i4 = i5;
            }
            if (i3 < i5) {
                i3 = i5;
            }
        }
        if (i2 == 0 || i2 == 2) {
            fVar.d(i4 + aVar.f5509u0);
        } else {
            fVar.d(i3 + aVar.f5509u0);
        }
    }

    public final void d() {
        o oVar;
        d dVar = this.f5823b;
        if (dVar instanceof C0415a) {
            C0450f fVar = this.f5828h;
            fVar.f5799b = true;
            C0415a aVar = (C0415a) dVar;
            int i2 = aVar.f5507s0;
            boolean z2 = aVar.f5508t0;
            int i3 = 0;
            if (i2 == 0) {
                fVar.f5802e = 4;
                while (i3 < aVar.f5677r0) {
                    d dVar2 = aVar.f5676q0[i3];
                    if (z2 || dVar2.f5570g0 != 8) {
                        C0450f fVar2 = dVar2.f5564d.f5828h;
                        fVar2.f5807k.add(fVar);
                        fVar.f5808l.add(fVar2);
                    }
                    i3++;
                }
                m(this.f5823b.f5564d.f5828h);
                oVar = this.f5823b.f5564d;
            } else if (i2 != 1) {
                if (i2 == 2) {
                    fVar.f5802e = 6;
                    while (i3 < aVar.f5677r0) {
                        d dVar3 = aVar.f5676q0[i3];
                        if (z2 || dVar3.f5570g0 != 8) {
                            C0450f fVar3 = dVar3.f5566e.f5828h;
                            fVar3.f5807k.add(fVar);
                            fVar.f5808l.add(fVar3);
                        }
                        i3++;
                    }
                } else if (i2 == 3) {
                    fVar.f5802e = 7;
                    while (i3 < aVar.f5677r0) {
                        d dVar4 = aVar.f5676q0[i3];
                        if (z2 || dVar4.f5570g0 != 8) {
                            C0450f fVar4 = dVar4.f5566e.f5829i;
                            fVar4.f5807k.add(fVar);
                            fVar.f5808l.add(fVar4);
                        }
                        i3++;
                    }
                } else {
                    return;
                }
                m(this.f5823b.f5566e.f5828h);
                oVar = this.f5823b.f5566e;
            } else {
                fVar.f5802e = 5;
                while (i3 < aVar.f5677r0) {
                    d dVar5 = aVar.f5676q0[i3];
                    if (z2 || dVar5.f5570g0 != 8) {
                        C0450f fVar5 = dVar5.f5564d.f5829i;
                        fVar5.f5807k.add(fVar);
                        fVar.f5808l.add(fVar5);
                    }
                    i3++;
                }
                m(this.f5823b.f5564d.f5828h);
                oVar = this.f5823b.f5564d;
            }
            m(oVar.f5829i);
        }
    }

    public final void e() {
        d dVar = this.f5823b;
        if (dVar instanceof C0415a) {
            int i2 = ((C0415a) dVar).f5507s0;
            C0450f fVar = this.f5828h;
            if (i2 == 0 || i2 == 1) {
                dVar.f5556Y = fVar.g;
            } else {
                dVar.f5557Z = fVar.g;
            }
        }
    }

    public final void f() {
        this.f5824c = null;
        this.f5828h.c();
    }

    public final boolean k() {
        return false;
    }

    public final void m(C0450f fVar) {
        C0450f fVar2 = this.f5828h;
        fVar2.f5807k.add(fVar);
        fVar.f5808l.add(fVar2);
    }
}
