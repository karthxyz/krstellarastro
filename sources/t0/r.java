package t0;

import K1.C0512d;
import W0.d;
import X0.a;
import Y0.h;
import e1.p;
import java.util.concurrent.CancellationException;
import m1.C0539t;
import r.i;
import r.l;

public final class r extends h implements p {

    /* renamed from: i  reason: collision with root package name */
    public int f5493i;

    /* renamed from: j  reason: collision with root package name */
    public /* synthetic */ Object f5494j;

    /* renamed from: o  reason: collision with root package name */
    public final /* synthetic */ p f5495o;

    /* renamed from: p  reason: collision with root package name */
    public final /* synthetic */ i f5496p;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public r(p pVar, i iVar, d dVar) {
        super(2, dVar);
        this.f5495o = pVar;
        this.f5496p = iVar;
    }

    public final Object e(Object obj, Object obj2) {
        return ((r) k((d) obj2, (C0539t) obj)).m(T0.i.f1776a);
    }

    public final d k(d dVar, Object obj) {
        r rVar = new r(this.f5495o, this.f5496p, dVar);
        rVar.f5494j = obj;
        return rVar;
    }

    public final Object m(Object obj) {
        a aVar = a.f1858c;
        int i2 = this.f5493i;
        i iVar = this.f5496p;
        if (i2 == 0) {
            C0512d.G(obj);
            C0539t tVar = (C0539t) this.f5494j;
            p pVar = this.f5495o;
            this.f5493i = 1;
            obj = pVar.e(tVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else if (i2 == 1) {
            try {
                C0512d.G(obj);
            } catch (CancellationException unused) {
                iVar.f5338d = true;
                l lVar = iVar.f5336b;
                if (lVar != null && lVar.f5341d.cancel(true)) {
                    iVar.f5335a = null;
                    iVar.f5336b = null;
                    iVar.f5337c = null;
                }
            } catch (Throwable th) {
                iVar.b(th);
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        iVar.a(obj);
        return T0.i.f1776a;
    }
}
