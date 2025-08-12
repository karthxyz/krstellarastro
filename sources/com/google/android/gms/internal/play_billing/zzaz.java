package com.google.android.gms.internal.play_billing;

import android.os.SystemClock;

public final class zzaz {
    private static final zzbl zza;

    static {
        zzbl zzbl;
        try {
            SystemClock.elapsedRealtimeNanos();
            zzbl = new zzax();
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            zzbl = new zzay();
        }
        zza = zzbl;
    }

    public static zzbl zza() {
        return zza;
    }
}
