package com.google.android.gms.internal.drive;

import com.google.android.gms.common.api.Api;

public abstract class zzjo {
    private int zznz;
    private int zzoa;
    private boolean zzob;

    private zzjo() {
        this.zznz = 100;
        this.zzoa = Api.BaseClientBuilder.API_PRIORITY_OTHER;
        this.zzob = false;
    }

    public static zzjo zza(byte[] bArr, int i2, int i3, boolean z2) {
        zzjq zzjq = new zzjq(bArr, 0, i3, false);
        try {
            zzjq.zzv(i3);
            return zzjq;
        } catch (zzkq e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public static long zzk(long j2) {
        return (-(j2 & 1)) ^ (j2 >>> 1);
    }

    public static int zzw(int i2) {
        return (-(i2 & 1)) ^ (i2 >>> 1);
    }

    public abstract int zzbz();

    public abstract int zzv(int i2);
}
