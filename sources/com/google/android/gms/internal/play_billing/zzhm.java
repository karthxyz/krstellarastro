package com.google.android.gms.internal.play_billing;

import sun.misc.Unsafe;

final class zzhm extends zzhn {
    public zzhm(Unsafe unsafe) {
        super(unsafe);
    }

    public final double zza(Object obj, long j2) {
        return Double.longBitsToDouble(this.zza.getLong(obj, j2));
    }

    public final float zzb(Object obj, long j2) {
        return Float.intBitsToFloat(this.zza.getInt(obj, j2));
    }

    public final void zzc(Object obj, long j2, boolean z2) {
        if (zzho.zzb) {
            zzho.zzD(obj, j2, r3 ? (byte) 1 : 0);
        } else {
            zzho.zzE(obj, j2, r3 ? (byte) 1 : 0);
        }
    }

    public final void zzd(Object obj, long j2, byte b3) {
        if (zzho.zzb) {
            zzho.zzD(obj, j2, b3);
        } else {
            zzho.zzE(obj, j2, b3);
        }
    }

    public final void zze(Object obj, long j2, double d2) {
        this.zza.putLong(obj, j2, Double.doubleToLongBits(d2));
    }

    public final void zzf(Object obj, long j2, float f2) {
        this.zza.putInt(obj, j2, Float.floatToIntBits(f2));
    }

    public final boolean zzg(Object obj, long j2) {
        return zzho.zzb ? zzho.zzt(obj, j2) : zzho.zzu(obj, j2);
    }
}
