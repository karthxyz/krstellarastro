package n1;

import T0.i;
import com.google.common.util.concurrent.ListenableFuture;
import e1.l;
import f1.g;
import f1.h;
import java.util.concurrent.CancellationException;
import m1.S;
import o1.p;
import o1.q;
import t0.w;
import u0.v;
import y0.C0476c;

public final class c extends h implements l {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f6456d;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Object f6457f;
    public final /* synthetic */ Object g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(int i2, Object obj, Object obj2) {
        super(1);
        this.f6456d = i2;
        this.f6457f = obj;
        this.g = obj2;
    }

    public final Object f(Object obj) {
        switch (this.f6456d) {
            case 0:
                Throwable th = (Throwable) obj;
                ((d) this.f6457f).f6458f.removeCallbacks((Runnable) this.g);
                return i.f1776a;
            case 1:
                Throwable th2 = (Throwable) obj;
                if (th2 instanceof v) {
                    ((w) this.f6457f).f5501c.compareAndSet(-256, ((v) th2).f5774c);
                }
                ((ListenableFuture) this.g).cancel(false);
                return i.f1776a;
            default:
                C0476c cVar = (C0476c) obj;
                g.e(cVar, "it");
                ((S) this.f6457f).a((CancellationException) null);
                ((p) ((q) this.g)).n(cVar);
                return i.f1776a;
        }
    }
}
