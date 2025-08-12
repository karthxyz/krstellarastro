package com.google.android.gms.internal.play_billing;

import com.google.android.gms.common.api.Api;
import java.util.Arrays;

public final class zzbv {
    Object[] zza = new Object[8];
    int zzb = 0;
    zzbu zzc;

    public final zzbv zza(Object obj, Object obj2) {
        int i2 = this.zzb + 1;
        Object[] objArr = this.zza;
        int length = objArr.length;
        int i3 = i2 + i2;
        if (i3 > length) {
            if (i3 > length) {
                length = length + (length >> 1) + 1;
                if (length < i3) {
                    int highestOneBit = Integer.highestOneBit(i3 - 1);
                    length = highestOneBit + highestOneBit;
                }
                if (length < 0) {
                    length = Api.BaseClientBuilder.API_PRIORITY_OTHER;
                }
            }
            this.zza = Arrays.copyOf(objArr, length);
        }
        zzbo.zza(obj, obj2);
        Object[] objArr2 = this.zza;
        int i4 = this.zzb;
        int i5 = i4 + i4;
        objArr2[i5] = obj;
        objArr2[i5 + 1] = obj2;
        this.zzb = i4 + 1;
        return this;
    }

    public final zzbw zzb() {
        zzbu zzbu = this.zzc;
        if (zzbu == null) {
            zzcf zzg = zzcf.zzg(this.zzb, this.zza, this);
            zzbu zzbu2 = this.zzc;
            if (zzbu2 == null) {
                return zzg;
            }
            throw zzbu2.zza();
        }
        throw zzbu.zza();
    }
}
