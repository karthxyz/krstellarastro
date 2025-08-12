package q1;

import J0.a;
import W0.d;
import W0.i;
import e1.p;
import f1.g;
import f1.n;
import r1.C0560a;

public abstract class o {

    /* renamed from: a  reason: collision with root package name */
    public static final a f6618a = new a("NULL", 3);

    /* renamed from: b  reason: collision with root package name */
    public static final a f6619b = new a("UNINITIALIZED", 3);

    /* JADX INFO: finally extract failed */
    public static final Object a(i iVar, Object obj, Object obj2, p pVar, d dVar) {
        Object m2 = C0560a.m(iVar, obj2);
        try {
            v vVar = new v(dVar, iVar);
            n.a(2, pVar);
            Object e2 = pVar.e(obj, vVar);
            C0560a.h(iVar, m2);
            if (e2 == X0.a.f1858c) {
                g.e(dVar, "frame");
            }
            return e2;
        } catch (Throwable th) {
            C0560a.h(iVar, m2);
            throw th;
        }
    }
}
