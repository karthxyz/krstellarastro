package com.google.android.gms.internal.drive;

final class zznf {
    private static final zznh zzwt = ((!zznd.zzfd() || !zznd.zzfe() || zzix.zzbr()) ? new zzni() : new zznk());

    public static int zza(CharSequence charSequence) {
        int length = charSequence.length();
        int i2 = 0;
        int i3 = 0;
        while (i3 < length && charSequence.charAt(i3) < 128) {
            i3++;
        }
        int i4 = length;
        while (true) {
            if (i3 >= length) {
                break;
            }
            char charAt = charSequence.charAt(i3);
            if (charAt < 2048) {
                i4 += (127 - charAt) >>> 31;
                i3++;
            } else {
                int length2 = charSequence.length();
                while (i3 < length2) {
                    char charAt2 = charSequence.charAt(i3);
                    if (charAt2 < 2048) {
                        i2 += (127 - charAt2) >>> 31;
                    } else {
                        i2 += 2;
                        if (55296 <= charAt2 && charAt2 <= 57343) {
                            if (Character.codePointAt(charSequence, i3) >= 65536) {
                                i3++;
                            } else {
                                throw new zznj(i3, length2);
                            }
                        }
                    }
                    i3++;
                }
                i4 += i2;
            }
        }
        if (i4 >= length) {
            return i4;
        }
        StringBuilder sb = new StringBuilder(54);
        sb.append("UTF-8 length does not fit in int: ");
        sb.append(((long) i4) + 4294967296L);
        throw new IllegalArgumentException(sb.toString());
    }

    /* access modifiers changed from: private */
    public static int zzay(int i2) {
        if (i2 > -12) {
            return -1;
        }
        return i2;
    }

    /* access modifiers changed from: private */
    public static int zzc(int i2, int i3, int i4) {
        if (i2 > -12 || i3 > -65 || i4 > -65) {
            return -1;
        }
        return (i2 ^ (i3 << 8)) ^ (i4 << 16);
    }

    public static boolean zze(byte[] bArr, int i2, int i3) {
        return zzwt.zze(bArr, i2, i3);
    }

    /* access modifiers changed from: private */
    public static int zzf(byte[] bArr, int i2, int i3) {
        byte b3 = bArr[i2 - 1];
        int i4 = i3 - i2;
        if (i4 == 0) {
            return zzay(b3);
        }
        if (i4 == 1) {
            return zzr(b3, bArr[i2]);
        }
        if (i4 == 2) {
            return zzc(b3, bArr[i2], bArr[i2 + 1]);
        }
        throw new AssertionError();
    }

    public static String zzg(byte[] bArr, int i2, int i3) {
        return zzwt.zzg(bArr, i2, i3);
    }

    /* access modifiers changed from: private */
    public static int zzr(int i2, int i3) {
        if (i2 > -12 || i3 > -65) {
            return -1;
        }
        return i2 ^ (i3 << 8);
    }

    public static int zza(CharSequence charSequence, byte[] bArr, int i2, int i3) {
        return zzwt.zzb(charSequence, bArr, i2, i3);
    }

    public static boolean zzd(byte[] bArr) {
        return zzwt.zze(bArr, 0, bArr.length);
    }
}
