package Y1;

import W1.a;
import W1.c;
import W1.f;
import a2.b;
import com.google.common.base.Ascii;
import java.io.EOFException;

public final class o extends C0518c {

    /* renamed from: A  reason: collision with root package name */
    public static final byte[] f6165A = f.a("Content-Length: 0\r\n");

    /* renamed from: B  reason: collision with root package name */
    public static final byte[] f6166B = f.a("Connection: keep-alive\r\n");

    /* renamed from: C  reason: collision with root package name */
    public static final byte[] f6167C = f.a("Connection: close\r\n");

    /* renamed from: D  reason: collision with root package name */
    public static final byte[] f6168D = f.a("Connection: ");

    /* renamed from: E  reason: collision with root package name */
    public static final byte[] f6169E = f.a("\r\n");
    public static final byte[] F = f.a("Transfer-Encoding: chunked\r\n");

    /* renamed from: G  reason: collision with root package name */
    public static byte[] f6170G = f.a("Server: Jetty(6.0.x)\r\n");

    /* renamed from: H  reason: collision with root package name */
    public static final int f6171H = 12;

    /* renamed from: z  reason: collision with root package name */
    public static final byte[] f6172z = {48, Ascii.CR, 10, Ascii.CR, 10};

    /* renamed from: v  reason: collision with root package name */
    public boolean f6173v;

    /* renamed from: w  reason: collision with root package name */
    public boolean f6174w;

    /* renamed from: x  reason: collision with root package name */
    public boolean f6175x;

    /* renamed from: y  reason: collision with root package name */
    public boolean f6176y;

    public final void a() {
        int i2 = this.f6099a;
        if (i2 != 4) {
            if (i2 != 0) {
                long j2 = this.f6104f;
                if (j2 >= 0 && j2 != this.f6103e && !this.f6105h) {
                    if (b.e()) {
                        StringBuffer stringBuffer = new StringBuffer("ContentLength written==");
                        stringBuffer.append(this.f6103e);
                        stringBuffer.append(" != contentLength==");
                        stringBuffer.append(this.f6104f);
                        b.b(stringBuffer.toString());
                    }
                    this.f6107j = true;
                }
                if (this.f6099a < 3) {
                    this.f6099a = 3;
                    if (this.f6104f == -2) {
                        this.f6175x = true;
                    }
                }
                k();
                return;
            }
            throw new IllegalStateException("State==HEADER");
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0029, code lost:
        if (r4.f6112p.i() == 0) goto L_0x0058;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0036, code lost:
        if (((W1.a) r0).s() > 0) goto L_0x0058;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean c() {
        /*
            r4 = this;
            W1.c r0 = r4.f6112p
            if (r0 == 0) goto L_0x002c
            int r0 = r0.i()
            if (r0 != 0) goto L_0x002c
            W1.c r0 = r4.f6112p
            W1.a r0 = (W1.a) r0
            int r0 = r0.s()
            if (r0 != 0) goto L_0x0023
            W1.c r0 = r4.f6112p
            W1.a r0 = (W1.a) r0
            boolean r0 = r0.r()
            if (r0 != 0) goto L_0x0023
            W1.c r0 = r4.f6112p
            r0.g()
        L_0x0023:
            W1.c r0 = r4.f6112p
            int r0 = r0.i()
            if (r0 != 0) goto L_0x0039
            goto L_0x0058
        L_0x002c:
            W1.c r0 = r4.f6113q
            if (r0 == 0) goto L_0x0039
            W1.a r0 = (W1.a) r0
            int r0 = r0.s()
            if (r0 <= 0) goto L_0x0039
            goto L_0x0058
        L_0x0039:
            boolean r0 = r4.f6176y
            if (r0 != 0) goto L_0x0058
            boolean r0 = r4.f6173v
            if (r0 != 0) goto L_0x0058
            long r0 = r4.f6104f
            r2 = -2
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L_0x0056
            W1.c r0 = r4.f6112p
            if (r0 == 0) goto L_0x0056
            int r0 = r0.i()
            int r1 = f6171H
            if (r0 >= r1) goto L_0x0056
            goto L_0x0058
        L_0x0056:
            r0 = 0
            goto L_0x0059
        L_0x0058:
            r0 = 1
        L_0x0059:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Y1.o.c():boolean");
    }

    public final void i(a aVar, boolean z2) {
        if (this.f6106i) {
            throw new IllegalStateException("NO CONTENT");
        } else if (this.g || this.f6099a == 4) {
            b.a(aVar, "Ignoring extra content {}");
            aVar.clear();
        } else {
            this.g = z2;
            c cVar = this.f6113q;
            Z1.a aVar2 = this.f6109l;
            if ((cVar != null && ((a) cVar).s() > 0) || this.f6176y) {
                if (aVar2.d()) {
                    k();
                    c cVar2 = this.f6113q;
                    if ((cVar2 != null && ((a) cVar2).s() > 0) || this.f6176y) {
                        throw new IllegalStateException("FULL");
                    }
                } else {
                    throw new EOFException();
                }
            }
            this.f6113q = aVar;
            this.f6103e += (long) aVar.s();
            if (this.f6105h) {
                aVar.clear();
            } else if (aVar2 == null || this.f6112p != null || aVar.s() <= 0 || !this.g) {
                if (this.f6112p == null) {
                    this.f6112p = this.f6108k.k(this.n);
                }
                ((a) this.f6113q).z(((a) this.f6112p).u(this.f6113q));
                if (((a) this.f6113q).s() != 0) {
                    return;
                }
            } else {
                this.f6173v = true;
                return;
            }
            this.f6113q = null;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r22v1, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v2, resolved type: Y1.m} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:143:0x02b5  */
    /* JADX WARNING: Removed duplicated region for block: B:146:0x02c8  */
    /* JADX WARNING: Removed duplicated region for block: B:157:0x02eb  */
    /* JADX WARNING: Removed duplicated region for block: B:180:0x034b  */
    /* JADX WARNING: Removed duplicated region for block: B:191:0x0383  */
    /* JADX WARNING: Removed duplicated region for block: B:192:0x0387  */
    /* JADX WARNING: Removed duplicated region for block: B:203:0x03cf  */
    /* JADX WARNING: Removed duplicated region for block: B:206:0x03fe  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x0142  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x014a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void j(Y1.n r25, boolean r26) {
        /*
            r24 = this;
            r0 = r24
            r1 = r25
            int r2 = r0.f6099a
            if (r2 == 0) goto L_0x0009
            return
        L_0x0009:
            int r2 = r0.f6100b
            if (r2 == 0) goto L_0x0439
            boolean r2 = r0.g
            if (r2 == 0) goto L_0x001c
            if (r26 == 0) goto L_0x0014
            goto L_0x001c
        L_0x0014:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "last?"
            r1.<init>(r2)
            throw r1
        L_0x001c:
            r2 = r2 | r26
            r0.g = r2
            W1.c r2 = r0.f6111o
            if (r2 != 0) goto L_0x002e
            int r2 = r0.f6110m
            Z1.b r3 = r0.f6108k
            W1.c r2 = r3.k(r2)
            r0.f6111o = r2
        L_0x002e:
            int r2 = r0.f6101c
            r3 = -1
            r5 = 1
            r6 = 9
            r7 = 2
            if (r2 != r6) goto L_0x003f
            r0.f6107j = r5
            r0.f6104f = r3
            r0.f6099a = r7
            return
        L_0x003f:
            r6 = 10
            if (r2 != r6) goto L_0x0045
            r0.f6107j = r5
        L_0x0045:
            int r2 = r0.f6100b
            W1.c[] r8 = Y1.u.f6209b
            int r9 = r8.length
            r10 = 0
            if (r2 < r9) goto L_0x004f
            r8 = r10
            goto L_0x0051
        L_0x004f:
            r8 = r8[r2]
        L_0x0051:
            byte[] r9 = Y1.v.f6210a
            r11 = 0
            r12 = 32
            r13 = 5
            r14 = 100
            r15 = 48
            if (r8 != 0) goto L_0x00e5
            W1.c r8 = r0.f6102d
            if (r8 != 0) goto L_0x0070
            r8 = 505(0x1f9, float:7.08E-43)
            if (r2 >= r8) goto L_0x006a
            W1.c[] r8 = Y1.C0518c.f6097t
            r2 = r8[r2]
            goto L_0x006b
        L_0x006a:
            r2 = r10
        L_0x006b:
            if (r2 != 0) goto L_0x006e
            r2 = r10
        L_0x006e:
            r0.f6102d = r2
        L_0x0070:
            W1.c r2 = r0.f6111o
            W1.d r8 = Y1.x.f6224b
            W1.a r2 = (W1.a) r2
            r2.u(r8)
            W1.c r2 = r0.f6111o
            W1.a r2 = (W1.a) r2
            r2.w(r12)
            W1.c r2 = r0.f6111o
            int r8 = r0.f6100b
            int r8 = r8 / r14
            int r8 = r8 + r15
            byte r8 = (byte) r8
            W1.a r2 = (W1.a) r2
            r2.w(r8)
            W1.c r2 = r0.f6111o
            int r8 = r0.f6100b
            int r8 = r8 % r14
            int r8 = r8 / r6
            int r8 = r8 + r15
            byte r8 = (byte) r8
            W1.a r2 = (W1.a) r2
            r2.w(r8)
            W1.c r2 = r0.f6111o
            int r8 = r0.f6100b
            int r8 = r8 % r6
            int r8 = r8 + r15
            byte r8 = (byte) r8
            W1.a r2 = (W1.a) r2
            r2.w(r8)
            W1.c r2 = r0.f6111o
            W1.a r2 = (W1.a) r2
            r2.w(r12)
            W1.c r2 = r0.f6102d
            if (r2 != 0) goto L_0x00d6
            W1.c r2 = r0.f6111o
            int r8 = r0.f6100b
            int r8 = r8 / r14
            int r8 = r8 + r15
            byte r8 = (byte) r8
            W1.a r2 = (W1.a) r2
            r2.w(r8)
            W1.c r2 = r0.f6111o
            int r8 = r0.f6100b
            int r8 = r8 % r14
            int r8 = r8 / r6
            int r8 = r8 + r15
            byte r8 = (byte) r8
            W1.a r2 = (W1.a) r2
            r2.w(r8)
            W1.c r2 = r0.f6111o
            int r8 = r0.f6100b
            int r8 = r8 % r6
            int r8 = r8 + r15
            byte r8 = (byte) r8
            W1.a r2 = (W1.a) r2
            r2.w(r8)
            goto L_0x00dd
        L_0x00d6:
            W1.c r8 = r0.f6111o
            W1.a r8 = (W1.a) r8
            r8.u(r2)
        L_0x00dd:
            W1.c r2 = r0.f6111o
            W1.a r2 = (W1.a) r2
            r2.v(r9)
            goto L_0x0115
        L_0x00e5:
            W1.c r2 = r0.f6102d
            if (r2 != 0) goto L_0x00f1
            W1.c r2 = r0.f6111o
            W1.a r2 = (W1.a) r2
            r2.u(r8)
            goto L_0x0115
        L_0x00f1:
            W1.c r2 = r0.f6111o
            byte[] r8 = r8.p()
            W1.d r16 = Y1.x.f6224b
            int r16 = r16.s()
            int r12 = r16 + 5
            W1.a r2 = (W1.a) r2
            int r6 = r2.g
            int r8 = r2.d(r6, r11, r8, r12)
            int r8 = r8 + r6
            r2.y(r8)
            W1.c r2 = r0.f6111o
            W1.c r6 = r0.f6102d
            W1.a r2 = (W1.a) r2
            r2.u(r6)
            goto L_0x00dd
        L_0x0115:
            int r2 = r0.f6100b
            r6 = 200(0xc8, float:2.8E-43)
            if (r2 >= r6) goto L_0x0132
            if (r2 < r14) goto L_0x0132
            r0.f6106i = r5
            r0.f6113q = r10
            W1.c r1 = r0.f6112p
            if (r1 == 0) goto L_0x0128
            r1.clear()
        L_0x0128:
            W1.c r1 = r0.f6111o
            W1.a r1 = (W1.a) r1
            r1.v(r9)
            r0.f6099a = r7
            return
        L_0x0132:
            r8 = 304(0x130, float:4.26E-43)
            r12 = 204(0xcc, float:2.86E-43)
            if (r2 == r12) goto L_0x013a
            if (r2 != r8) goto L_0x0145
        L_0x013a:
            r0.f6106i = r5
            r0.f6113q = r10
            W1.c r2 = r0.f6112p
            if (r2 == 0) goto L_0x0145
            r2.clear()
        L_0x0145:
            r2 = -1
            r10 = 11
            if (r1 == 0) goto L_0x02b5
            int r7 = r1.f6163b
            Y1.l r8 = new Y1.l
            r8.<init>(r1, r7)
            r18 = r11
            r20 = r18
            r21 = r20
            r1 = 0
            r7 = 0
            r19 = 0
        L_0x015b:
            boolean r22 = r8.hasNext()
            if (r22 == 0) goto L_0x02af
            java.lang.Object r22 = r8.next()
            r12 = r22
            Y1.m r12 = (Y1.m) r12
            r12.getClass()
            Y1.q r6 = Y1.q.f6180f
            W1.a r11 = r12.f6151a
            int r6 = r6.h0(r11)
            if (r6 == r5) goto L_0x01f3
            if (r6 == r13) goto L_0x01ec
            r11 = 12
            if (r6 == r11) goto L_0x01c4
            r11 = 16
            if (r6 == r11) goto L_0x0191
            if (r6 == r15) goto L_0x0183
            goto L_0x01be
        L_0x0183:
            boolean r6 = r0.f6114r
            if (r6 == 0) goto L_0x018e
            W1.c r6 = r0.f6111o
            r12.c(r6)
            r18 = r5
        L_0x018e:
            r6 = 0
            goto L_0x02a3
        L_0x0191:
            W1.d r6 = Y1.y.f6227c
            W1.a r11 = r12.f6152b
            int r15 = r6.s()
            int r14 = r11.s()
            if (r15 <= r14) goto L_0x01a0
            goto L_0x01be
        L_0x01a0:
            int r14 = r11.f6062f
            int r15 = r6.f6062f
        L_0x01a4:
            int r13 = r6.g
            if (r15 >= r13) goto L_0x01ba
            byte[] r13 = r6.f6074t
            byte r13 = r13[r15]
            int r23 = r14 + 1
            byte r14 = r11.l(r14)
            if (r13 == r14) goto L_0x01b5
            goto L_0x01be
        L_0x01b5:
            int r15 = r15 + 1
            r14 = r23
            goto L_0x01a4
        L_0x01ba:
            r13 = -4
            r0.f6104f = r13
        L_0x01be:
            W1.c r6 = r0.f6111o
            r12.c(r6)
            goto L_0x018e
        L_0x01c4:
            long r13 = r12.f6154d
            int r1 = (r13 > r3 ? 1 : (r13 == r3 ? 0 : -1))
            if (r1 != 0) goto L_0x01d2
            W1.a r1 = r12.f6152b
            long r13 = W1.f.e(r1)
            r12.f6154d = r13
        L_0x01d2:
            long r13 = r12.f6154d
            r0.f6104f = r13
            long r3 = r0.f6103e
            int r1 = (r13 > r3 ? 1 : (r13 == r3 ? 0 : -1))
            if (r1 < 0) goto L_0x01e5
            boolean r3 = r0.g
            if (r3 == 0) goto L_0x01e3
            if (r1 == 0) goto L_0x01e3
            goto L_0x01e5
        L_0x01e3:
            r1 = r12
            goto L_0x01e6
        L_0x01e5:
            r1 = 0
        L_0x01e6:
            W1.c r3 = r0.f6111o
            r12.c(r3)
            goto L_0x018e
        L_0x01ec:
            int r3 = r0.f6101c
            if (r3 != r10) goto L_0x018e
            r19 = r12
            goto L_0x018e
        L_0x01f3:
            Y1.p r3 = Y1.p.f6177f
            W1.a r4 = r12.f6152b
            int r3 = r3.h0(r4)
            r13 = -3
            if (r3 == r2) goto L_0x0237
            if (r3 == r5) goto L_0x0227
            r4 = 5
            if (r3 == r4) goto L_0x021a
            if (r7 != 0) goto L_0x020c
            java.lang.StringBuffer r7 = new java.lang.StringBuffer
            r7.<init>()
            goto L_0x0211
        L_0x020c:
            r3 = 44
            r7.append(r3)
        L_0x0211:
            java.lang.String r3 = r12.b()
            r7.append(r3)
            goto L_0x018e
        L_0x021a:
            int r3 = r0.f6101c
            r4 = 10
            if (r3 != r4) goto L_0x018e
            r3 = 0
            r0.f6107j = r3
            r20 = r5
            goto L_0x018e
        L_0x0227:
            r0.f6107j = r5
            long r3 = r0.f6104f
            int r3 = (r3 > r13 ? 1 : (r3 == r13 ? 0 : -1))
            if (r3 != 0) goto L_0x0233
            r3 = -1
            r0.f6104f = r3
        L_0x0233:
            r21 = r5
            goto L_0x018e
        L_0x0237:
            c2.k r3 = new c2.k
            java.lang.String r4 = r12.b()
            java.lang.String r6 = ","
            r11 = 0
            r3.<init>(r4, r6, r11)
        L_0x0243:
            boolean r4 = r3.hasMoreTokens()
            if (r4 == 0) goto L_0x018e
            java.lang.String r4 = r3.nextToken()
            java.lang.String r4 = r4.trim()
            Y1.p r6 = Y1.p.f6177f
            W1.d r6 = r6.J(r4)
            if (r6 == 0) goto L_0x0291
            int r6 = r6.f6069u
            if (r6 == r5) goto L_0x027e
            r11 = 5
            if (r6 == r11) goto L_0x0272
            if (r7 != 0) goto L_0x0268
            java.lang.StringBuffer r7 = new java.lang.StringBuffer
            r7.<init>()
            goto L_0x026d
        L_0x0268:
            r6 = 44
            r7.append(r6)
        L_0x026d:
            r7.append(r4)
        L_0x0270:
            r6 = 0
            goto L_0x0243
        L_0x0272:
            int r4 = r0.f6101c
            r6 = 10
            if (r4 != r6) goto L_0x0270
            r6 = 0
            r0.f6107j = r6
            r20 = r5
            goto L_0x0243
        L_0x027e:
            r6 = 0
            r11 = 5
            r0.f6107j = r5
            long r11 = r0.f6104f
            int r4 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r4 != 0) goto L_0x028c
            r11 = -1
            r0.f6104f = r11
        L_0x028c:
            r21 = r5
            r20 = r6
            goto L_0x0243
        L_0x0291:
            r6 = 0
            if (r7 != 0) goto L_0x029a
            java.lang.StringBuffer r7 = new java.lang.StringBuffer
            r7.<init>()
            goto L_0x029f
        L_0x029a:
            r11 = 44
            r7.append(r11)
        L_0x029f:
            r7.append(r4)
            goto L_0x0243
        L_0x02a3:
            r11 = r6
            r3 = -1
            r6 = 200(0xc8, float:2.8E-43)
            r12 = 204(0xcc, float:2.86E-43)
            r13 = 5
            r15 = 48
            goto L_0x015b
        L_0x02af:
            r6 = r11
            r17 = r7
            r3 = r19
            goto L_0x02c0
        L_0x02b5:
            r6 = r11
            r18 = r6
            r20 = r18
            r21 = r20
            r1 = 0
            r3 = 0
            r17 = 0
        L_0x02c0:
            long r7 = r0.f6104f
            int r4 = (int) r7
            r7 = -3
            r11 = -2
            if (r4 == r7) goto L_0x02eb
            if (r4 == r2) goto L_0x02e8
            if (r4 == 0) goto L_0x02ce
            goto L_0x0345
        L_0x02ce:
            if (r1 != 0) goto L_0x0345
            int r1 = r0.f6100b
            r2 = 200(0xc8, float:2.8E-43)
            if (r1 < r2) goto L_0x0345
            r2 = 204(0xcc, float:2.86E-43)
            if (r1 == r2) goto L_0x0345
            r2 = 304(0x130, float:4.26E-43)
            if (r1 == r2) goto L_0x0345
            W1.c r1 = r0.f6111o
            byte[] r2 = f6165A
            W1.a r1 = (W1.a) r1
            r1.v(r2)
            goto L_0x0345
        L_0x02e8:
            r0.f6107j = r5
            goto L_0x0345
        L_0x02eb:
            long r7 = r0.f6103e
            r13 = 0
            int r2 = (r7 > r13 ? 1 : (r7 == r13 ? 0 : -1))
            if (r2 != 0) goto L_0x0304
            int r2 = r0.f6100b
            r4 = 200(0xc8, float:2.8E-43)
            if (r2 < r4) goto L_0x0301
            r4 = 204(0xcc, float:2.86E-43)
            if (r2 == r4) goto L_0x0301
            r4 = 304(0x130, float:4.26E-43)
            if (r2 != r4) goto L_0x0304
        L_0x0301:
            r0.f6104f = r13
            goto L_0x0345
        L_0x0304:
            boolean r2 = r0.g
            if (r2 == 0) goto L_0x0336
            r0.f6104f = r7
            if (r1 != 0) goto L_0x0345
            W1.c r1 = r0.f6111o
            W1.d r2 = Y1.q.f6181h
            W1.a r1 = (W1.a) r1
            r1.u(r2)
            W1.c r1 = r0.f6111o
            r2 = 58
            W1.a r1 = (W1.a) r1
            r1.w(r2)
            W1.c r1 = r0.f6111o
            W1.a r1 = (W1.a) r1
            r2 = 32
            r1.w(r2)
            W1.c r1 = r0.f6111o
            long r7 = r0.f6104f
            W1.f.b(r1, r7)
            W1.c r1 = r0.f6111o
            W1.a r1 = (W1.a) r1
            r1.v(r9)
            goto L_0x0345
        L_0x0336:
            boolean r1 = r0.f6107j
            if (r1 != 0) goto L_0x0341
            int r1 = r0.f6101c
            if (r1 >= r10) goto L_0x033f
            goto L_0x0341
        L_0x033f:
            r1 = r11
            goto L_0x0343
        L_0x0341:
            r1 = -1
        L_0x0343:
            r0.f6104f = r1
        L_0x0345:
            long r1 = r0.f6104f
            int r1 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            if (r1 != 0) goto L_0x037b
            if (r3 == 0) goto L_0x0372
            Y1.p r1 = Y1.p.f6177f
            W1.a r2 = r3.f6152b
            int r1 = r1.h0(r2)
            r2 = 2
            if (r2 == r1) goto L_0x0372
            java.lang.String r1 = r3.b()
            java.lang.String r2 = "chunked"
            boolean r1 = r1.endsWith(r2)
            if (r1 == 0) goto L_0x036a
            W1.c r1 = r0.f6111o
            r3.c(r1)
            goto L_0x037b
        L_0x036a:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "BAD TE"
            r1.<init>(r2)
            throw r1
        L_0x0372:
            W1.c r1 = r0.f6111o
            byte[] r2 = F
            W1.a r1 = (W1.a) r1
            r1.v(r2)
        L_0x037b:
            long r1 = r0.f6104f
            r3 = -1
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L_0x0387
            r0.f6107j = r5
            r11 = r6
            goto L_0x0389
        L_0x0387:
            r11 = r20
        L_0x0389:
            boolean r1 = r0.f6107j
            byte[] r2 = f6169E
            if (r1 == 0) goto L_0x03cd
            if (r21 != 0) goto L_0x0397
            int r1 = r0.f6101c
            r3 = 10
            if (r1 <= r3) goto L_0x03cd
        L_0x0397:
            W1.c r1 = r0.f6111o
            byte[] r3 = f6167C
            W1.a r1 = (W1.a) r1
            r1.v(r3)
            if (r17 == 0) goto L_0x0419
            W1.c r1 = r0.f6111o
            W1.a r1 = (W1.a) r1
            int r3 = r1.g
            r4 = 2
            int r3 = r3 - r4
            r1.y(r3)
            W1.c r1 = r0.f6111o
            W1.a r1 = (W1.a) r1
            r3 = 44
            r1.w(r3)
            W1.c r1 = r0.f6111o
            java.lang.String r3 = r17.toString()
            byte[] r3 = r3.getBytes()
            W1.a r1 = (W1.a) r1
            r1.v(r3)
        L_0x03c5:
            W1.c r1 = r0.f6111o
            W1.a r1 = (W1.a) r1
            r1.v(r2)
            goto L_0x0419
        L_0x03cd:
            if (r11 == 0) goto L_0x03fe
            W1.c r1 = r0.f6111o
            byte[] r3 = f6166B
            W1.a r1 = (W1.a) r1
            r1.v(r3)
            if (r17 == 0) goto L_0x0419
            W1.c r1 = r0.f6111o
            W1.a r1 = (W1.a) r1
            int r3 = r1.g
            r4 = 2
            int r3 = r3 - r4
            r1.y(r3)
            W1.c r1 = r0.f6111o
            W1.a r1 = (W1.a) r1
            r3 = 44
            r1.w(r3)
            W1.c r1 = r0.f6111o
            java.lang.String r3 = r17.toString()
            byte[] r3 = r3.getBytes()
            W1.a r1 = (W1.a) r1
            r1.v(r3)
            goto L_0x03c5
        L_0x03fe:
            if (r17 == 0) goto L_0x0419
            W1.c r1 = r0.f6111o
            byte[] r3 = f6168D
            W1.a r1 = (W1.a) r1
            r1.v(r3)
            W1.c r1 = r0.f6111o
            java.lang.String r3 = r17.toString()
            byte[] r3 = r3.getBytes()
            W1.a r1 = (W1.a) r1
            r1.v(r3)
            goto L_0x03c5
        L_0x0419:
            if (r18 != 0) goto L_0x042e
            int r1 = r0.f6100b
            r2 = 100
            if (r1 <= r2) goto L_0x042e
            boolean r1 = r0.f6114r
            if (r1 == 0) goto L_0x042e
            W1.c r1 = r0.f6111o
            byte[] r2 = f6170G
            W1.a r1 = (W1.a) r1
            r1.v(r2)
        L_0x042e:
            W1.c r1 = r0.f6111o
            W1.a r1 = (W1.a) r1
            r1.v(r9)
            r1 = 2
            r0.f6099a = r1
            return
        L_0x0439:
            Y1.e r1 = new Y1.e
            r1.<init>()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: Y1.o.j(Y1.n, boolean):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:50:0x007d, code lost:
        r3 = r0.c(r3, r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x008a, code lost:
        r3 = r0.b(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x012c, code lost:
        r3 = -1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x012d, code lost:
        if (r3 <= 0) goto L_0x0132;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final long k() {
        /*
            r10 = this;
            int r0 = r10.f6099a     // Catch:{ IOException -> 0x001c }
            if (r0 == 0) goto L_0x0134
            r10.l()     // Catch:{ IOException -> 0x001c }
            Z1.a r0 = r10.f6109l
            r1 = 0
            if (r0 != 0) goto L_0x0039
            boolean r0 = r10.f6174w     // Catch:{ IOException -> 0x001c }
            if (r0 == 0) goto L_0x001f
            W1.c r0 = r10.f6112p     // Catch:{ IOException -> 0x001c }
            if (r0 == 0) goto L_0x001f
            byte[] r2 = Y1.v.f6210a     // Catch:{ IOException -> 0x001c }
            W1.a r0 = (W1.a) r0     // Catch:{ IOException -> 0x001c }
            r0.v(r2)     // Catch:{ IOException -> 0x001c }
            goto L_0x001f
        L_0x001c:
            r0 = move-exception
            goto L_0x013c
        L_0x001f:
            boolean r0 = r10.f6175x     // Catch:{ IOException -> 0x001c }
            if (r0 == 0) goto L_0x0032
            W1.c r0 = r10.f6112p     // Catch:{ IOException -> 0x001c }
            if (r0 == 0) goto L_0x0032
            boolean r2 = r10.f6105h     // Catch:{ IOException -> 0x001c }
            if (r2 != 0) goto L_0x0032
            byte[] r2 = f6172z     // Catch:{ IOException -> 0x001c }
            W1.a r0 = (W1.a) r0     // Catch:{ IOException -> 0x001c }
            r0.v(r2)     // Catch:{ IOException -> 0x001c }
        L_0x0032:
            r10.f6174w = r1     // Catch:{ IOException -> 0x001c }
            r10.f6175x = r1     // Catch:{ IOException -> 0x001c }
            r0 = 0
            return r0
        L_0x0039:
            r2 = r1
        L_0x003a:
            W1.c r3 = r10.f6111o     // Catch:{ IOException -> 0x001c }
            r4 = 4
            if (r3 == 0) goto L_0x0049
            W1.a r3 = (W1.a) r3     // Catch:{ IOException -> 0x001c }
            int r3 = r3.s()     // Catch:{ IOException -> 0x001c }
            if (r3 <= 0) goto L_0x0049
            r3 = r4
            goto L_0x004a
        L_0x0049:
            r3 = r1
        L_0x004a:
            W1.c r5 = r10.f6112p     // Catch:{ IOException -> 0x001c }
            if (r5 == 0) goto L_0x0058
            W1.a r5 = (W1.a) r5     // Catch:{ IOException -> 0x001c }
            int r5 = r5.s()     // Catch:{ IOException -> 0x001c }
            if (r5 <= 0) goto L_0x0058
            r5 = 2
            goto L_0x0059
        L_0x0058:
            r5 = r1
        L_0x0059:
            r3 = r3 | r5
            boolean r5 = r10.f6173v     // Catch:{ IOException -> 0x001c }
            if (r5 == 0) goto L_0x006c
            W1.c r5 = r10.f6113q     // Catch:{ IOException -> 0x001c }
            if (r5 == 0) goto L_0x006c
            W1.a r5 = (W1.a) r5     // Catch:{ IOException -> 0x001c }
            int r5 = r5.s()     // Catch:{ IOException -> 0x001c }
            if (r5 <= 0) goto L_0x006c
            r5 = 1
            goto L_0x006d
        L_0x006c:
            r5 = r1
        L_0x006d:
            r3 = r3 | r5
            switch(r3) {
                case 0: goto L_0x009c;
                case 1: goto L_0x0099;
                case 2: goto L_0x0096;
                case 3: goto L_0x0090;
                case 4: goto L_0x0088;
                case 5: goto L_0x0083;
                case 6: goto L_0x0079;
                case 7: goto L_0x0073;
                default: goto L_0x0071;
            }     // Catch:{ IOException -> 0x001c }
        L_0x0071:
            goto L_0x012c
        L_0x0073:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ IOException -> 0x001c }
            r0.<init>()     // Catch:{ IOException -> 0x001c }
            throw r0     // Catch:{ IOException -> 0x001c }
        L_0x0079:
            W1.c r3 = r10.f6111o     // Catch:{ IOException -> 0x001c }
            W1.c r4 = r10.f6112p     // Catch:{ IOException -> 0x001c }
        L_0x007d:
            int r3 = r0.c(r3, r4)     // Catch:{ IOException -> 0x001c }
            goto L_0x012d
        L_0x0083:
            W1.c r3 = r10.f6111o     // Catch:{ IOException -> 0x001c }
            W1.c r4 = r10.f6113q     // Catch:{ IOException -> 0x001c }
            goto L_0x007d
        L_0x0088:
            W1.c r3 = r10.f6111o     // Catch:{ IOException -> 0x001c }
        L_0x008a:
            int r3 = r0.b(r3)     // Catch:{ IOException -> 0x001c }
            goto L_0x012d
        L_0x0090:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ IOException -> 0x001c }
            r0.<init>()     // Catch:{ IOException -> 0x001c }
            throw r0     // Catch:{ IOException -> 0x001c }
        L_0x0096:
            W1.c r3 = r10.f6112p     // Catch:{ IOException -> 0x001c }
            goto L_0x008a
        L_0x0099:
            W1.c r3 = r10.f6113q     // Catch:{ IOException -> 0x001c }
            goto L_0x008a
        L_0x009c:
            W1.c r3 = r10.f6111o     // Catch:{ IOException -> 0x001c }
            if (r3 == 0) goto L_0x00a3
            r3.clear()     // Catch:{ IOException -> 0x001c }
        L_0x00a3:
            r10.f6173v = r1     // Catch:{ IOException -> 0x001c }
            r10.f6176y = r1     // Catch:{ IOException -> 0x001c }
            W1.c r3 = r10.f6112p     // Catch:{ IOException -> 0x001c }
            r5 = 3
            if (r3 == 0) goto L_0x00ef
            r3.clear()     // Catch:{ IOException -> 0x001c }
            long r6 = r10.f6104f     // Catch:{ IOException -> 0x001c }
            r8 = -2
            int r3 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r3 != 0) goto L_0x00ef
            W1.c r3 = r10.f6112p     // Catch:{ IOException -> 0x001c }
            int r6 = f6171H     // Catch:{ IOException -> 0x001c }
            W1.a r3 = (W1.a) r3     // Catch:{ IOException -> 0x001c }
            r3.y(r6)     // Catch:{ IOException -> 0x001c }
            W1.c r3 = r10.f6112p     // Catch:{ IOException -> 0x001c }
            W1.a r3 = (W1.a) r3     // Catch:{ IOException -> 0x001c }
            r3.x(r6)     // Catch:{ IOException -> 0x001c }
            W1.c r3 = r10.f6113q     // Catch:{ IOException -> 0x001c }
            if (r3 == 0) goto L_0x00ef
            W1.a r3 = (W1.a) r3     // Catch:{ IOException -> 0x001c }
            int r3 = r3.s()     // Catch:{ IOException -> 0x001c }
            W1.c r6 = r10.f6112p     // Catch:{ IOException -> 0x001c }
            int r6 = r6.i()     // Catch:{ IOException -> 0x001c }
            if (r3 >= r6) goto L_0x00ef
            int r3 = r10.f6099a     // Catch:{ IOException -> 0x001c }
            if (r3 == r5) goto L_0x00ef
            W1.c r0 = r10.f6112p     // Catch:{ IOException -> 0x001c }
            W1.c r1 = r10.f6113q     // Catch:{ IOException -> 0x001c }
            W1.a r0 = (W1.a) r0     // Catch:{ IOException -> 0x001c }
            r0.u(r1)     // Catch:{ IOException -> 0x001c }
            W1.c r0 = r10.f6113q     // Catch:{ IOException -> 0x001c }
            r0.clear()     // Catch:{ IOException -> 0x001c }
            r0 = 0
            r10.f6113q = r0     // Catch:{ IOException -> 0x001c }
            goto L_0x0132
        L_0x00ef:
            boolean r3 = r10.f6174w     // Catch:{ IOException -> 0x001c }
            if (r3 != 0) goto L_0x0129
            boolean r3 = r10.f6175x     // Catch:{ IOException -> 0x001c }
            if (r3 != 0) goto L_0x0129
            W1.c r3 = r10.f6113q     // Catch:{ IOException -> 0x001c }
            if (r3 == 0) goto L_0x0103
            W1.a r3 = (W1.a) r3     // Catch:{ IOException -> 0x001c }
            int r3 = r3.s()     // Catch:{ IOException -> 0x001c }
            if (r3 != 0) goto L_0x0129
        L_0x0103:
            int r1 = r10.f6099a     // Catch:{ IOException -> 0x001c }
            if (r1 != r5) goto L_0x0109
            r10.f6099a = r4     // Catch:{ IOException -> 0x001c }
        L_0x0109:
            int r1 = r10.f6099a     // Catch:{ IOException -> 0x001c }
            if (r1 != r4) goto L_0x0132
            boolean r1 = r10.f6107j     // Catch:{ IOException -> 0x001c }
            if (r1 == 0) goto L_0x0132
            int r1 = r10.f6100b     // Catch:{ IOException -> 0x001c }
            r3 = 100
            if (r1 == r3) goto L_0x0132
            java.net.Socket r0 = r0.f6257f     // Catch:{ IOException -> 0x001c }
            boolean r1 = r0.isClosed()     // Catch:{ IOException -> 0x001c }
            if (r1 != 0) goto L_0x0132
            boolean r1 = r0.isOutputShutdown()     // Catch:{ IOException -> 0x001c }
            if (r1 != 0) goto L_0x0132
            r0.shutdownOutput()     // Catch:{ IOException -> 0x001c }
            goto L_0x0132
        L_0x0129:
            r10.l()     // Catch:{ IOException -> 0x001c }
        L_0x012c:
            r3 = -1
        L_0x012d:
            if (r3 <= 0) goto L_0x0132
            int r2 = r2 + r3
            goto L_0x003a
        L_0x0132:
            long r0 = (long) r2     // Catch:{ IOException -> 0x001c }
            return r0
        L_0x0134:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch:{ IOException -> 0x001c }
            java.lang.String r1 = "State==HEADER"
            r0.<init>(r1)     // Catch:{ IOException -> 0x001c }
            throw r0     // Catch:{ IOException -> 0x001c }
        L_0x013c:
            a2.b.d(r0)
            boolean r1 = r0 instanceof Y1.e
            if (r1 == 0) goto L_0x0144
            goto L_0x014a
        L_0x0144:
            Y1.e r1 = new Y1.e
            r1.<init>(r0)
            r0 = r1
        L_0x014a:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Y1.o.k():long");
    }

    public final void l() {
        c cVar;
        c cVar2;
        c cVar3;
        boolean z2;
        c cVar4;
        if (!this.f6176y) {
            c cVar5 = this.f6113q;
            if (cVar5 != null && ((a) cVar5).s() > 0 && (cVar4 = this.f6112p) != null && cVar4.i() > 0) {
                ((a) this.f6113q).z(((a) this.f6112p).u(this.f6113q));
                if (((a) this.f6113q).s() == 0) {
                    this.f6113q = null;
                }
            }
            if (this.f6104f == -2) {
                c cVar6 = this.f6112p;
                int s2 = cVar6 == null ? 0 : ((a) cVar6).s();
                byte[] bArr = v.f6210a;
                if (s2 > 0) {
                    this.f6176y = true;
                    c cVar7 = this.f6112p;
                    int i2 = ((a) cVar7).f6062f;
                    int i3 = f6171H;
                    byte[] bArr2 = f.f6071a;
                    if (i2 == i3) {
                        cVar7.d(((a) cVar7).f6062f - 2, 0, bArr, 2);
                        c cVar8 = this.f6112p;
                        ((a) cVar8).x(((a) cVar8).f6062f - 2);
                        c cVar9 = this.f6112p;
                        if (s2 == 0) {
                            int i4 = ((a) cVar9).f6062f - 1;
                            cVar9.n((byte) 48, i4);
                            ((a) cVar9).x(i4);
                        } else {
                            if (s2 < 0) {
                                s2 = -s2;
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            a aVar = (a) cVar9;
                            int i5 = aVar.f6062f;
                            while (s2 > 0) {
                                int i6 = s2 & 15;
                                s2 >>= 4;
                                i5--;
                                cVar9.n(bArr2[i6], i5);
                            }
                            if (z2) {
                                i5--;
                                cVar9.n((byte) 45, i5);
                            }
                            aVar.x(i5);
                        }
                        if (this.f6174w) {
                            c cVar10 = this.f6112p;
                            cVar10.d(((a) cVar10).f6062f - 2, 0, bArr, 2);
                            c cVar11 = this.f6112p;
                            ((a) cVar11).x(((a) cVar11).f6062f - 2);
                            this.f6174w = false;
                        }
                    } else {
                        if (this.f6174w) {
                            if (((a) this.f6111o).s() <= 0) {
                                ((a) this.f6111o).v(bArr);
                                this.f6174w = false;
                            } else {
                                throw new IllegalStateException("EOC");
                            }
                        }
                        c cVar12 = this.f6111o;
                        if (s2 < 0) {
                            a aVar2 = (a) cVar12;
                            aVar2.w((byte) 45);
                            if (s2 == Integer.MIN_VALUE) {
                                aVar2.w((byte) 56);
                                aVar2.w((byte) 48);
                                aVar2.w((byte) 48);
                                aVar2.w((byte) 48);
                                aVar2.w((byte) 48);
                                aVar2.w((byte) 48);
                                aVar2.w((byte) 48);
                                aVar2.w((byte) 48);
                                ((a) this.f6111o).v(bArr);
                            } else {
                                s2 = -s2;
                            }
                        }
                        if (s2 < 16) {
                            ((a) cVar12).w(bArr2[s2]);
                        } else {
                            boolean z3 = false;
                            for (int i7 = 0; i7 < 8; i7++) {
                                int[] iArr = f.f6072b;
                                int i8 = iArr[i7];
                                if (s2 >= i8) {
                                    int i9 = s2 / i8;
                                    ((a) cVar12).w(bArr2[i9]);
                                    s2 -= i9 * iArr[i7];
                                    z3 = true;
                                } else if (z3) {
                                    ((a) cVar12).w((byte) 48);
                                }
                            }
                        }
                        ((a) this.f6111o).v(bArr);
                    }
                    if (this.f6112p.i() >= 2) {
                        ((a) this.f6112p).v(bArr);
                    } else {
                        this.f6174w = true;
                    }
                }
                if (this.f6175x && ((cVar = this.f6113q) == null || ((a) cVar).s() == 0)) {
                    if (this.f6174w) {
                        if (this.f6112p != null || this.f6111o.i() < 2) {
                            c cVar13 = this.f6112p;
                            if (cVar13 != null && cVar13.i() >= 2) {
                                cVar3 = this.f6112p;
                            }
                        } else {
                            cVar3 = this.f6111o;
                        }
                        ((a) cVar3).v(bArr);
                        this.f6174w = false;
                    }
                    if (!this.f6174w && this.f6175x) {
                        c cVar14 = this.f6112p;
                        byte[] bArr3 = f6172z;
                        if (cVar14 != null || this.f6111o.i() < 5) {
                            c cVar15 = this.f6112p;
                            if (cVar15 != null && cVar15.i() >= 5) {
                                if (!this.f6105h) {
                                    cVar2 = this.f6112p;
                                }
                                this.f6175x = false;
                            }
                        } else {
                            if (!this.f6105h) {
                                cVar2 = this.f6111o;
                            }
                            this.f6175x = false;
                        }
                        ((a) cVar2).v(bArr3);
                        this.f6176y = true;
                        this.f6175x = false;
                    }
                }
            }
        }
        c cVar16 = this.f6113q;
        if (cVar16 != null && ((a) cVar16).s() == 0) {
            this.f6113q = null;
        }
    }

    public final void m(boolean z2) {
        this.f6099a = 0;
        this.f6100b = 0;
        this.f6101c = 11;
        this.f6102d = null;
        this.g = false;
        this.f6105h = false;
        this.f6106i = false;
        this.f6107j = false;
        this.f6103e = 0;
        this.f6104f = -3;
        synchronized (this) {
            if (z2) {
                try {
                    c cVar = this.f6111o;
                    if (cVar != null) {
                        this.f6108k.m(cVar);
                    }
                    this.f6111o = null;
                    c cVar2 = this.f6112p;
                    if (cVar2 != null) {
                        this.f6108k.m(cVar2);
                    }
                } catch (Throwable th) {
                    while (true) {
                        throw th;
                    }
                }
            } else {
                c cVar3 = this.f6111o;
                if (cVar3 != null) {
                    cVar3.clear();
                }
                c cVar4 = this.f6112p;
                if (cVar4 != null) {
                    this.f6108k.m(cVar4);
                }
            }
            this.f6112p = null;
        }
        this.f6113q = null;
        this.f6173v = false;
        this.f6174w = false;
        this.f6175x = false;
        this.f6176y = false;
        this.f6106i = false;
    }

    public final String toString() {
        String str;
        String str2;
        StringBuffer stringBuffer = new StringBuffer("HttpGenerator s=");
        stringBuffer.append(this.f6099a);
        stringBuffer.append(" h=");
        String str3 = "null";
        if (this.f6111o == null) {
            str = str3;
        } else {
            StringBuffer stringBuffer2 = new StringBuffer("");
            stringBuffer2.append(((a) this.f6111o).s());
            str = stringBuffer2.toString();
        }
        stringBuffer.append(str);
        stringBuffer.append(" b=");
        if (this.f6112p == null) {
            str2 = str3;
        } else {
            StringBuffer stringBuffer3 = new StringBuffer("");
            stringBuffer3.append(((a) this.f6112p).s());
            str2 = stringBuffer3.toString();
        }
        stringBuffer.append(str2);
        stringBuffer.append(" c=");
        if (this.f6113q != null) {
            StringBuffer stringBuffer4 = new StringBuffer("");
            stringBuffer4.append(((a) this.f6113q).s());
            str3 = stringBuffer4.toString();
        }
        stringBuffer.append(str3);
        return stringBuffer.toString();
    }
}
