package com.google.android.gms.internal.play_billing;

import com.fasterxml.jackson.core.base.GeneratorBase;
import com.google.common.base.Ascii;
import com.google.common.primitives.UnsignedBytes;

final class zzhp {
    public static /* bridge */ /* synthetic */ void zza(byte b3, byte b4, byte b5, byte b6, char[] cArr, int i2) {
        if (!zze(b4)) {
            if ((((b4 + 112) + (b3 << Ascii.FS)) >> 30) == 0 && !zze(b5) && !zze(b6)) {
                byte b7 = ((b3 & 7) << Ascii.DC2) | ((b4 & 63) << Ascii.FF) | ((b5 & 63) << 6) | (b6 & 63);
                cArr[i2] = (char) ((b7 >>> 10) + 55232);
                cArr[i2 + 1] = (char) ((b7 & UnsignedBytes.MAX_VALUE) + GeneratorBase.SURR2_FIRST);
                return;
            }
        }
        throw new zzfq("Protocol message had invalid UTF-8.");
    }

    public static /* bridge */ /* synthetic */ void zzb(byte b3, byte b4, byte b5, char[] cArr, int i2) {
        if (!zze(b4)) {
            if (b3 == -32) {
                if (b4 >= -96) {
                    b3 = -32;
                }
            }
            if (b3 == -19) {
                if (b4 < -96) {
                    b3 = -19;
                }
            }
            if (!zze(b5)) {
                cArr[i2] = (char) (((b3 & Ascii.SI) << Ascii.FF) | ((b4 & 63) << 6) | (b5 & 63));
                return;
            }
        }
        throw new zzfq("Protocol message had invalid UTF-8.");
    }

    public static /* bridge */ /* synthetic */ void zzc(byte b3, byte b4, char[] cArr, int i2) {
        if (b3 < -62 || zze(b4)) {
            throw new zzfq("Protocol message had invalid UTF-8.");
        }
        cArr[i2] = (char) (((b3 & Ascii.US) << 6) | (b4 & 63));
    }

    public static /* bridge */ /* synthetic */ boolean zzd(byte b3) {
        return b3 >= 0;
    }

    private static boolean zze(byte b3) {
        return b3 > -65;
    }
}
