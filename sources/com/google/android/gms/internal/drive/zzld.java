package com.google.android.gms.internal.drive;

final class zzld extends zzla {
    private zzld() {
        super();
    }

    private static <E> zzkp<E> zzc(Object obj, long j2) {
        return (zzkp) zznd.zzo(obj, j2);
    }

    public final void zza(Object obj, long j2) {
        zzc(obj, j2).zzbp();
    }

    public final <E> void zza(Object obj, Object obj2, long j2) {
        zzkp zzc = zzc(obj, j2);
        zzkp zzc2 = zzc(obj2, j2);
        int size = zzc.size();
        int size2 = zzc2.size();
        if (size > 0 && size2 > 0) {
            if (!zzc.zzbo()) {
                zzc = zzc.zzr(size2 + size);
            }
            zzc.addAll(zzc2);
        }
        if (size > 0) {
            zzc2 = zzc;
        }
        zznd.zza(obj, j2, (Object) zzc2);
    }
}
