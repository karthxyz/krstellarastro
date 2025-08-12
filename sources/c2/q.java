package c2;

public abstract class q implements Cloneable {

    /* renamed from: c  reason: collision with root package name */
    public static final String f6367c = System.getProperty("org.mortbay.util.URI.charset", "UTF-8");

    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0070, code lost:
        if (r6.charAt(r9 - 1) == '.') goto L_0x0072;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x00b6, code lost:
        if (r6.charAt(r9 - 1) == '.') goto L_0x0072;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x00da, code lost:
        if (r6.charAt(r9 - 1) == '.') goto L_0x0072;
     */
    /* JADX WARNING: Removed duplicated region for block: B:104:0x0136  */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x0139  */
    /* JADX WARNING: Removed duplicated region for block: B:110:0x0145 A[LOOP:4: B:107:0x013d->B:110:0x0145, LOOP_END] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String b(java.lang.String r14) {
        /*
            if (r14 == 0) goto L_0x0155
            int r0 = r14.length()
            if (r0 != 0) goto L_0x000a
            goto L_0x0155
        L_0x000a:
            int r0 = r14.length()
            r1 = 47
            int r2 = r14.lastIndexOf(r1, r0)
        L_0x0014:
            r3 = 3
            r4 = 2
            r5 = 46
            if (r0 <= 0) goto L_0x0044
            int r6 = r0 - r2
            if (r6 == r4) goto L_0x0032
            if (r6 == r3) goto L_0x0021
            goto L_0x003a
        L_0x0021:
            int r6 = r2 + 1
            char r6 = r14.charAt(r6)
            if (r6 != r5) goto L_0x003a
            int r6 = r2 + 2
            char r6 = r14.charAt(r6)
            if (r6 == r5) goto L_0x0044
            goto L_0x003a
        L_0x0032:
            int r6 = r2 + 1
            char r6 = r14.charAt(r6)
            if (r6 == r5) goto L_0x0044
        L_0x003a:
            int r0 = r2 + -1
            int r0 = r14.lastIndexOf(r1, r0)
            r13 = r2
            r2 = r0
            r0 = r13
            goto L_0x0014
        L_0x0044:
            if (r2 < r0) goto L_0x0047
            return r14
        L_0x0047:
            java.lang.StringBuffer r6 = new java.lang.StringBuffer
            r6.<init>(r14)
            r14 = 0
            r7 = -1
            r8 = r14
            r9 = r7
            r10 = r9
        L_0x0051:
            if (r0 <= 0) goto L_0x0148
            int r11 = r0 - r2
            if (r11 == r4) goto L_0x00b9
            if (r11 == r3) goto L_0x0076
            if (r8 <= 0) goto L_0x012b
            int r8 = r8 + -1
            if (r8 != 0) goto L_0x012b
            if (r2 < 0) goto L_0x0063
            r10 = r2
            goto L_0x0064
        L_0x0063:
            r10 = r14
        L_0x0064:
            int r11 = r6.length()
            if (r9 != r11) goto L_0x012b
            int r11 = r9 + -1
            char r11 = r6.charAt(r11)
            if (r11 != r5) goto L_0x012b
        L_0x0072:
            int r10 = r10 + 1
            goto L_0x012b
        L_0x0076:
            int r11 = r2 + 1
            char r11 = r6.charAt(r11)
            if (r11 != r5) goto L_0x009d
            int r11 = r2 + 2
            char r11 = r6.charAt(r11)
            if (r11 == r5) goto L_0x0087
            goto L_0x009d
        L_0x0087:
            if (r9 >= 0) goto L_0x008a
            r9 = r0
        L_0x008a:
            int r8 = r8 + 1
            int r0 = r2 + -1
        L_0x008e:
            if (r0 < 0) goto L_0x0099
            char r10 = r6.charAt(r0)
            if (r10 == r1) goto L_0x0099
            int r0 = r0 + -1
            goto L_0x008e
        L_0x0099:
            r10 = r2
            r2 = r0
            r0 = r10
            goto L_0x0051
        L_0x009d:
            if (r8 <= 0) goto L_0x012b
            int r8 = r8 + -1
            if (r8 != 0) goto L_0x012b
            if (r2 < 0) goto L_0x00a7
            r10 = r2
            goto L_0x00a8
        L_0x00a7:
            r10 = r14
        L_0x00a8:
            if (r10 <= 0) goto L_0x012b
            int r11 = r6.length()
            if (r9 != r11) goto L_0x012b
            int r11 = r9 + -1
            char r11 = r6.charAt(r11)
            if (r11 != r5) goto L_0x012b
            goto L_0x0072
        L_0x00b9:
            int r11 = r2 + 1
            char r12 = r6.charAt(r11)
            if (r12 == r5) goto L_0x00dd
            if (r8 <= 0) goto L_0x012b
            int r8 = r8 + -1
            if (r8 != 0) goto L_0x012b
            if (r2 < 0) goto L_0x00cb
            r10 = r2
            goto L_0x00cc
        L_0x00cb:
            r10 = r14
        L_0x00cc:
            if (r10 <= 0) goto L_0x012b
            int r11 = r6.length()
            if (r9 != r11) goto L_0x012b
            int r11 = r9 + -1
            char r11 = r6.charAt(r11)
            if (r11 != r5) goto L_0x012b
            goto L_0x0072
        L_0x00dd:
            if (r2 >= 0) goto L_0x00f3
            int r12 = r6.length()
            if (r12 <= r4) goto L_0x00f3
            r12 = 1
            char r12 = r6.charAt(r12)
            if (r12 != r1) goto L_0x00f3
            char r12 = r6.charAt(r4)
            if (r12 != r1) goto L_0x00f3
            goto L_0x012b
        L_0x00f3:
            if (r9 >= 0) goto L_0x00f6
            r9 = r0
        L_0x00f6:
            if (r2 < 0) goto L_0x011c
            if (r2 != 0) goto L_0x0101
            char r10 = r6.charAt(r2)
            if (r10 != r1) goto L_0x0101
            goto L_0x011c
        L_0x0101:
            int r10 = r6.length()
            if (r0 != r10) goto L_0x0109
            r10 = r11
            goto L_0x010a
        L_0x0109:
            r10 = r2
        L_0x010a:
            int r0 = r2 + -1
        L_0x010c:
            if (r0 < 0) goto L_0x0117
            char r11 = r6.charAt(r0)
            if (r11 == r1) goto L_0x0117
            int r0 = r0 + -1
            goto L_0x010c
        L_0x0117:
            r13 = r2
            r2 = r0
            r0 = r13
            goto L_0x0051
        L_0x011c:
            int r10 = r6.length()
            if (r9 >= r10) goto L_0x012a
            char r10 = r6.charAt(r9)
            if (r10 != r1) goto L_0x012a
            int r9 = r9 + 1
        L_0x012a:
            r10 = r11
        L_0x012b:
            if (r8 > 0) goto L_0x013b
            if (r10 < 0) goto L_0x013b
            if (r9 < r10) goto L_0x013b
            r6.delete(r10, r9)
            if (r8 <= 0) goto L_0x0139
            r9 = r0
            r10 = r7
            goto L_0x013b
        L_0x0139:
            r9 = r7
            r10 = r9
        L_0x013b:
            int r0 = r2 + -1
        L_0x013d:
            if (r0 < 0) goto L_0x0117
            char r11 = r6.charAt(r0)
            if (r11 == r1) goto L_0x0117
            int r0 = r0 + -1
            goto L_0x013d
        L_0x0148:
            if (r8 <= 0) goto L_0x014c
            r14 = 0
            return r14
        L_0x014c:
            if (r9 < 0) goto L_0x0151
            r6.delete(r10, r9)
        L_0x0151:
            java.lang.String r14 = r6.toString()
        L_0x0155:
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: c2.q.b(java.lang.String):java.lang.String");
    }
}
