package m;

import java.util.HashMap;

/* renamed from: m.a  reason: case insensitive filesystem */
public final class C0369a extends f {

    /* renamed from: i  reason: collision with root package name */
    public final HashMap f5236i = new HashMap();

    public final c a(Object obj) {
        return (c) this.f5236i.get(obj);
    }

    public final Object b(Object obj) {
        Object b3 = super.b(obj);
        this.f5236i.remove(obj);
        return b3;
    }

    public final Object c(Object obj, Object obj2) {
        c a3 = a(obj);
        if (a3 != null) {
            return a3.f5241d;
        }
        HashMap hashMap = this.f5236i;
        c cVar = new c(obj, obj2);
        this.g++;
        c cVar2 = this.f5247d;
        if (cVar2 == null) {
            this.f5246c = cVar;
        } else {
            cVar2.f5242f = cVar;
            cVar.g = cVar2;
        }
        this.f5247d = cVar;
        hashMap.put(obj, cVar);
        return null;
    }
}
