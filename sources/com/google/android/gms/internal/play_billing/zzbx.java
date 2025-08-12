package com.google.android.gms.internal.play_billing;

import java.util.Set;

public abstract class zzbx extends zzbq implements Set {
    private transient zzbt zza;

    public final boolean equals(Object obj) {
        if (obj == this || obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                if (size() == set.size() && containsAll(set)) {
                    return true;
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    public final int hashCode() {
        return zzcg.zza(this);
    }

    public zzbt zzd() {
        zzbt zzbt = this.zza;
        if (zzbt != null) {
            return zzbt;
        }
        zzbt zzh = zzh();
        this.zza = zzh;
        return zzh;
    }

    /* renamed from: zze */
    public abstract zzch iterator();

    public zzbt zzh() {
        Object[] array = toArray();
        int i2 = zzbt.zzd;
        return zzbt.zzi(array, array.length);
    }
}
