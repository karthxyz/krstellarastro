package l1;

import e1.p;
import f1.h;
import java.util.List;

public final class i extends h implements p {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ List f5232d;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ boolean f5233f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public i(List list, boolean z2) {
        super(2);
        this.f5232d = list;
        this.f5233f = z2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:45:0x00d0  */
    /* JADX WARNING: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object e(java.lang.Object r13, java.lang.Object r14) {
        /*
            r12 = this;
            java.lang.CharSequence r13 = (java.lang.CharSequence) r13
            java.lang.Number r14 = (java.lang.Number) r14
            int r14 = r14.intValue()
            java.lang.String r0 = "$this$$receiver"
            f1.g.e(r13, r0)
            r0 = 0
            r1 = 0
            java.util.List r2 = r12.f5232d
            boolean r9 = r12.f5233f
            r3 = 1
            if (r9 != 0) goto L_0x004e
            int r4 = r2.size()
            if (r4 != r3) goto L_0x004e
            int r4 = r2.size()
            if (r4 == 0) goto L_0x0046
            if (r4 != r3) goto L_0x003e
            java.lang.Object r2 = r2.get(r0)
            java.lang.String r2 = (java.lang.String) r2
            r3 = 4
            int r13 = l1.k.L(r13, r2, r14, r0, r3)
            if (r13 >= 0) goto L_0x0033
            goto L_0x00cd
        L_0x0033:
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            T0.d r14 = new T0.d
            r14.<init>(r13, r2)
            goto L_0x00ce
        L_0x003e:
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.String r14 = "List has more than one element."
            r13.<init>(r14)
            throw r13
        L_0x0046:
            java.util.NoSuchElementException r13 = new java.util.NoSuchElementException
            java.lang.String r14 = "List is empty."
            r13.<init>(r14)
            throw r13
        L_0x004e:
            i1.c r4 = new i1.c
            if (r14 >= 0) goto L_0x0053
            r14 = r0
        L_0x0053:
            int r0 = r13.length()
            r4.<init>(r14, r0, r3)
            boolean r0 = r13 instanceof java.lang.String
            int r10 = r4.f5102d
            if (r0 == 0) goto L_0x009a
            if (r14 <= r10) goto L_0x0064
            goto L_0x00cd
        L_0x0064:
            java.util.Iterator r0 = r2.iterator()
        L_0x0068:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x0086
            java.lang.Object r11 = r0.next()
            r6 = r11
            java.lang.String r6 = (java.lang.String) r6
            r7 = r13
            java.lang.String r7 = (java.lang.String) r7
            int r5 = r6.length()
            r3 = 0
            r4 = r14
            r8 = r9
            boolean r3 = l1.k.O(r3, r4, r5, r6, r7, r8)
            if (r3 == 0) goto L_0x0068
            goto L_0x0087
        L_0x0086:
            r11 = r1
        L_0x0087:
            java.lang.String r11 = (java.lang.String) r11
            if (r11 == 0) goto L_0x0095
            java.lang.Integer r13 = java.lang.Integer.valueOf(r14)
            T0.d r14 = new T0.d
            r14.<init>(r13, r11)
            goto L_0x00ce
        L_0x0095:
            if (r14 == r10) goto L_0x00cd
            int r14 = r14 + 1
            goto L_0x0064
        L_0x009a:
            if (r14 <= r10) goto L_0x009d
            goto L_0x00cd
        L_0x009d:
            java.util.Iterator r0 = r2.iterator()
        L_0x00a1:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L_0x00b9
            java.lang.Object r3 = r0.next()
            r4 = r3
            java.lang.String r4 = (java.lang.String) r4
            int r5 = r4.length()
            boolean r4 = l1.k.P(r4, r13, r14, r5, r9)
            if (r4 == 0) goto L_0x00a1
            goto L_0x00ba
        L_0x00b9:
            r3 = r1
        L_0x00ba:
            java.lang.String r3 = (java.lang.String) r3
            if (r3 == 0) goto L_0x00c8
            java.lang.Integer r13 = java.lang.Integer.valueOf(r14)
            T0.d r14 = new T0.d
            r14.<init>(r13, r3)
            goto L_0x00ce
        L_0x00c8:
            if (r14 == r10) goto L_0x00cd
            int r14 = r14 + 1
            goto L_0x009d
        L_0x00cd:
            r14 = r1
        L_0x00ce:
            if (r14 == 0) goto L_0x00e3
            java.lang.Object r13 = r14.f1770d
            java.lang.String r13 = (java.lang.String) r13
            int r13 = r13.length()
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            T0.d r1 = new T0.d
            java.lang.Object r14 = r14.f1769c
            r1.<init>(r14, r13)
        L_0x00e3:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: l1.i.e(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
