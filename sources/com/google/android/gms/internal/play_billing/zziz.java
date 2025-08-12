package com.google.android.gms.internal.play_billing;

public final class zziz extends zzfi implements zzgm {
    /* access modifiers changed from: private */
    public static final zziz zzb;
    private int zzd;
    private int zze;

    static {
        zziz zziz = new zziz();
        zzb = zziz;
        zzfi.zzw(zziz.class, zziz);
    }

    private zziz() {
    }

    public static /* synthetic */ void zzA(zziz zziz, int i2) {
        zziz.zze = i2 - 1;
        zziz.zzd |= 1;
    }

    public static zziw zzc() {
        return (zziw) zzb.zzl();
    }

    public final Object zzb(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return zzfi.zzt(zzb, "\u0004\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zzd", "zze", zzix.zza});
        } else if (i3 == 3) {
            return new zziz();
        } else {
            if (i3 == 4) {
                return new zziw((zziy) null);
            }
            if (i3 == 5) {
                return zzb;
            }
            throw null;
        }
    }
}
