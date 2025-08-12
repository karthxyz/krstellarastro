package com.google.android.gms.internal.play_billing;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

final class zzdb implements Runnable {
    zzde zza;

    public zzdb(zzde zzde) {
        this.zza = zzde;
    }

    public final void run() {
        zzcz zzr;
        String str;
        zzde zzde = this.zza;
        if (zzde != null && (zzr = zzde.zzd) != null) {
            this.zza = null;
            if (zzr.isDone()) {
                zzde.zzj(zzr);
                return;
            }
            try {
                ScheduledFuture zzt = zzde.zze;
                zzde.zze = null;
                str = "Timed out";
                if (zzt != null) {
                    long abs = Math.abs(zzt.getDelay(TimeUnit.MILLISECONDS));
                    if (abs > 10) {
                        str = "Timed out (timeout delayed by " + abs + " ms after scheduled time)";
                    }
                }
                zzde.zzi(new zzdc(str + ": " + zzr.toString(), (zzdd) null));
                zzr.cancel(true);
            } catch (Throwable th) {
                zzr.cancel(true);
                throw th;
            }
        }
    }
}
