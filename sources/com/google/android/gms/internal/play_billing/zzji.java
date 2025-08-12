package com.google.android.gms.internal.play_billing;

public final class zzji extends zzfi implements zzgm {
    /* access modifiers changed from: private */
    public static final zzji zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private zzis zzg;
    private zziv zzh;

    static {
        zzji zzji = new zzji();
        zzb = zzji;
        zzfi.zzw(zzji.class, zzji);
    }

    private zzji() {
    }

    public static /* synthetic */ void zzA(zzji zzji, zzhx zzhx) {
        zzji.zzf = zzhx;
        zzji.zze = 2;
    }

    public static /* synthetic */ void zzB(zzji zzji, zzib zzib) {
        zzji.zzf = zzib;
        zzji.zze = 3;
    }

    public static /* synthetic */ void zzC(zzji zzji, zzij zzij) {
        zzij.getClass();
        zzji.zzf = zzij;
        zzji.zze = 7;
    }

    public static /* synthetic */ void zzD(zzji zzji, zzis zzis) {
        zzis.getClass();
        zzji.zzg = zzis;
        zzji.zzd |= 1;
    }

    public static /* synthetic */ void zzE(zzji zzji, zzjo zzjo) {
        zzjo.getClass();
        zzji.zzf = zzjo;
        zzji.zze = 8;
    }

    public static /* synthetic */ void zzF(zzji zzji, zzjs zzjs) {
        zzji.zzf = zzjs;
        zzji.zze = 4;
    }

    public static zzjg zzc() {
        return (zzjg) zzb.zzl();
    }

    public final Object zzb(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return zzfi.zzt(zzb, "\u0004\b\u0001\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဉ\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006ဉ\u0001\u0007<\u0000\b<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", zzhx.class, zzib.class, zzjs.class, zzip.class, "zzh", zzij.class, zzjo.class});
        } else if (i3 == 3) {
            return new zzji();
        } else {
            if (i3 == 4) {
                return new zzjg((zzjh) null);
            }
            if (i3 == 5) {
                return zzb;
            }
            throw null;
        }
    }
}
