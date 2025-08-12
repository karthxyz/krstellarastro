package com.google.android.gms.internal.gcm;

import java.io.PrintStream;

public final class zzq {
    private static final zzr zzdq;
    private static final int zzdr;

    public static final class zzd extends zzr {
        public final void zzd(Throwable th, Throwable th2) {
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0062  */
    static {
        /*
            r0 = 1
            java.lang.Integer r1 = zzac()     // Catch:{ all -> 0x002c }
            if (r1 == 0) goto L_0x0017
            int r2 = r1.intValue()     // Catch:{ all -> 0x0015 }
            r3 = 19
            if (r2 < r3) goto L_0x0017
            com.google.android.gms.internal.gcm.zzv r2 = new com.google.android.gms.internal.gcm.zzv     // Catch:{ all -> 0x0015 }
            r2.<init>()     // Catch:{ all -> 0x0015 }
            goto L_0x005d
        L_0x0015:
            r2 = move-exception
            goto L_0x002e
        L_0x0017:
            java.lang.String r2 = "com.google.devtools.build.android.desugar.runtime.twr_disable_mimic"
            boolean r2 = java.lang.Boolean.getBoolean(r2)     // Catch:{ all -> 0x0015 }
            r2 = r2 ^ r0
            if (r2 == 0) goto L_0x0026
            com.google.android.gms.internal.gcm.zzu r2 = new com.google.android.gms.internal.gcm.zzu     // Catch:{ all -> 0x0015 }
            r2.<init>()     // Catch:{ all -> 0x0015 }
            goto L_0x005d
        L_0x0026:
            com.google.android.gms.internal.gcm.zzq$zzd r2 = new com.google.android.gms.internal.gcm.zzq$zzd     // Catch:{ all -> 0x0015 }
            r2.<init>()     // Catch:{ all -> 0x0015 }
            goto L_0x005d
        L_0x002c:
            r2 = move-exception
            r1 = 0
        L_0x002e:
            java.io.PrintStream r3 = java.lang.System.err
            java.lang.Class<com.google.android.gms.internal.gcm.zzq$zzd> r4 = com.google.android.gms.internal.gcm.zzq.zzd.class
            java.lang.String r4 = r4.getName()
            int r5 = r4.length()
            int r5 = r5 + 133
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>(r5)
            java.lang.String r5 = "An error has occurred when initializing the try-with-resources desuguring strategy. The default strategy "
            r6.append(r5)
            r6.append(r4)
            java.lang.String r4 = "will be used. The error is: "
            r6.append(r4)
            java.lang.String r4 = r6.toString()
            r3.println(r4)
            r2.printStackTrace(r3)
            com.google.android.gms.internal.gcm.zzq$zzd r2 = new com.google.android.gms.internal.gcm.zzq$zzd
            r2.<init>()
        L_0x005d:
            zzdq = r2
            if (r1 != 0) goto L_0x0062
            goto L_0x0066
        L_0x0062:
            int r0 = r1.intValue()
        L_0x0066:
            zzdr = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.gcm.zzq.<clinit>():void");
    }

    private static Integer zzac() {
        try {
            return (Integer) Class.forName("android.os.Build$VERSION").getField("SDK_INT").get((Object) null);
        } catch (Exception e2) {
            PrintStream printStream = System.err;
            printStream.println("Failed to retrieve value from android.os.Build$VERSION.SDK_INT due to the following exception.");
            e2.printStackTrace(printStream);
            return null;
        }
    }

    public static void zzd(Throwable th, Throwable th2) {
        zzdq.zzd(th, th2);
    }
}
