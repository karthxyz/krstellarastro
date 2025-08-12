package p1;

public final class o implements h {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f6561c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f6562d;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Object f6563f;

    public /* synthetic */ o(int i2, Object obj, Object obj2) {
        this.f6561c = i2;
        this.f6562d = obj;
        this.f6563f = obj2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0037  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x004f  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x009b  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00ad  */
    /* JADX WARNING: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object b(java.lang.Object r6, W0.d r7) {
        /*
            r5 = this;
            int r0 = r5.f6561c
            switch(r0) {
                case 0: goto L_0x007a;
                case 1: goto L_0x0015;
                default: goto L_0x0005;
            }
        L_0x0005:
            y0.c r6 = (y0.C0476c) r6
            java.lang.Object r7 = r5.f6562d
            y0.i r7 = (y0.i) r7
            java.lang.Object r0 = r5.f6563f
            C0.o r0 = (C0.o) r0
            r7.c(r0, r6)
            T0.i r6 = T0.i.f1776a
            return r6
        L_0x0015:
            boolean r0 = r7 instanceof p1.s
            if (r0 == 0) goto L_0x0028
            r0 = r7
            p1.s r0 = (p1.s) r0
            int r1 = r0.f6576i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0028
            int r1 = r1 - r2
            r0.f6576i = r1
            goto L_0x002d
        L_0x0028:
            p1.s r0 = new p1.s
            r0.<init>(r5, r7)
        L_0x002d:
            java.lang.Object r7 = r0.g
            X0.a r1 = X0.a.f1858c
            int r2 = r0.f6576i
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x004f
            if (r2 == r4) goto L_0x0047
            if (r2 != r3) goto L_0x003f
            K1.C0512d.G(r7)
            goto L_0x0077
        L_0x003f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0047:
            p1.h r6 = r0.f6579p
            java.lang.Object r2 = r0.f6578o
            K1.C0512d.G(r7)
            goto L_0x0069
        L_0x004f:
            K1.C0512d.G(r7)
            r0.f6578o = r6
            java.lang.Object r7 = r5.f6562d
            p1.h r7 = (p1.h) r7
            r0.f6579p = r7
            r0.f6576i = r4
            java.lang.Object r2 = r5.f6563f
            e1.p r2 = (e1.p) r2
            java.lang.Object r2 = r2.e(r6, r0)
            if (r2 != r1) goto L_0x0067
            goto L_0x0079
        L_0x0067:
            r2 = r6
            r6 = r7
        L_0x0069:
            r7 = 0
            r0.f6578o = r7
            r0.f6579p = r7
            r0.f6576i = r3
            java.lang.Object r6 = r6.b(r2, r0)
            if (r6 != r1) goto L_0x0077
            goto L_0x0079
        L_0x0077:
            T0.i r1 = T0.i.f1776a
        L_0x0079:
            return r1
        L_0x007a:
            boolean r0 = r7 instanceof p1.n
            if (r0 == 0) goto L_0x008d
            r0 = r7
            p1.n r0 = (p1.n) r0
            int r1 = r0.f6560o
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x008d
            int r1 = r1 - r2
            r0.f6560o = r1
            goto L_0x0092
        L_0x008d:
            p1.n r0 = new p1.n
            r0.<init>(r5, r7)
        L_0x0092:
            java.lang.Object r7 = r0.f6558i
            X0.a r1 = X0.a.f1858c
            int r2 = r0.f6560o
            r3 = 1
            if (r2 == 0) goto L_0x00ad
            if (r2 != r3) goto L_0x00a5
            p1.o r6 = r0.g
            K1.C0512d.G(r7)     // Catch:{ all -> 0x00a3 }
            goto L_0x00bf
        L_0x00a3:
            r7 = move-exception
            goto L_0x00c8
        L_0x00a5:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x00ad:
            K1.C0512d.G(r7)
            java.lang.Object r7 = r5.f6562d     // Catch:{ all -> 0x00c5 }
            p1.h r7 = (p1.h) r7     // Catch:{ all -> 0x00c5 }
            r0.g = r5     // Catch:{ all -> 0x00c2 }
            r0.f6560o = r3     // Catch:{ all -> 0x00c2 }
            java.lang.Object r6 = r7.b(r6, r0)     // Catch:{ all -> 0x00c2 }
            if (r6 != r1) goto L_0x00bf
            goto L_0x00c1
        L_0x00bf:
            T0.i r1 = T0.i.f1776a
        L_0x00c1:
            return r1
        L_0x00c2:
            r7 = move-exception
        L_0x00c3:
            r6 = r5
            goto L_0x00c8
        L_0x00c5:
            r6 = move-exception
            r7 = r6
            goto L_0x00c3
        L_0x00c8:
            java.lang.Object r6 = r6.f6563f
            f1.k r6 = (f1.k) r6
            r6.f4914c = r7
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p1.o.b(java.lang.Object, W0.d):java.lang.Object");
    }
}
