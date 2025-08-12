package org.mortbay.component;

import a2.b;
import c2.h;

public abstract class a implements c {
    static /* synthetic */ Class class$org$mortbay$component$LifeCycle$Listener;
    private final int FAILED = -1;
    private final int STARTED = 2;
    private final int STARTING = 1;
    private final int STOPPED = 0;
    private final int STOPPING = 3;
    protected b[] _listeners;
    private Object _lock = new Object();
    private volatile int _state = 0;

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e2) {
            throw new NoClassDefFoundError().initCause(e2);
        }
    }

    public final void a(Throwable th) {
        StringBuffer stringBuffer = new StringBuffer("failed ");
        stringBuffer.append(this);
        stringBuffer.append(": ");
        stringBuffer.append(th);
        b.g(stringBuffer.toString());
        b.c(th);
        this._state = -1;
        b[] bVarArr = this._listeners;
        if (bVarArr != null && bVarArr.length > 0) {
            b bVar = bVarArr[0];
            throw null;
        }
    }

    public void addLifeCycleListener(b bVar) {
        b[] bVarArr = this._listeners;
        Class cls = class$org$mortbay$component$LifeCycle$Listener;
        if (cls == null) {
            cls = class$("org.mortbay.component.LifeCycle$Listener");
            class$org$mortbay$component$LifeCycle$Listener = cls;
        }
        this._listeners = (b[]) h.h(bVarArr, bVar, cls);
    }

    public final void b() {
        this._state = 2;
        b[] bVarArr = this._listeners;
        if (bVarArr != null && bVarArr.length > 0) {
            b bVar = bVarArr[0];
            throw null;
        }
    }

    public final void c() {
        this._state = 1;
        b[] bVarArr = this._listeners;
        if (bVarArr != null && bVarArr.length > 0) {
            b bVar = bVarArr[0];
            throw null;
        }
    }

    public final void d() {
        this._state = 0;
        b[] bVarArr = this._listeners;
        if (bVarArr != null && bVarArr.length > 0) {
            b bVar = bVarArr[0];
            throw null;
        }
    }

    public abstract void doStart();

    public abstract void doStop();

    public final void e() {
        this._state = 3;
        b[] bVarArr = this._listeners;
        if (bVarArr != null && bVarArr.length > 0) {
            b bVar = bVarArr[0];
            throw null;
        }
    }

    public boolean isFailed() {
        return this._state == -1;
    }

    public boolean isRunning() {
        return this._state == 2 || this._state == 1;
    }

    public boolean isStarted() {
        return this._state == 2;
    }

    public boolean isStarting() {
        return this._state == 1;
    }

    public boolean isStopped() {
        return this._state == 0;
    }

    public boolean isStopping() {
        return this._state == 3;
    }

    /* JADX WARNING: type inference failed for: r5v4, types: [java.lang.Object[], java.lang.Object] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void removeLifeCycleListener(org.mortbay.component.b r5) {
        /*
            r4 = this;
            org.mortbay.component.b[] r0 = r4._listeners
            if (r5 == 0) goto L_0x003b
            if (r0 != 0) goto L_0x0007
            goto L_0x003b
        L_0x0007:
            int r1 = r0.length
        L_0x0008:
            int r2 = r1 + -1
            if (r1 <= 0) goto L_0x003b
            r3 = r0[r2]
            r3 = 0
            boolean r3 = r5.equals(r3)
            if (r3 == 0) goto L_0x0039
            java.lang.Class r5 = r0.getClass()
            java.lang.Class r5 = r5.getComponentType()
            int r3 = java.lang.reflect.Array.getLength(r0)
            int r3 = r3 + -1
            java.lang.Object r5 = java.lang.reflect.Array.newInstance(r5, r3)
            java.lang.Object[] r5 = (java.lang.Object[]) r5
            if (r2 <= 0) goto L_0x002f
            r3 = 0
            java.lang.System.arraycopy(r0, r3, r5, r3, r2)
        L_0x002f:
            int r3 = r0.length
            if (r1 >= r3) goto L_0x0037
            int r3 = r0.length
            int r3 = r3 - r1
            java.lang.System.arraycopy(r0, r1, r5, r2, r3)
        L_0x0037:
            r0 = r5
            goto L_0x003b
        L_0x0039:
            r1 = r2
            goto L_0x0008
        L_0x003b:
            org.mortbay.component.b[] r0 = (org.mortbay.component.b[]) r0
            org.mortbay.component.b[] r0 = (org.mortbay.component.b[]) r0
            r4._listeners = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.mortbay.component.a.removeLifeCycleListener(org.mortbay.component.b):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0025, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void start() {
        /*
            r3 = this;
            java.lang.Object r0 = r3._lock
            monitor-enter(r0)
            int r1 = r3._state     // Catch:{ Exception -> 0x0022, Error -> 0x0020 }
            r2 = 2
            if (r1 == r2) goto L_0x0024
            int r1 = r3._state     // Catch:{ Exception -> 0x0022, Error -> 0x0020 }
            r2 = 1
            if (r1 != r2) goto L_0x000e
            goto L_0x0024
        L_0x000e:
            r3.c()     // Catch:{ Exception -> 0x0022, Error -> 0x0020 }
            r3.doStart()     // Catch:{ Exception -> 0x0022, Error -> 0x0020 }
            java.lang.String r1 = "started {}"
            a2.b.a(r3, r1)     // Catch:{ Exception -> 0x0022, Error -> 0x0020 }
            r3.b()     // Catch:{ Exception -> 0x0022, Error -> 0x0020 }
            monitor-exit(r0)     // Catch:{ all -> 0x001e }
            return
        L_0x001e:
            r1 = move-exception
            goto L_0x002e
        L_0x0020:
            r1 = move-exception
            goto L_0x0026
        L_0x0022:
            r1 = move-exception
            goto L_0x002a
        L_0x0024:
            monitor-exit(r0)     // Catch:{ all -> 0x001e }
            return
        L_0x0026:
            r3.a(r1)     // Catch:{ all -> 0x001e }
            throw r1     // Catch:{ all -> 0x001e }
        L_0x002a:
            r3.a(r1)     // Catch:{ all -> 0x001e }
            throw r1     // Catch:{ all -> 0x001e }
        L_0x002e:
            monitor-exit(r0)     // Catch:{ all -> 0x001e }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.mortbay.component.a.start():void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0024, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void stop() {
        /*
            r3 = this;
            java.lang.Object r0 = r3._lock
            monitor-enter(r0)
            int r1 = r3._state     // Catch:{ Exception -> 0x0021, Error -> 0x001f }
            r2 = 3
            if (r1 == r2) goto L_0x0023
            int r1 = r3._state     // Catch:{ Exception -> 0x0021, Error -> 0x001f }
            if (r1 != 0) goto L_0x000d
            goto L_0x0023
        L_0x000d:
            r3.e()     // Catch:{ Exception -> 0x0021, Error -> 0x001f }
            r3.doStop()     // Catch:{ Exception -> 0x0021, Error -> 0x001f }
            java.lang.String r1 = "stopped {}"
            a2.b.a(r3, r1)     // Catch:{ Exception -> 0x0021, Error -> 0x001f }
            r3.d()     // Catch:{ Exception -> 0x0021, Error -> 0x001f }
            monitor-exit(r0)     // Catch:{ all -> 0x001d }
            return
        L_0x001d:
            r1 = move-exception
            goto L_0x002d
        L_0x001f:
            r1 = move-exception
            goto L_0x0025
        L_0x0021:
            r1 = move-exception
            goto L_0x0029
        L_0x0023:
            monitor-exit(r0)     // Catch:{ all -> 0x001d }
            return
        L_0x0025:
            r3.a(r1)     // Catch:{ all -> 0x001d }
            throw r1     // Catch:{ all -> 0x001d }
        L_0x0029:
            r3.a(r1)     // Catch:{ all -> 0x001d }
            throw r1     // Catch:{ all -> 0x001d }
        L_0x002d:
            monitor-exit(r0)     // Catch:{ all -> 0x001d }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.mortbay.component.a.stop():void");
    }
}
