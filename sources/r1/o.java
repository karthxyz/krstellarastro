package r1;

import n1.d;

public abstract class o {

    /* renamed from: a  reason: collision with root package name */
    public static final d f6668a;

    /* JADX WARNING: type inference failed for: r0v6, types: [k1.a] */
    /* JADX WARNING: Multi-variable type inference failed */
    static {
        /*
            java.lang.String r0 = "kotlinx.coroutines.fast.service.loader"
            int r1 = r1.w.f6674a
            r1 = 0
            java.lang.String r0 = java.lang.System.getProperty(r0)     // Catch:{ SecurityException -> 0x000a }
            goto L_0x000b
        L_0x000a:
            r0 = r1
        L_0x000b:
            if (r0 == 0) goto L_0x0010
            java.lang.Boolean.parseBoolean(r0)
        L_0x0010:
            java.util.Iterator r0 = com.google.common.math.a.o()
            java.lang.String r2 = "<this>"
            f1.g.e(r0, r2)
            k1.f r2 = new k1.f
            r2.<init>(r0)
            boolean r0 = r2 instanceof k1.a
            if (r0 == 0) goto L_0x0023
            goto L_0x0029
        L_0x0023:
            k1.a r0 = new k1.a
            r0.<init>(r2)
            r2 = r0
        L_0x0029:
            java.util.List r0 = k1.d.L(r2)
            java.util.Iterator r2 = r0.iterator()
            boolean r3 = r2.hasNext()
            if (r3 != 0) goto L_0x0039
            r3 = r1
            goto L_0x0060
        L_0x0039:
            java.lang.Object r3 = r2.next()
            boolean r4 = r2.hasNext()
            if (r4 != 0) goto L_0x0044
            goto L_0x0060
        L_0x0044:
            r4 = r3
            n1.a r4 = (n1.a) r4
            int r4 = r4.b()
        L_0x004b:
            java.lang.Object r5 = r2.next()
            r6 = r5
            n1.a r6 = (n1.a) r6
            int r6 = r6.b()
            if (r4 >= r6) goto L_0x005a
            r3 = r5
            r4 = r6
        L_0x005a:
            boolean r5 = r2.hasNext()
            if (r5 != 0) goto L_0x004b
        L_0x0060:
            n1.a r3 = (n1.a) r3
            if (r3 == 0) goto L_0x0071
            n1.d r1 = r3.a(r0)     // Catch:{ all -> 0x0069 }
            goto L_0x006c
        L_0x0069:
            r3.c()
        L_0x006c:
            if (r1 == 0) goto L_0x0071
            f6668a = r1
            return
        L_0x0071:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: r1.o.<clinit>():void");
    }
}
