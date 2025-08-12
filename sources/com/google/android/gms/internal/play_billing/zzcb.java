package com.google.android.gms.internal.play_billing;

import java.util.AbstractMap;
import java.util.Objects;

final class zzcb extends zzbt {
    final /* synthetic */ zzcc zza;

    public zzcb(zzcc zzcc) {
        Objects.requireNonNull(zzcc);
        this.zza = zzcc;
    }

    public final /* bridge */ /* synthetic */ Object get(int i2) {
        zzcc zzcc = this.zza;
        zzbg.zza(i2, zzcc.zzc, "index");
        int i3 = i2 + i2;
        Object obj = zzcc.zzb[i3];
        Objects.requireNonNull(obj);
        Object obj2 = zzcc.zzb[i3 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    public final int size() {
        return this.zza.zzc;
    }

    public final boolean zzf() {
        return true;
    }
}
