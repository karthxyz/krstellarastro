package com.google.android.gms.internal.play_billing;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

public final class zzis extends zzfi implements zzgm {
    /* access modifiers changed from: private */
    public static final zzis zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private int zzh;
    private long zzi;
    private long zzj;
    private boolean zzk;
    private int zzl;
    private int zzm;
    private long zzn;

    static {
        zzis zzis = new zzis();
        zzb = zzis;
        zzfi.zzw(zzis.class, zzis);
    }

    private zzis() {
    }

    public static /* synthetic */ void zzA(zzis zzis, int i2) {
        zzis.zzd |= UserVerificationMethods.USER_VERIFY_PATTERN;
        zzis.zzl = i2;
    }

    public static /* synthetic */ void zzB(zzis zzis, int i2) {
        zzis.zzd |= 256;
        zzis.zzm = i2;
    }

    public static /* synthetic */ void zzC(zzis zzis, int i2) {
        zzis.zzd |= 8;
        zzis.zzh = i2;
    }

    public static /* synthetic */ void zzD(zzis zzis, long j2) {
        zzis.zzd |= 16;
        zzis.zzi = j2;
    }

    public static /* synthetic */ void zzE(zzis zzis, long j2) {
        zzis.zzd |= 32;
        zzis.zzj = j2;
    }

    public static /* synthetic */ void zzF(zzis zzis, long j2) {
        zzis.zzd |= UserVerificationMethods.USER_VERIFY_NONE;
        zzis.zzn = 772604006;
    }

    public static /* synthetic */ void zzG(zzis zzis, String str) {
        str.getClass();
        zzis.zzd |= 4;
        zzis.zzg = str;
    }

    public static /* synthetic */ void zzH(zzis zzis, boolean z2) {
        zzis.zzd |= 64;
        zzis.zzk = z2;
    }

    public static /* synthetic */ void zzI(zzis zzis, String str) {
        str.getClass();
        zzis.zzd |= 1;
        zzis.zze = str;
    }

    public static /* synthetic */ void zzJ(zzis zzis, String str) {
        zzis.zzd |= 2;
        zzis.zzf = str;
    }

    public static zziq zzc() {
        return (zziq) zzb.zzl();
    }

    public final Object zzb(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return zzfi.zzt(zzb, "\u0004\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0002\u0003င\u0003\u0004ဂ\u0004\u0005ဈ\u0001\u0006ဂ\u0005\u0007ဇ\u0006\bင\u0007\tင\b\nဂ\t", new Object[]{"zzd", "zze", "zzg", "zzh", "zzi", "zzf", "zzj", "zzk", "zzl", "zzm", "zzn"});
        } else if (i3 == 3) {
            return new zzis();
        } else {
            if (i3 == 4) {
                return new zziq((zzir) null);
            }
            if (i3 == 5) {
                return zzb;
            }
            throw null;
        }
    }
}
