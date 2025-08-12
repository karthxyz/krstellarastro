package com.google.android.gms.internal.play_billing;

public final class zzij extends zzfi implements zzgm {
    /* access modifiers changed from: private */
    public static final zzij zzb;

    static {
        zzij zzij = new zzij();
        zzb = zzij;
        zzfi.zzw(zzij.class, zzij);
    }

    private zzij() {
    }

    public static zzij zzd() {
        return zzb;
    }

    public final Object zzb(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return zzfi.zzt(zzb, "\u0004\u0000", (Object[]) null);
        }
        if (i3 == 3) {
            return new zzij();
        }
        if (i3 == 4) {
            return new zzih((zzii) null);
        }
        if (i3 == 5) {
            return zzb;
        }
        throw null;
    }
}
