package com.google.android.gms.internal.play_billing;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

final class zzgs {
    public static final /* synthetic */ int zza = 0;
    private static final zzgs zzb = new zzgs();
    private final zzgw zzc = new zzgd();
    private final ConcurrentMap zzd = new ConcurrentHashMap();

    private zzgs() {
    }

    public static zzgs zza() {
        return zzb;
    }

    public final zzgv zzb(Class cls) {
        zzfo.zzc(cls, "messageType");
        ConcurrentMap concurrentMap = this.zzd;
        zzgv zzgv = (zzgv) concurrentMap.get(cls);
        if (zzgv == null) {
            zzgv = this.zzc.zza(cls);
            zzfo.zzc(cls, "messageType");
            zzgv zzgv2 = (zzgv) concurrentMap.putIfAbsent(cls, zzgv);
            if (zzgv2 != null) {
                return zzgv2;
            }
        }
        return zzgv;
    }
}
