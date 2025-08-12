package u0;

import C0.f;
import W0.d;
import com.google.common.util.concurrent.ListenableFuture;
import f1.g;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import m1.C0526f;
import n1.c;
import r.o;
import t0.l;
import t0.w;
import t0.x;

/* renamed from: u0.I  reason: case insensitive filesystem */
public abstract class C0426I {

    /* renamed from: a  reason: collision with root package name */
    public static final String f5707a;

    static {
        String g = x.g("WorkerWrapper");
        g.d(g, "tagWithPrefix(\"WorkerWrapper\")");
        f5707a = g;
    }

    public static final Object a(ListenableFuture listenableFuture, w wVar, d dVar) {
        try {
            if (listenableFuture.isDone()) {
                return b(listenableFuture);
            }
            C0526f fVar = new C0526f(1, f.r(dVar));
            fVar.r();
            listenableFuture.addListener(new o(listenableFuture, fVar, 1), l.f5482c);
            fVar.t(new c(1, wVar, listenableFuture));
            return fVar.q();
        } catch (ExecutionException e2) {
            Throwable cause = e2.getCause();
            g.b(cause);
            throw cause;
        }
    }

    public static final Object b(Future future) {
        Object obj;
        boolean z2 = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z2 = true;
            } catch (Throwable th) {
                if (z2) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }
}
