package M0;

import java.util.logging.Logger;

public abstract class s {

    /* renamed from: a  reason: collision with root package name */
    public static final Logger f1725a = Logger.getLogger(s.class.getName());

    /* renamed from: b  reason: collision with root package name */
    public static final m f1726b;

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v7, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v6, resolved type: M0.m} */
    /* JADX WARNING: Multi-variable type inference failed */
    static {
        /*
            java.lang.Class<M0.s> r0 = M0.s.class
            java.lang.String r0 = r0.getName()
            java.util.logging.Logger r0 = java.util.logging.Logger.getLogger(r0)
            f1725a = r0
            java.lang.Class<M0.m> r0 = M0.m.class
            java.lang.ClassLoader r0 = r0.getClassLoader()
            r1 = 1
            java.lang.String r2 = "io.opencensus.impl.trace.TraceComponentImpl"
            java.lang.Class r2 = java.lang.Class.forName(r2, r1, r0)     // Catch:{ ClassNotFoundException -> 0x0020 }
            java.lang.Object r2 = android.support.v4.media.session.b.i(r2)     // Catch:{ ClassNotFoundException -> 0x0020 }
            M0.m r2 = (M0.m) r2     // Catch:{ ClassNotFoundException -> 0x0020 }
            goto L_0x0045
        L_0x0020:
            r2 = move-exception
            java.util.logging.Level r3 = java.util.logging.Level.FINE
            java.util.logging.Logger r4 = f1725a
            java.lang.String r5 = "Couldn't load full implementation for TraceComponent, now trying to load lite implementation."
            r4.log(r3, r5, r2)
            java.lang.String r2 = "io.opencensus.impllite.trace.TraceComponentImplLite"
            java.lang.Class r0 = java.lang.Class.forName(r2, r1, r0)     // Catch:{ ClassNotFoundException -> 0x0038 }
            java.lang.Object r0 = android.support.v4.media.session.b.i(r0)     // Catch:{ ClassNotFoundException -> 0x0038 }
            r2 = r0
            M0.m r2 = (M0.m) r2     // Catch:{ ClassNotFoundException -> 0x0038 }
            goto L_0x0045
        L_0x0038:
            r0 = move-exception
            java.util.logging.Level r1 = java.util.logging.Level.FINE
            java.lang.String r2 = "Couldn't load lite implementation for TraceComponent, now using default implementation for TraceComponent."
            r4.log(r1, r2, r0)
            M0.m r2 = new M0.m
            r2.<init>()
        L_0x0045:
            f1726b = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: M0.s.<clinit>():void");
    }
}
