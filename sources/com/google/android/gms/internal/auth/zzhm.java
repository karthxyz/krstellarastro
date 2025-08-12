package com.google.android.gms.internal.auth;

import com.google.common.base.Ascii;

final class zzhm extends zzhl {
    public final int zza(int i2, byte[] bArr, int i3, int i4) {
        while (r10 < i4 && bArr[r10] >= 0) {
            i3 = r10 + 1;
        }
        if (r10 >= i4) {
            return 0;
        }
        while (r10 < i4) {
            int i5 = r10 + 1;
            byte b3 = bArr[r10];
            if (b3 < 0) {
                if (b3 >= -32) {
                    if (b3 < -16) {
                        if (i5 < i4 - 1) {
                            int i6 = r10 + 2;
                            byte b4 = bArr[i5];
                            if (b4 <= -65 && ((b3 != -32 || b4 >= -96) && (b3 != -19 || b4 < -96))) {
                                r10 += 3;
                                if (bArr[i6] > -65) {
                                }
                            }
                        }
                    } else if (i5 < i4 - 2) {
                        int i7 = r10 + 2;
                        byte b5 = bArr[i5];
                        if (b5 <= -65) {
                            if ((((b5 + 112) + (b3 << Ascii.FS)) >> 30) == 0) {
                                int i8 = r10 + 3;
                                if (bArr[i7] <= -65) {
                                    r10 += 4;
                                    if (bArr[i8] > -65) {
                                    }
                                }
                            }
                        }
                    }
                    return zzhn.zza(bArr, i5, i4);
                } else if (i5 >= i4) {
                    return b3;
                } else {
                    if (b3 >= -62) {
                        r10 += 2;
                        if (bArr[i5] > -65) {
                        }
                    }
                }
                return -1;
            }
            r10 = i5;
        }
        return 0;
    }
}
