package D0;

import C0.o;
import G0.b;
import K1.C0512d;
import T0.i;
import W0.d;
import X0.a;
import Y0.h;
import a.C0073a;
import android.content.Context;
import e1.p;
import f1.g;
import java.util.UUID;
import m1.C0539t;
import r.l;
import t0.m;
import t0.n;
import t0.w;
import t0.x;
import u0.C0426I;

public final class s extends h implements p {

    /* renamed from: i  reason: collision with root package name */
    public int f220i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ w f221j;

    /* renamed from: o  reason: collision with root package name */
    public final /* synthetic */ o f222o;

    /* renamed from: p  reason: collision with root package name */
    public final /* synthetic */ n f223p;

    /* renamed from: q  reason: collision with root package name */
    public final /* synthetic */ Context f224q;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public s(w wVar, o oVar, n nVar, Context context, d dVar) {
        super(2, dVar);
        this.f221j = wVar;
        this.f222o = oVar;
        this.f223p = nVar;
        this.f224q = context;
    }

    public final Object e(Object obj, Object obj2) {
        return ((s) k((d) obj2, (C0539t) obj)).m(i.f1776a);
    }

    public final d k(d dVar, Object obj) {
        return new s(this.f221j, this.f222o, this.f223p, this.f224q, dVar);
    }

    public final Object m(Object obj) {
        a aVar = a.f1858c;
        int i2 = this.f220i;
        w wVar = this.f221j;
        if (i2 == 0) {
            C0512d.G(obj);
            l a3 = wVar.a();
            this.f220i = 1;
            obj = C0426I.a(a3, wVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else if (i2 == 1) {
            C0512d.G(obj);
        } else if (i2 == 2) {
            C0512d.G(obj);
            return obj;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        m mVar = (m) obj;
        o oVar = this.f222o;
        if (mVar != null) {
            String str = t.f225a;
            x e2 = x.e();
            e2.a(str, "Updating notification for " + oVar.f153c);
            UUID uuid = wVar.f5500b.f4047a;
            v vVar = (v) this.f223p;
            o oVar2 = (o) vVar.f229a.f137c;
            u uVar = new u(vVar, uuid, mVar, this.f224q);
            g.e(oVar2, "<this>");
            l q2 = C0512d.q(new b(oVar2, uVar));
            this.f220i = 2;
            obj = C0073a.b(q2, this);
            if (obj == aVar) {
                return aVar;
            }
            return obj;
        }
        throw new IllegalStateException(com.google.common.math.a.j(new StringBuilder("Worker was marked important ("), oVar.f153c, ") but did not provide ForegroundInfo"));
    }
}
