package com.google.android.gms.internal.play_billing;

public final class zzig extends zzfi implements zzgm {
    /* access modifiers changed from: private */
    public static final zzig zzb;
    private int zzd;
    private int zze;
    private String zzf = "";
    private int zzg;
    private String zzh = "";
    private int zzi;

    static {
        zzig zzig = new zzig();
        zzb = zzig;
        zzfi.zzw(zzig.class, zzig);
    }

    private zzig() {
    }

    public static /* synthetic */ void zzA(zzig zzig, String str) {
        zzig.zzd |= 8;
        zzig.zzh = str;
    }

    public static /* synthetic */ void zzB(zzig zzig, String str) {
        str.getClass();
        zzig.zzd |= 2;
        zzig.zzf = str;
    }

    public static /* synthetic */ void zzC(zzig zzig, int i2) {
        zzig.zzd |= 16;
        zzig.zzi = i2;
    }

    public static /* synthetic */ void zzD(zzig zzig, zzie zzie) {
        zzig.zzg = zzie.zza();
        zzig.zzd |= 4;
    }

    public static /* synthetic */ void zzE(zzig zzig, int i2) {
        zzig.zzd |= 1;
        zzig.zze = i2;
    }

    public static zzic zzc() {
        return (zzic) zzb.zzl();
    }

    public final Object zzb(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return zzfi.zzt(zzb, "\u0004\u0005\u0000\u0001\u0001\u0007\u0005\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0004᠌\u0002\u0005ဈ\u0003\u0007င\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", zzid.zza, "zzh", "zzi"});
        } else if (i3 == 3) {
            return new zzig();
        } else {
            if (i3 == 4) {
                return new zzic((zzif) null);
            }
            if (i3 == 5) {
                return zzb;
            }
            throw null;
        }
    }
}
