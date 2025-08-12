package androidx.activity;

public final /* synthetic */ class d implements Runnable {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f1942c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Object f1943d;

    public /* synthetic */ d(Object obj, int i2) {
        this.f1942c = i2;
        this.f1943d = obj;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:100:0x0169, code lost:
        r0.u(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:101:0x016d, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:103:0x016f, code lost:
        monitor-exit(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:105:?, code lost:
        r2.a();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:109:?, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:110:0x0176, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:112:?, code lost:
        r3 = G.o.f290b;
        android.os.Trace.endSection();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:113:0x017c, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:115:0x0184, code lost:
        throw new java.lang.RuntimeException("Unable to open file.");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:116:0x0185, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:118:?, code lost:
        r3 = G.o.f290b;
        android.os.Trace.endSection();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:119:0x018b, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:121:0x01a2, code lost:
        throw new java.lang.RuntimeException("fetchFonts result is not OK. (" + r6 + ")");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:123:0x01a5, code lost:
        monitor-enter(r2.g);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:125:?, code lost:
        r4 = r2.f3121p;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:126:0x01a8, code lost:
        if (r4 != null) goto L_0x01aa;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:127:0x01aa, code lost:
        r4.t(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:128:0x01ae, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:131:0x01b1, code lost:
        r2.a();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:134:0x01b6, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:162:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:164:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:?, code lost:
        r4 = r2.c();
        r6 = r4.f323e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x011b, code lost:
        if (r6 != 2) goto L_0x0128;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x011d, code lost:
        r7 = r2.g;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x011f, code lost:
        monitor-enter(r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:?, code lost:
        monitor-exit(r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x0125, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x0128, code lost:
        if (r6 != 0) goto L_0x018c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:?, code lost:
        r6 = G.o.f290b;
        android.os.Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
        r0 = r2.f3117f;
        r6 = r2.f3115c;
        r0.getClass();
        r0 = C.k.f102a.f(r6, new H.j[]{r4}, 0);
        r3 = t0.C0402G.v(r2.f3115c, r4.f319a);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x014a, code lost:
        if (r3 == null) goto L_0x017d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x014c, code lost:
        if (r0 == null) goto L_0x017d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:?, code lost:
        android.os.Trace.beginSection("EmojiCompat.MetadataRepo.create");
        r4 = new C0.i(r0, t0.C0402G.x(r3));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:?, code lost:
        android.os.Trace.endSection();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:?, code lost:
        android.os.Trace.endSection();
        r3 = r2.g;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x0164, code lost:
        monitor-enter(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:?, code lost:
        r0 = r2.f3121p;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x0167, code lost:
        if (r0 == null) goto L_0x016f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r16 = this;
            r1 = r16
            r3 = 1
            r4 = 0
            r5 = 0
            int r6 = r1.f1942c
            switch(r6) {
                case 0: goto L_0x01cf;
                case 1: goto L_0x01c1;
                case 2: goto L_0x01b9;
                case 3: goto L_0x00ff;
                case 4: goto L_0x00d9;
                case 5: goto L_0x00d1;
                case 6: goto L_0x00c9;
                case 7: goto L_0x00c1;
                case 8: goto L_0x00b7;
                default: goto L_0x000a;
            }
        L_0x000a:
            java.lang.Object r6 = r1.f1943d
            android.app.Activity r6 = (android.app.Activity) r6
            boolean r7 = r6.isFinishing()
            if (r7 != 0) goto L_0x00b6
            int r7 = android.os.Build.VERSION.SDK_INT
            r8 = 28
            if (r7 < r8) goto L_0x0021
            java.lang.Class r0 = z.h.f5952a
            r6.recreate()
            goto L_0x00b6
        L_0x0021:
            java.lang.Class r8 = z.h.f5952a
            r8 = 27
            r9 = 26
            if (r7 == r9) goto L_0x002e
            if (r7 != r8) goto L_0x002c
            goto L_0x002e
        L_0x002c:
            r10 = r5
            goto L_0x002f
        L_0x002e:
            r10 = r3
        L_0x002f:
            java.lang.reflect.Method r11 = z.h.f5957f
            if (r10 == 0) goto L_0x0037
            if (r11 != 0) goto L_0x0037
            goto L_0x00b3
        L_0x0037:
            java.lang.reflect.Method r10 = z.h.f5956e
            if (r10 != 0) goto L_0x0041
            java.lang.reflect.Method r10 = z.h.f5955d
            if (r10 != 0) goto L_0x0041
            goto L_0x00b3
        L_0x0041:
            java.lang.reflect.Field r10 = z.h.f5954c     // Catch:{ all -> 0x00b3 }
            java.lang.Object r10 = r10.get(r6)     // Catch:{ all -> 0x00b3 }
            if (r10 != 0) goto L_0x004a
            goto L_0x00b3
        L_0x004a:
            java.lang.reflect.Field r12 = z.h.f5953b     // Catch:{ all -> 0x00b3 }
            java.lang.Object r12 = r12.get(r6)     // Catch:{ all -> 0x00b3 }
            if (r12 != 0) goto L_0x0053
            goto L_0x00b3
        L_0x0053:
            android.app.Application r13 = r6.getApplication()     // Catch:{ all -> 0x00b3 }
            z.g r14 = new z.g     // Catch:{ all -> 0x00b3 }
            r14.<init>(r6)     // Catch:{ all -> 0x00b3 }
            r13.registerActivityLifecycleCallbacks(r14)     // Catch:{ all -> 0x00b3 }
            android.os.Handler r15 = z.h.g
            B0.b r2 = new B0.b     // Catch:{ all -> 0x00b3 }
            r0 = 10
            r2.<init>(r14, r0, r10, r5)     // Catch:{ all -> 0x00b3 }
            r15.post(r2)     // Catch:{ all -> 0x00b3 }
            if (r7 == r9) goto L_0x0076
            if (r7 != r8) goto L_0x0070
            goto L_0x0076
        L_0x0070:
            r6.recreate()     // Catch:{ all -> 0x0074 }
            goto L_0x009d
        L_0x0074:
            r0 = move-exception
            goto L_0x00a8
        L_0x0076:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)     // Catch:{ all -> 0x0074 }
            r2 = 9
            java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch:{ all -> 0x0074 }
            r2[r5] = r10     // Catch:{ all -> 0x0074 }
            r2[r3] = r4     // Catch:{ all -> 0x0074 }
            r3 = 2
            r2[r3] = r4     // Catch:{ all -> 0x0074 }
            r3 = 3
            r2[r3] = r0     // Catch:{ all -> 0x0074 }
            java.lang.Boolean r0 = java.lang.Boolean.FALSE     // Catch:{ all -> 0x0074 }
            r3 = 4
            r2[r3] = r0     // Catch:{ all -> 0x0074 }
            r3 = 5
            r2[r3] = r4     // Catch:{ all -> 0x0074 }
            r3 = 6
            r2[r3] = r4     // Catch:{ all -> 0x0074 }
            r3 = 7
            r2[r3] = r0     // Catch:{ all -> 0x0074 }
            r3 = 8
            r2[r3] = r0     // Catch:{ all -> 0x0074 }
            r11.invoke(r12, r2)     // Catch:{ all -> 0x0074 }
        L_0x009d:
            B0.b r0 = new B0.b     // Catch:{ all -> 0x00b3 }
            r2 = 11
            r0.<init>(r13, r2, r14, r5)     // Catch:{ all -> 0x00b3 }
            r15.post(r0)     // Catch:{ all -> 0x00b3 }
            goto L_0x00b6
        L_0x00a8:
            B0.b r2 = new B0.b     // Catch:{ all -> 0x00b3 }
            r3 = 11
            r2.<init>(r13, r3, r14, r5)     // Catch:{ all -> 0x00b3 }
            r15.post(r2)     // Catch:{ all -> 0x00b3 }
            throw r0     // Catch:{ all -> 0x00b3 }
        L_0x00b3:
            r6.recreate()
        L_0x00b6:
            return
        L_0x00b7:
            java.lang.Object r0 = r1.f1943d
            m1.S r0 = (m1.S) r0
            if (r0 == 0) goto L_0x00c0
            r0.a(r4)
        L_0x00c0:
            return
        L_0x00c1:
            java.lang.Object r0 = r1.f1943d
            com.google.android.material.motion.MaterialBackOrchestrator r0 = (com.google.android.material.motion.MaterialBackOrchestrator) r0
            r0.startListeningForBackCallbacksWithPriorityOverlay()
            return
        L_0x00c9:
            java.lang.Object r0 = r1.f1943d
            com.google.android.material.carousel.CarouselLayoutManager r0 = (com.google.android.material.carousel.CarouselLayoutManager) r0
            r0.refreshKeylineState()
            return
        L_0x00d1:
            java.lang.Object r0 = r1.f1943d
            com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkInitializer r0 = (com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkInitializer) r0
            r0.lambda$ensureContextsScheduled$1()
            return
        L_0x00d9:
            java.lang.Object r0 = r1.f1943d
            androidx.lifecycle.H r0 = (androidx.lifecycle.H) r0
            java.lang.String r2 = "this$0"
            f1.g.e(r0, r2)
            int r2 = r0.f3407d
            androidx.lifecycle.v r4 = r0.f3410j
            if (r2 != 0) goto L_0x00ef
            r0.f3408f = r3
            androidx.lifecycle.m r2 = androidx.lifecycle.C0219m.ON_PAUSE
            r4.e(r2)
        L_0x00ef:
            int r2 = r0.f3406c
            if (r2 != 0) goto L_0x00fe
            boolean r2 = r0.f3408f
            if (r2 == 0) goto L_0x00fe
            androidx.lifecycle.m r2 = androidx.lifecycle.C0219m.ON_STOP
            r4.e(r2)
            r0.g = r3
        L_0x00fe:
            return
        L_0x00ff:
            java.lang.Object r0 = r1.f1943d
            r2 = r0
            androidx.emoji2.text.p r2 = (androidx.emoji2.text.p) r2
            java.lang.String r0 = "fetchFonts result is not OK. ("
            java.lang.Object r4 = r2.g
            monitor-enter(r4)
            a.a r6 = r2.f3121p     // Catch:{ all -> 0x0110 }
            if (r6 != 0) goto L_0x0113
            monitor-exit(r4)     // Catch:{ all -> 0x0110 }
            goto L_0x01b4
        L_0x0110:
            r0 = move-exception
            goto L_0x01b7
        L_0x0113:
            monitor-exit(r4)     // Catch:{ all -> 0x0110 }
            H.j r4 = r2.c()     // Catch:{ all -> 0x0125 }
            int r6 = r4.f323e     // Catch:{ all -> 0x0125 }
            r7 = 2
            if (r6 != r7) goto L_0x0128
            java.lang.Object r7 = r2.g     // Catch:{ all -> 0x0125 }
            monitor-enter(r7)     // Catch:{ all -> 0x0125 }
            monitor-exit(r7)     // Catch:{ all -> 0x0122 }
            goto L_0x0128
        L_0x0122:
            r0 = move-exception
            monitor-exit(r7)     // Catch:{ all -> 0x0122 }
            throw r0     // Catch:{ all -> 0x0125 }
        L_0x0125:
            r0 = move-exception
            goto L_0x01a3
        L_0x0128:
            if (r6 != 0) goto L_0x018c
            java.lang.String r0 = "EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface"
            java.lang.reflect.Method r6 = G.o.f290b     // Catch:{ all -> 0x0185 }
            android.os.Trace.beginSection(r0)     // Catch:{ all -> 0x0185 }
            T1.g r0 = r2.f3117f     // Catch:{ all -> 0x0185 }
            android.content.Context r6 = r2.f3115c     // Catch:{ all -> 0x0185 }
            r0.getClass()     // Catch:{ all -> 0x0185 }
            H.j[] r0 = new H.j[r3]     // Catch:{ all -> 0x0185 }
            r0[r5] = r4     // Catch:{ all -> 0x0185 }
            android.support.v4.media.session.b r3 = C.k.f102a     // Catch:{ all -> 0x0185 }
            android.graphics.Typeface r0 = r3.f(r6, r0, r5)     // Catch:{ all -> 0x0185 }
            android.content.Context r3 = r2.f3115c     // Catch:{ all -> 0x0185 }
            android.net.Uri r4 = r4.f319a     // Catch:{ all -> 0x0185 }
            java.nio.MappedByteBuffer r3 = t0.C0402G.v(r3, r4)     // Catch:{ all -> 0x0185 }
            if (r3 == 0) goto L_0x017d
            if (r0 == 0) goto L_0x017d
            java.lang.String r4 = "EmojiCompat.MetadataRepo.create"
            android.os.Trace.beginSection(r4)     // Catch:{ all -> 0x0176 }
            C0.i r4 = new C0.i     // Catch:{ all -> 0x0176 }
            U.b r3 = t0.C0402G.x(r3)     // Catch:{ all -> 0x0176 }
            r4.<init>(r0, r3)     // Catch:{ all -> 0x0176 }
            android.os.Trace.endSection()     // Catch:{ all -> 0x0185 }
            android.os.Trace.endSection()     // Catch:{ all -> 0x0125 }
            java.lang.Object r3 = r2.g     // Catch:{ all -> 0x0125 }
            monitor-enter(r3)     // Catch:{ all -> 0x0125 }
            a.a r0 = r2.f3121p     // Catch:{ all -> 0x016d }
            if (r0 == 0) goto L_0x016f
            r0.u(r4)     // Catch:{ all -> 0x016d }
            goto L_0x016f
        L_0x016d:
            r0 = move-exception
            goto L_0x0174
        L_0x016f:
            monitor-exit(r3)     // Catch:{ all -> 0x016d }
            r2.a()     // Catch:{ all -> 0x0125 }
            goto L_0x01b4
        L_0x0174:
            monitor-exit(r3)     // Catch:{ all -> 0x016d }
            throw r0     // Catch:{ all -> 0x0125 }
        L_0x0176:
            r0 = move-exception
            java.lang.reflect.Method r3 = G.o.f290b     // Catch:{ all -> 0x0185 }
            android.os.Trace.endSection()     // Catch:{ all -> 0x0185 }
            throw r0     // Catch:{ all -> 0x0185 }
        L_0x017d:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException     // Catch:{ all -> 0x0185 }
            java.lang.String r3 = "Unable to open file."
            r0.<init>(r3)     // Catch:{ all -> 0x0185 }
            throw r0     // Catch:{ all -> 0x0185 }
        L_0x0185:
            r0 = move-exception
            java.lang.reflect.Method r3 = G.o.f290b     // Catch:{ all -> 0x0125 }
            android.os.Trace.endSection()     // Catch:{ all -> 0x0125 }
            throw r0     // Catch:{ all -> 0x0125 }
        L_0x018c:
            java.lang.RuntimeException r3 = new java.lang.RuntimeException     // Catch:{ all -> 0x0125 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x0125 }
            r4.<init>(r0)     // Catch:{ all -> 0x0125 }
            r4.append(r6)     // Catch:{ all -> 0x0125 }
            java.lang.String r0 = ")"
            r4.append(r0)     // Catch:{ all -> 0x0125 }
            java.lang.String r0 = r4.toString()     // Catch:{ all -> 0x0125 }
            r3.<init>(r0)     // Catch:{ all -> 0x0125 }
            throw r3     // Catch:{ all -> 0x0125 }
        L_0x01a3:
            java.lang.Object r3 = r2.g
            monitor-enter(r3)
            a.a r4 = r2.f3121p     // Catch:{ all -> 0x01ae }
            if (r4 == 0) goto L_0x01b0
            r4.t(r0)     // Catch:{ all -> 0x01ae }
            goto L_0x01b0
        L_0x01ae:
            r0 = move-exception
            goto L_0x01b5
        L_0x01b0:
            monitor-exit(r3)     // Catch:{ all -> 0x01ae }
            r2.a()
        L_0x01b4:
            return
        L_0x01b5:
            monitor-exit(r3)     // Catch:{ all -> 0x01ae }
            throw r0
        L_0x01b7:
            monitor-exit(r4)     // Catch:{ all -> 0x0110 }
            throw r0
        L_0x01b9:
            java.lang.Object r0 = r1.f1943d
            androidx.activity.n r0 = (androidx.activity.n) r0
            androidx.activity.n.a(r0)
            return
        L_0x01c1:
            java.lang.Object r0 = r1.f1943d
            androidx.activity.m r0 = (androidx.activity.m) r0
            java.lang.Runnable r2 = r0.f1956d
            if (r2 == 0) goto L_0x01ce
            r2.run()
            r0.f1956d = r4
        L_0x01ce:
            return
        L_0x01cf:
            java.lang.Object r0 = r1.f1943d
            androidx.activity.ComponentActivity r0 = (androidx.activity.ComponentActivity) r0
            r0.invalidateMenu()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.activity.d.run():void");
    }
}
