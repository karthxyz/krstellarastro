package com.google.android.gms.internal.play_billing;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.google.common.math.a;
import java.util.Locale;

final class zzem extends zzep {
    private final byte[] zzc;
    private final int zzd;
    private int zze;

    public zzem(byte[] bArr, int i2, int i3) {
        super((zzeo) null);
        int length = bArr.length;
        if (((length - i3) | i3) >= 0) {
            this.zzc = bArr;
            this.zze = 0;
            this.zzd = i3;
            return;
        }
        Locale locale = Locale.US;
        throw new IllegalArgumentException(a.f("Array range is invalid. Buffer.length=", length, i3, ", offset=0, length="));
    }

    public final int zza() {
        return this.zzd - this.zze;
    }

    public final void zzb(byte b3) {
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i2 = this.zze;
        try {
            int i3 = i2 + 1;
            try {
                this.zzc[i2] = b3;
                this.zze = i3;
            } catch (IndexOutOfBoundsException e2) {
                indexOutOfBoundsException = e2;
                i2 = i3;
                throw new zzen((long) i2, (long) this.zzd, 1, indexOutOfBoundsException);
            }
        } catch (IndexOutOfBoundsException e3) {
            indexOutOfBoundsException = e3;
            throw new zzen((long) i2, (long) this.zzd, 1, indexOutOfBoundsException);
        }
    }

    public final void zzc(byte[] bArr, int i2, int i3) {
        try {
            System.arraycopy(bArr, 0, this.zzc, this.zze, i3);
            this.zze += i3;
        } catch (IndexOutOfBoundsException e2) {
            throw new zzen((long) this.zze, (long) this.zzd, i3, e2);
        }
    }

    public final void zzd(int i2, boolean z2) {
        zzv(i2 << 3);
        zzb(z2 ? (byte) 1 : 0);
    }

    public final void zze(int i2, zzei zzei) {
        zzv((i2 << 3) | 2);
        zzf(zzei);
    }

    public final void zzf(zzei zzei) {
        zzv(zzei.zzd());
        zzei.zzg(this);
    }

    public final void zzg(int i2, int i3) {
        zzv((i2 << 3) | 5);
        zzh(i3);
    }

    public final void zzh(int i2) {
        int i3 = this.zze;
        try {
            byte[] bArr = this.zzc;
            bArr[i3] = (byte) i2;
            bArr[i3 + 1] = (byte) (i2 >> 8);
            bArr[i3 + 2] = (byte) (i2 >> 16);
            bArr[i3 + 3] = (byte) (i2 >> 24);
            this.zze = i3 + 4;
        } catch (IndexOutOfBoundsException e2) {
            throw new zzen((long) i3, (long) this.zzd, 4, e2);
        }
    }

    public final void zzi(int i2, long j2) {
        zzv((i2 << 3) | 1);
        zzj(j2);
    }

    public final void zzj(long j2) {
        int i2 = this.zze;
        try {
            byte[] bArr = this.zzc;
            bArr[i2] = (byte) ((int) j2);
            bArr[i2 + 1] = (byte) ((int) (j2 >> 8));
            bArr[i2 + 2] = (byte) ((int) (j2 >> 16));
            bArr[i2 + 3] = (byte) ((int) (j2 >> 24));
            bArr[i2 + 4] = (byte) ((int) (j2 >> 32));
            bArr[i2 + 5] = (byte) ((int) (j2 >> 40));
            bArr[i2 + 6] = (byte) ((int) (j2 >> 48));
            bArr[i2 + 7] = (byte) ((int) (j2 >> 56));
            this.zze = i2 + 8;
        } catch (IndexOutOfBoundsException e2) {
            throw new zzen((long) i2, (long) this.zzd, 8, e2);
        }
    }

    public final void zzk(int i2, int i3) {
        zzv(i2 << 3);
        zzl(i3);
    }

    public final void zzl(int i2) {
        if (i2 >= 0) {
            zzv(i2);
        } else {
            zzx((long) i2);
        }
    }

    public final void zzm(byte[] bArr, int i2, int i3) {
        zzc(bArr, 0, i3);
    }

    public final void zzn(int i2, zzgl zzgl, zzgv zzgv) {
        zzv((i2 << 3) | 2);
        zzv(((zzds) zzgl).zze(zzgv));
        zzgv.zzi(zzgl, this.zza);
    }

    public final void zzo(zzgl zzgl) {
        zzv(zzgl.zzj());
        zzgl.zzL(this);
    }

    public final void zzp(int i2, zzgl zzgl) {
        zzv(11);
        zzu(2, i2);
        zzv(26);
        zzo(zzgl);
        zzv(12);
    }

    public final void zzq(int i2, zzei zzei) {
        zzv(11);
        zzu(2, i2);
        zze(3, zzei);
        zzv(12);
    }

    public final void zzr(int i2, String str) {
        zzv((i2 << 3) | 2);
        zzs(str);
    }

    public final void zzs(String str) {
        int i2 = this.zze;
        try {
            int zzC = zzep.zzC(str.length() * 3);
            int zzC2 = zzep.zzC(str.length());
            if (zzC2 == zzC) {
                int i3 = i2 + zzC2;
                this.zze = i3;
                int zzb = zzhr.zzb(str, this.zzc, i3, this.zzd - i3);
                this.zze = i2;
                zzv((zzb - i2) - zzC2);
                this.zze = zzb;
                return;
            }
            zzv(zzhr.zzc(str));
            byte[] bArr = this.zzc;
            int i4 = this.zze;
            this.zze = zzhr.zzb(str, bArr, i4, this.zzd - i4);
        } catch (zzhq e2) {
            this.zze = i2;
            zzF(str, e2);
        } catch (IndexOutOfBoundsException e3) {
            throw new zzen(e3);
        }
    }

    public final void zzt(int i2, int i3) {
        zzv((i2 << 3) | i3);
    }

    public final void zzu(int i2, int i3) {
        zzv(i2 << 3);
        zzv(i3);
    }

    public final void zzv(int i2) {
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i3;
        int i4 = this.zze;
        while ((i2 & -128) != 0) {
            i3 = i4 + 1;
            this.zzc[i4] = (byte) (i2 | UserVerificationMethods.USER_VERIFY_PATTERN);
            i2 >>>= 7;
            i4 = i3;
        }
        try {
            i3 = i4 + 1;
            try {
                this.zzc[i4] = (byte) i2;
                this.zze = i3;
            } catch (IndexOutOfBoundsException e2) {
                indexOutOfBoundsException = e2;
                i4 = i3;
                throw new zzen((long) i4, (long) this.zzd, 1, indexOutOfBoundsException);
            }
        } catch (IndexOutOfBoundsException e3) {
            indexOutOfBoundsException = e3;
            throw new zzen((long) i4, (long) this.zzd, 1, indexOutOfBoundsException);
        }
    }

    public final void zzw(int i2, long j2) {
        zzv(i2 << 3);
        zzx(j2);
    }

    public final void zzx(long j2) {
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i2;
        int i3 = this.zze;
        if (!zzep.zzd || this.zzd - i3 < 10) {
            while ((j2 & -128) != 0) {
                int i4 = i3 + 1;
                try {
                    this.zzc[i3] = (byte) (((int) j2) | UserVerificationMethods.USER_VERIFY_PATTERN);
                    j2 >>>= 7;
                    i3 = i4;
                } catch (IndexOutOfBoundsException e2) {
                    e = e2;
                    i3 = i4;
                    indexOutOfBoundsException = e;
                    throw new zzen((long) i3, (long) this.zzd, 1, indexOutOfBoundsException);
                }
            }
            try {
                i2 = i3 + 1;
            } catch (IndexOutOfBoundsException e3) {
                e = e3;
                indexOutOfBoundsException = e;
                throw new zzen((long) i3, (long) this.zzd, 1, indexOutOfBoundsException);
            }
            try {
                this.zzc[i3] = (byte) ((int) j2);
            } catch (IndexOutOfBoundsException e4) {
                indexOutOfBoundsException = e4;
                i3 = i2;
                throw new zzen((long) i3, (long) this.zzd, 1, indexOutOfBoundsException);
            }
        } else {
            while ((j2 & -128) != 0) {
                zzho.zzn(this.zzc, (long) i3, (byte) (((int) j2) | UserVerificationMethods.USER_VERIFY_PATTERN));
                j2 >>>= 7;
                i3++;
            }
            i2 = i3 + 1;
            zzho.zzn(this.zzc, (long) i3, (byte) ((int) j2));
        }
        this.zze = i2;
    }
}
