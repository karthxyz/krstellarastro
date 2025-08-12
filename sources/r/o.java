package r;

import K1.C0512d;
import com.google.common.util.concurrent.ListenableFuture;
import f1.g;
import java.util.concurrent.ExecutionException;
import m1.C0525e;
import m1.C0526f;
import u0.C0426I;

public final class o implements Runnable {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f5344c;

    /* renamed from: d  reason: collision with root package name */
    public final ListenableFuture f5345d;

    /* renamed from: f  reason: collision with root package name */
    public final C0525e f5346f;

    public /* synthetic */ o(ListenableFuture listenableFuture, C0526f fVar, int i2) {
        this.f5344c = i2;
        this.f5345d = listenableFuture;
        this.f5346f = fVar;
    }

    public final void run() {
        switch (this.f5344c) {
            case 0:
                ListenableFuture listenableFuture = this.f5345d;
                boolean isCancelled = listenableFuture.isCancelled();
                C0525e eVar = this.f5346f;
                if (isCancelled) {
                    ((C0526f) eVar).n((Throwable) null);
                    return;
                }
                try {
                    ((C0526f) eVar).i(h.e(listenableFuture));
                    return;
                } catch (ExecutionException e2) {
                    Throwable cause = e2.getCause();
                    if (cause != null) {
                        ((C0526f) eVar).i(C0512d.h(cause));
                        return;
                    }
                    NullPointerException nullPointerException = new NullPointerException();
                    g.g(nullPointerException, g.class.getName());
                    throw nullPointerException;
                }
            default:
                ListenableFuture listenableFuture2 = this.f5345d;
                boolean isCancelled2 = listenableFuture2.isCancelled();
                C0525e eVar2 = this.f5346f;
                if (isCancelled2) {
                    ((C0526f) eVar2).n((Throwable) null);
                    return;
                }
                try {
                    ((C0526f) eVar2).i(C0426I.b(listenableFuture2));
                    return;
                } catch (ExecutionException e3) {
                    Throwable cause2 = e3.getCause();
                    g.b(cause2);
                    ((C0526f) eVar2).i(C0512d.h(cause2));
                    return;
                }
        }
    }
}
