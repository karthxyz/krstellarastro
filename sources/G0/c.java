package g0;

import C0.s;
import D0.o;
import K1.C0512d;
import T0.i;
import W0.d;
import X0.a;
import Y0.h;
import androidx.work.impl.WorkDatabase;
import e1.p;
import f1.g;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import m1.C0539t;
import m1.C0541v;
import m1.r;
import o1.C0549d;
import t0.C0402G;

public final class c extends h implements p {

    /* renamed from: i  reason: collision with root package name */
    public int f4923i;

    /* renamed from: j  reason: collision with root package name */
    public /* synthetic */ Object f4924j;

    /* renamed from: o  reason: collision with root package name */
    public final /* synthetic */ boolean f4925o;

    /* renamed from: p  reason: collision with root package name */
    public final /* synthetic */ WorkDatabase f4926p;

    /* renamed from: q  reason: collision with root package name */
    public final /* synthetic */ p1.h f4927q;

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ String[] f4928r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ Callable f4929s;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c(boolean z2, WorkDatabase workDatabase, p1.h hVar, String[] strArr, Callable callable, d dVar) {
        super(2, dVar);
        this.f4925o = z2;
        this.f4926p = workDatabase;
        this.f4927q = hVar;
        this.f4928r = strArr;
        this.f4929s = callable;
    }

    public final Object e(Object obj, Object obj2) {
        return ((c) k((d) obj2, (C0539t) obj)).m(i.f1776a);
    }

    public final d k(d dVar, Object obj) {
        c cVar = new c(this.f4925o, this.f4926p, this.f4927q, this.f4928r, this.f4929s, dVar);
        cVar.f4924j = obj;
        return cVar;
    }

    public final Object m(Object obj) {
        r rVar;
        a aVar = a.f1858c;
        int i2 = this.f4923i;
        i iVar = i.f1776a;
        if (i2 == 0) {
            C0512d.G(obj);
            C0539t tVar = (C0539t) this.f4924j;
            C0549d b3 = C0512d.b(-1, 0, 6);
            s sVar = new s(this.f4928r, b3);
            b3.n(iVar);
            com.google.common.math.a.m(tVar.h().e(u.f5000c));
            boolean z2 = this.f4925o;
            WorkDatabase workDatabase = this.f4926p;
            if (z2) {
                Map map = workDatabase.f4062k;
                Object obj2 = map.get("TransactionDispatcher");
                if (obj2 == null) {
                    o oVar = workDatabase.f4055c;
                    if (oVar != null) {
                        obj2 = C0541v.g(oVar);
                        map.put("TransactionDispatcher", obj2);
                    } else {
                        g.h("internalTransactionExecutor");
                        throw null;
                    }
                }
                rVar = (r) obj2;
            } else {
                Map map2 = workDatabase.f4062k;
                Object obj3 = map2.get("QueryDispatcher");
                if (obj3 == null) {
                    Executor executor = workDatabase.f4054b;
                    if (executor != null) {
                        obj3 = C0541v.g(executor);
                        map2.put("QueryDispatcher", obj3);
                    } else {
                        g.h("internalQueryExecutor");
                        throw null;
                    }
                }
                rVar = (r) obj3;
            }
            r rVar2 = rVar;
            C0549d b4 = C0512d.b(0, 0, 7);
            C0541v.m(tVar, rVar2, 0, new C0331b(this.f4926p, sVar, b3, this.f4929s, b4, (d) null), 2);
            this.f4923i = 1;
            Object l2 = C0402G.l(this.f4927q, b4, true, this);
            if (l2 != aVar) {
                l2 = iVar;
            }
            if (l2 == aVar) {
                return aVar;
            }
        } else if (i2 == 1) {
            C0512d.G(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return iVar;
    }
}
