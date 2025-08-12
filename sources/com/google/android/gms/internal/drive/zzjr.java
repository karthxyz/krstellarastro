package com.google.android.gms.internal.drive;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

public abstract class zzjr extends zzjb {
    private static final Logger logger = Logger.getLogger(zzjr.class.getName());
    /* access modifiers changed from: private */
    public static final boolean zzog = zznd.zzfd();
    zzjt zzoh;

    public static class zza extends zzjr {
        private final byte[] buffer;
        private final int limit;
        private final int offset;
        private int position;

        public zza(byte[] bArr, int i2, int i3) {
            super();
            if (bArr == null) {
                throw new NullPointerException("buffer");
            } else if (((bArr.length - i3) | i3) >= 0) {
                this.buffer = bArr;
                this.offset = 0;
                this.position = 0;
                this.limit = i3;
            } else {
                throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", new Object[]{Integer.valueOf(bArr.length), 0, Integer.valueOf(i3)}));
            }
        }

        private final void write(byte[] bArr, int i2, int i3) {
            try {
                System.arraycopy(bArr, i2, this.buffer, this.position, i3);
                this.position += i3;
            } catch (IndexOutOfBoundsException e2) {
                throw new zzb(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.position), Integer.valueOf(this.limit), Integer.valueOf(i3)}), e2);
            }
        }

        public final void zza(int i2, long j2) {
            zzb(i2, 0);
            zzl(j2);
        }

        public final void zzaa(int i2) {
            try {
                byte[] bArr = this.buffer;
                int i3 = this.position;
                bArr[i3] = (byte) i2;
                bArr[i3 + 1] = (byte) (i2 >> 8);
                bArr[i3 + 2] = (byte) (i2 >> 16);
                this.position = i3 + 4;
                bArr[i3 + 3] = (byte) (i2 >>> 24);
            } catch (IndexOutOfBoundsException e2) {
                throw new zzb(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.position), Integer.valueOf(this.limit), 1}), e2);
            }
        }

        public final void zzb(int i2, int i3) {
            zzy((i2 << 3) | i3);
        }

        public final void zzc(byte b3) {
            try {
                byte[] bArr = this.buffer;
                int i2 = this.position;
                this.position = i2 + 1;
                bArr[i2] = b3;
            } catch (IndexOutOfBoundsException e2) {
                throw new zzb(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.position), Integer.valueOf(this.limit), 1}), e2);
            }
        }

        public final int zzca() {
            return this.limit - this.position;
        }

        public final void zzd(int i2, int i3) {
            zzb(i2, 0);
            zzy(i3);
        }

        public final void zzf(int i2, int i3) {
            zzb(i2, 5);
            zzaa(i3);
        }

        public final void zzl(long j2) {
            if (!zzjr.zzog || zzca() < 10) {
                while ((j2 & -128) != 0) {
                    byte[] bArr = this.buffer;
                    int i2 = this.position;
                    this.position = i2 + 1;
                    bArr[i2] = (byte) ((((int) j2) & 127) | UserVerificationMethods.USER_VERIFY_PATTERN);
                    j2 >>>= 7;
                }
                try {
                    byte[] bArr2 = this.buffer;
                    int i3 = this.position;
                    this.position = i3 + 1;
                    bArr2[i3] = (byte) ((int) j2);
                } catch (IndexOutOfBoundsException e2) {
                    throw new zzb(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.position), Integer.valueOf(this.limit), 1}), e2);
                }
            } else {
                while ((j2 & -128) != 0) {
                    byte[] bArr3 = this.buffer;
                    int i4 = this.position;
                    this.position = i4 + 1;
                    zznd.zza(bArr3, (long) i4, (byte) ((((int) j2) & 127) | UserVerificationMethods.USER_VERIFY_PATTERN));
                    j2 >>>= 7;
                }
                byte[] bArr4 = this.buffer;
                int i5 = this.position;
                this.position = 1 + i5;
                zznd.zza(bArr4, (long) i5, (byte) ((int) j2));
            }
        }

        public final void zzn(long j2) {
            try {
                byte[] bArr = this.buffer;
                int i2 = this.position;
                bArr[i2] = (byte) ((int) j2);
                bArr[i2 + 1] = (byte) ((int) (j2 >> 8));
                bArr[i2 + 2] = (byte) ((int) (j2 >> 16));
                bArr[i2 + 3] = (byte) ((int) (j2 >> 24));
                bArr[i2 + 4] = (byte) ((int) (j2 >> 32));
                bArr[i2 + 5] = (byte) ((int) (j2 >> 40));
                bArr[i2 + 6] = (byte) ((int) (j2 >> 48));
                this.position = i2 + 8;
                bArr[i2 + 7] = (byte) ((int) (j2 >> 56));
            } catch (IndexOutOfBoundsException e2) {
                throw new zzb(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.position), Integer.valueOf(this.limit), 1}), e2);
            }
        }

        public final void zzx(int i2) {
            if (i2 >= 0) {
                zzy(i2);
            } else {
                zzl((long) i2);
            }
        }

        public final void zzy(int i2) {
            if (!zzjr.zzog || zzix.zzbr() || zzca() < 5) {
                while ((i2 & -128) != 0) {
                    byte[] bArr = this.buffer;
                    int i3 = this.position;
                    this.position = i3 + 1;
                    bArr[i3] = (byte) ((i2 & 127) | UserVerificationMethods.USER_VERIFY_PATTERN);
                    i2 >>>= 7;
                }
                try {
                    byte[] bArr2 = this.buffer;
                    int i4 = this.position;
                    this.position = i4 + 1;
                    bArr2[i4] = (byte) i2;
                } catch (IndexOutOfBoundsException e2) {
                    throw new zzb(String.format("Pos: %d, limit: %d, len: %d", new Object[]{Integer.valueOf(this.position), Integer.valueOf(this.limit), 1}), e2);
                }
            } else if ((i2 & -128) == 0) {
                byte[] bArr3 = this.buffer;
                int i5 = this.position;
                this.position = 1 + i5;
                zznd.zza(bArr3, (long) i5, (byte) i2);
            } else {
                byte[] bArr4 = this.buffer;
                int i6 = this.position;
                this.position = i6 + 1;
                zznd.zza(bArr4, (long) i6, (byte) (i2 | UserVerificationMethods.USER_VERIFY_PATTERN));
                int i7 = i2 >>> 7;
                if ((i7 & -128) == 0) {
                    byte[] bArr5 = this.buffer;
                    int i8 = this.position;
                    this.position = 1 + i8;
                    zznd.zza(bArr5, (long) i8, (byte) i7);
                    return;
                }
                byte[] bArr6 = this.buffer;
                int i9 = this.position;
                this.position = i9 + 1;
                zznd.zza(bArr6, (long) i9, (byte) (i7 | UserVerificationMethods.USER_VERIFY_PATTERN));
                int i10 = i2 >>> 14;
                if ((i10 & -128) == 0) {
                    byte[] bArr7 = this.buffer;
                    int i11 = this.position;
                    this.position = 1 + i11;
                    zznd.zza(bArr7, (long) i11, (byte) i10);
                    return;
                }
                byte[] bArr8 = this.buffer;
                int i12 = this.position;
                this.position = i12 + 1;
                zznd.zza(bArr8, (long) i12, (byte) (i10 | UserVerificationMethods.USER_VERIFY_PATTERN));
                int i13 = i2 >>> 21;
                if ((i13 & -128) == 0) {
                    byte[] bArr9 = this.buffer;
                    int i14 = this.position;
                    this.position = 1 + i14;
                    zznd.zza(bArr9, (long) i14, (byte) i13);
                    return;
                }
                byte[] bArr10 = this.buffer;
                int i15 = this.position;
                this.position = i15 + 1;
                zznd.zza(bArr10, (long) i15, (byte) (i13 | UserVerificationMethods.USER_VERIFY_PATTERN));
                byte[] bArr11 = this.buffer;
                int i16 = this.position;
                this.position = 1 + i16;
                zznd.zza(bArr11, (long) i16, (byte) (i2 >>> 28));
            }
        }

        public final void zza(int i2, zzjc zzjc) {
            zzb(i2, 2);
            zza(zzjc);
        }

        public final void zzb(int i2, zzjc zzjc) {
            zzb(1, 3);
            zzd(2, i2);
            zza(3, zzjc);
            zzb(1, 4);
        }

        public final void zzc(int i2, int i3) {
            zzb(i2, 0);
            zzx(i3);
        }

        public final void zzd(byte[] bArr, int i2, int i3) {
            zzy(i3);
            write(bArr, 0, i3);
        }

        public final void zzl(String str) {
            int i2 = this.position;
            try {
                int zzad = zzjr.zzad(str.length() * 3);
                int zzad2 = zzjr.zzad(str.length());
                if (zzad2 == zzad) {
                    int i3 = i2 + zzad2;
                    this.position = i3;
                    int zza = zznf.zza(str, this.buffer, i3, zzca());
                    this.position = i2;
                    zzy((zza - i2) - zzad2);
                    this.position = zza;
                    return;
                }
                zzy(zznf.zza(str));
                this.position = zznf.zza(str, this.buffer, this.position, zzca());
            } catch (zznj e2) {
                this.position = i2;
                zza(str, e2);
            } catch (IndexOutOfBoundsException e3) {
                throw new zzb(e3);
            }
        }

        public final void zza(int i2, zzlq zzlq) {
            zzb(1, 3);
            zzd(2, i2);
            zzb(3, 2);
            zzb(zzlq);
            zzb(1, 4);
        }

        public final void zzb(int i2, boolean z2) {
            zzb(i2, 0);
            zzc(z2 ? (byte) 1 : 0);
        }

        public final void zzc(int i2, long j2) {
            zzb(i2, 1);
            zzn(j2);
        }

        public final void zza(int i2, zzlq zzlq, zzmf zzmf) {
            zzb(i2, 2);
            zzit zzit = (zzit) zzlq;
            int zzbm = zzit.zzbm();
            if (zzbm == -1) {
                zzbm = zzmf.zzn(zzit);
                zzit.zzo(zzbm);
            }
            zzy(zzbm);
            zzmf.zza(zzlq, this.zzoh);
        }

        public final void zzb(zzlq zzlq) {
            zzy(zzlq.zzcx());
            zzlq.zzb(this);
        }

        public final void zza(int i2, String str) {
            zzb(i2, 2);
            zzl(str);
        }

        public final void zza(zzjc zzjc) {
            zzy(zzjc.size());
            zzjc.zza((zzjb) this);
        }

        public final void zza(byte[] bArr, int i2, int i3) {
            write(bArr, i2, i3);
        }
    }

    public static class zzb extends IOException {
        public zzb() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public zzb(java.lang.String r3, java.lang.Throwable r4) {
            /*
                r2 = this;
                java.lang.String r3 = java.lang.String.valueOf(r3)
                int r0 = r3.length()
                java.lang.String r1 = "CodedOutputStream was writing to a flat byte array and ran out of space.: "
                if (r0 == 0) goto L_0x0011
                java.lang.String r3 = r1.concat(r3)
                goto L_0x0016
            L_0x0011:
                java.lang.String r3 = new java.lang.String
                r3.<init>(r1)
            L_0x0016:
                r2.<init>(r3, r4)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.drive.zzjr.zzb.<init>(java.lang.String, java.lang.Throwable):void");
        }

        public zzb(Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", th);
        }
    }

    private zzjr() {
    }

    public static int zza(int i2, zzkx zzkx) {
        int zzab = zzab(i2);
        int zzcx = zzkx.zzcx();
        return zzad(zzcx) + zzcx + zzab;
    }

    public static int zzab(int i2) {
        return zzad(i2 << 3);
    }

    public static int zzac(int i2) {
        if (i2 >= 0) {
            return zzad(i2);
        }
        return 10;
    }

    public static int zzad(int i2) {
        if ((i2 & -128) == 0) {
            return 1;
        }
        if ((i2 & -16384) == 0) {
            return 2;
        }
        if ((-2097152 & i2) == 0) {
            return 3;
        }
        return (i2 & -268435456) == 0 ? 4 : 5;
    }

    public static int zzae(int i2) {
        return zzad(zzai(i2));
    }

    public static int zzaf(int i2) {
        return 4;
    }

    public static int zzag(int i2) {
        return 4;
    }

    public static int zzah(int i2) {
        return zzac(i2);
    }

    private static int zzai(int i2) {
        return (i2 >> 31) ^ (i2 << 1);
    }

    @Deprecated
    public static int zzaj(int i2) {
        return zzad(i2);
    }

    public static int zzb(double d2) {
        return 8;
    }

    public static int zzc(int i2, zzjc zzjc) {
        int zzab = zzab(i2);
        int size = zzjc.size();
        return zzad(size) + size + zzab;
    }

    public static int zzd(int i2, long j2) {
        return zzp(j2) + zzab(i2);
    }

    public static int zze(int i2, long j2) {
        return zzp(j2) + zzab(i2);
    }

    public static int zzf(int i2, long j2) {
        return zzp(zzt(j2)) + zzab(i2);
    }

    public static int zzg(int i2, int i3) {
        return zzac(i3) + zzab(i2);
    }

    public static int zzh(int i2, int i3) {
        return zzad(i3) + zzab(i2);
    }

    public static int zzi(int i2, int i3) {
        return zzad(zzai(i3)) + zzab(i2);
    }

    public static int zzj(int i2, int i3) {
        return zzab(i2) + 4;
    }

    public static int zzk(int i2, int i3) {
        return zzab(i2) + 4;
    }

    public static int zzl(int i2, int i3) {
        return zzac(i3) + zzab(i2);
    }

    public static int zzm(String str) {
        int i2;
        try {
            i2 = zznf.zza(str);
        } catch (zznj unused) {
            i2 = str.getBytes(zzkm.UTF_8).length;
        }
        return zzad(i2) + i2;
    }

    public static int zzo(long j2) {
        return zzp(j2);
    }

    public static int zzp(long j2) {
        int i2;
        if ((-128 & j2) == 0) {
            return 1;
        }
        if (j2 < 0) {
            return 10;
        }
        if ((-34359738368L & j2) != 0) {
            j2 >>>= 28;
            i2 = 6;
        } else {
            i2 = 2;
        }
        if ((-2097152 & j2) != 0) {
            i2 += 2;
            j2 >>>= 14;
        }
        return (j2 & -16384) != 0 ? i2 + 1 : i2;
    }

    public static int zzq(long j2) {
        return zzp(zzt(j2));
    }

    public static int zzr(long j2) {
        return 8;
    }

    public static int zzs(long j2) {
        return 8;
    }

    private static long zzt(long j2) {
        return (j2 >> 63) ^ (j2 << 1);
    }

    public abstract void zza(int i2, long j2);

    public abstract void zza(int i2, zzjc zzjc);

    public abstract void zza(int i2, zzlq zzlq);

    public abstract void zza(int i2, zzlq zzlq, zzmf zzmf);

    public abstract void zza(int i2, String str);

    public abstract void zza(zzjc zzjc);

    public abstract void zzaa(int i2);

    public abstract void zzb(int i2, int i3);

    public abstract void zzb(int i2, zzjc zzjc);

    public abstract void zzb(int i2, boolean z2);

    public abstract void zzb(zzlq zzlq);

    public abstract void zzc(byte b3);

    public abstract void zzc(int i2, int i3);

    public abstract void zzc(int i2, long j2);

    public abstract int zzca();

    public final void zzcb() {
        if (zzca() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    public abstract void zzd(int i2, int i3);

    public abstract void zzd(byte[] bArr, int i2, int i3);

    public abstract void zzf(int i2, int i3);

    public abstract void zzl(long j2);

    public abstract void zzl(String str);

    public abstract void zzn(long j2);

    public abstract void zzx(int i2);

    public abstract void zzy(int i2);

    public final void zzz(int i2) {
        zzy(zzai(i2));
    }

    public static int zza(zzkx zzkx) {
        int zzcx = zzkx.zzcx();
        return zzad(zzcx) + zzcx;
    }

    public static int zzb(float f2) {
        return 4;
    }

    @Deprecated
    public static int zzc(int i2, zzlq zzlq, zzmf zzmf) {
        int zzab = zzab(i2) << 1;
        zzit zzit = (zzit) zzlq;
        int zzbm = zzit.zzbm();
        if (zzbm == -1) {
            zzbm = zzmf.zzn(zzit);
            zzit.zzo(zzbm);
        }
        return zzab + zzbm;
    }

    public static int zzd(int i2, zzjc zzjc) {
        int zzh = zzh(2, i2);
        return zzc(3, zzjc) + zzh + (zzab(1) << 1);
    }

    public static int zzg(int i2, long j2) {
        return zzab(i2) + 8;
    }

    public static int zzh(int i2, long j2) {
        return zzab(i2) + 8;
    }

    public final void zze(int i2, int i3) {
        zzd(i2, zzai(i3));
    }

    public final void zzm(long j2) {
        zzl(zzt(j2));
    }

    public static int zza(zzlq zzlq, zzmf zzmf) {
        zzit zzit = (zzit) zzlq;
        int zzbm = zzit.zzbm();
        if (zzbm == -1) {
            zzbm = zzmf.zzn(zzit);
            zzit.zzo(zzbm);
        }
        return zzad(zzbm) + zzbm;
    }

    public static int zzb(int i2, double d2) {
        return zzab(i2) + 8;
    }

    public static int zzc(int i2, boolean z2) {
        return zzab(i2) + 1;
    }

    @Deprecated
    public static int zzd(zzlq zzlq) {
        return zzlq.zzcx();
    }

    public static int zzb(int i2, float f2) {
        return zzab(i2) + 4;
    }

    public static int zzc(zzlq zzlq) {
        int zzcx = zzlq.zzcx();
        return zzad(zzcx) + zzcx;
    }

    public static int zzd(boolean z2) {
        return 1;
    }

    public final void zza(double d2) {
        zzn(Double.doubleToRawLongBits(d2));
    }

    public static int zzb(int i2, zzkx zzkx) {
        int zzh = zzh(2, i2);
        return zza(3, zzkx) + zzh + (zzab(1) << 1);
    }

    public static int zzc(byte[] bArr) {
        int length = bArr.length;
        return zzad(length) + length;
    }

    public final void zza(float f2) {
        zzaa(Float.floatToRawIntBits(f2));
    }

    public static int zzb(int i2, zzlq zzlq) {
        return zzc(zzlq) + zzab(3) + zzh(2, i2) + (zzab(1) << 1);
    }

    public final void zza(int i2, double d2) {
        zzc(i2, Double.doubleToRawLongBits(d2));
    }

    public final void zzc(boolean z2) {
        zzc(z2 ? (byte) 1 : 0);
    }

    public static int zzb(int i2, zzlq zzlq, zzmf zzmf) {
        return zza(zzlq, zzmf) + zzab(i2);
    }

    public final void zza(int i2, float f2) {
        zzf(i2, Float.floatToRawIntBits(f2));
    }

    public static int zzb(int i2, String str) {
        return zzm(str) + zzab(i2);
    }

    public final void zza(String str, zznj zznj) {
        logger.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", zznj);
        byte[] bytes = str.getBytes(zzkm.UTF_8);
        try {
            zzy(bytes.length);
            zza(bytes, 0, bytes.length);
        } catch (IndexOutOfBoundsException e2) {
            throw new zzb(e2);
        } catch (zzb e3) {
            throw e3;
        }
    }

    public static int zzb(zzjc zzjc) {
        int size = zzjc.size();
        return zzad(size) + size;
    }

    public static zzjr zzb(byte[] bArr) {
        return new zza(bArr, 0, bArr.length);
    }

    public final void zzb(int i2, long j2) {
        zza(i2, zzt(j2));
    }
}
