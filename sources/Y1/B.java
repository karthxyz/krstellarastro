package Y1;

import S0.b;
import W1.c;
import W1.d;
import W1.f;
import W1.h;
import c2.a;
import c2.g;
import c2.k;
import c2.o;
import c2.q;
import c2.s;
import com.fasterxml.jackson.core.JsonPointer;
import com.google.api.client.http.HttpStatusCodes;
import com.google.common.net.HttpHeaders;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintWriter;

public final class B implements b {

    /* renamed from: j  reason: collision with root package name */
    public static final PrintWriter f6076j;

    /* renamed from: k  reason: collision with root package name */
    public static final A f6077k;

    /* renamed from: a  reason: collision with root package name */
    public j f6078a;

    /* renamed from: b  reason: collision with root package name */
    public int f6079b;

    /* renamed from: c  reason: collision with root package name */
    public String f6080c;

    /* renamed from: d  reason: collision with root package name */
    public String f6081d;

    /* renamed from: e  reason: collision with root package name */
    public d f6082e;

    /* renamed from: f  reason: collision with root package name */
    public String f6083f;
    public String g;

    /* renamed from: h  reason: collision with root package name */
    public int f6084h;

    /* renamed from: i  reason: collision with root package name */
    public g f6085i;

    /* JADX WARNING: type inference failed for: r0v2, types: [java.io.OutputStream, Y1.A] */
    static {
        try {
            f6076j = new PrintWriter(g.f6332c);
            f6077k = new OutputStream();
        } catch (Exception e2) {
            a2.b.i(e2);
        }
    }

    public final void a() {
        j jVar = this.f6078a;
        n nVar = jVar.n;
        o oVar = jVar.f6136m;
        if (!oVar.d()) {
            B b3 = jVar.f6137o;
            oVar.h(b3.f6079b, b3.f6080c);
            try {
                oVar.j(nVar, true);
            } catch (IOException e2) {
                throw e2;
            } catch (RuntimeException e3) {
                StringBuffer stringBuffer = new StringBuffer("header full: ");
                stringBuffer.append(e3);
                a2.b.g(stringBuffer.toString());
                a2.b.c(e3);
                b3.d();
                oVar.m(true);
                oVar.h(500, (String) null);
                oVar.j(nVar, true);
                oVar.a();
                throw e3;
            }
        }
        oVar.a();
    }

    public final R0.b b() {
        int i2 = this.f6084h;
        if (i2 == -1) {
            return f6077k;
        }
        if (i2 == 0 || i2 == 1) {
            this.f6084h = 1;
            j jVar = this.f6078a;
            if (jVar.f6138p == null) {
                jVar.f6138p = new h(jVar);
            }
            return jVar.f6138p;
        }
        throw new IllegalStateException("WRITER");
    }

    public final boolean c() {
        return this.f6078a.f6136m.d();
    }

    public final void d() {
        String str;
        d dVar;
        String str2;
        e();
        j jVar = this.f6078a;
        n nVar = jVar.n;
        nVar.b();
        d dVar2 = q.f6182i;
        n nVar2 = jVar.f6133j;
        m mVar = (m) nVar2.f6164c.get(dVar2);
        if (mVar == null || mVar.g != nVar2.f6163b) {
            str = null;
        } else {
            str = f.c(mVar.f6152b);
        }
        if (str != null) {
            k kVar = new k(str, ",", false);
            while (kVar.hasMoreTokens()) {
                d J2 = p.f6177f.J(kVar.nextToken().trim());
                if (J2 != null) {
                    int i2 = J2.f6069u;
                    if (i2 != 1) {
                        if (i2 != 5) {
                            if (i2 == 8) {
                                dVar = q.f6182i;
                                str2 = HttpHeaders.TE;
                            }
                        } else if ("HTTP/1.0".equalsIgnoreCase(jVar.f6134k.f6247j)) {
                            dVar = q.f6182i;
                            str2 = "keep-alive";
                        }
                        nVar.f(dVar, str2);
                    } else {
                        nVar.d(q.f6182i, p.g);
                    }
                }
            }
        }
        jVar.f6129e.f6273j.getClass();
        this.f6079b = HttpStatusCodes.STATUS_CODE_OK;
        this.f6080c = null;
        this.f6081d = null;
        this.f6082e = null;
        this.g = null;
        this.f6083f = null;
        this.f6084h = 0;
        this.f6085i = null;
    }

    public final void e() {
        if (!c()) {
            o oVar = this.f6078a.f6136m;
            if (oVar.f6099a < 3) {
                oVar.g = false;
                oVar.f6107j = false;
                oVar.f6103e = 0;
                oVar.f6104f = -3;
                oVar.f6113q = null;
                c cVar = oVar.f6112p;
                if (cVar != null) {
                    cVar.clear();
                    return;
                }
                return;
            }
            throw new IllegalStateException("Flushed");
        }
        throw new IllegalStateException("Committed");
    }

    public final void f() {
        g(HttpStatusCodes.STATUS_CODE_NOT_FOUND, (String) null);
    }

    public final void g(int i2, String str) {
        w wVar;
        j jVar = this.f6078a;
        jVar.getClass();
        if (c()) {
            StringBuffer stringBuffer = new StringBuffer("Committed before ");
            stringBuffer.append(i2);
            stringBuffer.append(" ");
            stringBuffer.append(str);
            a2.b.g(stringBuffer.toString());
        }
        e();
        this.f6083f = null;
        j(HttpHeaders.EXPIRES, (String) null);
        j(HttpHeaders.LAST_MODIFIED, (String) null);
        j(HttpHeaders.CACHE_CONTROL, (String) null);
        j(HttpHeaders.CONTENT_TYPE, (String) null);
        j(HttpHeaders.CONTENT_LENGTH, (String) null);
        this.f6084h = 0;
        this.f6078a.getClass();
        this.f6079b = i2;
        this.f6080c = str;
        if (str == null) {
            str = C0518c.b(i2);
        }
        if (i2 != 204 && i2 != 304 && i2 != 206 && i2 >= 200) {
            z zVar = jVar.f6134k;
            zVar.getClass();
            j(HttpHeaders.CACHE_CONTROL, "must-revalidate,no-cache,no-store");
            i("text/html; charset=iso-8859-1");
            a aVar = new a();
            if (str != null) {
                str = o.c(o.c(o.c(str, "&", "&amp;"), "<", "&lt;"), ">", "&gt;");
            }
            if (zVar.f6248k == null && (wVar = zVar.f6250m) != null) {
                zVar.f6248k = wVar.e();
            }
            String str2 = zVar.f6248k;
            if (str2 != null) {
                str2 = o.c(o.c(o.c(str2, "&", "&amp;"), "<", "&lt;"), ">", "&gt;");
            }
            aVar.write("<html>\n<head>\n<meta http-equiv=\"Content-Type\" content=\"text/html; charset=ISO-8859-1\"/>\n");
            aVar.write("<title>Error ");
            aVar.write(Integer.toString(i2));
            aVar.a(1);
            byte[] bArr = aVar.f6317c;
            int i3 = aVar.f6318d;
            aVar.f6318d = i3 + 1;
            bArr[i3] = (byte) 32;
            if (str == null) {
                str = C0518c.b(i2);
            }
            aVar.write(str);
            aVar.write("</title>\n</head>\n<body>\n<h2>HTTP ERROR: ");
            aVar.write(Integer.toString(i2));
            aVar.write("</h2>\n<p>Problem accessing ");
            aVar.write(str2);
            aVar.write(". Reason:\n<pre>    ");
            aVar.write(str);
            aVar.write("</pre>");
            aVar.write("</p>\n<hr /><i><small>Powered by Jetty://</small></i>");
            for (int i4 = 0; i4 < 20; i4++) {
                aVar.write("\n                                                ");
            }
            aVar.write("\n</body>\n</html>\n");
            int i5 = aVar.f6318d;
            if (!c()) {
                long j2 = (long) i5;
                int i6 = (j2 > 0 ? 1 : (j2 == 0 ? 0 : -1));
                o oVar = jVar.f6136m;
                if (i6 < 0) {
                    oVar.f6104f = -3;
                } else {
                    oVar.f6104f = j2;
                }
                if (i5 >= 0) {
                    n nVar = jVar.n;
                    nVar.getClass();
                    d E02 = q.f6180f.E0(HttpHeaders.CONTENT_LENGTH);
                    h hVar = new h(16);
                    f.b(hVar, j2);
                    nVar.e(E02, hVar, j2);
                    if (oVar.f()) {
                        int i7 = this.f6084h;
                        if (i7 == 2) {
                            this.f6085i.close();
                        } else if (i7 == 1) {
                            try {
                                b().close();
                            } catch (IOException e2) {
                                throw new RuntimeException(e2);
                            }
                        }
                    }
                }
            }
            b().write(aVar.f6317c, 0, aVar.f6318d);
            aVar.f6317c = null;
        } else if (i2 != 206) {
            d dVar = q.f6183j;
            n nVar2 = jVar.f6133j;
            nVar2.g(dVar);
            nVar2.g(q.f6181h);
            this.f6083f = null;
            this.f6081d = null;
            this.f6082e = null;
        }
        a();
    }

    /* JADX WARNING: type inference failed for: r2v3, types: [Y1.w, java.lang.Object] */
    public final void h(String str) {
        int lastIndexOf;
        w wVar;
        String str2;
        String str3;
        String str4;
        String str5;
        j jVar = this.f6078a;
        jVar.getClass();
        if (str != null) {
            String str6 = q.f6367c;
            int i2 = 0;
            while (true) {
                if (i2 < str.length()) {
                    char charAt = str.charAt(i2);
                    if (charAt != ':') {
                        if ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && (i2 <= 0 || ((charAt < '0' || charAt > '9') && charAt != '.' && charAt != '+' && charAt != '-')))) {
                            break;
                        }
                        i2++;
                    } else {
                        break;
                    }
                } else {
                    break;
                }
            }
            z zVar = jVar.f6134k;
            StringBuffer c3 = zVar.c();
            if (!str.startsWith("/")) {
                if (zVar.f6248k == null && (wVar = zVar.f6250m) != null) {
                    zVar.f6248k = wVar.e();
                }
                String str7 = zVar.f6248k;
                if (!str7.endsWith("/")) {
                    if (!"/".equals(str7) && (lastIndexOf = str7.lastIndexOf(47, str7.length() - 2)) >= 0) {
                        str7 = str7.substring(0, lastIndexOf + 1);
                    } else {
                        str7 = null;
                    }
                }
                if (!(str7 == null || str7.length() == 0)) {
                    if (str.length() == 0) {
                        str = str7;
                    } else {
                        int indexOf = str7.indexOf(59);
                        if (indexOf < 0) {
                            indexOf = str7.indexOf(63);
                        }
                        if (indexOf == 0) {
                            str = str.concat(str7);
                        } else {
                            if (indexOf < 0) {
                                indexOf = str7.length();
                            }
                            StringBuffer stringBuffer = new StringBuffer(str.length() + str7.length() + 2);
                            stringBuffer.append(str7);
                            int i3 = indexOf - 1;
                            if (stringBuffer.charAt(i3) == '/') {
                                if (str.startsWith("/")) {
                                    stringBuffer.deleteCharAt(i3);
                                    stringBuffer.insert(i3, str);
                                    str = stringBuffer.toString();
                                }
                            } else if (!str.startsWith("/")) {
                                stringBuffer.insert(indexOf, JsonPointer.SEPARATOR);
                                indexOf++;
                            }
                            stringBuffer.insert(indexOf, str);
                            str = stringBuffer.toString();
                        }
                    }
                }
                if (str == null) {
                    throw new IllegalStateException("path cannot be above root");
                } else if (!str.startsWith("/")) {
                    c3.append(JsonPointer.SEPARATOR);
                }
            }
            c3.append(str);
            str = c3.toString();
            ? obj = new Object();
            obj.f6212a = w.f6211m;
            obj.f6222l = new s(64);
            obj.f6213b = str;
            byte[] bytes = str.getBytes();
            obj.h(bytes, 0, bytes.length);
            String c4 = obj.c();
            String b3 = q.b(c4);
            if (b3 != null) {
                if (!b3.equals(c4)) {
                    StringBuffer c5 = zVar.c();
                    c5.append(b3);
                    int i4 = obj.f6219i;
                    int i5 = obj.f6220j;
                    if (i4 == i5) {
                        str2 = null;
                    } else {
                        str2 = obj.i(i4 + 1, (i5 - i4) - 1);
                    }
                    if (str2 != null) {
                        c5.append('?');
                        int i6 = obj.f6219i;
                        int i7 = obj.f6220j;
                        if (i6 == i7) {
                            str5 = null;
                        } else {
                            str5 = obj.i(i6 + 1, (i7 - i6) - 1);
                        }
                        c5.append(str5);
                    }
                    int i8 = obj.f6220j;
                    int i9 = obj.f6221k;
                    if (i8 == i9) {
                        str3 = null;
                    } else {
                        str3 = obj.i(i8 + 1, (i9 - i8) - 1);
                    }
                    if (str3 != null) {
                        c5.append('#');
                        int i10 = obj.f6220j;
                        int i11 = obj.f6221k;
                        if (i10 == i11) {
                            str4 = null;
                        } else {
                            str4 = obj.i(i10 + 1, (i11 - i10) - 1);
                        }
                        c5.append(str4);
                    }
                    str = c5.toString();
                }
                e();
                j(HttpHeaders.LOCATION, str);
                this.f6078a.getClass();
                this.f6079b = HttpStatusCodes.STATUS_CODE_FOUND;
                this.f6080c = null;
                a();
                return;
            }
            throw new IllegalArgumentException();
        }
        throw new IllegalArgumentException();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v9, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: W1.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v17, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v6, resolved type: W1.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v22, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v9, resolved type: W1.d} */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00f2, code lost:
        if (r2 != null) goto L_0x0065;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void i(java.lang.String r14) {
        /*
            r13 = this;
            boolean r0 = r13.c()
            if (r0 != 0) goto L_0x018d
            Y1.j r0 = r13.f6078a
            r0.getClass()
            r1 = 59
            int r1 = r14.indexOf(r1)
            r2 = 0
            Y1.n r0 = r0.n
            java.lang.String r3 = "; charset="
            if (r1 <= 0) goto L_0x0129
            r4 = 0
            java.lang.String r5 = r14.substring(r4, r1)
            java.lang.String r5 = r5.trim()
            r13.f6081d = r5
            C0.m r6 = Y1.y.f6226b
            W1.d r5 = r6.J(r5)
            r13.f6082e = r5
            int r5 = r1 + 1
            java.lang.String r7 = "charset="
            int r7 = r14.indexOf(r7, r5)
            if (r7 < 0) goto L_0x0109
            int r8 = r7 + 8
            r9 = 32
            int r10 = r14.indexOf(r9, r8)
            int r11 = r13.f6084h
            r12 = 2
            if (r11 != r12) goto L_0x00c1
            if (r7 != r5) goto L_0x0046
            if (r10 < 0) goto L_0x0051
        L_0x0046:
            int r1 = r1 + r12
            if (r7 != r1) goto L_0x0090
            if (r10 >= 0) goto L_0x0090
            char r1 = r14.charAt(r5)
            if (r1 != r9) goto L_0x0090
        L_0x0051:
            W1.d r14 = r13.f6082e
            if (r14 == 0) goto L_0x008a
            java.lang.String r1 = r13.f6083f
            java.util.HashMap r14 = r14.f6070v
            if (r14 != 0) goto L_0x005c
            goto L_0x0063
        L_0x005c:
            java.lang.Object r14 = r14.get(r1)
            r2 = r14
            W1.d r2 = (W1.d) r2
        L_0x0063:
            if (r2 == 0) goto L_0x0072
        L_0x0065:
            java.lang.String r14 = r2.toString()
            r13.g = r14
            W1.d r14 = Y1.q.f6183j
            r0.d(r14, r2)
            goto L_0x018d
        L_0x0072:
            java.lang.StringBuffer r14 = new java.lang.StringBuffer
            r14.<init>()
        L_0x0077:
            java.lang.String r1 = r13.f6081d
            r14.append(r1)
            r14.append(r3)
            java.lang.String r1 = r13.f6083f
        L_0x0081:
            r14.append(r1)
            java.lang.String r14 = r14.toString()
            goto L_0x0176
        L_0x008a:
            java.lang.StringBuffer r14 = new java.lang.StringBuffer
            r14.<init>()
            goto L_0x0077
        L_0x0090:
            java.lang.String r1 = " charset="
            java.lang.StringBuffer r2 = new java.lang.StringBuffer
            if (r10 >= 0) goto L_0x00b2
            r2.<init>()
            java.lang.String r14 = r14.substring(r4, r7)
        L_0x009d:
            r2.append(r14)
            r2.append(r1)
            java.lang.String r14 = r13.f6083f
            java.lang.String r14 = c2.k.a(r14)
            r2.append(r14)
            java.lang.String r14 = r2.toString()
            goto L_0x0176
        L_0x00b2:
            r2.<init>()
            java.lang.String r3 = r14.substring(r4, r7)
            r2.append(r3)
            java.lang.String r14 = r14.substring(r10)
            goto L_0x009d
        L_0x00c1:
            if (r7 != r5) goto L_0x00c5
            if (r10 < 0) goto L_0x00d0
        L_0x00c5:
            int r1 = r1 + r12
            if (r7 != r1) goto L_0x00f6
            if (r10 >= 0) goto L_0x00f6
            char r1 = r14.charAt(r5)
            if (r1 != r9) goto L_0x00f6
        L_0x00d0:
            java.lang.String r1 = r13.f6081d
            W1.d r1 = r6.J(r1)
            r13.f6082e = r1
            java.lang.String r1 = r14.substring(r8)
            java.lang.String r1 = c2.k.b(r1)
            r13.f6083f = r1
            W1.d r3 = r13.f6082e
            if (r3 == 0) goto L_0x0176
            java.util.HashMap r3 = r3.f6070v
            if (r3 != 0) goto L_0x00eb
            goto L_0x00f2
        L_0x00eb:
            java.lang.Object r1 = r3.get(r1)
            r2 = r1
            W1.d r2 = (W1.d) r2
        L_0x00f2:
            if (r2 == 0) goto L_0x0176
            goto L_0x0065
        L_0x00f6:
            if (r10 <= 0) goto L_0x0104
            java.lang.String r1 = r14.substring(r8, r10)
        L_0x00fc:
            java.lang.String r1 = c2.k.b(r1)
            r13.f6083f = r1
            goto L_0x0176
        L_0x0104:
            java.lang.String r1 = r14.substring(r8)
            goto L_0x00fc
        L_0x0109:
            r13.f6082e = r2
            java.lang.String r1 = r13.f6083f
            if (r1 != 0) goto L_0x0110
            goto L_0x0176
        L_0x0110:
            java.lang.StringBuffer r1 = new java.lang.StringBuffer
            r1.<init>()
            r1.append(r14)
            r1.append(r3)
            java.lang.String r14 = r13.f6083f
            java.lang.String r14 = c2.k.a(r14)
            r1.append(r14)
            java.lang.String r14 = r1.toString()
            goto L_0x0176
        L_0x0129:
            r13.f6081d = r14
            C0.m r1 = Y1.y.f6226b
            W1.d r1 = r1.J(r14)
            r13.f6082e = r1
            java.lang.String r4 = r13.f6083f
            if (r4 == 0) goto L_0x017e
            if (r1 == 0) goto L_0x015e
            java.util.HashMap r14 = r1.f6070v
            if (r14 != 0) goto L_0x013e
            goto L_0x0145
        L_0x013e:
            java.lang.Object r14 = r14.get(r4)
            r2 = r14
            W1.d r2 = (W1.d) r2
        L_0x0145:
            if (r2 == 0) goto L_0x0149
            goto L_0x0065
        L_0x0149:
            java.lang.StringBuffer r14 = new java.lang.StringBuffer
            r14.<init>()
            java.lang.String r1 = r13.f6081d
            r14.append(r1)
            r14.append(r3)
            java.lang.String r1 = r13.f6083f
            java.lang.String r1 = c2.k.a(r1)
            goto L_0x0081
        L_0x015e:
            java.lang.StringBuffer r1 = new java.lang.StringBuffer
            r1.<init>()
            r1.append(r14)
            r1.append(r3)
            java.lang.String r14 = r13.f6083f
            java.lang.String r14 = c2.k.a(r14)
            r1.append(r14)
            java.lang.String r14 = r1.toString()
        L_0x0176:
            r13.g = r14
            W1.d r1 = Y1.q.f6183j
            r0.f(r1, r14)
            goto L_0x018d
        L_0x017e:
            if (r1 == 0) goto L_0x0176
            java.lang.String r14 = r1.toString()
            r13.g = r14
            W1.d r14 = Y1.q.f6183j
            W1.d r1 = r13.f6082e
            r0.d(r14, r1)
        L_0x018d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y1.B.i(java.lang.String):void");
    }

    public final void j(String str, String str2) {
        d dVar;
        j jVar = this.f6078a;
        jVar.getClass();
        n nVar = jVar.n;
        nVar.getClass();
        d E02 = q.f6180f.E0(str);
        if (str2 != null) {
            dVar = p.f6177f.E0(str2);
        } else {
            dVar = null;
        }
        nVar.e(E02, dVar, -1);
        if (HttpHeaders.CONTENT_LENGTH.equalsIgnoreCase(str)) {
            o oVar = jVar.f6136m;
            if (str2 != null) {
                long parseLong = Long.parseLong(str2);
                if (parseLong >= 0) {
                    oVar.f6104f = parseLong;
                    return;
                }
            }
            oVar.f6104f = -3;
        }
    }

    public final String toString() {
        StringBuffer stringBuffer = new StringBuffer("HTTP/1.1 ");
        stringBuffer.append(this.f6079b);
        stringBuffer.append(" ");
        String str = this.f6080c;
        if (str == null) {
            str = "";
        }
        stringBuffer.append(str);
        stringBuffer.append(System.getProperty("line.separator"));
        stringBuffer.append(this.f6078a.n.toString());
        return stringBuffer.toString();
    }
}
