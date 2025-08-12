package com.google.android.gms.internal.play_billing;

public final class zzu {
    public static zzcz zza(zzr zzr) {
        zzp zzp = new zzp();
        zzt zzt = new zzt(zzp);
        zzp.zzb = zzt;
        zzp.zza = zzr.getClass();
        try {
            zzp.zza = zzr.zza(zzp);
        } catch (Exception e2) {
            zzt.zzc(e2);
        }
        return zzt;
    }
}
