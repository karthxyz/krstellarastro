package com.google.android.gms.internal.play_billing;

public final class zzjf extends zzfi implements zzgm {
    /* access modifiers changed from: private */
    public static final zzjf zzb;
    private int zzd;
    private zzfn zze = zzfi.zzr();
    private String zzf = "";
    private boolean zzg;

    static {
        zzjf zzjf = new zzjf();
        zzb = zzjf;
        zzfi.zzw(zzjf.class, zzjf);
    }

    private zzjf() {
    }

    public static /* synthetic */ void zzA(zzjf zzjf, boolean z2) {
        zzjf.zzd |= 2;
        zzjf.zzg = z2;
    }

    public static zzjf zzd() {
        return zzb;
    }

    public final Object zzb(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return zzfi.zzt(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဇ\u0001", new Object[]{"zzd", "zze", zzjd.class, "zzf", "zzg"});
        } else if (i3 == 3) {
            return new zzjf();
        } else {
            if (i3 == 4) {
                return new zzja((zzje) null);
            }
            if (i3 == 5) {
                return zzb;
            }
            throw null;
        }
    }
}
