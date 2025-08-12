package D0;

import t0.x;

public abstract class d {

    /* renamed from: a  reason: collision with root package name */
    public static final String f196a = x.g("EnqueueRunnable");

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: Removed duplicated region for block: B:106:0x023c A[LOOP:3: B:51:0x00e6->B:106:0x023c, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:124:0x0247 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00ec  */
    /* JADX WARNING: Removed duplicated region for block: B:86:0x01be  */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x0212  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean a(u0.C0443q r22) {
        /*
            r0 = r22
            java.util.HashSet r1 = u0.C0443q.F(r22)
            r2 = 0
            java.lang.String[] r3 = new java.lang.String[r2]
            java.lang.Object[] r1 = r1.toArray(r3)
            java.lang.String[] r1 = (java.lang.String[]) r1
            u0.u r3 = r0.f5752e
            t0.a r4 = r3.f5765q
            t0.k r4 = r4.f5449d
            r4.getClass()
            long r4 = java.lang.System.currentTimeMillis()
            if (r1 == 0) goto L_0x0023
            int r7 = r1.length
            if (r7 <= 0) goto L_0x0023
            r7 = 1
            goto L_0x0024
        L_0x0023:
            r7 = r2
        L_0x0024:
            androidx.work.impl.WorkDatabase r8 = r3.f5766r
            r9 = 6
            r10 = 4
            if (r7 == 0) goto L_0x0071
            int r11 = r1.length
            r12 = r2
            r14 = r12
            r15 = r14
            r13 = 1
        L_0x002f:
            if (r12 >= r11) goto L_0x0074
            r2 = r1[r12]
            C0.q r6 = r8.t()
            C0.o r6 = r6.h(r2)
            if (r6 != 0) goto L_0x005d
            t0.x r1 = t0.x.e()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Prerequisite "
            r3.<init>(r4)
            r3.append(r2)
            java.lang.String r2 = " doesn't exist; not enqueuing"
            r3.append(r2)
            java.lang.String r2 = r3.toString()
            java.lang.String r3 = f196a
            r1.c(r3, r2)
        L_0x0059:
            r1 = 1
            r2 = 0
            goto L_0x025f
        L_0x005d:
            int r2 = r6.f152b
            r6 = 3
            if (r2 != r6) goto L_0x0064
            r6 = 1
            goto L_0x0065
        L_0x0064:
            r6 = 0
        L_0x0065:
            r13 = r13 & r6
            if (r2 != r10) goto L_0x006a
            r15 = 1
            goto L_0x006d
        L_0x006a:
            if (r2 != r9) goto L_0x006d
            r14 = 1
        L_0x006d:
            int r12 = r12 + 1
            r2 = 0
            goto L_0x002f
        L_0x0071:
            r13 = 1
            r14 = 0
            r15 = 0
        L_0x0074:
            r2 = 0
            boolean r6 = android.text.TextUtils.isEmpty(r2)
            r11 = 1
            r6 = r6 ^ r11
            if (r6 == 0) goto L_0x00de
            if (r7 != 0) goto L_0x00de
            C0.q r11 = r8.t()
            java.util.ArrayList r11 = r11.i(r2)
            boolean r12 = r11.isEmpty()
            if (r12 != 0) goto L_0x00de
            java.util.Iterator r12 = r11.iterator()
        L_0x0091:
            boolean r16 = r12.hasNext()
            if (r16 == 0) goto L_0x00ab
            java.lang.Object r16 = r12.next()
            r9 = r16
            C0.n r9 = (C0.n) r9
            int r9 = r9.f149b
            r10 = 1
            if (r9 == r10) goto L_0x0059
            r10 = 2
            if (r9 != r10) goto L_0x00a8
            goto L_0x0059
        L_0x00a8:
            r9 = 6
            r10 = 4
            goto L_0x0091
        L_0x00ab:
            D0.b r9 = new D0.b
            r10 = 0
            r9.<init>(r8, r10, r2, r3)
            r8.c()
            r9.run()     // Catch:{ all -> 0x00d9 }
            r8.o()     // Catch:{ all -> 0x00d9 }
            r8.k()
            C0.q r9 = r8.t()
            java.util.Iterator r10 = r11.iterator()
        L_0x00c5:
            boolean r11 = r10.hasNext()
            if (r11 == 0) goto L_0x00d7
            java.lang.Object r11 = r10.next()
            C0.n r11 = (C0.n) r11
            java.lang.String r11 = r11.f148a
            r9.a(r11)
            goto L_0x00c5
        L_0x00d7:
            r9 = 1
            goto L_0x00df
        L_0x00d9:
            r0 = move-exception
            r8.k()
            throw r0
        L_0x00de:
            r9 = 0
        L_0x00df:
            java.util.List r10 = r0.f5753f
            java.util.Iterator r10 = r10.iterator()
            r11 = r9
        L_0x00e6:
            boolean r9 = r10.hasNext()
            if (r9 == 0) goto L_0x025d
            java.lang.Object r9 = r10.next()
            t0.H r9 = (t0.C0403H) r9
            C0.o r12 = r9.f5441b
            if (r7 == 0) goto L_0x0104
            if (r13 != 0) goto L_0x0104
            r2 = 4
            if (r15 == 0) goto L_0x00fe
        L_0x00fb:
            r12.f152b = r2
            goto L_0x0106
        L_0x00fe:
            if (r14 == 0) goto L_0x0102
            r2 = 6
            goto L_0x00fb
        L_0x0102:
            r2 = 5
            goto L_0x00fb
        L_0x0104:
            r12.n = r4
        L_0x0106:
            int r2 = r12.f152b
            r17 = r4
            r4 = 1
            if (r2 != r4) goto L_0x010e
            r11 = 1
        L_0x010e:
            C0.q r2 = r8.t()
            java.lang.String r4 = "schedulers"
            java.util.List r5 = r3.f5768t
            f1.g.e(r5, r4)
            t0.i r4 = r12.f155e
            java.lang.String r5 = "androidx.work.multiprocess.RemoteListenableDelegatingWorker.ARGUMENT_REMOTE_LISTENABLE_WORKER_NAME"
            boolean r19 = r4.b(r5)
            r20 = r3
            java.lang.String r3 = "androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_PACKAGE_NAME"
            boolean r3 = r4.b(r3)
            r21 = r10
            java.lang.String r10 = "androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_CLASS_NAME"
            boolean r10 = r4.b(r10)
            if (r19 != 0) goto L_0x0158
            if (r3 == 0) goto L_0x0158
            if (r10 == 0) goto L_0x0158
            t0.C r3 = new t0.C
            r3.<init>()
            java.util.HashMap r4 = r4.f5478a
            r3.a(r4)
            java.lang.String r4 = r12.f153c
            java.lang.Object r3 = r3.f5425a
            java.util.LinkedHashMap r3 = (java.util.LinkedHashMap) r3
            r3.put(r5, r4)
            t0.i r4 = new t0.i
            r4.<init>((java.util.LinkedHashMap) r3)
            K1.C0512d.H(r4)
            java.lang.String r3 = "androidx.work.multiprocess.RemoteListenableDelegatingWorker"
            C0.o r12 = C0.o.b(r12, r3, r4)
        L_0x0158:
            int r3 = android.os.Build.VERSION.SDK_INT
            r4 = 26
            if (r3 >= r4) goto L_0x01a3
            java.lang.Class<androidx.work.impl.workers.ConstraintTrackingWorker> r3 = androidx.work.impl.workers.ConstraintTrackingWorker.class
            java.lang.String r4 = r3.getName()
            java.lang.String r5 = r12.f153c
            boolean r4 = f1.g.a(r5, r4)
            if (r4 != 0) goto L_0x01a3
            t0.d r4 = r12.f159j
            boolean r10 = r4.f5467e
            if (r10 != 0) goto L_0x0176
            boolean r4 = r4.f5468f
            if (r4 == 0) goto L_0x01a3
        L_0x0176:
            t0.C r4 = new t0.C
            r4.<init>()
            t0.i r10 = r12.f155e
            r19 = r11
            java.lang.String r11 = "data"
            f1.g.e(r10, r11)
            java.util.HashMap r10 = r10.f5478a
            r4.a(r10)
            java.lang.Object r4 = r4.f5425a
            java.util.LinkedHashMap r4 = (java.util.LinkedHashMap) r4
            java.lang.String r10 = "androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME"
            r4.put(r10, r5)
            t0.i r5 = new t0.i
            r5.<init>((java.util.LinkedHashMap) r4)
            K1.C0512d.H(r5)
            java.lang.String r3 = r3.getName()
            C0.o r12 = C0.o.b(r12, r3, r5)
            goto L_0x01a5
        L_0x01a3:
            r19 = r11
        L_0x01a5:
            androidx.work.impl.WorkDatabase r3 = r2.f175a
            r3.b()
            r3.c()
            C0.b r2 = r2.f176b     // Catch:{ all -> 0x0258 }
            r2.h(r12)     // Catch:{ all -> 0x0258 }
            r3.o()     // Catch:{ all -> 0x0258 }
            r3.k()
            java.lang.String r2 = "id.toString()"
            java.util.UUID r3 = r9.f5440a
            if (r7 == 0) goto L_0x01f3
            int r4 = r1.length
            r5 = 0
        L_0x01c0:
            if (r5 >= r4) goto L_0x01f3
            r10 = r1[r5]
            C0.a r11 = new C0.a
            java.lang.String r12 = r3.toString()
            f1.g.d(r12, r2)
            r11.<init>(r12, r10)
            C0.c r10 = r8.f()
            java.lang.Object r12 = r10.f122c
            androidx.work.impl.WorkDatabase r12 = (androidx.work.impl.WorkDatabase) r12
            r12.b()
            r12.c()
            java.lang.Object r10 = r10.f123d     // Catch:{ all -> 0x01ee }
            C0.b r10 = (C0.b) r10     // Catch:{ all -> 0x01ee }
            r10.h(r11)     // Catch:{ all -> 0x01ee }
            r12.o()     // Catch:{ all -> 0x01ee }
            r12.k()
            int r5 = r5 + 1
            goto L_0x01c0
        L_0x01ee:
            r0 = move-exception
            r12.k()
            throw r0
        L_0x01f3:
            C0.s r4 = r8.u()
            java.lang.String r5 = r3.toString()
            f1.g.d(r5, r2)
            r4.getClass()
            java.util.Set r9 = r9.f5442c
            java.lang.String r10 = "tags"
            f1.g.e(r9, r10)
            java.util.Iterator r9 = r9.iterator()
        L_0x020c:
            boolean r10 = r9.hasNext()
            if (r10 == 0) goto L_0x023a
            java.lang.Object r10 = r9.next()
            java.lang.String r10 = (java.lang.String) r10
            C0.r r11 = new C0.r
            r11.<init>(r10, r5)
            java.lang.Object r10 = r4.f189a
            androidx.work.impl.WorkDatabase r10 = (androidx.work.impl.WorkDatabase) r10
            r10.b()
            r10.c()
            java.lang.Object r12 = r4.f190b     // Catch:{ all -> 0x0235 }
            C0.b r12 = (C0.b) r12     // Catch:{ all -> 0x0235 }
            r12.h(r11)     // Catch:{ all -> 0x0235 }
            r10.o()     // Catch:{ all -> 0x0235 }
            r10.k()
            goto L_0x020c
        L_0x0235:
            r0 = move-exception
            r10.k()
            throw r0
        L_0x023a:
            if (r6 != 0) goto L_0x0247
            r4 = r17
            r11 = r19
            r3 = r20
            r10 = r21
            r2 = 0
            goto L_0x00e6
        L_0x0247:
            r8.r()
            java.lang.String r0 = r3.toString()
            f1.g.d(r0, r2)
            java.lang.String r0 = "name"
            r1 = 0
            f1.g.e(r1, r0)
            throw r1
        L_0x0258:
            r0 = move-exception
            r3.k()
            throw r0
        L_0x025d:
            r2 = r11
            r1 = 1
        L_0x025f:
            r0.f5755i = r1
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: D0.d.a(u0.q):boolean");
    }
}
