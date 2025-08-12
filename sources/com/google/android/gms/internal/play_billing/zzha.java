package com.google.android.gms.internal.play_billing;

import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

final class zzha implements Iterator {
    final /* synthetic */ zzhd zza;
    private int zzb = -1;
    private boolean zzc;
    private Iterator zzd;

    public /* synthetic */ zzha(zzhd zzhd, zzhc zzhc) {
        Objects.requireNonNull(zzhd);
        this.zza = zzhd;
    }

    private final Iterator zza() {
        if (this.zzd == null) {
            this.zzd = this.zza.zzc.entrySet().iterator();
        }
        return this.zzd;
    }

    public final boolean hasNext() {
        int i2 = this.zzb + 1;
        zzhd zzhd = this.zza;
        if (i2 < zzhd.zzb) {
            return true;
        }
        if (!zzhd.zzc.isEmpty()) {
            return zza().hasNext();
        }
        return false;
    }

    public final /* bridge */ /* synthetic */ Object next() {
        this.zzc = true;
        int i2 = this.zzb + 1;
        this.zzb = i2;
        zzhd zzhd = this.zza;
        return i2 < zzhd.zzb ? (zzgz) zzhd.zza[i2] : (Map.Entry) zza().next();
    }

    public final void remove() {
        if (this.zzc) {
            this.zzc = false;
            zzhd zzhd = this.zza;
            zzhd.zzo();
            int i2 = this.zzb;
            if (i2 < zzhd.zzb) {
                this.zzb = i2 - 1;
                Object unused = zzhd.zzm(i2);
                return;
            }
            zza().remove();
            return;
        }
        throw new IllegalStateException("remove() was called before next()");
    }
}
