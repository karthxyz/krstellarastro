package com.google.android.gms.internal.play_billing;

final class zzgd implements zzgw {
    private static final zzgj zza = new zzgb();
    private final zzgj zzb;

    public zzgd() {
        zzfd zza2 = zzfd.zza();
        int i2 = zzgs.zza;
        zzgc zzgc = new zzgc(zza2, zza);
        byte[] bArr = zzfo.zzb;
        this.zzb = zzgc;
    }

    public final zzgv zza(Class cls) {
        int i2 = zzgx.zza;
        if (!zzfi.class.isAssignableFrom(cls)) {
            int i3 = zzgs.zza;
        }
        zzgi zzb2 = this.zzb.zzb(cls);
        if (!zzb2.zzb()) {
            int i4 = zzgs.zza;
            return zzgo.zzl(cls, zzb2, zzgr.zza(), zzfz.zza(), zzgx.zzm(), zzb2.zzc() + -1 != 1 ? zzex.zza() : null, zzgh.zza());
        }
        int i5 = zzgs.zza;
        return zzgp.zzc(zzgx.zzm(), zzex.zza(), zzb2.zza());
    }
}
