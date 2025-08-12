package y0;

import K1.C0512d;
import T0.i;
import W0.d;
import X0.a;
import Y0.h;
import e1.q;
import f1.g;

public final class l extends h implements q {

    /* renamed from: i  reason: collision with root package name */
    public int f5937i;

    /* renamed from: j  reason: collision with root package name */
    public /* synthetic */ p1.h f5938j;

    /* renamed from: o  reason: collision with root package name */
    public /* synthetic */ Object[] f5939o;

    /* JADX WARNING: type inference failed for: r0v0, types: [y0.l, Y0.h] */
    public final Object j(p1.h hVar, Object obj, Object obj2) {
        ? hVar2 = new h(3, (d) obj2);
        hVar2.f5938j = hVar;
        hVar2.f5939o = (Object[]) obj;
        return hVar2.m(i.f1776a);
    }

    public final Object m(Object obj) {
        C0476c cVar;
        C0476c cVar2;
        a aVar = a.f1858c;
        int i2 = this.f5937i;
        if (i2 == 0) {
            C0512d.G(obj);
            p1.h hVar = this.f5938j;
            C0476c[] cVarArr = (C0476c[]) this.f5939o;
            int length = cVarArr.length;
            int i3 = 0;
            while (true) {
                cVar = C0474a.f5915a;
                if (i3 >= length) {
                    cVar2 = null;
                    break;
                }
                cVar2 = cVarArr[i3];
                if (!g.a(cVar2, cVar)) {
                    break;
                }
                i3++;
            }
            if (cVar2 != null) {
                cVar = cVar2;
            }
            this.f5937i = 1;
            if (hVar.b(cVar, this) == aVar) {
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
