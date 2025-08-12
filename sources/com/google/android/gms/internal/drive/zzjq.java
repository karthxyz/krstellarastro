package com.google.android.gms.internal.drive;

import com.google.android.gms.common.api.Api;

final class zzjq extends zzjo {
    private final byte[] buffer;
    private int limit;
    private int pos;
    private final boolean zzoc;
    private int zzod;
    private int zzoe;
    private int zzof;

    private zzjq(byte[] bArr, int i2, int i3, boolean z2) {
        super();
        this.zzof = Api.BaseClientBuilder.API_PRIORITY_OTHER;
        this.buffer = bArr;
        this.limit = i3 + i2;
        this.pos = i2;
        this.zzoe = i2;
        this.zzoc = z2;
    }

    public final int zzbz() {
        return this.pos - this.zzoe;
    }

    public final int zzv(int i2) {
        if (i2 >= 0) {
            int zzbz = i2 + zzbz();
            int i3 = this.zzof;
            if (zzbz <= i3) {
                this.zzof = zzbz;
                int i4 = this.limit + this.zzod;
                this.limit = i4;
                int i5 = i4 - this.zzoe;
                if (i5 > zzbz) {
                    int i6 = i5 - zzbz;
                    this.zzod = i6;
                    this.limit = i4 - i6;
                } else {
                    this.zzod = 0;
                }
                return i3;
            }
            throw zzkq.zzdi();
        }
        throw zzkq.zzdj();
    }
}
