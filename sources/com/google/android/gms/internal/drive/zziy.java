package com.google.android.gms.internal.drive;

import com.google.common.base.Ascii;
import com.google.common.primitives.UnsignedBytes;

final class zziy {
    public static int zza(int i2, byte[] bArr, int i3, int i4, zziz zziz) {
        if ((i2 >>> 3) != 0) {
            int i5 = i2 & 7;
            if (i5 == 0) {
                return zzb(bArr, i3, zziz);
            }
            if (i5 == 1) {
                return i3 + 8;
            }
            if (i5 == 2) {
                return zza(bArr, i3, zziz) + zziz.zznk;
            }
            if (i5 == 3) {
                int i6 = (i2 & -8) | 4;
                int i7 = 0;
                while (i3 < i4) {
                    i3 = zza(bArr, i3, zziz);
                    i7 = zziz.zznk;
                    if (i7 == i6) {
                        break;
                    }
                    i3 = zza(i7, bArr, i3, i4, zziz);
                }
                if (i3 <= i4 && i7 == i6) {
                    return i3;
                }
                throw zzkq.zzdm();
            } else if (i5 == 5) {
                return i3 + 4;
            } else {
                throw zzkq.zzdk();
            }
        } else {
            throw zzkq.zzdk();
        }
    }

    public static int zzb(byte[] bArr, int i2, zziz zziz) {
        int i3 = i2 + 1;
        long j2 = (long) bArr[i2];
        if (j2 >= 0) {
            zziz.zznl = j2;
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
        zziz.zznl = j3;
        return i4;
    }

    public static double zzc(byte[] bArr, int i2) {
        return Double.longBitsToDouble(zzb(bArr, i2));
    }

    public static float zzd(byte[] bArr, int i2) {
        return Float.intBitsToFloat(zza(bArr, i2));
    }

    public static int zze(byte[] bArr, int i2, zziz zziz) {
        int zza = zza(bArr, i2, zziz);
        int i3 = zziz.zznk;
        if (i3 < 0) {
            throw zzkq.zzdj();
        } else if (i3 > bArr.length - zza) {
            throw zzkq.zzdi();
        } else if (i3 == 0) {
            zziz.zznm = zzjc.zznq;
            return zza;
        } else {
            zziz.zznm = zzjc.zzb(bArr, zza, i3);
            return zza + i3;
        }
    }

    public static int zza(int i2, byte[] bArr, int i3, int i4, zzkp<?> zzkp, zziz zziz) {
        zzkl zzkl = (zzkl) zzkp;
        int zza = zza(bArr, i3, zziz);
        while (true) {
            zzkl.zzam(zziz.zznk);
            if (zza >= i4) {
                break;
            }
            int zza2 = zza(bArr, zza, zziz);
            if (i2 != zziz.zznk) {
                break;
            }
            zza = zza(bArr, zza2, zziz);
        }
        return zza;
    }

    public static long zzb(byte[] bArr, int i2) {
        return ((((long) bArr[i2 + 7]) & 255) << 56) | (((long) bArr[i2]) & 255) | ((((long) bArr[i2 + 1]) & 255) << 8) | ((((long) bArr[i2 + 2]) & 255) << 16) | ((((long) bArr[i2 + 3]) & 255) << 24) | ((((long) bArr[i2 + 4]) & 255) << 32) | ((((long) bArr[i2 + 5]) & 255) << 40) | ((((long) bArr[i2 + 6]) & 255) << 48);
    }

    public static int zzc(byte[] bArr, int i2, zziz zziz) {
        int zza = zza(bArr, i2, zziz);
        int i3 = zziz.zznk;
        if (i3 < 0) {
            throw zzkq.zzdj();
        } else if (i3 == 0) {
            zziz.zznm = "";
            return zza;
        } else {
            zziz.zznm = new String(bArr, zza, i3, zzkm.UTF_8);
            return zza + i3;
        }
    }

    public static int zzd(byte[] bArr, int i2, zziz zziz) {
        int zza = zza(bArr, i2, zziz);
        int i3 = zziz.zznk;
        if (i3 < 0) {
            throw zzkq.zzdj();
        } else if (i3 == 0) {
            zziz.zznm = "";
            return zza;
        } else {
            zziz.zznm = zznf.zzg(bArr, zza, i3);
            return zza + i3;
        }
    }

    public static int zza(int i2, byte[] bArr, int i3, int i4, zzmy zzmy, zziz zziz) {
        if ((i2 >>> 3) != 0) {
            int i5 = i2 & 7;
            if (i5 == 0) {
                int zzb = zzb(bArr, i3, zziz);
                zzmy.zzb(i2, Long.valueOf(zziz.zznl));
                return zzb;
            } else if (i5 == 1) {
                zzmy.zzb(i2, Long.valueOf(zzb(bArr, i3)));
                return i3 + 8;
            } else if (i5 == 2) {
                int zza = zza(bArr, i3, zziz);
                int i6 = zziz.zznk;
                if (i6 < 0) {
                    throw zzkq.zzdj();
                } else if (i6 <= bArr.length - zza) {
                    zzmy.zzb(i2, i6 == 0 ? zzjc.zznq : zzjc.zzb(bArr, zza, i6));
                    return zza + i6;
                } else {
                    throw zzkq.zzdi();
                }
            } else if (i5 == 3) {
                zzmy zzfb = zzmy.zzfb();
                int i7 = (i2 & -8) | 4;
                int i8 = 0;
                while (true) {
                    if (i3 >= i4) {
                        break;
                    }
                    int zza2 = zza(bArr, i3, zziz);
                    int i9 = zziz.zznk;
                    i8 = i9;
                    if (i9 == i7) {
                        i3 = zza2;
                        break;
                    }
                    int zza3 = zza(i8, bArr, zza2, i4, zzfb, zziz);
                    i8 = i9;
                    i3 = zza3;
                }
                if (i3 > i4 || i8 != i7) {
                    throw zzkq.zzdm();
                }
                zzmy.zzb(i2, zzfb);
                return i3;
            } else if (i5 == 5) {
                zzmy.zzb(i2, Integer.valueOf(zza(bArr, i3)));
                return i3 + 4;
            } else {
                throw zzkq.zzdk();
            }
        } else {
            throw zzkq.zzdk();
        }
    }

    public static int zza(int i2, byte[] bArr, int i3, zziz zziz) {
        int i4;
        int i5 = i2 & 127;
        int i6 = i3 + 1;
        byte b3 = bArr[i3];
        if (b3 >= 0) {
            i4 = b3 << 7;
        } else {
            int i7 = i5 | ((b3 & Ascii.DEL) << 7);
            int i8 = i3 + 2;
            byte b4 = bArr[i6];
            if (b4 >= 0) {
                zziz.zznk = i7 | (b4 << Ascii.SO);
                return i8;
            }
            i5 = i7 | ((b4 & Ascii.DEL) << Ascii.SO);
            i6 = i3 + 3;
            byte b5 = bArr[i8];
            if (b5 >= 0) {
                i4 = b5 << Ascii.NAK;
            } else {
                int i9 = i5 | ((b5 & Ascii.DEL) << Ascii.NAK);
                int i10 = i3 + 4;
                byte b6 = bArr[i6];
                if (b6 >= 0) {
                    zziz.zznk = i9 | (b6 << Ascii.FS);
                    return i10;
                }
                int i11 = i9 | ((b6 & Ascii.DEL) << Ascii.FS);
                while (true) {
                    int i12 = i10 + 1;
                    if (bArr[i10] >= 0) {
                        zziz.zznk = i11;
                        return i12;
                    }
                    i10 = i12;
                }
            }
        }
        zziz.zznk = i5 | i4;
        return i6;
    }

    public static int zza(zzmf<?> zzmf, int i2, byte[] bArr, int i3, int i4, zzkp<?> zzkp, zziz zziz) {
        int zza = zza((zzmf) zzmf, bArr, i3, i4, zziz);
        while (true) {
            zzkp.add(zziz.zznm);
            if (zza >= i4) {
                break;
            }
            int zza2 = zza(bArr, zza, zziz);
            if (i2 != zziz.zznk) {
                break;
            }
            zza = zza((zzmf) zzmf, bArr, zza2, i4, zziz);
        }
        return zza;
    }

    public static int zza(zzmf zzmf, byte[] bArr, int i2, int i3, int i4, zziz zziz) {
        zzlu zzlu = (zzlu) zzmf;
        Object newInstance = zzlu.newInstance();
        int zza = zzlu.zza(newInstance, bArr, i2, i3, i4, zziz);
        zzlu.zzd(newInstance);
        zziz.zznm = newInstance;
        return zza;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v2, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v0, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v5, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v6, resolved type: byte} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int zza(com.google.android.gms.internal.drive.zzmf r6, byte[] r7, int r8, int r9, com.google.android.gms.internal.drive.zziz r10) {
        /*
            int r0 = r8 + 1
            byte r8 = r7[r8]
            if (r8 >= 0) goto L_0x000c
            int r0 = zza((int) r8, (byte[]) r7, (int) r0, (com.google.android.gms.internal.drive.zziz) r10)
            int r8 = r10.zznk
        L_0x000c:
            r3 = r0
            if (r8 < 0) goto L_0x0025
            int r9 = r9 - r3
            if (r8 > r9) goto L_0x0025
            java.lang.Object r9 = r6.newInstance()
            int r8 = r8 + r3
            r0 = r6
            r1 = r9
            r2 = r7
            r4 = r8
            r5 = r10
            r0.zza(r1, r2, r3, r4, r5)
            r6.zzd(r9)
            r10.zznm = r9
            return r8
        L_0x0025:
            com.google.android.gms.internal.drive.zzkq r6 = com.google.android.gms.internal.drive.zzkq.zzdi()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.drive.zziy.zza(com.google.android.gms.internal.drive.zzmf, byte[], int, int, com.google.android.gms.internal.drive.zziz):int");
    }

    public static int zza(byte[] bArr, int i2) {
        return ((bArr[i2 + 3] & UnsignedBytes.MAX_VALUE) << Ascii.CAN) | (bArr[i2] & UnsignedBytes.MAX_VALUE) | ((bArr[i2 + 1] & UnsignedBytes.MAX_VALUE) << 8) | ((bArr[i2 + 2] & UnsignedBytes.MAX_VALUE) << Ascii.DLE);
    }

    public static int zza(byte[] bArr, int i2, zziz zziz) {
        int i3 = i2 + 1;
        byte b3 = bArr[i2];
        if (b3 < 0) {
            return zza((int) b3, bArr, i3, zziz);
        }
        zziz.zznk = b3;
        return i3;
    }

    public static int zza(byte[] bArr, int i2, zzkp<?> zzkp, zziz zziz) {
        zzkl zzkl = (zzkl) zzkp;
        int zza = zza(bArr, i2, zziz);
        int i3 = zziz.zznk + zza;
        while (zza < i3) {
            zza = zza(bArr, zza, zziz);
            zzkl.zzam(zziz.zznk);
        }
        if (zza == i3) {
            return zza;
        }
        throw zzkq.zzdi();
    }
}
