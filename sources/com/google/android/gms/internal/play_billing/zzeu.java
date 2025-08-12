package com.google.android.gms.internal.play_billing;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public final class zzeu {
    static final zzeu zza = new zzeu(true);
    public static final /* synthetic */ int zzb = 0;
    private static volatile boolean zzc = false;
    private static volatile zzeu zzd;
    private final Map zze;

    public zzeu() {
        this.zze = new HashMap();
    }

    public static zzeu zza() {
        zzeu zzeu = zzd;
        if (zzeu != null) {
            return zzeu;
        }
        synchronized (zzeu.class) {
            try {
                zzeu zzeu2 = zzd;
                if (zzeu2 != null) {
                    return zzeu2;
                }
                int i2 = zzgs.zza;
                zzeu zzb2 = zzfc.zzb(zzeu.class);
                zzd = zzb2;
                return zzb2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final zzfh zzb(zzgl zzgl, int i2) {
        return (zzfh) this.zze.get(new zzet(zzgl, i2));
    }

    public zzeu(boolean z2) {
        this.zze = Collections.emptyMap();
    }
}
