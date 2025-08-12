package J0;

public abstract class b {

    /* renamed from: a  reason: collision with root package name */
    public static final c f1653a;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: J0.c} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v4, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v11, resolved type: J0.c} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v12, resolved type: J0.c} */
    /* JADX WARNING: Multi-variable type inference failed */
    static {
        /*
            java.util.concurrent.atomic.AtomicReference r0 = new java.util.concurrent.atomic.AtomicReference
            r0.<init>()
            java.lang.String r1 = "io.grpc.override.ContextStorageOverride"
            java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch:{ ClassNotFoundException -> 0x001f, Exception -> 0x001d }
            java.lang.Class<J0.c> r2 = J0.c.class
            java.lang.Class r1 = r1.asSubclass(r2)     // Catch:{ ClassNotFoundException -> 0x001f, Exception -> 0x001d }
            r2 = 0
            java.lang.reflect.Constructor r1 = r1.getConstructor(r2)     // Catch:{ ClassNotFoundException -> 0x001f, Exception -> 0x001d }
            java.lang.Object r1 = r1.newInstance(r2)     // Catch:{ ClassNotFoundException -> 0x001f, Exception -> 0x001d }
            J0.c r1 = (J0.c) r1     // Catch:{ ClassNotFoundException -> 0x001f, Exception -> 0x001d }
            goto L_0x0031
        L_0x001d:
            r0 = move-exception
            goto L_0x0021
        L_0x001f:
            r1 = move-exception
            goto L_0x0029
        L_0x0021:
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r2 = "Storage override failed to initialize"
            r1.<init>(r2, r0)
            throw r1
        L_0x0029:
            r0.set(r1)
            J0.h r1 = new J0.h
            r1.<init>()
        L_0x0031:
            f1653a = r1
            java.lang.Object r0 = r0.get()
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            if (r0 == 0) goto L_0x0044
            java.util.logging.Logger r1 = J0.d.f1654c
            java.util.logging.Level r2 = java.util.logging.Level.FINE
            java.lang.String r3 = "Storage override doesn't exist. Using default"
            r1.log(r2, r3, r0)
        L_0x0044:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: J0.b.<clinit>():void");
    }
}
