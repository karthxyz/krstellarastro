package t0;

import K1.C0512d;
import U0.f;
import f1.g;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/* renamed from: t0.i  reason: case insensitive filesystem */
public final class C0413i {

    /* renamed from: b  reason: collision with root package name */
    public static final C0413i f5477b;

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f5478a;

    static {
        C0413i iVar = new C0413i(new LinkedHashMap());
        C0512d.H(iVar);
        f5477b = iVar;
    }

    public C0413i(LinkedHashMap linkedHashMap) {
        g.e(linkedHashMap, "values");
        this.f5478a = new HashMap(linkedHashMap);
    }

    /* JADX WARNING: type inference failed for: r3v3, types: [java.io.DataInputStream, java.io.Closeable] */
    /* JADX WARNING: type inference failed for: r3v4, types: [java.io.Closeable] */
    /* JADX WARNING: type inference failed for: r3v5, types: [java.io.Closeable, java.io.ObjectInputStream] */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0065, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:?, code lost:
        C0.f.l(r3, r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0069, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x0091, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:?, code lost:
        C0.f.l(r3, r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x0095, code lost:
        throw r2;
     */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x003c A[Catch:{ IOException | ClassNotFoundException -> 0x0060 }] */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x006a A[Catch:{ IOException | ClassNotFoundException -> 0x0060 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final t0.C0413i a(byte[] r8) {
        /*
            java.lang.String r0 = "Error in Data#fromByteArray: "
            java.lang.String r1 = "bytes"
            f1.g.e(r8, r1)
            int r1 = r8.length
            r2 = 10240(0x2800, float:1.4349E-41)
            if (r1 > r2) goto L_0x00a5
            int r1 = r8.length
            if (r1 != 0) goto L_0x0013
            t0.i r8 = f5477b
            goto L_0x00a4
        L_0x0013:
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            java.io.ByteArrayInputStream r2 = new java.io.ByteArrayInputStream     // Catch:{ IOException -> 0x0062, ClassNotFoundException -> 0x0060 }
            r2.<init>(r8)     // Catch:{ IOException -> 0x0062, ClassNotFoundException -> 0x0060 }
            r8 = 2
            byte[] r8 = new byte[r8]     // Catch:{ IOException -> 0x0062, ClassNotFoundException -> 0x0060 }
            r2.read(r8)     // Catch:{ IOException -> 0x0062, ClassNotFoundException -> 0x0060 }
            r3 = -21267(0xffffffffffffaced, float:NaN)
            byte r3 = (byte) r3     // Catch:{ IOException -> 0x0062, ClassNotFoundException -> 0x0060 }
            r4 = 16777132(0xffffac, float:2.350977E-38)
            byte r4 = (byte) r4     // Catch:{ IOException -> 0x0062, ClassNotFoundException -> 0x0060 }
            r5 = 0
            byte r6 = r8[r5]     // Catch:{ IOException -> 0x0062, ClassNotFoundException -> 0x0060 }
            if (r6 != r4) goto L_0x0035
            r4 = 1
            byte r8 = r8[r4]     // Catch:{ IOException -> 0x0062, ClassNotFoundException -> 0x0060 }
            if (r8 != r3) goto L_0x0035
            goto L_0x0036
        L_0x0035:
            r4 = r5
        L_0x0036:
            r2.reset()     // Catch:{ IOException -> 0x0062, ClassNotFoundException -> 0x0060 }
            r8 = 0
            if (r4 == 0) goto L_0x006a
            java.io.ObjectInputStream r3 = new java.io.ObjectInputStream     // Catch:{ IOException -> 0x0062, ClassNotFoundException -> 0x0060 }
            r3.<init>(r2)     // Catch:{ IOException -> 0x0062, ClassNotFoundException -> 0x0060 }
            int r2 = r3.readInt()     // Catch:{ all -> 0x005a }
        L_0x0045:
            if (r5 >= r2) goto L_0x005c
            java.lang.String r4 = r3.readUTF()     // Catch:{ all -> 0x005a }
            java.lang.String r6 = "readUTF()"
            f1.g.d(r4, r6)     // Catch:{ all -> 0x005a }
            java.lang.Object r6 = r3.readObject()     // Catch:{ all -> 0x005a }
            r1.put(r4, r6)     // Catch:{ all -> 0x005a }
            int r5 = r5 + 1
            goto L_0x0045
        L_0x005a:
            r8 = move-exception
            goto L_0x0064
        L_0x005c:
            C0.f.l(r3, r8)     // Catch:{ IOException -> 0x0062, ClassNotFoundException -> 0x0060 }
            goto L_0x009f
        L_0x0060:
            r8 = move-exception
            goto L_0x0096
        L_0x0062:
            r8 = move-exception
            goto L_0x0096
        L_0x0064:
            throw r8     // Catch:{ all -> 0x0065 }
        L_0x0065:
            r2 = move-exception
            C0.f.l(r3, r8)     // Catch:{ IOException -> 0x0062, ClassNotFoundException -> 0x0060 }
            throw r2     // Catch:{ IOException -> 0x0062, ClassNotFoundException -> 0x0060 }
        L_0x006a:
            java.io.DataInputStream r3 = new java.io.DataInputStream     // Catch:{ IOException -> 0x0062, ClassNotFoundException -> 0x0060 }
            r3.<init>(r2)     // Catch:{ IOException -> 0x0062, ClassNotFoundException -> 0x0060 }
            K1.C0512d.k(r3)     // Catch:{ all -> 0x008f }
            int r2 = r3.readInt()     // Catch:{ all -> 0x008f }
        L_0x0076:
            if (r5 >= r2) goto L_0x005c
            byte r4 = r3.readByte()     // Catch:{ all -> 0x008f }
            java.io.Serializable r4 = K1.C0512d.l(r3, r4)     // Catch:{ all -> 0x008f }
            java.lang.String r6 = r3.readUTF()     // Catch:{ all -> 0x008f }
            java.lang.String r7 = "key"
            f1.g.d(r6, r7)     // Catch:{ all -> 0x008f }
            r1.put(r6, r4)     // Catch:{ all -> 0x008f }
            int r5 = r5 + 1
            goto L_0x0076
        L_0x008f:
            r8 = move-exception
            throw r8     // Catch:{ all -> 0x0091 }
        L_0x0091:
            r2 = move-exception
            C0.f.l(r3, r8)     // Catch:{ IOException -> 0x0062, ClassNotFoundException -> 0x0060 }
            throw r2     // Catch:{ IOException -> 0x0062, ClassNotFoundException -> 0x0060 }
        L_0x0096:
            java.lang.String r2 = t0.C0414j.f5479a
            t0.x r3 = t0.x.e()
            r3.d(r2, r0, r8)
        L_0x009f:
            t0.i r8 = new t0.i
            r8.<init>((java.util.LinkedHashMap) r1)
        L_0x00a4:
            return r8
        L_0x00a5:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "Data cannot occupy more than 10240 bytes when serialized"
            java.lang.String r0 = r0.toString()
            r8.<init>(r0)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: t0.C0413i.a(byte[]):t0.i");
    }

    public final boolean b(String str) {
        Object obj = this.f5478a.get(str);
        if (obj != null) {
            if (String.class.isAssignableFrom(obj.getClass())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:29:0x0062 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x002d A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r9) {
        /*
            r8 = this;
            r0 = 1
            if (r8 != r9) goto L_0x0004
            return r0
        L_0x0004:
            r1 = 0
            if (r9 == 0) goto L_0x0064
            java.lang.Class r2 = r9.getClass()
            java.lang.Class<t0.i> r3 = t0.C0413i.class
            boolean r2 = f1.g.a(r3, r2)
            if (r2 != 0) goto L_0x0014
            goto L_0x0064
        L_0x0014:
            t0.i r9 = (t0.C0413i) r9
            java.util.HashMap r2 = r8.f5478a
            java.util.Set r3 = r2.keySet()
            java.util.HashMap r9 = r9.f5478a
            java.util.Set r4 = r9.keySet()
            boolean r4 = f1.g.a(r3, r4)
            if (r4 != 0) goto L_0x0029
            return r1
        L_0x0029:
            java.util.Iterator r3 = r3.iterator()
        L_0x002d:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0063
            java.lang.Object r4 = r3.next()
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r5 = r2.get(r4)
            java.lang.Object r4 = r9.get(r4)
            if (r5 == 0) goto L_0x005f
            if (r4 != 0) goto L_0x0046
            goto L_0x005f
        L_0x0046:
            boolean r6 = r5 instanceof java.lang.Object[]
            if (r6 == 0) goto L_0x0058
            r6 = r5
            java.lang.Object[] r6 = (java.lang.Object[]) r6
            boolean r7 = r4 instanceof java.lang.Object[]
            if (r7 == 0) goto L_0x0058
            java.lang.Object[] r4 = (java.lang.Object[]) r4
            boolean r4 = U0.e.F(r6, r4)
            goto L_0x005c
        L_0x0058:
            boolean r4 = f1.g.a(r5, r4)
        L_0x005c:
            if (r4 != 0) goto L_0x002d
            goto L_0x0062
        L_0x005f:
            if (r5 != r4) goto L_0x0062
            goto L_0x002d
        L_0x0062:
            return r1
        L_0x0063:
            return r0
        L_0x0064:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: t0.C0413i.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int i2;
        int i3 = 0;
        for (Map.Entry entry : this.f5478a.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof Object[]) {
                i2 = Objects.hashCode(entry.getKey()) ^ Arrays.deepHashCode((Object[]) value);
            } else {
                i2 = entry.hashCode();
            }
            i3 += i2;
        }
        return i3 * 31;
    }

    public final String toString() {
        String str = "Data {" + f.O(this.f5478a.entrySet(), (String) null, C0412h.f5476d, 31) + "}";
        g.d(str, "StringBuilder().apply(builderAction).toString()");
        return str;
    }

    public C0413i(C0413i iVar) {
        g.e(iVar, "other");
        this.f5478a = new HashMap(iVar.f5478a);
    }
}
