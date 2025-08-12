package com.google.android.gms.internal.auth;

import A.a;

final class zzdz extends zzec {
    private final int zzc;

    public zzdz(byte[] bArr, int i2, int i3) {
        super(bArr);
        zzef.zzi(0, i3, bArr.length);
        this.zzc = i3;
    }

    public final byte zza(int i2) {
        int i3 = this.zzc;
        if (((i3 - (i2 + 1)) | i2) >= 0) {
            return this.zza[i2];
        }
        if (i2 < 0) {
            throw new ArrayIndexOutOfBoundsException(a.n(i2, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(com.google.common.math.a.f("Index > length: ", i2, i3, ", "));
    }

    public final byte zzb(int i2) {
        return this.zza[i2];
    }

    public final int zzc() {
        return 0;
    }

    public final int zzd() {
        return this.zzc;
    }
}
