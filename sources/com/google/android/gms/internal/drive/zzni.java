package com.google.android.gms.internal.drive;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.common.base.Ascii;

final class zzni extends zznh {
    public final int zzb(int i2, byte[] bArr, int i3, int i4) {
        while (r10 < i4 && bArr[r10] >= 0) {
            i3 = r10 + 1;
        }
        if (r10 >= i4) {
            return 0;
        }
        while (r10 < i4) {
            int i5 = r10 + 1;
            byte b3 = bArr[r10];
            if (b3 >= 0) {
                r10 = i5;
            } else if (b3 < -32) {
                if (i5 >= i4) {
                    return b3;
                }
                if (b3 >= -62) {
                    r10 += 2;
                    if (bArr[i5] > -65) {
                    }
                }
                return -1;
            } else if (b3 < -16) {
                if (i5 >= i4 - 1) {
                    return zznf.zzf(bArr, i5, i4);
                }
                int i6 = r10 + 2;
                byte b4 = bArr[i5];
                if (b4 <= -65 && ((b3 != -32 || b4 >= -96) && (b3 != -19 || b4 < -96))) {
                    r10 += 3;
                    if (bArr[i6] > -65) {
                    }
                }
                return -1;
            } else if (i5 >= i4 - 2) {
                return zznf.zzf(bArr, i5, i4);
            } else {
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
                return -1;
            }
        }
        return 0;
    }

    public final String zzg(byte[] bArr, int i2, int i3) {
        if ((i2 | i3 | ((bArr.length - i2) - i3)) >= 0) {
            int i4 = i2 + i3;
            char[] cArr = new char[i3];
            int i5 = 0;
            while (r14 < i4) {
                byte b3 = bArr[r14];
                if (!zzng.zzd(b3)) {
                    break;
                }
                i2 = r14 + 1;
                zzng.zza(b3, cArr, i5);
                i5++;
            }
            int i6 = i5;
            while (r14 < i4) {
                int i7 = r14 + 1;
                byte b4 = bArr[r14];
                if (zzng.zzd(b4)) {
                    int i8 = i6 + 1;
                    zzng.zza(b4, cArr, i6);
                    while (i7 < i4) {
                        byte b5 = bArr[i7];
                        if (!zzng.zzd(b5)) {
                            break;
                        }
                        i7++;
                        zzng.zza(b5, cArr, i8);
                        i8++;
                    }
                    i6 = i8;
                    r14 = i7;
                } else if (zzng.zze(b4)) {
                    if (i7 < i4) {
                        r14 += 2;
                        zzng.zza(b4, bArr[i7], cArr, i6);
                        i6++;
                    } else {
                        throw zzkq.zzdn();
                    }
                } else if (zzng.zzf(b4)) {
                    if (i7 < i4 - 1) {
                        int i9 = r14 + 2;
                        r14 += 3;
                        zzng.zza(b4, bArr[i7], bArr[i9], cArr, i6);
                        i6++;
                    } else {
                        throw zzkq.zzdn();
                    }
                } else if (i7 < i4 - 2) {
                    byte b6 = bArr[i7];
                    int i10 = r14 + 3;
                    byte b7 = bArr[r14 + 2];
                    r14 += 4;
                    zzng.zza(b4, b6, b7, bArr[i10], cArr, i6);
                    i6 += 2;
                } else {
                    throw zzkq.zzdn();
                }
            }
            return new String(cArr, 0, i6);
        }
        throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", new Object[]{Integer.valueOf(bArr.length), Integer.valueOf(i2), Integer.valueOf(i3)}));
    }

    public final int zzb(CharSequence charSequence, byte[] bArr, int i2, int i3) {
        int i4;
        int i5;
        char charAt;
        int length = charSequence.length();
        int i6 = i3 + i2;
        int i7 = 0;
        while (i7 < length && (i5 = i7 + i2) < i6 && (charAt = charSequence.charAt(i7)) < 128) {
            bArr[i5] = (byte) charAt;
            i7++;
        }
        if (i7 == length) {
            return i2 + length;
        }
        int i8 = i2 + i7;
        while (i7 < length) {
            char charAt2 = charSequence.charAt(i7);
            if (charAt2 < 128 && i8 < i6) {
                bArr[i8] = (byte) charAt2;
                i8++;
            } else if (charAt2 < 2048 && i8 <= i6 - 2) {
                int i9 = i8 + 1;
                bArr[i8] = (byte) ((charAt2 >>> 6) | 960);
                i8 += 2;
                bArr[i9] = (byte) ((charAt2 & '?') | 128);
            } else if ((charAt2 < 55296 || 57343 < charAt2) && i8 <= i6 - 3) {
                bArr[i8] = (byte) ((charAt2 >>> 12) | 480);
                int i10 = i8 + 2;
                bArr[i8 + 1] = (byte) (((charAt2 >>> 6) & 63) | UserVerificationMethods.USER_VERIFY_PATTERN);
                i8 += 3;
                bArr[i10] = (byte) ((charAt2 & '?') | 128);
            } else if (i8 <= i6 - 4) {
                int i11 = i7 + 1;
                if (i11 != charSequence.length()) {
                    char charAt3 = charSequence.charAt(i11);
                    if (Character.isSurrogatePair(charAt2, charAt3)) {
                        int codePoint = Character.toCodePoint(charAt2, charAt3);
                        bArr[i8] = (byte) ((codePoint >>> 18) | 240);
                        bArr[i8 + 1] = (byte) (((codePoint >>> 12) & 63) | UserVerificationMethods.USER_VERIFY_PATTERN);
                        int i12 = i8 + 3;
                        bArr[i8 + 2] = (byte) (((codePoint >>> 6) & 63) | UserVerificationMethods.USER_VERIFY_PATTERN);
                        i8 += 4;
                        bArr[i12] = (byte) ((codePoint & 63) | UserVerificationMethods.USER_VERIFY_PATTERN);
                        i7 = i11;
                    } else {
                        i7 = i11;
                    }
                }
                throw new zznj(i7 - 1, length);
            } else if (55296 > charAt2 || charAt2 > 57343 || ((i4 = i7 + 1) != charSequence.length() && Character.isSurrogatePair(charAt2, charSequence.charAt(i4)))) {
                StringBuilder sb = new StringBuilder(37);
                sb.append("Failed writing ");
                sb.append(charAt2);
                sb.append(" at index ");
                sb.append(i8);
                throw new ArrayIndexOutOfBoundsException(sb.toString());
            } else {
                throw new zznj(i7, length);
            }
            i7++;
        }
        return i8;
    }
}
