package b2;

public final class b extends Thread {

    /* renamed from: c  reason: collision with root package name */
    public Runnable f6298c = null;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ c f6299d;

    public b(c cVar) {
        this.f6299d = cVar;
        cVar.getClass();
        setDaemon(false);
        setPriority(cVar.f6316z);
    }

    public final void a(Runnable runnable) {
        synchronized (this) {
            this.f6298c = runnable;
            notify();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x003a, code lost:
        r2 = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:209:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:210:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x005a, code lost:
        if (r4 > 0) goto L_0x005c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0075, code lost:
        r0 = r11.f6299d.f6308r;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0079, code lost:
        monitor-enter(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:?, code lost:
        r11.f6299d.f6302f.remove(r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0081, code lost:
        monitor-exit(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x0082, code lost:
        r1 = r11.f6299d.f6309s;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x0086, code lost:
        monitor-enter(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:?, code lost:
        r11.f6299d.f6301d.remove(r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x008e, code lost:
        monitor-exit(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x008f, code lost:
        monitor-enter(r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:?, code lost:
        r0 = r11.f6298c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0092, code lost:
        monitor-exit(r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x0093, code lost:
        if (r0 == null) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x0095, code lost:
        r11.f6299d.f(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:?, code lost:
        monitor-enter(r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x00b2, code lost:
        if (r11.f6298c != null) goto L_0x00bf;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x00b4, code lost:
        wait((long) r11.f6299d.f6312v);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x00bf, code lost:
        r2 = r11.f6298c;
        r11.f6298c = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:0x00c3, code lost:
        monitor-exit(r11);
     */
    /* JADX WARNING: No exception handlers in catch block: Catch:{  } */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r11 = this;
            r0 = 0
            r1 = 0
            r3 = r0
            r2 = r1
        L_0x0004:
            b2.c r4 = r11.f6299d     // Catch:{ InterruptedException -> 0x0016 }
            boolean r4 = r4.isRunning()     // Catch:{ InterruptedException -> 0x0016 }
            if (r4 == 0) goto L_0x00ca
            if (r2 == 0) goto L_0x0019
            r2.run()     // Catch:{ InterruptedException -> 0x0016 }
            r3 = r0
            goto L_0x0019
        L_0x0013:
            r0 = move-exception
            goto L_0x0127
        L_0x0016:
            r0 = move-exception
            goto L_0x00f9
        L_0x0019:
            b2.c r2 = r11.f6299d     // Catch:{ InterruptedException -> 0x0016 }
            T1.g r2 = r2.f6308r     // Catch:{ InterruptedException -> 0x0016 }
            monitor-enter(r2)     // Catch:{ InterruptedException -> 0x0016 }
            b2.c r4 = r11.f6299d     // Catch:{ all -> 0x003c }
            int r5 = r4.f6305o     // Catch:{ all -> 0x003c }
            if (r5 <= 0) goto L_0x003f
            int r5 = r5 + -1
            r4.f6305o = r5     // Catch:{ all -> 0x003c }
            java.lang.Runnable[] r5 = r4.g     // Catch:{ all -> 0x003c }
            int r6 = r4.f6303i     // Catch:{ all -> 0x003c }
            r7 = r5[r6]     // Catch:{ all -> 0x003c }
            int r8 = r6 + 1
            r4.f6303i = r8     // Catch:{ all -> 0x003c }
            r5[r6] = r1     // Catch:{ all -> 0x003c }
            int r5 = r5.length     // Catch:{ all -> 0x003c }
            if (r8 != r5) goto L_0x0039
            r4.f6303i = r0     // Catch:{ all -> 0x003c }
        L_0x0039:
            monitor-exit(r2)     // Catch:{ all -> 0x003c }
            r2 = r7
            goto L_0x0004
        L_0x003c:
            r0 = move-exception
            goto L_0x00c8
        L_0x003f:
            java.util.HashSet r4 = r4.f6301d     // Catch:{ all -> 0x003c }
            int r4 = r4.size()     // Catch:{ all -> 0x003c }
            b2.c r5 = r11.f6299d     // Catch:{ all -> 0x003c }
            int r6 = r5.f6314x     // Catch:{ all -> 0x003c }
            if (r4 <= r6) goto L_0x00a4
            int r6 = r5.f6313w     // Catch:{ all -> 0x003c }
            if (r4 > r6) goto L_0x005c
            java.util.ArrayList r4 = r5.f6302f     // Catch:{ all -> 0x003c }
            int r4 = r4.size()     // Catch:{ all -> 0x003c }
            b2.c r5 = r11.f6299d     // Catch:{ all -> 0x003c }
            r5.getClass()     // Catch:{ all -> 0x003c }
            if (r4 <= 0) goto L_0x00a4
        L_0x005c:
            long r4 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x003c }
            b2.c r6 = r11.f6299d     // Catch:{ all -> 0x003c }
            long r7 = r6.f6311u     // Catch:{ all -> 0x003c }
            long r7 = r4 - r7
            int r9 = r6.f6312v     // Catch:{ all -> 0x003c }
            long r9 = (long) r9     // Catch:{ all -> 0x003c }
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 <= 0) goto L_0x00a4
            r6.f6311u = r4     // Catch:{ all -> 0x003c }
            java.util.ArrayList r0 = r6.f6302f     // Catch:{ all -> 0x003c }
            r0.remove(r11)     // Catch:{ all -> 0x003c }
            monitor-exit(r2)     // Catch:{ all -> 0x003c }
            b2.c r0 = r11.f6299d
            T1.g r0 = r0.f6308r
            monitor-enter(r0)
            b2.c r1 = r11.f6299d     // Catch:{ all -> 0x00a1 }
            java.util.ArrayList r1 = r1.f6302f     // Catch:{ all -> 0x00a1 }
            r1.remove(r11)     // Catch:{ all -> 0x00a1 }
            monitor-exit(r0)     // Catch:{ all -> 0x00a1 }
            b2.c r0 = r11.f6299d
            T1.g r1 = r0.f6309s
            monitor-enter(r1)
            b2.c r0 = r11.f6299d     // Catch:{ all -> 0x009e }
            java.util.HashSet r0 = r0.f6301d     // Catch:{ all -> 0x009e }
            r0.remove(r11)     // Catch:{ all -> 0x009e }
            monitor-exit(r1)     // Catch:{ all -> 0x009e }
            monitor-enter(r11)
            java.lang.Runnable r0 = r11.f6298c     // Catch:{ all -> 0x009b }
            monitor-exit(r11)     // Catch:{ all -> 0x009b }
            if (r0 == 0) goto L_0x009a
            b2.c r1 = r11.f6299d
            r1.f(r0)
        L_0x009a:
            return
        L_0x009b:
            r0 = move-exception
            monitor-exit(r11)     // Catch:{ all -> 0x009b }
            throw r0
        L_0x009e:
            r0 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x009e }
            throw r0
        L_0x00a1:
            r1 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x00a1 }
            throw r1
        L_0x00a4:
            if (r3 != 0) goto L_0x00ae
            b2.c r3 = r11.f6299d     // Catch:{ all -> 0x003c }
            java.util.ArrayList r3 = r3.f6302f     // Catch:{ all -> 0x003c }
            r3.add(r11)     // Catch:{ all -> 0x003c }
            r3 = 1
        L_0x00ae:
            monitor-exit(r2)     // Catch:{ all -> 0x003c }
            monitor-enter(r11)     // Catch:{ InterruptedException -> 0x0016 }
            java.lang.Runnable r2 = r11.f6298c     // Catch:{ all -> 0x00bd }
            if (r2 != 0) goto L_0x00bf
            b2.c r2 = r11.f6299d     // Catch:{ all -> 0x00bd }
            int r2 = r2.f6312v     // Catch:{ all -> 0x00bd }
            long r4 = (long) r2     // Catch:{ all -> 0x00bd }
            r11.wait(r4)     // Catch:{ all -> 0x00bd }
            goto L_0x00bf
        L_0x00bd:
            r0 = move-exception
            goto L_0x00c6
        L_0x00bf:
            java.lang.Runnable r2 = r11.f6298c     // Catch:{ all -> 0x00bd }
            r11.f6298c = r1     // Catch:{ all -> 0x00bd }
            monitor-exit(r11)     // Catch:{ all -> 0x00bd }
            goto L_0x0004
        L_0x00c6:
            monitor-exit(r11)     // Catch:{ all -> 0x00bd }
            throw r0     // Catch:{ InterruptedException -> 0x0016 }
        L_0x00c8:
            monitor-exit(r2)     // Catch:{ all -> 0x003c }
            throw r0     // Catch:{ InterruptedException -> 0x0016 }
        L_0x00ca:
            b2.c r0 = r11.f6299d
            T1.g r0 = r0.f6308r
            monitor-enter(r0)
            b2.c r1 = r11.f6299d     // Catch:{ all -> 0x00f6 }
            java.util.ArrayList r1 = r1.f6302f     // Catch:{ all -> 0x00f6 }
            r1.remove(r11)     // Catch:{ all -> 0x00f6 }
            monitor-exit(r0)     // Catch:{ all -> 0x00f6 }
            b2.c r0 = r11.f6299d
            T1.g r1 = r0.f6309s
            monitor-enter(r1)
            b2.c r0 = r11.f6299d     // Catch:{ all -> 0x00f3 }
            java.util.HashSet r0 = r0.f6301d     // Catch:{ all -> 0x00f3 }
            r0.remove(r11)     // Catch:{ all -> 0x00f3 }
            monitor-exit(r1)     // Catch:{ all -> 0x00f3 }
            monitor-enter(r11)
            java.lang.Runnable r0 = r11.f6298c     // Catch:{ all -> 0x00f0 }
            monitor-exit(r11)     // Catch:{ all -> 0x00f0 }
            if (r0 == 0) goto L_0x011d
        L_0x00ea:
            b2.c r1 = r11.f6299d
            r1.f(r0)
            goto L_0x011d
        L_0x00f0:
            r0 = move-exception
            monitor-exit(r11)     // Catch:{ all -> 0x00f0 }
            throw r0
        L_0x00f3:
            r0 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x00f3 }
            throw r0
        L_0x00f6:
            r1 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x00f6 }
            throw r1
        L_0x00f9:
            a2.b.d(r0)     // Catch:{ all -> 0x0013 }
            b2.c r0 = r11.f6299d
            T1.g r0 = r0.f6308r
            monitor-enter(r0)
            b2.c r1 = r11.f6299d     // Catch:{ all -> 0x0124 }
            java.util.ArrayList r1 = r1.f6302f     // Catch:{ all -> 0x0124 }
            r1.remove(r11)     // Catch:{ all -> 0x0124 }
            monitor-exit(r0)     // Catch:{ all -> 0x0124 }
            b2.c r0 = r11.f6299d
            T1.g r1 = r0.f6309s
            monitor-enter(r1)
            b2.c r0 = r11.f6299d     // Catch:{ all -> 0x0121 }
            java.util.HashSet r0 = r0.f6301d     // Catch:{ all -> 0x0121 }
            r0.remove(r11)     // Catch:{ all -> 0x0121 }
            monitor-exit(r1)     // Catch:{ all -> 0x0121 }
            monitor-enter(r11)
            java.lang.Runnable r0 = r11.f6298c     // Catch:{ all -> 0x011e }
            monitor-exit(r11)     // Catch:{ all -> 0x011e }
            if (r0 == 0) goto L_0x011d
            goto L_0x00ea
        L_0x011d:
            return
        L_0x011e:
            r0 = move-exception
            monitor-exit(r11)     // Catch:{ all -> 0x011e }
            throw r0
        L_0x0121:
            r0 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x0121 }
            throw r0
        L_0x0124:
            r1 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0124 }
            throw r1
        L_0x0127:
            b2.c r1 = r11.f6299d
            T1.g r1 = r1.f6308r
            monitor-enter(r1)
            b2.c r2 = r11.f6299d     // Catch:{ all -> 0x0153 }
            java.util.ArrayList r2 = r2.f6302f     // Catch:{ all -> 0x0153 }
            r2.remove(r11)     // Catch:{ all -> 0x0153 }
            monitor-exit(r1)     // Catch:{ all -> 0x0153 }
            b2.c r1 = r11.f6299d
            T1.g r2 = r1.f6309s
            monitor-enter(r2)
            b2.c r1 = r11.f6299d     // Catch:{ all -> 0x0150 }
            java.util.HashSet r1 = r1.f6301d     // Catch:{ all -> 0x0150 }
            r1.remove(r11)     // Catch:{ all -> 0x0150 }
            monitor-exit(r2)     // Catch:{ all -> 0x0150 }
            monitor-enter(r11)
            java.lang.Runnable r1 = r11.f6298c     // Catch:{ all -> 0x014d }
            monitor-exit(r11)     // Catch:{ all -> 0x014d }
            if (r1 == 0) goto L_0x014c
            b2.c r2 = r11.f6299d
            r2.f(r1)
        L_0x014c:
            throw r0
        L_0x014d:
            r0 = move-exception
            monitor-exit(r11)     // Catch:{ all -> 0x014d }
            throw r0
        L_0x0150:
            r0 = move-exception
            monitor-exit(r2)     // Catch:{ all -> 0x0150 }
            throw r0
        L_0x0153:
            r0 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x0153 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: b2.b.run():void");
    }
}
