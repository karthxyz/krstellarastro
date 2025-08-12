package X0;

import K1.C0512d;
import W0.d;
import Y0.g;
import e1.p;
import f1.n;

public final class b extends g {

    /* renamed from: d  reason: collision with root package name */
    public int f1860d;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ p f1861f;
    public final /* synthetic */ Object g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b(d dVar, p pVar, Object obj) {
        super(dVar);
        this.f1861f = pVar;
        this.g = obj;
        f1.g.c(dVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
    }

    public final Object m(Object obj) {
        int i2 = this.f1860d;
        if (i2 == 0) {
            this.f1860d = 1;
            C0512d.G(obj);
            p pVar = this.f1861f;
            f1.g.c(pVar, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted$lambda$1>, kotlin.Any?>");
            n.a(2, pVar);
            return pVar.e(this.g, this);
        } else if (i2 == 1) {
            this.f1860d = 2;
            C0512d.G(obj);
            return obj;
        } else {
            throw new IllegalStateException("This coroutine had already completed".toString());
        }
    }
}
