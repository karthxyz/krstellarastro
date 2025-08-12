package com.google.android.gms.internal.drive;

public class zzkx {
    private static final zzjx zzng = zzjx.zzci();
    private zzjc zzth;
    private volatile zzlq zzti;
    private volatile zzjc zztj;

    /* JADX WARNING: Can't wrap try/catch for region: R(4:8|9|10|11) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:10:0x0014 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final com.google.android.gms.internal.drive.zzlq zzh(com.google.android.gms.internal.drive.zzlq r2) {
        /*
            r1 = this;
            com.google.android.gms.internal.drive.zzlq r0 = r1.zzti
            if (r0 != 0) goto L_0x001d
            monitor-enter(r1)
            com.google.android.gms.internal.drive.zzlq r0 = r1.zzti     // Catch:{ all -> 0x000b }
            if (r0 == 0) goto L_0x000d
        L_0x0009:
            monitor-exit(r1)     // Catch:{ all -> 0x000b }
            goto L_0x001d
        L_0x000b:
            r2 = move-exception
            goto L_0x001b
        L_0x000d:
            r1.zzti = r2     // Catch:{ zzkq -> 0x0014 }
            com.google.android.gms.internal.drive.zzjc r0 = com.google.android.gms.internal.drive.zzjc.zznq     // Catch:{ zzkq -> 0x0014 }
            r1.zztj = r0     // Catch:{ zzkq -> 0x0014 }
            goto L_0x0009
        L_0x0014:
            r1.zzti = r2     // Catch:{ all -> 0x000b }
            com.google.android.gms.internal.drive.zzjc r2 = com.google.android.gms.internal.drive.zzjc.zznq     // Catch:{ all -> 0x000b }
            r1.zztj = r2     // Catch:{ all -> 0x000b }
            goto L_0x0009
        L_0x001b:
            monitor-exit(r1)     // Catch:{ all -> 0x000b }
            throw r2
        L_0x001d:
            com.google.android.gms.internal.drive.zzlq r2 = r1.zzti
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.drive.zzkx.zzh(com.google.android.gms.internal.drive.zzlq):com.google.android.gms.internal.drive.zzlq");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzkx)) {
            return false;
        }
        zzkx zzkx = (zzkx) obj;
        zzlq zzlq = this.zzti;
        zzlq zzlq2 = zzkx.zzti;
        return (zzlq == null && zzlq2 == null) ? zzbl().equals(zzkx.zzbl()) : (zzlq == null || zzlq2 == null) ? zzlq != null ? zzlq.equals(zzkx.zzh(zzlq.zzda())) : zzh(zzlq2.zzda()).equals(zzlq2) : zzlq.equals(zzlq2);
    }

    public int hashCode() {
        return 1;
    }

    public final zzjc zzbl() {
        if (this.zztj != null) {
            return this.zztj;
        }
        synchronized (this) {
            try {
                if (this.zztj != null) {
                    zzjc zzjc = this.zztj;
                    return zzjc;
                }
                this.zztj = this.zzti == null ? zzjc.zznq : this.zzti.zzbl();
                zzjc zzjc2 = this.zztj;
                return zzjc2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final int zzcx() {
        if (this.zztj != null) {
            return this.zztj.size();
        }
        if (this.zzti != null) {
            return this.zzti.zzcx();
        }
        return 0;
    }

    public final zzlq zzi(zzlq zzlq) {
        zzlq zzlq2 = this.zzti;
        this.zzth = null;
        this.zztj = null;
        this.zzti = zzlq;
        return zzlq2;
    }
}
