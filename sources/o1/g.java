package O1;

import A0.o;
import B1.C0492a;
import S1.a;
import S1.c;
import android.support.v4.media.session.b;
import java.util.ArrayList;
import u1.e;
import v1.m;

public abstract class g extends a {
    public static void setDefaultHttpParams(c cVar) {
        m mVar = m.g;
        b.v(cVar, "HTTP parameters");
        cVar.b(mVar, "http.protocol.version");
        cVar.b(T1.b.f6054a.name(), "http.protocol.content-charset");
        a aVar = (a) cVar;
        aVar.b(Boolean.TRUE, "http.tcp.nodelay");
        aVar.b(8192, "http.socket.buffer-size");
        cVar.b(o.j(g.class), "http.useragent");
    }

    public c createHttpParams() {
        S1.b bVar = new S1.b();
        setDefaultHttpParams(bVar);
        return bVar;
    }

    public T1.a createHttpProcessor() {
        ArrayList arrayList = new ArrayList();
        new ArrayList();
        arrayList.add(new C0492a(0, false));
        arrayList.add(new T1.g(0));
        arrayList.add(new T1.g(1));
        e.c();
        throw null;
    }
}
