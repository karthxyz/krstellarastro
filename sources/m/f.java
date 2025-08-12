package m;

import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

public class f implements Iterable {

    /* renamed from: c  reason: collision with root package name */
    public c f5246c;

    /* renamed from: d  reason: collision with root package name */
    public c f5247d;

    /* renamed from: f  reason: collision with root package name */
    public final WeakHashMap f5248f = new WeakHashMap();
    public int g = 0;

    public c a(Object obj) {
        c cVar = this.f5246c;
        while (cVar != null && !cVar.f5240c.equals(obj)) {
            cVar = cVar.f5242f;
        }
        return cVar;
    }

    public Object b(Object obj) {
        c a3 = a(obj);
        if (a3 == null) {
            return null;
        }
        this.g--;
        WeakHashMap weakHashMap = this.f5248f;
        if (!weakHashMap.isEmpty()) {
            for (e a4 : weakHashMap.keySet()) {
                a4.a(a3);
            }
        }
        c cVar = a3.g;
        c cVar2 = a3.f5242f;
        if (cVar != null) {
            cVar.f5242f = cVar2;
        } else {
            this.f5246c = cVar2;
        }
        c cVar3 = a3.f5242f;
        if (cVar3 != null) {
            cVar3.g = cVar;
        } else {
            this.f5247d = cVar;
        }
        a3.f5242f = null;
        a3.g = null;
        return a3.f5241d;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0048, code lost:
        if (r3.hasNext() != false) goto L_0x0053;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0050, code lost:
        if (((m.b) r7).hasNext() != false) goto L_0x0053;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:?, code lost:
        return false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:?, code lost:
        return true;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            r0 = 1
            if (r7 != r6) goto L_0x0004
            return r0
        L_0x0004:
            boolean r1 = r7 instanceof m.f
            r2 = 0
            if (r1 != 0) goto L_0x000a
            return r2
        L_0x000a:
            m.f r7 = (m.f) r7
            int r1 = r6.g
            int r3 = r7.g
            if (r1 == r3) goto L_0x0013
            return r2
        L_0x0013:
            java.util.Iterator r1 = r6.iterator()
            java.util.Iterator r7 = r7.iterator()
        L_0x001b:
            r3 = r1
            m.b r3 = (m.b) r3
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x0044
            r4 = r7
            m.b r4 = (m.b) r4
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L_0x0044
            java.lang.Object r3 = r3.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r4 = r4.next()
            if (r3 != 0) goto L_0x003b
            if (r4 != 0) goto L_0x0043
        L_0x003b:
            if (r3 == 0) goto L_0x001b
            boolean r3 = r3.equals(r4)
            if (r3 != 0) goto L_0x001b
        L_0x0043:
            return r2
        L_0x0044:
            boolean r1 = r3.hasNext()
            if (r1 != 0) goto L_0x0053
            m.b r7 = (m.b) r7
            boolean r7 = r7.hasNext()
            if (r7 != 0) goto L_0x0053
            goto L_0x0054
        L_0x0053:
            r0 = r2
        L_0x0054:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: m.f.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        Iterator it = iterator();
        int i2 = 0;
        while (true) {
            b bVar = (b) it;
            if (!bVar.hasNext()) {
                return i2;
            }
            i2 += ((Map.Entry) bVar.next()).hashCode();
        }
    }

    public final Iterator iterator() {
        b bVar = new b(this.f5246c, this.f5247d, 0);
        this.f5248f.put(bVar, Boolean.FALSE);
        return bVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            b bVar = (b) it;
            if (bVar.hasNext()) {
                sb.append(((Map.Entry) bVar.next()).toString());
                if (bVar.hasNext()) {
                    sb.append(", ");
                }
            } else {
                sb.append("]");
                return sb.toString();
            }
        }
    }
}
