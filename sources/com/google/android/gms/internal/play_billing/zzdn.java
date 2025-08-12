package com.google.android.gms.internal.play_billing;

public final class zzdn extends zzfi implements zzgm {
    /* access modifiers changed from: private */
    public static final zzdn zzb;
    private int zzd;
    private String zze = "";

    static {
        zzdn zzdn = new zzdn();
        zzb = zzdn;
        zzfi.zzw(zzdn.class, zzdn);
    }

    private zzdn() {
    }

    public final Object zzb(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return zzfi.zzt(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဈ\u0000", new Object[]{"zzd", "zze"});
        } else if (i3 == 3) {
            return new zzdn();
        } else {
            if (i3 == 4) {
                return new zzdm((zzdo) null);
            }
            if (i3 == 5) {
                return zzb;
            }
            throw null;
        }
    }
}
