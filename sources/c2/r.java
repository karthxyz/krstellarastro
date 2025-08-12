package c2;

import Y1.s;
import com.google.android.gms.common.api.Api;
import com.google.common.primitives.UnsignedBytes;
import java.io.ByteArrayOutputStream;
import java.io.InputStreamReader;

public abstract class r extends j {

    /* renamed from: c  reason: collision with root package name */
    public static final String f6368c = System.getProperty("org.mortbay.util.UrlEncoding.charset", "UTF-8");

    public static void r(s sVar, j jVar, int i2) {
        String str;
        String str2;
        synchronized (jVar) {
            try {
                StringBuffer stringBuffer = new StringBuffer();
                String str3 = null;
                int i3 = 0;
                while (true) {
                    int read = sVar.read();
                    if (read >= 0) {
                        char c3 = (char) read;
                        if (c3 == '%') {
                            int read2 = sVar.read();
                            int read3 = sVar.read();
                            if (read2 >= 0) {
                                if (read3 >= 0) {
                                    stringBuffer.append((char) ((p.b((byte) read2) << 4) + p.b((byte) read3)));
                                }
                            }
                        } else if (c3 == '&') {
                            if (stringBuffer.length() == 0) {
                                str2 = "";
                            } else {
                                str2 = stringBuffer.toString();
                            }
                            stringBuffer.setLength(0);
                            if (str3 != null) {
                                jVar.b(str2, str3);
                            } else if (str2 != null && str2.length() > 0) {
                                jVar.b("", str2);
                            }
                            str3 = null;
                        } else if (c3 != '+') {
                            if (c3 == '=') {
                                if (str3 == null) {
                                    str3 = stringBuffer.toString();
                                    stringBuffer.setLength(0);
                                }
                            }
                            stringBuffer.append(c3);
                        } else {
                            stringBuffer.append(' ');
                        }
                        if (i2 >= 0) {
                            i3++;
                            if (i3 > i2) {
                                throw new IllegalStateException("Form too large");
                            }
                        }
                    } else if (str3 != null) {
                        if (stringBuffer.length() == 0) {
                            str = "";
                        } else {
                            str = stringBuffer.toString();
                        }
                        stringBuffer.setLength(0);
                        jVar.b(str, str3);
                    } else if (stringBuffer.length() > 0) {
                        jVar.b("", stringBuffer.toString());
                    }
                }
            } finally {
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: c2.s} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v8, resolved type: java.lang.StringBuffer} */
    /* JADX WARNING: type inference failed for: r0v0 */
    /* JADX WARNING: type inference failed for: r0v19 */
    /* JADX WARNING: type inference failed for: r0v29 */
    /* JADX WARNING: Can't wrap try/catch for region: R(3:35|36|(2:37|(3:39|(2:41|122)(1:123)|42)(1:121))) */
    /* JADX WARNING: Code restructure failed: missing block: B:115:0x00c5, code lost:
        r0 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:116:0x00c5, code lost:
        r0 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:127:0x0175, code lost:
        r0 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:128:0x0175, code lost:
        r0 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x003c, code lost:
        if (r8 != '%') goto L_0x00af;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0040, code lost:
        if ((r6 + 2) >= r13) goto L_0x00af;
        r0 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0042, code lost:
        if (r0 != 0) goto L_0x0050;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0044, code lost:
        r0 = new java.lang.StringBuffer(r13);
        r0.append(r11.substring(r12, r7));
        r0 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0050, code lost:
        r7 = new byte[r13];
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0052, code lost:
        r9 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0053, code lost:
        if (r8 < 0) goto L_0x00a4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0055, code lost:
        if (r8 > 255) goto L_0x00a4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0057, code lost:
        if (r8 != '%') goto L_0x008b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x005b, code lost:
        if ((r6 + 2) >= r13) goto L_0x0084;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x005d, code lost:
        r8 = r9 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:?, code lost:
        r7[r9] = (byte) c2.p.d((r12 + r6) + 1, r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x006a, code lost:
        r6 = r6 + 3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x006c, code lost:
        r9 = r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:?, code lost:
        r7[r9] = 37;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x0070, code lost:
        r6 = r6 + 1;
        r9 = r11.charAt(r6 + r12);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x0078, code lost:
        if (r9 != '%') goto L_0x007a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x007a, code lost:
        r10 = r8 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x007c, code lost:
        if (r9 == '+') goto L_0x007e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x007e, code lost:
        r9 = ' ';
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x007f, code lost:
        r7[r8] = (byte) r9;
        r8 = r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x0084, code lost:
        r8 = r9 + 1;
        r7[r9] = 37;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0088, code lost:
        r6 = r6 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x008b, code lost:
        if (r8 != '+') goto L_0x0092;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x008d, code lost:
        r8 = r9 + 1;
        r7[r9] = 32;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x0092, code lost:
        r7[r9] = (byte) r8;
        r6 = r6 + 1;
        r9 = r9 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x009a, code lost:
        if (r6 < r13) goto L_0x009d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x009d, code lost:
        r8 = r11.charAt(r12 + r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x00a4, code lost:
        r6 = r6 - 1;
        r0.append(new java.lang.String(r7, 0, r9, r14));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x00af, code lost:
        if (r0 == 0) goto L_0x00c5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x010c, code lost:
        if (r6 != '%') goto L_0x015b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x0110, code lost:
        if ((r2 + 2) >= r13) goto L_0x015b;
        r0 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x0112, code lost:
        if (r0 != 0) goto L_0x0122;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x0114, code lost:
        r0 = new c2.s(r13);
        r0.f6369a.append(r11.substring(r12, r14));
        r0 = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x0122, code lost:
        if (r6 != '%') goto L_0x0158;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x0126, code lost:
        if ((r2 + 2) >= r13) goto L_0x0158;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:?, code lost:
        r0.a((byte) c2.p.d((r12 + r2) + 1, r11));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x0134, code lost:
        r2 = r2 + 3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x0137, code lost:
        r0.f6369a.append('%');
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x013c, code lost:
        r2 = r2 + 1;
        r14 = r11.charAt(r2 + r12);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x0144, code lost:
        if (r14 != '%') goto L_0x0146;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x0146, code lost:
        if (r14 == '+') goto L_0x0148;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x0148, code lost:
        r14 = ' ';
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:0x0149, code lost:
        r0.f6369a.append(r14);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x014f, code lost:
        if (r2 >= r13) goto L_0x0122;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x0151, code lost:
        r6 = r11.charAt(r12 + r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x0158, code lost:
        r2 = r2 - 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x015b, code lost:
        if (r0 == 0) goto L_0x0175;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:35:0x006e */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String s(java.lang.String r11, int r12, int r13, java.lang.String r14) {
        /*
            r0 = 0
            r1 = 255(0xff, float:3.57E-43)
            r2 = 0
            r3 = 32
            r4 = 43
            r5 = 37
            if (r14 == 0) goto L_0x00e5
            boolean r6 = c2.o.b(r14)
            if (r6 == 0) goto L_0x0014
            goto L_0x00e5
        L_0x0014:
            r6 = r2
        L_0x0015:
            if (r6 >= r13) goto L_0x00c9
            int r7 = r12 + r6
            char r8 = r11.charAt(r7)     // Catch:{ UnsupportedEncodingException -> 0x0034 }
            if (r8 < 0) goto L_0x00b5
            if (r8 <= r1) goto L_0x0023
            goto L_0x00b5
        L_0x0023:
            if (r8 != r4) goto L_0x003c
            if (r0 != 0) goto L_0x0037
            java.lang.StringBuffer r0 = new java.lang.StringBuffer     // Catch:{ UnsupportedEncodingException -> 0x0034 }
            r0.<init>(r13)     // Catch:{ UnsupportedEncodingException -> 0x0034 }
            java.lang.String r7 = r11.substring(r12, r7)     // Catch:{ UnsupportedEncodingException -> 0x0034 }
            r0.append(r7)     // Catch:{ UnsupportedEncodingException -> 0x0034 }
            goto L_0x0037
        L_0x0034:
            r11 = move-exception
            goto L_0x00df
        L_0x0037:
            r0.append(r3)     // Catch:{ UnsupportedEncodingException -> 0x0034 }
            goto L_0x00c5
        L_0x003c:
            if (r8 != r5) goto L_0x00af
            int r9 = r6 + 2
            if (r9 >= r13) goto L_0x00af
            if (r0 != 0) goto L_0x0050
            java.lang.StringBuffer r0 = new java.lang.StringBuffer     // Catch:{ UnsupportedEncodingException -> 0x0034 }
            r0.<init>(r13)     // Catch:{ UnsupportedEncodingException -> 0x0034 }
            java.lang.String r7 = r11.substring(r12, r7)     // Catch:{ UnsupportedEncodingException -> 0x0034 }
            r0.append(r7)     // Catch:{ UnsupportedEncodingException -> 0x0034 }
        L_0x0050:
            byte[] r7 = new byte[r13]     // Catch:{ UnsupportedEncodingException -> 0x0034 }
            r9 = r2
        L_0x0053:
            if (r8 < 0) goto L_0x00a4
            if (r8 > r1) goto L_0x00a4
            if (r8 != r5) goto L_0x008b
            int r8 = r6 + 2
            if (r8 >= r13) goto L_0x0084
            int r8 = r9 + 1
            int r10 = r12 + r6
            int r10 = r10 + 1
            int r10 = c2.p.d(r10, r11)     // Catch:{ NumberFormatException -> 0x006e }
            byte r10 = (byte) r10     // Catch:{ NumberFormatException -> 0x006e }
            r7[r9] = r10     // Catch:{ NumberFormatException -> 0x006e }
            int r6 = r6 + 3
        L_0x006c:
            r9 = r8
            goto L_0x009a
        L_0x006e:
            r7[r9] = r5     // Catch:{ UnsupportedEncodingException -> 0x0034 }
        L_0x0070:
            int r6 = r6 + 1
            int r9 = r6 + r12
            char r9 = r11.charAt(r9)     // Catch:{ UnsupportedEncodingException -> 0x0034 }
            if (r9 == r5) goto L_0x006c
            int r10 = r8 + 1
            if (r9 != r4) goto L_0x007f
            r9 = r3
        L_0x007f:
            byte r9 = (byte) r9     // Catch:{ UnsupportedEncodingException -> 0x0034 }
            r7[r8] = r9     // Catch:{ UnsupportedEncodingException -> 0x0034 }
            r8 = r10
            goto L_0x0070
        L_0x0084:
            int r8 = r9 + 1
            r7[r9] = r5     // Catch:{ UnsupportedEncodingException -> 0x0034 }
        L_0x0088:
            int r6 = r6 + 1
            goto L_0x006c
        L_0x008b:
            if (r8 != r4) goto L_0x0092
            int r8 = r9 + 1
            r7[r9] = r3     // Catch:{ UnsupportedEncodingException -> 0x0034 }
            goto L_0x0088
        L_0x0092:
            int r10 = r9 + 1
            byte r8 = (byte) r8     // Catch:{ UnsupportedEncodingException -> 0x0034 }
            r7[r9] = r8     // Catch:{ UnsupportedEncodingException -> 0x0034 }
            int r6 = r6 + 1
            r9 = r10
        L_0x009a:
            if (r6 < r13) goto L_0x009d
            goto L_0x00a4
        L_0x009d:
            int r8 = r12 + r6
            char r8 = r11.charAt(r8)     // Catch:{ UnsupportedEncodingException -> 0x0034 }
            goto L_0x0053
        L_0x00a4:
            int r6 = r6 + -1
            java.lang.String r8 = new java.lang.String     // Catch:{ UnsupportedEncodingException -> 0x0034 }
            r8.<init>(r7, r2, r9, r14)     // Catch:{ UnsupportedEncodingException -> 0x0034 }
            r0.append(r8)     // Catch:{ UnsupportedEncodingException -> 0x0034 }
            goto L_0x00c5
        L_0x00af:
            if (r0 == 0) goto L_0x00c5
        L_0x00b1:
            r0.append(r8)     // Catch:{ UnsupportedEncodingException -> 0x0034 }
            goto L_0x00c5
        L_0x00b5:
            if (r0 != 0) goto L_0x00b1
            java.lang.StringBuffer r0 = new java.lang.StringBuffer     // Catch:{ UnsupportedEncodingException -> 0x0034 }
            r0.<init>(r13)     // Catch:{ UnsupportedEncodingException -> 0x0034 }
            int r7 = r7 + 1
            java.lang.String r7 = r11.substring(r12, r7)     // Catch:{ UnsupportedEncodingException -> 0x0034 }
            r0.append(r7)     // Catch:{ UnsupportedEncodingException -> 0x0034 }
        L_0x00c5:
            int r6 = r6 + 1
            goto L_0x0015
        L_0x00c9:
            if (r0 != 0) goto L_0x00da
            if (r12 != 0) goto L_0x00d4
            int r14 = r11.length()     // Catch:{ UnsupportedEncodingException -> 0x0034 }
            if (r14 != r13) goto L_0x00d4
            return r11
        L_0x00d4:
            int r13 = r13 + r12
            java.lang.String r11 = r11.substring(r12, r13)     // Catch:{ UnsupportedEncodingException -> 0x0034 }
            return r11
        L_0x00da:
            java.lang.String r11 = r0.toString()     // Catch:{ UnsupportedEncodingException -> 0x0034 }
            return r11
        L_0x00df:
            java.lang.RuntimeException r12 = new java.lang.RuntimeException
            r12.<init>(r11)
            throw r12
        L_0x00e5:
            if (r2 >= r13) goto L_0x0179
            int r14 = r12 + r2
            char r6 = r11.charAt(r14)
            if (r6 < 0) goto L_0x0163
            if (r6 <= r1) goto L_0x00f3
            goto L_0x0163
        L_0x00f3:
            if (r6 != r4) goto L_0x010c
            if (r0 != 0) goto L_0x0105
            c2.s r0 = new c2.s
            r0.<init>(r13)
            java.lang.StringBuffer r6 = r0.f6369a
            java.lang.String r14 = r11.substring(r12, r14)
            r6.append(r14)
        L_0x0105:
            java.lang.StringBuffer r14 = r0.f6369a
            r14.append(r3)
            goto L_0x0175
        L_0x010c:
            if (r6 != r5) goto L_0x015b
            int r7 = r2 + 2
            if (r7 >= r13) goto L_0x015b
            if (r0 != 0) goto L_0x0122
            c2.s r0 = new c2.s
            r0.<init>(r13)
            java.lang.StringBuffer r7 = r0.f6369a
            java.lang.String r14 = r11.substring(r12, r14)
            r7.append(r14)
        L_0x0122:
            if (r6 != r5) goto L_0x0158
            int r14 = r2 + 2
            if (r14 >= r13) goto L_0x0158
            int r14 = r12 + r2
            int r14 = r14 + 1
            int r14 = c2.p.d(r14, r11)     // Catch:{ NumberFormatException -> 0x0137 }
            byte r14 = (byte) r14     // Catch:{ NumberFormatException -> 0x0137 }
            r0.a(r14)     // Catch:{ NumberFormatException -> 0x0137 }
            int r2 = r2 + 3
            goto L_0x014f
        L_0x0137:
            java.lang.StringBuffer r14 = r0.f6369a
            r14.append(r5)
        L_0x013c:
            int r2 = r2 + 1
            int r14 = r2 + r12
            char r14 = r11.charAt(r14)
            if (r14 == r5) goto L_0x014f
            if (r14 != r4) goto L_0x0149
            r14 = r3
        L_0x0149:
            java.lang.StringBuffer r7 = r0.f6369a
            r7.append(r14)
            goto L_0x013c
        L_0x014f:
            if (r2 >= r13) goto L_0x0122
            int r14 = r12 + r2
            char r6 = r11.charAt(r14)
            goto L_0x0122
        L_0x0158:
            int r2 = r2 + -1
            goto L_0x0175
        L_0x015b:
            if (r0 == 0) goto L_0x0175
        L_0x015d:
            java.lang.StringBuffer r14 = r0.f6369a
            r14.append(r6)
            goto L_0x0175
        L_0x0163:
            if (r0 != 0) goto L_0x015d
            c2.s r0 = new c2.s
            r0.<init>(r13)
            java.lang.StringBuffer r6 = r0.f6369a
            int r14 = r14 + 1
            java.lang.String r14 = r11.substring(r12, r14)
            r6.append(r14)
        L_0x0175:
            int r2 = r2 + 1
            goto L_0x00e5
        L_0x0179:
            if (r0 != 0) goto L_0x018a
            if (r12 != 0) goto L_0x0184
            int r14 = r11.length()
            if (r14 != r13) goto L_0x0184
            return r11
        L_0x0184:
            int r13 = r13 + r12
            java.lang.String r11 = r11.substring(r12, r13)
            return r11
        L_0x018a:
            java.lang.StringBuffer r11 = r0.f6369a
            java.lang.String r11 = r11.toString()
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: c2.r.s(java.lang.String, int, int, java.lang.String):java.lang.String");
    }

    /* JADX WARNING: type inference failed for: r0v6, types: [java.io.OutputStream, java.io.ByteArrayOutputStream, c2.b] */
    public static void t(s sVar, j jVar, String str, int i2) {
        String str2;
        String str3;
        if (str == null || "UTF-8".equalsIgnoreCase(str)) {
            v(sVar, jVar, i2);
        } else if (o.f6355a.equals(str)) {
            r(sVar, jVar, i2);
        } else {
            int i3 = 0;
            if ("UTF-16".equalsIgnoreCase(str)) {
                InputStreamReader inputStreamReader = new InputStreamReader(sVar, "UTF-16");
                StringBuffer stringBuffer = new StringBuffer();
                if (i2 < 0) {
                    i2 = Api.BaseClientBuilder.API_PRIORITY_OTHER;
                }
                while (true) {
                    int read = inputStreamReader.read();
                    if (read <= 0) {
                        break;
                    }
                    int i4 = i3 + 1;
                    if (i3 >= i2) {
                        break;
                    }
                    stringBuffer.append((char) read);
                    i3 = i4;
                }
                u(stringBuffer.toString(), jVar, f6368c);
                return;
            }
            synchronized (jVar) {
                try {
                    ? byteArrayOutputStream = new ByteArrayOutputStream();
                    boolean z2 = false;
                    byte b3 = 0;
                    int i5 = 0;
                    String str4 = null;
                    while (true) {
                        int read2 = sVar.read();
                        if (read2 > 0) {
                            char c3 = (char) read2;
                            if (c3 == '%') {
                                z2 = true;
                            } else if (c3 == '&') {
                                if (byteArrayOutputStream.size() == 0) {
                                    str3 = "";
                                } else {
                                    str3 = byteArrayOutputStream.toString(str);
                                }
                                byteArrayOutputStream.b(0);
                                if (str4 != null) {
                                    jVar.b(str3, str4);
                                } else if (str3 != null && str3.length() > 0) {
                                    jVar.b("", str3);
                                }
                                str4 = null;
                            } else if (c3 != '+') {
                                if (c3 != '=') {
                                    if (z2) {
                                        b3 = p.b((byte) read2);
                                        z2 = true;
                                    } else if (z2) {
                                        byteArrayOutputStream.write((b3 << 4) + p.b((byte) read2));
                                        z2 = false;
                                    }
                                } else if (str4 == null) {
                                    if (byteArrayOutputStream.size() == 0) {
                                        str4 = "";
                                    } else {
                                        str4 = byteArrayOutputStream.toString(str);
                                    }
                                    byteArrayOutputStream.b(0);
                                }
                                byteArrayOutputStream.write(read2);
                            } else {
                                byteArrayOutputStream.write(32);
                            }
                            i5++;
                            if (i2 >= 0) {
                                if (i5 > i2) {
                                    throw new IllegalStateException("Form too large");
                                }
                            }
                        } else {
                            int size = byteArrayOutputStream.size();
                            if (str4 != null) {
                                if (size == 0) {
                                    str2 = "";
                                } else {
                                    str2 = byteArrayOutputStream.toString(str);
                                }
                                byteArrayOutputStream.b(0);
                                jVar.b(str2, str4);
                            } else if (size > 0) {
                                jVar.b("", byteArrayOutputStream.toString(str));
                            }
                        }
                    }
                } finally {
                }
            }
        }
    }

    public static void u(String str, j jVar, String str2) {
        String str3;
        String str4;
        String str5;
        String substring;
        if (str2 == null) {
            str2 = f6368c;
        }
        synchronized (jVar) {
            int i2 = -1;
            String str6 = null;
            int i3 = 0;
            boolean z2 = false;
            while (i3 < str.length()) {
                try {
                    char charAt = str.charAt(i3);
                    if (charAt != '%') {
                        if (charAt == '&') {
                            int i4 = (i3 - i2) - 1;
                            if (i4 == 0) {
                                str5 = "";
                            } else {
                                int i5 = i2 + 1;
                                if (z2) {
                                    str5 = s(str, i5, i4, str2);
                                } else {
                                    str5 = str.substring(i5, i3);
                                }
                            }
                            if (str6 != null) {
                                jVar.b(str5, str6);
                            } else if (str5 != null && str5.length() > 0) {
                                jVar.b("", str5);
                            }
                            str6 = null;
                        } else if (charAt != '+') {
                            if (charAt == '=') {
                                if (str6 == null) {
                                    if (z2) {
                                        substring = s(str, i2 + 1, (i3 - i2) - 1, str2);
                                    } else {
                                        substring = str.substring(i2 + 1, i3);
                                    }
                                    str6 = substring;
                                }
                            }
                            i3++;
                        }
                        z2 = false;
                        i2 = i3;
                        i3++;
                    }
                    z2 = true;
                    i3++;
                } finally {
                }
            }
            if (str6 != null) {
                int length = (str.length() - i2) - 1;
                if (length == 0) {
                    str4 = "";
                } else {
                    int i6 = i2 + 1;
                    if (z2) {
                        str4 = s(str, i6, length, str2);
                    } else {
                        str4 = str.substring(i6);
                    }
                }
                jVar.b(str4, str6);
            } else if (i2 < str.length()) {
                if (z2) {
                    str3 = s(str, i2 + 1, (str.length() - i2) - 1, str2);
                } else {
                    str3 = str.substring(i2 + 1);
                }
                jVar.b("", str3);
            }
        }
    }

    public static void v(s sVar, j jVar, int i2) {
        String str;
        String str2;
        synchronized (jVar) {
            try {
                s sVar2 = new s();
                int i3 = 0;
                String str3 = null;
                while (true) {
                    int read = sVar.read();
                    if (read >= 0) {
                        char c3 = (char) read;
                        if (c3 == '%') {
                            int read2 = sVar.read();
                            int read3 = sVar.read();
                            if (read2 >= 0) {
                                if (read3 >= 0) {
                                    sVar2.a((byte) ((p.b((byte) read2) << 4) + p.b((byte) read3)));
                                }
                            }
                        } else if (c3 == '&') {
                            if (sVar2.f6369a.length() == 0) {
                                str2 = "";
                            } else {
                                str2 = sVar2.f6369a.toString();
                            }
                            sVar2.b();
                            if (str3 != null) {
                                jVar.b(str2, str3);
                            } else if (str2 != null && str2.length() > 0) {
                                jVar.b("", str2);
                            }
                            str3 = null;
                        } else if (c3 != '+') {
                            if (c3 == '=') {
                                if (str3 == null) {
                                    str3 = sVar2.f6369a.toString();
                                    sVar2.b();
                                }
                            }
                            sVar2.a((byte) read);
                        } else {
                            sVar2.a((byte) 32);
                        }
                        if (i2 >= 0) {
                            i3++;
                            if (i3 > i2) {
                                throw new IllegalStateException("Form too large");
                            }
                        }
                    } else if (str3 != null) {
                        if (sVar2.f6369a.length() == 0) {
                            str = "";
                        } else {
                            str = sVar2.f6369a.toString();
                        }
                        sVar2.b();
                        jVar.b(str, str3);
                    } else if (sVar2.f6369a.length() > 0) {
                        jVar.b("", sVar2.f6369a.toString());
                    }
                }
            } finally {
            }
        }
    }

    public static void w(byte[] bArr, int i2, int i3, j jVar, s sVar) {
        String str;
        String str2;
        synchronized (jVar) {
            int i4 = i3 + i2;
            String str3 = null;
            while (i2 < i4) {
                try {
                    byte b3 = bArr[i2];
                    char c3 = (char) (b3 & UnsignedBytes.MAX_VALUE);
                    if (c3 == '%') {
                        int i5 = i2 + 2;
                        if (i5 < i4) {
                            sVar.a((byte) ((p.b(bArr[i2 + 1]) << 4) + p.b(bArr[i5])));
                            i2 = i5;
                        }
                    } else if (c3 == '&') {
                        if (sVar.f6369a.length() == 0) {
                            str2 = "";
                        } else {
                            str2 = sVar.f6369a.toString();
                        }
                        sVar.b();
                        if (str3 != null) {
                            jVar.b(str2, str3);
                        } else if (str2 != null && str2.length() > 0) {
                            jVar.b("", str2);
                        }
                        str3 = null;
                    } else if (c3 != '+') {
                        if (c3 == '=') {
                            if (str3 == null) {
                                str3 = sVar.f6369a.toString();
                                sVar.b();
                            }
                        }
                        sVar.a(b3);
                    } else {
                        sVar.a((byte) 32);
                    }
                    i2++;
                } finally {
                }
            }
            if (str3 != null) {
                if (sVar.f6369a.length() == 0) {
                    str = "";
                } else {
                    str = sVar.f6369a.toString();
                }
                sVar.b();
                jVar.b(str, str3);
            } else if (sVar.f6369a.length() > 0) {
                jVar.b("", sVar.f6369a.toString());
            }
        }
    }
}
