package com.google.android.gms.internal.auth;

import com.google.common.base.Ascii;
import com.google.common.primitives.UnsignedBytes;

final class zzdu {
    public static int zza(byte[] bArr, int i2, zzdt zzdt) {
        int zzh = zzh(bArr, i2, zzdt);
        int i3 = zzdt.zza;
        if (i3 < 0) {
            throw zzfb.zzc();
        } else if (i3 > bArr.length - zzh) {
            throw zzfb.zzf();
        } else if (i3 == 0) {
            zzdt.zzc = zzef.zzb;
            return zzh;
        } else {
            zzdt.zzc = zzef.zzk(bArr, zzh, i3);
            return zzh + i3;
        }
    }

    public static int zzb(byte[] bArr, int i2) {
        byte b3 = bArr[i2] & UnsignedBytes.MAX_VALUE;
        byte b4 = bArr[i2 + 1] & UnsignedBytes.MAX_VALUE;
        byte b5 = bArr[i2 + 2] & UnsignedBytes.MAX_VALUE;
        return ((bArr[i2 + 3] & UnsignedBytes.MAX_VALUE) << Ascii.CAN) | (b4 << 8) | b3 | (b5 << Ascii.DLE);
    }

    public static int zzc(zzgi zzgi, byte[] bArr, int i2, int i3, int i4, zzdt zzdt) {
        Object zzd = zzgi.zzd();
        int zzl = zzl(zzd, zzgi, bArr, i2, i3, i4, zzdt);
        zzgi.zze(zzd);
        zzdt.zzc = zzd;
        return zzl;
    }

    public static int zzd(zzgi zzgi, byte[] bArr, int i2, int i3, zzdt zzdt) {
        Object zzd = zzgi.zzd();
        int zzm = zzm(zzd, zzgi, bArr, i2, i3, zzdt);
        zzgi.zze(zzd);
        zzdt.zzc = zzd;
        return zzm;
    }

    public static int zze(zzgi zzgi, int i2, byte[] bArr, int i3, int i4, zzez zzez, zzdt zzdt) {
        int zzd = zzd(zzgi, bArr, i3, i4, zzdt);
        while (true) {
            zzez.add(zzdt.zzc);
            if (zzd >= i4) {
                break;
            }
            int zzh = zzh(bArr, zzd, zzdt);
            if (i2 != zzdt.zza) {
                break;
            }
            zzd = zzd(zzgi, bArr, zzh, i4, zzdt);
        }
        return zzd;
    }

    public static int zzf(byte[] bArr, int i2, zzez zzez, zzdt zzdt) {
        zzew zzew = (zzew) zzez;
        int zzh = zzh(bArr, i2, zzdt);
        int i3 = zzdt.zza + zzh;
        while (zzh < i3) {
            zzh = zzh(bArr, zzh, zzdt);
            zzew.zze(zzdt.zza);
        }
        if (zzh == i3) {
            return zzh;
        }
        throw zzfb.zzf();
    }

    public static int zzg(int i2, byte[] bArr, int i3, int i4, zzha zzha, zzdt zzdt) {
        if ((i2 >>> 3) != 0) {
            int i5 = i2 & 7;
            if (i5 == 0) {
                int zzk = zzk(bArr, i3, zzdt);
                zzha.zzh(i2, Long.valueOf(zzdt.zzb));
                return zzk;
            } else if (i5 == 1) {
                zzha.zzh(i2, Long.valueOf(zzn(bArr, i3)));
                return i3 + 8;
            } else if (i5 == 2) {
                int zzh = zzh(bArr, i3, zzdt);
                int i6 = zzdt.zza;
                if (i6 < 0) {
                    throw zzfb.zzc();
                } else if (i6 <= bArr.length - zzh) {
                    zzha.zzh(i2, i6 == 0 ? zzef.zzb : zzef.zzk(bArr, zzh, i6));
                    return zzh + i6;
                } else {
                    throw zzfb.zzf();
                }
            } else if (i5 == 3) {
                int i7 = (i2 & -8) | 4;
                zzha zzd = zzha.zzd();
                int i8 = 0;
                while (true) {
                    if (i3 >= i4) {
                        break;
                    }
                    int zzh2 = zzh(bArr, i3, zzdt);
                    int i9 = zzdt.zza;
                    i8 = i9;
                    if (i9 == i7) {
                        i3 = zzh2;
                        break;
                    }
                    int zzg = zzg(i8, bArr, zzh2, i4, zzd, zzdt);
                    i8 = i9;
                    i3 = zzg;
                }
                if (i3 > i4 || i8 != i7) {
                    throw zzfb.zzd();
                }
                zzha.zzh(i2, zzd);
                return i3;
            } else if (i5 == 5) {
                zzha.zzh(i2, Integer.valueOf(zzb(bArr, i3)));
                return i3 + 4;
            } else {
                throw zzfb.zza();
            }
        } else {
            throw zzfb.zza();
        }
    }

    public static int zzh(byte[] bArr, int i2, zzdt zzdt) {
        int i3 = i2 + 1;
        byte b3 = bArr[i2];
        if (b3 < 0) {
            return zzi(b3, bArr, i3, zzdt);
        }
        zzdt.zza = b3;
        return i3;
    }

    public static int zzi(int i2, byte[] bArr, int i3, zzdt zzdt) {
        int i4;
        byte b3 = bArr[i3];
        int i5 = i3 + 1;
        int i6 = i2 & 127;
        if (b3 >= 0) {
            i4 = b3 << 7;
        } else {
            int i7 = i6 | ((b3 & Ascii.DEL) << 7);
            int i8 = i3 + 2;
            byte b4 = bArr[i5];
            if (b4 >= 0) {
                zzdt.zza = i7 | (b4 << Ascii.SO);
                return i8;
            }
            i6 = i7 | ((b4 & Ascii.DEL) << Ascii.SO);
            i5 = i3 + 3;
            byte b5 = bArr[i8];
            if (b5 >= 0) {
                i4 = b5 << Ascii.NAK;
            } else {
                int i9 = i6 | ((b5 & Ascii.DEL) << Ascii.NAK);
                int i10 = i3 + 4;
                byte b6 = bArr[i5];
                if (b6 >= 0) {
                    zzdt.zza = i9 | (b6 << Ascii.FS);
                    return i10;
                }
                int i11 = i9 | ((b6 & Ascii.DEL) << Ascii.FS);
                while (true) {
                    int i12 = i10 + 1;
                    if (bArr[i10] < 0) {
                        i10 = i12;
                    } else {
                        zzdt.zza = i11;
                        return i12;
                    }
                }
            }
        }
        zzdt.zza = i6 | i4;
        return i5;
    }

    public static int zzj(int i2, byte[] bArr, int i3, int i4, zzez zzez, zzdt zzdt) {
        zzew zzew = (zzew) zzez;
        int zzh = zzh(bArr, i3, zzdt);
        while (true) {
            zzew.zze(zzdt.zza);
            if (zzh >= i4) {
                break;
            }
            int zzh2 = zzh(bArr, zzh, zzdt);
            if (i2 != zzdt.zza) {
                break;
            }
            zzh = zzh(bArr, zzh2, zzdt);
        }
        return zzh;
    }

    public static int zzk(byte[] bArr, int i2, zzdt zzdt) {
        long j2 = (long) bArr[i2];
        int i3 = i2 + 1;
        if (j2 >= 0) {
            zzdt.zzb = j2;
            return i3;
        }
        int i4 = i2 + 2;
        byte b3 = bArr[i3];
        long j3 = (j2 & 127) | (((long) (b3 & Ascii.DEL)) << 7);
        int i5 = 7;
        while (b3 < 0) {
            int i6 = i4 + 1;
            byte b4 = bArr[i4];
            i5 += 7;
            j3 |= ((long) (b4 & Ascii.DEL)) << i5;
            int i7 = i6;
            b3 = b4;
            i4 = i7;
        }
        zzdt.zzb = j3;
        return i4;
    }

    public static int zzl(Object obj, zzgi zzgi, byte[] bArr, int i2, int i3, int i4, zzdt zzdt) {
        int zzb = ((zzga) zzgi).zzb(obj, bArr, i2, i3, i4, zzdt);
        zzdt.zzc = obj;
        return zzb;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v2, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v0, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v6, resolved type: byte} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int zzm(java.lang.Object r6, com.google.android.gms.internal.auth.zzgi r7, byte[] r8, int r9, int r10, com.google.android.gms.internal.auth.zzdt r11) {
        /*
            int r0 = r9 + 1
            byte r9 = r8[r9]
            if (r9 >= 0) goto L_0x000c
            int r0 = zzi(r9, r8, r0, r11)
            int r9 = r11.zza
        L_0x000c:
            r3 = r0
            if (r9 < 0) goto L_0x001e
            int r10 = r10 - r3
            if (r9 > r10) goto L_0x001e
            int r9 = r9 + r3
            r0 = r7
            r1 = r6
            r2 = r8
            r4 = r9
            r5 = r11
            r0.zzg(r1, r2, r3, r4, r5)
            r11.zzc = r6
            return r9
        L_0x001e:
            com.google.android.gms.internal.auth.zzfb r6 = com.google.android.gms.internal.auth.zzfb.zzf()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.auth.zzdu.zzm(java.lang.Object, com.google.android.gms.internal.auth.zzgi, byte[], int, int, com.google.android.gms.internal.auth.zzdt):int");
    }

    public static long zzn(byte[] bArr, int i2) {
        return (((long) bArr[i2]) & 255) | ((((long) bArr[i2 + 1]) & 255) << 8) | ((((long) bArr[i2 + 2]) & 255) << 16) | ((((long) bArr[i2 + 3]) & 255) << 24) | ((((long) bArr[i2 + 4]) & 255) << 32) | ((((long) bArr[i2 + 5]) & 255) << 40) | ((((long) bArr[i2 + 6]) & 255) << 48) | ((((long) bArr[i2 + 7]) & 255) << 56);
    }
}
