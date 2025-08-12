package H;

import a.C0073a;
import java.util.ArrayList;
import java.util.List;
import s0.m;

public final class a implements Runnable {

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f298c;

    /* renamed from: d  reason: collision with root package name */
    public final int f299d;

    /* renamed from: f  reason: collision with root package name */
    public final Object f300f;

    public /* synthetic */ a(int i2, int i3, Object obj) {
        this.f298c = i3;
        this.f300f = obj;
        this.f299d = i2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x007f, code lost:
        r1 = r0.getPriority();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:?, code lost:
        ((Z1.b) r6.f300f).getClass();
        r0.setPriority(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0096, code lost:
        if (((Z1.b) r6.f300f).isRunning() == false) goto L_0x00b4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0098, code lost:
        r4 = (Z1.b) r6.f300f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x009e, code lost:
        if (r4.f6267G == null) goto L_0x00b4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:?, code lost:
        r4.f();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x00a4, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:?, code lost:
        a2.b.i(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00a9, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00ab, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00ac, code lost:
        throw r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00ad, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00ae, code lost:
        a2.b.d(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00b4, code lost:
        r0.setPriority(r1);
        r0.setName(r2);
        r4 = (Z1.b) r6.f300f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00bf, code lost:
        monitor-enter(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:?, code lost:
        r0 = ((Z1.b) r6.f300f).f6282w;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00c6, code lost:
        if (r0 == null) goto L_0x00cf;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00c8, code lost:
        r0[r6.f299d] = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00cd, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00cf, code lost:
        monitor-exit(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00d2, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00d3, code lost:
        r0.setPriority(r1);
        r0.setName(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x00dd, code lost:
        monitor-enter(((Z1.b) r6.f300f));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:?, code lost:
        r1 = ((Z1.b) r6.f300f).f6282w;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x00e4, code lost:
        if (r1 != null) goto L_0x00e6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x00e6, code lost:
        r1[r6.f299d] = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x00eb, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x00ee, code lost:
        throw r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x00f0, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void run() {
        /*
            r6 = this;
            int r0 = r6.f298c
            switch(r0) {
                case 0: goto L_0x00f3;
                case 1: goto L_0x003a;
                case 2: goto L_0x000f;
                default: goto L_0x0005;
            }
        L_0x0005:
            java.lang.Object r0 = r6.f300f
            androidx.recyclerview.widget.RecyclerView r0 = (androidx.recyclerview.widget.RecyclerView) r0
            int r1 = r6.f299d
            r0.smoothScrollToPosition(r1)
            return
        L_0x000f:
            java.lang.Object r0 = r6.f300f
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r1 = r0.size()
            int r2 = r6.f299d
            r3 = 1
            r4 = 0
            if (r2 == r3) goto L_0x002b
        L_0x001d:
            if (r4 >= r1) goto L_0x0039
            java.lang.Object r2 = r0.get(r4)
            androidx.emoji2.text.h r2 = (androidx.emoji2.text.h) r2
            r2.a()
            int r4 = r4 + 1
            goto L_0x001d
        L_0x002b:
            if (r4 >= r1) goto L_0x0039
            java.lang.Object r2 = r0.get(r4)
            androidx.emoji2.text.h r2 = (androidx.emoji2.text.h) r2
            r2.b()
            int r4 = r4 + 1
            goto L_0x002b
        L_0x0039:
            return
        L_0x003a:
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            java.lang.Object r1 = r6.f300f
            Z1.b r1 = (Z1.b) r1
            monitor-enter(r1)
            java.lang.Object r2 = r6.f300f     // Catch:{ all -> 0x004e }
            Z1.b r2 = (Z1.b) r2     // Catch:{ all -> 0x004e }
            java.lang.Thread[] r2 = r2.f6282w     // Catch:{ all -> 0x004e }
            if (r2 != 0) goto L_0x0051
            monitor-exit(r1)     // Catch:{ all -> 0x004e }
            goto L_0x00d0
        L_0x004e:
            r0 = move-exception
            goto L_0x00f1
        L_0x0051:
            int r3 = r6.f299d     // Catch:{ all -> 0x004e }
            r2[r3] = r0     // Catch:{ all -> 0x004e }
            java.lang.String r2 = r0.getName()     // Catch:{ all -> 0x004e }
            java.lang.StringBuffer r3 = new java.lang.StringBuffer     // Catch:{ all -> 0x004e }
            r3.<init>()     // Catch:{ all -> 0x004e }
            r3.append(r2)     // Catch:{ all -> 0x004e }
            java.lang.String r4 = " - Acceptor"
            r3.append(r4)     // Catch:{ all -> 0x004e }
            int r4 = r6.f299d     // Catch:{ all -> 0x004e }
            r3.append(r4)     // Catch:{ all -> 0x004e }
            java.lang.String r4 = " "
            r3.append(r4)     // Catch:{ all -> 0x004e }
            java.lang.Object r4 = r6.f300f     // Catch:{ all -> 0x004e }
            Z1.b r4 = (Z1.b) r4     // Catch:{ all -> 0x004e }
            r3.append(r4)     // Catch:{ all -> 0x004e }
            java.lang.String r3 = r3.toString()     // Catch:{ all -> 0x004e }
            r0.setName(r3)     // Catch:{ all -> 0x004e }
            monitor-exit(r1)     // Catch:{ all -> 0x004e }
            int r1 = r0.getPriority()
            r3 = 0
            java.lang.Object r4 = r6.f300f     // Catch:{ all -> 0x00a9 }
            Z1.b r4 = (Z1.b) r4     // Catch:{ all -> 0x00a9 }
            r4.getClass()     // Catch:{ all -> 0x00a9 }
            r0.setPriority(r1)     // Catch:{ all -> 0x00a9 }
        L_0x008e:
            java.lang.Object r4 = r6.f300f     // Catch:{ all -> 0x00a9 }
            Z1.b r4 = (Z1.b) r4     // Catch:{ all -> 0x00a9 }
            boolean r4 = r4.isRunning()     // Catch:{ all -> 0x00a9 }
            if (r4 == 0) goto L_0x00b4
            java.lang.Object r4 = r6.f300f     // Catch:{ all -> 0x00a9 }
            Z1.b r4 = (Z1.b) r4     // Catch:{ all -> 0x00a9 }
            java.net.ServerSocket r5 = r4.f6267G     // Catch:{ all -> 0x00a9 }
            if (r5 == 0) goto L_0x00b4
            r4.f()     // Catch:{ e -> 0x00b2, IOException -> 0x00ad, ThreadDeath -> 0x00ab, all -> 0x00a4 }
            goto L_0x008e
        L_0x00a4:
            r4 = move-exception
            a2.b.i(r4)     // Catch:{ all -> 0x00a9 }
            goto L_0x008e
        L_0x00a9:
            r4 = move-exception
            goto L_0x00d3
        L_0x00ab:
            r4 = move-exception
            throw r4     // Catch:{ all -> 0x00a9 }
        L_0x00ad:
            r4 = move-exception
        L_0x00ae:
            a2.b.d(r4)     // Catch:{ all -> 0x00a9 }
            goto L_0x008e
        L_0x00b2:
            r4 = move-exception
            goto L_0x00ae
        L_0x00b4:
            r0.setPriority(r1)
            r0.setName(r2)
            java.lang.Object r0 = r6.f300f
            r4 = r0
            Z1.b r4 = (Z1.b) r4
            monitor-enter(r4)
            java.lang.Object r0 = r6.f300f     // Catch:{ all -> 0x00cd }
            Z1.b r0 = (Z1.b) r0     // Catch:{ all -> 0x00cd }
            java.lang.Thread[] r0 = r0.f6282w     // Catch:{ all -> 0x00cd }
            if (r0 == 0) goto L_0x00cf
            int r1 = r6.f299d     // Catch:{ all -> 0x00cd }
            r0[r1] = r3     // Catch:{ all -> 0x00cd }
            goto L_0x00cf
        L_0x00cd:
            r0 = move-exception
            goto L_0x00d1
        L_0x00cf:
            monitor-exit(r4)     // Catch:{ all -> 0x00cd }
        L_0x00d0:
            return
        L_0x00d1:
            monitor-exit(r4)     // Catch:{ all -> 0x00cd }
            throw r0
        L_0x00d3:
            r0.setPriority(r1)
            r0.setName(r2)
            java.lang.Object r0 = r6.f300f
            Z1.b r0 = (Z1.b) r0
            monitor-enter(r0)
            java.lang.Object r1 = r6.f300f     // Catch:{ all -> 0x00eb }
            Z1.b r1 = (Z1.b) r1     // Catch:{ all -> 0x00eb }
            java.lang.Thread[] r1 = r1.f6282w     // Catch:{ all -> 0x00eb }
            if (r1 == 0) goto L_0x00ed
            int r2 = r6.f299d     // Catch:{ all -> 0x00eb }
            r1[r2] = r3     // Catch:{ all -> 0x00eb }
            goto L_0x00ed
        L_0x00eb:
            r1 = move-exception
            goto L_0x00ef
        L_0x00ed:
            monitor-exit(r0)     // Catch:{ all -> 0x00eb }
            throw r4
        L_0x00ef:
            monitor-exit(r0)     // Catch:{ all -> 0x00eb }
            throw r1
        L_0x00f1:
            monitor-exit(r1)     // Catch:{ all -> 0x004e }
            throw r0
        L_0x00f3:
            java.lang.Object r0 = r6.f300f
            C.j r0 = (C.j) r0
            java.lang.Object r0 = r0.f101d
            B.o r0 = (B.o) r0
            if (r0 == 0) goto L_0x0102
            int r1 = r6.f299d
            r0.onFontRetrievalFailed(r1)
        L_0x0102:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: H.a.run():void");
    }

    public a(int i2, m mVar) {
        this.f298c = 3;
        this.f299d = i2;
        this.f300f = mVar;
    }

    public a(List list, int i2, Throwable th) {
        this.f298c = 2;
        C0073a.g(list, "initCallbacks cannot be null");
        this.f300f = new ArrayList(list);
        this.f299d = i2;
    }
}
