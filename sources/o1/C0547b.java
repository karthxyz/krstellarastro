package o1;

import W0.d;
import X0.a;
import Y0.c;

/* renamed from: o1.b  reason: case insensitive filesystem */
public final class C0547b extends c {
    public /* synthetic */ Object g;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ C0549d f6464i;

    /* renamed from: j  reason: collision with root package name */
    public int f6465j;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0547b(C0549d dVar, d dVar2) {
        super(dVar2);
        this.f6464i = dVar;
    }

    public final Object m(Object obj) {
        this.g = obj;
        this.f6465j |= Integer.MIN_VALUE;
        Object A2 = C0549d.A(this.f6464i, this);
        if (A2 == a.f1858c) {
            return A2;
        }
        return new C0556k(A2);
    }
}
