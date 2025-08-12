package F0;

import C0.o;
import T0.i;
import W0.d;
import Y0.h;
import com.google.common.util.concurrent.ListenableFuture;
import e1.p;
import f.O;
import m1.C0539t;
import m1.S;
import t0.w;

public final class e extends h implements p {

    /* renamed from: i  reason: collision with root package name */
    public ListenableFuture f251i;

    /* renamed from: j  reason: collision with root package name */
    public S f252j;

    /* renamed from: o  reason: collision with root package name */
    public int f253o;

    /* renamed from: p  reason: collision with root package name */
    public /* synthetic */ Object f254p;

    /* renamed from: q  reason: collision with root package name */
    public final /* synthetic */ w f255q;

    /* renamed from: r  reason: collision with root package name */
    public final /* synthetic */ O f256r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ o f257s;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public e(w wVar, O o2, o oVar, d dVar) {
        super(2, dVar);
        this.f255q = wVar;
        this.f256r = o2;
        this.f257s = oVar;
    }

    public final Object e(Object obj, Object obj2) {
        return ((e) k((d) obj2, (C0539t) obj)).m(i.f1776a);
    }

    public final d k(d dVar, Object obj) {
        e eVar = new e(this.f255q, this.f256r, this.f257s, dVar);
        eVar.f254p = obj;
        return eVar;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v4, resolved type: r.l} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v10, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v5, resolved type: java.util.concurrent.atomic.AtomicInteger} */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0070, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0071, code lost:
        r9 = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0073, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0074, code lost:
        r9 = r7;
        r10 = r15;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:?, code lost:
        r3 = F0.m.f275a;
        t0.x.e().b(r3, "Delegated worker " + r6.getClass() + " threw exception in startWork.", r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0095, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0096, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0098, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0099, code lost:
        r5 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00c1, code lost:
        r3 = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00d3, code lost:
        throw new F0.a(r10.get());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00d5, code lost:
        r2.a((java.util.concurrent.CancellationException) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00d8, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0024, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:4:0x001c, B:13:0x0059] */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:4:0x001c, B:16:0x0060] */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00c1 A[Catch:{ CancellationException -> 0x0070, all -> 0x0024, all -> 0x0096 }] */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00c8 A[ADDED_TO_REGION, Catch:{ CancellationException -> 0x0070, all -> 0x0024, all -> 0x0096 }] */
    /* JADX WARNING: Removed duplicated region for block: B:7:0x0024 A[ExcHandler: all (r0v8 'th' java.lang.Throwable A[CUSTOM_DECLARE]), PHI: r2 
      PHI: (r2v6 m1.S) = (r2v2 m1.S), (r2v2 m1.S), (r2v5 m1.S), (r2v5 m1.S), (r2v5 m1.S), (r2v8 m1.S), (r2v8 m1.S) binds: [B:21:0x006a, B:22:?, B:13:0x0059, B:14:?, B:16:0x0060, B:4:0x001c, B:5:?] A[DONT_GENERATE, DONT_INLINE], Splitter:B:4:0x001c] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object m(java.lang.Object r18) {
        /*
            r17 = this;
            r1 = r17
            X0.a r0 = X0.a.f1858c
            int r2 = r1.f253o
            r3 = 0
            r4 = 0
            r5 = -256(0xffffffffffffff00, float:NaN)
            t0.w r6 = r1.f255q
            r7 = 1
            java.lang.String r8 = "Delegated worker "
            if (r2 == 0) goto L_0x0032
            if (r2 != r7) goto L_0x002a
            m1.S r2 = r1.f252j
            com.google.common.util.concurrent.ListenableFuture r9 = r1.f251i
            java.lang.Object r0 = r1.f254p
            r10 = r0
            java.util.concurrent.atomic.AtomicInteger r10 = (java.util.concurrent.atomic.AtomicInteger) r10
            K1.C0512d.G(r18)     // Catch:{ CancellationException -> 0x0026, all -> 0x0024 }
            r5 = r7
            r7 = r9
            r9 = r18
            goto L_0x006a
        L_0x0024:
            r0 = move-exception
            goto L_0x0077
        L_0x0026:
            r0 = move-exception
            r5 = r7
            goto L_0x009b
        L_0x002a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L_0x0032:
            K1.C0512d.G(r18)
            java.lang.Object r2 = r1.f254p
            m1.t r2 = (m1.C0539t) r2
            java.util.concurrent.atomic.AtomicInteger r15 = new java.util.concurrent.atomic.AtomicInteger
            r15.<init>(r5)
            r.l r14 = r6.b()
            F0.d r13 = new F0.d
            r16 = 0
            f.O r10 = r1.f256r
            C0.o r11 = r1.f257s
            r9 = r13
            r12 = r15
            r5 = r13
            r13 = r14
            r7 = r14
            r14 = r16
            r9.<init>(r10, r11, r12, r13, r14)
            r9 = 3
            m1.g0 r2 = m1.C0541v.m(r2, r4, r3, r5, r9)
            r1.f254p = r15     // Catch:{ CancellationException -> 0x0098, all -> 0x0024 }
            r1.f251i = r7     // Catch:{ CancellationException -> 0x0098, all -> 0x0024 }
            r1.f252j = r2     // Catch:{ CancellationException -> 0x0098, all -> 0x0024 }
            r5 = 1
            r1.f253o = r5     // Catch:{ CancellationException -> 0x0073, all -> 0x0024 }
            java.lang.Object r9 = a.C0073a.b(r7, r1)     // Catch:{ CancellationException -> 0x0073, all -> 0x0024 }
            if (r9 != r0) goto L_0x0069
            return r0
        L_0x0069:
            r10 = r15
        L_0x006a:
            t0.v r9 = (t0.v) r9     // Catch:{ CancellationException -> 0x0070, all -> 0x0024 }
            r2.a(r4)
            return r9
        L_0x0070:
            r0 = move-exception
            r9 = r7
            goto L_0x009b
        L_0x0073:
            r0 = move-exception
        L_0x0074:
            r9 = r7
            r10 = r15
            goto L_0x009b
        L_0x0077:
            java.lang.String r3 = F0.m.f275a     // Catch:{ all -> 0x0096 }
            t0.x r5 = t0.x.e()     // Catch:{ all -> 0x0096 }
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ all -> 0x0096 }
            r7.<init>(r8)     // Catch:{ all -> 0x0096 }
            java.lang.Class r6 = r6.getClass()     // Catch:{ all -> 0x0096 }
            r7.append(r6)     // Catch:{ all -> 0x0096 }
            java.lang.String r6 = " threw exception in startWork."
            r7.append(r6)     // Catch:{ all -> 0x0096 }
            java.lang.String r6 = r7.toString()     // Catch:{ all -> 0x0096 }
            r5.b(r3, r6, r0)     // Catch:{ all -> 0x0096 }
            throw r0     // Catch:{ all -> 0x0096 }
        L_0x0096:
            r0 = move-exception
            goto L_0x00d5
        L_0x0098:
            r0 = move-exception
            r5 = 1
            goto L_0x0074
        L_0x009b:
            java.lang.String r7 = F0.m.f275a     // Catch:{ all -> 0x0096 }
            t0.x r11 = t0.x.e()     // Catch:{ all -> 0x0096 }
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch:{ all -> 0x0096 }
            r12.<init>(r8)     // Catch:{ all -> 0x0096 }
            java.lang.Class r6 = r6.getClass()     // Catch:{ all -> 0x0096 }
            r12.append(r6)     // Catch:{ all -> 0x0096 }
            java.lang.String r6 = " was cancelled"
            r12.append(r6)     // Catch:{ all -> 0x0096 }
            java.lang.String r6 = r12.toString()     // Catch:{ all -> 0x0096 }
            r11.b(r7, r6, r0)     // Catch:{ all -> 0x0096 }
            int r6 = r10.get()     // Catch:{ all -> 0x0096 }
            r7 = -256(0xffffffffffffff00, float:NaN)
            if (r6 == r7) goto L_0x00c2
            r3 = r5
        L_0x00c2:
            boolean r5 = r9.isCancelled()     // Catch:{ all -> 0x0096 }
            if (r5 == 0) goto L_0x00d4
            if (r3 == 0) goto L_0x00d4
            F0.a r0 = new F0.a     // Catch:{ all -> 0x0096 }
            int r3 = r10.get()     // Catch:{ all -> 0x0096 }
            r0.<init>(r3)     // Catch:{ all -> 0x0096 }
            throw r0     // Catch:{ all -> 0x0096 }
        L_0x00d4:
            throw r0     // Catch:{ all -> 0x0096 }
        L_0x00d5:
            r2.a(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: F0.e.m(java.lang.Object):java.lang.Object");
    }
}
