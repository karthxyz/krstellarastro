package com.google.android.gms.internal.drive;

import com.google.android.gms.internal.drive.zzkk;
import java.util.Arrays;

public final class zzmy {
    private static final zzmy zzvr = new zzmy(0, new int[0], new Object[0], false);
    private int count;
    private boolean zznh;
    private int zzrr;
    private Object[] zzue;
    private int[] zzvs;

    private zzmy() {
        this(0, new int[8], new Object[8], true);
    }

    public static zzmy zza(zzmy zzmy, zzmy zzmy2) {
        int i2 = zzmy.count + zzmy2.count;
        int[] copyOf = Arrays.copyOf(zzmy.zzvs, i2);
        System.arraycopy(zzmy2.zzvs, 0, copyOf, zzmy.count, zzmy2.count);
        Object[] copyOf2 = Arrays.copyOf(zzmy.zzue, i2);
        System.arraycopy(zzmy2.zzue, 0, copyOf2, zzmy.count, zzmy2.count);
        return new zzmy(i2, copyOf, copyOf2, true);
    }

    public static zzmy zzfa() {
        return zzvr;
    }

    public static zzmy zzfb() {
        return new zzmy();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof zzmy)) {
            return false;
        }
        zzmy zzmy = (zzmy) obj;
        int i2 = this.count;
        if (i2 == zzmy.count) {
            int[] iArr = this.zzvs;
            int[] iArr2 = zzmy.zzvs;
            int i3 = 0;
            while (true) {
                if (i3 >= i2) {
                    Object[] objArr = this.zzue;
                    Object[] objArr2 = zzmy.zzue;
                    int i4 = this.count;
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
        int i2 = this.count;
        int i3 = (i2 + 527) * 31;
        int[] iArr = this.zzvs;
        int i4 = 17;
        int i5 = 17;
        for (int i6 = 0; i6 < i2; i6++) {
            i5 = (i5 * 31) + iArr[i6];
        }
        int i7 = (i3 + i5) * 31;
        Object[] objArr = this.zzue;
        int i8 = this.count;
        for (int i9 = 0; i9 < i8; i9++) {
            i4 = (i4 * 31) + objArr[i9].hashCode();
        }
        return i7 + i4;
    }

    public final void zzb(int i2, Object obj) {
        if (this.zznh) {
            int i3 = this.count;
            int[] iArr = this.zzvs;
            if (i3 == iArr.length) {
                int i4 = i3 + (i3 < 4 ? 8 : i3 >> 1);
                this.zzvs = Arrays.copyOf(iArr, i4);
                this.zzue = Arrays.copyOf(this.zzue, i4);
            }
            int[] iArr2 = this.zzvs;
            int i5 = this.count;
            iArr2[i5] = i2;
            this.zzue[i5] = obj;
            this.count = i5 + 1;
            return;
        }
        throw new UnsupportedOperationException();
    }

    public final void zzbp() {
        this.zznh = false;
    }

    public final int zzcx() {
        int zze;
        int i2 = this.zzrr;
        if (i2 != -1) {
            return i2;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < this.count; i4++) {
            int i5 = this.zzvs[i4];
            int i6 = i5 >>> 3;
            int i7 = i5 & 7;
            if (i7 == 0) {
                zze = zzjr.zze(i6, ((Long) this.zzue[i4]).longValue());
            } else if (i7 == 1) {
                zze = zzjr.zzg(i6, ((Long) this.zzue[i4]).longValue());
            } else if (i7 == 2) {
                zze = zzjr.zzc(i6, (zzjc) this.zzue[i4]);
            } else if (i7 == 3) {
                i3 = ((zzmy) this.zzue[i4]).zzcx() + (zzjr.zzab(i6) << 1) + i3;
            } else if (i7 == 5) {
                zze = zzjr.zzj(i6, ((Integer) this.zzue[i4]).intValue());
            } else {
                throw new IllegalStateException(zzkq.zzdl());
            }
            i3 = zze + i3;
        }
        this.zzrr = i3;
        return i3;
    }

    public final int zzfc() {
        int i2 = this.zzrr;
        if (i2 != -1) {
            return i2;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < this.count; i4++) {
            i3 += zzjr.zzd(this.zzvs[i4] >>> 3, (zzjc) this.zzue[i4]);
        }
        this.zzrr = i3;
        return i3;
    }

    private zzmy(int i2, int[] iArr, Object[] objArr, boolean z2) {
        this.zzrr = -1;
        this.count = i2;
        this.zzvs = iArr;
        this.zzue = objArr;
        this.zznh = z2;
    }

    private static void zzb(int i2, Object obj, zzns zzns) {
        int i3 = i2 >>> 3;
        int i4 = i2 & 7;
        if (i4 == 0) {
            zzns.zzi(i3, ((Long) obj).longValue());
        } else if (i4 == 1) {
            zzns.zzc(i3, ((Long) obj).longValue());
        } else if (i4 == 2) {
            zzns.zza(i3, (zzjc) obj);
        } else if (i4 != 3) {
            if (i4 == 5) {
                zzns.zzf(i3, ((Integer) obj).intValue());
                return;
            }
            throw new RuntimeException(zzkq.zzdl());
        } else if (zzns.zzcd() == zzkk.zze.zzsi) {
            zzns.zzak(i3);
            ((zzmy) obj).zzb(zzns);
            zzns.zzal(i3);
        } else {
            zzns.zzal(i3);
            ((zzmy) obj).zzb(zzns);
            zzns.zzak(i3);
        }
    }

    public final void zza(zzns zzns) {
        if (zzns.zzcd() == zzkk.zze.zzsj) {
            for (int i2 = this.count - 1; i2 >= 0; i2--) {
                zzns.zza(this.zzvs[i2] >>> 3, this.zzue[i2]);
            }
            return;
        }
        for (int i3 = 0; i3 < this.count; i3++) {
            zzns.zza(this.zzvs[i3] >>> 3, this.zzue[i3]);
        }
    }

    public final void zza(StringBuilder sb, int i2) {
        for (int i3 = 0; i3 < this.count; i3++) {
            zzlt.zza(sb, i2, String.valueOf(this.zzvs[i3] >>> 3), this.zzue[i3]);
        }
    }

    public final void zzb(zzns zzns) {
        if (this.count != 0) {
            if (zzns.zzcd() == zzkk.zze.zzsi) {
                for (int i2 = 0; i2 < this.count; i2++) {
                    zzb(this.zzvs[i2], this.zzue[i2], zzns);
                }
                return;
            }
            for (int i3 = this.count - 1; i3 >= 0; i3--) {
                zzb(this.zzvs[i3], this.zzue[i3], zzns);
            }
        }
    }
}
