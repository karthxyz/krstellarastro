package com.google.android.gms.internal.play_billing;

public final class zzib extends zzfi implements zzgm {
    /* access modifiers changed from: private */
    public static final zzib zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private int zzh;

    static {
        zzib zzib = new zzib();
        zzb = zzib;
        zzfi.zzw(zzib.class, zzib);
    }

    private zzib() {
    }

    public static /* synthetic */ void zzB(zzib zzib, zzil zzil) {
        zzib.zzh = zzil.zza();
        zzib.zzd |= 2;
    }

    public static /* synthetic */ void zzC(zzib zzib, zziz zziz) {
        zziz.getClass();
        zzib.zzf = zziz;
        zzib.zze = 2;
    }

    public static /* synthetic */ void zzD(zzib zzib, zzjf zzjf) {
        zzjf.getClass();
        zzib.zzf = zzjf;
        zzib.zze = 4;
    }

    public static /* synthetic */ void zzE(zzib zzib, zzjv zzjv) {
        zzjv.getClass();
        zzib.zzf = zzjv;
        zzib.zze = 3;
    }

    public static /* synthetic */ void zzF(zzib zzib, int i2) {
        zzib.zzg = i2 - 1;
        zzib.zzd |= 1;
    }

    public static zzhz zzc() {
        return (zzhz) zzb.zzl();
    }

    public final zzjf zzA() {
        return this.zze == 4 ? (zzjf) this.zzf : zzjf.zzd();
    }

    public final Object zzb(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return zzfi.zzt(zzb, "\u0004\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005᠌\u0001", new Object[]{"zzf", "zze", "zzd", "zzg", zzhy.zza, zziz.class, zzjv.class, zzjf.class, "zzh", zzik.zza});
        } else if (i3 == 3) {
            return new zzib();
        } else {
            if (i3 == 4) {
                return new zzhz((zzia) null);
            }
            if (i3 == 5) {
                return zzb;
            }
            throw null;
        }
    }
}
