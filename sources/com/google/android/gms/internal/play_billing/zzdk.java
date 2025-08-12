package com.google.android.gms.internal.play_billing;

public final class zzdk extends zzfi implements zzgm {
    /* access modifiers changed from: private */
    public static final zzdk zzb;
    private zzfn zzd = zzfi.zzr();

    static {
        zzdk zzdk = new zzdk();
        zzb = zzdk;
        zzfi.zzw(zzdk.class, zzdk);
    }

    private zzdk() {
    }

    public static zzdj zza() {
        return (zzdj) zzb.zzl();
    }

    public static /* synthetic */ void zzd(zzdk zzdk, Iterable iterable) {
        zzfn zzfn = zzdk.zzd;
        if (!zzfn.zzc()) {
            int size = zzfn.size();
            zzdk.zzd = zzfn.zzd(size + size);
        }
        zzds.zzg(iterable, zzdk.zzd);
    }

    public final Object zzb(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return zzfi.zzt(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", zzdi.class});
        } else if (i3 == 3) {
            return new zzdk();
        } else {
            if (i3 == 4) {
                return new zzdj((zzdl) null);
            }
            if (i3 == 5) {
                return zzb;
            }
            throw null;
        }
    }
}
