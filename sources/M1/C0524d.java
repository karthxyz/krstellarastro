package m1;

import T0.i;
import e1.l;
import java.util.concurrent.Future;

/* renamed from: m1.d  reason: case insensitive filesystem */
public final class C0524d implements e0, l {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f6410c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f6411d;

    public /* synthetic */ C0524d(Object obj, int i2) {
        this.f6410c = i2;
        this.f6411d = obj;
    }

    public final void b(Throwable th) {
        switch (this.f6410c) {
            case 0:
                if (th != null) {
                    ((Future) this.f6411d).cancel(false);
                    return;
                }
                return;
            case 1:
                ((D) this.f6411d).b();
                return;
            default:
                ((l) this.f6411d).f(th);
                return;
        }
    }

    public final /* bridge */ /* synthetic */ Object f(Object obj) {
        switch (this.f6410c) {
            case 0:
                b((Throwable) obj);
                return i.f1776a;
            case 1:
                b((Throwable) obj);
                return i.f1776a;
            default:
                b((Throwable) obj);
                return i.f1776a;
        }
    }

    public final String toString() {
        switch (this.f6410c) {
            case 0:
                return "CancelFutureOnCancel[" + ((Future) this.f6411d) + ']';
            case 1:
                return "DisposeOnCancel[" + ((D) this.f6411d) + ']';
            default:
                return "InvokeOnCancel[" + ((l) this.f6411d).getClass().getSimpleName() + '@' + C0541v.h(this) + ']';
        }
    }
}
