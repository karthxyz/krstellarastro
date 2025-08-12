package i0;

import f1.g;
import java.util.ArrayList;
import java.util.List;
import l1.k;

/* renamed from: i0.d  reason: case insensitive filesystem */
public final class C0345d {

    /* renamed from: a  reason: collision with root package name */
    public final String f5093a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f5094b;

    /* renamed from: c  reason: collision with root package name */
    public final List f5095c;

    /* renamed from: d  reason: collision with root package name */
    public final List f5096d;

    public C0345d(String str, boolean z2, List list, List list2) {
        g.e(list, "columns");
        g.e(list2, "orders");
        this.f5093a = str;
        this.f5094b = z2;
        this.f5095c = list;
        this.f5096d = list2;
        boolean isEmpty = list2.isEmpty();
        ArrayList arrayList = list2;
        if (isEmpty) {
            int size = list.size();
            ArrayList arrayList2 = new ArrayList(size);
            for (int i2 = 0; i2 < size; i2++) {
                arrayList2.add("ASC");
            }
            arrayList = arrayList2;
        }
        this.f5096d = arrayList;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x000a, code lost:
        r4 = (i0.C0345d) r4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r4) {
        /*
            r3 = this;
            if (r3 != r4) goto L_0x0004
            r4 = 1
            return r4
        L_0x0004:
            boolean r0 = r4 instanceof i0.C0345d
            r1 = 0
            if (r0 != 0) goto L_0x000a
            return r1
        L_0x000a:
            i0.d r4 = (i0.C0345d) r4
            boolean r0 = r4.f5094b
            boolean r2 = r3.f5094b
            if (r2 == r0) goto L_0x0013
            return r1
        L_0x0013:
            java.util.List r0 = r3.f5095c
            java.util.List r2 = r4.f5095c
            boolean r0 = f1.g.a(r0, r2)
            if (r0 != 0) goto L_0x001e
            return r1
        L_0x001e:
            java.util.List r0 = r3.f5096d
            java.util.List r2 = r4.f5096d
            boolean r0 = f1.g.a(r0, r2)
            if (r0 != 0) goto L_0x0029
            return r1
        L_0x0029:
            java.lang.String r0 = r3.f5093a
            java.lang.String r1 = "index_"
            boolean r2 = l1.k.Q(r0, r1)
            java.lang.String r4 = r4.f5093a
            if (r2 == 0) goto L_0x003a
            boolean r4 = l1.k.Q(r4, r1)
            goto L_0x003e
        L_0x003a:
            boolean r4 = f1.g.a(r0, r4)
        L_0x003e:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: i0.C0345d.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int i2;
        String str = this.f5093a;
        if (k.Q(str, "index_")) {
            i2 = -1184239155;
        } else {
            i2 = str.hashCode();
        }
        int hashCode = this.f5095c.hashCode();
        return this.f5096d.hashCode() + ((hashCode + (((i2 * 31) + (this.f5094b ? 1 : 0)) * 31)) * 31);
    }

    public final String toString() {
        return "Index{name='" + this.f5093a + "', unique=" + this.f5094b + ", columns=" + this.f5095c + ", orders=" + this.f5096d + "'}";
    }
}
