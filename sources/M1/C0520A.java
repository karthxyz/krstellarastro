package m1;

import C0.f;
import W0.d;
import f1.g;
import java.util.concurrent.CancellationException;
import t1.h;
import t1.j;

/* renamed from: m1.A  reason: case insensitive filesystem */
public abstract class C0520A extends h {

    /* renamed from: f  reason: collision with root package name */
    public int f6372f;

    public C0520A(int i2) {
        super(0, j.g);
        this.f6372f = i2;
    }

    public abstract void b(Object obj, CancellationException cancellationException);

    public abstract d c();

    public Throwable e(Object obj) {
        C0533m mVar;
        if (obj instanceof C0533m) {
            mVar = (C0533m) obj;
        } else {
            mVar = null;
        }
        if (mVar != null) {
            return mVar.f6430a;
        }
        return null;
    }

    public final void h(Throwable th, Throwable th2) {
        if (th != null || th2 != null) {
            if (!(th == null || th2 == null)) {
                f.b(th, th2);
            }
            if (th == null) {
                th = th2;
            }
            g.b(th);
            C0541v.j(c().g(), new Error("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th));
        }
    }

    public abstract Object j();

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0076, code lost:
        if (r5.X() != false) goto L_0x0078;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x0092, code lost:
        if (r5.X() != false) goto L_0x0094;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r11 = this;
            T0.i r0 = T0.i.f1776a
            I0.g r1 = r11.f6704d
            W0.d r2 = r11.c()     // Catch:{ all -> 0x0025 }
            java.lang.String r3 = "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>"
            f1.g.c(r2, r3)     // Catch:{ all -> 0x0025 }
            r1.h r2 = (r1.h) r2     // Catch:{ all -> 0x0025 }
            W0.d r3 = r2.f6648i     // Catch:{ all -> 0x0025 }
            java.lang.Object r2 = r2.f6650o     // Catch:{ all -> 0x0025 }
            W0.i r4 = r3.g()     // Catch:{ all -> 0x0025 }
            java.lang.Object r2 = r1.C0560a.m(r4, r2)     // Catch:{ all -> 0x0025 }
            J0.a r5 = r1.C0560a.f6639f     // Catch:{ all -> 0x0025 }
            r6 = 0
            if (r2 == r5) goto L_0x0028
            m1.k0 r5 = m1.C0541v.q(r3, r4, r2)     // Catch:{ all -> 0x0025 }
            goto L_0x0029
        L_0x0025:
            r2 = move-exception
            goto L_0x0098
        L_0x0028:
            r5 = r6
        L_0x0029:
            W0.i r7 = r3.g()     // Catch:{ all -> 0x0048 }
            java.lang.Object r8 = r11.j()     // Catch:{ all -> 0x0048 }
            java.lang.Throwable r9 = r11.e(r8)     // Catch:{ all -> 0x0048 }
            if (r9 != 0) goto L_0x004a
            int r10 = r11.f6372f     // Catch:{ all -> 0x0048 }
            boolean r10 = m1.C0541v.l(r10)     // Catch:{ all -> 0x0048 }
            if (r10 == 0) goto L_0x004a
            m1.s r10 = m1.C0538s.f6442d     // Catch:{ all -> 0x0048 }
            W0.g r7 = r7.e(r10)     // Catch:{ all -> 0x0048 }
            m1.S r7 = (m1.S) r7     // Catch:{ all -> 0x0048 }
            goto L_0x004b
        L_0x0048:
            r3 = move-exception
            goto L_0x008c
        L_0x004a:
            r7 = r6
        L_0x004b:
            if (r7 == 0) goto L_0x0064
            boolean r10 = r7.isActive()     // Catch:{ all -> 0x0048 }
            if (r10 != 0) goto L_0x0064
            m1.a0 r7 = (m1.a0) r7     // Catch:{ all -> 0x0048 }
            java.util.concurrent.CancellationException r7 = r7.B()     // Catch:{ all -> 0x0048 }
            r11.b(r8, r7)     // Catch:{ all -> 0x0048 }
            T0.e r7 = K1.C0512d.h(r7)     // Catch:{ all -> 0x0048 }
        L_0x0060:
            r3.i(r7)     // Catch:{ all -> 0x0048 }
            goto L_0x0070
        L_0x0064:
            if (r9 == 0) goto L_0x006b
            T0.e r7 = K1.C0512d.h(r9)     // Catch:{ all -> 0x0048 }
            goto L_0x0060
        L_0x006b:
            java.lang.Object r7 = r11.f(r8)     // Catch:{ all -> 0x0048 }
            goto L_0x0060
        L_0x0070:
            if (r5 == 0) goto L_0x0078
            boolean r3 = r5.X()     // Catch:{ all -> 0x0025 }
            if (r3 == 0) goto L_0x007b
        L_0x0078:
            r1.C0560a.h(r4, r2)     // Catch:{ all -> 0x0025 }
        L_0x007b:
            r1.getClass()     // Catch:{ all -> 0x007f }
            goto L_0x0084
        L_0x007f:
            r0 = move-exception
            T0.e r0 = K1.C0512d.h(r0)
        L_0x0084:
            java.lang.Throwable r0 = T0.f.a(r0)
            r11.h(r6, r0)
            goto L_0x00a8
        L_0x008c:
            if (r5 == 0) goto L_0x0094
            boolean r5 = r5.X()     // Catch:{ all -> 0x0025 }
            if (r5 == 0) goto L_0x0097
        L_0x0094:
            r1.C0560a.h(r4, r2)     // Catch:{ all -> 0x0025 }
        L_0x0097:
            throw r3     // Catch:{ all -> 0x0025 }
        L_0x0098:
            r1.getClass()     // Catch:{ all -> 0x009c }
            goto L_0x00a1
        L_0x009c:
            r0 = move-exception
            T0.e r0 = K1.C0512d.h(r0)
        L_0x00a1:
            java.lang.Throwable r0 = T0.f.a(r0)
            r11.h(r2, r0)
        L_0x00a8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: m1.C0520A.run():void");
    }

    public Object f(Object obj) {
        return obj;
    }
}
