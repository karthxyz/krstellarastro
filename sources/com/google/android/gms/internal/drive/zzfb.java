package com.google.android.gms.internal.drive;

import com.google.android.gms.internal.drive.zzkk;

public final class zzfb extends zzkk<zzfb, zza> implements zzls {
    private static volatile zzmb<zzfb> zzhk;
    /* access modifiers changed from: private */
    public static final zzfb zzhp;
    private int zzhd;
    private int zzhe = 1;
    private long zzhg = -1;
    private byte zzhi = 2;
    private String zzhm = "";
    private long zzhn = -1;
    private int zzho = -1;

    public static final class zza extends zzkk.zza<zzfb, zza> implements zzls {
        private zza() {
            super(zzfb.zzhp);
        }

        public final zza zze(String str) {
            zzdb();
            ((zzfb) this.zzru).zzd(str);
            return this;
        }

        public final zza zzg(long j2) {
            zzdb();
            ((zzfb) this.zzru).zzf(j2);
            return this;
        }

        public final zza zzh(long j2) {
            zzdb();
            ((zzfb) this.zzru).zza(j2);
            return this;
        }

        public final zza zzm(int i2) {
            zzdb();
            ((zzfb) this.zzru).zzj(1);
            return this;
        }

        public final zza zzn(int i2) {
            zzdb();
            ((zzfb) this.zzru).zzl(i2);
            return this;
        }

        public /* synthetic */ zza(zzfc zzfc) {
            this();
        }
    }

    static {
        zzfb zzfb = new zzfb();
        zzhp = zzfb;
        zzkk.zza(zzfb.class, zzfb);
    }

    private zzfb() {
    }

    public static zzfb zza(byte[] bArr, zzjx zzjx) {
        return (zzfb) zzkk.zza(zzhp, bArr, zzjx);
    }

    public static zza zzan() {
        return (zza) zzhp.zzcw();
    }

    /* access modifiers changed from: private */
    public final void zzd(String str) {
        str.getClass();
        this.zzhd |= 2;
        this.zzhm = str;
    }

    /* access modifiers changed from: private */
    public final void zzf(long j2) {
        this.zzhd |= 4;
        this.zzhn = j2;
    }

    /* access modifiers changed from: private */
    public final void zzj(int i2) {
        this.zzhd |= 1;
        this.zzhe = i2;
    }

    /* access modifiers changed from: private */
    public final void zzl(int i2) {
        this.zzhd |= 16;
        this.zzho = i2;
    }

    public final String getResourceId() {
        return this.zzhm;
    }

    public final int getResourceType() {
        return this.zzho;
    }

    public final long zzal() {
        return this.zzhn;
    }

    public final long zzam() {
        return this.zzhg;
    }

    /* JADX WARNING: type inference failed for: r3v14, types: [com.google.android.gms.internal.drive.zzmb<com.google.android.gms.internal.drive.zzfb>, com.google.android.gms.internal.drive.zzkk$zzb] */
    public final Object zza(int i2, Object obj, Object obj2) {
        zzmb<zzfb> zzmb;
        int i3 = 0;
        switch (zzfc.zzhl[i2 - 1]) {
            case 1:
                return new zzfb();
            case 2:
                return new zza((zzfc) null);
            case 3:
                return zzkk.zza((zzlq) zzhp, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0004\u0001Ԅ\u0000\u0002Ԉ\u0001\u0003Ԑ\u0002\u0004Ԑ\u0003\u0005\u0004\u0004", new Object[]{"zzhd", "zzhe", "zzhm", "zzhn", "zzhg", "zzho"});
            case 4:
                return zzhp;
            case 5:
                zzmb<zzfb> zzmb2 = zzhk;
                zzmb<zzfb> zzmb3 = zzmb2;
                if (zzmb2 == null) {
                    synchronized (zzfb.class) {
                        try {
                            zzmb<zzfb> zzmb4 = zzhk;
                            zzmb = zzmb4;
                            if (zzmb4 == null) {
                                ? zzb = new zzkk.zzb(zzhp);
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
        this.zzhd |= 8;
        this.zzhg = j2;
    }
}
