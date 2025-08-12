package com.google.android.gms.internal.play_billing;

import java.util.NoSuchElementException;
import java.util.Objects;

final class zzea extends zzeb {
    final /* synthetic */ zzei zza;
    private int zzb = 0;
    private final int zzc;

    public zzea(zzei zzei) {
        Objects.requireNonNull(zzei);
        this.zza = zzei;
        this.zzc = zzei.zzd();
    }

    public final boolean hasNext() {
        return this.zzb < this.zzc;
    }

    public final byte zza() {
        int i2 = this.zzb;
        if (i2 < this.zzc) {
            this.zzb = i2 + 1;
            return this.zza.zzb(i2);
        }
        throw new NoSuchElementException();
    }
}
