package com.google.android.gms.internal.drive;

import com.google.android.gms.internal.drive.zzkk;

final class zzlf implements zzmg {
    private static final zzlp zzts = new zzlg();
    private final zzlp zztr;

    public zzlf() {
        this(new zzlh(zzkj.zzcv(), zzdv()));
    }

    private static boolean zza(zzlo zzlo) {
        return zzlo.zzec() == zzkk.zze.zzsf;
    }

    private static zzlp zzdv() {
        try {
            return (zzlp) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", (Class[]) null).invoke((Object) null, (Object[]) null);
        } catch (Exception unused) {
            return zzts;
        }
    }

    public final <T> zzmf<T> zze(Class<T> cls) {
        zzmh.zzg((Class<?>) cls);
        zzlo zzc = this.zztr.zzc(cls);
        Class<zzkk> cls2 = zzkk.class;
        if (zzc.zzed()) {
            return cls2.isAssignableFrom(cls) ? zzlw.zza(zzmh.zzeo(), zzka.zzcl(), zzc.zzee()) : zzlw.zza(zzmh.zzem(), zzka.zzcm(), zzc.zzee());
        }
        if (cls2.isAssignableFrom(cls)) {
            boolean zza = zza(zzc);
            zzly zzeh = zzma.zzeh();
            zzla zzdu = zzla.zzdu();
            zzmx<?, ?> zzeo = zzmh.zzeo();
            if (zza) {
                return zzlu.zza(cls, zzc, zzeh, zzdu, zzeo, zzka.zzcl(), zzln.zzea());
            }
            return zzlu.zza(cls, zzc, zzeh, zzdu, zzeo, (zzjy<?>) null, zzln.zzea());
        }
        boolean zza2 = zza(zzc);
        zzly zzeg = zzma.zzeg();
        zzla zzdt = zzla.zzdt();
        if (zza2) {
            return zzlu.zza(cls, zzc, zzeg, zzdt, zzmh.zzem(), zzka.zzcm(), zzln.zzdz());
        }
        return zzlu.zza(cls, zzc, zzeg, zzdt, zzmh.zzen(), (zzjy<?>) null, zzln.zzdz());
    }

    private zzlf(zzlp zzlp) {
        this.zztr = (zzlp) zzkm.zza(zzlp, "messageInfoFactory");
    }
}
