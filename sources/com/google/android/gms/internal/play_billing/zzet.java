package com.google.android.gms.internal.play_billing;

final class zzet {
    private final Object zza;
    private final int zzb;

    public zzet(Object obj, int i2) {
        this.zza = obj;
        this.zzb = i2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzet)) {
            return false;
        }
        zzet zzet = (zzet) obj;
        return this.zza == zzet.zza && this.zzb == zzet.zzb;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.zza) * 65535) + this.zzb;
    }
}
