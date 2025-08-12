package com.google.android.gms.internal.play_billing;

import A.a;
import java.util.List;

final class zzgx {
    public static final /* synthetic */ int zza = 0;
    private static final zzhh zzb = new zzhj();

    static {
        int i2 = zzgs.zza;
    }

    public static void zzA(int i2, List list, zzhu zzhu, boolean z2) {
        if (list != null && !list.isEmpty()) {
            zzhu.zzC(i2, list, z2);
        }
    }

    public static void zzB(int i2, List list, zzhu zzhu, boolean z2) {
        if (list != null && !list.isEmpty()) {
            zzhu.zzE(i2, list, z2);
        }
    }

    public static void zzC(int i2, List list, zzhu zzhu, boolean z2) {
        if (list != null && !list.isEmpty()) {
            zzhu.zzJ(i2, list, z2);
        }
    }

    public static void zzD(int i2, List list, zzhu zzhu, boolean z2) {
        if (list != null && !list.isEmpty()) {
            zzhu.zzL(i2, list, z2);
        }
    }

    public static boolean zzE(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        if (obj != null) {
            return obj.equals(obj2);
        }
        return false;
    }

    public static int zza(List list) {
        int i2;
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzfj) {
            zzfj zzfj = (zzfj) list;
            i2 = 0;
            while (i3 < size) {
                i2 += zzep.zzD((long) zzfj.zze(i3));
                i3++;
            }
        } else {
            int i4 = 0;
            while (i3 < size) {
                i4 = i2 + zzep.zzD((long) ((Integer) list.get(i3)).intValue());
                i3++;
            }
        }
        return i2;
    }

    public static int zzb(int i2, List list, boolean z2) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzep.zzC(i2 << 3) + 4) * size;
    }

    public static int zzc(List list) {
        return list.size() * 4;
    }

    public static int zzd(int i2, List list, boolean z2) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzep.zzC(i2 << 3) + 8) * size;
    }

    public static int zze(List list) {
        return list.size() * 8;
    }

    public static int zzf(List list) {
        int i2;
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzfj) {
            zzfj zzfj = (zzfj) list;
            i2 = 0;
            while (i3 < size) {
                i2 += zzep.zzD((long) zzfj.zze(i3));
                i3++;
            }
        } else {
            int i4 = 0;
            while (i3 < size) {
                i4 = i2 + zzep.zzD((long) ((Integer) list.get(i3)).intValue());
                i3++;
            }
        }
        return i2;
    }

    public static int zzg(List list) {
        int i2;
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzga) {
            zzga zzga = (zzga) list;
            i2 = 0;
            while (i3 < size) {
                i2 += zzep.zzD(zzga.zze(i3));
                i3++;
            }
        } else {
            int i4 = 0;
            while (i3 < size) {
                i4 = i2 + zzep.zzD(((Long) list.get(i3)).longValue());
                i3++;
            }
        }
        return i2;
    }

    public static int zzh(int i2, Object obj, zzgv zzgv) {
        int i3 = i2 << 3;
        if (obj instanceof zzfw) {
            int zzC = zzep.zzC(i3);
            int zza2 = ((zzfw) obj).zza();
            return a.h(zza2, zza2, zzC);
        }
        return zzep.zzA((zzgl) obj, zzgv) + zzep.zzC(i3);
    }

    public static int zzi(List list) {
        int i2;
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzfj) {
            zzfj zzfj = (zzfj) list;
            i2 = 0;
            while (i3 < size) {
                int zze = zzfj.zze(i3);
                i2 += zzep.zzC((zze >> 31) ^ (zze + zze));
                i3++;
            }
        } else {
            int i4 = 0;
            while (i3 < size) {
                int intValue = ((Integer) list.get(i3)).intValue();
                i4 = i2 + zzep.zzC((intValue >> 31) ^ (intValue + intValue));
                i3++;
            }
        }
        return i2;
    }

    public static int zzj(List list) {
        int i2;
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzga) {
            zzga zzga = (zzga) list;
            i2 = 0;
            while (i3 < size) {
                long zze = zzga.zze(i3);
                i2 += zzep.zzD((zze >> 63) ^ (zze + zze));
                i3++;
            }
        } else {
            int i4 = 0;
            while (i3 < size) {
                long longValue = ((Long) list.get(i3)).longValue();
                i4 = i2 + zzep.zzD((longValue >> 63) ^ (longValue + longValue));
                i3++;
            }
        }
        return i2;
    }

    public static int zzk(List list) {
        int i2;
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzfj) {
            zzfj zzfj = (zzfj) list;
            i2 = 0;
            while (i3 < size) {
                i2 += zzep.zzC(zzfj.zze(i3));
                i3++;
            }
        } else {
            int i4 = 0;
            while (i3 < size) {
                i4 = i2 + zzep.zzC(((Integer) list.get(i3)).intValue());
                i3++;
            }
        }
        return i2;
    }

    public static int zzl(List list) {
        int i2;
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzga) {
            zzga zzga = (zzga) list;
            i2 = 0;
            while (i3 < size) {
                i2 += zzep.zzD(zzga.zze(i3));
                i3++;
            }
        } else {
            int i4 = 0;
            while (i3 < size) {
                i4 = i2 + zzep.zzD(((Long) list.get(i3)).longValue());
                i3++;
            }
        }
        return i2;
    }

    public static zzhh zzm() {
        return zzb;
    }

    public static Object zzn(Object obj, int i2, int i3, Object obj2, zzhh zzhh) {
        if (obj2 == null) {
            obj2 = zzhh.zza(obj);
        }
        ((zzhi) obj2).zzj(i2 << 3, Long.valueOf((long) i3));
        return obj2;
    }

    public static void zzo(zzev zzev, Object obj, Object obj2) {
        if (!((zzff) obj2).zzb.zza.isEmpty()) {
            zzff zzff = (zzff) obj;
            throw null;
        }
    }

    public static void zzp(zzhh zzhh, Object obj, Object obj2) {
        zzfi zzfi = (zzfi) obj;
        zzhi zzhi = zzfi.zzc;
        zzhi zzhi2 = ((zzfi) obj2).zzc;
        if (!zzhi.zzc().equals(zzhi2)) {
            if (zzhi.zzc().equals(zzhi)) {
                zzhi = zzhi.zze(zzhi, zzhi2);
            } else {
                zzhi.zzd(zzhi2);
            }
        }
        zzfi.zzc = zzhi;
    }

    public static void zzq(int i2, List list, zzhu zzhu, boolean z2) {
        if (list != null && !list.isEmpty()) {
            zzhu.zzc(i2, list, z2);
        }
    }

    public static void zzr(int i2, List list, zzhu zzhu, boolean z2) {
        if (list != null && !list.isEmpty()) {
            zzhu.zzg(i2, list, z2);
        }
    }

    public static void zzs(int i2, List list, zzhu zzhu, boolean z2) {
        if (list != null && !list.isEmpty()) {
            zzhu.zzj(i2, list, z2);
        }
    }

    public static void zzt(int i2, List list, zzhu zzhu, boolean z2) {
        if (list != null && !list.isEmpty()) {
            zzhu.zzl(i2, list, z2);
        }
    }

    public static void zzu(int i2, List list, zzhu zzhu, boolean z2) {
        if (list != null && !list.isEmpty()) {
            zzhu.zzn(i2, list, z2);
        }
    }

    public static void zzv(int i2, List list, zzhu zzhu, boolean z2) {
        if (list != null && !list.isEmpty()) {
            zzhu.zzp(i2, list, z2);
        }
    }

    public static void zzw(int i2, List list, zzhu zzhu, boolean z2) {
        if (list != null && !list.isEmpty()) {
            zzhu.zzs(i2, list, z2);
        }
    }

    public static void zzx(int i2, List list, zzhu zzhu, boolean z2) {
        if (list != null && !list.isEmpty()) {
            zzhu.zzu(i2, list, z2);
        }
    }

    public static void zzy(int i2, List list, zzhu zzhu, boolean z2) {
        if (list != null && !list.isEmpty()) {
            zzhu.zzy(i2, list, z2);
        }
    }

    public static void zzz(int i2, List list, zzhu zzhu, boolean z2) {
        if (list != null && !list.isEmpty()) {
            zzhu.zzA(i2, list, z2);
        }
    }
}
