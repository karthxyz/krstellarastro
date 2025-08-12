package M0;

import C.j;
import J0.a;
import J0.b;
import J0.c;
import J0.d;
import J0.g;
import J0.h;
import java.io.Closeable;
import java.util.logging.Level;
import java.util.logging.Logger;
import t0.C0402G;

public final class e implements Closeable {

    /* renamed from: c  reason: collision with root package name */
    public final d f1697c;

    /* renamed from: d  reason: collision with root package name */
    public final i f1698d;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f1699f = false;

    public e(d dVar) {
        j jVar;
        this.f1698d = dVar;
        Logger logger = d.f1654c;
        c cVar = b.f1653a;
        ((h) cVar).getClass();
        ThreadLocal threadLocal = h.f1665b;
        d dVar2 = (d) threadLocal.get();
        d dVar3 = d.f1655d;
        dVar2 = dVar2 == null ? dVar3 : dVar2;
        dVar2 = dVar2 == null ? dVar3 : dVar2;
        a aVar = P0.a.f1766a;
        C0402G.d(dVar2, "context");
        g gVar = (g) dVar2.f1656a.f101d;
        a aVar2 = P0.a.f1766a;
        if (gVar == null) {
            jVar = new j((Object) new J0.e(1, aVar2, dVar), 10);
        } else {
            jVar = new j((Object) gVar.a(aVar2, dVar, aVar2.hashCode(), 0), 10);
        }
        d dVar4 = new d(dVar2, jVar);
        ((h) cVar).getClass();
        d dVar5 = (d) threadLocal.get();
        dVar5 = dVar5 == null ? dVar3 : dVar5;
        threadLocal.set(dVar4);
        this.f1697c = dVar5 != null ? dVar5 : dVar3;
    }

    public final void close() {
        Logger logger = d.f1654c;
        c cVar = b.f1653a;
        ((h) cVar).getClass();
        ThreadLocal threadLocal = h.f1665b;
        d dVar = (d) threadLocal.get();
        d dVar2 = d.f1655d;
        if (dVar == null) {
            dVar = dVar2;
        }
        if (dVar == null) {
            dVar = dVar2;
        }
        dVar.getClass();
        d dVar3 = this.f1697c;
        if (dVar3 != null) {
            ((h) cVar).getClass();
            d dVar4 = (d) threadLocal.get();
            if (dVar4 == null) {
                dVar4 = dVar2;
            }
            if (dVar4 != dVar) {
                h.f1664a.log(Level.SEVERE, "Context was not attached when detaching", new Throwable().fillInStackTrace());
            }
            if (dVar3 != dVar2) {
                threadLocal.set(dVar3);
            } else {
                threadLocal.set((Object) null);
            }
            if (this.f1699f) {
                this.f1698d.getClass();
                C0402G.d(f.f1700a, "options");
                return;
            }
            return;
        }
        throw new NullPointerException("toAttach");
    }
}
