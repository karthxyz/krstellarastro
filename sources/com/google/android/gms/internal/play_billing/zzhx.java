package com.google.android.gms.internal.play_billing;

public final class zzhx extends zzfi implements zzgm {
    /* access modifiers changed from: private */
    public static final zzhx zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private zzig zzh;
    private int zzi;

    static {
        zzhx zzhx = new zzhx();
        zzb = zzhx;
        zzfi.zzw(zzhx.class, zzhx);
    }

    private zzhx() {
    }

    public static zzhx zzA(byte[] bArr, zzeu zzeu) {
        return (zzhx) zzfi.zzp(zzb, bArr, zzeu);
    }

    public static /* synthetic */ void zzC(zzhx zzhx, zzil zzil) {
        zzhx.zzi = zzil.zza();
        zzhx.zzd |= 4;
    }

    public static /* synthetic */ void zzD(zzhx zzhx, zzig zzig) {
        zzig.getClass();
        zzhx.zzh = zzig;
        zzhx.zzd |= 2;
    }

    public static /* synthetic */ void zzE(zzhx zzhx, zziz zziz) {
        zziz.getClass();
        zzhx.zzf = zziz;
        zzhx.zze = 4;
    }

    public static /* synthetic */ void zzF(zzhx zzhx, zzjf zzjf) {
        zzjf.getClass();
        zzhx.zzf = zzjf;
        zzhx.zze = 7;
    }

    public static /* synthetic */ void zzG(zzhx zzhx, zzjv zzjv) {
        zzjv.getClass();
        zzhx.zzf = zzjv;
        zzhx.zze = 6;
    }

    public static /* synthetic */ void zzH(zzhx zzhx, int i2) {
        zzhx.zzg = i2 - 1;
        zzhx.zzd |= 1;
    }

    public static zzhv zzc() {
        return (zzhv) zzb.zzl();
    }

    public final zzjf zzB() {
        return this.zze == 7 ? (zzjf) this.zzf : zzjf.zzd();
    }

    public final Object zzb(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return zzfi.zzt(zzb, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000\u0005᠌\u0002\u0006<\u0000\u0007<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", zzhy.zza, "zzh", zziz.class, "zzi", zzik.zza, zzjv.class, zzjf.class});
        } else if (i3 == 3) {
            return new zzhx();
        } else {
            if (i3 == 4) {
                return new zzhv((zzhw) null);
            }
            if (i3 == 5) {
                return zzb;
            }
            throw null;
        }
    }
}
