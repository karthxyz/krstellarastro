package com.google.android.gms.internal.drive;

import com.google.android.gms.internal.drive.zzkk;

public final class zzfd extends zzkk<zzfd, zza> implements zzls {
    private static volatile zzmb<zzfd> zzhk;
    /* access modifiers changed from: private */
    public static final zzfd zzhq;
    private int zzhd;
    private long zzhg = -1;
    private byte zzhi = 2;
    private long zzhn = -1;

    public static final class zza extends zzkk.zza<zzfd, zza> implements zzls {
        private zza() {
            super(zzfd.zzhq);
        }

        public final zza zzi(long j2) {
            zzdb();
            ((zzfd) this.zzru).zzf(j2);
            return this;
        }

        public final zza zzj(long j2) {
            zzdb();
            ((zzfd) this.zzru).zza(j2);
            return this;
        }

        public /* synthetic */ zza(zzfe zzfe) {
            this();
        }
    }

    static {
        zzfd zzfd = new zzfd();
        zzhq = zzfd;
        zzkk.zza(zzfd.class, zzfd);
    }

    private zzfd() {
    }

    public static zza zzap() {
        return (zza) zzhq.zzcw();
    }

    /* access modifiers changed from: private */
    public final void zzf(long j2) {
        this.zzhd |= 1;
        this.zzhn = j2;
    }

    /* JADX WARNING: type inference failed for: r3v14, types: [com.google.android.gms.internal.drive.zzmb<com.google.android.gms.internal.drive.zzfd>, com.google.android.gms.internal.drive.zzkk$zzb] */
    public final Object zza(int i2, Object obj, Object obj2) {
        zzmb<zzfd> zzmb;
        int i3 = 0;
        switch (zzfe.zzhl[i2 - 1]) {
            case 1:
                return new zzfd();
            case 2:
                return new zza((zzfe) null);
            case 3:
                return zzkk.zza((zzlq) zzhq, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001Ԑ\u0000\u0002Ԑ\u0001", new Object[]{"zzhd", "zzhn", "zzhg"});
            case 4:
                return zzhq;
            case 5:
                zzmb<zzfd> zzmb2 = zzhk;
                zzmb<zzfd> zzmb3 = zzmb2;
                if (zzmb2 == null) {
                    synchronized (zzfd.class) {
                        try {
                            zzmb<zzfd> zzmb4 = zzhk;
                            zzmb = zzmb4;
                            if (zzmb4 == null) {
                                ? zzb = new zzkk.zzb(zzhq);
                                zzhk = zzb;
                                zzmb = zzb;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    zzmb3 = zzmb;
                }
                return zzmb3;
            case 6:
                return Byte.valueOf(this.zzhi);
            case 7:
                if (obj != null) {
                    i3 = 1;
                }
                this.zzhi = (byte) i3;
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    /* access modifiers changed from: private */
    public final void zza(long j2) {
        this.zzhd |= 2;
        this.zzhg = j2;
    }
}
