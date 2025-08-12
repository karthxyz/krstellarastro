package G;

public final class e {

    /* renamed from: a  reason: collision with root package name */
    public boolean f279a;

    /* renamed from: b  reason: collision with root package name */
    public d f280b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f281c;

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0012, code lost:
        if (r0 == null) goto L_0x0024;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
        r0.a();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0018, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0019, code lost:
        monitor-enter(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:?, code lost:
        r2.f281c = false;
        notifyAll();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0020, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0024, code lost:
        monitor-enter(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:?, code lost:
        r2.f281c = false;
        notifyAll();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x002a, code lost:
        monitor-exit(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x002b, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a() {
        /*
            r2 = this;
            monitor-enter(r2)
            boolean r0 = r2.f279a     // Catch:{ all -> 0x0007 }
            if (r0 == 0) goto L_0x0009
            monitor-exit(r2)     // Catch:{ all -> 0x0007 }
            return
        L_0x0007:
            r0 = move-exception
            goto L_0x002f
        L_0x0009:
            r0 = 1
            r2.f279a = r0     // Catch:{ all -> 0x0007 }
            r2.f281c = r0     // Catch:{ all -> 0x0007 }
            G.d r0 = r2.f280b     // Catch:{ all -> 0x0007 }
            monitor-exit(r2)     // Catch:{ all -> 0x0007 }
            r1 = 0
            if (r0 == 0) goto L_0x0024
            r0.a()     // Catch:{ all -> 0x0018 }
            goto L_0x0024
        L_0x0018:
            r0 = move-exception
            monitor-enter(r2)
            r2.f281c = r1     // Catch:{ all -> 0x0021 }
            r2.notifyAll()     // Catch:{ all -> 0x0021 }
            monitor-exit(r2)     // Catch:{ all -> 0x0021 }
            throw r0
        L_0x0021:
            r0 = move-exception
            monitor-exit(r2)     // Catch:{ all -> 0x0021 }
            throw r0
        L_0x0024:
            monitor-enter(r2)
            r2.f281c = r1     // Catch:{ all -> 0x002c }
            r2.notifyAll()     // Catch:{ all -> 0x002c }
            monitor-exit(r2)     // Catch:{ all -> 0x002c }
            return
        L_0x002c:
            r0 = move-exception
            monitor-exit(r2)     // Catch:{ all -> 0x002c }
            throw r0
        L_0x002f:
            monitor-exit(r2)     // Catch:{ all -> 0x0007 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: G.e.a():void");
    }

    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:1:0x0001 */
    /* JADX WARNING: Removed duplicated region for block: B:1:0x0001 A[LOOP:0: B:1:0x0001->B:23:0x0001, LOOP_START, SYNTHETIC, Splitter:B:1:0x0001] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void b(G.d r2) {
        /*
            r1 = this;
            monitor-enter(r1)
        L_0x0001:
            boolean r0 = r1.f281c     // Catch:{ all -> 0x000f }
            if (r0 == 0) goto L_0x0009
            r1.wait()     // Catch:{ InterruptedException -> 0x0001 }
            goto L_0x0001
        L_0x0009:
            G.d r0 = r1.f280b     // Catch:{ all -> 0x000f }
            if (r0 != r2) goto L_0x0011
            monitor-exit(r1)     // Catch:{ all -> 0x000f }
            return
        L_0x000f:
            r2 = move-exception
            goto L_0x001e
        L_0x0011:
            r1.f280b = r2     // Catch:{ all -> 0x000f }
            boolean r0 = r1.f279a     // Catch:{ all -> 0x000f }
            if (r0 == 0) goto L_0x001c
            monitor-exit(r1)     // Catch:{ all -> 0x000f }
            r2.a()
            return
        L_0x001c:
            monitor-exit(r1)     // Catch:{ all -> 0x000f }
            return
        L_0x001e:
            monitor-exit(r1)     // Catch:{ all -> 0x000f }
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: G.e.b(G.d):void");
    }
}
