package u0;

import K1.C0512d;
import T0.i;
import W0.d;
import X0.a;
import Y0.h;
import e1.p;
import m1.C0539t;

/* renamed from: u0.C  reason: case insensitive filesystem */
public final class C0420C extends h implements p {

    /* renamed from: i  reason: collision with root package name */
    public int f5681i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ C0425H f5682j;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0420C(C0425H h2, d dVar) {
        super(2, dVar);
        this.f5682j = h2;
    }

    public final Object e(Object obj, Object obj2) {
        return ((C0420C) k((d) obj2, (C0539t) obj)).m(i.f1776a);
    }

    public final d k(d dVar, Object obj) {
        return new C0420C(this.f5682j, dVar);
    }

    public final Object m(Object obj) {
        a aVar = a.f1858c;
        int i2 = this.f5681i;
        if (i2 == 0) {
            C0512d.G(obj);
            this.f5681i = 1;
            obj = C0425H.a(this.f5682j, this);
            if (obj == aVar) {
                return aVar;
            }
        } else if (i2 == 1) {
            C0512d.G(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return obj;
    }
}
