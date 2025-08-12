package com.google.android.gms.internal.play_billing;

import java.util.Iterator;
import java.util.Map;

final class zzgp implements zzgv {
    private final zzgl zza;
    private final zzhh zzb;
    private final boolean zzc;
    private final zzev zzd;

    private zzgp(zzhh zzhh, zzev zzev, zzgl zzgl) {
        this.zzb = zzhh;
        this.zzc = zzgl instanceof zzff;
        this.zzd = zzev;
        this.zza = zzgl;
    }

    public static zzgp zzc(zzhh zzhh, zzev zzev, zzgl zzgl) {
        return new zzgp(zzhh, zzev, zzgl);
    }

    public final int zza(Object obj) {
        int zzb2 = ((zzfi) obj).zzc.zzb();
        return this.zzc ? zzb2 + ((zzff) obj).zzb.zzd() : zzb2;
    }

    public final int zzb(Object obj) {
        int hashCode = ((zzfi) obj).zzc.hashCode();
        return this.zzc ? (hashCode * 53) + ((zzff) obj).zzb.zza.hashCode() : hashCode;
    }

    public final Object zze() {
        zzgl zzgl = this.zza;
        return zzgl instanceof zzfi ? ((zzfi) zzgl).zzo() : zzgl.zzK().zzg();
    }

    public final void zzf(Object obj) {
        this.zzb.zzb(obj);
        this.zzd.zza(obj);
    }

    public final void zzg(Object obj, Object obj2) {
        zzgx.zzp(this.zzb, obj, obj2);
        if (this.zzc) {
            zzgx.zzo(this.zzd, obj, obj2);
        }
    }

    public final void zzh(Object obj, byte[] bArr, int i2, int i3, zzdw zzdw) {
        zzfi zzfi = (zzfi) obj;
        if (zzfi.zzc == zzhi.zzc()) {
            zzfi.zzc = zzhi.zzf();
        }
        zzff zzff = (zzff) obj;
        throw null;
    }

    public final void zzi(Object obj, zzhu zzhu) {
        Iterator zzf = ((zzff) obj).zzb.zzf();
        while (zzf.hasNext()) {
            Map.Entry entry = (Map.Entry) zzf.next();
            zzey zzey = (zzey) entry.getKey();
            if (zzey.zzc() != zzht.MESSAGE || zzey.zze() || zzey.zzd()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            zzhu.zzw(zzey.zza(), entry instanceof zzfs ? ((zzfs) entry).zza().zzb() : entry.getValue());
        }
        ((zzfi) obj).zzc.zzk(zzhu);
    }

    public final boolean zzj(Object obj, Object obj2) {
        if (!((zzfi) obj).zzc.equals(((zzfi) obj2).zzc)) {
            return false;
        }
        if (this.zzc) {
            return ((zzff) obj).zzb.equals(((zzff) obj2).zzb);
        }
        return true;
    }

    public final boolean zzk(Object obj) {
        return ((zzff) obj).zzb.zzi();
    }
}
