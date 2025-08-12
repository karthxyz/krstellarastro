package t0;

import K1.C0512d;
import T0.i;
import W0.d;
import X0.a;
import Y0.h;
import androidx.work.CoroutineWorker;
import e1.p;
import m1.C0539t;

/* renamed from: t0.g  reason: case insensitive filesystem */
public final class C0411g extends h implements p {

    /* renamed from: i  reason: collision with root package name */
    public int f5474i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ CoroutineWorker f5475j;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0411g(CoroutineWorker coroutineWorker, d dVar) {
        super(2, dVar);
        this.f5475j = coroutineWorker;
    }

    public final Object e(Object obj, Object obj2) {
        return ((C0411g) k((d) obj2, (C0539t) obj)).m(i.f1776a);
    }

    public final d k(d dVar, Object obj) {
        return new C0411g(this.f5475j, dVar);
    }

    public final Object m(Object obj) {
        a aVar = a.f1858c;
        int i2 = this.f5474i;
        if (i2 == 0) {
            C0512d.G(obj);
            this.f5474i = 1;
            obj = this.f5475j.c(this);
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
