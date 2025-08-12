package com.google.android.gms.internal.auth;

import com.google.common.base.Ascii;

final class zzhn {
    public static final /* synthetic */ int zza = 0;
    private static final zzhl zzb = new zzhm();

    static {
        if (zzhj.zzu() && zzhj.zzv()) {
            int i2 = zzds.zza;
        }
    }

    public static /* bridge */ /* synthetic */ int zza(byte[] bArr, int i2, int i3) {
        int i4 = i3 - i2;
        byte b3 = bArr[i2 - 1];
        if (i4 != 0) {
            if (i4 == 1) {
                byte b4 = bArr[i2];
                if (b3 <= -12 && b4 <= -65) {
                    return b3 ^ (b4 << 8);
                }
            } else if (i4 == 2) {
                byte b5 = bArr[i2];
                byte b6 = bArr[i2 + 1];
                if (b3 <= -12 && b5 <= -65 && b6 <= -65) {
                    return ((b5 << 8) ^ b3) ^ (b6 << Ascii.DLE);
                }
            } else {
                throw new AssertionError();
            }
        } else if (b3 <= -12) {
            return b3;
        }
        return -1;
    }

    public static boolean zzb(byte[] bArr) {
        return zzb.zzb(bArr, 0, bArr.length);
    }

    public static boolean zzc(byte[] bArr, int i2, int i3) {
        return zzb.zzb(bArr, i2, i3);
    }
}
