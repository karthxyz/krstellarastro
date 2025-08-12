package u0;

import C0.o;
import D0.s;
import D0.t;
import K1.C0512d;
import T0.i;
import W0.d;
import X0.a;
import Y0.h;
import android.content.Context;
import android.os.Build;
import e1.p;
import f1.g;
import m1.C0539t;
import m1.C0541v;
import r.l;
import t0.n;
import t0.w;
import t0.x;

/* renamed from: u0.G  reason: case insensitive filesystem */
public final class C0424G extends h implements p {

    /* renamed from: i  reason: collision with root package name */
    public int f5691i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ C0425H f5692j;

    /* renamed from: o  reason: collision with root package name */
    public final /* synthetic */ w f5693o;

    /* renamed from: p  reason: collision with root package name */
    public final /* synthetic */ n f5694p;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0424G(C0425H h2, w wVar, n nVar, d dVar) {
        super(2, dVar);
        this.f5692j = h2;
        this.f5693o = wVar;
        this.f5694p = nVar;
    }

    public final Object e(Object obj, Object obj2) {
        return ((C0424G) k((d) obj2, (C0539t) obj)).m(i.f1776a);
    }

    public final d k(d dVar, Object obj) {
        return new C0424G(this.f5692j, this.f5693o, this.f5694p, dVar);
    }

    public final Object m(Object obj) {
        a aVar = a.f1858c;
        int i2 = this.f5691i;
        C0425H h2 = this.f5692j;
        if (i2 == 0) {
            C0512d.G(obj);
            Context context = h2.f5696b;
            this.f5691i = 1;
            String str = t.f225a;
            o oVar = h2.f5695a;
            boolean z2 = oVar.f165q;
            Object obj2 = i.f1776a;
            if (z2 && Build.VERSION.SDK_INT < 31) {
                E0.a aVar2 = (E0.a) h2.f5698d.g;
                g.d(aVar2, "taskExecutor.mainThreadExecutor");
                Object r2 = C0541v.r(C0541v.g(aVar2), new s(this.f5693o, oVar, this.f5694p, context, (d) null), this);
                if (r2 == aVar) {
                    obj2 = r2;
                }
            }
            if (obj2 == aVar) {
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
        String str2 = C0426I.f5707a;
        x e2 = x.e();
        e2.a(str2, "Starting work for " + h2.f5695a.f153c);
        w wVar = this.f5693o;
        l b3 = wVar.b();
        this.f5691i = 2;
        obj = C0426I.a(b3, wVar, this);
        if (obj == aVar) {
            return aVar;
        }
        return obj;
    }
}
