package c2;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.common.base.Ascii;
import java.util.NoSuchElementException;
import java.util.StringTokenizer;

public final class k extends StringTokenizer {

    /* renamed from: a  reason: collision with root package name */
    public final String f6334a;

    /* renamed from: b  reason: collision with root package name */
    public String f6335b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f6336c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f6337d;

    /* renamed from: e  reason: collision with root package name */
    public final StringBuffer f6338e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f6339f = false;
    public int g = 0;

    /* renamed from: h  reason: collision with root package name */
    public int f6340h = 0;

    /* renamed from: i  reason: collision with root package name */
    public final boolean f6341i = true;

    /* renamed from: j  reason: collision with root package name */
    public final boolean f6342j = true;

    public k(String str, String str2, boolean z2) {
        super("");
        int i2;
        this.f6334a = str;
        this.f6335b = str2;
        this.f6337d = false;
        this.f6336c = z2;
        if (str2.indexOf(39) >= 0 || this.f6335b.indexOf(34) >= 0) {
            StringBuffer stringBuffer = new StringBuffer("Can't use quotes as delimiters: ");
            stringBuffer.append(this.f6335b);
            throw new Error(stringBuffer.toString());
        }
        if (str.length() > 1024) {
            i2 = UserVerificationMethods.USER_VERIFY_NONE;
        } else {
            i2 = str.length() / 2;
        }
        this.f6338e = new StringBuffer(i2);
    }

    /* JADX WARNING: CFG modification limit reached, blocks count: 192 */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x006c, code lost:
        r0.append(r2);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String a(java.lang.String r9) {
        /*
            java.lang.String r0 = ";= "
            r1 = 0
            if (r9 != 0) goto L_0x0006
            return r1
        L_0x0006:
            int r2 = r9.length()
            if (r2 != 0) goto L_0x000f
            java.lang.String r9 = "\"\""
            return r9
        L_0x000f:
            r2 = 0
            r3 = r2
        L_0x0011:
            int r4 = r9.length()
            if (r3 >= r4) goto L_0x00f4
            char r4 = r9.charAt(r3)
            r5 = 34
            r6 = 92
            if (r4 == r6) goto L_0x0037
            if (r4 == r5) goto L_0x0037
            r7 = 39
            if (r4 == r7) goto L_0x0037
            boolean r7 = java.lang.Character.isWhitespace(r4)
            if (r7 != 0) goto L_0x0037
            int r4 = r0.indexOf(r4)
            if (r4 < 0) goto L_0x0034
            goto L_0x0037
        L_0x0034:
            int r3 = r3 + 1
            goto L_0x0011
        L_0x0037:
            java.lang.StringBuffer r0 = new java.lang.StringBuffer
            int r3 = r9.length()
            int r3 = r3 + 8
            r0.<init>(r3)
            monitor-enter(r0)
            r0.append(r5)     // Catch:{ all -> 0x0070 }
            r3 = r2
        L_0x0047:
            int r4 = r9.length()     // Catch:{ all -> 0x0070 }
            r7 = 13
            r8 = 12
            if (r3 >= r4) goto L_0x00af
            char r4 = r9.charAt(r3)     // Catch:{ all -> 0x0070 }
            if (r4 == r8) goto L_0x00a5
            if (r4 == r7) goto L_0x009b
            if (r4 == r5) goto L_0x0091
            if (r4 == r6) goto L_0x0087
            switch(r4) {
                case 8: goto L_0x007d;
                case 9: goto L_0x0073;
                case 10: goto L_0x0063;
                default: goto L_0x0060;
            }     // Catch:{ all -> 0x0070 }
        L_0x0060:
            int r3 = r3 + 1
            goto L_0x0047
        L_0x0063:
            char[] r1 = r9.toCharArray()     // Catch:{ all -> 0x0070 }
            r0.append(r1, r2, r3)     // Catch:{ all -> 0x0070 }
            java.lang.String r2 = "\\n"
        L_0x006c:
            r0.append(r2)     // Catch:{ all -> 0x0070 }
            goto L_0x00af
        L_0x0070:
            r9 = move-exception
            goto L_0x00f2
        L_0x0073:
            char[] r1 = r9.toCharArray()     // Catch:{ all -> 0x0070 }
            r0.append(r1, r2, r3)     // Catch:{ all -> 0x0070 }
            java.lang.String r2 = "\\t"
            goto L_0x006c
        L_0x007d:
            char[] r1 = r9.toCharArray()     // Catch:{ all -> 0x0070 }
            r0.append(r1, r2, r3)     // Catch:{ all -> 0x0070 }
            java.lang.String r2 = "\\b"
            goto L_0x006c
        L_0x0087:
            char[] r1 = r9.toCharArray()     // Catch:{ all -> 0x0070 }
            r0.append(r1, r2, r3)     // Catch:{ all -> 0x0070 }
            java.lang.String r2 = "\\\\"
            goto L_0x006c
        L_0x0091:
            char[] r1 = r9.toCharArray()     // Catch:{ all -> 0x0070 }
            r0.append(r1, r2, r3)     // Catch:{ all -> 0x0070 }
            java.lang.String r2 = "\\\""
            goto L_0x006c
        L_0x009b:
            char[] r1 = r9.toCharArray()     // Catch:{ all -> 0x0070 }
            r0.append(r1, r2, r3)     // Catch:{ all -> 0x0070 }
            java.lang.String r2 = "\\r"
            goto L_0x006c
        L_0x00a5:
            char[] r1 = r9.toCharArray()     // Catch:{ all -> 0x0070 }
            r0.append(r1, r2, r3)     // Catch:{ all -> 0x0070 }
            java.lang.String r2 = "\\f"
            goto L_0x006c
        L_0x00af:
            if (r1 != 0) goto L_0x00e6
            r0.append(r9)     // Catch:{ all -> 0x0070 }
            goto L_0x00e9
        L_0x00b5:
            int r1 = r9.length()     // Catch:{ all -> 0x0070 }
            if (r3 >= r1) goto L_0x00e9
            char r1 = r9.charAt(r3)     // Catch:{ all -> 0x0070 }
            if (r1 == r8) goto L_0x00e3
            if (r1 == r7) goto L_0x00e0
            if (r1 == r5) goto L_0x00dd
            if (r1 == r6) goto L_0x00da
            switch(r1) {
                case 8: goto L_0x00d7;
                case 9: goto L_0x00d4;
                case 10: goto L_0x00ce;
                default: goto L_0x00ca;
            }     // Catch:{ all -> 0x0070 }
        L_0x00ca:
            r0.append(r1)     // Catch:{ all -> 0x0070 }
            goto L_0x00e6
        L_0x00ce:
            java.lang.String r1 = "\\n"
        L_0x00d0:
            r0.append(r1)     // Catch:{ all -> 0x0070 }
            goto L_0x00e6
        L_0x00d4:
            java.lang.String r1 = "\\t"
            goto L_0x00d0
        L_0x00d7:
            java.lang.String r1 = "\\b"
            goto L_0x00d0
        L_0x00da:
            java.lang.String r1 = "\\\\"
            goto L_0x00d0
        L_0x00dd:
            java.lang.String r1 = "\\\""
            goto L_0x00d0
        L_0x00e0:
            java.lang.String r1 = "\\r"
            goto L_0x00d0
        L_0x00e3:
            java.lang.String r1 = "\\f"
            goto L_0x00d0
        L_0x00e6:
            int r3 = r3 + 1
            goto L_0x00b5
        L_0x00e9:
            r0.append(r5)     // Catch:{ all -> 0x0070 }
            monitor-exit(r0)     // Catch:{ all -> 0x0070 }
            java.lang.String r9 = r0.toString()
            return r9
        L_0x00f2:
            monitor-exit(r0)     // Catch:{ all -> 0x0070 }
            throw r9
        L_0x00f4:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: c2.k.a(java.lang.String):java.lang.String");
    }

    public static String b(String str) {
        char charAt;
        String stringBuffer;
        if (str == null) {
            return null;
        }
        if (str.length() < 2 || (charAt = str.charAt(0)) != str.charAt(str.length() - 1) || (charAt != '\"' && charAt != '\'')) {
            return str;
        }
        StringBuffer stringBuffer2 = new StringBuffer(str.length() - 2);
        synchronized (stringBuffer2) {
            boolean z2 = false;
            int i2 = 1;
            while (i2 < str.length() - 1) {
                try {
                    char charAt2 = str.charAt(i2);
                    if (z2) {
                        if (charAt2 == 'b') {
                            stringBuffer2.append(8);
                        } else if (charAt2 == 'f') {
                            stringBuffer2.append(12);
                        } else if (charAt2 == 'n') {
                            stringBuffer2.append(10);
                        } else if (charAt2 == 'r') {
                            stringBuffer2.append(13);
                        } else if (charAt2 == 't') {
                            stringBuffer2.append(9);
                        } else if (charAt2 != 'u') {
                            stringBuffer2.append(charAt2);
                        } else {
                            int b3 = (p.b((byte) str.charAt(i2)) << Ascii.CAN) + (p.b((byte) str.charAt(i2 + 1)) << Ascii.DLE);
                            int i3 = i2 + 3;
                            i2 += 4;
                            stringBuffer2.append((char) (b3 + (p.b((byte) str.charAt(i2 + 2)) << 8) + p.b((byte) str.charAt(i3))));
                        }
                        z2 = false;
                    } else if (charAt2 == '\\') {
                        z2 = true;
                    } else {
                        stringBuffer2.append(charAt2);
                    }
                    i2++;
                } finally {
                }
            }
            stringBuffer = stringBuffer2.toString();
        }
        return stringBuffer;
    }

    public final int countTokens() {
        return -1;
    }

    public final boolean hasMoreElements() {
        return hasMoreTokens();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0047, code lost:
        if (r12 != false) goto L_0x0049;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0049, code lost:
        r13.append(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0050, code lost:
        if (r12 != false) goto L_0x0052;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0052, code lost:
        r13.append(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0055, code lost:
        r3 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0062, code lost:
        if (r12 != false) goto L_0x0049;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0067, code lost:
        if (r12 != false) goto L_0x0052;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x0082, code lost:
        if (r12 != false) goto L_0x0084;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0084, code lost:
        r13.append(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x0087, code lost:
        r2 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x008d, code lost:
        if (r12 != false) goto L_0x008f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x008f, code lost:
        r13.append(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0092, code lost:
        r2 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x00a9, code lost:
        if (r12 != false) goto L_0x0084;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x00b0, code lost:
        if (r12 != false) goto L_0x008f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean hasMoreTokens() {
        /*
            r15 = this;
            boolean r0 = r15.f6339f
            r1 = 1
            if (r0 == 0) goto L_0x0006
            return r1
        L_0x0006:
            int r0 = r15.g
            r15.f6340h = r0
            r0 = 0
            r2 = r0
            r3 = r2
        L_0x000d:
            int r4 = r15.g
            java.lang.String r5 = r15.f6334a
            int r6 = r5.length()
            if (r4 >= r6) goto L_0x00b9
            int r4 = r15.g
            int r6 = r4 + 1
            r15.g = r6
            char r4 = r5.charAt(r4)
            boolean r5 = r15.f6341i
            boolean r6 = r15.f6342j
            boolean r7 = r15.f6337d
            r8 = 39
            r9 = 34
            r10 = 3
            r11 = 2
            boolean r12 = r15.f6336c
            java.lang.StringBuffer r13 = r15.f6338e
            if (r2 == 0) goto L_0x0095
            if (r2 == r1) goto L_0x006a
            r5 = 92
            if (r2 == r11) goto L_0x005b
            if (r2 == r10) goto L_0x003c
            goto L_0x000d
        L_0x003c:
            r15.f6339f = r1
            if (r3 == 0) goto L_0x0045
        L_0x0040:
            r13.append(r4)
            r3 = r0
            goto L_0x000d
        L_0x0045:
            if (r4 != r9) goto L_0x004e
            if (r12 == 0) goto L_0x004c
        L_0x0049:
            r13.append(r4)
        L_0x004c:
            r2 = r1
            goto L_0x000d
        L_0x004e:
            if (r4 != r5) goto L_0x0057
            if (r12 == 0) goto L_0x0055
        L_0x0052:
            r13.append(r4)
        L_0x0055:
            r3 = r1
            goto L_0x000d
        L_0x0057:
            r13.append(r4)
            goto L_0x000d
        L_0x005b:
            r15.f6339f = r1
            if (r3 == 0) goto L_0x0060
            goto L_0x0040
        L_0x0060:
            if (r4 != r8) goto L_0x0065
            if (r12 == 0) goto L_0x004c
            goto L_0x0049
        L_0x0065:
            if (r4 != r5) goto L_0x0057
            if (r12 == 0) goto L_0x0055
            goto L_0x0052
        L_0x006a:
            r15.f6339f = r1
            java.lang.String r14 = r15.f6335b
            int r14 = r14.indexOf(r4)
            if (r14 < 0) goto L_0x007e
            if (r7 == 0) goto L_0x007b
            int r0 = r15.g
            int r0 = r0 - r1
            r15.g = r0
        L_0x007b:
            boolean r0 = r15.f6339f
            return r0
        L_0x007e:
            if (r4 != r8) goto L_0x0089
            if (r6 == 0) goto L_0x0089
            if (r12 == 0) goto L_0x0087
        L_0x0084:
            r13.append(r4)
        L_0x0087:
            r2 = r11
            goto L_0x000d
        L_0x0089:
            if (r4 != r9) goto L_0x0057
            if (r5 == 0) goto L_0x0057
            if (r12 == 0) goto L_0x0092
        L_0x008f:
            r13.append(r4)
        L_0x0092:
            r2 = r10
            goto L_0x000d
        L_0x0095:
            java.lang.String r14 = r15.f6335b
            int r14 = r14.indexOf(r4)
            if (r14 < 0) goto L_0x00a5
            if (r7 == 0) goto L_0x000d
            r13.append(r4)
            r15.f6339f = r1
            return r1
        L_0x00a5:
            if (r4 != r8) goto L_0x00ac
            if (r6 == 0) goto L_0x00ac
            if (r12 == 0) goto L_0x0087
            goto L_0x0084
        L_0x00ac:
            if (r4 != r9) goto L_0x00b3
            if (r5 == 0) goto L_0x00b3
            if (r12 == 0) goto L_0x0092
            goto L_0x008f
        L_0x00b3:
            r13.append(r4)
            r15.f6339f = r1
            goto L_0x004c
        L_0x00b9:
            boolean r0 = r15.f6339f
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: c2.k.hasMoreTokens():boolean");
    }

    public final Object nextElement() {
        return nextToken();
    }

    public final String nextToken() {
        StringBuffer stringBuffer;
        if (!hasMoreTokens() || (stringBuffer = this.f6338e) == null) {
            throw new NoSuchElementException();
        }
        String stringBuffer2 = stringBuffer.toString();
        stringBuffer.setLength(0);
        this.f6339f = false;
        return stringBuffer2;
    }

    public final String nextToken(String str) {
        this.f6335b = str;
        this.g = this.f6340h;
        this.f6338e.setLength(0);
        this.f6339f = false;
        return nextToken();
    }
}
