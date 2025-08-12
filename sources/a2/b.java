package a2;

public abstract class b {

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f6287a = {"getTargetException", "getTargetError", "getException", "getRootCause"};

    /* renamed from: b  reason: collision with root package name */
    public static final Class[] f6288b = new Class[0];

    /* renamed from: c  reason: collision with root package name */
    public static String f6289c;

    /* renamed from: d  reason: collision with root package name */
    public static boolean f6290d;

    /* renamed from: e  reason: collision with root package name */
    public static boolean f6291e;

    /* renamed from: f  reason: collision with root package name */
    public static final c f6292f;
    public static final /* synthetic */ Class g;

    /* renamed from: h  reason: collision with root package name */
    public static final /* synthetic */ Class f6293h;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v0, resolved type: java.lang.Class<a2.d>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v1, resolved type: java.lang.Class<a2.d>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v2, resolved type: java.lang.Class<?>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v3, resolved type: java.lang.Class<?>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v4, resolved type: java.lang.Class<?>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v5, resolved type: java.lang.Class<?>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v8, resolved type: java.lang.Class<?>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v9, resolved type: java.lang.Class<?>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v10, resolved type: java.lang.Class<?>} */
    /* JADX WARNING: type inference failed for: r1v6, types: [java.lang.Object, a2.c, a2.d] */
    /* JADX WARNING: Multi-variable type inference failed */
    static {
        /*
            java.lang.String r0 = "getTargetException"
            java.lang.String r1 = "getTargetError"
            java.lang.String r2 = "getException"
            java.lang.String r3 = "getRootCause"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1, r2, r3}
            f6287a = r0
            r0 = 0
            java.lang.Class[] r1 = new java.lang.Class[r0]
            f6288b = r1
            a2.a r1 = new a2.a
            r1.<init>(r0)
            java.security.AccessController.doPrivileged(r1)
            java.lang.Class r0 = g     // Catch:{ all -> 0x0024 }
            if (r0 != 0) goto L_0x0031
            java.lang.Class<a2.b> r0 = a2.b.class
            g = r0     // Catch:{ all -> 0x0024 }
            goto L_0x0031
        L_0x0024:
            r0 = move-exception
            goto L_0x0078
        L_0x0026:
            r0 = move-exception
            java.lang.NoClassDefFoundError r1 = new java.lang.NoClassDefFoundError     // Catch:{ all -> 0x0024 }
            r1.<init>()     // Catch:{ all -> 0x0024 }
            java.lang.Throwable r0 = r1.initCause(r0)     // Catch:{ all -> 0x0024 }
            throw r0     // Catch:{ all -> 0x0024 }
        L_0x0031:
            java.lang.String r1 = f6289c     // Catch:{ all -> 0x0024 }
            java.lang.Thread r2 = java.lang.Thread.currentThread()     // Catch:{ all -> 0x0024 }
            java.lang.ClassLoader r2 = r2.getContextClassLoader()     // Catch:{ all -> 0x0024 }
            r3 = 0
            r4 = r3
            r5 = r4
        L_0x003e:
            if (r4 != 0) goto L_0x004d
            if (r2 == 0) goto L_0x004d
            java.lang.Class r4 = r2.loadClass(r1)     // Catch:{ ClassNotFoundException -> 0x0047 }
            goto L_0x004b
        L_0x0047:
            r2 = move-exception
            if (r5 != 0) goto L_0x004b
            r5 = r2
        L_0x004b:
            r2 = r3
            goto L_0x003e
        L_0x004d:
            java.lang.ClassLoader r0 = r0.getClassLoader()     // Catch:{ all -> 0x0024 }
        L_0x0051:
            if (r4 != 0) goto L_0x0061
            if (r0 == 0) goto L_0x0061
            java.lang.Class r0 = r0.loadClass(r1)     // Catch:{ ClassNotFoundException -> 0x005b }
            r4 = r0
            goto L_0x005f
        L_0x005b:
            r0 = move-exception
            if (r5 != 0) goto L_0x005f
            r5 = r0
        L_0x005f:
            r0 = r3
            goto L_0x0051
        L_0x0061:
            if (r4 != 0) goto L_0x006c
            java.lang.Class r4 = java.lang.Class.forName(r1)     // Catch:{ ClassNotFoundException -> 0x0068 }
            goto L_0x006c
        L_0x0068:
            r0 = move-exception
            if (r5 != 0) goto L_0x006c
            r5 = r0
        L_0x006c:
            if (r4 == 0) goto L_0x0077
            java.lang.Object r0 = r4.newInstance()     // Catch:{ all -> 0x0024 }
            a2.c r0 = (a2.c) r0     // Catch:{ all -> 0x0024 }
            f6292f = r0     // Catch:{ all -> 0x0024 }
            goto L_0x00ae
        L_0x0077:
            throw r5     // Catch:{ all -> 0x0024 }
        L_0x0078:
            java.lang.Class r1 = f6293h
            if (r1 != 0) goto L_0x0082
            java.lang.Class<a2.d> r1 = a2.d.class
            c2.c r2 = a2.d.f6294c     // Catch:{ ClassNotFoundException -> 0x0084 }
            f6293h = r1
        L_0x0082:
            r4 = r1
            goto L_0x008f
        L_0x0084:
            r0 = move-exception
            java.lang.NoClassDefFoundError r1 = new java.lang.NoClassDefFoundError
            r1.<init>()
            java.lang.Throwable r0 = r1.initCause(r0)
            throw r0
        L_0x008f:
            a2.d r1 = new a2.d
            r1.<init>()
            java.lang.StringBuffer r2 = new java.lang.StringBuffer
            r2.<init>()
            r1.f6297b = r2
            java.lang.String r2 = ""
            r1.f6296a = r2
            f6292f = r1
            java.lang.String r1 = r4.getName()
            f6289c = r1
            boolean r1 = f6290d
            if (r1 == 0) goto L_0x00ae
            r0.printStackTrace()
        L_0x00ae:
            a2.c r0 = f6292f
            java.lang.String r1 = r4.getName()
            r2 = r0
            a2.d r2 = (a2.d) r2
            java.lang.String r3 = "Logging to {} via {}"
            r2.f(r0, r3, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: a2.b.<clinit>():void");
    }

    public static void a(Object obj, String str) {
        c cVar = f6292f;
        if (cVar != null) {
            ((d) cVar).a(obj, str);
        }
    }

    public static void b(String str) {
        c cVar = f6292f;
        if (cVar != null) {
            ((d) cVar).a((Object) null, str);
        }
    }

    public static void c(Throwable th) {
        c cVar = f6292f;
        if (cVar != null && e()) {
            ((d) cVar).b("EXCEPTION ", th);
            f(th);
        }
    }

    public static void d(Exception exc) {
        c cVar = f6292f;
        if (cVar != null) {
            if (f6291e) {
                ((d) cVar).i("IGNORED", exc);
            } else if (f6290d) {
                ((d) cVar).b("IGNORED", exc);
            } else {
                return;
            }
            f(exc);
        }
    }

    public static boolean e() {
        c cVar = f6292f;
        if (cVar == null) {
            return false;
        }
        ((d) cVar).getClass();
        return d.f6295d;
    }

    public static void f(Throwable th) {
        for (int i2 = 0; i2 < 4; i2++) {
            try {
                Throwable th2 = (Throwable) th.getClass().getMethod(f6287a[i2], f6288b).invoke(th, (Object[]) null);
                if (!(th2 == null || th2 == th)) {
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append("Nested in ");
                    stringBuffer.append(th);
                    stringBuffer.append(":");
                    h(stringBuffer.toString(), th2);
                }
            } catch (Exception unused) {
            }
        }
    }

    public static void g(String str) {
        c cVar = f6292f;
        if (cVar != null) {
            ((d) cVar).h((Object) null, str);
        }
    }

    public static void h(String str, Throwable th) {
        c cVar = f6292f;
        if (cVar != null) {
            ((d) cVar).i(str, th);
            f(th);
        }
    }

    public static void i(Throwable th) {
        c cVar = f6292f;
        if (cVar != null) {
            ((d) cVar).i("EXCEPTION ", th);
            f(th);
        }
    }
}
