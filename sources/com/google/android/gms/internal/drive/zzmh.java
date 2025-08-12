package com.google.android.gms.internal.drive;

import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

final class zzmh {
    private static final Class<?> zzuz = zzep();
    private static final zzmx<?, ?> zzva = zzf(false);
    private static final zzmx<?, ?> zzvb = zzf(true);
    private static final zzmx<?, ?> zzvc = new zzmz();

    public static int zza(List<Long> list) {
        int i2;
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzle) {
            zzle zzle = (zzle) list;
            i2 = 0;
            while (i3 < size) {
                i2 += zzjr.zzo(zzle.getLong(i3));
                i3++;
            }
        } else {
            int i4 = 0;
            while (i3 < size) {
                i4 = i2 + zzjr.zzo(list.get(i3).longValue());
                i3++;
            }
        }
        return i2;
    }

    public static int zzb(List<Long> list) {
        int i2;
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzle) {
            zzle zzle = (zzle) list;
            i2 = 0;
            while (i3 < size) {
                i2 += zzjr.zzp(zzle.getLong(i3));
                i3++;
            }
        } else {
            int i4 = 0;
            while (i3 < size) {
                i4 = i2 + zzjr.zzp(list.get(i3).longValue());
                i3++;
            }
        }
        return i2;
    }

    public static int zzc(int i2, Object obj, zzmf zzmf) {
        return obj instanceof zzkx ? zzjr.zza(i2, (zzkx) obj) : zzjr.zzb(i2, (zzlq) obj, zzmf);
    }

    public static int zzd(int i2, List<zzjc> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int zzab = zzjr.zzab(i2) * size;
        for (int i3 = 0; i3 < list.size(); i3++) {
            zzab += zzjr.zzb(list.get(i3));
        }
        return zzab;
    }

    public static int zze(List<Integer> list) {
        int i2;
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzkl) {
            zzkl zzkl = (zzkl) list;
            i2 = 0;
            while (i3 < size) {
                i2 += zzjr.zzac(zzkl.getInt(i3));
                i3++;
            }
        } else {
            int i4 = 0;
            while (i3 < size) {
                i4 = i2 + zzjr.zzac(list.get(i3).intValue());
                i3++;
            }
        }
        return i2;
    }

    public static zzmx<?, ?> zzem() {
        return zzva;
    }

    public static zzmx<?, ?> zzen() {
        return zzvb;
    }

    public static zzmx<?, ?> zzeo() {
        return zzvc;
    }

    private static Class<?> zzep() {
        try {
            return Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Class<?> zzeq() {
        try {
            return Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    public static int zzf(List<Integer> list) {
        int i2;
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzkl) {
            zzkl zzkl = (zzkl) list;
            i2 = 0;
            while (i3 < size) {
                i2 += zzjr.zzad(zzkl.getInt(i3));
                i3++;
            }
        } else {
            int i4 = 0;
            while (i3 < size) {
                i4 = i2 + zzjr.zzad(list.get(i3).intValue());
                i3++;
            }
        }
        return i2;
    }

    public static int zzg(List<Integer> list) {
        int i2;
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzkl) {
            zzkl zzkl = (zzkl) list;
            i2 = 0;
            while (i3 < size) {
                i2 += zzjr.zzae(zzkl.getInt(i3));
                i3++;
            }
        } else {
            int i4 = 0;
            while (i3 < size) {
                i4 = i2 + zzjr.zzae(list.get(i3).intValue());
                i3++;
            }
        }
        return i2;
    }

    public static int zzh(List<?> list) {
        return list.size() << 2;
    }

    public static int zzi(List<?> list) {
        return list.size() << 3;
    }

    public static int zzj(List<?> list) {
        return list.size();
    }

    public static void zzk(int i2, List<Integer> list, zzns zzns, boolean z2) {
        if (list != null && !list.isEmpty()) {
            zzns.zzb(i2, list, z2);
        }
    }

    public static void zzl(int i2, List<Integer> list, zzns zzns, boolean z2) {
        if (list != null && !list.isEmpty()) {
            zzns.zzk(i2, list, z2);
        }
    }

    public static void zzm(int i2, List<Integer> list, zzns zzns, boolean z2) {
        if (list != null && !list.isEmpty()) {
            zzns.zzh(i2, list, z2);
        }
    }

    public static void zzn(int i2, List<Boolean> list, zzns zzns, boolean z2) {
        if (list != null && !list.isEmpty()) {
            zzns.zzi(i2, list, z2);
        }
    }

    public static int zzo(int i2, List<Long> list, boolean z2) {
        if (list.size() == 0) {
            return 0;
        }
        return (zzjr.zzab(i2) * list.size()) + zza(list);
    }

    public static int zzp(int i2, List<Long> list, boolean z2) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzjr.zzab(i2) * size) + zzb(list);
    }

    public static int zzq(int i2, List<Long> list, boolean z2) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzjr.zzab(i2) * size) + zzc(list);
    }

    public static int zzr(int i2, List<Integer> list, boolean z2) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzjr.zzab(i2) * size) + zzd(list);
    }

    public static int zzs(int i2, List<Integer> list, boolean z2) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzjr.zzab(i2) * size) + zze(list);
    }

    public static int zzt(int i2, List<Integer> list, boolean z2) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzjr.zzab(i2) * size) + zzf(list);
    }

    public static int zzu(int i2, List<Integer> list, boolean z2) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (zzjr.zzab(i2) * size) + zzg(list);
    }

    public static int zzv(int i2, List<?> list, boolean z2) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzjr.zzj(i2, 0) * size;
    }

    public static int zzw(int i2, List<?> list, boolean z2) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzjr.zzg(i2, 0) * size;
    }

    public static int zzx(int i2, List<?> list, boolean z2) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzjr.zzc(i2, true) * size;
    }

    private static <UT, UB> UB zza(int i2, int i3, UB ub, zzmx<UT, UB> zzmx) {
        if (ub == null) {
            ub = zzmx.zzez();
        }
        zzmx.zza(ub, i2, (long) i3);
        return ub;
    }

    public static void zzb(int i2, List<zzjc> list, zzns zzns) {
        if (list != null && !list.isEmpty()) {
            zzns.zzb(i2, list);
        }
    }

    public static int zzc(int i2, List<?> list) {
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        int zzab = zzjr.zzab(i2) * size;
        if (list instanceof zzkz) {
            zzkz zzkz = (zzkz) list;
            while (i3 < size) {
                Object zzao = zzkz.zzao(i3);
                zzab = (zzao instanceof zzjc ? zzjr.zzb((zzjc) zzao) : zzjr.zzm((String) zzao)) + zzab;
                i3++;
            }
        } else {
            while (i3 < size) {
                Object obj = list.get(i3);
                zzab = (obj instanceof zzjc ? zzjr.zzb((zzjc) obj) : zzjr.zzm((String) obj)) + zzab;
                i3++;
            }
        }
        return zzab;
    }

    public static int zzd(int i2, List<zzlq> list, zzmf zzmf) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            i3 += zzjr.zzc(i2, list.get(i4), zzmf);
        }
        return i3;
    }

    public static void zze(int i2, List<Long> list, zzns zzns, boolean z2) {
        if (list != null && !list.isEmpty()) {
            zzns.zzn(i2, list, z2);
        }
    }

    private static zzmx<?, ?> zzf(boolean z2) {
        try {
            Class<?> zzeq = zzeq();
            if (zzeq == null) {
                return null;
            }
            return (zzmx) zzeq.getConstructor(new Class[]{Boolean.TYPE}).newInstance(new Object[]{Boolean.valueOf(z2)});
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void zzg(int i2, List<Long> list, zzns zzns, boolean z2) {
        if (list != null && !list.isEmpty()) {
            zzns.zzl(i2, list, z2);
        }
    }

    public static void zzh(int i2, List<Integer> list, zzns zzns, boolean z2) {
        if (list != null && !list.isEmpty()) {
            zzns.zza(i2, list, z2);
        }
    }

    public static void zzi(int i2, List<Integer> list, zzns zzns, boolean z2) {
        if (list != null && !list.isEmpty()) {
            zzns.zzj(i2, list, z2);
        }
    }

    public static void zzj(int i2, List<Integer> list, zzns zzns, boolean z2) {
        if (list != null && !list.isEmpty()) {
            zzns.zzm(i2, list, z2);
        }
    }

    public static <UT, UB> UB zza(int i2, List<Integer> list, zzko zzko, UB ub, zzmx<UT, UB> zzmx) {
        if (zzko == null) {
            return ub;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i3 = 0;
            for (int i4 = 0; i4 < size; i4++) {
                Integer num = list.get(i4);
                int intValue = num.intValue();
                if (zzko.zzan(intValue)) {
                    if (i4 != i3) {
                        list.set(i3, num);
                    }
                    i3++;
                } else {
                    ub = zza(i2, intValue, ub, zzmx);
                }
            }
            if (i3 != size) {
                list.subList(i3, size).clear();
            }
        } else {
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                int intValue2 = it.next().intValue();
                if (!zzko.zzan(intValue2)) {
                    ub = zza(i2, intValue2, ub, zzmx);
                    it.remove();
                }
            }
        }
        return ub;
    }

    public static void zzb(int i2, List<?> list, zzns zzns, zzmf zzmf) {
        if (list != null && !list.isEmpty()) {
            zzns.zzb(i2, list, zzmf);
        }
    }

    public static int zzc(int i2, List<?> list, zzmf zzmf) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int zzab = zzjr.zzab(i2) * size;
        for (int i3 = 0; i3 < size; i3++) {
            Object obj = list.get(i3);
            zzab = (obj instanceof zzkx ? zzjr.zza((zzkx) obj) : zzjr.zza((zzlq) obj, zzmf)) + zzab;
        }
        return zzab;
    }

    public static int zzd(List<Integer> list) {
        int i2;
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzkl) {
            zzkl zzkl = (zzkl) list;
            i2 = 0;
            while (i3 < size) {
                i2 += zzjr.zzah(zzkl.getInt(i3));
                i3++;
            }
        } else {
            int i4 = 0;
            while (i3 < size) {
                i4 = i2 + zzjr.zzah(list.get(i3).intValue());
                i3++;
            }
        }
        return i2;
    }

    public static void zzf(int i2, List<Long> list, zzns zzns, boolean z2) {
        if (list != null && !list.isEmpty()) {
            zzns.zze(i2, list, z2);
        }
    }

    public static void zzg(Class<?> cls) {
        Class<?> cls2;
        if (!zzkk.class.isAssignableFrom(cls) && (cls2 = zzuz) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    public static void zza(int i2, List<String> list, zzns zzns) {
        if (list != null && !list.isEmpty()) {
            zzns.zza(i2, list);
        }
    }

    public static void zzb(int i2, List<Float> list, zzns zzns, boolean z2) {
        if (list != null && !list.isEmpty()) {
            zzns.zzf(i2, list, z2);
        }
    }

    public static int zzc(List<Long> list) {
        int i2;
        int size = list.size();
        int i3 = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzle) {
            zzle zzle = (zzle) list;
            i2 = 0;
            while (i3 < size) {
                i2 += zzjr.zzq(zzle.getLong(i3));
                i3++;
            }
        } else {
            int i4 = 0;
            while (i3 < size) {
                i4 = i2 + zzjr.zzq(list.get(i3).longValue());
                i3++;
            }
        }
        return i2;
    }

    public static void zzd(int i2, List<Long> list, zzns zzns, boolean z2) {
        if (list != null && !list.isEmpty()) {
            zzns.zzd(i2, list, z2);
        }
    }

    public static void zza(int i2, List<?> list, zzns zzns, zzmf zzmf) {
        if (list != null && !list.isEmpty()) {
            zzns.zza(i2, list, zzmf);
        }
    }

    public static void zzc(int i2, List<Long> list, zzns zzns, boolean z2) {
        if (list != null && !list.isEmpty()) {
            zzns.zzc(i2, list, z2);
        }
    }

    public static boolean zzd(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static void zza(int i2, List<Double> list, zzns zzns, boolean z2) {
        if (list != null && !list.isEmpty()) {
            zzns.zzg(i2, list, z2);
        }
    }

    public static <T, FT extends zzkd<FT>> void zza(zzjy<FT> zzjy, T t2, T t3) {
        zzkb<FT> zzb = zzjy.zzb(t3);
        if (!zzb.zzos.isEmpty()) {
            zzjy.zzc(t2).zza(zzb);
        }
    }

    public static <T> void zza(zzll zzll, T t2, T t3, long j2) {
        zznd.zza((Object) t2, j2, zzll.zzb(zznd.zzo(t2, j2), zznd.zzo(t3, j2)));
    }

    public static <T, UT, UB> void zza(zzmx<UT, UB> zzmx, T t2, T t3) {
        zzmx.zze(t2, zzmx.zzg(zzmx.zzr(t2), zzmx.zzr(t3)));
    }
}
