package com.google.android.gms.internal.play_billing;

import java.util.Iterator;
import java.util.Map;

final class zzcc extends zzbx {
    private final transient zzbw zza;
    /* access modifiers changed from: private */
    public final transient Object[] zzb;
    /* access modifiers changed from: private */
    public final transient int zzc;

    public zzcc(zzbw zzbw, Object[] objArr, int i2, int i3) {
        this.zza = zzbw;
        this.zzb = objArr;
        this.zzc = i3;
    }

    public final boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            Object value = entry.getValue();
            return value != null && value.equals(this.zza.get(key));
        }
    }

    public final /* synthetic */ Iterator iterator() {
        return zzd().listIterator(0);
    }

    public final int size() {
        return this.zzc;
    }

    public final int zza(Object[] objArr, int i2) {
        return zzd().zza(objArr, 0);
    }

    public final zzch zze() {
        return zzd().listIterator(0);
    }

    public final boolean zzf() {
        throw null;
    }

    public final zzbt zzh() {
        return new zzcb(this);
    }
}
