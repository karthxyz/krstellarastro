package com.google.android.gms.internal.play_billing;

import java.util.List;

final class zzeq implements zzhu {
    private final zzep zza;

    private zzeq(zzep zzep) {
        byte[] bArr = zzfo.zzb;
        this.zza = zzep;
        zzep.zza = this;
    }

    public static zzeq zza(zzep zzep) {
        zzeq zzeq = zzep.zza;
        return zzeq != null ? zzeq : new zzeq(zzep);
    }

    public final void zzA(int i2, List list, boolean z2) {
        int i3 = 0;
        if (list instanceof zzga) {
            zzga zzga = (zzga) list;
            if (z2) {
                zzep zzep = this.zza;
                zzep.zzt(i2, 2);
                int i4 = 0;
                for (int i5 = 0; i5 < zzga.size(); i5++) {
                    zzga.zze(i5);
                    i4 += 8;
                }
                zzep.zzv(i4);
                while (i3 < zzga.size()) {
                    zzep.zzj(zzga.zze(i3));
                    i3++;
                }
                return;
            }
            while (i3 < zzga.size()) {
                this.zza.zzi(i2, zzga.zze(i3));
                i3++;
            }
        } else if (z2) {
            zzep zzep2 = this.zza;
            zzep2.zzt(i2, 2);
            int i6 = 0;
            for (int i7 = 0; i7 < list.size(); i7++) {
                ((Long) list.get(i7)).getClass();
                i6 += 8;
            }
            zzep2.zzv(i6);
            while (i3 < list.size()) {
                zzep2.zzj(((Long) list.get(i3)).longValue());
                i3++;
            }
        } else {
            while (i3 < list.size()) {
                this.zza.zzi(i2, ((Long) list.get(i3)).longValue());
                i3++;
            }
        }
    }

    public final void zzB(int i2, int i3) {
        this.zza.zzu(i2, (i3 >> 31) ^ (i3 + i3));
    }

    public final void zzC(int i2, List list, boolean z2) {
        int i3 = 0;
        if (list instanceof zzfj) {
            zzfj zzfj = (zzfj) list;
            if (z2) {
                zzep zzep = this.zza;
                zzep.zzt(i2, 2);
                int i4 = 0;
                for (int i5 = 0; i5 < zzfj.size(); i5++) {
                    int zze = zzfj.zze(i5);
                    i4 += zzep.zzC((zze >> 31) ^ (zze + zze));
                }
                zzep.zzv(i4);
                while (i3 < zzfj.size()) {
                    int zze2 = zzfj.zze(i3);
                    zzep.zzv((zze2 >> 31) ^ (zze2 + zze2));
                    i3++;
                }
                return;
            }
            while (i3 < zzfj.size()) {
                zzep zzep2 = this.zza;
                int zze3 = zzfj.zze(i3);
                zzep2.zzu(i2, (zze3 >> 31) ^ (zze3 + zze3));
                i3++;
            }
        } else if (z2) {
            zzep zzep3 = this.zza;
            zzep3.zzt(i2, 2);
            int i6 = 0;
            for (int i7 = 0; i7 < list.size(); i7++) {
                int intValue = ((Integer) list.get(i7)).intValue();
                i6 += zzep.zzC((intValue >> 31) ^ (intValue + intValue));
            }
            zzep3.zzv(i6);
            while (i3 < list.size()) {
                int intValue2 = ((Integer) list.get(i3)).intValue();
                zzep3.zzv((intValue2 >> 31) ^ (intValue2 + intValue2));
                i3++;
            }
        } else {
            while (i3 < list.size()) {
                zzep zzep4 = this.zza;
                int intValue3 = ((Integer) list.get(i3)).intValue();
                zzep4.zzu(i2, (intValue3 >> 31) ^ (intValue3 + intValue3));
                i3++;
            }
        }
    }

    public final void zzD(int i2, long j2) {
        this.zza.zzw(i2, (j2 >> 63) ^ (j2 + j2));
    }

    public final void zzE(int i2, List list, boolean z2) {
        int i3 = 0;
        if (list instanceof zzga) {
            zzga zzga = (zzga) list;
            if (z2) {
                zzep zzep = this.zza;
                zzep.zzt(i2, 2);
                int i4 = 0;
                for (int i5 = 0; i5 < zzga.size(); i5++) {
                    long zze = zzga.zze(i5);
                    i4 += zzep.zzD((zze >> 63) ^ (zze + zze));
                }
                zzep.zzv(i4);
                while (i3 < zzga.size()) {
                    long zze2 = zzga.zze(i3);
                    zzep.zzx((zze2 >> 63) ^ (zze2 + zze2));
                    i3++;
                }
                return;
            }
            while (i3 < zzga.size()) {
                zzep zzep2 = this.zza;
                long zze3 = zzga.zze(i3);
                zzep2.zzw(i2, (zze3 >> 63) ^ (zze3 + zze3));
                i3++;
            }
        } else if (z2) {
            zzep zzep3 = this.zza;
            zzep3.zzt(i2, 2);
            int i6 = 0;
            for (int i7 = 0; i7 < list.size(); i7++) {
                long longValue = ((Long) list.get(i7)).longValue();
                i6 += zzep.zzD((longValue >> 63) ^ (longValue + longValue));
            }
            zzep3.zzv(i6);
            while (i3 < list.size()) {
                long longValue2 = ((Long) list.get(i3)).longValue();
                zzep3.zzx((longValue2 >> 63) ^ (longValue2 + longValue2));
                i3++;
            }
        } else {
            while (i3 < list.size()) {
                zzep zzep4 = this.zza;
                long longValue3 = ((Long) list.get(i3)).longValue();
                zzep4.zzw(i2, (longValue3 >> 63) ^ (longValue3 + longValue3));
                i3++;
            }
        }
    }

    @Deprecated
    public final void zzF(int i2) {
        this.zza.zzt(i2, 3);
    }

    public final void zzG(int i2, String str) {
        this.zza.zzr(i2, str);
    }

    public final void zzH(int i2, List list) {
        int i3 = 0;
        if (list instanceof zzfx) {
            zzfx zzfx = (zzfx) list;
            while (i3 < list.size()) {
                Object zza2 = zzfx.zza();
                if (zza2 instanceof String) {
                    this.zza.zzr(i2, (String) zza2);
                } else {
                    this.zza.zze(i2, (zzei) zza2);
                }
                i3++;
            }
            return;
        }
        while (i3 < list.size()) {
            this.zza.zzr(i2, (String) list.get(i3));
            i3++;
        }
    }

    public final void zzI(int i2, int i3) {
        this.zza.zzu(i2, i3);
    }

    public final void zzJ(int i2, List list, boolean z2) {
        int i3 = 0;
        if (list instanceof zzfj) {
            zzfj zzfj = (zzfj) list;
            if (z2) {
                zzep zzep = this.zza;
                zzep.zzt(i2, 2);
                int i4 = 0;
                for (int i5 = 0; i5 < zzfj.size(); i5++) {
                    i4 += zzep.zzC(zzfj.zze(i5));
                }
                zzep.zzv(i4);
                while (i3 < zzfj.size()) {
                    zzep.zzv(zzfj.zze(i3));
                    i3++;
                }
                return;
            }
            while (i3 < zzfj.size()) {
                this.zza.zzu(i2, zzfj.zze(i3));
                i3++;
            }
        } else if (z2) {
            zzep zzep2 = this.zza;
            zzep2.zzt(i2, 2);
            int i6 = 0;
            for (int i7 = 0; i7 < list.size(); i7++) {
                i6 += zzep.zzC(((Integer) list.get(i7)).intValue());
            }
            zzep2.zzv(i6);
            while (i3 < list.size()) {
                zzep2.zzv(((Integer) list.get(i3)).intValue());
                i3++;
            }
        } else {
            while (i3 < list.size()) {
                this.zza.zzu(i2, ((Integer) list.get(i3)).intValue());
                i3++;
            }
        }
    }

    public final void zzK(int i2, long j2) {
        this.zza.zzw(i2, j2);
    }

    public final void zzL(int i2, List list, boolean z2) {
        int i3 = 0;
        if (list instanceof zzga) {
            zzga zzga = (zzga) list;
            if (z2) {
                zzep zzep = this.zza;
                zzep.zzt(i2, 2);
                int i4 = 0;
                for (int i5 = 0; i5 < zzga.size(); i5++) {
                    i4 += zzep.zzD(zzga.zze(i5));
                }
                zzep.zzv(i4);
                while (i3 < zzga.size()) {
                    zzep.zzx(zzga.zze(i3));
                    i3++;
                }
                return;
            }
            while (i3 < zzga.size()) {
                this.zza.zzw(i2, zzga.zze(i3));
                i3++;
            }
        } else if (z2) {
            zzep zzep2 = this.zza;
            zzep2.zzt(i2, 2);
            int i6 = 0;
            for (int i7 = 0; i7 < list.size(); i7++) {
                i6 += zzep.zzD(((Long) list.get(i7)).longValue());
            }
            zzep2.zzv(i6);
            while (i3 < list.size()) {
                zzep2.zzx(((Long) list.get(i3)).longValue());
                i3++;
            }
        } else {
            while (i3 < list.size()) {
                this.zza.zzw(i2, ((Long) list.get(i3)).longValue());
                i3++;
            }
        }
    }

    public final void zzb(int i2, boolean z2) {
        this.zza.zzd(i2, z2);
    }

    public final void zzc(int i2, List list, boolean z2) {
        int i3 = 0;
        if (list instanceof zzdy) {
            zzdy zzdy = (zzdy) list;
            if (z2) {
                zzep zzep = this.zza;
                zzep.zzt(i2, 2);
                int i4 = 0;
                for (int i5 = 0; i5 < zzdy.size(); i5++) {
                    zzdy.zzf(i5);
                    i4++;
                }
                zzep.zzv(i4);
                while (i3 < zzdy.size()) {
                    zzep.zzb(zzdy.zzf(i3) ? (byte) 1 : 0);
                    i3++;
                }
                return;
            }
            while (i3 < zzdy.size()) {
                this.zza.zzd(i2, zzdy.zzf(i3));
                i3++;
            }
        } else if (z2) {
            zzep zzep2 = this.zza;
            zzep2.zzt(i2, 2);
            int i6 = 0;
            for (int i7 = 0; i7 < list.size(); i7++) {
                ((Boolean) list.get(i7)).getClass();
                i6++;
            }
            zzep2.zzv(i6);
            while (i3 < list.size()) {
                zzep2.zzb(((Boolean) list.get(i3)).booleanValue() ? (byte) 1 : 0);
                i3++;
            }
        } else {
            while (i3 < list.size()) {
                this.zza.zzd(i2, ((Boolean) list.get(i3)).booleanValue());
                i3++;
            }
        }
    }

    public final void zzd(int i2, zzei zzei) {
        this.zza.zze(i2, zzei);
    }

    public final void zze(int i2, List list) {
        for (int i3 = 0; i3 < list.size(); i3++) {
            this.zza.zze(i2, (zzei) list.get(i3));
        }
    }

    public final void zzf(int i2, double d2) {
        this.zza.zzi(i2, Double.doubleToRawLongBits(d2));
    }

    public final void zzg(int i2, List list, boolean z2) {
        int i3 = 0;
        if (list instanceof zzer) {
            zzer zzer = (zzer) list;
            if (z2) {
                zzep zzep = this.zza;
                zzep.zzt(i2, 2);
                int i4 = 0;
                for (int i5 = 0; i5 < zzer.size(); i5++) {
                    zzer.zze(i5);
                    i4 += 8;
                }
                zzep.zzv(i4);
                while (i3 < zzer.size()) {
                    zzep.zzj(Double.doubleToRawLongBits(zzer.zze(i3)));
                    i3++;
                }
                return;
            }
            while (i3 < zzer.size()) {
                this.zza.zzi(i2, Double.doubleToRawLongBits(zzer.zze(i3)));
                i3++;
            }
        } else if (z2) {
            zzep zzep2 = this.zza;
            zzep2.zzt(i2, 2);
            int i6 = 0;
            for (int i7 = 0; i7 < list.size(); i7++) {
                ((Double) list.get(i7)).getClass();
                i6 += 8;
            }
            zzep2.zzv(i6);
            while (i3 < list.size()) {
                zzep2.zzj(Double.doubleToRawLongBits(((Double) list.get(i3)).doubleValue()));
                i3++;
            }
        } else {
            while (i3 < list.size()) {
                this.zza.zzi(i2, Double.doubleToRawLongBits(((Double) list.get(i3)).doubleValue()));
                i3++;
            }
        }
    }

    @Deprecated
    public final void zzh(int i2) {
        this.zza.zzt(i2, 4);
    }

    public final void zzi(int i2, int i3) {
        this.zza.zzk(i2, i3);
    }

    public final void zzj(int i2, List list, boolean z2) {
        int i3 = 0;
        if (list instanceof zzfj) {
            zzfj zzfj = (zzfj) list;
            if (z2) {
                zzep zzep = this.zza;
                zzep.zzt(i2, 2);
                int i4 = 0;
                for (int i5 = 0; i5 < zzfj.size(); i5++) {
                    i4 += zzep.zzD((long) zzfj.zze(i5));
                }
                zzep.zzv(i4);
                while (i3 < zzfj.size()) {
                    zzep.zzl(zzfj.zze(i3));
                    i3++;
                }
                return;
            }
            while (i3 < zzfj.size()) {
                this.zza.zzk(i2, zzfj.zze(i3));
                i3++;
            }
        } else if (z2) {
            zzep zzep2 = this.zza;
            zzep2.zzt(i2, 2);
            int i6 = 0;
            for (int i7 = 0; i7 < list.size(); i7++) {
                i6 += zzep.zzD((long) ((Integer) list.get(i7)).intValue());
            }
            zzep2.zzv(i6);
            while (i3 < list.size()) {
                zzep2.zzl(((Integer) list.get(i3)).intValue());
                i3++;
            }
        } else {
            while (i3 < list.size()) {
                this.zza.zzk(i2, ((Integer) list.get(i3)).intValue());
                i3++;
            }
        }
    }

    public final void zzk(int i2, int i3) {
        this.zza.zzg(i2, i3);
    }

    public final void zzl(int i2, List list, boolean z2) {
        int i3 = 0;
        if (list instanceof zzfj) {
            zzfj zzfj = (zzfj) list;
            if (z2) {
                zzep zzep = this.zza;
                zzep.zzt(i2, 2);
                int i4 = 0;
                for (int i5 = 0; i5 < zzfj.size(); i5++) {
                    zzfj.zze(i5);
                    i4 += 4;
                }
                zzep.zzv(i4);
                while (i3 < zzfj.size()) {
                    zzep.zzh(zzfj.zze(i3));
                    i3++;
                }
                return;
            }
            while (i3 < zzfj.size()) {
                this.zza.zzg(i2, zzfj.zze(i3));
                i3++;
            }
        } else if (z2) {
            zzep zzep2 = this.zza;
            zzep2.zzt(i2, 2);
            int i6 = 0;
            for (int i7 = 0; i7 < list.size(); i7++) {
                ((Integer) list.get(i7)).getClass();
                i6 += 4;
            }
            zzep2.zzv(i6);
            while (i3 < list.size()) {
                zzep2.zzh(((Integer) list.get(i3)).intValue());
                i3++;
            }
        } else {
            while (i3 < list.size()) {
                this.zza.zzg(i2, ((Integer) list.get(i3)).intValue());
                i3++;
            }
        }
    }

    public final void zzm(int i2, long j2) {
        this.zza.zzi(i2, j2);
    }

    public final void zzn(int i2, List list, boolean z2) {
        int i3 = 0;
        if (list instanceof zzga) {
            zzga zzga = (zzga) list;
            if (z2) {
                zzep zzep = this.zza;
                zzep.zzt(i2, 2);
                int i4 = 0;
                for (int i5 = 0; i5 < zzga.size(); i5++) {
                    zzga.zze(i5);
                    i4 += 8;
                }
                zzep.zzv(i4);
                while (i3 < zzga.size()) {
                    zzep.zzj(zzga.zze(i3));
                    i3++;
                }
                return;
            }
            while (i3 < zzga.size()) {
                this.zza.zzi(i2, zzga.zze(i3));
                i3++;
            }
        } else if (z2) {
            zzep zzep2 = this.zza;
            zzep2.zzt(i2, 2);
            int i6 = 0;
            for (int i7 = 0; i7 < list.size(); i7++) {
                ((Long) list.get(i7)).getClass();
                i6 += 8;
            }
            zzep2.zzv(i6);
            while (i3 < list.size()) {
                zzep2.zzj(((Long) list.get(i3)).longValue());
                i3++;
            }
        } else {
            while (i3 < list.size()) {
                this.zza.zzi(i2, ((Long) list.get(i3)).longValue());
                i3++;
            }
        }
    }

    public final void zzo(int i2, float f2) {
        this.zza.zzg(i2, Float.floatToRawIntBits(f2));
    }

    public final void zzp(int i2, List list, boolean z2) {
        int i3 = 0;
        if (list instanceof zzfb) {
            zzfb zzfb = (zzfb) list;
            if (z2) {
                zzep zzep = this.zza;
                zzep.zzt(i2, 2);
                int i4 = 0;
                for (int i5 = 0; i5 < zzfb.size(); i5++) {
                    zzfb.zze(i5);
                    i4 += 4;
                }
                zzep.zzv(i4);
                while (i3 < zzfb.size()) {
                    zzep.zzh(Float.floatToRawIntBits(zzfb.zze(i3)));
                    i3++;
                }
                return;
            }
            while (i3 < zzfb.size()) {
                this.zza.zzg(i2, Float.floatToRawIntBits(zzfb.zze(i3)));
                i3++;
            }
        } else if (z2) {
            zzep zzep2 = this.zza;
            zzep2.zzt(i2, 2);
            int i6 = 0;
            for (int i7 = 0; i7 < list.size(); i7++) {
                ((Float) list.get(i7)).getClass();
                i6 += 4;
            }
            zzep2.zzv(i6);
            while (i3 < list.size()) {
                zzep2.zzh(Float.floatToRawIntBits(((Float) list.get(i3)).floatValue()));
                i3++;
            }
        } else {
            while (i3 < list.size()) {
                this.zza.zzg(i2, Float.floatToRawIntBits(((Float) list.get(i3)).floatValue()));
                i3++;
            }
        }
    }

    public final void zzq(int i2, Object obj, zzgv zzgv) {
        zzep zzep = this.zza;
        zzep.zzt(i2, 3);
        zzgv.zzi((zzgl) obj, zzep.zza);
        zzep.zzt(i2, 4);
    }

    public final void zzr(int i2, int i3) {
        this.zza.zzk(i2, i3);
    }

    public final void zzs(int i2, List list, boolean z2) {
        int i3 = 0;
        if (list instanceof zzfj) {
            zzfj zzfj = (zzfj) list;
            if (z2) {
                zzep zzep = this.zza;
                zzep.zzt(i2, 2);
                int i4 = 0;
                for (int i5 = 0; i5 < zzfj.size(); i5++) {
                    i4 += zzep.zzD((long) zzfj.zze(i5));
                }
                zzep.zzv(i4);
                while (i3 < zzfj.size()) {
                    zzep.zzl(zzfj.zze(i3));
                    i3++;
                }
                return;
            }
            while (i3 < zzfj.size()) {
                this.zza.zzk(i2, zzfj.zze(i3));
                i3++;
            }
        } else if (z2) {
            zzep zzep2 = this.zza;
            zzep2.zzt(i2, 2);
            int i6 = 0;
            for (int i7 = 0; i7 < list.size(); i7++) {
                i6 += zzep.zzD((long) ((Integer) list.get(i7)).intValue());
            }
            zzep2.zzv(i6);
            while (i3 < list.size()) {
                zzep2.zzl(((Integer) list.get(i3)).intValue());
                i3++;
            }
        } else {
            while (i3 < list.size()) {
                this.zza.zzk(i2, ((Integer) list.get(i3)).intValue());
                i3++;
            }
        }
    }

    public final void zzt(int i2, long j2) {
        this.zza.zzw(i2, j2);
    }

    public final void zzu(int i2, List list, boolean z2) {
        int i3 = 0;
        if (list instanceof zzga) {
            zzga zzga = (zzga) list;
            if (z2) {
                zzep zzep = this.zza;
                zzep.zzt(i2, 2);
                int i4 = 0;
                for (int i5 = 0; i5 < zzga.size(); i5++) {
                    i4 += zzep.zzD(zzga.zze(i5));
                }
                zzep.zzv(i4);
                while (i3 < zzga.size()) {
                    zzep.zzx(zzga.zze(i3));
                    i3++;
                }
                return;
            }
            while (i3 < zzga.size()) {
                this.zza.zzw(i2, zzga.zze(i3));
                i3++;
            }
        } else if (z2) {
            zzep zzep2 = this.zza;
            zzep2.zzt(i2, 2);
            int i6 = 0;
            for (int i7 = 0; i7 < list.size(); i7++) {
                i6 += zzep.zzD(((Long) list.get(i7)).longValue());
            }
            zzep2.zzv(i6);
            while (i3 < list.size()) {
                zzep2.zzx(((Long) list.get(i3)).longValue());
                i3++;
            }
        } else {
            while (i3 < list.size()) {
                this.zza.zzw(i2, ((Long) list.get(i3)).longValue());
                i3++;
            }
        }
    }

    public final void zzv(int i2, Object obj, zzgv zzgv) {
        this.zza.zzn(i2, (zzgl) obj, zzgv);
    }

    public final void zzw(int i2, Object obj) {
        if (obj instanceof zzei) {
            this.zza.zzq(i2, (zzei) obj);
        } else {
            this.zza.zzp(i2, (zzgl) obj);
        }
    }

    public final void zzx(int i2, int i3) {
        this.zza.zzg(i2, i3);
    }

    public final void zzy(int i2, List list, boolean z2) {
        int i3 = 0;
        if (list instanceof zzfj) {
            zzfj zzfj = (zzfj) list;
            if (z2) {
                zzep zzep = this.zza;
                zzep.zzt(i2, 2);
                int i4 = 0;
                for (int i5 = 0; i5 < zzfj.size(); i5++) {
                    zzfj.zze(i5);
                    i4 += 4;
                }
                zzep.zzv(i4);
                while (i3 < zzfj.size()) {
                    zzep.zzh(zzfj.zze(i3));
                    i3++;
                }
                return;
            }
            while (i3 < zzfj.size()) {
                this.zza.zzg(i2, zzfj.zze(i3));
                i3++;
            }
        } else if (z2) {
            zzep zzep2 = this.zza;
            zzep2.zzt(i2, 2);
            int i6 = 0;
            for (int i7 = 0; i7 < list.size(); i7++) {
                ((Integer) list.get(i7)).getClass();
                i6 += 4;
            }
            zzep2.zzv(i6);
            while (i3 < list.size()) {
                zzep2.zzh(((Integer) list.get(i3)).intValue());
                i3++;
            }
        } else {
            while (i3 < list.size()) {
                this.zza.zzg(i2, ((Integer) list.get(i3)).intValue());
                i3++;
            }
        }
    }

    public final void zzz(int i2, long j2) {
        this.zza.zzi(i2, j2);
    }
}
