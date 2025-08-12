package com.google.android.gms.internal.drive;

final class zznk extends zznh {
    private static int zza(byte[] bArr, int i2, long j2, int i3) {
        if (i3 == 0) {
            return zznf.zzay(i2);
        }
        if (i3 == 1) {
            return zznf.zzr(i2, zznd.zza(bArr, j2));
        }
        if (i3 == 2) {
            return zznf.zzc(i2, zznd.zza(bArr, j2), zznd.zza(bArr, j2 + 1));
        }
        throw new AssertionError();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0060, code lost:
        return -1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x00bb, code lost:
        return -1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int zzb(int r18, byte[] r19, int r20, int r21) {
        /*
            r17 = this;
            r0 = r19
            r1 = r20
            r2 = r21
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            r7 = -1
            r8 = r1 | r2
            int r9 = r0.length
            int r9 = r9 - r2
            r8 = r8 | r9
            if (r8 < 0) goto L_0x00bc
            long r8 = (long) r1
            long r1 = (long) r2
            long r1 = r1 - r8
            int r1 = (int) r1
            r2 = 16
            r10 = 1
            if (r1 >= r2) goto L_0x001e
            r2 = r6
            goto L_0x002f
        L_0x001e:
            r2 = r6
            r12 = r8
        L_0x0020:
            if (r2 >= r1) goto L_0x002e
            long r14 = r12 + r10
            byte r12 = com.google.android.gms.internal.drive.zznd.zza(r0, r12)
            if (r12 >= 0) goto L_0x002b
            goto L_0x002f
        L_0x002b:
            int r2 = r2 + r5
            r12 = r14
            goto L_0x0020
        L_0x002e:
            r2 = r1
        L_0x002f:
            int r1 = r1 - r2
            long r12 = (long) r2
            long r8 = r8 + r12
        L_0x0032:
            r2 = r6
        L_0x0033:
            if (r1 <= 0) goto L_0x0041
            long r12 = r8 + r10
            byte r2 = com.google.android.gms.internal.drive.zznd.zza(r0, r8)
            if (r2 < 0) goto L_0x0040
            int r1 = r1 + r7
            r8 = r12
            goto L_0x0033
        L_0x0040:
            r8 = r12
        L_0x0041:
            if (r1 != 0) goto L_0x0044
            return r6
        L_0x0044:
            int r5 = r1 + -1
            r12 = -32
            r13 = -65
            if (r2 >= r12) goto L_0x0061
            if (r5 != 0) goto L_0x004f
            return r2
        L_0x004f:
            int r1 = r1 + -2
            r5 = -62
            if (r2 < r5) goto L_0x0060
            long r14 = r8 + r10
            byte r2 = com.google.android.gms.internal.drive.zznd.zza(r0, r8)
            if (r2 <= r13) goto L_0x005e
            goto L_0x0060
        L_0x005e:
            r8 = r14
            goto L_0x008c
        L_0x0060:
            return r7
        L_0x0061:
            r14 = -16
            r15 = 2
            if (r2 >= r14) goto L_0x0090
            if (r5 >= r4) goto L_0x006e
            int r0 = zza(r0, r2, r8, r5)
            return r0
        L_0x006e:
            int r1 = r1 + -3
            long r4 = r8 + r10
            byte r14 = com.google.android.gms.internal.drive.zznd.zza(r0, r8)
            if (r14 > r13) goto L_0x008f
            r6 = -96
            if (r2 != r12) goto L_0x007e
            if (r14 < r6) goto L_0x008f
        L_0x007e:
            r12 = -19
            if (r2 != r12) goto L_0x0084
            if (r14 >= r6) goto L_0x008f
        L_0x0084:
            long r8 = r8 + r15
            byte r2 = com.google.android.gms.internal.drive.zznd.zza(r0, r4)
            if (r2 <= r13) goto L_0x008c
            goto L_0x008f
        L_0x008c:
            r4 = 2
            r6 = 0
            goto L_0x0032
        L_0x008f:
            return r7
        L_0x0090:
            if (r5 >= r3) goto L_0x0097
            int r0 = zza(r0, r2, r8, r5)
            return r0
        L_0x0097:
            int r1 = r1 + -4
            long r4 = r8 + r10
            byte r6 = com.google.android.gms.internal.drive.zznd.zza(r0, r8)
            if (r6 > r13) goto L_0x00bb
            int r2 = r2 << 28
            int r6 = r6 + 112
            int r6 = r6 + r2
            int r2 = r6 >> 30
            if (r2 != 0) goto L_0x00bb
            long r14 = r8 + r15
            byte r2 = com.google.android.gms.internal.drive.zznd.zza(r0, r4)
            if (r2 > r13) goto L_0x00bb
            r4 = 3
            long r8 = r8 + r4
            byte r2 = com.google.android.gms.internal.drive.zznd.zza(r0, r14)
            if (r2 <= r13) goto L_0x008c
        L_0x00bb:
            return r7
        L_0x00bc:
            java.lang.ArrayIndexOutOfBoundsException r4 = new java.lang.ArrayIndexOutOfBoundsException
            int r0 = r0.length
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r20)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r21)
            java.lang.Object[] r3 = new java.lang.Object[r3]
            r6 = 0
            r3[r6] = r0
            r3[r5] = r1
            r0 = 2
            r3[r0] = r2
            java.lang.String r0 = "Array length=%d, index=%d, limit=%d"
            java.lang.String r0 = java.lang.String.format(r0, r3)
            r4.<init>(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.drive.zznk.zzb(int, byte[], int, int):int");
    }

    public final String zzg(byte[] bArr, int i2, int i3) {
        if ((i2 | i3 | ((bArr.length - i2) - i3)) >= 0) {
            int i4 = i2 + i3;
            char[] cArr = new char[i3];
            int i5 = 0;
            while (r14 < i4) {
                byte zza = zznd.zza(bArr, (long) r14);
                if (!zzng.zzd(zza)) {
                    break;
                }
                i2 = r14 + 1;
                zzng.zza(zza, cArr, i5);
                i5++;
            }
            int i6 = i5;
            while (r14 < i4) {
                int i7 = r14 + 1;
                byte zza2 = zznd.zza(bArr, (long) r14);
                if (zzng.zzd(zza2)) {
                    int i8 = i6 + 1;
                    zzng.zza(zza2, cArr, i6);
                    while (i7 < i4) {
                        byte zza3 = zznd.zza(bArr, (long) i7);
                        if (!zzng.zzd(zza3)) {
                            break;
                        }
                        i7++;
                        zzng.zza(zza3, cArr, i8);
                        i8++;
                    }
                    i6 = i8;
                    r14 = i7;
                } else if (zzng.zze(zza2)) {
                    if (i7 < i4) {
                        r14 += 2;
                        zzng.zza(zza2, zznd.zza(bArr, (long) i7), cArr, i6);
                        i6++;
                    } else {
                        throw zzkq.zzdn();
                    }
                } else if (zzng.zzf(zza2)) {
                    if (i7 < i4 - 1) {
                        int i9 = r14 + 2;
                        r14 += 3;
                        zzng.zza(zza2, zznd.zza(bArr, (long) i7), zznd.zza(bArr, (long) i9), cArr, i6);
                        i6++;
                    } else {
                        throw zzkq.zzdn();
                    }
                } else if (i7 < i4 - 2) {
                    byte zza4 = zznd.zza(bArr, (long) i7);
                    int i10 = r14 + 3;
                    r14 += 4;
                    zzng.zza(zza2, zza4, zznd.zza(bArr, (long) (r14 + 2)), zznd.zza(bArr, (long) i10), cArr, i6);
                    i6 += 2;
                } else {
                    throw zzkq.zzdn();
                }
            }
            return new String(cArr, 0, i6);
        }
        throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", new Object[]{Integer.valueOf(bArr.length), Integer.valueOf(i2), Integer.valueOf(i3)}));
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0033 A[LOOP:1: B:13:0x0033->B:38:0x00f8, LOOP_START, PHI: r2 r4 r6 r9 r10 r11 
      PHI: (r2v4 int) = (r2v3 int), (r2v6 int) binds: [B:10:0x002f, B:38:0x00f8] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r4v3 long) = (r4v2 long), (r4v4 long) binds: [B:10:0x002f, B:38:0x00f8] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r6v3 long) = (r6v1 long), (r6v4 long) binds: [B:10:0x002f, B:38:0x00f8] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r9v1 java.lang.String) = (r9v0 java.lang.String), (r9v2 java.lang.String) binds: [B:10:0x002f, B:38:0x00f8] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r10v1 java.lang.String) = (r10v0 java.lang.String), (r10v2 java.lang.String) binds: [B:10:0x002f, B:38:0x00f8] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r11v3 long) = (r11v2 long), (r11v4 long) binds: [B:10:0x002f, B:38:0x00f8] A[DONT_GENERATE, DONT_INLINE]] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int zzb(java.lang.CharSequence r25, byte[] r26, int r27, int r28) {
        /*
            r24 = this;
            r0 = r25
            r1 = r26
            r2 = r27
            r3 = r28
            long r4 = (long) r2
            long r6 = (long) r3
            long r6 = r6 + r4
            int r8 = r25.length()
            java.lang.String r9 = " at index "
            java.lang.String r10 = "Failed writing "
            if (r8 > r3) goto L_0x0146
            int r11 = r1.length
            int r11 = r11 - r3
            if (r11 < r2) goto L_0x0146
            r2 = 0
        L_0x001a:
            r11 = 1
            r3 = 128(0x80, float:1.794E-43)
            if (r2 >= r8) goto L_0x002f
            char r13 = r0.charAt(r2)
            if (r13 >= r3) goto L_0x002f
            long r11 = r11 + r4
            byte r3 = (byte) r13
            com.google.android.gms.internal.drive.zznd.zza((byte[]) r1, (long) r4, (byte) r3)
            int r2 = r2 + 1
            r4 = r11
            goto L_0x001a
        L_0x002f:
            if (r2 != r8) goto L_0x0033
            int r0 = (int) r4
            return r0
        L_0x0033:
            if (r2 >= r8) goto L_0x0144
            char r13 = r0.charAt(r2)
            if (r13 >= r3) goto L_0x004f
            int r14 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r14 >= 0) goto L_0x004f
            long r14 = r4 + r11
            byte r13 = (byte) r13
            com.google.android.gms.internal.drive.zznd.zza((byte[]) r1, (long) r4, (byte) r13)
            r22 = r6
            r17 = r10
            r20 = r11
            r4 = r14
            r14 = r9
            goto L_0x00f8
        L_0x004f:
            r14 = 2048(0x800, float:2.87E-42)
            r15 = 2
            if (r13 >= r14) goto L_0x0076
            long r17 = r6 - r15
            int r14 = (r4 > r17 ? 1 : (r4 == r17 ? 0 : -1))
            if (r14 > 0) goto L_0x0076
            r14 = r9
            r17 = r10
            long r9 = r4 + r11
            int r11 = r13 >>> 6
            r11 = r11 | 960(0x3c0, float:1.345E-42)
            byte r11 = (byte) r11
            com.google.android.gms.internal.drive.zznd.zza((byte[]) r1, (long) r4, (byte) r11)
            long r4 = r4 + r15
            r11 = r13 & 63
            r11 = r11 | r3
            byte r11 = (byte) r11
            com.google.android.gms.internal.drive.zznd.zza((byte[]) r1, (long) r9, (byte) r11)
        L_0x0070:
            r22 = r6
            r20 = 1
            goto L_0x00f8
        L_0x0076:
            r14 = r9
            r17 = r10
            r9 = 57343(0xdfff, float:8.0355E-41)
            r10 = 55296(0xd800, float:7.7486E-41)
            r11 = 3
            if (r13 < r10) goto L_0x0085
            if (r9 >= r13) goto L_0x00ad
        L_0x0085:
            long r18 = r6 - r11
            int r18 = (r4 > r18 ? 1 : (r4 == r18 ? 0 : -1))
            if (r18 > 0) goto L_0x00ad
            r18 = 1
            long r9 = r4 + r18
            int r11 = r13 >>> 12
            r11 = r11 | 480(0x1e0, float:6.73E-43)
            byte r11 = (byte) r11
            com.google.android.gms.internal.drive.zznd.zza((byte[]) r1, (long) r4, (byte) r11)
            long r11 = r4 + r15
            int r15 = r13 >>> 6
            r15 = r15 & 63
            r15 = r15 | r3
            byte r15 = (byte) r15
            com.google.android.gms.internal.drive.zznd.zza((byte[]) r1, (long) r9, (byte) r15)
            r9 = 3
            long r4 = r4 + r9
            r9 = r13 & 63
            r9 = r9 | r3
            byte r9 = (byte) r9
            com.google.android.gms.internal.drive.zznd.zza((byte[]) r1, (long) r11, (byte) r9)
            goto L_0x0070
        L_0x00ad:
            r11 = 4
            long r20 = r6 - r11
            int r20 = (r4 > r20 ? 1 : (r4 == r20 ? 0 : -1))
            if (r20 > 0) goto L_0x010c
            int r9 = r2 + 1
            if (r9 == r8) goto L_0x0104
            char r2 = r0.charAt(r9)
            boolean r10 = java.lang.Character.isSurrogatePair(r13, r2)
            if (r10 == 0) goto L_0x0103
            int r2 = java.lang.Character.toCodePoint(r13, r2)
            r20 = 1
            long r11 = r4 + r20
            int r10 = r2 >>> 18
            r10 = r10 | 240(0xf0, float:3.36E-43)
            byte r10 = (byte) r10
            com.google.android.gms.internal.drive.zznd.zza((byte[]) r1, (long) r4, (byte) r10)
            r22 = r6
            long r6 = r4 + r15
            int r10 = r2 >>> 12
            r10 = r10 & 63
            r10 = r10 | r3
            byte r10 = (byte) r10
            com.google.android.gms.internal.drive.zznd.zza((byte[]) r1, (long) r11, (byte) r10)
            r10 = 3
            long r11 = r4 + r10
            int r10 = r2 >>> 6
            r10 = r10 & 63
            r10 = r10 | r3
            byte r10 = (byte) r10
            com.google.android.gms.internal.drive.zznd.zza((byte[]) r1, (long) r6, (byte) r10)
            r6 = 4
            long r4 = r4 + r6
            r2 = r2 & 63
            r2 = r2 | r3
            byte r2 = (byte) r2
            com.google.android.gms.internal.drive.zznd.zza((byte[]) r1, (long) r11, (byte) r2)
            r2 = r9
        L_0x00f8:
            int r2 = r2 + 1
            r9 = r14
            r10 = r17
            r11 = r20
            r6 = r22
            goto L_0x0033
        L_0x0103:
            r2 = r9
        L_0x0104:
            com.google.android.gms.internal.drive.zznj r0 = new com.google.android.gms.internal.drive.zznj
            int r2 = r2 + -1
            r0.<init>(r2, r8)
            throw r0
        L_0x010c:
            if (r10 > r13) goto L_0x0124
            if (r13 > r9) goto L_0x0124
            int r1 = r2 + 1
            if (r1 == r8) goto L_0x011e
            char r0 = r0.charAt(r1)
            boolean r0 = java.lang.Character.isSurrogatePair(r13, r0)
            if (r0 != 0) goto L_0x0124
        L_0x011e:
            com.google.android.gms.internal.drive.zznj r0 = new com.google.android.gms.internal.drive.zznj
            r0.<init>(r2, r8)
            throw r0
        L_0x0124:
            java.lang.ArrayIndexOutOfBoundsException r0 = new java.lang.ArrayIndexOutOfBoundsException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r2 = 46
            r1.<init>(r2)
            r6 = r17
            r1.append(r6)
            r1.append(r13)
            r7 = r14
            r1.append(r7)
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L_0x0144:
            int r0 = (int) r4
            return r0
        L_0x0146:
            r7 = r9
            r6 = r10
            java.lang.ArrayIndexOutOfBoundsException r1 = new java.lang.ArrayIndexOutOfBoundsException
            int r8 = r8 + -1
            char r0 = r0.charAt(r8)
            int r2 = r2 + r3
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r4 = 37
            r3.<init>(r4)
            r3.append(r6)
            r3.append(r0)
            r3.append(r7)
            r3.append(r2)
            java.lang.String r0 = r3.toString()
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.drive.zznk.zzb(java.lang.CharSequence, byte[], int, int):int");
    }
}
