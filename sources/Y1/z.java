package Y1;

import S0.a;
import W1.f;
import a2.b;
import c2.j;
import java.io.InputStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.UnknownHostException;
import java.util.Collections;
import java.util.Locale;

public final class z implements a {

    /* renamed from: a  reason: collision with root package name */
    public boolean f6239a;

    /* renamed from: b  reason: collision with root package name */
    public j f6240b;

    /* renamed from: c  reason: collision with root package name */
    public Z1.a f6241c;

    /* renamed from: d  reason: collision with root package name */
    public String f6242d;

    /* renamed from: e  reason: collision with root package name */
    public String f6243e;

    /* renamed from: f  reason: collision with root package name */
    public String f6244f;
    public String g;

    /* renamed from: h  reason: collision with root package name */
    public String f6245h;

    /* renamed from: i  reason: collision with root package name */
    public int f6246i;

    /* renamed from: j  reason: collision with root package name */
    public String f6247j;

    /* renamed from: k  reason: collision with root package name */
    public String f6248k;

    /* renamed from: l  reason: collision with root package name */
    public String f6249l;

    /* renamed from: m  reason: collision with root package name */
    public w f6250m;
    public j n;

    /* renamed from: o  reason: collision with root package name */
    public j f6251o;

    /* renamed from: p  reason: collision with root package name */
    public boolean f6252p;

    /* renamed from: q  reason: collision with root package name */
    public int f6253q;

    /* renamed from: r  reason: collision with root package name */
    public long f6254r;

    static {
        Collections.singleton(Locale.getDefault());
    }

    /* JADX WARNING: type inference failed for: r1v2, types: [Y1.s, java.io.InputStream] */
    public final s a() {
        int i2 = this.f6253q;
        if (i2 == 0 || i2 == 1) {
            this.f6253q = 1;
            j jVar = this.f6240b;
            if (jVar.f6135l == null) {
                int i3 = jVar.f6129e.f6279t;
                ? inputStream = new InputStream();
                t tVar = jVar.f6132i;
                inputStream.f6186c = tVar;
                inputStream.f6187d = tVar.f6190b;
                inputStream.f6188f = tVar.f6194f;
                jVar.f6135l = inputStream;
            }
            return jVar.f6135l;
        }
        throw new IllegalStateException("READER");
    }

    /* JADX WARNING: type inference failed for: r1v18, types: [c2.j, java.util.HashMap] */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0019, code lost:
        if (r10.n == null) goto L_0x001b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String b(java.lang.String r11) {
        /*
            r10 = this;
            java.lang.String r0 = "Form too large"
            boolean r1 = r10.f6252p
            if (r1 != 0) goto L_0x0166
            c2.j r1 = r10.f6251o
            if (r1 != 0) goto L_0x0013
            c2.j r1 = new c2.j
            r2 = 16
            r1.<init>(r2)
            r10.f6251o = r1
        L_0x0013:
            boolean r1 = r10.f6252p
            if (r1 == 0) goto L_0x0021
            c2.j r0 = r10.n
            if (r0 != 0) goto L_0x0166
        L_0x001b:
            c2.j r0 = r10.f6251o
            r10.n = r0
            goto L_0x0166
        L_0x0021:
            r1 = 1
            r10.f6252p = r1
            Y1.w r1 = r10.f6250m
            if (r1 == 0) goto L_0x0054
            boolean r1 = r1.g()
            if (r1 == 0) goto L_0x0054
            java.lang.String r1 = r10.f6243e
            if (r1 != 0) goto L_0x003a
            Y1.w r1 = r10.f6250m
            c2.j r2 = r10.f6251o
            r1.a(r2)
            goto L_0x0054
        L_0x003a:
            Y1.w r2 = r10.f6250m     // Catch:{ UnsupportedEncodingException -> 0x0042 }
            c2.j r3 = r10.f6251o     // Catch:{ UnsupportedEncodingException -> 0x0042 }
            r2.b(r3, r1)     // Catch:{ UnsupportedEncodingException -> 0x0042 }
            goto L_0x0054
        L_0x0042:
            r1 = move-exception
            boolean r2 = a2.b.e()
            if (r2 == 0) goto L_0x004d
            a2.b.i(r1)
            goto L_0x0054
        L_0x004d:
            java.lang.String r1 = r1.toString()
            a2.b.g(r1)
        L_0x0054:
            java.lang.String r1 = r10.f6242d
            Y1.j r2 = r10.f6240b
            Y1.n r3 = r2.f6133j
            W1.d r4 = Y1.q.f6183j
            java.util.HashMap r5 = r3.f6164c
            java.lang.Object r4 = r5.get(r4)
            Y1.m r4 = (Y1.m) r4
            if (r4 == 0) goto L_0x0073
            int r5 = r4.g
            int r3 = r3.f6163b
            if (r5 != r3) goto L_0x0073
            W1.a r3 = r4.f6152b
            java.lang.String r3 = W1.f.c(r3)
            goto L_0x0074
        L_0x0073:
            r3 = 0
        L_0x0074:
            r4 = 0
            if (r3 == 0) goto L_0x012b
            int r5 = r3.length()
            if (r5 <= 0) goto L_0x012b
            r5 = 59
            int r5 = r3.indexOf(r5)
            if (r5 >= 0) goto L_0x0086
            goto L_0x008e
        L_0x0086:
            java.lang.String r3 = r3.substring(r4, r5)
            java.lang.String r3 = r3.trim()
        L_0x008e:
            java.lang.String r5 = "application/x-www-form-urlencoded"
            boolean r3 = r5.equalsIgnoreCase(r3)
            if (r3 == 0) goto L_0x012b
            int r3 = r10.f6253q
            if (r3 != 0) goto L_0x012b
            java.lang.String r3 = r10.g
            java.lang.String r5 = "POST"
            boolean r3 = r5.equals(r3)
            if (r3 != 0) goto L_0x00ae
            java.lang.String r3 = r10.g
            java.lang.String r5 = "PUT"
            boolean r3 = r5.equals(r3)
            if (r3 == 0) goto L_0x012b
        L_0x00ae:
            W1.d r3 = Y1.q.f6181h
            Y1.n r5 = r2.f6133j
            java.util.HashMap r6 = r5.f6164c
            java.lang.Object r3 = r6.get(r3)
            Y1.m r3 = (Y1.m) r3
            r6 = -1
            if (r3 == 0) goto L_0x00d4
            int r8 = r3.g
            int r5 = r5.f6163b
            if (r8 != r5) goto L_0x00d4
            long r8 = r3.f6154d
            int r5 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r5 != 0) goto L_0x00d2
            W1.a r5 = r3.f6152b
            long r5 = W1.f.e(r5)
            r3.f6154d = r5
        L_0x00d2:
            long r6 = r3.f6154d
        L_0x00d4:
            int r3 = (int) r6
            if (r3 == 0) goto L_0x012b
            Z1.b r2 = r2.f6129e     // Catch:{ IOException -> 0x00eb }
            Y1.D r2 = r2.f6273j     // Catch:{ IOException -> 0x00eb }
            C.j r2 = r2.f6092j     // Catch:{ IOException -> 0x00eb }
            java.lang.Object r2 = r2.s()     // Catch:{ IOException -> 0x00eb }
            java.lang.Integer r2 = (java.lang.Integer) r2     // Catch:{ IOException -> 0x00eb }
            r5 = -1
            if (r2 == 0) goto L_0x00ed
            int r2 = r2.intValue()     // Catch:{ IOException -> 0x00eb }
            goto L_0x00ee
        L_0x00eb:
            r0 = move-exception
            goto L_0x011a
        L_0x00ed:
            r2 = r5
        L_0x00ee:
            if (r3 <= r2) goto L_0x010d
            if (r2 > 0) goto L_0x00f3
            goto L_0x010d
        L_0x00f3:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch:{ IOException -> 0x00eb }
            java.lang.StringBuffer r5 = new java.lang.StringBuffer     // Catch:{ IOException -> 0x00eb }
            r5.<init>(r0)     // Catch:{ IOException -> 0x00eb }
            r5.append(r3)     // Catch:{ IOException -> 0x00eb }
            java.lang.String r0 = ">"
            r5.append(r0)     // Catch:{ IOException -> 0x00eb }
            r5.append(r2)     // Catch:{ IOException -> 0x00eb }
            java.lang.String r0 = r5.toString()     // Catch:{ IOException -> 0x00eb }
            r1.<init>(r0)     // Catch:{ IOException -> 0x00eb }
            throw r1     // Catch:{ IOException -> 0x00eb }
        L_0x010d:
            Y1.s r0 = r10.a()     // Catch:{ IOException -> 0x00eb }
            c2.j r6 = r10.f6251o     // Catch:{ IOException -> 0x00eb }
            if (r3 >= 0) goto L_0x0116
            r5 = r2
        L_0x0116:
            c2.r.t(r0, r6, r1, r5)     // Catch:{ IOException -> 0x00eb }
            goto L_0x012b
        L_0x011a:
            boolean r1 = a2.b.e()
            if (r1 == 0) goto L_0x0124
            a2.b.i(r0)
            goto L_0x012b
        L_0x0124:
            java.lang.String r0 = r0.toString()
            a2.b.g(r0)
        L_0x012b:
            c2.j r0 = r10.n
            if (r0 != 0) goto L_0x0131
            goto L_0x001b
        L_0x0131:
            c2.j r1 = r10.f6251o
            if (r0 == r1) goto L_0x0166
            java.util.Set r0 = r1.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L_0x013d:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0166
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r1 = r1.getValue()
            r3 = r4
        L_0x0154:
            int r5 = c2.h.s(r1)
            if (r3 >= r5) goto L_0x013d
            c2.j r5 = r10.n
            java.lang.Object r6 = c2.h.r(r1, r3)
            r5.b(r6, r2)
            int r3 = r3 + 1
            goto L_0x0154
        L_0x0166:
            c2.j r0 = r10.n
            java.lang.Object r11 = r0.h(r11)
            java.lang.String r11 = (java.lang.String) r11
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: Y1.z.b(java.lang.String):java.lang.String");
    }

    public final StringBuffer c() {
        StringBuffer stringBuffer = new StringBuffer(48);
        synchronized (stringBuffer) {
            try {
                String str = this.f6249l;
                int e2 = e();
                stringBuffer.append(str);
                stringBuffer.append("://");
                stringBuffer.append(d());
                if (e2 > 0 && ((str.equalsIgnoreCase("http") && e2 != 80) || (str.equalsIgnoreCase("https") && e2 != 443))) {
                    stringBuffer.append(':');
                    stringBuffer.append(e2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return stringBuffer;
    }

    public final String d() {
        W1.a aVar;
        int port;
        String str = this.f6244f;
        if (str != null) {
            return str;
        }
        this.f6244f = this.f6250m.d();
        this.f6246i = this.f6250m.f();
        String str2 = this.f6244f;
        if (str2 != null) {
            return str2;
        }
        n nVar = this.f6240b.f6133j;
        m mVar = (m) nVar.f6164c.get(q.g);
        String str3 = null;
        if (mVar == null || mVar.g != nVar.f6163b) {
            aVar = null;
        } else {
            aVar = mVar.f6152b;
        }
        int i2 = 0;
        if (aVar != null) {
            int s2 = aVar.s();
            while (true) {
                int i3 = s2 - 1;
                if (s2 <= 0) {
                    if (this.f6244f == null || this.f6246i < 0) {
                        this.f6244f = f.c(aVar);
                        this.f6246i = 0;
                    }
                    return this.f6244f;
                } else if (aVar.l(aVar.f6062f + i3) == 58) {
                    this.f6244f = f.c(aVar.f(aVar.f6062f, i3));
                    this.f6246i = f.d(aVar.f(aVar.f6062f + i3 + 1, (aVar.s() - i3) - 1));
                    return this.f6244f;
                } else {
                    s2 = i3;
                }
            }
        } else {
            Z1.a aVar2 = this.f6241c;
            if (aVar2 != null) {
                InetSocketAddress inetSocketAddress = aVar2.g;
                if (inetSocketAddress == null || inetSocketAddress.getAddress() == null || inetSocketAddress.getAddress().isAnyLocalAddress()) {
                    str3 = "0.0.0.0";
                } else {
                    str3 = inetSocketAddress.getAddress().getHostAddress();
                }
            }
            this.f6244f = str3;
            if (aVar2 != null) {
                InetSocketAddress inetSocketAddress2 = aVar2.g;
                if (inetSocketAddress2 == null) {
                    port = -1;
                } else {
                    port = inetSocketAddress2.getPort();
                }
                i2 = port;
            }
            this.f6246i = i2;
            String str4 = this.f6244f;
            if (str4 != null && !"0.0.0.0".equals(str4)) {
                return this.f6244f;
            }
            try {
                this.f6244f = InetAddress.getLocalHost().getHostAddress();
            } catch (UnknownHostException e2) {
                b.d(e2);
            }
            return this.f6244f;
        }
    }

    public final int e() {
        int i2;
        w wVar;
        if (this.f6246i <= 0) {
            if (this.f6244f == null) {
                d();
            }
            if (this.f6246i <= 0) {
                if (this.f6244f == null || (wVar = this.f6250m) == null) {
                    Z1.a aVar = this.f6241c;
                    if (aVar == null) {
                        i2 = 0;
                    } else {
                        InetSocketAddress inetSocketAddress = aVar.g;
                        if (inetSocketAddress == null) {
                            i2 = -1;
                        } else {
                            i2 = inetSocketAddress.getPort();
                        }
                    }
                    this.f6246i = i2;
                } else {
                    this.f6246i = wVar.f();
                }
            }
        }
        int i3 = this.f6246i;
        if (i3 > 0) {
            return i3;
        }
        if (this.f6249l.equalsIgnoreCase("https")) {
            return 443;
        }
        return 80;
    }

    public final String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.g);
        stringBuffer.append(" ");
        stringBuffer.append(this.f6250m);
        stringBuffer.append(" ");
        stringBuffer.append(this.f6247j);
        stringBuffer.append("\n");
        stringBuffer.append(this.f6240b.f6133j.toString());
        return stringBuffer.toString();
    }
}
