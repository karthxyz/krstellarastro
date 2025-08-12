package T0;

import e1.a;
import java.io.Serializable;

public final class g implements Serializable {

    /* renamed from: c  reason: collision with root package name */
    public a f1772c;

    /* renamed from: d  reason: collision with root package name */
    public volatile Object f1773d = h.f1775a;

    /* renamed from: f  reason: collision with root package name */
    public final Object f1774f = this;

    public g(a aVar) {
        this.f1772c = aVar;
    }

    public final Object a() {
        Object obj;
        Object obj2 = this.f1773d;
        h hVar = h.f1775a;
        if (obj2 != hVar) {
            return obj2;
        }
        synchronized (this.f1774f) {
            obj = this.f1773d;
            if (obj == hVar) {
                a aVar = this.f1772c;
                f1.g.b(aVar);
                obj = aVar.a();
                this.f1773d = obj;
                this.f1772c = null;
            }
        }
        return obj;
    }

    public final String toString() {
        if (this.f1773d != h.f1775a) {
            return String.valueOf(a());
        }
        return "Lazy value not initialized yet.";
    }
}
