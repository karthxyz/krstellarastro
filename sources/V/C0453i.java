package v;

import u.d;
import u.h;

/* renamed from: v.i  reason: case insensitive filesystem */
public final class C0453i extends o {
    public final void a(C0448d dVar) {
        C0450f fVar = this.f5828h;
        if (fVar.f5800c && !fVar.f5806j) {
            fVar.d((int) ((((float) ((C0450f) fVar.f5808l.get(0)).g) * ((h) this.f5823b).f5670q0) + 0.5f));
        }
    }

    public final void d() {
        o oVar;
        d dVar = this.f5823b;
        h hVar = (h) dVar;
        int i2 = hVar.f5671r0;
        int i3 = hVar.f5672s0;
        int i4 = hVar.f5674u0;
        C0450f fVar = this.f5828h;
        if (i4 == 1) {
            if (i2 != -1) {
                fVar.f5808l.add(dVar.f5551T.f5564d.f5828h);
                this.f5823b.f5551T.f5564d.f5828h.f5807k.add(fVar);
                fVar.f5803f = i2;
            } else if (i3 != -1) {
                fVar.f5808l.add(dVar.f5551T.f5564d.f5829i);
                this.f5823b.f5551T.f5564d.f5829i.f5807k.add(fVar);
                fVar.f5803f = -i3;
            } else {
                fVar.f5799b = true;
                fVar.f5808l.add(dVar.f5551T.f5564d.f5829i);
                this.f5823b.f5551T.f5564d.f5829i.f5807k.add(fVar);
            }
            m(this.f5823b.f5564d.f5828h);
            oVar = this.f5823b.f5564d;
        } else {
            if (i2 != -1) {
                fVar.f5808l.add(dVar.f5551T.f5566e.f5828h);
                this.f5823b.f5551T.f5566e.f5828h.f5807k.add(fVar);
                fVar.f5803f = i2;
            } else if (i3 != -1) {
                fVar.f5808l.add(dVar.f5551T.f5566e.f5829i);
                this.f5823b.f5551T.f5566e.f5829i.f5807k.add(fVar);
                fVar.f5803f = -i3;
            } else {
                fVar.f5799b = true;
                fVar.f5808l.add(dVar.f5551T.f5566e.f5829i);
                this.f5823b.f5551T.f5566e.f5829i.f5807k.add(fVar);
            }
            m(this.f5823b.f5566e.f5828h);
            oVar = this.f5823b.f5566e;
        }
        m(oVar.f5829i);
    }

    public final void e() {
        d dVar = this.f5823b;
        int i2 = ((h) dVar).f5674u0;
        C0450f fVar = this.f5828h;
        if (i2 == 1) {
            dVar.f5556Y = fVar.g;
        } else {
            dVar.f5557Z = fVar.g;
        }
    }

    public final void f() {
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
