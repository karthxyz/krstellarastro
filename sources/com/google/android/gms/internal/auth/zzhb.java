package com.google.android.gms.internal.auth;

final class zzhb extends zzgz {
    public final /* bridge */ /* synthetic */ Object zza(Object obj) {
        zzev zzev = (zzev) obj;
        zzha zzha = zzev.zzc;
        if (zzha != zzha.zza()) {
            return zzha;
        }
        zzha zzd = zzha.zzd();
        zzev.zzc = zzd;
        return zzd;
    }

    public final /* synthetic */ Object zzb(Object obj) {
        return ((zzev) obj).zzc;
    }

    public final /* bridge */ /* synthetic */ Object zzc(Object obj, Object obj2) {
        if (zzha.zza().equals(obj2)) {
            return obj;
        }
        zzha zzha = (zzha) obj2;
        if (zzha.zza().equals(obj)) {
            return zzha.zzc((zzha) obj, zzha);
        }
        ((zzha) obj).zzb(zzha);
        return obj;
    }

    public final /* bridge */ /* synthetic */ void zzd(Object obj, int i2, long j2) {
        ((zzha) obj).zzh(i2 << 3, Long.valueOf(j2));
    }

    public final void zze(Object obj) {
        ((zzev) obj).zzc.zzf();
    }

    public final /* synthetic */ void zzf(Object obj, Object obj2) {
        ((zzev) obj).zzc = (zzha) obj2;
    }
}
