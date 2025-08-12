package l0;

import com.google.common.math.a;

public final class f extends RuntimeException {

    /* renamed from: c  reason: collision with root package name */
    public final int f5206c;

    /* renamed from: d  reason: collision with root package name */
    public final Throwable f5207d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public f(int i2, Throwable th) {
        super(th);
        a.l(i2, "callbackName");
        this.f5206c = i2;
        this.f5207d = th;
    }

    public final Throwable getCause() {
        return this.f5207d;
    }
}
