package com.google.android.gms.internal.play_billing;

final class zzgc implements zzgj {
    private final zzgj[] zza;

    public zzgc(zzgj... zzgjArr) {
        this.zza = zzgjArr;
    }

    public final zzgi zzb(Class cls) {
        for (int i2 = 0; i2 < 2; i2++) {
            zzgj zzgj = this.zza[i2];
            if (zzgj.zzc(cls)) {
                return zzgj.zzb(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    public final boolean zzc(Class cls) {
        for (int i2 = 0; i2 < 2; i2++) {
            if (this.zza[i2].zzc(cls)) {
                return true;
            }
        }
        return false;
    }
}
