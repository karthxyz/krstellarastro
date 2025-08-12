package g0;

import K1.C0512d;
import T0.i;
import X0.a;
import Y0.h;
import androidx.work.impl.WorkDatabase;
import e1.p;
import java.util.concurrent.Callable;
import m1.C0541v;

public final class d extends h implements p {

    /* renamed from: i  reason: collision with root package name */
    public int f4930i;

    /* renamed from: j  reason: collision with root package name */
    public /* synthetic */ Object f4931j;

    /* renamed from: o  reason: collision with root package name */
    public final /* synthetic */ boolean f4932o;

    /* renamed from: p  reason: collision with root package name */
    public final /* synthetic */ WorkDatabase f4933p;

    /* renamed from: q  reason: collision with root package name */
    public final /* synthetic */ String[] f4934q;

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ Callable f4935r;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public d(boolean z2, WorkDatabase workDatabase, String[] strArr, Callable callable, W0.d dVar) {
        super(2, dVar);
        this.f4932o = z2;
        this.f4933p = workDatabase;
        this.f4934q = strArr;
        this.f4935r = callable;
    }

    public final Object e(Object obj, Object obj2) {
        return ((d) k((W0.d) obj2, (p1.h) obj)).m(i.f1776a);
    }

    public final W0.d k(W0.d dVar, Object obj) {
        d dVar2 = new d(this.f4932o, this.f4933p, this.f4934q, this.f4935r, dVar);
        dVar2.f4931j = obj;
        return dVar2;
    }

    public final Object m(Object obj) {
        a aVar = a.f1858c;
        int i2 = this.f4930i;
        if (i2 == 0) {
            C0512d.G(obj);
            Callable callable = this.f4935r;
            c cVar = new c(this.f4932o, this.f4933p, (p1.h) this.f4931j, this.f4934q, callable, (W0.d) null);
            this.f4930i = 1;
            if (C0541v.c(cVar, this) == aVar) {
                return aVar;
            }
        } else if (i2 == 1) {
            C0512d.G(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return i.f1776a;
    }
}
