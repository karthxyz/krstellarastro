package m1;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

public final class V extends a0 {

    /* renamed from: f  reason: collision with root package name */
    public final boolean f6393f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public V(S s2) {
        super(true);
        C0530j jVar;
        C0530j jVar2;
        boolean z2 = true;
        H(s2);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a0.f6407d;
        C0529i iVar = (C0529i) atomicReferenceFieldUpdater.get(this);
        if (iVar instanceof C0530j) {
            jVar = (C0530j) iVar;
        } else {
            jVar = null;
        }
        if (jVar != null) {
            while (true) {
                a0 o2 = jVar.o();
                if (!o2.C()) {
                    C0529i iVar2 = (C0529i) atomicReferenceFieldUpdater.get(o2);
                    if (iVar2 instanceof C0530j) {
                        jVar2 = (C0530j) iVar2;
                        continue;
                    } else {
                        jVar2 = null;
                        continue;
                    }
                    if (jVar == null) {
                        break;
                    }
                } else {
                    break;
                }
            }
            z2 = false;
        } else {
            z2 = false;
        }
        this.f6393f = z2;
    }

    public final boolean C() {
        return this.f6393f;
    }
}
