package t0;

import androidx.work.Worker;
import e1.a;
import f1.h;

/* renamed from: t0.I  reason: case insensitive filesystem */
public final class C0404I extends h implements a {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f5443d;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Worker f5444f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0404I(Worker worker, int i2) {
        super(0);
        this.f5443d = i2;
        this.f5444f = worker;
    }

    public final Object a() {
        switch (this.f5443d) {
            case 0:
                this.f5444f.getClass();
                throw new IllegalStateException("Expedited WorkRequests require a Worker to provide an implementation for `getForegroundInfo()`");
            default:
                return this.f5444f.c();
        }
    }
}
