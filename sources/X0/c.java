package X0;

import K1.C0512d;
import W0.d;
import W0.i;
import e1.p;
import f1.g;
import f1.n;

public final class c extends Y0.c {
    public int g;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ p f1862i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ Object f1863j;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(d dVar, i iVar, p pVar, Object obj) {
        super(dVar, iVar);
        this.f1862i = pVar;
        this.f1863j = obj;
        g.c(dVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
    }

    public final Object m(Object obj) {
        int i2 = this.g;
        if (i2 == 0) {
            this.g = 1;
            C0512d.G(obj);
            p pVar = this.f1862i;
            g.c(pVar, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1>, kotlin.Any?>");
            n.a(2, pVar);
            return pVar.e(this.f1863j, this);
        } else if (i2 == 1) {
            this.g = 2;
            C0512d.G(obj);
            return obj;
        } else {
            throw new IllegalStateException("This coroutine had already completed".toString());
        }
    }
}
