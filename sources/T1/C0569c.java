package t1;

import W0.i;
import W0.j;
import java.util.concurrent.Executor;
import m1.K;
import m1.r;

/* renamed from: t1.c  reason: case insensitive filesystem */
public final class C0569c extends K implements Executor {

    /* renamed from: f  reason: collision with root package name */
    public static final C0569c f6700f = new r();
    public static final r g;

    /* JADX WARNING: type inference failed for: r0v0, types: [t1.c, m1.r] */
    /* JADX WARNING: type inference failed for: r2v3, types: [r1.i] */
    /* JADX WARNING: Multi-variable type inference failed */
    static {
        /*
            t1.c r0 = new t1.c
            r0.<init>()
            f6700f = r0
            t1.k r0 = t1.k.f6713f
            int r1 = r1.w.f6674a
            r2 = 64
            if (r2 >= r1) goto L_0x0010
            goto L_0x0011
        L_0x0010:
            r1 = r2
        L_0x0011:
            r2 = 12
            java.lang.String r3 = "kotlinx.coroutines.io.parallelism"
            r4 = 0
            int r1 = r1.C0560a.k(r3, r1, r4, r4, r2)
            r0.getClass()
            java.lang.String r2 = "Expected positive parallelism level, but got "
            r3 = 1
            if (r1 < r3) goto L_0x0040
            int r4 = t1.j.f6709d
            if (r1 < r4) goto L_0x0027
            goto L_0x002f
        L_0x0027:
            if (r1 < r3) goto L_0x0032
            r1.i r2 = new r1.i
            r2.<init>(r0, r1)
            r0 = r2
        L_0x002f:
            g = r0
            return
        L_0x0032:
            java.lang.String r0 = A.a.n(r1, r2)
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        L_0x0040:
            java.lang.String r0 = A.a.n(r1, r2)
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: t1.C0569c.<clinit>():void");
    }

    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO".toString());
    }

    public final void execute(Runnable runnable) {
        n(j.f1848c, runnable);
    }

    public final void n(i iVar, Runnable runnable) {
        g.n(iVar, runnable);
    }

    public final void o(i iVar, Runnable runnable) {
        g.o(iVar, runnable);
    }

    public final String toString() {
        return "Dispatchers.IO";
    }
}
