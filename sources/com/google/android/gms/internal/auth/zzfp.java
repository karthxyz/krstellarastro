package com.google.android.gms.internal.auth;

final class zzfp implements zzgj {
    private static final zzfv zza = new zzfn();
    private final zzfv zzb;

    public zzfp() {
        zzfv zzfv;
        zzes zza2 = zzes.zza();
        try {
            zzfv = (zzfv) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", (Class[]) null).invoke((Object) null, (Object[]) null);
        } catch (Exception unused) {
            zzfv = zza;
        }
        zzfo zzfo = new zzfo(zza2, zzfv);
        byte[] bArr = zzfa.zzd;
        this.zzb = zzfo;
    }

    private static boolean zzb(zzfu zzfu) {
        return zzfu.zzc() + -1 != 1;
    }

    public final zzgi zza(Class cls) {
        zzgc zza2;
        zzfl zzc;
        zzgz zza3;
        zzem zza4;
        zzfs zza5;
        zzgz zza6;
        zzem zza7;
        zzgk.zze(cls);
        zzfu zzb2 = this.zzb.zzb(cls);
        Class<zzev> cls2 = zzev.class;
        if (zzb2.zzb()) {
            if (cls2.isAssignableFrom(cls)) {
                zza6 = zzgk.zzb();
                zza7 = zzeo.zzb();
            } else {
                zza6 = zzgk.zza();
                zza7 = zzeo.zza();
            }
            return zzgb.zzb(zza6, zza7, zzb2.zza());
        }
        if (cls2.isAssignableFrom(cls)) {
            boolean zzb3 = zzb(zzb2);
            zza2 = zzgd.zzb();
            zzc = zzfl.zzd();
            zza3 = zzgk.zzb();
            zza4 = zzb3 ? zzeo.zzb() : null;
            zza5 = zzft.zzb();
        } else {
            boolean zzb4 = zzb(zzb2);
            zza2 = zzgd.zza();
            zzc = zzfl.zzc();
            zza3 = zzgk.zza();
            zza4 = zzb4 ? zzeo.zza() : null;
            zza5 = zzft.zza();
        }
        return zzga.zzj(cls, zzb2, zza2, zzc, zza3, zza4, zza5);
    }
}
