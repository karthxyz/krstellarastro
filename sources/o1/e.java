package O1;

import C1.b;
import java.io.Closeable;
import java.io.IOException;
import java.net.URI;
import u1.a;
import v1.g;
import v1.i;
import x1.d;
import x1.h;
import x1.m;
import z1.c;

public abstract class e implements h, Closeable {
    private final a log;

    public static g a(z1.h hVar) {
        URI uri = hVar.getURI();
        if (!uri.isAbsolute()) {
            return null;
        }
        g a3 = b.a(uri);
        if (a3 != null) {
            return a3;
        }
        throw new IOException("URI does not specify a valid host name: " + uri);
    }

    public abstract c doExecute(g gVar, i iVar, T1.c cVar);

    public <T> T execute(g gVar, i iVar, m mVar) {
        return execute(gVar, iVar, mVar, (T1.c) null);
    }

    public <T> T execute(g gVar, i iVar, m mVar, T1.c cVar) {
        android.support.v4.media.session.b.v(mVar, "Response handler");
        execute(gVar, iVar, cVar);
        try {
            mVar.a();
            throw null;
        } catch (d unused) {
            throw null;
        }
    }

    public <T> T execute(z1.h hVar, m mVar) {
        return execute(hVar, mVar, (T1.c) null);
    }

    public <T> T execute(z1.h hVar, m mVar, T1.c cVar) {
        return execute(a(hVar), hVar, mVar, cVar);
    }

    public c execute(g gVar, i iVar) {
        doExecute(gVar, iVar, (T1.c) null);
        return null;
    }

    public c execute(g gVar, i iVar, T1.c cVar) {
        doExecute(gVar, iVar, cVar);
        return null;
    }

    public c execute(z1.h hVar) {
        return execute(hVar, (T1.c) null);
    }

    public c execute(z1.h hVar, T1.c cVar) {
        android.support.v4.media.session.b.v(hVar, "HTTP request");
        doExecute(a(hVar), hVar, cVar);
        return null;
    }
}
