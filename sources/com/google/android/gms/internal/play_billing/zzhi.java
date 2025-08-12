package com.google.android.gms.internal.play_billing;

import A.a;
import java.util.Arrays;

public final class zzhi {
    private static final zzhi zza = new zzhi(0, new int[0], new Object[0], false);
    private int zzb;
    private int[] zzc;
    private Object[] zzd;
    private int zze;
    private boolean zzf;

    private zzhi() {
        this(0, new int[8], new Object[8], true);
    }

    public static zzhi zzc() {
        return zza;
    }

    public static zzhi zze(zzhi zzhi, zzhi zzhi2) {
        int i2 = zzhi.zzb + zzhi2.zzb;
        int[] copyOf = Arrays.copyOf(zzhi.zzc, i2);
        System.arraycopy(zzhi2.zzc, 0, copyOf, zzhi.zzb, zzhi2.zzb);
        Object[] copyOf2 = Arrays.copyOf(zzhi.zzd, i2);
        System.arraycopy(zzhi2.zzd, 0, copyOf2, zzhi.zzb, zzhi2.zzb);
        return new zzhi(i2, copyOf, copyOf2, true);
    }

    public static zzhi zzf() {
        return new zzhi(0, new int[8], new Object[8], true);
    }

    private final void zzm(int i2) {
        int[] iArr = this.zzc;
        if (i2 > iArr.length) {
            int i3 = this.zzb;
            int i4 = (i3 / 2) + i3;
            if (i4 >= i2) {
                i2 = i4;
            }
            if (i2 < 8) {
                i2 = 8;
            }
            this.zzc = Arrays.copyOf(iArr, i2);
            this.zzd = Arrays.copyOf(this.zzd, i2);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof zzhi)) {
            return false;
        }
        zzhi zzhi = (zzhi) obj;
        int i2 = this.zzb;
        if (i2 == zzhi.zzb) {
            int[] iArr = this.zzc;
            int[] iArr2 = zzhi.zzc;
            int i3 = 0;
            while (true) {
                if (i3 >= i2) {
                    Object[] objArr = this.zzd;
                    Object[] objArr2 = zzhi.zzd;
                    int i4 = this.zzb;
                    int i5 = 0;
                    while (i5 < i4) {
                        if (objArr[i5].equals(objArr2[i5])) {
                            i5++;
                        }
                    }
                    return true;
                } else if (iArr[i3] != iArr2[i3]) {
                    break;
                } else {
                    i3++;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int i2 = this.zzb;
        int i3 = i2 + 527;
        int[] iArr = this.zzc;
        int i4 = 17;
        int i5 = 17;
        for (int i6 = 0; i6 < i2; i6++) {
            i5 = (i5 * 31) + iArr[i6];
        }
        int i7 = ((i3 * 31) + i5) * 31;
        Object[] objArr = this.zzd;
        int i8 = this.zzb;
        for (int i9 = 0; i9 < i8; i9++) {
            i4 = (i4 * 31) + objArr[i9].hashCode();
        }
        return i7 + i4;
    }

    public final int zza() {
        int zzC;
        int zzD;
        int zzC2;
        int i2 = this.zze;
        if (i2 != -1) {
            return i2;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < this.zzb; i4++) {
            int i5 = this.zzc[i4];
            int i6 = i5 >>> 3;
            int i7 = i5 & 7;
            if (i7 != 0) {
                if (i7 == 1) {
                    ((Long) this.zzd[i4]).getClass();
                    zzC2 = zzep.zzC(i6 << 3) + 8;
                } else if (i7 == 2) {
                    int zzC3 = zzep.zzC(i6 << 3);
                    int zzd2 = ((zzei) this.zzd[i4]).zzd();
                    i3 = zzep.zzC(zzd2) + zzd2 + zzC3 + i3;
                } else if (i7 == 3) {
                    int zzC4 = zzep.zzC(i6 << 3);
                    zzC = zzC4 + zzC4;
                    zzD = ((zzhi) this.zzd[i4]).zza();
                } else if (i7 == 5) {
                    ((Integer) this.zzd[i4]).getClass();
                    zzC2 = zzep.zzC(i6 << 3) + 4;
                } else {
                    throw new IllegalStateException(new zzfp("Protocol message tag had invalid wire type."));
                }
                i3 = zzC2 + i3;
            } else {
                int i8 = i6 << 3;
                long longValue = ((Long) this.zzd[i4]).longValue();
                zzC = zzep.zzC(i8);
                zzD = zzep.zzD(longValue);
            }
            i3 = zzD + zzC + i3;
        }
        this.zze = i3;
        return i3;
    }

    public final int zzb() {
        int i2 = this.zze;
        if (i2 != -1) {
            return i2;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < this.zzb; i4++) {
            int zzC = zzep.zzC(8);
            int zzC2 = zzep.zzC(this.zzc[i4] >>> 3) + zzep.zzC(16);
            int zzC3 = zzep.zzC(24);
            int zzd2 = ((zzei) this.zzd[i4]).zzd();
            i3 += zzC + zzC + zzC2 + a.h(zzd2, zzd2, zzC3);
        }
        this.zze = i3;
        return i3;
    }

    public final zzhi zzd(zzhi zzhi) {
        if (zzhi.equals(zza)) {
            return this;
        }
        zzg();
        int i2 = this.zzb + zzhi.zzb;
        zzm(i2);
        System.arraycopy(zzhi.zzc, 0, this.zzc, this.zzb, zzhi.zzb);
        System.arraycopy(zzhi.zzd, 0, this.zzd, this.zzb, zzhi.zzb);
        this.zzb = i2;
        return this;
    }

    public final void zzg() {
        if (!this.zzf) {
            throw new UnsupportedOperationException();
        }
    }

    public final void zzh() {
        if (this.zzf) {
            this.zzf = false;
        }
    }

    public final void zzi(StringBuilder sb, int i2) {
        for (int i3 = 0; i3 < this.zzb; i3++) {
            zzgn.zzb(sb, i2, String.valueOf(this.zzc[i3] >>> 3), this.zzd[i3]);
        }
    }

    public final void zzj(int i2, Object obj) {
        zzg();
        zzm(this.zzb + 1);
        int[] iArr = this.zzc;
        int i3 = this.zzb;
        iArr[i3] = i2;
        this.zzd[i3] = obj;
        this.zzb = i3 + 1;
    }

    public final void zzk(zzhu zzhu) {
        for (int i2 = 0; i2 < this.zzb; i2++) {
            zzhu.zzw(this.zzc[i2] >>> 3, this.zzd[i2]);
        }
    }

    public final void zzl(zzhu zzhu) {
        if (this.zzb != 0) {
            for (int i2 = 0; i2 < this.zzb; i2++) {
                int i3 = this.zzc[i2];
                Object obj = this.zzd[i2];
                int i4 = i3 & 7;
                int i5 = i3 >>> 3;
                if (i4 == 0) {
                    zzhu.zzt(i5, ((Long) obj).longValue());
                } else if (i4 == 1) {
                    zzhu.zzm(i5, ((Long) obj).longValue());
                } else if (i4 == 2) {
                    zzhu.zzd(i5, (zzei) obj);
                } else if (i4 == 3) {
                    zzhu.zzF(i5);
                    ((zzhi) obj).zzl(zzhu);
                    zzhu.zzh(i5);
                } else if (i4 == 5) {
                    zzhu.zzk(i5, ((Integer) obj).intValue());
                } else {
                    throw new RuntimeException(new zzfp("Protocol message tag had invalid wire type."));
                }
            }
        }
    }

    private zzhi(int i2, int[] iArr, Object[] objArr, boolean z2) {
        this.zze = -1;
        this.zzb = i2;
        this.zzc = iArr;
        this.zzd = objArr;
        this.zzf = z2;
    }
}
