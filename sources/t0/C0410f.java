package t0;

import K1.C0512d;
import T0.i;
import W0.d;
import Y0.h;
import androidx.work.CoroutineWorker;
import e1.p;
import m1.C0539t;

/* renamed from: t0.f  reason: case insensitive filesystem */
public final class C0410f extends h implements p {

    /* renamed from: i  reason: collision with root package name */
    public int f5472i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ CoroutineWorker f5473j;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0410f(CoroutineWorker coroutineWorker, d dVar) {
        super(2, dVar);
        this.f5473j = coroutineWorker;
    }

    public final Object e(Object obj, Object obj2) {
        d dVar = (d) obj2;
        i iVar = i.f1776a;
        ((C0410f) k(dVar, (C0539t) obj)).m(iVar);
        return iVar;
    }

    public final d k(d dVar, Object obj) {
        return new C0410f(this.f5473j, dVar);
    }

    public final Object m(Object obj) {
        int i2 = this.f5472i;
        if (i2 == 0) {
            C0512d.G(obj);
            this.f5472i = 1;
            this.f5473j.getClass();
            throw new IllegalStateException("Not implemented");
        } else if (i2 == 1) {
            C0512d.G(obj);
            return obj;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
