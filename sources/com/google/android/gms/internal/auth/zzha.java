package com.google.android.gms.internal.auth;

import java.util.Arrays;

public final class zzha {
    private static final zzha zza = new zzha(0, new int[0], new Object[0], false);
    private int zzb;
    private int[] zzc;
    private Object[] zzd;
    private boolean zze;

    private zzha() {
        this(0, new int[8], new Object[8], true);
    }

    public static zzha zza() {
        return zza;
    }

    public static zzha zzc(zzha zzha, zzha zzha2) {
        int i2 = zzha.zzb + zzha2.zzb;
        int[] copyOf = Arrays.copyOf(zzha.zzc, i2);
        System.arraycopy(zzha2.zzc, 0, copyOf, zzha.zzb, zzha2.zzb);
        Object[] copyOf2 = Arrays.copyOf(zzha.zzd, i2);
        System.arraycopy(zzha2.zzd, 0, copyOf2, zzha.zzb, zzha2.zzb);
        return new zzha(i2, copyOf, copyOf2, true);
    }

    public static zzha zzd() {
        return new zzha(0, new int[8], new Object[8], true);
    }

    private final void zzi(int i2) {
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
        if (obj == null || !(obj instanceof zzha)) {
            return false;
        }
        zzha zzha = (zzha) obj;
        int i2 = this.zzb;
        if (i2 == zzha.zzb) {
            int[] iArr = this.zzc;
            int[] iArr2 = zzha.zzc;
            int i3 = 0;
            while (true) {
                if (i3 >= i2) {
                    Object[] objArr = this.zzd;
                    Object[] objArr2 = zzha.zzd;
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
        int i7 = (i3 * 31) + i5;
        Object[] objArr = this.zzd;
        int i8 = this.zzb;
        for (int i9 = 0; i9 < i8; i9++) {
            i4 = (i4 * 31) + objArr[i9].hashCode();
        }
        return (i7 * 31) + i4;
    }

    public final zzha zzb(zzha zzha) {
        if (zzha.equals(zza)) {
            return this;
        }
        zze();
        int i2 = this.zzb + zzha.zzb;
        zzi(i2);
        System.arraycopy(zzha.zzc, 0, this.zzc, this.zzb, zzha.zzb);
        System.arraycopy(zzha.zzd, 0, this.zzd, this.zzb, zzha.zzb);
        this.zzb = i2;
        return this;
    }

    public final void zze() {
        if (!this.zze) {
            throw new UnsupportedOperationException();
        }
    }

    public final void zzf() {
        if (this.zze) {
            this.zze = false;
        }
    }

    public final void zzg(StringBuilder sb, int i2) {
        for (int i3 = 0; i3 < this.zzb; i3++) {
            zzfz.zzb(sb, i2, String.valueOf(this.zzc[i3] >>> 3), this.zzd[i3]);
        }
    }

    public final void zzh(int i2, Object obj) {
        zze();
        zzi(this.zzb + 1);
        int[] iArr = this.zzc;
        int i3 = this.zzb;
        iArr[i3] = i2;
        this.zzd[i3] = obj;
        this.zzb = i3 + 1;
    }

    private zzha(int i2, int[] iArr, Object[] objArr, boolean z2) {
        this.zzb = i2;
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = z2;
    }
}
