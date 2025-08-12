package com.google.android.gms.internal.play_billing;

import com.google.android.gms.common.api.Api;

final class zzej extends zzel {
    private int zzb = 0;
    private int zzc;
    private int zzd = Api.BaseClientBuilder.API_PRIORITY_OTHER;

    public /* synthetic */ zzej(byte[] bArr, int i2, int i3, boolean z2, zzek zzek) {
        super((zzek) null);
    }

    public final int zza(int i2) {
        int i3 = this.zzd;
        this.zzd = 0;
        int i4 = this.zzb + this.zzc;
        this.zzb = i4;
        if (i4 > 0) {
            this.zzc = i4;
            this.zzb = i4 - i4;
        } else {
            this.zzc = 0;
        }
        return i3;
    }
}
