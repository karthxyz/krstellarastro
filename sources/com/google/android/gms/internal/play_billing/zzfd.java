package com.google.android.gms.internal.play_billing;

final class zzfd implements zzgj {
    private static final zzfd zza = new zzfd();

    private zzfd() {
    }

    public static zzfd zza() {
        return zza;
    }

    public final zzgi zzb(Class cls) {
        Class<zzfi> cls2 = zzfi.class;
        if (cls2.isAssignableFrom(cls)) {
            try {
                return (zzgi) zzfi.zzn(cls.asSubclass(cls2)).zzb(3, (Object) null, (Object) null);
            } catch (Exception e2) {
                throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e2);
            }
        } else {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
    }

    public final boolean zzc(Class cls) {
        return zzfi.class.isAssignableFrom(cls);
    }
}
