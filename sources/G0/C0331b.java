package g0;

import C0.s;
import T0.i;
import W0.d;
import Y0.h;
import androidx.work.impl.WorkDatabase;
import e1.p;
import java.util.concurrent.Callable;
import m1.C0539t;
import o1.C0546a;
import o1.C0553h;

/* renamed from: g0.b  reason: case insensitive filesystem */
public final class C0331b extends h implements p {

    /* renamed from: i  reason: collision with root package name */
    public C0546a f4916i;

    /* renamed from: j  reason: collision with root package name */
    public int f4917j;

    /* renamed from: o  reason: collision with root package name */
    public final /* synthetic */ WorkDatabase f4918o;

    /* renamed from: p  reason: collision with root package name */
    public final /* synthetic */ s f4919p;

    /* renamed from: q  reason: collision with root package name */
    public final /* synthetic */ C0553h f4920q;

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ Callable f4921r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ C0553h f4922s;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C0331b(WorkDatabase workDatabase, s sVar, C0553h hVar, Callable callable, C0553h hVar2, d dVar) {
        super(2, dVar);
        this.f4918o = workDatabase;
        this.f4919p = sVar;
        this.f4920q = hVar;
        this.f4921r = callable;
        this.f4922s = hVar2;
    }

    public final Object e(Object obj, Object obj2) {
        return ((C0331b) k((d) obj2, (C0539t) obj)).m(i.f1776a);
    }

    public final d k(d dVar, Object obj) {
        return new C0331b(this.f4918o, this.f4919p, this.f4920q, this.f4921r, this.f4922s, dVar);
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0040 A[Catch:{ all -> 0x0017 }] */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x004b A[Catch:{ all -> 0x0017 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object m(java.lang.Object r9) {
        /*
            r8 = this;
            X0.a r0 = X0.a.f1858c
            int r1 = r8.f4917j
            r2 = 2
            r3 = 1
            C0.s r4 = r8.f4919p
            androidx.work.impl.WorkDatabase r5 = r8.f4918o
            if (r1 == 0) goto L_0x0027
            if (r1 == r3) goto L_0x0021
            if (r1 != r2) goto L_0x0019
            o1.a r1 = r8.f4916i
            K1.C0512d.G(r9)     // Catch:{ all -> 0x0017 }
        L_0x0015:
            r9 = r1
            goto L_0x0035
        L_0x0017:
            r9 = move-exception
            goto L_0x0069
        L_0x0019:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L_0x0021:
            o1.a r1 = r8.f4916i
            K1.C0512d.G(r9)     // Catch:{ all -> 0x0017 }
            goto L_0x0043
        L_0x0027:
            K1.C0512d.G(r9)
            g0.m r9 = r5.f4057e
            r9.a(r4)
            o1.h r9 = r8.f4920q     // Catch:{ all -> 0x0017 }
            o1.a r9 = r9.iterator()     // Catch:{ all -> 0x0017 }
        L_0x0035:
            r8.f4916i = r9     // Catch:{ all -> 0x0017 }
            r8.f4917j = r3     // Catch:{ all -> 0x0017 }
            java.lang.Object r1 = r9.b(r8)     // Catch:{ all -> 0x0017 }
            if (r1 != r0) goto L_0x0040
            return r0
        L_0x0040:
            r7 = r1
            r1 = r9
            r9 = r7
        L_0x0043:
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch:{ all -> 0x0017 }
            boolean r9 = r9.booleanValue()     // Catch:{ all -> 0x0017 }
            if (r9 == 0) goto L_0x0061
            r1.c()     // Catch:{ all -> 0x0017 }
            java.util.concurrent.Callable r9 = r8.f4921r     // Catch:{ all -> 0x0017 }
            java.lang.Object r9 = r9.call()     // Catch:{ all -> 0x0017 }
            o1.h r6 = r8.f4922s     // Catch:{ all -> 0x0017 }
            r8.f4916i = r1     // Catch:{ all -> 0x0017 }
            r8.f4917j = r2     // Catch:{ all -> 0x0017 }
            java.lang.Object r9 = r6.b(r8, r9)     // Catch:{ all -> 0x0017 }
            if (r9 != r0) goto L_0x0015
            return r0
        L_0x0061:
            g0.m r9 = r5.f4057e
            r9.c(r4)
            T0.i r9 = T0.i.f1776a
            return r9
        L_0x0069:
            g0.m r0 = r5.f4057e
            r0.c(r4)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: g0.C0331b.m(java.lang.Object):java.lang.Object");
    }
}
