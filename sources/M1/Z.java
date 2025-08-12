package m1;

import J0.a;
import f1.g;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import r1.C0560a;
import r1.C0561b;
import r1.k;

public final class Z extends C0561b {

    /* renamed from: b  reason: collision with root package name */
    public final k f6401b;

    /* renamed from: c  reason: collision with root package name */
    public k f6402c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ a0 f6403d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Object f6404e;

    public Z(k kVar, a0 a0Var, N n) {
        this.f6403d = a0Var;
        this.f6404e = n;
        this.f6401b = kVar;
    }

    public final void b(Object obj, Object obj2) {
        boolean z2;
        k kVar;
        k kVar2 = (k) obj;
        if (obj2 == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        k kVar3 = this.f6401b;
        if (z2) {
            kVar = kVar3;
        } else {
            kVar = this.f6402c;
        }
        if (kVar != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = k.f6657c;
            while (!atomicReferenceFieldUpdater.compareAndSet(kVar2, this, kVar)) {
                if (atomicReferenceFieldUpdater.get(kVar2) != this) {
                    return;
                }
            }
            if (z2) {
                k kVar4 = this.f6402c;
                g.b(kVar4);
                kVar3.k(kVar4);
            }
        }
    }

    public final a c(Object obj) {
        k kVar = (k) obj;
        if (this.f6403d.E() == this.f6404e) {
            return null;
        }
        return C0560a.f6638e;
    }
}
