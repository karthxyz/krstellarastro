package com.google.android.gms.internal.drive;

import com.google.android.gms.internal.drive.zzkk;
import java.util.List;
import java.util.Map;

final class zzjt implements zzns {
    private final zzjr zznx;

    private zzjt(zzjr zzjr) {
        zzjr zzjr2 = (zzjr) zzkm.zza(zzjr, "output");
        this.zznx = zzjr2;
        zzjr2.zzoh = this;
    }

    public static zzjt zza(zzjr zzjr) {
        zzjt zzjt = zzjr.zzoh;
        return zzjt != null ? zzjt : new zzjt(zzjr);
    }

    public final void zzak(int i2) {
        this.zznx.zzb(i2, 3);
    }

    public final void zzal(int i2) {
        this.zznx.zzb(i2, 4);
    }

    public final void zzb(int i2, long j2) {
        this.zznx.zzb(i2, j2);
    }

    public final void zzc(int i2, int i3) {
        this.zznx.zzc(i2, i3);
    }

    public final int zzcd() {
        return zzkk.zze.zzsi;
    }

    public final void zzd(int i2, int i3) {
        this.zznx.zzd(i2, i3);
    }

    public final void zze(int i2, int i3) {
        this.zznx.zze(i2, i3);
    }

    public final void zzf(int i2, int i3) {
        this.zznx.zzf(i2, i3);
    }

    public final void zzg(int i2, List<Double> list, boolean z2) {
        int i3 = 0;
        if (z2) {
            this.zznx.zzb(i2, 2);
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                i4 += zzjr.zzb(list.get(i5).doubleValue());
            }
            this.zznx.zzy(i4);
            while (i3 < list.size()) {
                this.zznx.zza(list.get(i3).doubleValue());
                i3++;
            }
            return;
        }
        while (i3 < list.size()) {
            this.zznx.zza(i2, list.get(i3).doubleValue());
            i3++;
        }
    }

    public final void zzh(int i2, List<Integer> list, boolean z2) {
        int i3 = 0;
        if (z2) {
            this.zznx.zzb(i2, 2);
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                i4 += zzjr.zzah(list.get(i5).intValue());
            }
            this.zznx.zzy(i4);
            while (i3 < list.size()) {
                this.zznx.zzx(list.get(i3).intValue());
                i3++;
            }
            return;
        }
        while (i3 < list.size()) {
            this.zznx.zzc(i2, list.get(i3).intValue());
            i3++;
        }
    }

    public final void zzi(int i2, long j2) {
        this.zznx.zza(i2, j2);
    }

    public final void zzj(int i2, long j2) {
        this.zznx.zzc(i2, j2);
    }

    public final void zzk(int i2, List<Integer> list, boolean z2) {
        int i3 = 0;
        if (z2) {
            this.zznx.zzb(i2, 2);
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                i4 += zzjr.zzag(list.get(i5).intValue());
            }
            this.zznx.zzy(i4);
            while (i3 < list.size()) {
                this.zznx.zzaa(list.get(i3).intValue());
                i3++;
            }
            return;
        }
        while (i3 < list.size()) {
            this.zznx.zzf(i2, list.get(i3).intValue());
            i3++;
        }
    }

    public final void zzl(int i2, List<Long> list, boolean z2) {
        int i3 = 0;
        if (z2) {
            this.zznx.zzb(i2, 2);
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                i4 += zzjr.zzs(list.get(i5).longValue());
            }
            this.zznx.zzy(i4);
            while (i3 < list.size()) {
                this.zznx.zzn(list.get(i3).longValue());
                i3++;
            }
            return;
        }
        while (i3 < list.size()) {
            this.zznx.zzc(i2, list.get(i3).longValue());
            i3++;
        }
    }

    public final void zzm(int i2, int i3) {
        this.zznx.zzf(i2, i3);
    }

    public final void zzn(int i2, int i3) {
        this.zznx.zzc(i2, i3);
    }

    public final void zza(int i2, double d2) {
        this.zznx.zza(i2, d2);
    }

    public final void zzb(int i2, Object obj, zzmf zzmf) {
        zzjr zzjr = this.zznx;
        zzjr.zzb(i2, 3);
        zzmf.zza((zzlq) obj, zzjr.zzoh);
        zzjr.zzb(i2, 4);
    }

    public final void zzc(int i2, long j2) {
        this.zznx.zzc(i2, j2);
    }

    public final void zzd(int i2, List<Long> list, boolean z2) {
        int i3 = 0;
        if (z2) {
            this.zznx.zzb(i2, 2);
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                i4 += zzjr.zzp(list.get(i5).longValue());
            }
            this.zznx.zzy(i4);
            while (i3 < list.size()) {
                this.zznx.zzl(list.get(i3).longValue());
                i3++;
            }
            return;
        }
        while (i3 < list.size()) {
            this.zznx.zza(i2, list.get(i3).longValue());
            i3++;
        }
    }

    public final void zze(int i2, List<Long> list, boolean z2) {
        int i3 = 0;
        if (z2) {
            this.zznx.zzb(i2, 2);
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                i4 += zzjr.zzr(list.get(i5).longValue());
            }
            this.zznx.zzy(i4);
            while (i3 < list.size()) {
                this.zznx.zzn(list.get(i3).longValue());
                i3++;
            }
            return;
        }
        while (i3 < list.size()) {
            this.zznx.zzc(i2, list.get(i3).longValue());
            i3++;
        }
    }

    public final void zzf(int i2, List<Float> list, boolean z2) {
        int i3 = 0;
        if (z2) {
            this.zznx.zzb(i2, 2);
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                i4 += zzjr.zzb(list.get(i5).floatValue());
            }
            this.zznx.zzy(i4);
            while (i3 < list.size()) {
                this.zznx.zza(list.get(i3).floatValue());
                i3++;
            }
            return;
        }
        while (i3 < list.size()) {
            this.zznx.zza(i2, list.get(i3).floatValue());
            i3++;
        }
    }

    public final void zzi(int i2, List<Boolean> list, boolean z2) {
        int i3 = 0;
        if (z2) {
            this.zznx.zzb(i2, 2);
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                i4 += zzjr.zzd(list.get(i5).booleanValue());
            }
            this.zznx.zzy(i4);
            while (i3 < list.size()) {
                this.zznx.zzc(list.get(i3).booleanValue());
                i3++;
            }
            return;
        }
        while (i3 < list.size()) {
            this.zznx.zzb(i2, list.get(i3).booleanValue());
            i3++;
        }
    }

    public final void zzj(int i2, List<Integer> list, boolean z2) {
        int i3 = 0;
        if (z2) {
            this.zznx.zzb(i2, 2);
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                i4 += zzjr.zzad(list.get(i5).intValue());
            }
            this.zznx.zzy(i4);
            while (i3 < list.size()) {
                this.zznx.zzy(list.get(i3).intValue());
                i3++;
            }
            return;
        }
        while (i3 < list.size()) {
            this.zznx.zzd(i2, list.get(i3).intValue());
            i3++;
        }
    }

    public final void zzm(int i2, List<Integer> list, boolean z2) {
        int i3 = 0;
        if (z2) {
            this.zznx.zzb(i2, 2);
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                i4 += zzjr.zzae(list.get(i5).intValue());
            }
            this.zznx.zzy(i4);
            while (i3 < list.size()) {
                this.zznx.zzz(list.get(i3).intValue());
                i3++;
            }
            return;
        }
        while (i3 < list.size()) {
            this.zznx.zze(i2, list.get(i3).intValue());
            i3++;
        }
    }

    public final void zzn(int i2, List<Long> list, boolean z2) {
        int i3 = 0;
        if (z2) {
            this.zznx.zzb(i2, 2);
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                i4 += zzjr.zzq(list.get(i5).longValue());
            }
            this.zznx.zzy(i4);
            while (i3 < list.size()) {
                this.zznx.zzm(list.get(i3).longValue());
                i3++;
            }
            return;
        }
        while (i3 < list.size()) {
            this.zznx.zzb(i2, list.get(i3).longValue());
            i3++;
        }
    }

    public final void zza(int i2, float f2) {
        this.zznx.zza(i2, f2);
    }

    public final void zzb(int i2, List<zzjc> list) {
        for (int i3 = 0; i3 < list.size(); i3++) {
            this.zznx.zza(i2, list.get(i3));
        }
    }

    public final void zzc(int i2, List<Long> list, boolean z2) {
        int i3 = 0;
        if (z2) {
            this.zznx.zzb(i2, 2);
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                i4 += zzjr.zzo(list.get(i5).longValue());
            }
            this.zznx.zzy(i4);
            while (i3 < list.size()) {
                this.zznx.zzl(list.get(i3).longValue());
                i3++;
            }
            return;
        }
        while (i3 < list.size()) {
            this.zznx.zza(i2, list.get(i3).longValue());
            i3++;
        }
    }

    public final void zza(int i2, long j2) {
        this.zznx.zza(i2, j2);
    }

    public final void zzb(int i2, List<?> list, zzmf zzmf) {
        for (int i3 = 0; i3 < list.size(); i3++) {
            zzb(i2, (Object) list.get(i3), zzmf);
        }
    }

    public final void zza(int i2, zzjc zzjc) {
        this.zznx.zza(i2, zzjc);
    }

    public final void zzb(int i2, List<Integer> list, boolean z2) {
        int i3 = 0;
        if (z2) {
            this.zznx.zzb(i2, 2);
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                i4 += zzjr.zzaf(list.get(i5).intValue());
            }
            this.zznx.zzy(i4);
            while (i3 < list.size()) {
                this.zznx.zzaa(list.get(i3).intValue());
                i3++;
            }
            return;
        }
        while (i3 < list.size()) {
            this.zznx.zzf(i2, list.get(i3).intValue());
            i3++;
        }
    }

    public final <K, V> void zza(int i2, zzlj<K, V> zzlj, Map<K, V> map) {
        for (Map.Entry next : map.entrySet()) {
            this.zznx.zzb(i2, 2);
            this.zznx.zzy(zzli.zza(zzlj, next.getKey(), next.getValue()));
            zzli.zza(this.zznx, zzlj, next.getKey(), next.getValue());
        }
    }

    public final void zzb(int i2, boolean z2) {
        this.zznx.zzb(i2, z2);
    }

    public final void zza(int i2, Object obj) {
        if (obj instanceof zzjc) {
            this.zznx.zzb(i2, (zzjc) obj);
        } else {
            this.zznx.zza(i2, (zzlq) obj);
        }
    }

    public final void zza(int i2, Object obj, zzmf zzmf) {
        this.zznx.zza(i2, (zzlq) obj, zzmf);
    }

    public final void zza(int i2, String str) {
        this.zznx.zza(i2, str);
    }

    public final void zza(int i2, List<String> list) {
        int i3 = 0;
        if (list instanceof zzkz) {
            zzkz zzkz = (zzkz) list;
            while (i3 < list.size()) {
                Object zzao = zzkz.zzao(i3);
                if (zzao instanceof String) {
                    this.zznx.zza(i2, (String) zzao);
                } else {
                    this.zznx.zza(i2, (zzjc) zzao);
                }
                i3++;
            }
            return;
        }
        while (i3 < list.size()) {
            this.zznx.zza(i2, list.get(i3));
            i3++;
        }
    }

    public final void zza(int i2, List<?> list, zzmf zzmf) {
        for (int i3 = 0; i3 < list.size(); i3++) {
            zza(i2, (Object) list.get(i3), zzmf);
        }
    }

    public final void zza(int i2, List<Integer> list, boolean z2) {
        int i3 = 0;
        if (z2) {
            this.zznx.zzb(i2, 2);
            int i4 = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                i4 += zzjr.zzac(list.get(i5).intValue());
            }
            this.zznx.zzy(i4);
            while (i3 < list.size()) {
                this.zznx.zzx(list.get(i3).intValue());
                i3++;
            }
            return;
        }
        while (i3 < list.size()) {
            this.zznx.zzc(i2, list.get(i3).intValue());
            i3++;
        }
    }
}
