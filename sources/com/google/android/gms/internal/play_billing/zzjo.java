package com.google.android.gms.internal.play_billing;

public final class zzjo extends zzfi implements zzgm {
    /* access modifiers changed from: private */
    public static final zzjo zzb;
    private int zzd;
    private zzig zze;
    private long zzf;

    static {
        zzjo zzjo = new zzjo();
        zzb = zzjo;
        zzfi.zzw(zzjo.class, zzjo);
    }

    private zzjo() {
    }

    public static /* synthetic */ void zzA(zzjo zzjo, zzig zzig) {
        zzig.getClass();
        zzjo.zze = zzig;
        zzjo.zzd |= 1;
    }

    public static /* synthetic */ void zzB(zzjo zzjo, long j2) {
        zzjo.zzd |= 2;
        zzjo.zzf = j2;
    }

    public static zzjm zzc() {
        return (zzjm) zzb.zzl();
    }

    public final Object zzb(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return zzfi.zzt(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001", new Object[]{"zzd", "zze", "zzf"});
        } else if (i3 == 3) {
            return new zzjo();
        } else {
            if (i3 == 4) {
                return new zzjm((zzjn) null);
            }
            if (i3 == 5) {
                return zzb;
            }
            throw null;
        }
    }
}
