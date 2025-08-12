package q1;

import T0.i;
import W0.d;
import Y0.h;
import e1.a;
import e1.p;
import e1.q;
import m1.C0539t;
import o1.C0553h;
import p1.g;

public final class j extends h implements p {

    /* renamed from: i  reason: collision with root package name */
    public C0553h f6604i;

    /* renamed from: j  reason: collision with root package name */
    public byte[] f6605j;

    /* renamed from: o  reason: collision with root package name */
    public int f6606o;

    /* renamed from: p  reason: collision with root package name */
    public int f6607p;

    /* renamed from: q  reason: collision with root package name */
    public int f6608q;

    /* renamed from: r  reason: collision with root package name */
    public /* synthetic */ Object f6609r;

    /* renamed from: s  reason: collision with root package name */
    public final /* synthetic */ g[] f6610s;

    /* renamed from: t  reason: collision with root package name */
    public final /* synthetic */ a f6611t;

    /* renamed from: u  reason: collision with root package name */
    public final /* synthetic */ q f6612u;

    /* renamed from: v  reason: collision with root package name */
    public final /* synthetic */ p1.h f6613v;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public j(g[] gVarArr, a aVar, q qVar, p1.h hVar, d dVar) {
        super(2, dVar);
        this.f6610s = gVarArr;
        this.f6611t = aVar;
        this.f6612u = qVar;
        this.f6613v = hVar;
    }

    public final Object e(Object obj, Object obj2) {
        return ((j) k((d) obj2, (C0539t) obj)).m(i.f1776a);
    }

    public final d k(d dVar, Object obj) {
        j jVar = new j(this.f6610s, this.f6611t, this.f6612u, this.f6613v, dVar);
        jVar.f6609r = obj;
        return jVar;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v6, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v10, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v11, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v12, resolved type: byte} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x00be  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00c4 A[LOOP:1: B:26:0x00c4->B:35:0x00e4, LOOP_START, PHI: r10 r14 
      PHI: (r10v2 int) = (r10v1 int), (r10v3 int) binds: [B:24:0x00c1, B:35:0x00e4] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r14v3 U0.q) = (r14v2 U0.q), (r14v11 U0.q) binds: [B:24:0x00c1, B:35:0x00e4] A[DONT_GENERATE, DONT_INLINE]] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object m(java.lang.Object r22) {
        /*
            r21 = this;
            r0 = r21
            X0.a r1 = X0.a.f1858c
            int r2 = r0.f6608q
            J0.a r3 = q1.o.f6619b
            T0.i r4 = T0.i.f1776a
            r5 = 1
            r6 = 3
            r7 = 0
            r8 = 0
            r9 = 2
            if (r2 == 0) goto L_0x0065
            if (r2 == r5) goto L_0x004c
            if (r2 == r9) goto L_0x0035
            if (r2 != r6) goto L_0x002d
            int r2 = r0.f6607p
            int r10 = r0.f6606o
            byte[] r11 = r0.f6605j
            o1.h r12 = r0.f6604i
            java.lang.Object r13 = r0.f6609r
            java.lang.Object[] r13 = (java.lang.Object[]) r13
            K1.C0512d.G(r22)
            r16 = r9
            r9 = r2
            r2 = r11
            r11 = r13
            goto L_0x0124
        L_0x002d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x0035:
            int r2 = r0.f6607p
            int r10 = r0.f6606o
            byte[] r11 = r0.f6605j
            o1.h r12 = r0.f6604i
            java.lang.Object r13 = r0.f6609r
            java.lang.Object[] r13 = (java.lang.Object[]) r13
            K1.C0512d.G(r22)
            r20 = r9
            r9 = r2
            r2 = r11
            r11 = r13
            r13 = r20
            goto L_0x00a4
        L_0x004c:
            int r2 = r0.f6607p
            int r10 = r0.f6606o
            byte[] r11 = r0.f6605j
            o1.h r12 = r0.f6604i
            java.lang.Object r13 = r0.f6609r
            java.lang.Object[] r13 = (java.lang.Object[]) r13
            K1.C0512d.G(r22)
            r14 = r22
            o1.k r14 = (o1.C0556k) r14
            java.lang.Object r14 = r14.f6501a
            r9 = r2
            r2 = r11
            r11 = r13
            goto L_0x00b9
        L_0x0065:
            K1.C0512d.G(r22)
            java.lang.Object r2 = r0.f6609r
            m1.t r2 = (m1.C0539t) r2
            p1.g[] r10 = r0.f6610s
            int r10 = r10.length
            if (r10 != 0) goto L_0x0072
            return r4
        L_0x0072:
            java.lang.Object[] r11 = new java.lang.Object[r10]
            java.util.Arrays.fill(r11, r8, r10, r3)
            r12 = 6
            o1.d r12 = K1.C0512d.b(r10, r8, r12)
            java.util.concurrent.atomic.AtomicInteger r15 = new java.util.concurrent.atomic.AtomicInteger
            r15.<init>(r10)
            r14 = r8
        L_0x0082:
            if (r14 >= r10) goto L_0x00a1
            q1.i r13 = new q1.i
            p1.g[] r9 = r0.f6610s
            r18 = 0
            r22 = r13
            r19 = r14
            r14 = r9
            r9 = r15
            r15 = r19
            r16 = r9
            r17 = r12
            r13.<init>(r14, r15, r16, r17, r18)
            m1.C0541v.m(r2, r7, r8, r13, r6)
            int r14 = r19 + 1
            r15 = r9
            r9 = 2
            goto L_0x0082
        L_0x00a1:
            byte[] r2 = new byte[r10]
            r9 = r8
        L_0x00a4:
            int r9 = r9 + r5
            byte r9 = (byte) r9
            r0.f6609r = r11
            r0.f6604i = r12
            r0.f6605j = r2
            r0.f6606o = r10
            r0.f6607p = r9
            r0.f6608q = r5
            java.lang.Object r14 = r12.k(r0)
            if (r14 != r1) goto L_0x00b9
            return r1
        L_0x00b9:
            boolean r13 = r14 instanceof o1.C0555j
            if (r13 != 0) goto L_0x00be
            goto L_0x00bf
        L_0x00be:
            r14 = r7
        L_0x00bf:
            U0.q r14 = (U0.q) r14
            if (r14 != 0) goto L_0x00c4
            return r4
        L_0x00c4:
            int r13 = r14.f1790a
            r15 = r11[r13]
            java.lang.Object r14 = r14.f1791b
            r11[r13] = r14
            if (r15 != r3) goto L_0x00d0
            int r10 = r10 + -1
        L_0x00d0:
            byte r14 = r2[r13]
            if (r14 == r9) goto L_0x00e6
            byte r14 = (byte) r9
            r2[r13] = r14
            java.lang.Object r13 = r12.m()
            boolean r14 = r13 instanceof o1.C0555j
            if (r14 != 0) goto L_0x00e0
            goto L_0x00e1
        L_0x00e0:
            r13 = r7
        L_0x00e1:
            r14 = r13
            U0.q r14 = (U0.q) r14
            if (r14 != 0) goto L_0x00c4
        L_0x00e6:
            if (r10 != 0) goto L_0x00a4
            e1.a r13 = r0.f6611t
            java.lang.Object r13 = r13.a()
            java.lang.Object[] r13 = (java.lang.Object[]) r13
            p1.h r14 = r0.f6613v
            e1.q r15 = r0.f6612u
            if (r13 != 0) goto L_0x010a
            r0.f6609r = r11
            r0.f6604i = r12
            r0.f6605j = r2
            r0.f6606o = r10
            r0.f6607p = r9
            r13 = 2
            r0.f6608q = r13
            java.lang.Object r14 = r15.j(r14, r11, r0)
            if (r14 != r1) goto L_0x00a4
            return r1
        L_0x010a:
            r16 = 2
            r5 = 14
            U0.e.I(r11, r8, r13, r8, r5)
            r0.f6609r = r11
            r0.f6604i = r12
            r0.f6605j = r2
            r0.f6606o = r10
            r0.f6607p = r9
            r0.f6608q = r6
            java.lang.Object r5 = r15.j(r14, r13, r0)
            if (r5 != r1) goto L_0x0124
            return r1
        L_0x0124:
            r5 = 1
            goto L_0x00a4
        */
        throw new UnsupportedOperationException("Method not decompiled: q1.j.m(java.lang.Object):java.lang.Object");
    }
}
