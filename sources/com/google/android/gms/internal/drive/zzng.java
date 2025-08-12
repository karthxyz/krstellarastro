package com.google.android.gms.internal.drive;

import com.fasterxml.jackson.core.base.GeneratorBase;
import com.google.common.base.Ascii;
import com.google.common.primitives.UnsignedBytes;

final class zzng {
    /* access modifiers changed from: private */
    public static void zza(byte b3, byte b4, byte b5, byte b6, char[] cArr, int i2) {
        if (!zzg(b4)) {
            if ((((b4 + 112) + (b3 << Ascii.FS)) >> 30) == 0 && !zzg(b5) && !zzg(b6)) {
                byte b7 = ((b3 & 7) << Ascii.DC2) | ((b4 & 63) << Ascii.FF) | ((b5 & 63) << 6) | (b6 & 63);
                cArr[i2] = (char) ((b7 >>> 10) + 55232);
                cArr[i2 + 1] = (char) ((b7 & UnsignedBytes.MAX_VALUE) + GeneratorBase.SURR2_FIRST);
                return;
            }
        }
        throw zzkq.zzdn();
    }

    /* access modifiers changed from: private */
    public static boolean zzd(byte b3) {
        return b3 >= 0;
    }

    /* access modifiers changed from: private */
    public static boolean zze(byte b3) {
        return b3 < -32;
    }

    /* access modifiers changed from: private */
    public static boolean zzf(byte b3) {
        return b3 < -16;
    }

    private static boolean zzg(byte b3) {
        return b3 > -65;
    }

    /* access modifiers changed from: private */
    public static void zza(byte b3, byte b4, byte b5, char[] cArr, int i2) {
        if (zzg(b4) || ((b3 == -32 && b4 < -96) || ((b3 == -19 && b4 >= -96) || zzg(b5)))) {
            throw zzkq.zzdn();
        }
        cArr[i2] = (char) (((b3 & Ascii.SI) << Ascii.FF) | ((b4 & 63) << 6) | (b5 & 63));
    }

    /* access modifiers changed from: private */
    public static void zza(byte b3, byte b4, char[] cArr, int i2) {
        if (b3 < -62 || zzg(b4)) {
            throw zzkq.zzdn();
        }
        cArr[i2] = (char) (((b3 & Ascii.US) << 6) | (b4 & 63));
    }

    /* access modifiers changed from: private */
    public static void zza(byte b3, char[] cArr, int i2) {
        cArr[i2] = (char) b3;
    }
}
