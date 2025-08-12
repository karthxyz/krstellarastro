package Y1;

import Z1.a;
import Z1.b;
import c2.q;
import com.google.api.client.http.HttpStatusCodes;
import java.io.IOException;

public final class j {

    /* renamed from: x  reason: collision with root package name */
    public static final ThreadLocal f6124x = new ThreadLocal();

    /* renamed from: a  reason: collision with root package name */
    public final long f6125a = System.currentTimeMillis();

    /* renamed from: b  reason: collision with root package name */
    public int f6126b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f6127c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f6128d;

    /* renamed from: e  reason: collision with root package name */
    public final b f6129e;

    /* renamed from: f  reason: collision with root package name */
    public final a f6130f;
    public final D g;

    /* renamed from: h  reason: collision with root package name */
    public final w f6131h;

    /* renamed from: i  reason: collision with root package name */
    public final t f6132i;

    /* renamed from: j  reason: collision with root package name */
    public final n f6133j;

    /* renamed from: k  reason: collision with root package name */
    public final z f6134k;

    /* renamed from: l  reason: collision with root package name */
    public s f6135l;

    /* renamed from: m  reason: collision with root package name */
    public final o f6136m;
    public final n n;

    /* renamed from: o  reason: collision with root package name */
    public final B f6137o;

    /* renamed from: p  reason: collision with root package name */
    public h f6138p;

    /* renamed from: q  reason: collision with root package name */
    public i f6139q;

    /* renamed from: r  reason: collision with root package name */
    public g f6140r;

    /* renamed from: s  reason: collision with root package name */
    public transient int f6141s = -2;

    /* renamed from: t  reason: collision with root package name */
    public transient int f6142t = -2;

    /* renamed from: u  reason: collision with root package name */
    public transient boolean f6143u = false;

    /* renamed from: v  reason: collision with root package name */
    public transient boolean f6144v = false;

    /* renamed from: w  reason: collision with root package name */
    public transient boolean f6145w = false;

    /* JADX WARNING: type inference failed for: r1v2, types: [Y1.t, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r2v1, types: [java.lang.Object, C0.c] */
    /* JADX WARNING: type inference failed for: r5v0, types: [W1.a, W1.j] */
    /* JADX WARNING: type inference failed for: r1v5, types: [java.lang.Object, Y1.z] */
    /* JADX WARNING: type inference failed for: r1v6, types: [Y1.B, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r1v7, types: [Y1.o, Y1.c, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r2v6, types: [Y1.d, Y1.w] */
    public j(b bVar, a aVar, D d2) {
        w wVar;
        String str = q.f6367c;
        if (str == "UTF-8") {
            wVar = new w();
        } else {
            ? wVar2 = new w();
            wVar2.n = str;
            wVar = wVar2;
        }
        this.f6131h = wVar;
        this.f6129e = bVar;
        this.f6130f = aVar;
        ? obj = new Object();
        obj.f123d = this;
        int i2 = bVar.f6269c;
        int i3 = bVar.f6270d;
        ? obj2 = new Object();
        obj2.f6194f = new W1.a(2, true);
        obj2.f6201o = -13;
        obj2.f6189a = bVar;
        obj2.f6190b = aVar;
        obj2.f6196i = obj;
        obj2.g = i2;
        obj2.f6195h = i3;
        this.f6132i = obj2;
        this.f6133j = new n();
        this.n = new n();
        ? obj3 = new Object();
        obj3.f6239a = false;
        obj3.f6247j = "HTTP/1.1";
        obj3.f6249l = "http";
        obj3.f6253q = 0;
        obj3.f6240b = this;
        obj3.f6241c = aVar;
        this.f6134k = obj3;
        ? obj4 = new Object();
        obj4.f6079b = HttpStatusCodes.STATUS_CODE_OK;
        obj4.f6078a = this;
        this.f6137o = obj4;
        int i4 = bVar.f6269c;
        int i5 = bVar.f6271f;
        ? obj5 = new Object();
        obj5.f6099a = 0;
        obj5.f6100b = 0;
        obj5.f6101c = 11;
        obj5.f6103e = 0;
        obj5.f6104f = -3;
        obj5.g = false;
        obj5.f6105h = false;
        obj5.f6106i = false;
        obj5.f6107j = false;
        obj5.f6108k = bVar;
        obj5.f6109l = aVar;
        obj5.f6110m = i4;
        obj5.n = i5;
        obj5.f6173v = false;
        obj5.f6174w = false;
        obj5.f6175x = false;
        obj5.f6176y = false;
        this.f6136m = obj5;
        obj5.f6114r = d2.f6091i;
        this.g = d2;
    }

    public final void a(boolean z2) {
        n nVar = this.n;
        o oVar = this.f6136m;
        if (!oVar.d()) {
            B b3 = this.f6137o;
            oVar.h(b3.f6079b, b3.f6080c);
            try {
                oVar.j(nVar, z2);
            } catch (IOException e2) {
                throw e2;
            } catch (RuntimeException e3) {
                StringBuffer stringBuffer = new StringBuffer("header full: ");
                stringBuffer.append(e3);
                a2.b.g(stringBuffer.toString());
                if (a2.b.e() && (oVar instanceof o)) {
                    a2.b.a(e3, ((W1.a) oVar.f6111o).B());
                }
                b3.d();
                oVar.m(true);
                oVar.h(500, (String) null);
                oVar.j(nVar, true);
                oVar.a();
                throw e3;
            }
        }
        if (z2) {
            oVar.a();
        }
    }

    public final void b() {
        synchronized (this) {
            try {
                this.f6128d = true;
                if (!this.f6127c) {
                    t tVar = this.f6132i;
                    if (tVar != null) {
                        tVar.d(true);
                    }
                    o oVar = this.f6136m;
                    if (oVar != null) {
                        oVar.m(true);
                    }
                    n nVar = this.f6133j;
                    if (nVar != null) {
                        nVar.c();
                    }
                    n nVar2 = this.n;
                    if (nVar2 != null) {
                        nVar2.c();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c() {
        try {
            a(false);
            this.f6136m.k();
        } catch (IOException e2) {
            e = e2;
            if (!(e instanceof e)) {
                e = new e(e);
            }
            throw e;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:100:0x0147, code lost:
        if (r12.f6132i.a() != false) goto L_0x0150;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:101:0x0149, code lost:
        r12.f6130f.getClass();
        r2 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:102:0x0150, code lost:
        r2 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:103:0x0152, code lost:
        g(true);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:104:0x0155, code lost:
        r3 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:105:0x0157, code lost:
        r3 = r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:106:0x0158, code lost:
        r12.f6134k.getClass();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:107:0x0163, code lost:
        if (r12.f6136m.d() == false) goto L_0x0004;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:108:0x0165, code lost:
        r12.f6136m.getClass();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:185:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:186:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x00af, code lost:
        if (r12.f6132i.b(0) == false) goto L_0x00e1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x00b7, code lost:
        if (r12.f6136m.e() == false) goto L_0x00e1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x00b9, code lost:
        r12.f6130f.getClass();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x00c3, code lost:
        if ((!r12.f6136m.f6107j) != false) goto L_0x00cb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x00c5, code lost:
        r12.f6132i.d(true);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x00cb, code lost:
        if (r2 == false) goto L_0x00de;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x00cd, code lost:
        g(false);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x00d6, code lost:
        if (r12.f6132i.a() != false) goto L_0x00e1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x00d8, code lost:
        r12.f6130f.getClass();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x00de, code lost:
        g(true);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x00e1, code lost:
        r12.f6134k.getClass();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x00ec, code lost:
        if (r12.f6136m.d() == false) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x00ee, code lost:
        r12.f6136m.getClass();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x0120, code lost:
        if (r12.f6132i.b(0) == false) goto L_0x0157;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x0128, code lost:
        if (r12.f6136m.e() == false) goto L_0x0157;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x012a, code lost:
        r12.f6130f.getClass();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x0134, code lost:
        if ((!r12.f6136m.f6107j) != false) goto L_0x013c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x0136, code lost:
        r12.f6132i.d(true);
        r2 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x013c, code lost:
        if (r2 == false) goto L_0x0152;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x013e, code lost:
        g(false);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void d() {
        /*
            r12 = this;
            r0 = 1
            r1 = 0
            r2 = r0
            r3 = r1
        L_0x0004:
            if (r2 == 0) goto L_0x0232
            r2 = 0
            monitor-enter(r12)     // Catch:{ k -> 0x004e }
            boolean r4 = r12.f6127c     // Catch:{ all -> 0x016e }
            if (r4 != 0) goto L_0x0170
            r12.f6127c = r0     // Catch:{ all -> 0x016e }
            monitor-exit(r12)     // Catch:{ all -> 0x016e }
            java.lang.ThreadLocal r4 = f6124x     // Catch:{ k -> 0x004e }
            r4.set(r12)     // Catch:{ k -> 0x004e }
            Y1.z r4 = r12.f6134k     // Catch:{ k -> 0x004e }
            r4.getClass()     // Catch:{ k -> 0x004e }
            Y1.t r4 = r12.f6132i     // Catch:{ k -> 0x004e }
            boolean r4 = r4.b(r1)     // Catch:{ k -> 0x004e }
            r5 = 0
            if (r4 != 0) goto L_0x0051
            Y1.t r4 = r12.f6132i     // Catch:{ k -> 0x004e }
            long r7 = r4.c()     // Catch:{ k -> 0x004e }
            int r9 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r9 <= 0) goto L_0x002e
            goto L_0x002f
        L_0x002e:
            r7 = r5
        L_0x002f:
            boolean r9 = r4.b(r1)     // Catch:{ k -> 0x004e }
            if (r9 != 0) goto L_0x0052
            W1.c r9 = r4.f6193e     // Catch:{ k -> 0x004e }
            if (r9 == 0) goto L_0x0052
            W1.a r9 = (W1.a) r9     // Catch:{ k -> 0x004e }
            int r9 = r9.s()     // Catch:{ k -> 0x004e }
            if (r9 <= 0) goto L_0x0052
            long r9 = r4.c()     // Catch:{ k -> 0x004e }
            int r11 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r11 <= 0) goto L_0x002f
            long r7 = r7 + r9
            goto L_0x002f
        L_0x004b:
            r3 = move-exception
            goto L_0x01c1
        L_0x004e:
            r3 = move-exception
            goto L_0x0178
        L_0x0051:
            r7 = r5
        L_0x0052:
            Y1.o r4 = r12.f6136m     // Catch:{ k -> 0x004e }
            boolean r4 = r4.d()     // Catch:{ k -> 0x004e }
            if (r4 == 0) goto L_0x0074
            Y1.o r4 = r12.f6136m     // Catch:{ k -> 0x004e }
            boolean r4 = r4.e()     // Catch:{ k -> 0x004e }
            if (r4 != 0) goto L_0x0074
            Y1.o r4 = r12.f6136m     // Catch:{ k -> 0x004e }
            long r9 = r4.k()     // Catch:{ k -> 0x004e }
            long r7 = r7 + r9
            int r4 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r4 > 0) goto L_0x006e
            goto L_0x0074
        L_0x006e:
            Z1.a r4 = r12.f6130f     // Catch:{ k -> 0x004e }
            r4.getClass()     // Catch:{ k -> 0x004e }
            goto L_0x0052
        L_0x0074:
            Z1.a r4 = r12.f6130f     // Catch:{ k -> 0x004e }
            r4.getClass()     // Catch:{ k -> 0x004e }
            int r4 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r4 <= 0) goto L_0x0080
            r4 = r1
            goto L_0x00f6
        L_0x0080:
            int r4 = r3 + 1
            r5 = 2
            if (r3 < r5) goto L_0x00f6
            java.lang.ThreadLocal r3 = f6124x
            r3.set(r2)
            Y1.t r2 = r12.f6132i
            boolean r2 = r2.a()
            if (r2 != 0) goto L_0x0099
            Z1.a r2 = r12.f6130f
            r2.getClass()
            r2 = r1
            goto L_0x009a
        L_0x0099:
            r2 = r0
        L_0x009a:
            monitor-enter(r12)
            r12.f6127c = r1     // Catch:{ all -> 0x00a6 }
            boolean r3 = r12.f6128d     // Catch:{ all -> 0x00a6 }
            if (r3 == 0) goto L_0x00a8
            r12.b()     // Catch:{ all -> 0x00a6 }
            monitor-exit(r12)     // Catch:{ all -> 0x00a6 }
            return
        L_0x00a6:
            r0 = move-exception
            goto L_0x00f4
        L_0x00a8:
            monitor-exit(r12)     // Catch:{ all -> 0x00a6 }
            Y1.t r3 = r12.f6132i
            boolean r3 = r3.b(r1)
            if (r3 == 0) goto L_0x00e1
            Y1.o r3 = r12.f6136m
            boolean r3 = r3.e()
            if (r3 == 0) goto L_0x00e1
            Z1.a r3 = r12.f6130f
            r3.getClass()
            Y1.o r3 = r12.f6136m
            boolean r3 = r3.f6107j
            r3 = r3 ^ r0
            if (r3 != 0) goto L_0x00cb
            Y1.t r1 = r12.f6132i
            r1.d(r0)
            goto L_0x00de
        L_0x00cb:
            if (r2 == 0) goto L_0x00de
            r12.g(r1)
            Y1.t r0 = r12.f6132i
            boolean r0 = r0.a()
            if (r0 != 0) goto L_0x00e1
            Z1.a r0 = r12.f6130f
            r0.getClass()
            goto L_0x00e1
        L_0x00de:
            r12.g(r0)
        L_0x00e1:
            Y1.z r0 = r12.f6134k
            r0.getClass()
            Y1.o r0 = r12.f6136m
            boolean r0 = r0.d()
            if (r0 == 0) goto L_0x00f3
            Y1.o r0 = r12.f6136m
            r0.getClass()
        L_0x00f3:
            return
        L_0x00f4:
            monitor-exit(r12)     // Catch:{ all -> 0x00a6 }
            throw r0
        L_0x00f6:
            java.lang.ThreadLocal r3 = f6124x
            r3.set(r2)
            Y1.t r2 = r12.f6132i
            boolean r2 = r2.a()
            if (r2 != 0) goto L_0x010a
            Z1.a r2 = r12.f6130f
            r2.getClass()
            r2 = r1
            goto L_0x010b
        L_0x010a:
            r2 = r0
        L_0x010b:
            monitor-enter(r12)
            r12.f6127c = r1     // Catch:{ all -> 0x0117 }
            boolean r3 = r12.f6128d     // Catch:{ all -> 0x0117 }
            if (r3 == 0) goto L_0x0119
            r12.b()     // Catch:{ all -> 0x0117 }
            monitor-exit(r12)     // Catch:{ all -> 0x0117 }
            return
        L_0x0117:
            r0 = move-exception
            goto L_0x016c
        L_0x0119:
            monitor-exit(r12)     // Catch:{ all -> 0x0117 }
            Y1.t r3 = r12.f6132i
            boolean r3 = r3.b(r1)
            if (r3 == 0) goto L_0x0157
            Y1.o r3 = r12.f6136m
            boolean r3 = r3.e()
            if (r3 == 0) goto L_0x0157
            Z1.a r3 = r12.f6130f
            r3.getClass()
            Y1.o r3 = r12.f6136m
            boolean r3 = r3.f6107j
            r3 = r3 ^ r0
            if (r3 != 0) goto L_0x013c
            Y1.t r2 = r12.f6132i
            r2.d(r0)
            r2 = r1
        L_0x013c:
            if (r2 == 0) goto L_0x0152
            r12.g(r1)
            Y1.t r2 = r12.f6132i
            boolean r2 = r2.a()
            if (r2 != 0) goto L_0x0150
            Z1.a r2 = r12.f6130f
            r2.getClass()
            r2 = r1
            goto L_0x0155
        L_0x0150:
            r2 = r0
            goto L_0x0155
        L_0x0152:
            r12.g(r0)
        L_0x0155:
            r3 = r1
            goto L_0x0158
        L_0x0157:
            r3 = r4
        L_0x0158:
            Y1.z r4 = r12.f6134k
            r4.getClass()
            Y1.o r4 = r12.f6136m
            boolean r4 = r4.d()
            if (r4 == 0) goto L_0x0004
            Y1.o r4 = r12.f6136m
            r4.getClass()
            goto L_0x0004
        L_0x016c:
            monitor-exit(r12)     // Catch:{ all -> 0x0117 }
            throw r0
        L_0x016e:
            r3 = move-exception
            goto L_0x0176
        L_0x0170:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException     // Catch:{ all -> 0x016e }
            r3.<init>()     // Catch:{ all -> 0x016e }
            throw r3     // Catch:{ all -> 0x016e }
        L_0x0176:
            monitor-exit(r12)     // Catch:{ all -> 0x016e }
            throw r3     // Catch:{ k -> 0x004e }
        L_0x0178:
            boolean r4 = a2.b.e()     // Catch:{ all -> 0x004b }
            if (r4 == 0) goto L_0x01ad
            java.lang.StringBuffer r4 = new java.lang.StringBuffer     // Catch:{ all -> 0x004b }
            r4.<init>()     // Catch:{ all -> 0x004b }
            java.lang.String r5 = "uri="
            r4.append(r5)     // Catch:{ all -> 0x004b }
            Y1.w r5 = r12.f6131h     // Catch:{ all -> 0x004b }
            r4.append(r5)     // Catch:{ all -> 0x004b }
            java.lang.String r4 = r4.toString()     // Catch:{ all -> 0x004b }
            a2.b.b(r4)     // Catch:{ all -> 0x004b }
            java.lang.StringBuffer r4 = new java.lang.StringBuffer     // Catch:{ all -> 0x004b }
            r4.<init>()     // Catch:{ all -> 0x004b }
            java.lang.String r5 = "fields="
            r4.append(r5)     // Catch:{ all -> 0x004b }
            Y1.n r5 = r12.f6133j     // Catch:{ all -> 0x004b }
            r4.append(r5)     // Catch:{ all -> 0x004b }
            java.lang.String r4 = r4.toString()     // Catch:{ all -> 0x004b }
            a2.b.b(r4)     // Catch:{ all -> 0x004b }
            a2.b.c(r3)     // Catch:{ all -> 0x004b }
        L_0x01ad:
            Y1.o r4 = r12.f6136m     // Catch:{ all -> 0x004b }
            int r5 = r3.f6146c     // Catch:{ all -> 0x004b }
            java.lang.String r6 = r3.f6147d     // Catch:{ all -> 0x004b }
            r4.g(r5, r6)     // Catch:{ all -> 0x004b }
            Y1.t r4 = r12.f6132i     // Catch:{ all -> 0x004b }
            r4.d(r0)     // Catch:{ all -> 0x004b }
            Z1.a r4 = r12.f6130f     // Catch:{ all -> 0x004b }
            r4.a()     // Catch:{ all -> 0x004b }
            throw r3     // Catch:{ all -> 0x004b }
        L_0x01c1:
            java.lang.ThreadLocal r4 = f6124x
            r4.set(r2)
            Y1.t r2 = r12.f6132i
            boolean r2 = r2.a()
            if (r2 != 0) goto L_0x01d5
            Z1.a r2 = r12.f6130f
            r2.getClass()
            r2 = r1
            goto L_0x01d6
        L_0x01d5:
            r2 = r0
        L_0x01d6:
            monitor-enter(r12)
            r12.f6127c = r1     // Catch:{ all -> 0x01e2 }
            boolean r4 = r12.f6128d     // Catch:{ all -> 0x01e2 }
            if (r4 == 0) goto L_0x01e4
            r12.b()     // Catch:{ all -> 0x01e2 }
            monitor-exit(r12)     // Catch:{ all -> 0x01e2 }
            return
        L_0x01e2:
            r0 = move-exception
            goto L_0x0230
        L_0x01e4:
            monitor-exit(r12)     // Catch:{ all -> 0x01e2 }
            Y1.t r4 = r12.f6132i
            boolean r4 = r4.b(r1)
            if (r4 == 0) goto L_0x021d
            Y1.o r4 = r12.f6136m
            boolean r4 = r4.e()
            if (r4 == 0) goto L_0x021d
            Z1.a r4 = r12.f6130f
            r4.getClass()
            Y1.o r4 = r12.f6136m
            boolean r4 = r4.f6107j
            r4 = r4 ^ r0
            if (r4 != 0) goto L_0x0207
            Y1.t r1 = r12.f6132i
            r1.d(r0)
            goto L_0x021a
        L_0x0207:
            if (r2 == 0) goto L_0x021a
            r12.g(r1)
            Y1.t r0 = r12.f6132i
            boolean r0 = r0.a()
            if (r0 != 0) goto L_0x021d
            Z1.a r0 = r12.f6130f
            r0.getClass()
            goto L_0x021d
        L_0x021a:
            r12.g(r0)
        L_0x021d:
            Y1.z r0 = r12.f6134k
            r0.getClass()
            Y1.o r0 = r12.f6136m
            boolean r0 = r0.d()
            if (r0 == 0) goto L_0x022f
            Y1.o r0 = r12.f6136m
            r0.getClass()
        L_0x022f:
            throw r3
        L_0x0230:
            monitor-exit(r12)     // Catch:{ all -> 0x01e2 }
            throw r0
        L_0x0232:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y1.j.d():void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0065, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0068, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x009b, code lost:
        r7 = th;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x009c, code lost:
        r10 = null;
        r11 = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x00a2, code lost:
        if (r10 == null) goto L_0x00a4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00a4, code lost:
        r6 = new java.lang.StringBuffer();
        r6.append(r0);
        r6.append(": ");
        r6.append(r7);
        a2.b.g(r6.toString());
        a2.b.c(r7);
        r5.f6239a = true;
        r2.g(com.google.api.client.http.HttpStatusCodes.STATUS_CODE_BAD_REQUEST, (java.lang.String) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x00c9, code lost:
        r10 = new java.lang.StringBuffer("");
        r10.append(r0);
        a2.b.h(r10.toString(), r7);
        r5.f6239a = true;
        r2.g(500, (java.lang.String) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x00df, code lost:
        if (r11 != null) goto L_0x00e1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x00e1, code lost:
        java.lang.Thread.currentThread().setName(r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x00e8, code lost:
        r5.getClass();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x00ef, code lost:
        if (r3.d() != false) goto L_0x00f1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x00f4, code lost:
        if ((!r2.f6107j) != false) goto L_0x00f6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x00f6, code lost:
        r1.getClass();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x00f9, code lost:
        r3.a();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x0100, code lost:
        throw r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x010f, code lost:
        java.lang.Thread.currentThread().setName(r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x011f, code lost:
        if ((!r2.f6107j) != false) goto L_0x00f6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x012a, code lost:
        java.lang.Thread.currentThread().setName(r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x013d, code lost:
        if ((!r2.f6107j) != false) goto L_0x00f6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:?, code lost:
        return;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0065 A[Catch:{ e -> 0x005f, k -> 0x005b, all -> 0x0059 }, ExcHandler: k (e Y1.k), Splitter:B:3:0x0018] */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0068 A[Catch:{ e -> 0x005f, k -> 0x005b, all -> 0x0059 }, ExcHandler: e (e Y1.e), Splitter:B:3:0x0018] */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00a2 A[Catch:{ all -> 0x00c6 }] */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x00fe A[SYNTHETIC, Splitter:B:61:0x00fe] */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x010f  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x011c  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x012a  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x013a  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x0142  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x0152  */
    /* JADX WARNING: Unknown top exception splitter block from list: {B:64:0x0101=Splitter:B:64:0x0101, B:74:0x0125=Splitter:B:74:0x0125} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void e() {
        /*
            r15 = this;
            Y1.w r0 = r15.f6131h
            Z1.b r1 = r15.f6129e
            Y1.o r2 = r15.f6136m
            Z1.a r3 = r15.f6130f
            Y1.B r4 = r15.f6137o
            Y1.z r5 = r15.f6134k
            java.lang.String r6 = ""
            Y1.D r7 = r15.g
            boolean r8 = r7.isRunning()
            if (r8 == 0) goto L_0x016b
            r8 = 0
            r9 = 1
            java.lang.String r10 = r0.c()     // Catch:{ e -> 0x0068, k -> 0x0065, all -> 0x009b }
            java.lang.String r10 = c2.q.b(r10)     // Catch:{ e -> 0x0068, k -> 0x0065, all -> 0x009b }
            if (r10 == 0) goto L_0x0095
            r5.f6245h = r10     // Catch:{ e -> 0x0068, k -> 0x0065, all -> 0x0063 }
            Y1.h r11 = r15.f6138p     // Catch:{ e -> 0x0068, k -> 0x0065, all -> 0x0063 }
            if (r11 == 0) goto L_0x002f
            r12 = 0
            r11.f6117f = r12     // Catch:{ e -> 0x0068, k -> 0x0065, all -> 0x0063 }
            goto L_0x002f
        L_0x002c:
            r11 = r8
            goto L_0x009e
        L_0x002f:
            boolean r11 = a2.b.e()     // Catch:{ e -> 0x0068, k -> 0x0065, all -> 0x0063 }
            if (r11 == 0) goto L_0x006b
            java.lang.Thread r11 = java.lang.Thread.currentThread()     // Catch:{ e -> 0x0068, k -> 0x0065, all -> 0x0063 }
            java.lang.String r11 = r11.getName()     // Catch:{ e -> 0x0068, k -> 0x0065, all -> 0x0063 }
            java.lang.Thread r12 = java.lang.Thread.currentThread()     // Catch:{ e -> 0x005f, k -> 0x005b, all -> 0x0059 }
            java.lang.StringBuffer r13 = new java.lang.StringBuffer     // Catch:{ e -> 0x005f, k -> 0x005b, all -> 0x0059 }
            r13.<init>()     // Catch:{ e -> 0x005f, k -> 0x005b, all -> 0x0059 }
            r13.append(r11)     // Catch:{ e -> 0x005f, k -> 0x005b, all -> 0x0059 }
            java.lang.String r14 = " - "
            r13.append(r14)     // Catch:{ e -> 0x005f, k -> 0x005b, all -> 0x0059 }
            r13.append(r0)     // Catch:{ e -> 0x005f, k -> 0x005b, all -> 0x0059 }
            java.lang.String r13 = r13.toString()     // Catch:{ e -> 0x005f, k -> 0x005b, all -> 0x0059 }
            r12.setName(r13)     // Catch:{ e -> 0x005f, k -> 0x005b, all -> 0x0059 }
            goto L_0x006c
        L_0x0059:
            r7 = move-exception
            goto L_0x009e
        L_0x005b:
            r0 = move-exception
            r8 = r11
            goto L_0x0101
        L_0x005f:
            r0 = move-exception
            r8 = r11
            goto L_0x0125
        L_0x0063:
            r7 = move-exception
            goto L_0x002c
        L_0x0065:
            r0 = move-exception
            goto L_0x0101
        L_0x0068:
            r0 = move-exception
            goto L_0x0125
        L_0x006b:
            r11 = r8
        L_0x006c:
            r1.i(r3)     // Catch:{ e -> 0x005f, k -> 0x005b, all -> 0x0059 }
            r7.h(r15)     // Catch:{ e -> 0x005f, k -> 0x005b, all -> 0x0059 }
            if (r11 == 0) goto L_0x007b
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.setName(r11)
        L_0x007b:
            boolean r0 = r3.d()
            if (r0 == 0) goto L_0x0090
            boolean r0 = r2.f6107j
            boolean r0 = r4.c()
            if (r0 != 0) goto L_0x0090
            boolean r0 = r5.f6239a
            if (r0 != 0) goto L_0x0090
            r4.f()
        L_0x0090:
            r4.a()
            goto L_0x016b
        L_0x0095:
            Y1.k r7 = new Y1.k     // Catch:{ e -> 0x0068, k -> 0x0065, all -> 0x0063 }
            r7.<init>()     // Catch:{ e -> 0x0068, k -> 0x0065, all -> 0x0063 }
            throw r7     // Catch:{ e -> 0x0068, k -> 0x0065, all -> 0x0063 }
        L_0x009b:
            r7 = move-exception
            r10 = r8
            r11 = r10
        L_0x009e:
            boolean r12 = r7 instanceof java.lang.ThreadDeath     // Catch:{ all -> 0x00c6 }
            if (r12 != 0) goto L_0x00fe
            if (r10 != 0) goto L_0x00c9
            java.lang.StringBuffer r6 = new java.lang.StringBuffer     // Catch:{ all -> 0x00c6 }
            r6.<init>()     // Catch:{ all -> 0x00c6 }
            r6.append(r0)     // Catch:{ all -> 0x00c6 }
            java.lang.String r0 = ": "
            r6.append(r0)     // Catch:{ all -> 0x00c6 }
            r6.append(r7)     // Catch:{ all -> 0x00c6 }
            java.lang.String r0 = r6.toString()     // Catch:{ all -> 0x00c6 }
            a2.b.g(r0)     // Catch:{ all -> 0x00c6 }
            a2.b.c(r7)     // Catch:{ all -> 0x00c6 }
            r5.f6239a = r9     // Catch:{ all -> 0x00c6 }
            r0 = 400(0x190, float:5.6E-43)
            r2.g(r0, r8)     // Catch:{ all -> 0x00c6 }
            goto L_0x00df
        L_0x00c6:
            r0 = move-exception
            goto L_0x0140
        L_0x00c9:
            java.lang.StringBuffer r10 = new java.lang.StringBuffer     // Catch:{ all -> 0x00c6 }
            r10.<init>(r6)     // Catch:{ all -> 0x00c6 }
            r10.append(r0)     // Catch:{ all -> 0x00c6 }
            java.lang.String r0 = r10.toString()     // Catch:{ all -> 0x00c6 }
            a2.b.h(r0, r7)     // Catch:{ all -> 0x00c6 }
            r5.f6239a = r9     // Catch:{ all -> 0x00c6 }
            r0 = 500(0x1f4, float:7.0E-43)
            r2.g(r0, r8)     // Catch:{ all -> 0x00c6 }
        L_0x00df:
            if (r11 == 0) goto L_0x00e8
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.setName(r11)
        L_0x00e8:
            r5.getClass()
            boolean r0 = r3.d()
            if (r0 == 0) goto L_0x0090
            boolean r0 = r2.f6107j
            r0 = r0 ^ r9
            if (r0 == 0) goto L_0x00f9
        L_0x00f6:
            r1.getClass()
        L_0x00f9:
            r3.a()
            goto L_0x016b
        L_0x00fe:
            java.lang.ThreadDeath r7 = (java.lang.ThreadDeath) r7     // Catch:{ all -> 0x00c6 }
            throw r7     // Catch:{ all -> 0x00c6 }
        L_0x0101:
            a2.b.c(r0)     // Catch:{ all -> 0x0122 }
            r5.f6239a = r9     // Catch:{ all -> 0x0122 }
            int r6 = r0.f6146c     // Catch:{ all -> 0x0122 }
            java.lang.String r0 = r0.f6147d     // Catch:{ all -> 0x0122 }
            r4.g(r6, r0)     // Catch:{ all -> 0x0122 }
            if (r8 == 0) goto L_0x0116
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.setName(r8)
        L_0x0116:
            boolean r0 = r3.d()
            if (r0 == 0) goto L_0x0090
            boolean r0 = r2.f6107j
            r0 = r0 ^ r9
            if (r0 == 0) goto L_0x00f9
            goto L_0x00f6
        L_0x0122:
            r0 = move-exception
            r11 = r8
            goto L_0x0140
        L_0x0125:
            a2.b.d(r0)     // Catch:{ all -> 0x0122 }
            if (r8 == 0) goto L_0x0131
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.setName(r8)
        L_0x0131:
            r5.getClass()
            boolean r0 = r3.d()
            if (r0 == 0) goto L_0x0090
            boolean r0 = r2.f6107j
            r0 = r0 ^ r9
            if (r0 == 0) goto L_0x00f9
            goto L_0x00f6
        L_0x0140:
            if (r11 == 0) goto L_0x0149
            java.lang.Thread r6 = java.lang.Thread.currentThread()
            r6.setName(r11)
        L_0x0149:
            r5.getClass()
            boolean r3 = r3.d()
            if (r3 == 0) goto L_0x0167
            boolean r2 = r2.f6107j
            r2 = r2 ^ r9
            if (r2 == 0) goto L_0x015a
            r1.getClass()
        L_0x015a:
            boolean r1 = r4.c()
            if (r1 != 0) goto L_0x0167
            boolean r1 = r5.f6239a
            if (r1 != 0) goto L_0x0167
            r4.f()
        L_0x0167:
            r4.a()
            throw r0
        L_0x016b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y1.j.e():void");
    }

    public final boolean f() {
        o oVar = this.f6136m;
        if (oVar.f6099a == 0 && oVar.f6100b == 0 && (this.f6132i.b(-13) || this.f6145w)) {
            return true;
        }
        return false;
    }

    public final void g(boolean z2) {
        this.f6132i.d(z2);
        this.f6133j.b();
        z zVar = this.f6134k;
        if (zVar.f6253q == 2) {
            try {
                throw null;
            } catch (Exception e2) {
                a2.b.d(e2);
            }
        }
        zVar.f6239a = false;
        zVar.getClass();
        zVar.f6242d = null;
        zVar.f6243e = null;
        zVar.f6244f = null;
        zVar.g = null;
        zVar.f6245h = null;
        zVar.f6246i = 0;
        zVar.f6247j = "HTTP/1.1";
        zVar.f6248k = null;
        zVar.f6249l = "http";
        zVar.f6254r = 0;
        zVar.getClass();
        zVar.f6250m = null;
        c2.j jVar = zVar.f6251o;
        if (jVar != null) {
            jVar.clear();
        }
        zVar.n = null;
        zVar.f6252p = false;
        zVar.f6253q = 0;
        this.f6136m.m(z2);
        this.n.b();
        B b3 = this.f6137o;
        b3.f6079b = HttpStatusCodes.STATUS_CODE_OK;
        b3.f6080c = null;
        b3.f6081d = null;
        b3.f6082e = null;
        b3.f6083f = null;
        b3.g = null;
        b3.f6084h = 0;
        b3.f6085i = null;
        w wVar = this.f6131h;
        wVar.f6221k = 0;
        wVar.f6220j = 0;
        wVar.f6219i = 0;
        wVar.f6218h = 0;
        wVar.g = 0;
        wVar.f6217f = 0;
        wVar.f6216e = 0;
        wVar.f6215d = 0;
        wVar.f6214c = 0;
        wVar.f6212a = w.f6211m;
        wVar.f6213b = "";
    }
}
