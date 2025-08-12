package com.google.android.gms.internal.play_billing;

public final class zzjv extends zzfi implements zzgm {
    /* access modifiers changed from: private */
    public static final zzjv zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private long zzg;
    private boolean zzh;
    private int zzi;

    static {
        zzjv zzjv = new zzjv();
        zzb = zzjv;
        zzfi.zzw(zzjv.class, zzjv);
    }

    private zzjv() {
    }

    public static /* synthetic */ void zzA(zzjv zzjv, boolean z2) {
        zzjv.zzd |= 8;
        zzjv.zzh = z2;
    }

    public static /* synthetic */ void zzB(zzjv zzjv, int i2) {
        zzjv.zzd |= 16;
        zzjv.zzi = i2;
    }

    public static /* synthetic */ void zzC(zzjv zzjv, long j2) {
        zzjv.zzd |= 4;
        zzjv.zzg = j2;
    }

    public static /* synthetic */ void zzD(zzjv zzjv, boolean z2) {
        zzjv.zzd |= 2;
        zzjv.zzf = true;
    }

    public static zzjt zzc() {
        return (zzjt) zzb.zzl();
    }

    public final Object zzb(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return zzfi.zzt(zzb, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003ဂ\u0002\u0004ဇ\u0003\u0005င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi"});
        } else if (i3 == 3) {
            return new zzjv();
        } else {
            if (i3 == 4) {
                return new zzjt((zzju) null);
            }
            if (i3 == 5) {
                return zzb;
            }
            throw null;
        }
    }
}
