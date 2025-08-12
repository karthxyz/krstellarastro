package c2;

import java.util.Map;

public final class l implements Map.Entry {

    /* renamed from: c  reason: collision with root package name */
    public char[] f6343c;

    /* renamed from: d  reason: collision with root package name */
    public char[] f6344d;

    /* renamed from: f  reason: collision with root package name */
    public l f6345f;
    public l[] g;

    /* renamed from: i  reason: collision with root package name */
    public String f6346i;

    /* renamed from: j  reason: collision with root package name */
    public Object f6347j;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v7, resolved type: c2.l[]} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v2, resolved type: java.lang.Object[]} */
    /* JADX WARNING: type inference failed for: r0v0, types: [c2.l, java.lang.Object] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(c2.n r6, int r7) {
        /*
            r5 = this;
            c2.l r0 = new c2.l
            r0.<init>()
            char[] r1 = r5.f6343c
            int r2 = r1.length
            int r2 = r2 - r7
            char[] r3 = new char[r7]
            r5.f6343c = r3
            char[] r3 = new char[r2]
            r0.f6343c = r3
            char[] r3 = r5.f6343c
            r4 = 0
            java.lang.System.arraycopy(r1, r4, r3, r4, r7)
            char[] r3 = r0.f6343c
            java.lang.System.arraycopy(r1, r7, r3, r4, r2)
            char[] r1 = r5.f6344d
            if (r1 == 0) goto L_0x0032
            char[] r3 = new char[r7]
            r5.f6344d = r3
            char[] r3 = new char[r2]
            r0.f6344d = r3
            char[] r3 = r5.f6344d
            java.lang.System.arraycopy(r1, r4, r3, r4, r7)
            char[] r3 = r0.f6344d
            java.lang.System.arraycopy(r1, r7, r3, r4, r2)
        L_0x0032:
            java.lang.String r7 = r5.f6346i
            r0.f6346i = r7
            java.lang.Object r7 = r5.f6347j
            r0.f6347j = r7
            r7 = 0
            r5.f6346i = r7
            r5.f6347j = r7
            java.util.HashSet r7 = r6.f6353j
            boolean r7 = r7.remove(r5)
            if (r7 == 0) goto L_0x004c
            java.util.HashSet r7 = r6.f6353j
            r7.add(r0)
        L_0x004c:
            c2.l[] r7 = r5.g
            r0.g = r7
            int r6 = r6.f6349c
            c2.l[] r7 = new c2.l[r6]
            r5.g = r7
            char[] r1 = r0.f6343c
            char r1 = r1[r4]
            int r1 = r1 % r6
            r7[r1] = r0
            char[] r1 = r0.f6344d
            if (r1 == 0) goto L_0x006a
            char r1 = r1[r4]
            int r1 = r1 % r6
            r6 = r7[r1]
            if (r6 == r0) goto L_0x006a
            r7[r1] = r0
        L_0x006a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: c2.l.a(c2.n, int):void");
    }

    public final void b(StringBuffer stringBuffer) {
        stringBuffer.append("{[");
        if (this.f6343c != null) {
            int i2 = 0;
            while (true) {
                char[] cArr = this.f6343c;
                if (i2 >= cArr.length) {
                    break;
                }
                stringBuffer.append(cArr[i2]);
                i2++;
            }
        } else {
            stringBuffer.append('-');
        }
        stringBuffer.append(':');
        stringBuffer.append(this.f6346i);
        stringBuffer.append('=');
        stringBuffer.append(this.f6347j);
        stringBuffer.append(']');
        if (this.g != null) {
            for (l lVar : this.g) {
                stringBuffer.append('|');
                if (lVar != null) {
                    lVar.b(stringBuffer);
                } else {
                    stringBuffer.append("-");
                }
            }
        }
        stringBuffer.append('}');
        if (this.f6345f != null) {
            stringBuffer.append(",\n");
            this.f6345f.b(stringBuffer);
        }
    }

    public final Object getKey() {
        return this.f6346i;
    }

    public final Object getValue() {
        return this.f6347j;
    }

    public final Object setValue(Object obj) {
        Object obj2 = this.f6347j;
        this.f6347j = obj;
        return obj2;
    }

    public final String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        synchronized (stringBuffer) {
            b(stringBuffer);
        }
        return stringBuffer.toString();
    }
}
