package com.google.android.gms.internal.play_billing;

import com.google.common.base.Ascii;
import com.google.common.primitives.UnsignedBytes;

final class zzdx {
    public static final /* synthetic */ int zza = 0;
    private static volatile int zzb = 100;

    public static int zza(byte[] bArr, int i2, zzdw zzdw) {
        int zzi = zzi(bArr, i2, zzdw);
        int i3 = zzdw.zza;
        if (i3 < 0) {
            throw new zzfq("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        } else if (i3 > bArr.length - zzi) {
            throw new zzfq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        } else if (i3 == 0) {
            zzdw.zzc = zzei.zzb;
            return zzi;
        } else {
            zzdw.zzc = zzei.zzj(bArr, zzi, i3);
            return zzi + i3;
        }
    }

    public static int zzb(byte[] bArr, int i2) {
        byte b3 = bArr[i2] & UnsignedBytes.MAX_VALUE;
        byte b4 = bArr[i2 + 1] & UnsignedBytes.MAX_VALUE;
        byte b5 = bArr[i2 + 2] & UnsignedBytes.MAX_VALUE;
        return ((bArr[i2 + 3] & UnsignedBytes.MAX_VALUE) << Ascii.CAN) | (b4 << 8) | b3 | (b5 << Ascii.DLE);
    }

    public static int zzc(zzgv zzgv, byte[] bArr, int i2, int i3, int i4, zzdw zzdw) {
        Object zze = zzgv.zze();
        int zzm = zzm(zze, zzgv, bArr, i2, i3, i4, zzdw);
        zzgv.zzf(zze);
        zzdw.zzc = zze;
        return zzm;
    }

    public static int zzd(zzgv zzgv, byte[] bArr, int i2, int i3, zzdw zzdw) {
        Object zze = zzgv.zze();
        int zzn = zzn(zze, zzgv, bArr, i2, i3, zzdw);
        zzgv.zzf(zze);
        zzdw.zzc = zze;
        return zzn;
    }

    public static int zze(zzgv zzgv, int i2, byte[] bArr, int i3, int i4, zzfn zzfn, zzdw zzdw) {
        int zzd = zzd(zzgv, bArr, i3, i4, zzdw);
        while (true) {
            zzfn.add(zzdw.zzc);
            if (zzd >= i4) {
                break;
            }
            int zzi = zzi(bArr, zzd, zzdw);
            if (i2 != zzdw.zza) {
                break;
            }
            zzd = zzd(zzgv, bArr, zzi, i4, zzdw);
        }
        return zzd;
    }

    public static int zzf(byte[] bArr, int i2, zzfn zzfn, zzdw zzdw) {
        zzfj zzfj = (zzfj) zzfn;
        int zzi = zzi(bArr, i2, zzdw);
        int i3 = zzdw.zza + zzi;
        while (zzi < i3) {
            zzi = zzi(bArr, zzi, zzdw);
            zzfj.zzg(zzdw.zza);
        }
        if (zzi == i3) {
            return zzi;
        }
        throw new zzfq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static int zzg(byte[] bArr, int i2, zzdw zzdw) {
        int i3;
        int i4;
        int i5;
        int zzi = zzi(bArr, i2, zzdw);
        int i6 = zzdw.zza;
        if (i6 < 0) {
            throw new zzfq("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        } else if (i6 == 0) {
            zzdw.zzc = "";
            return zzi;
        } else {
            int i7 = zzhr.zza;
            int length = bArr.length;
            if ((((length - zzi) - i6) | zzi | i6) >= 0) {
                int i8 = zzi + i6;
                char[] cArr = new char[i6];
                int i9 = 0;
                while (i3 < i8) {
                    byte b3 = bArr[i3];
                    if (!zzhp.zzd(b3)) {
                        break;
                    }
                    zzi = i3 + 1;
                    cArr[i9] = (char) b3;
                    i9++;
                }
                int i10 = i9;
                while (i3 < i8) {
                    int i11 = i3 + 1;
                    byte b4 = bArr[i3];
                    if (zzhp.zzd(b4)) {
                        cArr[i10] = (char) b4;
                        i10++;
                        i3 = i11;
                        while (i3 < i8) {
                            byte b5 = bArr[i3];
                            if (!zzhp.zzd(b5)) {
                                break;
                            }
                            i3++;
                            cArr[i10] = (char) b5;
                            i10++;
                        }
                    } else {
                        if (b4 < -32) {
                            if (i11 < i8) {
                                i4 = i10 + 1;
                                i5 = i3 + 2;
                                zzhp.zzc(b4, bArr[i11], cArr, i10);
                            } else {
                                throw new zzfq("Protocol message had invalid UTF-8.");
                            }
                        } else if (b4 < -16) {
                            if (i11 < i8 - 1) {
                                i4 = i10 + 1;
                                int i12 = i3 + 2;
                                i5 = i3 + 3;
                                zzhp.zzb(b4, bArr[i11], bArr[i12], cArr, i10);
                            } else {
                                throw new zzfq("Protocol message had invalid UTF-8.");
                            }
                        } else if (i11 < i8 - 2) {
                            byte b6 = bArr[i11];
                            int i13 = i3 + 3;
                            byte b7 = bArr[i3 + 2];
                            i3 += 4;
                            zzhp.zza(b4, b6, b7, bArr[i13], cArr, i10);
                            i10 += 2;
                        } else {
                            throw new zzfq("Protocol message had invalid UTF-8.");
                        }
                        i10 = i4;
                    }
                }
                zzdw.zzc = new String(cArr, 0, i10);
                return i8;
            }
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", new Object[]{Integer.valueOf(length), Integer.valueOf(zzi), Integer.valueOf(i6)}));
        }
    }

    public static int zzh(int i2, byte[] bArr, int i3, int i4, zzhi zzhi, zzdw zzdw) {
        if ((i2 >>> 3) != 0) {
            int i5 = i2 & 7;
            if (i5 == 0) {
                int zzl = zzl(bArr, i3, zzdw);
                zzhi.zzj(i2, Long.valueOf(zzdw.zzb));
                return zzl;
            } else if (i5 == 1) {
                zzhi.zzj(i2, Long.valueOf(zzo(bArr, i3)));
                return i3 + 8;
            } else if (i5 == 2) {
                int zzi = zzi(bArr, i3, zzdw);
                int i6 = zzdw.zza;
                if (i6 < 0) {
                    throw new zzfq("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                } else if (i6 <= bArr.length - zzi) {
                    zzhi.zzj(i2, i6 == 0 ? zzei.zzb : zzei.zzj(bArr, zzi, i6));
                    return zzi + i6;
                } else {
                    throw new zzfq("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                }
            } else if (i5 == 3) {
                int i7 = (i2 & -8) | 4;
                zzhi zzf = zzhi.zzf();
                int i8 = zzdw.zze + 1;
                zzdw.zze = i8;
                zzp(i8);
                int i9 = 0;
                while (true) {
                    if (i3 >= i4) {
                        break;
                    }
                    int zzi2 = zzi(bArr, i3, zzdw);
                    i9 = zzdw.zza;
                    if (i9 == i7) {
                        i3 = zzi2;
                        break;
                    }
                    i3 = zzh(i9, bArr, zzi2, i4, zzf, zzdw);
                }
                zzdw.zze--;
                if (i3 > i4 || i9 != i7) {
                    throw new zzfq("Failed to parse the message.");
                }
                zzhi.zzj(i2, zzf);
                return i3;
            } else if (i5 == 5) {
                zzhi.zzj(i2, Integer.valueOf(zzb(bArr, i3)));
                return i3 + 4;
            } else {
                throw new zzfq("Protocol message contained an invalid tag (zero).");
            }
        } else {
            throw new zzfq("Protocol message contained an invalid tag (zero).");
        }
    }

    public static int zzi(byte[] bArr, int i2, zzdw zzdw) {
        int i3 = i2 + 1;
        byte b3 = bArr[i2];
        if (b3 < 0) {
            return zzj(b3, bArr, i3, zzdw);
        }
        zzdw.zza = b3;
        return i3;
    }

    public static int zzj(int i2, byte[] bArr, int i3, zzdw zzdw) {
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
                zzdw.zza = i7 | (b4 << Ascii.SO);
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
                    zzdw.zza = i9 | (b6 << Ascii.FS);
                    return i10;
                }
                int i11 = i9 | ((b6 & Ascii.DEL) << Ascii.FS);
                while (true) {
                    int i12 = i10 + 1;
                    if (bArr[i10] < 0) {
                        i10 = i12;
                    } else {
                        zzdw.zza = i11;
                        return i12;
                    }
                }
            }
        }
        zzdw.zza = i6 | i4;
        return i5;
    }

    public static int zzk(int i2, byte[] bArr, int i3, int i4, zzfn zzfn, zzdw zzdw) {
        zzfj zzfj = (zzfj) zzfn;
        int zzi = zzi(bArr, i3, zzdw);
        while (true) {
            zzfj.zzg(zzdw.zza);
            if (zzi >= i4) {
                break;
            }
            int zzi2 = zzi(bArr, zzi, zzdw);
            if (i2 != zzdw.zza) {
                break;
            }
            zzi = zzi(bArr, zzi2, zzdw);
        }
        return zzi;
    }

    public static int zzl(byte[] bArr, int i2, zzdw zzdw) {
        long j2 = (long) bArr[i2];
        int i3 = i2 + 1;
        if (j2 >= 0) {
            zzdw.zzb = j2;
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
        zzdw.zzb = j3;
        return i4;
    }

    public static int zzm(Object obj, zzgv zzgv, byte[] bArr, int i2, int i3, int i4, zzdw zzdw) {
        int i5 = zzdw.zze + 1;
        zzdw.zze = i5;
        zzp(i5);
        int zzc = ((zzgo) zzgv).zzc(obj, bArr, i2, i3, i4, zzdw);
        zzdw.zze--;
        zzdw.zzc = obj;
        return zzc;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v2, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v0, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v5, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v6, resolved type: byte} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int zzn(java.lang.Object r6, com.google.android.gms.internal.play_billing.zzgv r7, byte[] r8, int r9, int r10, com.google.android.gms.internal.play_billing.zzdw r11) {
        /*
            int r0 = r9 + 1
            byte r9 = r8[r9]
            if (r9 >= 0) goto L_0x000c
            int r0 = zzj(r9, r8, r0, r11)
            int r9 = r11.zza
        L_0x000c:
            r3 = r0
            if (r9 < 0) goto L_0x002d
            int r10 = r10 - r3
            if (r9 > r10) goto L_0x002d
            int r10 = r11.zze
            int r10 = r10 + 1
            r11.zze = r10
            zzp(r10)
            int r9 = r9 + r3
            r0 = r7
            r1 = r6
            r2 = r8
            r4 = r9
            r5 = r11
            r0.zzh(r1, r2, r3, r4, r5)
            int r7 = r11.zze
            int r7 = r7 + -1
            r11.zze = r7
            r11.zzc = r6
            return r9
        L_0x002d:
            com.google.android.gms.internal.play_billing.zzfq r6 = new com.google.android.gms.internal.play_billing.zzfq
            java.lang.String r7 = "While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length."
            r6.<init>((java.lang.String) r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.zzdx.zzn(java.lang.Object, com.google.android.gms.internal.play_billing.zzgv, byte[], int, int, com.google.android.gms.internal.play_billing.zzdw):int");
    }

    public static long zzo(byte[] bArr, int i2) {
        return (((long) bArr[i2]) & 255) | ((((long) bArr[i2 + 1]) & 255) << 8) | ((((long) bArr[i2 + 2]) & 255) << 16) | ((((long) bArr[i2 + 3]) & 255) << 24) | ((((long) bArr[i2 + 4]) & 255) << 32) | ((((long) bArr[i2 + 5]) & 255) << 40) | ((((long) bArr[i2 + 6]) & 255) << 48) | ((((long) bArr[i2 + 7]) & 255) << 56);
    }

    private static void zzp(int i2) {
        if (i2 >= zzb) {
            throw new zzfq("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
    }
}
